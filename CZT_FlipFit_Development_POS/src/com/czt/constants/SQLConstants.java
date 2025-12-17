/**
 * 
 */
package com.czt.constants;

/**
 * 
 */
public class SQLConstants {
	final static public String SQL_REGISTRATION ="INSERT INTO registrationdb (firstName, lastName, email,mobileNumber,address) VALUES (?, ?, ?, ?, ?)";
	final static public String SQL_REGISTRATION_Read = "SELECT * FROM registrationdb";
	final static public String SQL_USER_LOGIN= "SELECT * FROM User WHERE username=? AND password=? AND role=?" ;

}
