.class public abstract LCc2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/adservices/topics/TopicsManager;


# direct methods
.method public constructor <init>(Landroid/adservices/topics/TopicsManager;)V
    .locals 1

    const-string v0, "mTopicsManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCc2;->a:Landroid/adservices/topics/TopicsManager;

    return-void
.end method

.method public static d(LCc2;Lpg0;LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LCc2;",
            "Lpg0;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, LBc2;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LBc2;

    iget v1, v0, LBc2;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LBc2;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LBc2;

    invoke-direct {v0, p0, p2}, LBc2;-><init>(LCc2;LyF;)V

    :goto_0
    iget-object p2, v0, LBc2;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LBc2;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LBc2;->f:LCc2;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, LCc2;->a(Lpg0;)Landroid/adservices/topics/GetTopicsRequest;

    move-result-object p1

    iput-object p0, v0, LBc2;->f:LCc2;

    iput v3, v0, LBc2;->i:I

    new-instance p2, Lnu;

    invoke-static {v0}, Lbv2;->y(LyF;)LyF;

    move-result-object v0

    invoke-direct {p2, v3, v0}, Lnu;-><init>(ILyF;)V

    invoke-virtual {p2}, Lnu;->t()V

    iget-object v0, p0, LCc2;->a:Landroid/adservices/topics/TopicsManager;

    new-instance v2, LEh;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, LEh;-><init>(I)V

    new-instance v3, LCF;

    invoke-direct {v3, p2}, LCF;-><init>(Lnu;)V

    invoke-static {v0, p1, v2, v3}, LyX0;->q(Landroid/adservices/topics/TopicsManager;Landroid/adservices/topics/GetTopicsRequest;LEh;Landroid/os/OutcomeReceiver;)V

    invoke-virtual {p2}, Lnu;->s()Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    invoke-static {p2}, LyX0;->d(Ljava/lang/Object;)Landroid/adservices/topics/GetTopicsResponse;

    move-result-object p1

    invoke-virtual {p0, p1}, LCc2;->b(Landroid/adservices/topics/GetTopicsResponse;)Lrg0;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public a(Lpg0;)Landroid/adservices/topics/GetTopicsRequest;
    .locals 1

    const-string v0, "request"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lqg0;->f()Landroid/adservices/topics/GetTopicsRequest$Builder;

    move-result-object p1

    invoke-static {p1}, Lc6;->b(Landroid/adservices/topics/GetTopicsRequest$Builder;)Landroid/adservices/topics/GetTopicsRequest$Builder;

    move-result-object p1

    invoke-static {p1}, Lc6;->d(Landroid/adservices/topics/GetTopicsRequest$Builder;)Landroid/adservices/topics/GetTopicsRequest;

    move-result-object p1

    const-string v0, "Builder()\n            .s\u2026ame)\n            .build()"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public b(Landroid/adservices/topics/GetTopicsResponse;)Lrg0;
    .locals 8

    const-string v0, "response"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {p1}, Lqg0;->l(Landroid/adservices/topics/GetTopicsResponse;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lqg0;->g(Ljava/lang/Object;)Landroid/adservices/topics/Topic;

    move-result-object v1

    new-instance v2, Lxc2;

    invoke-static {v1}, Lqg0;->e(Landroid/adservices/topics/Topic;)J

    move-result-wide v3

    invoke-static {v1}, Lqg0;->s(Landroid/adservices/topics/Topic;)J

    move-result-wide v5

    invoke-static {v1}, Lqg0;->b(Landroid/adservices/topics/Topic;)I

    move-result v7

    invoke-direct/range {v2 .. v7}, Lxc2;-><init>(JJI)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p1, Lrg0;

    invoke-direct {p1, v0}, Lrg0;-><init>(Ljava/util/List;)V

    return-object p1
.end method

.method public c(Lpg0;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpg0;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, LCc2;->d(LCc2;Lpg0;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
