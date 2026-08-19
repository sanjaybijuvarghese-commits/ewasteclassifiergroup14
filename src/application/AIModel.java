package application;

import java.io.*;

public class AIModel {
    String modelName;
    float accuracy;

    AIModel() {}

    public Prediction classifyImage(String imagePath) {

        Prediction pred = new Prediction();

        try {
            ProcessBuilder pb = new ProcessBuilder(
                "python", "predict_model.py", imagePath, modelName
            );
            pb.redirectErrorStream(true);
            pb.directory(new File("C:\\Users\\user\\Downloads\\EWASTESYSTEM\\EWASTESYSTEM\\EWASTESYSTEM"));
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
            );

            String itemType   = reader.readLine();
            String confidence = reader.readLine();

            if (itemType != null && confidence != null) {
                pred.setItemType(itemType.trim());
                pred.setConfidenceScore(Float.parseFloat(confidence.trim()));
                this.accuracy = pred.getConfidenceScore();
            } else {
                pred.setItemType("Could not classify");
                pred.setConfidenceScore(0.0f);
            }

            process.waitFor();

        } catch (Exception e) {
            System.err.println("Model error: " + e.getMessage());
            pred.setItemType("Error");
            pred.setConfidenceScore(0.0f);
        }

        return pred;
    }
}
 

 