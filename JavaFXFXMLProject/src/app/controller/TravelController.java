package app.controller;

import app.model.PersonalTravel; // Ambil kerangka data perjalanan (nama, tempat, dll)
import app.model.TravelManager; // Ambil "asisten" yang ngurus database
import javafx.fxml.FXML; // Biar Java bisa kenal sama ID yang ada di file FXML (desain)
import javafx.scene.control.*; // Ambil semua komponen UI (Button, TextField, Label, dll)
import javafx.scene.control.Alert.AlertType; // Buat milih tipe pesan popup (info/error)
import javafx.scene.image.Image; // Buat ngolah data gambar
import javafx.scene.image.ImageView; // Buat wadah/frame foto di aplikasi
import javafx.scene.layout.VBox; // Buat ngatur tata letak secara vertikal
import javafx.stage.FileChooser; // Buat buka jendela "Open File" di Windows/Mac

import java.io.File; // Buat akses file fisik di komputer
import java.time.LocalDate; // Buat ngurus data tanggal (hari ini, besok, dll)
import java.time.format.DateTimeFormatter; // Buat ngatur format tanggal (misal: 12/01/2024)
import java.util.ArrayList; // Buat daftar list data sementara

public class TravelController {

    @FXML private ComboBox<String> cbTripType; // buat ngatur pilihan jenis perjalanan
    @FXML private TextField tfName, tfPlace, tfDuration, tfDeleteIndex; // buat input teks teks
    @FXML private DatePicker dpDate; //buat input tangal
    @FXML private ComboBox<String> cbMood, cbWeather; // buat ngatur pilihan suasana dan cuaca
    @FXML private TextArea taExpectation, taReality, taNote, taOutput; // buat input teks2 yang panjang
    @FXML private Slider sliderRating; //buat rating biar bisa geser2
    @FXML private Label lblStars; // buat nampilin emot bintang
    @FXML private Button btnSave, btnShow, btnDelete, btnUploadPhoto, btnClearPhoto; // buat tombol2
    @FXML private ImageView imgPreview, imgOutputPreview; // buat nampilin foto preview
    @FXML private Label lblPhotoPlaceholder, lblOutputPhotoPlaceholder; // buat teks placeholder kalau ga ada foto
    @FXML private VBox photoOutputBox; // buat nampilin foto di output

    private TravelManager manager = new TravelManager(); // buat nyambungin ke database, encapsulation
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // buat format tanggal
    private String selectedPhotoPath = null; // buat milih path foto yg di upload
    private ArrayList<PersonalTravel> currentTravels = new ArrayList<>(); // buat nyimpen data sementara

    @FXML
    public void initialize() { //method yang bakal kepanggil otomatis pas controller dibuat
        cbTripType.getItems().addAll("Personal", "Family", "Holiday", "Business");
        cbMood.getItems().addAll("Happy", "Calm", "Excited", "Tired");
        cbWeather.getItems().addAll("Sunny", "Rainy", "Cloudy", "Windy");

        sliderRating.valueProperty().addListener((obs, oldVal, newVal) -> updateStars());

        //Restrict date picker ke hari ini atau sebelumnya (tidak bisa masa depan)
        dpDate.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                // Disable tanggal yang lebih besar dari hari ini
                if (date != null && date.isAfter(LocalDate.now())) {
                    setDisable(true);
                    setStyle("-fx-background-color: #f0f0f0;");  // Gray out future dates
                }
            }
        });

        btnSave.setOnAction(e -> saveJournal()); 
        btnShow.setOnAction(e -> showAllJournals());
        btnDelete.setOnAction(e -> deleteJournal());
        btnUploadPhoto.setOnAction(e -> uploadPhoto());
        btnClearPhoto.setOnAction(e -> clearPhoto());
    }
    
    private void showAllJournals() {
        // Get all travels from database
        currentTravels = manager.getAllTravels();
        
        // Display text
        taOutput.setText(manager.showAll());
        
        // Add listener untuk detect klik pada journal entries
        taOutput.setOnMouseClicked(e -> displayPhotoOnJournalClick());
        
        clearPhotoOutput();
    }

    private void displayPhotoOnJournalClick() {
        try { // exception handling biar ga crash
            // Get text content
            String fullText = taOutput.getText();
            
            // Get cursor position saat user klik
            int cursorPos = taOutput.getCaretPosition();
            
            // logika mencari baris teks yang diketik
            int lineStart = fullText.lastIndexOf("\n", cursorPos - 1) + 1;
            int lineEnd = fullText.indexOf("\n", cursorPos);
            if (lineEnd == -1) lineEnd = fullText.length();
            String clickedLine = fullText.substring(lineStart, lineEnd);
            
            // Search backwards to find [#X] pattern in previous lines
            int searchStart = lineStart - 1;
            int journalIndex = -1;
            
            while (searchStart >= 0) {
                int prevLineStart = fullText.lastIndexOf("\n", searchStart - 1) + 1;
                int prevLineEnd = searchStart + 1;
                
                String checkLine = fullText.substring(prevLineStart, prevLineEnd);
                
                if (checkLine.contains("[#")) {
                    // Found the journal entry header
                    int idx1 = checkLine.indexOf("[#");
                    int idx2 = checkLine.indexOf("]", idx1);
                    if (idx2 > idx1) {
                        String numStr = checkLine.substring(idx1 + 2, idx2);
                        try {
                            journalIndex = Integer.parseInt(numStr);
                            break;
                        } catch (NumberFormatException e) {
                            // Continue searching
                        }
                    }
                }
                
                searchStart = prevLineStart - 1;
            }
            
            // If found in current line, extract it
            if (journalIndex == -1 && clickedLine.contains("[#")) {
                int idx1 = clickedLine.indexOf("[#");
                int idx2 = clickedLine.indexOf("]", idx1);
                if (idx2 > idx1) {
                    String numStr = clickedLine.substring(idx1 + 2, idx2);
                    try {
                        journalIndex = Integer.parseInt(numStr);
                    } catch (NumberFormatException e) {
                        return;
                    }
                }
            }
            
            if (journalIndex >= 0 && journalIndex < currentTravels.size()) {
                PersonalTravel travel = currentTravels.get(journalIndex);
                String photoPath = travel.getPhotoPath();
                
                if (photoPath != null && !photoPath.isEmpty() && !photoPath.equals("null")) {
                    try {
                        // Test if file exists
                        File photoFile = new File(photoPath);
                        if (photoFile.exists()) {
                            // Convert path to proper file URL format
                            String fileUrl = photoFile.toURI().toString();
                            
                            System.out.println("✓ Loading photo from index [#" + journalIndex + "]: " + photoPath);
                            System.out.println("  File URL: " + fileUrl);
                            System.out.println("  File exists: " + photoFile.exists());
                            
                            Image image = new Image(fileUrl);
                            
                            // Check if image loaded successfully
                            if (image.isError()) {
                                System.err.println("✗ Error loading image: " + image.getException().getMessage());
                                lblOutputPhotoPlaceholder.setText("❌ Error loading image");
                                lblOutputPhotoPlaceholder.setVisible(true);
                                imgOutputPreview.setVisible(false);
                            } else {
                                imgOutputPreview.setImage(image);
                                imgOutputPreview.setVisible(true);
                                lblOutputPhotoPlaceholder.setVisible(false);
                                System.out.println("✓ Foto berhasil ditampilkan!");
                            }
                        } else {
                            System.err.println("✗ File not found: " + photoPath);
                            lblOutputPhotoPlaceholder.setText("❌ File tidak ditemukan");
                            lblOutputPhotoPlaceholder.setVisible(true);
                            imgOutputPreview.setVisible(false);
                        }
                    } catch (Exception ex) {
                        System.err.println("✗ Error: " + ex.getMessage());
                        ex.printStackTrace();
                        lblOutputPhotoPlaceholder.setText("❌ " + ex.getMessage());
                        lblOutputPhotoPlaceholder.setVisible(true);
                        imgOutputPreview.setVisible(false);
                    }
                } else {
                    System.out.println("📷 No photo for journal [#" + journalIndex + "]");
                    lblOutputPhotoPlaceholder.setText("📷 No photo for journal for this jurnal :<");
                    lblOutputPhotoPlaceholder.setVisible(true);
                    imgOutputPreview.setVisible(false);
                }
            } else {
                System.out.println("⚠️ Invalid journal index or travels list empty");
            }
        } catch (Exception ex) {
            System.err.println("✗ Error detecting photo: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void updateStars() {
        int rating = (int) sliderRating.getValue();
        lblStars.setText("★".repeat(rating) + "☆".repeat(5 - rating));
    }

    private void saveJournal() {
        PersonalTravel t = new PersonalTravel();
        t.setTravelType(cbTripType.getValue());
        t.setName(tfName.getText());
        LocalDate date = dpDate.getValue();
        t.setDate(date != null ? date.format(formatter) : "");
        t.setPlace(tfPlace.getText());
        t.setTravelDuration(tfDuration.getText());
        t.setMood(cbMood.getValue());
        t.setWeather(cbWeather.getValue());
        t.setExpectation(taExpectation.getText());
        t.setReality(taReality.getText());
        t.setRating((int) sliderRating.getValue());
        t.setNote(taNote.getText());
        t.setPhotoPath(selectedPhotoPath);

        manager.addTravel(t);
        Alert alert = new Alert(AlertType.INFORMATION, "Journal saved! 💗___💗");
        alert.showAndWait();
        clearForm();
    }

    private void deleteJournal() {
        try {
            String indexStr = tfDeleteIndex.getText().trim();
            if (indexStr.isEmpty()) {
                Alert alert = new Alert(AlertType.WARNING, "Please enter journal number to delete");
                alert.showAndWait();
                return;
            }
            int index = Integer.parseInt(indexStr);
            
            // Get photo path before deleting (jadi bisa dihapus dari disk)
            String photoPathToDelete = null;
            if (index >= 0 && index < currentTravels.size()) {
                PersonalTravel travel = currentTravels.get(index);
                photoPathToDelete = travel.getPhotoPath();
            }
            
            if (manager.deleteTravel(index)) {
                // Hapus file foto dari disk jika ada
                if (photoPathToDelete != null && !photoPathToDelete.isEmpty()) {
                    File photoFile = new File(photoPathToDelete);
                    if (photoFile.exists()) {
                        if (photoFile.delete()) {
                            System.out.println("✓ Photo file deleted: " + photoPathToDelete);
                        } else {
                            System.out.println("⚠ Could not delete photo file: " + photoPathToDelete);
                        }
                    }
                }
                
                Alert alert = new Alert(AlertType.INFORMATION, "Journal #" + index + " deleted ✓\n(Photo also removed)");
                alert.showAndWait();
                tfDeleteIndex.clear();
                
                // Refresh list dan bersihkan preview
                currentTravels = manager.getAllTravels();
                taOutput.setText(manager.showAll());
                clearPhotoOutput();  // Bersihkan image preview
                
            } else {
                Alert alert = new Alert(AlertType.ERROR, "Invalid journal number! Total: " + manager.getTotalJournals());
                alert.showAndWait();
            }
        } catch (NumberFormatException e) {
            Alert alert = new Alert(AlertType.ERROR, "Please enter a valid number");
            alert.showAndWait();
        }
    }

    private void clearForm() {
        cbTripType.setValue(null);
        tfName.clear();
        tfPlace.clear();
        tfDuration.clear();
        dpDate.setValue(null);
        cbMood.setValue(null);
        cbWeather.setValue(null);
        taExpectation.clear();
        taReality.clear();
        taNote.clear();
        sliderRating.setValue(3);
        clearPhoto();
    }

    private void uploadPhoto() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select a Photo");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Image Files", "*.jpg", "*.jpeg", "*.png", "*.gif", "*.bmp"),
            new FileChooser.ExtensionFilter("All Files", "*.*")
        );
        
        File selectedFile = fileChooser.showOpenDialog(btnUploadPhoto.getScene().getWindow());
        
        if (selectedFile != null) {
            try {
                selectedPhotoPath = selectedFile.getAbsolutePath();
                Image image = new Image("file:" + selectedPhotoPath);
                imgPreview.setImage(image);
                lblPhotoPlaceholder.setVisible(false);
                imgPreview.setVisible(true);
                
                Alert alert = new Alert(AlertType.INFORMATION, "Photo uploaded successfully! 📸");
                alert.showAndWait();
            } catch (Exception e) {
                Alert alert = new Alert(AlertType.ERROR, "Failed to load image: " + e.getMessage());
                alert.showAndWait();
            }
        }
    }
    
    private void clearPhotoOutput() {
        imgOutputPreview.setImage(null);
        imgOutputPreview.setVisible(false);
        lblOutputPhotoPlaceholder.setText("Select a journal to view photo");
        lblOutputPhotoPlaceholder.setVisible(true);
    }

    private void clearPhoto() {
        selectedPhotoPath = null;
        imgPreview.setImage(null);
        imgPreview.setVisible(false);
        lblPhotoPlaceholder.setVisible(true);
    }
}
