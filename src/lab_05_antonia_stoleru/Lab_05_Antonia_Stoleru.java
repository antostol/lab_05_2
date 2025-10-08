/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab_05_antonia_stoleru;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
/**
 *
 * @author 2484936
 */
public class Lab_05_Antonia_Stoleru extends Application {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      launch(args);
    }

    @Override
    public void start(Stage stage) {
        Label selectBag = new Label("Select Bag style: ");
        Label selectQuantity = new Label("Select Bag quantity: ");
        Label selectSize = new Label("Select Bag size: ");
        Label orderConfirmed = new Label();
        
        
        ListView<String> bagList = new ListView<String>();
        bagList.setMaxHeight(200);
        String[] bags = {"Full Decorative", "Beaded", "Pirate Design", "Fringed", "Leather", "Plain"};
        bagList.setItems(FXCollections.observableArrayList(bags));
        bagList.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        
        ComboBox<Integer> quantities = new ComboBox<Integer>();
        quantities.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        RadioButton small = new RadioButton("Small");
        RadioButton medium = new RadioButton("Medium");
        RadioButton large = new RadioButton("Large");
        
        ToggleGroup group = new ToggleGroup();
        small.setToggleGroup(group);
        small.setSelected(true);
        medium.setToggleGroup(group);
        large.setToggleGroup(group);
        
        Button order = new Button("Place order");
        Button clear = new Button("Clear selection");
        
        order.setOnAction(e -> {
            int valueChosen = quantities.getValue();
            String bagChosen = bagList.getSelectionModel().getSelectedItem();
            RadioButton selectedRadioButton = (RadioButton) group.getSelectedToggle();
            String sizeChosen = selectedRadioButton.getText();
            orderConfirmed.setText("You ordered " + valueChosen + " " + sizeChosen + " " + bagChosen + " Bag(s)");
        });
        
        clear.setOnAction(e -> {
           bagList.getSelectionModel().clearSelection();
           quantities.getSelectionModel().clearSelection();
           small.setSelected(false);
           medium.setSelected(false);
           large.setSelected(false);
           orderConfirmed.setText("");
        });
        
        GridPane grid1 = new GridPane();
        grid1.setVgap(4); 
        grid1.setHgap(10); 
        grid1.setPadding(new Insets(5, 5, 5, 5));
        grid1.add(selectBag, 0, 0);
        grid1.add(bagList, 1, 0);
        grid1.add(selectQuantity, 2, 0);
        grid1.add(quantities, 3, 0);
        
        GridPane grid2 = new GridPane();
        grid1.setVgap(4); 
        grid1.setHgap(10); 
        grid1.setPadding(new Insets(5, 5, 5, 5));;
        grid2.add(selectSize, 0, 0);
        grid2.add(small, 1, 0);
        grid2.add(medium, 1, 1);
        grid2.add(large, 1, 2);
        
        VBox vb = new VBox();
        vb.setSpacing(10);
        vb.getChildren().addAll(grid1, grid2);
        
        BorderPane root = new BorderPane();
        root.setPadding(new Insets (15, 20, 10, 10));
        root.setTop(orderConfirmed);
        BorderPane.setMargin(orderConfirmed, new Insets (10, 10, 10, 10));
        BorderPane.setAlignment(orderConfirmed, Pos.TOP_LEFT);
        
        root.setCenter(vb);
        BorderPane.setMargin(vb, new Insets (10, 10, 10, 10));
        BorderPane.setAlignment(vb, Pos.CENTER_LEFT);
        
        root.setRight(order);
        BorderPane.setMargin(order, new Insets (10, 10, 10, 10));
        
        root.setBottom(clear);
        BorderPane.setMargin(clear, new Insets (10, 10, 10, 10));
        BorderPane.setAlignment(clear, Pos.BOTTOM_RIGHT);
        
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
}
