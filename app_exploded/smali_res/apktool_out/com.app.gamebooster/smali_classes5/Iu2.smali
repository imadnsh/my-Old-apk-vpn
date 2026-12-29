.class public final LIu2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lr11;

.field public final synthetic h:Lpv2;

.field public final synthetic i:LYd1;


# direct methods
.method public constructor <init>(Lr11;Lpv2;LYd1;LyF;)V
    .locals 0

    iput-object p1, p0, LIu2;->g:Lr11;

    iput-object p2, p0, LIu2;->h:Lpv2;

    iput-object p3, p0, LIu2;->i:LYd1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LIu2;

    iget-object v0, p0, LIu2;->h:Lpv2;

    iget-object v1, p0, LIu2;->i:LYd1;

    iget-object v2, p0, LIu2;->g:Lr11;

    invoke-direct {p1, v2, v0, v1, p2}, LIu2;-><init>(Lr11;Lpv2;LYd1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LIu2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LIu2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LIu2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LIu2;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LIu2;->g:Lr11;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Lr11;->a:Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    iget-object v4, p0, LIu2;->h:Lpv2;

    if-eqz v3, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, LVD;

    invoke-virtual {v5, v4}, LVD;->b(Lpv2;)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    new-instance p1, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {p1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LVD;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LUD;

    const/4 v6, 0x0

    invoke-direct {v5, v3, v6}, LUD;-><init>(LVD;LyF;)V

    new-instance v3, Lst;

    const/4 v6, -0x2

    sget-object v7, Lcr;->a:Lcr;

    sget-object v8, Lp00;->a:Lp00;

    invoke-direct {v3, v5, v8, v6, v7}, Lst;-><init>(Lkotlin/jvm/functions/Function2;LHG;ILcr;)V

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    const/4 v1, 0x0

    new-array v1, v1, [Ly90;

    invoke-interface {p1, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ly90;

    new-instance v1, LfK;

    const/4 v3, 0x3

    invoke-direct {v1, p1, v3}, LfK;-><init>(Ljava/lang/Object;I)V

    invoke-static {v1}, LC90;->u(Ly90;)Ly90;

    move-result-object p1

    new-instance v1, LQ90;

    iget-object v3, p0, LIu2;->i:LYd1;

    const/16 v5, 0xc

    invoke-direct {v1, v5, v3, v4}, LQ90;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput v2, p0, LIu2;->f:I

    invoke-interface {p1, v1, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
