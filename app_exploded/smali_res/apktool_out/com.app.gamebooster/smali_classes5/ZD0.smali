.class public final LZD0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LfE0;


# direct methods
.method public synthetic constructor <init>(LfE0;I)V
    .locals 0

    .line 1
    iput p2, p0, LZD0;->a:I

    iput-object p1, p0, LZD0;->b:LfE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LfE0;LcE0;)V
    .locals 0

    const/4 p2, 0x7

    iput p2, p0, LZD0;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZD0;->b:LfE0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget v0, p0, LZD0;->a:I

    const-string v1, "getStaticScope(...)"

    const/4 v2, 0x0

    const/4 v3, 0x0

    iget-object v4, p0, LZD0;->b:LfE0;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {v4}, LfE0;->o()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LzE;

    new-instance v3, LvE0;

    invoke-direct {v3, v4, v2}, LvE0;-><init>(LrE0;LWe0;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1

    :pswitch_0
    iget-object v0, v4, LfE0;->b:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->isAnonymousClass()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v4}, LfE0;->A()Lkx;

    move-result-object v0

    iget-boolean v1, v0, Lkx;->c:Z

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Lkx;->a()LRc0;

    move-result-object v0

    iget-object v0, v0, LRc0;->a:LSc0;

    iget-object v3, v0, LSc0;->a:Ljava/lang/String;

    :goto_1
    return-object v3

    :pswitch_1
    iget-object v0, v4, LfE0;->b:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->isAnonymousClass()Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v4}, LfE0;->A()Lkx;

    move-result-object v1

    iget-boolean v2, v1, Lkx;->c:Z

    if-eqz v2, :cond_6

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    move-result-object v2

    const/16 v3, 0x24

    if-eqz v2, :cond_4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lx12;->c1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, Ljava/lang/Class;->getEnclosingConstructor()Ljava/lang/reflect/Constructor;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/lang/reflect/Constructor;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lx12;->c1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_2

    :cond_5
    invoke-static {v3, v1, v1}, Lx12;->b1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_2

    :cond_6
    invoke-virtual {v1}, Lkx;->f()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v3

    const-string v0, "asString(...)"

    invoke-static {v3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_2
    return-object v3

    :pswitch_2
    iget-object v0, v4, LfE0;->b:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->getAnnotations()[Ljava/lang/annotation/Annotation;

    move-result-object v0

    const-string v1, "getAnnotations(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    array-length v3, v0

    :goto_3
    if-ge v2, v3, :cond_8

    aget-object v4, v0, v2

    sget-object v5, LfE0;->d:Ljava/util/HashSet;

    invoke-static {v4}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v6

    invoke-static {v6}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_8
    invoke-static {v1}, Lil2;->m(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_3
    sget-object v0, LfE0;->d:Ljava/util/HashSet;

    invoke-virtual {v4}, LfE0;->A()Lkx;

    move-result-object v0

    iget-object v1, v4, LfE0;->b:Ljava/lang/Class;

    iget-object v4, v4, LfE0;->c:Ljava/lang/Object;

    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LcE0;

    iget-object v4, v4, LoE0;->a:LHF1;

    sget-object v5, LoE0;->b:[LqF0;

    aget-object v2, v5, v2

    invoke-virtual {v4}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v2

    const-string v4, "getValue(...)"

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LrK1;

    iget-object v4, v2, LrK1;->a:LMR;

    iget-object v5, v4, LMR;->b:Ljava/lang/Object;

    check-cast v5, Ls11;

    iget-boolean v6, v0, Lkx;->c:Z

    if-eqz v6, :cond_9

    const-class v6, Lkotlin/Metadata;

    invoke-virtual {v1, v6}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-virtual {v4, v0}, LMR;->i(Lkx;)Ldx;

    move-result-object v4

    goto :goto_4

    :cond_9
    invoke-static {v5, v0}, Lqh2;->H(Ls11;Lkx;)Ldx;

    move-result-object v4

    :goto_4
    if-nez v4, :cond_d

    invoke-virtual {v1}, Ljava/lang/Class;->isSynthetic()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-static {v0, v2}, LfE0;->z(Lkx;LrK1;)Lgx;

    move-result-object v4

    goto :goto_6

    :cond_a
    invoke-static {v1}, LLV1;->p(Ljava/lang/Class;)LEF1;

    move-result-object v4

    if-eqz v4, :cond_b

    iget-object v3, v4, LEF1;->b:LjI0;

    iget-object v3, v3, LjI0;->a:LiI0;

    :cond_b
    if-nez v3, :cond_c

    const/4 v4, -0x1

    goto :goto_5

    :cond_c
    sget-object v4, LdE0;->a:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v4, v4, v5

    :goto_5
    const/16 v5, 0x29

    const-string v6, " (kind = "

    packed-switch v4, :pswitch_data_1

    :pswitch_4
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :pswitch_5
    new-instance v0, LpI0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Unknown class: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, LpI0;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_6
    invoke-static {v0, v2}, LfE0;->z(Lkx;LrK1;)Lgx;

    move-result-object v4

    goto :goto_6

    :pswitch_7
    new-instance v0, LpI0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Unresolved class: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, LpI0;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    :goto_6
    return-object v4

    :pswitch_8
    invoke-virtual {v4}, LfE0;->B()Ldx;

    move-result-object v0

    invoke-interface {v0}, Ldx;->a0()LaZ0;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LpE0;->b:LpE0;

    invoke-virtual {v4, v0, v1}, LrE0;->r(LaZ0;LpE0;)Ljava/util/Collection;

    move-result-object v0

    return-object v0

    :pswitch_9
    invoke-virtual {v4}, LfE0;->B()Ldx;

    move-result-object v0

    invoke-interface {v0}, Ldx;->h()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->y()LaZ0;

    move-result-object v0

    sget-object v1, LpE0;->b:LpE0;

    invoke-virtual {v4, v0, v1}, LrE0;->r(LaZ0;LpE0;)Ljava/util/Collection;

    move-result-object v0

    return-object v0

    :pswitch_a
    invoke-virtual {v4}, LfE0;->B()Ldx;

    move-result-object v0

    invoke-interface {v0}, Ldx;->a0()LaZ0;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LpE0;->a:LpE0;

    invoke-virtual {v4, v0, v1}, LrE0;->r(LaZ0;LpE0;)Ljava/util/Collection;

    move-result-object v0

    return-object v0

    :pswitch_b
    invoke-virtual {v4}, LfE0;->B()Ldx;

    move-result-object v0

    invoke-interface {v0}, Ldx;->h()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->y()LaZ0;

    move-result-object v0

    sget-object v1, LpE0;->a:LpE0;

    invoke-virtual {v4, v0, v1}, LrE0;->r(LaZ0;LpE0;)Ljava/util/Collection;

    move-result-object v0

    return-object v0

    :pswitch_c
    new-instance v0, LcE0;

    invoke-direct {v0, v4}, LcE0;-><init>(LfE0;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch -0x1
        :pswitch_7
        :pswitch_4
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_7
    .end packed-switch
.end method
