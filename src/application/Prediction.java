package application;

public class Prediction {

    private String itemType;        // e.g. "Mobile"
    private float confidenceScore;  // e.g. 0.94

    public Prediction() {}

    // Displays result in your TitledPane
    public String getResult() {
        return "Predicted Item: " + itemType + "\n"
             + "Confidence: " + String.format("%.1f", confidenceScore * 100) + "%";
    }

    // Getters
    public String getItemType() { return itemType; }
    public float getConfidenceScore() { return confidenceScore; }

    // Setters
    public void setItemType(String t) { this.itemType = t; }
    public void setConfidenceScore(float s) { this.confidenceScore = s; }
}
  