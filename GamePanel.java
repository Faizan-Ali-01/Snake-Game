package Snake;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Random;
import javax.swing.JPanel;

public class GamePanel extends JPanel implements ActionListener {

	private static final long serialVersionUID = 1L;
	static final int SCREEN_WIDTH = 600;
	static final int SCREEN_HEIGHT = 600;
	static final int UNIT_SIZE = 25;
	static final int GAME_UNITS = (SCREEN_WIDTH*SCREEN_HEIGHT)/UNIT_SIZE;
	static final int DELAY = 80;
	
	final int x[] = new int [GAME_UNITS];
	final int y[] = new int [GAME_UNITS];
	
	 int bodyparts = 6;
	 int applesEaten;
	 int appleX;
	 int appleY;
	 char direction = 'R';
	 boolean running = false;
	 boolean paused = false;
	 Timer timer;
	 Random random;
	 
	GamePanel(){
		random = new Random();
		this.setPreferredSize(new Dimension(SCREEN_WIDTH,SCREEN_HEIGHT));
		this.setBackground(Color.black);
		this.setFocusable(true);
		this.addKeyListener(new MyKeyAdapter());
		startGame();
	}
	public void startGame() {
		resetState();
		newApple();
		running = true;
		paused = false;
		timer = new Timer(DELAY,this);
		timer.start();
	}

	private void resetState() {
		bodyparts = 6;
		applesEaten = 0;
		direction = 'R';
		for (int i = 0; i < GAME_UNITS; i++) {
			x[i] = 0;
			y[i] = 0;
		}
	}
	public void paintComponent(Graphics g) {	
		super.paintComponent(g);
		draw(g);
	}
	public void draw(Graphics g) {
		int boardWidth = getBoardWidth();
		int boardHeight = getBoardHeight();
		if (appleX >= boardWidth || appleY >= boardHeight) {
			newApple();
		}
		if(running) {
		for(int i=0;i<=boardWidth/UNIT_SIZE;i++) {
			g.drawLine(i*UNIT_SIZE, 0, i*UNIT_SIZE, boardHeight);
		}
		for(int i=0;i<=boardHeight/UNIT_SIZE;i++) {
			g.drawLine(0, i*UNIT_SIZE, boardWidth, i*UNIT_SIZE);
		}
		drawBorder(g, boardWidth, boardHeight);
		g.setColor(Color.red);
		g.fillOval(appleX, appleY, UNIT_SIZE,UNIT_SIZE);
		
		for(int i=0;i<bodyparts;i++) {
			if(i==0) {
				g.setColor(Color.green);
				g.fillRect(x[i],y[i],UNIT_SIZE,UNIT_SIZE);
			}
			else {
				g.setColor(new Color(random.nextInt(255),random.nextInt(255),random.nextInt(255)));
				g.fillRect(x[i],y[i],UNIT_SIZE,UNIT_SIZE);
			}
		}
		g.setColor(Color.red);
		g.setFont(new Font("Ink Free",Font.BOLD,40));
		FontMetrics metrics = getFontMetrics(g.getFont());
		String scoreText = "Score: " + applesEaten;
		g.drawString(scoreText,(boardWidth - metrics.stringWidth(scoreText))/2 ,g.getFont().getSize());
		if (paused) {
			drawPausedText(g, boardWidth, boardHeight);
		}
	}else {
		drawBorder(g, boardWidth, boardHeight);
		gameOver(g, boardWidth, boardHeight);
	}
}

	private void drawPausedText(Graphics g, int boardWidth, int boardHeight) {
		g.setColor(Color.green);
		g.setFont(new Font("Ink Free", Font.BOLD, 75));
		FontMetrics metrics = getFontMetrics(g.getFont());
		g.drawString("PAUSED", (boardWidth - metrics.stringWidth("PAUSED")) / 2, boardHeight / 2);
	}

	private void drawBorder(Graphics g, int boardWidth, int boardHeight) {
		Graphics2D g2d = (Graphics2D) g;
		g2d.setColor(Color.green);
		g2d.setStroke(new BasicStroke(4));
		g2d.drawRect(0, 0, boardWidth - 1, boardHeight - 1);
	}

	private int getBoardWidth() {
		int width = (getWidth() / UNIT_SIZE) * UNIT_SIZE;
		return width > 0 ? width : SCREEN_WIDTH;
	}

	private int getBoardHeight() {
		int height = (getHeight() / UNIT_SIZE) * UNIT_SIZE;
		return height > 0 ? height : SCREEN_HEIGHT;
	}
	
	public  void  newApple() {
		int xUnits = Math.max(1, getBoardWidth() / UNIT_SIZE);
		int yUnits = Math.max(1, getBoardHeight() / UNIT_SIZE);
		appleX = random.nextInt(xUnits) * UNIT_SIZE;
		appleY = random.nextInt(yUnits) * UNIT_SIZE;
	}
	public void move() {
		for(int i=bodyparts;i>0;i-- ) {
			x[i]=x[i-1];
			y[i]=y[i-1];
		}
		switch(direction) {
		case 'U':
			y[0]=y[0]-UNIT_SIZE;
			break;
		case 'D':
			y[0]=y[0]+UNIT_SIZE;
			break;
		case 'L':
			x[0]=x[0]-UNIT_SIZE;
			break;
		case 'R':
			x[0]=x[0]+UNIT_SIZE;
			break;
		}
	}
	public void checkApple() {
		if((x[0]==appleX) && (y[0]==appleY )){
			bodyparts++;
			applesEaten++;
			newApple();
		}
	}
	public void checkCollisions() {
		//checks if head collides with body
		for(int i = bodyparts; i > 0; i--) {
			if((x[0]==x[i])&&(y[0]==y[i])){
				running= false;
			}
		}
		//checks if head touch left border
		if(x[0]<0) {
			running = false;
		}
		
		if(x[0] >= getBoardWidth()) {
			running = false;
		}
		//checks if head touch TOP border
		if(y[0]<0) {
			running = false;
		}
		//checks if head touches bottom border
		if(y[0] >= getBoardHeight()) {
			running = false;
		}
		if(!running) {
			timer.stop();
		}
		
	}
	public void gameOver(Graphics g, int boardWidth, int boardHeight) {
		//Game over Text
		g.setColor(Color.green);
		g.setFont(new Font("Ink Free",Font.BOLD,75));
		FontMetrics metrics1 = getFontMetrics(g.getFont());
		g.drawString("GAME OVER",(boardWidth - metrics1.stringWidth("GAME OVER"))/2 ,(boardHeight)/2);
		
		g.setColor(Color.red);
		g.setFont(new Font("Ink Free",Font.BOLD,40));
		FontMetrics metrics2 = getFontMetrics(g.getFont());
		String scoreText = "Score: " + applesEaten;
		g.drawString(scoreText,(boardWidth - metrics2.stringWidth(scoreText))/2 ,g.getFont().getSize());

		g.setColor(Color.white);
		g.setFont(new Font("Ink Free", Font.BOLD, 26));
		FontMetrics actionMetrics = getFontMetrics(g.getFont());
		String actionText = "Press R to Restart   |   Press M for Main Menu";
		g.drawString(actionText, (boardWidth - actionMetrics.stringWidth(actionText)) / 2, (boardHeight / 2) + 50);
	}

	private void restartGame() {
		resetState();
		newApple();
		running = true;
		paused = false;
		if (timer != null && !timer.isRunning()) {
			timer.start();
		}
		repaint();
	}

	private void goToMainMenu() {
		if (timer != null) {
			timer.stop();
		}
		Window window = SwingUtilities.getWindowAncestor(this);
		if (window instanceof GameFrame) {
			GameFrame frame = (GameFrame) window;
			frame.showStartMenu();
			frame.revalidate();
			frame.repaint();
		}
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(running && !paused) {
			move();
			checkApple();
			checkCollisions();
		}
		repaint();
		
	}
	public class MyKeyAdapter extends KeyAdapter{
		@Override
		public void keyPressed(KeyEvent e) {
			switch(e.getKeyCode()) {
			case KeyEvent.VK_ESCAPE:
				if (running) {
					paused = !paused;
					repaint();
				}
				break;
			case KeyEvent.VK_R:
				if (!running) {
					restartGame();
				}
				break;
			case KeyEvent.VK_M:
				if (!running) {
					goToMainMenu();
				}
				break;
			case KeyEvent.VK_LEFT:
				if(running && !paused && direction !='R') {
					direction ='L'; 
				}
				break;
			case KeyEvent.VK_RIGHT:
				if(running && !paused && direction !='L') {
					direction ='R'; 
				}
				break;
			case KeyEvent.VK_UP:
				if(running && !paused && direction !='D') {
					direction ='U'; 
				}
				break;
			case KeyEvent.VK_DOWN:
				if(running && !paused && direction !='U') {
					direction ='D'; 
				}
				break;
			default:
				break;
			}
		}
	}
}
