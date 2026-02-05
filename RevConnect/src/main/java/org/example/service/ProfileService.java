package org.example.service;

import org.example.dao.ProfileDao;
import org.example.models.Profile;

public class ProfileService {

    private ProfileDao profileDao = new ProfileDao();

    public boolean createProfile(Profile profile) {
        return profileDao.createProfile(profile);
    }

    public Profile getProfile(int userId) {
        return profileDao.getProfileByUserId(userId);
    }

    public boolean updateProfile(Profile profile) {
        return profileDao.updateProfile(profile);
    }

    public Profile getProfileByUserId(int userId) {
        return profileDao.getProfileByUserId(userId);
    }

}
