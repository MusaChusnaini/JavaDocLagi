package tugastema;

public class NormalDialogue extends Dialogue {
    Character character;
    public NormalDialogue(String dialogue,Character character, int jumpTo) {
        super(dialogue, jumpTo);
        this.character = character;
    }

    public NormalDialogue(String dialogue,Character character) {
        super(dialogue);
        this.character = character;
    }
}
