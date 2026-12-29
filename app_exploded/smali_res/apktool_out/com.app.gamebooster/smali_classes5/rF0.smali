.class public final LrF0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LxF0;


# direct methods
.method public synthetic constructor <init>(LxF0;I)V
    .locals 0

    iput p2, p0, LrF0;->a:I

    iput-object p1, p0, LrF0;->b:LxF0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    iget v0, p0, LrF0;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    iget-object v3, p0, LrF0;->b:LxF0;

    packed-switch v0, :pswitch_data_0

    iget-object v0, v3, LxF0;->g:LrE0;

    iget-object v4, v3, LxF0;->h:Ljava/lang/String;

    iget-object v3, v3, LxF0;->i:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "name"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "signature"

    invoke-static {v3, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v5, LrE0;->a:LcG1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v5, v5, LcG1;->a:Ljava/util/regex/Pattern;

    invoke-virtual {v5, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    const-string v6, "matcher(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    move-result v6

    if-nez v6, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, LsW0;

    invoke-direct {v1, v5, v3}, LsW0;-><init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V

    :goto_0
    if-eqz v1, :cond_3

    iget-object v3, v1, LsW0;->d:LqW0;

    if-nez v3, :cond_1

    new-instance v3, LqW0;

    invoke-direct {v3, v1}, LqW0;-><init>(LsW0;)V

    iput-object v3, v1, LsW0;->d:LqW0;

    :cond_1
    iget-object v1, v1, LsW0;->d:LqW0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, LqW0;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v0, v2}, LrE0;->q(I)Lzt1;

    move-result-object v2

    if-eqz v2, :cond_2

    goto/16 :goto_4

    :cond_2
    new-instance v2, LpI0;

    const-string v3, "Local property #"

    const-string v4, " not found in "

    invoke-static {v3, v1, v4}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-interface {v0}, LUw;->a()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_3
    invoke-static {v4}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v1

    invoke-virtual {v0, v1}, LrE0;->t(Lo41;)Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Lzt1;

    invoke-static {v7}, LtK1;->b(Lzt1;)LIK1;

    move-result-object v7

    invoke-virtual {v7}, LIK1;->Q()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    const-string v6, ") not resolved in "

    const-string v7, "\' (JVM signature: "

    const-string v8, "Property \'"

    if-nez v1, :cond_b

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-eq v1, v2, :cond_a

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Lzt1;

    invoke-interface {v10}, LQY0;->getVisibility()LJR;

    move-result-object v10

    invoke-virtual {v1, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    if-nez v11, :cond_6

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    check-cast v11, Ljava/util/List;

    invoke-interface {v11, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    new-instance v5, Lmb0;

    const/16 v9, 0x12

    invoke-direct {v5, v9}, Lmb0;-><init>(I)V

    new-instance v9, Ljava/util/TreeMap;

    invoke-direct {v9, v5}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    invoke-virtual {v9, v1}, Ljava/util/TreeMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {v9}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v1

    const-string v5, "<get-values>(...)"

    invoke-static {v1, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->Y0(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    if-ne v5, v2, :cond_8

    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lzt1;

    goto :goto_4

    :cond_8
    invoke-static {v4}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v1

    invoke-virtual {v0, v1}, LrE0;->t(Lo41;)Ljava/util/Collection;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Ljava/lang/Iterable;

    sget-object v13, LC10;->k:LC10;

    const/16 v14, 0x1e

    const-string v10, "\n"

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-static/range {v9 .. v14}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, LpI0;

    invoke-static {v8, v4, v7, v3, v6}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v0, 0x3a

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_9

    const-string v0, " no members found"

    goto :goto_3

    :cond_9
    const-string v0, "\n"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_3
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_a
    invoke-static {v5}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lzt1;

    :goto_4
    return-object v2

    :cond_b
    new-instance v1, LpI0;

    invoke-static {v8, v4, v7, v3, v6}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    sget-object v0, LtK1;->a:Lkx;

    invoke-virtual {v3}, LxF0;->v()Lzt1;

    move-result-object v0

    iget-object v3, v3, LxF0;->g:LrE0;

    invoke-static {v0}, LtK1;->b(Lzt1;)LIK1;

    move-result-object v0

    instance-of v4, v0, LrD0;

    if-eqz v4, :cond_17

    check-cast v0, LrD0;

    iget-object v4, v0, LrD0;->g:Lsu1;

    iget-object v5, v0, LrD0;->f:Lzt1;

    sget-object v6, LFD0;->a:LX40;

    iget-object v6, v0, LrD0;->i:Lq41;

    iget-object v0, v0, LrD0;->j:LQU1;

    invoke-static {v4, v6, v0, v2}, LFD0;->b(Lsu1;Lq41;LQU1;Z)LhD0;

    move-result-object v0

    if-eqz v0, :cond_1a

    invoke-interface {v5}, Lmt;->b()I

    move-result v6

    const/4 v7, 0x2

    const/4 v8, 0x0

    if-ne v6, v7, :cond_d

    :cond_c
    move v2, v8

    goto :goto_7

    :cond_d
    invoke-interface {v5}, LlM;->f()LlM;

    move-result-object v6

    if-eqz v6, :cond_16

    invoke-static {v6}, LGR;->l(LlM;)Z

    move-result v7

    if-eqz v7, :cond_10

    invoke-interface {v6}, LlM;->f()LlM;

    move-result-object v7

    sget-object v9, Lmx;->a:Lmx;

    invoke-static {v7, v9}, LGR;->m(LlM;Lmx;)Z

    move-result v9

    if-nez v9, :cond_e

    sget-object v9, Lmx;->c:Lmx;

    invoke-static {v7, v9}, LGR;->m(LlM;Lmx;)Z

    move-result v7

    if-eqz v7, :cond_10

    :cond_e
    check-cast v6, Ldx;

    sget-object v7, LHA;->a:Ljava/util/LinkedHashSet;

    invoke-static {v6}, LGR;->l(LlM;)Z

    move-result v7

    if-eqz v7, :cond_12

    sget-object v7, LHA;->a:Ljava/util/LinkedHashSet;

    invoke-static {v6}, LIR;->f(Lzx;)Lkx;

    move-result-object v6

    if-eqz v6, :cond_f

    invoke-virtual {v6}, Lkx;->e()Lkx;

    move-result-object v6

    goto :goto_5

    :cond_f
    move-object v6, v1

    :goto_5
    invoke-static {v7, v6}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_12

    :cond_10
    invoke-interface {v5}, LlM;->f()LlM;

    move-result-object v6

    invoke-static {v6}, LGR;->l(LlM;)Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-interface {v5}, Lzt1;->e0()Ly60;

    move-result-object v6

    if-eqz v6, :cond_11

    invoke-virtual {v6}, LA;->getAnnotations()LUd;

    move-result-object v6

    sget-object v7, LJC0;->a:LRc0;

    invoke-interface {v6, v7}, LUd;->M(LRc0;)Z

    move-result v6

    if-eqz v6, :cond_11

    move v6, v2

    goto :goto_6

    :cond_11
    invoke-interface {v5}, Lrd;->getAnnotations()LUd;

    move-result-object v6

    sget-object v7, LJC0;->a:LRc0;

    invoke-interface {v6, v7}, LUd;->M(LRc0;)Z

    move-result v6

    :goto_6
    if-eqz v6, :cond_c

    :cond_12
    :goto_7
    if-nez v2, :cond_15

    invoke-static {v4}, LFD0;->d(Lsu1;)Z

    move-result v2

    if-eqz v2, :cond_13

    goto :goto_8

    :cond_13
    invoke-interface {v5}, LlM;->f()LlM;

    move-result-object v2

    instance-of v4, v2, Ldx;

    if-eqz v4, :cond_14

    check-cast v2, Ldx;

    invoke-static {v2}, Lil2;->k(Ldx;)Ljava/lang/Class;

    move-result-object v2

    goto :goto_9

    :cond_14
    invoke-interface {v3}, LUw;->a()Ljava/lang/Class;

    move-result-object v2

    goto :goto_9

    :cond_15
    :goto_8
    invoke-interface {v3}, LUw;->a()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getEnclosingClass()Ljava/lang/Class;

    move-result-object v2

    :goto_9
    if-eqz v2, :cond_1a

    :try_start_0
    iget-object v0, v0, LhD0;->f:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_a

    :cond_16
    invoke-static {v2}, LsC2;->a(I)V

    throw v1

    :cond_17
    instance-of v2, v0, LpD0;

    if-eqz v2, :cond_18

    check-cast v0, LpD0;

    iget-object v1, v0, LpD0;->f:Ljava/lang/reflect/Field;

    goto :goto_a

    :cond_18
    instance-of v2, v0, LqD0;

    if-eqz v2, :cond_19

    goto :goto_a

    :cond_19
    instance-of v0, v0, LsD0;

    if-eqz v0, :cond_1b

    :catch_0
    :cond_1a
    :goto_a
    return-object v1

    :cond_1b
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
