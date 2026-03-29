package br.edu.ifsp.game;

import br.edu.ifsp.deck.Card;

public class Player {
    private final String name;
    private int score;
    private Card[] cards;


    public Player(String name){
        this.name = name;
    }


    public void setCards(Card[] cards){
        this.cards = cards;
    }

    public Card chooseCard(){
        for (int i=0; i< cards.length;i++){
            if(cards[i] != null){
                Card choosenCard = cards[i];
                cards[i] = null;
                return choosenCard;
            }
        }
        return null;
    }

    public void incrementScore(){
        this.score++;
    }

    public int getScore() {
        return score;
    }
    public String getName() {
        return name;
    }
}