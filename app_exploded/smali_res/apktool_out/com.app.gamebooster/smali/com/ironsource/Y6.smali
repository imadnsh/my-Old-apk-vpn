.class public final Lcom/ironsource/Y6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/K6;
.implements Lcom/ironsource/F6$b;
.implements Lcom/ironsource/F6$a;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/x0;

.field private final b:Lcom/ironsource/K6$a;

.field private final c:Lcom/ironsource/G6;

.field private final d:Lcom/ironsource/I6;

.field private final e:Lcom/ironsource/J6;

.field private f:Lcom/ironsource/F6;


# direct methods
.method public constructor <init>(Lcom/ironsource/x0;Lcom/ironsource/K6$a;Lcom/ironsource/G6;Lcom/ironsource/I6;Lcom/ironsource/J6;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fullscreenAdUnitFactory"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fullscreenAdUnitListener"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Y6;->a:Lcom/ironsource/x0;

    iput-object p2, p0, Lcom/ironsource/Y6;->b:Lcom/ironsource/K6$a;

    iput-object p3, p0, Lcom/ironsource/Y6;->c:Lcom/ironsource/G6;

    iput-object p4, p0, Lcom/ironsource/Y6;->d:Lcom/ironsource/I6;

    iput-object p5, p0, Lcom/ironsource/Y6;->e:Lcom/ironsource/J6;

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/x0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Y6;->a:Lcom/ironsource/x0;

    return-object v0
.end method

.method public a(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/Y6;->f:Lcom/ironsource/F6;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p0}, Lcom/ironsource/F6;->a(Landroid/app/Activity;Lcom/ironsource/F6$a;)V

    :cond_0
    return-void
.end method

.method public a(Lcom/ironsource/F6;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/ironsource/Y6;->f:Lcom/ironsource/F6;

    .line 4
    iget-object p1, p0, Lcom/ironsource/Y6;->e:Lcom/ironsource/J6;

    invoke-interface {p1}, Lcom/ironsource/J6;->a()V

    return-void
.end method

.method public a(Lcom/ironsource/F6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Lcom/ironsource/Y6;->e:Lcom/ironsource/J6;

    invoke-interface {p1, p2}, Lcom/ironsource/J6;->c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public a(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "adInfo"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object p1, p0, Lcom/ironsource/Y6;->e:Lcom/ironsource/J6;

    invoke-interface {p1, p2}, Lcom/ironsource/J6;->a(LoN0;)V

    return-void
.end method

.method public final b()Lcom/ironsource/K6$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Y6;->b:Lcom/ironsource/K6$a;

    return-object v0
.end method

.method public b(Lcom/ironsource/F6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/ironsource/Y6;->e:Lcom/ironsource/J6;

    invoke-interface {p1, p2}, Lcom/ironsource/J6;->b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public b(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "adInfo"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/ironsource/Y6;->e:Lcom/ironsource/J6;

    invoke-interface {p1, p2}, Lcom/ironsource/J6;->b(LoN0;)V

    return-void
.end method

.method public c(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "adInfo"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/Y6;->e:Lcom/ironsource/J6;

    invoke-interface {p1, p2}, Lcom/ironsource/J6;->onAdInfoChanged(LoN0;)V

    return-void
.end method

.method public loadAd()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/Y6;->c:Lcom/ironsource/G6;

    iget-object v1, p0, Lcom/ironsource/Y6;->d:Lcom/ironsource/I6;

    const/4 v2, 0x1

    invoke-interface {v0, v2, v1}, Lcom/ironsource/G6;->a(ZLcom/ironsource/I6;)Lcom/ironsource/F6;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/ironsource/F6;->a(Lcom/ironsource/F6$b;)V

    iput-object v0, p0, Lcom/ironsource/Y6;->f:Lcom/ironsource/F6;

    return-void
.end method
