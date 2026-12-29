.class public final Lcom/ironsource/V6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/X6;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/R6;

.field private final b:Lcom/ironsource/F6;


# direct methods
.method public constructor <init>(Lcom/ironsource/R6;Lcom/ironsource/F6;)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    iput-object p2, p0, Lcom/ironsource/V6;->b:Lcom/ironsource/F6;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    new-instance v1, Lcom/ironsource/S6;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v1, v0, v2, v3}, Lcom/ironsource/S6;-><init>(Lcom/ironsource/R6;Lcom/ironsource/F6;Z)V

    invoke-virtual {v0, v1}, Lcom/ironsource/R6;->a(Lcom/ironsource/X6;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    invoke-virtual {v0}, Lcom/ironsource/R6;->d()Lcom/ironsource/J6;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/J6;->a()V

    return-void
.end method

.method public a(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/V6;->b:Lcom/ironsource/F6;

    iget-object v1, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    invoke-virtual {v0, p1, v1}, Lcom/ironsource/F6;->a(Landroid/app/Activity;Lcom/ironsource/F6$a;)V

    return-void
.end method

.method public a(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    invoke-virtual {v0}, Lcom/ironsource/R6;->d()Lcom/ironsource/J6;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/J6;->a(LoN0;)V

    .line 5
    iget-object p1, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    invoke-virtual {p1}, Lcom/ironsource/R6;->b()Lcom/ironsource/G6;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    invoke-virtual {v0}, Lcom/ironsource/R6;->c()Lcom/ironsource/I6;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {p1, v1, v0}, Lcom/ironsource/G6;->a(ZLcom/ironsource/I6;)Lcom/ironsource/F6;

    move-result-object p1

    .line 6
    iget-object v0, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    .line 7
    new-instance v1, Lcom/ironsource/U6;

    iget-object v2, p0, Lcom/ironsource/V6;->b:Lcom/ironsource/F6;

    invoke-direct {v1, v0, v2, p1}, Lcom/ironsource/U6;-><init>(Lcom/ironsource/R6;Lcom/ironsource/F6;Lcom/ironsource/F6;)V

    .line 8
    invoke-virtual {v0, v1}, Lcom/ironsource/R6;->a(Lcom/ironsource/X6;)V

    .line 9
    iget-object v0, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    invoke-virtual {p1, v0}, Lcom/ironsource/F6;->a(Lcom/ironsource/F6$b;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    const-string v0, "load failed after ad unit is already loaded"

    invoke-virtual {p1, v0}, Lcom/ironsource/R6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    invoke-virtual {v0}, Lcom/ironsource/R6;->d()Lcom/ironsource/J6;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/J6;->onAdInfoChanged(LoN0;)V

    return-void
.end method

.method public c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 7

    .line 2
    sget-object v0, Lcom/ironsource/q5;->a:Lcom/ironsource/q5;

    invoke-virtual {v0, p1}, Lcom/ironsource/q5;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v2, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    new-instance v1, Lcom/ironsource/S6;

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v1 .. v6}, Lcom/ironsource/S6;-><init>(Lcom/ironsource/R6;Lcom/ironsource/F6;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v2, v1}, Lcom/ironsource/R6;->a(Lcom/ironsource/X6;)V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    invoke-virtual {v0}, Lcom/ironsource/R6;->d()Lcom/ironsource/J6;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/J6;->c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public c(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    const-string v0, "Ad unit is already loaded"

    invoke-virtual {p1, v0}, Lcom/ironsource/R6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public loadAd()V
    .locals 6

    iget-object v1, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    new-instance v0, Lcom/ironsource/S6;

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/ironsource/S6;-><init>(Lcom/ironsource/R6;Lcom/ironsource/F6;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v1, v0}, Lcom/ironsource/R6;->a(Lcom/ironsource/X6;)V

    iget-object v0, p0, Lcom/ironsource/V6;->a:Lcom/ironsource/R6;

    invoke-virtual {v0}, Lcom/ironsource/R6;->loadAd()V

    return-void
.end method
