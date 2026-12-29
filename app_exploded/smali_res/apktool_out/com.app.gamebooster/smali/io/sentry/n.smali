.class public final Lio/sentry/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/f0;


# instance fields
.field public final a:Lio/sentry/f0;

.field public final b:Lio/sentry/f0;

.field public final c:Lio/sentry/f0;


# direct methods
.method public constructor <init>(Lio/sentry/f0;Lio/sentry/f0;Lio/sentry/f0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    iput-object p2, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    iput-object p3, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    return-void
.end method


# virtual methods
.method public final A(Lio/sentry/r0;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->A(Lio/sentry/r0;)V

    return-void
.end method

.method public final B()Ljava/util/List;
    .locals 2

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->B()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->B()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->B()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final C()Lio/sentry/protocol/I;
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->C()Lio/sentry/protocol/I;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->C()Lio/sentry/protocol/I;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->C()Lio/sentry/protocol/I;

    move-result-object v0

    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->D()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->D()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->D()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final E()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/f0;->E()V

    return-void
.end method

.method public final F(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->F(Ljava/lang/String;)V

    return-void
.end method

.method public final G()Lio/sentry/featureflags/c;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->j()Lio/sentry/U2;

    move-result-object v1

    iget-object v2, v0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v2}, Lio/sentry/f0;->G()Lio/sentry/featureflags/c;

    move-result-object v2

    iget-object v3, v0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v3}, Lio/sentry/f0;->G()Lio/sentry/featureflags/c;

    move-result-object v3

    iget-object v4, v0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v4}, Lio/sentry/f0;->G()Lio/sentry/featureflags/c;

    move-result-object v4

    sget-object v5, Lio/sentry/featureflags/d;->a:Lio/sentry/featureflags/d;

    invoke-virtual {v1}, Lio/sentry/U2;->getMaxFeatureFlags()I

    move-result v1

    if-gtz v1, :cond_0

    goto :goto_9

    :cond_0
    instance-of v6, v2, Lio/sentry/featureflags/b;

    if-eqz v6, :cond_1

    check-cast v2, Lio/sentry/featureflags/b;

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    instance-of v6, v3, Lio/sentry/featureflags/b;

    if-eqz v6, :cond_2

    check-cast v3, Lio/sentry/featureflags/b;

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    instance-of v6, v4, Lio/sentry/featureflags/b;

    if-eqz v6, :cond_3

    check-cast v4, Lio/sentry/featureflags/b;

    goto :goto_2

    :cond_3
    const/4 v4, 0x0

    :goto_2
    if-nez v2, :cond_4

    const/4 v2, 0x0

    goto :goto_3

    :cond_4
    iget-object v2, v2, Lio/sentry/featureflags/b;->a:Ljava/util/List;

    :goto_3
    if-nez v3, :cond_5

    const/4 v3, 0x0

    goto :goto_4

    :cond_5
    iget-object v3, v3, Lio/sentry/featureflags/b;->a:Ljava/util/List;

    :goto_4
    if-nez v4, :cond_6

    const/4 v4, 0x0

    goto :goto_5

    :cond_6
    iget-object v4, v4, Lio/sentry/featureflags/b;->a:Ljava/util/List;

    :goto_5
    const/4 v6, 0x0

    if-nez v2, :cond_7

    move v8, v6

    goto :goto_6

    :cond_7
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    :goto_6
    if-nez v3, :cond_8

    move v9, v6

    goto :goto_7

    :cond_8
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v9

    :goto_7
    if-nez v4, :cond_9

    goto :goto_8

    :cond_9
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    :goto_8
    if-nez v8, :cond_a

    if-nez v9, :cond_a

    if-nez v6, :cond_a

    :goto_9
    return-object v5

    :cond_a
    add-int/lit8 v8, v8, -0x1

    add-int/lit8 v9, v9, -0x1

    add-int/lit8 v6, v6, -0x1

    if-eqz v2, :cond_c

    if-gez v8, :cond_b

    goto :goto_a

    :cond_b
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/featureflags/a;

    goto :goto_b

    :cond_c
    :goto_a
    const/4 v5, 0x0

    :goto_b
    if-eqz v3, :cond_e

    if-gez v9, :cond_d

    goto :goto_c

    :cond_d
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lio/sentry/featureflags/a;

    goto :goto_d

    :cond_e
    :goto_c
    const/4 v10, 0x0

    :goto_d
    if-eqz v4, :cond_10

    if-gez v6, :cond_f

    goto :goto_e

    :cond_f
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lio/sentry/featureflags/a;

    goto :goto_f

    :cond_10
    :goto_e
    const/4 v11, 0x0

    :goto_f
    new-instance v12, Ljava/util/LinkedHashMap;

    invoke-direct {v12, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    :goto_10
    invoke-interface {v12}, Ljava/util/Map;->size()I

    move-result v13

    if-ge v13, v1, :cond_20

    if-nez v5, :cond_11

    if-nez v10, :cond_11

    if-eqz v11, :cond_20

    :cond_11
    if-eqz v5, :cond_12

    sget-object v13, Lio/sentry/K1;->GLOBAL:Lio/sentry/K1;

    move-object v14, v5

    goto :goto_11

    :cond_12
    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_11
    if-eqz v10, :cond_14

    if-eqz v14, :cond_13

    move v15, v8

    iget-wide v7, v10, Lio/sentry/featureflags/a;->c:J

    move-object/from16 v16, v5

    move/from16 v17, v6

    iget-wide v5, v14, Lio/sentry/featureflags/a;->c:J

    cmp-long v5, v7, v5

    if-ltz v5, :cond_15

    goto :goto_12

    :cond_13
    move-object/from16 v16, v5

    move/from16 v17, v6

    move v15, v8

    :goto_12
    sget-object v13, Lio/sentry/K1;->ISOLATION:Lio/sentry/K1;

    move-object v14, v10

    goto :goto_13

    :cond_14
    move-object/from16 v16, v5

    move/from16 v17, v6

    move v15, v8

    :cond_15
    :goto_13
    if-eqz v11, :cond_17

    if-eqz v14, :cond_16

    iget-wide v5, v11, Lio/sentry/featureflags/a;->c:J

    iget-wide v7, v14, Lio/sentry/featureflags/a;->c:J

    cmp-long v5, v5, v7

    if-ltz v5, :cond_17

    :cond_16
    sget-object v13, Lio/sentry/K1;->CURRENT:Lio/sentry/K1;

    move-object v14, v11

    :cond_17
    if-nez v14, :cond_18

    goto :goto_17

    :cond_18
    iget-object v5, v14, Lio/sentry/featureflags/a;->a:Ljava/lang/String;

    invoke-interface {v12, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_19

    iget-object v5, v14, Lio/sentry/featureflags/a;->a:Ljava/lang/String;

    invoke-interface {v12, v5, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_19
    sget-object v5, Lio/sentry/K1;->CURRENT:Lio/sentry/K1;

    if-ne v13, v5, :cond_1b

    add-int/lit8 v6, v17, -0x1

    if-eqz v4, :cond_1a

    if-ltz v6, :cond_1a

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/featureflags/a;

    goto :goto_14

    :cond_1a
    const/4 v5, 0x0

    :goto_14
    move-object v11, v5

    move v8, v15

    move-object/from16 v5, v16

    goto :goto_10

    :cond_1b
    sget-object v5, Lio/sentry/K1;->ISOLATION:Lio/sentry/K1;

    if-ne v13, v5, :cond_1e

    add-int/lit8 v9, v9, -0x1

    if-eqz v3, :cond_1c

    if-ltz v9, :cond_1c

    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/featureflags/a;

    goto :goto_15

    :cond_1c
    const/4 v5, 0x0

    :goto_15
    move-object v10, v5

    :cond_1d
    move v8, v15

    move-object/from16 v5, v16

    :goto_16
    move/from16 v6, v17

    goto/16 :goto_10

    :cond_1e
    sget-object v5, Lio/sentry/K1;->GLOBAL:Lio/sentry/K1;

    if-ne v13, v5, :cond_1d

    add-int/lit8 v8, v15, -0x1

    if-eqz v2, :cond_1f

    if-ltz v8, :cond_1f

    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/featureflags/a;

    goto :goto_16

    :cond_1f
    const/4 v5, 0x0

    goto :goto_16

    :cond_20
    :goto_17
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v12}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v2}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    new-instance v3, Lio/sentry/featureflags/b;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    invoke-direct {v3, v1, v2}, Lio/sentry/featureflags/b;-><init>(ILjava/util/List;)V

    return-object v3
.end method

.method public final H(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->H(Ljava/lang/String;)V

    return-void
.end method

.method public final I()Lio/sentry/f3;
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->I()Lio/sentry/f3;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->I()Lio/sentry/f3;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->I()Lio/sentry/f3;

    move-result-object v0

    return-object v0
.end method

.method public final J()Lio/sentry/t2;
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->J()Lio/sentry/t2;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->J()Lio/sentry/t2;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->J()Lio/sentry/t2;

    move-result-object v0

    return-object v0
.end method

.method public final K(LyQ;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->K(LyQ;)V

    return-void
.end method

.method public final L()LyQ;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/f0;->L()LyQ;

    move-result-object v0

    return-object v0
.end method

.method public final M(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->M(Ljava/lang/String;)V

    return-void
.end method

.method public final N()Lio/sentry/k0;
    .locals 2

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->N()Lio/sentry/k0;

    move-result-object v0

    instance-of v1, v0, Lio/sentry/f1;

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->N()Lio/sentry/k0;

    move-result-object v0

    instance-of v1, v0, Lio/sentry/f1;

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->N()Lio/sentry/k0;

    move-result-object v0

    return-object v0
.end method

.method public final O(Lio/sentry/W1;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->O(Lio/sentry/W1;)V

    return-void
.end method

.method public final P(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/f0;->P(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final Q()Ljava/util/List;
    .locals 6

    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->Q()Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->Q()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v2}, Lio/sentry/f0;->Q()Ljava/util/List;

    move-result-object v2

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v3

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v4

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v3, :cond_0

    if-eqz v4, :cond_0

    if-eqz v5, :cond_0

    invoke-virtual {p0, v0, v1, v2}, Lio/sentry/n;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0

    :cond_0
    if-eqz v4, :cond_1

    if-eqz v5, :cond_1

    return-object v0

    :cond_1
    if-eqz v3, :cond_2

    if-eqz v5, :cond_2

    return-object v1

    :cond_2
    if-eqz v3, :cond_3

    if-eqz v4, :cond_3

    return-object v2

    :cond_3
    new-instance v3, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    invoke-virtual {v3, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v3, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v3, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->addAll(Ljava/util/Collection;)Z

    return-object v3
.end method

.method public final R(Lio/sentry/k2;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0, p1}, Lio/sentry/f0;->R(Lio/sentry/k2;)V

    return-void
.end method

.method public final S()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/f0;->S()V

    return-void
.end method

.method public final T(Lio/sentry/D1;)LyQ;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->T(Lio/sentry/D1;)LyQ;

    move-result-object p1

    return-object p1
.end method

.method public final U(Lio/sentry/F1;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->U(Lio/sentry/F1;)V

    return-void
.end method

.method public final V(Lio/sentry/protocol/w;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0, p1}, Lio/sentry/f0;->V(Lio/sentry/protocol/w;)V

    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0, p1}, Lio/sentry/f0;->V(Lio/sentry/protocol/w;)V

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0, p1}, Lio/sentry/f0;->V(Lio/sentry/protocol/w;)V

    return-void
.end method

.method public final W()Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, Lio/sentry/n;->y()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-static {v0}, Lio/sentry/util/b;->z(Ljava/util/concurrent/CopyOnWriteArrayList;)Ljava/util/concurrent/CopyOnWriteArrayList;

    move-result-object v0

    return-object v0
.end method

.method public final a()Lio/sentry/protocol/r;
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->a()Lio/sentry/protocol/r;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->a()Lio/sentry/protocol/r;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->a()Lio/sentry/protocol/r;

    move-result-object v0

    return-object v0
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Lio/sentry/m;->a:[I

    iget-object v1, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getDefaultScopeType()Lio/sentry/K1;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 p2, 0x3

    if-eq v0, p2, :cond_0

    return-object p3

    :cond_0
    return-object p1

    :cond_1
    return-object p2
.end method

.method public final c()Lio/sentry/p0;
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->c()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->c()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->c()Lio/sentry/p0;

    move-result-object v0

    return-object v0
.end method

.method public final clear()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/f0;->clear()V

    return-void
.end method

.method public final clone()Lio/sentry/f0;
    .locals 4

    .line 2
    new-instance v0, Lio/sentry/n;

    iget-object v1, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->clone()Lio/sentry/f0;

    move-result-object v1

    iget-object v2, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v2}, Lio/sentry/f0;->clone()Lio/sentry/f0;

    move-result-object v2

    iget-object v3, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-direct {v0, v3, v1, v2}, Lio/sentry/n;-><init>(Lio/sentry/f0;Lio/sentry/f0;Lio/sentry/f0;)V

    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/n;->clone()Lio/sentry/f0;

    move-result-object v0

    return-object v0
.end method

.method public final d(Lio/sentry/K1;)Lio/sentry/f0;
    .locals 7

    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    const/4 v1, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x1

    iget-object v4, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    iget-object v5, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    if-eqz p1, :cond_4

    sget-object v6, Lio/sentry/m;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v6, p1

    if-eq p1, v3, :cond_3

    if-eq p1, v2, :cond_2

    if-eq p1, v1, :cond_1

    const/4 v6, 0x4

    if-eq p1, v6, :cond_0

    goto :goto_0

    :cond_0
    return-object p0

    :cond_1
    return-object v5

    :cond_2
    return-object v0

    :cond_3
    return-object v4

    :cond_4
    :goto_0
    sget-object p1, Lio/sentry/m;->a:[I

    invoke-interface {v5}, Lio/sentry/f0;->j()Lio/sentry/U2;

    move-result-object v6

    invoke-virtual {v6}, Lio/sentry/U2;->getDefaultScopeType()Lio/sentry/K1;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget p1, p1, v6

    if-eq p1, v3, :cond_7

    if-eq p1, v2, :cond_6

    if-eq p1, v1, :cond_5

    return-object v4

    :cond_5
    return-object v5

    :cond_6
    return-object v0

    :cond_7
    return-object v4
.end method

.method public final e(Lio/sentry/g;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->e(Lio/sentry/g;)V

    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/f0;->g(Ljava/lang/String;Ljava/lang/Boolean;)V

    invoke-virtual {p0}, Lio/sentry/n;->c()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lio/sentry/p0;->g(Ljava/lang/String;Ljava/lang/Boolean;)V

    :cond_0
    return-void
.end method

.method public final getAttributes()Ljava/util/Map;
    .locals 6

    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->getAttributes()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->getAttributes()Ljava/util/Map;

    move-result-object v1

    iget-object v2, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v2}, Lio/sentry/f0;->getAttributes()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v4

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-eqz v3, :cond_0

    if-eqz v4, :cond_0

    if-eqz v5, :cond_0

    invoke-virtual {p0, v0, v1, v2}, Lio/sentry/n;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0

    :cond_0
    if-eqz v4, :cond_1

    if-eqz v5, :cond_1

    return-object v0

    :cond_1
    if-eqz v3, :cond_2

    if-eqz v5, :cond_2

    return-object v1

    :cond_2
    if-eqz v3, :cond_3

    if-eqz v4, :cond_3

    return-object v2

    :cond_3
    new-instance v3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    invoke-virtual {v3, v0}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {v3, v1}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    return-object v3
.end method

.method public final getExtras()Ljava/util/Map;
    .locals 6

    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->getExtras()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->getExtras()Ljava/util/Map;

    move-result-object v1

    iget-object v2, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v2}, Lio/sentry/f0;->getExtras()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v4

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-eqz v3, :cond_0

    if-eqz v4, :cond_0

    if-eqz v5, :cond_0

    invoke-virtual {p0, v0, v1, v2}, Lio/sentry/n;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0

    :cond_0
    if-eqz v4, :cond_1

    if-eqz v5, :cond_1

    return-object v0

    :cond_1
    if-eqz v3, :cond_2

    if-eqz v5, :cond_2

    return-object v1

    :cond_2
    if-eqz v3, :cond_3

    if-eqz v4, :cond_3

    return-object v2

    :cond_3
    new-instance v3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    invoke-virtual {v3, v0}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {v3, v1}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    return-object v3
.end method

.method public final getFeatureFlags()Lio/sentry/protocol/j;
    .locals 1

    invoke-virtual {p0}, Lio/sentry/n;->G()Lio/sentry/featureflags/c;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/featureflags/c;->getFeatureFlags()Lio/sentry/protocol/j;

    move-result-object v0

    return-object v0
.end method

.method public final getScreen()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->getScreen()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->getScreen()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->getScreen()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final h(Lio/sentry/g;Lio/sentry/L;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/f0;->h(Lio/sentry/g;Lio/sentry/L;)V

    return-void
.end method

.method public final i(Ljava/util/List;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->i(Ljava/util/List;)V

    return-void
.end method

.method public final j()Lio/sentry/U2;
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->j()Lio/sentry/U2;

    move-result-object v0

    return-object v0
.end method

.method public final k(Lio/sentry/protocol/I;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->k(Lio/sentry/protocol/I;)V

    return-void
.end method

.method public final l()Lio/sentry/r0;
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->l()Lio/sentry/r0;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->l()Lio/sentry/r0;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->l()Lio/sentry/r0;

    move-result-object v0

    return-object v0
.end method

.method public final m(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/f0;->m(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final n()Lio/sentry/f3;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/f0;->n()Lio/sentry/f3;

    move-result-object v0

    return-object v0
.end method

.method public final o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0, p1, p2, p3}, Lio/sentry/f0;->o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V

    return-void
.end method

.method public final p()Lio/sentry/protocol/w;
    .locals 3

    iget-object v0, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object v0

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v1, v0}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object v0

    invoke-virtual {v1, v0}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object v0

    return-object v0
.end method

.method public final q(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/f0;->q(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final r(Lio/sentry/protocol/w;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->r(Lio/sentry/protocol/w;)V

    return-void
.end method

.method public final s()Lio/sentry/internal/debugmeta/c;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/f0;->s()Lio/sentry/internal/debugmeta/c;

    move-result-object v0

    return-object v0
.end method

.method public final t()Ljava/util/Queue;
    .locals 7

    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->t()Ljava/util/Queue;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->t()Ljava/util/Queue;

    move-result-object v1

    iget-object v2, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v2}, Lio/sentry/f0;->t()Ljava/util/Queue;

    move-result-object v3

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v4, :cond_0

    if-eqz v5, :cond_0

    if-eqz v6, :cond_0

    invoke-virtual {p0, v0, v1, v3}, Lio/sentry/n;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Queue;

    return-object v0

    :cond_0
    if-eqz v5, :cond_1

    if-eqz v6, :cond_1

    return-object v0

    :cond_1
    if-eqz v4, :cond_2

    if-eqz v6, :cond_2

    return-object v1

    :cond_2
    if-eqz v4, :cond_3

    if-eqz v5, :cond_3

    return-object v3

    :cond_3
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-static {v4}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    invoke-interface {v2}, Lio/sentry/f0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getMaxBreadcrumbs()I

    move-result v0

    invoke-static {v0}, Lio/sentry/G1;->b(I)Ljava/util/Queue;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    return-object v0
.end method

.method public final u(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/f0;->u(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final v(Lio/sentry/E1;)Lio/sentry/f3;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/f0;->v(Lio/sentry/E1;)Lio/sentry/f3;

    move-result-object p1

    return-object p1
.end method

.method public final w()Ljava/util/Map;
    .locals 6

    iget-object v0, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object v1

    iget-object v2, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v2}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v4

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-eqz v3, :cond_0

    if-eqz v4, :cond_0

    if-eqz v5, :cond_0

    invoke-virtual {p0, v0, v1, v2}, Lio/sentry/n;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0

    :cond_0
    if-eqz v4, :cond_1

    if-eqz v5, :cond_1

    return-object v0

    :cond_1
    if-eqz v3, :cond_2

    if-eqz v5, :cond_2

    return-object v1

    :cond_2
    if-eqz v3, :cond_3

    if-eqz v4, :cond_3

    return-object v2

    :cond_3
    new-instance v3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    invoke-virtual {v3, v0}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {v3, v1}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    return-object v3
.end method

.method public final x()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/f0;->x()V

    return-void
.end method

.method public final y()Ljava/util/List;
    .locals 2

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iget-object v1, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->y()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object v1, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->y()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object v1, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->y()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    return-object v0
.end method

.method public final z()Lio/sentry/protocol/e;
    .locals 5

    new-instance v0, Lio/sentry/l;

    iget-object v1, p0, Lio/sentry/n;->a:Lio/sentry/f0;

    invoke-interface {v1}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object v2

    iget-object v3, p0, Lio/sentry/n;->b:Lio/sentry/f0;

    invoke-interface {v3}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object v3

    iget-object v4, p0, Lio/sentry/n;->c:Lio/sentry/f0;

    invoke-interface {v4}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object v4

    invoke-interface {v1}, Lio/sentry/f0;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getDefaultScopeType()Lio/sentry/K1;

    move-result-object v1

    invoke-direct {v0, v2, v3, v4, v1}, Lio/sentry/l;-><init>(Lio/sentry/protocol/e;Lio/sentry/protocol/e;Lio/sentry/protocol/e;Lio/sentry/K1;)V

    return-object v0
.end method
