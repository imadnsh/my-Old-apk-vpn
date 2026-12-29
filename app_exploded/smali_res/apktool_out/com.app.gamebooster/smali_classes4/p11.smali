.class public abstract Lp11;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    sput-object v0, Lp11;->a:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static final a(Ljava/lang/Class;)LrK1;
    .locals 46

    const-string v0, "<this>"

    move-object/from16 v1, p0

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LcF1;->d(Ljava/lang/Class;)Ljava/lang/ClassLoader;

    move-result-object v0

    new-instance v1, Lir2;

    invoke-direct {v1, v0}, Lir2;-><init>(Ljava/lang/ClassLoader;)V

    sget-object v2, Lp11;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/ref/WeakReference;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LrK1;

    if-eqz v4, :cond_0

    return-object v4

    :cond_0
    invoke-virtual {v2, v1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_1
    sget-object v21, LZ81;->h:LZ81;

    new-instance v3, Lty2;

    invoke-direct {v3, v0}, Lty2;-><init>(Ljava/lang/Object;)V

    new-instance v4, Lty2;

    const-class v5, LTi2;

    invoke-virtual {v5}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v5

    const-string v6, "getClassLoader(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v4, v5}, Lty2;-><init>(Ljava/lang/Object;)V

    new-instance v5, LOw2;

    invoke-direct {v5, v0}, LOw2;-><init>(Ljava/lang/Object;)V

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "runtime module for "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v11, LyV0;->x:LyV0;

    sget-object v31, LU81;->k:LU81;

    const-string v6, "moduleName"

    invoke-static {v0, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v6, LyR0;

    const-string v7, "DeserializationComponentsForJava.ModuleData"

    invoke-direct {v6, v7}, LyR0;-><init>(Ljava/lang/String;)V

    new-instance v7, LQC0;

    sget-object v8, LOC0;->a:[LOC0;

    invoke-direct {v7, v6}, LQC0;-><init>(LyR0;)V

    new-instance v8, Lt11;

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "<"

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x3e

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo41;->g(Ljava/lang/String;)Lo41;

    move-result-object v0

    const/16 v9, 0x38

    invoke-direct {v8, v0, v6, v7, v9}, Lt11;-><init>(Lo41;LyR0;LhI0;I)V

    iget-object v9, v6, LyR0;->a:LDU1;

    invoke-interface {v9}, LDU1;->lock()V

    :try_start_0
    iget-object v0, v7, LhI0;->a:Lt11;

    if-nez v0, :cond_9

    iput-object v8, v7, LhI0;->a:Lt11;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v9}, LDU1;->unlock()V

    new-instance v0, LNC0;

    const/4 v9, 0x0

    invoke-direct {v0, v8, v9}, LNC0;-><init>(Lt11;I)V

    iput-object v0, v7, LQC0;->f:LNC0;

    new-instance v26, LbS;

    invoke-direct/range {v26 .. v26}, Ljava/lang/Object;-><init>()V

    new-instance v32, LQU1;

    invoke-direct/range {v32 .. v32}, Ljava/lang/Object;-><init>()V

    new-instance v14, LTs;

    invoke-direct {v14, v6, v8}, LTs;-><init>(LyR0;Ls11;)V

    sget-object v33, LyV0;->w:LyV0;

    new-instance v0, LAI0;

    const/16 v10, 0x9

    const/4 v12, 0x1

    invoke-direct {v0, v12, v10, v9}, LAI0;-><init>(III)V

    new-instance v10, LiV1;

    sget-object v13, LpA0;->d:LqA0;

    iget-object v15, v13, LqA0;->b:LAI0;

    if-eqz v15, :cond_2

    iget v15, v15, LAI0;->d:I

    iget v12, v0, LAI0;->d:I

    sub-int/2addr v15, v12

    if-gtz v15, :cond_2

    iget-object v12, v13, LqA0;->c:LiH1;

    goto :goto_0

    :cond_2
    iget-object v12, v13, LqA0;->a:LiH1;

    :goto_0
    const-string v13, "globalReportLevel"

    invoke-static {v12, v13}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v13, LiH1;->c:LiH1;

    if-ne v12, v13, :cond_3

    const/4 v13, 0x0

    goto :goto_1

    :cond_3
    move-object v13, v12

    :goto_1
    new-instance v15, LIC0;

    invoke-direct {v15, v12, v13}, LIC0;-><init>(LiH1;LiH1;)V

    new-instance v12, LH;

    const/16 v13, 0xf

    invoke-direct {v12, v0, v13}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v10, v15, v12}, LiV1;-><init>(LIC0;LH;)V

    new-instance v22, LsA0;

    sget-object v27, Lbz2;->i:Lbz2;

    sget-object v29, LwN;->h:LwN;

    new-instance v0, LTk1;

    invoke-direct {v0, v6}, LTk1;-><init>(LyR0;)V

    sget-object v34, LV81;->l:LV81;

    sget-object v35, LyV0;->v:LyV0;

    new-instance v12, LQF1;

    invoke-direct {v12, v8, v14}, LQF1;-><init>(Lt11;LTs;)V

    new-instance v13, LOd;

    invoke-direct {v13, v10}, LOd;-><init>(LiV1;)V

    new-instance v15, LTk1;

    new-instance v9, LX81;

    sget-object v41, LyV0;->u:LyV0;

    move-object/from16 v30, v0

    const/16 v0, 0x1a

    invoke-direct {v9, v0}, LX81;-><init>(I)V

    invoke-direct {v15, v9}, LTk1;-><init>(LX81;)V

    sget-object v40, LTA1;->e:LTA1;

    sget-object v0, LK81;->b:LJ81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v18, LJ81;->b:LL81;

    new-instance v0, LW81;

    const/16 v9, 0x13

    invoke-direct {v0, v9}, LW81;-><init>(I)V

    move-object/from16 v44, v0

    move-object/from16 v25, v3

    move-object/from16 v24, v5

    move-object/from16 v23, v6

    move-object/from16 v36, v8

    move-object/from16 v43, v10

    move-object/from16 v28, v11

    move-object/from16 v37, v12

    move-object/from16 v38, v13

    move-object/from16 v39, v15

    move-object/from16 v42, v18

    invoke-direct/range {v22 .. v44}, LsA0;-><init>(LV02;LOw2;Lty2;LbS;Lbz2;LO10;LwN;LTk1;LU81;LQU1;LyV0;LV81;LyV0;Ls11;LQF1;LOd;LTk1;LTA1;LyV0;LK81;LiV1;LW81;)V

    move-object v3, v7

    move-object/from16 v8, v22

    move-object/from16 v0, v25

    move-object/from16 v5, v26

    move-object/from16 v7, v36

    new-instance v10, LbL0;

    invoke-direct {v10, v8}, LbL0;-><init>(LsA0;)V

    sget-object v8, Lo01;->g:Lo01;

    const-string v12, "metadataVersion"

    invoke-static {v8, v12}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v12, LHw0;

    invoke-direct {v12, v9, v0, v5}, LHw0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v9, LXx2;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    iput-object v0, v9, LXx2;->a:Ljava/lang/Object;

    new-instance v13, LH;

    const/4 v15, 0x0

    invoke-direct {v13, v9, v15}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v6, v13}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object v13

    iput-object v13, v9, LXx2;->b:Ljava/lang/Object;

    iput-object v7, v9, LXx2;->c:Ljava/lang/Object;

    iput-object v14, v9, LXx2;->d:Ljava/lang/Object;

    new-instance v13, LHw0;

    invoke-direct {v13, v7, v14}, LHw0;-><init>(Ls11;LTs;)V

    iput-object v13, v9, LXx2;->e:Ljava/lang/Object;

    sget-object v13, Lo01;->g:Lo01;

    iput-object v13, v9, LXx2;->f:Ljava/lang/Object;

    iput-object v8, v9, LXx2;->f:Ljava/lang/Object;

    sget-object v8, LsQ;->a:LsQ;

    invoke-static {v8}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v20

    iget-object v8, v7, Lt11;->e:LhI0;

    instance-of v13, v8, LQC0;

    if-eqz v13, :cond_4

    check-cast v8, LQC0;

    move-object/from16 v16, v8

    :goto_2
    move-object/from16 v26, v5

    goto :goto_3

    :cond_4
    const/16 v16, 0x0

    goto :goto_2

    :goto_3
    new-instance v5, LMR;

    move-object v8, v12

    sget-object v12, Lbz2;->f:Lbz2;

    if-eqz v16, :cond_5

    invoke-virtual/range {v16 .. v16}, LQC0;->K()LTC0;

    move-result-object v13

    if-eqz v13, :cond_5

    goto :goto_4

    :cond_5
    sget-object v13, LeZ;->b:LeZ;

    :goto_4
    if-eqz v16, :cond_6

    invoke-virtual/range {v16 .. v16}, LQC0;->K()LTC0;

    move-result-object v16

    if-eqz v16, :cond_6

    goto :goto_5

    :cond_6
    sget-object v16, LX81;->i:LX81;

    :goto_5
    sget-object v17, LFD0;->a:LX40;

    new-instance v15, LTk1;

    invoke-direct {v15, v6}, LTk1;-><init>(LyR0;)V

    move-object/from16 v19, v15

    const/16 v22, 0x0

    move-object v15, v13

    sget-object v13, Ls00;->a:Ls00;

    move-object/from16 p0, v3

    move/from16 v24, v22

    move-object/from16 v3, v26

    const/16 v23, 0x1

    move-object/from16 v22, v1

    move-object/from16 v1, v32

    invoke-direct/range {v5 .. v21}, LMR;-><init>(LyR0;Ls11;Lax;LBd;LXj1;LO10;LX80;Ljava/lang/Iterable;LTs;Lm6;Lpo1;LX40;LK81;LTk1;Ljava/util/List;Lu10;)V

    iput-object v5, v3, LbS;->a:LMR;

    new-instance v8, LT41;

    const/16 v9, 0x10

    invoke-direct {v8, v10, v9}, LT41;-><init>(Ljava/lang/Object;I)V

    iput-object v8, v1, LQU1;->a:Ljava/lang/Object;

    new-instance v1, LVC0;

    invoke-virtual/range {p0 .. p0}, LQC0;->K()LTC0;

    move-result-object v8

    invoke-virtual/range {p0 .. p0}, LQC0;->K()LTC0;

    move-result-object v9

    new-instance v11, LTk1;

    invoke-direct {v11, v6}, LTk1;-><init>(LyR0;)V

    const-string v12, "additionalClassPartsProvider"

    invoke-static {v8, v12}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "platformDependentDeclarationFilter"

    invoke-static {v9, v12}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v6, v4, v7}, LVC0;-><init>(LyR0;Lty2;Lt11;)V

    new-instance v32, LMR;

    new-instance v4, Lsr2;

    const/16 v12, 0xe

    invoke-direct {v4, v1, v12}, Lsr2;-><init>(Ljava/lang/Object;I)V

    new-instance v12, LbA2;

    sget-object v13, Lur;->m:Lur;

    invoke-direct {v12, v7, v14, v13}, LbA2;-><init>(Ls11;LTs;LMQ1;)V

    new-instance v15, Ltr;

    invoke-direct {v15, v6, v7}, Ltr;-><init>(LyR0;Lt11;)V

    move-object/from16 v37, v1

    new-instance v1, LMC0;

    invoke-direct {v1, v6, v7}, LMC0;-><init>(LyR0;Lt11;)V

    move-object/from16 p0, v1

    const/4 v1, 0x2

    move-object/from16 v35, v4

    new-array v4, v1, [Lfx;

    aput-object v15, v4, v24

    aput-object p0, v4, v23

    invoke-static {v4}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    move-object/from16 v38, v4

    check-cast v38, Ljava/lang/Iterable;

    iget-object v4, v13, LMQ1;->a:LX40;

    const/high16 v45, 0x40000

    move-object/from16 v42, v4

    move-object/from16 v33, v6

    move-object/from16 v34, v7

    move-object/from16 v40, v8

    move-object/from16 v41, v9

    move-object/from16 v44, v11

    move-object/from16 v36, v12

    move-object/from16 v39, v14

    move-object/from16 v43, v18

    invoke-direct/range {v32 .. v45}, LMR;-><init>(LyR0;Ls11;Lsr2;LbA2;LXj1;Ljava/lang/Iterable;LTs;Lm6;Lpo1;LX40;LK81;LTk1;I)V

    move-object/from16 v6, v32

    move-object/from16 v4, v37

    iput-object v6, v4, LVC0;->c:LMR;

    filled-new-array {v7}, [Lt11;

    move-result-object v6

    invoke-static {v6}, Lli;->P0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    new-instance v8, Lr11;

    invoke-direct {v8, v6}, Lr11;-><init>(Ljava/util/List;)V

    iput-object v8, v7, Lt11;->h:Lr11;

    new-instance v6, LpC;

    new-array v1, v1, [LXj1;

    aput-object v10, v1, v24

    aput-object v4, v1, v23

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v8, "CompositeProvider@RuntimeModuleData for "

    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v6, v1, v4}, LpC;-><init>(Ljava/util/List;Ljava/lang/String;)V

    iput-object v6, v7, Lt11;->i:LXj1;

    new-instance v1, LrK1;

    new-instance v4, LjU;

    invoke-direct {v4, v3, v0}, LjU;-><init>(LbS;Lty2;)V

    invoke-direct {v1, v5, v4}, LrK1;-><init>(LMR;LjU;)V

    :goto_6
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    move-object/from16 v3, v22

    invoke-virtual {v2, v3, v0}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/ref/WeakReference;

    if-nez v0, :cond_7

    return-object v1

    :cond_7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LrK1;

    if-eqz v4, :cond_8

    return-object v4

    :cond_8
    invoke-virtual {v2, v3, v0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-object/from16 v22, v3

    goto :goto_6

    :cond_9
    move-object/from16 p0, v7

    move-object v7, v8

    :try_start_1
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Built-ins module is already set: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v3, p0

    iget-object v2, v3, LhI0;->a:Lt11;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " (attempting to reset to "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    :try_start_2
    iget-object v1, v6, LyR0;->b:LeZ;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v0

    invoke-interface {v9}, LDU1;->unlock()V

    throw v0
.end method
