.class public final LVD1;
.super LFC;
.source "SourceFile"


# static fields
.field public static final A:Lg02;

.field public static final B:Ljava/util/concurrent/atomic/AtomicReference;


# instance fields
.field public a:J

.field public final b:Lmb;

.field public final c:LjU;

.field public final d:Ljava/lang/Object;

.field public e:LZA0;

.field public f:Ljava/lang/Throwable;

.field public final g:Ljava/util/ArrayList;

.field public h:Ljava/lang/Object;

.field public i:LP31;

.field public final j:LX31;

.field public final k:Ljava/util/ArrayList;

.field public final l:Ljava/util/ArrayList;

.field public final m:LO31;

.field public final n:LHw0;

.field public final o:LO31;

.field public final p:LO31;

.field public q:Ljava/util/ArrayList;

.field public r:Ljava/util/LinkedHashSet;

.field public s:Lnu;

.field public t:LO5;

.field public u:Z

.field public final v:Lg02;

.field public final w:LpI1;

.field public final x:LaB0;

.field public final y:LHG;

.field public final z:Lf91;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LBn1;->d:LBn1;

    invoke-static {v0}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v0

    sput-object v0, LVD1;->A:Lg02;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, LVD1;->B:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method

.method public constructor <init>(LHG;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lmb;

    new-instance v1, LOD1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LOD1;-><init>(LVD1;I)V

    invoke-direct {v0, v1}, Lmb;-><init>(Lte0;)V

    iput-object v0, p0, LVD1;->b:Lmb;

    new-instance v1, LjU;

    new-instance v2, LOD1;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, LOD1;-><init>(LVD1;I)V

    invoke-direct {v1, v2}, LjU;-><init>(LOD1;)V

    iput-object v1, p0, LVD1;->c:LjU;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, LVD1;->d:Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LVD1;->g:Ljava/util/ArrayList;

    new-instance v1, LP31;

    invoke-direct {v1}, LP31;-><init>()V

    iput-object v1, p0, LVD1;->i:LP31;

    new-instance v1, LX31;

    const/16 v2, 0x10

    new-array v2, v2, [LLC;

    invoke-direct {v1, v2}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object v1, p0, LVD1;->j:LX31;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LVD1;->k:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LVD1;->l:Ljava/util/ArrayList;

    new-instance v1, LO31;

    invoke-direct {v1}, LO31;-><init>()V

    iput-object v1, p0, LVD1;->m:LO31;

    new-instance v1, LHw0;

    const/16 v2, 0x19

    invoke-direct {v1, v2}, LHw0;-><init>(I)V

    iput-object v1, p0, LVD1;->n:LHw0;

    new-instance v1, LO31;

    invoke-direct {v1}, LO31;-><init>()V

    iput-object v1, p0, LVD1;->o:LO31;

    new-instance v1, LO31;

    invoke-direct {v1}, LO31;-><init>()V

    iput-object v1, p0, LVD1;->p:LO31;

    sget-object v1, LPD1;->c:LPD1;

    invoke-static {v1}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v1

    iput-object v1, p0, LVD1;->v:Lg02;

    new-instance v1, LpI1;

    const/4 v2, 0x5

    invoke-direct {v1, v2}, LpI1;-><init>(I)V

    iput-object v1, p0, LVD1;->w:LpI1;

    sget-object v1, LV81;->h:LV81;

    invoke-interface {p1, v1}, LHG;->get(LGG;)LFG;

    move-result-object v1

    check-cast v1, LZA0;

    new-instance v2, LaB0;

    invoke-direct {v2, v1}, LaB0;-><init>(LZA0;)V

    new-instance v1, LjV0;

    const/16 v3, 0x15

    invoke-direct {v1, p0, v3}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v1}, LnB0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    iput-object v2, p0, LVD1;->x:LaB0;

    invoke-interface {p1, v0}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-interface {p1, v2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    iput-object p1, p0, LVD1;->y:LHG;

    new-instance p1, Lf91;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVD1;->z:Lf91;

    return-void
.end method

.method public static final G(Ljava/util/ArrayList;LVD1;LLC;)V
    .locals 0

    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    iget-object p0, p1, LVD1;->d:Ljava/lang/Object;

    monitor-enter p0

    :try_start_0
    iget-object p1, p1, LVD1;->l:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p2, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lu21;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public static w(LT31;)V
    .locals 2

    :try_start_0
    invoke-virtual {p0}, LT31;->w()LHP;

    move-result-object v0

    instance-of v0, v0, LPW1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    invoke-virtual {p0}, LT31;->c()V

    return-void

    :cond_0
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, LT31;->c()V

    throw v0
.end method


# virtual methods
.method public final A()Z
    .locals 1

    iget-object v0, p0, LVD1;->j:LX31;

    iget v0, v0, LX31;->c:I

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LVD1;->z()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, LVD1;->B()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LVD1;->m:LO31;

    invoke-virtual {v0}, LO31;->j()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    return v0

    :cond_2
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final B()Z
    .locals 2

    iget-boolean v0, p0, LVD1;->u:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LVD1;->c:LjU;

    iget-object v0, v0, LjU;->c:Ljava/lang/Object;

    check-cast v0, LyQ;

    iget-object v0, v0, LyQ;->d:Ljava/lang/Object;

    check-cast v0, Ldj;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    const v1, 0x7ffffff

    and-int/2addr v0, v1

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final C()Z
    .locals 2

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LVD1;->i:LP31;

    invoke-virtual {v1}, LP31;->h()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, LVD1;->j:LX31;

    iget v1, v1, LX31;->c:I

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LVD1;->z()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {p0}, LVD1;->B()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_2
    :goto_0
    const/4 v1, 0x1

    :goto_1
    monitor-exit v0

    return v1

    :goto_2
    monitor-exit v0

    throw v1
.end method

.method public final D()Ljava/util/List;
    .locals 2

    iget-object v0, p0, LVD1;->h:Ljava/lang/Object;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, LVD1;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v0, Ls00;->a:Ls00;

    goto :goto_0

    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    move-object v0, v1

    :goto_0
    iput-object v0, p0, LVD1;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final E()V
    .locals 4

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0}, LVD1;->y()Llu;

    move-result-object v1

    iget-object v2, p0, LVD1;->v:Lg02;

    invoke-virtual {v2}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LPD1;

    sget-object v3, LPD1;->b:LPD1;

    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lez v2, :cond_1

    monitor-exit v0

    if-eqz v1, :cond_0

    sget-object v0, LTi2;->a:LTi2;

    check-cast v1, Lnu;

    invoke-virtual {v1, v0}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    return-void

    :cond_1
    :try_start_1
    const-string v1, "Recomposer shutdown; frame clock awaiter will never resume"

    iget-object v2, p0, LVD1;->f:Ljava/lang/Throwable;

    invoke-static {v1, v2}, LHP;->b(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    move-result-object v1

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final F(LLC;)V
    .locals 2

    iget-object p1, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-object v0, p0, LVD1;->l:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-gtz v1, :cond_0

    monitor-exit p1

    return-void

    :cond_0
    const/4 v1, 0x0

    :try_start_1
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu21;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0
.end method

.method public final H(Ljava/util/List;LP31;)Ljava/util/List;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    new-instance v2, Ljava/util/HashMap;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/HashMap;-><init>(I)V

    move-object v3, v0

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v3, :cond_1

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Lu21;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v7, 0x0

    invoke-virtual {v2, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    if-nez v8, :cond_0

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v8, Ljava/util/ArrayList;

    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_11

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LLC;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    iget-object v6, v5, LLC;->v:LfC;

    iget-boolean v6, v6, LfC;->F:Z

    if-eqz v6, :cond_2

    const-string v6, "Check failed"

    invoke-static {v6}, LgC;->a(Ljava/lang/String;)V

    :cond_2
    new-instance v6, LjV0;

    const/16 v7, 0x14

    invoke-direct {v6, v5, v7}, LjV0;-><init>(Ljava/lang/Object;I)V

    new-instance v7, LS;

    const/16 v8, 0x1b

    move-object/from16 v9, p2

    invoke-direct {v7, v8, v5, v9}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v8

    instance-of v10, v8, LT31;

    const/4 v11, 0x0

    if-eqz v10, :cond_3

    check-cast v8, LT31;

    goto :goto_2

    :cond_3
    move-object v8, v11

    :goto_2
    if-eqz v8, :cond_10

    invoke-virtual {v8, v6, v7}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object v6

    if-eqz v6, :cond_10

    :try_start_0
    invoke-virtual {v6}, LOW1;->j()LOW1;

    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    :try_start_1
    iget-object v8, v1, LVD1;->d:Ljava/lang/Object;

    monitor-enter v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    new-instance v10, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v12

    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    move-object v12, v3

    check-cast v12, Ljava/util/Collection;

    invoke-interface {v12}, Ljava/util/Collection;->size()I

    move-result v12

    const/4 v13, 0x0

    :goto_3
    if-ge v13, v12, :cond_4

    invoke-interface {v3, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lu21;

    iget-object v15, v1, LVD1;->m:LO31;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v15}, LY21;->a(LO31;)Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v16, v15

    check-cast v16, Lu21;

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v13, v13, 0x1

    goto :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :cond_4
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_4
    if-ge v4, v3, :cond_8

    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lkotlin/Pair;

    iget-object v13, v12, Lkotlin/Pair;->b:Ljava/lang/Object;

    if-nez v13, :cond_7

    iget-object v13, v1, LVD1;->n:LHw0;

    iget-object v12, v12, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v12, Lu21;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v12, v13, LHw0;->b:Ljava/lang/Object;

    check-cast v12, LO31;

    invoke-virtual {v12, v11}, LO31;->b(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_7

    new-instance v3, Ljava/util/ArrayList;

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v11, 0x0

    :goto_5
    if-ge v11, v4, :cond_6

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lkotlin/Pair;

    iget-object v13, v12, Lkotlin/Pair;->b:Ljava/lang/Object;

    if-nez v13, :cond_5

    iget-object v13, v1, LVD1;->n:LHw0;

    iget-object v14, v12, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v14, Lu21;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v14, v13, LHw0;->b:Ljava/lang/Object;

    check-cast v14, LO31;

    invoke-static {v14}, LY21;->a(LO31;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lp71;

    invoke-virtual {v14}, LO31;->i()Z

    move-result v14

    if-eqz v14, :cond_5

    iget-object v13, v13, LHw0;->c:Ljava/lang/Object;

    check-cast v13, LO31;

    invoke-virtual {v13}, LO31;->a()V

    :cond_5
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    add-int/lit8 v11, v11, 0x1

    goto :goto_5

    :cond_6
    move-object v10, v3

    goto :goto_6

    :cond_7
    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :cond_8
    :goto_6
    :try_start_3
    monitor-exit v8

    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_7
    if-ge v4, v3, :cond_f

    invoke-interface {v10, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lkotlin/Pair;

    iget-object v8, v8, Lkotlin/Pair;->b:Ljava/lang/Object;

    if-nez v8, :cond_9

    add-int/lit8 v4, v4, 0x1

    goto :goto_7

    :cond_9
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_8
    if-ge v4, v3, :cond_f

    invoke-interface {v10, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lkotlin/Pair;

    iget-object v8, v8, Lkotlin/Pair;->b:Ljava/lang/Object;

    if-eqz v8, :cond_a

    add-int/lit8 v4, v4, 0x1

    goto :goto_8

    :cond_a
    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v8, 0x0

    :goto_9
    if-ge v8, v4, :cond_c

    invoke-interface {v10, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lkotlin/Pair;

    iget-object v12, v11, Lkotlin/Pair;->b:Ljava/lang/Object;

    if-nez v12, :cond_b

    iget-object v11, v11, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v11, Lu21;

    goto :goto_a

    :catchall_1
    move-exception v0

    goto :goto_e

    :cond_b
    :goto_a
    add-int/lit8 v8, v8, 0x1

    goto :goto_9

    :cond_c
    iget-object v4, v1, LVD1;->d:Ljava/lang/Object;

    monitor-enter v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    iget-object v8, v1, LVD1;->l:Ljava/util/ArrayList;

    invoke-static {v3, v8}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    monitor-exit v4

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v8, 0x0

    :goto_b
    if-ge v8, v4, :cond_e

    invoke-interface {v10, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, Lkotlin/Pair;

    iget-object v12, v12, Lkotlin/Pair;->b:Ljava/lang/Object;

    if-eqz v12, :cond_d

    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_d
    add-int/lit8 v8, v8, 0x1

    goto :goto_b

    :cond_e
    move-object v10, v3

    goto :goto_c

    :catchall_2
    move-exception v0

    monitor-exit v4

    throw v0

    :cond_f
    :goto_c
    invoke-virtual {v5, v10}, LLC;->q(Ljava/util/ArrayList;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    invoke-static {v7}, LOW1;->q(LOW1;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    invoke-static {v6}, LVD1;->w(LT31;)V

    goto/16 :goto_1

    :catchall_3
    move-exception v0

    goto :goto_f

    :goto_d
    :try_start_7
    monitor-exit v8

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :goto_e
    :try_start_8
    invoke-static {v7}, LOW1;->q(LOW1;)V

    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :goto_f
    invoke-static {v6}, LVD1;->w(LT31;)V

    throw v0

    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Cannot create a mutable snapshot of an read-only snapshot"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_11
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final I(LLC;LP31;)LLC;
    .locals 6

    iget-object v0, p1, LLC;->v:LfC;

    iget-boolean v0, v0, LfC;->F:Z

    const/4 v1, 0x0

    if-nez v0, :cond_6

    iget v0, p1, LLC;->w:I

    const/4 v2, 0x3

    if-ne v0, v2, :cond_0

    return-object v1

    :cond_0
    iget-object v0, p0, LVD1;->r:Ljava/util/LinkedHashSet;

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-ne v0, v2, :cond_1

    goto/16 :goto_4

    :cond_1
    new-instance v0, LjV0;

    const/16 v3, 0x14

    invoke-direct {v0, p1, v3}, LjV0;-><init>(Ljava/lang/Object;I)V

    new-instance v3, LS;

    const/16 v4, 0x1b

    invoke-direct {v3, v4, p1, p2}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v4

    instance-of v5, v4, LT31;

    if-eqz v5, :cond_2

    check-cast v4, LT31;

    goto :goto_0

    :cond_2
    move-object v4, v1

    :goto_0
    if-eqz v4, :cond_5

    invoke-virtual {v4, v0, v3}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object v0

    if-eqz v0, :cond_5

    :try_start_0
    invoke-virtual {v0}, LOW1;->j()LOW1;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz p2, :cond_4

    :try_start_1
    invoke-virtual {p2}, LP31;->h()Z

    move-result v4

    if-ne v4, v2, :cond_4

    new-instance v4, LV9;

    const/16 v5, 0x1c

    invoke-direct {v4, v5, p2, p1}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p2, p1, LLC;->v:LfC;

    iget-boolean v5, p2, LfC;->F:Z

    if-eqz v5, :cond_3

    const-string v5, "Preparing a composition while composing is not supported"

    invoke-static {v5}, LgC;->a(Ljava/lang/String;)V

    :cond_3
    iput-boolean v2, p2, LfC;->F:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v2, 0x0

    :try_start_2
    invoke-virtual {v4}, LV9;->invoke()Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iput-boolean v2, p2, LfC;->F:Z

    goto :goto_1

    :catchall_0
    move-exception p1

    iput-boolean v2, p2, LfC;->F:Z

    throw p1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_4
    :goto_1
    invoke-virtual {p1}, LLC;->w()Z

    move-result p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-static {v3}, LOW1;->q(LOW1;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    invoke-static {v0}, LVD1;->w(LT31;)V

    if-eqz p2, :cond_6

    return-object p1

    :catchall_2
    move-exception p1

    goto :goto_3

    :goto_2
    :try_start_5
    invoke-static {v3}, LOW1;->q(LOW1;)V

    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :goto_3
    invoke-static {v0}, LVD1;->w(LT31;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Cannot create a mutable snapshot of an read-only snapshot"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    :goto_4
    return-object v1
.end method

.method public final J(Ljava/lang/Throwable;LLC;)V
    .locals 3

    sget-object v0, LVD1;->B:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    instance-of v0, p1, Landroidx/compose/runtime/ComposeRuntimeError;

    if-nez v0, :cond_1

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    const-string v1, "Error was captured in composition while live edit was enabled."

    const-string v2, "ComposeInternal"

    invoke-static {v2, v1, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v1, p0, LVD1;->k:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    iget-object v1, p0, LVD1;->j:LX31;

    invoke-virtual {v1}, LX31;->h()V

    new-instance v1, LP31;

    invoke-direct {v1}, LP31;-><init>()V

    iput-object v1, p0, LVD1;->i:LP31;

    iget-object v1, p0, LVD1;->l:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    iget-object v1, p0, LVD1;->m:LO31;

    invoke-virtual {v1}, LO31;->a()V

    iget-object v1, p0, LVD1;->o:LO31;

    invoke-virtual {v1}, LO31;->a()V

    new-instance v1, LO5;

    const/16 v2, 0x1a

    invoke-direct {v1, p1, v2}, LO5;-><init>(Ljava/lang/Object;I)V

    iput-object v1, p0, LVD1;->t:LO5;

    if-eqz p2, :cond_0

    invoke-virtual {p0, p2}, LVD1;->L(LLC;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, LVD1;->y()Llu;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1

    :cond_1
    iget-object p2, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter p2

    :try_start_1
    const-string v0, "Error was captured in composition."

    const-string v1, "ComposeInternal"

    invoke-static {v1, v0, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v0, p0, LVD1;->t:LO5;

    if-nez v0, :cond_2

    new-instance v0, LO5;

    const/16 v1, 0x1a

    invoke-direct {v0, p1, v1}, LO5;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LVD1;->t:LO5;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p2

    throw p1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_2
    :try_start_2
    iget-object p1, v0, LO5;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Throwable;

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_2
    monitor-exit p2

    throw p1
.end method

.method public final K()Z
    .locals 6

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LVD1;->i:LP31;

    invoke-virtual {v1}, LP31;->g()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, LVD1;->A()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    goto/16 :goto_4

    :cond_0
    :try_start_1
    invoke-virtual {p0}, LVD1;->D()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, LVD1;->i:LP31;

    new-instance v3, LaM1;

    invoke-direct {v3, v2}, LaM1;-><init>(LP31;)V

    new-instance v2, LP31;

    invoke-direct {v2}, LP31;-><init>()V

    iput-object v2, p0, LVD1;->i:LP31;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    :try_start_2
    move-object v0, v1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LLC;

    invoke-virtual {v4, v3}, LLC;->x(LaM1;)V

    iget-object v4, p0, LVD1;->v:Lg02;

    invoke-virtual {v4}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LPD1;

    sget-object v5, LPD1;->b:LPD1;

    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-lez v4, :cond_1

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catchall_1
    move-exception v0

    goto :goto_2

    :cond_1
    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_3
    invoke-virtual {p0}, LVD1;->y()Llu;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-virtual {p0}, LVD1;->A()Z

    move-result v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    monitor-exit v0

    return v1

    :catchall_2
    move-exception v1

    goto :goto_1

    :cond_2
    :try_start_4
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "called outside of runRecomposeAndApplyChanges"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :goto_1
    monitor-exit v0

    throw v1

    :goto_2
    iget-object v1, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v1

    :try_start_5
    iget-object v2, p0, LVD1;->i:LP31;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v4}, LP31;->k(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_3

    :cond_3
    monitor-exit v1

    throw v0

    :catchall_3
    move-exception v0

    monitor-exit v1

    throw v0

    :goto_4
    monitor-exit v0

    throw v1
.end method

.method public final L(LLC;)V
    .locals 2

    iget-object v0, p0, LVD1;->q:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LVD1;->q:Ljava/util/ArrayList;

    :cond_0
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-object v0, p0, LVD1;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x0

    iput-object p1, p0, LVD1;->h:Ljava/lang/Object;

    :cond_2
    return-void
.end method

.method public final M(LP32;)Ljava/lang/Object;
    .locals 4

    new-instance v0, LUD1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LUD1;-><init>(LVD1;LyF;)V

    invoke-interface {p1}, LyF;->getContext()LHG;

    move-result-object v2

    invoke-static {v2}, LIK1;->e0(LHG;)LN11;

    move-result-object v2

    new-instance v3, LSD1;

    invoke-direct {v3, p0, v0, v2, v1}, LSD1;-><init>(LVD1;LUD1;LN11;LyF;)V

    iget-object v0, p0, LVD1;->b:Lmb;

    invoke-static {v0, v3, p1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    sget-object v1, LTi2;->a:LTi2;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-ne p1, v0, :cond_1

    return-object p1

    :cond_1
    return-object v1
.end method

.method public final a(LLC;Lkotlin/jvm/functions/Function2;)V
    .locals 8

    iget-object v0, p1, LLC;->v:LfC;

    iget-boolean v0, v0, LfC;->F:Z

    iget-object v1, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, LVD1;->v:Lg02;

    invoke-virtual {v2}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LPD1;

    sget-object v3, LPD1;->b:LPD1;

    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    const/4 v4, 0x1

    if-lez v2, :cond_0

    invoke-virtual {p0}, LVD1;->D()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    xor-int/2addr v4, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :cond_0
    :goto_0
    monitor-exit v1

    :try_start_1
    new-instance v1, LjV0;

    const/16 v2, 0x14

    invoke-direct {v1, p1, v2}, LjV0;-><init>(Ljava/lang/Object;I)V

    new-instance v2, LS;

    const/16 v5, 0x1b

    const/4 v6, 0x0

    invoke-direct {v2, v5, p1, v6}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v5

    instance-of v7, v5, LT31;

    if-eqz v7, :cond_1

    check-cast v5, LT31;

    goto :goto_1

    :cond_1
    move-object v5, v6

    :goto_1
    if-eqz v5, :cond_5

    invoke-virtual {v5, v1, v2}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    if-eqz v1, :cond_5

    :try_start_2
    invoke-virtual {v1}, LOW1;->j()LOW1;

    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    :try_start_3
    invoke-virtual {p1, p2}, LLC;->j(Lkotlin/jvm/functions/Function2;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    :try_start_4
    invoke-static {v2}, LOW1;->q(LOW1;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    :try_start_5
    invoke-static {v1}, LVD1;->w(LT31;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    iget-object p2, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter p2

    :try_start_6
    iget-object v1, p0, LVD1;->v:Lg02;

    invoke-virtual {v1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPD1;

    invoke-virtual {v1, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    if-lez v1, :cond_2

    invoke-virtual {p0}, LVD1;->D()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, LVD1;->g:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iput-object v6, p0, LVD1;->h:Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    monitor-exit p2

    if-nez v0, :cond_3

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object p2

    invoke-virtual {p2}, LOW1;->m()V

    :cond_3
    :try_start_7
    invoke-virtual {p0, p1}, LVD1;->F(LLC;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :try_start_8
    invoke-virtual {p1}, LLC;->d()V

    invoke-virtual {p1}, LLC;->f()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    if-nez v0, :cond_4

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object p1

    invoke-virtual {p1}, LOW1;->m()V

    :cond_4
    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {p0, p1, v6}, LVD1;->J(Ljava/lang/Throwable;LLC;)V

    return-void

    :catchall_3
    move-exception p2

    invoke-virtual {p0, p2, p1}, LVD1;->J(Ljava/lang/Throwable;LLC;)V

    return-void

    :goto_3
    monitor-exit p2

    throw p1

    :catchall_4
    move-exception p2

    goto :goto_5

    :catchall_5
    move-exception p2

    goto :goto_4

    :catchall_6
    move-exception p2

    :try_start_9
    invoke-static {v2}, LOW1;->q(LOW1;)V

    throw p2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    :goto_4
    :try_start_a
    invoke-static {v1}, LVD1;->w(LT31;)V

    throw p2

    :cond_5
    new-instance p2, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot create a mutable snapshot of an read-only snapshot"

    invoke-direct {p2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    :goto_5
    if-eqz v4, :cond_6

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    monitor-exit v0

    :cond_6
    invoke-virtual {p0, p2, p1}, LVD1;->J(Ljava/lang/Throwable;LLC;)V

    return-void

    :goto_6
    monitor-exit v1

    throw p1
.end method

.method public final b(LLC;LHT;Lkotlin/jvm/functions/Function2;)LP31;
    .locals 3

    iget-object v0, p0, LVD1;->w:LpI1;

    const/4 v1, 0x0

    :try_start_0
    iget-object v2, p1, LLC;->p:LHT;

    iput-object p2, p1, LLC;->p:LHT;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {p0, p1, p3}, LVD1;->a(LLC;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v0}, LpI1;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LP31;

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p2, LYL1;->a:LP31;

    const-string p3, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>"

    invoke-static {p2, p3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_0
    :try_start_2
    iput-object v2, p1, LLC;->p:LHT;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v0, v1}, LpI1;->q(Ljava/lang/Object;)V

    return-object p2

    :catchall_0
    move-exception p1

    goto :goto_1

    :catchall_1
    move-exception p2

    :try_start_3
    iput-object v2, p1, LLC;->p:LHT;

    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_1
    invoke-virtual {v0, v1}, LpI1;->q(Ljava/lang/Object;)V

    throw p1
.end method

.method public final d()Z
    .locals 1

    sget-object v0, LVD1;->B:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final f()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final g()J
    .locals 2

    const/16 v0, 0x3e8

    int-to-long v0, v0

    return-wide v0
.end method

.method public final h()LEC;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final j()LHG;
    .locals 1

    iget-object v0, p0, LVD1;->y:LHG;

    return-object v0
.end method

.method public final k()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final l(LLC;)V
    .locals 2

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LVD1;->j:LX31;

    invoke-virtual {v1, p1}, LX31;->i(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, LVD1;->j:LX31;

    invoke-virtual {v1, p1}, LX31;->b(Ljava/lang/Object;)V

    invoke-virtual {p0}, LVD1;->y()Llu;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_0
    monitor-exit v0

    if-eqz p1, :cond_1

    sget-object v0, LTi2;->a:LTi2;

    check-cast p1, Lnu;

    invoke-virtual {p1, v0}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method public final m(Lu21;)Lt21;
    .locals 2

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LVD1;->o:LO31;

    invoke-virtual {v1, p1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lt21;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final n(LLC;LHT;LP31;)LP31;
    .locals 3

    iget-object v0, p0, LVD1;->w:LpI1;

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p0}, LVD1;->K()Z

    new-instance v2, LaM1;

    invoke-direct {v2, p3}, LaM1;-><init>(LP31;)V

    invoke-virtual {p1, v2}, LLC;->x(LaM1;)V

    iget-object p3, p1, LLC;->p:LHT;

    iput-object p2, p1, LLC;->p:LHT;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {p0, p1, v1}, LVD1;->I(LLC;LP31;)LLC;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p0, p1}, LVD1;->F(LLC;)V

    invoke-virtual {p2}, LLC;->d()V

    invoke-virtual {p2}, LLC;->f()V

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_2

    :cond_0
    :goto_0
    invoke-virtual {v0}, LpI1;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LP31;

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object p2, LYL1;->a:LP31;

    const-string v2, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>"

    invoke-static {p2, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    :try_start_2
    iput-object p3, p1, LLC;->p:LHT;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v0, v1}, LpI1;->q(Ljava/lang/Object;)V

    return-object p2

    :catchall_1
    move-exception p1

    goto :goto_3

    :goto_2
    :try_start_3
    iput-object p3, p1, LLC;->p:LHT;

    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_3
    invoke-virtual {v0, v1}, LpI1;->q(Ljava/lang/Object;)V

    throw p1
.end method

.method public final o(Ljava/util/Set;)V
    .locals 0

    return-void
.end method

.method public final q(LND1;)V
    .locals 2

    iget-object v0, p0, LVD1;->w:LpI1;

    invoke-virtual {v0}, LpI1;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LP31;

    if-nez v1, :cond_0

    sget-object v1, LYL1;->a:LP31;

    new-instance v1, LP31;

    invoke-direct {v1}, LP31;-><init>()V

    invoke-virtual {v0, v1}, LpI1;->q(Ljava/lang/Object;)V

    :cond_0
    invoke-virtual {v1, p1}, LP31;->a(Ljava/lang/Object;)Z

    return-void
.end method

.method public final r(LLC;)V
    .locals 2

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LVD1;->r:Ljava/util/LinkedHashSet;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v1, p0, LVD1;->r:Ljava/util/LinkedHashSet;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method public final s(Lma;)Lou;
    .locals 3

    iget-object v0, p0, LVD1;->c:LjU;

    iget-object v1, v0, LjU;->c:Ljava/lang/Object;

    check-cast v1, LyQ;

    new-instance v2, LN81;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object p1, v2, LN81;->a:Lma;

    iget-object p1, v0, LjU;->d:Ljava/lang/Object;

    check-cast p1, LV9;

    invoke-virtual {v1, v2, p1}, LyQ;->a(Lsl;Lte0;)Lou;

    move-result-object p1

    return-object p1
.end method

.method public final v(LLC;)V
    .locals 2

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LVD1;->g:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-object v1, p0, LVD1;->h:Ljava/lang/Object;

    :cond_0
    iget-object v1, p0, LVD1;->j:LX31;

    invoke-virtual {v1, p1}, LX31;->k(Ljava/lang/Object;)Z

    iget-object v1, p0, LVD1;->k:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final x()V
    .locals 4

    iget-object v0, p0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LVD1;->v:Lg02;

    invoke-virtual {v1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPD1;

    sget-object v2, LPD1;->e:LPD1;

    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    const/4 v2, 0x0

    if-ltz v1, :cond_0

    iget-object v1, p0, LVD1;->v:Lg02;

    sget-object v3, LPD1;->b:LPD1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2, v3}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    iget-object v0, p0, LVD1;->x:LaB0;

    invoke-virtual {v0, v2}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    return-void

    :goto_1
    monitor-exit v0

    throw v1
.end method

.method public final y()Llu;
    .locals 8

    iget-object v0, p0, LVD1;->v:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPD1;

    sget-object v2, LPD1;->b:LPD1;

    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    iget-object v2, p0, LVD1;->l:Ljava/util/ArrayList;

    iget-object v3, p0, LVD1;->k:Ljava/util/ArrayList;

    iget-object v4, p0, LVD1;->j:LX31;

    const/4 v5, 0x0

    if-gtz v1, :cond_2

    invoke-virtual {p0}, LVD1;->D()Ljava/util/List;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v1, :cond_0

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LLC;

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, LVD1;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    sget-object v0, Ls00;->a:Ls00;

    iput-object v0, p0, LVD1;->h:Ljava/lang/Object;

    new-instance v0, LP31;

    invoke-direct {v0}, LP31;-><init>()V

    iput-object v0, p0, LVD1;->i:LP31;

    invoke-virtual {v4}, LX31;->h()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iput-object v5, p0, LVD1;->q:Ljava/util/ArrayList;

    iget-object v0, p0, LVD1;->s:Lnu;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v5}, Lnu;->j(Ljava/lang/Throwable;)Z

    :cond_1
    iput-object v5, p0, LVD1;->s:Lnu;

    iput-object v5, p0, LVD1;->t:LO5;

    return-object v5

    :cond_2
    iget-object v1, p0, LVD1;->t:LO5;

    if-eqz v1, :cond_3

    sget-object v1, LPD1;->c:LPD1;

    goto :goto_3

    :cond_3
    iget-object v1, p0, LVD1;->e:LZA0;

    if-nez v1, :cond_6

    new-instance v1, LP31;

    invoke-direct {v1}, LP31;-><init>()V

    iput-object v1, p0, LVD1;->i:LP31;

    invoke-virtual {v4}, LX31;->h()V

    invoke-virtual {p0}, LVD1;->z()Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {p0}, LVD1;->B()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_4
    sget-object v1, LPD1;->c:LPD1;

    goto :goto_3

    :cond_5
    :goto_1
    sget-object v1, LPD1;->d:LPD1;

    goto :goto_3

    :cond_6
    iget v1, v4, LX31;->c:I

    if-eqz v1, :cond_7

    goto :goto_2

    :cond_7
    iget-object v1, p0, LVD1;->i:LP31;

    invoke-virtual {v1}, LP31;->h()Z

    move-result v1

    if-nez v1, :cond_9

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-virtual {p0}, LVD1;->z()Z

    move-result v1

    if-nez v1, :cond_9

    invoke-virtual {p0}, LVD1;->B()Z

    move-result v1

    if-nez v1, :cond_9

    iget-object v1, p0, LVD1;->m:LO31;

    invoke-virtual {v1}, LO31;->j()Z

    move-result v1

    if-eqz v1, :cond_8

    goto :goto_2

    :cond_8
    sget-object v1, LPD1;->e:LPD1;

    goto :goto_3

    :cond_9
    :goto_2
    sget-object v1, LPD1;->f:LPD1;

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v5, v1}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object v0, LPD1;->f:LPD1;

    if-ne v1, v0, :cond_a

    iget-object v0, p0, LVD1;->s:Lnu;

    iput-object v5, p0, LVD1;->s:Lnu;

    return-object v0

    :cond_a
    return-object v5
.end method

.method public final z()Z
    .locals 2

    iget-boolean v0, p0, LVD1;->u:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LVD1;->b:Lmb;

    iget-object v0, v0, Lmb;->c:Ljava/lang/Object;

    check-cast v0, LyQ;

    iget-object v0, v0, LyQ;->d:Ljava/lang/Object;

    check-cast v0, Ldj;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    const v1, 0x7ffffff

    and-int/2addr v0, v1

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
