package edu.cscc.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;

@Entity
public class Records {

    public Records() {}

    public Records(
            long id,
            String recTitle,
            String recArtist,
            String recLabel,
            int releaseYear,
            int numberTracks,
            int recordSize,
            boolean isDamaged) {

        this.id = id;
        this.recTitle = recTitle;
        this.recArtist = recArtist;
        this.recLabel = recLabel;
        this.releaseYear = releaseYear;
        this.numberTracks = numberTracks;
        this.recordSize = recordSize;
        this.damaged = isDamaged;
    }

    @Id
    @GeneratedValue(generator = "Records_SEQ", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "Records_SEQ", sequenceName = "Records_SEQ", allocationSize = 1)
    private long id;
    @NotEmpty(message="Please enter the Title")
    @Size(max=50)
    private String recTitle;
    @NotEmpty(message="Please enter the Artist")
    @Size(max=40)
    private String recArtist;
    @NotEmpty(message = "Please enter the name of the Record Company")
    @Size(max=40)
    private String recLabel;
    @Min(value = 1930, message = "Release year must be 1930 or later!")
    private int releaseYear;
    @Min(value = 1, message = "Must have at least 1 track.")
    @Max(value = 20, message = "Can not have more than 20 tracks.")
    private int numberTracks;
    @Positive(message = "Must choose a Record Size")
    private int recordSize;
    private boolean damaged;

    

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getRecTitle() { return recTitle; }
    public void setRecTitle(String recTitle) { this.recTitle = recTitle; }

    public String getRecArtist() { return recArtist; }
    public void setRecArtist(String recArtist) { this.recArtist = recArtist; }

    public String getRecLabel() { return recLabel; }
    public void setRecLabel(String recLabel) { this.recLabel = recLabel; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    public int getNumberTracks() { return numberTracks; }
    public void setNumberTracks(int numberTracks) { this.numberTracks = numberTracks; }

    public int getRecordSize() { return recordSize; }
    public void setRecordSize(int recordSize) { this.recordSize = recordSize; }

    public boolean isDamaged() { return damaged; }
    public void setDamaged(boolean damaged) { this.damaged = damaged; }
}
