package gui;

import controller.BankManagement;
import model.Account;
import model.LoanAccount;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DisplayPanel extends JPanel {

    private BankManagement bank;

    private JTable table;
    private DefaultTableModel model;
    private JButton btnRefresh;

    public DisplayPanel(BankManagement bank) {

        this.bank = bank;

        setLayout(new BorderLayout());

        model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[]{
                "Account No",
                "Name",
                "Type",
                "Balance",
                "Phone",
                "Branch"
        });

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        btnRefresh = new JButton("Refresh");

        add(scrollPane, BorderLayout.CENTER);
        add(btnRefresh, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> loadAccounts());

        loadAccounts();
    }

    private void loadAccounts() {

        model.setRowCount(0);

        for (Account account : bank.getAccounts()) {

            String type;

            if (account instanceof LoanAccount) {
                type = "Loan";
            } else {
                type = "Savings";
            }

            model.addRow(new Object[]{
                    account.getAccountNumber(),
                    account.getAccountHolderName(),
                    type,
                    account.getBalance(),
                    account.getPhone(),
                    account.getBranch()
            });

        }

    }

}