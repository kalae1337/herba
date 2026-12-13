/*
* File: module-info.java
* Author: Dóra Boglárka
* Copyright: 2026, Dóra Boglárka
* Group: Szoft II N
* Date: 2026-12-13
* Github: https://github.com/kalae1337/
* Licenc: MIT
*/

module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires hu.szit.resclient;

    opens com.example to javafx.fxml, com.google.gson;
    exports com.example;
}
