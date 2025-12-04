package cop4331.lifeledger.controller;

import cop4331.lifeledger.model.FinanceModel;
import cop4331.lifeledger.view.MainFrame;

/**
 * Main application controller. Wires model and main view.
 */
public class MainController {

    private final FinanceModel model;
    private final MainFrame mainFrame;

    public MainController(FinanceModel model) {
        this.model = model;
        this.mainFrame = new MainFrame(model, this);
    }

    public void show() {
        mainFrame.setVisible(true);
    }

    public FinanceModel getModel() {
        return model;
    }
}
