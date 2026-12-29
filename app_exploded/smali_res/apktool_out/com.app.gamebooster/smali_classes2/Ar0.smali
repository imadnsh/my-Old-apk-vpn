.class public final LAr0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static p:LAr0;

.field public static q:Lxr0;


# instance fields
.field public final a:LHU1;

.field public final b:Lzr0;

.field public final c:LT41;

.field public final d:LtU;

.field public e:LZU0;

.field public f:Lgz2;

.field public g:LZU0;

.field public h:Lgz2;

.field public i:LyQ;

.field public j:LJ21;

.field public k:Lxs1;

.field public l:LBs1;

.field public m:Lpi;

.field public n:LHS;

.field public o:Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;


# direct methods
.method public constructor <init>(Lzr0;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lpe0;->F()V

    iput-object p1, p0, LAr0;->b:Lzr0;

    iget-object v0, p1, Lzr0;->u:Lne0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LHU1;

    iget-object v2, p1, Lzr0;->h:LsN;

    iget-object v2, v2, LsN;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ExecutorService;

    const-string v3, "executor"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v2, v1, LHU1;->a:Ljava/lang/Object;

    new-instance v2, Ljava/util/ArrayDeque;

    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v2, v1, LHU1;->b:Ljava/lang/Object;

    iput-object v1, p0, LAr0;->a:LHU1;

    new-instance v1, LT41;

    iget-object v2, p1, Lzr0;->w:LTA1;

    invoke-direct {v1, v2}, LT41;-><init>(LTA1;)V

    iput-object v1, p0, LAr0;->c:LT41;

    invoke-static {}, Lpe0;->F()V

    iget-object p1, p1, Lzr0;->f:LtU;

    iput-object p1, p0, LAr0;->d:LtU;

    iget-boolean p1, v0, Lne0;->a:Z

    if-eqz p1, :cond_0

    sget-object p1, Lfr0;->d:Ljava/lang/Object;

    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lfr0;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lfr0;->c:Z

    :cond_0
    return-void
.end method


# virtual methods
.method public final a()Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;
    .locals 12

    iget-object v0, p0, LAr0;->o:Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    if-nez v0, :cond_1

    invoke-virtual {p0}, LAr0;->f()Lmo1;

    move-result-object v1

    iget-object v0, p0, LAr0;->b:Lzr0;

    iget-object v2, v0, Lzr0;->h:LsN;

    invoke-virtual {p0}, LAr0;->b()LbH;

    move-result-object v3

    iget-object v4, v0, Lzr0;->u:Lne0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v0, Lzr0;->u:Lne0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v0, Lzr0;->u:Lne0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v0, Lzr0;->u:Lne0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-boolean v0, LsC2;->g:Z

    if-nez v0, :cond_0

    :try_start_0
    const-class v0, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    const-class v4, Lmo1;

    const-class v5, LV20;

    const-class v6, LbH;

    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const-class v11, LEQ1;

    move-object v8, v7

    move-object v10, v9

    filled-new-array/range {v4 .. v11}, [Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v5, 0x1e

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/16 v5, 0x3e8

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 v8, 0x0

    move-object v5, v4

    filled-new-array/range {v1 .. v8}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.imagepipeline.animated.factory.AnimatedFactory"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    sput-object v0, LsC2;->h:Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    sget-object v0, LsC2;->h:Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    sput-boolean v0, LsC2;->g:Z

    :cond_0
    sget-object v0, LsC2;->h:Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    iput-object v0, p0, LAr0;->o:Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    :cond_1
    iget-object v0, p0, LAr0;->o:Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    return-object v0
.end method

.method public final b()LbH;
    .locals 5

    iget-object v0, p0, LAr0;->e:LZU0;

    if-nez v0, :cond_0

    iget-object v0, p0, LAr0;->b:Lzr0;

    iget-object v1, v0, Lzr0;->x:LW81;

    iget-object v2, v0, Lzr0;->a:LtN;

    iget-object v3, v0, Lzr0;->l:LY81;

    iget-object v4, v0, Lzr0;->b:LyV0;

    iget-object v4, v0, Lzr0;->u:Lne0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v0, Lzr0;->u:Lne0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LV81;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, LV81;-><init>(I)V

    new-instance v1, LZU0;

    invoke-direct {v1, v0, v2}, LZU0;-><init>(LCl2;Lm32;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, p0, LAr0;->e:LZU0;

    :cond_0
    iget-object v0, p0, LAr0;->e:LZU0;

    return-object v0
.end method

.method public final c()Lgz2;
    .locals 4

    iget-object v0, p0, LAr0;->f:Lgz2;

    if-nez v0, :cond_0

    invoke-virtual {p0}, LAr0;->b()LbH;

    move-result-object v0

    iget-object v1, p0, LAr0;->b:Lzr0;

    iget-object v1, v1, Lzr0;->i:LX81;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lsr2;

    const/16 v3, 0x12

    invoke-direct {v2, v1, v3}, Lsr2;-><init>(Ljava/lang/Object;I)V

    new-instance v1, Lgz2;

    const/16 v3, 0x11

    invoke-direct {v1, v3, v0, v2}, Lgz2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v1, p0, LAr0;->f:Lgz2;

    :cond_0
    iget-object v0, p0, LAr0;->f:Lgz2;

    return-object v0
.end method

.method public final d()Lgz2;
    .locals 5

    iget-object v0, p0, LAr0;->h:Lgz2;

    if-nez v0, :cond_1

    iget-object v0, p0, LAr0;->b:Lzr0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, LAr0;->g:LZU0;

    if-nez v1, :cond_0

    iget-object v1, v0, Lzr0;->g:LfO;

    iget-object v2, v0, Lzr0;->l:LY81;

    new-instance v3, Lbz2;

    const/16 v4, 0x14

    invoke-direct {v3, v4}, Lbz2;-><init>(I)V

    new-instance v4, LZU0;

    invoke-direct {v4, v3, v1}, LZU0;-><init>(LCl2;Lm32;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v4, p0, LAr0;->g:LZU0;

    :cond_0
    iget-object v1, p0, LAr0;->g:LZU0;

    iget-object v0, v0, Lzr0;->i:LX81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LO5;

    const/16 v3, 0xf

    invoke-direct {v2, v0, v3}, LO5;-><init>(Ljava/lang/Object;I)V

    new-instance v0, Lgz2;

    const/16 v3, 0x11

    invoke-direct {v0, v3, v1, v2}, Lgz2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, LAr0;->h:Lgz2;

    :cond_1
    iget-object v0, p0, LAr0;->h:Lgz2;

    return-object v0
.end method

.method public final e()Lxr0;
    .locals 23

    move-object/from16 v0, p0

    sget-object v1, LAr0;->q:Lxr0;

    if-nez v1, :cond_7

    new-instance v2, Lxr0;

    iget-object v1, v0, LAr0;->b:Lzr0;

    iget-object v3, v1, Lzr0;->u:Lne0;

    iget-object v5, v1, Lzr0;->d:Landroid/content/Context;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v0, LAr0;->l:LBs1;

    iget-object v6, v0, LAr0;->a:LHU1;

    iget-object v15, v0, LAr0;->d:LtU;

    if-nez v4, :cond_6

    new-instance v19, LBs1;

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v20

    iget-object v4, v0, LAr0;->k:Lxs1;

    if-nez v4, :cond_4

    iget-object v4, v1, Lzr0;->n:Lig;

    iget-object v7, v3, Lne0;->b:Ljava/lang/Object;

    iget-object v7, v4, Lig;->h:Ljava/lang/Object;

    check-cast v7, LYf0;

    if-nez v7, :cond_0

    new-instance v7, LYf0;

    iget-object v8, v4, Lig;->a:Ljava/lang/Object;

    check-cast v8, Lmq1;

    iget-object v9, v8, Lmq1;->d:LY81;

    iget-object v10, v8, Lmq1;->g:Lnq1;

    iget-object v8, v8, Lmq1;->h:LZ81;

    invoke-direct {v7, v9, v10, v8}, LYf0;-><init>(LlZ0;Lnq1;LZ81;)V

    iput-object v7, v4, Lig;->h:Ljava/lang/Object;

    :cond_0
    iget-object v7, v4, Lig;->h:Ljava/lang/Object;

    check-cast v7, LYf0;

    iget-object v8, v0, LAr0;->i:LyQ;

    if-nez v8, :cond_3

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, LAr0;->a()Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    move-result-object v8

    const/4 v9, 0x0

    if-eqz v8, :cond_1

    new-instance v10, LOw2;

    invoke-direct {v10, v8}, LOw2;-><init>(Ljava/lang/Object;)V

    new-instance v11, Lm;

    const/4 v12, 0x3

    invoke-direct {v11, v8, v12}, Lm;-><init>(Ljava/lang/Object;I)V

    goto :goto_0

    :cond_1
    move-object v10, v9

    move-object v11, v10

    :goto_0
    iget-object v8, v1, Lzr0;->u:Lne0;

    iget-boolean v8, v8, Lne0;->a:Z

    if-eqz v8, :cond_2

    new-instance v9, LHU1;

    iget-object v8, v1, Lzr0;->d:Landroid/content/Context;

    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const-string v12, "resources"

    invoke-static {v8, v12}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    iput-object v8, v9, LHU1;->a:Ljava/lang/Object;

    new-instance v8, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v8}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v8, v9, LHU1;->b:Ljava/lang/Object;

    :cond_2
    new-instance v8, LyQ;

    invoke-virtual {v0}, LAr0;->g()Lno1;

    move-result-object v12

    invoke-direct {v8, v10, v11, v9, v12}, LyQ;-><init>(LOw2;Lm;LHU1;Lno1;)V

    iput-object v8, v0, LAr0;->i:LyQ;

    :cond_3
    iget-object v8, v0, LAr0;->i:LyQ;

    iget-object v9, v1, Lzr0;->o:LGU1;

    iget-object v10, v1, Lzr0;->e:LBV;

    iget-boolean v11, v1, Lzr0;->s:Z

    move v12, v11

    iget-object v11, v1, Lzr0;->h:LsN;

    const/4 v13, 0x0

    invoke-virtual {v4, v13}, Lig;->h(I)LHw0;

    move-result-object v13

    invoke-virtual {v4}, Lig;->i()Ldm;

    move-result-object v4

    invoke-virtual {v0}, LAr0;->c()Lgz2;

    move-result-object v14

    move-object/from16 v21, v2

    invoke-virtual {v0}, LAr0;->d()Lgz2;

    move-result-object v2

    move-object/from16 v22, v3

    iget-object v3, v1, Lzr0;->c:LwN;

    move-object/from16 v16, v5

    invoke-virtual {v0}, LAr0;->f()Lmo1;

    move-result-object v5

    move-object/from16 v17, v6

    const-string v6, "byteArrayPool"

    invoke-static {v7, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "imageDecoder"

    invoke-static {v8, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "progressiveJpegConfig"

    invoke-static {v9, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "downsampleMode"

    invoke-static {v10, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "executorSupplier"

    invoke-static {v11, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "pooledByteBufferFactory"

    invoke-static {v13, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "pooledByteStreams"

    invoke-static {v4, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "bitmapMemoryCache"

    invoke-static {v14, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "encodedMemoryCache"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "diskCachesStoreSupplier"

    invoke-static {v15, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "cacheKeyFactory"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "platformBitmapFactory"

    invoke-static {v5, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "closeableReferenceFactory"

    iget-object v6, v0, LAr0;->c:LT41;

    invoke-static {v6, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lxs1;

    move-object/from16 v18, v6

    move-object v6, v7

    move-object v7, v8

    move-object v8, v9

    move-object v9, v10

    move v10, v12

    move-object v12, v13

    move-object v13, v14

    move-object v14, v2

    move-object/from16 v2, v17

    move-object/from16 v17, v5

    move-object/from16 v5, v16

    move-object/from16 v16, v3

    invoke-direct/range {v4 .. v18}, Lxs1;-><init>(Landroid/content/Context;LYf0;LyQ;LGU1;LBV;ZLV20;LHw0;Lgz2;Lgz2;Lm32;LwN;Lmo1;LT41;)V

    move-object v3, v15

    iput-object v4, v0, LAr0;->k:Lxs1;

    goto :goto_1

    :cond_4
    move-object/from16 v21, v2

    move-object/from16 v22, v3

    move-object v2, v6

    move-object v3, v15

    :goto_1
    iget-object v8, v0, LAr0;->k:Lxs1;

    iget-object v9, v1, Lzr0;->m:LCg2;

    iget-boolean v10, v1, Lzr0;->s:Z

    invoke-virtual/range {v22 .. v22}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v12, v1, Lzr0;->e:LBV;

    iget-boolean v13, v1, Lzr0;->v:Z

    iget-object v4, v0, LAr0;->j:LJ21;

    if-nez v4, :cond_5

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v1, Lzr0;->u:Lne0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LJ21;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iput-object v4, v0, LAr0;->j:LJ21;

    :cond_5
    iget-object v14, v0, LAr0;->j:LJ21;

    iget-object v15, v1, Lzr0;->r:Ly00;

    move-object v11, v2

    move-object/from16 v6, v19

    move-object/from16 v7, v20

    invoke-direct/range {v6 .. v15}, LBs1;-><init>(Landroid/content/ContentResolver;Lxs1;LCg2;ZLHU1;LBV;ZLJ21;Ljava/util/Set;)V

    iput-object v6, v0, LAr0;->l:LBs1;

    move-object v15, v3

    goto :goto_2

    :cond_6
    move-object/from16 v21, v2

    move-object v11, v6

    :goto_2
    iget-object v3, v0, LAr0;->l:LBs1;

    iget-object v4, v1, Lzr0;->p:Ljava/util/Set;

    iget-object v5, v1, Lzr0;->q:Ly00;

    iget-object v6, v1, Lzr0;->j:LQJ;

    invoke-virtual {v0}, LAr0;->c()Lgz2;

    move-result-object v7

    invoke-virtual {v0}, LAr0;->d()Lgz2;

    move-result-object v8

    iget-object v10, v1, Lzr0;->c:LwN;

    iget-object v2, v1, Lzr0;->u:Lne0;

    iget-object v2, v2, Lne0;->c:Ljava/lang/Object;

    move-object v12, v2

    check-cast v12, LiU;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v13, v0, LAr0;->b:Lzr0;

    move-object v9, v15

    move-object/from16 v2, v21

    invoke-direct/range {v2 .. v13}, Lxr0;-><init>(LBs1;Ljava/util/Set;Ljava/util/Set;Lm32;Lgz2;Lgz2;Lm32;LwN;LHU1;LiU;Lzr0;)V

    sput-object v2, LAr0;->q:Lxr0;

    :cond_7
    sget-object v1, LAr0;->q:Lxr0;

    return-object v1
.end method

.method public final f()Lmo1;
    .locals 4

    iget-object v0, p0, LAr0;->m:Lpi;

    if-nez v0, :cond_0

    iget-object v0, p0, LAr0;->b:Lzr0;

    iget-object v0, v0, Lzr0;->n:Lig;

    invoke-virtual {p0}, LAr0;->g()Lno1;

    move-result-object v1

    const-string v2, "poolFactory"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "platformDecoder"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "closeableReferenceFactory"

    iget-object v2, p0, LAr0;->c:LT41;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lpi;

    invoke-virtual {v0}, Lig;->g()LIo;

    move-result-object v0

    const-string v3, "getBitmapPool(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v0, v2}, Lpi;-><init>(LIo;LT41;)V

    iput-object v1, p0, LAr0;->m:Lpi;

    :cond_0
    iget-object v0, p0, LAr0;->m:Lpi;

    return-object v0
.end method

.method public final g()Lno1;
    .locals 8

    iget-object v0, p0, LAr0;->n:LHS;

    if-nez v0, :cond_2

    iget-object v0, p0, LAr0;->b:Lzr0;

    iget-object v1, v0, Lzr0;->n:Lig;

    iget-object v2, v0, Lzr0;->u:Lne0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v0, Lzr0;->u:Lne0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, Lzr0;->u:Lne0;

    iget-object v0, v0, Lne0;->d:Ljava/lang/Object;

    check-cast v0, Lf91;

    const-string v2, "poolFactory"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "platformDecoderOptions"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LHS;

    invoke-virtual {v1}, Lig;->g()LIo;

    move-result-object v3

    const-string v4, "getBitmapPool(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, Lig;->a:Ljava/lang/Object;

    check-cast v1, Lmq1;

    iget-object v1, v1, Lmq1;->c:Lnq1;

    iget v1, v1, Lnq1;->d:I

    new-instance v4, Luq1;

    invoke-direct {v4, v1}, Luq1;-><init>(I)V

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v1, :cond_0

    sget-object v6, LtM;->a:Lib;

    const/16 v6, 0x4000

    invoke-static {v6}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v6

    const-string v7, "allocate(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v6}, Luq1;->a(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lcom/facebook/imagepipeline/platform/PreverificationHelper;

    invoke-direct {v1}, Lcom/facebook/imagepipeline/platform/PreverificationHelper;-><init>()V

    iput-object v1, v2, LHS;->b:Ljava/lang/Object;

    iput-object v3, v2, LHS;->a:Ljava/lang/Object;

    instance-of v1, v3, LVX;

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    iput-object v4, v2, LHS;->c:Ljava/lang/Object;

    iput-object v2, p0, LAr0;->n:LHS;

    :cond_2
    iget-object v0, p0, LAr0;->n:LHS;

    return-object v0
.end method
