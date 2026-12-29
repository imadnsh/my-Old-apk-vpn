.class public final synthetic Lca;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LFi0;LIh;)V
    .locals 0

    .line 1
    const/4 p1, 0x7

    iput p1, p0, Lca;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lca;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Lca;->a:I

    iput-object p1, p0, Lca;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    .line 3
    iput p3, p0, Lca;->a:I

    iput-object p1, p0, Lca;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    iget v3, v1, Lca;->a:I

    const/4 v8, 0x7

    const/16 v9, 0x8

    const/16 v12, 0x20

    const-wide v13, 0xffffffffL

    const/4 v15, 0x3

    const-wide/16 v16, 0x80

    const/4 v4, 0x2

    const/4 v5, 0x0

    const-wide/16 v18, 0xff

    const/4 v6, 0x0

    const/4 v7, 0x1

    packed-switch v3, :pswitch_data_0

    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    move-object v4, v3

    check-cast v4, Lp7;

    check-cast v0, LGx0;

    move-object v9, v2

    check-cast v9, LbJ0;

    const-wide/16 v5, 0x0

    iget-wide v7, v0, LGx0;->a:J

    invoke-interface/range {v4 .. v9}, Lp7;->a(JJLbJ0;)J

    move-result-wide v2

    new-instance v0, Lyx0;

    invoke-direct {v0, v2, v3}, Lyx0;-><init>(J)V

    return-object v0

    :pswitch_0
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Ln7;

    check-cast v0, LGx0;

    check-cast v2, LbJ0;

    iget-wide v4, v0, LGx0;->a:J

    and-long/2addr v4, v13

    long-to-int v0, v4

    check-cast v3, LCn;

    invoke-virtual {v3, v6, v0}, LCn;->a(II)I

    move-result v0

    int-to-long v2, v6

    shl-long/2addr v2, v12

    int-to-long v4, v0

    and-long/2addr v4, v13

    or-long/2addr v2, v4

    new-instance v0, Lyx0;

    invoke-direct {v0, v2, v3}, Lyx0;-><init>(J)V

    return-object v0

    :pswitch_1
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Ll7;

    check-cast v0, LGx0;

    check-cast v2, LbJ0;

    iget-wide v4, v0, LGx0;->a:J

    shr-long/2addr v4, v12

    long-to-int v0, v4

    invoke-interface {v3, v6, v0, v2}, Ll7;->a(IILbJ0;)I

    move-result v0

    int-to-long v2, v0

    shl-long/2addr v2, v12

    int-to-long v4, v6

    and-long/2addr v4, v13

    or-long/2addr v2, v4

    new-instance v0, Lyx0;

    invoke-direct {v0, v2, v3}, Lyx0;-><init>(J)V

    return-object v0

    :pswitch_2
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LXx2;

    move-object v4, v0

    check-cast v4, Landroid/content/Context;

    check-cast v2, Lhg;

    const-class v0, Landroid/content/Context;

    const-string v6, "context"

    invoke-static {v4, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "appContext"

    invoke-static {v2, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v6, v3, LXx2;->a:Ljava/lang/Object;

    check-cast v6, LXD0;

    invoke-static {v6}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v6

    const-class v7, Lhg;

    filled-new-array {v0, v7}, [Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v6
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v6, v5

    :goto_0
    if-eqz v6, :cond_0

    :try_start_1
    filled-new-array {v4, v2}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v0, Landroid/view/View;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-virtual {v3, v4, v2, v0}, LXx2;->P(Landroid/content/Context;Lhg;Ljava/lang/Throwable;)Landroid/view/View;

    move-result-object v0

    goto :goto_1

    :cond_0
    :try_start_2
    iget-object v6, v3, LXx2;->a:Ljava/lang/Object;

    check-cast v6, LXD0;

    invoke-static {v6}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v6

    filled-new-array {v0}, [Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v5
    :try_end_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_1

    :catch_1
    if-eqz v5, :cond_1

    :try_start_3
    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v0, Landroid/view/View;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    invoke-virtual {v3, v4, v2, v0}, LXx2;->P(Landroid/content/Context;Lhg;Ljava/lang/Throwable;)Landroid/view/View;

    move-result-object v0

    :goto_1
    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    iget-object v2, v3, LXx2;->a:Ljava/lang/Object;

    check-cast v2, LXD0;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Didn\'t find a correct constructor for "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_3
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    check-cast v2, LTi2;

    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Lk92;

    check-cast v0, LXB;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, LCg2;->r0(I)I

    move-result v2

    invoke-virtual {v3, v0, v2}, Lk92;->a(LXB;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_5
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/RemoteAction;

    check-cast v0, LXB;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    check-cast v0, LfC;

    const v2, -0x520d2714

    invoke-virtual {v0, v2}, LfC;->Y(I)V

    invoke-virtual {v3}, Landroid/app/RemoteAction;->getTitle()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v6}, LfC;->p(Z)V

    return-object v2

    :pswitch_6
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Landroid/view/textclassifier/TextClassification;

    check-cast v0, LXB;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    check-cast v0, LfC;

    const v2, 0x38a0c7d5

    invoke-virtual {v0, v2}, LfC;->Y(I)V

    invoke-virtual {v3}, Landroid/view/textclassifier/TextClassification;->getLabel()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v6}, LfC;->p(Z)V

    return-object v2

    :pswitch_7
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, [C

    check-cast v0, Ljava/lang/CharSequence;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    const-string v4, "$this$DelimitedRangesSequence"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v3, v2, v6}, Lx12;->J0(Ljava/lang/CharSequence;[CIZ)I

    move-result v0

    if-gez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_2
    return-object v5

    :pswitch_8
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LnX1;

    check-cast v0, Ljava/util/Set;

    check-cast v2, LOW1;

    iget-object v2, v3, LnX1;->b:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_3
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_3

    move-object v8, v0

    check-cast v8, Ljava/util/Collection;

    goto :goto_4

    :cond_3
    instance-of v8, v5, Ljava/util/Set;

    if-eqz v8, :cond_4

    new-array v8, v4, [Ljava/util/Set;

    aput-object v5, v8, v6

    aput-object v0, v8, v7

    invoke-static {v8}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    check-cast v8, Ljava/util/Collection;

    goto :goto_4

    :cond_4
    instance-of v8, v5, Ljava/util/List;

    if-eqz v8, :cond_8

    move-object v8, v5

    check-cast v8, Ljava/util/Collection;

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    check-cast v9, Ljava/lang/Iterable;

    invoke-static {v9, v8}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v8

    :cond_5
    :goto_4
    invoke-virtual {v2, v5, v8}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-virtual {v3}, LnX1;->b()Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, v3, LnX1;->a:Lkotlin/jvm/functions/Function1;

    new-instance v2, LKN1;

    const/4 v4, 0x5

    invoke-direct {v2, v3, v4}, LKN1;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_7
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v9

    if-eq v9, v5, :cond_5

    goto :goto_3

    :cond_8
    const-string v0, "Unexpected notification"

    invoke-static {v0}, LgC;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0

    :pswitch_9
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Ljr;

    check-cast v0, Ljava/util/Set;

    check-cast v2, LOW1;

    instance-of v2, v0, LaM1;

    const/4 v5, 0x4

    if-eqz v2, :cond_d

    move-object v2, v0

    check-cast v2, LaM1;

    iget-object v2, v2, LaM1;->a:LP31;

    iget-object v7, v2, LP31;->b:[Ljava/lang/Object;

    iget-object v2, v2, LP31;->a:[J

    array-length v12, v2

    sub-int/2addr v12, v4

    if-ltz v12, :cond_11

    move v4, v6

    :goto_5
    aget-wide v13, v2, v4

    const-wide v20, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    not-long v10, v13

    shl-long/2addr v10, v8

    and-long/2addr v10, v13

    and-long v10, v10, v20

    cmp-long v10, v10, v20

    if-eqz v10, :cond_c

    sub-int v10, v4, v12

    not-int v10, v10

    ushr-int/lit8 v10, v10, 0x1f

    rsub-int/lit8 v10, v10, 0x8

    move v11, v6

    :goto_6
    if-ge v11, v10, :cond_b

    and-long v22, v13, v18

    cmp-long v15, v22, v16

    if-gez v15, :cond_9

    shl-int/lit8 v15, v4, 0x3

    add-int/2addr v15, v11

    aget-object v15, v7, v15

    move/from16 v22, v8

    instance-of v8, v15, Lq02;

    if-eqz v8, :cond_10

    check-cast v15, Lq02;

    invoke-virtual {v15, v5}, Lq02;->e(I)Z

    move-result v8

    if-eqz v8, :cond_a

    goto :goto_8

    :cond_9
    move/from16 v22, v8

    :cond_a
    shr-long/2addr v13, v9

    add-int/lit8 v11, v11, 0x1

    move/from16 v8, v22

    goto :goto_6

    :cond_b
    move/from16 v22, v8

    if-ne v10, v9, :cond_11

    goto :goto_7

    :cond_c
    move/from16 v22, v8

    :goto_7
    if-eq v4, v12, :cond_11

    add-int/lit8 v4, v4, 0x1

    move/from16 v8, v22

    goto :goto_5

    :cond_d
    move-object v2, v0

    check-cast v2, Ljava/lang/Iterable;

    instance-of v4, v2, Ljava/util/Collection;

    if-eqz v4, :cond_e

    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_e

    goto :goto_9

    :cond_e
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_11

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v6, v4, Lq02;

    if-eqz v6, :cond_10

    check-cast v4, Lq02;

    invoke-virtual {v4, v5}, Lq02;->e(I)Z

    move-result v4

    if-eqz v4, :cond_f

    :cond_10
    :goto_8
    invoke-interface {v3, v0}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_11
    :goto_9
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_a
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LXE1;

    check-cast v0, LUp1;

    check-cast v2, Lsd1;

    invoke-virtual {v0}, LUp1;->a()V

    iget-wide v4, v2, Lsd1;->a:J

    iput-wide v4, v3, LXE1;->a:J

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_b
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LcO1;

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    invoke-virtual {v3}, Lg11;->getCoroutineScope()LSG;

    move-result-object v4

    new-instance v6, LaO1;

    invoke-direct {v6, v3, v0, v2, v5}, LaO1;-><init>(LcO1;FFLyF;)V

    invoke-static {v4, v5, v5, v6, v15}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_c
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LXK1;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v8

    move-object v0, v2

    check-cast v0, LFG;

    invoke-interface {v0}, LFG;->getKey()LGG;

    move-result-object v2

    iget-object v3, v3, LXK1;->g:LHG;

    invoke-interface {v3, v2}, LHG;->get(LGG;)LFG;

    move-result-object v3

    sget-object v4, LV81;->h:LV81;

    if-eq v2, v4, :cond_13

    if-eq v0, v3, :cond_12

    const/high16 v8, -0x80000000

    goto :goto_d

    :cond_12
    add-int/lit8 v8, v8, 0x1

    goto :goto_d

    :cond_13
    check-cast v3, LZA0;

    check-cast v0, LZA0;

    :goto_a
    if-nez v0, :cond_14

    goto :goto_c

    :cond_14
    if-ne v0, v3, :cond_15

    goto :goto_b

    :cond_15
    instance-of v2, v0, LtM1;

    if-nez v2, :cond_17

    :goto_b
    move-object v5, v0

    :goto_c
    if-ne v5, v3, :cond_16

    if-nez v3, :cond_12

    :goto_d
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ", expected child of "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use \'channelFlow\' builder instead of \'flow\'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_17
    check-cast v0, LtM1;

    sget-object v2, LnB0;->b:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lpw;

    if-eqz v0, :cond_18

    invoke-interface {v0}, Lpw;->getParent()LZA0;

    move-result-object v0

    goto :goto_a

    :cond_18
    move-object v0, v5

    goto :goto_a

    :pswitch_d
    move/from16 v22, v8

    const-wide v20, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LVD1;

    check-cast v0, Ljava/util/Set;

    check-cast v2, LOW1;

    iget-object v2, v3, LVD1;->d:Ljava/lang/Object;

    monitor-enter v2

    :try_start_4
    iget-object v8, v3, LVD1;->v:Lg02;

    invoke-virtual {v8}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LPD1;

    sget-object v10, LPD1;->e:LPD1;

    invoke-virtual {v8, v10}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v8

    if-ltz v8, :cond_20

    iget-object v5, v3, LVD1;->i:LP31;

    instance-of v8, v0, LaM1;

    if-eqz v8, :cond_1d

    check-cast v0, LaM1;

    iget-object v0, v0, LaM1;->a:LP31;

    iget-object v8, v0, LP31;->b:[Ljava/lang/Object;

    iget-object v0, v0, LP31;->a:[J

    array-length v10, v0

    sub-int/2addr v10, v4

    if-ltz v10, :cond_1f

    move v4, v6

    :goto_e
    aget-wide v11, v0, v4

    not-long v13, v11

    shl-long v13, v13, v22

    and-long/2addr v13, v11

    and-long v13, v13, v20

    cmp-long v13, v13, v20

    if-eqz v13, :cond_1c

    sub-int v13, v4, v10

    not-int v13, v13

    ushr-int/lit8 v13, v13, 0x1f

    rsub-int/lit8 v13, v13, 0x8

    move v14, v6

    :goto_f
    if-ge v14, v13, :cond_1b

    and-long v23, v11, v18

    cmp-long v15, v23, v16

    if-gez v15, :cond_1a

    shl-int/lit8 v15, v4, 0x3

    add-int/2addr v15, v14

    aget-object v15, v8, v15

    instance-of v6, v15, Lq02;

    if-eqz v6, :cond_19

    move-object v6, v15

    check-cast v6, Lq02;

    invoke-virtual {v6, v7}, Lq02;->e(I)Z

    move-result v6

    if-nez v6, :cond_19

    goto :goto_10

    :catchall_2
    move-exception v0

    goto :goto_12

    :cond_19
    invoke-virtual {v5, v15}, LP31;->a(Ljava/lang/Object;)Z

    :cond_1a
    :goto_10
    shr-long/2addr v11, v9

    add-int/lit8 v14, v14, 0x1

    const/4 v6, 0x0

    goto :goto_f

    :cond_1b
    if-ne v13, v9, :cond_1f

    :cond_1c
    if-eq v4, v10, :cond_1f

    add-int/lit8 v4, v4, 0x1

    const/4 v6, 0x0

    goto :goto_e

    :cond_1d
    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v6, v4, Lq02;

    if-eqz v6, :cond_1e

    move-object v6, v4

    check-cast v6, Lq02;

    invoke-virtual {v6, v7}, Lq02;->e(I)Z

    move-result v6

    if-nez v6, :cond_1e

    goto :goto_11

    :cond_1e
    invoke-virtual {v5, v4}, LP31;->a(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_1f
    invoke-virtual {v3}, LVD1;->y()Llu;

    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :cond_20
    monitor-exit v2

    if-eqz v5, :cond_21

    sget-object v0, LTi2;->a:LTi2;

    check-cast v5, Lnu;

    invoke-virtual {v5, v0}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_21
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_12
    monitor-exit v2

    throw v0

    :pswitch_e
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LB72;

    check-cast v0, LUp1;

    move-object v0, v2

    check-cast v0, Lsd1;

    iget-wide v4, v0, Lsd1;->a:J

    invoke-interface {v3, v4, v5}, LB72;->d(J)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_f
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    move-object v8, v3

    check-cast v8, LIh;

    move-object v9, v0

    check-cast v9, LcR;

    move-object v0, v2

    check-cast v0, LqE;

    iget-wide v2, v0, LqE;->a:J

    invoke-static {v2, v3}, LqE;->h(J)I

    move-result v2

    const v3, 0x7fffffff

    if-eq v2, v3, :cond_22

    goto :goto_13

    :cond_22
    const-string v2, "LazyVerticalGrid\'s width should be bound by parent."

    invoke-static {v2}, Lvw0;->a(Ljava/lang/String;)V

    :goto_13
    iget-wide v2, v0, LqE;->a:J

    invoke-static {v2, v3}, LqE;->h(J)I

    move-result v10

    invoke-interface {v8}, LIh;->d()F

    move-result v0

    invoke-interface {v9, v0}, LcR;->G(F)I

    move-result v0

    mul-int/2addr v0, v4

    sub-int v0, v10, v0

    div-int/lit8 v2, v0, 0x3

    rem-int/2addr v0, v15

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v15}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v4, 0x0

    :goto_14
    if-ge v4, v15, :cond_24

    if-ge v4, v0, :cond_23

    move v5, v7

    goto :goto_15

    :cond_23
    const/4 v5, 0x0

    :goto_15
    add-int/2addr v5, v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_14

    :cond_24
    invoke-static {v3}, Ltz;->t1(Ljava/util/ArrayList;)[I

    move-result-object v11

    array-length v0, v11

    new-array v13, v0, [I

    sget-object v12, LbJ0;->a:LbJ0;

    invoke-interface/range {v8 .. v13}, LIh;->e(LcR;I[ILbJ0;[I)V

    new-instance v0, LAK0;

    invoke-direct {v0, v11, v13}, LAK0;-><init>([I[I)V

    return-object v0

    :pswitch_10
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Lgv0;

    check-cast v0, LXB;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, LCg2;->r0(I)I

    move-result v2

    invoke-virtual {v3, v0, v2}, Lgv0;->a(LXB;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_11
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Lkj1;

    check-cast v0, LXB;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, LCg2;->r0(I)I

    move-result v2

    invoke-static {v3, v0, v2}, LGz0;->n(Lkj1;LXB;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_12
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, La72;

    check-cast v0, LXB;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    check-cast v0, LfC;

    const v2, 0x27b3a34e

    invoke-virtual {v0, v2}, LfC;->Y(I)V

    check-cast v3, Ll72;

    iget-object v2, v3, Ll72;->b:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, LfC;->p(Z)V

    return-object v2

    :pswitch_13
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LVL;

    check-cast v0, LXB;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, LCg2;->r0(I)I

    move-result v2

    invoke-static {v3, v0, v2}, LrJ;->b(LVL;LXB;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_14
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, Lq82;

    check-cast v0, LXB;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, LCg2;->r0(I)I

    move-result v2

    invoke-static {v3, v0, v2}, LCg2;->h(Lq82;LXB;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_15
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LuG1;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, v2, LHB;

    if-eqz v0, :cond_26

    move-object v0, v2

    check-cast v0, LHB;

    iget-object v4, v3, LuG1;->h:LP31;

    if-nez v4, :cond_25

    sget-object v4, LYL1;->a:LP31;

    new-instance v4, LP31;

    invoke-direct {v4}, LP31;-><init>()V

    iput-object v4, v3, LuG1;->h:LP31;

    :cond_25
    invoke-virtual {v4, v0}, LP31;->k(Ljava/lang/Object;)V

    iget-object v4, v3, LuG1;->f:LX31;

    invoke-virtual {v4, v0}, LX31;->b(Ljava/lang/Object;)V

    :cond_26
    instance-of v0, v2, LwG1;

    if-eqz v0, :cond_27

    move-object v0, v2

    check-cast v0, LwG1;

    invoke-virtual {v3, v0}, LuG1;->e(LwG1;)V

    :cond_27
    instance-of v0, v2, LND1;

    if-eqz v0, :cond_28

    move-object v0, v2

    check-cast v0, LND1;

    invoke-virtual {v0}, LND1;->d()V

    :cond_28
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_16
    iget-object v3, v1, Lca;->b:Ljava/lang/Object;

    check-cast v3, LqP1;

    check-cast v0, Landroid/graphics/RectF;

    check-cast v2, Landroid/graphics/RectF;

    invoke-static {v0}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v0

    invoke-static {v2}, Lbv2;->O(Landroid/graphics/RectF;)LiE1;

    move-result-object v2

    iget v3, v3, LqP1;->a:I

    packed-switch v3, :pswitch_data_1

    invoke-virtual {v0}, LiE1;->b()J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, LiE1;->a(J)Z

    move-result v0

    goto :goto_16

    :pswitch_17
    invoke-virtual {v0, v2}, LiE1;->g(LiE1;)Z

    move-result v0

    :goto_16
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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

    :pswitch_data_1
    .packed-switch 0x6
        :pswitch_17
    .end packed-switch
.end method
