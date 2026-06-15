import processing.core.PApplet;
import processing.core.PImage;

public class Cactus {
	// Fields
	public PImage img;
	private PApplet screen;
	int x, y, speed;
	
	// Constructor
	public Cactus(PApplet w, String filename, int x, int y) {
		this.x = x;
		this.y = y;
		img = w.loadImage("../assets/cactus1.png");
		// this.speed = startingSpeed;
		this.screen = w;
		this.speed = 7;
		
	}

	public void act() {
		draw();
		moveLeft(speed);
		if(iscactusoff()) {
			resetp();
		}
	}
	
	public void draw() {
		screen.image(img, x, y);
	}

	public void moveLeft(int speedL) {
		x = x - speed;
	}
	public void moveRight(int speedR) {
		x = x + speed;
	}
	
	public void setPosition(int newX, int newY) {
		this.x  = newX;
		this.y = newY;
	}
	
	public boolean iscactusoff() {
		if(x < -20) {
			return true;
		}
		return false;
	}
	
	public void resetp() {
			this.x = ((int)(Math.random()*400+800)); 
		}
	
	public double getX() {
		return(x);
	}
	
	public double getY() {
		return(y);
	}
	
	public int getimgwid() {
		return img.width;
	}

	public int getimgheight() {
		return img.height;
	}
}
