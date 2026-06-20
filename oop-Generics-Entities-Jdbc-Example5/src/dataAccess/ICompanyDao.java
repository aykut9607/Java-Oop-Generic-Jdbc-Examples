package dataAccess;

import core.IEntityRepository;
import entities.BaseCompany;
import entities.SupplyOrder;

public interface ICompanyDao extends IEntityRepository<BaseCompany> {

    void updateBalance(int companyId,double newBalance);
    BaseCompany getById(int companyId);
}
