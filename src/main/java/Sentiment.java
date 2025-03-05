// code

import ai.djl.ModelException;
import ai.djl.huggingface.translator.TextClassificationTranslatorFactory;
import ai.djl.inference.Predictor;
import ai.djl.modality.Classifications;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.TranslateException;

import java.io.IOException;

public class Sentiment {

    private static ZooModel<String, Classifications> model;
    private static Predictor<String, Classifications> predictor;

    public static void main(String[] args) throws IOException, ModelException, TranslateException {
        String text = "I hate my lfie so much";

        if (model == null) {
            // Initialize model and predictor only once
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

        // Perform inference
        Classifications res = predictor.predict(text);
        System.out.println(res);
    }

    // Make sure to close the model and predictor when done to release resources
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
