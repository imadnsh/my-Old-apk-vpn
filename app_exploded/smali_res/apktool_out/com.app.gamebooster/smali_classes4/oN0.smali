.class public final LoN0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Lcom/ironsource/H2;

.field public final e:Lcom/unity3d/mediation/LevelPlayAdSize;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/util/Map;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/H2;Lcom/unity3d/mediation/LevelPlayAdSize;Ljava/lang/String;Ljava/util/Map;)V
    .locals 1

    const-string v0, "adId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adFormat"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adapterData"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LoN0;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, LoN0;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, LoN0;->c:Ljava/lang/String;

    .line 5
    iput-object p4, p0, LoN0;->d:Lcom/ironsource/H2;

    .line 6
    iput-object p5, p0, LoN0;->e:Lcom/unity3d/mediation/LevelPlayAdSize;

    .line 7
    iput-object p6, p0, LoN0;->f:Ljava/lang/String;

    .line 8
    iput-object p7, p0, LoN0;->g:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(LoN0;Ljava/lang/String;)V
    .locals 9

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    iget-object v2, p1, LoN0;->a:Ljava/lang/String;

    .line 10
    iget-object v3, p1, LoN0;->b:Ljava/lang/String;

    .line 11
    iget-object v4, p1, LoN0;->c:Ljava/lang/String;

    .line 12
    iget-object v5, p1, LoN0;->d:Lcom/ironsource/H2;

    .line 13
    iget-object v6, p1, LoN0;->e:Lcom/unity3d/mediation/LevelPlayAdSize;

    .line 14
    iget-object v8, p1, LoN0;->g:Ljava/util/Map;

    move-object v1, p0

    move-object v7, p2

    .line 15
    invoke-direct/range {v1 .. v8}, LoN0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/H2;Lcom/unity3d/mediation/LevelPlayAdSize;Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "ab"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "adFormat"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    iget-object v0, p0, LoN0;->c:Ljava/lang/String;

    :cond_2
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "adNetwork"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "mediationAdUnitId"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    iget-object v0, p0, LoN0;->b:Ljava/lang/String;

    :cond_2
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "mediationAdUnitName"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LoN0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LoN0;

    iget-object v1, p0, LoN0;->a:Ljava/lang/String;

    iget-object v3, p1, LoN0;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LoN0;->b:Ljava/lang/String;

    iget-object v3, p1, LoN0;->b:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, LoN0;->c:Ljava/lang/String;

    iget-object v3, p1, LoN0;->c:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    iget-object v3, p1, LoN0;->d:Lcom/ironsource/H2;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, LoN0;->e:Lcom/unity3d/mediation/LevelPlayAdSize;

    iget-object v3, p1, LoN0;->e:Lcom/unity3d/mediation/LevelPlayAdSize;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, LoN0;->f:Ljava/lang/String;

    iget-object v3, p1, LoN0;->f:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, LoN0;->g:Ljava/util/Map;

    iget-object p1, p1, LoN0;->g:Ljava/util/Map;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    return v2

    :cond_8
    return v0
.end method

.method public final f()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "auctionId"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "country"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 4

    const/4 v0, 0x0

    const-string v1, "creativeId"

    iget-object v2, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    instance-of v3, v2, Ljava/lang/String;

    if-nez v3, :cond_1

    move-object v2, v0

    :cond_1
    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_4

    iget-object v2, p0, LoN0;->g:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/String;

    if-eqz v2, :cond_2

    move-object v0, v1

    check-cast v0, Ljava/lang/String;

    :cond_2
    if-nez v0, :cond_3

    const-string v0, ""

    :cond_3
    return-object v0

    :cond_4
    return-object v2
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, LoN0;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LoN0;->b:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, LoN0;->c:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    const/4 v2, 0x0

    iget-object v3, p0, LoN0;->d:Lcom/ironsource/H2;

    if-nez v3, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_0
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LoN0;->e:Lcom/unity3d/mediation/LevelPlayAdSize;

    if-nez v3, :cond_1

    move v3, v2

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Lcom/unity3d/mediation/LevelPlayAdSize;->hashCode()I

    move-result v3

    :goto_1
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LoN0;->f:Ljava/lang/String;

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v1, p0, LoN0;->g:Ljava/util/Map;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final i()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "encryptedCPM"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "precision"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final k()D
    .locals 5

    iget-object v0, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "revenue"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    const-wide/high16 v3, 0x7ff8000000000000L    # Double.NaN

    cmpl-double v1, v1, v3

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    if-nez v0, :cond_2

    :goto_1
    const-wide/16 v0, 0x0

    return-wide v0

    :cond_2
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    return-wide v0
.end method

.method public final l()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "instanceId"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "instanceName"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ironsource/H2;->d()Lcom/ironsource/Qb;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ironsource/Qb;->c()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    invoke-virtual {p0}, LoN0;->j()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final o()D
    .locals 2

    iget-object v0, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/H2;->d()Lcom/ironsource/Qb;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/Qb;->d()D

    move-result-wide v0

    return-wide v0

    :cond_0
    invoke-virtual {p0}, LoN0;->k()D

    move-result-wide v0

    return-wide v0
.end method

.method public final p()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "segmentName"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    return-object v0
.end method

.method public final q()Lorg/json/JSONObject;
    .locals 5

    const-string v0, "placement"

    :try_start_0
    iget-object v1, p0, LoN0;->d:Lcom/ironsource/H2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/ironsource/H2;->m()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v2

    const-string v3, "keys(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LuQ1;->f0(Ljava/util/Iterator;)LpQ1;

    move-result-object v2

    invoke-static {v2}, LuQ1;->r0(LpQ1;)Ljava/util/List;

    move-result-object v2

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/String;

    invoke-interface {v2, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/lang/String;

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, v1, v2}, Lorg/json/JSONObject;-><init>(Lorg/json/JSONObject;[Ljava/lang/String;)V

    goto :goto_1

    :catch_0
    move-exception v1

    goto :goto_0

    :cond_0
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v3, "failed to copy impression JSON"

    invoke-virtual {v2, v3, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v2

    invoke-virtual {v2, v1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    :goto_1
    :try_start_1
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    iget-object v2, p0, LoN0;->f:Ljava/lang/String;

    if-eqz v2, :cond_1

    const-string v4, "${PLACEMENT_NAME}"

    invoke-static {v1, v4, v2}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_3

    :cond_1
    :goto_2
    invoke-virtual {p0}, LoN0;->h()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_2

    const-string v0, "creativeId"

    invoke-virtual {p0}, LoN0;->h()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_4

    :goto_3
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v2, "failed to put impression values"

    invoke-virtual {v1, v2, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    :cond_2
    :goto_4
    return-object v3
.end method

.method public final toString()Ljava/lang/String;
    .locals 21

    move-object/from16 v0, p0

    invoke-virtual {v0}, LoN0;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, LoN0;->e()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, LoN0;->b()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v0, LoN0;->f:Ljava/lang/String;

    if-nez v4, :cond_0

    const-string v4, ""

    :cond_0
    invoke-virtual {v0}, LoN0;->f()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, LoN0;->g()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0}, LoN0;->a()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0}, LoN0;->p()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0}, LoN0;->c()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0}, LoN0;->m()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v0}, LoN0;->l()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v0}, LoN0;->o()D

    move-result-wide v12

    invoke-virtual {v0}, LoN0;->n()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v0}, LoN0;->i()Ljava/lang/String;

    move-result-object v15

    move-object/from16 v16, v14

    invoke-virtual {v0}, LoN0;->h()Ljava/lang/String;

    move-result-object v14

    move-object/from16 v17, v14

    const-string v14, ", adUnitId: "

    move-object/from16 v18, v15

    const-string v15, ", adUnitName: "

    move-wide/from16 v19, v12

    const-string v12, "adId: "

    iget-object v13, v0, LoN0;->a:Ljava/lang/String;

    invoke-static {v12, v13, v14, v1, v15}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", adSize: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v0, LoN0;->e:Lcom/unity3d/mediation/LevelPlayAdSize;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", adFormat: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", placementName: "

    const-string v12, ", auctionId: "

    invoke-static {v1, v3, v2, v4, v12}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, ", country: "

    const-string v3, ", ab: "

    invoke-static {v1, v5, v2, v6, v3}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, ", segmentName: "

    const-string v3, ", adNetwork: "

    invoke-static {v1, v7, v2, v8, v3}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, ", instanceName: "

    const-string v3, ", instanceId: "

    invoke-static {v1, v9, v2, v10, v3}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", revenue: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v2, v19

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v2, ", precision: "

    const-string v3, ", encryptedCPM: "

    move-object/from16 v4, v16

    move-object/from16 v5, v18

    invoke-static {v1, v2, v4, v3, v5}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, ", creativeId: "

    move-object/from16 v3, v17

    invoke-static {v2, v3, v1}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    return-object v1
.end method
