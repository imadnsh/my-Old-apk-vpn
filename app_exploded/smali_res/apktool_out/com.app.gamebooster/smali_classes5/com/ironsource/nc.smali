.class public final Lcom/ironsource/nc;
.super Lcom/ironsource/m;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Bc;
.implements Lcom/ironsource/T0;
.implements Lcom/ironsource/H0;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final b:Lcom/ironsource/qc;

.field private final c:Lcom/ironsource/x0;

.field private final d:Lcom/ironsource/xc;

.field private e:Lcom/ironsource/zc;

.field private f:LoN0;


# direct methods
.method public constructor <init>(Lcom/ironsource/qc;Lcom/ironsource/x0;Lcom/ironsource/xc;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adTools"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nativeAdProperties"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/ironsource/m;-><init>()V

    iput-object p1, p0, Lcom/ironsource/nc;->b:Lcom/ironsource/qc;

    iput-object p2, p0, Lcom/ironsource/nc;->c:Lcom/ironsource/x0;

    iput-object p3, p0, Lcom/ironsource/nc;->d:Lcom/ironsource/xc;

    invoke-direct {p0}, Lcom/ironsource/nc;->m()LoN0;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/nc;->f:LoN0;

    return-void
.end method

.method private final a(Lcom/ironsource/x0;Lcom/ironsource/xc;)Lcom/ironsource/zc;
    .locals 2

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose()V

    .line 3
    sget-object v0, Lcom/ironsource/Ac;->z:Lcom/ironsource/Ac$a;

    invoke-virtual {p0}, Lcom/ironsource/m;->l()Lcom/ironsource/Y8;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/Y8;->a()Lcom/ironsource/mb;

    move-result-object v1

    invoke-virtual {v0, p2, v1}, Lcom/ironsource/Ac$a;->a(Lcom/ironsource/g0;Lcom/ironsource/mb;)Lcom/ironsource/Ac;

    move-result-object p2

    .line 4
    new-instance v0, Lcom/ironsource/zc;

    invoke-direct {v0, p1, p2, p0}, Lcom/ironsource/zc;-><init>(Lcom/ironsource/x0;Lcom/ironsource/Ac;Lcom/ironsource/Bc;)V

    return-object v0
.end method

.method private final m()LoN0;
    .locals 8

    new-instance v0, LoN0;

    iget-object v1, p0, Lcom/ironsource/nc;->d:Lcom/ironsource/xc;

    invoke-virtual {v1}, Lcom/ironsource/g0;->b()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/ironsource/nc;->d:Lcom/ironsource/xc;

    invoke-virtual {v3}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/nc;->d:Lcom/ironsource/xc;

    invoke-virtual {v4}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ironsource/mediationsdk/IronSource$a;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v2, v3

    move-object v3, v4

    const/4 v4, 0x0

    sget-object v7, Lt00;->a:Lt00;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v7}, LoN0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/H2;Lcom/unity3d/mediation/LevelPlayAdSize;Ljava/lang/String;Ljava/util/Map;)V

    return-object v0
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 1

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Lcom/ironsource/C0;->c()LoN0;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 6
    iput-object p1, p0, Lcom/ironsource/nc;->f:LoN0;

    .line 7
    iget-object v0, p0, Lcom/ironsource/nc;->b:Lcom/ironsource/qc;

    invoke-interface {v0, p1}, Lcom/ironsource/qc;->a(LoN0;)V

    :cond_0
    return-void
.end method

.method public final a(Lcom/ironsource/kc;)V
    .locals 2

    const-string v0, "nativeAdBinder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/nc;->e:Lcom/ironsource/zc;

    if-eqz v0, :cond_0

    new-instance v1, Lcom/ironsource/sc;

    invoke-direct {v1, p1}, Lcom/ironsource/sc;-><init>(Lcom/ironsource/kc;)V

    invoke-virtual {v0, v1, p0}, Lcom/ironsource/y0;->a(Lcom/ironsource/J;Lcom/ironsource/H0;)V

    return-void

    :cond_0
    const-string p1, "nativeAdUnit"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public a(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance p1, LA91;

    const-string v0, "An operation is not implemented: Not yet implemented"

    invoke-direct {p1, v0}, LA91;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/nc;->b:Lcom/ironsource/qc;

    invoke-interface {v0, p1}, Lcom/ironsource/qc;->onNativeAdLoadFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    new-instance p1, LA91;

    const-string v0, "An operation is not implemented: Not yet implemented"

    invoke-direct {p1, v0}, LA91;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public e()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/nc;->b:Lcom/ironsource/qc;

    iget-object v1, p0, Lcom/ironsource/nc;->f:LoN0;

    invoke-interface {v0, v1}, Lcom/ironsource/qc;->b(LoN0;)V

    return-void
.end method

.method public final n()V
    .locals 2

    invoke-direct {p0}, Lcom/ironsource/nc;->m()LoN0;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/nc;->f:LoN0;

    iget-object v0, p0, Lcom/ironsource/nc;->e:Lcom/ironsource/zc;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    return-void

    :cond_0
    const-string v0, "nativeAdUnit"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final o()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/nc;->c:Lcom/ironsource/x0;

    iget-object v1, p0, Lcom/ironsource/nc;->d:Lcom/ironsource/xc;

    invoke-direct {p0, v0, v1}, Lcom/ironsource/nc;->a(Lcom/ironsource/x0;Lcom/ironsource/xc;)Lcom/ironsource/zc;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/nc;->e:Lcom/ironsource/zc;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Lcom/ironsource/y0;->a(Lcom/ironsource/T0;)V

    return-void

    :cond_0
    const-string v0, "nativeAdUnit"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method
