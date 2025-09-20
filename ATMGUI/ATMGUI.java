import javax.swing.*;
import java.awt.event.*;

public class ATMGUI extends JFrame {
    BankAccount account;
    JLabel pinLabel;
    JTextField pinField;
    JButton loginButton;
    JLabel loginMessage;

    JButton checkBalanceButton, depositButton, withdrawButton, changePinButton, logoutButton;
    JTextArea messageArea;
    JTextField inputField1, inputField2;
    JLabel inputLabel1, inputLabel2;
    JButton okButton, cancelButton;

    String currentOperation = "";

    public ATMGUI(BankAccount acc) {
        account = acc;
        setTitle("Simple ATM");
        setSize(420, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        
        pinLabel = new JLabel("Enter PIN:");
        pinLabel.setBounds(50, 30, 100, 25);
        add(pinLabel);

        pinField = new JTextField();
        pinField.setBounds(150, 30, 150, 25);
        add(pinField);

        loginButton = new JButton("Login");
        loginButton.setBounds(310, 30, 80, 25);
        add(loginButton);

        loginMessage = new JLabel("");
        loginMessage.setBounds(50, 65, 340, 25);
        add(loginMessage);

        
        checkBalanceButton = new JButton("Check Balance");
        checkBalanceButton.setBounds(50, 110, 140, 35);
        add(checkBalanceButton);

        depositButton = new JButton("Deposit");
        depositButton.setBounds(220, 110, 140, 35);
        add(depositButton);

        withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(50, 160, 140, 35);
        add(withdrawButton);

        changePinButton = new JButton("Change PIN");
        changePinButton.setBounds(220, 160, 140, 35);
        add(changePinButton);

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(135, 210, 140, 35);
        add(logoutButton);

        
        inputLabel1 = new JLabel("");
        inputLabel1.setBounds(50, 260, 120, 25);
        add(inputLabel1);

        inputField1 = new JTextField();
        inputField1.setBounds(180, 260, 180, 25);
        add(inputField1);

        inputLabel2 = new JLabel("");
        inputLabel2.setBounds(50, 295, 120, 25);
        add(inputLabel2);

        inputField2 = new JTextField();
        inputField2.setBounds(180, 295, 180, 25);
        add(inputField2);

        okButton = new JButton("OK");
        okButton.setBounds(100, 340, 90, 30);
        add(okButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(220, 340, 90, 30);
        add(cancelButton);

        
        messageArea = new JTextArea();
        messageArea.setBounds(20, 385, 360, 80);
        messageArea.setEditable(false);
        add(messageArea);

        
        hideMenu();
        hideInputFields();

        
        loginButton.addActionListener(e -> {
            try {
                int enteredPin = Integer.parseInt(pinField.getText());
                if (enteredPin == account.getPin()) {
                    loginMessage.setText("Logged in");
                    showMenu();
                } else {
                    loginMessage.setText("Wrong PIN");
                }
            } catch (Exception ex) {
                loginMessage.setText("Enter numbers only");
            }
        });

        logoutButton.addActionListener(e -> {
            hideMenu();
            hideInputFields();
            messageArea.setText("");
            pinField.setText("");
            loginMessage.setText("");
        });

        checkBalanceButton.addActionListener(e -> {
            messageArea.setText("Balance: Tk " + account.getBalance());
            hideInputFields();
        });

        depositButton.addActionListener(e -> showDepositInput());

        withdrawButton.addActionListener(e -> showWithdrawInput());

        changePinButton.addActionListener(e -> showChangePinInput());

        okButton.addActionListener(e -> handleOk());

        cancelButton.addActionListener(e -> {
            hideInputFields();
            messageArea.setText("");
        });

        setVisible(true);
    }

    private void handleOk() {
        if (currentOperation.equals("deposit")) {
            try {
                double amount = Double.parseDouble(inputField1.getText());
                if (amount <= 0) {
                    messageArea.setText("Amount must be positive");
                } else {
                    account.setBalance(account.getBalance() + amount);
                    messageArea.setText("Deposited Tk " + amount + ". New balance: Tk " + account.getBalance());
                    hideInputFields();
                }
            } catch (Exception ex) {
                messageArea.setText("Invalid amount!");
            }
        } else if (currentOperation.equals("withdraw")) {
            try {
                double amount = Double.parseDouble(inputField1.getText());
                if (amount <= 0) {
                    messageArea.setText("Amount must be positive");
                } else if (amount > account.getBalance()) {
                    messageArea.setText("Insufficient funds");
                } else {
                    account.setBalance(account.getBalance() - amount);
                    messageArea.setText("Withdrew Tk " + amount + ". New balance: Tk " + account.getBalance());
                    hideInputFields();
                }
            } catch (Exception ex) {
                messageArea.setText("Invalid amount");
            }
        } else if (currentOperation.equals("changePin")) {
            try {
                int oldPin = Integer.parseInt(inputField1.getText());
                int newPin = Integer.parseInt(inputField2.getText());
                if (oldPin == account.getPin()) {
                    account.setPin(newPin);
                    messageArea.setText("PIN has been changed");
                    hideInputFields();
                } else {
                    messageArea.setText("Old PIN wrong");
                }
            } catch (Exception ex) {
                messageArea.setText("Enter valid PIN numbers");
            }
        }
    }

    
    private void showMenu() {
        checkBalanceButton.setVisible(true);
        depositButton.setVisible(true);
        withdrawButton.setVisible(true);
        changePinButton.setVisible(true);
        logoutButton.setVisible(true);
    }

    private void hideMenu() {
        checkBalanceButton.setVisible(false);
        depositButton.setVisible(false);
        withdrawButton.setVisible(false);
        changePinButton.setVisible(false);
        logoutButton.setVisible(false);
    }

    private void hideInputFields() {
        inputLabel1.setVisible(false);
        inputLabel2.setVisible(false);
        inputField1.setVisible(false);
        inputField2.setVisible(false);
        okButton.setVisible(false);
        cancelButton.setVisible(false);
        currentOperation = "";
        inputField1.setText("");
        inputField2.setText("");
    }

    private void showDepositInput() {
        currentOperation = "deposit";
        inputLabel1.setText("Amount to deposit:");
        inputLabel1.setVisible(true);

        inputLabel2.setVisible(false);
        inputField2.setVisible(false);

        inputField1.setVisible(true);
        okButton.setVisible(true);
        cancelButton.setVisible(true);
        messageArea.setText("");
    }

    private void showWithdrawInput() {
        currentOperation = "withdraw";
        inputLabel1.setText("Amount to withdraw:");
        inputLabel1.setVisible(true);

        inputLabel2.setVisible(false);
        inputField2.setVisible(false);

        inputField1.setVisible(true);
        okButton.setVisible(true);
        cancelButton.setVisible(true);
        messageArea.setText("");
    }

    private void showChangePinInput() {
        currentOperation = "changePin";
        inputLabel1.setText("Old PIN:");
        inputLabel2.setText("New PIN:");

        inputLabel1.setVisible(true);
        inputLabel2.setVisible(true);

        inputField1.setVisible(true);
        inputField2.setVisible(true);
        okButton.setVisible(true);
        cancelButton.setVisible(true);
        messageArea.setText("");
    }
}
