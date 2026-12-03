public class Game implements GameRM<Game> {

	public final static char WATER_CHAR = ' ';
	public final static char HIT_CHAR = 'X';
	public final static char MISS_CHAR = '•';

	private char[][] playerMatrix;
	private char[][] opponentMatrix;


	public Game(){
		this.playerMatrix= copyMatrix(Params.DEFAULT_PLAYER_MATRIX);
		this.opponentMatrix= copyMatrix(Params.DEFAULT_OPPONENT_MATRIX);
	}
	public Game(char[][] player, char[][] opponent){
		this.playerMatrix=copyMatrix(player);
		this.opponentMatrix=copyMatrix(opponent);
	}

	public char[][] getPlayerMatrix() {

		return copyMatrix(playerMatrix);
	}

	public char[][] getOpponentMatrix() {

		return copyMatrix(opponentMatrix);
	}
	private static char[][] copyMatrix(char[][] matrixacopiar){
		char[][] matrixcop = new char[matrixacopiar.length][matrixacopiar[0].length];
		for(int i=0; i< matrixacopiar.length; i++){
			for(int j=0; j< matrixacopiar[i].length; j++){

				matrixcop[i][j]= matrixacopiar[i][j];
			}
		}
		return matrixcop;

	}

	public String toString() {

		return "O Jogador  \n" + Copydotabuleiro(playerMatrix)+  "\n O oponente\n "+ Copydotabuleiro(opponentMatrix);


	}

	private static String Copydotabuleiro(char[][] valor){
		String tab = " ";
		tab+= "  ";
		for(int i =0; i< valor.length; i++){
			tab+= ((char) ( 'A' + i)) + " ";
		}
		tab+= "\n";
		for(int i=0; i< valor.length; i++){
			if (i+1< 10){
				tab+= " " + (i+1) + "|";
			}else{
				tab+= (i+1)+ "|";
			}
			for (int j=0; j< valor[i].length; j++){
				tab+=  valor[i][j] + "|";
			}
			if(i!=9){
				tab += "\n";
			}

		}
		return tab;

	}

	public void manualPlayAt(int linha, int coluna) {

		if(linha> opponentMatrix.length || coluna > opponentMatrix.length|| linha< 0 || coluna< 0) {
			System.out.println("ERRO, COORDENADAS INVÁLIDAS!!");
			return;
		}
		char verificador = opponentMatrix[linha][coluna];


		if (verificador == ' ') {
			opponentMatrix[linha][coluna] = '•';
			System.out.println("Acertou na Água");

		}
		else if(verificador >= '1' && verificador <= '5'){
			opponentMatrix[linha][coluna] = 'X';
			System.out.println("Acertou em Algum BARCO do tipo : "+ nomenavio(verificador));
		}else{
			System.out.println("Já foi usado!");
		}

	}

	public void randomPlay() {
		// TODO Por implementar
	}


	public boolean isOver() {
		// TODO Por implementar
		return false;
	}

	public boolean playerWon() {
		// TODO Por implementar
		return false;
	}

	public boolean opponentWon() {
		// TODO Por implementar
		return false;
	}

	public void loadFrom(String filename) {
		// TODO Por implementar
	}

	public void save(String filename) {
		// TODO Por implementar
	}

	public Game createNewGame() {
		// TODO Por implementar
		return null;
	}
		private static String nomenavio (char c){
			String c1= "";
			if (c== '1'){
				c1=("Submarino");
			} else if (c == '2') {
				c1=("2 canos");
			}else if( c== '3'){
				c1=("3 canos");
			}else if(c == '4'){
				c1=("4 canos");
			}else if (c== '5'){
				c1=("Porta aviões");
			}else{
				c1=("Navio desconhecido!!");
			}
			return c1;
			}




		 }


