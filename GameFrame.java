package Snake;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.KeyStroke;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
public class GameFrame extends JFrame{
	private static final Color MENU_DEFAULT_BG = Color.black;
	private static final Color MENU_DEFAULT_FG = Color.white;
	private static final Color MENU_DEFAULT_BORDER = Color.darkGray;
	private static final Color MENU_SELECTED_BG = Color.green;
	private static final Color MENU_SELECTED_FG = Color.black;
	private static final Color MENU_SELECTED_BORDER = Color.green;

	GameFrame(){
		showStartMenu();
		this.setTitle("Snake");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(true);
		this.pack();
		this.setVisible(true);
		this.setLocationRelativeTo(null);
	}

	void showStartMenu() {
		JPanel root = new JPanel(new BorderLayout());
		root.setPreferredSize(new Dimension(GamePanel.SCREEN_WIDTH, GamePanel.SCREEN_HEIGHT));
		root.setBackground(Color.black);

		JLabel title = new JLabel("Snake", SwingConstants.CENTER);
		title.setForeground(Color.green);
		title.setFont(new Font("Ink Free", Font.BOLD, 72));
		title.setBorder(BorderFactory.createEmptyBorder(40, 0, 20, 0));

		JPanel center = new JPanel();
		center.setBackground(Color.black);
		center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

		JButton playButton = new JButton("Play");
		playButton.setAlignmentX(CENTER_ALIGNMENT);
		playButton.setFocusable(false);
		playButton.setFont(new Font("Ink Free", Font.BOLD, 32));
		styleMenuButton(playButton, false);

		JButton exitButton = new JButton("Exit");
		exitButton.setAlignmentX(CENTER_ALIGNMENT);
		exitButton.setFocusable(false);
		exitButton.setFont(new Font("Ink Free", Font.BOLD, 28));
		styleMenuButton(exitButton, false);

		JLabel help = new JLabel("Use arrow keys to move", SwingConstants.CENTER);
		help.setForeground(Color.white);
		help.setFont(new Font("Ink Free", Font.PLAIN, 24));
		help.setAlignmentX(CENTER_ALIGNMENT);

		playButton.addActionListener(e -> startGame());
		exitButton.addActionListener(e -> System.exit(0));

		JButton[] menuButtons = {playButton, exitButton};
		int[] selectedIndex = {0};
		applyMenuSelection(menuButtons, selectedIndex[0]);

		for (int i = 0; i < menuButtons.length; i++) {
			final int index = i;
			menuButtons[i].addMouseListener(new MouseAdapter() {
				@Override
				public void mouseEntered(MouseEvent e) {
					selectedIndex[0] = index;
					applyMenuSelection(menuButtons, selectedIndex[0]);
				}
			});
		}

		InputMap inputMap = root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		ActionMap actionMap = root.getActionMap();

		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), "menuUp");
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0), "menuUp");
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0), "menuDown");
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0), "menuDown");
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "menuSelect");
		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), "menuSelect");

		actionMap.put("menuUp", new AbstractAction() {
			private static final long serialVersionUID = 1L;

			@Override
			public void actionPerformed(java.awt.event.ActionEvent e) {
				selectedIndex[0] = (selectedIndex[0] - 1 + menuButtons.length) % menuButtons.length;
				applyMenuSelection(menuButtons, selectedIndex[0]);
			}
		});

		actionMap.put("menuDown", new AbstractAction() {
			private static final long serialVersionUID = 1L;

			@Override
			public void actionPerformed(java.awt.event.ActionEvent e) {
				selectedIndex[0] = (selectedIndex[0] + 1) % menuButtons.length;
				applyMenuSelection(menuButtons, selectedIndex[0]);
			}
		});

		actionMap.put("menuSelect", new AbstractAction() {
			private static final long serialVersionUID = 1L;

			@Override
			public void actionPerformed(java.awt.event.ActionEvent e) {
				menuButtons[selectedIndex[0]].doClick();
			}
		});

		center.add(Box.createVerticalGlue());
		center.add(playButton);
		center.add(Box.createRigidArea(new Dimension(0, 20)));
		center.add(exitButton);
		center.add(Box.createRigidArea(new Dimension(0, 30)));
		center.add(help);
		center.add(Box.createVerticalGlue());

		root.add(title, BorderLayout.NORTH);
		root.add(center, BorderLayout.CENTER);

		setContentPane(root);
		SwingUtilities.invokeLater(root::requestFocusInWindow);
	}

	private void applyMenuSelection(JButton[] buttons, int selectedIndex) {
		for (int i = 0; i < buttons.length; i++) {
			styleMenuButton(buttons[i], i == selectedIndex);
		}
	}

	private void styleMenuButton(JButton button, boolean selected) {
		button.setOpaque(true);
		button.setContentAreaFilled(true);
		button.setBorderPainted(true);
		if (selected) {
			button.setBackground(MENU_SELECTED_BG);
			button.setForeground(MENU_SELECTED_FG);
			button.setBorder(BorderFactory.createLineBorder(MENU_SELECTED_BORDER, 2));
		} else {
			button.setBackground(MENU_DEFAULT_BG);
			button.setForeground(MENU_DEFAULT_FG);
			button.setBorder(BorderFactory.createLineBorder(MENU_DEFAULT_BORDER, 2));
		}
	}

	private void startGame() {
		GamePanel gamePanel = new GamePanel();
		boolean wasMaximized = (getExtendedState() & JFrame.MAXIMIZED_BOTH) == JFrame.MAXIMIZED_BOTH;
		setContentPane(gamePanel);
		revalidate();
		repaint();
		if (!wasMaximized) {
			pack();
			setLocationRelativeTo(null);
		} else {
			setExtendedState(getExtendedState() | JFrame.MAXIMIZED_BOTH);
		}
		SwingUtilities.invokeLater(gamePanel::requestFocusInWindow);
	}
}
