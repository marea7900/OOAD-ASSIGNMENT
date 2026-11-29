package dao;

import model.Account;
import model.ChequeAccount;
import model.Company;
import model.Customer;
import model.Individual;
import model.InvestmentAccount;
import model.SavingsAccount;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDAO {

    public static void saveAccount(Account account)
            throws Exception {

        Connection con =
                DBConnection.getConnection();

        String customerType = "";
        String customerName = "";

        Customer customer =
                account.getCustomer();

        if (customer instanceof Individual) {

            customerType = "Individual";

            Individual individual =
                    (Individual) customer;

            customerName =
                    individual.getFirstName()
                            + " "
                            + individual.getSurname();

        } else if (customer instanceof Company) {

            customerType = "Company";

            Company company =
                    (Company) customer;

            customerName =
                    company.getCompanyName();
        }

        String accountType =
                account.getClass()
                        .getSimpleName();

        String sql =
                "INSERT INTO Accounts "
                        + "(AccountNumber,"
                        + "CustomerID,"
                        + "CustomerType,"
                        + "CustomerName,"
                        + "AccountType,"
                        + "Balance,"
                        + "Branch)"
                        + " VALUES (?,?,?,?,?,?,?)";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(
                1,
                account.getAccountNumber());

        ps.setInt(
                2,
                customer.getCustomerID());

        ps.setString(
                3,
                customerType);

        ps.setString(
                4,
                customerName);

        ps.setString(
                5,
                accountType);

        ps.setDouble(
                6,
                account.getBalance());

        ps.setString(
                7,
                account.getBranch());

        ps.executeUpdate();

        ps.close();
        con.close();

        System.out.println(
                "Account saved successfully.");
    }

    public static Account findAccount(
            int accountNumber)
            throws Exception {

        Connection con =
                DBConnection.getConnection();

        String sql =
                "SELECT * FROM Accounts "
                        + "WHERE AccountNumber = ?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(
                1,
                accountNumber);

        ResultSet rs =
                ps.executeQuery();

        if (rs.next()) {

            Account account;

            String accountType =
                    rs.getString(
                            "AccountType");

            if (accountType.equals(
                    "SavingsAccount")) {

                account =
                        new SavingsAccount();

            } else if (accountType.equals(
                    "InvestmentAccount")) {

                account =
                        new InvestmentAccount();

            } else {

                account =
                        new ChequeAccount();
            }

            account.setAccountNumber(
                    rs.getInt(
                            "AccountNumber"));

            account.setBalance(
                    rs.getDouble(
                            "Balance"));

            account.setBranch(
                    rs.getString(
                            "Branch"));

            rs.close();
            ps.close();
            con.close();

            return account;
        }

        rs.close();
        ps.close();
        con.close();

        return null;
    }

    public static void updateBalance(
            int accountNumber,
            double balance)
            throws Exception {

        Connection con =
                DBConnection.getConnection();

        String sql =
                "UPDATE Accounts "
                        + "SET Balance = ? "
                        + "WHERE AccountNumber = ?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setDouble(
                1,
                balance);

        ps.setInt(
                2,
                accountNumber);

        ps.executeUpdate();

        ps.close();
        con.close();

        System.out.println(
                "Balance updated successfully.");
    }
}