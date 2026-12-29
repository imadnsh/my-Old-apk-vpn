.class public final LoD;
.super LQ01;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, LQ01;-><init>(LQ01;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method


# virtual methods
.method public final L(Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x0

    const/16 v1, 0xc

    const-string v2, "pushSubscriptionId"

    invoke-static {p0, v2, p1, v0, v1}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public final a(Ljava/lang/String;Lorg/json/JSONArray;)Ljava/util/List;
    .locals 4

    const-string v0, "jsonArray"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkRemoteFeatureFlags"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-static {}, LUv2;->x()LXO0;

    move-result-object p1

    invoke-virtual {p2}, Lorg/json/JSONArray;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    const-string v2, ""

    invoke-virtual {p2, v1, v2}, Lorg/json/JSONArray;->optString(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {p1, v2}, LXO0;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-static {p1}, LUv2;->n(LXO0;)LXO0;

    move-result-object p1

    return-object p1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final b(Ljava/lang/String;Lorg/json/JSONObject;)LQ01;
    .locals 2

    const-string v0, "jsonObject"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "influenceParams"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance p1, Lkv0;

    invoke-direct {p1, p0, v0}, Lkv0;-><init>(LQ01;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LQ01;->t(Lorg/json/JSONObject;)V

    return-object p1

    :cond_0
    const-string v1, "fcmParams"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance p1, Lt50;

    invoke-direct {p1, p0, v0}, Lt50;-><init>(LQ01;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LQ01;->t(Lorg/json/JSONObject;)V

    return-object p1

    :cond_1
    const-string v0, "remoteLoggingParams"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    new-instance p1, LFG1;

    invoke-direct {p1, p0, v0}, LFG1;-><init>(LQ01;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LQ01;->t(Lorg/json/JSONObject;)V

    return-object p1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final getApiUrl()Ljava/lang/String;
    .locals 2

    const-string v0, "apiUrl"

    sget-object v1, LoD$a;->i:LoD$a;

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getAppId()Ljava/lang/String;
    .locals 2

    const-string v0, "appId"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getBackgroundFetchNotificationPermissionInterval()J
    .locals 2

    const-string v0, "backgroundFetchNotificationPermissionInterval"

    sget-object v1, LoD$b;->i:LoD$b;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getClearGroupOnSummaryClick()Z
    .locals 2

    const-string v0, "clearGroupOnSummaryClick"

    sget-object v1, LoD$c;->i:LoD$c;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final getConsentGiven()Ljava/lang/Boolean;
    .locals 1

    const-string v0, "consentGiven"

    invoke-static {p0, v0}, LQ01;->n(LQ01;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final getConsentRequired()Ljava/lang/Boolean;
    .locals 1

    const-string v0, "consentRequired"

    invoke-static {p0, v0}, LQ01;->n(LQ01;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final getDashboardSenderAppId()Ljava/lang/String;
    .locals 1

    const-string v0, "dashboardSenderAppId"

    invoke-static {p0, v0}, LQ01;->r(LQ01;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getDisableGMSMissingPrompt()Z
    .locals 2

    const-string v0, "disableGMSMissingPrompt"

    sget-object v1, LoD$d;->i:LoD$d;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final getEnterprise()Z
    .locals 2

    const-string v0, "enterprise"

    sget-object v1, LoD$e;->i:LoD$e;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final getFcmParams()Lt50;
    .locals 2

    new-instance v0, LoD$f;

    invoke-direct {v0, p0}, LoD$f;-><init>(LoD;)V

    const-string v1, "fcmParams"

    invoke-virtual {p0, v1, v0}, LQ01;->c(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lt50;

    return-object v0
.end method

.method public final getFetchIAMMinInterval()J
    .locals 2

    const-string v0, "fetchIAMMinInterval"

    sget-object v1, LoD$g;->i:LoD$g;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getFirebaseAnalytics()Z
    .locals 2

    const-string v0, "firebaseAnalytics"

    sget-object v1, LoD$h;->i:LoD$h;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final getForegroundFetchNotificationPermissionInterval()J
    .locals 2

    const-string v0, "foregroundFetchNotificationPermissionInterval"

    sget-object v1, LoD$i;->i:LoD$i;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getGoogleProjectNumber()Ljava/lang/String;
    .locals 1

    const-string v0, "googleProjectNumber"

    invoke-static {p0, v0}, LQ01;->r(LQ01;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getHttpGetTimeout()I
    .locals 2

    const-string v0, "httpGetTimeout"

    sget-object v1, LoD$j;->i:LoD$j;

    invoke-virtual {p0, v0, v1}, LQ01;->g(Ljava/lang/String;Lte0;)I

    move-result v0

    return v0
.end method

.method public final getHttpRetryAfterParseFailFallback()I
    .locals 2

    const-string v0, "httpRetryAfterParseFailFallback"

    sget-object v1, LoD$k;->i:LoD$k;

    invoke-virtual {p0, v0, v1}, LQ01;->g(Ljava/lang/String;Lte0;)I

    move-result v0

    return v0
.end method

.method public final getHttpTimeout()I
    .locals 2

    const-string v0, "httpTimeout"

    sget-object v1, LoD$l;->i:LoD$l;

    invoke-virtual {p0, v0, v1}, LQ01;->g(Ljava/lang/String;Lte0;)I

    move-result v0

    return v0
.end method

.method public final getInfluenceParams()Lkv0;
    .locals 2

    new-instance v0, LoD$m;

    invoke-direct {v0, p0}, LoD$m;-><init>(LoD;)V

    const-string v1, "influenceParams"

    invoke-virtual {p0, v1, v0}, LQ01;->c(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkv0;

    return-object v0
.end method

.method public final getLocationShared()Z
    .locals 2

    const-string v0, "locationShared"

    sget-object v1, LoD$o;->i:LoD$o;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final getNotificationChannels()Lorg/json/JSONArray;
    .locals 3

    new-instance v0, Lorg/json/JSONArray;

    const-string v1, "notificationChannels"

    sget-object v2, LoD$p;->i:LoD$p;

    invoke-virtual {p0, v1, v2}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_0

    const-string v1, "[]"

    :cond_0
    invoke-direct {v0, v1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public final getOpRepoDefaultFailRetryBackoff()J
    .locals 2

    const-string v0, "opRepoDefaultFailRetryBackoff"

    sget-object v1, LoD$q;->i:LoD$q;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getOpRepoExecutionInterval()J
    .locals 2

    const-string v0, "opRepoExecutionInterval"

    sget-object v1, LoD$r;->i:LoD$r;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getOpRepoPostCreateDelay()J
    .locals 2

    const-string v0, "opRepoPostCreateDelay"

    sget-object v1, LoD$s;->i:LoD$s;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getOpRepoPostCreateRetryUpTo()J
    .locals 2

    const-string v0, "opRepoPostCreateRetryUpTo"

    sget-object v1, LoD$t;->i:LoD$t;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getOpRepoPostWakeDelay()J
    .locals 2

    const-string v0, "opRepoPostWakeDelay"

    sget-object v1, LoD$u;->i:LoD$u;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getPushSubscriptionId()Ljava/lang/String;
    .locals 1

    const-string v0, "pushSubscriptionId"

    invoke-static {p0, v0}, LQ01;->r(LQ01;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getReceiveReceiptEnabled()Z
    .locals 2

    const-string v0, "receiveReceiptEnabled"

    sget-object v1, LoD$v;->i:LoD$v;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final getRemoteLoggingParams()LFG1;
    .locals 2

    new-instance v0, LoD$w;

    invoke-direct {v0, p0}, LoD$w;-><init>(LoD;)V

    const-string v1, "remoteLoggingParams"

    invoke-virtual {p0, v1, v0}, LQ01;->c(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LFG1;

    return-object v0
.end method

.method public final getRestoreTTLFilter()Z
    .locals 2

    const-string v0, "restoreTTLFilter"

    sget-object v1, LoD$x;->i:LoD$x;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final getSdkRemoteFeatureFlagMetadata()Ljava/lang/String;
    .locals 1

    const-string v0, "sdkRemoteFeatureFlagMetadata"

    invoke-static {p0, v0}, LQ01;->r(LQ01;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getSdkRemoteFeatureFlags()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string v0, "sdkRemoteFeatureFlags"

    sget-object v1, LoD$y;->i:LoD$y;

    invoke-virtual {p0, v0, v1}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<T of com.onesignal.common.modeling.Model.getListProperty>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getSessionFocusTimeout()J
    .locals 2

    const-string v0, "sessionFocusTimeout"

    sget-object v1, LoD$z;->i:LoD$z;

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final getUnsubscribeWhenNotificationsDisabled()Z
    .locals 2

    const-string v0, "unsubscribeWhenNotificationsDisabled"

    sget-object v1, LoD$A;->i:LoD$A;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final getUseIdentityVerification$com_onesignal_core()LND0;
    .locals 2

    sget-object v0, LND0;->Companion:LND0$a;

    const-string v1, "useIdentityVerification"

    invoke-static {p0, v1}, LQ01;->n(LQ01;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LND0$a;->a(Ljava/lang/Boolean;)LND0;

    move-result-object v0

    return-object v0
.end method

.method public final getUserRejectedGMSUpdate()Z
    .locals 2

    const-string v0, "userRejectedGMSUpdate"

    sget-object v1, LoD$B;->i:LoD$B;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final isInitializedWithRemote()Z
    .locals 2

    const-string v0, "isInitializedWithRemote"

    sget-object v1, LoD$n;->i:LoD$n;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method
