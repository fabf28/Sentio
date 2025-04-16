package emotion;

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

/**
 * Class that implements a BERT NLP model to predict a sentiment score when given a text
 *
 * @author Rumeza Fatima, Subomi Ibitowa, Favour Iheanyichukwu
 * @date 16/4/25
 * @tutorial T12
 */
public class Sentiment {

    private static ZooModel<String, Classifications> model;
    private static Predictor<String, Classifications> predictor;

    /**
     * Function to load the model to djl library
     * @throws ModelNotFoundException
     * @throws MalformedModelException
     * @throws IOException
     */
    private static void loadSentimentModel() throws ModelNotFoundException, MalformedModelException, IOException {
        Criteria<String, Classifications> criteria =
                Criteria.builder()
                        .setTypes(String.class, Classifications.class)
                        .optModelUrls("djl://ai.djl.huggingface.pytorch/nlptown/bert-base-multilingual-uncased-sentiment")
                        .optEngine("PyTorch")
                        .optTranslatorFactory(new TextClassificationTranslatorFactory())
                        .optProgress(new ProgressBar())
                        .build();
        model = criteria.loadModel();
        predictor = model.newPredictor();
    }

    /**
     * Function that generates a sentiment score given a message
     * @param text
     * @return score
     * @throws IOException
     * @throws ModelException
     * @throws TranslateException
     */
    public static double getSentiment(String text) throws IOException, ModelException, TranslateException {
        loadSentimentModel();

        Classifications res = predictor.predict(text);

        // this model out puts star ratings and confidence levels based on proboalities
        // retrive the star class with the greatest probability
        String rating = res.best().getClassName();
        int stars = Integer.parseInt(rating.substring(0, 1));
        double confidence = res.best().getProbability();

        double baseScore;
        switch (stars) {
            case 1: // very negative
                baseScore = 1.0;
                break;
            case 2: // negative
                baseScore = 3.0;
                break;
            case 3: // neutral
                baseScore = 5.0;
                break;
            case 4: // positive
                baseScore = 7.0;
                break;
            case 5: // pery positive
                baseScore = 9.0;
                break;
            default:
                baseScore = 5.0; // default to neutral
        }

        // adjust score based on probability level
        // higher level score should move towards extremes (0-1) range between each base rating
        // Lower confidence moves score towards neutral
        double confidenceAdjustment = (confidence - 0.5) * 2.0; // subtract 0.5 to center to score around 0 and add it to the base score
        double finalScore = baseScore + confidenceAdjustment;

        finalScore = Math.max(0.0, Math.min(10.0, finalScore));


        return Math.round(finalScore * 10.0) / 10.0; // round to 1 decimal place for simplicity
    }

    // clean up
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
