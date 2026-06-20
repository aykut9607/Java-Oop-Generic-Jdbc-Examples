package entities;

import core.IEntity;

public class User implements IEntity {

    private int id;
    private String name;
    private double totalDebt;
    private double monthlyIncome;
    private int financialIqScore ;

    public User(int id, String name, double totalDebt, double monthlyIncome, int financialIqScore) {
        this.setId(id);
        this.setName(name);
        this.setTotalDebt(totalDebt);
        this.setMonthlyIncome(monthlyIncome);
        this.setFinancialIqScore(financialIqScore);
    }
    public User(String name, double totalDebt, double monthlyIncome, int financialIqScore) {
        this.setName(name);
        this.setTotalDebt(totalDebt);
        this.setMonthlyIncome(monthlyIncome);
        this.setFinancialIqScore(financialIqScore);
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public double getTotalDebt() {return totalDebt;}
    public void setTotalDebt(double totalDebt) {this.totalDebt = totalDebt;}

    public double getMonthlyIncome() {return monthlyIncome;}
    public void setMonthlyIncome(double monthlyIncome) {this.monthlyIncome = monthlyIncome;}

    public int getFinancialIqScore() {return financialIqScore;}
    public void setFinancialIqScore(int financialIqScore) {this.financialIqScore = financialIqScore;}
}
