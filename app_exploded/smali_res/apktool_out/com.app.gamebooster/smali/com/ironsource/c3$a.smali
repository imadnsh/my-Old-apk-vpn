.class final Lcom/ironsource/c3$a;
.super Lcom/ironsource/y0$a;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/U2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/c3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field final synthetic b:Lcom/ironsource/c3;


# direct methods
.method public constructor <init>(Lcom/ironsource/c3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ironsource/c3$a;->b:Lcom/ironsource/c3;

    invoke-direct {p0, p1}, Lcom/ironsource/y0$a;-><init>(Lcom/ironsource/y0;)V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/S2;)V
    .locals 2

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/c3$a;->b:Lcom/ironsource/c3;

    invoke-virtual {p1}, Lcom/ironsource/A;->q()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lcom/ironsource/y0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/c3$a;->b:Lcom/ironsource/c3;

    invoke-static {p1}, Lcom/ironsource/c3;->b(Lcom/ironsource/c3;)Ljava/lang/ref/WeakReference;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/f3;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/ironsource/f3;->g()LTi2;

    :cond_0
    return-void
.end method

.method public b(Lcom/ironsource/A;)V
    .locals 1

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-super {p0, p1}, Lcom/ironsource/y0$a;->b(Lcom/ironsource/A;)V

    .line 2
    invoke-virtual {p1}, Lcom/ironsource/A;->e()LoN0;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/ironsource/c3$a;->b:Lcom/ironsource/c3;

    invoke-static {v0}, Lcom/ironsource/c3;->a(Lcom/ironsource/c3;)Lcom/ironsource/p9;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/p9;->a(LoN0;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/c3$a;->b:Lcom/ironsource/c3;

    invoke-virtual {v0}, Lcom/ironsource/y0;->i()Lcom/ironsource/H0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/ironsource/H0;->a(LoN0;)V

    :cond_0
    return-void
.end method

.method public b(Lcom/ironsource/S2;)V
    .locals 2

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/c3$a;->b:Lcom/ironsource/c3;

    invoke-virtual {p1}, Lcom/ironsource/A;->q()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lcom/ironsource/y0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Lcom/ironsource/c3$a;->b:Lcom/ironsource/c3;

    invoke-static {p1}, Lcom/ironsource/c3;->b(Lcom/ironsource/c3;)Ljava/lang/ref/WeakReference;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/f3;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/ironsource/f3;->j()LTi2;

    :cond_0
    return-void
.end method

.method public c(Lcom/ironsource/S2;)V
    .locals 2

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/c3$a;->b:Lcom/ironsource/c3;

    invoke-virtual {p1}, Lcom/ironsource/A;->q()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lcom/ironsource/y0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/c3$a;->b:Lcom/ironsource/c3;

    invoke-static {p1}, Lcom/ironsource/c3;->b(Lcom/ironsource/c3;)Ljava/lang/ref/WeakReference;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/f3;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/ironsource/f3;->h()LTi2;

    :cond_0
    return-void
.end method
