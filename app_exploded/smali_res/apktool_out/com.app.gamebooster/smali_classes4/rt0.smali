.class public final Lrt0;
.super LPv;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lmv0;Lkp0;)V
    .locals 1

    const-string v0, "dataRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timeProvider"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, LPv;-><init>(Lmv0;Lkp0;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, LPv;->b:Lpv0;

    if-nez v0, :cond_0

    sget-object v0, Lpv0;->UNATTRIBUTED:Lpv0;

    :cond_0
    sget-object v1, Lpv0;->DIRECT:Lpv0;

    if-ne v0, v1, :cond_1

    sget-object v0, Lpv0;->INDIRECT:Lpv0;

    :cond_1
    iget-object v1, p0, LPv;->a:Lmv0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "influenceType"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Lmv0;->a:LCo0;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    check-cast v1, Llr1;

    const-string v2, "OneSignal"

    const-string v3, "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE"

    invoke-virtual {v1, v2, v3, v0}, Llr1;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final b()I
    .locals 1

    iget-object v0, p0, LPv;->a:Lmv0;

    iget-object v0, v0, Lmv0;->b:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getInfluenceParams()Lkv0;

    move-result-object v0

    invoke-virtual {v0}, Lkv0;->getIamLimit()I

    move-result v0

    return v0
.end method

.method public final c()Ljv0;
    .locals 1

    sget-object v0, Ljv0;->IAM:Ljv0;

    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    const-string v0, "iam_id"

    return-object v0
.end method

.method public final f()I
    .locals 1

    iget-object v0, p0, LPv;->a:Lmv0;

    iget-object v0, v0, Lmv0;->b:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getInfluenceParams()Lkv0;

    move-result-object v0

    invoke-virtual {v0}, Lkv0;->getIndirectIAMAttributionWindow()I

    move-result v0

    return v0
.end method

.method public final g()Lorg/json/JSONArray;
    .locals 4

    iget-object v0, p0, LPv;->a:Lmv0;

    iget-object v0, v0, Lmv0;->a:LCo0;

    const-string v1, "[]"

    check-cast v0, Llr1;

    const-string v2, "OneSignal"

    const-string v3, "PREFS_OS_LAST_IAMS_RECEIVED"

    invoke-virtual {v0, v2, v3, v1}, Llr1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    return-object v1

    :cond_0
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    return-object v0
.end method

.method public final h(Ljava/lang/String;)Lorg/json/JSONArray;
    .locals 6

    :try_start_0
    invoke-virtual {p0}, Lrt0;->g()Lorg/json/JSONArray;

    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v4

    const-string v5, "iam_id"

    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {p1, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v4

    invoke-virtual {v1, v4}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return-object v1

    :goto_2
    const-string v1, "Generating tracker lastChannelObjectReceived get JSONObject "

    invoke-static {v1, p1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :catch_1
    move-exception p1

    const-string v0, "Generating IAM tracker getLastChannelObjects JSONObject "

    invoke-static {v0, p1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, Lorg/json/JSONArray;

    invoke-direct {p1}, Lorg/json/JSONArray;-><init>()V

    return-object p1
.end method

.method public final j()V
    .locals 4

    sget-object v0, Lpv0;->UNATTRIBUTED:Lpv0;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LPv;->a:Lmv0;

    iget-object v1, v1, Lmv0;->a:LCo0;

    const-string v2, "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE"

    check-cast v1, Llr1;

    const-string v3, "OneSignal"

    invoke-virtual {v1, v3, v2, v0}, Llr1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lpv0;->Companion:Lpv0$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lpv0$a;->a(Ljava/lang/String;)Lpv0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lpv0;->INDIRECT:Lpv0;

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, LPv;->i()Lorg/json/JSONArray;

    move-result-object v1

    iput-object v1, p0, LPv;->c:Lorg/json/JSONArray;

    :cond_0
    iput-object v0, p0, LPv;->b:Lpv0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessageTracker.initInfluencedTypeFromCache: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final l(Lorg/json/JSONArray;)V
    .locals 3

    iget-object v0, p0, LPv;->a:Lmv0;

    iget-object v0, v0, Lmv0;->a:LCo0;

    invoke-virtual {p1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object p1

    check-cast v0, Llr1;

    const-string v1, "OneSignal"

    const-string v2, "PREFS_OS_LAST_IAMS_RECEIVED"

    invoke-virtual {v0, p1, v1, v2}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
