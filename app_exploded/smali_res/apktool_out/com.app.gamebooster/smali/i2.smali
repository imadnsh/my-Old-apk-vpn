.class public final Li2;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Li2;->a:I

    iput-object p1, p0, Li2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 25

    move-object/from16 v1, p0

    iget v0, v1, Li2;->a:I

    sget-object v2, Ls00;->a:Ls00;

    const/4 v3, 0x3

    const/16 v4, 0xa

    const/4 v5, 0x1

    sget-object v6, Lt00;->a:Lt00;

    const/4 v7, 0x0

    const/4 v8, 0x0

    iget-object v9, v1, Li2;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v9, LUm1;

    iget-object v0, v9, LUm1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    new-instance v3, LO31;

    invoke-direct {v3, v2}, LO31;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    move v4, v7

    :goto_0
    if-ge v4, v2, :cond_6

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRF0;

    iget-object v9, v6, LRF0;->b:Ljava/lang/Object;

    iget v10, v6, LRF0;->a:I

    if-eqz v9, :cond_0

    new-instance v9, LoB0;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    iget-object v11, v6, LRF0;->b:Ljava/lang/Object;

    invoke-direct {v9, v10, v11}, LoB0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    :goto_1
    invoke-virtual {v3, v9}, LO31;->f(Ljava/lang/Object;)I

    move-result v10

    if-gez v10, :cond_1

    move v11, v5

    goto :goto_2

    :cond_1
    move v11, v7

    :goto_2
    if-eqz v11, :cond_2

    move-object v12, v8

    goto :goto_3

    :cond_2
    iget-object v12, v3, LO31;->c:[Ljava/lang/Object;

    aget-object v12, v12, v10

    :goto_3
    if-nez v12, :cond_3

    goto :goto_4

    :cond_3
    instance-of v13, v12, LE31;

    if-eqz v13, :cond_4

    check-cast v12, LE31;

    invoke-virtual {v12, v6}, LE31;->a(Ljava/lang/Object;)V

    move-object v6, v12

    goto :goto_4

    :cond_4
    sget-object v13, LVc1;->a:[Ljava/lang/Object;

    new-instance v13, LE31;

    const/4 v14, 0x2

    invoke-direct {v13, v14}, LE31;-><init>(I)V

    invoke-virtual {v13, v12}, LE31;->a(Ljava/lang/Object;)V

    invoke-virtual {v13, v6}, LE31;->a(Ljava/lang/Object;)V

    move-object v6, v13

    :goto_4
    if-eqz v11, :cond_5

    not-int v10, v10

    iget-object v11, v3, LO31;->b:[Ljava/lang/Object;

    aput-object v9, v11, v10

    iget-object v9, v3, LO31;->c:[Ljava/lang/Object;

    aput-object v6, v9, v10

    goto :goto_5

    :cond_5
    iget-object v9, v3, LO31;->c:[Ljava/lang/Object;

    aput-object v6, v9, v10

    :goto_5
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_6
    new-instance v0, LY21;

    invoke-direct {v0, v3}, LY21;-><init>(LO31;)V

    return-object v0

    :pswitch_0
    check-cast v9, LC81;

    iget-object v0, v9, LC81;->b:Lte0;

    if-eqz v0, :cond_7

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Ljava/util/List;

    :cond_7
    return-object v8

    :pswitch_1
    check-cast v9, Li61;

    invoke-virtual {v9}, Ln11;->b()Lhg;

    move-result-object v0

    iget-object v0, v0, Lhg;->h:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lexpo/modules/adapters/react/NativeModulesProxy;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lexpo/modules/adapters/react/NativeModulesProxy;->getConstants()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_8

    goto :goto_6

    :cond_8
    move-object v6, v0

    :cond_9
    :goto_6
    return-object v6

    :pswitch_2
    sget-object v0, LJU;->a:LAP;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v2

    invoke-virtual {v0, v2}, Lr0;->plus(LHG;)LHG;

    move-result-object v0

    new-instance v2, LOG;

    check-cast v9, Lw11;

    iget-object v3, v9, Lw11;->b:Lq11;

    iget-object v3, v3, Lq11;->a:Ljava/lang/String;

    invoke-direct {v2, v3}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, LHG;->plus(LHG;)LHG;

    move-result-object v0

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    return-object v0

    :pswitch_3
    check-cast v9, LDF0;

    iget-object v0, v9, LDF0;->a:LEg2;

    invoke-interface {v0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v0

    const-string v2, "getUpperBounds(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v0, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LtI0;

    new-instance v4, LBF0;

    invoke-direct {v4, v3, v8}, LBF0;-><init>(LtI0;Lte0;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_a
    return-object v2

    :pswitch_4
    check-cast v9, LME0;

    new-instance v0, LLE0;

    invoke-direct {v0, v9}, LLE0;-><init>(LME0;)V

    return-object v0

    :pswitch_5
    check-cast v9, LKE0;

    new-instance v0, LJE0;

    invoke-direct {v0, v9}, LJE0;-><init>(LKE0;)V

    return-object v0

    :pswitch_6
    check-cast v9, LGE0;

    new-instance v0, LFE0;

    invoke-direct {v0, v9}, LFE0;-><init>(LGE0;)V

    return-object v0

    :pswitch_7
    check-cast v9, LrE0;

    invoke-interface {v9}, LUw;->a()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, Lp11;->a(Ljava/lang/Class;)LrK1;

    move-result-object v0

    return-object v0

    :pswitch_8
    check-cast v9, LmD0;

    iget-object v0, v9, LmD0;->c:LaL0;

    iget-object v2, v0, LaL0;->j:LvR0;

    sget-object v3, LaL0;->n:[LqF0;

    aget-object v3, v3, v7

    invoke-static {v2, v3}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_b
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LEF1;

    iget-object v5, v9, LmD0;->b:LTs;

    iget-object v5, v5, LTs;->b:Ljava/lang/Object;

    check-cast v5, LsA0;

    iget-object v5, v5, LsA0;->d:LbS;

    invoke-virtual {v5, v0, v4}, LbS;->a(LUj1;LEF1;)LiS;

    move-result-object v4

    if-eqz v4, :cond_b

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_c
    invoke-static {v3}, LyB2;->M(Ljava/util/ArrayList;)LxW1;

    move-result-object v0

    new-array v2, v7, [LaZ0;

    invoke-virtual {v0, v2}, LxW1;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LaZ0;

    return-object v0

    :pswitch_9
    check-cast v9, LQC0;

    iget-object v0, v9, LQC0;->f:LNC0;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, LNC0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LPC0;

    iput-object v8, v9, LQC0;->f:LNC0;

    return-object v0

    :cond_d
    new-instance v0, Ljava/lang/AssertionError;

    const-string v2, "JvmBuiltins instance has not been initialized properly"

    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :pswitch_a
    check-cast v9, LIC0;

    invoke-static {}, LUv2;->x()LXO0;

    move-result-object v0

    iget-object v2, v9, LIC0;->a:LiH1;

    iget-object v2, v2, LiH1;->a:Ljava/lang/String;

    invoke-virtual {v0, v2}, LXO0;->add(Ljava/lang/Object;)Z

    iget-object v2, v9, LIC0;->b:LiH1;

    if-eqz v2, :cond_e

    iget-object v2, v2, LiH1;->a:Ljava/lang/String;

    const-string v3, "under-migration:"

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, LXO0;->add(Ljava/lang/Object;)Z

    :cond_e
    iget-object v2, v9, LIC0;->c:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "@"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v5, 0x3a

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LiH1;

    iget-object v3, v3, LiH1;->a:Ljava/lang/String;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, LXO0;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_f
    invoke-static {v0}, LUv2;->n(LXO0;)LXO0;

    move-result-object v0

    new-array v2, v7, [Ljava/lang/String;

    invoke-virtual {v0, v2}, LXO0;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    return-object v0

    :pswitch_b
    check-cast v9, LFA0;

    iget-object v0, v9, LZz0;->d:LYz0;

    instance-of v2, v0, LgF1;

    if-eqz v2, :cond_10

    sget-object v2, LcA0;->a:Ljava/lang/Object;

    check-cast v0, LgF1;

    invoke-virtual {v0}, LgF1;->a()Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, LcA0;->a(Ljava/util/List;)Lki;

    move-result-object v0

    goto :goto_a

    :cond_10
    instance-of v2, v0, LsF1;

    if-eqz v2, :cond_11

    sget-object v2, LcA0;->a:Ljava/lang/Object;

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LcA0;->a(Ljava/util/List;)Lki;

    move-result-object v0

    goto :goto_a

    :cond_11
    move-object v0, v8

    :goto_a
    if-eqz v0, :cond_12

    sget-object v2, LaA0;->b:Lo41;

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v3}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v8

    :cond_12
    if-nez v8, :cond_13

    goto :goto_b

    :cond_13
    move-object v6, v8

    :goto_b
    return-object v6

    :pswitch_c
    check-cast v9, LtA0;

    sget-object v0, LcA0;->a:Ljava/lang/Object;

    iget-object v0, v9, LZz0;->d:LYz0;

    instance-of v2, v0, LsF1;

    if-eqz v2, :cond_14

    check-cast v0, LsF1;

    goto :goto_c

    :cond_14
    move-object v0, v8

    :goto_c
    if-eqz v0, :cond_15

    sget-object v2, LcA0;->b:Ljava/lang/Object;

    iget-object v0, v0, LsF1;->b:Ljava/lang/Enum;

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LrI0;

    if-eqz v0, :cond_15

    new-instance v2, LB10;

    sget-object v3, LFZ1;->v:LRc0;

    const-string v4, "topLevelFqName"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lkx;

    invoke-virtual {v3}, LRc0;->b()LRc0;

    move-result-object v5

    iget-object v3, v3, LRc0;->a:LSc0;

    invoke-virtual {v3}, LSc0;->f()Lo41;

    move-result-object v3

    invoke-direct {v4, v5, v3}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    invoke-direct {v2, v4, v0}, LB10;-><init>(Lkx;Lo41;)V

    goto :goto_d

    :cond_15
    move-object v2, v8

    :goto_d
    if-eqz v2, :cond_16

    sget-object v0, LaA0;->c:Lo41;

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v3}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v8

    :cond_16
    if-nez v8, :cond_17

    goto :goto_e

    :cond_17
    move-object v6, v8

    :goto_e
    return-object v6

    :pswitch_d
    new-instance v0, LHz0;

    check-cast v9, LIz0;

    invoke-direct {v0, v9}, LHz0;-><init>(LIz0;)V

    new-instance v2, LT41;

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/16 v3, 0x12

    invoke-direct {v2, v0, v3}, LT41;-><init>(Ljava/lang/Object;I)V

    iput-object v2, v9, LIz0;->c:LT41;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_e
    check-cast v9, LFg0;

    invoke-virtual {v9}, LFg0;->h()Ljava/util/List;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ljava/util/Collection;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v14, v9, LFg0;->b:LO;

    invoke-interface {v14}, Lzx;->o()Lig2;

    move-result-object v6

    invoke-interface {v6}, Lig2;->b()Ljava/util/Collection;

    move-result-object v6

    const-string v7, "getSupertypes(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/Iterable;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_18

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LtI0;

    invoke-virtual {v10}, LtI0;->y()LaZ0;

    move-result-object v10

    invoke-static {v10, v8, v3}, Lrh0;->x(LGH1;LyR;I)Ljava/util/Collection;

    move-result-object v10

    check-cast v10, Ljava/lang/Iterable;

    invoke-static {v10, v7}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_f

    :cond_18
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_19
    :goto_10
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1a

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, Lmt;

    if-eqz v8, :cond_19

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_1a
    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_11
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lmt;

    invoke-interface {v8}, LlM;->getName()Lo41;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_1b

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6, v8, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1b
    check-cast v10, Ljava/util/List;

    invoke-interface {v10, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_1c
    invoke-virtual {v6}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_23

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    const-string v8, "component1(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v11, v7

    check-cast v11, Lo41;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    check-cast v6, Ljava/lang/Iterable;

    new-instance v7, Ljava/util/LinkedHashMap;

    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_12
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1f

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v10, v8

    check-cast v10, Lmt;

    instance-of v10, v10, LWe0;

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v7, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    if-nez v12, :cond_1e

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v7, v10, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1e
    check-cast v12, Ljava/util/List;

    invoke-interface {v12, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_1f
    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_13
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1d

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    sget-object v10, LAj1;->c:LAj1;

    move-object v12, v7

    check-cast v12, Ljava/util/Collection;

    if-eqz v8, :cond_21

    move-object v7, v0

    check-cast v7, Ljava/lang/Iterable;

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_20
    :goto_14
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_22

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v15, v13

    check-cast v15, LWe0;

    check-cast v15, LmM;

    invoke-virtual {v15}, LmM;->getName()Lo41;

    move-result-object v15

    invoke-static {v15, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_20

    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_21
    move-object v8, v2

    :cond_22
    move-object v13, v8

    check-cast v13, Ljava/util/Collection;

    new-instance v15, LEg0;

    invoke-direct {v15, v5, v9}, LEg0;-><init>(Ljava/util/ArrayList;LFg0;)V

    invoke-virtual/range {v10 .. v15}, LAj1;->h(Lo41;Ljava/util/Collection;Ljava/util/Collection;Ldx;LK8;)V

    goto :goto_13

    :cond_23
    invoke-static {v5}, Lbv2;->n(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, v4}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    :pswitch_f
    check-cast v9, Ljava/util/List;

    return-object v9

    :pswitch_10
    check-cast v9, Lx10;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iget-object v2, v9, Lx10;->e:Ly10;

    iget-object v2, v2, Ly10;->i:LB91;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Set;

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_15
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_24

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lo41;

    sget-object v4, LT81;->f:LT81;

    invoke-virtual {v9, v3, v4}, Lx10;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v9, v3, v4}, Lx10;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    goto :goto_15

    :cond_24
    return-object v0

    :pswitch_11
    check-cast v9, LmS;

    iget-object v0, v9, LmS;->l:LBL0;

    iget-object v2, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v2, LMR;

    iget-object v2, v2, LMR;->e:Ljava/lang/Object;

    check-cast v2, LBd;

    iget-object v3, v9, LmS;->m:LHu1;

    iget-object v0, v0, LBL0;->b:Ljava/lang/Object;

    check-cast v0, Lq41;

    invoke-interface {v2, v3, v0}, LLd;->k(LHu1;Lq41;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_12
    check-cast v9, Lzr;

    iget-object v0, v9, Lzr;->j:LTs;

    iget-object v0, v0, LTs;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    check-cast v0, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_25
    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_26

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, Lkx;

    invoke-virtual {v5}, Lkx;->g()Z

    move-result v6

    if-nez v6, :cond_25

    sget-object v6, Lix;->c:Ljava/util/Set;

    invoke-interface {v6, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_25

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_16

    :cond_26
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_17
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_27

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkx;

    invoke-virtual {v3}, Lkx;->f()Lo41;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_17

    :cond_27
    return-object v0

    :pswitch_13
    check-cast v9, LhS;

    invoke-virtual {v9}, LhS;->n()Ljava/util/Set;

    move-result-object v0

    if-nez v0, :cond_28

    goto :goto_18

    :cond_28
    invoke-virtual {v9}, LhS;->m()Ljava/util/Set;

    move-result-object v2

    iget-object v3, v9, LhS;->c:LgS;

    iget-object v3, v3, LgS;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v2, v3}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v2

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v2, v0}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v8

    :goto_18
    return-object v8

    :pswitch_14
    check-cast v9, LTs;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iget-object v2, v9, LTs;->e:Ljava/lang/Object;

    check-cast v2, LXR;

    iget-object v4, v2, LXR;->n:LVR;

    iget-object v5, v2, LXR;->l:LBL0;

    iget-object v2, v2, LXR;->e:LUt1;

    invoke-virtual {v4}, Ll2;->i()Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_29
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2c

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LtI0;

    invoke-virtual {v6}, LtI0;->y()LaZ0;

    move-result-object v6

    invoke-static {v6, v8, v3}, Lrh0;->x(LGH1;LyR;I)Ljava/util/Collection;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_2a
    :goto_19
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_29

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LlM;

    instance-of v9, v7, LAU1;

    if-nez v9, :cond_2b

    instance-of v9, v7, Lzt1;

    if-eqz v9, :cond_2a

    :cond_2b
    check-cast v7, Lmt;

    invoke-interface {v7}, LlM;->getName()Lo41;

    move-result-object v7

    invoke-virtual {v0, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_19

    :cond_2c
    iget-object v3, v2, LUt1;->q:Ljava/util/List;

    const-string v4, "getFunctionList(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lku1;

    iget-object v6, v5, LBL0;->b:Ljava/lang/Object;

    check-cast v6, Lq41;

    iget v4, v4, Lku1;->f:I

    invoke-static {v6, v4}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_1a

    :cond_2d
    iget-object v2, v2, LUt1;->r:Ljava/util/List;

    const-string v3, "getPropertyList(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lsu1;

    iget-object v4, v5, LBL0;->b:Ljava/lang/Object;

    check-cast v4, Lq41;

    iget v3, v3, Lsu1;->f:I

    invoke-static {v4, v3}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_1b

    :cond_2e
    invoke-static {v0, v0}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v0

    return-object v0

    :pswitch_15
    check-cast v9, LBR;

    iget-object v0, v9, LBR;->a:LER;

    new-instance v2, LER;

    invoke-direct {v2}, LER;-><init>()V

    const-class v3, LER;

    invoke-virtual {v3}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v4

    invoke-static {v4}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v4

    :cond_2f
    :goto_1c
    invoke-virtual {v4}, Li1;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_33

    invoke-virtual {v4}, Li1;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/reflect/Field;

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v9

    and-int/lit8 v9, v9, 0x8

    if-nez v9, :cond_2f

    invoke-virtual {v6, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v6, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    instance-of v10, v9, Ljd1;

    if-eqz v10, :cond_30

    check-cast v9, Ljd1;

    goto :goto_1d

    :cond_30
    move-object v9, v8

    :goto_1d
    if-nez v9, :cond_31

    goto :goto_1c

    :cond_31
    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v10

    const-string v11, "getName(...)"

    invoke-static {v10, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "is"

    invoke-static {v10, v12, v7}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    sget-object v10, LIF1;->a:LJF1;

    invoke-virtual {v10, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v11

    if-lez v11, :cond_32

    invoke-virtual {v12, v7}, Ljava/lang/String;->charAt(I)C

    move-result v11

    invoke-static {v11}, Ljava/lang/Character;->toUpperCase(C)C

    invoke-virtual {v12, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v11

    const-string v12, "substring(...)"

    invoke-static {v11, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_32
    new-instance v11, LFt1;

    sget-object v11, Lot;->NO_RECEIVER:Ljava/lang/Object;

    check-cast v10, LUw;

    invoke-interface {v10}, LUw;->a()Ljava/lang/Class;

    iget-object v9, v9, Ljd1;->a:Ljava/lang/Object;

    new-instance v10, Lwp;

    invoke-direct {v10, v9, v2}, Lwp;-><init>(Ljava/lang/Object;LER;)V

    invoke-virtual {v6, v2, v10}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1c

    :cond_33
    sget-object v0, LBR;->c:LBR;

    invoke-interface {v2}, LDR;->f()Ljava/util/Set;

    move-result-object v0

    sget-object v3, LFZ1;->p:LRc0;

    sget-object v4, LFZ1;->q:LRc0;

    filled-new-array {v3, v4}, [LRc0;

    move-result-object v3

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v0, v3}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v0

    invoke-interface {v2, v0}, LDR;->j(Ljava/util/LinkedHashSet;)V

    iput-boolean v5, v2, LER;->a:Z

    new-instance v0, LBR;

    invoke-direct {v0, v2}, LBR;-><init>(LER;)V

    return-object v0

    :pswitch_16
    check-cast v9, LMD;

    invoke-virtual {v9}, Ln11;->b()Lhg;

    move-result-object v0

    :try_start_0
    iget-object v0, v0, Lhg;->a:LE11;

    const-class v2, LLD;

    iget-object v0, v0, LE11;->a:Ljava/util/HashMap;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1e

    :catch_0
    move-object v0, v8

    :goto_1e
    check-cast v0, LLD;

    if-eqz v0, :cond_34

    check-cast v0, LOD;

    iget-object v2, v0, LOD;->c:Ljava/lang/String;

    new-instance v9, Lkotlin/Pair;

    const-string v3, "sessionId"

    invoke-direct {v9, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, LND;->a:[LND;

    new-instance v10, Lkotlin/Pair;

    const-string v2, "executionEnvironment"

    const-string v3, "bare"

    invoke-direct {v10, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget v2, v0, LOD;->b:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v11, Lkotlin/Pair;

    const-string v3, "statusBarHeight"

    invoke-direct {v11, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v3, "MODEL"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v12, Lkotlin/Pair;

    const-string v3, "deviceName"

    invoke-direct {v12, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v21, "Roboto"

    const-string v22, "monospace"

    const-string v13, "normal"

    const-string v14, "notoserif"

    const-string v15, "sans-serif"

    const-string v16, "sans-serif-light"

    const-string v17, "sans-serif-thin"

    const-string v18, "sans-serif-condensed"

    const-string v19, "sans-serif-medium"

    const-string v20, "serif"

    filled-new-array/range {v13 .. v22}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    new-instance v13, Lkotlin/Pair;

    const-string v3, "systemFonts"

    invoke-direct {v13, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    const-string v3, "RELEASE"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v14, Lkotlin/Pair;

    const-string v3, "systemVersion"

    invoke-direct {v14, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, v0, LOD;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    const-string v2, "app.config"

    invoke-virtual {v0, v2}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v2
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-static {v2, v0}, Lorg/apache/commons/io/IOUtils;->toString(Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-static {v2, v8}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catch Ljava/io/FileNotFoundException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    move-object v8, v0

    goto :goto_20

    :catch_1
    move-exception v0

    goto :goto_1f

    :catchall_0
    move-exception v0

    move-object v3, v0

    :try_start_4
    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v0

    :try_start_5
    invoke-static {v2, v3}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
    :try_end_5
    .catch Ljava/io/FileNotFoundException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    :goto_1f
    sget-object v2, LPD;->a:Ljava/lang/String;

    const-string v3, "Error reading embedded app config"

    invoke-static {v2, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :catch_2
    :goto_20
    new-instance v15, Lkotlin/Pair;

    const-string v0, "manifest"

    invoke-direct {v15, v0, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "android"

    invoke-direct {v0, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    new-instance v2, Lkotlin/Pair;

    const-string v3, "platform"

    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v16, v2

    filled-new-array/range {v9 .. v16}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v6

    :cond_34
    return-object v6

    :pswitch_17
    check-cast v9, LIg2;

    invoke-virtual {v9}, LIg2;->b()LtI0;

    move-result-object v0

    const-string v2, "getType(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :pswitch_18
    check-cast v9, Lsr;

    iget-object v0, v9, Lsr;->a:LhI0;

    iget-object v2, v9, Lsr;->b:LRc0;

    invoke-virtual {v0, v2}, LhI0;->j(LRc0;)Ldx;

    move-result-object v0

    invoke-interface {v0}, Ldx;->h()LKU1;

    move-result-object v0

    return-object v0

    :pswitch_19
    check-cast v9, Ljava/util/Map;

    invoke-interface {v9}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_21
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    instance-of v4, v2, [Z

    if-eqz v4, :cond_35

    check-cast v2, [Z

    invoke-static {v2}, Ljava/util/Arrays;->hashCode([Z)I

    move-result v2

    goto :goto_22

    :cond_35
    instance-of v4, v2, [C

    if-eqz v4, :cond_36

    check-cast v2, [C

    invoke-static {v2}, Ljava/util/Arrays;->hashCode([C)I

    move-result v2

    goto :goto_22

    :cond_36
    instance-of v4, v2, [B

    if-eqz v4, :cond_37

    check-cast v2, [B

    invoke-static {v2}, Ljava/util/Arrays;->hashCode([B)I

    move-result v2

    goto :goto_22

    :cond_37
    instance-of v4, v2, [S

    if-eqz v4, :cond_38

    check-cast v2, [S

    invoke-static {v2}, Ljava/util/Arrays;->hashCode([S)I

    move-result v2

    goto :goto_22

    :cond_38
    instance-of v4, v2, [I

    if-eqz v4, :cond_39

    check-cast v2, [I

    invoke-static {v2}, Ljava/util/Arrays;->hashCode([I)I

    move-result v2

    goto :goto_22

    :cond_39
    instance-of v4, v2, [F

    if-eqz v4, :cond_3a

    check-cast v2, [F

    invoke-static {v2}, Ljava/util/Arrays;->hashCode([F)I

    move-result v2

    goto :goto_22

    :cond_3a
    instance-of v4, v2, [J

    if-eqz v4, :cond_3b

    check-cast v2, [J

    invoke-static {v2}, Ljava/util/Arrays;->hashCode([J)I

    move-result v2

    goto :goto_22

    :cond_3b
    instance-of v4, v2, [D

    if-eqz v4, :cond_3c

    check-cast v2, [D

    invoke-static {v2}, Ljava/util/Arrays;->hashCode([D)I

    move-result v2

    goto :goto_22

    :cond_3c
    instance-of v4, v2, [Ljava/lang/Object;

    if-eqz v4, :cond_3d

    check-cast v2, [Ljava/lang/Object;

    invoke-static {v2}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v2

    goto :goto_22

    :cond_3d
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_22
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    mul-int/lit8 v3, v3, 0x7f

    xor-int/2addr v2, v3

    add-int/2addr v7, v2

    goto/16 :goto_21

    :cond_3e
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_1a
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Scope for type parameter "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v9, Ln2;

    iget-object v2, v9, Ln2;->b:Ljava/lang/Object;

    check-cast v2, Lo41;

    invoke-virtual {v2}, Lo41;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v2, v9, Ln2;->c:Ljava/lang/Object;

    check-cast v2, Lp2;

    invoke-virtual {v2}, Lp2;->getUpperBounds()Ljava/util/List;

    move-result-object v2

    invoke-static {v0, v2}, LH02;->r(Ljava/lang/String;Ljava/util/Collection;)LaZ0;

    move-result-object v0

    return-object v0

    :pswitch_1b
    check-cast v9, Ll2;

    new-instance v0, Lk2;

    invoke-virtual {v9}, Ll2;->f()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v0, v2}, Lk2;-><init>(Ljava/util/Collection;)V

    return-object v0

    :pswitch_1c
    move-object v11, v9

    check-cast v11, LlS;

    invoke-virtual {v11}, LlS;->H0()Ldx;

    move-result-object v0

    if-nez v0, :cond_3f

    goto/16 :goto_2b

    :cond_3f
    invoke-interface {v0}, Ldx;->d()Ljava/util/Collection;

    move-result-object v0

    const-string v3, "getConstructors(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_23
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LYw;

    sget-object v6, LZf2;->H:LTh1;

    iget-object v10, v11, LlS;->f:LV02;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LW81;->c:LTd;

    const-string v9, "storageManager"

    invoke-static {v10, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v11}, LlS;->H0()Ldx;

    move-result-object v9

    if-nez v9, :cond_40

    move-object v9, v8

    goto :goto_24

    :cond_40
    invoke-virtual {v11}, LlS;->I0()LKU1;

    move-result-object v9

    invoke-static {v9}, LQg2;->d(LtI0;)LQg2;

    move-result-object v9

    :goto_24
    if-nez v9, :cond_41

    :goto_25
    move-object/from16 v24, v0

    move-object v13, v8

    move-object/from16 v23, v13

    goto/16 :goto_2a

    :cond_41
    invoke-virtual {v5, v9}, LYw;->X0(LQg2;)LYw;

    move-result-object v12

    if-nez v12, :cond_42

    goto :goto_25

    :cond_42
    new-instance v13, LZf2;

    move-object v14, v5

    check-cast v14, LA;

    invoke-virtual {v14}, LA;->getAnnotations()LUd;

    move-result-object v14

    check-cast v5, LYe0;

    invoke-virtual {v5}, LYe0;->b()I

    move-result v15

    const-string v7, "getKind(...)"

    invoke-static {v15, v7}, LxM;->w(ILjava/lang/String;)V

    invoke-virtual {v11}, LoM;->getSource()LIX1;

    move-result-object v7

    move-object/from16 v23, v8

    const-string v8, "getSource(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v8, v9

    move-object v9, v13

    const/4 v13, 0x0

    move-object/from16 v16, v7

    invoke-direct/range {v9 .. v16}, LZf2;-><init>(LV02;Lag2;LYw;LYf2;LUd;ILIX1;)V

    move-object v7, v12

    invoke-virtual {v5}, LYe0;->z()Ljava/util/List;

    move-result-object v13

    if-eqz v13, :cond_49

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v14, v8

    move-object v12, v9

    invoke-static/range {v12 .. v17}, LYe0;->L0(LWe0;Ljava/util/List;LQg2;ZZ[Z)Ljava/util/ArrayList;

    move-result-object v18

    if-nez v18, :cond_43

    move-object/from16 v24, v0

    move-object/from16 v13, v23

    goto/16 :goto_2a

    :cond_43
    move-object v12, v7

    check-cast v12, LYe0;

    iget-object v7, v12, LYe0;->h:LtI0;

    invoke-virtual {v7}, LtI0;->v0()Llk2;

    move-result-object v7

    invoke-static {v7}, LyB2;->N(LtI0;)LKU1;

    move-result-object v7

    invoke-virtual {v11}, LlS;->h()LKU1;

    move-result-object v10

    invoke-static {v7, v10}, LU51;->N(LKU1;LKU1;)LKU1;

    move-result-object v19

    iget-object v7, v5, LYe0;->k:LhK0;

    if-eqz v7, :cond_44

    invoke-virtual {v7}, LhK0;->getType()LtI0;

    move-result-object v7

    sget-object v10, LRl2;->c:LRl2;

    invoke-virtual {v8, v7, v10}, LQg2;->g(LtI0;LRl2;)LtI0;

    move-result-object v7

    invoke-static {v9, v7, v6}, Lqh2;->A(Lkt;LtI0;LUd;)LhK0;

    move-result-object v7

    move-object v14, v7

    goto :goto_26

    :cond_44
    move-object/from16 v14, v23

    :goto_26
    invoke-virtual {v11}, LlS;->H0()Ldx;

    move-result-object v7

    if-eqz v7, :cond_47

    invoke-virtual {v5}, LYe0;->f0()Ljava/util/List;

    move-result-object v5

    const-string v10, "getContextReceiverParameters(...)"

    invoke-static {v5, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    new-instance v10, Ljava/util/ArrayList;

    invoke-static {v5, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v12

    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v12, 0x0

    :goto_27
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_46

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    add-int/lit8 v15, v12, 0x1

    if-ltz v12, :cond_45

    check-cast v13, LhK0;

    invoke-virtual {v13}, LhK0;->getType()LtI0;

    move-result-object v4

    move-object/from16 v24, v0

    sget-object v0, LRl2;->c:LRl2;

    invoke-virtual {v8, v4, v0}, LQg2;->g(LtI0;LRl2;)LtI0;

    move-result-object v0

    invoke-virtual {v13}, LhK0;->H0()LDD1;

    move-result-object v4

    const-string v13, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver"

    invoke-static {v4, v13}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, LkF;

    invoke-virtual {v4}, LkF;->F0()Lo41;

    move-result-object v4

    new-instance v13, LhK0;

    new-instance v1, LkF;

    invoke-direct {v1, v7, v0, v4}, LkF;-><init>(Ldx;LtI0;Lo41;)V

    sget-object v0, Lr41;->a:LcG1;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Lr41;->b:Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v4, 0x5f

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    invoke-direct {v13, v7, v1, v6, v0}, LhK0;-><init>(LlM;LA;LUd;Lo41;)V

    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, p0

    move v12, v15

    move-object/from16 v0, v24

    const/16 v4, 0xa

    goto :goto_27

    :cond_45
    invoke-static {}, LUv2;->p0()V

    throw v23

    :cond_46
    move-object/from16 v16, v10

    :goto_28
    move-object/from16 v24, v0

    goto :goto_29

    :cond_47
    move-object/from16 v16, v2

    goto :goto_28

    :goto_29
    invoke-virtual {v11}, LlS;->i()Ljava/util/List;

    move-result-object v17

    sget-object v20, LN01;->b:LN01;

    iget-object v0, v11, LlS;->g:LJR;

    const/4 v15, 0x0

    move-object/from16 v21, v0

    move-object v13, v9

    invoke-virtual/range {v13 .. v21}, LYe0;->M0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;)V

    :goto_2a
    if-eqz v13, :cond_48

    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_48
    move-object/from16 v1, p0

    move-object/from16 v8, v23

    move-object/from16 v0, v24

    const/16 v4, 0xa

    const/4 v7, 0x0

    goto/16 :goto_23

    :cond_49
    const/16 v0, 0x1c

    invoke-static {v0}, LYe0;->t0(I)V

    throw v23

    :cond_4a
    move-object v2, v3

    :goto_2b
    return-object v2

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
