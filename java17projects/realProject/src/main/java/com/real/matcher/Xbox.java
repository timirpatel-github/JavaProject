package com.real.matcher;

import java.util.Calendar;
import java.util.List;

public class Xbox {

    private String country;
    private String studioNetwork;
    private String mediaId;
    private String title;
    private String originalReleaseDate;
    private String mediaType;
    private String seriesMediaId;
    private String seasonMediaId;
    private String seriesTitle;
    private String seasonNumber;
    private String episodeNumber;
    private String licenseType;
    private double actualRetailPrice;
    private String offerStartDate;
    private String offerEndDate;
    private String actors;
    private String director;
    private String xboxLiveURL;

    public Xbox(String country, String studioNetwork, String mediaId, String title, String originalReleaseDate, String mediaType, String seriesMediaId, String seasonMediaId, String seriesTitle, String seasonNumber, String episodeNumber, String licenseType, double actualRetailPrice, String offerStartDate, String offerEndDate, String actors, String director, String xboxLiveURL) {
        this.country = country;
        this.studioNetwork = studioNetwork;
        this.mediaId = mediaId;
        this.title = title;
        this.originalReleaseDate = originalReleaseDate;
        this.mediaType = mediaType;
        this.seriesMediaId = seriesMediaId;
        this.seasonMediaId = seasonMediaId;
        this.seriesTitle = seriesTitle;
        this.seasonNumber = seasonNumber;
        this.episodeNumber = episodeNumber;
        this.licenseType = licenseType;
        this.actualRetailPrice = actualRetailPrice;
        this.offerStartDate = offerStartDate;
        this.offerEndDate = offerEndDate;
        this.actors = actors;
        this.director = director;
        this.xboxLiveURL = xboxLiveURL;
    }

    public Xbox(String title, String actors, String mediaId, String originalReleaseDate, String director) {
        this.title = title;
        this.actors = actors;
        this.mediaId = mediaId;
        this.originalReleaseDate =originalReleaseDate;
        this.director= director;
    }

    // Getters and setters
    public  String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public  String getmediaId()  { return mediaId; }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    @Override
    public String toString() {
        return "Xbox{" +
                "country='" + country + '\'' +
                ", studioNetwork='" + studioNetwork + '\'' +
                ", mediaId='" + mediaId + '\'' +
                ", title='" + title + '\'' +
                ", originalReleaseDate='" + originalReleaseDate + '\'' +
                ", mediaType='" + mediaType + '\'' +
                ", seriesMediaId='" + seriesMediaId + '\'' +
                ", seasonMediaId='" + seasonMediaId + '\'' +
                ", seriesTitle='" + seriesTitle + '\'' +
                ", seasonNumber='" + seasonNumber + '\'' +
                ", episodeNumber='" + episodeNumber + '\'' +
                ", licenseType='" + licenseType + '\'' +
                ", actualRetailPrice=" + actualRetailPrice +
                ", offerStartDate='" + offerStartDate + '\'' +
                ", offerEndDate='" + offerEndDate + '\'' +
                ", actors='" + actors + '\'' +
                ", director='" + director + '\'' +
                ", xboxLiveURL='" + xboxLiveURL + '\'' +
                '}';
    }



}