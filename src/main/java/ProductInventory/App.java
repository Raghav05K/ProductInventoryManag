package ProductInventory;

import java.util.Scanner;

import product.crud.pro_CRUD;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	pro_CRUD cr = new pro_CRUD();
    	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1 to Add a Product : ");
		System.out.println("Enter 2 to View All Product : ");
		System.out.println("Enter 3 to Update Quantity");
		System.out.println("Enter 4 to Delete Product by ID :");
		int i = sc.nextInt();

		switch (i) {
		case 1: {
			cr.addData();
			break;
		}

		case 2: {
			cr.getAllProduct();
			break;
		}

		case 3: {
			cr.update();
			break;
		}

		case 4: {
			cr.delete();
			break;
		}

		}

	}
}
 
