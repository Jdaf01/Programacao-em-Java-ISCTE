import java.nio.charset.StandardCharsets;

public class GameController implements GameControllerRM<ColorImage> {

	private Game game;
	private static final int SQUARE_SIZE= 40;

	public GameController(Game game) {
		this.game= game;
	}

	public ColorImage getImage() {

		ColorImage tabplayer= desenharTabuleiro(game.getPlayerMatrix());
		ColorImage tabopponent= desenharTabuleiro(esconderMatriz(game.getOpponentMatrix()));

		int espaco= SQUARE_SIZE;

		ColorImage img= new ColorImage((tabplayer.getWidth()*2)+espaco, tabplayer.getHeight(), new Color(255,255,255));

		anexarImagem(tabplayer, img, 0,0);
		anexarImagem(tabopponent,img, tabopponent.getWidth()+ espaco,0 );
		return img;

	}

	private static  ColorImage desenharTabuleiro(char[][] matrix){
		int tab= SQUARE_SIZE;
		ColorImage img = new ColorImage((11*tab), (11*tab), new Color(255,255,255));
		for(int i=0; i< matrix.length; i++){
			for(int j=0; j< matrix[i].length; j++){
			char	c= matrix[i][j];
				anexarImagem(desenharPecasdamatrix(cordosNavios(c), ""+c, new Color(240,10,90)), img,(j+1)*tab, (i+1)*tab);
			}
		}
		for(int j=0; j< 10; j++){
			anexarImagem(desenharPecasdamatrix(new Color(0,0,0), (((char) ( 'A' + j)) + " "), new Color(73,207,230)),img, (j+1)*tab,0);
		}

		for(int i=1; i<11; i++){
		anexarImagem(desenharPecasdamatrix(new Color(0,0,0), (((i)) + " "), new Color(73,207,230)), img, 0, i*tab);
		}
		return img;
	}
	private static void anexarImagem(ColorImage imagemA, ColorImage imagemB, int x0, int y0){
		for(int x=0; x< imagemA.getWidth(); x++){
			for(int y=0;y< imagemA.getHeight(); y++){
				imagemB.setColor(x0+x, y0+y,imagemA.getColor(x,y));
			}
		}
	}

	private static char[][] esconderMatriz(char[][] opmatrix){

		for(int i=0; i< opmatrix.length;i++){
			for (int j=0; j< opmatrix[i].length; j++){
				char c =  opmatrix[i][j];
				if(c>='1' && c<='5'){
					opmatrix[i][j]= Game.WATER_CHAR;
				}
			}
		}
		return opmatrix;
	}

	private static Color cordosNavios(char c){

		if(c == Game.WATER_CHAR){
			return 	new Color(150,200,255);
		}else if( c== Game.MISS_CHAR){
			 return new Color(0,0,150);
		} else if(c== Game.HIT_CHAR){
			return  new Color(150,19,21);
		}else{
			return new Color(128,128,128);
		}

	}
	private static ColorImage desenharPecasdamatrix(Color cor, String frase, Color cor_do_texto){
		ColorImage novacor = new ColorImage(SQUARE_SIZE,SQUARE_SIZE,cor);

		novacor.drawCenteredText((SQUARE_SIZE/2),(SQUARE_SIZE/2),frase,30,cor_do_texto);
		return  novacor;
	}

	public void commandHandler(String cmd) {
		//Basicamente o cmd.trim() devolve a string mais sem espaços
		cmd=cmd.trim();
		if(cmd.equalsIgnoreCase("RANDOM")|| cmd.isEmpty()){
		game.randomPlay();
		}else if(cmd.equalsIgnoreCase("exit")){
			game.save("lastGame.txt");

		}else if(cmd.toLowerCase().startsWith("save")){
			String valor= cmd.substring(4).trim();
			game.save(valor);
		}else if(cmd.toLowerCase().startsWith("load")){
			String valor= cmd.substring(4).trim();
			game.loadFrom(valor);

		}else if(cmd.equalsIgnoreCase("New")){
			game.novoJogo();

		}else {
			int coluna=0;
			int linha=0;
			cmd= cmd.toUpperCase();
			 coluna= cmd.charAt(0) -'A';
			if(cmd.length()==3 && cmd.endsWith("10")){
				 linha = 9;
			}else if(cmd.length()==2){
				  linha =cmd.charAt(1) - '1';
			}else {
				System.out.println("A posição da coluna é invalida");
				System.out.println("Invalid command or coordinate...");
				return;
			}
			game.manualPlayAt(linha , coluna);
		}
		System.out.println(game);
	}
}
