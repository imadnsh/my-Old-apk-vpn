package com.speedchecker.android.sdk.Public;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface WifiSpeedTestListener {
    void onPingFinished(int i);

    void onPingStarted();

    void onTestFatalError(WifiSpeedTestError wifiSpeedTestError);

    void onTestFinished(WifiSpeedTestResult wifiSpeedTestResult);

    void onTestInterrupted(WifiSpeedTestError wifiSpeedTestError);

    void onTestProgress(int i, double d, double d2);

    void onTestStarted();

    void onTestWarning(WifiSpeedTestError wifiSpeedTestError);
}
