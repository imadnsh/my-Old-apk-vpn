package com.speedchecker.android.sdk.Models.Config;

import android.content.Context;
import java.util.List;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class PassiveMeasurement {

    @JQ1("MLUsageFrequency")
    public Double MLUsageFrequency;

    @JQ1("appIds")
    private List<String> appIds;

    @JQ1("appSettings")
    private List<AppSettings> appSettings;

    @JQ1("expectedCollectionTimeSec")
    private Integer expectedCollectionTimeSec;

    @JQ1("isEnableActiveIndoorOutdoorDetection")
    public Boolean isEnableActiveIndoorOutdoorDetection;

    @JQ1("isEnablePingModule")
    public Boolean isEnablePingModule;

    @JQ1("maxCollectionTimeSec")
    private Integer maxCollectionTimeSec;

    @JQ1("maxWorkerSessionTimeInCharging")
    private Integer maxWorkerSessionTimeInCharging;

    @JQ1("pingCount")
    public Integer pingCount;

    @JQ1("pingHost")
    public String pingHost;

    @JQ1("pingTimeout")
    public Long pingTimeout;

    @JQ1("sendThroughputDetailResults")
    private Integer sendThroughputDetailResults;

    @JQ1("throughputPercentLimitForActiveTests")
    private Integer throughputPercentLimitForActiveTests;

    @JQ1("throughputPercentLimitForNonActiveTests")
    private Integer throughputPercentLimitForNonActiveTests;

    @JQ1("maxValidLocationTime")
    private Integer maxValidLocationTime = 30;

    @JQ1("maxWorkerSessionTime")
    private Integer maxWorkerSessionTime = 540;

    @JQ1("maxSendLimitMB")
    public Integer maxSendLimitMB = 100;

    public PassiveMeasurement() {
        Boolean bool = Boolean.FALSE;
        this.isEnablePingModule = bool;
        this.isEnableActiveIndoorOutdoorDetection = bool;
        this.MLUsageFrequency = Double.valueOf(1.0d);
        this.pingHost = null;
        this.pingTimeout = 0L;
        this.pingCount = 0;
        this.maxWorkerSessionTimeInCharging = 540;
        this.appIds = null;
        this.throughputPercentLimitForActiveTests = 30;
        this.throughputPercentLimitForNonActiveTests = 30;
        this.sendThroughputDetailResults = 1;
        this.expectedCollectionTimeSec = null;
        this.maxCollectionTimeSec = null;
        this.appSettings = null;
    }

    private boolean allowForAppId(Context context) {
        if (getAppIds() != null && !getAppIds().isEmpty()) {
            String packageName = context.getApplicationContext().getPackageName();
            for (String str : getAppIds()) {
                if (str != null && str.contentEquals(packageName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Long getActiveLocationTime(Context context) {
        Long l;
        List<AppSettings> list = this.appSettings;
        if (list == null) {
            return null;
        }
        for (AppSettings appSettings : list) {
            if (appSettings.allowForAppId(context) && (l = appSettings.fusedLocationRequestInterval) != null) {
                return Long.valueOf(l.longValue() * 1000);
            }
        }
        return null;
    }

    public List<String> getAppIds() {
        return this.appIds;
    }

    public Integer getExpectedCollectionTimeSec(Context context) {
        Integer num;
        List<AppSettings> list = this.appSettings;
        if (list != null) {
            for (AppSettings appSettings : list) {
                if (appSettings.allowForAppId(context) && (num = appSettings.expectedCollectionTimeSec) != null) {
                    return num;
                }
            }
        }
        if (this.expectedCollectionTimeSec == null || !allowForAppId(context)) {
            return null;
        }
        return this.expectedCollectionTimeSec;
    }

    public Integer getGridInterval(Context context) {
        Integer num;
        List<AppSettings> list = this.appSettings;
        if (list == null) {
            return null;
        }
        for (AppSettings appSettings : list) {
            if (appSettings.allowForAppId(context) && (num = appSettings.passiveGridInterval) != null) {
                return Integer.valueOf(num.intValue() * 1000);
            }
        }
        return null;
    }

    public Integer getGridSize(Context context) {
        Integer num;
        List<AppSettings> list = this.appSettings;
        if (list == null) {
            return null;
        }
        for (AppSettings appSettings : list) {
            if (appSettings.allowForAppId(context) && (num = appSettings.passiveGridSize) != null) {
                return num;
            }
        }
        return null;
    }

    public Integer getMaxCollectionTimeSec(Context context) {
        Integer num;
        List<AppSettings> list = this.appSettings;
        if (list != null) {
            for (AppSettings appSettings : list) {
                if (appSettings.allowForAppId(context) && (num = appSettings.maxCollectionTimeSec) != null) {
                    return num;
                }
            }
        }
        if (this.maxCollectionTimeSec == null || !allowForAppId(context)) {
            return null;
        }
        return this.maxCollectionTimeSec;
    }

    public int getMaxValidLocationTime(Context context) {
        Integer num;
        List<AppSettings> list = this.appSettings;
        if (list != null) {
            for (AppSettings appSettings : list) {
                if (appSettings.allowForAppId(context) && (num = appSettings.maxValidLocationTime) != null) {
                    return num.intValue();
                }
            }
        }
        if (this.maxValidLocationTime == null || !allowForAppId(context)) {
            return 30;
        }
        return this.maxValidLocationTime.intValue();
    }

    public Integer getMaxWorkerSessionTime(Context context) {
        Integer num;
        List<AppSettings> list = this.appSettings;
        if (list != null) {
            for (AppSettings appSettings : list) {
                if (appSettings.allowForAppId(context) && (num = appSettings.maxWorkerSessionTime) != null) {
                    return num;
                }
            }
        }
        return Integer.valueOf((this.maxWorkerSessionTime == null || !allowForAppId(context)) ? 540 : this.maxWorkerSessionTime.intValue());
    }

    public int getMaxWorkerSessionTimeInCharging(Context context) {
        if (this.maxWorkerSessionTimeInCharging == null || !allowForAppId(context)) {
            return 540;
        }
        return this.maxWorkerSessionTimeInCharging.intValue();
    }

    public int getSendThroughputDetailResults(Context context) {
        if (this.sendThroughputDetailResults == null || !allowForAppId(context)) {
            return 1;
        }
        return this.sendThroughputDetailResults.intValue();
    }

    public int getThroughputPercentLimitForActiveTests(Context context) {
        if (this.throughputPercentLimitForActiveTests == null || !allowForAppId(context)) {
            return 30;
        }
        return this.throughputPercentLimitForActiveTests.intValue();
    }

    public int getThroughputPercentLimitForNonActiveTests(Context context) {
        if (this.throughputPercentLimitForNonActiveTests == null || !allowForAppId(context)) {
            return 30;
        }
        return this.throughputPercentLimitForNonActiveTests.intValue();
    }
}
