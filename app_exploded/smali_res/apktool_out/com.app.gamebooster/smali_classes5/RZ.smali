.class public final LRZ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LRZ;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()V
    .locals 0

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 34

    move-object/from16 v1, p0

    iget v0, v1, LRZ;->a:I

    const-string v3, "Error with setting not visible reason"

    const-string v4, "notVisibleReason"

    const-string v5, "Error with setting ad session id"

    const-string v6, "adSessionId"

    const-string v7, "noAdView"

    const-string v8, "notAttached"

    const-string v9, "noWindowFocus"

    const-string v10, "OMIDLIB"

    const-wide/16 v11, 0xc8

    packed-switch v0, :pswitch_data_0

    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    const-wide/32 v4, 0x57e40

    add-long/2addr v2, v4

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    cmp-long v0, v4, v2

    if-gez v0, :cond_0

    const-wide/32 v4, 0xea60

    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :cond_0
    return-void

    :pswitch_0
    sget-object v0, LFe2;->i:Landroid/os/Handler;

    if-eqz v0, :cond_1

    sget-object v2, LFe2;->j:LRZ;

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    sget-object v0, LFe2;->i:Landroid/os/Handler;

    sget-object v2, LFe2;->k:LRZ;

    invoke-virtual {v0, v2, v11, v12}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    return-void

    :pswitch_1
    sget-object v0, LEe2;->i:Landroid/os/Handler;

    if-eqz v0, :cond_2

    sget-object v2, LEe2;->j:LRZ;

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    sget-object v0, LEe2;->i:Landroid/os/Handler;

    sget-object v2, LEe2;->k:LRZ;

    invoke-virtual {v0, v2, v11, v12}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_2
    return-void

    :pswitch_2
    sget-object v11, LFe2;->g:LFe2;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v11, LFe2;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    sget-object v0, LPx2;->c:LPx2;

    iget-object v0, v0, LPx2;->b:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LXw2;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1

    :cond_3
    move-object v15, v3

    const/4 v12, 0x0

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    iput-wide v2, v11, LFe2;->f:J

    iget-object v2, v11, LFe2;->c:LHU1;

    iget-object v3, v11, LFe2;->e:LhL1;

    move/from16 v23, v12

    iget-object v12, v11, LFe2;->d:LIj;

    iget-object v0, v12, LIj;->h:Ljava/lang/Object;

    move-object v13, v0

    check-cast v13, Ljava/util/HashMap;

    iget-object v0, v12, LIj;->b:Ljava/lang/Object;

    move-object v14, v0

    check-cast v14, Ljava/util/HashMap;

    iget-object v0, v12, LIj;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/util/HashSet;

    iget-object v0, v12, LIj;->i:Ljava/lang/Object;

    move-object/from16 v16, v8

    move-object v8, v0

    check-cast v8, Ljava/util/HashSet;

    iget-object v0, v12, LIj;->d:Ljava/lang/Object;

    move-object/from16 v17, v15

    move-object v15, v0

    check-cast v15, Ljava/util/HashMap;

    iget-object v0, v12, LIj;->f:Ljava/lang/Object;

    move-object/from16 v25, v11

    move-object v11, v0

    check-cast v11, Ljava/util/HashSet;

    iget-object v0, v12, LIj;->g:Ljava/lang/Object;

    move-object/from16 v18, v3

    move-object v3, v0

    check-cast v3, Ljava/util/HashSet;

    sget-object v0, LPx2;->c:LPx2;

    if-eqz v0, :cond_14

    iget-object v0, v0, LPx2;->b:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_14

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v20, v0

    move-object/from16 v0, v19

    check-cast v0, LXw2;

    move-object/from16 v26, v4

    iget-object v4, v0, LXw2;->d:Lkr2;

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    move-object/from16 v27, v5

    iget-boolean v5, v0, LXw2;->f:Z

    if-eqz v5, :cond_13

    iget-boolean v5, v0, LXw2;->g:Z

    if-nez v5, :cond_13

    iget-object v5, v0, LXw2;->h:Ljava/lang/String;

    if-eqz v4, :cond_12

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v19

    move-object/from16 v29, v6

    move-object/from16 v28, v10

    move-object/from16 v10, v19

    :goto_3
    instance-of v6, v10, Landroid/content/ContextWrapper;

    if-eqz v6, :cond_5

    instance-of v6, v10, Landroid/app/Activity;

    if-eqz v6, :cond_4

    move-object v6, v10

    check-cast v6, Landroid/app/Activity;

    goto :goto_4

    :cond_4
    check-cast v10, Landroid/content/ContextWrapper;

    invoke-virtual {v10}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v10

    goto :goto_3

    :cond_5
    const/4 v6, 0x0

    :goto_4
    if-eqz v6, :cond_6

    invoke-virtual {v6}, Landroid/app/Activity;->isInPictureInPictureMode()Z

    move-result v6

    goto :goto_5

    :cond_6
    const/4 v6, 0x0

    :goto_5
    if-eqz v6, :cond_7

    invoke-virtual {v8, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_7
    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v10

    if-nez v10, :cond_8

    move-object/from16 v30, v8

    move-object/from16 v6, v16

    goto/16 :goto_9

    :cond_8
    iget-object v10, v12, LIj;->j:Ljava/lang/Object;

    check-cast v10, Ljava/util/WeakHashMap;

    invoke-virtual {v4}, Landroid/view/View;->hasWindowFocus()Z

    move-result v19

    if-eqz v19, :cond_9

    invoke-virtual {v10, v4}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_6
    move/from16 v19, v6

    goto :goto_7

    :cond_9
    invoke-virtual {v10, v4}, Ljava/util/WeakHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_a

    invoke-virtual {v10, v4}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    goto :goto_6

    :cond_a
    move/from16 v19, v6

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v10, v4, v6}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v10, v6

    :goto_7
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_b

    if-nez v19, :cond_b

    move-object/from16 v30, v8

    move-object v6, v9

    goto :goto_9

    :cond_b
    new-instance v6, Ljava/util/HashSet;

    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    move-object v10, v4

    :goto_8
    if-eqz v10, :cond_e

    invoke-static {v10}, LVs2;->a(Landroid/view/View;)Ljava/lang/String;

    move-result-object v19

    if-eqz v19, :cond_c

    move-object/from16 v30, v8

    move-object/from16 v6, v19

    goto :goto_9

    :cond_c
    invoke-virtual {v6, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v10}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v10

    move-object/from16 v30, v8

    instance-of v8, v10, Landroid/view/View;

    if-eqz v8, :cond_d

    check-cast v10, Landroid/view/View;

    move-object/from16 v8, v30

    goto :goto_8

    :cond_d
    move-object/from16 v8, v30

    const/4 v10, 0x0

    goto :goto_8

    :cond_e
    move-object/from16 v30, v8

    invoke-virtual {v1, v6}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    const/4 v6, 0x0

    :goto_9
    if-nez v6, :cond_11

    invoke-virtual {v11, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v14, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LXw2;->c:Lkz2;

    iget-object v0, v0, Lkz2;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_10

    :cond_f
    :goto_a
    move-object/from16 v0, v20

    move-object/from16 v4, v26

    move-object/from16 v5, v27

    move-object/from16 v10, v28

    move-object/from16 v6, v29

    move-object/from16 v8, v30

    goto/16 :goto_2

    :cond_10
    invoke-static {v0}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object v0

    throw v0

    :cond_11
    if-eq v6, v9, :cond_f

    invoke-virtual {v3, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v15, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v13, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    :cond_12
    move-object/from16 v29, v6

    move-object/from16 v30, v8

    move-object/from16 v28, v10

    invoke-virtual {v3, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v13, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v0, v20

    move-object/from16 v4, v26

    move-object/from16 v5, v27

    goto/16 :goto_2

    :cond_13
    move-object/from16 v29, v6

    move-object/from16 v30, v8

    move-object/from16 v28, v10

    goto :goto_a

    :cond_14
    move-object/from16 v26, v4

    move-object/from16 v27, v5

    move-object/from16 v29, v6

    move-object/from16 v30, v8

    move-object/from16 v28, v10

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v20

    iget-object v0, v2, LHU1;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lu62;

    invoke-virtual {v3}, Ljava/util/HashSet;->size()I

    move-result v0

    if-lez v0, :cond_17

    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_17

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Ljava/lang/String;

    const/4 v7, 0x0

    invoke-virtual {v4, v7}, Lu62;->a(Landroid/view/View;)Lorg/json/JSONObject;

    move-result-object v8

    invoke-virtual {v15, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    iget-object v7, v2, LHU1;->a:Ljava/lang/Object;

    check-cast v7, LGU1;

    invoke-virtual {v13, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_15

    invoke-virtual {v7, v0}, LGU1;->a(Landroid/view/View;)Lorg/json/JSONObject;

    move-result-object v7

    move-object/from16 v10, v29

    :try_start_1
    invoke-virtual {v7, v10, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    move-object/from16 v29, v27

    move-object/from16 v27, v1

    move-object/from16 v1, v29

    move-object/from16 v29, v28

    move-object/from16 v28, v2

    move-object/from16 v2, v29

    :goto_c
    move-object/from16 v29, v3

    move-object/from16 v3, v26

    goto :goto_d

    :catch_1
    move-exception v0

    move-object/from16 v33, v27

    move-object/from16 v27, v1

    move-object/from16 v1, v33

    move-object/from16 v33, v28

    move-object/from16 v28, v2

    move-object/from16 v2, v33

    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_c

    :goto_d
    :try_start_2
    invoke-virtual {v7, v3, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    move-object/from16 v9, v17

    goto :goto_e

    :catch_2
    move-exception v0

    move-object/from16 v9, v17

    invoke-static {v2, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_e
    invoke-static {v8, v7}, LUx2;->c(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    goto :goto_f

    :cond_15
    move-object/from16 v9, v27

    move-object/from16 v27, v1

    move-object v1, v9

    move-object/from16 v9, v28

    move-object/from16 v28, v2

    move-object v2, v9

    move-object/from16 v9, v17

    move-object/from16 v10, v29

    move-object/from16 v29, v3

    move-object/from16 v3, v26

    :goto_f
    invoke-static {v8}, LUx2;->d(Lorg/json/JSONObject;)V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-object/from16 v6, v18

    iget-object v7, v6, LhL1;->b:Ljava/lang/Object;

    check-cast v7, LpI1;

    new-instance v16, LOy2;

    const/16 v22, 0x0

    move-object/from16 v18, v0

    move-object/from16 v17, v6

    move-object/from16 v19, v8

    invoke-direct/range {v16 .. v22}, LOy2;-><init>(LhL1;Ljava/util/HashSet;Lorg/json/JSONObject;JI)V

    move-object/from16 v0, v16

    iput-object v7, v0, LBx2;->a:LpI1;

    iget-object v8, v7, LpI1;->c:Ljava/lang/Object;

    check-cast v8, Ljava/util/ArrayDeque;

    invoke-virtual {v8, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object v0, v7, LpI1;->d:Ljava/lang/Object;

    check-cast v0, LBx2;

    if-nez v0, :cond_16

    invoke-virtual {v7}, LpI1;->d()V

    :cond_16
    move-object/from16 v17, v27

    move-object/from16 v27, v1

    move-object/from16 v1, v17

    move-object/from16 v17, v28

    move-object/from16 v28, v2

    move-object/from16 v2, v17

    move-object/from16 v26, v3

    move-object/from16 v18, v6

    move-object/from16 v17, v9

    move-object/from16 v3, v29

    move-object/from16 v29, v10

    goto/16 :goto_b

    :cond_17
    move-object/from16 v27, v1

    move-object/from16 v29, v3

    move-object/from16 v6, v18

    invoke-virtual {v11}, Ljava/util/HashSet;->size()I

    move-result v0

    if-lez v0, :cond_21

    const/4 v7, 0x0

    invoke-virtual {v4, v7}, Lu62;->a(Landroid/view/View;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    sget-object v2, LPx2;->c:LPx2;

    if-eqz v2, :cond_1f

    iget-object v2, v2, LPx2;->b:Ljava/util/ArrayList;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v3

    mul-int/lit8 v3, v3, 0x2

    add-int/lit8 v3, v3, 0x3

    new-instance v5, Ljava/util/IdentityHashMap;

    invoke-direct {v5, v3}, Ljava/util/IdentityHashMap;-><init>(I)V

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_18
    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LXw2;

    iget-object v3, v3, LXw2;->d:Lkr2;

    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_18

    invoke-virtual {v3}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v7

    if-nez v7, :cond_19

    goto :goto_10

    :cond_19
    invoke-virtual {v3}, Landroid/view/View;->isShown()Z

    move-result v7

    if-nez v7, :cond_1a

    goto :goto_10

    :cond_1a
    move-object v7, v3

    :goto_11
    if-eqz v7, :cond_1d

    invoke-virtual {v7}, Landroid/view/View;->getAlpha()F

    move-result v8

    cmpl-float v8, v8, v23

    if-nez v8, :cond_1b

    goto :goto_10

    :cond_1b
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v7

    instance-of v8, v7, Landroid/view/View;

    if-eqz v8, :cond_1c

    check-cast v7, Landroid/view/View;

    goto :goto_11

    :cond_1c
    const/4 v7, 0x0

    goto :goto_11

    :cond_1d
    invoke-virtual {v3}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    if-eqz v3, :cond_18

    invoke-virtual {v5, v3}, Ljava/util/IdentityHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_18

    invoke-virtual {v5, v3, v3}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, Landroid/view/View;->getZ()F

    move-result v7

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v8

    :goto_12
    if-lez v8, :cond_1e

    add-int/lit8 v9, v8, -0x1

    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/view/View;

    invoke-virtual {v9}, Landroid/view/View;->getZ()F

    move-result v9

    cmpl-float v9, v9, v7

    if-lez v9, :cond_1e

    add-int/lit8 v8, v8, -0x1

    goto :goto_12

    :cond_1e
    invoke-virtual {v1, v8, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    goto :goto_10

    :cond_1f
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_13
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_20

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    iget-object v3, v4, Lu62;->a:Ljava/lang/Object;

    check-cast v3, LGU1;

    move-object/from16 v5, v25

    const/4 v7, 0x0

    invoke-virtual {v5, v2, v3, v0, v7}, LFe2;->a(Landroid/view/View;LGU1;Lorg/json/JSONObject;Z)V

    goto :goto_13

    :cond_20
    move-object/from16 v5, v25

    invoke-static {v0}, LUx2;->d(Lorg/json/JSONObject;)V

    iget-object v1, v6, LhL1;->b:Ljava/lang/Object;

    check-cast v1, LpI1;

    new-instance v16, LOy2;

    const/16 v22, 0x1

    move-object/from16 v19, v0

    move-object/from16 v17, v6

    move-object/from16 v18, v11

    invoke-direct/range {v16 .. v22}, LOy2;-><init>(LhL1;Ljava/util/HashSet;Lorg/json/JSONObject;JI)V

    move-object/from16 v0, v16

    iput-object v1, v0, LBx2;->a:LpI1;

    iget-object v2, v1, LpI1;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayDeque;

    invoke-virtual {v2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object v0, v1, LpI1;->d:Ljava/lang/Object;

    check-cast v0, LBx2;

    if-nez v0, :cond_22

    invoke-virtual {v1}, LpI1;->d()V

    goto :goto_14

    :cond_21
    move-object/from16 v18, v11

    move-object/from16 v5, v25

    iget-object v0, v6, LhL1;->b:Ljava/lang/Object;

    check-cast v0, LpI1;

    new-instance v1, LAy2;

    invoke-direct {v1, v6}, LBx2;-><init>(LhL1;)V

    iput-object v0, v1, LBx2;->a:LpI1;

    iget-object v2, v0, LpI1;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayDeque;

    invoke-virtual {v2, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object v1, v0, LpI1;->d:Ljava/lang/Object;

    check-cast v1, LBx2;

    if-nez v1, :cond_22

    invoke-virtual {v0}, LpI1;->d()V

    :cond_22
    :goto_14
    invoke-virtual {v14}, Ljava/util/HashMap;->clear()V

    iget-object v0, v12, LIj;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    invoke-virtual {v15}, Ljava/util/HashMap;->clear()V

    invoke-virtual/range {v27 .. v27}, Ljava/util/HashSet;->clear()V

    invoke-virtual/range {v18 .. v18}, Ljava/util/HashSet;->clear()V

    invoke-virtual/range {v29 .. v29}, Ljava/util/HashSet;->clear()V

    invoke-virtual {v13}, Ljava/util/HashMap;->clear()V

    const/4 v7, 0x0

    iput-boolean v7, v12, LIj;->a:Z

    invoke-virtual/range {v30 .. v30}, Ljava/util/HashSet;->clear()V

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iget-wide v2, v5, LFe2;->f:J

    sub-long/2addr v0, v2

    iget-object v2, v5, LFe2;->a:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-lez v3, :cond_25

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_23

    goto :goto_15

    :cond_23
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_24

    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    const/16 v24, 0x0

    throw v24

    :cond_24
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_25
    :goto_15
    sget-object v0, LdA2;->d:LdA2;

    iget-object v1, v0, LdA2;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    if-nez v1, :cond_26

    goto :goto_16

    :cond_26
    const-string v2, "keyguard"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/KeyguardManager;

    if-nez v1, :cond_27

    goto :goto_16

    :cond_27
    invoke-virtual {v1}, Landroid/app/KeyguardManager;->isDeviceLocked()Z

    move-result v1

    iget-boolean v2, v0, LdA2;->b:Z

    invoke-virtual {v0, v2, v1}, LdA2;->a(ZZ)V

    iput-boolean v1, v0, LdA2;->c:Z

    :goto_16
    return-void

    :pswitch_3
    move-object v15, v3

    move-object v3, v4

    move-object v1, v5

    move-object/from16 v16, v8

    move-object v2, v10

    const/16 v23, 0x0

    move-object v10, v6

    sget-object v4, LEe2;->g:LEe2;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v4, LEe2;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    sget-object v0, LVx2;->c:LVx2;

    iget-object v0, v0, LVx2;->b:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_28

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LWw2;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_17

    :cond_28
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v5

    iput-wide v5, v4, LEe2;->f:J

    iget-object v5, v4, LEe2;->c:LPH1;

    iget-object v6, v4, LEe2;->e:LhJ1;

    iget-object v8, v4, LEe2;->d:LEw2;

    iget-object v11, v8, LEw2;->g:Ljava/util/HashMap;

    iget-object v12, v8, LEw2;->a:Ljava/util/HashMap;

    iget-object v13, v8, LEw2;->d:Ljava/util/HashSet;

    iget-object v14, v8, LEw2;->c:Ljava/util/HashMap;

    move-object/from16 v17, v4

    iget-object v4, v8, LEw2;->e:Ljava/util/HashSet;

    move-object/from16 v26, v6

    iget-object v6, v8, LEw2;->f:Ljava/util/HashSet;

    sget-object v0, LVx2;->c:LVx2;

    if-eqz v0, :cond_35

    iget-object v0, v0, LVx2;->b:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_35

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v19, v0

    move-object/from16 v0, v18

    check-cast v0, LWw2;

    move-object/from16 v18, v15

    iget-object v15, v0, LWw2;->d:Lkr2;

    invoke-virtual {v15}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Landroid/view/View;

    move-object/from16 v20, v3

    iget-boolean v3, v0, LWw2;->f:Z

    if-eqz v3, :cond_34

    iget-boolean v3, v0, LWw2;->g:Z

    if-nez v3, :cond_34

    iget-object v3, v0, LWw2;->h:Ljava/lang/String;

    if-eqz v15, :cond_33

    invoke-virtual {v15}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v21

    if-nez v21, :cond_29

    move-object/from16 v21, v1

    move-object/from16 v32, v2

    move-object/from16 v22, v8

    move-object/from16 v1, v16

    goto/16 :goto_1c

    :cond_29
    move-object/from16 v21, v1

    iget-object v1, v8, LEw2;->h:Ljava/util/WeakHashMap;

    invoke-virtual {v15}, Landroid/view/View;->hasWindowFocus()Z

    move-result v22

    if-eqz v22, :cond_2a

    invoke-virtual {v1, v15}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_19
    move-object/from16 v22, v8

    goto :goto_1a

    :cond_2a
    invoke-virtual {v1, v15}, Ljava/util/WeakHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_2b

    invoke-virtual {v1, v15}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    goto :goto_19

    :cond_2b
    move-object/from16 v22, v8

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v15, v8}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v1, v8

    :goto_1a
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2c

    move-object/from16 v32, v2

    move-object v1, v9

    goto :goto_1c

    :cond_2c
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    move-object v8, v15

    :goto_1b
    if-eqz v8, :cond_2f

    invoke-static {v8}, Let2;->a(Landroid/view/View;)Ljava/lang/String;

    move-result-object v25

    if-eqz v25, :cond_2d

    move-object/from16 v32, v2

    move-object/from16 v1, v25

    goto :goto_1c

    :cond_2d
    invoke-virtual {v1, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v8}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v8

    move-object/from16 v32, v2

    instance-of v2, v8, Landroid/view/View;

    if-eqz v2, :cond_2e

    check-cast v8, Landroid/view/View;

    move-object/from16 v2, v32

    goto :goto_1b

    :cond_2e
    move-object/from16 v2, v32

    const/4 v8, 0x0

    goto :goto_1b

    :cond_2f
    move-object/from16 v32, v2

    invoke-virtual {v13, v1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    const/4 v1, 0x0

    :goto_1c
    if-nez v1, :cond_32

    invoke-virtual {v4, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v12, v15, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LWw2;->c:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_31

    :cond_30
    :goto_1d
    move-object/from16 v15, v18

    move-object/from16 v0, v19

    move-object/from16 v3, v20

    move-object/from16 v1, v21

    move-object/from16 v8, v22

    move-object/from16 v2, v32

    goto/16 :goto_18

    :cond_31
    invoke-static {v0}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object v0

    throw v0

    :cond_32
    if-eq v1, v9, :cond_30

    invoke-virtual {v6, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v14, v3, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v11, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1d

    :cond_33
    move-object/from16 v21, v1

    move-object/from16 v32, v2

    move-object/from16 v22, v8

    invoke-virtual {v6, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v11, v3, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v15, v18

    move-object/from16 v0, v19

    move-object/from16 v3, v20

    goto/16 :goto_18

    :cond_34
    move-object/from16 v21, v1

    move-object/from16 v32, v2

    move-object/from16 v22, v8

    goto :goto_1d

    :cond_35
    move-object/from16 v21, v1

    move-object/from16 v32, v2

    move-object/from16 v20, v3

    move-object/from16 v22, v8

    move-object/from16 v18, v15

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v29

    iget-object v0, v5, LPH1;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LzX1;

    invoke-virtual {v6}, Ljava/util/HashSet;->size()I

    move-result v0

    if-lez v0, :cond_38

    invoke-virtual {v6}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_38

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    const/4 v7, 0x0

    invoke-virtual {v1, v7}, LzX1;->a(Landroid/view/View;)Lorg/json/JSONObject;

    move-result-object v8

    invoke-virtual {v14, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    iget-object v7, v5, LPH1;->a:Ljava/lang/Object;

    check-cast v7, LQU1;

    invoke-virtual {v11, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_36

    invoke-virtual {v7, v0}, LQU1;->c(Landroid/view/View;)Lorg/json/JSONObject;

    move-result-object v7

    :try_start_3
    invoke-virtual {v7, v10, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_3

    move-object/from16 v16, v2

    move-object/from16 v15, v21

    move-object/from16 v2, v32

    :goto_1f
    move-object/from16 v19, v4

    move-object/from16 v4, v20

    goto :goto_20

    :catch_3
    move-exception v0

    move-object/from16 v16, v2

    move-object/from16 v15, v21

    move-object/from16 v2, v32

    invoke-static {v2, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_1f

    :goto_20
    :try_start_4
    invoke-virtual {v7, v4, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_4

    move-object/from16 v9, v18

    goto :goto_21

    :catch_4
    move-exception v0

    move-object/from16 v9, v18

    invoke-static {v2, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_21
    invoke-static {v8, v7}, LWx2;->c(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    goto :goto_22

    :cond_36
    move-object/from16 v16, v2

    move-object/from16 v19, v4

    move-object/from16 v9, v18

    move-object/from16 v4, v20

    move-object/from16 v15, v21

    move-object/from16 v2, v32

    :goto_22
    invoke-static {v8}, LWx2;->d(Lorg/json/JSONObject;)V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-object/from16 v3, v26

    iget-object v7, v3, LhJ1;->b:Ljava/lang/Object;

    check-cast v7, LpI1;

    new-instance v25, LPy2;

    const/16 v31, 0x0

    move-object/from16 v27, v0

    move-object/from16 v28, v8

    invoke-direct/range {v25 .. v31}, LPy2;-><init>(LhJ1;Ljava/util/HashSet;Lorg/json/JSONObject;JI)V

    move-object/from16 v0, v25

    iput-object v7, v0, Llx2;->a:LpI1;

    iget-object v8, v7, LpI1;->c:Ljava/lang/Object;

    check-cast v8, Ljava/util/ArrayDeque;

    invoke-virtual {v8, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object v0, v7, LpI1;->d:Ljava/lang/Object;

    check-cast v0, Llx2;

    if-nez v0, :cond_37

    invoke-virtual {v7}, LpI1;->d()V

    :cond_37
    move-object/from16 v32, v2

    move-object/from16 v26, v3

    move-object/from16 v20, v4

    move-object/from16 v18, v9

    move-object/from16 v21, v15

    move-object/from16 v2, v16

    move-object/from16 v4, v19

    goto/16 :goto_1e

    :cond_38
    move-object/from16 v19, v4

    move-object/from16 v3, v26

    invoke-virtual/range {v19 .. v19}, Ljava/util/HashSet;->size()I

    move-result v0

    if-lez v0, :cond_42

    const/4 v7, 0x0

    invoke-virtual {v1, v7}, LzX1;->a(Landroid/view/View;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    sget-object v4, LVx2;->c:LVx2;

    if-eqz v4, :cond_40

    iget-object v4, v4, LVx2;->b:Ljava/util/ArrayList;

    invoke-static {v4}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x2

    add-int/lit8 v5, v5, 0x3

    new-instance v7, Ljava/util/IdentityHashMap;

    invoke-direct {v7, v5}, Ljava/util/IdentityHashMap;-><init>(I)V

    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_39
    :goto_23
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_40

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LWw2;

    iget-object v5, v5, LWw2;->d:Lkr2;

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/View;

    if-eqz v5, :cond_39

    invoke-virtual {v5}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v8

    if-nez v8, :cond_3a

    goto :goto_23

    :cond_3a
    invoke-virtual {v5}, Landroid/view/View;->isShown()Z

    move-result v8

    if-nez v8, :cond_3b

    goto :goto_23

    :cond_3b
    move-object v8, v5

    :goto_24
    if-eqz v8, :cond_3e

    invoke-virtual {v8}, Landroid/view/View;->getAlpha()F

    move-result v9

    cmpl-float v9, v9, v23

    if-nez v9, :cond_3c

    goto :goto_23

    :cond_3c
    invoke-virtual {v8}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v8

    instance-of v9, v8, Landroid/view/View;

    if-eqz v9, :cond_3d

    check-cast v8, Landroid/view/View;

    goto :goto_24

    :cond_3d
    const/4 v8, 0x0

    goto :goto_24

    :cond_3e
    invoke-virtual {v5}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v5

    if-eqz v5, :cond_39

    invoke-virtual {v7, v5}, Ljava/util/IdentityHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_39

    invoke-virtual {v7, v5, v5}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v5}, Landroid/view/View;->getZ()F

    move-result v8

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v9

    :goto_25
    if-lez v9, :cond_3f

    add-int/lit8 v10, v9, -0x1

    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/view/View;

    invoke-virtual {v10}, Landroid/view/View;->getZ()F

    move-result v10

    cmpl-float v10, v10, v8

    if-lez v10, :cond_3f

    add-int/lit8 v9, v9, -0x1

    goto :goto_25

    :cond_3f
    invoke-virtual {v2, v9, v5}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    goto :goto_23

    :cond_40
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_26
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_41

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    iget-object v5, v1, LzX1;->a:Ljava/lang/Object;

    check-cast v5, LQU1;

    move-object/from16 v7, v17

    const/4 v8, 0x0

    invoke-virtual {v7, v4, v5, v0, v8}, LEe2;->a(Landroid/view/View;LQU1;Lorg/json/JSONObject;Z)V

    goto :goto_26

    :cond_41
    move-object/from16 v7, v17

    invoke-static {v0}, LWx2;->d(Lorg/json/JSONObject;)V

    iget-object v1, v3, LhJ1;->b:Ljava/lang/Object;

    check-cast v1, LpI1;

    new-instance v25, LPy2;

    const/16 v31, 0x1

    move-object/from16 v28, v0

    move-object/from16 v26, v3

    move-object/from16 v27, v19

    invoke-direct/range {v25 .. v31}, LPy2;-><init>(LhJ1;Ljava/util/HashSet;Lorg/json/JSONObject;JI)V

    move-object/from16 v0, v25

    iput-object v1, v0, Llx2;->a:LpI1;

    iget-object v2, v1, LpI1;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayDeque;

    invoke-virtual {v2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object v0, v1, LpI1;->d:Ljava/lang/Object;

    check-cast v0, Llx2;

    if-nez v0, :cond_43

    invoke-virtual {v1}, LpI1;->d()V

    goto :goto_27

    :cond_42
    move-object/from16 v7, v17

    iget-object v0, v3, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, LpI1;

    new-instance v1, LCy2;

    invoke-direct {v1, v3}, Llx2;-><init>(LhJ1;)V

    iput-object v0, v1, Llx2;->a:LpI1;

    iget-object v2, v0, LpI1;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayDeque;

    invoke-virtual {v2, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object v1, v0, LpI1;->d:Ljava/lang/Object;

    check-cast v1, Llx2;

    if-nez v1, :cond_43

    invoke-virtual {v0}, LpI1;->d()V

    :cond_43
    :goto_27
    invoke-virtual {v12}, Ljava/util/HashMap;->clear()V

    move-object/from16 v1, v22

    iget-object v0, v1, LEw2;->b:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    invoke-virtual {v14}, Ljava/util/HashMap;->clear()V

    invoke-virtual {v13}, Ljava/util/HashSet;->clear()V

    invoke-virtual/range {v19 .. v19}, Ljava/util/HashSet;->clear()V

    invoke-virtual {v6}, Ljava/util/HashSet;->clear()V

    invoke-virtual {v11}, Ljava/util/HashMap;->clear()V

    const/4 v8, 0x0

    iput-boolean v8, v1, LEw2;->i:Z

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iget-wide v2, v7, LEe2;->f:J

    sub-long/2addr v0, v2

    iget-object v2, v7, LEe2;->a:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-lez v3, :cond_46

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_44

    goto :goto_28

    :cond_44
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_45

    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    const/16 v24, 0x0

    throw v24

    :cond_45
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_46
    :goto_28
    :pswitch_4
    return-void

    :pswitch_5
    :try_start_5
    const-string v0, "EmojiCompat.EmojiCompatInitializer.run"

    sget v1, LLc2;->a:I

    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    invoke-static {}, LOZ;->d()Z

    move-result v0

    if-eqz v0, :cond_47

    invoke-static {}, LOZ;->a()LOZ;

    move-result-object v0

    invoke-virtual {v0}, LOZ;->e()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_29

    :catchall_0
    move-exception v0

    goto :goto_2a

    :cond_47
    :goto_29
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_2a
    sget v1, LLc2;->a:I

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
