package com.example.calculadoraimc;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.*;
import java.util.Scanner;

public class HelloController {
    @FXML private TextField txtNome, txtAltura, txtPeso;
    @FXML private TableView<Pessoa> tabela;
    @FXML private TableColumn<Pessoa, String> colNome, colImc, colStatus;

    private ObservableList<Pessoa> lista = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colImc.setCellValueFactory(new PropertyValueFactory<>("imc"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("classificacao"));
        tabela.setItems(lista);
    }

    @FXML
    protected void onCalcularClick() {
        try {
            double h = Double.parseDouble(txtAltura.getText().replace(",", "."));
            double w = Double.parseDouble(txtPeso.getText().replace(",", "."));
            lista.add(new Pessoa(txtNome.getText(), h, w));
        } catch (Exception e) {
            System.out.println("Erro na entrada de dados.");
        }
    }

    @FXML
    protected void onSalvarClick() {
        try (PrintWriter out = new PrintWriter(new File("dados_imc.txt"))) {
            for (Pessoa p : lista) {
                out.println(p.getNome() + "," + p.getAltura() + "," + p.getPeso());
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    protected void onCarregarClick() {
        lista.clear();
        try (Scanner sc = new Scanner(new File("dados_imc.txt"))) {
            while (sc.hasNextLine()) {
                String[] d = sc.nextLine().split(",");
                lista.add(new Pessoa(d[0], Double.parseDouble(d[1]), Double.parseDouble(d[2])));
            }
        } catch (Exception e) { System.out.println("Arquivo não encontrado."); }
    }
}