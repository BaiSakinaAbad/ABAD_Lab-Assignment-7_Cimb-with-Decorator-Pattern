public class GSave implements BankAccount, BankAccountDecorator {
    private BankAccount bankAccount;

    public GSave(BankAccount account) {
        this.bankAccount = account;
    }

    // Allow setting/replacing the wrapped account per UML interface
    @Override
    public void setBankAccount(BankAccount account) {
        this.bankAccount = account;
    }

    @Override
    public String showAccountType() {
        return "GSave";
    }

    @Override
    public double getInterestRate() {
        return 0.025; // 2.5%
    }

    @Override
    public double getBalance() {
        return bankAccount.getBalance();
    }

    @Override
    public String showBenefits() {
        return bankAccount.showBenefits() + ", GCash Transfer";
    }

    @Override
    public double computeBalanceWithInterest() {
        double bal = bankAccount.getBalance();
        return bal + (bal * getInterestRate());
    }

    @Override
    public String showInfo() {
        return bankAccount.showInfo();
    }
}
