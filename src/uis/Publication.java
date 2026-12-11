package uis;

/** Научная публикация преподавателя. */
public class Publication {
    private final String title;
    private final int year;
    private final String journal;
    private final Teacher author;

    public Publication(String title, int year, String journal, Teacher author) {
        this.title = title;
        this.year = year;
        this.journal = journal;
        this.author = author;
    }

    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getJournal() { return journal; }
    public Teacher getAuthor() { return author; }
}
