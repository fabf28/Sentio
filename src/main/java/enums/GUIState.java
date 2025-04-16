package enums;
/**
 * Class that handles toggling states in pane in GUI
 *
 * @author Rumeza Fatima, Subomi Ibitowa, Favour Iheanyichukwu
 * @date 16/4/25
 * @tutorial T12
 */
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