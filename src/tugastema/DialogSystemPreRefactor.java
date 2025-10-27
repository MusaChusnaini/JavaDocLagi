package tugastema;

import java.util.ArrayList;
import java.util.Scanner;

public class DialogSystemPreRefactor {
    public static void main(String[] args) {
        ArrayList<Dialogue> dialogues = new ArrayList<>();
        DialogueManager dialogueManager = new DialogueManager(dialogues);
        Character char1 = new Character("Atma");
        Character char2 = new Character("Rusdi");

        dialogueManager.AddNormalDialogue(char1,"Assalamualaikum, minna-san.");
        dialogueManager.AddNormalDialogue(char2,"Waalaikumsalam, halo bung.");
        dialogueManager.AddNormalDialogue(char1,"Antum sudah sholat jum'at kah?");
        dialogueManager.AddNormalDialogue(char2,"Malas");
        dialogueManager.AddNormalDialogue(char1,"Hanya mengingatkan🔪");
        dialogueManager.AddNormalDialogue(char2,"Infokan masjid terdekat.");

        Scanner myScanner = new Scanner(System.in);

        do {
            dialogueManager.ShowDialogue();
            dialogueManager.ReceiveInput(myScanner);
        }while (dialogueManager.currentIndex<dialogues.size());

    }
}
