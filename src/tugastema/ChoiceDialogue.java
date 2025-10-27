package tugastema;

import java.util.ArrayList;

public class ChoiceDialogue extends Dialogue {

    private ArrayList<String> dialogueChoices = new ArrayList<>();

    public ChoiceDialogue(String dialogue, int jumpTo) {
        super(dialogue, jumpTo);
    }

    public ChoiceDialogue(String dialogue) {
        super(dialogue);
    }
}