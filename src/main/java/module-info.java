module com.example.calculadoraimc {
    requires javafx.controls;
    requires javafx.fxml;

    // Necessário para o FXML encontrar o Controller e a TableView ler a classe Pessoa
    opens com.example.calculadoraimc to javafx.fxml, javafx.base;

    exports com.example.calculadoraimc;
}