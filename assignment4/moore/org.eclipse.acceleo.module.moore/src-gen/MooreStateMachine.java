package pt.ipp.isep.mescc.ramde.moore.demo;
public class MooreStateMachine {

    // --- Maps ---
    private java.util.Map<String, String> stateOutputs = new java.util.HashMap<>();
    private java.util.Map<String, String> transitions = new java.util.HashMap<>(); // key = "state:event", value = target state

    // --- Current State ---
    private String currentState;

    // --- Constructor ---
    public MooreStateMachine() {
        System.out.println("Initializing MooreStateMachine...");

        // Initialize state → output mappings
        stateOutputs.put("LightOff", "BrightnessOff");

        stateOutputs.put("Light On - Dimmed", "BrightnessLow");

        stateOutputs.put("Light On - Medium", "BrightnessMedium");

        stateOutputs.put("Light On - Bright", "BrightnessHigh");

        // Initialize transitions (state,event) → target
        transitions.put("LightOff:On_pressed", "Light On - Dimmed");

        transitions.put("Light On - Dimmed:On_pressed", "Light On - Medium");

        transitions.put("Light On - Medium:On_pressed", "Light On - Bright");

        transitions.put("Light On - Dimmed:Off_pressed", "LightOff");

        transitions.put("Light On - Medium:Off_pressed", "LightOff");

        transitions.put("Light On - Bright:Off_pressed", "LightOff");

        transitions.put("Light On - Bright:On_pressed", "Light On - Dimmed");

        // Initialize to the initial state
        currentState = "LightOff";
        System.out.println("Initial state: " + currentState + " (Output: " + stateOutputs.get(currentState) + ")");
    }

    // --- Event Methods ---
    public void On_pressed() {
        handleEvent("On_pressed");
    }

    public void Off_pressed() {
        handleEvent("Off_pressed");
    }

    // --- Event Handler ---
    private void handleEvent(String event) {
        String key = currentState + ":" + event;
        System.out.println("Event triggered: " + event);
        if (transitions.containsKey(key)) {
            currentState = transitions.get(key);
            System.out.println("Transitioned to: " + currentState);
            System.out.println("Output: " + stateOutputs.get(currentState));
        } else {
            System.out.println("No transition defined for (" + currentState + ", " + event + ")");
        }
    }
}
