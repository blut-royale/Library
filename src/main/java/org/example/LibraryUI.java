package org.example;

import org.example.forms.LoginForm;
import org.example.repository.BookRepository;
import org.example.repository.UsersRepository;
import org.mindrot.jbcrypt.BCrypt;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.IconUIResource;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LibraryUI {
    static void main() {
        LoginForm loginForm = new LoginForm();

        JFrame loginFrame = new JFrame("Login");
        loginFrame.setSize(900, 500);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        BackgroundPanel backgroundPanel = new BackgroundPanel();
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(3, 1));
        loginFrame.setContentPane(backgroundPanel);
        backgroundPanel.add(loginForm.getMainPanel(), BorderLayout.EAST);

        loginForm.getLoginButton().addActionListener(e -> {
            UsersRepository usersRepository = new UsersRepository(Users.class);
            String username = loginForm.getUsernameField().getText();
            String password = String.valueOf(loginForm.getPasswordField().getPassword());
            Users users = usersRepository.findByUsername(username);
            System.out.println("Username found:" + users.getUsername());
            boolean valid = BCrypt.checkpw(password, users.getPassword());
            System.out.println("Autentificarea este: " + (valid ? "valida" : "invalida"));
            if(valid){
                loginFrame.setVisible(false);
                initLibraryFrame();
            }else{
                JOptionPane.showMessageDialog(loginFrame, "Invalid user or password.");
            }
        });

        loginFrame.setVisible(true);

    }
    private static void initLibraryFrame(){
        BookRepository bookRepository = new BookRepository(Book.class);
        Library library = new Library(bookRepository);
        JFrame frame = new JFrame("My Library");
        frame.setSize(900, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {"Title", "Author", "Genre", "Themes", "Type", "Series", "Format", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);

        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        MultiLineCellRenderer multiLineCellRenderer = new MultiLineCellRenderer();
        table.getColumnModel().getColumn(0).setCellRenderer(multiLineCellRenderer); //Title
        table.getColumnModel().getColumn(1).setCellRenderer(multiLineCellRenderer); //Author
        table.getColumnModel().getColumn(3).setCellRenderer(multiLineCellRenderer); //Themes
        table.getColumnModel().getColumn(5).setCellRenderer(multiLineCellRenderer); // Series

        javax.swing.table.DefaultTableCellRenderer headerRenderer =
                (javax.swing.table.DefaultTableCellRenderer)
                        table.getTableHeader().getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(3)
                .setCellRenderer(new MultiLineCellRenderer());
        table.getColumnModel().getColumn(0).setCellRenderer(new MultiLineCellRenderer()); //Title
        table.getColumnModel().getColumn(1).setCellRenderer(new MultiLineCellRenderer()); //Author
        table.getColumnModel().getColumn(5).setCellRenderer(new MultiLineCellRenderer()); //Series
        javax.swing.table.DefaultTableCellRenderer centerRenderer =
                new javax.swing.table.DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        centerRenderer.setVerticalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer); // Type
        table.getColumnModel().getColumn(5).setCellRenderer(centerRenderer); //Series
        table.getColumnModel().getColumn(6).setCellRenderer(centerRenderer); //Format
        table.getColumnModel().getColumn(7).setCellRenderer(centerRenderer); //Status
        table.setRowHeight(65);

        table.getColumnModel().getColumn(0).setPreferredWidth(180); // Title
        table.getColumnModel().getColumn(1).setPreferredWidth(180); // Author
        table.getColumnModel().getColumn(2).setPreferredWidth(100); // Genre
        table.getColumnModel().getColumn(3).setPreferredWidth(240); // Themes
        table.getColumnModel().getColumn(4).setPreferredWidth(90); // Type
        table.getColumnModel().getColumn(5).setPreferredWidth(240); // Series
        table.getColumnModel().getColumn(6).setPreferredWidth(100); // Format
        table.getColumnModel().getColumn(7).setPreferredWidth(90); // Status

        JScrollPane scrollPane = new JScrollPane(table);

        table.setOpaque(false);
        table.setBackground(new Color(255, 255, 255, 120));

        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);

        JButton addButton = new JButton("Add Book");
        JButton editButton = new JButton("Edit selected");
        JButton deleteButton = new JButton("Delete book");
        JButton showAllButton = new JButton("Show all");
        JButton showReadButton = new JButton("Show all read");
        JButton showUnreadButton = new JButton("Show all unread");
        JTextField genreFilterField = new JTextField(10);
        JTextField themeFilterField = new JTextField(10);
        JButton filterGenreButton = new JButton("Filter genre");
        JButton filterThemesButton = new JButton("Filter themes");
        JTextField searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        JButton clearFiltersButton = new JButton("Clear filters");

        JLabel statusLabel = new JLabel();
        statusLabel.setPreferredSize(new Dimension(220, 30));
        updateTable(model, library, null, statusLabel);

        addButton.addActionListener(_ -> {
            String title = JOptionPane.showInputDialog(frame, "Title");

            if (title == null || title.isBlank()) {
                return;
            }

            String author = JOptionPane.showInputDialog(frame, "Author");

            if (author == null || author.isBlank()) {
                return;
            }

            BookType type = (BookType) JOptionPane.showInputDialog(
                    frame,
                    "Type:",
                    "Select type",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    BookType.values(),
                    BookType.STANDALONE);

            BookStatus status = (BookStatus) JOptionPane.showInputDialog (
                    frame,
                    "Status:",
                    "Select status",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    BookStatus.values(),
                    BookStatus.UNREAD);
            if (status == null) {
                return;
            }

            String seriesName = "";
            double volumeNumber = 0;

            if (type == BookType.SERIES) {
                seriesName = JOptionPane.showInputDialog(frame, "Series name:");
                if (seriesName == null || seriesName.isBlank()) {
                    return;
                }

                String volumeInput = JOptionPane.showInputDialog(frame, "Volume number:");
                if (volumeInput == null || volumeInput.isBlank()) {
                    return;
                }

                volumeNumber = Double.parseDouble(volumeInput);
            }
            BookFormat format = (BookFormat) JOptionPane.showInputDialog(
                    frame,
                    "Format:",
                    "Select format",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    BookFormat.values(),
                    BookFormat.PAPERBACK);
            if (format == null) { return; }

            String genre = JOptionPane.showInputDialog(frame, "Genre:");
            if (genre == null) {
                return;
            }

            String themes = JOptionPane.showInputDialog(frame, "Themes:");
            if (themes == null) {
                return;
            }

            Book book = new Book(
                    title,
                    author,
                    type,
                    format,
                    status,
                    seriesName,
                    volumeNumber,
                    genre,
                    themes);
            bookRepository.save(book);
            library.addBook(book);

            model.addRow(new Object[]{
                    book.getTitle(),
                    book.getAuthor(),
                    book.getGenre(),
                    book.getThemes(),
                    book.getDisplayType(),
                    book.getSeriesInfo(),
                    book.getDisplayFormat(),
                    book.getDisplayStatus()
            });
            bookRepository.save(book);
            JOptionPane.showMessageDialog(frame, "Book added and saved.");

        });

        searchButton.addActionListener(_ -> searchBooks(model, library, searchField.getText(), statusLabel));

        clearFiltersButton.addActionListener(_ -> {
            searchField.setText("");
            genreFilterField.setText("");
            themeFilterField.setText("");
            updateTable(model, library, null, statusLabel);
        });

        editButton.addActionListener(_ -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(frame, "Please select a book.");
                return;
            }

            Book book = library.getBooks().get(selectedRow);
            String newTitle = JOptionPane.showInputDialog(frame, "New title:", book.getTitle());
            if (newTitle == null || newTitle.isBlank()) {
                return;
            }

            String newAuthor = JOptionPane.showInputDialog(frame, "New author:", book.getAuthor());
            if (newAuthor == null || newAuthor.isBlank()) {
                return;
            }

            String newTypeInput = JOptionPane.showInputDialog(frame, "New type (STANDALONE or SERIES):", book.getType());
            if (newTypeInput == null || newTypeInput.isBlank()) {
                return;
            }
            BookType newType = BookType.valueOf(newTypeInput.toUpperCase());

            String newSeriesName = "";
            double newVolumeNumber = 0;
            if (newType == BookType.SERIES) {
                newSeriesName = JOptionPane.showInputDialog(frame, "New series name:", book.getSeriesName());
                if (newSeriesName == null || newSeriesName.isBlank()) {
                    return;
                }

                String newVolumeInput = JOptionPane.showInputDialog(frame, "New volume number:", book.getVolumeNumber());
                if (newVolumeInput == null || newVolumeInput.isBlank()) {
                    return;
                }

                newVolumeNumber = Double.parseDouble(newVolumeInput);
            }

            String newFormatInput = JOptionPane.showInputDialog(frame, "New format (PAPERBACK or HARDCOVER):", book.getFormat());
            if (newFormatInput == null || newFormatInput.isBlank()) {
                return;
            }
            BookFormat newFormat = BookFormat.valueOf(newFormatInput.toUpperCase());

            String newStatusInput = JOptionPane.showInputDialog(frame, "New status (READ / UNREAD / ABANDONED):", book.getStatus());
            if (newStatusInput == null || newStatusInput.isBlank()) {
                return;
            }
            BookStatus newStatus = BookStatus.valueOf(newStatusInput.toUpperCase());

            String newGenre = JOptionPane.showInputDialog(frame, "New genre:", book.getGenre());
            if (newGenre == null) { return; }

            String newThemes = JOptionPane.showInputDialog("New themes:", book.getThemes());
            if (newThemes == null) {return;}

            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            book.setType(newType);
            book.setSeriesName(newSeriesName);
            book.setVolumeNumber(newVolumeNumber);
            book.setFormat(newFormat);
            book.setStatus(newStatus);
            book.setGenre(newGenre);
            book.setThemes(newThemes);
            model.setValueAt(book.getTitle(), selectedRow, 0);
            model.setValueAt(book.getAuthor(), selectedRow, 1);
            model.setValueAt(book.getGenre(), selectedRow, 2);
            model.setValueAt(book.getThemes(), selectedRow, 3);
            model.setValueAt(book.getDisplayType(), selectedRow, 4);
            model.setValueAt(book.getSeriesInfo(), selectedRow, 5);
            model.setValueAt(book.getDisplayFormat(), selectedRow, 6);
            model.setValueAt(book.getDisplayStatus(), selectedRow, 7);

            bookRepository.save(book);

            JOptionPane.showMessageDialog(frame, "Book updated and saved.");
        });

        deleteButton.addActionListener(_ -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(frame, "Please select a book to delete.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog( frame,
                    "Are you sure you want to delete the selected book?",
                    "Confirm delete",
                    JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            library.getBooks().remove(selectedRow);
            model.removeRow(selectedRow);
            bookRepository.delete(library.getBooks().get(selectedRow).getId());
            JOptionPane.showMessageDialog(frame, "Book deleted");
        });

        showAllButton.addActionListener(_ -> updateTable(model, library, null, statusLabel));
        showReadButton.addActionListener(_ -> updateTable(model, library, BookStatus.READ, statusLabel));
        showUnreadButton.addActionListener(_ -> updateTable(model, library, BookStatus.UNREAD, statusLabel));

        filterGenreButton.addActionListener(_ -> {
            String genreFilter = genreFilterField.getText();
            updateTableByGenre(model, library, genreFilter, statusLabel);
        });

        filterThemesButton.addActionListener(_ -> {
            String themesFilter = themeFilterField.getText();
            updateTableByThemes(model, library, themesFilter, statusLabel);
        });

        BackgroundPanel backgroundPanel = new BackgroundPanel();

        frame.setContentPane(backgroundPanel);
        backgroundPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 1));
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        JPanel firstRow = new JPanel();
        firstRow.add(addButton);
        firstRow.add(editButton);
        firstRow.add(deleteButton);
        firstRow.add(showAllButton);
        firstRow.add(showReadButton);
        firstRow.add(showUnreadButton);

        JPanel secondRow = new JPanel();
        secondRow.add(new JLabel("Genre:"));
        secondRow.add(genreFilterField);
        secondRow.add(filterGenreButton);
        secondRow.add(new JLabel("Theme:"));
        secondRow.add(themeFilterField);
        secondRow.add(filterThemesButton);

        JPanel thirdRow = new JPanel();
        thirdRow.add(statusLabel);
        thirdRow.add(new JLabel("Search:"));
        thirdRow.add(searchField);
        thirdRow.add(searchButton);
        thirdRow.add(clearFiltersButton);

        buttonPanel.add(firstRow);
        buttonPanel.add(secondRow);
        buttonPanel.add(thirdRow);

        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }


    private static void updateTable(DefaultTableModel model, Library library, BookStatus filter, JLabel statusLabel) {
        model.setRowCount(0);
        int visibleCount = 0;
        int read = 0;
        int unread = 0;

        for (Book book : library.getBooks()) {
            if (book.getStatus() == BookStatus.READ) {
                read++;
            }
            if (book.getStatus() == BookStatus.UNREAD) {
                unread++;
            }
            if (filter == null || book.getStatus() == filter) {
                model.addRow(new Object[]{
                        book.getTitle(),
                        book.getAuthor(),
                        book.getGenre(),
                        book.getThemes(),
                        book.getDisplayType(),
                        book.getSeriesInfo(),
                        book.getDisplayFormat(),
                        book.getDisplayStatus()
                });
                visibleCount++;
            }
        }
        statusLabel.setText("Total: " + visibleCount + " | Read: " + read + " | Unread: " + unread);
        statusLabel.setPreferredSize(new Dimension(350, 25));
    }
    private static void updateTableByGenre(DefaultTableModel model, Library library, String genreFilter, JLabel statusLabel) {
        model.setRowCount(0);

        int visibleCount = 0;
        int read = 0;
        int unread = 0;

        for (Book book : library.getBooks()) {
            if (book.getStatus() == BookStatus.READ) {
                read++;
            }

            if (book.getStatus() == BookStatus.UNREAD) {
                unread++;
            }

            if (book.getGenre().equalsIgnoreCase(genreFilter)) {
                model.addRow(new Object[]{
                        book.getTitle(),
                        book.getAuthor(),
                        book.getGenre(),
                        book.getThemes(),
                        book.getDisplayType(),
                        book.getSeriesInfo(),
                        book.getDisplayFormat(),
                        book.getStatus()
                });
                visibleCount++;
            }
        }

        statusLabel.setText("Total: " + visibleCount + " | Read: " + read + " | Unread: " + unread);
    }

    private static void updateTableByThemes(DefaultTableModel model, Library library, String themesFilter, JLabel statusLabel) {
        model.setRowCount(0);

        int visibleCount = 0;
        int read = 0;
        int unread = 0;

        for (Book book : library.getBooks()) {
            if (book.getStatus() == BookStatus.READ) {
                read++;
            }

            if (book.getStatus() == BookStatus.UNREAD) {
                unread++;
            }

            if (book.getThemes().toLowerCase().contains(themesFilter.toLowerCase())) {
                model.addRow(new Object[]{
                        book.getTitle(),
                        book.getAuthor(),
                        book.getGenre(),
                        book.getThemes(),
                        book.getDisplayType(),
                        book.getSeriesInfo(),
                        book.getFormat(),
                        book.getStatus()
                });
                visibleCount++;
            }
        }

        statusLabel.setText("Total: " + visibleCount + " | Read: " + read + " | Unread: " + unread);
    }
    public static void searchBooks(DefaultTableModel model, Library library, String searchText, JLabel statusLabel) {
        model.setRowCount(0);
        int visibleCount = 0;
        int read = 0;
        int unread = 0;

        String search = searchText.toLowerCase();

        for (Book book : library.getBooks()) {
            boolean matchesTitle = book.getTitle().toLowerCase().contains(search);
            boolean matchesAuthor = book.getAuthor().toLowerCase().contains(search);
            boolean matchesSeries = book.getSeriesInfo().toLowerCase().contains(search);

            if (matchesTitle || matchesAuthor || matchesSeries) {
                model.addRow(new Object[]{
                        book.getTitle(),
                        book.getAuthor(),
                        book.getGenre(),
                book.getThemes(),
                book.getDisplayType(),
                book.getSeriesInfo(),
                book.getDisplayStatus(),
                });
                visibleCount++;

                if (book.getStatus() == BookStatus.READ){
                    read++;
                }
                if(book.getStatus() == BookStatus.UNREAD){
                    unread++;
                }
            }
            statusLabel.setText("Total: " + visibleCount + "Read: " + read + "Unread: "+ unread);
        }
    }
}

