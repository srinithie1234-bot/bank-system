package banking;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
public class banking {
	static Scanner sc=new Scanner(System.in);
	public static void register_user(Connection con)throws SQLException	
	{
		String query="insert into users(name,email,pin)values(?,?,?)";
		System.out.println("Enter yr name: ");
		String name=sc.next();
		System.out.println("Enter yr email: ");
		String email=sc.next();
		System.out.println(" Enter yr pin: ");
		int pin=sc.nextInt();
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, name);
		ps.setString(2, email);
		ps.setInt(3, pin);
		int rows=ps.executeUpdate();
		if(rows>0)
		{
			System.out.println("Registred Succesfully");
		}
	}
	public static void create_account(Connection con)throws SQLException
	{
		String query="insert into account1(name,email,pin,balance)values(?,?,?,?)"; 
		System.out.println("Enter the name: ");
		String name=sc.next();
		System.out.println("Enter the email: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		System.out.println("Enter the balance: ");
		int balance=sc.nextInt();
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, name);
		ps.setString(2, email);
		ps.setInt(3, pin);
		ps.setInt(4, balance);
		int rows=ps.executeUpdate();
		if(rows>0) {
			System.out.println("Account Created");
			String query1="select accountnum from account1 where email=?";
			PreparedStatement ps1=con.prepareStatement(query1);
			ps1.setString(1, email);
			ResultSet rs=ps1.executeQuery();
			rs.next();
			System.out.println("Account number:"+rs.getInt(1));
			}
    }
	public static void transfer_amount(Connection con,String email)throws SQLException
	{
		System.out.println("Account to be transfered to: ");
		String transemail=sc.next();
		System.out.println("Amount to be transfered: ");
		int transamount=sc.nextInt();
		String query1="update account1 set balance=balance-? where email=?";
		PreparedStatement ps1=con.prepareStatement(query1);
		ps1.setInt(1, transamount);
		ps1.setString(2, email);
		String query2="update account1 set balance=balance+? where email=?";
		PreparedStatement ps2=con.prepareStatement(query2);
		ps2.setInt(1, transamount);
		ps2.setString(2, transemail);
		ps1.executeLargeUpdate();
		ps2.executeLargeUpdate();
	}
	public static void credit_amount(Connection con, String email, int amount) throws SQLException {

	    String query = "UPDATE account1 SET balance = balance + ? WHERE email = ?";

	    PreparedStatement ps = con.prepareStatement(query);
	    ps.setInt(1, amount);
	    ps.setString(2, email);

	    int rows = ps.executeUpdate();

	    if (rows > 0) {
	        System.out.println("Amount credited successfully");

	        String query1 = "SELECT accountnum, balance FROM account1 WHERE email=?";
	        PreparedStatement ps1 = con.prepareStatement(query1);
	        ps1.setString(1, email);

	        ResultSet rs = ps1.executeQuery();
	        if (rs.next()) {
	            System.out.println("Account number: " + rs.getInt("accountnum"));
	            System.out.println("Current balance: " + rs.getInt("balance"));
	        }
	    }
	}
	public static void debit_amount(Connection con,int amount,String email)throws SQLException{
		String query = "UPDATE account1 SET balance = balance - ? WHERE email = ?";

	    PreparedStatement ps = con.prepareStatement(query);
	    ps.setInt(1, amount);
	    ps.setString(2, email);

	    int rows = ps.executeUpdate();

	    if (rows > 0) {
	        System.out.println("Amount credited successfully");

	        String query1 = "SELECT accountnum, balance FROM account1 WHERE email=?";
	        PreparedStatement ps1 = con.prepareStatement(query1);
	        ps1.setString(1, email);

	        ResultSet rs = ps1.executeQuery();
	        if (rs.next()) {
	            System.out.println("Account number: " + rs.getInt("accountnum"));
	            System.out.println("Current balance: " + rs.getInt("balance"));
	        }
	    }
		
	}
	public static void check_balance(Connection con,String email)throws SQLException{
		String query1 = "SELECT accountnum, balance FROM account1 WHERE email=?";
        PreparedStatement ps1 = con.prepareStatement(query1);
        ps1.setString(1, email);

        ResultSet rs = ps1.executeQuery();
        if (rs.next()) {
            System.out.println("Account number: " + rs.getInt("accountnum"));
            System.out.println("Current balance: " + rs.getInt("balance"));
        }
	}

	public static void login_account(Connection con)throws SQLException
	{
		System.out.println("Enter Mail-ID: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		String query="select * from account1 where email=? and pin=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, email);
		ps.setInt(2, pin);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			System.out.println("Logged in successfully");
			int choice;
			do {
				System.out.println("Enter a choice\n1.credit\n2.debit\n3.transer\n4.check balance\n5.exit");
				choice=sc.nextInt();
				switch(choice) 
			{
			case 1:
			{
			    System.out.println("Enter amount to credit: ");
			    int amount = sc.nextInt();
			    credit_amount(con, email, amount);
			    break;
			}

				case 2:
				{
					System.out.println("enter amount to debit:");
					int amount=sc.nextInt();
					debit_amount(con,amount,email);
					break;
				}
				case 3:
				{
					transfer_amount(con,email);
					break;
				}
				case 4:
				{
				   check_balance(con,email);
				}
				case 5:
				{
					System.out.println("log out");
				}
			}

		}while(choice!=5);
		}
	}
	public static void login_user(Connection con)throws SQLException{
		System.out.println("Enter the mail id: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		String query="select*from users where email=? and pin=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, email);
		ps.setInt(2,pin);
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			System.out.println("Logged in succesfully");
			int choice;
			do 
			{
      	System.out.println("Enter choice 1.create account 2.login to account 3.logout");
            choice=sc.nextInt();
				switch(choice)
				{
				case 1:
				{
					create_account(con);
					break;
				}
				case 2:
				{
			login_account(con);
					break;
				}
				case 3:
				{
					System.out.println("Thank you");
				}
				}
			}while(choice!=3);
		}
		else 
		{
			System.out.println("password or username is wrong");
		}
		}
	public static void main(String[] args) {
	int choice;
		String url="jdbc:mysql://localhost:3306/banking";
		String username="root";
		String password="Mani@1234";
		Connection con;
		try
		{
			 con=DriverManager.getConnection(url,username,password);
		do
		{
			System.out.println("Enter the Choice\n 1.Register\n 2.Login\n 3.Exit");
			choice=sc.nextInt();
			switch(choice)
			{
			case 1:
			{
				register_user(con);
				break;
			}
			case 2:
			{
				login_user(con);
				break;
			}
			case 3:
			{
				System.out.println("NANDRI VANGAM MEDUM VARUGA ANBUDAN RV");

			}
			}
		}while(choice!=3);
	}
	catch(Exception e)
	{
		System.out.println(e);
	}
}
}
