/**
 * 
 */
package com.czt.business;


import com.czt.bean.GymOwner;
import com.czt.bean.Registration;
import com.czt.exception.RegistrationNotDoneException;


/**
 * 
 */
public interface RegistrationInterface {
	public boolean regCustomer(Registration registration) throws RegistrationNotDoneException;
	public void regOwner(GymOwner gymOwnercust);
	public void regAdmin();
	public void dispalyCustomerList();
	public void updateCustomers(Registration registration);
	public void deleteCustomer(String addrress);	

}
