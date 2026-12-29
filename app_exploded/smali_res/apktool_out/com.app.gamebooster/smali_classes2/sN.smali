.class public final LsN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV20;
.implements Lol1;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 4

    const/4 v0, 0x2

    iput v0, p0, LsN;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LAA0;

    const-string v1, "FrescoIoBoundExecutor"

    invoke-direct {v0, v1}, LAA0;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x2

    .line 4
    invoke-static {v1, v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    const-string v1, "newFixedThreadPool(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, LsN;->e:Ljava/lang/Object;

    .line 5
    new-instance v0, LAA0;

    const-string v2, "FrescoDecodeExecutor"

    invoke-direct {v0, v2}, LAA0;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-static {p1, v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, LsN;->b:Ljava/lang/Object;

    .line 7
    new-instance v0, LAA0;

    const-string v2, "FrescoBackgroundExecutor"

    invoke-direct {v0, v2}, LAA0;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-static {p1, v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, LsN;->c:Ljava/lang/Object;

    .line 9
    new-instance v0, LAA0;

    .line 10
    const-string v3, "FrescoLightWeightBackgroundExecutor"

    .line 11
    invoke-direct {v0, v3}, LAA0;-><init>(Ljava/lang/String;)V

    const/4 v3, 0x1

    .line 12
    invoke-static {v3, v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, LsN;->d:Ljava/lang/Object;

    .line 13
    new-instance v0, LAA0;

    invoke-direct {v0, v2}, LAA0;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-static {p1, v0}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object p1

    const-string v0, "newScheduledThreadPool(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LsN;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LAm2;LNu1;LnR;Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, LsN;->a:I

    const-string v0, "kind"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, LsN;->b:Ljava/lang/Object;

    .line 17
    iput-object p2, p0, LsN;->c:Ljava/lang/Object;

    .line 18
    iput-object p3, p0, LsN;->d:Ljava/lang/Object;

    .line 19
    iput-object p4, p0, LsN;->e:Ljava/lang/Object;

    .line 20
    iput-object p5, p0, LsN;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/android/core/E;)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, LsN;->a:I

    .line 134
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 135
    iput-object p1, p0, LsN;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 136
    iput-object p1, p0, LsN;->c:Ljava/lang/Object;

    .line 137
    iput-object p1, p0, LsN;->d:Ljava/lang/Object;

    .line 138
    iput-object p1, p0, LsN;->e:Ljava/lang/Object;

    .line 139
    iput-object p1, p0, LsN;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/android/core/E;[B)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, LsN;->a:I

    .line 140
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 141
    iput-object p1, p0, LsN;->b:Ljava/lang/Object;

    .line 142
    iput-object p2, p0, LsN;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 143
    iput-object p1, p0, LsN;->d:Ljava/lang/Object;

    .line 144
    iput-object p1, p0, LsN;->e:Ljava/lang/Object;

    .line 145
    iput-object p1, p0, LsN;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p6, p0, LsN;->a:I

    iput-object p1, p0, LsN;->b:Ljava/lang/Object;

    iput-object p2, p0, LsN;->c:Ljava/lang/Object;

    iput-object p3, p0, LsN;->d:Ljava/lang/Object;

    iput-object p4, p0, LsN;->e:Ljava/lang/Object;

    iput-object p5, p0, LsN;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, LsN;->a:I

    const-string v0, "initialState"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    invoke-static {p1}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object p1

    iput-object p1, p0, LsN;->b:Ljava/lang/Object;

    .line 29
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LsN;->c:Ljava/lang/Object;

    .line 30
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LsN;->d:Ljava/lang/Object;

    .line 31
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LsN;->e:Ljava/lang/Object;

    .line 32
    new-instance p1, LYA;

    const/4 v0, 0x3

    invoke-direct {p1, p0, v0}, LYA;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LsN;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lmo1;Lsc;Landroid/graphics/Bitmap$Config;Ljava/util/concurrent/ExecutorService;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LsN;->a:I

    const-string v0, "platformBitmapFactory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bitmapConfig"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "executorService"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    iput-object p1, p0, LsN;->b:Ljava/lang/Object;

    .line 23
    iput-object p2, p0, LsN;->c:Ljava/lang/Object;

    .line 24
    iput-object p3, p0, LsN;->d:Ljava/lang/Object;

    .line 25
    iput-object p4, p0, LsN;->e:Ljava/lang/Object;

    .line 26
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LsN;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lwd;LF92;Ljava/util/List;LcR;LHb0;)V
    .locals 29

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const/4 v3, 0x4

    iput v3, v0, LsN;->a:I

    .line 33
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 34
    iput-object v1, v0, LsN;->b:Ljava/lang/Object;

    move-object/from16 v3, p3

    .line 35
    iput-object v3, v0, LsN;->c:Ljava/lang/Object;

    .line 36
    sget-object v3, LOM0;->c:LOM0;

    new-instance v4, LT21;

    const/4 v5, 0x0

    invoke-direct {v4, v0, v5}, LT21;-><init>(LsN;I)V

    invoke-static {v3, v4}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v4

    iput-object v4, v0, LsN;->d:Ljava/lang/Object;

    .line 37
    new-instance v4, LT21;

    const/4 v6, 0x1

    invoke-direct {v4, v0, v6}, LT21;-><init>(LsN;I)V

    invoke-static {v3, v4}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v3

    iput-object v3, v0, LsN;->e:Ljava/lang/Object;

    .line 38
    iget-object v3, v2, LF92;->b:Lql1;

    .line 39
    sget-object v4, Lxd;->a:Lwd;

    .line 40
    iget-object v4, v1, Lwd;->d:Ljava/util/ArrayList;

    iget-object v7, v1, Lwd;->b:Ljava/lang/String;

    .line 41
    sget-object v8, Ls00;->a:Ls00;

    if-eqz v4, :cond_0

    .line 42
    new-instance v9, Lmb0;

    const/16 v10, 0x9

    .line 43
    invoke-direct {v9, v10}, Lmb0;-><init>(I)V

    .line 44
    invoke-static {v9, v4}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v4

    goto :goto_0

    :cond_0
    move-object v4, v8

    .line 45
    :goto_0
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 46
    new-instance v10, LRh;

    invoke-direct {v10}, LRh;-><init>()V

    .line 47
    move-object v11, v4

    check-cast v11, Ljava/util/Collection;

    invoke-interface {v11}, Ljava/util/Collection;->size()I

    move-result v11

    move v12, v5

    move v13, v12

    :goto_1
    if-ge v12, v11, :cond_9

    .line 48
    invoke-interface {v4, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    .line 49
    check-cast v14, Lvd;

    .line 50
    iget-object v15, v14, Lvd;->a:Ljava/lang/Object;

    .line 51
    check-cast v15, Lql1;

    invoke-virtual {v3, v15}, Lql1;->a(Lql1;)Lql1;

    move-result-object v15

    const/16 v6, 0xe

    invoke-static {v14, v15, v5, v6}, Lvd;->a(Lvd;Lql1;II)Lvd;

    move-result-object v6

    iget-object v14, v6, Lvd;->a:Ljava/lang/Object;

    iget v15, v6, Lvd;->c:I

    iget v6, v6, Lvd;->b:I

    :goto_2
    if-ge v13, v6, :cond_3

    .line 52
    invoke-virtual {v10}, LRh;->isEmpty()Z

    move-result v16

    if-nez v16, :cond_3

    .line 53
    invoke-virtual {v10}, LRh;->last()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v5, v16

    check-cast v5, Lvd;

    move-object/from16 v16, v4

    .line 54
    iget v4, v5, Lvd;->c:I

    move-object/from16 v17, v8

    iget-object v8, v5, Lvd;->a:Ljava/lang/Object;

    if-ge v6, v4, :cond_1

    .line 55
    new-instance v4, Lvd;

    invoke-direct {v4, v8, v13, v6}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v13, v6

    move-object/from16 v4, v16

    move-object/from16 v8, v17

    :goto_3
    const/4 v5, 0x0

    goto :goto_2

    :cond_1
    move/from16 v18, v11

    .line 56
    new-instance v11, Lvd;

    invoke-direct {v11, v8, v13, v4}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    iget v13, v5, Lvd;->c:I

    .line 58
    :goto_4
    invoke-virtual {v10}, LRh;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_2

    invoke-virtual {v10}, LRh;->last()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lvd;

    .line 59
    iget v4, v4, Lvd;->c:I

    if-ne v13, v4, :cond_2

    .line 60
    invoke-virtual {v10}, LRh;->removeLast()Ljava/lang/Object;

    goto :goto_4

    :cond_2
    move-object/from16 v4, v16

    move-object/from16 v8, v17

    move/from16 v11, v18

    goto :goto_3

    :cond_3
    move-object/from16 v16, v4

    move-object/from16 v17, v8

    move/from16 v18, v11

    if-ge v13, v6, :cond_4

    .line 61
    new-instance v4, Lvd;

    invoke-direct {v4, v3, v13, v6}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v13, v6

    .line 62
    :cond_4
    invoke-virtual {v10}, LRh;->m()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lvd;

    if-eqz v4, :cond_8

    .line 63
    iget v5, v4, Lvd;->c:I

    iget-object v8, v4, Lvd;->a:Ljava/lang/Object;

    .line 64
    iget v4, v4, Lvd;->b:I

    if-ne v4, v6, :cond_5

    if-ne v5, v15, :cond_5

    .line 65
    invoke-virtual {v10}, LRh;->removeLast()Ljava/lang/Object;

    .line 66
    new-instance v4, Lvd;

    check-cast v8, Lql1;

    check-cast v14, Lql1;

    invoke-virtual {v8, v14}, Lql1;->a(Lql1;)Lql1;

    move-result-object v5

    invoke-direct {v4, v5, v6, v15}, Lvd;-><init>(Ljava/lang/Object;II)V

    .line 67
    invoke-virtual {v10, v4}, LRh;->addLast(Ljava/lang/Object;)V

    goto :goto_5

    :cond_5
    if-ne v4, v5, :cond_6

    .line 68
    new-instance v11, Lvd;

    invoke-direct {v11, v8, v4, v5}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    invoke-virtual {v10}, LRh;->removeLast()Ljava/lang/Object;

    .line 70
    new-instance v4, Lvd;

    invoke-direct {v4, v14, v6, v15}, Lvd;-><init>(Ljava/lang/Object;II)V

    .line 71
    invoke-virtual {v10, v4}, LRh;->addLast(Ljava/lang/Object;)V

    goto :goto_5

    :cond_6
    if-lt v5, v15, :cond_7

    .line 72
    new-instance v4, Lvd;

    check-cast v8, Lql1;

    check-cast v14, Lql1;

    invoke-virtual {v8, v14}, Lql1;->a(Lql1;)Lql1;

    move-result-object v5

    invoke-direct {v4, v5, v6, v15}, Lvd;-><init>(Ljava/lang/Object;II)V

    .line 73
    invoke-virtual {v10, v4}, LRh;->addLast(Ljava/lang/Object;)V

    goto :goto_5

    .line 74
    :cond_7
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v1

    .line 75
    :cond_8
    new-instance v4, Lvd;

    invoke-direct {v4, v14, v6, v15}, Lvd;-><init>(Ljava/lang/Object;II)V

    .line 76
    invoke-virtual {v10, v4}, LRh;->addLast(Ljava/lang/Object;)V

    :goto_5
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v4, v16

    move-object/from16 v8, v17

    move/from16 v11, v18

    const/4 v5, 0x0

    const/4 v6, 0x1

    goto/16 :goto_1

    :cond_9
    move-object/from16 v17, v8

    .line 77
    :goto_6
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v4

    if-gt v13, v4, :cond_b

    invoke-virtual {v10}, LRh;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_b

    .line 78
    invoke-virtual {v10}, LRh;->last()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lvd;

    .line 79
    new-instance v5, Lvd;

    .line 80
    iget-object v6, v4, Lvd;->a:Ljava/lang/Object;

    iget v4, v4, Lvd;->c:I

    .line 81
    invoke-direct {v5, v6, v13, v4}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    :goto_7
    invoke-virtual {v10}, LRh;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_a

    invoke-virtual {v10}, LRh;->last()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lvd;

    .line 83
    iget v5, v5, Lvd;->c:I

    if-ne v4, v5, :cond_a

    .line 84
    invoke-virtual {v10}, LRh;->removeLast()Ljava/lang/Object;

    goto :goto_7

    :cond_a
    move v13, v4

    goto :goto_6

    .line 85
    :cond_b
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v4

    if-ge v13, v4, :cond_c

    .line 86
    new-instance v4, Lvd;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v5

    invoke-direct {v4, v3, v13, v5}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    :cond_c
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_d

    .line 88
    new-instance v4, Lvd;

    const/4 v5, 0x0

    invoke-direct {v4, v3, v5, v5}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_d
    const/4 v5, 0x0

    .line 89
    :goto_8
    new-instance v4, Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 90
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v6

    move v8, v5

    :goto_9
    if-ge v8, v6, :cond_15

    .line 91
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    .line 92
    check-cast v10, Lvd;

    .line 93
    iget v11, v10, Lvd;->b:I

    iget v12, v10, Lvd;->c:I

    .line 94
    new-instance v13, Lwd;

    if-eq v11, v12, :cond_e

    .line 95
    invoke-virtual {v7, v11, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v14

    const-string v15, "substring(...)"

    invoke-static {v14, v15}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_a

    :cond_e
    const-string v14, ""

    .line 96
    :goto_a
    new-instance v15, LEb;

    const/4 v5, 0x1

    invoke-direct {v15, v5}, LEb;-><init>(I)V

    invoke-static {v1, v11, v12, v15}, Lxd;->a(Lwd;IILEb;)Ljava/util/List;

    move-result-object v15

    if-nez v15, :cond_f

    move-object/from16 v15, v17

    .line 97
    :cond_f
    invoke-direct {v13, v14, v15}, Lwd;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 98
    iget-object v10, v10, Lvd;->a:Ljava/lang/Object;

    .line 99
    check-cast v10, Lql1;

    .line 100
    iget v15, v10, Lql1;->b:I

    if-nez v15, :cond_10

    .line 101
    iget v15, v3, Lql1;->b:I

    .line 102
    iget v5, v10, Lql1;->a:I

    move/from16 v19, v5

    move/from16 v16, v6

    .line 103
    iget-wide v5, v10, Lql1;->c:J

    .line 104
    iget-object v1, v10, Lql1;->d:LF82;

    move-object/from16 v23, v1

    .line 105
    iget-object v1, v10, Lql1;->e:LBo1;

    move-object/from16 v24, v1

    .line 106
    iget-object v1, v10, Lql1;->f:LrO0;

    move-object/from16 v25, v1

    .line 107
    iget v1, v10, Lql1;->g:I

    move/from16 v26, v1

    .line 108
    iget v1, v10, Lql1;->h:I

    .line 109
    iget-object v10, v10, Lql1;->i:Ln92;

    .line 110
    new-instance v18, Lql1;

    move/from16 v27, v1

    move-wide/from16 v21, v5

    move-object/from16 v28, v10

    move/from16 v20, v15

    invoke-direct/range {v18 .. v28}, Lql1;-><init>(IIJLF82;LBo1;LrO0;IILn92;)V

    move-object/from16 v10, v18

    goto :goto_b

    :cond_10
    move/from16 v16, v6

    .line 111
    :goto_b
    new-instance v1, Lnl1;

    .line 112
    new-instance v5, LF92;

    .line 113
    iget-object v6, v2, LF92;->a:LPX1;

    .line 114
    invoke-virtual {v3, v10}, Lql1;->a(Lql1;)Lql1;

    move-result-object v10

    .line 115
    invoke-direct {v5, v6, v10}, LF92;-><init>(LPX1;Lql1;)V

    .line 116
    iget-object v6, v13, Lwd;->a:Ljava/util/List;

    if-nez v6, :cond_11

    move-object/from16 v21, v17

    goto :goto_c

    :cond_11
    move-object/from16 v21, v6

    .line 117
    :goto_c
    iget-object v6, v0, LsN;->c:Ljava/lang/Object;

    check-cast v6, Ljava/util/List;

    .line 118
    new-instance v10, Ljava/util/ArrayList;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v13

    invoke-direct {v10, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 119
    move-object v13, v6

    check-cast v13, Ljava/util/Collection;

    invoke-interface {v13}, Ljava/util/Collection;->size()I

    move-result v13

    const/4 v15, 0x0

    :goto_d
    if-ge v15, v13, :cond_14

    .line 120
    invoke-interface {v6, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v18

    .line 121
    move-object/from16 v2, v18

    check-cast v2, Lvd;

    move-object/from16 v25, v3

    .line 122
    iget v3, v2, Lvd;->b:I

    move-object/from16 v20, v5

    iget v5, v2, Lvd;->c:I

    .line 123
    invoke-static {v11, v12, v3, v5}, Lxd;->b(IIII)Z

    move-result v18

    if-eqz v18, :cond_13

    if-gt v11, v3, :cond_12

    if-gt v5, v12, :cond_12

    :goto_e
    move/from16 v18, v3

    goto :goto_f

    .line 124
    :cond_12
    const-string v18, "placeholder can not overlap with paragraph."

    .line 125
    invoke-static/range {v18 .. v18}, Ltw0;->a(Ljava/lang/String;)V

    goto :goto_e

    .line 126
    :goto_f
    new-instance v3, Lvd;

    .line 127
    iget-object v2, v2, Lvd;->a:Ljava/lang/Object;

    move/from16 v19, v5

    sub-int v5, v18, v11

    move-object/from16 v18, v6

    sub-int v6, v19, v11

    .line 128
    invoke-direct {v3, v2, v5, v6}, Lvd;-><init>(Ljava/lang/Object;II)V

    .line 129
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_13
    move-object/from16 v18, v6

    :goto_10
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v2, p2

    move-object/from16 v6, v18

    move-object/from16 v5, v20

    move-object/from16 v3, v25

    goto :goto_d

    :cond_14
    move-object/from16 v25, v3

    move-object/from16 v20, v5

    .line 130
    new-instance v18, Lha;

    move-object/from16 v24, p4

    move-object/from16 v23, p5

    move-object/from16 v22, v10

    move-object/from16 v19, v14

    invoke-direct/range {v18 .. v24}, Lha;-><init>(Ljava/lang/String;LF92;Ljava/util/List;Ljava/util/List;LHb0;LcR;)V

    move-object/from16 v2, v18

    .line 131
    invoke-direct {v1, v2, v11, v12}, Lnl1;-><init>(Lha;II)V

    .line 132
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v6, v16

    const/4 v5, 0x0

    goto/16 :goto_9

    .line 133
    :cond_15
    iput-object v4, v0, LsN;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 5

    iget-object v0, p0, LsN;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lnl1;

    iget-object v4, v4, Lnl1;->a:Lha;

    invoke-virtual {v4}, Lha;->a()Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return v2
.end method

.method public b()F
    .locals 1

    iget-object v0, p0, LsN;->e:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    return v0
.end method

.method public c()F
    .locals 1

    iget-object v0, p0, LsN;->d:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    return v0
.end method

.method public d(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LsN;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LsN;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW31;

    if-eqz v0, :cond_0

    check-cast v0, Lg02;

    invoke-virtual {v0, p1}, Lg02;->j(Ljava/lang/Object;)V

    :cond_0
    iget-object v0, p0, LsN;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LW31;

    if-eqz p2, :cond_1

    check-cast p2, Lg02;

    invoke-virtual {p2, p1}, Lg02;->j(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget v0, p0, LsN;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LsN;->f:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "since "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LsN;->b:Ljava/lang/Object;

    check-cast v2, LAm2;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v2, p0, LsN;->d:Ljava/lang/Object;

    check-cast v2, LnR;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    iget-object v2, p0, LsN;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    const-string v3, ""

    if-eqz v2, :cond_0

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, " error "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v0, :cond_1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, ": "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_1
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_0
    .end packed-switch
.end method
