public class Main {
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount("Aswad", "proj.1", 5000.0, 12345);

        javax.swing.SwingUtilities.invokeLater(() -> {
            new ATMGUI(myAccount);
        });
    }
}
