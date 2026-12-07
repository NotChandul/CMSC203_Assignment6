import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

public class CircusDriverApp_GUI extends Application {

    private Circus circus = new Circus();
    private VBox animalListBox;
    private TextArea outputArea;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        stage.setTitle("Bob's Circus Management System");

        // ================= OUTPUT AREA =================
        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(770);

        // ================= MENU BUTTONS =================
        Button addAnimalBtn = new Button("Add Animal");
        Button addPersonBtn = new Button("Add Person");
        Button addBuildingBtn = new Button("Add Building");
        Button ticketBtn = new Button("Generate Ticket");

        Button displayAnimalsBtn = new Button("Display All Animals");
        Button displayPersonsBtn = new Button("Display All Persons");
        Button displayBuildingsBtn = new Button("Display All Buildings");

        Button sortAgeBtn = new Button("Sort Animals by Age");
        Button sortNameBtn = new Button("Sort Animals by Name");
        Button searchBtn = new Button("Search Animal by Name");

        Button exitBtn = new Button("Exit");

        FlowPane menu = new FlowPane(10, 10,
                addAnimalBtn, addPersonBtn, addBuildingBtn, ticketBtn,
                displayAnimalsBtn, displayPersonsBtn, displayBuildingsBtn,
                sortAgeBtn, sortNameBtn, searchBtn, exitBtn
        );
        menu.setAlignment(Pos.CENTER);

        VBox leftPanel = new VBox(10, menu, outputArea);
        leftPanel.setPrefWidth(600);

        // ================= ANIMAL DISPLAY =================
        animalListBox = new VBox(8);
        animalListBox.setPadding(new Insets(10));

        ScrollPane animalScrollPane = new ScrollPane(animalListBox);
        animalScrollPane.setFitToWidth(true);
        animalScrollPane.setPrefHeight(800);

        VBox animalPanel = new VBox(8,
                new Label("Image + Details"),
                animalScrollPane
        );
        animalPanel.setPrefHeight(850);
        animalPanel.setPadding(new Insets(10));
        animalPanel.setStyle("-fx-border-color: gray;");

        // ================= ROOT =================
        HBox root = new HBox(15, leftPanel, animalPanel);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 800, 600));
        stage.show();

        // ================= ACTIONS =================
        addAnimalBtn.setOnAction(e -> handleAddAnimal());
        addPersonBtn.setOnAction(e -> handleAddPerson());
        addBuildingBtn.setOnAction(e -> handleAddBuilding());
        ticketBtn.setOnAction(e -> handleGenerateTicket());

        displayAnimalsBtn.setOnAction(e -> {
            displayAnimalsWithImages();
            outputArea.setText(captureConsole(circus::displayAllAnimals));
        });

        displayPersonsBtn.setOnAction(e -> {
        	displayPersonsWithImages();
        	outputArea.setText(captureConsole(circus::displayAllPersons));
        });

        displayBuildingsBtn.setOnAction(e -> {
        	displayBuildingsWithImages();
        	outputArea.setText(captureConsole(circus::displayAllBuildings));
        });

        sortAgeBtn.setOnAction(e -> circus.sortAnimalsByAge());
        sortNameBtn.setOnAction(e -> circus.sortAnimalsByName());
        searchBtn.setOnAction(e -> handleSearchAnimal());
        exitBtn.setOnAction(e -> stage.close());
    }

    // ==================== TICKET GENERATION ====================
    
    //--------------------------
    /**
     * 
     * Added methods.
     */
    
    
    private String captureConsole(Runnable action) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        System.setOut(new PrintStream(baos));
        try {
            action.run();
        } finally {
            System.setOut(oldOut);
        }
        return baos.toString();
    }

    private String inputText(String prompt) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Confirmation");
        dialog.setHeaderText(prompt);
        Optional<String> result = dialog.showAndWait();
        return result.orElse("").trim();
    }

    private int inputInt(String prompt) {
        while (true) {
            String raw = inputText(prompt);
            try {
                int val = Integer.parseInt(raw);
                if (val < 0) {
                    throw new CustomInputMismatchException("Value cannot be negative.");
                }
                return val;
            } catch (NumberFormatException | CustomInputMismatchException ex) {
                showError("Invalid Integer Input", "Please enter a valid non-negative whole number.");
            }
        }
    }

    private double inputDouble(String prompt) {
        while (true) {
            String raw = inputText(prompt);
            try {
                double val = Double.parseDouble(raw);
                if (val < 0) {
                    throw new CustomInputMismatchException("Value cannot be negative.");
                }
                return val;
            } catch (NumberFormatException | CustomInputMismatchException ex) {
                showError("Invalid Number Input", "Please enter a valid non-negative number.");
            }
        }
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private VBox createMediaCard(String imagePath, String caption) {
        VBox card = new VBox(5);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(8));
        card.setStyle("-fx-border-color: lightgray; -fx-background-color: white;");

        if (imagePath != null && !imagePath.isBlank()) {
            try {
                java.io.File file = new java.io.File(imagePath);
                Image img = file.exists()
                        ? new Image(file.toURI().toString(), 180, 150, true, true)
                        : new Image(imagePath, 180, 150, true, true);
                if (!img.isError()) {
                    ImageView imageView = new ImageView(img);
                    imageView.setFitWidth(180);
                    imageView.setFitHeight(150);
                    imageView.setPreserveRatio(true);
                    card.getChildren().add(imageView);
                }
            } catch (Exception ignored) {
            }
        }

        card.getChildren().add(new Label(caption));
        return card;
    }
    //-------------------------------------------
    
    private void handleGenerateTicket() {

        animalListBox.getChildren().clear();

        StringBuilder allDetails = new StringBuilder();
        allDetails.append("Ticket Calculation Details:\n");
        allDetails.append("---------------------------\n");

        boolean moreTickets = true;

        while (moreTickets) {

            List<String> dayChoices = new ArrayList<>();
            for (DayOfWeek d : DayOfWeek.values()) {
                int pct = (int) (d.getDiscount() * 100);
                dayChoices.add(d.name().charAt(0) + d.name().substring(1).toLowerCase()
                        + " (" + pct + "% discount)");
            }

            ChoiceDialog<String> dayDialog = new ChoiceDialog<>(dayChoices.get(0), dayChoices);
            dayDialog.setHeaderText("Select Day of Week");
            Optional<String> dayOpt = dayDialog.showAndWait();
            if (dayOpt.isEmpty()) break;

            String selectedDay = dayOpt.get();
            String day = selectedDay.split(" ")[0];

            List<String> customerChoices = List.of(
                    "Child (10% discount)",
                    "Student (10% discount)",
                    "Adult",
                    "Senior (5% discount)"
            );

            ChoiceDialog<String> customerDialog = new ChoiceDialog<>(customerChoices.get(0), customerChoices);
            customerDialog.setHeaderText("Select Customer Type");
            Optional<String> customerOpt = customerDialog.showAndWait();
            if (customerOpt.isEmpty()) break;

            String customerTypeSelected = customerOpt.get();

            double customerDiscount = switch (customerTypeSelected) {
                case "Child (10% discount)", "Student (10% discount)" -> 0.10;
                case "Senior (5% discount)" -> 0.05;
                default -> 0.0;
            };

            List<String> seatChoices = List.of(
                    "Lower Level",
                    "T-Level",
                    "Upper Level"
            );

            ChoiceDialog<String> seatDialog = new ChoiceDialog<>(seatChoices.get(0), seatChoices);
            seatDialog.setHeaderText("Select Seat Level");
            Optional<String> seatOpt = seatDialog.showAndWait();
            if (seatOpt.isEmpty()) break;

            String seatLevel = seatOpt.get();

            double basePrice = inputDouble("Enter base price:");
            int ticketCount = inputInt("Enter number of tickets:");

            double singleTicketPrice = calculateTicketPrice(day, basePrice, seatLevel, customerDiscount);
            double totalPrice = singleTicketPrice * ticketCount;

            allDetails.append(getSingleTicketDetails(day, basePrice, seatLevel, customerDiscount));
            allDetails.append(String.format("Number of Tickets: %d%n", ticketCount));
            allDetails.append(String.format("Total Price: $%.2f%n", totalPrice));
            allDetails.append("---------------------------\n");

            Alert moreAlert = new Alert(Alert.AlertType.CONFIRMATION);
            moreAlert.setHeaderText("Do you want to buy more tickets?");
            moreAlert.setContentText("Click OK for Yes, Cancel for No");

            Optional<ButtonType> moreOpt = moreAlert.showAndWait();
            moreTickets = moreOpt.isPresent() && moreOpt.get() == ButtonType.OK;
        }

        allDetails.append("\nEnjoy the show!");
        outputArea.setText(allDetails.toString());
    }


    private void handleAddAnimal() {
        ChoiceDialog<String> dialog =
                new ChoiceDialog<>("Dog", "Dog", "Horse", "Bird", "Lion");
        dialog.setHeaderText("Select Animal Type");
        Optional<String> type = dialog.showAndWait();
        if (type.isEmpty()) return;

        String name = inputText("Enter name:");
        int age = inputInt("Enter age:");
        String species = inputText("Enter species:");
        String color = inputText("Enter color:");
        String imagePath = inputText("Enter image file path:");

        Animal animal = switch (type.get()) {
            case "Dog" -> new Dog(name, age, species, color, imagePath);
            case "Horse" -> new Horse(name, age, species, color, imagePath);
            case "Bird" -> new Bird(name, age, species, color, imagePath);
            case "Lion" -> new Lion(name, age, species, color, imagePath);
            default -> null;
        };

        if (animal != null) circus.addAnimal(animal);
    }

    private void handleAddPerson() {
    
    	ChoiceDialog<String> dialog =
                new ChoiceDialog<>("Clerk", "Clerk", "Acrobatic");
        dialog.setHeaderText("Select Person Type");
        Optional<String> type = dialog.showAndWait();
        if (type.isEmpty()) return;

        String name = inputText("Enter name:");
        int age = inputInt("Enter age:");
        String job = inputText("Enter job:");
        int yearsWorked = inputInt("Enter years worked:");
        String imagePath = inputText("Enter image file path:");

        Person person = switch (type.get()) {
            case "Clerk" -> new Clerk(name, age, yearsWorked, job, imagePath);
            case "Acrobatic" -> new Acrobatic(name, age, yearsWorked, job, imagePath);
            default -> null;
        };

        if (person != null) circus.addPerson(person);
    }

    private void handleAddBuilding() {
        
    	ChoiceDialog<String> dialog =
                new ChoiceDialog<>("Arena", "Arena", "TicketingOffice");
        dialog.setHeaderText("Select Building Type");
        Optional<String> type = dialog.showAndWait();
        if (type.isEmpty()) return;

        String color = inputText("Enter color:");
        double length = inputInt("Enter length:");
        double width = inputDouble("Enter width:");
        String imagePath = inputText("Enter image file path:");

        Building building = switch (type.get()) {
            case "Arena" -> new Arena(color, length, width, imagePath);
            case "TicketingOffice" -> new TicketingOffice(color, length, width, imagePath);
            default -> null;
        };

        if (building != null) circus.addBuilding(building);
    }

    private void displayAnimalsWithImages() {
        animalListBox.getChildren().clear();
        for (Animal a: circus.getAnimals()) {
        	animalListBox.getChildren().add(createMediaCard(a.getImagePath(), a.getName()));
        }
    }

    
    private void displayPersonsWithImages() {
    	animalListBox.getChildren().clear();
        for (Person p: circus.getPersons()) {
        	animalListBox.getChildren().add(createMediaCard(p.getImagePath(), p.getName()));
        }
    }

    
    

    private void displayBuildingsWithImages() {        
    	animalListBox.getChildren().clear();
        for (Building b: circus.getBuildings()) {
        	animalListBox.getChildren().add(createMediaCard(b.getImagePath(), b.getBuildingType()));
        }     
    }


    
    private void handleSearchAnimal() {
        String searchName = inputText("Enter animal name:");
        if (searchName.isEmpty()) {
        	return;
        }
        
        Animal found = circus.searchAnimalByName(searchName);
        animalListBox.getChildren().clear();
        
        if(found != null) {
        	animalListBox.getChildren().add(createMediaCard(found.getImagePath(), found.getName()));
        	String details = "Animal Details:\n"
        			+ "-----------------\n"
        			+ "Name: " + found.getName() + "\n"
        			+ "Age: " + found.getAge() + "\n"
        			+ "Species: " + found.getSpecies() + "\n"
                    + "Color: " + found.getColor() + "\n"
                    + captureConsole(() -> {
                        found.makeSound();
                        found.move();
                    });
            outputArea.setText(details);
        } else {
            outputArea.setText("No animal found with the name: " + searchName);
        }
    }

    
    private double calculateTicketPrice(String dayOfWeek, double basePrice, String seatLevel, double customerDiscount) {
        double dayDiscount = 0.0;
        
        try {
        	dayDiscount = DayOfWeek.valueOf(dayOfWeek.toUpperCase()).getDiscount();
        } 
        catch (IllegalArgumentException ignored) {
        	
        }
        
        double price = basePrice;
        if (seatLevel.equalsIgnoreCase("T-Level")) {
        	price *= 2.0;
        	
        }
        else if (seatLevel.equalsIgnoreCase("Upper Level")) {
        	price *= 0.95;
        }
        
        price *= (1.0 - dayDiscount);
        price *= (1.00 - customerDiscount);
        return price;
    }

    private String getSingleTicketDetails(String dayOfWeek, double basePrice, String seatLevel, double customerDiscount) {
double dayDiscount = 0.0;
        
        try {
        	dayDiscount = DayOfWeek.valueOf(dayOfWeek.toUpperCase()).getDiscount();
        }  
        catch (IllegalArgumentException ignored) {
        	
        }
        
        int dayPCT = (int) Math.round(dayDiscount * 100);
        int custPCT = (int) Math.round(customerDiscount * 100);
        
        return String.format("Day: %s, Day Discount: %d%%, Customer Type Discount: %d%%, Seat: %s, Base: $%.2f",
        		dayOfWeek.toUpperCase(), dayPCT, custPCT, seatLevel, basePrice);
    }
    
}

