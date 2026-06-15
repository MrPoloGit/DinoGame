import processing.core.PApplet;
import processing.core.PImage;

public class TRex {
	// Fields
	private final static float GRAVTIY = -0.4f;
	float x, y, yspeed;
	public PImage img;
	private PApplet screen;
	
	// Constructor
	public TRex(PApplet w, String filename, float x, float y) {
		
		this.x = x;
		this.y = y;
		img = w.loadImage("../assets/t_rex_running1.png");
		// this.speed = startingSpeed;
		this.screen = w;
		this.yspeed = 0;
		
	}
	
	public void act() {
		draw();
		if(!istrexground()) {
			updatePosition();
		}
	}

	public void draw() {
		screen.image(img, x, y);
	}
	
	public void startJump(float upspeed) {
		yspeed = upspeed;
		y = y + yspeed;
		System.out.println("l ");
	}
	
	public void updatePosition(){
		
		yspeed = yspeed + GRAVTIY;
		y = y + yspeed;
		
		System.out.println(y + "     " + yspeed);
	}
	
	
	public void setPosition(int newX, int newY) {
		this.x  = newX;
		this.y = newY;
	}
	
	
	public double getX() {
		return(x);
	}
	
	public double getY() {
		return(y);
	}
	
	public boolean istrexground() {
		if(y>=150) {
			return true;
			
		}
		return false;
	}
}
