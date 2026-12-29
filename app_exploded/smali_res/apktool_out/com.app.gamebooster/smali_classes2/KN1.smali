.class public final synthetic LKN1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LKN1;->a:I

    iput-object p1, p0, LKN1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 22

    move-object/from16 v1, p0

    iget v0, v1, LKN1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/x6;

    invoke-static {v0}, Lcom/ironsource/x6;->S(Lcom/ironsource/x6;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/rc;

    invoke-static {v0}, Lcom/ironsource/rc;->M(Lcom/ironsource/rc;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/dc;

    invoke-static {v0}, Lcom/ironsource/dc;->W0(Lcom/ironsource/dc;)Lcom/ironsource/e2;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/services/ads/offerwall/OfferwallEvent;

    invoke-static {v0}, Lcom/unity3d/ads/adplayer/WebViewAdPlayer;->j(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;)Lcom/unity3d/ads/adplayer/model/WebViewEvent;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataStoreProvider;

    invoke-static {v0}, Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataStoreProvider;->a(Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataStoreProvider;)Ljava/io/File;

    move-result-object v0

    return-object v0

    :pswitch_4
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, Ljc2;

    iget-object v2, v0, Ljc2;->A:Lkotlin/jvm/functions/Function1;

    iget-boolean v0, v0, Ljc2;->z:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_5
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, LD92;

    const/4 v2, 0x0

    iput-object v2, v0, LD92;->l:LC92;

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->H()V

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->G()V

    invoke-static {v0}, Laz0;->u(LHW;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_6
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, LCx0;

    invoke-virtual {v0}, LCx0;->a()J

    move-result-wide v2

    new-instance v0, Lyx0;

    invoke-direct {v0, v2, v3}, Lyx0;-><init>(J)V

    return-object v0

    :pswitch_7
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, Lu72;

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {v0}, Lbz0;->t(LJQ;)Lb72;

    move-result-object v0

    goto :goto_0

    :cond_0
    sget-object v0, Lb72;->b:Lb72;

    :goto_0
    return-object v0

    :pswitch_8
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/RemoteAction;

    invoke-virtual {v0}, Landroid/app/RemoteAction;->getActionIntent()Landroid/app/PendingIntent;

    move-result-object v2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x22

    if-lt v0, v3, :cond_1

    :try_start_0
    invoke-static {}, Landroid/app/ActivityOptions;->makeBasic()Landroid/app/ActivityOptions;

    move-result-object v0

    invoke-static {v0}, LyX0;->g(Landroid/app/ActivityOptions;)Landroid/app/ActivityOptions;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/ActivityOptions;->toBundle()Landroid/os/Bundle;

    move-result-object v0

    invoke-static {v2, v0}, LyX0;->r(Landroid/app/PendingIntent;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/app/PendingIntent$CanceledException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    const-string v3, "TextClassification"

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "error sending pendingIntent: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " error: "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Landroid/app/PendingIntent;->send()V

    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_9
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, LO62;

    const/4 v2, 0x0

    iput-object v2, v0, LO62;->q:LN62;

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->H()V

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->G()V

    invoke-static {v0}, Laz0;->u(LHW;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_a
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Tc;

    invoke-static {v0}, Lcom/ironsource/Tc;->c(Lcom/ironsource/Tc;)Lcom/ironsource/mediationsdk/model/NetworkSettings;

    move-result-object v0

    return-object v0

    :pswitch_b
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LnX1;

    :cond_2
    iget-object v3, v2, LnX1;->g:Ljava/lang/Object;

    monitor-enter v3

    :try_start_1
    iget-boolean v0, v2, LnX1;->c:Z

    if-nez v0, :cond_9

    const/4 v0, 0x1

    iput-boolean v0, v2, LnX1;->c:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v0, v2, LnX1;->f:LX31;

    iget-object v5, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v6, 0x0

    :goto_2
    if-ge v6, v0, :cond_8

    aget-object v7, v5, v6

    check-cast v7, LmX1;

    iget-object v8, v7, LmX1;->g:LP31;

    iget-object v7, v7, LmX1;->a:Lkotlin/jvm/functions/Function1;

    iget-object v9, v8, LP31;->b:[Ljava/lang/Object;

    iget-object v10, v8, LP31;->a:[J

    array-length v11, v10

    add-int/lit8 v11, v11, -0x2

    if-ltz v11, :cond_6

    const/4 v12, 0x0

    :goto_3
    aget-wide v13, v10, v12

    move-object/from16 v16, v5

    not-long v4, v13

    const/16 v17, 0x7

    shl-long v4, v4, v17

    and-long/2addr v4, v13

    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long v4, v4, v17

    cmp-long v4, v4, v17

    if-eqz v4, :cond_5

    sub-int v4, v12, v11

    not-int v4, v4

    ushr-int/lit8 v4, v4, 0x1f

    const/16 v5, 0x8

    rsub-int/lit8 v4, v4, 0x8

    const/4 v15, 0x0

    :goto_4
    if-ge v15, v4, :cond_4

    const-wide/16 v18, 0xff

    and-long v18, v13, v18

    const-wide/16 v20, 0x80

    cmp-long v18, v18, v20

    if-gez v18, :cond_3

    shl-int/lit8 v18, v12, 0x3

    add-int v18, v18, v15

    move/from16 v19, v5

    aget-object v5, v9, v18

    invoke-interface {v7, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_3
    move/from16 v19, v5

    :goto_5
    shr-long v13, v13, v19

    add-int/lit8 v15, v15, 0x1

    move/from16 v5, v19

    goto :goto_4

    :cond_4
    if-ne v4, v5, :cond_7

    :cond_5
    if-eq v12, v11, :cond_7

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v5, v16

    goto :goto_3

    :cond_6
    move-object/from16 v16, v5

    :cond_7
    invoke-virtual {v8}, LP31;->b()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    add-int/lit8 v6, v6, 0x1

    move-object/from16 v5, v16

    goto :goto_2

    :goto_6
    const/4 v15, 0x0

    goto :goto_7

    :catchall_0
    move-exception v0

    goto :goto_6

    :cond_8
    const/4 v15, 0x0

    :try_start_3
    iput-boolean v15, v2, LnX1;->c:Z

    goto :goto_8

    :catchall_1
    move-exception v0

    goto :goto_9

    :goto_7
    iput-boolean v15, v2, LnX1;->c:Z

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :cond_9
    :goto_8
    monitor-exit v3

    invoke-virtual {v2}, LnX1;->b()Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_9
    monitor-exit v3

    throw v0

    :pswitch_c
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, LAT1;

    iget-object v2, v0, LAT1;->a:LzF0;

    invoke-interface {v2}, LzF0;->f()LkE0;

    move-result-object v3

    instance-of v4, v3, LXD0;

    const/4 v5, 0x0

    if-eqz v4, :cond_a

    check-cast v3, LXD0;

    goto :goto_a

    :cond_a
    move-object v3, v5

    :goto_a
    if-eqz v3, :cond_11

    const-class v4, Lexpo/modules/kotlin/sharedobjects/SharedRef;

    sget-object v6, LIF1;->a:LJF1;

    invoke-virtual {v6, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    if-eqz v2, :cond_b

    invoke-interface {v2}, LzF0;->j()Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_b

    invoke-static {v2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LGF0;

    goto :goto_b

    :cond_b
    move-object v2, v5

    :goto_b
    sget-object v3, LGF0;->c:LGF0;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_c

    goto :goto_d

    :cond_c
    if-eqz v2, :cond_d

    iget-object v5, v2, LGF0;->b:LzF0;

    :cond_d
    if-eqz v5, :cond_e

    goto :goto_d

    :cond_e
    iget-object v0, v0, LAT1;->c:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LzF0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "The "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " type should contain the type of the inner ref"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_f
    invoke-interface {v3}, LXD0;->b()Ljava/util/List;

    move-result-object v2

    invoke-static {v2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LzF0;

    if-eqz v2, :cond_10

    invoke-interface {v2}, LzF0;->f()LkE0;

    move-result-object v3

    goto :goto_c

    :cond_10
    move-object v3, v5

    :goto_c
    instance-of v4, v3, LXD0;

    if-eqz v4, :cond_a

    check-cast v3, LXD0;

    goto :goto_a

    :cond_11
    :goto_d
    return-object v5

    :pswitch_d
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, LrS1;

    iget-object v2, v0, LrS1;->c:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LoV1;

    iget-wide v3, v3, LoV1;->a:J

    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v3, v3, v5

    if-nez v3, :cond_12

    goto :goto_e

    :cond_12
    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LoV1;

    iget-wide v3, v3, LoV1;->a:J

    invoke-static {v3, v4}, LoV1;->e(J)Z

    move-result v3

    if-eqz v3, :cond_13

    :goto_e
    const/4 v0, 0x0

    goto :goto_f

    :cond_13
    iget-object v0, v0, LrS1;->a:LqS1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LoV1;

    iget-wide v2, v2, LoV1;->a:J

    invoke-virtual {v0, v2, v3}, LqS1;->createShader-uvyYCjk(J)Landroid/graphics/Shader;

    move-result-object v0

    :goto_f
    return-object v0

    :pswitch_e
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, LCQ1;

    iget-object v2, v0, LCQ1;->k:[LAQ1;

    invoke-static {v0, v2}, LQF0;->G(LAQ1;[LAQ1;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_f
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    return-object v0

    :pswitch_10
    iget-object v0, v1, LKN1;->b:Ljava/lang/Object;

    check-cast v0, LLN1;

    sget-object v2, LEj1;->a:LYC;

    invoke-static {v0, v2}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt9;

    iput-object v2, v0, LLN1;->n:Lt9;

    if-eqz v2, :cond_14

    new-instance v3, Ls9;

    iget-object v4, v2, Lt9;->a:Landroid/content/Context;

    iget-object v5, v2, Lt9;->b:LcR;

    iget-wide v6, v2, Lt9;->c:J

    iget-object v8, v2, Lt9;->d:Lrk1;

    invoke-direct/range {v3 .. v8}, Ls9;-><init>(Landroid/content/Context;LcR;JLrk1;)V

    goto :goto_10

    :cond_14
    const/4 v3, 0x0

    :goto_10
    iput-object v3, v0, LLN1;->o:Ls9;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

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
