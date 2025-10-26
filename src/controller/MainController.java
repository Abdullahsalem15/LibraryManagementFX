package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Book;
import dao.BookDAO;

public class MainController {

    @FXML private TableView<Book> tableView;
    @FXML private TableColumn<Book, Integer> idColumn;
    @FXML private TableColumn<Book, String> titleColumn;
    @FXML private TableColumn<Book, String> authorColumn;
    @FXML private TableColumn<Book, Integer> yearColumn;
    @FXML private TableColumn<Book, Integer> copiesColumn;

    @FXML private TextField titleField, authorField, yearField, copiesField;

    private BookDAO bookDAO = new BookDAO();
    private ObservableList<Book> bookList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        yearColumn.setCellValueFactory(new PropertyValueFactory<>("year"));
        copiesColumn.setCellValueFactory(new PropertyValueFactory<>("copies"));

        refreshTable();
    }

    @FXML
    private void addBook() {
        try {
            String title = titleField.getText();
            String author = authorField.getText();
            int year = Integer.parseInt(yearField.getText());
            int copies = Integer.parseInt(copiesField.getText());

            Book book = new Book(0, title, author, year, copies);
            if (bookDAO.addBook(book)) {
                showAlert("Success", "Book added successfully!");
                clearFields();
                refreshTable();
            } else {
                showAlert("Error", "Failed to add book.");
            }
        } catch (Exception e) {
            showAlert("Error", "Invalid input!");
        }
    }

    private void refreshTable() {
        bookList.setAll(bookDAO.getAllBooks());
        tableView.setItems(bookList);
    }

    private void clearFields() {
        titleField.clear();
        authorField.clear();
        yearField.clear();
        copiesField.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
