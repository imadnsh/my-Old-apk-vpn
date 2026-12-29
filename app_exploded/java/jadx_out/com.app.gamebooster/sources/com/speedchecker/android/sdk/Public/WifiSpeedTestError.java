package com.speedchecker.android.sdk.Public;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class WifiSpeedTestError {
    public static final int CONGESTED_WIFI = 7;

    @Deprecated
    public static final int DEVICE_NOT_SUPPORTED = 0;
    public static final int EMPTY_RESULT = 1;
    public static final int EXCEPTION = 3;
    public static final int NO_CONNECTION = 2;
    public static final int SLOW_WIFI = 6;
    public static final int UNSTABLE_WIFI = 5;
    public static final int USER_STOPPED_TEST = 4;
    private int errorID;
    private String exceptionMessage;

    public WifiSpeedTestError(int i) {
        this.errorID = i;
    }

    public int getErrorID() {
        return this.errorID;
    }

    public String getMessage() {
        String str;
        return (this.errorID != 3 || (str = this.exceptionMessage) == null || str.isEmpty()) ? getMessage(this.errorID) : this.exceptionMessage;
    }

    public WifiSpeedTestError(int i, String str) {
        this.exceptionMessage = str;
        this.errorID = i;
    }

    public static String getMessage(int i) {
        if (i == 0) {
            return "Your device does not support Wi-Fi test";
        }
        if (i == 1) {
            return "Test finished with empty result";
        }
        if (i == 2) {
            return "No connection";
        }
        if (i == 4) {
            return "User stopped test";
        }
        if (i == 5) {
            return "Your wi-fi is unstable at the moment";
        }
        if (i == 6) {
            return "Your wi-fi is slow at the moment";
        }
        if (i != 7) {
            return "Unknown error";
        }
        return "Measured wi-fi throughput indicates that there is some wi-fi congestion on the network";
    }
}
