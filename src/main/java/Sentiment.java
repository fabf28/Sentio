//// code
//
//import ai.djl.MalformedModelException;
//import ai.djl.ModelException;
//import ai.djl.huggingface.translator.TextClassificationTranslatorFactory;
//import ai.djl.inference.Predictor;
//import ai.djl.modality.Classifications;
//import ai.djl.repository.zoo.Criteria;
//import ai.djl.repository.zoo.ModelNotFoundException;
//import ai.djl.repository.zoo.ZooModel;
//import ai.djl.training.util.ProgressBar;
//import ai.djl.translate.TranslateException;
//
//import java.io.IOException;
//
//public class Sentiment {
//
//    private static ZooModel<String, Classifications> model;
//    private static Predictor<String, Classifications> predictor;
//
//    public static void loadSentimentModel() throws ModelNotFoundException, MalformedModelException, IOException {
//        Criteria<String, Classifications> criteria =
//                Criteria.builder()
//                        .setTypes(String.class, Classifications.class)
//                        .optModelUrls("djl://ai.djl.huggingface.pytorch/distilbert-base-uncased-finetuned-sst-2-english")
//                        .optEngine("PyTorch")
//                        .optTranslatorFactory(new TextClassificationTranslatorFactory())
//                        .optProgress(new ProgressBar())
//                        .build();
//        model = criteria.loadModel();
//        predictor = model.newPredictor();
//
//    }
//
//    public static float getSentiment(String text) throws IOException, ModelException, TranslateException {
//
//        Criteria<String, Classifications> criteria =
//                Criteria.builder()
//                        .setTypes(String.class, Classifications.class)
//                        .optModelUrls("djl://ai.djl.huggingface.pytorch/distilbert-base-uncased-finetuned-sst-2-english")
//                        .optEngine("PyTorch")
//                        .optTranslatorFactory(new TextClassificationTranslatorFactory())
//                        .optProgress(new ProgressBar())
//                        .build();
//        model = criteria.loadModel();
//        predictor = model.newPredictor();
//
//
//        Classifications res = predictor.predict(text);
//
//        int input_start = 0;
//        int input_end = 1;
//
//        // get the probability from classification object
//        double negPb = res.get("NEGATIVE").getProbability();
//        double posPb = res.get("POSITIVE").getProbability();
//
//        // subtract opposing polarity
//        double input = Math.max(negPb, posPb) - Math.min(negPb, posPb);
//
//
//        int output_start = input == (negPb - posPb) ? 0 : 6;
//        int output_end = input == (negPb - posPb) ? 5 : 10;
//
//        // code from https://stackoverflow.com/questions/5731863/mapping-a-numeric-range-onto-another
//        // map to scale of 1-10
//        float slope = (float) (output_end - output_start) / (input_end - input_start);
//        float output = (float) (output_start + slope * (input - input_start));
//
//        return output;
//    }
//
//
//    // Make sure to close the model and predictor when done to release resources
//    // clean up hook to optimize run time - so model file is loaded every time
//    static {
//        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
//            if (predictor != null) {
//                predictor.close();
//            }
//            if (model != null) {
//                model.close();
//            }
//        }));
//    }
//}
