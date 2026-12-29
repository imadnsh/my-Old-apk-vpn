.class public final LTD0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LWD0;


# direct methods
.method public synthetic constructor <init>(LWD0;I)V
    .locals 0

    iput p2, p0, LTD0;->a:I

    iput-object p1, p0, LTD0;->b:LWD0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    iget v0, p0, LTD0;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    iget-object v4, p0, LTD0;->b:LWD0;

    packed-switch v0, :pswitch_data_0

    invoke-interface {v4}, LSD0;->isSuspend()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v4}, LWD0;->m()LAt;

    move-result-object v0

    invoke-interface {v0}, LAt;->a()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/reflect/ParameterizedType;

    if-eqz v2, :cond_0

    check-cast v0, Ljava/lang/reflect/ParameterizedType;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    move-result-object v2

    goto :goto_1

    :cond_1
    move-object v2, v1

    :goto_1
    const-class v3, LyF;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v0

    const-string v2, "getActualTypeArguments(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lli;->J0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/reflect/WildcardType;

    if-eqz v2, :cond_2

    check-cast v0, Ljava/lang/reflect/WildcardType;

    goto :goto_2

    :cond_2
    move-object v0, v1

    :goto_2
    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/lang/reflect/WildcardType;->getLowerBounds()[Ljava/lang/reflect/Type;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0}, Lli;->v0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/reflect/Type;

    :cond_3
    if-nez v1, :cond_4

    invoke-virtual {v4}, LWD0;->m()LAt;

    move-result-object v0

    invoke-interface {v0}, LAt;->getReturnType()Ljava/lang/reflect/Type;

    move-result-object v1

    :cond_4
    return-object v1

    :pswitch_0
    invoke-virtual {v4}, LWD0;->getParameters()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    instance-of v1, v0, Ljava/util/Collection;

    if-eqz v1, :cond_5

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_3

    :cond_5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LVE0;

    check-cast v1, LYE0;

    invoke-virtual {v1}, LYE0;->k()LBF0;

    move-result-object v1

    invoke-static {v1}, Lil2;->h(LBF0;)Z

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_4

    :cond_7
    :goto_3
    move v2, v3

    :goto_4
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1
    invoke-virtual {v4}, LWD0;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    invoke-interface {v4}, LSD0;->isSuspend()Z

    move-result v6

    add-int/2addr v6, v5

    iget-object v5, v4, LWD0;->f:Ljava/lang/Object;

    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_9

    move-object v5, v0

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move v7, v3

    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_d

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LVE0;

    move-object v9, v8

    check-cast v9, LYE0;

    iget-object v9, v9, LYE0;->c:LUE0;

    sget-object v10, LUE0;->c:LUE0;

    if-ne v9, v10, :cond_8

    invoke-virtual {v4, v8}, LWD0;->q(LVE0;)I

    move-result v8

    goto :goto_6

    :cond_8
    move v8, v3

    :goto_6
    add-int/2addr v7, v8

    goto :goto_5

    :cond_9
    move-object v4, v0

    check-cast v4, Ljava/lang/Iterable;

    instance-of v5, v4, Ljava/util/Collection;

    if-eqz v5, :cond_a

    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_a

    move v7, v3

    goto :goto_8

    :cond_a
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move v7, v3

    :cond_b
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LVE0;

    check-cast v5, LYE0;

    iget-object v5, v5, LYE0;->c:LUE0;

    sget-object v8, LUE0;->c:LUE0;

    if-ne v5, v8, :cond_b

    add-int/lit8 v7, v7, 0x1

    if-ltz v7, :cond_c

    goto :goto_7

    :cond_c
    invoke-static {}, LUv2;->o0()V

    throw v1

    :cond_d
    :goto_8
    add-int/lit8 v7, v7, 0x1f

    div-int/lit8 v7, v7, 0x20

    add-int v4, v6, v7

    add-int/2addr v4, v2

    new-array v4, v4, [Ljava/lang/Object;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_e
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_15

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LVE0;

    check-cast v5, LYE0;

    invoke-virtual {v5}, LYE0;->m()Z

    move-result v8

    iget v9, v5, LYE0;->b:I

    if-eqz v8, :cond_14

    invoke-virtual {v5}, LYE0;->k()LBF0;

    move-result-object v8

    sget-object v10, Lil2;->a:LRc0;

    iget-object v8, v8, LBF0;->a:LtI0;

    if-eqz v8, :cond_f

    invoke-static {v8}, Lxw0;->c(LtI0;)Z

    move-result v8

    if-ne v8, v2, :cond_f

    goto :goto_d

    :cond_f
    invoke-virtual {v5}, LYE0;->k()LBF0;

    move-result-object v5

    iget-object v8, v5, LBF0;->b:LHF1;

    if-eqz v8, :cond_10

    invoke-virtual {v8}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/reflect/Type;

    goto :goto_a

    :cond_10
    move-object v10, v1

    :goto_a
    if-nez v10, :cond_13

    if-eqz v8, :cond_11

    invoke-virtual {v8}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/reflect/Type;

    move-object v10, v8

    goto :goto_b

    :cond_11
    move-object v10, v1

    :goto_b
    if-eqz v10, :cond_12

    goto :goto_c

    :cond_12
    invoke-static {v5, v3}, Lqh2;->t(LzF0;Z)Ljava/lang/reflect/Type;

    move-result-object v10

    :cond_13
    :goto_c
    invoke-static {v10}, Lil2;->e(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v5

    aput-object v5, v4, v9

    goto :goto_9

    :cond_14
    :goto_d
    invoke-virtual {v5}, LYE0;->n()Z

    move-result v8

    if-eqz v8, :cond_e

    invoke-virtual {v5}, LYE0;->k()LBF0;

    move-result-object v5

    invoke-static {v5}, LWD0;->a(LBF0;)Ljava/lang/Object;

    move-result-object v5

    aput-object v5, v4, v9

    goto :goto_9

    :cond_15
    move v0, v3

    :goto_e
    if-ge v0, v7, :cond_16

    add-int v1, v6, v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v4, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_e

    :cond_16
    return-object v4

    :pswitch_2
    invoke-virtual {v4}, LWD0;->p()Lmt;

    move-result-object v0

    invoke-interface {v0}, Lkt;->getTypeParameters()Ljava/util/List;

    move-result-object v0

    const-string v1, "getTypeParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LEg2;

    new-instance v3, LDF0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v3, v4, v2}, LDF0;-><init>(LEF0;LEg2;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_17
    return-object v1

    :pswitch_3
    new-instance v0, LBF0;

    invoke-virtual {v4}, LWD0;->p()Lmt;

    move-result-object v1

    invoke-interface {v1}, Lkt;->getReturnType()LtI0;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v2, LTD0;

    const/4 v3, 0x6

    invoke-direct {v2, v4, v3}, LTD0;-><init>(LWD0;I)V

    invoke-direct {v0, v1, v2}, LBF0;-><init>(LtI0;Lte0;)V

    return-object v0

    :pswitch_4
    invoke-virtual {v4}, LWD0;->p()Lmt;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, LWD0;->s()Z

    move-result v5

    if-nez v5, :cond_19

    invoke-static {v0}, Lil2;->g(Lkt;)LhK0;

    move-result-object v5

    if-eqz v5, :cond_18

    new-instance v6, LYE0;

    sget-object v7, LUE0;->a:LUE0;

    new-instance v8, LUD0;

    invoke-direct {v8, v5, v3}, LUD0;-><init>(LhK0;I)V

    invoke-direct {v6, v4, v3, v7, v8}, LYE0;-><init>(LWD0;ILUE0;Lte0;)V

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v5, v2

    goto :goto_10

    :cond_18
    move v5, v3

    :goto_10
    invoke-interface {v0}, Lkt;->I()LhK0;

    move-result-object v6

    if-eqz v6, :cond_1a

    new-instance v7, LYE0;

    add-int/lit8 v8, v5, 0x1

    sget-object v9, LUE0;->b:LUE0;

    new-instance v10, LUD0;

    invoke-direct {v10, v6, v2}, LUD0;-><init>(LhK0;I)V

    invoke-direct {v7, v4, v5, v9, v10}, LYE0;-><init>(LWD0;ILUE0;Lte0;)V

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v5, v8

    goto :goto_11

    :cond_19
    move v5, v3

    :cond_1a
    :goto_11
    invoke-interface {v0}, Lkt;->z()Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    :goto_12
    if-ge v3, v6, :cond_1b

    new-instance v7, LYE0;

    add-int/lit8 v8, v5, 0x1

    sget-object v9, LUE0;->c:LUE0;

    new-instance v10, LVD0;

    invoke-direct {v10, v0, v3}, LVD0;-><init>(Lmt;I)V

    invoke-direct {v7, v4, v5, v9, v10}, LYE0;-><init>(LWD0;ILUE0;Lte0;)V

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    move v5, v8

    goto :goto_12

    :cond_1b
    invoke-virtual {v4}, LWD0;->r()Z

    move-result v3

    if-eqz v3, :cond_1c

    instance-of v0, v0, LdA0;

    if-eqz v0, :cond_1c

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-le v0, v2, :cond_1c

    new-instance v0, Lmb0;

    const/16 v2, 0x11

    invoke-direct {v0, v2}, Lmb0;-><init>(I)V

    invoke-static {v1, v0}, Lxz;->w0(Ljava/util/List;Ljava/util/Comparator;)V

    :cond_1c
    invoke-virtual {v1}, Ljava/util/ArrayList;->trimToSize()V

    return-object v1

    :pswitch_5
    invoke-virtual {v4}, LWD0;->p()Lmt;

    move-result-object v0

    invoke-static {v0}, Lil2;->d(Lrd;)Ljava/util/List;

    move-result-object v0

    return-object v0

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
