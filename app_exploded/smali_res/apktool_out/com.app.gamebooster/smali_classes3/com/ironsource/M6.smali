.class public final Lcom/ironsource/M6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Q6;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/L6;


# direct methods
.method public constructor <init>(Lcom/ironsource/L6;)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    return-void
.end method


# virtual methods
.method public a(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    const-string v0, "show called before load success"

    invoke-virtual {p1, v0}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/F6;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    const-string v0, "ad expired before load called"

    invoke-virtual {p1, v0}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/F6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    const-string p2, "adUnit"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object p1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    const-string p2, "ad display failed before load called"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "adInfo"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    const-string p2, "ad display success before load called"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/F6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    const-string p2, "adUnit"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    const-string p2, "load failed before load called"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "adInfo"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    const-string p2, "load success before load called"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public c(Lcom/ironsource/F6;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "adInfo"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    const-string p2, "load success with better ad before load called"

    invoke-virtual {p1, p2}, Lcom/ironsource/L6;->a(Ljava/lang/String;)V

    return-void
.end method

.method public loadAd()V
    .locals 4

    iget-object v0, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0}, Lcom/ironsource/L6;->b()Lcom/ironsource/G6;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    invoke-virtual {v1}, Lcom/ironsource/L6;->c()Lcom/ironsource/I6;

    move-result-object v1

    const/4 v2, 0x1

    invoke-interface {v0, v2, v1}, Lcom/ironsource/G6;->a(ZLcom/ironsource/I6;)Lcom/ironsource/F6;

    move-result-object v0

    new-instance v1, Lcom/ironsource/O6;

    iget-object v3, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    invoke-direct {v1, v3, v0, v2}, Lcom/ironsource/O6;-><init>(Lcom/ironsource/L6;Lcom/ironsource/F6;Z)V

    iget-object v2, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    invoke-virtual {v2, v1}, Lcom/ironsource/L6;->a(Lcom/ironsource/Q6;)V

    iget-object v1, p0, Lcom/ironsource/M6;->a:Lcom/ironsource/L6;

    invoke-virtual {v0, v1}, Lcom/ironsource/F6;->a(Lcom/ironsource/F6$b;)V

    return-void
.end method
