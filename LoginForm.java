    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.*;

    /**
     *
     * @author ADONIS
     */
   public class LoginForm implements ActionListener {

    JFrame f;
    JLabel l1, l2, l3;
    JTextField t1;
    JPasswordField t2;
    JButton b1;

    LoginForm() {
        f = new JFrame("Login Form");
        f.setSize(400, 300);
        f.setLayout(null);
        f.getContentPane().setBackground(new Color(230, 240, 255));

       
        l1 = new JLabel("User Login");
        l1.setBounds(140, 20, 200, 30);
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        l1.setForeground(new Color(0, 51, 102));

       
        l2 = new JLabel("Username:");
        l2.setBounds(50, 80, 100, 30);
        l2.setFont(new Font("Arial", Font.PLAIN, 14));

        
        l3 = new JLabel("Password:");
        l3.setBounds(50, 120, 100, 30);
        l3.setFont(new Font("Arial", Font.PLAIN, 14));

      
        t1 = new JTextField();
        t1.setBounds(150, 80, 180, 30);
        t1.setBackground(new Color(255, 255, 240));

       
        t2 = new JPasswordField();
        t2.setBounds(150, 120, 180, 30);
        t2.setBackground(new Color(255, 255, 240));
        t2.setEchoChar('*');


        b1 = new JButton("Login");
        b1.setBounds(150, 170, 100, 35);
        b1.setBackground(new Color(173, 216, 230));
        b1.setForeground(Color.BLACK);
        b1.addActionListener(this);

        
        f.add(l1);
        f.add(l2);
        f.add(l3);
        f.add(t1);
        f.add(t2);
        f.add(b1);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    
    public void actionPerformed(ActionEvent e) {
        String username = t1.getText();
        String password = new String(t2.getPassword());

        if (username.equals("admin") && password.equals("12345")) {
            JOptionPane.showMessageDialog(f, "Welcome, " + username + "!", "Login Successful", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(f, "Wrong credentials!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}