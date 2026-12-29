.class public final Lcom/ironsource/L2;
.super Lcom/ironsource/bh;
.source "SourceFile"


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/L2$a;
    }
.end annotation


# instance fields
.field private final e:Lcom/ironsource/b1;

.field private final f:Lcom/ironsource/F0;

.field private final g:Lcom/ironsource/M2;

.field private final h:Lcom/ironsource/rd;

.field private i:Lcom/ironsource/N2;


# direct methods
.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/F0;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Lcom/ironsource/bh;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;)V

    iput-object p1, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    iput-object p2, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    new-instance v0, Lcom/ironsource/M2;

    invoke-direct {v0, p1, p2}, Lcom/ironsource/M2;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;)V

    iput-object v0, p0, Lcom/ironsource/L2;->g:Lcom/ironsource/M2;

    invoke-virtual {v0}, Lcom/ironsource/M2;->b()Lcom/ironsource/y2;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/L2;->h:Lcom/ironsource/rd;

    return-void
.end method

.method private final a(Lorg/json/JSONObject;)Lcom/ironsource/Rb;
    .locals 3

    if-eqz p1, :cond_0

    .line 54
    const-string v0, "loadGrace"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    .line 55
    sget-object v1, Lcom/ironsource/Rb;->b:Lcom/ironsource/Rb$a;

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {v1, p1}, Lcom/ironsource/Rb$a;->a(Lorg/json/JSONObject;)Lcom/ironsource/Rb;

    move-result-object p1

    return-object p1

    .line 56
    :cond_0
    sget-object p1, Lcom/ironsource/Rb;->b:Lcom/ironsource/Rb$a;

    invoke-direct {p0}, Lcom/ironsource/L2;->d()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lcom/ironsource/Rb$a;->a(J)Lcom/ironsource/Rb;

    move-result-object p1

    return-object p1
.end method

.method public static final synthetic a(Lcom/ironsource/L2;)Lcom/ironsource/b1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    return-object p0
.end method

.method private final a(Lcom/ironsource/D;Lcom/ironsource/ch;ILjava/lang/String;Ljava/lang/String;)V
    .locals 8

    .line 57
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    const/4 v2, 0x0

    const/4 v3, 0x2

    const-string v4, "Moving to fallback waterfall"

    invoke-static {v1, v4, v2, v3, v2}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 58
    new-instance v2, Lcom/ironsource/ad;

    iget-object v0, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    iget-object v1, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-direct {v2, v0, v1}, Lcom/ironsource/ad;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;)V

    move-object v7, p1

    move-object v3, p2

    move v4, p3

    move-object v5, p4

    move-object v6, p5

    .line 59
    invoke-virtual/range {v2 .. v7}, Lcom/ironsource/ad;->a(Lcom/ironsource/ch;ILjava/lang/String;Ljava/lang/String;Lcom/ironsource/D;)V

    return-void
.end method

.method private final a(Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/K2;)V
    .locals 8

    .line 12
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-static {v1, v2, v2, v3, v2}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 13
    new-instance v2, Lcom/ironsource/E2;

    .line 14
    invoke-virtual {p3}, Lcom/ironsource/K2;->m()Ljava/lang/String;

    move-result-object v3

    .line 15
    invoke-virtual {p3}, Lcom/ironsource/K2;->r()Lorg/json/JSONObject;

    move-result-object v4

    .line 16
    invoke-virtual {p3}, Lcom/ironsource/K2;->q()Lcom/ironsource/H2;

    move-result-object v5

    .line 17
    invoke-virtual {p3}, Lcom/ironsource/K2;->n()I

    move-result v6

    .line 18
    const-string v7, ""

    invoke-direct/range {v2 .. v7}, Lcom/ironsource/E2;-><init>(Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/H2;ILjava/lang/String;)V

    .line 19
    invoke-virtual {p3}, Lcom/ironsource/K2;->u()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 20
    iget-object v0, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v0

    .line 21
    invoke-virtual {p3}, Lcom/ironsource/K2;->t()I

    move-result v1

    invoke-virtual {p3}, Lcom/ironsource/K2;->u()Ljava/lang/String;

    move-result-object v3

    .line 22
    invoke-virtual {v0, v1, v3}, Lcom/ironsource/Gg;->a(ILjava/lang/String;)V

    .line 23
    :cond_0
    invoke-virtual {p3}, Lcom/ironsource/K2;->o()Lorg/json/JSONObject;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/ironsource/L2;->b(Lorg/json/JSONObject;)V

    .line 24
    invoke-virtual {p3}, Lcom/ironsource/K2;->v()Ljava/util/List;

    move-result-object v3

    .line 25
    invoke-virtual {p3}, Lcom/ironsource/K2;->l()Ljava/util/Map;

    move-result-object v4

    .line 26
    invoke-virtual {p3}, Lcom/ironsource/K2;->s()Lcom/ironsource/x6;

    move-result-object v7

    move-object v6, p1

    move-object v5, v2

    move-object v2, p0

    .line 27
    invoke-virtual/range {v2 .. v7}, Lcom/ironsource/bh;->a(Ljava/util/List;Ljava/util/Map;Lcom/ironsource/E2;Lcom/ironsource/D;Lcom/ironsource/A;)Lcom/ironsource/dh;

    move-result-object p1

    .line 28
    iget-object v0, v2, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    new-instance v1, Lcom/ironsource/m2;

    invoke-direct {v1, v5}, Lcom/ironsource/m2;-><init>(Lcom/ironsource/E2;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/P5;->a(Lcom/ironsource/L0;)V

    .line 29
    iget-object v0, v2, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->b()Lcom/ironsource/j2;

    move-result-object v0

    .line 30
    invoke-virtual {p3}, Lcom/ironsource/K2;->p()J

    move-result-wide v3

    .line 31
    iget-object p3, v2, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {p3}, Lcom/ironsource/F0;->w()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Lcom/ironsource/dh;->c()I

    move-result v1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ";wtf="

    invoke-virtual {v5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    .line 32
    invoke-virtual {v0, v3, v4, p3}, Lcom/ironsource/j2;->a(JLjava/lang/String;)V

    .line 33
    iget-object p3, v2, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    invoke-virtual {p3}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p3

    invoke-virtual {p3}, Lcom/ironsource/P5;->b()Lcom/ironsource/j2;

    move-result-object p3

    invoke-virtual {p1}, Lcom/ironsource/dh;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Lcom/ironsource/j2;->c(Ljava/lang/String;)V

    .line 34
    invoke-direct {p0, p1, p2}, Lcom/ironsource/L2;->a(Lcom/ironsource/dh;Lcom/ironsource/ch;)V

    return-void
.end method

.method private final a(Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/q2;)V
    .locals 8

    .line 35
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 36
    iget-object v1, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    .line 37
    invoke-virtual {p3}, Lcom/ironsource/q2;->j()I

    move-result v2

    invoke-virtual {p3}, Lcom/ironsource/q2;->k()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Auction failed (error "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " - "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x2

    .line 38
    invoke-static {v1, v2, v3, v4, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 40
    invoke-virtual {p3}, Lcom/ironsource/q2;->l()Lcom/ironsource/x6;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 41
    invoke-virtual {p0}, Lcom/ironsource/bh;->c()V

    .line 42
    :cond_0
    iget-object v0, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->e()Lcom/ironsource/J2;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/J2;->n()Z

    move-result v0

    .line 43
    sget-object v1, Lcom/ironsource/r2;->a:Lcom/ironsource/r2;

    invoke-virtual {v1, v0}, Lcom/ironsource/r2;->a(Z)Ljava/lang/String;

    move-result-object v3

    .line 44
    new-instance v2, Lcom/ironsource/E2;

    invoke-virtual {p3}, Lcom/ironsource/q2;->h()I

    move-result v6

    invoke-virtual {p3}, Lcom/ironsource/q2;->g()Ljava/lang/String;

    move-result-object v7

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/ironsource/E2;-><init>(Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/H2;ILjava/lang/String;)V

    .line 45
    iget-object v1, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    invoke-virtual {v1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v1

    .line 46
    new-instance v4, Lcom/ironsource/m2;

    invoke-direct {v4, v2}, Lcom/ironsource/m2;-><init>(Lcom/ironsource/E2;)V

    invoke-virtual {v1, v4}, Lcom/ironsource/P5;->a(Lcom/ironsource/L0;)V

    .line 47
    invoke-virtual {v1}, Lcom/ironsource/P5;->b()Lcom/ironsource/j2;

    move-result-object v1

    invoke-virtual {p3}, Lcom/ironsource/q2;->i()J

    move-result-wide v4

    invoke-virtual {p3}, Lcom/ironsource/q2;->j()I

    move-result v2

    invoke-virtual {p3}, Lcom/ironsource/q2;->k()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v4, v5, v2, v6}, Lcom/ironsource/j2;->a(JILjava/lang/String;)V

    if-eqz v0, :cond_1

    .line 48
    invoke-virtual {p3}, Lcom/ironsource/q2;->h()I

    move-result v5

    .line 49
    invoke-virtual {p3}, Lcom/ironsource/q2;->g()Ljava/lang/String;

    move-result-object v6

    move-object v2, p0

    move-object v4, p2

    move-object v7, v3

    move-object v3, p1

    .line 50
    invoke-direct/range {v2 .. v7}, Lcom/ironsource/L2;->a(Lcom/ironsource/D;Lcom/ironsource/ch;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    move-object v2, p0

    move-object v4, p2

    .line 51
    invoke-direct {p0, v4}, Lcom/ironsource/L2;->a(Lcom/ironsource/ch;)V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/K2;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/L2;->a(Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/K2;)V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/q2;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/L2;->a(Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/q2;)V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/L2;Lcom/ironsource/N2;)V
    .locals 0

    .line 4
    iput-object p1, p0, Lcom/ironsource/L2;->i:Lcom/ironsource/N2;

    return-void
.end method

.method private final a(Lcom/ironsource/N2;)V
    .locals 9

    .line 9
    iget-object v0, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->e()Lcom/ironsource/J2;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/J2;->q()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 10
    new-instance v0, Lcom/ironsource/jc;

    iget-object v1, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    iget-object v2, p0, Lcom/ironsource/L2;->g:Lcom/ironsource/M2;

    invoke-direct {v0, v1, v2}, Lcom/ironsource/jc;-><init>(Lcom/ironsource/b1;Lcom/ironsource/M2;)V

    invoke-virtual {v0, p1}, Lcom/ironsource/jc;->a(Lcom/ironsource/N2;)V

    return-void

    .line 11
    :cond_0
    iget-object v3, p0, Lcom/ironsource/L2;->g:Lcom/ironsource/M2;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v4, p1

    invoke-static/range {v3 .. v8}, Lcom/ironsource/M2;->a(Lcom/ironsource/M2;Lcom/ironsource/N2;Ljava/lang/String;Lcom/ironsource/x6;ILjava/lang/Object;)V

    return-void
.end method

.method private final a(Lcom/ironsource/ch;)V
    .locals 2

    const/16 v0, 0x1fd

    .line 60
    const-string v1, "Mediation No fill"

    invoke-interface {p1, v0, v1}, Lcom/ironsource/ch;->a(ILjava/lang/String;)V

    return-void
.end method

.method private final a(Lcom/ironsource/dh;Lcom/ironsource/ch;)V
    .locals 1

    .line 52
    iget-object v0, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/b1;->h()Lcom/ironsource/Y0;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/Y0;->a(Lcom/ironsource/dh;)V

    .line 53
    invoke-interface {p2, p1}, Lcom/ironsource/ch;->a(Lcom/ironsource/dh;)V

    return-void
.end method

.method private final b(Lorg/json/JSONObject;)V
    .locals 7

    const-string v0, "bidderExclusive"

    const-string v1, "parallelLoad"

    const-string v2, "failed to update loading configuration for"

    iget-object v3, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-direct {p0, p1}, Lcom/ironsource/L2;->a(Lorg/json/JSONObject;)Lcom/ironsource/Rb;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/ironsource/F0;->a(Lcom/ironsource/Rb;)V

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x0

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {p1, v3}, Lcom/ironsource/F0;->b(Z)V

    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v0, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    iget-object v1, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->w()Ljava/lang/String;

    move-result-object v1

    const-string v2, "loading configuration from auction response is null, using the following: "

    invoke-static {v2, v1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v5, v4, v5}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_0
    :try_start_0
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    if-lez v1, :cond_1

    iget-object v6, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v6, v1}, Lcom/ironsource/F0;->a(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_0
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iget-object v1, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v1, v0}, Lcom/ironsource/F0;->a(Z)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/g0;->h()Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->h()Lcom/ironsource/P7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/F5;->n()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->l()I

    move-result v1

    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/ironsource/F0;->a(I)V

    :cond_3
    :goto_1
    const-string v0, "showPriorityEnabled"

    invoke-virtual {p1, v0, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p1

    iget-object v0, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v0, p1}, Lcom/ironsource/F0;->b(Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v0, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    iget-object v1, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->w()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v5, v4, v5}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :goto_2
    :try_start_1
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " Error: "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object p1, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    iget-object v1, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->w()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1, v5, v4, v5}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :goto_3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/L2;->e:Lcom/ironsource/b1;

    iget-object v2, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v2}, Lcom/ironsource/F0;->w()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v5, v4, v5}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    throw p1
.end method

.method private final d()J
    .locals 3

    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->h()Lcom/ironsource/P7;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/L2;->f:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    sget-object v2, Lcom/ironsource/L2$a;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    const-wide/16 v0, 0x0

    return-wide v0

    :cond_0
    invoke-interface {v0}, Lcom/ironsource/F5;->y()J

    move-result-wide v0

    return-wide v0

    :cond_1
    invoke-interface {v0}, Lcom/ironsource/F5;->E()J

    move-result-wide v0

    return-wide v0
.end method


# virtual methods
.method public a()Lcom/ironsource/rd;
    .locals 1

    .line 5
    iget-object v0, p0, Lcom/ironsource/L2;->h:Lcom/ironsource/rd;

    return-object v0
.end method

.method public a(Lcom/ironsource/D;Lcom/ironsource/ch;)V
    .locals 1

    const-string v0, "adInstanceFactory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "waterfallFetcherListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lcom/ironsource/L2$b;

    invoke-direct {v0, p0, p1, p2}, Lcom/ironsource/L2$b;-><init>(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;)V

    .line 7
    invoke-direct {p0, v0}, Lcom/ironsource/L2;->a(Lcom/ironsource/N2;)V

    .line 8
    iput-object v0, p0, Lcom/ironsource/L2;->i:Lcom/ironsource/N2;

    return-void
.end method
