package order;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Store store = new Store();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            System.out.print("Choose an option: ");
            String choiceLine = scanner.nextLine().trim();

            int choice;
            try {
                choice = Integer.parseInt(choiceLine);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
                continue;
            }

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }

            try {
                switch (choice) {
                    case 1 -> handleViewProducts(store);
                    case 2 -> handleCreateOrder(store, scanner);
                    case 3 -> handleAddProduct(store, scanner);
                    case 4 -> handleRemoveProduct(store, scanner);
                    case 5 -> handleViewOrderDetails(store, scanner);
                    case 6 -> handlePayOrder(store, scanner);
                    case 7 -> handleShipOrder(store, scanner);
                    case 8 -> handleDeliverOrder(store, scanner);
                    case 9 -> handleCancelOrder(store, scanner);
                    case 10 -> handleViewAllOrders(store);
                    default -> System.out.println("Error: Invalid option. Please choose a number from the menu.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
    }

    private static void handleViewProducts(Store store) {
        System.out.println("Product Catalog");
        for (Product product : store.getCatalog()) {
            System.out.println(
                    product.getId() + " | "
                            + product.getName() + " | "
                            + String.format("%.2f", product.getBasePrice()) + " | "
                            + product.getPricingNote()
            );
        }
    }

    private static void handleCreateOrder(Store store, Scanner scanner) {
        System.out.print("Customer name: ");
        String customerName = scanner.nextLine();
        Order order = store.createOrder(customerName);
        System.out.println("Order " + order.getOrderId() + " created for " + order.getCustomerName()
                + ". Status: " + order.getStatus());
    }

    private static void handleAddProduct(Store store, Scanner scanner) {
        System.out.print("Order ID: ");
        String orderId = scanner.nextLine();
        Order order = store.findOrder(orderId);

        System.out.print("Product ID: ");
        String productId = scanner.nextLine();
        Product product = store.findProduct(productId);

        System.out.print("Quantity: ");
        int quantity = readInt(scanner);

        OrderItem item = order.addItem(product, quantity);
        System.out.println("Added " + quantity + " x " + product.getName() + " to " + order.getOrderId()
                + ". Now: quantity " + item.getQuantity()
                + ", line total " + String.format("%.2f", item.getTotal()));
    }

    private static void handleRemoveProduct(Store store, Scanner scanner) {
        System.out.print("Order ID: ");
        String orderId = scanner.nextLine();
        Order order = store.findOrder(orderId);

        System.out.print("Product ID: ");
        String productId = scanner.nextLine();

        order.removeItem(productId);
        System.out.println("Removed " + productId.trim().toUpperCase() + " from " + order.getOrderId()
                + ". New total: " + String.format("%.2f", order.calculateTotal()));
    }

    private static void handleViewOrderDetails(Store store, Scanner scanner) {
        System.out.print("Order ID: ");
        String orderId = scanner.nextLine();
        Order order = store.findOrder(orderId);

        System.out.println("Order: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Status: " + order.getStatus() + " (" + order.getStatus().getLabel() + ")");

        List<OrderItem> items = order.getItems();
        if (items.isEmpty()) {
            System.out.println("(no items yet)");
        } else {
            int index = 1;
            for (OrderItem item : items) {
                System.out.println(index + " " + item.getProduct().getName()
                        + " | Qty: " + item.getQuantity()
                        + " | Line Total: " + String.format("%.2f", item.getTotal()));
                index++;
            }
        }

        System.out.println("Order Total: " + String.format("%.2f", order.calculateTotal()));

        if (order.getStatus() != OrderStatus.PENDING && !order.getPaymentMethodName().isEmpty()) {
            System.out.println("Paid with: " + order.getPaymentMethodName());
            System.out.println("Fee: " + String.format("%.2f", order.getPaymentFee()));
            System.out.println("Amount charged: " + String.format("%.2f", order.getAmountPaid()));
        }
    }

    private static void handlePayOrder(Store store, Scanner scanner) {
        System.out.print("Order ID: ");
        String orderId = scanner.nextLine();
        Order order = store.findOrder(orderId);

        double total = order.calculateTotal();
        System.out.println("Order total: " + String.format("%.2f", total));
        System.out.println("Payment method: 1. Cash on Delivery 2. Card 3. Wallet");
        System.out.print("Choose method: ");
        int methodChoice = readInt(scanner);

        PaymentMethod paymentMethod;
        switch (methodChoice) {
            case 1 -> paymentMethod = new CashOnDelivery();
            case 2 -> {
                System.out.print("Card holder name: ");
                String holderName = scanner.nextLine();
                System.out.print("Card number: ");
                String cardNumber = scanner.nextLine();
                System.out.print("Available limit: ");
                double limit = readDouble(scanner);
                paymentMethod = new CardPayment(holderName, cardNumber, limit);
            }
            case 3 -> {
                System.out.print("Phone number: ");
                String phoneNumber = scanner.nextLine();
                System.out.print("Balance: ");
                double balance = readDouble(scanner);
                paymentMethod = new WalletPayment(phoneNumber, balance);
            }
            default -> throw new IllegalArgumentException("Invalid payment method choice.");
        }

        boolean accepted = order.pay(paymentMethod);
        if (accepted) {
            System.out.println("Payment successful with " + paymentMethod.getName() + ".");
            System.out.println("Order total: " + String.format("%.2f", total)
                    + " | Fee: " + String.format("%.2f", order.getPaymentFee())
                    + " | Amount charged: " + String.format("%.2f", order.getAmountPaid()));
            System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
        } else {
            System.out.println("Payment declined by " + paymentMethod.getName()
                    + ". Order " + order.getOrderId() + " is still " + order.getStatus() + ".");
        }
    }

    private static void handleShipOrder(Store store, Scanner scanner) {
        System.out.print("Order ID: ");
        String orderId = scanner.nextLine();
        Order order = store.findOrder(orderId);
        order.ship();
        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
    }

    private static void handleDeliverOrder(Store store, Scanner scanner) {
        System.out.print("Order ID: ");
        String orderId = scanner.nextLine();
        Order order = store.findOrder(orderId);
        order.deliver();
        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
    }

    private static void handleCancelOrder(Store store, Scanner scanner) {
        System.out.print("Order ID: ");
        String orderId = scanner.nextLine();
        Order order = store.findOrder(orderId);

        double previousFee = order.getPaymentFee();
        double refund = order.cancel();

        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
        if (refund > 0) {
            System.out.println("Refund: " + String.format("%.2f", refund)
                    + " (the payment fee of " + String.format("%.2f", previousFee) + " is not refunded)");
        } else {
            System.out.println("No refund is needed.");
        }
    }

    private static void handleViewAllOrders(Store store) {
        List<Order> orders = store.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }

        System.out.println("All Orders");
        for (Order order : orders) {
            System.out.println(
                    order.getOrderId() + " | "
                            + order.getCustomerName() + " | "
                            + order.getItems().size() + " | "
                            + String.format("%.2f", order.calculateTotal()) + " | "
                            + order.getStatus()
            );
        }
    }

    private static int readInt(Scanner scanner) {
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }

    private static double readDouble(Scanner scanner) {
        String line = scanner.nextLine().trim();
        try {
            return Double.parseDouble(line);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }
}

