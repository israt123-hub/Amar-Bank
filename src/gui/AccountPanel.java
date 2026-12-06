package gui;

import controller.BankManagement;
import model.Account;
import model.LoanAccount;
import model.SavingsAccount;
import util.Validation;

import javax.swing.*;
import java.awt.*;

public class AccountPanel extends JPanel {

    private BankManagement bank;

    private JTextField txtAccountNo;
    private JTextField txtName;
    private JTextField txtPhone;
    private JTextField txtBranch;
    private JTextField txtBalance;
    private JTextField txtLoanLimit;

    private JComboBox<String> cmbType;

    private JButton btnCreate;
    private JButton btnUpdatePhone;
    private JButton btnShiftBranch;

    public AccountPanel(BankManagement bank) {

        this.bank = bank;

        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Account Information"));

        formPanel.add(new JLabel("Account Number"));
        txtAccountNo = new JTextField();
        formPanel.add(txtAccountNo);

        formPanel.add(new JLabel("Account Holder Name"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Phone"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Branch"));
        txtBranch = new JTextField();
        formPanel.add(txtBranch);

        formPanel.add(new JLabel("Initial Balance"));
        txtBalance = new JTextField();
        formPanel.add(txtBalance);

        formPanel.add(new JLabel("Loan Limit (Loan Account Only)"));
        txtLoanLimit = new JTextField();
        formPanel.add(txtLoanLimit);

        formPanel.add(new JLabel("Account Type"));
        cmbType = new JComboBox<>(new String[]{"Savings", "Loan"});
        formPanel.add(cmbType);

        add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Account Operations"));

        btnCreate = new JButton("Open Account");
        btnUpdatePhone = new JButton("Update Phone");
        btnShiftBranch = new JButton("Shift Branch");

        buttonPanel.add(btnCreate);
        buttonPanel.add(btnUpdatePhone);
        buttonPanel.add(btnShiftBranch);

        add(buttonPanel, BorderLayout.SOUTH);

        registerEvents();
    }
    private void registerEvents() {

        btnCreate.addActionListener(e -> createAccount());

        btnUpdatePhone.addActionListener(e -> updatePhone());

        btnShiftBranch.addActionListener(e -> shiftBranch());

    }

    private void createAccount() {

        try {

            String accountNo = txtAccountNo.getText().trim();
            String name = txtName.getText().trim();
            String phone = txtPhone.getText().trim();
            String branch = txtBranch.getText().trim();

            double balance =
                    Double.parseDouble(txtBalance.getText().trim());

            if (!Validation.isValidAccountNumber(accountNo)) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Account Number");

                return;
            }

            if (!Validation.isValidName(name)) {

                JOptionPane.showMessageDialog(this,
                        "Name must be uppercase only.");

                return;
            }

            if (!Validation.isValidPhone(phone)) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Phone Number");

                return;
            }

            if (!Validation.isValidBranch(branch)) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Branch");

                return;
            }

            Account account;

            if (cmbType.getSelectedItem().equals("Savings")) {

                account = new SavingsAccount(
                        accountNo,
                        name,
                        branch,
                        phone,
                        balance
                );

            } else {

                double loanLimit =
                        Double.parseDouble(txtLoanLimit.getText().trim());

                account = new LoanAccount(
                        accountNo,
                        name,
                        branch,
                        phone,
                        balance,
                        loanLimit
                );

            }

            if (bank.addAccount(account)) {

                JOptionPane.showMessageDialog(this,
                        "Account Created Successfully");

                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Account Number Already Exists");

            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input");

        }

    }

    private void updatePhone() {

        String account =
                txtAccountNo.getText().trim();

        String phone =
                txtPhone.getText().trim();

        if (!Validation.isValidPhone(phone)) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Phone");

            return;
        }

        if (bank.updatePhone(account, phone)) {

            JOptionPane.showMessageDialog(this,
                    "Phone Updated");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Account Not Found");

        }

    }

    private void shiftBranch() {

        String account =
                txtAccountNo.getText().trim();

        String branch =
                txtBranch.getText().trim();

        if (!Validation.isValidBranch(branch)) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Branch");

            return;
        }

        if (bank.shiftBranch(account, branch)) {

            JOptionPane.showMessageDialog(this,
                    "Branch Updated");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Account Not Found");

        }

    }

    private void clearFields() {

        txtAccountNo.setText("");
        txtName.setText("");
        txtPhone.setText("");
        txtBranch.setText("");
        txtBalance.setText("");
        txtLoanLimit.setText("");

    }

}