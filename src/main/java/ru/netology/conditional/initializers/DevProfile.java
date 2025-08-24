package ru.netology.conditional.initializers;

public class DevProfile implements ISystemProfile {
    @Override
    public String getProfile() {
        return "Current profile is dev";
    }
}