public class Main {

	public static void main(String[] args) {
		Game jogo = new Game();
		GameController gameController = new GameController(jogo);
		
		Window window = new Window("Battleship game");
		System.out.println(jogo);
		jogo.manualPlayAt(0,0);
		//jogo.manualPlayAt(3,1);
		//jogo.manualPlayAt(3,2);
		//jogo.manualPlayAt(10,-1);
		//System.out.println(jogo);
		while(jogo.isOver()!= true){
			jogo.randomPlay();
			System.out.println(jogo);
		}
		System.out.println("Será que ganhei?" + jogo.playerWon());
		System.out.println("Será que o computador ganhou? "+ jogo.opponentWon());


		System.out.println(jogo);

		IO.println("\nCommands: (A1-J10, random, new, save, load, exit): \n");
		
		String command;
		do {
			window.show(gameController.getImage());
			command = IO.readln("input command or coordinate: ");
			gameController.commandHandler(command);
		} while(!jogo.isOver() && !"exit".equalsIgnoreCase(command));
		
		System.exit(0);
	}
	
}