package cop4331.lifeledger;

import cop4331.lifeledger.controller.MainController;
import cop4331.lifeledger.model.FinanceModel;

import javax.swing.SwingUtilities;

/**
 * Application entry point.
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FinanceModel model = new FinanceModel();
            MainController controller = new MainController(model);
            controller.show();
        });
    }
}
