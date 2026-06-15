import processing.core.PApplet;
import processing.core.PImage;

public class Game extends PApplet {
	Cactus cactus1, cactus2;
	TRex trex;
	
	public void setup() {
		size(800, 400);
		
		cactus1 = new Cactus(this, "../assets/cactus1.png", 900, 150);
		cactus2 = new Cactus(this, "../assets/cactus1.png", 550, 150);
		trex = new TRex(this, "../assets/t_rex_running1.png", 150, 155);
	}
	
	public void draw() {
		screenset();
		cactus1.act();
		cactus2.act();
		trex.draw();
		if(trex.istrexground() == false) {
			trex.updatePosition();
		}
	}
	
	public void screenset() {
		background(200);
		line(0, 200, 800, 200);
	}
	
	public void keyReleased() {
		if(key == ' ') {
			if(trex.istrexground()) {
			trex.startJump(10);
			}
		}
	}
}
