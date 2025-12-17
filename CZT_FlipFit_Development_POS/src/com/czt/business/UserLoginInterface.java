/**
 * 
 */
package com.czt.business;

import com.czt.bean.User;
import com.czt.exception.UserNotFoundException;

/**
 * 
 */
public interface UserLoginInterface {
	User authenticateUser(User user) throws UserNotFoundException ;
	 

}
