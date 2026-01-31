package CombinationLock;
import java.util.Scanner;

//moj nacin na poinakov nacin ja sfativ deka prvicno
/**
public class CombinationLock {
    int a,b,c;
    private int combo;
    public CombinationLock(int a, int b, int c){
        this.a = a;
        this.b = b;
        this.c = c;

        this.combo = a + c + b;
    }

    public void changeCombo(int guess, int newCombo){
        if (guess == this.combo){
            this.combo = newCombo;
        }
    }

    public Boolean open(int guess){
        return (guess == this.combo);
    }
}
**/

public class CombinationLock {
    private int combo;
   // private boolean isOpen;

    public CombinationLock(int combo){
        this.combo = combo;
    }

    public Boolean open(int guess){
        return (guess == this.combo);
    }

    public void changeCombo(int guess, int newCombo){
        if (guess == this.combo){
            this.combo = newCombo;
        }
    }

}

// ili kako na finki :

/**
 public class CombinationLock {
 private int combination;
 private boolean isOpen;
 public CombinationLock(int combination) {
 this.combination = combination;
 this.isOpen = false;
 }
 public boolean open(int combination) {
 this.isOpen = (this.combination == combination);
 return this.isOpen;
 }
 public boolean changeCombo(int oldCombination, int newCombination) {
 boolean isCorrect = (this.combination == oldCombination);
 if (isCorrect) {
 this.combination = newCombination;
 }
 return isCorrect;
 }
 public boolean isOpen() {
 return isOpen;
 }
 }
 **/