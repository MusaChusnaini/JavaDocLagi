package tugastema;

import java.util.ArrayList;
import java.util.Scanner;

public class DialogSystemPreRefactor {

    public static void main(String[] args) {


        class DialogueManager{
            public ArrayList<Dialog> dialogArrayList = new ArrayList<>();
            public void AddDialogue(String name, String dialogString){
                Dialog dialog = new Dialog(name,dialogString);
                dialogArrayList.add(dialog);

            }
            public void ShowDialogue(int index){
                Dialog cDialogue = new Dialog(dialogArrayList.get(index).name,dialogArrayList.get(index).dialogue);
                System.out.print( cDialogue.name+ " : "+cDialogue.dialogue);
            }

            class Choice{
                public String dialogAnswer;
                public int jumpTo;

                public Choice(String dialogAnswer, int jumpTo) {
                    this.dialogAnswer = dialogAnswer;
                    this.jumpTo = jumpTo;
                }
            }


            class Dialog{
                public String name, dialogue;
                public int jumpTo;
                public Dialog(String name, String dialogue) {
                    this.name = name;
                    this.dialogue = dialogue;
                }
                /***
                 * Dialogue Class
                 * @param  name Nama Pembicara
                 * @param dialogue DialoguePembicara
                 **/
                public Dialog(String name, String dialogue,int jumpTo) {
                    this.name = name;
                    this.dialogue = dialogue;
                    this.jumpTo = jumpTo;
                }
            }
        }

        int indexDialogue = 0;
        DialogueManager dialogueManager = new DialogueManager();
        Scanner myScanner = new Scanner(System.in);

        // inisialisasi isi chat
        dialogueManager.AddDialogue("Kaoruko","Akhirnya kita bertemu.");
        dialogueManager.AddDialogue("Kaoruko","Rintarou-kun.");
        dialogueManager.AddDialogue("Rintaro","Waguri-san..?");
        dialogueManager.AddDialogue("Narator","Dan mereka pun hidup bahagia selamanya.");


        do {
            dialogueManager.ShowDialogue(indexDialogue);
            myScanner.nextLine();
            indexDialogue++;

        }while (indexDialogue < dialogueManager.dialogArrayList.size());


    }
}
