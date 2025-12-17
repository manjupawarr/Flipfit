/**
 * 
 */
package com.czt.business;

/**
 * 
 */
public class GymOwnerServiceImpl implements GymOwnerInterface, GymRoleInterface{

	@Override
	public void viewProfile() {
		// TODO Auto-generated method stub
		System.out.println("Inside the viewProfile()");
		
	}

	@Override
	public void addaGymandAvailableSlot() {
		// TODO Auto-generated method stub
		System.out.println("Inside the addaGymandAvailableSlot()");
		
	}

	@Override
	public void viewOwnersRegisteredGymandslots() {
		// TODO Auto-generated method stub
		System.out.println("viewOwnersRegisteredGymandslots()");
		
	}

	@Override
	public void editOwnersRegisteredGymsandSlots() {
		// TODO Auto-generated method stub
		System.out.println("Inside the editOwnersRegisteredGymsandSlots()");
	}

	@Override
	public void printMenu() {
		// TODO Auto-generated method stub
		System.out.println("=== Gym Owner Menu ===");
        System.out.println("1. Add Gym Admin");
        System.out.println("2. View Financial Reports");
        System.out.println("3. Manage Membership Plans");
        System.out.println("4. Exit");
		
	}

}
