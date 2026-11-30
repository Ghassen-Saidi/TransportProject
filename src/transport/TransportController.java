package transport;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class TransportController implements Initializable {
    
    // FXML Components
    @FXML private TextField distanceField;
    @FXML private ComboBox<String> typeComboBox;
    @FXML private Button creerCargaisonButton;
    @FXML private Button testConnectionButton;
    @FXML private TableView<Cargaison> cargaisonTable;
    @FXML private TableColumn<Cargaison, Integer> idColumn;
    @FXML private TableColumn<Cargaison, String> typeColumn;
    @FXML private TableColumn<Cargaison, Double> distanceColumn;
    @FXML private TableColumn<Cargaison, Double> coutColumn;
    @FXML private TableColumn<Cargaison, Integer> nbrMarchandisesColumn;
    @FXML private Button chargerCargaisonsButton;
    @FXML private Button enregistrerButton;
    @FXML private Label selectedCargaisonIdLabel;
    @FXML private Label selectedCargaisonTypeLabel;
    @FXML private Label selectedCargaisonDistanceLabel;
    @FXML private VBox noSelectionMessage;
    @FXML private VBox marchandisesPanel;
    @FXML private TextField marchandiseIdField;
    @FXML private TextField poidsField;
    @FXML private TextField volumeField;
    @FXML private Button ajouterMarchandiseButton;
    @FXML private TableView<Marchandise> marchandiseTable;
    @FXML private TableColumn<Marchandise, Integer> marchandiseIdColumn;
    @FXML private TableColumn<Marchandise, Double> poidsColumn;
    @FXML private TableColumn<Marchandise, Double> volumeColumn;
    @FXML private Label volumeTotalLabel;
    @FXML private Label poidsTotalLabel;
    @FXML private Label nbMarchandisesLabel;
    @FXML private Label coutTotalLabel;
    @FXML private TextArea logArea;
    
    // Data collections
    private ObservableList<Cargaison> cargaisonList = FXCollections.observableArrayList();
    private ObservableList<Marchandise> marchandiseList = FXCollections.observableArrayList();
    private Cargaison selectedCargaison = null;
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupCargaisonTable();
        setupMarchandiseTable();
        setupComboBox();
        setupEventHandlers();
        chargerCargaisonsFromDatabase();
        log("Application démarrée. Sélectionnez une cargaison pour commencer.");
    }
    
    private void setupCargaisonTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        distanceColumn.setCellValueFactory(new PropertyValueFactory<>("distance"));
        coutColumn.setCellValueFactory(new PropertyValueFactory<>("cout"));
        nbrMarchandisesColumn.setCellValueFactory(new PropertyValueFactory<>("nombreMarchandises"));
        
        cargaisonTable.setItems(cargaisonList);
        
        // Add selection listener
        cargaisonTable.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> onCargaisonSelected(newValue)
        );
    }
    
    private void setupMarchandiseTable() {
        marchandiseIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        poidsColumn.setCellValueFactory(new PropertyValueFactory<>("poids"));
        volumeColumn.setCellValueFactory(new PropertyValueFactory<>("volume"));
        
        marchandiseTable.setItems(marchandiseList);
    }
    
    private void setupComboBox() {
        typeComboBox.getItems().addAll("Routière", "Aérienne", "Maritime");
        typeComboBox.setValue("Routière");
    }
    
    private void setupEventHandlers() {
        creerCargaisonButton.setOnAction(e -> creerCargaison());
        testConnectionButton.setOnAction(e -> DatabaseConnection.testConnection());
        chargerCargaisonsButton.setOnAction(e -> chargerCargaisonsFromDatabase());
        enregistrerButton.setOnAction(e -> enregistrerDansBase());
        ajouterMarchandiseButton.setOnAction(e -> ajouterMarchandise());
    }
    
    private void creerCargaison() {
        try {
            String distanceText = distanceField.getText().trim();
            if (distanceText.isEmpty()) {
                showError("Veuillez entrer une distance");
                return;
            }
            
            double distance = Double.parseDouble(distanceText);
            String type = typeComboBox.getValue();
            
            if (distance <= 0) {
                showError("La distance doit être positive");
                return;
            }
            
            Cargaison cargaison;
            switch (type) {
                case "Routière":
                    cargaison = new CargaisonRoutiere(distance);
                    break;
                case "Aérienne":
                    cargaison = new CargaisonAerienne(distance);
                    break;
                case "Maritime":
                    cargaison = new CargaisonMaritime(distance);
                    break;
                default:
                    showError("Type de cargaison invalide");
                    return;
            }
            
            cargaison.setId(generateCargaisonId());
            cargaisonList.add(cargaison);
            
            distanceField.clear();
            log("Cargaison " + type + " créée avec ID: " + cargaison.getId());
            
        } catch (NumberFormatException e) {
            showError("Distance invalide. Entrez un nombre.");
        }
    }
    
    private void onCargaisonSelected(Cargaison cargaison) {
        if (cargaison == null) {
            noSelectionMessage.setVisible(true);
            marchandisesPanel.setVisible(false);
            return;
        }
        
        selectedCargaison = cargaison;
        noSelectionMessage.setVisible(false);
        marchandisesPanel.setVisible(true);
        
        // Update labels
        selectedCargaisonIdLabel.setText(String.valueOf(cargaison.getId()));
        selectedCargaisonTypeLabel.setText(cargaison.getType());
        selectedCargaisonDistanceLabel.setText(String.format("%.2f km", cargaison.getDistance()));
        
        // Load marchandises for this cargaison
        chargerMarchandisesPourCargaison(cargaison.getId());
        
        // Calculate and display totals
        updateTotals();
        
        log("Cargaison sélectionnée: ID " + cargaison.getId() + " (" + cargaison.getType() + ")");
    }
    
    private void chargerMarchandisesPourCargaison(int cargaisonId) {
        marchandiseList.clear();
        
        for (Cargaison c : cargaisonList) {
            if (c.getId() == cargaisonId) {
                marchandiseList.addAll(c.getMarchandises());
                break;
            }
        }
    }
    
    private void ajouterMarchandise() {
        if (selectedCargaison == null) {
            showError("Aucune cargaison sélectionnée");
            return;
        }
        
        try {
            String poidsText = poidsField.getText().trim();
            String volumeText = volumeField.getText().trim();
            
            if (poidsText.isEmpty() || volumeText.isEmpty()) {
                showError("Veuillez remplir le poids et le volume");
                return;
            }
            
            double poids = Double.parseDouble(poidsText);
            double volume = Double.parseDouble(volumeText);
            
            if (poids <= 0 || volume <= 0) {
                showError("Le poids et le volume doivent être positifs");
                return;
            }
            
            Marchandise marchandise;
            String idText = marchandiseIdField.getText().trim();
            
            if (idText.isEmpty()) {
                marchandise = new Marchandise(generateMarchandiseId(), poids, volume);
            } else {
                int id = Integer.parseInt(idText);
                marchandise = new Marchandise(id, poids, volume);
            }
            
            selectedCargaison.ajouterMarchandise(marchandise);
            marchandiseList.add(marchandise);
            
            // Clear fields
            marchandiseIdField.clear();
            poidsField.clear();
            volumeField.clear();
            
            // Refresh table
            cargaisonTable.refresh();
            
            // Update totals
            updateTotals();
            
            log("Marchandise ajoutée à la cargaison ID " + selectedCargaison.getId());
            
        } catch (NumberFormatException e) {
            showError("Poids ou volume invalide. Entrez des nombres.");
        }
    }
    
    private void updateTotals() {
        if (selectedCargaison == null) return;
        
        double volumeTotal = selectedCargaison.calculerVolumeTotal();
        double poidsTotal = selectedCargaison.calculerPoidsTotal();
        double cout = selectedCargaison.calculerCout();
        int nbMarchandises = selectedCargaison.getMarchandises().size();
        
        volumeTotalLabel.setText(String.format("%.2f cm³", volumeTotal));
        poidsTotalLabel.setText(String.format("%.2f kg", poidsTotal));
        nbMarchandisesLabel.setText(String.valueOf(nbMarchandises));
        coutTotalLabel.setText(String.format("%.2f", cout));
    }
    
    private void chargerCargaisonsFromDatabase() {
        cargaisonList.clear();
        
        String query = "SELECT * FROM cargaison";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String type = rs.getString("type");
                double distance = rs.getDouble("distance");
                
                Cargaison cargaison = createCargaisonFromType(type, distance);
                cargaison.setId(id);
                
                // Load marchandises for this cargaison
                chargerMarchandisesFromDatabase(cargaison);
                
                cargaisonList.add(cargaison);
            }
            
            log("Cargaisons chargées depuis la base de données: " + cargaisonList.size());
            
        } catch (SQLException e) {
            log("Erreur lors du chargement des cargaisons: " + e.getMessage());
        }
    }
    
    private void chargerMarchandisesFromDatabase(Cargaison cargaison) {
        String query = "SELECT * FROM marchandise WHERE idCargaison = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, cargaison.getId());
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                int id = rs.getInt("id");
                double poids = rs.getDouble("poids");
                double volume = rs.getDouble("volume");
                
                Marchandise marchandise = new Marchandise(id, poids, volume);
                cargaison.ajouterMarchandise(marchandise);
            }
            
        } catch (SQLException e) {
            log("Erreur lors du chargement des marchandises: " + e.getMessage());
        }
    }
    
    private void enregistrerDansBase() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            // Clear existing data
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DELETE FROM marchandise");
                stmt.executeUpdate("DELETE FROM cargaison");
            }
            
            // Save all cargaisons
            for (Cargaison cargaison : cargaisonList) {
                saveCargaisonToDatabase(cargaison, conn);
            }
            
            conn.commit();
            log("Données enregistrées dans la base de données avec succès!");
            
        } catch (SQLException e) {
            log("Erreur lors de l'enregistrement: " + e.getMessage());
        }
    }
    
    private void saveCargaisonToDatabase(Cargaison cargaison, Connection conn) throws SQLException {
        String query = "INSERT INTO cargaison (id, type, distance) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, cargaison.getId());
            pstmt.setString(2, cargaison.getType());
            pstmt.setDouble(3, cargaison.getDistance());
            pstmt.executeUpdate();
            
            // Save marchandises
            for (Marchandise marchandise : cargaison.getMarchandises()) {
                saveMarchandiseToDatabase(marchandise, cargaison.getId(), conn);
            }
        }
    }
    
    private void saveMarchandiseToDatabase(Marchandise marchandise, int idCargaison, Connection conn) throws SQLException {
        String query = "INSERT INTO marchandise (id, poids, volume, idCargaison) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, marchandise.getId());
            pstmt.setDouble(2, marchandise.getPoids());
            pstmt.setDouble(3, marchandise.getVolume());
            pstmt.setInt(4, idCargaison);
            pstmt.executeUpdate();
        }
    }
    
    private Cargaison createCargaisonFromType(String type, double distance) {
        switch (type) {
            case "Routière":
                return new CargaisonRoutiere(distance);
            case "Aérienne":
                return new CargaisonAerienne(distance);
            case "Maritime":
                return new CargaisonMaritime(distance);
            default:
                return new CargaisonRoutiere(distance);
        }
    }
    
    private int generateCargaisonId() {
        int maxId = 0;
        for (Cargaison c : cargaisonList) {
            if (c.getId() > maxId) {
                maxId = c.getId();
            }
        }
        return maxId + 1;
    }
    
    private int generateMarchandiseId() {
        int maxId = 0;
        for (Marchandise m : marchandiseList) {
            if (m.getId() > maxId) {
                maxId = m.getId();
            }
        }
        return maxId + 1;
    }
    
    private void log(String message) {
        logArea.appendText(message + "\n");
    }
    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}