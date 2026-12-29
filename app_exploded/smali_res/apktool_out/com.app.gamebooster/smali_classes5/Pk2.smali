.class public final LPk2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;
.implements LZo0;


# instance fields
.field public final a:LWl0;

.field public final b:Lbp0;

.field public final c:LYn0;

.field public final d:LpD;

.field public final e:LLq0;


# direct methods
.method public constructor <init>(LWl0;Lbp0;LYn0;LpD;LLq0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_sessionService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_operationRepo"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPk2;->a:LWl0;

    iput-object p2, p0, LPk2;->b:Lbp0;

    iput-object p3, p0, LPk2;->c:LYn0;

    iput-object p4, p0, LPk2;->d:LpD;

    iput-object p5, p0, LPk2;->e:LLq0;

    return-void
.end method


# virtual methods
.method public final e(J)V
    .locals 0

    return-void
.end method

.method public final f()V
    .locals 0

    return-void
.end method

.method public final q()V
    .locals 4

    sget-object v0, Ljm0;->a:Ljm0;

    iget-object v1, p0, LPk2;->e:LLq0;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v2

    check-cast v2, LKq0;

    invoke-virtual {v2}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LPk2;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v0}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LXF1;

    iget-object v2, p0, LPk2;->d:LpD;

    invoke-virtual {v2}, LmV1;->a()LQ01;

    move-result-object v2

    check-cast v2, LoD;

    invoke-virtual {v2}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LKq0;

    invoke-virtual {v3}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LKq0;

    invoke-virtual {v1}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, LXF1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, LPk2;->c:LYn0;

    invoke-static {v1, v0}, LH02;->u(LYn0;LSf1;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final start()V
    .locals 1

    iget-object v0, p0, LPk2;->b:Lbp0;

    check-cast v0, LHR1;

    invoke-virtual {v0, p0}, LHR1;->i(Ljava/lang/Object;)V

    return-void
.end method
