/*
* File: mainSceneController.java
* Author: Dóra Boglárka
* Copyright: 2026, Dóra Boglárka
* Group: Szoft II N
* Date: 2026-12-13
* Github: https://github.com/kalae1337/
* Licenc: MIT
*/

package com.example;

import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DialogPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class mainSceneController {

    @FXML
    private Button aboutButton;

    @FXML
    private Button exitButton;

    @FXML
    private TableColumn<Integer, Plant> idCol;

    @FXML
    private TableColumn<String, Plant> nameCol;

    @FXML
    private TableView<Plant> tableView;

    @FXML
    void onClickAbout(ActionEvent event) {
       Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(aboutButton.getScene().getWindow());
        alert.setTitle("Névjegy");
        alert.setHeaderText("Növények");
        alert.setContentText("Verzió: 1.0\nSzerző: Dóra Boglárka\nLicence: MIT\nSZ-II-N\n2026-12-13");
        alert.setGraphic(null); 

        DialogPane pane = alert.getDialogPane();
        pane.getStylesheets().add(
                getClass().getResource("/com/example/pink.css").toExternalForm());
        pane.getStyleClass().add("pink-dialog");

        alert.showAndWait();
    }

    @FXML
    void onClickExit(ActionEvent event) {
        Platform.exit();
    }

    public List<Plant> plantList;

    public void initialize(){
        initCols();
        startLoad();
    }

    private void initCols(){
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
    }

    void startLoad(){
        PlantRepository repo = new PlantRepository();
        plantList = repo.getAllPlants();
        tableView.getItems().addAll(plantList);
    }

}
