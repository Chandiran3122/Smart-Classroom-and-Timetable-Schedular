package com.smartclassroom.scheduler.modules.admin.dto;

public class GlobalSearchResultDto {
    private String id;
    private String category; // INSTITUTION, USER, ROLE, PERMISSION, ACADEMIC_YEAR, HOLIDAY
    private String title;
    private String subtitle;
    private String url;

    public GlobalSearchResultDto() {
    }

    public GlobalSearchResultDto(String id, String category, String title, String subtitle, String url) {
        this.id = id;
        this.category = category;
        this.title = title;
        this.subtitle = subtitle;
        this.url = url;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
}
