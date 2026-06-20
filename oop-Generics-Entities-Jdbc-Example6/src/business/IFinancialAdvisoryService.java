package business;

import core.utilities.results.DataResult;
import entities.User;

public interface IFinancialAdvisoryService {

    DataResult<User> analyzeAndSaveUser(User user);
    void register(User user);
}
