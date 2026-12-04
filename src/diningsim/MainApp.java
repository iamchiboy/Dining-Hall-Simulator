package diningsim;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List; 
import java.util.Map; 

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application; 
import javafx.geometry.Insets; 
import javafx.geometry.Pos; 
import javafx.scene.Node; 
import javafx.scene.Scene; 
import javafx.scene.control.Alert; 
import javafx.scene.control.Button; 
import javafx.scene.control.CheckBox; 
import javafx.scene.control.Label; 
import javafx.scene.control.ScrollPane; 
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea; 
import javafx.scene.control.TextField; 
import javafx.scene.control.TitledPane; 
import javafx.scene.layout.BorderPane; 
import javafx.scene.layout.HBox; 
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox; 
import javafx.stage.Stage; 
import javafx.util.Duration; 

/**
 * MainApp
 * This is the main application class for the Dining Hall Queue Simulator.
 * It sets up the GUI, handles user interactions, and manages the simulation.
 */

public class MainApp extends Application {

    private Simulation simulation; 
    private List<MenuItem> menu = new ArrayList<>(); 

    private Map<MenuItem, CheckBox> checkBoxes = new LinkedHashMap<>();
    private Map<MenuItem, Spinner<Integer>> spinners = new LinkedHashMap<>();
    private List<MenuItem> tickOrder = new ArrayList<>();
    private Map<String, Label> queueLabels = new LinkedHashMap<>();
    private TextField nameField;
    private TextField idField;
    private Label totalServedLabel;
    private Label avgWaitLabel;
    private Label statusLabel;
    private TextArea logArea;
    private Button startButton;
    private Button stopButton;
    private Button sampleButton;
    private Timeline timeline;

    public static void main(String[] args) {
        launch(args);
    }
   
    @Override
    public void start(Stage stage) {
        simulation = new Simulation(new QueueManager()); 
        menu = SampleData.createMenu(); 
        timeline = new Timeline(new KeyFrame(Duration.millis(Constants.TICK_MILLIS), e -> {
            simulation.tick();
            refreshDisplay();
        }));
        // repeats forever
        timeline.setCycleCount(Timeline.INDEFINITE);

        Label title = new Label("Dining Hall Queue Simulator - Akonor Cafeteria, Ashesi University");
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));
        root.setTop(title);
        root.setLeft(buildOrderPanel());
        root.setCenter(new VBox(15, buildQueuePanel(), buildStatsPanel(), buildLogPanel()));
        root.setBottom(buildControlBar());
        stage.setScene(new Scene(root, 1000, 700));
        stage.setTitle("Dining Hall Queue Simulator");
        stage.show();
        refreshDisplay();

    }


    @Override
    public void stop() {
        timeline.stop();
    }


    //a panel that allows the user to place an order
    private Node buildOrderPanel() {
        nameField = new TextField();
        nameField.setPromptText("Enter your name...");
        idField = new TextField();
        idField.setPromptText("8 digits");
        idField.setPrefColumnCount(8);
        HBox idRow = new HBox(5, new Label(Constants.STUDENT_ID_PREFIX), idField);
        VBox itemsBox = new VBox(8);

        for (String category : Constants.CATEGORIES) {
            itemsBox.getChildren().add(new Label(category));
            for (MenuItem item : menu) {
                if (item.getCategory().equals(category)) {
                    CheckBox box = new CheckBox(item.toString() + " - GHC" + item.getPrice());
                    Spinner<Integer> spinner = new Spinner<> (Constants.MIN_QUANTITY, Constants.MAX_QUANTITY, 1);
                    spinner.setPrefWidth(75);
                    spinner.setDisable(true);
                    box.selectedProperty().addListener((observable, wasSelected, isSelected) -> {
                        if (isSelected) {
                            tickOrder.add(item);
                            spinner.setDisable(false);

                        } else {
                            tickOrder.remove(item);
                            spinner.setDisable(true);
                        }
                    });

                    checkBoxes.put(item, box);
                    spinners.put(item, spinner);
                    itemsBox.getChildren().add(new HBox(10, box, spinner));

                }
            }
        }

        ScrollPane scroll = new ScrollPane(itemsBox);
        scroll.setPrefHeight(380);
        Button submitButton = new Button("Submit Order");
        submitButton.setOnAction(e -> handleSubmit());
        
        VBox content = new VBox(10, new Label("Student Name:"), nameField,
                new Label("Student ID:"), idRow,
                new Label("Select Items:"), scroll, submitButton);
        content.setPadding(new Insets(10));
        TitledPane panel = new TitledPane("Place Order", content);
        panel.setCollapsible(false);
        return panel;

    }


    //a panel that shows the number of students in each queue
    private Node buildQueuePanel() {
        HBox row = new HBox(30);
        row.setPadding(new Insets(10));
        for (String category : Constants.CATEGORIES) {
            Label countLabel = new Label("0");
            countLabel.setStyle("-fx-font-size: 36px; -fx-font-weight: bold;");
            queueLabels.put(category, countLabel);
            VBox box = new VBox(5, new Label(category + " Counter"), countLabel, new Label("in queue"));
            box.setAlignment(Pos.CENTER);
            row.getChildren().add(box);

        }
        TitledPane panel = new TitledPane("Queue Status", row);
        panel.setCollapsible(false);
        return panel;

    }


    //a panel that shows the total students served and average wait time
    private Node buildStatsPanel() {
        totalServedLabel = new Label("0");
        avgWaitLabel = new Label("0.0 min");
        totalServedLabel.setStyle("-fx-font-size: 30px; -fx-font-weight: bold;");
        avgWaitLabel.setStyle("-fx-font-size: 30px; -fx-font-weight: bold;");

        VBox served = new VBox(5, new Label("Total Students Served"), totalServedLabel);
        VBox wait = new VBox(5, new Label("Average Wait Time"), avgWaitLabel);
        HBox row = new HBox(60, served, wait);
        row.setPadding(new Insets(10));
        TitledPane panel = new TitledPane("Statistics", row);
        panel.setCollapsible(false);
        return panel;

    }


    // a panel that shows the log of orders
    private Node buildLogPanel() {
        logArea = new TextArea();
        logArea.setEditable(false);
        logArea.setWrapText(true);
        logArea.setPrefRowCount(8);
        logArea.setMaxHeight(Double.MAX_VALUE);

        TitledPane panel = new TitledPane("Order Log", logArea);
        panel.setCollapsible(false);
        panel.setMaxHeight(Double.MAX_VALUE);
        VBox.setVgrow(panel, Priority.ALWAYS); 
        return panel;
    }


    // a control bar with start and stop buttons and a status label
    private Node buildControlBar() {
    startButton = new Button("Start Simulation");
    startButton.setOnAction(e -> handleStart());
    stopButton = new Button("Stop Simulation");
    stopButton.setOnAction(e -> handleStop());
    stopButton.setDisable(true);
    statusLabel = new Label("Simulation Ready...");
    sampleButton = new Button("Load Sample Data");
    sampleButton.setOnAction(e -> loadSampleOrder());

    HBox bar = new HBox(15, new Label("Simulation Control:"), startButton, stopButton, statusLabel, sampleButton);
    bar.setPadding(new Insets(10));
    bar.setAlignment(Pos.CENTER_LEFT);
    return bar;
    }


    // Starts the simulation and updates the GUI accordingly
    private void handleStart() {
        simulation.startSimulation();
        timeline.play();
        startButton.setDisable(true);
        stopButton.setDisable(false);
        statusLabel.setText("Simulation Running...");
        
    }


    // Stops the simulation, shows a summary alert, and resets the GUI
    private void handleStop() {
        simulation.stopSimulation();
        timeline.stop();
        startButton.setDisable(false);
        stopButton.setDisable(true);
        statusLabel.setText("Simulation Stopped");
        refreshDisplay();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Simulation Summary");
        alert.setHeaderText("Performance statistics");
        alert.setContentText(simulation.getSummaryReport());
        alert.showAndWait();
    }


    // Handles the submission of a new order from the form
    private void handleSubmit() {
        String studentId = Constants.STUDENT_ID_PREFIX + idField.getText().trim();
        Map<MenuItem, Integer> chosen = new LinkedHashMap<> ();
        for (MenuItem item : tickOrder) {
            chosen.put(item, spinners.get(item).getValue());
        }

        try {
            Order order = simulation.placeOrderFor(nameField.getText(), studentId, chosen);
            addToLog(order);
            clearForm();
            refreshDisplay();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        
        }

    }

    
    // Adds a new order entry to the log area at the top
    private void addToLog(Order order) {
        String entry = "Order " + order.getOrderId() + " placed for " + order.getStudent().getName()
        + " -- Items: " + order.getItemsOrdered()
        + " (GH₵" + String.format("%.2f", order.getTotalPrice()) + ")\n\n";
        logArea.insertText(0, entry);
        logArea.setScrollTop(0);
    }


    // Updates the queue length labels and statistics labels
    private void refreshDisplay() {
        for (String category : Constants.CATEGORIES) {
            queueLabels.get(category).setText(String.valueOf(simulation.getQueueLength(category)));
        }
        totalServedLabel.setText(String.valueOf(simulation.getTotalStudentsServed()));
        avgWaitLabel.setText(String.format("%.1f", simulation.getOverallAverageWaitingTime()) + " min");

    }
    

    // Clears the order form fields and resets checkboxes and spinners
    private void clearForm() {
        nameField.clear();
        idField.clear();
        for (CheckBox box : checkBoxes.values()) {
            box.setSelected(false);
        }
        for (Spinner<Integer> spinner : spinners.values()) {
            spinner.getValueFactory().setValue(1);
        }
    }

    //pop-up alert to show error messages
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    // Loads sample orders from SampleData.ORDERS
    private void loadSampleOrder(){
        for(String[] row: SampleData.ORDERS){
            String name = row[0];
            String id = row[1];
            Map<MenuItem, Integer> chosen = new LinkedHashMap<>();
            for(int i=2; i<row.length; i++){
                int t = row[i].indexOf(':');
                String itemId = row[i].substring(0, t);
                int quantity = Integer.parseInt(row[i].substring(t + 1));
                MenuItem item = findMenuItem(itemId);
                if(item != null){
                    chosen.put(item, quantity);
                }
            }
            try{
                Order order = simulation.placeOrderFor(name, id, chosen);
                addToLog(order);
            } catch (IllegalArgumentException ex) {
                showError(ex.getMessage());
            }
        }

        sampleButton.setDisable(true);
        statusLabel.setText("Sample data loaded: " + SampleData.ORDERS.length + " students");
        refreshDisplay();
    }

    private MenuItem findMenuItem(String itemId) {
    for (MenuItem item : menu) {
        if (item.getItemId().equals(itemId)) {
            return item;
        }
    }
    return null;
}


}
