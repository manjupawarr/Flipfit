/**
 * 
 */
package com.czt.business;

/**
 * 
 */
public class GymCustomerServiceImpl implements GymCustomerInterface, GymRoleInterface{

	@Override
	public void viewprofile() {
		// TODO Auto-generated method stub
		System.out.println("Inside the viewprofile()");
	}

	@Override
	public void newGymInformation() {
		// TODO Auto-generated method stub
		System.out.println("Inside the newGymInformation()");
	}

	@Override
	public void bookSlots() {
		// TODO Auto-generated method stub
		System.out.println("Inside the bookSlots() ");
	}

	@Override
	public void viewBooking() {
		// TODO Auto-generated method stub
		System.out.println("Inside the viewBooking()");
		
	}

	@Override
	public void printMenu() {
		// TODO Auto-generated method stub
		System.out.println("=== Gym Customer Menu ===");
        System.out.println("1. View Assigned Members");
        System.out.println("2. Update Workout Plans");
        System.out.println("3. Track Progress");
        System.out.println("4. Exit");
		
	}
	

}
