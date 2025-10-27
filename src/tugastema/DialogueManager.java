package tugastema;

import java.util.ArrayList;
import java.util.Scanner;


public class DialogueManager{
    private ArrayList<Dialogue> dialogues = new ArrayList<>();
    public int currentIndex;



    public DialogueManager(ArrayList<Dialogue> dialogues){
        this.dialogues = dialogues;
    }
    public void AddNormalDialogue(Character character,String script){
        Dialogue dialogue = new NormalDialogue(script,character);
        dialogues.add(dialogue);
    }

    public void ReceiveInput(Scanner myScanner){
        myScanner.nextLine();
        currentIndex++;
    }

    public void ShowDialogue(){
        if(dialogues.get(currentIndex) instanceof NormalDialogue){
            System.out.print(((NormalDialogue) dialogues.get(currentIndex)).character.characterName + " : "+
                    ((NormalDialogue) dialogues.get(currentIndex)).dialogue);
        }else if(dialogues.get(currentIndex) instanceof ChoiceDialogue){
            //dialogues.get(currentIndex).
        }
    }
}