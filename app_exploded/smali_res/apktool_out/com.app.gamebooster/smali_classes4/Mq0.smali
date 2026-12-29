.class public final LMq0;
.super LnV1;
.source "SourceFile"


# instance fields
.field public final c:LpD;


# direct methods
.method public constructor <init>(LLq0;LYn0;LpD;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "opRepo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, LnV1;-><init>(Lcp0;LYn0;)V

    iput-object p3, p0, LMq0;->c:LpD;

    return-void
.end method


# virtual methods
.method public final g(LQ01;)V
    .locals 1

    check-cast p1, LKq0;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final i(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)LSf1;
    .locals 7

    check-cast p1, LKq0;

    iget-object p2, p0, LMq0;->c:LpD;

    if-eqz p4, :cond_0

    instance-of v0, p4, Ljava/lang/String;

    if-eqz v0, :cond_0

    new-instance v1, LZR1;

    invoke-virtual {p2}, LmV1;->a()LQ01;

    move-result-object p2

    check-cast p2, LoD;

    invoke-virtual {p2}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v4

    move-object v6, p4

    check-cast v6, Ljava/lang/String;

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, LZR1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_0
    move-object v5, p3

    new-instance p3, LRQ;

    invoke-virtual {p2}, LmV1;->a()LQ01;

    move-result-object p2

    check-cast p2, LoD;

    invoke-virtual {p2}, LoD;->getAppId()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p1}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p2, p4, p1, v5}, LRQ;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object p3
.end method
