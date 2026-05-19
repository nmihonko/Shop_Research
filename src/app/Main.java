package app;

public class Main {

    public static void main(String[] args) {

        DataProvider provider = new DataProvider();
        DataHandler dataHandler = new DataHandler();

        try {
            String namesOutput = dataHandler.handleItems(provider.getProductNames());
            String salesOutput = dataHandler.handleItems(provider.getSalesAmounts());

            getOutput("Products: " + namesOutput);
            getOutput("Sales, EUR: " + salesOutput);

        } catch (DataException e) {
            getOutput("Error: " + e.getMessage());
        }
    }

    private static void getOutput(String output) {
        System.out.println(output);
    }
}