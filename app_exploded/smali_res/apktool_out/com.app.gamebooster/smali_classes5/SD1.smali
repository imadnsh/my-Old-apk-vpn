.class public final LSD1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LWX0;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LVD1;

.field public final synthetic j:LUD1;

.field public final synthetic k:LN11;


# direct methods
.method public constructor <init>(LVD1;LUD1;LN11;LyF;)V
    .locals 0

    iput-object p1, p0, LSD1;->i:LVD1;

    iput-object p2, p0, LSD1;->j:LUD1;

    iput-object p3, p0, LSD1;->k:LN11;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LSD1;

    iget-object v1, p0, LSD1;->j:LUD1;

    iget-object v2, p0, LSD1;->k:LN11;

    iget-object v3, p0, LSD1;->i:LVD1;

    invoke-direct {v0, v3, v1, v2, p2}, LSD1;-><init>(LVD1;LUD1;LN11;LyF;)V

    iput-object p1, v0, LSD1;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LSD1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LSD1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LSD1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LSD1;->g:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LSD1;->f:LWX0;

    iget-object v1, p0, LSD1;->h:Ljava/lang/Object;

    check-cast v1, LZA0;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_2

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LSD1;->h:Ljava/lang/Object;

    check-cast p1, LSG;

    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->y(LHG;)LZA0;

    move-result-object v1

    iget-object p1, p0, LSD1;->i:LVD1;

    iget-object v4, p1, LVD1;->d:Ljava/lang/Object;

    monitor-enter v4

    :try_start_1
    iget-object v5, p1, LVD1;->f:Ljava/lang/Throwable;

    if-nez v5, :cond_c

    iget-object v5, p1, LVD1;->v:Lg02;

    invoke-virtual {v5}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LPD1;

    sget-object v6, LPD1;->b:LPD1;

    invoke-virtual {v5, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v5

    if-lez v5, :cond_b

    iget-object v5, p1, LVD1;->e:LZA0;

    if-nez v5, :cond_a

    iput-object v1, p1, LVD1;->e:LZA0;

    invoke-virtual {p1}, LVD1;->y()Llu;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    monitor-exit v4

    iget-object p1, p0, LSD1;->i:LVD1;

    new-instance v4, Lca;

    const/16 v5, 0x9

    invoke-direct {v4, p1, v5}, Lca;-><init>(Ljava/lang/Object;I)V

    sget-object p1, LVW1;->a:LNL1;

    invoke-static {p1}, LVW1;->e(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    sget-object p1, LVW1;->c:Ljava/lang/Object;

    monitor-enter p1

    :try_start_2
    sget-object v5, LVW1;->h:Ljava/lang/Object;

    check-cast v5, Ljava/util/Collection;

    invoke-static {v5, v4}, Ltz;->g1(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v5

    sput-object v5, LVW1;->h:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    monitor-exit p1

    new-instance p1, LWX0;

    const/16 v5, 0x12

    invoke-direct {p1, v4, v5}, LWX0;-><init>(Ljava/lang/Object;I)V

    sget-object v4, LVD1;->A:Lg02;

    iget-object v4, p0, LSD1;->i:LVD1;

    iget-object v4, v4, LVD1;->z:Lf91;

    :cond_2
    sget-object v5, LVD1;->A:Lg02;

    invoke-virtual {v5}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LCn1;

    move-object v7, v6

    check-cast v7, LBn1;

    sget-object v8, LU81;->e:LU81;

    iget-object v9, v7, LBn1;->c:Ltn1;

    invoke-virtual {v9, v4}, Ltn1;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v7}, Ll0;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_4

    new-instance v7, LTO0;

    invoke-direct {v7, v8, v8}, LTO0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v4, v7}, Ltn1;->a(Ljava/lang/Object;LTO0;)Ltn1;

    move-result-object v7

    new-instance v8, LBn1;

    invoke-direct {v8, v4, v4, v7}, LBn1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ltn1;)V

    move-object v7, v8

    goto :goto_0

    :cond_4
    iget-object v10, v7, LBn1;->b:Ljava/lang/Object;

    invoke-virtual {v9, v10}, Ltn1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v11, LTO0;

    new-instance v12, LTO0;

    iget-object v11, v11, LTO0;->a:Ljava/lang/Object;

    invoke-direct {v12, v11, v4}, LTO0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v10, v12}, Ltn1;->a(Ljava/lang/Object;LTO0;)Ltn1;

    move-result-object v9

    new-instance v11, LTO0;

    invoke-direct {v11, v10, v8}, LTO0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v4, v11}, Ltn1;->a(Ljava/lang/Object;LTO0;)Ltn1;

    move-result-object v8

    new-instance v9, LBn1;

    iget-object v7, v7, LBn1;->a:Ljava/lang/Object;

    invoke-direct {v9, v7, v4, v8}, LBn1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ltn1;)V

    move-object v7, v9

    :goto_0
    if-eq v6, v7, :cond_5

    invoke-virtual {v5, v6, v7}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    :cond_5
    :try_start_3
    iget-object v4, p0, LSD1;->i:LVD1;

    iget-object v5, v4, LVD1;->d:Ljava/lang/Object;

    monitor-enter v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v4}, LVD1;->D()Ljava/util/List;

    move-result-object v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    monitor-exit v5

    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v5, :cond_6

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LLC;

    invoke-virtual {v7}, LLC;->s()V

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v13, v0

    move-object v0, p1

    move-object p1, v13

    goto :goto_5

    :cond_6
    new-instance v4, LRD1;

    iget-object v5, p0, LSD1;->j:LUD1;

    iget-object v6, p0, LSD1;->k:LN11;

    invoke-direct {v4, v5, v6, v2}, LRD1;-><init>(LUD1;LN11;LyF;)V

    iput-object v1, p0, LSD1;->h:Ljava/lang/Object;

    iput-object p1, p0, LSD1;->f:LWX0;

    iput v3, p0, LSD1;->g:I

    invoke-static {v4, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-ne v3, v0, :cond_7

    return-object v0

    :cond_7
    move-object v0, p1

    :goto_2
    invoke-virtual {v0}, LWX0;->g()V

    iget-object p1, p0, LSD1;->i:LVD1;

    iget-object v0, p1, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_6
    iget-object v3, p1, LVD1;->e:LZA0;

    if-ne v3, v1, :cond_8

    iput-object v2, p1, LVD1;->e:LZA0;

    goto :goto_3

    :catchall_2
    move-exception p1

    goto :goto_4

    :cond_8
    :goto_3
    invoke-virtual {p1}, LVD1;->y()Llu;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    monitor-exit v0

    sget-object p1, LVD1;->A:Lg02;

    iget-object p1, p0, LSD1;->i:LVD1;

    iget-object p1, p1, LVD1;->z:Lf91;

    invoke-static {p1}, Le91;->j(Lf91;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_4
    monitor-exit v0

    throw p1

    :catchall_3
    move-exception v0

    :try_start_7
    monitor-exit v5

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :goto_5
    invoke-virtual {v0}, LWX0;->g()V

    iget-object v0, p0, LSD1;->i:LVD1;

    iget-object v3, v0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v3

    :try_start_8
    iget-object v4, v0, LVD1;->e:LZA0;

    if-ne v4, v1, :cond_9

    iput-object v2, v0, LVD1;->e:LZA0;

    goto :goto_6

    :catchall_4
    move-exception p1

    goto :goto_7

    :cond_9
    :goto_6
    invoke-virtual {v0}, LVD1;->y()Llu;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    monitor-exit v3

    sget-object v0, LVD1;->A:Lg02;

    iget-object v0, p0, LSD1;->i:LVD1;

    iget-object v0, v0, LVD1;->z:Lf91;

    invoke-static {v0}, Le91;->j(Lf91;)V

    throw p1

    :goto_7
    monitor-exit v3

    throw p1

    :catchall_5
    move-exception v0

    monitor-exit p1

    throw v0

    :catchall_6
    move-exception p1

    goto :goto_8

    :cond_a
    :try_start_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Recomposer already running"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Recomposer shut down"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    throw v5
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    :goto_8
    monitor-exit v4

    throw p1
.end method
