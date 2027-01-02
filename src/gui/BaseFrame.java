package gui;
import javax.swing.*;
public class BaseFrame extends JFrame {
    public BaseFrame(String title, int width,int height){
        super(title);
        setSize(width,height);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    public JLabel addLabel(String text,int x,int y,int width,int height){
        JLabel label = new JLabel(text);
        label.setBounds(x,y,width,height);
        add(label);
        return label;
    }
    public JTextField addTextField(int x,int y,int width,int height){
        JTextField field = new JTextField();
        field.setBounds(x,y,width,height);
        add(field);
        return field;
    }
    public JButton addButton(String text,int x,int y,int width,int height){
        JButton button = new JButton(text);
        button.setBounds(x,y,width,height);
        add(button);
        return button;
    }
    public JComboBox<String> addComboBox(int x,int y,int width,int height){
        JComboBox<String> combo = new JComboBox<>();
        combo.setBounds(x,y,width,height);
        add(combo);
        return combo;
    }
    public JTextArea addTextArea(int x,int y,int width,int height){
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(x,y,width,height);
        add(scroll);
        return area;
    }
    public void showMessage(String message){
        JOptionPane.showMessageDialog(null,message);
    }

}
