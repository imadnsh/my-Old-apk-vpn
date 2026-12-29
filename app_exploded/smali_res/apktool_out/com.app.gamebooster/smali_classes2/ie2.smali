.class public final Lie2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public a:Lce2;

.field public b:Landroid/view/ViewGroup;


# virtual methods
.method public final onPreDraw()Z
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lie2;->a:Lce2;

    iget-object v2, v0, Lie2;->b:Landroid/view/ViewGroup;

    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v3

    invoke-virtual {v3, v0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    invoke-virtual {v2, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    sget-object v2, Lje2;->c:Ljava/util/ArrayList;

    iget-object v3, v0, Lie2;->b:Landroid/view/ViewGroup;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result v2

    const/4 v7, 0x1

    if-nez v2, :cond_0

    move v10, v7

    goto/16 :goto_10

    :cond_0
    invoke-static {}, Lje2;->b()Lbi;

    move-result-object v2

    invoke-virtual {v2, v3}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/ArrayList;

    if-nez v4, :cond_2

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2, v3, v4}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    const/4 v6, 0x0

    goto :goto_0

    :cond_2
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-lez v6, :cond_1

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    :goto_0
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v4, Lhe2;

    invoke-direct {v4, v0, v2}, Lhe2;-><init>(Lie2;Lbi;)V

    invoke-virtual {v1, v4}, Lce2;->a(Lae2;)V

    const/4 v8, 0x0

    invoke-virtual {v1, v3, v8}, Lce2;->h(Landroid/view/ViewGroup;Z)V

    if-eqz v6, :cond_3

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lce2;

    invoke-virtual {v4, v3}, Lce2;->D(Landroid/view/View;)V

    goto :goto_1

    :cond_3
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v1, Lce2;->l:Ljava/util/ArrayList;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v1, Lce2;->m:Ljava/util/ArrayList;

    iget-object v2, v1, Lce2;->h:LRQ1;

    iget-object v4, v1, Lce2;->i:LRQ1;

    new-instance v6, Lbi;

    iget-object v9, v2, LRQ1;->a:Ljava/lang/Object;

    check-cast v9, Lbi;

    invoke-direct {v6, v9}, LcU1;-><init>(LcU1;)V

    new-instance v9, Lbi;

    iget-object v10, v4, LRQ1;->a:Ljava/lang/Object;

    check-cast v10, Lbi;

    invoke-direct {v9, v10}, LcU1;-><init>(LcU1;)V

    move v10, v8

    :goto_2
    iget-object v11, v1, Lce2;->k:[I

    array-length v12, v11

    const/4 v13, 0x2

    if-ge v10, v12, :cond_f

    aget v11, v11, v10

    if-eq v11, v7, :cond_c

    if-eq v11, v13, :cond_a

    const/4 v12, 0x3

    if-eq v11, v12, :cond_8

    const/4 v12, 0x4

    if-eq v11, v12, :cond_5

    :cond_4
    move/from16 v16, v7

    goto/16 :goto_8

    :cond_5
    iget-object v11, v2, LRQ1;->c:Ljava/lang/Object;

    check-cast v11, LST0;

    iget-object v12, v4, LRQ1;->c:Ljava/lang/Object;

    check-cast v12, LST0;

    invoke-virtual {v11}, LST0;->g()I

    move-result v13

    move v14, v8

    :goto_3
    if-ge v14, v13, :cond_4

    invoke-virtual {v11, v14}, LST0;->h(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Landroid/view/View;

    if-eqz v15, :cond_6

    invoke-virtual {v1, v15}, Lce2;->w(Landroid/view/View;)Z

    move-result v16

    if-eqz v16, :cond_6

    move/from16 v16, v7

    invoke-virtual {v11, v14}, LST0;->d(I)J

    move-result-wide v7

    invoke-virtual {v12, v7, v8}, LST0;->b(J)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/view/View;

    if-eqz v7, :cond_7

    invoke-virtual {v1, v7}, Lce2;->w(Landroid/view/View;)Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-virtual {v6, v15}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lne2;

    invoke-virtual {v9, v7}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v5, v17

    check-cast v5, Lne2;

    if-eqz v8, :cond_7

    if-eqz v5, :cond_7

    iget-object v0, v1, Lce2;->l:Ljava/util/ArrayList;

    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v1, Lce2;->m:Ljava/util/ArrayList;

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v6, v15}, LcU1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v9, v7}, LcU1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_6
    move/from16 v16, v7

    :cond_7
    :goto_4
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v0, p0

    move/from16 v7, v16

    const/4 v8, 0x0

    goto :goto_3

    :cond_8
    move/from16 v16, v7

    iget-object v0, v2, LRQ1;->b:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    iget-object v5, v4, LRQ1;->b:Ljava/lang/Object;

    check-cast v5, Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v7

    const/4 v8, 0x0

    :goto_5
    if-ge v8, v7, :cond_e

    invoke-virtual {v0, v8}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/view/View;

    if-eqz v11, :cond_9

    invoke-virtual {v1, v11}, Lce2;->w(Landroid/view/View;)Z

    move-result v12

    if-eqz v12, :cond_9

    invoke-virtual {v0, v8}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v12

    invoke-virtual {v5, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroid/view/View;

    if-eqz v12, :cond_9

    invoke-virtual {v1, v12}, Lce2;->w(Landroid/view/View;)Z

    move-result v13

    if-eqz v13, :cond_9

    invoke-virtual {v6, v11}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lne2;

    invoke-virtual {v9, v12}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lne2;

    if-eqz v13, :cond_9

    if-eqz v14, :cond_9

    iget-object v15, v1, Lce2;->l:Ljava/util/ArrayList;

    invoke-virtual {v15, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v13, v1, Lce2;->m:Ljava/util/ArrayList;

    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v6, v11}, LcU1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v9, v12}, LcU1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    :cond_a
    move/from16 v16, v7

    iget-object v0, v2, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, Lbi;

    iget-object v5, v4, LRQ1;->d:Ljava/lang/Object;

    check-cast v5, Lbi;

    iget v7, v0, LcU1;->c:I

    const/4 v8, 0x0

    :goto_6
    if-ge v8, v7, :cond_e

    invoke-virtual {v0, v8}, LcU1;->j(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/view/View;

    if-eqz v11, :cond_b

    invoke-virtual {v1, v11}, Lce2;->w(Landroid/view/View;)Z

    move-result v12

    if-eqz v12, :cond_b

    invoke-virtual {v0, v8}, LcU1;->f(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    invoke-virtual {v5, v12}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroid/view/View;

    if-eqz v12, :cond_b

    invoke-virtual {v1, v12}, Lce2;->w(Landroid/view/View;)Z

    move-result v13

    if-eqz v13, :cond_b

    invoke-virtual {v6, v11}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lne2;

    invoke-virtual {v9, v12}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lne2;

    if-eqz v13, :cond_b

    if-eqz v14, :cond_b

    iget-object v15, v1, Lce2;->l:Ljava/util/ArrayList;

    invoke-virtual {v15, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v13, v1, Lce2;->m:Ljava/util/ArrayList;

    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v6, v11}, LcU1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v9, v12}, LcU1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    add-int/lit8 v8, v8, 0x1

    goto :goto_6

    :cond_c
    move/from16 v16, v7

    iget v0, v6, LcU1;->c:I

    add-int/lit8 v0, v0, -0x1

    :goto_7
    if-ltz v0, :cond_e

    invoke-virtual {v6, v0}, LcU1;->f(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/View;

    if-eqz v5, :cond_d

    invoke-virtual {v1, v5}, Lce2;->w(Landroid/view/View;)Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-virtual {v9, v5}, LcU1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lne2;

    if-eqz v5, :cond_d

    iget-object v7, v5, Lne2;->b:Landroid/view/View;

    invoke-virtual {v1, v7}, Lce2;->w(Landroid/view/View;)Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-virtual {v6, v0}, LcU1;->h(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lne2;

    iget-object v8, v1, Lce2;->l:Ljava/util/ArrayList;

    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v7, v1, Lce2;->m:Ljava/util/ArrayList;

    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_d
    add-int/lit8 v0, v0, -0x1

    goto :goto_7

    :cond_e
    :goto_8
    add-int/lit8 v10, v10, 0x1

    move-object/from16 v0, p0

    move/from16 v7, v16

    const/4 v8, 0x0

    goto/16 :goto_2

    :cond_f
    move/from16 v16, v7

    const/4 v0, 0x0

    :goto_9
    iget v2, v6, LcU1;->c:I

    if-ge v0, v2, :cond_11

    invoke-virtual {v6, v0}, LcU1;->j(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lne2;

    iget-object v4, v2, Lne2;->b:Landroid/view/View;

    invoke-virtual {v1, v4}, Lce2;->w(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_10

    iget-object v4, v1, Lce2;->l:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v1, Lce2;->m:Ljava/util/ArrayList;

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_10
    add-int/lit8 v0, v0, 0x1

    goto :goto_9

    :cond_11
    const/4 v0, 0x0

    :goto_a
    iget v2, v9, LcU1;->c:I

    if-ge v0, v2, :cond_13

    invoke-virtual {v9, v0}, LcU1;->j(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lne2;

    iget-object v4, v2, Lne2;->b:Landroid/view/View;

    invoke-virtual {v1, v4}, Lce2;->w(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_12

    iget-object v4, v1, Lce2;->m:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v1, Lce2;->l:Ljava/util/ArrayList;

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_12
    const/4 v4, 0x0

    :goto_b
    add-int/lit8 v0, v0, 0x1

    goto :goto_a

    :cond_13
    invoke-static {}, Lce2;->q()Lbi;

    move-result-object v0

    iget v2, v0, LcU1;->c:I

    invoke-virtual {v3}, Landroid/view/View;->getWindowId()Landroid/view/WindowId;

    move-result-object v4

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    add-int/lit8 v2, v2, -0x1

    :goto_c
    if-ltz v2, :cond_1a

    invoke-virtual {v0, v2}, LcU1;->f(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/animation/Animator;

    if-eqz v6, :cond_19

    invoke-virtual {v0, v6}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LTd2;

    if-eqz v7, :cond_19

    iget-object v8, v7, LTd2;->e:Lce2;

    iget-object v9, v7, LTd2;->a:Landroid/view/View;

    if-eqz v9, :cond_19

    iget-object v10, v7, LTd2;->d:Landroid/view/WindowId;

    invoke-static {v4, v10}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_19

    iget-object v7, v7, LTd2;->c:Lne2;

    move/from16 v10, v16

    invoke-virtual {v1, v9, v10}, Lce2;->s(Landroid/view/View;Z)Lne2;

    move-result-object v11

    invoke-virtual {v1, v9, v10}, Lce2;->o(Landroid/view/View;Z)Lne2;

    move-result-object v12

    if-nez v11, :cond_14

    if-nez v12, :cond_14

    iget-object v10, v1, Lce2;->i:LRQ1;

    iget-object v10, v10, LRQ1;->a:Ljava/lang/Object;

    check-cast v10, Lbi;

    invoke-virtual {v10, v9}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v12, v9

    check-cast v12, Lne2;

    :cond_14
    if-nez v11, :cond_15

    if-eqz v12, :cond_19

    :cond_15
    invoke-virtual {v8, v7, v12}, Lce2;->v(Lne2;Lne2;)Z

    move-result v7

    if-eqz v7, :cond_19

    invoke-virtual {v8}, Lce2;->p()Lce2;

    move-result-object v7

    iget-object v9, v8, Lce2;->o:Ljava/util/ArrayList;

    iget-object v7, v7, Lce2;->A:LWd2;

    if-eqz v7, :cond_16

    invoke-virtual {v6}, Landroid/animation/Animator;->cancel()V

    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0, v2}, LcU1;->h(I)Ljava/lang/Object;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-nez v6, :cond_19

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_16
    invoke-virtual {v6}, Landroid/animation/Animator;->isRunning()Z

    move-result v7

    if-nez v7, :cond_18

    invoke-virtual {v6}, Landroid/animation/Animator;->isStarted()Z

    move-result v7

    if-eqz v7, :cond_17

    goto :goto_d

    :cond_17
    invoke-virtual {v0, v2}, LcU1;->h(I)Ljava/lang/Object;

    goto :goto_e

    :cond_18
    :goto_d
    invoke-virtual {v6}, Landroid/animation/Animator;->cancel()V

    :cond_19
    :goto_e
    add-int/lit8 v2, v2, -0x1

    const/16 v16, 0x1

    goto :goto_c

    :cond_1a
    const/4 v0, 0x0

    :goto_f
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v0, v2, :cond_1c

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lce2;

    sget-object v4, LqP1;->d:LqP1;

    const/4 v6, 0x0

    invoke-virtual {v2, v2, v4, v6}, Lce2;->y(Lce2;LqP1;Z)V

    iget-boolean v4, v2, Lce2;->s:Z

    if-nez v4, :cond_1b

    const/4 v10, 0x1

    iput-boolean v10, v2, Lce2;->s:Z

    sget-object v4, LqP1;->c:LqP1;

    invoke-virtual {v2, v2, v4, v6}, Lce2;->y(Lce2;LqP1;Z)V

    :cond_1b
    add-int/lit8 v0, v0, 0x1

    goto :goto_f

    :cond_1c
    iget-object v0, v1, Lce2;->h:LRQ1;

    iget-object v4, v1, Lce2;->i:LRQ1;

    iget-object v5, v1, Lce2;->l:Ljava/util/ArrayList;

    iget-object v6, v1, Lce2;->m:Ljava/util/ArrayList;

    move-object v2, v3

    move-object v3, v0

    invoke-virtual/range {v1 .. v6}, Lce2;->l(Landroid/view/ViewGroup;LRQ1;LRQ1;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    iget-object v0, v1, Lce2;->A:LWd2;

    if-nez v0, :cond_1d

    invoke-virtual {v1}, Lce2;->E()V

    const/16 v16, 0x1

    return v16

    :cond_1d
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x22

    if-lt v0, v2, :cond_20

    invoke-virtual {v1}, Lce2;->A()V

    iget-object v0, v1, Lce2;->A:LWd2;

    iget-object v2, v0, LWd2;->h:Lle2;

    iget-wide v3, v2, Lce2;->z:J

    const-wide/16 v5, 0x0

    cmp-long v3, v3, v5

    if-nez v3, :cond_1e

    const-wide/16 v5, 0x1

    :cond_1e
    iget-wide v3, v0, LWd2;->a:J

    invoke-virtual {v2, v5, v6, v3, v4}, Lle2;->F(JJ)V

    iput-wide v5, v0, LWd2;->a:J

    iget-object v0, v1, Lce2;->A:LWd2;

    const/4 v10, 0x1

    iput-boolean v10, v0, LWd2;->b:Z

    iget v1, v0, LWd2;->d:I

    if-ne v1, v10, :cond_1f

    const/4 v6, 0x0

    iput v6, v0, LWd2;->d:I

    invoke-virtual {v0}, LWd2;->h()V

    return v10

    :cond_1f
    const/4 v6, 0x0

    if-ne v1, v13, :cond_21

    iput v6, v0, LWd2;->d:I

    iget-object v1, v0, LWd2;->g:Ljava/lang/Runnable;

    iput-object v1, v0, LWd2;->g:Ljava/lang/Runnable;

    invoke-virtual {v0}, LWd2;->i()V

    iget-object v0, v0, LWd2;->e:LJY1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJY1;->a(F)V

    return v10

    :cond_20
    const/4 v10, 0x1

    :cond_21
    :goto_10
    return v10
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lie2;->b:Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    sget-object p1, Lje2;->c:Ljava/util/ArrayList;

    iget-object v0, p0, Lie2;->b:Landroid/view/ViewGroup;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-static {}, Lje2;->b()Lbi;

    move-result-object p1

    invoke-virtual {p1, v0}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_0

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lce2;

    invoke-virtual {v1, v0}, Lce2;->D(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lie2;->a:Lce2;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lce2;->i(Z)V

    return-void
.end method
