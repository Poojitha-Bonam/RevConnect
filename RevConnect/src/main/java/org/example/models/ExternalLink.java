package org.example.models;

public class ExternalLink {

    private int linkId;
    private int businessProfileId;
    private String url;
    private String description;

    public int getLinkId() {
        return linkId;
    }

    public void setLinkId(int linkId) {
        this.linkId = linkId;
    }

    public int getBusinessProfileId() {
        return businessProfileId;
    }

    public void setBusinessProfileId(int businessProfileId) {
        this.businessProfileId = businessProfileId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
