package br.edu.ifsp.game;

import br.edu.ifsp.deck.Card;
import br.edu.ifsp.deck.Deck;

public class Hand {
    private final Card vira;
    private Player player1;
    private Player player2;
    private Round[] rounds;
    private int currentRound;

    public Hand(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.rounds = new Round[3];
        this.currentRound = 0;

        Deck deck = new Deck();
        deck.shuffle();

        this.vira = deck.takeOne();

        player1.setCards(deck.take(3));
        player2.setCards(deck.take(3));

    }

    public void playRound(){
        if(currentRound>=3)
            return;
        Round round = new Round(player1.getName(), player1.chooseCard(),player2.getName(),player2.chooseCard(),vira);
        System.out.println(round.getWinner());
        rounds[currentRound] = round;
        currentRound++;
    }

    public boolean isDone(){
        if(currentRound<2)
            return false;
        String winner1 = rounds[0].getWinner();
        String winner2 = rounds[1].getWinner();

        boolean twoDraws = (winner1==null) && (winner2 == null);
        boolean oneToOne = (winner1!=null) && (winner2 != null) && !winner1.equals(winner2);

        return !twoDraws && !oneToOne;
    }

    public String getWinner(){
        if(!isDone())
            return null;

        String winner1 = rounds[0].getWinner();
        String winner2 = rounds[1].getWinner();
        String winner3 = null;

        if (rounds[2] != null) {
            winner3 = rounds[2].getWinner();
        }
        if (winner1 == null) {
            if (winner2 == null) return winner3;

            else return winner2;
        }
        if (winner2 != null && !winner2.equals(winner1) && winner2.equals(winner3)) {
            return winner2;
        }
        return winner1;
    }

}
