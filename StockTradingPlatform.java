import java.util.*;

class Stock {

    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();
        HashMap<String, Integer> portfolio = new HashMap<>();

        market.add(new Stock("TCS", 3500));
        market.add(new Stock("Infosys", 1500));
        market.add(new Stock("Reliance", 2500));
        market.add(new Stock("Wipro", 450));

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Stocks");

                    for (Stock s : market) {

                        System.out.println(s.name + " - Rs." + s.price);
                    }

                    break;

                case 2:

                    System.out.print("Enter Stock Name: ");
                    String buy = sc.next();

                    boolean found = false;

                    for (Stock s : market) {

                        if (s.name.equalsIgnoreCase(buy)) {

                            portfolio.put(
                                    s.name,
                                    portfolio.getOrDefault(s.name, 0) + 1
                            );

                            System.out.println("Stock Purchased Successfully.");

                            found = true;
                        }
                    }

                    if (!found)
                        System.out.println("Stock Not Found.");

                    break;

                case 3:

                    System.out.print("Enter Stock Name: ");
                    String sell = sc.next();

                    if (portfolio.containsKey(sell)) {

                        int qty = portfolio.get(sell);

                        if (qty > 1)
                            portfolio.put(sell, qty - 1);

                        else
                            portfolio.remove(sell);

                        System.out.println("Stock Sold Successfully.");
                    }

                    else {

                        System.out.println("Stock Not Available in Portfolio.");
                    }

                    break;

                case 4:

                    System.out.println("\n===== Portfolio =====");

                    double total = 0;

                    for (String stock : portfolio.keySet()) {

                        int qty = portfolio.get(stock);

                        double price = 0;

                        for (Stock s : market) {

                            if (s.name.equals(stock))
                                price = s.price;
                        }

                        total += qty * price;

                        System.out.println(
                                stock +
                                        " Quantity: " +
                                        qty +
                                        " Value: Rs." +
                                        qty * price
                        );
                    }

                    System.out.println("Total Portfolio Value: Rs." + total);

                    break;

                case 5:

                    System.out.println("Thank You!");

                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}