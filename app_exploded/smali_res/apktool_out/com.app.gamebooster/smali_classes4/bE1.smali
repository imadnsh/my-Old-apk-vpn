.class public final LbE1;
.super Lq01;
.source "SourceFile"


# instance fields
.field public final a:LpD;

.field public final b:Ly22;

.field public final c:Lv42;


# direct methods
.method public constructor <init>(LpD;Ly22;)V
    .locals 1

    const-string v0, "_configModelStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lq01;-><init>()V

    iput-object p1, p0, LbE1;->a:LpD;

    iput-object p2, p0, LbE1;->b:Ly22;

    new-instance p1, LbE1$a;

    invoke-direct {p1, p0}, LbE1$a;-><init>(LbE1;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LbE1;->c:Lv42;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, LbE1;->a:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, LbE1;->c:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lx22;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, LbE1;->a:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    iget-object v1, p0, LbE1;->c:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lx22;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1}, LoD;->L(Ljava/lang/String;)V

    return-void
.end method
