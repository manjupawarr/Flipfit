/**
 * 
 */
package com.czt.business;

/**
 * 
 */
public class GymAdminServiceImpl implements GymAdminInterface, GymRoleInterface{

	@Override
	public void validateNewGymOwner() {
		// TODO Auto-generated method stub
		System.out.println("Inside method validateNewGymOwner() ");
		
	}

	@Override
	public void checkpendingGymOwner() {
		// TODO Auto-generated method stub
		System.out.println("Inside checkpendingGymOwner() ");
		
	}

	@Override
	public void validateNewGymCenter() {
		// TODO Auto-generated method stub
		System.out.println("Inside the validateNewGymCenter()");
		
	}

	@Override
	public void checkpendingGymRequest() {
		// TODO Auto-generated method stub
		System.out.println("Inside the checkpendingGymRequest()");
		
	}

	@Override
	public void printMenu() {
		// TODO Auto-generated method stub
		
		System.out.println("=== Gym Admin Menu ===");
        System.out.println("1. Register New Member");
        System.out.println("2. Assign Trainer");
        System.out.println("3. Manage Equipment");
        System.out.println("4. Exit");
	    }
		
	

}
