package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Profile;
import com.example.learningplatform.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profiles")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping("/{userId}")
    public Profile createProfile(
            @PathVariable Long userId,
            @RequestBody Profile profile
    ) {
        return profileService.createProfile(userId, profile);
    }

    @GetMapping("/{userId}")
    public Profile getProfile(@PathVariable Long userId) {
        return profileService.getProfile(userId);
    }

    @PutMapping("/{userId}")
    public Profile updateProfile(
            @PathVariable Long userId,
            @RequestBody Profile updated
    ) {
        return profileService.updateProfile(userId, updated);
    }

    @DeleteMapping("/{userId}")
    public String deleteProfile(@PathVariable Long userId) {
        profileService.deleteProfile(userId);
        return "Профиль удалён";
    }
}
