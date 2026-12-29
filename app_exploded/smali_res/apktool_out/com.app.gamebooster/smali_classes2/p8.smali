.class public final synthetic Lp8;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 0

    iput p7, p0, Lp8;->b:I

    move-object p7, p4

    move-object p4, p3

    move p3, p6

    move-object p6, p7

    move-object p7, p5

    move-object p5, p2

    move p2, p1

    move-object p1, p0

    invoke-direct/range {p1 .. p7}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 26

    move-object/from16 v1, p0

    iget v0, v1, Lp8;->b:I

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    sget v2, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->l()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-object v2, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    new-instance v3, LNi1;

    sget-object v4, LUq0;->c:LUq0;

    invoke-direct {v3, v4}, LNi1;-><init>(LUq0;)V

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    sget-object v3, LBi1;->a:LBi1;

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    sget-object v3, LAi1;->a:LAi1;

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-object v2, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v3, v2, Lgz2;->c:Ljava/lang/Object;

    check-cast v3, LuD1;

    iget-object v3, v3, LuD1;->a:Lg02;

    invoke-virtual {v3}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LXi1;

    new-instance v4, LNi1;

    sget-object v5, LUq0;->c:LUq0;

    invoke-direct {v4, v5}, LNi1;-><init>(LUq0;)V

    invoke-virtual {v2, v4}, Lgz2;->m(LRi1;)V

    iget-object v4, v3, LXi1;->b:LUq0;

    sget-object v5, LUq0;->a:LUq0;

    if-eq v4, v5, :cond_1

    iget-boolean v3, v3, LXi1;->c:Z

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    sget-object v3, Lyi1;->a:Lyi1;

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v3, LBi1;->a:LBi1;

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    sget-object v3, LAi1;->a:LAi1;

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    :goto_1
    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    sget v2, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->h()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_3
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-object v2, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    sget-object v3, Lzi1;->a:Lzi1;

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    sget-object v3, Lyi1;->a:Lyi1;

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-object v2, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    new-instance v3, LNi1;

    sget-object v4, LUq0;->c:LUq0;

    invoke-direct {v3, v4}, LNi1;-><init>(LUq0;)V

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    sget-object v3, LBi1;->a:LBi1;

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    sget-object v3, LAi1;->a:LAi1;

    invoke-virtual {v2, v3}, Lgz2;->m(LRi1;)V

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_5
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    sget v2, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Landroid/content/Intent;

    const-class v3, Lcom/app/gamebooster/MainActivity;

    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v3, 0x10000000

    invoke-virtual {v2, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :try_start_0
    invoke-static {v0, v2}, Lp8;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :goto_2
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_6
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    sget v2, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->f()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_7
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    sget v2, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->m()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_8
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LUd1;

    invoke-virtual {v0}, LUd1;->f()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_9
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LUd1;

    invoke-virtual {v0}, LUd1;->f()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_a
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lqb0;

    iget-object v0, v0, Lqb0;->h:Ljb0;

    invoke-static {v0}, Ljb0;->z0(Ljb0;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_b
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LQa0;

    iget-object v3, v0, LQa0;->c:LP31;

    iget-object v4, v0, LQa0;->d:LP31;

    iget-object v5, v0, LQa0;->a:LVa0;

    invoke-virtual {v5}, LVa0;->f()Ljb0;

    move-result-object v6

    const/16 v14, 0x8

    if-nez v6, :cond_5

    iget-object v2, v4, LP31;->b:[Ljava/lang/Object;

    iget-object v6, v4, LP31;->a:[J

    const-wide/16 v16, 0x80

    array-length v7, v6

    add-int/lit8 v7, v7, -0x2

    if-ltz v7, :cond_12

    const/4 v8, 0x0

    const-wide/16 v18, 0xff

    :goto_3
    aget-wide v9, v6, v8

    const/16 v20, 0x7

    const-wide v21, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    not-long v11, v9

    shl-long v11, v11, v20

    and-long/2addr v11, v9

    and-long v11, v11, v21

    cmp-long v11, v11, v21

    if-eqz v11, :cond_4

    sub-int v11, v8, v7

    not-int v11, v11

    ushr-int/lit8 v11, v11, 0x1f

    rsub-int/lit8 v11, v11, 0x8

    const/4 v12, 0x0

    :goto_4
    if-ge v12, v11, :cond_3

    and-long v23, v9, v18

    cmp-long v13, v23, v16

    if-gez v13, :cond_2

    shl-int/lit8 v13, v8, 0x3

    add-int/2addr v13, v12

    aget-object v13, v2, v13

    check-cast v13, LIa0;

    sget-object v15, Leb0;->c:Leb0;

    invoke-interface {v13, v15}, LIa0;->q(Leb0;)V

    :cond_2
    shr-long/2addr v9, v14

    add-int/lit8 v12, v12, 0x1

    goto :goto_4

    :cond_3
    if-ne v11, v14, :cond_12

    :cond_4
    if-eq v8, v7, :cond_12

    add-int/lit8 v8, v8, 0x1

    goto :goto_3

    :cond_5
    const-wide/16 v16, 0x80

    const-wide/16 v18, 0xff

    const/16 v20, 0x7

    const-wide v21, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    invoke-virtual {v6}, Lg11;->isAttached()Z

    move-result v7

    if-eqz v7, :cond_12

    invoke-virtual {v3, v6}, LP31;->c(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-virtual {v6}, Ljb0;->x0()V

    :cond_6
    invoke-virtual {v6}, Ljb0;->w0()Leb0;

    move-result-object v7

    invoke-interface {v6}, LJQ;->getNode()Lg11;

    move-result-object v8

    invoke-virtual {v8}, Lg11;->isAttached()Z

    move-result v8

    if-nez v8, :cond_7

    const-string v8, "visitAncestors called on an unattached node"

    invoke-static {v8}, Lsw0;->b(Ljava/lang/String;)V

    :cond_7
    invoke-interface {v6}, LJQ;->getNode()Lg11;

    move-result-object v8

    invoke-static {v6}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v6

    const/4 v9, 0x0

    :goto_5
    if-eqz v6, :cond_e

    iget-object v10, v6, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v10, v10, LqN;->g:Ljava/lang/Object;

    check-cast v10, Lg11;

    invoke-virtual {v10}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v10

    and-int/lit16 v10, v10, 0x1400

    if-eqz v10, :cond_c

    :goto_6
    if-eqz v8, :cond_c

    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/lit16 v10, v10, 0x1400

    if-eqz v10, :cond_b

    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/lit16 v10, v10, 0x400

    if-eqz v10, :cond_8

    add-int/lit8 v9, v9, 0x1

    :cond_8
    instance-of v10, v8, LIa0;

    if-eqz v10, :cond_b

    invoke-virtual {v4, v8}, LP31;->c(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_9

    goto :goto_8

    :cond_9
    const/4 v10, 0x1

    if-gt v9, v10, :cond_a

    move-object v10, v8

    check-cast v10, LIa0;

    invoke-interface {v10, v7}, LIa0;->q(Leb0;)V

    goto :goto_7

    :cond_a
    move-object v10, v8

    check-cast v10, LIa0;

    sget-object v11, Leb0;->b:Leb0;

    invoke-interface {v10, v11}, LIa0;->q(Leb0;)V

    :goto_7
    invoke-virtual {v4, v8}, LP31;->l(Ljava/lang/Object;)Z

    :cond_b
    :goto_8
    invoke-virtual {v8}, Lg11;->getParent$ui()Lg11;

    move-result-object v8

    goto :goto_6

    :cond_c
    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v6

    if-eqz v6, :cond_d

    iget-object v8, v6, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v8, :cond_d

    iget-object v8, v8, LqN;->f:Ljava/lang/Object;

    check-cast v8, Lw52;

    goto :goto_5

    :cond_d
    move-object v8, v2

    goto :goto_5

    :cond_e
    iget-object v2, v4, LP31;->b:[Ljava/lang/Object;

    iget-object v6, v4, LP31;->a:[J

    array-length v7, v6

    add-int/lit8 v7, v7, -0x2

    if-ltz v7, :cond_12

    const/4 v8, 0x0

    :goto_9
    aget-wide v9, v6, v8

    not-long v11, v9

    shl-long v11, v11, v20

    and-long/2addr v11, v9

    and-long v11, v11, v21

    cmp-long v11, v11, v21

    if-eqz v11, :cond_11

    sub-int v11, v8, v7

    not-int v11, v11

    ushr-int/lit8 v11, v11, 0x1f

    rsub-int/lit8 v11, v11, 0x8

    const/4 v12, 0x0

    :goto_a
    if-ge v12, v11, :cond_10

    and-long v24, v9, v18

    cmp-long v13, v24, v16

    if-gez v13, :cond_f

    shl-int/lit8 v13, v8, 0x3

    add-int/2addr v13, v12

    aget-object v13, v2, v13

    check-cast v13, LIa0;

    sget-object v15, Leb0;->c:Leb0;

    invoke-interface {v13, v15}, LIa0;->q(Leb0;)V

    :cond_f
    shr-long/2addr v9, v14

    add-int/lit8 v12, v12, 0x1

    goto :goto_a

    :cond_10
    if-ne v11, v14, :cond_12

    :cond_11
    if-eq v8, v7, :cond_12

    add-int/lit8 v8, v8, 0x1

    goto :goto_9

    :cond_12
    invoke-virtual {v5}, LVa0;->f()Ljb0;

    move-result-object v2

    if-eqz v2, :cond_13

    iget-object v2, v5, LVa0;->c:Ljb0;

    invoke-virtual {v2}, Ljb0;->w0()Leb0;

    move-result-object v2

    sget-object v6, Leb0;->c:Leb0;

    if-ne v2, v6, :cond_14

    :cond_13
    invoke-virtual {v5}, LVa0;->c()V

    :cond_14
    invoke-virtual {v3}, LP31;->b()V

    invoke-virtual {v4}, LP31;->b()V

    const/4 v2, 0x0

    iput-boolean v2, v0, LQa0;->e:Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_c
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LcZ;

    invoke-static {v0}, LcZ;->i(LcZ;)LeG0;

    move-result-object v0

    return-object v0

    :pswitch_d
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lc72;

    invoke-interface {v0}, Lc72;->x()Lb72;

    move-result-object v0

    return-object v0

    :pswitch_e
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_f
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LG01;

    iget-boolean v0, v0, LG01;->a:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_10
    iget-object v0, v1, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1e

    if-lt v3, v4, :cond_15

    invoke-static {v0}, LU2;->h(Landroid/view/View;)V

    :cond_15
    const/16 v4, 0x1d

    if-lt v3, v4, :cond_17

    invoke-static {v0}, LIg;->i(Landroid/view/View;)Landroid/view/contentcapture/ContentCaptureSession;

    move-result-object v3

    if-nez v3, :cond_16

    goto :goto_b

    :cond_16
    new-instance v2, LHE;

    invoke-direct {v2, v3, v0}, LHE;-><init>(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)V

    :cond_17
    :goto_b
    return-object v2

    nop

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
