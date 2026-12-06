package gui;

import controller.BankManagement;
import util.Validation;

import javax.swing.*;
import java.awt.*;

public class TransactionPanel extends JPanel {

    private BankManagement bank;

    private JTextField txtFromAccount;
    private JTextField txtToAccount;
    private JTextField txtAmount;

    private JButton btnDeposit;
    private JButton btnWithdraw;
    private JButton btnTransfer;

    public TransactionPanel(BankManagement bank) {

        this.bank = bank;

        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Account Number"));
        txtFromAccount = new JTextField();
        add(txtFromAccount);

        add(new JLabel("Destination Account"));
        txtToAccount = new JTextField();
        add(txtToAccount);

        add(new JLabel("Amount"));
        txtAmount = new JTextField();
        add(txtAmount);

        btnDeposit = new JButton("Deposit");
        btnWithdraw = new JButton("Withdraw");
        btnTransfer = new JButton("Transfer");

        add(btnDeposit);
        add(btnWithdraw);

        add(btnTransfer);

        registerEvents();
    }

    private void registerEvents() {

        btnDeposit.addActionListener(e -> deposit());

        btnWithdraw.addActionListener(e -> withdraw());

        btnTransfer.addActionListener(e -> transfer());

    }

    private void deposit() {

        try {

            String account = txtFromAccount.getText().trim();
            double amount = Double.parseDouble(txtAmount.getText().trim());

            if (!Validation.isValidAmount(amount)) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Amount");
                return;
            }

            if (bank.deposit(account, amount)) {

                JOptionPane.showMessageDialog(this,
                        "Deposit Successful");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Account Not Found");

            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input");

        }

    }

    private void withdraw() {

        try {

            String account = txtFromAccount.getText().trim();
            double amount = Double.parseDouble(txtAmount.getText().trim());

            if (!Validation.isValidAmount(amount)) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Amount");
                return;
            }

            if (bank.withdraw(account, amount)) {

                JOptionPane.showMessageDialog(this,
                        "Transaction Completed");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Account Not Found");

            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input");

        }

    }

    private void transfer() {

        try {

            String sender = txtFromAccount.getText().trim();
            String receiver = txtToAccount.getText().trim();

            double amount = Double.parseDouble(txtAmount.getText().trim());

            if (!Validation.isValidAmount(amount)) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Amount");
                return;
            }

            if (bank.transfer(sender, receiver, amount)) {

                JOptionPane.showMessageDialog(this,
                        "Transfer Successful");

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Transfer Failed.\nCheck:\n- Account Numbers\n- Available Balance\n- Loan Limit"
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input");

        }
    }
    private void clearFields() {

            txtFromAccount.setText("");
            txtToAccount.setText("");
            txtAmount.setText("");



       }


}