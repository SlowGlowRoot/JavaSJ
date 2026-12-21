import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Plate4x4Frame extends JFrame {
	
	private Color [] color = {
		Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN,
		Color.CYAN, Color.BLUE, Color.MAGENTA, Color.GRAY,
		Color.PINK, Color.LIGHT_GRAY, Color.WHITE, Color.DARK_GRAY,
		Color.BLACK, Color.ORANGE, Color.BLUE, Color.MAGENTA
	};

    public Plate4x4Frame() {
        setTitle("24012547 서희근");
        setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );

        Container c = getContentPane();
        c.setLayout(new BorderLayout()); // 보더 레이아웃으로 변경
        JPanel p = new JPanel(); // 판넬을 만들고
        p.setLayout(new GridLayout(4, 4)); // 그 판넬을 격자 레이아웃으로

        JLabel [] label = new JLabel [16]; 
        for(int i=0; i<label.length; i++) {
            label[i] = new JLabel() ;
            label[i].setOpaque(true);
            label[i].setBackground(color[i]);
            p.add(label[i]);
        }
        JButton btn = new JButton("RANDOM COLORING"); // 버튼을 새로 만들고
        c.add(p, BorderLayout.CENTER); // 판넬은 보더 레이아웃 중앙에
        c.add(btn, BorderLayout.SOUTH); // 버튼은 밑에 배치
        
        btn.addActionListener(new ActionListener() { // 버튼을 누르면
			@Override
			public void actionPerformed(ActionEvent e) {
				for (int i = 0; i < label.length; i++) { // label.[i]의 rgb 값을 랜덤으로 돌림
					int r = (int)(Math.random() * 256);
					int g = (int)(Math.random() * 256);
					int b = (int)(Math.random() * 256);
					
					label[i].setBackground(new Color(r, g, b));
				}
			}
		});
        
        setSize(300, 300);
        setVisible(true);
    }

	public static void main(String[] args) {
		new Plate4x4Frame();
	}
}
// 버튼 누를 시 4x4 격자 라벨들 랜덤 컬러링