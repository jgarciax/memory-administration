// Dashboard.java

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.Random;

public class Dashboard {

    private VBox content;

    private ArrayList<Partition> partitions;

    private VBox panelMemory;

    private Label lblAvailable;
    private Label lblUsed;
    private Label lblProcesses;

    private TextField txtMemory;

    private int totalProcesses = 0;

    public Dashboard() {

        content = new VBox(20);
        content.setPadding(new Insets(20));

        partitions = new ArrayList<>();

        createPartitions();

        lblAvailable = new Label();
        lblUsed = new Label();
        lblProcesses = new Label();

        refreshLabels();

        txtMemory = new TextField();
        txtMemory.setPrefWidth(120);

        Button btnAdd = new Button("Add");

        btnAdd.setOnAction(e -> createProcess());

        HBox options = new HBox(20);
        options.setAlignment(Pos.CENTER_LEFT);

        options.getChildren().addAll(
                new Label("Space (MB):"),
                txtMemory,
                btnAdd
        );

        panelMemory = new VBox(10);

        refreshMemory();

        content.getChildren().addAll(
                lblAvailable,
                lblUsed,
                lblProcesses,
                options,
                panelMemory
        );
    }

    private void createPartitions() {

        Random random = new Random();

        for (int i = 1; i <= 6; i++) {

            int size = (random.nextInt(12) + 1) * 10;

            partitions.add(new Partition(i, size));
        }
    }

    private void refreshMemory() {

        panelMemory.getChildren().clear();

        for (Partition partition : partitions) {

            VBox card = new VBox(5);

            card.setPadding(new Insets(10));

            card.setStyle(
                    "-fx-border-color: black;" +
                    "-fx-border-width: 1;" +
                    "-fx-background-color: white;"
            );

            Label lblId = new Label("Partition " + partition.getId());

            Rectangle status = new Rectangle(120, 30);

            Label lblState;

            if (partition.isOccupied()) {

                status.setFill(Color.RED);

                lblState = new Label("Busy - " + partition.getTask());

            } else {

                status.setFill(Color.LIGHTGREEN);

                lblState = new Label("Free");
            }

            Label lblSize = new Label(partition.getCapacity() + " MB");

            card.getChildren().addAll(
                    lblId,
                    status,
                    lblState,
                    lblSize
            );

            panelMemory.getChildren().add(card);
        }
    }

    private void createProcess() {

        try {

            int requested = Integer.parseInt(txtMemory.getText());

            if (requested <= 0) {

                Alert alert = new Alert(Alert.AlertType.ERROR);

                alert.setHeaderText(null);

                alert.setContentText("Only positive numbers");

                alert.show();

                txtMemory.clear();

                return;
            }

            boolean assigned = false;

            Partition bestPartition = null;

            for (Partition partition : partitions) {

                if (!partition.isOccupied() &&
                        partition.getCapacity() >= requested) {

                    if (bestPartition == null ||
                            partition.getCapacity() < bestPartition.getCapacity()) {

                        bestPartition = partition;
                    }
                }
            }

            if (bestPartition != null) {

                totalProcesses++;

                bestPartition.setTask("P" + totalProcesses);

                assigned = true;
            }

            if (!assigned) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);

                alert.setHeaderText(null);

                alert.setContentText("No available partition");

                alert.show();
            }

            refreshLabels();

            refreshMemory();

            txtMemory.clear();

        } catch (Exception e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText(null);

            alert.setContentText("Invalid value");

            alert.show();
        }
    }

    private void refreshLabels() {

        int available = 0;
        int used = 0;

        for (Partition partition : partitions) {

            if (partition.isOccupied()) {

                used += partition.getCapacity();

            } else {

                available += partition.getCapacity();
            }
        }

        lblAvailable.setText("Available memory: " + available + " MB");

        lblUsed.setText("Memory in use: " + used + " MB");

        lblProcesses.setText("Processes: " + totalProcesses);
    }

    public Parent getContent() {
        return content;
    }
}