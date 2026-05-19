package app;

import java.util.Scanner;

public class DataProvider {

    private Scanner scanner = new Scanner(System.in);

    int count;

    public String[] getProductNames() throws DataException {
        System.out.print("How many products do you want to enter: ");


        if(!scanner.hasNextLine()){
            throw new DataException("Please enter a valid number");
        }

        count = scanner.nextInt();
        scanner.nextLine();

        if (count <= 0) {
            throw new DataException("Please enter a number greater than 0");
        }
        String[] names = new String[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Enter product name " + (i + 1) + ": ");
            names[i] = scanner.nextLine();

            if (names[i].isBlank()) {
                throw new DataException("Product name cannot be empty");
            }

            if (!names[i].matches("[a-zA-Z ]+")) {
                throw new DataException("Product name must contain only letters and spaces");
            }
        }
        return names;
    }

    public Double[] getSalesAmounts() throws DataException {
        if (count <= 0) {
            throw new DataException("Please enter a number greater than 0");
        }

        Double[] amounts = new Double[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Enter sales amount" + (i + 1) + ": ");

            if(!scanner.hasNextDouble()){
                throw new DataException("Please enter a valid number");
            }

            amounts[i] = scanner.nextDouble();

            if (amounts[i] <= 0) {
                throw new DataException("Sales amount must be greater than 0");
            }
        }
        return amounts;
    }
}