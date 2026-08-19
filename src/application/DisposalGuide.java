package application;

public class DisposalGuide {
    private String toxicityLevel;
    private String recycleMethod;
    private String impactLevel;

    public DisposalGuide(String itemType) {
        switch(itemType.toLowerCase()) {
            case "battery":
            case "pcb":
                toxicityLevel = "High";
                recycleMethod = "Send to certified e-waste recycling center";
                impactLevel = "Severe environmental damage if not recycled";
                break;
            case "mobile":
            case "television":
            case "printer":
            case "microwave":
            case "monitor":
                toxicityLevel = "Medium";
                recycleMethod = "Component recovery and metal extraction";
                impactLevel = "Moderate environmental pollution";
                break;
            case "washing machine":
            case "keyboard":
            case "mouse":
            case "player":
            case "laptop":
                toxicityLevel = "Low";
                recycleMethod = "Plastic and metal separation recycling";
                impactLevel = "Low environmental impact";
                break;
            default:
                toxicityLevel = "Unknown";
                recycleMethod = "Consult recycling authority";
                impactLevel = "Unknown";
        }
    }

    public String getRecommendation() {
        return "Toxicity Level: " + toxicityLevel +
               "\nRecycle Method: " + recycleMethod +
               "\nImpact Level: " + impactLevel;
    }

    public String getToxicityLevel() { return toxicityLevel; }
    public String getRecycleMethod() { return recycleMethod; }
    public String getImpactLevel() { return impactLevel; }
}