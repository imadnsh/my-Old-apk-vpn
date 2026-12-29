.class public final Lcom/ironsource/N6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Q6;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/L6;

.field private final b:Lcom/ironsource/F6;

.field private c:Lcom/ironsource/F6;

.field private d:Z


# direct methods
.method public constructor <init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Lcom/ironsource/F6;Z)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentAdUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    .line 3
    iput-object p2, p0, Lcom/ironsource/N6;->b:Lcom/ironsource/F6;

    .line 4
    iput-object p3, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    .line 5
    iput-boolean p4, p0, Lcom/ironsource/N6;->d:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Lcom/ironsource/F6;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ironsource/N6;-><init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Lcom/ironsource/F6;Z)V

    return-void
.end method

.method private final a()V
    .locals 8

    .line 18
    iget-object v0, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    if-nez v0, :cond_0

    .line 19
    iget-object v0, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    new-instance v1, Lcom/ironsource/M6;

    invoke-direct {v1, v0}, Lcom/ironsource/M6;-><init>(Lcom/ironsource/L6;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/L6;->a(Lcom/ironsource/Q6;)V

    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {v0}, Lcom/ironsource/F6;->e()LoN0;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 21
    new-instance v1, Lcom/ironsource/N6;

    iget-object v2, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    iget-object v3, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, Lcom/ironsource/N6;-><init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Lcom/ironsource/F6;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_0

    .line 22
    :cond_1
    new-instance v1, Lcom/ironsource/O6;

    iget-object v0, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    iget-object v2, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v3, 0x0

    invoke-direct {v1, v0, v2, v3}, Lcom/ironsource/O6;-><init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Z)V

    .line 23
    :goto_0
    iget-object v0, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0, v1}, Lcom/ironsource/L6;->a(Lcom/ironsource/Q6;)V

    .line 24
    :goto_1
    iget-object v0, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0}, Lcom/ironsource/L6;->d()Lcom/ironsource/J6;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/J6;->a()V

    return-void
.end method


# virtual methods
.method public a(Landroid/app/Activity;)V
    .locals 4

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/ironsource/P6;

    iget-object v1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    iget-object v2, p0, Lcom/ironsource/N6;->b:Lcom/ironsource/F6;

    iget-object v3, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    invoke-direct {v0, v1, v2, v3}, Lcom/ironsource/P6;-><init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Lcom/ironsource/F6;)V

    .line 2
    iget-object v1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    invoke-virtual {v1, v0}, Lcom/ironsource/L6;->a(Lcom/ironsource/Q6;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/N6;->b:Lcom/ironsource/F6;

    iget-object v1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0, p1, v1}, Lcom/ironsource/F6;->a(Landroid/app/Activity;Lcom/ironsource/F6$a;)V

    return-void
.end method

.method public a(Lcom/ironsource/F6;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    iget-object v0, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/ironsource/N6;->b:Lcom/ironsource/F6;

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 17
    invoke-direct {p0}, Lcom/ironsource/N6;->a()V

    :cond_1
    return-void
.end method

.method public a(Lcom/ironsource/F6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    const-string p2, "adUnit"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object p2, p0, Lcom/ironsource/N6;->b:Lcom/ironsource/F6;

    .line 9
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 10
    iget-object p1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    const-string p2, "show failed when loaded"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    const-string p2, "progressive show failed while current ad is loaded"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object p2, p0, Lcom/ironsource/N6;->b:Lcom/ironsource/F6;

    .line 5
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 6
    iget-object p1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    const-string p2, "show success when loaded"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    const-string p2, "progressive show success while current ad is loaded"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/F6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    const-string p2, "adUnit"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object p2, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    .line 4
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    const-string p2, "load failed after current ad is loaded"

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
    iget-object p2, p0, Lcom/ironsource/N6;->b:Lcom/ironsource/F6;

    invoke-static {p2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    const-string p2, "load success after current ad is loaded"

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

    iget-object v0, p0, Lcom/ironsource/N6;->b:Lcom/ironsource/F6;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    invoke-virtual {p1}, Lcom/ironsource/L6;->d()Lcom/ironsource/J6;

    move-result-object p1

    invoke-interface {p1, p2}, Lcom/ironsource/J6;->onAdInfoChanged(LoN0;)V

    :cond_0
    return-void
.end method

.method public loadAd()V
    .locals 3

    iget-boolean v0, p0, Lcom/ironsource/N6;->d:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    const-string v1, "load called while current ad is loaded"

    invoke-virtual {v0, v1}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ironsource/N6;->d:Z

    iget-object v0, p0, Lcom/ironsource/N6;->b:Lcom/ironsource/F6;

    invoke-virtual {v0}, Lcom/ironsource/F6;->e()LoN0;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    invoke-virtual {v1}, Lcom/ironsource/L6;->d()Lcom/ironsource/J6;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/ironsource/J6;->b(LoN0;)V

    iget-object v0, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0}, Lcom/ironsource/L6;->b()Lcom/ironsource/G6;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    invoke-virtual {v1}, Lcom/ironsource/L6;->c()Lcom/ironsource/I6;

    move-result-object v1

    const/4 v2, 0x0

    invoke-interface {v0, v2, v1}, Lcom/ironsource/G6;->a(ZLcom/ironsource/I6;)Lcom/ironsource/F6;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/N6;->c:Lcom/ironsource/F6;

    iget-object v1, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0, v1}, Lcom/ironsource/F6;->a(Lcom/ironsource/F6$b;)V

    :cond_1
    return-void

    :cond_2
    iget-object v0, p0, Lcom/ironsource/N6;->a:Lcom/ironsource/L6;

    const-string v1, "current ad is loaded without ad info"

    invoke-virtual {v0, v1}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method
