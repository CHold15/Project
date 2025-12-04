package cop4331.lifeledger.persistence;

import cop4331.lifeledger.model.FinanceModel;

/**
 * Simple repository abstraction – can be extended to load/save model data.
 */
public interface FinanceRepository {

    void save(FinanceModel model) throws Exception;

    void loadInto(FinanceModel model) throws Exception;
}
