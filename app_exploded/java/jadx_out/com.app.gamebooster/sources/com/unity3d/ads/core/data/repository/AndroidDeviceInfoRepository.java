package com.unity3d.ads.core.data.repository;

import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.A02;
import p000.AbstractC10379bz0;
import p000.AbstractC8978Ga2;
import p000.C0009A7;
import p000.C0102BY;
import p000.C11037g02;
import p000.C9491Pn1;
import p000.EnumC8309vY;
import p000.InterfaceC11844ky0;
import p000.InterfaceC13999y90;
import p000.InterfaceC8489yF;
import p000.W31;

@Metadata(m32049d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u000eJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u000eJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\u000eJ\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b\u0019\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R \u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0013R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010'R\u0014\u0010?\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010'R\u0014\u0010A\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u00106R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00140B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010'R\u0014\u0010I\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010'R\u0014\u0010K\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010'R\u0014\u0010M\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010'R\u0014\u0010Q\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010'R\u0014\u0010U\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010:R\u0014\u0010W\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010:R\u0014\u0010Y\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010'R\u0014\u0010[\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010'R\u0014\u0010]\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010'R\u0014\u0010a\u001a\u00020^8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0014\u0010c\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u00106R\u0014\u0010g\u001a\u00020d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010i\u001a\u00020^8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010`R\u0014\u0010k\u001a\u00020^8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u0010`R\u0014\u0010m\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u00106R\u0014\u0010o\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u00106R\u0014\u0010q\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010P¨\u0006r"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidDeviceInfoRepository;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;", "staticDeviceInfoDataSource", "Lcom/unity3d/ads/core/data/datasource/DynamicDeviceInfoDataSource;", "dynamicDeviceInfoDataSource", "Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;", "privacyDeviceInfoDataSource", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "<init>", "(Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;Lcom/unity3d/ads/core/data/datasource/DynamicDeviceInfoDataSource;Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "LA02;", "staticDeviceInfo", "(LyF;)Ljava/lang/Object;", "cachedStaticDeviceInfo", "()LA02;", "LBY;", "dynamicDeviceInfoWithAccelerometer", "()LBY;", "", "getIdfi", "getAuidString", "Lus;", "getAuidByteString", "getUnityBuildGuid", "Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;", "Lcom/unity3d/ads/core/data/datasource/DynamicDeviceInfoDataSource;", "Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "LW31;", "LA7;", "allowedPii", "LW31;", "getAllowedPii", "()LW31;", "analyticsUserId", "Ljava/lang/String;", "getAnalyticsUserId", "()Ljava/lang/String;", "Ly90;", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "volumeSettingsChange", "Ly90;", "getVolumeSettingsChange", "()Ly90;", "getDynamicDeviceInfo", "dynamicDeviceInfo", "LPn1;", "getPiiData", "()LPn1;", "piiData", "", "getRingerMode", "()I", "ringerMode", "", "getSystemBootTime", "()J", "systemBootTime", "getOrientation", C5126m4.i.f35979n, "getConnectionTypeStr", "connectionTypeStr", "getCurrentUiTheme", "currentUiTheme", "", "getLocaleList", "()Ljava/util/List;", "localeList", "getAppName", "appName", "getModel", C4933c7.f34604B, "getManufacturer", "manufacturer", "getOsVersion", "osVersion", "", "getHasInternet", "()Z", "hasInternet", "getBundleVersion", "bundleVersion", "getTotalDiskSpace", "totalDiskSpace", "getTotalRamMemory", "totalRamMemory", "getInstallSource", "installSource", "getLanguage", "language", "getNetworkOperator", "networkOperator", "", "getBatteryLevel", "()D", C5126m4.j.f36030Y, "getBatteryStatus", "batteryStatus", "LvY;", "getConnectionType", "()LvY;", "connectionType", "getVolume", "volume", "getMaxVolume", "maxVolume", "getScreenWidth", "screenWidth", "getScreenHeight", "screenHeight", "getLimitedTracking", "limitedTracking", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AndroidDeviceInfoRepository implements DeviceInfoRepository {
    private final W31 allowedPii;
    private final String analyticsUserId;
    private final DynamicDeviceInfoDataSource dynamicDeviceInfoDataSource;
    private final PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource;
    private final SessionRepository sessionRepository;
    private final StaticDeviceInfoDataSource staticDeviceInfoDataSource;
    private final InterfaceC13999y90 volumeSettingsChange;

    public AndroidDeviceInfoRepository(StaticDeviceInfoDataSource staticDeviceInfoDataSource, DynamicDeviceInfoDataSource dynamicDeviceInfoDataSource, PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource, SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(staticDeviceInfoDataSource, "staticDeviceInfoDataSource");
        AbstractC10379bz0.m10865q(dynamicDeviceInfoDataSource, "dynamicDeviceInfoDataSource");
        AbstractC10379bz0.m10865q(privacyDeviceInfoDataSource, "privacyDeviceInfoDataSource");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        this.staticDeviceInfoDataSource = staticDeviceInfoDataSource;
        this.dynamicDeviceInfoDataSource = dynamicDeviceInfoDataSource;
        this.privacyDeviceInfoDataSource = privacyDeviceInfoDataSource;
        this.sessionRepository = sessionRepository;
        this.allowedPii = AbstractC8978Ga2.m2690d(C0009A7.m94i());
        this.analyticsUserId = staticDeviceInfoDataSource.getAnalyticsUserId();
        this.volumeSettingsChange = dynamicDeviceInfoDataSource.getVolumeSettingsChange();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public A02 cachedStaticDeviceInfo() {
        return this.staticDeviceInfoDataSource.fetchCached();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public C0102BY dynamicDeviceInfoWithAccelerometer() {
        return this.dynamicDeviceInfoDataSource.fetch(true);
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public W31 getAllowedPii() {
        return this.allowedPii;
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getAnalyticsUserId() {
        return this.analyticsUserId;
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getAppName() {
        return this.staticDeviceInfoDataSource.getAppName();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAuidByteString(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository$getAuidByteString$1
            if (r0 == 0) goto L13
            r0 = r5
            com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository$getAuidByteString$1 r0 = (com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository$getAuidByteString$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository$getAuidByteString$1 r0 = new com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository$getAuidByteString$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L3b
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            r0.label = r3
            java.lang.Object r5 = r4.getAuidString(r0)
            if (r5 != r1) goto L3b
            return r1
        L3b:
            java.lang.String r5 = (java.lang.String) r5
            r0 = 0
            if (r5 != 0) goto L41
            return r0
        L41:
            java.util.UUID r5 = java.util.UUID.fromString(r5)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r1 = "fromString(...)"
            p000.AbstractC10379bz0.m10864p(r5, r1)     // Catch: java.lang.Throwable -> L4f
            us r5 = com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toByteString(r5)     // Catch: java.lang.Throwable -> L4f
            return r5
        L4f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository.getAuidByteString(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public Object getAuidString(InterfaceC8489yF interfaceC8489yF) {
        return this.staticDeviceInfoDataSource.getAuid(interfaceC8489yF);
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public double getBatteryLevel() {
        return this.dynamicDeviceInfoDataSource.getBatteryLevel();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public int getBatteryStatus() {
        return this.dynamicDeviceInfoDataSource.getBatteryStatus();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getBundleVersion() {
        return this.staticDeviceInfoDataSource.getBundleVersion();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public EnumC8309vY getConnectionType() {
        return this.dynamicDeviceInfoDataSource.getConnectionType();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getConnectionTypeStr() {
        return this.dynamicDeviceInfoDataSource.getConnectionTypeStr();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public int getCurrentUiTheme() {
        return this.dynamicDeviceInfoDataSource.getCurrentUiTheme();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public C0102BY getDynamicDeviceInfo() {
        return this.dynamicDeviceInfoDataSource.fetch(false);
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public boolean getHasInternet() {
        return this.dynamicDeviceInfoDataSource.hasInternet();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public Object getIdfi(InterfaceC8489yF interfaceC8489yF) {
        return this.staticDeviceInfoDataSource.getIdfi(interfaceC8489yF);
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getInstallSource() {
        return this.staticDeviceInfoDataSource.getInstallSource();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getLanguage() {
        return this.dynamicDeviceInfoDataSource.getLanguage();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public boolean getLimitedTracking() {
        return this.dynamicDeviceInfoDataSource.isLimitAdTrackingEnabled();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public List<String> getLocaleList() {
        return this.dynamicDeviceInfoDataSource.getLocaleList();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getManufacturer() {
        return this.staticDeviceInfoDataSource.getManufacturer();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public double getMaxVolume() {
        return this.dynamicDeviceInfoDataSource.getMaxVolume();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getModel() {
        return this.staticDeviceInfoDataSource.getModel();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getNetworkOperator() {
        return this.dynamicDeviceInfoDataSource.getNetworkOperator();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getOrientation() {
        return this.dynamicDeviceInfoDataSource.getOrientation();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public String getOsVersion() {
        return this.staticDeviceInfoDataSource.getOsVersion();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public C9491Pn1 getPiiData() {
        return this.privacyDeviceInfoDataSource.fetch((C0009A7) ((C11037g02) getAllowedPii()).getValue());
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public int getRingerMode() {
        return this.dynamicDeviceInfoDataSource.getRingerMode();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public int getScreenHeight() {
        return this.dynamicDeviceInfoDataSource.getScreenHeight();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public int getScreenWidth() {
        return this.dynamicDeviceInfoDataSource.getScreenWidth();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public long getSystemBootTime() {
        return this.staticDeviceInfoDataSource.getSystemBootTime();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public long getTotalDiskSpace() {
        return this.staticDeviceInfoDataSource.getTotalDiskSpace();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public long getTotalRamMemory() {
        return this.staticDeviceInfoDataSource.getTotalRamMemory();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public Object getUnityBuildGuid(InterfaceC8489yF interfaceC8489yF) {
        return this.staticDeviceInfoDataSource.getUnityBuildGuid(interfaceC8489yF);
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public double getVolume() {
        return this.dynamicDeviceInfoDataSource.getVolume();
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public InterfaceC13999y90 getVolumeSettingsChange() {
        return this.volumeSettingsChange;
    }

    @Override // com.unity3d.ads.core.data.repository.DeviceInfoRepository
    public Object staticDeviceInfo(InterfaceC8489yF interfaceC8489yF) {
        StaticDeviceInfoDataSource staticDeviceInfoDataSource = this.staticDeviceInfoDataSource;
        InterfaceC11844ky0 m29723p = this.sessionRepository.getNativeConfiguration().m29723p();
        AbstractC10379bz0.m10864p(m29723p, "getAdditionalStorePackagesList(...)");
        return staticDeviceInfoDataSource.fetch(m29723p, interfaceC8489yF);
    }
}
