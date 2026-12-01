import java.util.ArrayList;
import java.util.Scanner;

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
            System.out.println("---- | WEEK 15 - F-ACTIVITY 2 - OOP | ----");
            System.out.println("[1] Animal Sound Simulator");
            System.out.println("[2] Area Calculator");
            System.out.println("[3] Employee Pay Calculator");
            System.out.println("[4] Delivery Fee Calculator");
            System.out.println("[5] Student Grade Calculator");
            System.out.println("[6] Vehicle Rental Billing System");
            System.out.println("[7] Bank Account Withdrawal Simulator");
            System.out.println("[8] Library Late Fee System");
            System.out.println("[9] Online Store Checkout System");
            System.out.println("[10] Campus Utility Billing System");
            System.out.println("[0] Exit");

            choice = readNumber(input, "Choice: ", 0, 10);

            System.out.println();

            if (choice == 1) {
                AnimalDemo.main(args);
            } else if (choice == 2) {
                ShapeDemo.main(args);
            } else if (choice == 3) {
                EmployeeDemo.main(args);
            } else if (choice == 4) {
                DeliveryDemo.main(args);
            } else if (choice == 5) {
                StudentDemo.main(args);
            } else if (choice == 6) {
                RentalDemo.main(args);
            } else if (choice == 7) {
                BankDemo.main(args);
            } else if (choice == 8) {
                LibraryDemo.main(args);
            } else if (choice == 9) {
                CheckoutDemo.main(args);
            } else if (choice == 10) {
                UtilityBillingDemo.main(args);
            } else {
                System.out.println("Thank you for using the program");
            }
            System.out.println();
        }
    }
}

class AnimalDemo {
    public static void main(String[] args) {
        try {
            Animal[] animals = {new Dog("Bruno"), new Cat("Luna")};

            for (Animal animal : animals) {
                System.out.println(animal.getName() + ": " + animal.makeSound());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Animal {
    private String name;

    public Animal(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public abstract String makeSound();
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Bark";
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Meow";
    }
}

class ShapeDemo {
    public static void main(String[] args) {
        try {
            Shape[] shapes = {new Rectangle(5, 4), new Circle(3)};

            for (Shape shape : shapes) {
                System.out.println(shape.toString() + ": " + String.format("%.2f", shape.calculateArea()));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Shape {
    private String name;

    public Shape(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private int length;
    private int width;

    public Rectangle(int length, int width) {
        super("Rectangle");
        setLength(length);
        setWidth(width);
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public void setLength(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be greater than 0.");
        }
        this.length = length;
    }

    public void setWidth(int width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be greater than 0.");
        }
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return (double) length * width;
    }

    @Override
    public String toString() {
        return getName() + " (" + length + " x " + width + ")";
    }
}

class Circle extends Shape {
    private int radius;

    public Circle(int radius) {
        super("Circle");
        setRadius(radius);
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than 0.");
        }
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return getName() + " (radius " + radius + ")";
    }
}

class EmployeeDemo {
    public static void main(String[] args) {
        try {
            Employee[] employees = {
                new SalariedEmployee("E101", "Ana", 15000),
                new HourlyEmployee("E102", "Ben", 20, 200)
            };

            for (Employee employee : employees) {
                System.out.println(employee.getEmployeeId() + " | " + employee.getName() + " | PHP "
                        + String.format("%,.2f", employee.calculatePay()) + employee.getPayDetails());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        setEmployeeId(employeeId);
        setName(name);
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public void setEmployeeId(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be empty.");
        }
        this.employeeId = employeeId.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public abstract double calculatePay();

    public String getPayDetails() {
        return "";
    }
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        setFixedPay(fixedPay);
    }

    public double getFixedPay() {
        return fixedPay;
    }

    public void setFixedPay(double fixedPay) {
        if (fixedPay < 0) {
            throw new IllegalArgumentException("Fixed pay cannot be negative.");
        }
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {
    private int hoursWorked;
    private int hourlyRate;

    public HourlyEmployee(String employeeId, String name, int hoursWorked, int hourlyRate) {
        super(employeeId, name);
        setHoursWorked(hoursWorked);
        setHourlyRate(hourlyRate);
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public int getHourlyRate() {
        return hourlyRate;
    }

    public void setHoursWorked(int hoursWorked) {
        if (hoursWorked < 0) {
            throw new IllegalArgumentException("Hours worked cannot be negative.");
        }
        this.hoursWorked = hoursWorked;
    }

    public void setHourlyRate(int hourlyRate) {
        if (hourlyRate < 0) {
            throw new IllegalArgumentException("Hourly rate cannot be negative.");
        }
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return (double) hoursWorked * hourlyRate;
    }

    @Override
    public String getPayDetails() {
        return " (" + hoursWorked + " hours at PHP " + hourlyRate + " per hour)";
    }
}

class DeliveryDemo {
    public static void main(String[] args) {
        try {
            Delivery[] deliveries = {
                new StandardDelivery("D101", 80),
                new ExpressDelivery("D102", 80, 50)
            };

            for (Delivery delivery : deliveries) {
                System.out.println(delivery.getTrackingNumber() + " | " + delivery.getType() + " | PHP "
                        + String.format("%,.2f", delivery.calculateFee()) + delivery.getFeeDetails());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) {
        setTrackingNumber(trackingNumber);
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        if (trackingNumber == null || trackingNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Tracking number cannot be empty.");
        }
        this.trackingNumber = trackingNumber.trim();
    }

    public abstract double calculateFee();

    public abstract String getType();

    public String getFeeDetails() {
        return "";
    }
}

class StandardDelivery extends Delivery {
    private int baseFee;

    public StandardDelivery(String trackingNumber, int baseFee) {
        super(trackingNumber);
        setBaseFee(baseFee);
    }

    public int getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(int baseFee) {
        if (baseFee < 0) {
            throw new IllegalArgumentException("Base fee cannot be negative.");
        }
        this.baseFee = baseFee;
    }

    @Override
    public double calculateFee() {
        return baseFee;
    }

    @Override
    public String getType() {
        return "Standard";
    }
}

class ExpressDelivery extends Delivery {
    private int baseFee;
    private int expressSurcharge;

    public ExpressDelivery(String trackingNumber, int baseFee, int expressSurcharge) {
        super(trackingNumber);
        setBaseFee(baseFee);
        setExpressSurcharge(expressSurcharge);
    }

    public int getBaseFee() {
        return baseFee;
    }

    public int getExpressSurcharge() {
        return expressSurcharge;
    }

    public void setBaseFee(int baseFee) {
        if (baseFee < 0) {
            throw new IllegalArgumentException("Base fee cannot be negative.");
        }
        this.baseFee = baseFee;
    }

    public void setExpressSurcharge(int expressSurcharge) {
        if (expressSurcharge < 0) {
            throw new IllegalArgumentException("Express surcharge cannot be negative.");
        }
        this.expressSurcharge = expressSurcharge;
    }

    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }

    @Override
    public String getType() {
        return "Express";
    }

    @Override
    public String getFeeDetails() {
        return " (PHP " + baseFee + " base fee plus PHP " + expressSurcharge + " surcharge)";
    }
}

class StudentDemo {
    public static void main(String[] args) {
        try {
            Student[] students = {
                new LectureStudent("S101", "Mia", 80, 90),
                new LabStudent("S102", "Leo", 85, 95)
            };

            for (Student student : students) {
                System.out.println(student.getStudentId() + " | " + student.getName() + " | "
                        + String.format("%.2f", student.calculateGrade()) + student.getGradeDetails());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        setStudentId(studentId);
        setName(name);
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        this.studentId = studentId.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    protected int checkScore(int score, String scoreName) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(scoreName + " must be from 0 to 100.");
        }
        return score;
    }

    public abstract double calculateGrade();

    public String getGradeDetails() {
        return "";
    }
}

class LectureStudent extends Student {
    private static final double QUIZ_WEIGHT = 0.40;
    private static final double EXAM_WEIGHT = 0.60;

    private int quizScore;
    private int examScore;

    public LectureStudent(String studentId, String name, int quizScore, int examScore) {
        super(studentId, name);
        setQuizScore(quizScore);
        setExamScore(examScore);
    }

    public int getQuizScore() {
        return quizScore;
    }

    public int getExamScore() {
        return examScore;
    }

    public void setQuizScore(int quizScore) {
        this.quizScore = checkScore(quizScore, "Quiz score");
    }

    public void setExamScore(int examScore) {
        this.examScore = checkScore(examScore, "Exam score");
    }

    @Override
    public double calculateGrade() {
        return quizScore * QUIZ_WEIGHT + examScore * EXAM_WEIGHT;
    }

    @Override
    public String getGradeDetails() {
        return " (quiz " + quizScore + ", exam " + examScore + ")";
    }
}

class LabStudent extends Student {
    private static final double ACTIVITY_WEIGHT = 0.50;
    private static final double PRACTICAL_WEIGHT = 0.50;

    private int activityScore;
    private int practicalScore;

    public LabStudent(String studentId, String name, int activityScore, int practicalScore) {
        super(studentId, name);
        setActivityScore(activityScore);
        setPracticalScore(practicalScore);
    }

    public int getActivityScore() {
        return activityScore;
    }

    public int getPracticalScore() {
        return practicalScore;
    }

    public void setActivityScore(int activityScore) {
        this.activityScore = checkScore(activityScore, "Activity score");
    }

    public void setPracticalScore(int practicalScore) {
        this.practicalScore = checkScore(practicalScore, "Practical score");
    }

    @Override
    public double calculateGrade() {
        return activityScore * ACTIVITY_WEIGHT + practicalScore * PRACTICAL_WEIGHT;
    }

    @Override
    public String getGradeDetails() {
        return " (activity " + activityScore + ", practical " + practicalScore + ")";
    }
}

abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        this.plateNumber = plateNumber;
        setRentalDays(rentalDays);
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental period must be at least one day.");
        }
        this.rentalDays = rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private double dailyRate = 1500;

    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return getRentalDays() * dailyRate;
    }
}

class Motorcycle extends RentalVehicle {
    private double dailyRate = 600;
    private double discountRate = 0.10;
    private int discountMinimumDays = 3;

    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        double cost = getRentalDays() * dailyRate;
        if (getRentalDays() >= discountMinimumDays) {
            cost = cost - cost * discountRate;
        }
        return cost;
    }
}

class Van extends RentalVehicle {
    private double dailyRate = 2000;
    private double cleaningFee = 500;

    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return getRentalDays() * dailyRate + cleaningFee;
    }
}

class RentalDemo {
    static String money(double amount) {
        return String.format("%,.2f", amount);
    }

    public static void main(String[] args) {
        try {
            RentalVehicle[] vehicles = {
                new Car("CAR-101", 3),
                new Motorcycle("MOTO-202", 3),
                new Van("VAN-303", 3)
            };

            double total = 0;
            for (int i = 0; i < vehicles.length; i++) {
                double cost = vehicles[i].calculateRentalCost();
                total += cost;
                System.out.print(vehicles[i].getClass().getSimpleName() + " PHP " + money(cost));
                if (i < vehicles.length - 1) {
                    System.out.print(" | ");
                } else {
                    System.out.println();
                }
            }
            System.out.println("Combined total: PHP " + money(total));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be a positive amount.");
        }
        balance += amount;
    }

    protected void debit(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid amount to deduct.");
        }
        balance -= amount;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    private double minimumBalance = 500;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() - amount < minimumBalance) {
            return false;
        }
        debit(amount);
        return true;
    }
}

class CheckingAccount extends BankAccount {
    private double withdrawalFee = 20;

    public CheckingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        double totalCharge = amount + withdrawalFee;
        if (amount <= 0 || getBalance() < totalCharge) {
            return false;
        }
        debit(totalCharge);
        return true;
    }
}

class BankDemo {
    static String money(double amount) {
        return String.format("%,.2f", amount);
    }

    public static void main(String[] args) {
        try {
            BankAccount[] accounts = {
                new SavingsAccount("SAV-1001", 1000),
                new CheckingAccount("CHK-1001", 1000)
            };

            for (int i = 0; i < accounts.length; i++) {
                boolean firstAccepted = accounts[i].withdraw(400);
                double afterFirst = accounts[i].getBalance();
                boolean secondAccepted = accounts[i].withdraw(200);
                double afterSecond = accounts[i].getBalance();

                String name = accounts[i].getClass().getSimpleName().replace("Account", "");
                String firstNote = firstAccepted ? "" : " (rejected)";
                String secondNote = secondAccepted ? "" : " (rejected)";

                System.out.println(name + ": PHP " + money(afterFirst) + " after the first attempt" + firstNote
                        + " | PHP " + money(afterSecond) + " after the second" + secondNote);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }

    public abstract double calculateLateFee();

    @Override
    public String toString() {
        String dayWord = daysOverdue == 1 ? " day" : " days";
        return getClass().getSimpleName() + " (" + daysOverdue + dayWord + ")";
    }
}

class Book extends LibraryItem {
    private double feePerDay = 5;

    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * feePerDay;
    }
}

class Magazine extends LibraryItem {
    private double feePerDay = 3;
    private double maximumFee = 30;

    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        double fee = getDaysOverdue() * feePerDay;
        if (fee > maximumFee) {
            fee = maximumFee;
        }
        return fee;
    }
}

class DVD extends LibraryItem {
    private double feePerDay = 10;

    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * feePerDay;
    }
}

class LibraryDemo {
    static String money(double amount) {
        return String.format("%,.2f", amount);
    }

    public static void main(String[] args) {
        try {
            ArrayList<LibraryItem> items = new ArrayList<LibraryItem>();
            items.add(new Book("B-101", "Java Basics", 4));
            items.add(new Magazine("M-201", "Tech Monthly", 12));
            items.add(new DVD("D-301", "Documentary", 0));

            String[] entries = new String[items.size() + 1];
            double totalFees = 0;
            int itemsWithFee = 0;

            for (int i = 0; i < items.size(); i++) {
                double fee = items.get(i).calculateLateFee();
                totalFees += fee;
                if (fee > 0) {
                    itemsWithFee++;
                }
                entries[i] = items.get(i) + ": PHP " + money(fee);
            }

            String itemWord = itemsWithFee == 1 ? " item" : " items";
            entries[items.size()] = "Total: PHP " + money(totalFees) + " across " + itemsWithFee + itemWord;

            for (int i = 0; i < items.size(); i++) {
                System.out.print(entries[i]);
                if (i < items.size() - 1) {
                    System.out.print(" | ");
                } else {
                    System.out.println();
                }
            }
            System.out.println(entries[items.size()]);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least one.");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    protected static String plain(double value) {
        if (value == Math.floor(value)) {
            return String.valueOf((int) value);
        }
        return String.format("%.2f", value);
    }

    public abstract double calculateSubtotal();

    @Override
    public String toString() {
        return name + " (" + quantity + " x PHP " + plain(unitPrice) + ")";
    }
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        setDiscountPercent(discountPercent);
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount must be from 0 to 100 percent.");
        }
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateSubtotal() {
        double discountAmount = getBaseSubtotal() * discountPercent / 100;
        return getBaseSubtotal() - discountAmount;
    }

    @Override
    public String toString() {
        return getName() + " (" + getQuantity() + " x PHP " + plain(getUnitPrice()) + ", " + plain(discountPercent) + "% off)";
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int completeGroups = getQuantity() / 3;
        int remainingUnits = getQuantity() % 3;
        int chargedUnits = completeGroups * 2 + remainingUnits;
        return chargedUnits * getUnitPrice();
    }
}

class CheckoutDemo {
    static String money(double amount) {
        return String.format("%,.2f", amount);
    }

    static void printEntries(String[] entries) {
        for (int i = 0; i < entries.length; i++) {
            System.out.print(entries[i]);
            if (i % 2 == 1 || i == entries.length - 1) {
                System.out.println();
            } else {
                System.out.print(" | ");
            }
        }
    }

    public static void main(String[] args) {
        try {
            ArrayList<Product> cart = new ArrayList<Product>();
            cart.add(new RegularProduct("Regular", 100, 2));
            cart.add(new DiscountedProduct("Discounted", 200, 3, 10));
            cart.add(new BundleProduct("Bundle", 50, 7));

            String[] entries = new String[cart.size() + 1];
            double grandTotal = 0;

            for (int i = 0; i < cart.size(); i++) {
                double subtotal = cart.get(i).calculateSubtotal();
                grandTotal += subtotal;
                entries[i] = cart.get(i) + ": PHP " + money(subtotal);
            }
            entries[cart.size()] = "Grand total: PHP " + money(grandTotal);

            printEntries(entries);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    protected static String plain(double value) {
        if (value == Math.floor(value)) {
            return String.valueOf((int) value);
        }
        return String.format("%.2f", value);
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double usage;
    private double firstBlockKwh = 100;
    private double firstBlockRate = 10;
    private double extraRate = 15;

    public ElectricityAccount(String accountNumber, String accountHolder, double usage) {
        super(accountNumber, accountHolder);
        setUsage(usage);
    }

    public double getUsage() {
        return usage;
    }

    public void setUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Electricity usage cannot be negative.");
        }
        this.usage = usage;
    }

    @Override
    public double calculateBill() {
        if (usage <= firstBlockKwh) {
            return usage * firstBlockRate;
        }
        return firstBlockKwh * firstBlockRate + (usage - firstBlockKwh) * extraRate;
    }

    @Override
    public String toString() {
        return "Electricity (" + plain(usage) + " kWh)";
    }
}

class WaterAccount extends UtilityAccount {
    private double usage;
    private double firstBlockCubicMeters = 10;
    private double firstBlockRate = 20;
    private double extraRate = 35;

    public WaterAccount(String accountNumber, String accountHolder, double usage) {
        super(accountNumber, accountHolder);
        setUsage(usage);
    }

    public double getUsage() {
        return usage;
    }

    public void setUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Water usage cannot be negative.");
        }
        this.usage = usage;
    }

    @Override
    public double calculateBill() {
        if (usage <= firstBlockCubicMeters) {
            return usage * firstBlockRate;
        }
        return firstBlockCubicMeters * firstBlockRate + (usage - firstBlockCubicMeters) * extraRate;
    }

    @Override
    public String toString() {
        return "Water (" + plain(usage) + " m^3)";
    }
}

class InternetAccount extends UtilityAccount {
    private double usage;
    private double basePrice = 999;
    private double includedGb = 100;
    private double extraRate = 10;

    public InternetAccount(String accountNumber, String accountHolder, double usage) {
        super(accountNumber, accountHolder);
        setUsage(usage);
    }

    public double getUsage() {
        return usage;
    }

    public void setUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Internet usage cannot be negative.");
        }
        this.usage = usage;
    }

    @Override
    public double calculateBill() {
        if (usage <= includedGb) {
            return basePrice;
        }
        return basePrice + (usage - includedGb) * extraRate;
    }

    @Override
    public String toString() {
        return "Internet (" + plain(usage) + " GB)";
    }
}

class UtilityBillingDemo {
    static String money(double amount) {
        return String.format("%,.2f", amount);
    }

    static void printEntries(String[] entries) {
        for (int i = 0; i < entries.length; i++) {
            System.out.print(entries[i]);
            if (i % 2 == 1 || i == entries.length - 1) {
                System.out.println();
            } else {
                System.out.print(" | ");
            }
        }
    }

    public static void main(String[] args) {
        try {
            UtilityAccount[] accounts = {
                new ElectricityAccount("EL-101", "Science Building", 120),
                new WaterAccount("WA-201", "Dormitory", 15),
                new InternetAccount("IN-301", "Library", 120)
            };

            String[] entries = new String[accounts.length + 1];
            double highestBill = -1;
            String highestName = "";

            for (int i = 0; i < accounts.length; i++) {
                double bill = accounts[i].calculateBill();
                entries[i] = accounts[i] + ": PHP " + money(bill);
                if (bill > highestBill) {
                    highestBill = bill;
                    highestName = accounts[i].getClass().getSimpleName().replace("Account", "");
                }
            }
            entries[accounts.length] = "Highest bill: " + highestName + ", PHP " + money(highestBill);

            printEntries(entries);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
