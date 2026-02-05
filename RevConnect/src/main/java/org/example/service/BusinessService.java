package org.example.service;

import org.example.dao.BusinessProfileDao;
import org.example.dao.ExternalLinkDao;
import org.example.models.BusinessProfile;
import org.example.models.ExternalLink;

import java.util.List;

public class BusinessService {

    private final BusinessProfileDao profileDao = new BusinessProfileDao();
    private final ExternalLinkDao linkDao = new ExternalLinkDao();

    public boolean createBusinessProfile(BusinessProfile bp) {
        return profileDao.create(bp);
    }

    public BusinessProfile getBusinessProfile(int userId) {
        return profileDao.getByUserId(userId);
    }

    public boolean addExternalLink(ExternalLink link) {
        return linkDao.add(link);
    }

    public List<ExternalLink> getExternalLinks(int businessProfileId) {
        return linkDao.getByBusinessProfile(businessProfileId);
    }
}
