.class public final synthetic LEb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LEb;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LwF;)V
    .locals 0

    .line 2
    const/16 p1, 0xe

    iput p1, p0, LEb;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget v2, v1, LEb;->a:I

    const/16 v3, 0x10

    const/4 v4, 0x0

    const/4 v5, 0x1

    packed-switch v2, :pswitch_data_0

    check-cast v0, Ldo1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    sget-object v2, LVW1;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    sget-object v3, LVW1;->i:Ljava/lang/Object;

    move-object v5, v3

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    :goto_0
    if-ge v4, v5, :cond_0

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-interface {v6, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    monitor-exit v2

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_1
    monitor-exit v2

    throw v0

    :pswitch_1
    check-cast v0, Ljg0;

    const-string v2, "it"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Llg0;->o:Landroid/graphics/PointF;

    iget v2, v0, Ljg0;->f:I

    invoke-static {v2}, LwN;->k(I)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-boolean v0, v0, Ljg0;->G:Z

    if-nez v0, :cond_1

    move v4, v5

    :cond_1
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_2
    check-cast v0, LMd1;

    invoke-static {v0}, Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;->e(LMd1;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_3
    check-cast v0, Ljava/util/Map$Entry;

    const-string v2, "<destruct>"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LY60;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget-wide v6, v0, LY60;->b:J

    cmp-long v2, v2, v6

    if-ltz v2, :cond_2

    :try_start_1
    iget-object v0, v0, LY60;->a:Ljava/io/FileInputStream;

    invoke-virtual {v0}, Ljava/io/FileInputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    sget-object v2, LZ60;->e:Ljava/lang/String;

    const-string v3, "Failed to close expired file"

    invoke-static {v2, v3, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    move v4, v5

    :cond_2
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_4
    check-cast v0, Ljava/lang/Runnable;

    invoke-static {v0}, Lcom/ironsource/F1;->b(Ljava/lang/Runnable;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_5
    check-cast v0, Landroid/content/Context;

    const-string v2, "it"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Landroid/widget/ImageView;

    invoke-direct {v2, v0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    invoke-direct {v0, v3, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    sget-object v0, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    return-object v2

    :pswitch_6
    check-cast v0, Ljava/lang/Enum;

    sget v2, Lexpo/modules/kotlin/exception/EnumNoSuchValueException;->b:I

    const-string v2, "it"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    const-string v2, "\'"

    invoke-static {v2, v0, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_7
    check-cast v0, LzF0;

    const-string v2, "it"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_8
    check-cast v0, Ldq1;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_9
    check-cast v0, Lsd1;

    sget v0, LgW;->a:F

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_a
    check-cast v0, Ljava/lang/String;

    const-string v2, "it"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "\n"

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_b
    check-cast v0, Ljava/util/List;

    new-instance v2, LpP;

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    const-string v6, "null cannot be cast to non-null type kotlin.Int"

    invoke-static {v3, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    const-string v6, "null cannot be cast to non-null type kotlin.Float"

    invoke-static {v5, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Float;

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    new-instance v6, LoP;

    invoke-direct {v6, v0, v4}, LoP;-><init>(Ljava/util/List;I)V

    invoke-direct {v2, v3, v5, v6}, LpP;-><init>(IFLte0;)V

    return-object v2

    :pswitch_c
    check-cast v0, Ljava/lang/Byte;

    invoke-virtual {v0}, Ljava/lang/Byte;->byteValue()B

    move-result v0

    and-int/lit16 v0, v0, 0xff

    add-int/lit16 v0, v0, 0x100

    invoke-static {v3}, Lbz0;->s(I)V

    invoke-static {v0, v3}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    move-result-object v0

    const-string v2, "toString(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    const-string v2, "substring(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :pswitch_d
    check-cast v0, LFG;

    instance-of v2, v0, LKG;

    if-eqz v2, :cond_3

    check-cast v0, LKG;

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    :goto_3
    return-object v0

    :pswitch_e
    check-cast v0, Lrx;

    const-string v2, "$this$buildSerialDescriptor"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Ls00;->a:Ls00;

    iput-object v2, v0, Lrx;->b:Ljava/util/List;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_f
    check-cast v0, Lcom/unity3d/ads/core/data/model/InitializationState;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/CommonShouldAllowInitialization;->a(Lcom/unity3d/ads/core/data/model/InitializationState;)Lcom/unity3d/ads/core/data/model/InitializationState;

    move-result-object v0

    return-object v0

    :pswitch_10
    check-cast v0, Lcom/unity3d/ads/core/data/model/CacheResult;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/CommonCacheFile;->a(Lcom/unity3d/ads/core/data/model/CacheResult;)Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;

    move-result-object v0

    return-object v0

    :pswitch_11
    check-cast v0, Ljava/lang/Byte;

    invoke-virtual {v0}, Ljava/lang/Byte;->byteValue()B

    const-string v2, "%02x"

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_12
    check-cast v0, Ljava/lang/Byte;

    invoke-virtual {v0}, Ljava/lang/Byte;->byteValue()B

    const-string v2, "%02x"

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_13
    check-cast v0, [Ljava/lang/Object;

    const-string v2, "it"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_14
    check-cast v0, Lsn1;

    sget-object v2, LP8;->b:LD02;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v2}, LQF0;->O(Lsn1;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v2, "android.software.leanback"

    invoke-virtual {v0, v2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_4

    sget-object v0, LJq;->a:LIq;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LIq;->c:LHq;

    goto :goto_4

    :cond_4
    sget-object v0, LLq;->b:LKq;

    :goto_4
    return-object v0

    :pswitch_15
    check-cast v0, LKE;

    check-cast v0, LwJ0;

    invoke-virtual {v0}, LwJ0;->a()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_16
    check-cast v0, LXD0;

    const-string v2, "it"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_17
    check-cast v0, Le92;

    sget v0, Len;->a:I

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_18
    check-cast v0, Lm11;

    const-string v2, "$this$module"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v10, LEg;

    invoke-direct {v10, v3}, LEg;-><init>(I)V

    sget-object v12, LTs;->i:Lu12;

    sget-object v11, LbH0;->a:LbH0;

    new-instance v6, Lxn;

    const-class v2, Llq2;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    const/4 v9, 0x0

    move-object v7, v12

    invoke-direct/range {v6 .. v11}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v6}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v15, LEg;

    invoke-direct {v15, v4}, LEg;-><init>(I)V

    sget-object v16, LbH0;->b:LbH0;

    new-instance v11, Lxn;

    const-class v2, LP61;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    const/4 v14, 0x0

    invoke-direct/range {v11 .. v16}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LD50;

    invoke-direct {v2, v11}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v15, LEg;

    invoke-direct {v15, v5}, LEg;-><init>(I)V

    new-instance v11, Lxn;

    const-class v2, LNq2;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-direct/range {v11 .. v16}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LD50;

    invoke-direct {v2, v11}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v15, LEg;

    const/4 v2, 0x2

    invoke-direct {v15, v2}, LEg;-><init>(I)V

    new-instance v11, Lxn;

    const-class v2, Lfq2;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-direct/range {v11 .. v16}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LD50;

    invoke-direct {v2, v11}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v15, LEg;

    const/4 v2, 0x3

    invoke-direct {v15, v2}, LEg;-><init>(I)V

    new-instance v11, Lxn;

    const-class v2, LWn1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-direct/range {v11 .. v16}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LD50;

    invoke-direct {v2, v11}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_19
    check-cast v0, Lm11;

    const-string v2, "$this$module"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v7, LEg;

    const/4 v2, 0x4

    invoke-direct {v7, v2}, LEg;-><init>(I)V

    sget-object v9, LTs;->i:Lu12;

    sget-object v13, LbH0;->a:LbH0;

    new-instance v3, Lxn;

    const-class v2, LG01;

    sget-object v14, LIF1;->a:LJF1;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    const/4 v6, 0x0

    move-object v4, v9

    move-object v8, v13

    invoke-direct/range {v3 .. v8}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v3}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v12, LEg;

    const/4 v2, 0x5

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, LQp0;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    const/4 v11, 0x0

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v12, LEg;

    const/4 v2, 0x6

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, Ljq2;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v12, LEg;

    const/4 v2, 0x7

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, LOq2;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v12, LEg;

    const/16 v2, 0x8

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, LX70;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v12, LEg;

    const/16 v2, 0x9

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, Ldk;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1a
    check-cast v0, Lm11;

    const-string v2, "$this$module"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v7, LEg;

    const/16 v2, 0xa

    invoke-direct {v7, v2}, LEg;-><init>(I)V

    sget-object v9, LTs;->i:Lu12;

    sget-object v13, LbH0;->a:LbH0;

    new-instance v3, Lxn;

    const-class v2, LIU;

    sget-object v14, LIF1;->a:LJF1;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    const/4 v6, 0x0

    move-object v4, v9

    move-object v8, v13

    invoke-direct/range {v3 .. v8}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v3}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v12, LEg;

    const/16 v2, 0xb

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, Lo30;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    const/4 v11, 0x0

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v12, LEg;

    const/16 v2, 0xc

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, LT42;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    sget-object v11, LHg;->a:Lu12;

    new-instance v12, LEg;

    const/16 v2, 0xd

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, LSG;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v12, LEg;

    const/16 v2, 0xe

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, LoQ1;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    const/4 v11, 0x0

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    new-instance v12, LEg;

    const/16 v2, 0xf

    invoke-direct {v12, v2}, LEg;-><init>(I)V

    new-instance v8, Lxn;

    const-class v2, LF51;

    invoke-virtual {v14, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct/range {v8 .. v13}, Lxn;-><init>(LLv1;LXD0;LLv1;Lkotlin/jvm/functions/Function2;LbH0;)V

    new-instance v2, LPU1;

    invoke-direct {v2, v8}, Lgx0;-><init>(Lxn;)V

    invoke-virtual {v0, v2}, Lm11;->a(Lgx0;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1b
    check-cast v0, Lsd;

    instance-of v0, v0, Lql1;

    xor-int/2addr v0, v5

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1c
    check-cast v0, Lkotlin/Pair;

    invoke-static {v0}, Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;->a(Lkotlin/Pair;)Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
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
.end method
