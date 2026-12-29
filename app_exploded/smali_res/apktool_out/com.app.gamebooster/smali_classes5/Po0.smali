.class public final LPo0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LPo0;

.field public static final b:Ljava/util/List;

.field public static final c:LO5;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LPo0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LPo0;->a:LPo0;

    const-string v0, "2001:4860:4860::8888"

    const-string v1, "2001:4860:4860::8844"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const-string v1, "2606:4700:4700::1111"

    const-string v2, "2606:4700:4700::1001"

    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/util/List;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x1

    aput-object v1, v2, v0

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LPo0;->b:Ljava/util/List;

    new-instance v0, LO5;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LO5;-><init>(I)V

    sput-object v0, LPo0;->c:LO5;

    return-void
.end method

.method public static b(Lcom/facebook/react/bridge/ReactApplicationContext;LO51;)Ljava/lang/Object;
    .locals 3

    invoke-static {p0}, LU51;->M(Landroid/content/Context;)Landroid/net/Network;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p0

    :cond_0
    const-string v1, "connectivity"

    invoke-virtual {p0, v1}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/ConnectivityManager;

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0, v0}, Landroid/net/ConnectivityManager;->getLinkProperties(Landroid/net/Network;)Landroid/net/LinkProperties;

    move-result-object p0

    if-eqz p0, :cond_5

    invoke-virtual {p0}, Landroid/net/LinkProperties;->getLinkAddresses()Ljava/util/List;

    move-result-object p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    check-cast p0, Ljava/lang/Iterable;

    instance-of v1, p0, Ljava/util/Collection;

    if-eqz v1, :cond_3

    move-object v1, p0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/LinkAddress;

    invoke-virtual {v1}, Landroid/net/LinkAddress;->getAddress()Ljava/net/InetAddress;

    move-result-object v2

    instance-of v2, v2, Ljava/net/Inet6Address;

    if-eqz v2, :cond_4

    invoke-virtual {v1}, Landroid/net/LinkAddress;->getAddress()Ljava/net/InetAddress;

    move-result-object v1

    invoke-virtual {v1}, Ljava/net/InetAddress;->isLinkLocalAddress()Z

    move-result v1

    if-nez v1, :cond_4

    new-instance p0, LMo0;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, LMo0;-><init>(Landroid/net/Network;LyF;)V

    new-instance v0, LB90;

    invoke-interface {p1}, LyF;->getContext()LHG;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, v1, p1, v2}, LB90;-><init>(LHG;LyF;I)V

    invoke-static {v0, v2, v0, p0}, LeM;->o0(LtM1;ZLtM1;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0

    :cond_5
    :goto_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p0
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;LAF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p2, LJo0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LJo0;

    iget v1, v0, LJo0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LJo0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LJo0;

    invoke-direct {v0, p0, p2}, LJo0;-><init>(LPo0;LAF;)V

    :goto_0
    iget-object p2, v0, LJo0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LJo0;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LJo0;->f:Ljava/util/List;

    check-cast p1, Ljava/util/List;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p1}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    :goto_1
    move-object p2, p1

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_7

    new-instance v5, LhP1;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object p2

    invoke-direct {v5, p2}, LhP1;-><init>(LHG;)V

    move-object p2, p1

    check-cast p2, Ljava/lang/Iterable;

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LuQ;

    invoke-interface {v2}, LuQ;->H()LTs;

    move-result-object v4

    new-instance v10, LKo0;

    const/4 v6, 0x0

    invoke-direct {v10, v2, v6}, LKo0;-><init>(LuQ;LyF;)V

    move-object v2, v4

    new-instance v4, LfP1;

    iget-object v6, v2, LTs;->b:Ljava/lang/Object;

    iget-object v7, v2, LTs;->c:Ljava/lang/Object;

    check-cast v7, LHe0;

    iget-object v8, v2, LTs;->d:Ljava/lang/Object;

    check-cast v8, LHe0;

    iget-object v2, v2, LTs;->e:Ljava/lang/Object;

    move-object v11, v2

    check-cast v11, LHe0;

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v11}, LfP1;-><init>(LhP1;Ljava/lang/Object;LHe0;LHe0;LpV;LP32;LHe0;)V

    const/4 v2, 0x0

    invoke-virtual {v5, v4, v2}, LhP1;->f(LfP1;Z)V

    goto :goto_2

    :cond_3
    move-object p2, p1

    check-cast p2, Ljava/util/List;

    iput-object p2, v0, LJo0;->f:Ljava/util/List;

    iput v3, v0, LJo0;->i:I

    sget-object p2, LhP1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {p2, v5}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    instance-of p2, p2, LfP1;

    if-eqz p2, :cond_4

    invoke-virtual {v5, v0}, LhP1;->c(LAF;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_3

    :cond_4
    invoke-virtual {v5, v0}, LhP1;->d(LAF;)Ljava/lang/Object;

    move-result-object p2

    :goto_3
    if-ne p2, v1, :cond_5

    return-object v1

    :cond_5
    :goto_4
    check-cast p2, Lkotlin/Pair;

    iget-object v2, p2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, LuQ;

    iget-object p2, p2, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_6

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_6
    invoke-interface {p1, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_7
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method

.method public final c(Ljava/lang/String;Landroid/net/Network;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, LNo0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LNo0;

    iget v1, v0, LNo0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LNo0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LNo0;

    invoke-direct {v0, p0, p3}, LNo0;-><init>(LPo0;LAF;)V

    :goto_0
    iget-object p3, v0, LNo0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LNo0;->h:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object p3

    invoke-static {p3}, Luh0;->v(LHG;)V

    :try_start_1
    sget-object p3, LPo0;->c:LO5;

    iput v4, v0, LNo0;->h:I

    const/4 v2, 0x2

    invoke-static {p3, p1, p2, v0, v2}, LO5;->v(LO5;Ljava/lang/String;Landroid/net/Network;LAF;I)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p1

    const-wide/16 v0, 0x0

    cmpl-double p3, p1, v0

    if-lez p3, :cond_4

    invoke-static {p1, p2}, Ljava/lang/Math;->abs(D)D

    move-result-wide p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    const-wide v0, 0x7fefffffffffffffL    # Double.MAX_VALUE

    cmpg-double p1, p1, v0

    if-gtz p1, :cond_4

    move v3, v4

    :catch_1
    :cond_4
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :goto_2
    throw p1
.end method

.method public final d(Ljava/util/List;Landroid/net/Network;ILAF;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p4, LOo0;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LOo0;

    iget v1, v0, LOo0;->q:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LOo0;->q:I

    goto :goto_0

    :cond_0
    new-instance v0, LOo0;

    invoke-direct {v0, p0, p4}, LOo0;-><init>(LPo0;LAF;)V

    :goto_0
    iget-object p4, v0, LOo0;->o:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LOo0;->q:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget p1, v0, LOo0;->n:I

    iget p2, v0, LOo0;->m:I

    iget p3, v0, LOo0;->l:I

    iget v2, v0, LOo0;->k:I

    iget v5, v0, LOo0;->j:I

    iget v6, v0, LOo0;->i:I

    iget-object v7, v0, LOo0;->h:Ljava/util/Iterator;

    iget-object v8, v0, LOo0;->g:Landroid/net/Network;

    iget-object v9, v0, LOo0;->f:Ljava/util/List;

    check-cast v9, Ljava/util/List;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    add-int/lit8 p4, p3, 0x1

    move v2, v4

    :goto_1
    if-ge v2, p4, :cond_8

    move-object v5, p1

    check-cast v5, Ljava/lang/Iterable;

    instance-of v6, v5, Ljava/util/Collection;

    if-eqz v6, :cond_3

    move-object v6, v5

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_3

    :goto_2
    move v5, v4

    goto :goto_4

    :cond_3
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move-object v9, p1

    move-object v8, p2

    move v6, p3

    move p3, v2

    move p1, v4

    move p2, p1

    move-object v7, v5

    move v5, p4

    :cond_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_6

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    move-object v10, v9

    check-cast v10, Ljava/util/List;

    iput-object v10, v0, LOo0;->f:Ljava/util/List;

    iput-object v8, v0, LOo0;->g:Landroid/net/Network;

    iput-object v7, v0, LOo0;->h:Ljava/util/Iterator;

    iput v6, v0, LOo0;->i:I

    iput v5, v0, LOo0;->j:I

    iput v2, v0, LOo0;->k:I

    iput p3, v0, LOo0;->l:I

    iput p2, v0, LOo0;->m:I

    iput p1, v0, LOo0;->n:I

    iput v3, v0, LOo0;->q:I

    sget-object v10, LPo0;->a:LPo0;

    invoke-virtual {v10, p4, v8, v0}, LPo0;->c(Ljava/lang/String;Landroid/net/Network;LAF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_5

    return-object v1

    :cond_5
    :goto_3
    check-cast p4, Ljava/lang/Boolean;

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    if-eqz p4, :cond_4

    move p4, v5

    move p3, v6

    move-object p2, v8

    move-object p1, v9

    move v5, v3

    goto :goto_4

    :cond_6
    move p4, v5

    move p3, v6

    move-object p2, v8

    move-object p1, v9

    goto :goto_2

    :goto_4
    if-eqz v5, :cond_7

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_7
    add-int/2addr v2, v3

    goto :goto_1

    :cond_8
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method
