package com.example.learningplatform.service;

import com.example.learningplatform.entity.Profile;
import com.example.learningplatform.entity.User;
import com.example.learningplatform.repository.ProfileRepository;
import com.example.learningplatform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public Profile createProfile(Long userId, Profile profile) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));

        if (profileRepository.findByUserId(userId).isPresent()) {
            throw new IllegalStateException("Профиль для этого пользователя уже существует");
        }

        profile.setUser(user);
        return profileRepository.save(profile);
    }

    public Profile getProfile(Long userId) {
        return profileRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Профиль не найден"));
    }

    public Profile updateProfile(Long userId, Profile updated) {
        Profile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Профиль не найден"));

        profile.setBio(updated.getBio());
        profile.setAvatarUrl(updated.getAvatarUrl());
        profile.setPhone(updated.getPhone());
        profile.setAddress(updated.getAddress());

        return profileRepository.save(profile);
    }

    public void deleteProfile(Long userId) {
        Profile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Профиль не найден"));

        profileRepository.delete(profile);
    }
}
