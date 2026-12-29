.class public final LQR;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LXR;


# direct methods
.method public synthetic constructor <init>(LXR;I)V
    .locals 0

    iput p2, p0, LQR;->a:I

    iput-object p1, p0, LQR;->b:LXR;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    iget v1, v0, LQR;->a:I

    const-string v2, "getConstructorList(...)"

    const/4 v3, 0x0

    const/16 v4, 0xa

    const/4 v6, 0x1

    iget-object v7, v0, LQR;->b:LXR;

    packed-switch v1, :pswitch_data_0

    invoke-static {v7}, LGa2;->r(LAx;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_0
    iget-object v1, v7, LXR;->l:LBL0;

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->e:Ljava/lang/Object;

    check-cast v1, LBd;

    iget-object v2, v7, LXR;->u:LRu1;

    invoke-interface {v1, v2}, LLd;->p(LRu1;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_1
    iget-object v9, v0, LQR;->b:LXR;

    invoke-virtual {v9}, LXR;->isInline()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v9}, LXR;->l()Z

    move-result v1

    if-nez v1, :cond_0

    const/16 v17, 0x0

    goto/16 :goto_4

    :cond_0
    iget-object v1, v9, LXR;->e:LUt1;

    iget-object v2, v9, LXR;->l:LBL0;

    iget-object v7, v2, LBL0;->b:Ljava/lang/Object;

    move-object v15, v7

    check-cast v15, Lq41;

    iget-object v7, v2, LBL0;->d:Ljava/lang/Object;

    check-cast v7, LQU1;

    new-instance v16, LWR;

    iget-object v2, v2, LBL0;->h:Ljava/lang/Object;

    move-object/from16 v18, v2

    check-cast v18, Lrg2;

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v17, 0x1

    const-class v19, Lrg2;

    const-string v20, "simpleType"

    const-string v21, "simpleType(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;Z)Lorg/jetbrains/kotlin/types/SimpleType;"

    invoke-direct/range {v16 .. v23}, LWR;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    move-object v8, v7

    move-object/from16 v2, v16

    new-instance v7, LV;

    const/4 v13, 0x0

    const/4 v14, 0x3

    move-object v10, v8

    const/4 v8, 0x1

    move-object v11, v10

    const-class v10, LXR;

    move-object v12, v11

    const-string v11, "getValueClassPropertyType"

    move-object/from16 v16, v12

    const-string v12, "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;"

    move-object/from16 v5, v16

    const/16 v17, 0x0

    invoke-direct/range {v7 .. v14}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    const-string v8, "<this>"

    invoke-static {v1, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "nameResolver"

    invoke-static {v15, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v8, v1, LUt1;->z:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    if-lez v8, :cond_6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget-object v7, v1, LUt1;->z:Ljava/util/List;

    const-string v8, "getMultiFieldValueClassUnderlyingNameList(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/Iterable;

    new-instance v8, Ljava/util/ArrayList;

    invoke-static {v7, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v8, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    invoke-static {v15, v10}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v10

    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object v7, v1, LUt1;->C:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    iget-object v10, v1, LUt1;->B:Ljava/util/List;

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v10

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v7, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v7, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v11, v10}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    iget-object v1, v1, LUt1;->C:Ljava/util/List;

    const-string v3, "getMultiFieldValueClassUnderlyingTypeIdList(...)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v3, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    invoke-virtual {v5, v7}, LQU1;->d(I)LCu1;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v11, v7}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    iget-object v3, v1, LUt1;->B:Ljava/util/List;

    :cond_3
    check-cast v3, Ljava/util/List;

    check-cast v3, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v3, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v4}, LWR;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    invoke-static {v8, v1}, Ltz;->A1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v1

    new-instance v2, LI21;

    invoke-direct {v2, v1}, LI21;-><init>(Ljava/util/ArrayList;)V

    goto/16 :goto_3

    :cond_5
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "class "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, v1, LUt1;->e:I

    invoke-static {v15, v1}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " has illegal multi-field value class representation"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_6
    iget v3, v1, LUt1;->c:I

    const/16 v4, 0x8

    and-int/2addr v3, v4

    if-ne v3, v4, :cond_a

    iget v3, v1, LUt1;->w:I

    invoke-static {v15, v3}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v3

    invoke-static {v1, v5}, Lpe0;->B(LUt1;LQU1;)LCu1;

    move-result-object v4

    if-eqz v4, :cond_7

    invoke-virtual {v2, v4}, LWR;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LaJ1;

    if-nez v2, :cond_8

    :cond_7
    invoke-virtual {v7, v3}, LV;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LaJ1;

    if-eqz v2, :cond_9

    :cond_8
    new-instance v1, Lww0;

    invoke-direct {v1, v3, v2}, Lww0;-><init>(Lo41;LaJ1;)V

    move-object v2, v1

    goto :goto_3

    :cond_9
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "cannot determine underlying type for value class "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, v1, LUt1;->e:I

    invoke-static {v15, v1}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " with property "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_a
    move-object/from16 v2, v17

    :goto_3
    if-eqz v2, :cond_b

    move-object v5, v2

    goto :goto_5

    :cond_b
    iget-object v1, v9, LXR;->f:LRn;

    const/4 v2, 0x5

    invoke-virtual {v1, v6, v2, v6}, LRn;->a(III)Z

    move-result v1

    if-nez v1, :cond_e

    invoke-virtual {v9}, LXR;->v()LYw;

    move-result-object v1

    if-eqz v1, :cond_d

    check-cast v1, LYe0;

    invoke-virtual {v1}, LYe0;->z()Ljava/util/List;

    move-result-object v1

    const-string v2, "getValueParameters(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LMl2;

    check-cast v1, LmM;

    invoke-virtual {v1}, LmM;->getName()Lo41;

    move-result-object v1

    const-string v2, "getName(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9, v1}, LXR;->o0(Lo41;)LKU1;

    move-result-object v2

    if-eqz v2, :cond_c

    new-instance v5, Lww0;

    invoke-direct {v5, v1, v2}, Lww0;-><init>(Lo41;LaJ1;)V

    goto :goto_5

    :cond_c
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Value class has no underlying property: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_d
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Inline class has no primary constructor: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_e
    :goto_4
    move-object/from16 v5, v17

    :goto_5
    return-object v5

    :pswitch_2
    iget-object v1, v7, LXR;->i:LN01;

    sget-object v2, LN01;->c:LN01;

    if-eq v1, v2, :cond_f

    goto :goto_7

    :cond_f
    iget-object v5, v7, LXR;->e:LUt1;

    iget-object v5, v5, LUt1;->u:Ljava/util/List;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    move-object v8, v5

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_11

    check-cast v5, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_10
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    iget-object v4, v7, LXR;->l:LBL0;

    iget-object v5, v4, LBL0;->a:Ljava/lang/Object;

    check-cast v5, LMR;

    iget-object v4, v4, LBL0;->b:Ljava/lang/Object;

    check-cast v4, Lq41;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {v4, v3}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object v3

    invoke-virtual {v5, v3}, LMR;->i(Lkx;)Ldx;

    move-result-object v3

    if-eqz v3, :cond_10

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_11
    if-eq v1, v2, :cond_12

    :goto_7
    sget-object v1, Ls00;->a:Ls00;

    goto :goto_8

    :cond_12
    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    iget-object v2, v7, LXR;->q:LlM;

    instance-of v5, v2, LUj1;

    if-eqz v5, :cond_13

    check-cast v2, LUj1;

    invoke-interface {v2}, LUj1;->y()LaZ0;

    move-result-object v2

    invoke-static {v7, v1, v2, v3}, Ls81;->u(Ldx;Ljava/util/LinkedHashSet;LaZ0;Z)V

    :cond_13
    invoke-virtual {v7}, LO;->M()LaZ0;

    move-result-object v2

    invoke-static {v7, v1, v2, v6}, Ls81;->u(Ldx;Ljava/util/LinkedHashSet;LaZ0;Z)V

    new-instance v2, Lmb0;

    invoke-direct {v2, v4}, Lmb0;-><init>(I)V

    invoke-static {v2, v1}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    :cond_14
    :goto_8
    return-object v1

    :pswitch_3
    const/16 v17, 0x0

    iget-object v1, v7, LXR;->e:LUt1;

    iget v2, v1, LUt1;->c:I

    const/4 v3, 0x4

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_15

    iget-object v2, v7, LXR;->l:LBL0;

    iget-object v2, v2, LBL0;->b:Ljava/lang/Object;

    check-cast v2, Lq41;

    iget v1, v1, LUt1;->f:I

    invoke-static {v2, v1}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v1

    invoke-virtual {v7}, LXR;->l0()LUR;

    move-result-object v2

    sget-object v3, LT81;->g:LT81;

    invoke-virtual {v2, v1, v3}, LUR;->e(Lo41;LfU0;)Lzx;

    move-result-object v1

    instance-of v2, v1, Ldx;

    if-eqz v2, :cond_15

    move-object v5, v1

    check-cast v5, Ldx;

    goto :goto_9

    :cond_15
    move-object/from16 v5, v17

    :goto_9
    return-object v5

    :pswitch_4
    iget-object v1, v7, LXR;->l:LBL0;

    iget-object v5, v7, LXR;->e:LUt1;

    iget-object v5, v5, LUt1;->p:Ljava/util/List;

    invoke-static {v5, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_16
    :goto_a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_17

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, LXt1;

    sget-object v9, LT80;->n:LQ80;

    iget v8, v8, LXt1;->d:I

    invoke-virtual {v9, v8}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_16

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_17
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_18

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LXt1;

    iget-object v6, v1, LBL0;->i:Ljava/lang/Object;

    check-cast v6, LVY0;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6, v4, v3}, LVY0;->d(LXt1;Z)LPR;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_18
    invoke-virtual {v7}, LXR;->v()LYw;

    move-result-object v2

    invoke-static {v2}, LUv2;->T(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v5}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v2

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->n:Ljava/lang/Object;

    check-cast v1, Lm6;

    invoke-interface {v1, v7}, Lm6;->j(Ldx;)Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1, v2}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_5
    const/16 v17, 0x0

    iget-object v3, v0, LQR;->b:LXR;

    iget-object v1, v3, LXR;->k:Lmx;

    invoke-virtual {v1}, Lmx;->a()Z

    move-result v4

    if-eqz v4, :cond_21

    new-instance v2, LtR;

    sget-object v5, LW81;->c:LTd;

    const/4 v6, 0x1

    const/4 v7, 0x1

    const/4 v4, 0x0

    sget-object v8, LIX1;->j9:Ltd1;

    invoke-direct/range {v2 .. v8}, LYw;-><init>(Ldx;LzE;LUd;ZILIX1;)V

    sget-object v4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    sget v5, LGR;->a:I

    sget-object v5, Lmx;->c:Lmx;

    if-eq v1, v5, :cond_1f

    invoke-virtual {v1}, Lmx;->a()Z

    move-result v1

    if-eqz v1, :cond_19

    goto :goto_c

    :cond_19
    invoke-static {v3}, LGR;->p(LlM;)Z

    move-result v1

    if-eqz v1, :cond_1b

    sget-object v1, LKR;->a:LJR;

    if-eqz v1, :cond_1a

    goto :goto_d

    :cond_1a
    const/16 v1, 0x33

    invoke-static {v1}, LGR;->a(I)V

    throw v17

    :cond_1b
    invoke-static {v3}, LGR;->k(LlM;)Z

    move-result v1

    if-eqz v1, :cond_1d

    sget-object v1, LKR;->j:LJR;

    if-eqz v1, :cond_1c

    goto :goto_d

    :cond_1c
    const/16 v1, 0x34

    invoke-static {v1}, LGR;->a(I)V

    throw v17

    :cond_1d
    sget-object v1, LKR;->e:LJR;

    if-eqz v1, :cond_1e

    goto :goto_d

    :cond_1e
    const/16 v1, 0x35

    invoke-static {v1}, LGR;->a(I)V

    throw v17

    :cond_1f
    :goto_c
    sget-object v1, LKR;->a:LJR;

    if-eqz v1, :cond_20

    :goto_d
    invoke-virtual {v2, v4, v1}, LYw;->V0(Ljava/util/List;LJR;)V

    invoke-virtual {v3}, LO;->h()LKU1;

    move-result-object v1

    iput-object v1, v2, LYe0;->h:LtI0;

    move-object v5, v2

    goto :goto_f

    :cond_20
    const/16 v1, 0x31

    invoke-static {v1}, LGR;->a(I)V

    throw v17

    :cond_21
    iget-object v1, v3, LXR;->e:LUt1;

    iget-object v1, v1, LUt1;->p:Ljava/util/List;

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_22
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_23

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LXt1;

    sget-object v5, LT80;->n:LQ80;

    iget v4, v4, LXt1;->d:I

    invoke-virtual {v5, v4}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v4, :cond_22

    goto :goto_e

    :cond_23
    move-object/from16 v2, v17

    :goto_e
    check-cast v2, LXt1;

    if-eqz v2, :cond_24

    iget-object v1, v3, LXR;->l:LBL0;

    iget-object v1, v1, LBL0;->i:Ljava/lang/Object;

    check-cast v1, LVY0;

    invoke-virtual {v1, v2, v6}, LVY0;->d(LXt1;Z)LPR;

    move-result-object v5

    goto :goto_f

    :cond_24
    move-object/from16 v5, v17

    :goto_f
    return-object v5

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
