import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MoneyChangerFrame extends JFrame {
    public MoneyChangerFrame() {
        setTitle("24012547 서희근");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new MyPanel());
        setSize(300, 300);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        private int[] unit = {50000, 10000, 5000, 1000, 500, 100, 50, 10, 5, 1}; // 환산할 돈의 종류
        private String[] text = {"오만원", "만원", "오천원", "천원", "500원", "100원", "50원", "10원", "5원", "1원"};
        // 환산할 돈의 이름. 레이블로 출력됨
        private JTextField source; // 사용자로부터 금액이 입력될 텍스트 필드
        private JTextField[] tf = new JTextField[10]; // 환산된 돈의 개수가 출력될 텍스트필드

        public MyPanel() {
            setBackground(Color.YELLOW); // 패널의 배경색 설정 (노란색)
            setLayout(null); // 패널의 배치관리자 제거

            // 금액 레이블
            JLabel la = new JLabel("금액");
            la.setHorizontalAlignment(JLabel.RIGHT);
            la.setSize(50, 20);
            la.setLocation(20, 20);
            add(la); // 레이블 la를 패널에 추가하기

            // 금액을 입력하는 JTextField
            source = new JTextField(30);
            source.setSize(100, 20);
            source.setLocation(100, 20);
            add(source);

            // 계산 버튼
            JButton calcBtn = new JButton("계산");
            calcBtn.setSize(70, 20);
            calcBtn.setLocation(210, 20);
            add(calcBtn);

            // 계산된 액수별 돈의 갯수
            for (int i = 0; i < text.length; i++) {
                la = new JLabel(text[i]);
                la.setHorizontalAlignment(JLabel.RIGHT);
                la.setSize(50, 20);
                la.setLocation(50, 50 + i * 20);
                add(la);

                tf[i] = new JTextField(30);
                tf[i].setHorizontalAlignment(JTextField.CENTER);
                tf[i].setSize(70, 20);
                tf[i].setLocation(120, 50 + i * 20);
                add(tf[i]);
            }

            // 계산 버튼의 Action 리스너
            calcBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String str = source.getText(); // 텍스트 필드 source에 입력된 금액 문자열 가지고 오기

                    if (str.length() == 0) return; // 입력된 금액이 없음

                    int money = Integer.parseInt(str); // 입력된 금액 문자열 str을 정수로 변환
                    int res;

                    for (int i = 0; i < unit.length; i++) {
                        res = money / unit[i]; // unit[i]의 개수 계산
                        tf[i].setText(Integer.toString(res)); // 정수 res를 문자열로 바꾸기

                        if (res > 0)
                            money = money % unit[i]; // money 갱신
                    }
                }
            });
        }
    }

    public static void main(String[] args) {
        new MoneyChangerFrame();
    }
}