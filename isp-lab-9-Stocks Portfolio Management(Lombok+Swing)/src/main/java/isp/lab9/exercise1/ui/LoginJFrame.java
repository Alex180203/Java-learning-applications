package isp.lab9.exercise1.ui;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

/**
 * @author mihai.hulea
 * @author radu.miron
 */
public class LoginJFrame extends JFrame {
    public static final Map<String, String> accounts = new HashMap<>();

    public LoginJFrame() {
        //setup the window
        this.setTitle("Login");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setBounds(200, 200, 300, 200);

        //create and add components
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(20, 20, 100, 20);
        this.add(userLabel);

        JTextField userInputField = new JTextField();
        userInputField.setBounds(160, 20, 100, 20);
        this.add(userInputField);

        JLabel pwdLabel = new JLabel("Password:");
        pwdLabel.setBounds(20, 60, 100, 20);
        this.add(pwdLabel);

        JPasswordField pwdInputField = new JPasswordField();
        pwdInputField.setBounds(160, 60, 100, 20);
        this.add(pwdInputField);

        JButton buttonLogin = new JButton("Login");
        buttonLogin.setBounds(20, 100, 240, 20);
        this.add(buttonLogin);

        JButton buttonRegister=new JButton("Register");
        buttonRegister.setBounds(20,120,240,20);
        this.add(buttonRegister);
        accounts.put("User","Pass");

        buttonLogin.addActionListener(e -> verifyCredentials(userInputField, pwdInputField));
        buttonRegister.addActionListener(e->{
            System.out.println("Register button clicked!");
            initAccounts();
        });

        //display
        this.setVisible(true);

    }

    private void verifyCredentials(JTextField userInputField, JPasswordField pwdInputField) {

        String user=userInputField.getText();
        String pass=new String(pwdInputField.getPassword());

        if(accounts.containsKey(user) && accounts.get(user).equals(pass)) {
            LoginJFrame.this.setVisible(false);
            new StockMarketJFrame();
        }
        else {
            JOptionPane.showMessageDialog(this,"Incorrect username/password!");

        }
    }

    private void initAccounts() {
       JFrame registerFrame=new JFrame("Register");

       JPasswordField newPasswordField=new JPasswordField(20);
       JButton submitButton=new JButton("Submit");

       registerFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       registerFrame.setBounds(200, 200, 300, 200);
       registerFrame.setLayout(null);


        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(20, 20, 100, 20);
        registerFrame.add(userLabel);

        JTextField userInputField = new JTextField();
        userInputField.setBounds(120, 20, 160, 20);
        registerFrame.add(userInputField);

        JLabel pwdLabel = new JLabel("Password:");
        pwdLabel.setBounds(20, 60, 100, 20);
        registerFrame.add(pwdLabel);

        JPasswordField pwdInputField = new JPasswordField(20);
        pwdInputField.setBounds(120, 60, 160, 20);
        registerFrame.add(pwdInputField);

        JButton buttonRegister = new JButton("Submit");
        buttonRegister.setBounds(20, 100, 260, 20);
        registerFrame.add(buttonRegister);


        buttonRegister.addActionListener(e->{
           String newUsername=userInputField.getText();
           String newPassword=new String(pwdInputField.getPassword());

           if(!accounts.containsKey(newUsername)){
               accounts.put(newUsername,newPassword);
               JOptionPane.showMessageDialog(registerFrame,"Registration is successful");
               registerFrame.setVisible(false);
               new LoginJFrame();
           }
           else{
               JOptionPane.showMessageDialog(registerFrame,"The username already exists!");
           }
       });
        registerFrame.setVisible(true);
    }
}
