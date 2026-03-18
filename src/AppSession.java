public class AppSession {
    public static SalesReport salesReport = new SalesReport();
    public static Account account = new Account();
    public static ManagementSystem managementSystem = new ManagementSystem(salesReport, account);
}