import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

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

		return "O Jogador  \n" + printDoTabuleiro(playerMatrix)+  "\n O oponente\n "+ printDoTabuleiro(opponentMatrix);


	}

	private static String printDoTabuleiro(char[][] valor){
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
			if(i!= (valor.length-1) ){
				tab += "\n";
			}
		}
		return tab;
	}

	public void manualPlayAt(int linha, int coluna) {

		if(linha>= opponentMatrix.length || coluna >= opponentMatrix.length|| linha< 0 || coluna< 0) {
			System.out.println("Invalid command or coordinate...");
			return;
		}
		char verificador = opponentMatrix[linha][coluna];

		if (verificador == ' ') {
			opponentMatrix[linha][coluna] = '•';
			System.out.println("Acertou na Água");
		}
		else if(verificador >= '1' && verificador <= '5'){
			opponentMatrix[linha][coluna] = 'X';
			System.out.println("Acertou em Algum BARCO do tipo : "+ nomeNavio(verificador));
		}else{
			System.out.println("Já foi usado, tente  novamente!!");
			return;
		}
		vezdoComputador();
	}
		private  void vezdoComputador(){

			int linha;
			int coluna;
			do{
				 linha= ((int)( Math.random()* playerMatrix.length));
				 coluna = ((int)( Math.random()*  playerMatrix[0].length));
			}while (playerMatrix[linha][coluna]=='X'|| playerMatrix[linha][coluna]=='•');
			char verificador2= playerMatrix[linha][coluna];
			if (verificador2 == ' '){
				playerMatrix[linha][coluna] = '•';
				System.out.println("Computador:Acertou na Água");
			}
			else if(verificador2 >= '1' && verificador2 <= '5'){
				playerMatrix[linha][coluna] = 'X';
				System.out.println("Computador: Acertou em Algum BARCO do tipo : "+ nomeNavio(verificador2));
			}
	}
	public void randomPlay() {

		int linha;
		int coluna;
		do{
			linha= ((int) (Math.random()* opponentMatrix.length));
			coluna= ((int) (Math.random()* opponentMatrix[0].length));

		}while(opponentMatrix[linha][coluna]== 'X'|| opponentMatrix[linha][coluna]== '•');

		manualPlayAt(linha,coluna);
	}


	public boolean isOver() {
		return (playerWon()||opponentWon());

	}

	private static boolean aindaExistenavio( char[][] jogo){
		for(int i=0; i< jogo.length; i++){
			for(int j=0; j< jogo[i].length; j++){
				if(jogo[i][j]=='1'||jogo[i][j]=='2'||jogo[i][j]=='3'||jogo[i][j]=='4'||jogo[i][j]=='5' ){
					return true;
				}
			}
		}

		return false;
	}

	public boolean playerWon() {

		return !aindaExistenavio(opponentMatrix);
	}

	public boolean opponentWon() {

		return !aindaExistenavio(playerMatrix);
	}

	public void loadFrom(String filename) {
		if(filename==null || filename.isEmpty()){
			filename= "lastGame.txt";

		}
		try(Scanner scan = new Scanner(new File(filename))){

			for(int i= 0; i< playerMatrix.length; i++){
				String linha= scan.nextLine();
				for(int j=0; j< playerMatrix[0].length; j++){
					if(j< linha.length()){
						playerMatrix[i][j]= linha.charAt(j);
					}else{
						playerMatrix[i][j]= WATER_CHAR;
					}

				}
			}

			for(int i= 0; i< opponentMatrix.length; i++){
				String linha= scan.nextLine();
				for(int j=0; j< opponentMatrix[0].length; j++){
					if(j< linha.length()){
						opponentMatrix[i][j]= linha.charAt(j);
					}else{
						opponentMatrix[i][j]= WATER_CHAR;
					}

				}
			}
		}catch (FileNotFoundException e){
			System.out.println("Erro a carregar ficheiro: "+ e.getMessage());

		}
	}
	public Game(String file){
		playerMatrix= new char[10][10];
		opponentMatrix= new char[10][10];
		loadFrom(file);
	}

	public void save(String filename) {

		if(filename== null || filename.isEmpty()){
			filename= "lastGame.txt";
		}

		try(PrintWriter escreverfile= new PrintWriter (new File(filename))){

			for(int i=0; i< playerMatrix.length; i++){
				for(int j=0; j< playerMatrix[0].length; j++){
					escreverfile.print(playerMatrix[i][j]);
				}
				escreverfile.print("\n");
			}
			for(int i=0; i< opponentMatrix.length; i++){
				for(int j=0; j< opponentMatrix[0].length; j++){
					escreverfile.print(opponentMatrix[i][j]);
				}
				escreverfile.print("\n");
			}
		}catch (FileNotFoundException e) {
			System.out.println( "Erro em guardar ficheiro:"+ e.getMessage());
        }

	}

	public Game createNewGame() {
		char[][] playermatrix01= tabuleiroVazio();
		colocarTodososnavios(playermatrix01);

		char[][] opponentmatrix01= tabuleiroVazio();
		colocarTodososnavios(opponentmatrix01);
		return new Game(playermatrix01,opponentmatrix01);
	}
	public void novoJogo(){
		Game m= createNewGame();
		playerMatrix= m.getPlayerMatrix();
		opponentMatrix= m.getOpponentMatrix();
	}


	private  static boolean aindadentroDotabuleiro(int linha, int coluna, char[][] tab){
	if(linha>= tab.length || coluna >= tab[0].length|| linha< 0 || coluna< 0){
		return false;
	}
	return true;
}
	private static boolean areaLivre(char[][] matrix, int linha, int coluna){


		for(int i=-1; i<=1; i++){
			for(int j=-1; j<= 1; j++){
					 int li= linha+i;
					 int col= coluna+j;
					 if (aindadentroDotabuleiro(li,col,matrix) && matrix[li][col]!= WATER_CHAR){
						 return false;
					 }
			}
		}
		return true;
	}
	private static boolean podeCaberonavio(char[][] matrix, int linha, int coluna, int tamanho, boolean horizontal){
		for(int k=0; k< tamanho; k++){
			int li;
			int col;
			if(horizontal){
				li=linha;
				col= coluna+k;
			}else{
				li= linha+k;
				col= coluna;
			}
			if(!aindadentroDotabuleiro(li,col,matrix) || !areaLivre(matrix,li,col)){
				return false;
			}

		}
		return true;
	}
	private static void colocarNavio(char[][] matrix, int linha, int coluna, int tamanho, boolean horizontal, char simbolo){
		for(int k=0; k< tamanho; k++) {
			int li;
			int col;
			if (horizontal) {
				li = linha;
				col = coluna + k;
			} else {
				li = linha + k;
				col = coluna;
			}
			matrix[li][col] = simbolo;
		}

	}
	private static void colocarnavioAleatoriamente(char [][] matirx, int tamanho, char simbolo){
		int linha;
		int coluna;
		boolean horizontal;
		do{
			linha = (int)(Math.random()* matirx.length);
			coluna= (int)(Math.random()*matirx[0].length);
			horizontal= (Math.random()< 0.5);
		}while(!podeCaberonavio(matirx,linha,coluna,tamanho,horizontal));
		colocarNavio(matirx,linha,coluna,tamanho,horizontal, simbolo);
	}

	private static void colocarPortaavioes(char [][] matrix){
		int linha, coluna;
		int  linhaBraco=0;
		int colunabraco=0;
		boolean barradeitada;
		 boolean ladopositivo;
		do{
				 linha= (int)(Math.random() * matrix.length );
				 coluna= (int)(Math.random()* matrix[0].length);
				barradeitada= (Math.random()< 0.5);
				ladopositivo= (Math.random()< 0.5);

				if(barradeitada){
					colunabraco = coluna+1;
					if(ladopositivo==true){
						linhaBraco= linha+1;
					}else{
						linhaBraco=linha -2;
					}

				}else{
					linhaBraco= linha +1;
					if(ladopositivo==true){
						colunabraco= coluna+1;
					}else{
						colunabraco=coluna -2;
					}
				}

		}while(!podeCaberonavio(matrix,linha, coluna,3,barradeitada) ||  !podeCaberonavio(matrix,linhaBraco, colunabraco,2,!barradeitada));

		colocarNavio(matrix, linha, coluna,3,barradeitada,'5');
		colocarNavio(matrix, linhaBraco, colunabraco, 2, !barradeitada, '5');

	}
	private static void colocarTodososnavios(char[][] matrix){
		colocarPortaavioes(matrix);
		colocarnavioAleatoriamente(matrix,4,'4');
		colocarnavioAleatoriamente(matrix, 3,'3');
		for(int j=0; j<2;j++){
			colocarnavioAleatoriamente(matrix,2,'2');
		}
		for(int i=0; i< 4; i++){
			colocarnavioAleatoriamente(matrix, 1,'1');
		}

	}

	private static char[][] tabuleiroVazio(){
		char[][] m= new char[10][10];

		for(int i=0; i< m.length; i++){
			for(int j=0; j< m[i].length; j++){
				m[i][j]= Game.WATER_CHAR;
			}
		}
		return m;
	}

		private static String nomeNavio(char c){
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



