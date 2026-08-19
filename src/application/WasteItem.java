package application;

public class WasteItem {
    private String itemType;
    private String hazardLevel;

    public WasteItem(String itemType) {
        this.itemType = itemType;
        this.hazardLevel = determineHazardLevel(itemType);
    }

    private String determineHazardLevel(String itemType) {
        switch(itemType.toLowerCase()) {
            case "battery":
            case "pcb":
                return "High";
            case "mobile":
            case "television":
            case "printer":
            case "microwave":
            case "monitor":
                return "Medium";
            case "washing machine":
            case "keyboard":
            case "mouse":
            case "player":
            case "laptop":
                return "Low";
            default:
                return "Unknown";
        }
    }

    public String getItemDetails() {
        return "Item Type: " + itemType + "\nHazard Level: " + hazardLevel;
    }

    public String getItemType() { return itemType; }
    public String getHazardLevel() { return hazardLevel; }
}