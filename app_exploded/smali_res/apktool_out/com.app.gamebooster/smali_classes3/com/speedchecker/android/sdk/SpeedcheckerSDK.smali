.class public final Lcom/speedchecker/android/sdk/SpeedcheckerSDK;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/speedchecker/android/sdk/SpeedcheckerSDK$VoIPTest;,
        Lcom/speedchecker/android/sdk/SpeedcheckerSDK$WifiSpeedTest;,
        Lcom/speedchecker/android/sdk/SpeedcheckerSDK$SpeedTest;,
        Lcom/speedchecker/android/sdk/SpeedcheckerSDK$Probe;
    }
.end annotation


# static fields
.field private static final notSupportedInFreeVersionMessage:Ljava/lang/String; = "Not supported in free version. Use startTest(context) method or purchase license key"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Landroid/content/Context;Landroid/location/Location;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK;->lambda$init$0(Landroid/content/Context;Landroid/location/Location;)V

    return-void
.end method

.method public static askPermissions(Landroid/app/Activity;)V
    .locals 5

    if-nez p0, :cond_0

    goto :goto_1

    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    const/16 v2, 0x2694

    const-string v3, "android.permission.ACCESS_FINE_LOCATION"

    const-string v4, "android.permission.ACCESS_COARSE_LOCATION"

    if-lt v0, v1, :cond_3

    invoke-static {p0, v4}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_2

    invoke-static {p0, v3}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const-string v0, "android.permission.ACCESS_BACKGROUND_LOCATION"

    invoke-static {p0, v0}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_4

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0, v2}, LeM;->l0(Landroid/app/Activity;[Ljava/lang/String;I)V

    return-void

    :cond_2
    :goto_0
    filled-new-array {v4, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0, v2}, LeM;->l0(Landroid/app/Activity;[Ljava/lang/String;I)V

    return-void

    :cond_3
    invoke-static {p0, v4}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p0, v3}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    return-void

    :cond_5
    :goto_2
    filled-new-array {v4, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0, v2}, LeM;->l0(Landroid/app/Activity;[Ljava/lang/String;I)V

    return-void
.end method

.method private static executeCommand(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/Config/Command;)V
    .locals 4

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getConnectionType()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {p0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getConnectionType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "mobile"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getConnectionType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "wifi"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getCommand()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x7c

    if-eq v1, v2, :cond_2

    const-string v1, "|"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_2
    new-instance v1, Lvx2;

    invoke-direct {v1}, Lvx2;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "PROBE|id="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "|type=LaunchTest<CMD>"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Lvx2;->a:Ljava/lang/String;

    const-string p1, "logc"

    iput-object p1, v1, Lvx2;->b:Ljava/lang/String;

    const/4 p1, 0x0

    iput-boolean p1, v1, Lvx2;->c:Z

    const/4 p1, 0x0

    invoke-static {p0, v1, p1}, Lxy2;->b(Landroid/content/Context;Lvx2;LhL1;)Ljava/lang/String;

    return-void
.end method

.method public static final getCurrentNetwork(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/INetworkTypeCallback;)V
    .locals 4

    if-eqz p0, :cond_1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, LFw2;->a:Lk62;

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lp80;

    const/16 v2, 0x1a

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3, p1, v2}, Lp80;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_1
    :goto_0
    return-void
.end method

.method public static getCustomerID(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, LDz2;->w()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getCustomerTag(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, LDz2;->t()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final getMSISDN(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, LDz2;->u()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getUniqueId(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, LDz2;->y()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final getUserId(Landroid/content/Context;)V
    .locals 0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, LDz2;->v()Ljava/lang/String;

    return-void
.end method

.method public static hasRequiredPermissions(Landroid/content/Context;)Ljava/lang/Boolean;
    .locals 1

    const-string v0, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {p0, v0}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {p0, v0}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static final init(Landroid/content/Context;)V
    .locals 6

    if-nez p0, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    .line 7
    sget-object v0, LFw2;->a:Lk62;

    .line 8
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, LK82;

    const/16 v2, 0x8

    invoke-direct {v1, p0, v2}, LK82;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 10
    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->z()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 11
    invoke-static {p0}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v0

    invoke-virtual {v0}, LSx2;->b()Landroid/location/Location;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    .line 13
    iget-object v3, v1, LDz2;->b:Landroid/content/Context;

    invoke-static {v3}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    .line 14
    const-string v4, "key_launch_count"

    const/4 v5, 0x0

    invoke-interface {v3, v4, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    add-int/lit8 v3, v3, 0x1

    .line 15
    invoke-virtual {v1, v4, v3}, LDz2;->o(Ljava/lang/String;I)V

    .line 16
    new-instance v1, Ljava/lang/Thread;

    new-instance v3, LQI1;

    invoke-direct {v3, v2, p0, v0}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v1, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 17
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final init(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    .line 2
    iget-object v0, v0, LDz2;->b:Landroid/content/Context;

    .line 3
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 4
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "key_license_key"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 5
    invoke-static {p0}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK;->init(Landroid/content/Context;)V

    return-void
.end method

.method public static isBackgroundNetworkTesting(Landroid/content/Context;)Z
    .locals 0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, LDz2;->z()Z

    move-result p0

    return p0
.end method

.method public static final isGDPR(Landroid/content/Context;Z)V
    .locals 2

    sget-object v0, LSy2;->a:Ljava/lang/Boolean;

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "PREF:setGDPR: %b"

    invoke-static {v1, v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "SPROBE_IS_GDPR"

    invoke-virtual {p0, v0, p1}, LDz2;->r(Ljava/lang/String;Z)V

    return-void
.end method

.method public static isShareLocation(Landroid/content/Context;)Z
    .locals 2

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    iget-object p0, p0, LDz2;->b:Landroid/content/Context;

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "SPROBE_SETTINGS_SHARE_LOCATION_KEY"

    const/4 v1, 0x1

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "PREF:getSettingsUseLocation: %b"

    invoke-static {v1, v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    return p0
.end method

.method private static lambda$init$0(Landroid/content/Context;Landroid/location/Location;)V
    .locals 7

    invoke-static {p0, p1}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0, p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getLaunchJob(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-object v1, v0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->commands:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    iget-object v1, v0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->launchMode:Ljava/lang/String;

    iget-object v2, v0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->launchFrequency:Ljava/lang/Double;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    cmpg-double v3, v3, v5

    if-gez v3, :cond_0

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    div-double/2addr v5, v2

    double-to-int v2, v5

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    iget-object v3, v3, LDz2;->b:Landroid/content/Context;

    invoke-static {v3}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    const-string v4, "key_launch_count"

    const/4 v5, 0x0

    invoke-interface {v3, v4, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    rem-int/2addr v3, v2

    if-lez v3, :cond_0

    goto :goto_1

    :cond_0
    iget-object v2, v0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->countries:Ljava/util/List;

    if-eqz v2, :cond_2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-static {p0, p1}, LUr2;->f(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_4

    iget-object v2, v0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->countries:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v3, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    :cond_2
    if-eqz v1, :cond_3

    const-string p1, "all"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, v0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->commands:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/speedchecker/android/sdk/Models/Config/Command;

    invoke-static {p0, v0}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK;->executeCommand(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/Config/Command;)V

    goto :goto_0

    :cond_3
    iget-object p1, v0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->commands:Ljava/util/List;

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    iget-object v0, v0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->commands:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/speedchecker/android/sdk/Models/Config/Command;

    invoke-static {p0, p1}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK;->executeCommand(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/Config/Command;)V

    :cond_4
    :goto_1
    return-void
.end method

.method public static reportConnectionIssue(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;)V
    .locals 10

    .line 1
    sget-object v0, LFw2;->a:Lk62;

    .line 2
    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v0

    sget-object v1, LLz2;->c:LLz2;

    const/4 v2, 0x0

    .line 3
    invoke-virtual {v0, p0, v1, v2}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    .line 4
    new-instance v4, LDz2;

    const/4 v0, 0x4

    invoke-direct {v4, p0, v0}, LDz2;-><init>(Landroid/content/Context;I)V

    .line 5
    new-instance p0, Ljava/lang/Thread;

    new-instance v3, LIz2;

    const/4 v7, 0x0

    move v6, p1

    move-object v8, p2

    move-object v9, p3

    move-object v5, p4

    invoke-direct/range {v3 .. v9}, LIz2;-><init>(LDz2;Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;ILjava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 6
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static reportConnectionIssue(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;",
            ")V"
        }
    .end annotation

    .line 7
    sget-object v0, LFw2;->a:Lk62;

    .line 8
    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v0

    sget-object v1, LLz2;->c:LLz2;

    const/4 v2, 0x0

    .line 9
    invoke-virtual {v0, p0, v1, v2}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    .line 10
    new-instance v4, LDz2;

    const/4 v0, 0x4

    invoke-direct {v4, p0, v0}, LDz2;-><init>(Landroid/content/Context;I)V

    .line 11
    new-instance p0, Ljava/lang/Thread;

    new-instance v3, LIz2;

    move v6, p1

    move-object v8, p2

    move-object v9, p3

    move-object v7, p4

    move-object v5, p5

    invoke-direct/range {v3 .. v9}, LIz2;-><init>(LDz2;Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;ILjava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 12
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static setAuthToken(Landroid/content/Context;Ljava/lang/String;)V
    .locals 5

    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    iget-object p0, p0, LDz2;->b:Landroid/content/Context;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    const-string v2, "key_auth_token"

    if-ge v1, v0, :cond_1

    invoke-virtual {p1, v1}, Ljava/lang/String;->codePointAt(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Character;->isWhitespace(I)Z

    move-result v4

    if-nez v4, :cond_0

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "Bearer "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, v2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void

    :cond_0
    invoke-static {v3}, Ljava/lang/Character;->charCount(I)I

    move-result v2

    add-int/2addr v1, v2

    goto :goto_0

    :cond_1
    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, v2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    :cond_2
    return-void
.end method

.method public static setBackgroundNetworkTesting(Landroid/content/Context;Z)V
    .locals 2

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "PREF:setSettingsBackgroundNetworkTesting: %b"

    invoke-static {v1, v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    if-nez p1, :cond_1

    const-string p0, "SPEEDCHECKER_SDK_LOG"

    const-string p1, "Unavailable for free user"

    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    const-string v0, "SPROBE_BACKGROUND_NETWORK_TESTS_KEY"

    invoke-virtual {p0, v0, p1}, LDz2;->r(Ljava/lang/String;Z)V

    return-void
.end method

.method public static setClientName(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    const-string v0, "key_client_name"

    invoke-virtual {p0, v0, p1}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static setCustomerID(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "PREF:setCustomerID: %s"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "SPROBE_CUSTOMER_ID_KEY"

    invoke-virtual {p0, v0, p1}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static setCustomerTag(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "PREF:setCustomerTag: %s"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "SPROBE_CUSTOMER_TAG_KEY"

    invoke-virtual {p0, v0, p1}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static setLicenseKey(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    iget-object v0, v0, LDz2;->b:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "key_license_key"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "android.speedchecker."

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LSw2;->F(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_0

    const-string p0, "Speedchecker"

    const-string p1, "Invalid license key"

    invoke-static {p0, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    return-void
.end method

.method public static final setMSISDN(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "PREF:setMSISDN: %s"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "SPROBE_MSISDN_KEY"

    invoke-virtual {p0, v0, p1}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static setPassiveMeasurementsEnabled(Landroid/content/Context;Z)V
    .locals 1

    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    const-string v0, "key_disable_passive_measurements"

    invoke-virtual {p0, v0, p1}, LDz2;->r(Ljava/lang/String;Z)V

    :cond_0
    return-void
.end method

.method public static setSendResultsToServerEnabled(Landroid/content/Context;Z)V
    .locals 1

    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    const-string v0, "key_disable_send_results"

    invoke-virtual {p0, v0, p1}, LDz2;->r(Ljava/lang/String;Z)V

    :cond_0
    return-void
.end method

.method public static setSendResultsURL(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    invoke-static {}, Ldr2;->b()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    iget-object p0, p0, LDz2;->b:Landroid/content/Context;

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "key_send_results_url"

    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    :cond_0
    return-void
.end method

.method public static setShareLocation(Landroid/content/Context;Z)V
    .locals 2

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "PREF:setSettingsShareLocation: %b"

    invoke-static {v1, v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "SPROBE_SETTINGS_SHARE_LOCATION_KEY"

    invoke-virtual {p0, v0, p1}, LDz2;->r(Ljava/lang/String;Z)V

    return-void
.end method

.method public static final setUserId(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "PREF:setUserId: %s"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "SPROBE_USERID_STRING_KEY"

    invoke-virtual {p0, v0, p1}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static startYoutubeTest(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/YouTubeTestListener;)V
    .locals 4

    sget-object v0, LFw2;->a:Lk62;

    const-string v0, "BaseProbe:startYoutubeTest()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-nez p0, :cond_0

    const-string p0, "Context is null."

    invoke-interface {p1, p0}, Lcom/speedchecker/android/sdk/Public/YouTubeTestListener;->onError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-boolean v0, v0, Lxw2;->e:Z

    if-nez v0, :cond_1

    const-string p0, "StartYoutubeTest - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string p0, "SPEEDCHECKER_SDK_LOG"

    const-string p1, "08 - permission denied!"

    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    if-nez p1, :cond_2

    return-void

    :cond_2
    sget-object v0, LFw2;->c:Ljava/lang/Thread;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v1, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v0, v1, :cond_3

    goto :goto_0

    :cond_3
    const-string p0, "The previous task is not completed. Closing... Please, wait and start the new test later."

    invoke-interface {p1, p0}, Lcom/speedchecker/android/sdk/Public/YouTubeTestListener;->onError(Ljava/lang/String;)V

    return-void

    :cond_4
    :goto_0
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lp80;

    const/16 v2, 0x19

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3, p1, v2}, Lp80;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    sput-object v0, LFw2;->c:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method
