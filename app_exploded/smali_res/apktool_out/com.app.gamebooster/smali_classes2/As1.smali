.class public final synthetic LAs1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LBs1;


# direct methods
.method public synthetic constructor <init>(LBs1;I)V
    .locals 0

    iput p2, p0, LAs1;->a:I

    iput-object p1, p0, LAs1;->b:LBs1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    iget v0, p0, LAs1;->a:I

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    new-instance v1, Lg6;

    iget-object v0, v0, LBs1;->p:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v2, "getValue(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lus1;

    invoke-direct {v1, v0, v3}, Lg6;-><init>(Lus1;I)V

    return-object v1

    :pswitch_0
    iget-object v0, p0, LAs1;->b:LBs1;

    iget-object v1, v0, LBs1;->b:Lxs1;

    new-instance v4, LwJ;

    iget-object v5, v1, Lxs1;->j:LHw0;

    sget-object v6, LSt;->a:LSt;

    invoke-direct {v4, v6, v5, v2}, LwJ;-><init>(Ljava/util/concurrent/Executor;LHw0;I)V

    new-instance v5, Lg6;

    invoke-direct {v5, v4, v2}, Lg6;-><init>(Lus1;I)V

    iget-object v2, v0, LBs1;->h:LPr0;

    invoke-virtual {v1, v5, v3, v2}, Lxs1;->a(Lus1;ZLPr0;)LEH1;

    move-result-object v1

    invoke-virtual {v0, v1}, LBs1;->e(Lus1;)Lus1;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LAs1;->b:LBs1;

    iget-object v1, v0, LBs1;->b:Lxs1;

    new-instance v4, LsQ0;

    iget-object v5, v1, Lxs1;->i:LV20;

    check-cast v5, LsN;

    iget-object v5, v5, LsN;->e:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/ExecutorService;

    iget-object v6, v1, Lxs1;->j:LHw0;

    iget-object v7, v1, Lxs1;->c:Landroid/content/res/AssetManager;

    invoke-direct {v4, v5, v6, v7}, LsQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/res/AssetManager;)V

    new-instance v5, LxQ0;

    iget-object v6, v1, Lxs1;->i:LV20;

    check-cast v6, LsN;

    iget-object v6, v6, LsN;->e:Ljava/lang/Object;

    check-cast v6, Ljava/util/concurrent/ExecutorService;

    iget-object v7, v1, Lxs1;->j:LHw0;

    iget-object v1, v1, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v5, v6, v7, v1}, LxQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;)V

    new-array v1, v3, [LBa2;

    aput-object v5, v1, v2

    invoke-virtual {v0, v4, v1}, LBs1;->f(LzQ0;[LBa2;)Lus1;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LAs1;->b:LBs1;

    iget-object v1, v0, LBs1;->b:Lxs1;

    new-instance v4, LsQ0;

    iget-object v5, v1, Lxs1;->i:LV20;

    check-cast v5, LsN;

    iget-object v5, v5, LsN;->e:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/ExecutorService;

    iget-object v6, v1, Lxs1;->j:LHw0;

    iget-object v7, v1, Lxs1;->b:Landroid/content/res/Resources;

    invoke-direct {v4, v5, v6, v7}, LsQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/res/Resources;)V

    new-instance v5, LxQ0;

    iget-object v6, v1, Lxs1;->i:LV20;

    check-cast v6, LsN;

    iget-object v6, v6, LsN;->e:Ljava/lang/Object;

    check-cast v6, Ljava/util/concurrent/ExecutorService;

    iget-object v7, v1, Lxs1;->j:LHw0;

    iget-object v1, v1, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v5, v6, v7, v1}, LxQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;)V

    new-array v1, v3, [LBa2;

    aput-object v5, v1, v2

    invoke-virtual {v0, v4, v1}, LBs1;->f(LzQ0;[LBa2;)Lus1;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v0, p0, LAs1;->b:LBs1;

    iget-object v1, v0, LBs1;->b:Lxs1;

    new-instance v4, LuQ0;

    iget-object v5, v1, Lxs1;->i:LV20;

    check-cast v5, LsN;

    iget-object v5, v5, LsN;->e:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/ExecutorService;

    iget-object v6, v1, Lxs1;->j:LHw0;

    iget-object v7, v1, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v4, v5, v6, v7, v3}, LuQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;I)V

    new-instance v5, LxQ0;

    iget-object v6, v1, Lxs1;->i:LV20;

    check-cast v6, LsN;

    iget-object v6, v6, LsN;->e:Ljava/lang/Object;

    check-cast v6, Ljava/util/concurrent/ExecutorService;

    iget-object v7, v1, Lxs1;->j:LHw0;

    iget-object v1, v1, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v5, v6, v7, v1}, LxQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;)V

    new-array v1, v3, [LBa2;

    aput-object v5, v1, v2

    invoke-virtual {v0, v4, v1}, LBs1;->f(LzQ0;[LBa2;)Lus1;

    move-result-object v0

    return-object v0

    :pswitch_4
    iget-object v0, p0, LAs1;->b:LBs1;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v1, v3, :cond_0

    iget-object v1, v0, LBs1;->b:Lxs1;

    new-instance v3, LFQ0;

    iget-object v4, v1, Lxs1;->i:LV20;

    check-cast v4, LsN;

    iget-object v4, v4, LsN;->c:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/ExecutorService;

    iget-object v1, v1, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v3, v4, v1, v2}, LFQ0;-><init>(Ljava/util/concurrent/Executor;Landroid/content/ContentResolver;I)V

    invoke-virtual {v0, v3}, LBs1;->d(Lus1;)Lus1;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/Throwable;

    const-string v1, "Unreachable exception. Just to make linter happy for the lazy block."

    invoke-direct {v0, v1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_5
    iget-object v0, p0, LAs1;->b:LBs1;

    iget-object v4, v0, LBs1;->b:Lxs1;

    new-instance v5, LuQ0;

    iget-object v6, v4, Lxs1;->i:LV20;

    check-cast v6, LsN;

    iget-object v6, v6, LsN;->e:Ljava/lang/Object;

    check-cast v6, Ljava/util/concurrent/ExecutorService;

    iget-object v7, v4, Lxs1;->j:LHw0;

    iget-object v8, v4, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v5, v6, v7, v8, v2}, LuQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;I)V

    new-instance v6, LvQ0;

    iget-object v8, v4, Lxs1;->i:LV20;

    move-object v9, v8

    check-cast v9, LsN;

    iget-object v9, v9, LsN;->e:Ljava/lang/Object;

    check-cast v9, Ljava/util/concurrent/ExecutorService;

    iget-object v4, v4, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v6, v9, v7, v4}, LvQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;)V

    new-instance v9, LxQ0;

    check-cast v8, LsN;

    iget-object v8, v8, LsN;->e:Ljava/lang/Object;

    check-cast v8, Ljava/util/concurrent/ExecutorService;

    invoke-direct {v9, v8, v7, v4}, LxQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;)V

    new-array v1, v1, [LBa2;

    aput-object v6, v1, v2

    aput-object v9, v1, v3

    invoke-virtual {v0, v5, v1}, LBs1;->f(LzQ0;[LBa2;)Lus1;

    move-result-object v0

    return-object v0

    :pswitch_6
    iget-object v0, p0, LAs1;->b:LBs1;

    iget-object v1, v0, LBs1;->b:Lxs1;

    new-instance v2, LFQ0;

    iget-object v4, v1, Lxs1;->i:LV20;

    check-cast v4, LsN;

    iget-object v4, v4, LsN;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/ExecutorService;

    iget-object v1, v1, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v2, v4, v1, v3}, LFQ0;-><init>(Ljava/util/concurrent/Executor;Landroid/content/ContentResolver;I)V

    invoke-virtual {v0, v2}, LBs1;->d(Lus1;)Lus1;

    move-result-object v0

    return-object v0

    :pswitch_7
    iget-object v0, p0, LAs1;->b:LBs1;

    iget-object v1, v0, LBs1;->b:Lxs1;

    new-instance v4, LwJ;

    iget-object v5, v1, Lxs1;->i:LV20;

    check-cast v5, LsN;

    iget-object v5, v5, LsN;->e:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/ExecutorService;

    iget-object v6, v1, Lxs1;->j:LHw0;

    const-string v7, "executor"

    invoke-static {v5, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "pooledByteBufferFactory"

    invoke-static {v6, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v4, v5, v6, v3}, LwJ;-><init>(Ljava/util/concurrent/Executor;LHw0;I)V

    new-instance v5, LxQ0;

    iget-object v6, v1, Lxs1;->i:LV20;

    check-cast v6, LsN;

    iget-object v6, v6, LsN;->e:Ljava/lang/Object;

    check-cast v6, Ljava/util/concurrent/ExecutorService;

    iget-object v7, v1, Lxs1;->j:LHw0;

    iget-object v1, v1, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v5, v6, v7, v1}, LxQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;)V

    new-array v1, v3, [LBa2;

    aput-object v5, v1, v2

    invoke-virtual {v0, v4, v1}, LBs1;->f(LzQ0;[LBa2;)Lus1;

    move-result-object v0

    return-object v0

    :pswitch_8
    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    iget-object v1, v0, LBs1;->b:Lxs1;

    new-instance v3, LuQ0;

    iget-object v4, v1, Lxs1;->i:LV20;

    check-cast v4, LsN;

    iget-object v4, v4, LsN;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/ExecutorService;

    iget-object v5, v1, Lxs1;->j:LHw0;

    iget-object v1, v1, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-direct {v3, v4, v5, v1, v2}, LuQ0;-><init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;I)V

    invoke-virtual {v0, v3}, LBs1;->g(Lus1;)LFo;

    move-result-object v1

    iget-object v0, v0, LBs1;->e:LHU1;

    new-instance v2, LW92;

    invoke-direct {v2, v1, v0}, LW92;-><init>(Lus1;LHU1;)V

    return-object v2

    :pswitch_9
    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    iget-object v1, v0, LBs1;->b:Lxs1;

    new-instance v2, LwJ;

    iget-object v4, v1, Lxs1;->i:LV20;

    check-cast v4, LsN;

    iget-object v4, v4, LsN;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/ExecutorService;

    iget-object v1, v1, Lxs1;->j:LHw0;

    const-string v5, "executor"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "pooledByteBufferFactory"

    invoke-static {v1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v2, v4, v1, v3}, LwJ;-><init>(Ljava/util/concurrent/Executor;LHw0;I)V

    invoke-virtual {v0, v2}, LBs1;->g(Lus1;)LFo;

    move-result-object v1

    iget-object v0, v0, LBs1;->e:LHU1;

    new-instance v2, LW92;

    invoke-direct {v2, v1, v0}, LW92;-><init>(Lus1;LHU1;)V

    return-object v2

    :pswitch_a
    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    iget-object v2, v0, LBs1;->b:Lxs1;

    iget-object v0, v0, LBs1;->p:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v3, "getValue(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lus1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lg6;

    invoke-direct {v2, v0, v1}, Lg6;-><init>(Lus1;I)V

    return-object v2

    :pswitch_b
    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    iget-object v4, v0, LBs1;->c:LCg2;

    monitor-enter v0

    :try_start_0
    const-string v5, "networkFetcher"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lpe0;->F()V

    iget-object v5, v0, LBs1;->b:Lxs1;

    new-instance v6, LmU;

    iget-object v7, v5, Lxs1;->j:LHw0;

    iget-object v5, v5, Lxs1;->d:LYf0;

    invoke-direct {v6, v7, v5, v4, v1}, LmU;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v6}, LBs1;->g(Lus1;)LFo;

    move-result-object v1

    new-instance v4, Lg6;

    invoke-direct {v4, v1, v2}, Lg6;-><init>(Lus1;I)V

    iget-object v1, v0, LBs1;->b:Lxs1;

    iget-boolean v5, v0, LBs1;->d:Z

    if-eqz v5, :cond_1

    iget-object v5, v0, LBs1;->f:LBV;

    sget-object v6, LBV;->c:LBV;

    if-eq v5, v6, :cond_1

    move v2, v3

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v3, v0, LBs1;->h:LPr0;

    invoke-virtual {v1, v4, v2, v3}, Lxs1;->a(Lus1;ZLPr0;)LEH1;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1

    :pswitch_c
    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    iget-object v2, v0, LBs1;->b:Lxs1;

    iget-object v0, v0, LBs1;->l:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v3, "getValue(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lus1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lg6;

    invoke-direct {v2, v0, v1}, Lg6;-><init>(Lus1;I)V

    return-object v2

    :pswitch_d
    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    iget-object v1, v0, LBs1;->b:Lxs1;

    iget-object v2, v0, LBs1;->n:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lus1;

    iget-object v0, v0, LBs1;->e:LHU1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LW92;

    invoke-direct {v1, v2, v0}, LW92;-><init>(Lus1;LHU1;)V

    return-object v1

    :pswitch_e
    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    iget-object v1, v0, LBs1;->n:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lus1;

    invoke-virtual {v0, v1}, LBs1;->e(Lus1;)Lus1;

    move-result-object v0

    return-object v0

    :pswitch_f
    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    new-instance v1, Lg6;

    iget-object v0, v0, LBs1;->q:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v2, "getValue(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lus1;

    invoke-direct {v1, v0, v3}, Lg6;-><init>(Lus1;I)V

    return-object v1

    :pswitch_10
    iget-object v0, p0, LAs1;->b:LBs1;

    invoke-static {}, Lpe0;->F()V

    new-instance v1, Lg6;

    iget-object v0, v0, LBs1;->l:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v2, "getValue(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lus1;

    invoke-direct {v1, v0, v3}, Lg6;-><init>(Lus1;I)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
