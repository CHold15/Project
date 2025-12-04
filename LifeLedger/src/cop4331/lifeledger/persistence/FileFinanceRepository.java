package cop4331.lifeledger.persistence;

import cop4331.lifeledger.model.FinanceModel;

import java.io.File;

/**
 * Placeholder file-based repository implementation.
 * NOTE: Methods are not fully implemented – this is a starter skeleton.
 */
public class FileFinanceRepository implements FinanceRepository {

    private static FileFinanceRepository instance;

    private final File file;

    private FileFinanceRepository(File file) {
        this.file = file;
    }

    public static synchronized FileFinanceRepository getInstance(File file) {
        if (instance == null) {
            instance = new FileFinanceRepository(file);
        }
        return instance;
    }

    @Override
    public void save(FinanceModel model) throws Exception {
        // TODO: implement serialization or custom persistence
    }

    @Override
    public void loadInto(FinanceModel model) throws Exception {
        // TODO: implement deserialization or custom persistence
    }
}
