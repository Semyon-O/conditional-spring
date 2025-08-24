package ru.netology.conditional.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.conditional.initializers.ISystemProfile;

@RestController
@RequestMapping("/")
public class ProfileController {
    private ISystemProfile profile;

    public ProfileController(ISystemProfile profile) {
        this.profile = profile;
    }

    @GetMapping("profile")
    public String getProfile() {
        return profile.getProfile();
    }
}