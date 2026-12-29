.class public final LuE0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LvE0;


# direct methods
.method public synthetic constructor <init>(LvE0;I)V
    .locals 0

    iput p2, p0, LuE0;->a:I

    iput-object p1, p0, LuE0;->b:LvE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    iget v0, p0, LuE0;->a:I

    const-string v1, "desc"

    const-string v2, "getValueParameters(...)"

    const-string v3, "getContainingDeclaration(...)"

    const/16 v4, 0xa

    iget-object v5, p0, LuE0;->b:LvE0;

    const/4 v6, 0x1

    const/4 v7, 0x0

    packed-switch v0, :pswitch_data_0

    sget-object v0, LtK1;->a:Lkx;

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v0

    iget-object v8, v5, LvE0;->g:LrE0;

    invoke-static {v0}, LtK1;->c(LWe0;)LR81;

    move-result-object v0

    instance-of v9, v0, LgD0;

    const/4 v10, 0x0

    if-eqz v9, :cond_b

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-interface {v1}, LlM;->f()LlM;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Lxw0;->d(LlM;)Z

    move-result v4

    if-eqz v4, :cond_1

    instance-of v4, v1, LzE;

    if-eqz v4, :cond_1

    check-cast v1, LzE;

    invoke-interface {v1}, LzE;->T()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LpI0;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v2

    invoke-interface {v2}, LlM;->f()LlM;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " cannot have default arguments"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, LpI0;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-interface {v1}, Lkt;->z()Ljava/util/List;

    move-result-object v4

    invoke-static {v4, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Iterable;

    instance-of v7, v4, Ljava/util/Collection;

    if-eqz v7, :cond_2

    move-object v7, v4

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_2

    goto :goto_1

    :cond_2
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LMl2;

    invoke-virtual {v7}, LMl2;->I0()Z

    move-result v7

    if-eqz v7, :cond_3

    goto/16 :goto_4

    :cond_4
    :goto_1
    invoke-interface {v1}, LlM;->f()LlM;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Lxw0;->f(LlM;)Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-virtual {v5}, LvE0;->m()LAt;

    move-result-object v3

    invoke-interface {v3}, LAt;->b()Ljava/lang/reflect/Member;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v3}, Ljava/lang/reflect/Member;->getModifiers()I

    move-result v3

    invoke-static {v3}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-static {v1}, LIR;->l(Lmt;)LU80;

    move-result-object v1

    new-instance v3, LMX;

    invoke-direct {v3, v1}, LMX;-><init>(LU80;)V

    :cond_5
    :goto_2
    invoke-virtual {v3}, LMX;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-virtual {v3}, LMX;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Lmt;

    invoke-interface {v4}, Lkt;->z()Ljava/util/List;

    move-result-object v4

    invoke-static {v4, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Iterable;

    instance-of v7, v4, Ljava/util/Collection;

    if-eqz v7, :cond_6

    move-object v7, v4

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_6

    goto :goto_2

    :cond_6
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LMl2;

    invoke-virtual {v7}, LMl2;->I0()Z

    move-result v7

    if-eqz v7, :cond_7

    goto :goto_3

    :cond_8
    move-object v1, v10

    :goto_3
    instance-of v2, v1, LWe0;

    if-eqz v2, :cond_9

    check-cast v1, LWe0;

    goto :goto_5

    :cond_9
    :goto_4
    move-object v1, v10

    :goto_5
    if-eqz v1, :cond_a

    invoke-static {v1}, LtK1;->c(LWe0;)LR81;

    move-result-object v0

    check-cast v0, LgD0;

    iget-object v0, v0, LgD0;->c:LiD0;

    iget-object v1, v0, LiD0;->f:Ljava/lang/String;

    iget-object v0, v0, LiD0;->g:Ljava/lang/String;

    invoke-virtual {v8, v1, v0, v6}, LrE0;->m(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object v0

    goto/16 :goto_8

    :cond_a
    check-cast v0, LgD0;

    iget-object v0, v0, LgD0;->c:LiD0;

    iget-object v1, v0, LiD0;->f:Ljava/lang/String;

    iget-object v0, v0, LiD0;->g:Ljava/lang/String;

    invoke-virtual {v5}, LvE0;->m()LAt;

    move-result-object v2

    invoke-interface {v2}, LAt;->b()Ljava/lang/reflect/Member;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v2}, Ljava/lang/reflect/Member;->getModifiers()I

    move-result v2

    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v2

    xor-int/2addr v2, v6

    invoke-virtual {v8, v1, v0, v2}, LrE0;->m(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    move-result-object v0

    goto/16 :goto_8

    :cond_b
    instance-of v2, v0, LfD0;

    if-eqz v2, :cond_e

    invoke-virtual {v5}, LWD0;->r()Z

    move-result v2

    if-eqz v2, :cond_d

    invoke-interface {v8}, LUw;->a()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v5}, LWD0;->getParameters()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LVE0;

    check-cast v3, LYE0;

    invoke-virtual {v3}, LYE0;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_c
    sget-object v1, LDd;->a:LDd;

    sget-object v3, LEd;->a:LEd;

    new-instance v10, LFd;

    invoke-direct {v10, v0, v2, v1}, LFd;-><init>(Ljava/lang/Class;Ljava/util/ArrayList;LDd;)V

    goto/16 :goto_b

    :cond_d
    check-cast v0, LfD0;

    iget-object v0, v0, LfD0;->c:LiD0;

    iget-object v0, v0, LiD0;->g:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v8}, LUw;->a()Ljava/lang/Class;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v8, v0, v7}, LrE0;->v(Ljava/lang/String;Z)Lgz2;

    move-result-object v0

    iget-object v0, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-static {v2, v0, v6}, LrE0;->k(Ljava/util/ArrayList;Ljava/util/ArrayList;Z)V

    invoke-static {v1, v2}, LrE0;->x(Ljava/lang/Class;Ljava/util/ArrayList;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    goto :goto_8

    :cond_e
    instance-of v1, v0, LcD0;

    if-eqz v1, :cond_10

    check-cast v0, LcD0;

    iget-object v14, v0, LcD0;->c:Ljava/util/List;

    invoke-interface {v8}, LUw;->a()Ljava/lang/Class;

    move-result-object v10

    move-object v0, v14

    check-cast v0, Ljava/lang/Iterable;

    new-instance v11, Ljava/util/ArrayList;

    invoke-static {v0, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v11, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/reflect/Method;

    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_f
    sget-object v12, LDd;->a:LDd;

    sget-object v13, LEd;->a:LEd;

    new-instance v9, LFd;

    invoke-direct/range {v9 .. v14}, LFd;-><init>(Ljava/lang/Class;Ljava/util/ArrayList;LDd;LEd;Ljava/util/List;)V

    move-object v10, v9

    goto/16 :goto_b

    :cond_10
    move-object v0, v10

    :goto_8
    instance-of v1, v0, Ljava/lang/reflect/Constructor;

    if-eqz v1, :cond_11

    check-cast v0, Ljava/lang/reflect/Constructor;

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-virtual {v5, v0, v1, v6}, LvE0;->t(Ljava/lang/reflect/Constructor;LWe0;Z)LRt;

    move-result-object v0

    goto :goto_a

    :cond_11
    instance-of v1, v0, Ljava/lang/reflect/Method;

    if-eqz v1, :cond_14

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    check-cast v1, LA;

    invoke-virtual {v1}, LA;->getAnnotations()LUd;

    move-result-object v1

    sget-object v2, Lil2;->a:LRc0;

    invoke-interface {v1, v2}, LUd;->Q(LRc0;)LId;

    move-result-object v1

    if-eqz v1, :cond_13

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-interface {v1}, LlM;->f()LlM;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ldx;

    invoke-interface {v1}, Ldx;->S()Z

    move-result v1

    if-nez v1, :cond_13

    check-cast v0, Ljava/lang/reflect/Method;

    invoke-virtual {v5}, LvE0;->s()Z

    move-result v1

    if-eqz v1, :cond_12

    new-instance v1, LMt;

    invoke-direct {v1, v0}, LMt;-><init>(Ljava/lang/reflect/Method;)V

    :goto_9
    move-object v0, v1

    goto :goto_a

    :cond_12
    new-instance v1, LPt;

    invoke-direct {v1, v0, v6}, LPt;-><init>(Ljava/lang/reflect/Method;I)V

    goto :goto_9

    :cond_13
    check-cast v0, Ljava/lang/reflect/Method;

    invoke-virtual {v5}, LvE0;->m()LAt;

    move-result-object v1

    invoke-interface {v1}, LAt;->c()Z

    move-result v1

    invoke-virtual {v5, v0, v1}, LvE0;->u(Ljava/lang/reflect/Method;Z)LQt;

    move-result-object v0

    goto :goto_a

    :cond_14
    move-object v0, v10

    :goto_a
    if-eqz v0, :cond_15

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-static {v1, v0, v6}, Ls81;->v(Lmt;LAt;Z)LAt;

    move-result-object v10

    :cond_15
    :goto_b
    return-object v10

    :pswitch_0
    sget-object v0, LtK1;->a:Lkx;

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v0

    iget-object v8, v5, LvE0;->g:LrE0;

    invoke-static {v0}, LtK1;->c(LWe0;)LR81;

    move-result-object v0

    instance-of v9, v0, LfD0;

    if-eqz v9, :cond_18

    invoke-virtual {v5}, LWD0;->r()Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-interface {v8}, LUw;->a()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v5}, LWD0;->getParameters()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_16

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LVE0;

    check-cast v3, LYE0;

    invoke-virtual {v3}, LYE0;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_16
    sget-object v1, LDd;->b:LDd;

    sget-object v3, LEd;->a:LEd;

    new-instance v3, LFd;

    invoke-direct {v3, v0, v2, v1}, LFd;-><init>(Ljava/lang/Class;Ljava/util/ArrayList;LDd;)V

    goto/16 :goto_11

    :cond_17
    check-cast v0, LfD0;

    iget-object v0, v0, LfD0;->c:LiD0;

    iget-object v0, v0, LiD0;->g:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v8}, LUw;->a()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v8, v0, v7}, LrE0;->v(Ljava/lang/String;Z)Lgz2;

    move-result-object v0

    iget-object v0, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-static {v1, v0}, LrE0;->x(Ljava/lang/Class;Ljava/util/ArrayList;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    goto :goto_d

    :cond_18
    instance-of v1, v0, LgD0;

    if-eqz v1, :cond_1a

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-interface {v1}, LlM;->f()LlM;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Lxw0;->d(LlM;)Z

    move-result v3

    if-eqz v3, :cond_19

    instance-of v3, v1, LzE;

    if-eqz v3, :cond_19

    check-cast v1, LzE;

    invoke-interface {v1}, LzE;->T()Z

    move-result v1

    if-eqz v1, :cond_19

    new-instance v3, Lyl2;

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    check-cast v0, LgD0;

    iget-object v0, v0, LgD0;->c:LiD0;

    iget-object v0, v0, LiD0;->g:Ljava/lang/String;

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v4

    invoke-interface {v4}, Lkt;->z()Ljava/util/List;

    move-result-object v4

    invoke-static {v4, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v3, v1, v8, v0, v4}, Lyl2;-><init>(LWe0;LrE0;Ljava/lang/String;Ljava/util/List;)V

    goto/16 :goto_11

    :cond_19
    check-cast v0, LgD0;

    iget-object v0, v0, LgD0;->c:LiD0;

    iget-object v1, v0, LiD0;->f:Ljava/lang/String;

    iget-object v0, v0, LiD0;->g:Ljava/lang/String;

    invoke-virtual {v8, v1, v0}, LrE0;->n(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    goto :goto_d

    :cond_1a
    instance-of v1, v0, LeD0;

    const-string v2, "null cannot be cast to non-null type java.lang.reflect.Member"

    if-eqz v1, :cond_1b

    check-cast v0, LeD0;

    iget-object v0, v0, LeD0;->c:Ljava/lang/reflect/Method;

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_d

    :cond_1b
    instance-of v1, v0, LdD0;

    if-eqz v1, :cond_22

    check-cast v0, LdD0;

    iget-object v0, v0, LdD0;->c:Ljava/lang/reflect/Constructor;

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_d
    instance-of v1, v0, Ljava/lang/reflect/Constructor;

    if-eqz v1, :cond_1c

    check-cast v0, Ljava/lang/reflect/Constructor;

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-virtual {v5, v0, v1, v7}, LvE0;->t(Ljava/lang/reflect/Constructor;LWe0;Z)LRt;

    move-result-object v0

    goto :goto_f

    :cond_1c
    instance-of v1, v0, Ljava/lang/reflect/Method;

    if-eqz v1, :cond_21

    check-cast v0, Ljava/lang/reflect/Method;

    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v1

    invoke-static {v1}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v1

    if-nez v1, :cond_1e

    invoke-virtual {v5}, LvE0;->s()Z

    move-result v1

    if-eqz v1, :cond_1d

    new-instance v1, LLt;

    iget-object v2, v5, LvE0;->i:Ljava/lang/Object;

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v3

    invoke-static {v2, v3}, Ls81;->s(Ljava/lang/Object;Lmt;)Ljava/lang/Object;

    move-result-object v2

    invoke-direct {v1, v2, v0}, LLt;-><init>(Ljava/lang/Object;Ljava/lang/reflect/Method;)V

    :goto_e
    move-object v0, v1

    goto :goto_f

    :cond_1d
    new-instance v1, LPt;

    invoke-direct {v1, v0, v7}, LPt;-><init>(Ljava/lang/reflect/Method;I)V

    goto :goto_e

    :cond_1e
    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    check-cast v1, LA;

    invoke-virtual {v1}, LA;->getAnnotations()LUd;

    move-result-object v1

    sget-object v2, Lil2;->a:LRc0;

    invoke-interface {v1, v2}, LUd;->Q(LRc0;)LId;

    move-result-object v1

    if-eqz v1, :cond_20

    invoke-virtual {v5}, LvE0;->s()Z

    move-result v1

    if-eqz v1, :cond_1f

    new-instance v1, LMt;

    invoke-direct {v1, v0}, LMt;-><init>(Ljava/lang/reflect/Method;)V

    goto :goto_e

    :cond_1f
    new-instance v1, LPt;

    invoke-direct {v1, v0, v6}, LPt;-><init>(Ljava/lang/reflect/Method;I)V

    goto :goto_e

    :cond_20
    invoke-virtual {v5, v0, v7}, LvE0;->u(Ljava/lang/reflect/Method;Z)LQt;

    move-result-object v0

    :goto_f
    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-static {v1, v0, v7}, Ls81;->v(Lmt;LAt;Z)LAt;

    move-result-object v3

    goto :goto_11

    :cond_21
    new-instance v1, LpI0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Could not compute caller for function: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, LvE0;->v()LWe0;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " (member = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v0, 0x29

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_22
    instance-of v1, v0, LcD0;

    if-eqz v1, :cond_24

    check-cast v0, LcD0;

    iget-object v14, v0, LcD0;->c:Ljava/util/List;

    invoke-interface {v8}, LUw;->a()Ljava/lang/Class;

    move-result-object v10

    move-object v0, v14

    check-cast v0, Ljava/lang/Iterable;

    new-instance v11, Ljava/util/ArrayList;

    invoke-static {v0, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v11, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_23

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/reflect/Method;

    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_23
    sget-object v12, LDd;->b:LDd;

    sget-object v13, LEd;->a:LEd;

    new-instance v9, LFd;

    invoke-direct/range {v9 .. v14}, LFd;-><init>(Ljava/lang/Class;Ljava/util/ArrayList;LDd;LEd;Ljava/util/List;)V

    move-object v3, v9

    :goto_11
    return-object v3

    :cond_24
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
