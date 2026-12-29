package com.app.gamebooster;

import com.google.android.gms.common.Scopes;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C3597R5;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.InterfaceC7607lR;

@Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0016\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001JR\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\r\u0010\u000eJR\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\u0010\u0010\u000eJJ\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\u0015\u0010\u0013Jb\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\u0018\u0010\u0019Jb\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\u001a\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b \u0010\u001eJ\u0018\u0010!\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b\"\u0010\u001eJ\u0018\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0087 ¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&H\u0087 ¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\fH\u0087 ¢\u0006\u0004\b)\u0010*J\u0018\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b,\u0010\u001cJ\u0018\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b.\u0010\u001cJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b/\u0010\u001eJ\u0012\u00100\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b0\u0010\u001eJ\u0012\u00101\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b1\u0010\u001eJ\u0012\u00102\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b2\u0010\u001eJ\"\u00106\u001a\f\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u0001042\u0006\u00103\u001a\u00020\fH\u0087 ¢\u0006\u0004\b6\u00107J\u001a\u00108\u001a\u0004\u0018\u00010\u00022\u0006\u00103\u001a\u00020\fH\u0087 ¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\fH\u0087 ¢\u0006\u0004\b:\u0010*J\u0010\u0010;\u001a\u00020\fH\u0087 ¢\u0006\u0004\b;\u0010*J\u0010\u0010<\u001a\u00020\fH\u0087 ¢\u0006\u0004\b<\u0010*J\u0010\u0010=\u001a\u00020\fH\u0087 ¢\u0006\u0004\b=\u0010*J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b>\u0010\u001eJ\u0010\u0010?\u001a\u00020\fH\u0087 ¢\u0006\u0004\b?\u0010*J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b@\u0010\u001eJ\u0010\u0010A\u001a\u00020\fH\u0087 ¢\u0006\u0004\bA\u0010*J\u0012\u0010B\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bB\u0010\u001eJ\u0012\u0010C\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bC\u0010\u001eJ\u0010\u0010D\u001a\u00020&H\u0087 ¢\u0006\u0004\bD\u0010(J\u0012\u0010E\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bE\u0010\u001eJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bF\u0010\u001eJ\u0012\u0010G\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bG\u0010\u001eJ\u0018\u0010I\u001a\u00020&2\u0006\u0010H\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bI\u0010JJ\u0010\u0010K\u001a\u00020&H\u0087 ¢\u0006\u0004\bK\u0010(J\u0018\u0010M\u001a\u00020&2\u0006\u0010L\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bM\u0010JJ\u0018\u0010O\u001a\u00020&2\u0006\u0010N\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bO\u0010JJ\u0018\u0010Q\u001a\u00020&2\u0006\u0010P\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bQ\u0010JJ\u0018\u0010S\u001a\u00020&2\u0006\u0010R\u001a\u00020\nH\u0087 ¢\u0006\u0004\bS\u0010TJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bU\u0010\u001eJ\u0018\u0010W\u001a\u00020&2\u0006\u0010V\u001a\u00020\fH\u0087 ¢\u0006\u0004\bW\u0010XJ\u0010\u0010Y\u001a\u00020\fH\u0087 ¢\u0006\u0004\bY\u0010*J\u0018\u0010[\u001a\u00020&2\u0006\u0010Z\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b[\u0010JJ\u0010\u0010\\\u001a\u00020\nH\u0087 ¢\u0006\u0004\b\\\u0010]J\u001a\u0010`\u001a\u0004\u0018\u00010_2\u0006\u0010^\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b`\u0010aJ\u001a\u0010d\u001a\u0004\u0018\u00010c2\u0006\u0010b\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bd\u0010eJ\u0012\u0010g\u001a\u0004\u0018\u00010fH\u0087 ¢\u0006\u0004\bg\u0010hJ\u0010\u0010i\u001a\u00020&H\u0087 ¢\u0006\u0004\bi\u0010(J\u0012\u0010j\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bj\u0010\u001eJ\u0012\u0010k\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bk\u0010\u001eJ\u0012\u0010l\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bl\u0010\u001eJ\u0018\u0010m\u001a\u00020&2\u0006\u0010R\u001a\u00020\nH\u0087 ¢\u0006\u0004\bm\u0010TJ\u0018\u0010n\u001a\u00020&2\u0006\u0010R\u001a\u00020\nH\u0087 ¢\u0006\u0004\bn\u0010TJ\u0018\u0010p\u001a\u00020\n2\u0006\u0010o\u001a\u00020\fH\u0087 ¢\u0006\u0004\bp\u0010qJ\u0018\u0010r\u001a\u00020&2\u0006\u0010R\u001a\u00020\nH\u0087 ¢\u0006\u0004\br\u0010TJ\u0012\u0010s\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bs\u0010\u001eJ\u001a\u0010t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 ¢\u0006\u0004\bt\u0010uJ\u0012\u0010v\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bv\u0010\u001eJ\u0012\u0010w\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\bw\u0010\u001eJ\u0018\u0010z\u001a\u00020\f2\u0006\u0010y\u001a\u00020xH\u0087 ¢\u0006\u0004\bz\u0010{J*\u0010~\u001a\u0004\u0018\u00010\u00022\u0006\u0010y\u001a\u00020x2\u0006\u0010|\u001a\u00020\u00022\u0006\u0010}\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\u0002H\u0007¢\u0006\u0005\b\u0080\u0001\u0010\u001e¨\u0006\u0081\u0001"}, m32050d2 = {"Lcom/app/gamebooster/Utils;", "", "", Scopes.EMAIL, "password", "hardwareid", "cpuid", "language", "clientVersion", "osVersion", "", "isMobileISP", "", "appLogin", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I", "encryptedPassword", "appLoginEncrptedPassword", "credential", "appLoginWhmcsJwt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I", "credentials", "appLoginGoogleAuth", "firstName", "lastName", "appLoginDiscordAuth", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I", "appLoginAppleAuth", "linkGoogleAccount", "(Ljava/lang/String;)I", "getLinkGoogleAccountStatus", "()Ljava/lang/String;", "linkDiscordAccount", "getLinkDiscordAccountStatus", "linkAppleAccount", "getLinkAppleAccountStatus", "per_endpoint_timeout_secs", "appLoad", "(I)I", "LTi2;", "appCancelLoad", "()V", "getLoadProgress", "()I", PangleCreativeInfo.f40277a, "isApplicationSupported", "pkg", "isPackageSupported", "getApplicationList", "getConnectionsCount", "getAllConnections", "getSimpleStatistics", RemoteConfigConstants.RequestFieldKey.APP_ID, "", "Lcom/app/gamebooster/FinalServerData;", "getFinalServersList", "(I)[Lcom/app/gamebooster/FinalServerData;", "getRegions", "(I)Ljava/lang/String;", "automaticFS", "getSocialAuthResultType", "getSubscriptionDaysLeft", "getCbtStatus", "getLogFilePath", "getLoginStatus", "getLoginHttpResponseBodyMessage", "getWhmcsHttpResponseStatusCode", "getWhmcsHttpResponseBodyErrorCode", "getWhmcsHttpResponseBodyErrorMessage", "freeFinalServersList", "getWhmcsAuthToken", "getBase64EncodedEncryptedPassword", "getSubscriptionInfo", "ip", "addIpToProxifyExcludeList", "(Ljava/lang/String;)V", "appPingRoutes", "gateway", "onGatewayDetected", "msg", "syslogX", C3597R5.f29696r, "setRttStatEndpoint", "enabled", "setRttStatEnabled", "(Z)V", "getLastRttStat", "interval", "setRttStatInterval", "(I)V", "getCurrentRouteCheckMethod", "endpoints", "setWSEndpoints", "isNetworkMapTaskInProgress", "()Z", "version", "Lcom/app/gamebooster/UpdaterData;", "checkUpdates", "(Ljava/lang/String;)Lcom/app/gamebooster/UpdaterData;", "data", "Lcom/app/gamebooster/PackageData;", "getPackage", "(Ljava/lang/String;)Lcom/app/gamebooster/PackageData;", "Lcom/app/gamebooster/SessionStatisticsData;", "getSessionStatistics", "()Lcom/app/gamebooster/SessionStatisticsData;", "clearSessionStatistics", "getWhmcsAuthSessionId", "getWhmcsHttpResponseBody", "getUserInfo", "setIPv4Enabled", "setIPv6Enabled", "fs_id", "hasIPv6Route", "(I)Z", "setLauncherRulesEnabled", "getInitialPingRule", "getPingRule", "(Z)Ljava/lang/String;", "getPingProgress", "getRateLimitResult", "", "binds", "setMultiInternetInterfaces", "([J)I", "target", "dnsServers", "probeInternetInterfaces", "([JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getClientVersion", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Utils {
    static {
        System.loadLibrary("app");
    }

    public static final native void addIpToProxifyExcludeList(String ip);

    public static final native int automaticFS();

    public static final native UpdaterData checkUpdates(String version);

    public static final native void clearSessionStatistics();

    public static final native void appCancelLoad();

    public static final native int appLoad(int per_endpoint_timeout_secs);

    public static final native int appLogin(String email, String password, String hardwareid, String cpuid, String language, String clientVersion, String osVersion, boolean isMobileISP);

    public static final native int appLoginAppleAuth(String credentials, String firstName, String lastName, String email, String hardwareid, String cpuid, String language, String clientVersion, String osVersion, boolean isMobileISP);

    public static final native int appLoginDiscordAuth(String credentials, String firstName, String lastName, String email, String hardwareid, String cpuid, String language, String clientVersion, String osVersion, boolean isMobileISP);

    public static final native int appLoginEncrptedPassword(String email, String encryptedPassword, String hardwareid, String cpuid, String language, String clientVersion, String osVersion, boolean isMobileISP);

    public static final native int appLoginGoogleAuth(String credentials, String hardwareid, String cpuid, String language, String clientVersion, String osVersion, boolean isMobileISP);

    public static final native int appLoginWhmcsJwt(String credential, String hardwareid, String cpuid, String language, String clientVersion, String osVersion, boolean isMobileISP);

    public static final native void appPingRoutes();

    public static final native void freeFinalServersList();

    public static final native String getAllConnections();

    public static final native String getApplicationList();

    public static final native String getBase64EncodedEncryptedPassword();

    public static final native int getCbtStatus();

    public static final String getClientVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static final native String getConnectionsCount();

    @InterfaceC7607lR
    public static final native int getCurrentRouteCheckMethod();

    public static final native FinalServerData[] getFinalServersList(int appId);

    public static final native String getInitialPingRule();

    public static final native String getLastRttStat();

    @InterfaceC7607lR
    public static final native String getLinkAppleAccountStatus();

    @InterfaceC7607lR
    public static final native String getLinkDiscordAccountStatus();

    public static final native String getLinkGoogleAccountStatus();

    public static final native int getLoadProgress();

    public static final native String getLogFilePath();

    public static final native String getLoginHttpResponseBodyMessage();

    public static final native int getLoginStatus();

    public static final native PackageData getPackage(String data);

    public static final native String getPingProgress();

    public static final native String getPingRule(boolean isMobileISP);

    public static final native String getRateLimitResult();

    public static final native String getRegions(int appId);

    public static final native SessionStatisticsData getSessionStatistics();

    public static final native String getSimpleStatistics();

    public static final native int getSocialAuthResultType();

    public static final native int getSubscriptionDaysLeft();

    @InterfaceC7607lR
    public static final native String getSubscriptionInfo();

    public static final native String getUserInfo();

    public static final native String getWhmcsAuthSessionId();

    public static final native String getWhmcsAuthToken();

    public static final native String getWhmcsHttpResponseBody();

    public static final native String getWhmcsHttpResponseBodyErrorCode();

    public static final native String getWhmcsHttpResponseBodyErrorMessage();

    public static final native int getWhmcsHttpResponseStatusCode();

    public static final native boolean hasIPv6Route(int fs_id);

    public static final native int isApplicationSupported(String app);

    @InterfaceC7607lR
    public static final native boolean isNetworkMapTaskInProgress();

    public static final native int isPackageSupported(String pkg);

    public static final native int linkAppleAccount(String credentials);

    public static final native int linkDiscordAccount(String credentials);

    public static final native int linkGoogleAccount(String credentials);

    public static final native void onGatewayDetected(String gateway);

    public static final native String probeInternetInterfaces(long[] binds, String target, String dnsServers);

    public static final native void setIPv4Enabled(boolean enabled);

    public static final native void setIPv6Enabled(boolean enabled);

    public static final native void setLauncherRulesEnabled(boolean enabled);

    public static final native int setMultiInternetInterfaces(long[] binds);

    public static final native void setRttStatEnabled(boolean enabled);

    public static final native void setRttStatEndpoint(String endpoint);

    public static final native void setRttStatInterval(int interval);

    public static final native void setWSEndpoints(String endpoints);

    public static final native void syslogX(String msg);
}
