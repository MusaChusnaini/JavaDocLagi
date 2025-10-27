package tugastema;

public class Dialogue {
    public String dialogue;
    public int jumpTo = -1;

    public Dialogue(String dialogue, int jumpTo) {
        this.dialogue = dialogue;
        this.jumpTo = jumpTo;
    }

    public Dialogue(String dialogue) {
        this.dialogue = dialogue;
    }

}