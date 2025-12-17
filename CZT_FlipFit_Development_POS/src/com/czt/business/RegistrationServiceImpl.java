/**
 * 
 */
package com.czt.business;


import java.sql.SQLException;

import com.czt.bean.GymOwner;
import com.czt.bean.Registration;
import com.czt.dao.RegisttrationDao;
import com.czt.exception.RegistrationNotDoneException;


/**
 * 
 */
public class RegistrationServiceImpl implements RegistrationInterface {
	  RegisttrationDao regbu = new RegisttrationDao();

	@Override
	public boolean regCustomer( Registration registration) throws RegistrationNotDoneException  {
		boolean isDone = false;
		try {
			isDone = regbu.regCustomer(registration.getFirstName(), registration.getLastName(), registration.getEmail(), registration.getMobileNumber(), registration.getAddress());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("All Details of Customers :"+registration.toString());
		if(isDone ==true)
		{
			System.out.println("Registration done successfully");
			return true;
		}
		throw new RegistrationNotDoneException();
		
	
	}

		
		
		
		
		
	

	@Override
	public void regOwner(GymOwner gymOwnercust) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void regAdmin() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void dispalyCustomerList() {
		// TODO Auto-generated method stub
		regbu.readCustomers();
		
	}

	@Override
	public void updateCustomers(Registration gymCust) {
		// TODO Auto-generated method stub
		regbu.updateCustomers(gymCust.getFirstName(), gymCust.getLastName(), gymCust.getEmail(), gymCust.getMobileNumber(), gymCust.getAddress());
		
	}

	@Override
	public void deleteCustomer(String addrress) {
		// TODO Auto-generated method stub
		regbu.deleteCustomers(addrress);
		
	}
}
	

