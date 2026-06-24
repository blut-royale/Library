package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "title")
    private String title;
    @Column(name = "author")
    private String author;
    @Column(name = "type")
    @Enumerated(EnumType.STRING)
    private BookType type;
    @Column(name = "format")
    @Enumerated(EnumType.STRING)
    private BookFormat format;
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private BookStatus status;
    @Column(name = "series_name")
    private String seriesName;
    @Column(name = "volume_number")
    private double volumeNumber;
    @Column(name = "genre")
    private String genre;
    @Column(name = "themes")
    private String themes;

    public Book() {
    }

    public Book(String title, String author, BookType type, BookFormat format,
                BookStatus status, String seriesName, double volumeNumber,
                String genre, String themes) {
        this.title = title;
        this.author = author;
        this.type = type;
        this.format = format;
        this.status = status;
        this.seriesName = seriesName;
        this.volumeNumber = volumeNumber;
        this.genre = genre;
        this.themes = themes;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public BookStatus getStatus() { return status; }
    public BookType getType() { return type; }
    public BookFormat getFormat() { return format; }
    public String getSeriesName() { return seriesName; }
    public double getVolumeNumber() { return volumeNumber; }
    public String getGenre() { return genre; }
    public String getThemes() { return themes; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setType(BookType type) { this.type = type; }
    public void setFormat(BookFormat format) { this.format = format; }
    public void setStatus(BookStatus status) { this.status = status; }
    public void setSeriesName(String seriesName) { this.seriesName = seriesName; }
    public void setVolumeNumber(double volumeNumber) { this.volumeNumber = volumeNumber; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setThemes(String themes) { this.themes = themes; }

    public String getSeriesInfo() {
        if (type == BookType.STANDALONE) {
            return "-";
        }
        return seriesName + " #" + volumeNumber;
    }

    public String getDisplayType() {
        if (type == BookType.SERIES) {
            return "Series";
        }
        return "Standalone";
    }

    public String getDisplayFormat() {
        if (format == BookFormat.PAPERBACK) {
            return "Paperback";
        }
        if (format == BookFormat.HARDCOVER) {
            return "Hardcover";
        }
        return format.toString();
    }

    public String getDisplayStatus() {
        if (status == BookStatus.READ) {
            return "Read";
        }
        if (status == BookStatus.UNREAD) {
            return "Unread";
        }
        return "Abandoned";
    }

    @Override
    public String toString() {
        return title + " - " + author;
    }
}