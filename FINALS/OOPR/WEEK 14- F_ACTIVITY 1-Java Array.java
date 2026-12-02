import java.util.*;

public class Main {
    static int readNumber(Scanner input, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(input.nextLine().trim());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            
            System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("---- | WEEK 14 - F-ACTIVITY 1 - OOP | ----");
            System.out.println("[1] Exam Score Statistics");
            System.out.println("[2] Store Stock Reorder Report");
            System.out.println("[3] Branch Sales Matrix");
            System.out.println("[4] Classroom Seat Booking");
            System.out.println("[5] Temperature Monitoring");
            System.out.println("[6] Shopping Cart and Checkout");
            System.out.println("[7] Warehouse Stock Transfers");
            System.out.println("[8] Student Performance Analyzer");
            System.out.println("[9] Consecutive Theater Reservations");
            System.out.println("[10] Weekly Inventory and Lost Sales");
            System.out.println("[0] Exit");

            choice = readNumber(input, "Choice: ", 0, 10);

            System.out.println();

            if (choice == 1) {
                Lab01.main(args);
            } else if (choice == 2) {
                Lab02.main(args);
            } else if (choice == 3) {
                Lab03.main(args);
            } else if (choice == 4) {
                Lab04.main(args);
            } else if (choice == 5) {
                Lab05.main(args);
            } else if (choice == 6) {
                Lab06.main(args);
            } else if (choice == 7) {
                Lab07.main(args);
            } else if (choice == 8) {
                Lab08.main(args);
            } else if (choice == 9) {
                Lab09.main(args);
            } else if (choice == 10) {
                Lab10.main(args);
            } else {
                System.out.println("Thank you for using the program");
            }
            System.out.println();
        }
    }
}

class Lab01 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 1: Exam Score Statistics");
        int n = Input.readInt(sc, "Students: ", 1, 50);
        int[] scores = new int[n];
        for (int i = 0; i < n; i++) {
            scores[i] = Input.readInt(sc, "Score " + (i + 1) + ": ", 0, 100);
        }

        int total = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passed = 0;
        for (int i = 0; i < n; i++) {
            total += scores[i];
            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
            if (scores[i] >= 75) passed++;
        }

        System.out.printf("Average: %.2f%n", (double) total / n);
        System.out.println("Highest: " + highest + " Lowest: " + lowest);
        System.out.println("Passed: " + passed + " Failed: " + (n - passed));

        System.out.print("Top student numbers:");
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) System.out.print(" " + (i + 1));
        }
        System.out.println();
    }
}

class Lab02 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 2: Store Stock Reorder Report");
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4];
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};

        for (int i = 0; i < names.length; i++) {
            stock[i] = Input.readInt(sc, names[i] + " stock: ", 0, 10000);
        }

        int totalStock = 0;
        int totalOrder = 0;
        for (int i = 0; i < names.length; i++) {
            int order = 0;
            if (stock[i] <= reorder[i]) {
                order = target[i] - stock[i];
            }
            totalStock += stock[i];
            totalOrder += order;
            System.out.println(names[i] + " stock=" + stock[i] + " order=" + order);
        }
        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
    }
}

class Lab03 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 3: Branch Sales Matrix");
        int[][] sales = new int[3][5];
        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                sales[b][d] = Input.readInt(sc, "Branch " + (b + 1) + " day " + (d + 1) + ": ", 0, 1000000);
            }
        }

        int[] branchTotal = new int[3];
        int[] dayTotal = new int[5];
        int grandTotal = 0;
        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                branchTotal[b] += sales[b][d];
                dayTotal[d] += sales[b][d];
                grandTotal += sales[b][d];
            }
        }

        int highest = branchTotal[0];
        for (int b = 0; b < 3; b++) {
            System.out.println("Branch " + (b + 1) + " PHP " + branchTotal[b]);
            if (branchTotal[b] > highest) highest = branchTotal[b];
        }
        for (int d = 0; d < 5; d++) {
            System.out.println("Day " + (d + 1) + " PHP " + dayTotal[d]);
        }
        System.out.println("Grand total PHP " + grandTotal);

        System.out.print("Top branch:");
        for (int b = 0; b < 3; b++) {
            if (branchTotal[b] == highest) System.out.print(" " + (b + 1));
        }
        System.out.println();
    }
}

class Lab04 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 4: Classroom Seat Booking");
        int[][] seats = new int[4][5];

        while (true) {
            System.out.println("1 Book 2 Cancel 3 Display 0 Exit");
            int choice = Input.readInt(sc, "Choice: ", 0, 3);
            if (choice == 0) break;

            if (choice < 3) {
                int row = Input.readInt(sc, "Row: ", 1, 4) - 1;
                int col = Input.readInt(sc, "Column: ", 1, 5) - 1;
                int target = (choice == 1) ? 1 : 0;

                if (seats[row][col] == target) {
                    System.out.println(target == 1 ? "Seat is already booked." : "Seat is already empty.");
                } else {
                    seats[row][col] = target;
                }
            }
            display(seats);
        }
    }

    static void display(int[][] seats) {
        for (int[] row : seats) {
            for (int seat : row) System.out.print(seat);
            System.out.println();
        }
        long available = Arrays.stream(seats).flatMapToInt(Arrays::stream).filter(s -> s == 0).count();
        System.out.println("Available: " + available);
    }
}

class Lab05 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 5: Temperature Monitoring");
        int[][] temperatures = new int[3][4];
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                temperatures[s][p] = Input.readInt(sc, "Sensor " + (s + 1) + " period " + (p + 1) + ": ", -20, 60);
            }
        }

        int max = temperatures[0][0];
        for (int s = 0; s < 3; s++) {
            int total = 0;
            for (int p = 0; p < 4; p++) {
                total += temperatures[s][p];
                if (temperatures[s][p] > max) max = temperatures[s][p];
            }
            System.out.printf("Sensor %d average: %.2f%n", s + 1, total / 4.0);
        }
        System.out.println("Maximum temperature: " + max);

        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temperatures[s][p] > 35) {
                    System.out.println("ALERT sensor " + (s + 1) + " period " + (p + 1)
                            + " temperature " + temperatures[s][p]);
                }
            }
        }

        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temperatures[s][p] == max) {
                    System.out.println("Maximum at sensor " + (s + 1) + " period " + (p + 1));
                }
            }
        }
    }
}

class Lab06 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 6: Shopping Cart and Checkout");
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];

        while (true) {
            showProducts(names, prices, stock, cart);
            System.out.println("1 Add 2 Remove 3 View 4 Pay 0 Cancel");
            int choice = Input.readInt(sc, "Choice: ", 0, 4);

            if (choice == 0) {
                System.out.println("Sale cancelled. Stock unchanged.");
                break;
            } else if (choice == 1) {
                int i = Input.readInt(sc, "Product number: ", 1, 4) - 1;
                int qty = Input.readInt(sc, "Quantity: ", 1, 10000);
                if (qty > stock[i] - cart[i]) {
                    System.out.println("Not enough stock.");
                } else {
                    cart[i] += qty;
                }
            } else if (choice == 2) {
                int i = Input.readInt(sc, "Product number: ", 1, 4) - 1;
                int qty = Input.readInt(sc, "Quantity: ", 1, 10000);
                if (qty > cart[i]) {
                    System.out.println("Cannot remove more than the cart quantity.");
                } else {
                    cart[i] -= qty;
                }
            } else if (choice == 3) {
                viewCart(names, prices, cart);
            } else {
                if (pay(sc, names, prices, stock, cart)) break;
            }
        }
    }

    static void showProducts(String[] names, int[] prices, int[] stock, int[] cart) {
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + " " + names[i] + " PHP " + prices[i]
                    + " stock=" + stock[i] + " cart=" + cart[i]);
        }
    }

    static int subtotal(int[] prices, int[] cart) {
        int sum = 0;
        for (int i = 0; i < cart.length; i++) {
            sum += prices[i] * cart[i];
        }
        return sum;
    }

    static void viewCart(String[] names, int[] prices, int[] cart) {
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] > 0) {
                System.out.println(names[i] + " x " + cart[i] + " = PHP " + (prices[i] * cart[i]));
            }
        }
        System.out.println("Cart subtotal PHP " + subtotal(prices, cart));
    }

    // Returns true only when the sale is completed
    static boolean pay(Scanner sc, String[] names, int[] prices, int[] stock, int[] cart) {
        int sub = subtotal(prices, cart);
        if (sub == 0) {
            System.out.println("Cart is empty.");
            return false;
        }

        // All money is computed in centavos
        int subCentavos = sub * 100;
        int discount = 0;
        if (sub >= 1000) {
            discount = (subCentavos * 10 + 50) / 100; // 10 percent, rounded half up
        }
        int total = subCentavos - discount;
        System.out.println("Subtotal PHP " + money(subCentavos) + " Discount PHP " + money(discount)
                + " Total PHP " + money(total));

        int cash = Input.readInt(sc, "Cash payment in whole pesos: ", 0, 1000000);
        if (cash * 100 < total) {
            System.out.println("Insufficient payment.");
            return false;
        }

        System.out.println("RECEIPT");
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] > 0) {
                stock[i] -= cart[i];
                System.out.println(names[i] + " x " + cart[i] + " remaining stock=" + stock[i]);
            }
        }
        System.out.println("Paid PHP " + money(cash * 100) + " Change PHP " + money(cash * 100 - total));
        return true;
    }

    static String money(int centavos) {
        return String.format("%d.%02d", centavos / 100, centavos % 100);
    }
}

class Lab07 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 7: Warehouse Stock Transfers");
        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4]; // source, destination, product, quantity
        int count = 0;
        int startTotal = total(stock);

        while (true) {
            System.out.println("1 Transfer 2 Stock 3 History 0 Exit");
            int choice = Input.readInt(sc, "Choice: ", 0, 3);
            if (choice == 0) break;

            if (choice == 1) {
                int from = Input.readInt(sc, "Source warehouse: ", 1, 3) - 1;
                int to = Input.readInt(sc, "Destination warehouse: ", 1, 3) - 1;
                int product = Input.readInt(sc, "Product: ", 1, 4) - 1;
                int qty = Input.readInt(sc, "Quantity: ", 1, 1000);
                if (transfer(stock, history, count, from, to, product, qty)) count++;
            } else if (choice == 2) {
                showStock(stock);
            } else {
                showHistory(history, count);
            }
            System.out.println("Stock conserved: " + (total(stock) == startTotal) + " total=" + total(stock));
        }
    }

    // Checks everything first, then updates both warehouses
    static boolean transfer(int[][] stock, int[][] history, int count,
                            int from, int to, int product, int qty) {
        if (from == to) {
            System.out.println("Rejected: warehouses must be different.");
        } else if (qty > stock[from][product]) {
            System.out.println("Rejected: not enough source stock.");
        } else if (stock[to][product] + qty > 1000) {
            System.out.println("Rejected: destination capacity is 1000.");
        } else if (count >= history.length) {
            System.out.println("Rejected: history is full.");
        } else {
            stock[from][product] -= qty;
            stock[to][product] += qty;
            history[count][0] = from + 1;
            history[count][1] = to + 1;
            history[count][2] = product + 1;
            history[count][3] = qty;
            System.out.println("Transfer recorded.");
            return true;
        }
        return false;
    }

    static int total(int[][] stock) {
        int sum = 0;
        for (int w = 0; w < stock.length; w++) {
            for (int p = 0; p < stock[w].length; p++) {
                sum += stock[w][p];
            }
        }
        return sum;
    }

    static void showStock(int[][] stock) {
        for (int w = 0; w < stock.length; w++) {
            System.out.print("Warehouse " + (w + 1) + ":");
            for (int p = 0; p < stock[w].length; p++) {
                System.out.print(" " + stock[w][p]);
            }
            System.out.println();
        }
        for (int p = 0; p < 4; p++) {
            int sum = 0;
            for (int w = 0; w < 3; w++) {
                sum += stock[w][p];
            }
            System.out.println("Product " + (p + 1) + " total=" + sum);
        }
    }

    static void showHistory(int[][] history, int count) {
        if (count == 0) System.out.println("No transfers yet.");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + " from=" + history[i][0] + " to=" + history[i][1]
                    + " product=" + history[i][2] + " quantity=" + history[i][3]);
        }
    }
}

class Lab08 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 8: Student Performance Analyzer");
        int n = Input.readInt(sc, "Students: ", 2, 10);
        int[][] marks = new int[n][4];
        double[] average = new double[n];
        int[] order = new int[n];

        for (int i = 0; i < n; i++) {
            int total = 0;
            for (int j = 0; j < 4; j++) {
                marks[i][j] = Input.readInt(sc, "Student " + (i + 1) + " subject " + (j + 1) + ": ", 0, 100);
                total += marks[i][j];
            }
            average[i] = total / 4.0;
            order[i] = i;
        }

        // Bubble sort the indices, highest average first
        for (int pass = 0; pass < n - 1; pass++) {
            for (int i = 0; i < n - 1 - pass; i++) {
                if (average[order[i]] < average[order[i + 1]]) {
                    int temp = order[i];
                    order[i] = order[i + 1];
                    order[i + 1] = temp;
                }
            }
        }

        int rank = 1;
        for (int i = 0; i < n; i++) {
            int s = order[i];
            if (i > 0 && average[s] != average[order[i - 1]]) rank = i + 1;
            String status = isQualified(marks[s], average[s]) ? "Qualified" : "Not Qualified";
            System.out.printf("Rank %d Student %d Average %.2f %s%n", rank, s + 1, average[s], status);
        }

        double[] subjectAverage = new double[4];
        for (int j = 0; j < 4; j++) {
            int total = 0;
            for (int i = 0; i < n; i++) {
                total += marks[i][j];
            }
            subjectAverage[j] = (double) total / n;
            System.out.printf("Subject %d average %.2f%n", j + 1, subjectAverage[j]);
        }

        double lowest = subjectAverage[0];
        for (int j = 1; j < 4; j++) {
            if (subjectAverage[j] < lowest) lowest = subjectAverage[j];
        }
        System.out.print("Lowest average subject:");
        for (int j = 0; j < 4; j++) {
            if (subjectAverage[j] == lowest) System.out.print(" " + (j + 1));
        }
        System.out.println();
    }

    static boolean isQualified(int[] scores, double average) {
        for (int j = 0; j < scores.length; j++) {
            if (scores[j] < 60) return false;
        }
        return average >= 75;
    }
}

class Lab09 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 9: Consecutive Theater Reservations");
        int[][] seats = new int[5][8]; // 0 = available, otherwise booking ID
        int nextId = 1;

        while (true) {
            System.out.println("1 Book group 2 Cancel ID 3 Display 0 Exit");
            int choice = Input.readInt(sc, "Choice: ", 0, 3);
            if (choice == 0) break;

            if (choice == 1) {
                int size = Input.readInt(sc, "Group size: ", 1, 8);
                if (book(seats, size, nextId)) {
                    nextId++;
                } else {
                    System.out.println("No consecutive block available.");
                }
            } else if (choice == 2) {
                int id = Input.readInt(sc, "Booking ID: ", 1, 1000000);
                int cancelled = cancel(seats, id);
                if (cancelled == 0) {
                    System.out.println("Unknown or already cancelled ID.");
                } else {
                    System.out.println("Cancelled seats: " + cancelled);
                }
            }
            display(seats);
        }
    }

    // Finds the first free block, row by row, left to right
    static boolean book(int[][] seats, int size, int id) {
        for (int r = 0; r < seats.length; r++) {
            int free = 0;
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == 0) {
                    free++;
                } else {
                    free = 0;
                }
                if (free == size) {
                    int start = c - size + 1;
                    for (int k = start; k <= c; k++) {
                        seats[r][k] = id;
                    }
                    System.out.println("Booking " + id + " row " + (r + 1) + " seats " + (start + 1) + " to " + (c + 1));
                    return true;
                }
            }
        }
        return false;
    }

    static int cancel(int[][] seats, int id) {
        int count = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == id) {
                    seats[r][c] = 0;
                    count++;
                }
            }
        }
        return count;
    }

    static void display(int[][] seats) {
        int available = 0;
        for (int r = 0; r < seats.length; r++) {
            System.out.print(" ");
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(" " + seats[r][c]);
                if (seats[r][c] == 0) available++;
            }
            System.out.println();
        }
        System.out.println("Available seats: " + available);
    }
}

class Lab10 {
    public static void run(Scanner sc) {
        System.out.println("\nProgram 10: Weekly Inventory and Lost Sales");
        int[] stock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};
        int[] opening = {10, 15, 20};

        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];

        // Simulate each day in order
        for (int d = 0; d < 7; d++) {
            for (int p = 0; p < 3; p++) {
                System.out.println("Day " + (d + 1) + " product " + (p + 1));
                received[p][d] = Input.readInt(sc, "Delivery: ", 0, 1000);
                demand[p][d] = Input.readInt(sc, "Demand: ", 0, 1000);

                int available = stock[p] + received[p][d];
                sold[p][d] = Math.min(demand[p][d], available);
                closing[p][d] = available - sold[p][d];
                stock[p] = closing[p][d];

                System.out.println("Sold=" + sold[p][d] + " Lost=" + (demand[p][d] - sold[p][d])
                        + " Closing=" + closing[p][d]);
            }
        }

        // Report per product
        for (int p = 0; p < 3; p++) {
            int delivered = 0;
            int units = 0;
            int lost = 0;
            for (int d = 0; d < 7; d++) {
                delivered += received[p][d];
                units += sold[p][d];
                lost += demand[p][d] - sold[p][d];
            }
            boolean balanced = opening[p] + delivered - units == stock[p];
            System.out.println("Product " + (p + 1) + " sold=" + units + " lost=" + lost
                    + " revenue PHP " + (units * price[p]) + " final=" + stock[p] + " balanced=" + balanced);
            if (stock[p] <= reorder[p]) {
                System.out.println("LOW STOCK product " + (p + 1));
            }
        }

        // Report per day
        int[] dayRevenue = new int[7];
        int highest = 0;
        int weekRevenue = 0;
        for (int d = 0; d < 7; d++) {
            for (int p = 0; p < 3; p++) {
                dayRevenue[d] += sold[p][d] * price[p];
            }
            weekRevenue += dayRevenue[d];
            if (dayRevenue[d] > highest) highest = dayRevenue[d];
            System.out.println("Day " + (d + 1) + " revenue PHP " + dayRevenue[d]);
        }
        System.out.println("Weekly revenue PHP " + weekRevenue);

        System.out.print("Highest revenue day:");
        for (int d = 0; d < 7; d++) {
            if (dayRevenue[d] == highest) System.out.print(" " + (d + 1));
        }
        System.out.println();
    }
}

class Input {
    static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                if (value >= min && value <= max) return value;
            } else {
                sc.next();
            }
            System.out.println("Invalid input. Enter " + min + " to " + max + ".");
        }
    }
}
