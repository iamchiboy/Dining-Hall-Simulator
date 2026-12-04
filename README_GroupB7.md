# Dining Hall Queue Simulator

A JavaFX desktop application that models customer queues at the Akonor Cafeteria at Ashesi University. The simulator has separate First-In, First-Out (FIFO) queues for **Meals**, **Drinks**, and **Pastries**, and records waiting-time statistics as students place and complete orders.

## Features

- JavaFX graphical interface with a place-order form, queue counters, statistics, order log, and simulation controls
- 12-item cafeteria menu divided across three categories
- "Load Sample Data" option that submits 30 predefined student orders for testing
- Quantity selection from 1 to 10 for every menu item
- Student name and student-ID validation
- Prevention of duplicate active orders from the same student
- Counter-by-counter FIFO queue processing
- Category visits based on the order in which menu items are selected
- One-second real time represented as one simulated minute
- Live queue, served-student, and average-wait displays
- A summary report after the simulation is stopped


## How to Use

1. Enter the student's name.
2. Enter exactly eight digits in the student-ID field. The interface automatically adds the `STU-` prefix, for example `STU-12345678`.
3. Tick one or more menu items and use the quantity controls to choose a quantity for each selected item.
4. Click **Submit Order** to add the student to their required counter queues.
5. Click **Start Simulation** to begin clock updates. Each 1-second timer tick advances the simulated clock by 1 minute.
6. Observe live queue lengths, students served, average wait time, and the order log.
7. Click **Stop Simulation** to pause the simulation and view the summary report.

For a demonstration, click **Load Sample Data** before starting the simulation. This adds all 30 orders from `SampleData.ORDERS` and disables the sample-data button for the rest of the run.


## Requirements

- Java JDK with JavaFX support
- Visual Studio Code configured for JavaFX
- JavaFX libraries 

The source package is `diningsim`, and the application's entry point is:

src/diningsim/MainApp.java


## How to Launch

Install and configure JavaFx before launching the application.

1. Install a JDK. Java 17 or newer is recommended.
2. Download a JavaFX SDK for the same Java major version you installed. Keep it in a convenient folder.
3. Download the project folder and open it in your IDE.

 In your terminal type : git clone https://github.com/iamchiboy/Dining-Hall-Simulator


### Launch in Visual Studio Code

1. Install the **Extension Pack for Java** from the VS Code Extensions panel.
2. Open the project folder:
3. Open `src/diningsim/MainApp.java`.
4. Configure the JavaFX SDK as referenced libraries:
   - Open **Java Projects** in the Explorer sidebar.
   - Find **Referenced Libraries**.
   - Add all files from the JavaFX SDK's `lib` folder.
5. Create `.vscode/launch.json` in the project folder. A configuration like this will launch the application:

   ```json
   {
    "configurations": [
        {
            "type": "java",
            "name": "Current File",
            "request": "launch",
            "mainClass": "diningsim.MainApp",
            "vmArgs": "--module-path \"C:/Users/lucky/Desktop/javafx-sdk-27.0.1.1/lib\" --add-modules javafx.controls,javafx.fxml",

        }
    ]
   }
   ```

6. Replace module-path with the actual path to the `lib` folder in your JavaFX SDK.
7. In VS Code, click **Run**.



## Example

Suppose Kofi enters `12345678` and selects one Meat Pie, followed by one Jollof Rice.

The order sequence is:

Pastries -> Meals


After starting the simulation:

- Pastries serves the one-item pastry order for 2 simulated minutes.
- The order then joins the Meals queue.
- Meals serves the one-item meal order for 5 simulated minutes.
- The student completes the order after 7 simulated minutes.

The summary may contain:

```text
Simulated time: 7 min
Students served: 1
Meals - Avg wait: 0.0 min, Queue length: 0
Drinks - Avg wait: 0.0 min, Queue length: 0
Pastries - Avg wait: 0.0 min, Queue length: 0
Overall average wait: 0.0 min
```

For a second example, submitting two orders for one Water before starting the simulation makes the first student wait 0 minutes and the second student wait 1 minute, producing an overall average wait of 0.5 minutes for the Drinks counter.

## Project Structure

```text
Dining-Hall-Simulator/
├── Dining-Hall-Simulator.iml
├── README_GroupB7.md
└── src/
    └── diningsim/
        ├── Constants.java
        ├── Counter.java
        ├── DrinksCounter.java
        ├── MainApp.java
        ├── MealsCounter.java
        ├── MenuItem.java
        ├── Order.java
        ├── PastriesCounter.java
        ├── QueueManager.java
        ├── SampleData.java
        ├── Simulation.java
        └── Student.java
```

## Class Responsibilities

| Class | Responsibility |
|---|---|
| `MainApp` | Builds the JavaFX interface, handles user actions, and updates display controls |
| `Constants` | Stores category names, rates, timing, quantities, and student-ID values |
| `MenuItem` | Stores item ID, name, price, and category |
| `Student` | Validates and identifies a student and creates their order |
| `Order` | Stores items and quantities, calculates price, and builds the counter-visit sequence |
| `Counter` | Implements shared FIFO queue behavior and waiting-time statistics |
| `MealsCounter` | Calculates Meals service time at 5 minutes per item |
| `DrinksCounter` | Calculates Drinks service time at 1 minute per item |
| `PastriesCounter` | Calculates Pastries service time at 2 minutes per item |
| `QueueManager` | Owns the three counters and routes orders between them |
| `Simulation` | Owns the clock, active students, order submission, service progression, and reports |
| `SampleData` | Defines the 12-item menu and 30 predefined orders for demonstration |
