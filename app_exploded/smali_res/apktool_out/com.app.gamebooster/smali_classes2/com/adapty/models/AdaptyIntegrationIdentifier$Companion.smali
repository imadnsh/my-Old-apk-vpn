.class public final Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/models/AdaptyIntegrationIdentifier;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0010\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;",
        "",
        "()V",
        "adjustDeviceId",
        "Lcom/adapty/models/AdaptyIntegrationIdentifier;",
        "value",
        "",
        "airbridgeDeviceId",
        "amplitudeDeviceId",
        "amplitudeUserId",
        "appmetricaDeviceId",
        "appmetricaProfileId",
        "appsflyerId",
        "branchId",
        "facebookAnonymousId",
        "firebaseAppInstanceId",
        "mixpanelUserId",
        "oneSignalPlayerId",
        "oneSignalSubscriptionId",
        "posthogDistinctUserId",
        "pushwooshHWID",
        "tenjinAnalyticsInstallationId",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final adjustDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->ADJUST_DEVICE_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final airbridgeDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->AIRBRIDGE_DEVICE_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final amplitudeDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->AMPLITUDE_DEVICE_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final amplitudeUserId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->AMPLITUDE_USER_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final appmetricaDeviceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->APPMETRICA_DEVICE_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final appmetricaProfileId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->APPMETRICA_PROFILE_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final appsflyerId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->APPSFLYER_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final branchId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->BRANCH_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final facebookAnonymousId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->FACEBOOK_ANONYMOUS_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final firebaseAppInstanceId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->FIREBASE_APP_INSTANCE_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final mixpanelUserId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->MIXPANEL_USER_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final oneSignalPlayerId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->ONE_SIGNAL_PLAYER_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final oneSignalSubscriptionId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->ONE_SIGNAL_SUBSCRIPTION_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final posthogDistinctUserId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->POSTHOG_DISTINCT_USER_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final pushwooshHWID(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->PUSHWOOSH_HWID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method

.method public final tenjinAnalyticsInstallationId(Ljava/lang/String;)Lcom/adapty/models/AdaptyIntegrationIdentifier;
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    sget-object v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;->TENJIN_ANALYTICS_INSTALLATION_ID:Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    return-object v0
.end method
