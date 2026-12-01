package com.devgroup.bookcycle.dto.livroDTO.brasilApi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BrasilApiResponse {

    private String isbn;
    private String title;
    private String subtitle;
    private List<String> authors;
    private List<String> subjects;
    private String publisher;
    private String synopsis;
    private Integer year;
    private Integer page_count;
    private String cover_url;

    // Getters e Setters

    public List<String> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<String> subjects) {
        this.subjects = subjects;
    }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public List<String> getAuthors() { return authors; }
    public void setAuthors(List<String> authors) { this.authors = authors; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Integer getPage_count() { return page_count; }
    public void setPage_count(Integer page_count) { this.page_count = page_count; }

    public String getCover_url() { return cover_url; }
    public void setCover_url(String cover_url) { this.cover_url = cover_url; }
}