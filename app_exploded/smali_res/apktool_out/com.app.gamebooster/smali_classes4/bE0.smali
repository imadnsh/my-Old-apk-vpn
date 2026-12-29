.class public final LbE0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LcE0;

.field public final c:LfE0;


# direct methods
.method public synthetic constructor <init>(LcE0;LfE0;I)V
    .locals 0

    .line 1
    iput p3, p0, LbE0;->a:I

    iput-object p1, p0, LbE0;->b:LcE0;

    iput-object p2, p0, LbE0;->c:LfE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LfE0;LcE0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LbE0;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LbE0;->c:LfE0;

    iput-object p2, p0, LbE0;->b:LcE0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    iget v0, p0, LbE0;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-string v3, "name"

    iget-object v4, p0, LbE0;->c:LfE0;

    iget-object v5, p0, LbE0;->b:LcE0;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {v5}, LcE0;->b()Ldx;

    move-result-object v0

    invoke-interface {v0}, Lzx;->o()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->b()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "getSupertypes(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LtI0;

    new-instance v3, LBF0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v6, Lm2;

    const/4 v7, 0x2

    invoke-direct {v6, v2, v5, v4, v7}, Lm2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-direct {v3, v2, v6}, LBF0;-><init>(LtI0;Lte0;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v5}, LcE0;->b()Ldx;

    move-result-object v0

    sget-object v2, LhI0;->e:Lo41;

    sget-object v2, LFZ1;->a:LSc0;

    invoke-static {v0, v2}, LhI0;->b(Ldx;LSc0;)Z

    move-result v2

    if-nez v2, :cond_5

    sget-object v2, LFZ1;->b:LSc0;

    invoke-static {v0, v2}, LhI0;->b(Ldx;LSc0;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_3

    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LBF0;

    iget-object v2, v2, LBF0;->a:LtI0;

    invoke-static {v2}, LGR;->c(LtI0;)Ldx;

    move-result-object v2

    invoke-interface {v2}, Ldx;->b()Lmx;

    move-result-object v2

    const-string v3, "getKind(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, Lmx;->b:Lmx;

    if-eq v2, v3, :cond_3

    sget-object v3, Lmx;->e:Lmx;

    if-ne v2, v3, :cond_5

    goto :goto_1

    :cond_4
    :goto_2
    new-instance v0, LBF0;

    invoke-virtual {v5}, LcE0;->b()Ldx;

    move-result-object v2

    invoke-static {v2}, LIR;->e(LlM;)LhI0;

    move-result-object v2

    invoke-virtual {v2}, LhI0;->e()LKU1;

    move-result-object v2

    sget-object v3, LLH;->w:LLH;

    invoke-direct {v0, v2, v3}, LBF0;-><init>(LtI0;Lte0;)V

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    :goto_3
    invoke-static {v1}, Lbv2;->n(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-virtual {v5}, LcE0;->b()Ldx;

    move-result-object v0

    invoke-interface {v0}, Ldx;->i()Ljava/util/List;

    move-result-object v0

    const-string v1, "getDeclaredTypeParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LEg2;

    new-instance v3, LDF0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v3, v4, v2}, LDF0;-><init>(LEF0;LEg2;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_6
    return-object v1

    :pswitch_1
    iget-object v0, v4, LfE0;->b:Ljava/lang/Class;

    iget-object v4, v5, LcE0;->c:Ljava/lang/Object;

    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LxH0;

    if-eqz v4, :cond_c

    invoke-static {v4}, Ltj;->a(LxH0;)Llx;

    move-result-object v5

    sget-object v6, Llx;->b:Llx;

    if-eq v5, v6, :cond_7

    invoke-static {v4}, Ltj;->a(LxH0;)Llx;

    move-result-object v5

    sget-object v6, Llx;->c:Llx;

    if-eq v5, v6, :cond_7

    goto :goto_6

    :cond_7
    invoke-static {v4}, Ltj;->a(LxH0;)Llx;

    move-result-object v5

    sget-object v6, Llx;->c:Llx;

    if-ne v5, v6, :cond_b

    sget-object v5, LHA;->a:Ljava/util/LinkedHashSet;

    iget-object v6, v4, LxH0;->b:Ljava/lang/String;

    if-eqz v6, :cond_a

    invoke-static {v6}, LU51;->K(Ljava/lang/String;)Lkx;

    move-result-object v6

    invoke-virtual {v6}, Lkx;->e()Lkx;

    move-result-object v6

    invoke-static {v5, v6}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b

    invoke-virtual {v0}, Ljava/lang/Class;->getEnclosingClass()Ljava/lang/Class;

    move-result-object v0

    iget-object v4, v4, LxH0;->b:Ljava/lang/String;

    if-eqz v4, :cond_9

    const-string v3, "."

    invoke-static {v4, v3, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-nez v1, :cond_8

    const/16 v1, 0x2f

    invoke-static {v1, v4, v4}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/16 v3, 0x2e

    invoke-static {v3, v1, v1}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    goto :goto_5

    :cond_8
    const-string v0, "Local class is not supported: "

    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_9
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_a
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_b
    const-string v1, "INSTANCE"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    :goto_5
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v0, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl"

    invoke-static {v2, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_c
    :goto_6
    return-object v2

    :pswitch_2
    iget-object v0, v4, LfE0;->b:Ljava/lang/Class;

    iget-object v4, v5, LcE0;->c:Ljava/lang/Object;

    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LxH0;

    if-eqz v4, :cond_10

    iget-object v5, v4, LxH0;->b:Ljava/lang/String;

    if-eqz v5, :cond_f

    invoke-static {v5}, LU51;->K(Ljava/lang/String;)Lkx;

    move-result-object v3

    invoke-static {v0}, LcF1;->d(Ljava/lang/Class;)Ljava/lang/ClassLoader;

    move-result-object v0

    iget-object v4, v4, LxH0;->i:Ljava/util/ArrayList;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_d
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_11

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v6

    invoke-virtual {v3, v6}, Lkx;->d(Lo41;)Lkx;

    move-result-object v6

    invoke-static {v0, v6, v1}, Lil2;->i(Ljava/lang/ClassLoader;Lkx;I)Ljava/lang/Class;

    move-result-object v6

    if-eqz v6, :cond_e

    invoke-static {v6}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object v6

    goto :goto_8

    :cond_e
    move-object v6, v2

    :goto_8
    if-eqz v6, :cond_d

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_f
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_10
    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredClasses()[Ljava/lang/Class;

    move-result-object v0

    const-string v2, "getDeclaredClasses(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    array-length v2, v0

    :goto_9
    if-ge v1, v2, :cond_11

    aget-object v3, v0, v1

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v3}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_9

    :cond_11
    return-object v5

    :pswitch_3
    iget-object v0, v4, LfE0;->b:Ljava/lang/Class;

    invoke-static {v0}, LcF1;->d(Ljava/lang/Class;)Ljava/lang/ClassLoader;

    move-result-object v4

    iget-object v5, v5, LcE0;->c:Ljava/lang/Object;

    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LxH0;

    if-eqz v5, :cond_14

    iget-object v0, v5, LxH0;->l:Ljava/util/ArrayList;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_12
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, LU51;->K(Ljava/lang/String;)Lkx;

    move-result-object v6

    invoke-static {v4, v6, v1}, Lil2;->i(Ljava/lang/ClassLoader;Lkx;I)Ljava/lang/Class;

    move-result-object v6

    if-eqz v6, :cond_13

    invoke-static {v6}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object v6

    goto :goto_b

    :cond_13
    move-object v6, v2

    :goto_b
    if-eqz v6, :cond_12

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_14
    invoke-static {}, LHP;->A()LTs;

    move-result-object v3

    iget-object v3, v3, LTs;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/reflect/Method;

    if-nez v3, :cond_15

    move-object v3, v2

    goto :goto_c

    :cond_15
    invoke-virtual {v3, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "null cannot be cast to non-null type kotlin.Boolean"

    invoke-static {v3, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Boolean;

    :goto_c
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_19

    invoke-static {}, LHP;->A()LTs;

    move-result-object v3

    iget-object v3, v3, LTs;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/reflect/Method;

    if-nez v3, :cond_16

    move-object v0, v2

    goto :goto_d

    :cond_16
    invoke-virtual {v3, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const-string v3, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, [Ljava/lang/Class;

    :goto_d
    if-eqz v0, :cond_17

    new-instance v2, Ljava/util/ArrayList;

    array-length v3, v0

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    array-length v3, v0

    :goto_e
    if-ge v1, v3, :cond_17

    aget-object v4, v0, v1

    invoke-static {v4}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_e

    :cond_17
    if-nez v2, :cond_18

    goto :goto_f

    :cond_18
    move-object v5, v2

    goto :goto_10

    :cond_19
    :goto_f
    sget-object v5, Ls00;->a:Ls00;

    :cond_1a
    :goto_10
    return-object v5

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
