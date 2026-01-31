package PlayingCard;
import java.util.ArrayList;

public class PlayingCard{
    String boja;
    String rang;

    public PlayingCard(String boja, String rang){
        this.boja = boja;
        this.rang = rang;
    }

    @Override
    public String toString() {
        return boja + " " + rang;
    }

}

class Deck{
    ArrayList<PlayingCard> list;
    public Deck(ArrayList<PlayingCard> list) {
        this.list = list;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (PlayingCard card : list) {
            sb.append(card.toString()).append("\n");
        }
        return sb.toString();
    }


    public void Shuffle(){
        ArrayList<PlayingCard> list1 = new ArrayList<>(13);
        ArrayList<PlayingCard> list2 = new ArrayList<>(13);
        ArrayList<PlayingCard> list3 = new ArrayList<>(13);
        ArrayList<PlayingCard> list4 = new ArrayList<>(13);

        list1 = new ArrayList<>(list.subList(0, 13));
        list2 = new ArrayList<>(list.subList(13, 26));
        list3 = new ArrayList<>(list.subList(26, 39));
        list4 = new ArrayList<>(list.subList(39, 52));

        list.clear();;

        for (int i = 0; i < 13; i++) {
            list.add(list1.get(i));
            list.add(list2.get(i));
            list.add(list3.get(i));
            list.add(list4.get(i));
        }

    }

    public PlayingCard dealCard(){
        PlayingCard c = list.getLast();
        list.removeLast();
        return c;
    }

    public static void main(String[] args) {

        ArrayList<PlayingCard> list = new ArrayList<>(52);

        for (int i = 1; i <= 13; i++) {
            PlayingCard card = null;
            if (i<=10){
                 card = new PlayingCard("karo", String.valueOf(i));
                 list.add(card);
            }
            else{
                if (i == 11){
                     card = new PlayingCard("karo", "J");
                }
                if (i == 12){
                     card = new PlayingCard("karo", "Q");
                }
                if (i == 13){
                     card = new PlayingCard("karo", "K");
                }
                list.add(card);
            }
        }

        for (int i = 1; i <= 13; i++) {
            PlayingCard card = null;
            if (i<=10){
                 card = new PlayingCard("srce", String.valueOf(i));
                list.add(card);
            }
            else{
                if (i == 11){
                     card = new PlayingCard("srce", "J");
                }
                if (i == 12){
                     card = new PlayingCard("srce", "Q");
                }
                if (i == 13){
                     card = new PlayingCard("srce", "K");
                }
                list.add(card);
            }
        }

        for (int i = 1; i <= 13; i++) {
            PlayingCard card = null;
            if (i<=10){
                 card = new PlayingCard("detelinka", String.valueOf(i));
                list.add(card);
            }
            else{
                if (i == 11){
                     card = new PlayingCard("detelinka", "J");
                }
                if (i == 12){
                     card = new PlayingCard("detelinka", "Q");
                }
                if (i == 13){
                     card = new PlayingCard("detelinka", "K");
                }
                list.add(card);
            }
        }

        for (int i = 1; i <= 13; i++) {
            PlayingCard card = null;
            if (i<=10){
                 card = new PlayingCard("list", String.valueOf(i));
                list.add(card);
            }
            else{
                if (i == 11){
                     card = new PlayingCard("list", "J");
                }
                if (i == 12){
                     card = new PlayingCard("list", "Q");
                }
                if (i == 13){
                     card = new PlayingCard("list", "K");
                }
                list.add(card);
            }
        }

        Deck deck = new Deck(list);


        System.out.println(deck.toString());
        deck.Shuffle();
        System.out.println(deck);
        PlayingCard c = deck.dealCard();
        System.out.println(c);
    }
}

class MultipleDeck{
    ArrayList <Deck> decks = new ArrayList<>();
    public MultipleDeck(ArrayList<Deck> decks){
        this.decks = decks;
    }
}
