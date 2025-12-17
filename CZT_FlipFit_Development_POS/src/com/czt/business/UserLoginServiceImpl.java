/**
 * 
 */
package com.czt.business;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.security.auth.login.CredentialNotFoundException;

import com.czt.bean.User;
import com.czt.constants.SQLConstants;
import com.czt.dao.RegisttrationDao;
import com.czt.exception.UserNotFoundException;
import com.czt.utils.DBUtils;

/**
 * 
 */
public class UserLoginServiceImpl implements UserLoginInterface {
	private RegisttrationDao dao = new RegisttrationDao();

	@Override
	public User authenticateUser(User user) throws UserNotFoundException {
		// TODO Auto-generated method stub
		User users = dao.authenticateUser(user);


		if (dao.authenticateUser(users) != null) {
			// System.out.println( "Logged in Successfully :" +user);
			return users;
		}
		  throw new UserNotFoundException();

	}

}
