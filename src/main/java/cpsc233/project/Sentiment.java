package cpsc233.project;

import ai.djl.MalformedModelException;
import ai.djl.ModelException;
import ai.djl.huggingface.translator.TextClassificationTranslatorFactory;
import ai.djl.inference.Predictor;
import ai.djl.modality.Classifications;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelNotFoundException;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.TranslateException;

import java.io.IOException;

public class Sentiment {

    private static ZooModel<String, Classifications> model;
    private static Predictor<String, Classifications> predictor;

    private static void loadSentimentModel() throws ModelNotFoundException, MalformedModelException, IOException {
        Criteria<String, Classifications> criteria =
                Criteria.builder()
                        .setTypes(String.class, Classifications.class)
                        .optModelUrls("djl://ai.djl.huggingface.pytorch/distilbert-base-uncased-finetuned-sst-2-english")
                        .optEngine("PyTorch")
                        .optTranslatorFactory(new TextClassificationTranslatorFactory())
                        .optProgress(new ProgressBar())
                        .build();
        model = criteria.loadModel();
        predictor = model.newPredictor();

    }

    public static double getSentiment(String text) throws IOException, ModelException, TranslateException {

        loadSentimentModel();

        Classifications res = predictor.predict(text);

        double input_start = 0;
        double input_end = 1;

        // get the probability from classification object
        double negPb = res.get("NEGATIVE").getProbability();
        double posPb = res.get("POSITIVE").getProbability();

        double input = Math.max(negPb, posPb) - Math.min(negPb, posPb);

        // set output range depending on whether the sentiment is more negative or positive
        double output_start = input == (negPb - posPb) ? 0 : 5;
        double output_end = input == (negPb - posPb) ? 5 : 10;

        // code from https://rosettacode.org/wiki/Map_range#Java
        // map to scale of 1-10
        double output = output_start + ((input - input_start)*(output_end - output_start))/(input_end - input_start);


        // if negative, closer to 0 is more negative
        if (input == (negPb-posPb)) {
            output = 5 - output;
        }

        return output;

    }

    // Make sure to close the model and predictor when done to release resources
    // clean up hook to optimize run time - so model file is loaded every time
    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (predictor != null) {
                predictor.close();
            }
            if (model != null) {
                model.close();
            }
        }));
    }
}
