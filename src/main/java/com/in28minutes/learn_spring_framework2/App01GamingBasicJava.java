package com.in28minutes.learn_spring_framework2;

import com.in28minutes.learn_spring_framework2.game.GameRunner;
import com.in28minutes.learn_spring_framework2.game.MarioGame;
import com.in28minutes.learn_spring_framework2.game.PacmanGame;
import com.in28minutes.learn_spring_framework2.game.superContraGame;
import com.in28minutes.learn_spring_framework2.java.Pacman;

public class App01GamingBasicJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//var game = new MarioGame();
		//var game = new superContraGame();
		var game = new PacmanGame(); //1: Object Creation
		var gameRunner = new GameRunner(game); //2: Object Creation + Wiring of Dependencies
		gameRunner.run();
	}
}