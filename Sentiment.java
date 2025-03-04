import edu.stanford.nlp.pipeline.*;

import java.util.*;

// example use case for sentiment
public class Sentiment {
    public static void main(String[] args) {
        Properties props = new Properties();
        props.setProperty("annotators", "tokenize, pos, parse, sentiment");
        StanfordCoreNLP pipeline = new StanfordCoreNLP(props);

        // Input text
        String text = "I'm super sad I love my love but hate this earth but love everything";

        // Create CoreDocument  - this will transform the input into a format where we can annotate it
        CoreDocument doc = new CoreDocument(text);

        // Annotate the document with the pipeline - Coredocument allows us to perform functions like tokenization, parsing, etc
        pipeline.annotate(doc);

        // Iterate through sentences and retrieve sentiment
        for (CoreSentence sentence : doc.sentences()) {
            String sentiment = sentence.sentiment();
            System.out.println("Sentiment: " + sentiment);
        }


    }

}

