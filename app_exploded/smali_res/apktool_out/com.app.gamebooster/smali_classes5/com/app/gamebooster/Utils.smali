.class public final Lcom/app/gamebooster/Utils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0019\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008)\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u0016\n\u0002\u0008\t\u0008\u00c7\u0002\u0018\u00002\u00020\u0001JR\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008\r\u0010\u000eJR\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008\u0010\u0010\u000eJJ\u0010\u0012\u001a\u00020\u000c2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008\u0012\u0010\u0013JJ\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008\u0015\u0010\u0013Jb\u0010\u0018\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008\u0018\u0010\u0019Jb\u0010\u001a\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008 \u0010\u001eJ\u0018\u0010!\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008\"\u0010\u001eJ\u0018\u0010$\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008$\u0010%J\u0010\u0010\'\u001a\u00020&H\u0087 \u00a2\u0006\u0004\u0008\'\u0010(J\u0010\u0010)\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008)\u0010*J\u0018\u0010,\u001a\u00020\u000c2\u0006\u0010+\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008,\u0010\u001cJ\u0018\u0010.\u001a\u00020\u000c2\u0006\u0010-\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008.\u0010\u001cJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008/\u0010\u001eJ\u0012\u00100\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u00080\u0010\u001eJ\u0012\u00101\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u00081\u0010\u001eJ\u0012\u00102\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u00082\u0010\u001eJ\"\u00106\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u0001042\u0006\u00103\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u00086\u00107J\u001a\u00108\u001a\u0004\u0018\u00010\u00022\u0006\u00103\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u00088\u00109J\u0010\u0010:\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008:\u0010*J\u0010\u0010;\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008;\u0010*J\u0010\u0010<\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008<\u0010*J\u0010\u0010=\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008=\u0010*J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008>\u0010\u001eJ\u0010\u0010?\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008?\u0010*J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008@\u0010\u001eJ\u0010\u0010A\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008A\u0010*J\u0012\u0010B\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008B\u0010\u001eJ\u0012\u0010C\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008C\u0010\u001eJ\u0010\u0010D\u001a\u00020&H\u0087 \u00a2\u0006\u0004\u0008D\u0010(J\u0012\u0010E\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008E\u0010\u001eJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008F\u0010\u001eJ\u0012\u0010G\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008G\u0010\u001eJ\u0018\u0010I\u001a\u00020&2\u0006\u0010H\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008I\u0010JJ\u0010\u0010K\u001a\u00020&H\u0087 \u00a2\u0006\u0004\u0008K\u0010(J\u0018\u0010M\u001a\u00020&2\u0006\u0010L\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008M\u0010JJ\u0018\u0010O\u001a\u00020&2\u0006\u0010N\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008O\u0010JJ\u0018\u0010Q\u001a\u00020&2\u0006\u0010P\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008Q\u0010JJ\u0018\u0010S\u001a\u00020&2\u0006\u0010R\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008S\u0010TJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008U\u0010\u001eJ\u0018\u0010W\u001a\u00020&2\u0006\u0010V\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008W\u0010XJ\u0010\u0010Y\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008Y\u0010*J\u0018\u0010[\u001a\u00020&2\u0006\u0010Z\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008[\u0010JJ\u0010\u0010\\\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008\\\u0010]J\u001a\u0010`\u001a\u0004\u0018\u00010_2\u0006\u0010^\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008`\u0010aJ\u001a\u0010d\u001a\u0004\u0018\u00010c2\u0006\u0010b\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008d\u0010eJ\u0012\u0010g\u001a\u0004\u0018\u00010fH\u0087 \u00a2\u0006\u0004\u0008g\u0010hJ\u0010\u0010i\u001a\u00020&H\u0087 \u00a2\u0006\u0004\u0008i\u0010(J\u0012\u0010j\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008j\u0010\u001eJ\u0012\u0010k\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008k\u0010\u001eJ\u0012\u0010l\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008l\u0010\u001eJ\u0018\u0010m\u001a\u00020&2\u0006\u0010R\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008m\u0010TJ\u0018\u0010n\u001a\u00020&2\u0006\u0010R\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008n\u0010TJ\u0018\u0010p\u001a\u00020\n2\u0006\u0010o\u001a\u00020\u000cH\u0087 \u00a2\u0006\u0004\u0008p\u0010qJ\u0018\u0010r\u001a\u00020&2\u0006\u0010R\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008r\u0010TJ\u0012\u0010s\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008s\u0010\u001eJ\u001a\u0010t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\u0008t\u0010uJ\u0012\u0010v\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008v\u0010\u001eJ\u0012\u0010w\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a2\u0006\u0004\u0008w\u0010\u001eJ\u0018\u0010z\u001a\u00020\u000c2\u0006\u0010y\u001a\u00020xH\u0087 \u00a2\u0006\u0004\u0008z\u0010{J*\u0010~\u001a\u0004\u0018\u00010\u00022\u0006\u0010y\u001a\u00020x2\u0006\u0010|\u001a\u00020\u00022\u0006\u0010}\u001a\u00020\u0002H\u0087 \u00a2\u0006\u0004\u0008~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\u0002H\u0007\u00a2\u0006\u0005\u0008\u0080\u0001\u0010\u001e\u00a8\u0006\u0081\u0001"
    }
    d2 = {
        "Lcom/app/gamebooster/Utils;",
        "",
        "",
        "email",
        "password",
        "hardwareid",
        "cpuid",
        "language",
        "clientVersion",
        "osVersion",
        "",
        "isMobileISP",
        "",
        "appLogin",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I",
        "encryptedPassword",
        "appLoginEncrptedPassword",
        "credential",
        "appLoginWhmcsJwt",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I",
        "credentials",
        "appLoginGoogleAuth",
        "firstName",
        "lastName",
        "appLoginDiscordAuth",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I",
        "appLoginAppleAuth",
        "linkGoogleAccount",
        "(Ljava/lang/String;)I",
        "getLinkGoogleAccountStatus",
        "()Ljava/lang/String;",
        "linkDiscordAccount",
        "getLinkDiscordAccountStatus",
        "linkAppleAccount",
        "getLinkAppleAccountStatus",
        "per_endpoint_timeout_secs",
        "appLoad",
        "(I)I",
        "LTi2;",
        "appCancelLoad",
        "()V",
        "getLoadProgress",
        "()I",
        "app",
        "isApplicationSupported",
        "pkg",
        "isPackageSupported",
        "getApplicationList",
        "getConnectionsCount",
        "getAllConnections",
        "getSimpleStatistics",
        "appId",
        "",
        "Lcom/app/gamebooster/FinalServerData;",
        "getFinalServersList",
        "(I)[Lcom/app/gamebooster/FinalServerData;",
        "getRegions",
        "(I)Ljava/lang/String;",
        "automaticFS",
        "getSocialAuthResultType",
        "getSubscriptionDaysLeft",
        "getCbtStatus",
        "getLogFilePath",
        "getLoginStatus",
        "getLoginHttpResponseBodyMessage",
        "getWhmcsHttpResponseStatusCode",
        "getWhmcsHttpResponseBodyErrorCode",
        "getWhmcsHttpResponseBodyErrorMessage",
        "freeFinalServersList",
        "getWhmcsAuthToken",
        "getBase64EncodedEncryptedPassword",
        "getSubscriptionInfo",
        "ip",
        "addIpToProxifyExcludeList",
        "(Ljava/lang/String;)V",
        "appPingRoutes",
        "gateway",
        "onGatewayDetected",
        "msg",
        "syslogX",
        "endpoint",
        "setRttStatEndpoint",
        "enabled",
        "setRttStatEnabled",
        "(Z)V",
        "getLastRttStat",
        "interval",
        "setRttStatInterval",
        "(I)V",
        "getCurrentRouteCheckMethod",
        "endpoints",
        "setWSEndpoints",
        "isNetworkMapTaskInProgress",
        "()Z",
        "version",
        "Lcom/app/gamebooster/UpdaterData;",
        "checkUpdates",
        "(Ljava/lang/String;)Lcom/app/gamebooster/UpdaterData;",
        "data",
        "Lcom/app/gamebooster/PackageData;",
        "getPackage",
        "(Ljava/lang/String;)Lcom/app/gamebooster/PackageData;",
        "Lcom/app/gamebooster/SessionStatisticsData;",
        "getSessionStatistics",
        "()Lcom/app/gamebooster/SessionStatisticsData;",
        "clearSessionStatistics",
        "getWhmcsAuthSessionId",
        "getWhmcsHttpResponseBody",
        "getUserInfo",
        "setIPv4Enabled",
        "setIPv6Enabled",
        "fs_id",
        "hasIPv6Route",
        "(I)Z",
        "setLauncherRulesEnabled",
        "getInitialPingRule",
        "getPingRule",
        "(Z)Ljava/lang/String;",
        "getPingProgress",
        "getRateLimitResult",
        "",
        "binds",
        "setMultiInternetInterfaces",
        "([J)I",
        "target",
        "dnsServers",
        "probeInternetInterfaces",
        "([JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
        "getClientVersion",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "app"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    return-void
.end method

.method public static final native addIpToProxifyExcludeList(Ljava/lang/String;)V
.end method

.method public static final native automaticFS()I
.end method

.method public static final native checkUpdates(Ljava/lang/String;)Lcom/app/gamebooster/UpdaterData;
.end method

.method public static final native clearSessionStatistics()V
.end method

.method public static final native appCancelLoad()V
.end method

.method public static final native appLoad(I)I
.end method

.method public static final native appLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I
.end method

.method public static final native appLoginAppleAuth(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I
.end method

.method public static final native appLoginDiscordAuth(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I
.end method

.method public static final native appLoginEncrptedPassword(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I
.end method

.method public static final native appLoginGoogleAuth(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I
.end method

.method public static final native appLoginWhmcsJwt(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I
.end method

.method public static final native appPingRoutes()V
.end method

.method public static final native freeFinalServersList()V
.end method

.method public static final native getAllConnections()Ljava/lang/String;
.end method

.method public static final native getApplicationList()Ljava/lang/String;
.end method

.method public static final native getBase64EncodedEncryptedPassword()Ljava/lang/String;
.end method

.method public static final native getCbtStatus()I
.end method

.method public static final getClientVersion()Ljava/lang/String;
    .locals 1

    const-string v0, "4.0.6"

    return-object v0
.end method

.method public static final native getConnectionsCount()Ljava/lang/String;
.end method

.method public static final native getCurrentRouteCheckMethod()I
    .annotation runtime LlR;
    .end annotation
.end method

.method public static final native getFinalServersList(I)[Lcom/app/gamebooster/FinalServerData;
.end method

.method public static final native getInitialPingRule()Ljava/lang/String;
.end method

.method public static final native getLastRttStat()Ljava/lang/String;
.end method

.method public static final native getLinkAppleAccountStatus()Ljava/lang/String;
    .annotation runtime LlR;
    .end annotation
.end method

.method public static final native getLinkDiscordAccountStatus()Ljava/lang/String;
    .annotation runtime LlR;
    .end annotation
.end method

.method public static final native getLinkGoogleAccountStatus()Ljava/lang/String;
.end method

.method public static final native getLoadProgress()I
.end method

.method public static final native getLogFilePath()Ljava/lang/String;
.end method

.method public static final native getLoginHttpResponseBodyMessage()Ljava/lang/String;
.end method

.method public static final native getLoginStatus()I
.end method

.method public static final native getPackage(Ljava/lang/String;)Lcom/app/gamebooster/PackageData;
.end method

.method public static final native getPingProgress()Ljava/lang/String;
.end method

.method public static final native getPingRule(Z)Ljava/lang/String;
.end method

.method public static final native getRateLimitResult()Ljava/lang/String;
.end method

.method public static final native getRegions(I)Ljava/lang/String;
.end method

.method public static final native getSessionStatistics()Lcom/app/gamebooster/SessionStatisticsData;
.end method

.method public static final native getSimpleStatistics()Ljava/lang/String;
.end method

.method public static final native getSocialAuthResultType()I
.end method

.method public static final native getSubscriptionDaysLeft()I
.end method

.method public static final native getSubscriptionInfo()Ljava/lang/String;
    .annotation runtime LlR;
    .end annotation
.end method

.method public static final native getUserInfo()Ljava/lang/String;
.end method

.method public static final native getWhmcsAuthSessionId()Ljava/lang/String;
.end method

.method public static final native getWhmcsAuthToken()Ljava/lang/String;
.end method

.method public static final native getWhmcsHttpResponseBody()Ljava/lang/String;
.end method

.method public static final native getWhmcsHttpResponseBodyErrorCode()Ljava/lang/String;
.end method

.method public static final native getWhmcsHttpResponseBodyErrorMessage()Ljava/lang/String;
.end method

.method public static final native getWhmcsHttpResponseStatusCode()I
.end method

.method public static final native hasIPv6Route(I)Z
.end method

.method public static final native isApplicationSupported(Ljava/lang/String;)I
.end method

.method public static final native isNetworkMapTaskInProgress()Z
    .annotation runtime LlR;
    .end annotation
.end method

.method public static final native isPackageSupported(Ljava/lang/String;)I
.end method

.method public static final native linkAppleAccount(Ljava/lang/String;)I
.end method

.method public static final native linkDiscordAccount(Ljava/lang/String;)I
.end method

.method public static final native linkGoogleAccount(Ljava/lang/String;)I
.end method

.method public static final native onGatewayDetected(Ljava/lang/String;)V
.end method

.method public static final native probeInternetInterfaces([JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;
.end method

.method public static final native setIPv4Enabled(Z)V
.end method

.method public static final native setIPv6Enabled(Z)V
.end method

.method public static final native setLauncherRulesEnabled(Z)V
.end method

.method public static final native setMultiInternetInterfaces([J)I
.end method

.method public static final native setRttStatEnabled(Z)V
.end method

.method public static final native setRttStatEndpoint(Ljava/lang/String;)V
.end method

.method public static final native setRttStatInterval(I)V
.end method

.method public static final native setWSEndpoints(Ljava/lang/String;)V
.end method

.method public static final native syslogX(Ljava/lang/String;)V
.end method
