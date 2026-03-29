package br.edu.ifsp.game;

public class Game {
    private Player player1;
    private Player player2;
    private Hand[] hands;
    private int currentHandIndex;


    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.hands = new Hand[30];
        this.currentHandIndex = 0;

        this.hands[currentHandIndex] = new Hand(player1, player2);
    }

    public void play() {
        Hand currentHand = hands[currentHandIndex];

        if(currentHand.isDone()){
            String winnerName = currentHand.getWinner();

            if(winnerName != null){
                if(winnerName.equals(player1.getName()))
                    player1.incrementScore();
                else
                    player2.incrementScore();
            }

            System.out.printf("Final Score: %s %d x %s %d",
                    player1.getName(), player1.getScore(), player2.getName(), player2.getScore());

            currentHandIndex++;
            hands[currentHandIndex] = new Hand(player1,player2);

            currentHand = hands[currentHandIndex];
        }
        currentHand.playRound();
    }

    public boolean isDone(){
        return player1.getScore() >= 12 || player2.getScore()>=12;
    }

    public Player getWinner() {
        if (player1.getScore() >= 12) return player1;
        if (player2.getScore() >= 12) return player2;
        return null;
    }
}
