package enums;

public enum GUIState {
    MAIN("mainPane"),
    WELLNESS("wellnessPane"),
    LOG("logPane"),
    JOURNAL("journalPane");

    private final String paneId;

    GUIState(String paneId) {
        this.paneId = paneId;
    }

    public String getPaneId() {
        return paneId;
    }
} 