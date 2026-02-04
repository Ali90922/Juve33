package com.fanfit.business;

public class UserProfile {

    public final String fullName;
    public final String email;
    public final String timezone;
    public final boolean notifications;
    public final boolean wifiOnly;
    public final String timeFormat;
    public final String theme;

    public UserProfile(String fullName, String email,
                       String timezone,
                       boolean notifications,
                       boolean wifiOnly,
                       String timeFormat,
                       String theme) {
        this.fullName = fullName;
        this.email = email;
        this.timezone = timezone;
        this.notifications = notifications;
        this.wifiOnly = wifiOnly;
        this.timeFormat = timeFormat;
        this.theme = theme;
    }
}
