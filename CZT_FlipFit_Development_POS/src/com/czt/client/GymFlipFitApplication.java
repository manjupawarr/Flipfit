/**
 * 
 */
package com.czt.client;

import java.util.Scanner;
import java.util.stream.IntStream;

import javax.security.auth.login.CredentialNotFoundException;

import com.czt.bean.Registration;
import com.czt.bean.User;
import com.czt.business.GymAdminInterface;
import com.czt.business.GymAdminServiceImpl;
import com.czt.business.GymCustomerInterface;
import com.czt.business.GymCustomerServiceImpl;
import com.czt.business.GymOwnerInterface;
import com.czt.business.GymOwnerServiceImpl;
import com.czt.business.GymPaymentInterface;
import com.czt.business.GymPaymentServiceImpl;
import com.czt.business.GymRoleInterface;
import com.czt.business.RegistrationInterface;
import com.czt.business.RegistrationServiceImpl;
import com.czt.business.UserLoginInterface;
import com.czt.business.UserLoginServiceImpl;
import com.czt.exception.RegistrationNotDoneException;
import com.czt.exception.UserNotFoundException;
import com.czt.utils.DateTimeUtils;
import com.czt.dao.RegisttrationDao;

/**
 * 
 */
public class GymFlipFitApplication {

	/**
	 * @param <GymCustomer>
	 * @param args
	 * @throws RegistrationNotDoneException
	 */
	public static void main(String[] args) throws CredentialNotFoundException {
		// TODO Auto-generated method stub

		RegistrationInterface regbusiness = new RegistrationServiceImpl();
		UserLoginInterface users = new UserLoginServiceImpl();
		GymCustomerInterface gymbusiness = new GymCustomerServiceImpl();
		GymOwnerInterface gymObusiness = new GymOwnerServiceImpl();

		Scanner sc = new Scanner(System.in);

		System.out.println("1. login");
		System.out.println("2. Registration of GymCustomer");
		System.out.println("3. Registration of GymOwner");
		System.out.println("4. Exit");
		
		
		IntStream.rangeClosed(1, 10)
        .forEach(i -> { 
			System.out.println("select your Options :");

			int num = sc.nextInt();

			switch (num) {

			case 1:
				System.out.println("===  Login System ===");
				Scanner sc2 = new Scanner(System.in);
				System.out.print("Enter Username: ");
				String username = sc2.nextLine();
				System.out.print("Enter Password: ");
				String password = sc2.nextLine();
				System.out.println("Enter Role :");
				String role= sc2.nextLine();
				User input = new User(username, password,role);
				input.setUserName(username);
				input.setPassword(password);
				input.setRole(role);

				User loggedInUser;
				try {
					loggedInUser = users.authenticateUser(input);
					if (loggedInUser != null) {
						System.out.println("Welcome to :" + loggedInUser.getUserName() + " using the "
								+ DateTimeUtils.getDisplayTime() + " Login Successful! :" + loggedInUser.getUserName());
						
						GymRoleInterface gymRole;
						
						switch (role) {
			            case "Owner":
			            	
			            	gymRole = new GymOwnerServiceImpl();
			            	gymRole.printMenu();
			                break;

			            case "Admin":
			            	

			                // Suppose user logs in as GymAdmin
			            	gymRole = new GymAdminServiceImpl();
			            	gymRole.printMenu();
			                break;

			            case "Customer":
			            	gymRole = new GymCustomerServiceImpl();
			            	gymRole.printMenu();
			                break;

			            default:
			                System.out.println("Invalid role entered. Please try again.");
			        }

			        
			    }
					

				} catch (UserNotFoundException e) {
					// TODO Auto-generated catch block
					System.out.println("User not available :"+e.getMessage());
				}

				break;

			case 2:
				System.out.println("Register customer details:");
				Scanner sc1 = new Scanner(System.in);
				System.out.println("Enter the firstName:");
				String firstName = sc1.nextLine();
				System.out.println("Enter the lastName :");
				String lastName = sc1.nextLine();
				System.out.println("Enter the email :");
				String email = sc1.nextLine();
				System.out.println("Enter the mobileNumber :");
				String mobileNumber = sc1.nextLine();
				sc1.nextLine();
				System.out.println("Enter the address :");
				String addrress = sc1.nextLine();
				Registration creatcustn = new Registration(firstName, lastName, email, mobileNumber, addrress);
				try {
					regbusiness.regCustomer(creatcustn);
				} catch (RegistrationNotDoneException e) {
					// TODO Auto-generated catch block
					System.out.println("Registration not done Because of -:" + e.getMessage());

				}
				System.out.println("Display all records :");
				regbusiness.dispalyCustomerList();
				System.out.println("Customer update successfully !! :");
				regbusiness.updateCustomers(creatcustn);
				regbusiness.deleteCustomer(addrress);
				break;

			case 3:
				String str2 = "Registration of GymOwner";
				System.out.println(str2);
				break;
			case 4:
				String str3 = "Exit";
				System.out.println(str3);
				break;

			default:
				System.out.println("Not Found");
			}
		});

		GymAdminInterface busi = new GymAdminServiceImpl();
		busi.checkpendingGymOwner();
		busi.checkpendingGymRequest();
		busi.validateNewGymCenter();
		busi.validateNewGymOwner();

		GymCustomerInterface cust = new GymCustomerServiceImpl();
		cust.newGymInformation();
		cust.viewBooking();
		cust.viewBooking();
		cust.viewprofile();
		cust.bookSlots();

		GymOwnerInterface owns = new GymOwnerServiceImpl();
		owns.addaGymandAvailableSlot();
		owns.editOwnersRegisteredGymsandSlots();
		owns.viewOwnersRegisteredGymandslots();
		owns.viewProfile();

		GymPaymentInterface pays = new GymPaymentServiceImpl();
		pays.makePayment();
		pays.refundPayment();
		pays.viewPaymentDetails();
		pays.viewPaymentStatus();

	}

}
