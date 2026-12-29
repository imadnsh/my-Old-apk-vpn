.class public final Lcom/ironsource/Qa;
.super Lcom/ironsource/m;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/f3;
.implements Lcom/ironsource/Sa;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final b:Lcom/ironsource/x0;

.field private final c:Lcom/ironsource/a3;

.field private final d:Lcom/ironsource/p9;

.field private final e:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ironsource/R2;",
            ">;"
        }
    .end annotation
.end field

.field private f:LoN0;

.field private final g:Lcom/ironsource/Ra;


# direct methods
.method public constructor <init>(Lcom/ironsource/R2;Lcom/ironsource/x0;Lcom/ironsource/a3;Lcom/ironsource/n3;Lcom/ironsource/p9;)V
    .locals 9

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adTools"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bannerAdProperties"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bannerViewContainer"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "impressionDataListenerHolder"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/ironsource/m;-><init>()V

    iput-object p2, p0, Lcom/ironsource/Qa;->b:Lcom/ironsource/x0;

    iput-object p3, p0, Lcom/ironsource/Qa;->c:Lcom/ironsource/a3;

    iput-object p5, p0, Lcom/ironsource/Qa;->d:Lcom/ironsource/p9;

    new-instance p5, Ljava/lang/ref/WeakReference;

    invoke-direct {p5, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p5, p0, Lcom/ironsource/Qa;->e:Ljava/lang/ref/WeakReference;

    invoke-direct {p0}, Lcom/ironsource/Qa;->n()LoN0;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/Qa;->f:LoN0;

    sget-object v0, Lcom/ironsource/lb;->a:Lcom/ironsource/lb;

    invoke-virtual {p3}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/ironsource/x0;->d(Ljava/lang/String;)Lcom/ironsource/lb$a;

    move-result-object v3

    invoke-direct {p0}, Lcom/ironsource/Qa;->m()Lcom/ironsource/e3;

    move-result-object v5

    const/16 v7, 0x20

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object v4, p0

    move-object v1, p2

    move-object v2, p4

    invoke-static/range {v0 .. v8}, Lcom/ironsource/lb;->a(Lcom/ironsource/lb;Lcom/ironsource/x0;Lcom/ironsource/n3;Lcom/ironsource/lb$a;Lcom/ironsource/Sa;Lcom/ironsource/e3;Lcom/ironsource/E4;ILjava/lang/Object;)Lcom/ironsource/Ra;

    move-result-object p1

    iput-object p1, v4, Lcom/ironsource/Qa;->g:Lcom/ironsource/Ra;

    return-void
.end method

.method private static final a(Lcom/ironsource/Qa;Z)Lcom/ironsource/c3;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ironsource/Qa;->b:Lcom/ironsource/x0;

    iget-object v1, p0, Lcom/ironsource/Qa;->c:Lcom/ironsource/a3;

    invoke-direct {p0, v0, v1, p1}, Lcom/ironsource/Qa;->a(Lcom/ironsource/x0;Lcom/ironsource/a3;Z)Lcom/ironsource/c3;

    move-result-object p0

    return-object p0
.end method

.method private final a(Lcom/ironsource/x0;Lcom/ironsource/a3;Z)Lcom/ironsource/c3;
    .locals 2

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose()V

    .line 3
    sget-object v0, Lcom/ironsource/d3;->A:Lcom/ironsource/d3$a;

    .line 4
    invoke-virtual {p0}, Lcom/ironsource/m;->l()Lcom/ironsource/Y8;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/Y8;->a()Lcom/ironsource/mb;

    move-result-object v1

    .line 5
    invoke-virtual {v0, p2, v1, p3}, Lcom/ironsource/d3$a;->a(Lcom/ironsource/a3;Lcom/ironsource/mb;Z)Lcom/ironsource/d3;

    move-result-object p2

    .line 6
    new-instance p3, Lcom/ironsource/c3;

    iget-object v0, p0, Lcom/ironsource/Qa;->d:Lcom/ironsource/p9;

    invoke-direct {p3, p1, p2, p0, v0}, Lcom/ironsource/c3;-><init>(Lcom/ironsource/x0;Lcom/ironsource/d3;Lcom/ironsource/f3;Lcom/ironsource/p9;)V

    return-object p3
.end method

.method public static synthetic b(Lcom/ironsource/Qa;Z)Lcom/ironsource/c3;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/Qa;->a(Lcom/ironsource/Qa;Z)Lcom/ironsource/c3;

    move-result-object p0

    return-object p0
.end method

.method private final m()Lcom/ironsource/e3;
    .locals 2

    new-instance v0, LWX0;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, LWX0;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method

.method private final n()LoN0;
    .locals 8

    new-instance v0, LoN0;

    iget-object v1, p0, Lcom/ironsource/Qa;->c:Lcom/ironsource/a3;

    invoke-virtual {v1}, Lcom/ironsource/g0;->b()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/ironsource/Qa;->c:Lcom/ironsource/a3;

    invoke-virtual {v3}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/Qa;->c:Lcom/ironsource/a3;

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
.method public a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 4

    .line 7
    iget-object v0, p0, Lcom/ironsource/Qa;->e:Ljava/lang/ref/WeakReference;

    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/R2;

    if-eqz v0, :cond_0

    .line 9
    new-instance v1, LnN0;

    .line 10
    iget-object v2, p0, Lcom/ironsource/Qa;->c:Lcom/ironsource/a3;

    invoke-virtual {v2}, Lcom/ironsource/g0;->b()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "toString(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/ironsource/Qa;->c:Lcom/ironsource/a3;

    invoke-virtual {v3}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v3

    .line 11
    invoke-direct {v1, p1, v2, v3}, LnN0;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-interface {v0, v1}, Lcom/ironsource/R2;->a(LnN0;)V

    :cond_0
    return-void
.end method

.method public final b()V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/Qa;->g:Lcom/ironsource/Ra;

    invoke-interface {v0}, Lcom/ironsource/Ra;->b()V

    return-void
.end method

.method public final c()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Qa;->g:Lcom/ironsource/Ra;

    invoke-interface {v0}, Lcom/ironsource/Ra;->c()V

    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Qa;->g:Lcom/ironsource/Ra;

    invoke-interface {v0}, Lcom/ironsource/Ra;->d()V

    return-void
.end method

.method public e()V
    .locals 0

    .line 8
    invoke-virtual {p0}, Lcom/ironsource/Qa;->onAdClicked()V

    return-void
.end method

.method public e(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ironsource/Qa;->e:Ljava/lang/ref/WeakReference;

    .line 2
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/R2;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, p0, Lcom/ironsource/Qa;->f:LoN0;

    .line 4
    new-instance v2, LnN0;

    .line 5
    iget-object v3, p0, Lcom/ironsource/Qa;->c:Lcom/ironsource/a3;

    invoke-virtual {v3}, Lcom/ironsource/g0;->b()Ljava/util/UUID;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "toString(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, p0, Lcom/ironsource/Qa;->c:Lcom/ironsource/a3;

    invoke-virtual {v4}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v4

    .line 6
    invoke-direct {v2, p1, v3, v4}, LnN0;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-interface {v0, v1, v2}, Lcom/ironsource/R2;->a(LoN0;LnN0;)V

    :cond_0
    return-void
.end method

.method public final f()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Qa;->g:Lcom/ironsource/Ra;

    invoke-interface {v0}, Lcom/ironsource/Ra;->f()V

    return-void
.end method

.method public bridge synthetic g()LTi2;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/Qa;->o()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public bridge synthetic h()LTi2;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/Qa;->q()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public i()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Qa;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/R2;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/Qa;->f:LoN0;

    invoke-interface {v0, v1}, Lcom/ironsource/R2;->a(LoN0;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic j()LTi2;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/Qa;->p()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public k()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Qa;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/R2;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/Qa;->f:LoN0;

    invoke-interface {v0, v1}, Lcom/ironsource/R2;->c(LoN0;)V

    :cond_0
    return-void
.end method

.method public o()V
    .locals 0

    invoke-virtual {p0}, Lcom/ironsource/Qa;->onAdLeftApplication()V

    return-void
.end method

.method public onAdClicked()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Qa;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/R2;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/Qa;->f:LoN0;

    invoke-interface {v0, v1}, Lcom/ironsource/R2;->d(LoN0;)V

    :cond_0
    return-void
.end method

.method public onAdDisplayed(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/Qa;->f:LoN0;

    iget-object p1, p0, Lcom/ironsource/Qa;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/R2;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/ironsource/Qa;->f:LoN0;

    invoke-interface {p1, v0}, Lcom/ironsource/R2;->b(LoN0;)V

    :cond_0
    return-void
.end method

.method public onAdLeftApplication()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Qa;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/R2;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/Qa;->f:LoN0;

    invoke-interface {v0, v1}, Lcom/ironsource/R2;->e(LoN0;)V

    :cond_0
    return-void
.end method

.method public onAdLoaded(LoN0;)V
    .locals 2

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/Qa;->f:LoN0;

    iget-object v0, p0, Lcom/ironsource/Qa;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/R2;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-interface {v0, p1, v1}, Lcom/ironsource/R2;->a(LoN0;Z)V

    :cond_0
    return-void
.end method

.method public p()V
    .locals 0

    invoke-virtual {p0}, Lcom/ironsource/Qa;->k()V

    return-void
.end method

.method public q()V
    .locals 0

    invoke-virtual {p0}, Lcom/ironsource/Qa;->i()V

    return-void
.end method
