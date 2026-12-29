.class public Lcom/ironsource/y0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/y0;


# direct methods
.method public constructor <init>(Lcom/ironsource/y0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/A;)V
    .locals 1

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-static {p1}, Lcom/ironsource/y0;->a(Lcom/ironsource/y0;)Lcom/ironsource/P5;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-virtual {v0}, Lcom/ironsource/y0;->h()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/N;->a(Ljava/lang/String;)V

    .line 7
    iget-object p1, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-static {p1}, Lcom/ironsource/y0;->b(Lcom/ironsource/y0;)Ljava/lang/ref/WeakReference;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/R0;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/ironsource/R0;->e()V

    :cond_0
    return-void
.end method

.method public a(Lcom/ironsource/A;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 4

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-virtual {p1}, Lcom/ironsource/A;->q()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lcom/ironsource/y0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-static {p1}, Lcom/ironsource/y0;->a(Lcom/ironsource/y0;)Lcom/ironsource/P5;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-virtual {v0}, Lcom/ironsource/y0;->h()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorCode()I

    move-result v1

    invoke-virtual {p2}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    .line 4
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/ironsource/N;->a(Ljava/lang/String;ILjava/lang/String;Lcom/ironsource/fe;)V

    .line 5
    iget-object p1, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-virtual {p1}, Lcom/ironsource/y0;->i()Lcom/ironsource/H0;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1, p2}, Lcom/ironsource/H0;->c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    :cond_0
    return-void
.end method

.method public b(Lcom/ironsource/A;)V
    .locals 3

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-virtual {p1}, Lcom/ironsource/A;->q()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/y0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-virtual {v0}, Lcom/ironsource/y0;->k()Lcom/ironsource/Yg;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/Yg;->g(Lcom/ironsource/A;)V

    iget-object p1, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-static {p1}, Lcom/ironsource/y0;->a(Lcom/ironsource/y0;)Lcom/ironsource/P5;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-virtual {v0}, Lcom/ironsource/y0;->h()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/N;->g(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-virtual {p1}, Lcom/ironsource/y0;->f()Lcom/ironsource/b1;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/b1;->l()Lcom/ironsource/c9$a;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/y0$a;->a:Lcom/ironsource/y0;

    invoke-virtual {v0}, Lcom/ironsource/y0;->e()Lcom/ironsource/F0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/ironsource/c9$a;->b(Lcom/ironsource/mediationsdk/IronSource$a;)V

    return-void
.end method
