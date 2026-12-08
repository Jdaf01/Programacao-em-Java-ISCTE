import java.nio.charset.StandardCharsets;

public class GameController implements GameControllerRM<ColorImage> {

	private Game game;
	private static final int SQUARE_SIZE= 40;

	public GameController(Game game) {
		this.game= game;
	}

	public ColorImage getImage() {

		ColorImage tabplayer= desenhar_o_tabuleiro_2(game.getPlayerMatrix());
		ColorImage tabopponent= desenhar_o_tabuleiro_2(escondermatriz(game.getOpponentMatrix()));

		int espaço= SQUARE_SIZE;

		ColorImage img= new ColorImage((tabplayer.getWidth()*2)+espaço, tabplayer.getHeight(), new Color(255,255,255));

		anexarimagem(tabplayer, img, 0,0);
		anexarimagem(tabopponent,img, tabopponent.getWidth()+ espaço,0 );
		return img;
		//ColorImage img = new ColorImage(300,100, new  Color(255,255,255));
		//anexarimagem(desenhar_quadrado_da_matrix2(cordosnavios('X'), "X",new Color(255,255,255)),img, 0,0  );
		//(anexarimagem( desenhar_quadrado_da_matrix2(new Color(255, 0, 0),  "O", new Color(255,255,255)), img, 100,40);

		//return desenhar_quadrado_da_matrix2(new Color(0, 100, 255), 'X', new Color(255, 255, 255));
	}

	private static  ColorImage desenhar_o_tabuleiro_2(char[][] matrix){
		int tab= SQUARE_SIZE;
		ColorImage img = new ColorImage((11*tab), (11*tab), new Color(255,255,255));
		for(int i=0; i< matrix.length; i++){
			for(int j=0; j< matrix[i].length; j++){
			char	c= matrix[i][j];
				anexarimagem(desenhar_quadrado_da_matrix2(cordosnavios(c), ""+c, new Color(240,10,90)), img,(j+1)*tab, (i+1)*tab);
			}
		}
		for(int j=0; j< 10; j++){
			anexarimagem(desenhar_quadrado_da_matrix2(new Color(0,0,0), (((char) ( 'A' + j)) + " "), new Color(255,255,255)),img, (j+1)*tab,0);
		}

		for(int i=1; i<11; i++){
		anexarimagem(desenhar_quadrado_da_matrix2(new Color(0,0,0), (((i)) + " "), new Color(255,255,255)), img, 0, i*tab);
		}
		return img;
	}
	private static void anexarimagem(ColorImage imagem1, ColorImage imagem2, int x0, int y0){
		for(int x=0; x< imagem1.getWidth(); x++){
			for(int y=0;y< imagem1.getHeight(); y++){
				imagem2.setColor(x0+x, y0+y,imagem1.getColor(x,y));
			}
		}
	}

	private static char[][] escondermatriz(char[][] opmatrix){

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

	private static Color cordosnavios(char c){

		if(c == Game.WATER_CHAR){
			return 	new Color(150,200,255);
		}else if( c== Game.MISS_CHAR){
			 return new Color(0,0,150);
		} else if(c== Game.HIT_CHAR){
			return  new Color(255,0,0);
		}else{
			return new Color(128,128,128);
		}

	}
	private static ColorImage desenhar_quadrado_da_matrix2(Color cor, String frase, Color cor_do_texto){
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
			//Implementar o gradar no fim
		}else if(cmd.equalsIgnoreCase("Save")){
			////Implementar o gradar no fim
		}else if(cmd.equalsIgnoreCase("load")){
			//Implementar o gradar no fim
		}else if(cmd.equalsIgnoreCase("New")){
			//Implementar o gradar no fim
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
