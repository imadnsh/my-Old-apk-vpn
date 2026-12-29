.class public final LXt0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LPt0;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:LYs0;


# direct methods
.method public constructor <init>(LPt0;Ljava/lang/String;LYs0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPt0;",
            "Ljava/lang/String;",
            "LYs0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LXt0;->g:LPt0;

    iput-object p2, p0, LXt0;->h:Ljava/lang/String;

    iput-object p3, p0, LXt0;->i:LYs0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, LXt0;

    iget-object v1, p0, LXt0;->h:Ljava/lang/String;

    iget-object v2, p0, LXt0;->i:LYs0;

    iget-object v3, p0, LXt0;->g:LPt0;

    invoke-direct {v0, v3, v1, v2, p1}, LXt0;-><init>(LPt0;Ljava/lang/String;LYs0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LXt0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LXt0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LXt0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LXt0;->f:I

    iget-object v2, p0, LXt0;->i:LYs0;

    const/4 v3, 0x1

    iget-object v4, p0, LXt0;->g:LPt0;

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, v4, LPt0;->l:LBm0;

    iget-object v1, v4, LPt0;->d:LpD;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v6

    iget-object v1, v4, LPt0;->g:Lip0;

    check-cast v1, Lw22;

    iget-object v1, v1, Lw22;->e:Lq22;

    invoke-virtual {v1}, Lq22;->a()LGo0;

    move-result-object v1

    check-cast v1, Li22;

    invoke-virtual {v1}, Li22;->a()Ljava/lang/String;

    move-result-object v7

    iget-object v8, p0, LXt0;->h:Ljava/lang/String;

    iget-object v9, v2, LYs0;->a:Ljava/lang/String;

    iput v3, p0, LXt0;->f:I

    move-object v5, p1

    check-cast v5, LOs0;

    move-object v10, p0

    invoke-virtual/range {v5 .. v10}, LOs0;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object p1, v4, LPt0;->j:LKm0;

    iget-object v0, v4, LPt0;->z:Ljava/util/LinkedHashSet;

    check-cast p1, Lku0;

    iget-object p1, p1, Lku0;->a:LCo0;

    const-string v1, "PREFS_OS_IMPRESSIONED_IAMS"

    check-cast p1, Llr1;

    invoke-virtual {p1, v1, v0}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    iget-object p1, v4, LPt0;->z:Ljava/util/LinkedHashSet;

    iget-object v0, v2, LYs0;->a:Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
