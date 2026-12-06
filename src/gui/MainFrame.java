package gui;

import controller.BankManagement;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private BankManagement bankManagement;

    public MainFrame() {

        bankManagement = new BankManagement();

        setTitle("Amar Bank");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Panels
        tabbedPane.addTab("Account Management",
                new AccountPanel(bankManagement));

        tabbedPane.addTab("Transactions",
                new TransactionPanel(bankManagement));

        DisplayPanel displayPanel = new DisplayPanel(bankManagement);

        tabbedPane.addTab("Accounts", displayPanel);
        add(tabbedPane, BorderLayout.CENTER);

        setVisible(true);
    }
}