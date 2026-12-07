import java.nio.charset.StandardCharsets;

public class GameController implements GameControllerRM<ColorImage> {

	private Game game;
	private static final int SQUARE_SIZE= 40;

	public GameController(Game game) {
		this.game= game;
	}

	public ColorImage getImage() {
		// TODO Por implementar
	/*	ColorImage img = new ColorImage(300, 300, new Color(0, 255, 0));
		img.drawCenteredText(150, 75, "ISCTE-IUL", 18, new Color(0, 0, 0));
		img.drawCenteredText(150, 125, "Introdução à Programação", 18, new Color(0, 0, 0));
		img.drawCenteredText(150, 175, "2026/2027", 18, new Color(0, 0, 0));
		img.drawCenteredText(150, 250, "getImage() por completar...", 18, new Color(255, 0, 0));
		return img;*/
		return desenhar_quadrado_da_matrix2(new Color(0, 100, 255), 'X', new Color(255, 255, 255));
	}

	private static void anexarimagem(ColorImage imagem1, ColorImage imagem2, int x0, int y0){
		for(int x=0; x< imagem1.getWidth(); x++){
			for(int y=0;y< imagem1.getHeight(); y++ ){
				imagem2.setColor(x0+x, y0+y, imagem1.getColor(x,y));
			}
		}
	}

	private static ColorImage desenhar_quadrado_da_matrix2(Color cor, char c, Color cor_do_texto){
		ColorImage novacor = new ColorImage(SQUARE_SIZE,SQUARE_SIZE, cor);
		String s1= ""+c;
		novacor.drawCenteredText((SQUARE_SIZE/2),(SQUARE_SIZE/2),s1,30,cor_do_texto);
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
