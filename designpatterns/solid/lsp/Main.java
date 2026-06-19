package com.cts.designpatterns.solid.lsp;

public class Main {

	public static void main(String[] args) {

		Bird sparrow = new Sparrow();
		sparrow.fly();

		Bird penguin = new Penguin();
		penguin.fly();

	}

}
