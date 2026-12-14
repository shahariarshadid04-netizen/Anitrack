package ui;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.Anime;
import model.Media;
import model.Movie;
import service.AnimeService;

public class AnimeTrackerGUI extends JFrame {
    private static final Color BG = new Color(15, 18, 30);
    private static final Color PANEL = new Color(25, 30, 47);
    private static final Color PANEL_LIGHT = new Color(33, 39, 59);
    private static final Color ACCENT = new Color(155, 110, 255);
    private static final Color TEXT = new Color(238, 240, 250);
    private static final Color MUTED = new Color(153, 161, 184);
    private static final Color GREEN = new Color(83, 205, 158);

    private final AnimeService service = new AnimeService();

    private JTextField txtTitle, txtGenre, txtRating, txtWatched, txtTotal, txtDuration, txtSearch;
    private JTextArea txtReview;
    private JComboBox<String> cmbType, cmbStatus, cmbFilter;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel totalValue, watchingValue, completedValue, averageValue;
    private String selectedId = null;

    public AnimeTrackerGUI() {
        setTitle("AniTrack | Personal Anime Library");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1180, 760));
        setSize(1320, 820);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);
        add(buildMainContent(), BorderLayout.CENTER);

        refreshTable(service.getAllMedia());
        setVisible(true);
    }

    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setBackground(new Color(20, 24, 39));
        side.setPreferredSize(new Dimension(205, 0));
        side.setBorder(new EmptyBorder(25, 17, 20, 17));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("✦  AniTrack");
        logo.setForeground(TEXT);
        logo.setFont(new Font("SansSerif", Font.BOLD, 24));
        logo.setBorder(new EmptyBorder(3, 5, 35, 0));
        side.add(logo);

        JLabel section = new JLabel("WORKSPACE");
        section.setForeground(MUTED);
        section.setFont(new Font("SansSerif", Font.BOLD, 10));
        section.setBorder(new EmptyBorder(0, 8, 12, 0));
        side.add(section);

        side.add(navItem("▦   Overview", true));
        side.add(Box.createVerticalStrut(7));
        side.add(navItem("▤   My Library", false));
        side.add(Box.createVerticalStrut(7));
        side.add(navItem("＋   Add a title", false));

        side.add(Box.createVerticalGlue());

        JPanel note = new JPanel();
        note.setBackground(PANEL);
        note.setBorder(new EmptyBorder(14, 12, 14, 12));
        note.setLayout(new BoxLayout(note, BoxLayout.Y_AXIS));
        JLabel noteTitle = new JLabel("YOUR COLLECTION");
        noteTitle.setForeground(ACCENT);
        noteTitle.setFont(new Font("SansSerif", Font.BOLD, 10));
        JLabel noteText = new JLabel("<html>Every episode,<br>every memory.</html>");
        noteText.setForeground(TEXT);
        noteText.setFont(new Font("SansSerif", Font.PLAIN, 13));
        noteText.setBorder(new EmptyBorder(8, 0, 0, 0));
        note.add(noteTitle);
        note.add(noteText);
        side.add(note);

        JLabel footer = new JLabel("  Personal media tracker");
        footer.setForeground(MUTED);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 10));
        footer.setBorder(new EmptyBorder(18, 0, 0, 0));
        side.add(footer);
        return side;
    }

    private JPanel navItem(String text, boolean active) {
        JPanel item = new JPanel(new BorderLayout());
        item.setMaximumSize(new Dimension(175, 42));
        item.setBackground(active ? new Color(55, 43, 86) : new Color(20, 24, 39));
        item.setBorder(new EmptyBorder(11, 12, 11, 8));
        JLabel label = new JLabel(text);
        label.setForeground(active ? TEXT : MUTED);
        label.setFont(new Font("SansSerif", active ? Font.BOLD : Font.PLAIN, 13));
        item.add(label);
        return item;
    }

    private JPanel buildMainContent() {
        JPanel main = new JPanel(new BorderLayout(0, 18));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(27, 30, 25, 30));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Your anime universe");
        heading.setForeground(TEXT);
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        JLabel subtitle = new JLabel("Keep track of what you've watched and what comes next.");
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setBorder(new EmptyBorder(6, 1, 0, 0));
        titles.add(heading);
        titles.add(subtitle);

        JLabel date = new JLabel("  PERSONAL LIBRARY  ");
        date.setForeground(ACCENT);
        date.setFont(new Font("SansSerif", Font.BOLD, 11));
        date.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(82, 64, 125)),
                new EmptyBorder(9, 10, 9, 10)));
        top.add(titles, BorderLayout.WEST);
        top.add(date, BorderLayout.EAST);

        JPanel stats = new JPanel(new GridLayout(1, 4, 13, 0));
        stats.setOpaque(false);
        totalValue = new JLabel("0");
        watchingValue = new JLabel("0");
        completedValue = new JLabel("0");
        averageValue = new JLabel("—");
        stats.add(statCard("TOTAL TITLES", totalValue, "Anime & movies", ACCENT));
        stats.add(statCard("WATCHING", watchingValue, "Currently in progress", new Color(83, 177, 255)));
        stats.add(statCard("COMPLETED", completedValue, "Finished titles", GREEN));
        stats.add(statCard("AVERAGE RATING", averageValue, "Your personal score", new Color(255, 190, 95)));

        JPanel libraryPanel = new JPanel(new BorderLayout(0, 13));
        libraryPanel.setBackground(PANEL);
        libraryPanel.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel libraryHeader = new JPanel(new BorderLayout());
        libraryHeader.setOpaque(false);
        JLabel libraryTitle = new JLabel("Your library");
        libraryTitle.setForeground(TEXT);
        libraryTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        JLabel libraryHint = new JLabel("  Select a row to edit its details");
        libraryHint.setForeground(MUTED);
        libraryHint.setFont(new Font("SansSerif", Font.PLAIN, 11));
        JPanel libraryLabels = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        libraryLabels.setOpaque(false);
        libraryLabels.add(libraryTitle);
        libraryLabels.add(libraryHint);

        JPanel tools = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tools.setOpaque(false);
        txtSearch = new JTextField(13);
        styleTextField(txtSearch);
        txtSearch.setToolTipText("Search title...");
        JButton searchButton = button("Search", ACCENT);
        searchButton.addActionListener(e -> search());
        cmbFilter = new JComboBox<>(new String[]{"All statuses", "Watching", "Completed", "Plan to Watch", "On Hold", "Dropped"});
        styleCombo(cmbFilter);
        cmbFilter.addActionListener(e -> applyFilter());
        tools.add(txtSearch);
        tools.add(searchButton);
        tools.add(cmbFilter);

        libraryHeader.add(libraryLabels, BorderLayout.WEST);
        libraryHeader.add(tools, BorderLayout.EAST);

        String[] columns = {"TITLE", "TYPE", "GENRE", "PROGRESS", "STATUS", "RATING"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(37);
        table.setBackground(PANEL);
        table.setForeground(TEXT);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setSelectionBackground(new Color(67, 53, 101));
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(47, 54, 75));
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setBackground(PANEL_LIGHT);
        table.getTableHeader().setForeground(MUTED);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 10));
        table.getTableHeader().setPreferredSize(new Dimension(0, 36));
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(48, 55, 77)));
        scroll.getViewport().setBackground(PANEL);

        JPanel editor = buildEditorPanel();
        JScrollPane editorScroll = new JScrollPane(editor);
        editorScroll.setBorder(null);
        editorScroll.getViewport().setBackground(PANEL_LIGHT);
        editorScroll.getVerticalScrollBar().setUnitIncrement(14);
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scroll, editorScroll);
        split.setResizeWeight(0.68);
        split.setDividerSize(8);
        split.setBorder(null);
        split.setBackground(PANEL);

        libraryPanel.add(libraryHeader, BorderLayout.NORTH);
        libraryPanel.add(split, BorderLayout.CENTER);

        JPanel upper = new JPanel(new BorderLayout(0, 18));
        upper.setOpaque(false);
        upper.add(top, BorderLayout.NORTH);
        upper.add(stats, BorderLayout.CENTER);

        main.add(upper, BorderLayout.NORTH);
        main.add(libraryPanel, BorderLayout.CENTER);
        return main;
    }

    private JPanel statCard(String label, JLabel value, String detail, Color accent) {
        JPanel card = new JPanel();
        card.setBackground(PANEL);
        card.setBorder(new EmptyBorder(14, 16, 14, 14));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        JLabel name = new JLabel(label);
        name.setForeground(MUTED);
        name.setFont(new Font("SansSerif", Font.BOLD, 10));
        value.setForeground(accent);
        value.setFont(new Font("SansSerif", Font.BOLD, 27));
        JLabel sub = new JLabel(detail);
        sub.setForeground(MUTED);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 10));
        card.add(name);
        card.add(Box.createVerticalStrut(7));
        card.add(value);
        card.add(Box.createVerticalStrut(3));
        card.add(sub);
        return card;
    }

    private JPanel buildEditorPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL_LIGHT);
        panel.setBorder(new EmptyBorder(14, 14, 12, 14));
        panel.setPreferredSize(new Dimension(290, 0));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("TITLE DETAILS");
        title.setForeground(ACCENT);
        title.setFont(new Font("SansSerif", Font.BOLD, 11));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(title);
        panel.add(Box.createVerticalStrut(12));

        cmbType = new JComboBox<>(new String[]{"Anime", "Movie"});
        cmbStatus = new JComboBox<>(new String[]{"Plan to Watch", "Watching", "Completed", "On Hold", "Dropped"});
        txtTitle = field(panel, "Title");
        txtGenre = field(panel, "Genre");
        addLabeled(panel, "Media type", cmbType);
        addLabeled(panel, "Watching status", cmbStatus);
        txtWatched = field(panel, "Episodes watched");
        txtTotal = field(panel, "Total episodes (0 = unknown)");
        txtDuration = field(panel, "Movie duration (minutes)");
        addLabeled(panel, "Rating (0 - 10)", txtRating = new JTextField());
        styleTextField(txtRating);

        cmbType.addActionListener(e -> updateTypeFields());
        updateTypeFields();

        JLabel reviewLabel = new JLabel("PERSONAL REVIEW");
        reviewLabel.setForeground(MUTED);
        reviewLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        reviewLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        reviewLabel.setBorder(new EmptyBorder(10, 0, 5, 0));
        panel.add(reviewLabel);

        txtReview = new JTextArea(4, 15);
        txtReview.setLineWrap(true);
        txtReview.setWrapStyleWord(true);
        txtReview.setBackground(new Color(20, 25, 40));
        txtReview.setForeground(TEXT);
        txtReview.setCaretColor(TEXT);
        txtReview.setFont(new Font("SansSerif", Font.PLAIN, 12));
        txtReview.setBorder(new EmptyBorder(8, 8, 8, 8));
        JScrollPane reviewScroll = new JScrollPane(txtReview);
        reviewScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        reviewScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        panel.add(reviewScroll);

        panel.add(Box.createVerticalStrut(12));
        JButton add = button("＋  Add title", ACCENT);
        JButton update = button("Update selected", new Color(74, 112, 170));
        JButton delete = button("Delete selected", new Color(160, 68, 85));
        JButton clear = button("Clear form", new Color(75, 82, 103));
        add.setAlignmentX(Component.LEFT_ALIGNMENT);
        update.setAlignmentX(Component.LEFT_ALIGNMENT);
        delete.setAlignmentX(Component.LEFT_ALIGNMENT);
        clear.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(add);
        panel.add(Box.createVerticalStrut(7));
        panel.add(update);
        panel.add(Box.createVerticalStrut(7));
        panel.add(delete);
        panel.add(Box.createVerticalStrut(7));
        panel.add(clear);

        add.addActionListener(e -> addMedia());
        update.addActionListener(e -> updateMedia());
        delete.addActionListener(e -> deleteMedia());
        clear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                loadSelected();
            }
        });
        return panel;
    }

    private JTextField field(JPanel panel, String label) {
        JTextField field = new JTextField();
        addLabeled(panel, label, field);
        return field;
    }

    private void addLabeled(JPanel panel, String label, JComponent component) {
        JLabel lbl = new JLabel(label);
        lbl.setForeground(MUTED);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        component.setAlignmentX(Component.LEFT_ALIGNMENT);
        component.setMaximumSize(new Dimension(Integer.MAX_VALUE, 31));
        if (component instanceof JTextField) styleTextField((JTextField) component);
        if (component instanceof JComboBox<?>) styleCombo((JComboBox<?>) component);
        panel.add(lbl);
        panel.add(Box.createVerticalStrut(4));
        panel.add(component);
        panel.add(Box.createVerticalStrut(8));
    }

    private void styleTextField(JTextField field) {
        field.setBackground(new Color(20, 25, 40));
        field.setForeground(TEXT);
        field.setCaretColor(TEXT);
        field.setFont(new Font("SansSerif", Font.PLAIN, 12));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(61, 69, 94)),
                new EmptyBorder(6, 8, 6, 8)));
    }

    private void styleCombo(JComboBox<?> combo) {
        combo.setBackground(new Color(30, 36, 54));
        combo.setForeground(TEXT);
        combo.setFont(new Font("SansSerif", Font.PLAIN, 11));
    }

    private JButton button(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(9, 12, 9, 12));
        button.setFont(new Font("SansSerif", Font.BOLD, 11));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return button;
    }

    private void updateTypeFields() {
        boolean anime = "Anime".equals(cmbType.getSelectedItem());
        txtWatched.setEnabled(anime);
        txtTotal.setEnabled(anime);
        txtDuration.setEnabled(!anime);
        txtWatched.setBackground(anime ? new Color(20, 25, 40) : new Color(42, 45, 58));
        txtTotal.setBackground(anime ? new Color(20, 25, 40) : new Color(42, 45, 58));
        txtDuration.setBackground(!anime ? new Color(20, 25, 40) : new Color(42, 45, 58));
    }

    private Media createMediaFromForm(String id) {
        String title = txtTitle.getText().trim();
        String genre = txtGenre.getText().trim();
        String status = (String) cmbStatus.getSelectedItem();
        String review = txtReview.getText().trim();

        if (title.isEmpty() || genre.isEmpty()) {
            showMessage("Please enter a title and genre.");
            return null;
        }

        try {
            double rating = Double.parseDouble(txtRating.getText().trim());
            if (rating < 0 || rating > 10) {
                showMessage("Rating must be between 0 and 10.");
                return null;
            }

            if ("Anime".equals(cmbType.getSelectedItem())) {
                int watched = Integer.parseInt(txtWatched.getText().trim());
                int total = Integer.parseInt(txtTotal.getText().trim());
                if (watched < 0 || total < 0 || (total > 0 && watched > total)) {
                    showMessage("Enter valid episode numbers. Watched cannot exceed total.");
                    return null;
                }
                return new Anime(id, title, genre, rating, status, review, watched, total);
            } else {
                int duration = Integer.parseInt(txtDuration.getText().trim());
                if (duration <= 0) {
                    showMessage("Movie duration must be greater than zero.");
                    return null;
                }
                return new Movie(id, title, genre, rating, status, review, duration);
            }
        } catch (NumberFormatException ex) {
            showMessage("Please enter valid numbers for rating and progress.");
            return null;
        }
    }

    private void addMedia() {
        String id = "MEDIA-" + System.currentTimeMillis();
        Media media = createMediaFromForm(id);
        if (media == null) return;
        if (service.addMedia(media)) {
            refreshTable(service.getAllMedia());
            updateStats();
            clearForm();
            showMessage("Title added to your library!");
        }
    }

    private void updateMedia() {
        if (selectedId == null) {
            showMessage("Select a title from the table first.");
            return;
        }
        Media media = createMediaFromForm(selectedId);
        if (media == null) return;
        service.updateMedia(selectedId, media);
        refreshTable(service.getAllMedia());
        updateStats();
        clearForm();
        showMessage("Title updated successfully.");
    }

    private void deleteMedia() {
        if (selectedId == null) {
            showMessage("Select a title from the table first.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Delete this title from your library?", "Confirm deletion",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            service.deleteMedia(selectedId);
            refreshTable(service.getAllMedia());
            updateStats();
            clearForm();
        }
    }

    private void search() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) refreshTable(service.getAllMedia());
        else refreshTable(service.searchByTitle(keyword));
    }

    private void applyFilter() {
        String filter = (String) cmbFilter.getSelectedItem();
        ArrayList<Media> results = new ArrayList<>();
        for (Media media : service.getAllMedia()) {
            if ("All statuses".equals(filter) || media.getStatus().equals(filter)) {
                results.add(media);
            }
        }
        refreshTable(results);
    }

    private void refreshTable(ArrayList<Media> list) {
        tableModel.setRowCount(0);
        for (Media media : list) {
            tableModel.addRow(new Object[]{
                    media.getTitle(), media.getType(), media.getGenre(),
                    media.getProgress(), media.getStatus(),
                    String.format("%.1f / 10", media.getRating())
            });
        }
        updateStats();
    }

    private void updateStats() {
        ArrayList<Media> all = service.getAllMedia();
        int watching = 0, completed = 0;
        double totalRating = 0;
        for (Media media : all) {
            if ("Watching".equals(media.getStatus())) watching++;
            if ("Completed".equals(media.getStatus())) completed++;
            totalRating += media.getRating();
        }
        totalValue.setText(String.valueOf(all.size()));
        watchingValue.setText(String.valueOf(watching));
        completedValue.setText(String.valueOf(completed));
        averageValue.setText(all.isEmpty() ? "—" : String.format("%.1f", totalRating / all.size()));
    }

    private void loadSelected() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        String title = tableModel.getValueAt(row, 0).toString();
        String type = tableModel.getValueAt(row, 1).toString();
        for (Media media : service.getAllMedia()) {
            if (media.getTitle().equals(title) && media.getType().equals(type)) {
                selectedId = media.getId();
                txtTitle.setText(media.getTitle());
                txtGenre.setText(media.getGenre());
                txtRating.setText(String.valueOf(media.getRating()));
                cmbType.setSelectedItem(media.getType());
                cmbStatus.setSelectedItem(media.getStatus());
                txtReview.setText(media.getReview());
                if (media instanceof Anime) {
                    Anime anime = (Anime) media;
                    txtWatched.setText(String.valueOf(anime.getEpisodesWatched()));
                    txtTotal.setText(String.valueOf(anime.getTotalEpisodes()));
                    txtDuration.setText("");
                } else if (media instanceof Movie) {
                    Movie movie = (Movie) media;
                    txtDuration.setText(String.valueOf(movie.getDurationMinutes()));
                    txtWatched.setText("");
                    txtTotal.setText("");
                }
                return;
            }
        }
    }

    private void clearForm() {
        selectedId = null;
        txtTitle.setText("");
        txtGenre.setText("");
        txtRating.setText("");
        txtWatched.setText("");
        txtTotal.setText("");
        txtDuration.setText("");
        txtReview.setText("");
        cmbType.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        table.clearSelection();
        updateTypeFields();
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "AniTrack",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
