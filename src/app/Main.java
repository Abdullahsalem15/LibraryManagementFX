import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Book;
import dao.BookDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Main extends Application {

    private TableView<Book> tableView;
    private TextField titleField, authorField, yearField, copiesField;
    private BookDAO bookDAO = new BookDAO();
    private ObservableList<Book> bookList = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        tableView = new TableView<>();
        TableColumn<Book, Integer> idCol = new TableColumn<>("ID");
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        TableColumn<Book, Integer> yearCol = new TableColumn<>("Year");
        TableColumn<Book, Integer> copiesCol = new TableColumn<>("Copies");

        idCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        titleCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("title"));
        authorCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("author"));
        yearCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("year"));
        copiesCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("copies"));

        tableView.getColumns().addAll(idCol, titleCol, authorCol, yearCol, copiesCol);
        tableView.setPrefHeight(200);
        refreshTable();

        // حقول الإدخال
        titleField = new TextField(); titleField.setPromptText("Title");
        authorField = new TextField(); authorField.setPromptText("Author");
        yearField = new TextField(); yearField.setPromptText("Year");
        copiesField = new TextField(); copiesField.setPromptText("Copies");

        HBox inputBox = new HBox(10, titleField, authorField, yearField, copiesField);
        inputBox.setAlignment(Pos.CENTER);

        Button addButton = new Button("Add Book");
        addButton.setOnAction(e -> addBook());

        VBox root = new VBox(20, tableView, inputBox, addButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Library Management System");
        stage.setScene(scene);
        stage.show();
    }

    private void addBook() {
        try {
            String title = titleField.getText();
            String author = authorField.getText();
            int year = Integer.parseInt(yearField.getText());
            int copies = Integer.parseInt(copiesField.getText());
            Book book = new Book(0, title, author, year, copies);
            if (bookDAO.addBook(book)) {
                clearFields();
                refreshTable();
            }
        } catch (Exception e) {
            e.printStackTrace();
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

    public static void main(String[] args) {
        launch(args);
    }
}
