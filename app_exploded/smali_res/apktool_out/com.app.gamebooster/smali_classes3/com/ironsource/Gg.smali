.class public Lcom/ironsource/Gg;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/M0;


# direct methods
.method public constructor <init>(Lcom/ironsource/M0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .line 6
    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->y0:Lcom/ironsource/J0;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(ILjava/lang/String;)V
    .locals 2

    .line 19
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string v1, "errorCode"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    const-string p1, "reason"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->I0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(ILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string v1, "errorCode"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    const-string p1, "reason"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    const-string p1, "ext1"

    invoke-virtual {v0, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->k0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(J)V
    .locals 1

    .line 62
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 63
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string p2, "duration"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->R0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(JILjava/lang/String;ILorg/json/JSONObject;ILjava/lang/Boolean;)V
    .locals 1

    .line 23
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 24
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string p2, "duration"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "rnd="

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, ";wtf="

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    if-eqz p8, :cond_0

    .line 26
    const-string p2, ";pld="

    .line 27
    invoke-static {p1, p2}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 28
    invoke-virtual {p8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 29
    :cond_0
    const-string p2, "ext1"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p4, :cond_1

    .line 30
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    .line 31
    const-string p1, "auctionId"

    invoke-virtual {v0, p1, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    :cond_1
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string p2, "auctionTrials"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p6, :cond_2

    .line 33
    invoke-virtual {p6}, Lorg/json/JSONObject;->length()I

    move-result p1

    if-lez p1, :cond_2

    .line 34
    const-string p1, "genericParams"

    invoke-virtual {v0, p1, p6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    :cond_2
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->J0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(JJLjava/lang/String;)V
    .locals 3

    .line 111
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 112
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 113
    const-string v1, "refreshDuration="

    const-string v2, ";notVisibleDuration="

    .line 114
    invoke-static {p1, p2, v1, v2}, LMm1;->v(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 115
    invoke-virtual {p1, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p2, ";reason="

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 116
    const-string p2, "ext1"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->W0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Lcom/ironsource/Sb;)V
    .locals 2

    .line 7
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    invoke-virtual {p1}, Lcom/ironsource/Sb;->i()Ljava/lang/String;

    move-result-object p1

    const-string v1, "ext1"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->B0:Lcom/ironsource/J0;

    invoke-virtual {p1, v1, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Lcom/ironsource/fe;)V
    .locals 2

    .line 108
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 109
    invoke-virtual {p1}, Lcom/ironsource/fe;->c()Ljava/lang/String;

    move-result-object p1

    const-string v1, "ext1"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->Z0:Lcom/ironsource/J0;

    invoke-virtual {p1, v1, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Lcom/ironsource/o9;)V
    .locals 4

    .line 100
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 101
    invoke-virtual {p1}, Lcom/ironsource/o9;->o()D

    move-result-wide v1

    .line 102
    invoke-virtual {p1}, Lcom/ironsource/o9;->e()Ljava/lang/String;

    move-result-object p1

    .line 103
    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 104
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    filled-new-array {v1, p1}, [Ljava/lang/Object;

    move-result-object p1

    .line 105
    const-string v1, "revenue=%.3f,auctionId=%s"

    invoke-static {v3, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 106
    const-string v1, "ext1"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->Y0:Lcom/ironsource/J0;

    invoke-virtual {p1, v1, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Ljava/lang/Long;)V
    .locals 2

    .line 10
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    const-string v1, "duration"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->z0:Lcom/ironsource/J0;

    invoke-virtual {p1, v1, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Ljava/lang/String;)V
    .locals 2

    .line 40
    const-string v0, "reason"

    .line 41
    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    .line 42
    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->M0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Ljava/lang/String;J)V
    .locals 4

    .line 46
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    const-string p1, ""

    goto :goto_0

    :cond_0
    const-string v2, "provider="

    const-string v3, ";"

    .line 49
    invoke-static {v2, p1, v3}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 50
    :goto_0
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "expirationDuration="

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 51
    const-string p2, "ext1"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->M0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Ljava/lang/String;Ljava/lang/Long;)V
    .locals 2

    .line 79
    const-string v0, "reason"

    .line 80
    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    if-eqz p2, :cond_0

    .line 81
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "expirationDurationMs="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "ext1"

    invoke-virtual {p1, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    :cond_0
    iget-object p2, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v0, Lcom/ironsource/J0;->V0:Lcom/ironsource/J0;

    invoke-virtual {p2, v0, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 2

    .line 122
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 123
    const-string v1, "reason"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    const-string p1, "auctionId"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "wtf="

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "ext1"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->K0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Ljava/lang/String;Z)V
    .locals 3

    .line 89
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 90
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "src="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ",prev="

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "ext1"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->b1:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(LnN0;)V
    .locals 3

    .line 13
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    iget-object v1, p1, LnN0;->a:Lcom/ironsource/mediationsdk/logger/IronSourceError;

    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorCode()I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "errorCode"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "reason"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->F0:Lcom/ironsource/J0;

    invoke-virtual {p1, v1, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(LoN0;LoN0;)V
    .locals 12

    .line 65
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 66
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 67
    invoke-virtual {p1}, LoN0;->c()Ljava/lang/String;

    move-result-object v2

    .line 68
    invoke-virtual {p1}, LoN0;->l()Ljava/lang/String;

    move-result-object v3

    .line 69
    invoke-virtual {p1}, LoN0;->o()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    .line 70
    invoke-virtual {p1}, LoN0;->n()Ljava/lang/String;

    move-result-object v5

    .line 71
    invoke-virtual {p2}, LoN0;->c()Ljava/lang/String;

    move-result-object v6

    .line 72
    invoke-virtual {p2}, LoN0;->l()Ljava/lang/String;

    move-result-object v7

    .line 73
    invoke-virtual {p2}, LoN0;->o()D

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v8

    .line 74
    invoke-virtual {p2}, LoN0;->n()Ljava/lang/String;

    move-result-object v9

    .line 75
    invoke-virtual {p2}, LoN0;->o()D

    move-result-wide v10

    invoke-virtual {p1}, LoN0;->o()D

    move-result-wide p1

    sub-double/2addr v10, p1

    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v10

    filled-new-array/range {v2 .. v10}, [Ljava/lang/Object;

    move-result-object p1

    .line 76
    const-string p2, "oldAdNetwork=%s;oldInstanceId=%s;oldRevenue=%.3f;oldPrecision=%s;newAdNetwork=%s;newInstanceId=%s;newRevenue=%.3f;newPrecision=%s;delta=%.3f"

    invoke-static {v1, p2, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 77
    const-string p2, "ext1"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->U0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(LrN0;)V
    .locals 5

    .line 92
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 93
    invoke-virtual {p1}, LrN0;->b()Ljava/lang/Double;

    move-result-object v1

    .line 94
    invoke-virtual {p1}, LrN0;->a()Ljava/lang/String;

    move-result-object p1

    .line 95
    sget-object v2, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    if-nez v1, :cond_0

    const-wide/high16 v3, -0x4010000000000000L    # -1.0

    goto :goto_0

    .line 96
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    :goto_0
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    filled-new-array {v1, p1}, [Ljava/lang/Object;

    move-result-object p1

    .line 97
    const-string v1, "revenue=%.3f,auctionId=%s"

    invoke-static {v2, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 98
    const-string v1, "ext1"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->c1:Lcom/ironsource/J0;

    invoke-virtual {p1, v1, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(Z)V
    .locals 3

    .line 86
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 87
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "prev="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "ext1"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->a1:Lcom/ironsource/J0;

    invoke-virtual {p1, v1, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public a(ZJ)V
    .locals 3

    .line 58
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "isAnimated:"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "ext1"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string p2, "duration"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->Q0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public b()V
    .locals 3

    .line 5
    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->A0:Lcom/ironsource/J0;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public b(ILjava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string v1, "errorCode"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    const-string p1, "reason"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object p1, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object p2, Lcom/ironsource/J0;->C0:Lcom/ironsource/J0;

    invoke-virtual {p1, p2, v0}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public b(Ljava/lang/String;)V
    .locals 2

    .line 6
    const-string v0, "reason"

    .line 7
    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->S0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->D0:Lcom/ironsource/J0;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public c(Ljava/lang/String;)V
    .locals 2

    .line 2
    const-string v0, "reason"

    .line 3
    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    .line 4
    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->N0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public d()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->E0:Lcom/ironsource/J0;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public d(Ljava/lang/String;)V
    .locals 2

    .line 2
    const-string v0, "reason"

    .line 3
    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    .line 4
    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->O0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public e(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->P0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public f(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->T0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public g(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->G0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public h(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->X0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->l0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public j(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->p0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public k(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->o0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public l(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->v0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public m(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->n0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public n(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->m0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public o(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->s0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public p(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->q0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public q(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->x0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public r(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->t0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public s(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->r0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public t(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->u0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public u(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->w0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method

.method public v(Ljava/lang/String;)V
    .locals 2

    const-string v0, "reason"

    invoke-static {v0, p1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/Gg;->a:Lcom/ironsource/M0;

    sget-object v1, Lcom/ironsource/J0;->L0:Lcom/ironsource/J0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/M0;->a(Lcom/ironsource/J0;Ljava/util/Map;)V

    return-void
.end method
