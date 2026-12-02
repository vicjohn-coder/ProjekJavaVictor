import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Tutorial2{
    public Tutorial2(){
        JFrame frame = new JFrame("Swing Tutorial 2");
        
        frame.setSize(400,300);
        frame.setLayout(null);
        
        JLabel label = new JLabel("Welcome to Tutorial 2!");
        label.setBounds(120,50,150,30);
        
        JButton button = new JButton("Click Me");
        button.setBounds(130,100,100,40);
        
        frame.add(label);
        frame.add(button);
        
        frame.setVisible(true);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public static void main(String[]args){
        new Tutorial2();
    }
}