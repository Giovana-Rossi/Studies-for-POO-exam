package br.edu.ifsp;

import br.edu.ifsp.game.Game;
import br.edu.ifsp.game.Player;

public class Principal {
    public static void main(String[] args) {
        Player player1 = new Player("João");
        Player player2 = new Player("Maria");

        Game game = new Game(player1,player2);

        while(!game.isDone())
            game.play();

        System.out.println("Partida encerrada");
    }
}
