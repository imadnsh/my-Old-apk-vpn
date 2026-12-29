.class public final Lcom/ironsource/P6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Q6;
.implements Lcom/ironsource/I6;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/L6;

.field private final b:Lcom/ironsource/F6;

.field private c:Lcom/ironsource/F6;


# direct methods
.method public constructor <init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Lcom/ironsource/F6;)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentAdUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    iput-object p2, p0, Lcom/ironsource/P6;->b:Lcom/ironsource/F6;

    iput-object p3, p0, Lcom/ironsource/P6;->c:Lcom/ironsource/F6;

    invoke-virtual {p2, p0}, Lcom/ironsource/F6;->a(Lcom/ironsource/I6;)V

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/P6;Lcom/ironsource/mediationsdk/logger/IronSourceError;ILjava/lang/Object;)Lcom/ironsource/Q6;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 16
    :cond_0
    invoke-direct {p0, p1}, Lcom/ironsource/P6;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)Lcom/ironsource/Q6;

    move-result-object p0

    return-object p0
.end method

.method private final a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)Lcom/ironsource/Q6;
    .locals 11

    .line 17
    sget-object v0, Lcom/ironsource/q5;->a:Lcom/ironsource/q5;

    invoke-virtual {v0, p1}, Lcom/ironsource/q5;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 18
    new-instance p1, Lcom/ironsource/N6;

    iget-object v0, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    iget-object v1, p0, Lcom/ironsource/P6;->b:Lcom/ironsource/F6;

    iget-object v2, p0, Lcom/ironsource/P6;->c:Lcom/ironsource/F6;

    const/4 v3, 0x1

    invoke-direct {p1, v0, v1, v2, v3}, Lcom/ironsource/N6;-><init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Lcom/ironsource/F6;Z)V

    return-object p1

    .line 19
    :cond_0
    iget-object v6, p0, Lcom/ironsource/P6;->c:Lcom/ironsource/F6;

    if-nez v6, :cond_1

    new-instance p1, Lcom/ironsource/M6;

    iget-object v0, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    invoke-direct {p1, v0}, Lcom/ironsource/M6;-><init>(Lcom/ironsource/L6;)V

    return-object p1

    .line 20
    :cond_1
    invoke-virtual {v6}, Lcom/ironsource/F6;->e()LoN0;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 21
    new-instance v4, Lcom/ironsource/N6;

    iget-object v5, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const/16 v9, 0x8

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, Lcom/ironsource/N6;-><init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Lcom/ironsource/F6;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v4

    .line 22
    :cond_2
    new-instance p1, Lcom/ironsource/O6;

    iget-object v0, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const/4 v1, 0x0

    invoke-direct {p1, v0, v6, v1}, Lcom/ironsource/O6;-><init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Z)V

    return-object p1
.end method


# virtual methods
.method public a(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const-string v0, "show called while showing"

    invoke-virtual {p1, v0}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/F6;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    iget-object v0, p0, Lcom/ironsource/P6;->c:Lcom/ironsource/F6;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Lcom/ironsource/P6;->c:Lcom/ironsource/F6;

    return-void

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const-string v0, "ad expired while current ad is showing"

    invoke-virtual {p1, v0}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/F6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/ironsource/P6;->b:Lcom/ironsource/F6;

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 8
    iget-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const-string p2, "progressive show failed while showing current ad"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void

    .line 9
    :cond_0
    invoke-direct {p0, p2}, Lcom/ironsource/P6;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)Lcom/ironsource/Q6;

    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0, p1}, Lcom/ironsource/L6;->a(Lcom/ironsource/Q6;)V

    .line 11
    iget-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    invoke-virtual {p1}, Lcom/ironsource/L6;->d()Lcom/ironsource/J6;

    move-result-object p1

    invoke-interface {p1, p2}, Lcom/ironsource/J6;->c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public a(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/P6;->b:Lcom/ironsource/F6;

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const-string p2, "progressive show success while showing current ad"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    invoke-virtual {p1}, Lcom/ironsource/L6;->d()Lcom/ironsource/J6;

    move-result-object p1

    invoke-interface {p1, p2}, Lcom/ironsource/J6;->a(LoN0;)V

    return-void
.end method

.method public a(Lcom/unity3d/mediation/rewarded/LevelPlayReward;)V
    .locals 1

    const-string v0, "reward"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iget-object v0, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0}, Lcom/ironsource/L6;->c()Lcom/ironsource/I6;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/I6;->a(Lcom/unity3d/mediation/rewarded/LevelPlayReward;)V

    return-void
.end method

.method public b(Lcom/ironsource/F6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    const-string p2, "adUnit"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object p2, p0, Lcom/ironsource/P6;->c:Lcom/ironsource/F6;

    if-ne p1, p2, :cond_0

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/ironsource/P6;->c:Lcom/ironsource/F6;

    return-void

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const-string p2, "load failed while current ad is showing"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p2, p0, Lcom/ironsource/P6;->b:Lcom/ironsource/F6;

    if-ne p1, p2, :cond_0

    .line 2
    iget-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const-string p2, "load success while current ad is showing"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public c(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/ironsource/P6;->b:Lcom/ironsource/F6;

    if-ne p1, p2, :cond_0

    iget-object p1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const-string p2, "ad info changed while current ad is showing"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public d(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0}, Lcom/ironsource/L6;->c()Lcom/ironsource/I6;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/ironsource/I6;->d(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0}, Lcom/ironsource/L6;->c()Lcom/ironsource/I6;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/R0;->e()V

    return-void
.end method

.method public loadAd()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    const-string v1, "load called while showing"

    invoke-virtual {v0, v1}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public onClosed()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {p0, v0, v1, v0}, Lcom/ironsource/P6;->a(Lcom/ironsource/P6;Lcom/ironsource/mediationsdk/logger/IronSourceError;ILjava/lang/Object;)Lcom/ironsource/Q6;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    invoke-virtual {v1, v0}, Lcom/ironsource/L6;->a(Lcom/ironsource/Q6;)V

    iget-object v0, p0, Lcom/ironsource/P6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0}, Lcom/ironsource/L6;->c()Lcom/ironsource/I6;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/I6;->onClosed()V

    return-void
.end method
