package cop4331.lifeledger.view;

import cop4331.lifeledger.model.FinanceModel;
import cop4331.lifeledger.model.ModelObserver;
import cop4331.lifeledger.controller.MainController;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window (View).
 */
public class MainFrame extends JFrame implements ModelObserver {

    private final FinanceModel model;
    private final MainController controller;
    private JLabel totalBalanceLabel;

    public MainFrame(FinanceModel model, MainController controller) {
        super("LifeLedger – Personal Finance Manager");
        this.model = model;
        this.controller = controller;
        this.model.addObserver(this);
        initUi();
    }

    private void initUi() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        totalBalanceLabel = new JLabel("Total Balance: $0.00");

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(totalBalanceLabel, BorderLayout.NORTH);

        setContentPane(panel);
    }

    @Override
    public void modelChanged() {
        totalBalanceLabel.setText("Total Balance: " + model.getTotalBalance());
    }
}
