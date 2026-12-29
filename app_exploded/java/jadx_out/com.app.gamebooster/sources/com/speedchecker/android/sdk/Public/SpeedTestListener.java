package com.speedchecker.android.sdk.Public;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface SpeedTestListener {

    public interface GetBestServer {
        void getBestServerCallback(Server server);
    }

    void onDownloadTestFinished(double d);

    void onDownloadTestProgress(int i, double d, double d2);

    void onDownloadTestStarted();

    void onFetchServerFailed(Integer num);

    void onFindingBestServerStarted();

    void onPingFinished(int i, int i2);

    void onPingStarted();

    void onTestFatalError(String str);

    void onTestFinished(SpeedTestResult speedTestResult);

    void onTestInterrupted(String str);

    void onTestStarted();

    void onTestWarning(String str);

    void onUploadTestFinished(double d);

    void onUploadTestProgress(int i, double d, double d2);

    void onUploadTestStarted();
}
