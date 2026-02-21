package com.jdbc.bloodbank.controller;

import java.util.List;
import java.util.Scanner;

import com.jdbc.bloodbank.exception.DonorNotFoundException;
import com.jdbc.bloodbank.model.Donor;
import com.jdbc.bloodbank.service.DonorService;
import com.jdbc.bloodbank.service.DonorServiceImpl;

public class BloodBankController {

    public static void main(String[] args) {

        DonorService service = new DonorServiceImpl();
        Scanner sc = new Scanner(System.in);

        System.out.println("====== BLOOD DONATION MANAGEMENT SYSTEM ======");

        System.out.println("\nEnter Donor Details to Save");
        System.out.print("Donor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Gender: ");
        String gender = sc.nextLine();

        System.out.print("Blood Group: ");
        String bloodGroup = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        service.save(new Donor(id, name, age, gender, bloodGroup, phone, address));
        System.out.println("Donor saved successfully");

        System.out.println("\nRetrieving All Donors");
        List<Donor> donors = service.findAll();
        for (Donor d : donors) {
            System.out.println(d);
        }

        System.out.println("\nFind Donor By ID");
        System.out.print("Enter Donor ID: ");
        int searchId = sc.nextInt();

        try {
            Donor donor = service.findById(searchId);
            System.out.println("Donor Found: " + donor);
        } catch (DonorNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nUpdate Donor");
        System.out.print("Enter Donor ID to Update: ");
        int updateId = sc.nextInt();
        sc.nextLine();

        System.out.print("New Name: ");
        String newName = sc.nextLine();

        System.out.print("New Age: ");
        int newAge = sc.nextInt();
        sc.nextLine();

        System.out.print("New Gender: ");
        String newGender = sc.nextLine();

        System.out.print("New Blood Group: ");
        String newBloodGroup = sc.nextLine();

        System.out.print("New Phone: ");
        String newPhone = sc.nextLine();

        System.out.print("New Address: ");
        String newAddress = sc.nextLine();

        try {
            service.update(new Donor(updateId, newName, newAge, newGender, newBloodGroup, newPhone, newAddress));
            System.out.println("Donor updated successfully");
        } catch (DonorNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nDelete Donor");
        System.out.print("Enter Donor ID to Delete: ");
        int deleteId = sc.nextInt();

        try {
            service.deleteById(deleteId);
            System.out.println("Donor deleted successfully");
        } catch (DonorNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nFinal Donor List After All Operations");
        List<Donor> finalList = service.findAll();
        for (Donor d : finalList) {
            System.out.println(d);
        }

        sc.close();
    }
}
