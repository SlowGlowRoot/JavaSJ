import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;

public class BlockMovingByKeyFrame extends JFrame {
	private JLabel stateHopping; // public class의 private 변수 지정
	
	public BlockMovingByKeyFrame() {
		setTitle("24012547 서희근");
		setSize(360, 400);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		Container c = getContentPane();
		c.add(new JLabel(" 상하좌우 키로 블록을 이동시킬 수 있습니다. | 서희근"), BorderLayout.NORTH);
		stateHopping = new JLabel(" 클릭으로 벽 생성 및 H키로 뛰어넘기 | 현재 상태 : Non-Hopping ");
		MyPanel gridPanel = new MyPanel(stateHopping);
		c.add(gridPanel, BorderLayout.CENTER);
		c.add(stateHopping, BorderLayout.SOUTH);
		
		setVisible(true);
		gridPanel.setFocusable(true);
	}
	
	static class MyPanel extends JPanel {
		private final static int ROWS = 5, COLS = 5;
		private JButton [][] btns = new JButton [ROWS][COLS]; // JPanel 대신 Jbutton으로 지정
		private int curROW = 2, curCOL = 2;
		private final static Color BLOCKCOLOR = Color.BLUE;
		private final static Color LINECOLOR = Color.PINK;
		private final static Color BASECOLOR = Color.WHITE; // isActive[][] = true인 경우의 색깔
		private final static Color DISABLEDCOLOR = Color.GRAY; // isActive[][] = false인 경우의 색깔
		private final boolean [][] isActive = new boolean [ROWS][COLS]; // 벽의 상태 (true면 enabled, false면 disabled) 지정
		private boolean isHopping = false; // Hopping 상태 지정
		private JLabel stateHopping; // 퍼블릭 클래스에서 인수로 받은 stateHopping을 연결하기 위한 변수
		
		public MyPanel(JLabel stateHopping) {
			this.stateHopping = stateHopping; // 인수로 받은 stateHopping을 MyPanel의 변수 this.stateHopping으로
			setLayout(new GridLayout(5, 5, 1, 1));
			setBackground(LINECOLOR);
			
			MouseAdapter activeClicked = new MouseAdapter() { // 마우스어댑터 activeClicked를 추가
				@Override
				public void mouseClicked(MouseEvent e) { // 마우스가 클릭되었을 때
					JButton btn = (JButton)e.getSource(); // 클릭한 그 버튼을 변수 btn으로
					
					if (btn == btns[curROW][curCOL]) { // 현재 선택된 블록을 클릭한 경우
						MyPanel.this.requestFocusInWindow(); // gridPanel로 포커스 잡고
						return; // 리턴 (MouseAdapter 매서드 종료)
					}
					
					for (int i = 0; i < ROWS; i++) {
						for (int j = 0; j < COLS; j++) {
							if (btn == btns[i][j]) { // 내가 클릭한 버튼을 찾고
								isActive[i][j] = !isActive[i][j]; // 그 버튼의 isActive 값을 변경 (T->F, F->T)
								btn.setBackground( isActive[i][j] ? BASECOLOR : DISABLEDCOLOR ); // isActive 값에 따라 색깔 변경
								MyPanel.this.requestFocusInWindow(); // gridPanel로 포커스 잡고
								return; // 리턴
							}
						}
					}
				}
			};
			
			for (int i = 0; i < btns.length; i++) {
				for (int j = 0; j < btns[i].length; j++) {
					btns[i][j] = new JButton();
					btns[i][j].setOpaque(true);
					btns[i][j].setBackground(BASECOLOR);
					isActive[i][j] = true; // isActive 값은 true로 초기화
					add(btns[i][j]);
					btns[i][j].addMouseListener(activeClicked); // 마우스어탭터 activeClicked를 각 btns[i][j]에 추가 (5x5이므로 총 25개)
				}
			}
			
			btns[curROW][curCOL].setBackground(BLOCKCOLOR);
			
			this.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent e) {
					int key = e.getKeyCode();
					
					if (key == KeyEvent.VK_H) { // 입력받은 키가 'H'면
						isHopping = !isHopping; // Hopping 상태 변경 (T->F, F->T)
						stateHopping.setText(" 클릭으로 벽 생성 및 H키로 뛰어넘기 | 현재 상태 : " + (isHopping ? "Hopping " : "Non-Hopping "));
						// 그에 따른 텍스트라벨(stateHopping)의 텍스트 변경
						return; // 리턴 (KeyAdapter 매서드 종료)
					}
					
					int moveROW = 0;
					int moveCOL = 0;
					
					switch(key) {
						case KeyEvent.VK_UP:
							moveROW = -1; break;
						case KeyEvent.VK_DOWN:
							moveROW = 1; break;
						case KeyEvent.VK_LEFT:
							moveCOL = -1; break;
						case KeyEvent.VK_RIGHT:
							moveCOL = 1; break;
						default:
							return;
					}
					
					int nextROW = curROW;
					int nextCOL = curCOL; // 초기 (nextROW, nextCOL) 값 = 현재 선택된 블록 위치 (curROW, curCOL)
					
					while (true) {
						nextROW = (nextROW + moveROW + ROWS) % ROWS;
						nextCOL = (nextCOL + moveCOL + COLS) % COLS; // 다음 위치 (nextROW, nextCOL) 갱신
							// "+ ROWS(COLS)"의 이유 : (0, 0)에서 ← 이동 시 (0, -1) << 음수 인덱스(오류)
							// "% ROWS(COLS)"의 이유 : (0, 4)에서 → 이동 시 (0, 5) << 인덱스 오버(오류)
						
						if (curROW == nextROW && curCOL == nextCOL) {
							return; // Hopping 시 다음으로 지정된 위치가 현재 위치랑 똑같으면 리턴
						}
						if (isActive[nextROW][nextCOL]) {
							break; // 도착한 위치(nextROW, nextCOL)이 벽이면 while문 반복, 아니면 while문 빠져나옴
						}
						if (!isHopping) { // Hopping 상태면 while문 반복
							return; // 아니면 return
						}
					}
					
					btns[curROW][curCOL].setBackground(BASECOLOR); // 과거에 선택된 위치의 블록 색깔을 BASECOLOR로 변경
					curROW = nextROW;
					curCOL = nextCOL; // 현재 위치 (curROW, curCOL) 갱신
					btns[curROW][curCOL].setBackground(BLOCKCOLOR); // 현재 위치의 블록 색깔을 BLOCKCOLOR로 변경
					((Component)e.getSource()).repaint();
				}
			});
		}
		
		private int getArrayIndex(int x, int y) { // 메서드는 있는데 딱히 쓸데가 없군요
			return COLS*y + x; // 5x5 gridPanel에서 가능범위 0~24 | ex) (3, 2)면 17번째 인덱스
		}
	}
	
	public static void main(String[] args) {
		new BlockMovingByKeyFrame();
	}
}
