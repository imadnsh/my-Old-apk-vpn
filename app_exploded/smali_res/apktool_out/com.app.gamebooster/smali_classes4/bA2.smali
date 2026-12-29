.class public final LbA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBd;
.implements LLd;
.implements Lat;
.implements LLQ1;
.implements Lokhttp3/Callback;
.implements LFk0;
.implements LxY0;
.implements LsX;
.implements Lq41;
.implements LTm1;
.implements LC50;


# static fields
.field public static c:LbA2;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 9

    sparse-switch p1, :sswitch_data_0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;

    .line 8
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    iput-object p1, p0, LbA2;->b:Ljava/lang/Object;

    return-void

    .line 9
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance p1, LX31;

    const/16 v0, 0x10

    new-array v0, v0, [Landroidx/compose/ui/node/LayoutNode;

    invoke-direct {p1, v0}, LX31;-><init>([Ljava/lang/Object;)V

    .line 11
    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;

    return-void

    .line 12
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;

    return-void

    .line 14
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    sget-object v1, Lsh0;->b:Lnf2;

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    .line 16
    new-instance v0, Ljd;

    .line 17
    iget-object p1, v1, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    .line 18
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Lpd;

    const-wide/high16 v4, -0x8000000000000000L

    const-wide/high16 v6, -0x8000000000000000L

    const/4 v8, 0x0

    .line 19
    invoke-direct/range {v0 .. v8}, Ljd;-><init>(Lmf2;Ljava/lang/Object;Lpd;JJZ)V

    .line 20
    iput-object v0, p0, LbA2;->b:Ljava/lang/Object;

    return-void

    .line 21
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;

    return-void

    .line 23
    :sswitch_4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;

    return-void

    .line 25
    :sswitch_5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;

    .line 27
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LbA2;->b:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x9 -> :sswitch_5
        0xa -> :sswitch_4
        0x10 -> :sswitch_3
        0x13 -> :sswitch_2
        0x14 -> :sswitch_1
        0x19 -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(Landroid/animation/Animator;)V
    .locals 1

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, LbA2;->a:Ljava/lang/Object;

    .line 35
    new-instance v0, Landroid/animation/AnimatorSet;

    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    iput-object v0, p0, LbA2;->b:Ljava/lang/Object;

    .line 36
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    return-void
.end method

.method public constructor <init>(Landroid/view/animation/Animation;)V
    .locals 0

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 32
    iput-object p1, p0, LbA2;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;

    iput-object p2, p0, LbA2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;

    .line 29
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, LbA2;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ls11;LTs;LMQ1;)V
    .locals 1

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "protocol"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p3, p0, LbA2;->a:Ljava/lang/Object;

    .line 5
    new-instance p3, LHw0;

    invoke-direct {p3, p1, p2}, LHw0;-><init>(Ls11;LTs;)V

    iput-object p3, p0, LbA2;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(ZLjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput-object p2, p0, LbA2;->b:Ljava/lang/Object;

    iput-object p3, p0, LbA2;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static A()LbA2;
    .locals 3

    sget-object v0, LbA2;->c:LbA2;

    if-nez v0, :cond_1

    const-class v0, LbA2;

    monitor-enter v0

    :try_start_0
    sget-object v1, LbA2;->c:LbA2;

    if-nez v1, :cond_0

    new-instance v1, LbA2;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LbA2;-><init>(I)V

    sput-object v1, LbA2;->c:LbA2;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_2
    sget-object v0, LbA2;->c:LbA2;

    return-object v0
.end method

.method public static J(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 10

    iget v0, p0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez v0, :cond_b

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->d:LrJ0;

    sget-object v1, LrJ0;->e:LrJ0;

    const/4 v2, 0x0

    if-ne v0, v1, :cond_a

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->q()Z

    move-result v0

    if-nez v0, :cond_a

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v0

    if-nez v0, :cond_a

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz v0, :cond_0

    goto/16 :goto_5

    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_5

    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v0, LqN;->g:Ljava/lang/Object;

    check-cast v1, Lg11;

    invoke-virtual {v1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v1

    const/16 v3, 0x100

    and-int/2addr v1, v3

    if-eqz v1, :cond_a

    iget-object v0, v0, LqN;->g:Ljava/lang/Object;

    check-cast v0, Lg11;

    :goto_0
    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v1

    and-int/2addr v1, v3

    if-eqz v1, :cond_9

    const/4 v1, 0x0

    move-object v4, v0

    move-object v5, v1

    :goto_1
    if-eqz v4, :cond_9

    instance-of v6, v4, LFh0;

    if-eqz v6, :cond_2

    check-cast v4, LFh0;

    invoke-static {v4, v3}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v6

    invoke-interface {v4, v6}, LFh0;->A(Lk91;)V

    goto :goto_4

    :cond_2
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/2addr v6, v3

    if-eqz v6, :cond_8

    instance-of v6, v4, LLQ;

    if-eqz v6, :cond_8

    move-object v6, v4

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    move v7, v2

    :goto_2
    const/4 v8, 0x1

    if-eqz v6, :cond_7

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v3

    if-eqz v9, :cond_6

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v8, :cond_3

    move-object v4, v6

    goto :goto_3

    :cond_3
    if-nez v5, :cond_4

    new-instance v5, LX31;

    const/16 v8, 0x10

    new-array v8, v8, [Lg11;

    invoke-direct {v5, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v4, :cond_5

    invoke-virtual {v5, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v1

    :cond_5
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_6
    :goto_3
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_2

    :cond_7
    if-ne v7, v8, :cond_8

    goto :goto_1

    :cond_8
    :goto_4
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_1

    :cond_9
    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v1

    and-int/2addr v1, v3

    if-eqz v1, :cond_a

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_a
    :goto_5
    iput-boolean v2, p0, Landroidx/compose/ui/node/LayoutNode;->P:Z

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object p0

    iget-object v0, p0, LX31;->a:[Ljava/lang/Object;

    iget p0, p0, LX31;->c:I

    :goto_6
    if-ge v2, p0, :cond_b

    aget-object v1, v0, v2

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v1}, LbA2;->J(Landroidx/compose/ui/node/LayoutNode;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_6

    :cond_b
    return-void
.end method


# virtual methods
.method public declared-synchronized B(Landroid/content/Context;)Lorg/json/JSONObject;
    .locals 1

    monitor-enter p0

    :try_start_0
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object p1

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object p1

    const-string v0, "counter_pm_total_active_time"

    invoke-virtual {p1, v0}, LXx2;->j(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :try_start_1
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LGw2;

    iget-object p1, p1, LGw2;->d:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catch_0
    :try_start_3
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_0
    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public C(ILrY0;LYP0;LhY0;)V
    .locals 6

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object p1, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p1, LGY0;

    iget-object p1, p1, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LCY0;

    const/4 v5, 0x2

    move-object v1, p0

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, LCY0;-><init>(LbA2;Landroid/util/Pair;LYP0;LhY0;I)V

    invoke-interface {p1, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public declared-synchronized D(Landroid/content/Context;)Ljava/lang/Long;
    .locals 7

    const-string v0, "F_PM_TOTAL_ACTIVE_TIME"

    monitor-enter p0

    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {p0, p1}, LbA2;->B(Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_0

    :try_start_1
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_4

    :catch_0
    move-exception p1

    :try_start_2
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_3

    :cond_0
    :goto_0
    const-wide/16 v3, 0x0

    :goto_1
    iget-object p1, p0, LbA2;->a:Ljava/lang/Object;

    check-cast p1, Ljava/util/HashMap;

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LbA2;->a:Ljava/lang/Object;

    check-cast p1, Ljava/util/HashMap;

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LbA2;->a:Ljava/lang/Object;

    check-cast p1, Ljava/util/HashMap;

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    goto :goto_2

    :cond_1
    move-wide v5, v1

    :goto_2
    sub-long/2addr v1, v5

    add-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object p1

    :goto_3
    :try_start_3
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    const/4 p1, 0x0

    return-object p1

    :goto_4
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public E(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public declared-synchronized F(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ExecutorService;

    new-instance v1, LXz2;

    invoke-direct {v1, p2, p1}, LXz2;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public G(I[B)Ljava/lang/String;
    .locals 7

    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, [B

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    array-length v2, v0

    add-int/2addr v2, p1

    new-array v2, v2, [B

    array-length v3, v0

    invoke-static {v0, v1, v2, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    array-length v3, v0

    invoke-static {p2, v1, v2, v3, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    array-length p2, v0

    add-int/2addr p1, p2

    move-object p2, v2

    :cond_0
    invoke-static {p2, v1, p1}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    move-result-object v0

    const/4 v2, 0x0

    move v3, v1

    move v4, v3

    move-object v5, v2

    :goto_0
    if-nez v3, :cond_1

    const/4 v6, 0x4

    if-ge v4, v6, :cond_1

    :try_start_0
    iget-object v6, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v6, Ljava/nio/charset/CharsetDecoder;

    invoke-virtual {v6, v0}, Ljava/nio/charset/CharsetDecoder;->decode(Ljava/nio/ByteBuffer;)Ljava/nio/CharBuffer;

    move-result-object v5
    :try_end_0
    .catch Ljava/nio/charset/CharacterCodingException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v3, 0x1

    goto :goto_0

    :catch_0
    add-int/lit8 v4, v4, 0x1

    sub-int v0, p1, v4

    invoke-static {p2, v1, v0}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    move-result-object v0

    goto :goto_0

    :cond_1
    if-eqz v3, :cond_2

    if-lez v4, :cond_2

    new-array v2, v4, [B

    sub-int/2addr p1, v4

    invoke-static {p2, p1, v2, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_2
    iput-object v2, p0, LbA2;->b:Ljava/lang/Object;

    const-string p1, ""

    if-nez v3, :cond_3

    const-string p2, "ReactNative"

    const-string v0, "failed to decode string from byte array"

    invoke-static {p2, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1

    :cond_3
    if-eqz v5, :cond_4

    invoke-virtual {v5}, Ljava/nio/CharBuffer;->array()[C

    move-result-object p1

    const-string p2, "array(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/nio/CharBuffer;->length()I

    move-result p2

    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, p1, v1, p2}, Ljava/lang/String;-><init>([CII)V

    move-object p1, v0

    :cond_4
    return-object p1
.end method

.method public H(ILrY0;)V
    .locals 2

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p2, LGY0;

    iget-object p2, p2, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LBY0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, LBY0;-><init>(LbA2;Landroid/util/Pair;I)V

    invoke-interface {p2, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public I(LIM;)V
    .locals 3

    monitor-enter p1

    monitor-exit p1

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, LPj;

    const/4 v2, 0x1

    invoke-direct {v1, p0, p1, v2}, LPj;-><init>(LbA2;LIM;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public K(ILrY0;)Landroid/util/Pair;
    .locals 7

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LEY0;

    const/4 v1, 0x0

    if-eqz p2, :cond_3

    const/4 v2, 0x0

    :goto_0
    iget-object v3, v0, LEY0;->c:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v2, v3, :cond_1

    iget-object v3, v0, LEY0;->c:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LrY0;

    iget-wide v3, v3, LrY0;->d:J

    iget-wide v5, p2, LrY0;->d:J

    cmp-long v3, v3, v5

    if-nez v3, :cond_0

    iget-object v2, p2, LrY0;->a:Ljava/lang/Object;

    iget-object v3, v0, LEY0;->b:Ljava/lang/Object;

    sget v4, Lp0;->c:I

    invoke-static {v3, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v2

    invoke-virtual {p2, v2}, LrY0;->a(Ljava/lang/Object;)LrY0;

    move-result-object p2

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    move-object p2, v1

    :goto_1
    if-nez p2, :cond_2

    return-object v1

    :cond_2
    move-object v1, p2

    :cond_3
    iget p2, v0, LEY0;->d:I

    add-int/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p1, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    return-object p1
.end method

.method public L()LnX0;
    .locals 1

    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LnX0;

    return-object v0
.end method

.method public declared-synchronized M()Ljava/util/Map;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/HashMap;

    iget-object v1, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, LbA2;->b:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/Map;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public N(LRt1;Lq41;)LJd;
    .locals 1

    const-string v0, "proto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LHw0;

    invoke-virtual {v0, p1, p2}, LHw0;->f(LRt1;Lq41;)LJd;

    move-result-object p1

    return-object p1
.end method

.method public O(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 4

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LOw2;

    if-eqz p1, :cond_2

    iget-object v1, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/common/LifecycleState;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    const-string v3, "ReactContext.onHostDestroy()"

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "ReactContext.onHostPause()"

    invoke-virtual {v0, v1}, LOw2;->m(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    invoke-virtual {v0, v3}, LOw2;->m(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->onHostDestroy()V

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v3}, LOw2;->m(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->onHostDestroy()V

    :cond_2
    :goto_0
    sget-object p1, Lcom/facebook/react/common/LifecycleState;->a:Lcom/facebook/react/common/LifecycleState;

    iput-object p1, p0, LbA2;->b:Ljava/lang/Object;

    return-void
.end method

.method public P(LO3;)V
    .locals 3

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LRQ1;

    iget-object v1, v0, LRQ1;->a:Ljava/lang/Object;

    check-cast v1, Landroid/view/ActionMode$Callback;

    invoke-virtual {v0, p1}, LRQ1;->e(LO3;)Lq32;

    move-result-object p1

    invoke-interface {v1, p1}, Landroid/view/ActionMode$Callback;->onDestroyActionMode(Landroid/view/ActionMode;)V

    iget-object p1, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p1, Lof;

    iget-object v0, p1, Lof;->w:Landroid/widget/PopupWindow;

    if-eqz v0, :cond_0

    iget-object v0, p1, Lof;->l:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v1, p1, Lof;->x:Lcf;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_0
    iget-object v0, p1, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    if-eqz v0, :cond_2

    iget-object v0, p1, Lof;->y:LKo2;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LKo2;->b()V

    :cond_1
    iget-object v0, p1, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-static {v0}, Lxn2;->b(Landroid/view/View;)LKo2;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LKo2;->a(F)V

    iput-object v0, p1, Lof;->y:LKo2;

    new-instance v1, Ldf;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Ldf;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, LKo2;->d(LMo2;)V

    :cond_2
    const/4 v0, 0x0

    iput-object v0, p1, Lof;->u:LO3;

    iget-object v0, p1, Lof;->B:Landroid/view/ViewGroup;

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v0}, Lnn2;->c(Landroid/view/View;)V

    invoke-virtual {p1}, Lof;->J()V

    return-void
.end method

.method public Q(LO3;Landroid/view/Menu;)Z
    .locals 5

    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, Lof;

    iget-object v0, v0, Lof;->B:Landroid/view/ViewGroup;

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v0}, Lnn2;->c(Landroid/view/View;)V

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LRQ1;

    iget-object v1, v0, LRQ1;->a:Ljava/lang/Object;

    check-cast v1, Landroid/view/ActionMode$Callback;

    invoke-virtual {v0, p1}, LRQ1;->e(LO3;)Lq32;

    move-result-object p1

    iget-object v2, v0, LRQ1;->d:Ljava/lang/Object;

    check-cast v2, LcU1;

    invoke-virtual {v2, p2}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/Menu;

    if-nez v3, :cond_0

    new-instance v3, LMZ0;

    iget-object v0, v0, LRQ1;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    move-object v4, p2

    check-cast v4, LpZ0;

    invoke-direct {v3, v0, v4}, LMZ0;-><init>(Landroid/content/Context;LpZ0;)V

    invoke-virtual {v2, p2, v3}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-interface {v1, p1, v3}, Landroid/view/ActionMode$Callback;->onPrepareActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public R(Ljava/lang/Exception;Z)V
    .locals 3

    const/4 v0, 0x0

    iput-object v0, p0, LbA2;->b:Ljava/lang/Object;

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashSet;

    invoke-static {v0}, Lns0;->q(Ljava/util/Collection;)Lns0;

    move-result-object v1

    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Lns0;->s(I)Ljs0;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Ljs0;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Ljs0;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWN;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p2, :cond_0

    const/4 v2, 0x1

    goto :goto_1

    :cond_0
    const/4 v2, 0x3

    :goto_1
    invoke-virtual {v1, v2, p1}, LWN;->i(ILjava/lang/Throwable;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public S(LWN;)V
    .locals 8

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LWN;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iput-object p1, p0, LbA2;->b:Ljava/lang/Object;

    iget-object v0, p1, LWN;->b:LS30;

    invoke-interface {v0}, LS30;->b()LR30;

    move-result-object v0

    iput-object v0, p1, LWN;->x:LR30;

    iget-object v0, p1, LWN;->r:LTN;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTN;

    iget-object p1, p1, LWN;->x:LR30;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LUN;

    sget-object p1, LYP0;->b:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v2

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5

    const/4 v4, 0x1

    invoke-direct/range {v1 .. v7}, LUN;-><init>(JZJLjava/lang/Object;)V

    invoke-virtual {v0, v4, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method

.method public T(IIII)V
    .locals 3

    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LHu;

    iget-object v1, v0, LHu;->d:Landroid/graphics/Rect;

    invoke-virtual {v1, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v1, v0, LHu;->c:Landroid/graphics/Rect;

    iget v2, v1, Landroid/graphics/Rect;->left:I

    add-int/2addr p1, v2

    iget v2, v1, Landroid/graphics/Rect;->top:I

    add-int/2addr p2, v2

    iget v2, v1, Landroid/graphics/Rect;->right:I

    add-int/2addr p3, v2

    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    add-int/2addr p4, v1

    invoke-static {v0, p1, p2, p3, p4}, LHu;->a(LHu;IIII)V

    return-void
.end method

.method public U(Landroid/view/View;[F)V
    .locals 4

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, [F

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/View;

    if-eqz v2, :cond_0

    check-cast v1, Landroid/view/View;

    invoke-virtual {p0, v1, p2}, LbA2;->U(Landroid/view/View;[F)V

    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    move-result v1

    int-to-float v1, v1

    neg-float v1, v1

    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    move-result v2

    int-to-float v2, v2

    neg-float v2, v2

    invoke-static {v0}, LVW0;->d([F)V

    invoke-static {v0, v1, v2}, LVW0;->f([FFF)V

    invoke-static {p2, v0}, LK8;->d0([F[F)V

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v2

    int-to-float v2, v2

    invoke-static {v0}, LVW0;->d([F)V

    invoke-static {v0, v1, v2}, LVW0;->f([FFF)V

    invoke-static {p2, v0}, LK8;->d0([F[F)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v1, [I

    invoke-virtual {p1, v1}, Landroid/view/View;->getLocationInWindow([I)V

    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    move-result v2

    int-to-float v2, v2

    neg-float v2, v2

    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    move-result v3

    int-to-float v3, v3

    neg-float v3, v3

    invoke-static {v0}, LVW0;->d([F)V

    invoke-static {v0, v2, v3}, LVW0;->f([FFF)V

    invoke-static {p2, v0}, LK8;->d0([F[F)V

    const/4 v2, 0x0

    aget v2, v1, v2

    int-to-float v2, v2

    const/4 v3, 0x1

    aget v1, v1, v3

    int-to-float v1, v1

    invoke-static {v0}, LVW0;->d([F)V

    invoke-static {v0, v2, v1}, LVW0;->f([FFF)V

    invoke-static {p2, v0}, LK8;->d0([F[F)V

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/Matrix;->isIdentity()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {p1, v0}, LFB1;->E0(Landroid/graphics/Matrix;[F)V

    invoke-static {p2, v0}, LK8;->d0([F[F)V

    :cond_1
    return-void
.end method

.method public V(I)LUe2;
    .locals 6

    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    new-instance v1, Ljava/util/LinkedList;

    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    const/4 v2, 0x0

    :goto_0
    const/4 v3, -0x1

    if-eq p1, v3, :cond_3

    iget-object v3, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v3, Lwu1;

    iget-object v3, v3, Lwu1;->b:Ljava/util/List;

    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lvu1;

    iget-object v3, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v3, Lxu1;

    iget v4, p1, Lvu1;->d:I

    iget-object v3, v3, Lxu1;->b:LLM0;

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-object v4, p1, Lvu1;->e:Luu1;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_2

    const/4 v5, 0x1

    if-eq v4, v5, :cond_1

    const/4 v2, 0x2

    if-ne v4, v2, :cond_0

    invoke-virtual {v1, v3}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    move v2, v5

    goto :goto_1

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    invoke-virtual {v0, v3}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v1, v3}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    :goto_1
    iget p1, p1, Lvu1;->c:I

    goto :goto_0

    :cond_3
    new-instance p1, LUe2;

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-direct {p1, v0, v1, v2}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1
.end method

.method public W(FLcR;LSG;)V
    .locals 6

    sget v0, LVL0;->a:F

    invoke-interface {p2, v0}, LcR;->f0(F)F

    move-result p2

    cmpg-float p2, p1, p2

    if-gtz p2, :cond_0

    return-void

    :cond_0
    invoke-static {}, LeM;->J()LOW1;

    move-result-object p2

    const/4 v0, 0x0

    if-eqz p2, :cond_1

    invoke-virtual {p2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v1

    goto :goto_0

    :cond_1
    move-object v1, v0

    :goto_0
    invoke-static {p2}, LeM;->c0(LOW1;)LOW1;

    move-result-object v2

    :try_start_0
    iget-object v3, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v3, Ljd;

    iget-object v3, v3, Ljd;->b:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    iget-object v4, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v4, LzZ1;

    if-eqz v4, :cond_2

    invoke-virtual {v4, v0}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_1
    iget-object v4, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v4, Ljd;

    iget-boolean v5, v4, Ljd;->f:Z

    if-eqz v5, :cond_3

    sub-float/2addr v3, p1

    const/4 p1, 0x0

    const/16 v5, 0x1e

    invoke-static {v4, v3, p1, v5}, LLV1;->o(Ljd;FFI)Ljd;

    move-result-object p1

    iput-object p1, p0, LbA2;->b:Ljava/lang/Object;

    goto :goto_2

    :cond_3
    new-instance v3, Ljd;

    sget-object v4, Lsh0;->b:Lnf2;

    neg-float p1, p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    const/16 v5, 0x3c

    invoke-direct {v3, v4, p1, v0, v5}, Ljd;-><init>(Lmf2;Ljava/lang/Object;Lpd;I)V

    iput-object v3, p0, LbA2;->b:Ljava/lang/Object;

    :goto_2
    new-instance p1, LUL0;

    invoke-direct {p1, p0, v0}, LUL0;-><init>(LbA2;LyF;)V

    const/4 v3, 0x3

    invoke-static {p3, v0, v0, p1, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    iput-object p1, p0, LbA2;->a:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {p2, v2, v1}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :goto_3
    invoke-static {p2, v2, v1}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p1
.end method

.method public X(Lo41;Ljava/lang/String;)LTs;
    .locals 2

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LTs;

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object p1

    const-string v1, "asString(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LcZ0;

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, LcZ0;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, p0, v1}, LTs;-><init>(LbA2;LcZ0;)V

    return-object v0
.end method

.method public a(LCk0;Lyk0;)LZl1;
    .locals 2

    new-instance v0, LHw0;

    iget-object v1, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v1, LFk0;

    invoke-interface {v1, p1, p2}, LFk0;->a(LCk0;Lyk0;)LZl1;

    move-result-object p1

    iget-object p2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p2, Ljava/util/List;

    const/16 v1, 0xe

    invoke-direct {v0, v1, p1, p2}, LHw0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public b(ILrY0;Ljava/lang/Exception;)V
    .locals 2

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p2, LGY0;

    iget-object p2, p2, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LG7;

    const/16 v1, 0x19

    invoke-direct {v0, p0, p1, p3, v1}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {p2, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public c(LG;Lfu1;)Ljava/util/List;
    .locals 3

    const-string v0, "container"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LMQ1;

    iget-object v0, v0, LMQ1;->h:LRf0;

    invoke-virtual {p2, v0}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    if-nez p2, :cond_0

    sget-object p2, Ls00;->a:Ls00;

    :cond_0
    check-cast p2, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p2, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRt1;

    iget-object v2, p1, LG;->b:Ljava/lang/Object;

    check-cast v2, Lq41;

    invoke-virtual {p0, v1, v2}, LbA2;->N(LRt1;Lq41;)LJd;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public d(ILrY0;LhY0;)V
    .locals 2

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p2, LGY0;

    iget-object p2, p2, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LAY0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p3, v1}, LAY0;-><init>(LbA2;Landroid/util/Pair;LhY0;I)V

    invoke-interface {p2, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public e(ILrY0;I)V
    .locals 2

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p2, LGY0;

    iget-object p2, p2, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LhB;

    const/4 v1, 0x7

    invoke-direct {v0, p0, p1, p3, v1}, LhB;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    invoke-interface {p2, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public f(LG;LD1;I)Ljava/util/List;
    .locals 2

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LMQ1;

    const-string v1, "proto"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "kind"

    invoke-static {p3, v1}, LxM;->r(ILjava/lang/String;)V

    instance-of v1, p2, LXt1;

    if-eqz v1, :cond_0

    check-cast p2, LXt1;

    iget-object p3, v0, LMQ1;->b:LRf0;

    invoke-virtual {p2, p3}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    goto :goto_0

    :cond_0
    instance-of v1, p2, Lku1;

    if-eqz v1, :cond_1

    check-cast p2, Lku1;

    iget-object p3, v0, LMQ1;->d:LRf0;

    invoke-virtual {p2, p3}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    goto :goto_0

    :cond_1
    instance-of v1, p2, Lsu1;

    if-eqz v1, :cond_7

    invoke-static {p3}, LLz;->A(I)I

    move-result p3

    const/4 v1, 0x1

    if-eq p3, v1, :cond_4

    const/4 v1, 0x2

    if-eq p3, v1, :cond_3

    const/4 v1, 0x3

    if-ne p3, v1, :cond_2

    check-cast p2, Lsu1;

    iget-object p3, v0, LMQ1;->g:LRf0;

    invoke-virtual {p2, p3}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Unsupported callable kind with property proto"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    check-cast p2, Lsu1;

    iget-object p3, v0, LMQ1;->f:LRf0;

    invoke-virtual {p2, p3}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    goto :goto_0

    :cond_4
    check-cast p2, Lsu1;

    iget-object p3, v0, LMQ1;->e:LRf0;

    invoke-virtual {p2, p3}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    :goto_0
    if-nez p2, :cond_5

    sget-object p2, Ls00;->a:Ls00;

    :cond_5
    check-cast p2, Ljava/lang/Iterable;

    new-instance p3, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p2, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {p3, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRt1;

    iget-object v1, p1, LG;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    invoke-virtual {p0, v0, v1}, LbA2;->N(LRt1;Lq41;)LJd;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    return-object p3

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Unknown message: "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public g(LXD0;)LyF0;
    .locals 4

    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_1

    new-instance v2, LKs;

    iget-object v3, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LyF0;

    invoke-direct {v2, p1}, LKs;-><init>(LyF0;)V

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, p1

    :cond_1
    :goto_0
    check-cast v2, LKs;

    iget-object p1, v2, LKs;->a:LyF0;

    return-object p1
.end method

.method public get()Ljava/lang/Object;
    .locals 6

    new-instance v1, LTh1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, LQc1;

    const/16 v0, 0x9

    invoke-direct {v2, v0}, LQc1;-><init>(I)V

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    iget-object v3, p0, LbA2;->b:Ljava/lang/Object;

    move-object v5, v3

    check-cast v5, Ljavax/inject/Provider;

    move-object v3, v0

    new-instance v0, LAK1;

    move-object v4, v3

    check-cast v4, LrM1;

    sget-object v3, LNk;->f:LNk;

    invoke-direct/range {v0 .. v5}, LAK1;-><init>(LBy;LBy;LNk;LrM1;Ljavax/inject/Provider;)V

    return-object v0
.end method

.method public getString(I)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Lxu1;

    iget-object v0, v0, Lxu1;->b:LLM0;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const-string v0, "getString(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public h(LCu1;Lq41;)Ljava/util/ArrayList;
    .locals 2

    const-string v0, "proto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LMQ1;

    iget-object v0, v0, LMQ1;->k:LRf0;

    invoke-virtual {p1, v0}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-nez p1, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    :cond_0
    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRt1;

    invoke-virtual {p0, v1, p2}, LbA2;->N(LRt1;Lq41;)LJd;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public i(ILrY0;LYP0;LhY0;Ljava/io/IOException;Z)V
    .locals 8

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object p1, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p1, LGY0;

    iget-object p1, p1, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, Lwg;

    const/4 v7, 0x2

    move-object v1, p0

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move v6, p6

    invoke-direct/range {v0 .. v7}, Lwg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V

    invoke-interface {p1, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public j(ILrY0;)V
    .locals 2

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p2, LGY0;

    iget-object p2, p2, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LBY0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, LBY0;-><init>(LbA2;Landroid/util/Pair;I)V

    invoke-interface {p2, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public k(LHu1;Lq41;)Ljava/util/ArrayList;
    .locals 2

    const-string v0, "proto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LMQ1;

    iget-object v0, v0, LMQ1;->l:LRf0;

    invoke-virtual {p1, v0}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-nez p1, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    :cond_0
    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRt1;

    invoke-virtual {p0, v1, p2}, LbA2;->N(LRt1;Lq41;)LJd;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public l(ILrY0;)V
    .locals 2

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p2, LGY0;

    iget-object p2, p2, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LBY0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LBY0;-><init>(LbA2;Landroid/util/Pair;I)V

    invoke-interface {p2, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public m(LG;LD1;IILKu1;)Ljava/util/List;
    .locals 0

    const-string p4, "callableProto"

    invoke-static {p2, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "kind"

    invoke-static {p3, p2}, LxM;->r(ILjava/lang/String;)V

    iget-object p2, p0, LbA2;->a:Ljava/lang/Object;

    check-cast p2, LMQ1;

    iget-object p2, p2, LMQ1;->j:LRf0;

    invoke-virtual {p5, p2}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    if-nez p2, :cond_0

    sget-object p2, Ls00;->a:Ls00;

    :cond_0
    check-cast p2, Ljava/lang/Iterable;

    new-instance p3, Ljava/util/ArrayList;

    const/16 p4, 0xa

    invoke-static {p2, p4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p4

    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, LRt1;

    iget-object p5, p1, LG;->b:Ljava/lang/Object;

    check-cast p5, Lq41;

    invoke-virtual {p0, p4, p5}, LbA2;->N(LRt1;Lq41;)LJd;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object p3
.end method

.method public n()LZl1;
    .locals 4

    new-instance v0, LHw0;

    iget-object v1, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v1, LFk0;

    invoke-interface {v1}, LFk0;->n()LZl1;

    move-result-object v1

    iget-object v2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    const/16 v3, 0xe

    invoke-direct {v0, v3, v1, v2}, LHw0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public o(I)Z
    .locals 0

    invoke-virtual {p0, p1}, LbA2;->V(I)LUe2;

    move-result-object p1

    iget-object p1, p1, LUe2;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1
.end method

.method public onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 1

    const-string v0, "call"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "e"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LbA2;->a:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/bridge/ReactContext;

    iget-object p2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    if-nez p2, :cond_0

    const-string p2, "openDebugger error"

    :cond_0
    invoke-static {p1, p2}, LGz0;->g0(Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;)V

    return-void
.end method

.method public onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 1

    const-string v0, "call"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "response"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public p(LRu1;)Ljava/util/ArrayList;
    .locals 4

    const-string v0, "container"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LRu1;->e:LUt1;

    iget-object v1, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v1, LMQ1;

    iget-object v1, v1, LMQ1;->c:LRf0;

    invoke-virtual {v0, v1}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_0

    sget-object v0, Ls00;->a:Ls00;

    :cond_0
    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LRt1;

    iget-object v3, p1, LG;->b:Ljava/lang/Object;

    check-cast v3, Lq41;

    invoke-virtual {p0, v2, v3}, LbA2;->N(LRt1;Lq41;)LJd;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v1
.end method

.method public q(LG;Lsu1;LtI0;)Ljava/lang/Object;
    .locals 1

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LMQ1;

    iget-object v0, v0, LMQ1;->i:LRf0;

    invoke-static {p2, v0}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LOt1;

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LHw0;

    iget-object p1, p1, LG;->b:Ljava/lang/Object;

    check-cast p1, Lq41;

    invoke-virtual {v0, p3, p2, p1}, LHw0;->N(LtI0;LOt1;Lq41;)LKD;

    move-result-object p1

    return-object p1
.end method

.method public r(I)Ljava/lang/String;
    .locals 8

    invoke-virtual {p0, p1}, LbA2;->V(I)LUe2;

    move-result-object p1

    iget-object v0, p1, LUe2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object p1, p1, LUe2;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    move-object v1, p1

    check-cast v1, Ljava/lang/Iterable;

    const/4 v5, 0x0

    const/16 v6, 0x3e

    const-string v2, "."

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p1

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    move-object v2, v0

    check-cast v2, Ljava/lang/Iterable;

    const/4 v6, 0x0

    const/16 v7, 0x3e

    const-string v3, "/"

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x2f

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public s(LG;Lsu1;)Ljava/util/List;
    .locals 3

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LbA2;->a:Ljava/lang/Object;

    check-cast p2, LMQ1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, Ls00;->a:Ls00;

    check-cast p2, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p2, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRt1;

    iget-object v2, p1, LG;->b:Ljava/lang/Object;

    check-cast v2, Lq41;

    invoke-virtual {p0, v1, v2}, LbA2;->N(LRt1;Lq41;)LJd;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public t(LG;Lsu1;)Ljava/util/List;
    .locals 3

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LbA2;->a:Ljava/lang/Object;

    check-cast p2, LMQ1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, Ls00;->a:Ls00;

    check-cast p2, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p2, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRt1;

    iget-object v2, p1, LG;->b:Ljava/lang/Object;

    check-cast v2, Lq41;

    invoke-virtual {p0, v1, v2}, LbA2;->N(LRt1;Lq41;)LJd;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public u(Landroid/view/View;[F)V
    .locals 0

    invoke-static {p2}, LVW0;->d([F)V

    invoke-virtual {p0, p1, p2}, LbA2;->U(Landroid/view/View;[F)V

    return-void
.end method

.method public v(ILrY0;LhY0;)V
    .locals 2

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p2, LGY0;

    iget-object p2, p2, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LAY0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p3, v1}, LAY0;-><init>(LbA2;Landroid/util/Pair;LhY0;I)V

    invoke-interface {p2, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public w(ILrY0;LYP0;LhY0;)V
    .locals 6

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object p1, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p1, LGY0;

    iget-object p1, p1, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LCY0;

    const/4 v5, 0x1

    move-object v1, p0

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, LCY0;-><init>(LbA2;Landroid/util/Pair;LYP0;LhY0;I)V

    invoke-interface {p1, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public x(LG;Lsu1;LtI0;)Ljava/lang/Object;
    .locals 0

    const-string p1, "proto"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public y(LG;LD1;I)Ljava/util/List;
    .locals 2

    iget-object v0, p0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LMQ1;

    const-string v1, "proto"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "kind"

    invoke-static {p3, v1}, LxM;->r(ILjava/lang/String;)V

    instance-of v1, p2, Lku1;

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_2

    :cond_0
    instance-of v1, p2, Lsu1;

    if-eqz v1, :cond_8

    invoke-static {p3}, LLz;->A(I)I

    move-result p2

    const/4 v1, 0x1

    if-eq p2, v1, :cond_6

    const/4 v1, 0x2

    if-eq p2, v1, :cond_6

    const/4 v1, 0x3

    if-ne p2, v1, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const/4 p2, 0x1

    if-eq p3, p2, :cond_5

    const/4 p2, 0x2

    if-eq p3, p2, :cond_4

    const/4 p2, 0x3

    if-eq p3, p2, :cond_3

    const/4 p2, 0x4

    if-eq p3, p2, :cond_2

    const-string p2, "null"

    goto :goto_0

    :cond_2
    const-string p2, "PROPERTY_SETTER"

    goto :goto_0

    :cond_3
    const-string p2, "PROPERTY_GETTER"

    goto :goto_0

    :cond_4
    const-string p2, "PROPERTY"

    goto :goto_0

    :cond_5
    const-string p2, "FUNCTION"

    :goto_0
    const-string p3, "Unsupported callable kind with property proto for receiver annotations: "

    invoke-virtual {p3, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_2
    sget-object p2, Ls00;->a:Ls00;

    check-cast p2, Ljava/lang/Iterable;

    new-instance p3, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p2, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {p3, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRt1;

    iget-object v1, p1, LG;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    invoke-virtual {p0, v0, v1}, LbA2;->N(LRt1;Lq41;)LJd;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    return-object p3

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Unknown message: "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public z(ILrY0;LYP0;LhY0;)V
    .locals 6

    invoke-virtual {p0, p1, p2}, LbA2;->K(ILrY0;)Landroid/util/Pair;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object p1, p0, LbA2;->b:Ljava/lang/Object;

    check-cast p1, LGY0;

    iget-object p1, p1, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance v0, LCY0;

    const/4 v5, 0x0

    move-object v1, p0

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, LCY0;-><init>(LbA2;Landroid/util/Pair;LYP0;LhY0;I)V

    invoke-interface {p1, v0}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method
