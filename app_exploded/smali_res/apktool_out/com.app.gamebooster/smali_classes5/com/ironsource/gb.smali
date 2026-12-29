.class public final Lcom/ironsource/gb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/kb;


# instance fields
.field private final a:Lcom/ironsource/fb;


# direct methods
.method public constructor <init>(Lcom/ironsource/fb;)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 1

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    const-string v0, "Received load success before load called"

    invoke-virtual {p1, v0}, Lcom/ironsource/fb;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    invoke-virtual {v0}, Lcom/ironsource/fb;->i()Lcom/ironsource/e3;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Lcom/ironsource/e3;->a(Z)Lcom/ironsource/c3;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    invoke-virtual {v1, v0}, Lcom/ironsource/fb;->a(Lcom/ironsource/c3;)V

    .line 3
    iget-object v1, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    new-instance v2, Lcom/ironsource/jb;

    invoke-direct {v2, v1, v0}, Lcom/ironsource/jb;-><init>(Lcom/ironsource/fb;Lcom/ironsource/c3;)V

    invoke-virtual {v1, v2}, Lcom/ironsource/fb;->a(Lcom/ironsource/kb;)V

    .line 4
    iget-object v1, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    invoke-virtual {v1}, Lcom/ironsource/fb;->g()Lcom/ironsource/T0;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Lcom/ironsource/T0;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    .line 5
    iget-object p1, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    const-string v0, "Received load failed before load called"

    invoke-virtual {p1, v0}, Lcom/ironsource/fb;->a(Ljava/lang/String;)V

    return-void
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    invoke-virtual {v0}, Lcom/ironsource/fb;->k()Lcom/ironsource/c3;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    :cond_0
    iget-object v0, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/ironsource/fb;->a(Lcom/ironsource/c3;)V

    iget-object v0, p0, Lcom/ironsource/gb;->a:Lcom/ironsource/fb;

    new-instance v1, Lcom/ironsource/hb;

    invoke-direct {v1, v0}, Lcom/ironsource/hb;-><init>(Lcom/ironsource/fb;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/fb;->a(Lcom/ironsource/kb;)V

    return-void
.end method
