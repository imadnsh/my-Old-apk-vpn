.class public final synthetic LV9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LV9;->a:I

    iput-object p2, p0, LV9;->b:Ljava/lang/Object;

    iput-object p3, p0, LV9;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/List;)V
    .locals 1

    .line 2
    const/16 v0, 0xe

    iput v0, p0, LV9;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV9;->c:Ljava/lang/Object;

    iput-object p2, p0, LV9;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    iget v0, p0, LV9;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LcG1;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, LcG1;->b(Ljava/lang/CharSequence;)LsW0;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LP31;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LLC;

    iget-object v2, v0, LP31;->b:[Ljava/lang/Object;

    iget-object v0, v0, LP31;->a:[J

    array-length v3, v0

    add-int/lit8 v3, v3, -0x2

    if-ltz v3, :cond_3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    aget-wide v6, v0, v5

    not-long v8, v6

    const/4 v10, 0x7

    shl-long/2addr v8, v10

    and-long/2addr v8, v6

    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v8, v10

    cmp-long v8, v8, v10

    if-eqz v8, :cond_2

    sub-int v8, v5, v3

    not-int v8, v8

    ushr-int/lit8 v8, v8, 0x1f

    const/16 v9, 0x8

    rsub-int/lit8 v8, v8, 0x8

    move v10, v4

    :goto_1
    if-ge v10, v8, :cond_1

    const-wide/16 v11, 0xff

    and-long/2addr v11, v6

    const-wide/16 v13, 0x80

    cmp-long v11, v11, v13

    if-gez v11, :cond_0

    shl-int/lit8 v11, v5, 0x3

    add-int/2addr v11, v10

    aget-object v11, v2, v11

    invoke-virtual {v1, v11}, LLC;->z(Ljava/lang/Object;)V

    :cond_0
    shr-long/2addr v6, v9

    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_1
    if-ne v8, v9, :cond_3

    :cond_2
    if-eq v5, v3, :cond_3

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/views/modal/ReactModalHostView;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LmB;

    iget-object v0, v0, Lcom/facebook/react/views/modal/ReactModalHostView;->d:LvA1;

    if-eqz v0, :cond_4

    check-cast v0, LX5;

    iget-object v2, v0, LX5;->b:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/uimanager/events/EventDispatcher;

    iget-object v3, v0, LX5;->c:Ljava/lang/Object;

    check-cast v3, LS92;

    iget-object v0, v0, LX5;->d:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/views/modal/ReactModalHostView;

    invoke-static {v2, v3, v0, v1}, Lcom/facebook/react/views/modal/ReactModalHostManager;->b(Lcom/facebook/react/uimanager/events/EventDispatcher;LS92;Lcom/facebook/react/views/modal/ReactModalHostView;LmB;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "onRequestClose callback must be set if back key is expected to close the modal"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_2
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lte0;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LV31;

    sget-object v2, Ls40;->b:Ls40;

    invoke-interface {v1, v2}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_3
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Le40;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LRc1;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LRc1;

    iget-object v0, v0, LRc1;->a:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    iget-object v1, v1, LRc1;->a:Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    invoke-static {v0, v1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    return-object v0

    :pswitch_5
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LjU;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LOD1;

    iget-object v0, v0, LjU;->b:Ljava/lang/Object;

    check-cast v0, Ldj;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {v1}, LOD1;->invoke()Ljava/lang/Object;

    :goto_2
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_6
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LfM1;

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;->c(Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;LfM1;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_7
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/datasource/MaxAdRevenueListener;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Landroid/os/Bundle;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/data/datasource/MaxAdRevenueListener;->b(Lcom/unity3d/ads/core/data/datasource/MaxAdRevenueListener;Landroid/os/Bundle;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_8
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;->b(Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_9
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;->a(Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;Lcom/unity3d/ads/core/data/model/AdObject;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_a
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LtL1;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LrL1;

    new-instance v2, LCM0;

    sget-object v3, Lt00;->a:Lt00;

    invoke-direct {v2, v0, v3, v1}, LCM0;-><init>(LtL1;Ljava/util/Map;LrL1;)V

    return-object v2

    :pswitch_b
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LrR;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LXk1;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LHk1;

    new-instance v2, LH9;

    iget-object v3, v1, LXk1;->d:LjG0;

    iget-object v3, v3, LjG0;->f:Ljava/lang/Object;

    check-cast v3, LJL0;

    invoke-virtual {v3}, LJL0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LBx0;

    invoke-direct {v2, v3, v0}, LH9;-><init>(LBx0;LFB1;)V

    new-instance v3, LIk1;

    invoke-direct {v3, v1, v0, v2}, LIk1;-><init>(LXk1;LHk1;LH9;)V

    return-object v3

    :pswitch_c
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LrR;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LHK0;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoK0;

    new-instance v2, LH9;

    iget-object v3, v1, LHK0;->d:LzK0;

    iget-object v3, v3, LzK0;->f:LJL0;

    invoke-virtual {v3}, LJL0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LBx0;

    invoke-direct {v2, v3, v0}, LH9;-><init>(LBx0;LFB1;)V

    new-instance v3, LpK0;

    invoke-direct {v3, v1, v0, v2}, LpK0;-><init>(LHK0;LoK0;LH9;)V

    return-object v3

    :pswitch_d
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LAQ1;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LtB0;

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    iget-object v3, v1, LtB0;->a:LEB0;

    invoke-static {v1, v0}, LLV1;->N(LtB0;LAQ1;)V

    invoke-interface {v0}, LAQ1;->e()I

    move-result v1

    const/4 v3, 0x0

    move v4, v3

    :goto_3
    if-ge v4, v1, :cond_b

    invoke-interface {v0, v4}, LAQ1;->g(I)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_6
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, LaC0;

    if-eqz v8, :cond_6

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_7
    invoke-static {v6}, Ltz;->l1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LaC0;

    if-eqz v5, :cond_a

    invoke-interface {v5}, LaC0;->names()[Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_a

    array-length v6, v5

    move v7, v3

    :goto_5
    if-ge v7, v6, :cond_a

    aget-object v8, v5, v7

    invoke-interface {v0}, LAQ1;->b()LQF0;

    move-result-object v9

    sget-object v10, LFQ1;->g:LFQ1;

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_8

    const-string v9, "enum value"

    goto :goto_6

    :cond_8
    const-string v9, "property"

    :goto_6
    invoke-interface {v2, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_9

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-interface {v2, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v7, v7, 0x1

    goto :goto_5

    :cond_9
    new-instance v1, Lkotlinx/serialization/json/internal/JsonException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "The suggested name \'"

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\' for "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v5, 0x20

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-interface {v0, v4}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " is already one of the names for "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {v8, v2}, LfW0;->h0(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-interface {v0, v2}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " in "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "message"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_a
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_3

    :cond_b
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_c

    sget-object v2, Lt00;->a:Lt00;

    :cond_c
    return-object v2

    :pswitch_e
    iget-object v0, p0, LV9;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LV9;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1}, Lcom/ironsource/Ib;->d(Ljava/lang/String;Ljava/util/List;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_f
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/b1;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/H;

    invoke-static {v0, v1}, Lcom/ironsource/H;->b(Lcom/ironsource/b1;Lcom/ironsource/H;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object v0

    return-object v0

    :pswitch_10
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LYE1;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Lqb0;

    sget-object v2, LZn1;->a:LYC;

    invoke-static {v1, v2}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v0, LYE1;->a:Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_11
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lz10;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lt10;

    iget-object v0, v0, Lz10;->a:[Ljava/lang/Enum;

    array-length v3, v0

    invoke-direct {v2, v1, v3}, Lt10;-><init>(Ljava/lang/String;I)V

    array-length v1, v0

    const/4 v3, 0x0

    move v4, v3

    :goto_7
    if-ge v4, v1, :cond_d

    aget-object v5, v0, v4

    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5, v3}, LGp1;->k(Ljava/lang/String;Z)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_7

    :cond_d
    return-object v2

    :pswitch_12
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lc72;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LYI0;

    invoke-interface {v0, v1}, Lc72;->K(LYI0;)J

    move-result-wide v0

    invoke-static {v0, v1}, LFB1;->A0(J)J

    move-result-wide v0

    new-instance v2, Lyx0;

    invoke-direct {v2, v0, v1}, Lyx0;-><init>(J)V

    return-object v2

    :pswitch_13
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, La72;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Lq72;

    check-cast v0, Ll72;

    iget-object v0, v0, Ll72;->d:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_14
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LJC;

    iget-object v0, v0, LJC;->a:LfC;

    iget-object v1, v0, LfC;->c:LgW1;

    invoke-virtual {v1}, LgW1;->d()LfW1;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    :goto_8
    :try_start_0
    iget v5, v1, LgW1;->b:I

    const/4 v6, 0x0

    if-ge v4, v5, :cond_17

    invoke-virtual {v2, v4}, LfW1;->l(I)Z

    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v7, p0, LV9;->c:Ljava/lang/Object;

    if-eqz v5, :cond_11

    :try_start_1
    invoke-virtual {v2, v4}, LfW1;->n(I)Ljava/lang/Object;

    move-result-object v5

    if-eq v5, v7, :cond_10

    instance-of v8, v5, LwG1;

    if-eqz v8, :cond_e

    check-cast v5, LwG1;

    goto :goto_9

    :cond_e
    move-object v5, v6

    :goto_9
    if-eqz v5, :cond_f

    iget-object v5, v5, LwG1;->a:LvG1;

    goto :goto_a

    :cond_f
    move-object v5, v6

    :goto_a
    if-ne v5, v7, :cond_11

    :cond_10
    new-instance v3, LWc1;

    invoke-direct {v3, v4, v6}, LWc1;-><init>(ILjava/lang/Integer;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v2}, LfW1;->c()V

    move-object v6, v3

    goto :goto_10

    :catchall_0
    move-exception v0

    goto/16 :goto_12

    :cond_11
    :try_start_2
    iget-object v5, v2, LfW1;->b:[I

    invoke-static {v4, v5}, LiW1;->c(I[I)I

    move-result v8

    add-int/lit8 v9, v4, 0x1

    iget v10, v2, LfW1;->c:I

    if-ge v9, v10, :cond_12

    mul-int/lit8 v10, v9, 0x5

    add-int/lit8 v10, v10, 0x4

    aget v5, v5, v10

    goto :goto_b

    :cond_12
    iget v5, v2, LfW1;->e:I

    :goto_b
    sub-int/2addr v5, v8

    move v8, v3

    :goto_c
    if-ge v8, v5, :cond_18

    invoke-virtual {v2, v4, v8}, LfW1;->h(II)Ljava/lang/Object;

    move-result-object v10

    if-eq v10, v7, :cond_16

    instance-of v11, v10, LwG1;

    if-eqz v11, :cond_13

    check-cast v10, LwG1;

    goto :goto_d

    :cond_13
    move-object v10, v6

    :goto_d
    if-eqz v10, :cond_14

    iget-object v10, v10, LwG1;->a:LvG1;

    goto :goto_e

    :cond_14
    move-object v10, v6

    :goto_e
    if-ne v10, v7, :cond_15

    goto :goto_f

    :cond_15
    add-int/lit8 v8, v8, 0x1

    goto :goto_c

    :cond_16
    :goto_f
    new-instance v6, LWc1;

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-direct {v6, v4, v3}, LWc1;-><init>(ILjava/lang/Integer;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_17
    invoke-virtual {v2}, LfW1;->c()V

    goto :goto_10

    :cond_18
    move v4, v9

    goto :goto_8

    :goto_10
    if-eqz v6, :cond_19

    iget v2, v6, LWc1;->a:I

    iget-object v3, v6, LWc1;->b:Ljava/lang/Integer;

    invoke-virtual {v1}, LgW1;->d()LfW1;

    move-result-object v1

    :try_start_3
    invoke-static {v1, v2, v3}, Lsh0;->a0(LfW1;ILjava/lang/Integer;)Ljava/util/ArrayList;

    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    invoke-virtual {v1}, LfW1;->c()V

    invoke-virtual {v0}, LfC;->E()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, v2}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    goto :goto_11

    :catchall_1
    move-exception v0

    invoke-virtual {v1}, LfW1;->c()V

    throw v0

    :cond_19
    sget-object v0, Ls00;->a:Ls00;

    :goto_11
    new-instance v1, LQB;

    invoke-direct {v1, v0}, LQB;-><init>(Ljava/util/List;)V

    return-object v1

    :goto_12
    invoke-virtual {v2}, LfW1;->c()V

    throw v0

    :pswitch_15
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/CommonInitAwaitingGetHeaderBiddingToken;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/domain/CommonInitAwaitingGetHeaderBiddingToken;->b(Lcom/unity3d/ads/core/domain/CommonInitAwaitingGetHeaderBiddingToken;Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_16
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-ge v2, v3, :cond_1a

    invoke-static {v0, v1}, Landroid/provider/MediaStore$Images$Media;->getBitmap(Landroid/content/ContentResolver;Landroid/net/Uri;)Landroid/graphics/Bitmap;

    move-result-object v0

    goto :goto_13

    :cond_1a
    invoke-static {v0, v1}, LP2;->c(Landroid/content/ContentResolver;Landroid/net/Uri;)Landroid/graphics/ImageDecoder$Source;

    move-result-object v0

    const-string v1, "createSource(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Ldy;->f(Landroid/graphics/ImageDecoder$Source;)Landroid/graphics/Bitmap;

    move-result-object v0

    :goto_13
    return-object v0

    :pswitch_17
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LOw2;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Class;

    iget-object v0, v0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_18
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lk92;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Lwd;

    if-eqz v0, :cond_1e

    iget-object v2, v0, Lk92;->c:LlX1;

    invoke-virtual {v2}, LlX1;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1b

    iget-object v2, v0, Lk92;->b:Lwd;

    goto :goto_15

    :cond_1b
    new-instance v3, LP62;

    iget-object v4, v0, Lk92;->b:Lwd;

    invoke-direct {v3, v4}, LP62;-><init>(Lwd;)V

    invoke-virtual {v2}, LlX1;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_14
    if-ge v5, v4, :cond_1c

    invoke-virtual {v2, v5}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-interface {v6, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v5, v5, 0x1

    goto :goto_14

    :cond_1c
    iget-object v2, v3, LP62;->b:Lwd;

    :goto_15
    iput-object v2, v0, Lk92;->b:Lwd;

    if-nez v2, :cond_1d

    goto :goto_16

    :cond_1d
    move-object v1, v2

    :cond_1e
    :goto_16
    return-object v1

    :pswitch_19
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LHl;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, LwJ0;

    iget-object v2, v0, LHl;->d:LAS1;

    iget-object v3, v1, LwJ0;->a:Lvu;

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v3

    invoke-virtual {v1}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v5

    invoke-interface {v2, v3, v4, v5, v1}, LAS1;->createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;

    move-result-object v1

    iput-object v1, v0, LHl;->i:Lvh1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1a
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Ltv;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    invoke-interface {v0, v1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1b
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, LYE1;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v0, LYE1;->a:Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1c
    iget-object v0, p0, LV9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/configuration/AndroidManifestIntPropertyReader;

    iget-object v1, p0, LV9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/configuration/AndroidManifestIntPropertyReader;->a(Lcom/unity3d/ads/core/configuration/AndroidManifestIntPropertyReader;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    nop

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
