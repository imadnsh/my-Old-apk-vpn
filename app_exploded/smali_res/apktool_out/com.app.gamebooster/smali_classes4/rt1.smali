.class public final Lrt1;
.super LnV1;
.source "SourceFile"


# instance fields
.field public final c:LpD;

.field public final d:LLq0;


# direct methods
.method public constructor <init>(Lqt1;LYn0;LpD;LLq0;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "opRepo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, LnV1;-><init>(Lcp0;LYn0;)V

    iput-object p3, p0, Lrt1;->c:LpD;

    iput-object p4, p0, Lrt1;->d:LLq0;

    return-void
.end method


# virtual methods
.method public final g(LQ01;)V
    .locals 1

    check-cast p1, Lpt1;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final i(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)LSf1;
    .locals 8

    check-cast p1, Lpt1;

    const-string v0, "locationTimestamp"

    const/4 v1, 0x0

    invoke-static {p2, v0, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "locationBackground"

    invoke-static {p2, v0, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "locationType"

    invoke-static {p2, v0, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "locationAccuracy"

    invoke-static {p2, v0, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lrt1;->d:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LKq0;

    invoke-virtual {v0}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v5

    const-string v0, "tags"

    invoke-static {p2, v0, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p2

    iget-object v0, p0, Lrt1;->c:LpD;

    if-eqz p2, :cond_2

    if-eqz p4, :cond_1

    instance-of p2, p4, Ljava/lang/String;

    if-eqz p2, :cond_1

    new-instance v2, LgS1;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object p2

    check-cast p2, LoD;

    invoke-virtual {p2}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lpt1;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    move-object v7, p4

    check-cast v7, Ljava/lang/String;

    move-object v6, p3

    invoke-direct/range {v2 .. v7}, LgS1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v2

    :cond_1
    move-object v6, p3

    new-instance p2, LWQ;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object p3

    check-cast p3, LoD;

    invoke-virtual {p3}, LoD;->getAppId()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Lpt1;->getOnesignalId()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p3, p1, v5, v6}, LWQ;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object p2

    :cond_2
    move-object v6, p3

    new-instance v2, LdS1;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object p2

    check-cast p2, LoD;

    invoke-virtual {p2}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lpt1;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    move-object v7, p4

    invoke-direct/range {v2 .. v7}, LdS1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-object v2

    :cond_3
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method
