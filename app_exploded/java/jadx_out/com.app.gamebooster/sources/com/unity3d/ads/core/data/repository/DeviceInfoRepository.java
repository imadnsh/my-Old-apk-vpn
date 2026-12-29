package com.unity3d.ads.core.data.repository;

import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.A02;
import p000.C0102BY;
import p000.C9491Pn1;
import p000.EnumC8309vY;
import p000.InterfaceC13999y90;
import p000.InterfaceC8489yF;
import p000.W31;

@Metadata(m32049d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\u000b\u0010\u0004J\u0012\u0010\f\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0004\b\f\u0010\u0004J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0004\b\u000e\u0010\u0004J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0004\b\u000f\u0010\u0004R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010!R\u0014\u0010.\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010!R\u0014\u00100\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010%R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\n018&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00106\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010!R\u0014\u00108\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u0010!R\u0014\u0010:\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010!R\u0014\u0010<\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010!R\u0014\u0010@\u001a\u00020=8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010!R\u0014\u0010D\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010)R\u0014\u0010F\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010)R\u0014\u0010H\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010!R\u0014\u0010J\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010!R\u0014\u0010L\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010!R\u0014\u0010P\u001a\u00020M8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010%R\u0014\u0010V\u001a\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020M8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010OR\u0014\u0010Z\u001a\u00020M8&X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010OR\u0014\u0010\\\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010%R\u0014\u0010^\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010%R\u0014\u0010`\u001a\u00020=8&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010?¨\u0006a"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "", "LA02;", "staticDeviceInfo", "(LyF;)Ljava/lang/Object;", "cachedStaticDeviceInfo", "()LA02;", "LBY;", "dynamicDeviceInfoWithAccelerometer", "()LBY;", "", "getIdfi", "getAuidString", "Lus;", "getAuidByteString", "getUnityBuildGuid", "LW31;", "LA7;", "getAllowedPii", "()LW31;", "allowedPii", "getDynamicDeviceInfo", "dynamicDeviceInfo", "LPn1;", "getPiiData", "()LPn1;", "piiData", "Ly90;", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "getVolumeSettingsChange", "()Ly90;", "volumeSettingsChange", "getAnalyticsUserId", "()Ljava/lang/String;", "analyticsUserId", "", "getRingerMode", "()I", "ringerMode", "", "getSystemBootTime", "()J", "systemBootTime", "getOrientation", C5126m4.i.f35979n, "getConnectionTypeStr", "connectionTypeStr", "getCurrentUiTheme", "currentUiTheme", "", "getLocaleList", "()Ljava/util/List;", "localeList", "getAppName", "appName", "getModel", C4933c7.f34604B, "getManufacturer", "manufacturer", "getOsVersion", "osVersion", "", "getHasInternet", "()Z", "hasInternet", "getBundleVersion", "bundleVersion", "getTotalDiskSpace", "totalDiskSpace", "getTotalRamMemory", "totalRamMemory", "getInstallSource", "installSource", "getLanguage", "language", "getNetworkOperator", "networkOperator", "", "getBatteryLevel", "()D", C5126m4.j.f36030Y, "getBatteryStatus", "batteryStatus", "LvY;", "getConnectionType", "()LvY;", "connectionType", "getVolume", "volume", "getMaxVolume", "maxVolume", "getScreenWidth", "screenWidth", "getScreenHeight", "screenHeight", "getLimitedTracking", "limitedTracking", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface DeviceInfoRepository {
    A02 cachedStaticDeviceInfo();

    C0102BY dynamicDeviceInfoWithAccelerometer();

    W31 getAllowedPii();

    String getAnalyticsUserId();

    String getAppName();

    Object getAuidByteString(InterfaceC8489yF interfaceC8489yF);

    Object getAuidString(InterfaceC8489yF interfaceC8489yF);

    double getBatteryLevel();

    int getBatteryStatus();

    String getBundleVersion();

    EnumC8309vY getConnectionType();

    String getConnectionTypeStr();

    int getCurrentUiTheme();

    C0102BY getDynamicDeviceInfo();

    boolean getHasInternet();

    Object getIdfi(InterfaceC8489yF interfaceC8489yF);

    String getInstallSource();

    String getLanguage();

    boolean getLimitedTracking();

    List<String> getLocaleList();

    String getManufacturer();

    double getMaxVolume();

    String getModel();

    String getNetworkOperator();

    String getOrientation();

    String getOsVersion();

    C9491Pn1 getPiiData();

    int getRingerMode();

    int getScreenHeight();

    int getScreenWidth();

    long getSystemBootTime();

    long getTotalDiskSpace();

    long getTotalRamMemory();

    Object getUnityBuildGuid(InterfaceC8489yF interfaceC8489yF);

    double getVolume();

    InterfaceC13999y90 getVolumeSettingsChange();

    Object staticDeviceInfo(InterfaceC8489yF interfaceC8489yF);
}
