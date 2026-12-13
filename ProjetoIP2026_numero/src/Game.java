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

		if(linha>= opponentMatrix.length || coluna >= opponentMatrix.length|| linha< 0 || coluna< 0) {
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
			System.out.println("Já foi usado, tente  novamente!!");
			return;
		}
		vezdocomputador();
	}
		private  void vezdocomputador(){

			int linha;
			int coluna;
			do{
				 linha= ((int)( Math.random()*  10));
				 coluna = ((int)( Math.random()*  10));
			}while (playerMatrix[linha][coluna]=='X'|| playerMatrix[linha][coluna]=='•');
			char verificador2= playerMatrix[linha][coluna];
			if (verificador2 == ' '){
				playerMatrix[linha][coluna] = '•';
				System.out.println("Computador:Acertou na Água");
			}
			else if(verificador2 >= '1' && verificador2 <= '5'){
				playerMatrix[linha][coluna] = 'X';
				System.out.println("Computador: Acertou em Algum BARCO do tipo : "+ nomenavio(verificador2));
			}
	}
	public void randomPlay() {

		int linha;
		int coluna;
		do{
			linha= ((int) (Math.random()* 10));
			coluna= ((int) (Math.random()* 10));

		}while(opponentMatrix[linha][coluna]== 'X'|| opponentMatrix[linha][coluna]== '•');

		manualPlayAt(linha,coluna);
	}


	public boolean isOver() {
		return (playerWon()||opponentWon());

	}

	private static boolean aindaexistenavio( char[][] jogo){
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

		return !aindaexistenavio(opponentMatrix);
	}

	public boolean opponentWon() {

		return !aindaexistenavio(playerMatrix);
	}

	public void loadFrom(String filename) {
		// TODO Por implementar
	}

	public void save(String filename) {
		// TODO Por implementar
	}

	public Game createNewGame() {
		char[][] playermatrix01= tabuleirovazio();
		colocartodososnavios(playermatrix01);

		char[][] opponentmatrix01= tabuleirovazio();
		colocartodososnavios(opponentmatrix01);
		return new Game(playermatrix01,opponentmatrix01);
	}
	public void novojogo(){
		Game m= createNewGame();
		playerMatrix= m.getPlayerMatrix();
		opponentMatrix= m.getOpponentMatrix();
	}


	private  static boolean Aindadentroodtabuleiro(int linha, int coluna, char[][] tab){
	if(linha>= tab.length || coluna >= tab[0].length|| linha< 0 || coluna< 0){
		return false;
	}
	return true;
}
	private static boolean area_livre(char[][] matrix, int linha, int coluna){


		for(int i=-1; i<=1; i++){
			for(int j=-1; j<= 1; j++){
					 int li= linha+i;
					 int col= coluna+j;
					 if (Aindadentroodtabuleiro(li,col,matrix) && matrix[li][col]!= Game.WATER_CHAR){
						 return false;
					 }
			}
		}
		return true;
	}
	private static boolean podecaberonavio(char[][] matrix, int linha, int coluna, int tamanho, boolean horizontal){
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
			if(!Aindadentroodtabuleiro(li,col,matrix) || !area_livre(matrix,li,col)){
				return false;
			}

		}
		return true;
	}
	private static void colocaronavio(char[][] matrix, int linha, int coluna, int tamanho, boolean horizontal, char simbolo){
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
	private static void colocarnavioaleatoriamente(char [][] matirx, int tamanho, char simbolo){
		int linha;
		int coluna;
		boolean horizontal;

		do{
			linha = (int)(Math.random()* matirx.length);
			coluna= (int)(Math.random()*matirx[0].length);
			horizontal= (Math.random()< 0.5);
		}while(!podecaberonavio(matirx,linha,coluna,tamanho,horizontal));
		colocaronavio(matirx,linha,coluna,tamanho,horizontal, simbolo);

	}
	private static void colocarportaaviões(char [][] matrix){
		int linha, coluna;
		int  linhaBraco=0;
		int colunabraco=0;
		boolean barradeitada, ladopositivo;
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

		}while(!podecaberonavio(matrix,linha, coluna,3,barradeitada) ||  !podecaberonavio(matrix,linhaBraco, colunabraco,2,!barradeitada));

		colocaronavio(matrix, linha, coluna,3,barradeitada,'5');
		colocaronavio(matrix, linhaBraco, colunabraco, 2, !barradeitada, '5');

	}
	private static void colocartodososnavios(char[][] matrix){
		colocarportaaviões(matrix);
		colocarnavioaleatoriamente(matrix,4,'4');
		colocarnavioaleatoriamente(matrix, 3,'3');
		for(int j=0; j<2;j++){
			colocarnavioaleatoriamente(matrix,2,'2');
		}
		for(int i=0; i< 4; i++){
			colocarnavioaleatoriamente(matrix, 1,'1');
		}

	}

	private static char[][] tabuleirovazio(){
		char[][] m= new char[10][10];

		for(int i=0; i< m.length; i++){
			for(int j=0; j< m[i].length; j++){
				m[i][j]= Game.WATER_CHAR;
			}
		}
		return m;
	}

		private static String nomenavio(char c){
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



