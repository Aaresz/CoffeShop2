public class ManagementSystem {
    private SalesReport salesReport;
    private Account account;

    public ManagementSystem(SalesReport salesReport, Account account) {
        this.salesReport = salesReport;
        this.account = account;
    }

    public SalesReport getSalesReport() {
        return salesReport;
    }

    public Account getAccount() {
        return account;
    }

    public void updateRevenueFromSales() {
        account.setRevenue(salesReport.getTotalRevenue());
    }
}