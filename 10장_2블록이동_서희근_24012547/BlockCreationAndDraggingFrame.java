import java.awt.Color;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockCreationAndDraggingFrame extends JFrame {

    public BlockCreationAndDraggingFrame() { // BlockCreationAndDraggingFrame() 생성자
        super("24012547 서희근");
        setSize(400, 400); // 창 사이즈 400x400
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 창을 닫으면 완전 종료

        MyPanel c = new MyPanel(); // 새 패널 생성
        setContentPane(c); // 새 패널 c 콘텐트페인으로 설정
        setVisible(true); // c를 화면에 보이게

        c.setFocusable(true); // c를 입력포커스 가능하게 만들고
        c.requestFocus(); // 입력포커스 하기
    }

    class MyPanel extends JPanel { // JPanel을 상속받은 클래스 MyPanel

        private MyMouse ml = new MyMouse();

        public MyPanel() { // MyPanel() 생성자
            setLayout(null); // 레이아웃 없음

            this.addKeyListener(new KeyAdapter() { // this(MyPanel)에 키 리스너 추가
                @Override // keyPressed는 추상메서드이므로 Override
                public void keyPressed(KeyEvent e) { // 키가 눌렸을 때
                	JLabel la = null; // JLabel 타입 la 선언
                	
                    if (e.getKeyChar() == 'm') { // m키가 눌러진 경우
                    	la = new JLabel() ; // la 를 새로운 JLabel 객체와 연결
                    	la.setOpaque(true); // 배경을 불투명하게
                    }
                    else if (e.getKeyChar() == 'c') { // c키가 눌러진 경우
                    	la = new CircleLabel(); // la 를 새로운 CircleLabel 객체와 연결
                    	la.setOpaque(false); // 배경을 투명하게 해서 원이 보이도록 함
                    }
                    else if (e.getKeyChar() == 'd') { // d키가 눌러진 경우
                    	if (MyPanel.this.getComponentCount() > 0) { // 컴포넌트가 존재하면
                    		MyPanel.this.remove(0); // 가장 최근에 삽입한 la(= MyPanel의 0번 컴포넌트) 삭제 
                    		MyPanel.this.repaint(); // 패널(MyPanel) 새로고침
                    	}
                    	return;
                    }
                    else {
                    	return;
                    }
                    
                    la.setSize(80, 80); // 라벨 la 크기를 (80, 80)으로 설정한다.
                	la.setLocation(100, 100); // 라벨 la 생성 위치를 (100, 100)으로 설정한다.

                	int r = (int)(Math.random() * 256);
                	int g = (int)(Math.random() * 256);
                	int b = (int)(Math.random() * 256); // rgb 랜덤 값 생성 후

                	la.setBackground(new Color(r, g, b)); // la에 배경색을 방금 랜덤 값으로 설정

                	la.addMouseListener(ml);
                	la.addMouseMotionListener(ml); // 마우스 리스너와 마우스 모션 리스너 부착

                	MyPanel.this.add(la); // 현재 패널에 레이블 부착
                	MyPanel.this.setComponentZOrder(la, 0); // 라벨 la를 가장 앞쪽으로 배치
                	MyPanel.this.repaint(); // 패널 다시 그리기
                }
            });
        }
        
        class CircleLabel extends JLabel {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                g.setColor(getBackground()); // rgb 랜덤 값(배경색)을 원에 칠할 색깔로 선정
                g.fillOval(0, 0, getWidth(), getHeight()); // (0, 0) 좌표 기준으로 높이와 넓이(80, 80)에 딱 맞는 원 색칠
            }
        }

        class MyMouse extends MouseAdapter { // 마우스리스너 MyMouse

            private Point pressedP = null;

            @Override
            public void mousePressed(MouseEvent e) {
                pressedP = e.getPoint(); // 마우스가 눌러진 위치 저장
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                Point draggedP = e.getPoint();

                int distX = draggedP.x - pressedP.x; // 마우스 드래그된 거리 x
                int distY = draggedP.y - pressedP.y; // 마우스 드래그된 거리 y

                JLabel la = (JLabel)e.getSource(); // 마우스가 드래그된 JLabel 컴포넌트

                la.setLocation(la.getX() + distX, la.getY() + distY);
                // 마우스가 드래그되는 거리만큼 la 이동
            }
        }
    }

    public static void main(String[] args) {
        new BlockCreationAndDraggingFrame();
    }
}