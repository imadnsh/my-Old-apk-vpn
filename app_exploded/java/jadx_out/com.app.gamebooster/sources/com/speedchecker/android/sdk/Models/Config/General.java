package com.speedchecker.android.sdk.Models.Config;

import java.util.Iterator;
import java.util.List;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class General {

    @JQ1("alarmWakeupIntervalPerApp")
    private List<AlarmWakeupIntervalPerApp> alarmWakeupIntervalPerApp = null;

    @JQ1("configDisabledPerApp")
    private List<String> configDisabledPerApp = null;

    @JQ1("passiveDisabledPerApp")
    private List<String> passiveDisabledPerApp = null;

    @JQ1("optionalLocationPerApp")
    private List<String> optionalLocationPerApp = null;

    @JQ1("optionalLocationCountries")
    private List<String> optionalLocationCountries = null;

    public AlarmWakeupIntervalPerApp getPackageAlarmWakeupInterval(String str) {
        List<AlarmWakeupIntervalPerApp> list = this.alarmWakeupIntervalPerApp;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (AlarmWakeupIntervalPerApp alarmWakeupIntervalPerApp : this.alarmWakeupIntervalPerApp) {
            if (alarmWakeupIntervalPerApp != null && alarmWakeupIntervalPerApp.getAppId() != null && str.contentEquals(alarmWakeupIntervalPerApp.getAppId())) {
                return alarmWakeupIntervalPerApp;
            }
        }
        return null;
    }

    public boolean isConfigDisabled(String str) {
        List<String> list = this.configDisabledPerApp;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (String str2 : this.configDisabledPerApp) {
            if (str2 != null && str.contentEquals(str2)) {
                return true;
            }
        }
        return false;
    }

    public boolean isLocationOptional(String str) {
        List<String> list = this.optionalLocationPerApp;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (String str2 : this.optionalLocationPerApp) {
            if (str2 != null && str.contentEquals(str2)) {
                return true;
            }
        }
        return false;
    }

    public boolean isLocationOptionalCountryAllowed(String str) {
        List<String> list = this.optionalLocationCountries;
        if (list == null || list.isEmpty()) {
            return true;
        }
        Iterator<String> it = this.optionalLocationCountries.iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase(it.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean isPassiveDisabled(String str) {
        List<String> list = this.passiveDisabledPerApp;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (String str2 : this.passiveDisabledPerApp) {
            if (str2 != null && str.contentEquals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "General{alarmWakeupIntervalPerApp=" + this.alarmWakeupIntervalPerApp + '}';
    }
}
