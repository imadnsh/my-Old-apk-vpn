.class public final LAK;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTJ;


# instance fields
.field public final a:Lq70;

.field public final b:LZG;

.field public final c:LSG;

.field public final d:LfK;

.field public final e:Lj41;

.field public f:I

.field public g:LzZ1;

.field public final h:LQ71;

.field public final i:LTs;

.field public final j:Lv42;

.field public final k:Lv42;

.field public final l:LRQ1;


# direct methods
.method public constructor <init>(Lq70;Ljava/util/List;LZG;LSG;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAK;->a:Lq70;

    iput-object p3, p0, LAK;->b:LZG;

    iput-object p4, p0, LAK;->c:LSG;

    new-instance p1, LgK;

    const/4 p3, 0x0

    invoke-direct {p1, p0, p3}, LgK;-><init>(LAK;LyF;)V

    new-instance v0, LfK;

    invoke-direct {v0, p1}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    iput-object v0, p0, LAK;->d:LfK;

    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    iput-object p1, p0, LAK;->e:Lj41;

    new-instance p1, LQ71;

    const/16 v0, 0xa

    invoke-direct {p1, v0}, LQ71;-><init>(I)V

    iput-object p1, p0, LAK;->h:LQ71;

    new-instance p1, LTs;

    invoke-direct {p1, p0, p2}, LTs;-><init>(LAK;Ljava/util/List;)V

    iput-object p1, p0, LAK;->i:LTs;

    new-instance p1, LYJ;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LYJ;-><init>(LAK;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LAK;->j:Lv42;

    new-instance p1, LYJ;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LYJ;-><init>(LAK;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LAK;->k:Lv42;

    new-instance p1, LRQ1;

    new-instance p2, Lt7;

    const/16 v0, 0xf

    invoke-direct {p2, p0, v0}, Lt7;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LxK;

    invoke-direct {v0, p0, p3}, LxK;-><init>(LAK;LyF;)V

    invoke-direct {p1, p4, p2, v0}, LRQ1;-><init>(LSG;Lt7;LxK;)V

    iput-object p1, p0, LAK;->l:LRQ1;

    return-void
.end method

.method public static final b(LAK;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p1, LhK;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LhK;

    iget v1, v0, LhK;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LhK;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LhK;

    invoke-direct {v0, p0, p1}, LhK;-><init>(LAK;LAF;)V

    :goto_0
    iget-object p1, v0, LhK;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LhK;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LhK;->g:Lj41;

    iget-object v0, v0, LhK;->f:LAK;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, p0

    move-object p0, v0

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LAK;->e:Lj41;

    iput-object p0, v0, LhK;->f:LAK;

    iput-object p1, v0, LhK;->g:Lj41;

    iput v3, v0, LhK;->j:I

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 v0, 0x0

    :try_start_0
    iget v1, p0, LAK;->f:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, LAK;->f:I

    if-nez v1, :cond_5

    iget-object v1, p0, LAK;->g:LzZ1;

    if-eqz v1, :cond_4

    invoke-virtual {v1, v0}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    goto :goto_2

    :catchall_0
    move-exception p0

    goto :goto_3

    :cond_4
    :goto_2
    iput-object v0, p0, LAK;->g:LzZ1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_5
    invoke-virtual {p1, v0}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0

    :goto_3
    invoke-virtual {p1, v0}, Lj41;->g(Ljava/lang/Object;)V

    throw p0
.end method

.method public static final c(LAK;LUZ0;LAF;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p2, LjK;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LjK;

    iget v1, v0, LjK;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LjK;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LjK;

    invoke-direct {v0, p0, p2}, LjK;-><init>(LAK;LAF;)V

    :goto_0
    iget-object p2, v0, LjK;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LjK;->k:I

    const/4 v3, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, LjK;->f:Ljava/lang/Object;

    check-cast p0, LPA;

    :goto_1
    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_8

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, LjK;->h:LQA;

    iget-object p1, v0, LjK;->g:LAK;

    iget-object v2, v0, LjK;->f:Ljava/lang/Object;

    check-cast v2, LUZ0;

    :try_start_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object p2, p0

    move-object p0, p1

    move-object p1, v2

    goto :goto_5

    :cond_3
    iget-object p0, v0, LjK;->f:Ljava/lang/Object;

    check-cast p0, LPA;

    goto :goto_1

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p1, LUZ0;->b:LQA;

    :try_start_2
    iget-object v2, p0, LAK;->h:LQ71;

    invoke-virtual {v2}, LQ71;->v()Lb02;

    move-result-object v2

    instance-of v7, v2, LtJ;

    if-eqz v7, :cond_6

    iget-object v2, p1, LUZ0;->a:Lkotlin/jvm/functions/Function2;

    iget-object p1, p1, LUZ0;->d:LHG;

    iput-object p2, v0, LjK;->f:Ljava/lang/Object;

    iput v6, v0, LjK;->k:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-virtual {p0}, LAK;->g()LVU1;

    move-result-object v4

    new-instance v5, LvK;

    invoke-direct {v5, p0, p1, v2, v3}, LvK;-><init>(LAK;LHG;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-virtual {v4, v5, v0}, LVU1;->b(Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-ne p0, v1, :cond_5

    goto :goto_6

    :cond_5
    move-object v8, p2

    move-object p2, p0

    move-object p0, v8

    goto :goto_8

    :goto_2
    move-object p1, p0

    goto :goto_3

    :catchall_1
    move-exception p0

    goto :goto_2

    :goto_3
    move-object p0, p2

    goto :goto_7

    :catchall_2
    move-exception p1

    goto :goto_3

    :cond_6
    :try_start_4
    instance-of v7, v2, LdD1;

    if-eqz v7, :cond_7

    goto :goto_4

    :cond_7
    instance-of v6, v2, LGi2;

    :goto_4
    if-eqz v6, :cond_a

    iget-object v6, p1, LUZ0;->c:Lb02;

    if-ne v2, v6, :cond_9

    iput-object p1, v0, LjK;->f:Ljava/lang/Object;

    iput-object p0, v0, LjK;->g:LAK;

    iput-object p2, v0, LjK;->h:LQA;

    iput v5, v0, LjK;->k:I

    invoke-virtual {p0, v0}, LAK;->h(LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_8

    goto :goto_6

    :cond_8
    :goto_5
    iget-object v2, p1, LUZ0;->a:Lkotlin/jvm/functions/Function2;

    iget-object p1, p1, LUZ0;->d:LHG;

    iput-object p2, v0, LjK;->f:Ljava/lang/Object;

    iput-object v3, v0, LjK;->g:LAK;

    iput-object v3, v0, LjK;->h:LQA;

    iput v4, v0, LjK;->k:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    invoke-virtual {p0}, LAK;->g()LVU1;

    move-result-object v4

    new-instance v5, LvK;

    invoke-direct {v5, p0, p1, v2, v3}, LvK;-><init>(LAK;LHG;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-virtual {v4, v5, v0}, LVU1;->b(Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    if-ne p0, v1, :cond_5

    :goto_6
    return-object v1

    :catchall_3
    move-exception p0

    goto :goto_2

    :cond_9
    :try_start_6
    const-string p0, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>"

    invoke-static {v2, p0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LdD1;

    iget-object p0, v2, LdD1;->b:Ljava/lang/Throwable;

    throw p0

    :cond_a
    instance-of p0, v2, LV70;

    if-eqz p0, :cond_b

    check-cast v2, LV70;

    iget-object p0, v2, LV70;->b:Ljava/lang/Throwable;

    throw p0

    :cond_b
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :goto_7
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    :goto_8
    invoke-static {p2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    check-cast p0, LQA;

    if-nez p1, :cond_c

    invoke-virtual {p0, p2}, LnB0;->T(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_c
    invoke-virtual {p0, p1}, LQA;->g0(Ljava/lang/Throwable;)Z

    :goto_9
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final d(LAK;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p1, LkK;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LkK;

    iget v1, v0, LkK;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LkK;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LkK;

    invoke-direct {v0, p0, p1}, LkK;-><init>(LAK;LAF;)V

    :goto_0
    iget-object p1, v0, LkK;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LkK;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LkK;->g:Lj41;

    iget-object v0, v0, LkK;->f:LAK;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, p0

    move-object p0, v0

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LAK;->e:Lj41;

    iput-object p0, v0, LkK;->f:LAK;

    iput-object p1, v0, LkK;->g:Lj41;

    iput v3, v0, LkK;->j:I

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 v0, 0x0

    :try_start_0
    iget v1, p0, LAK;->f:I

    add-int/2addr v1, v3

    iput v1, p0, LAK;->f:I

    if-ne v1, v3, :cond_4

    iget-object v1, p0, LAK;->c:LSG;

    new-instance v2, LlK;

    invoke-direct {v2, p0, v0}, LlK;-><init>(LAK;LyF;)V

    const/4 v3, 0x3

    invoke-static {v1, v0, v0, v2, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v1

    iput-object v1, p0, LAK;->g:LzZ1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    goto :goto_3

    :cond_4
    :goto_2
    invoke-virtual {p1, v0}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0

    :goto_3
    invoke-virtual {p1, v0}, Lj41;->g(Ljava/lang/Object;)V

    throw p0
.end method

.method public static final e(LAK;ZLyF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p2, LnK;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LnK;

    iget v1, v0, LnK;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LnK;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LnK;

    invoke-direct {v0, p0, p2}, LnK;-><init>(LAK;LyF;)V

    :goto_0
    iget-object p2, v0, LnK;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LnK;->k:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LnK;->f:LAK;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, LnK;->f:LAK;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    iget-boolean p1, v0, LnK;->h:Z

    iget-object p0, v0, LnK;->g:Lb02;

    iget-object v2, v0, LnK;->f:LAK;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LAK;->h:LQ71;

    invoke-virtual {p2}, LQ71;->v()Lb02;

    move-result-object p2

    instance-of v2, p2, LGi2;

    if-nez v2, :cond_c

    invoke-virtual {p0}, LAK;->g()LVU1;

    move-result-object v2

    iput-object p0, v0, LnK;->f:LAK;

    iput-object p2, v0, LnK;->g:Lb02;

    iput-boolean p1, v0, LnK;->h:Z

    iput v5, v0, LnK;->k:I

    invoke-virtual {v2}, LVU1;->a()Ljava/lang/Integer;

    move-result-object v2

    if-ne v2, v1, :cond_5

    goto :goto_4

    :cond_5
    move-object v7, v2

    move-object v2, p0

    move-object p0, p2

    move-object p2, v7

    :goto_1
    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    instance-of v5, p0, LtJ;

    if-eqz v5, :cond_6

    iget v6, p0, Lb02;->a:I

    goto :goto_2

    :cond_6
    const/4 v6, -0x1

    :goto_2
    if-eqz v5, :cond_7

    if-ne p2, v6, :cond_7

    return-object p0

    :cond_7
    const/4 p0, 0x0

    if-eqz p1, :cond_9

    invoke-virtual {v2}, LAK;->g()LVU1;

    move-result-object p1

    new-instance p2, LoK;

    invoke-direct {p2, v2, p0}, LoK;-><init>(LAK;LyF;)V

    iput-object v2, v0, LnK;->f:LAK;

    iput-object p0, v0, LnK;->g:Lb02;

    iput v4, v0, LnK;->k:I

    invoke-virtual {p1, p2, v0}, LVU1;->b(Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_8

    goto :goto_4

    :cond_8
    move-object p0, v2

    :goto_3
    check-cast p2, Lkotlin/Pair;

    goto :goto_6

    :cond_9
    invoke-virtual {v2}, LAK;->g()LVU1;

    move-result-object p1

    new-instance p2, LpK;

    invoke-direct {p2, v2, v6, p0}, LpK;-><init>(LAK;ILyF;)V

    iput-object v2, v0, LnK;->f:LAK;

    iput-object p0, v0, LnK;->g:Lb02;

    iput v3, v0, LnK;->k:I

    invoke-virtual {p1, p2, v0}, LVU1;->c(Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_a

    :goto_4
    return-object v1

    :cond_a
    move-object p0, v2

    :goto_5
    check-cast p2, Lkotlin/Pair;

    :goto_6
    iget-object p1, p2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p1, Lb02;

    iget-object p2, p2, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_b

    iget-object p0, p0, LAK;->h:LQ71;

    invoke-virtual {p0, p1}, LQ71;->K(Lb02;)V

    :cond_b
    return-object p1

    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final f(LAK;ZLAF;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p2, LqK;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LqK;

    iget v1, v0, LqK;->n:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LqK;->n:I

    goto :goto_0

    :cond_0
    new-instance v0, LqK;

    invoke-direct {v0, p0, p2}, LqK;-><init>(LAK;LAF;)V

    :goto_0
    iget-object p2, v0, LqK;->l:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LqK;->n:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    packed-switch v2, :pswitch_data_0

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_0
    iget-object p0, v0, LqK;->h:Ljava/io/Serializable;

    check-cast p0, LWE1;

    iget-object p1, v0, LqK;->g:Ljava/lang/Object;

    check-cast p1, LYE1;

    iget-object v0, v0, LqK;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/datastore/core/CorruptionException;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_9

    :catchall_0
    move-exception p0

    goto/16 :goto_c

    :pswitch_1
    iget-boolean p0, v0, LqK;->j:Z

    iget-object p1, v0, LqK;->i:LYE1;

    iget-object v2, v0, LqK;->h:Ljava/io/Serializable;

    check-cast v2, LYE1;

    iget-object v5, v0, LqK;->g:Ljava/lang/Object;

    check-cast v5, Landroidx/datastore/core/CorruptionException;

    iget-object v6, v0, LqK;->f:Ljava/lang/Object;

    check-cast v6, LAK;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_7

    :pswitch_2
    iget-boolean p1, v0, LqK;->j:Z

    iget-object p0, v0, LqK;->f:Ljava/lang/Object;

    check-cast p0, LAK;

    :try_start_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_5

    :catch_0
    move-exception p2

    goto/16 :goto_6

    :pswitch_3
    iget-boolean p1, v0, LqK;->j:Z

    iget-object p0, v0, LqK;->f:Ljava/lang/Object;

    check-cast p0, LAK;

    :try_start_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_2 .. :try_end_2} :catch_0

    goto/16 :goto_4

    :pswitch_4
    iget p0, v0, LqK;->k:I

    iget-boolean p1, v0, LqK;->j:Z

    iget-object v2, v0, LqK;->g:Ljava/lang/Object;

    iget-object v5, v0, LqK;->f:Ljava/lang/Object;

    check-cast v5, LAK;

    :try_start_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_3
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_3

    :catch_1
    move-exception p2

    move-object p0, v5

    goto/16 :goto_6

    :pswitch_5
    iget-boolean p1, v0, LqK;->j:Z

    iget-object p0, v0, LqK;->f:Ljava/lang/Object;

    check-cast p0, LAK;

    :try_start_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_4
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_1

    :pswitch_6
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    if-eqz p1, :cond_4

    :try_start_5
    iput-object p0, v0, LqK;->f:Ljava/lang/Object;

    iput-boolean p1, v0, LqK;->j:Z

    const/4 p2, 0x1

    iput p2, v0, LqK;->n:I

    invoke-virtual {p0, v0}, LAK;->i(LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_1

    goto/16 :goto_a

    :cond_1
    :goto_1
    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_2

    :cond_2
    move v2, v3

    :goto_2
    invoke-virtual {p0}, LAK;->g()LVU1;

    move-result-object v5

    iput-object p0, v0, LqK;->f:Ljava/lang/Object;

    iput-object p2, v0, LqK;->g:Ljava/lang/Object;

    iput-boolean p1, v0, LqK;->j:Z

    iput v2, v0, LqK;->k:I

    const/4 v6, 0x2

    iput v6, v0, LqK;->n:I

    invoke-virtual {v5}, LVU1;->a()Ljava/lang/Integer;

    move-result-object v5
    :try_end_5
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_5 .. :try_end_5} :catch_0

    if-ne v5, v1, :cond_3

    goto/16 :goto_a

    :cond_3
    move-object v8, v5

    move-object v5, p0

    move p0, v2

    move-object v2, p2

    move-object p2, v8

    :goto_3
    :try_start_6
    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    new-instance v6, LtJ;

    invoke-direct {v6, v2, p0, p2}, LtJ;-><init>(Ljava/lang/Object;II)V
    :try_end_6
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_6 .. :try_end_6} :catch_1

    return-object v6

    :cond_4
    :try_start_7
    invoke-virtual {p0}, LAK;->g()LVU1;

    move-result-object p2

    iput-object p0, v0, LqK;->f:Ljava/lang/Object;

    iput-boolean p1, v0, LqK;->j:Z

    const/4 v2, 0x3

    iput v2, v0, LqK;->n:I

    invoke-virtual {p2}, LVU1;->a()Ljava/lang/Integer;

    move-result-object p2

    if-ne p2, v1, :cond_5

    goto/16 :goto_a

    :cond_5
    :goto_4
    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0}, LAK;->g()LVU1;

    move-result-object v2

    new-instance v5, LrK;

    invoke-direct {v5, p0, p2, v4}, LrK;-><init>(LAK;ILyF;)V

    iput-object p0, v0, LqK;->f:Ljava/lang/Object;

    iput-boolean p1, v0, LqK;->j:Z

    const/4 p2, 0x4

    iput p2, v0, LqK;->n:I

    invoke-virtual {v2, v5, v0}, LVU1;->c(Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_6

    goto/16 :goto_a

    :cond_6
    :goto_5
    check-cast p2, LtJ;
    :try_end_7
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_7 .. :try_end_7} :catch_0

    return-object p2

    :goto_6
    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iget-object v5, p0, LAK;->b:LZG;

    iput-object p0, v0, LqK;->f:Ljava/lang/Object;

    iput-object p2, v0, LqK;->g:Ljava/lang/Object;

    iput-object v2, v0, LqK;->h:Ljava/io/Serializable;

    iput-object v2, v0, LqK;->i:LYE1;

    iput-boolean p1, v0, LqK;->j:Z

    const/4 v6, 0x5

    iput v6, v0, LqK;->n:I

    invoke-interface {v5, p2}, LZG;->m(Landroidx/datastore/core/CorruptionException;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_7

    goto :goto_a

    :cond_7
    move-object v6, v5

    move-object v5, p2

    move-object p2, v6

    move-object v6, p0

    move p0, p1

    move-object p1, v2

    :goto_7
    iput-object p2, p1, LYE1;->a:Ljava/lang/Object;

    new-instance p1, LWE1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    :try_start_8
    new-instance p2, LsK;

    invoke-direct {p2, v2, v6, p1, v4}, LsK;-><init>(LYE1;LAK;LWE1;LyF;)V

    iput-object v5, v0, LqK;->f:Ljava/lang/Object;

    iput-object v2, v0, LqK;->g:Ljava/lang/Object;

    iput-object p1, v0, LqK;->h:Ljava/io/Serializable;

    iput-object v4, v0, LqK;->i:LYE1;

    const/4 v7, 0x6

    iput v7, v0, LqK;->n:I

    if-eqz p0, :cond_8

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2, v0}, LsK;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    goto :goto_8

    :cond_8
    invoke-virtual {v6}, LAK;->g()LVU1;

    move-result-object p0

    new-instance v6, LiK;

    invoke-direct {v6, p2, v4}, LiK;-><init>(LsK;LyF;)V

    invoke-virtual {p0, v6, v0}, LVU1;->b(Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :goto_8
    if-ne p0, v1, :cond_9

    goto :goto_a

    :cond_9
    move-object p0, p1

    move-object p1, v2

    :goto_9
    new-instance v1, LtJ;

    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    if-eqz p1, :cond_a

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :cond_a
    iget p0, p0, LWE1;->a:I

    invoke-direct {v1, p1, v3, p0}, LtJ;-><init>(Ljava/lang/Object;II)V

    :goto_a
    return-object v1

    :goto_b
    move-object v0, v5

    goto :goto_c

    :catchall_1
    move-exception p0

    goto :goto_b

    :goto_c
    invoke-static {v0, p0}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;
    .locals 3

    invoke-interface {p2}, LyF;->getContext()LHG;

    move-result-object v0

    sget-object v1, LY81;->k:LY81;

    invoke-interface {v0, v1}, LHG;->get(LGG;)LFG;

    move-result-object v0

    check-cast v0, Lsk2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Lsk2;->a(LAK;)V

    :cond_0
    new-instance v1, Lsk2;

    invoke-direct {v1, v0, p0}, Lsk2;-><init>(Lsk2;LAK;)V

    new-instance v0, LwK;

    const/4 v2, 0x0

    invoke-direct {v0, p0, p1, v2}, LwK;-><init>(LAK;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-static {v1, v0, p2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final g()LVU1;
    .locals 1

    iget-object v0, p0, LAK;->k:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVU1;

    return-object v0
.end method

.method public final getData()Ly90;
    .locals 1

    iget-object v0, p0, LAK;->d:LfK;

    return-object v0
.end method

.method public final h(LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, LmK;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LmK;

    iget v1, v0, LmK;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LmK;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LmK;

    invoke-direct {v0, p0, p1}, LmK;-><init>(LAK;LAF;)V

    :goto_0
    iget-object p1, v0, LmK;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LmK;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget v1, v0, LmK;->g:I

    iget-object v0, v0, LmK;->f:LAK;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, LmK;->f:LAK;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {p0}, LAK;->g()LVU1;

    move-result-object p1

    iput-object p0, v0, LmK;->f:LAK;

    iput v4, v0, LmK;->j:I

    invoke-virtual {p1}, LVU1;->a()Ljava/lang/Integer;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, p0

    :goto_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    :try_start_1
    iget-object v4, v2, LAK;->i:LTs;

    iput-object v2, v0, LmK;->f:LAK;

    iput p1, v0, LmK;->g:I

    iput v3, v0, LmK;->j:I

    invoke-virtual {v4, v0}, LTs;->h0(LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_1
    move-exception v0

    move v1, p1

    move-object p1, v0

    move-object v0, v2

    :goto_4
    iget-object v0, v0, LAK;->h:LQ71;

    new-instance v2, LdD1;

    invoke-direct {v2, p1, v1}, LdD1;-><init>(Ljava/lang/Throwable;I)V

    invoke-virtual {v0, v2}, LQ71;->K(Lb02;)V

    throw p1
.end method

.method public final i(LAF;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LAK;->j:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lt70;

    new-instance v1, LcK;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-direct {v1, v3, v2}, LcK;-><init>(ILyF;)V

    invoke-virtual {v0, v1, p1}, Lt70;->a(LcK;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final j(Ljava/lang/Object;ZLAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p3, LyK;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LyK;

    iget v1, v0, LyK;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LyK;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LyK;

    invoke-direct {v0, p0, p3}, LyK;-><init>(LAK;LAF;)V

    :goto_0
    iget-object p3, v0, LyK;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LyK;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LyK;->f:LWE1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v5, LWE1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iget-object p3, p0, LAK;->j:Lv42;

    invoke-virtual {p3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lt70;

    new-instance v4, LzK;

    const/4 v9, 0x0

    move-object v6, p0

    move-object v7, p1

    move v8, p2

    invoke-direct/range {v4 .. v9}, LzK;-><init>(LWE1;LAK;Ljava/lang/Object;ZLyF;)V

    iput-object v5, v0, LyK;->f:LWE1;

    iput v3, v0, LyK;->i:I

    invoke-virtual {p3, v4, v0}, Lt70;->b(LzK;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, v5

    :goto_1
    iget p1, p1, LWE1;->a:I

    new-instance p2, Ljava/lang/Integer;

    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    return-object p2
.end method
