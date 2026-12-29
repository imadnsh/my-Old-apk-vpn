.class public final Lco1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm32;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lxr0;

.field public final c:LOk;


# direct methods
.method public constructor <init>(Landroid/content/Context;LO5;)V
    .locals 22

    move-object/from16 v1, p0

    sget-object v0, LAr0;->p:LAr0;

    const-string v2, "ImagePipelineFactory was not initialized!"

    invoke-static {v0, v2}, LGa2;->n(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    move-object/from16 v2, p1

    iput-object v2, v1, Lco1;->a:Landroid/content/Context;

    invoke-virtual {v0}, LAr0;->e()Lxr0;

    move-result-object v3

    iput-object v3, v1, Lco1;->b:Lxr0;

    new-instance v4, LOk;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iput-object v4, v1, Lco1;->c:LOk;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const-class v5, LyQ;

    monitor-enter v5

    :try_start_0
    sget-object v6, LyQ;->g:LyQ;

    if-nez v6, :cond_0

    new-instance v6, LyQ;

    const/4 v7, 0x0

    invoke-direct {v6, v7}, LyQ;-><init>(I)V

    sput-object v6, LyQ;->g:LyQ;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    :cond_0
    :goto_0
    sget-object v6, LyQ;->g:LyQ;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v5

    invoke-virtual {v0}, LAr0;->a()Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    move-result-object v5

    if-nez v5, :cond_1

    const/4 v1, 0x0

    goto/16 :goto_1

    :cond_1
    iget-object v8, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->h:LqN;

    if-nez v8, :cond_4

    new-instance v8, Lxc;

    const/4 v9, 0x0

    invoke-direct {v8, v9}, Lxc;-><init>(I)V

    iget-object v9, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->i:LEQ1;

    if-nez v9, :cond_2

    new-instance v9, LGP;

    iget-object v10, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->b:LV20;

    check-cast v10, LsN;

    iget-object v10, v10, LsN;->b:Ljava/lang/Object;

    check-cast v10, Ljava/util/concurrent/ExecutorService;

    invoke-direct {v9, v10}, LGP;-><init>(Ljava/util/concurrent/Executor;)V

    :cond_2
    move-object v12, v9

    new-instance v9, Lxc;

    const/4 v10, 0x1

    invoke-direct {v9, v10}, Lxc;-><init>(I)V

    move-object/from16 v17, v9

    new-instance v9, LqN;

    iget-object v10, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->f:Lty2;

    if-nez v10, :cond_3

    new-instance v10, Lty2;

    invoke-direct {v10, v5}, Lty2;-><init>(Ljava/lang/Object;)V

    iput-object v10, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->f:Lty2;

    :cond_3
    iget-object v10, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->f:Lty2;

    invoke-static {}, Lxi2;->e()Lxi2;

    move-result-object v11

    invoke-static {}, Lcom/facebook/common/time/RealtimeSinceBootClock;->get()Lcom/facebook/common/time/RealtimeSinceBootClock;

    move-result-object v13

    iget-object v14, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->a:Lmo1;

    iget-object v15, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->c:LbH;

    iget-boolean v7, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->k:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    new-instance v1, LiU;

    move-object/from16 v16, v8

    const/4 v8, 0x1

    invoke-direct {v1, v7, v8}, LiU;-><init>(Ljava/lang/Object;I)V

    iget-boolean v7, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->d:Z

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    new-instance v8, LiU;

    move-object/from16 v18, v1

    const/4 v1, 0x1

    invoke-direct {v8, v7, v1}, LiU;-><init>(Ljava/lang/Object;I)V

    iget v1, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->j:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v7, LiU;

    move-object/from16 v19, v8

    const/4 v8, 0x1

    invoke-direct {v7, v1, v8}, LiU;-><init>(Ljava/lang/Object;I)V

    iget v1, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->l:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v8, LiU;

    move-object/from16 v20, v7

    const/4 v7, 0x1

    invoke-direct {v8, v1, v7}, LiU;-><init>(Ljava/lang/Object;I)V

    move-object/from16 v21, v8

    invoke-direct/range {v9 .. v21}, LqN;-><init>(Luc;Lxi2;LEQ1;Lcom/facebook/common/time/RealtimeSinceBootClock;Lmo1;LbH;Lxc;Lxc;LiU;LiU;LiU;LiU;)V

    iput-object v9, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->h:LqN;

    :cond_4
    iget-object v1, v5, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->h:LqN;

    :goto_1
    iget-object v0, v0, LAr0;->b:Lzr0;

    iget-object v0, v0, Lzr0;->u:Lne0;

    iget-boolean v0, v0, Lne0;->a:Z

    if-eqz v0, :cond_5

    new-instance v7, La91;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    goto :goto_2

    :cond_5
    const/4 v7, 0x0

    :goto_2
    invoke-static {}, Lxi2;->e()Lxi2;

    move-result-object v0

    iget-object v3, v3, Lxr0;->f:LdZ0;

    move-object/from16 v5, p2

    iget-object v5, v5, LO5;->b:Ljava/lang/Object;

    check-cast v5, LiU;

    iput-object v2, v4, LOk;->a:Ljava/lang/Object;

    iput-object v6, v4, LOk;->b:Ljava/lang/Object;

    iput-object v1, v4, LOk;->c:Ljava/lang/Object;

    iput-object v7, v4, LOk;->d:Ljava/lang/Object;

    iput-object v0, v4, LOk;->e:Ljava/lang/Object;

    iput-object v3, v4, LOk;->f:Ljava/lang/Object;

    iput-object v5, v4, LOk;->g:Ljava/lang/Object;

    return-void

    :goto_3
    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method


# virtual methods
.method public final a()Lbo1;
    .locals 4

    new-instance v0, Lbo1;

    iget-object v1, p0, Lco1;->c:LOk;

    iget-object v2, p0, Lco1;->b:Lxr0;

    iget-object v3, p0, Lco1;->a:Landroid/content/Context;

    invoke-direct {v0, v3, v1, v2}, Lbo1;-><init>(Landroid/content/Context;LOk;Lxr0;)V

    return-object v0
.end method

.method public final bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lco1;->a()Lbo1;

    move-result-object v0

    return-object v0
.end method
