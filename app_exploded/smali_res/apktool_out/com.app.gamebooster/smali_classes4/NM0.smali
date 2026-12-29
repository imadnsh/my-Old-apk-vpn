.class public final LNM0;
.super Lo11;
.source "SourceFile"


# instance fields
.field public final a:Lo11;

.field public final b:LQg2;

.field public c:LQg2;

.field public d:Ljava/util/ArrayList;

.field public e:Ljava/util/ArrayList;

.field public f:Lsx;


# direct methods
.method public constructor <init>(Lo11;LQg2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNM0;->a:Lo11;

    iput-object p2, p0, LNM0;->b:LQg2;

    return-void
.end method

.method public static synthetic R(I)V
    .locals 15

    const/16 v0, 0x17

    const/16 v1, 0xd

    const/16 v2, 0xa

    const/16 v3, 0x8

    const/4 v4, 0x6

    const/4 v5, 0x5

    const/4 v6, 0x3

    const/4 v7, 0x2

    if-eq p0, v7, :cond_0

    if-eq p0, v6, :cond_0

    if-eq p0, v5, :cond_0

    if-eq p0, v4, :cond_0

    if-eq p0, v3, :cond_0

    if-eq p0, v2, :cond_0

    if-eq p0, v1, :cond_0

    if-eq p0, v0, :cond_0

    const-string v8, "@NotNull method %s.%s must not return null"

    goto :goto_0

    :cond_0
    const-string v8, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    :goto_0
    if-eq p0, v7, :cond_1

    if-eq p0, v6, :cond_1

    if-eq p0, v5, :cond_1

    if-eq p0, v4, :cond_1

    if-eq p0, v3, :cond_1

    if-eq p0, v2, :cond_1

    if-eq p0, v1, :cond_1

    if-eq p0, v0, :cond_1

    move v9, v7

    goto :goto_1

    :cond_1
    move v9, v6

    :goto_1
    new-array v9, v9, [Ljava/lang/Object;

    const-string v10, "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor"

    const/4 v11, 0x0

    if-eq p0, v7, :cond_5

    if-eq p0, v6, :cond_4

    if-eq p0, v5, :cond_3

    if-eq p0, v4, :cond_4

    if-eq p0, v3, :cond_5

    if-eq p0, v2, :cond_3

    if-eq p0, v1, :cond_4

    if-eq p0, v0, :cond_2

    aput-object v10, v9, v11

    goto :goto_2

    :cond_2
    const-string v12, "substitutor"

    aput-object v12, v9, v11

    goto :goto_2

    :cond_3
    const-string v12, "typeSubstitution"

    aput-object v12, v9, v11

    goto :goto_2

    :cond_4
    const-string v12, "kotlinTypeRefiner"

    aput-object v12, v9, v11

    goto :goto_2

    :cond_5
    const-string v12, "typeArguments"

    aput-object v12, v9, v11

    :goto_2
    const-string v11, "getMemberScope"

    const-string v12, "getUnsubstitutedMemberScope"

    const-string v13, "substitute"

    const/4 v14, 0x1

    packed-switch p0, :pswitch_data_0

    const-string v10, "getTypeConstructor"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_0
    const-string v10, "getSealedSubclasses"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_1
    const-string v10, "getDeclaredTypeParameters"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_2
    const-string v10, "getSource"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_3
    const-string v10, "getUnsubstitutedInnerClassesScope"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_4
    const-string v10, "getVisibility"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_5
    const-string v10, "getModality"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_6
    const-string v10, "getKind"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_7
    aput-object v13, v9, v14

    goto :goto_3

    :pswitch_8
    const-string v10, "getContainingDeclaration"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_9
    const-string v10, "getOriginal"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_a
    const-string v10, "getName"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_b
    const-string v10, "getAnnotations"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_c
    const-string v10, "getConstructors"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_d
    const-string v10, "getContextReceivers"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_e
    const-string v10, "getDefaultType"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_f
    const-string v10, "getStaticScope"

    aput-object v10, v9, v14

    goto :goto_3

    :pswitch_10
    aput-object v12, v9, v14

    goto :goto_3

    :pswitch_11
    aput-object v11, v9, v14

    goto :goto_3

    :pswitch_12
    aput-object v10, v9, v14

    :goto_3
    if-eq p0, v7, :cond_8

    if-eq p0, v6, :cond_8

    if-eq p0, v5, :cond_8

    if-eq p0, v4, :cond_8

    if-eq p0, v3, :cond_8

    if-eq p0, v2, :cond_8

    if-eq p0, v1, :cond_7

    if-eq p0, v0, :cond_6

    goto :goto_4

    :cond_6
    aput-object v13, v9, v7

    goto :goto_4

    :cond_7
    aput-object v12, v9, v7

    goto :goto_4

    :cond_8
    aput-object v11, v9, v7

    :goto_4
    invoke-static {v8, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    if-eq p0, v7, :cond_9

    if-eq p0, v6, :cond_9

    if-eq p0, v5, :cond_9

    if-eq p0, v4, :cond_9

    if-eq p0, v3, :cond_9

    if-eq p0, v2, :cond_9

    if-eq p0, v1, :cond_9

    if-eq p0, v0, :cond_9

    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    :goto_5
    throw p0

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_12
        :pswitch_12
        :pswitch_11
        :pswitch_12
        :pswitch_12
        :pswitch_11
        :pswitch_12
        :pswitch_11
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_12
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_12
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


# virtual methods
.method public final D(LOg2;LzI0;)LaZ0;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-virtual {v0, p1, p2}, Lo11;->D(LOg2;LzI0;)LaZ0;

    move-result-object p1

    iget-object p2, p0, LNM0;->b:LQg2;

    iget-object p2, p2, LQg2;->a:LOg2;

    invoke-virtual {p2}, LOg2;->e()Z

    move-result p2

    if-eqz p2, :cond_1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    const/4 p1, 0x7

    invoke-static {p1}, LNM0;->R(I)V

    const/4 p1, 0x0

    throw p1

    :cond_1
    new-instance p2, LN22;

    invoke-virtual {p0}, LNM0;->Y()LQg2;

    move-result-object v0

    invoke-direct {p2, p1, v0}, LN22;-><init>(LaZ0;LQg2;)V

    return-object p2
.end method

.method public final G(LzI0;)LaZ0;
    .locals 2

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-virtual {v0, p1}, Lo11;->G(LzI0;)LaZ0;

    move-result-object p1

    iget-object v0, p0, LNM0;->b:LQg2;

    iget-object v0, v0, LQg2;->a:LOg2;

    invoke-virtual {v0}, LOg2;->e()Z

    move-result v0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    const/16 p1, 0xe

    invoke-static {p1}, LNM0;->R(I)V

    const/4 p1, 0x0

    throw p1

    :cond_1
    new-instance v0, LN22;

    invoke-virtual {p0}, LNM0;->Y()LQg2;

    move-result-object v1

    invoke-direct {v0, p1, v1}, LN22;-><init>(LaZ0;LQg2;)V

    return-object v0
.end method

.method public final M()LaZ0;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->M()LaZ0;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x1c

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final N()LAl2;
    .locals 7

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->N()LAl2;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    instance-of v1, v0, Lww0;

    iget-object v2, p0, LNM0;->b:LQg2;

    if-eqz v1, :cond_3

    new-instance v1, Lww0;

    check-cast v0, Lww0;

    iget-object v3, v0, Lww0;->a:Lo41;

    iget-object v0, v0, Lww0;->b:LaJ1;

    check-cast v0, LKU1;

    if-eqz v0, :cond_2

    iget-object v2, v2, LQg2;->a:LOg2;

    invoke-virtual {v2}, LOg2;->e()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, LNM0;->Y()LQg2;

    move-result-object v2

    sget-object v4, LRl2;->c:LRl2;

    invoke-virtual {v2, v0, v4}, LQg2;->i(LtI0;LRl2;)LtI0;

    move-result-object v0

    check-cast v0, LKU1;

    :cond_2
    :goto_0
    invoke-direct {v1, v3, v0}, Lww0;-><init>(Lo41;LaJ1;)V

    return-object v1

    :cond_3
    instance-of v1, v0, LI21;

    if-eqz v1, :cond_7

    check-cast v0, LI21;

    iget-object v0, v0, LI21;->a:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/Pair;

    iget-object v4, v3, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v4, Lo41;

    iget-object v3, v3, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v3, LaJ1;

    check-cast v3, LKU1;

    if-eqz v3, :cond_5

    iget-object v5, v2, LQg2;->a:LOg2;

    invoke-virtual {v5}, LOg2;->e()Z

    move-result v5

    if-eqz v5, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {p0}, LNM0;->Y()LQg2;

    move-result-object v5

    sget-object v6, LRl2;->c:LRl2;

    invoke-virtual {v5, v3, v6}, LQg2;->i(LtI0;LRl2;)LtI0;

    move-result-object v3

    check-cast v3, LKU1;

    :cond_5
    :goto_2
    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    new-instance v0, LI21;

    invoke-direct {v0, v1}, LI21;-><init>(Ljava/util/ArrayList;)V

    return-object v0

    :cond_7
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method public final O()LaZ0;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-static {v0}, LGR;->d(LlM;)Ls11;

    move-result-object v0

    invoke-static {v0}, LIR;->i(Ls11;)V

    sget-object v0, LzI0;->a:LzI0;

    invoke-virtual {p0, v0}, LNM0;->G(LzI0;)LaZ0;

    move-result-object v0

    return-object v0
.end method

.method public final P()Z
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, LQY0;->P()Z

    move-result v0

    return v0
.end method

.method public final Q()Ljava/util/List;
    .locals 1

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x11

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final S()Z
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->S()Z

    move-result v0

    return v0
.end method

.method public final V()Z
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->V()Z

    move-result v0

    return v0
.end method

.method public final Y()LQg2;
    .locals 4

    iget-object v0, p0, LNM0;->c:LQg2;

    if-nez v0, :cond_3

    iget-object v0, p0, LNM0;->b:LQg2;

    iget-object v1, v0, LQg2;->a:LOg2;

    invoke-virtual {v1}, LOg2;->e()Z

    move-result v1

    if-eqz v1, :cond_0

    iput-object v0, p0, LNM0;->c:LQg2;

    goto :goto_1

    :cond_0
    iget-object v1, p0, LNM0;->a:Lo11;

    invoke-interface {v1}, Lzx;->o()Lig2;

    move-result-object v1

    invoke-interface {v1}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v2, p0, LNM0;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, LQg2;->f()LOg2;

    move-result-object v0

    iget-object v2, p0, LNM0;->d:Ljava/util/ArrayList;

    invoke-static {v1, v0, p0, v2}, Lgw2;->b0(Ljava/util/List;LOg2;LlM;Ljava/util/ArrayList;)LQg2;

    move-result-object v0

    iput-object v0, p0, LNM0;->c:LQg2;

    iget-object v0, p0, LNM0;->d:Ljava/util/ArrayList;

    const-string v1, "<this>"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LEg2;

    invoke-interface {v3}, LEg2;->K()Z

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    iput-object v1, p0, LNM0;->e:Ljava/util/ArrayList;

    :cond_3
    :goto_1
    iget-object v0, p0, LNM0;->c:LQg2;

    return-object v0
.end method

.method public final Z()Z
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, LQY0;->Z()Z

    move-result v0

    return v0
.end method

.method public final a()Ldx;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->a()Ldx;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x15

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final a0()LaZ0;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->a0()LaZ0;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0xf

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final b()Lmx;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->b()Lmx;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x19

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final c(LQg2;)LnM;
    .locals 2

    if-eqz p1, :cond_1

    iget-object v0, p1, LQg2;->a:LOg2;

    invoke-virtual {v0}, LOg2;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LNM0;

    invoke-virtual {p1}, LQg2;->f()LOg2;

    move-result-object p1

    invoke-virtual {p0}, LNM0;->Y()LQg2;

    move-result-object v1

    invoke-virtual {v1}, LQg2;->f()LOg2;

    move-result-object v1

    invoke-static {p1, v1}, LQg2;->e(LOg2;LOg2;)LQg2;

    move-result-object p1

    invoke-direct {v0, p0, p1}, LNM0;-><init>(Lo11;LQg2;)V

    return-object v0

    :cond_1
    const/16 p1, 0x17

    invoke-static {p1}, LNM0;->R(I)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p1, p0, p2}, LpM;->s(Lo11;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final d()Ljava/util/Collection;
    .locals 5

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->d()Ljava/util/Collection;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LYw;

    move-object v3, v2

    check-cast v3, LYe0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LQg2;->b:LQg2;

    invoke-virtual {v3, v4}, LYe0;->N0(LQg2;)LXe0;

    move-result-object v4

    invoke-virtual {v2}, LYw;->U0()LYw;

    move-result-object v2

    iput-object v2, v4, LXe0;->e:LWe0;

    invoke-virtual {v3}, LYe0;->k()LN01;

    move-result-object v2

    invoke-virtual {v4, v2}, LXe0;->p(LN01;)LVe0;

    invoke-virtual {v3}, LYe0;->getVisibility()LJR;

    move-result-object v2

    invoke-virtual {v4, v2}, LXe0;->k(LJR;)LVe0;

    invoke-virtual {v3}, LYe0;->b()I

    move-result v2

    invoke-virtual {v4, v2}, LXe0;->d(I)LVe0;

    const/4 v2, 0x0

    iput-boolean v2, v4, LXe0;->m:Z

    iget-object v2, v4, LXe0;->x:LYe0;

    invoke-virtual {v2, v4}, LYe0;->K0(LXe0;)LYe0;

    move-result-object v2

    check-cast v2, LYw;

    invoke-virtual {p0}, LNM0;->Y()LQg2;

    move-result-object v3

    invoke-virtual {v2, v3}, LYw;->X0(LQg2;)LYw;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public final f()LlM;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, LlM;->f()LlM;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x16

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final getAnnotations()LUd;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Lrd;->getAnnotations()LUd;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x13

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final getName()Lo41;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, LlM;->getName()Lo41;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x14

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final getSource()LIX1;
    .locals 1

    sget-object v0, LIX1;->j9:Ltd1;

    return-object v0
.end method

.method public final getVisibility()LJR;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->getVisibility()LJR;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x1b

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final h()LKU1;
    .locals 5

    invoke-virtual {p0}, LNM0;->o()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LUg2;->d(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0}, LNM0;->getAnnotations()LUd;

    move-result-object v1

    invoke-interface {v1}, LUd;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v1, Ldg2;->b:LhJ1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Ldg2;->c:Ldg2;

    goto :goto_0

    :cond_0
    sget-object v2, Ldg2;->b:LhJ1;

    new-instance v3, LXd;

    invoke-direct {v3, v1}, LXd;-><init>(LUd;)V

    invoke-static {v3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LhJ1;->c(Ljava/util/List;)Ldg2;

    move-result-object v1

    :goto_0
    invoke-virtual {p0}, LNM0;->o()Lig2;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {p0}, LNM0;->O()LaZ0;

    move-result-object v4

    invoke-static {v4, v1, v2, v0, v3}, Lje0;->R(LaZ0;Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object v0

    return-object v0
.end method

.method public final i()Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, LNM0;->Y()LQg2;

    iget-object v0, p0, LNM0;->e:Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x1e

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final isExternal()Z
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, LQY0;->isExternal()Z

    move-result v0

    return v0
.end method

.method public final isInline()Z
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->isInline()Z

    move-result v0

    return v0
.end method

.method public final k()LN01;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->k()LN01;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/16 v0, 0x1a

    invoke-static {v0}, LNM0;->R(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final l()Z
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->l()Z

    move-result v0

    return v0
.end method

.method public final o()Lig2;
    .locals 6

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Lzx;->o()Lig2;

    move-result-object v0

    iget-object v1, p0, LNM0;->b:LQg2;

    iget-object v1, v1, LQg2;->a:LOg2;

    invoke-virtual {v1}, LOg2;->e()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    invoke-static {v0}, LNM0;->R(I)V

    throw v2

    :cond_1
    iget-object v1, p0, LNM0;->f:Lsx;

    if-nez v1, :cond_3

    invoke-virtual {p0}, LNM0;->Y()LQg2;

    move-result-object v1

    invoke-interface {v0}, Lig2;->b()Ljava/util/Collection;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LtI0;

    sget-object v5, LRl2;->c:LRl2;

    invoke-virtual {v1, v4, v5}, LQg2;->i(LtI0;LRl2;)LtI0;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    new-instance v0, Lsx;

    iget-object v1, p0, LNM0;->d:Ljava/util/ArrayList;

    sget-object v4, LyR0;->e:LpR0;

    invoke-direct {v0, p0, v1, v3, v4}, Lsx;-><init>(Lo11;Ljava/util/List;Ljava/util/Collection;LV02;)V

    iput-object v0, p0, LNM0;->f:Lsx;

    :cond_3
    iget-object v0, p0, LNM0;->f:Lsx;

    if-eqz v0, :cond_4

    return-object v0

    :cond_4
    const/4 v0, 0x1

    invoke-static {v0}, LNM0;->R(I)V

    throw v2
.end method

.method public final p0()Z
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->p0()Z

    move-result v0

    return v0
.end method

.method public final r()Z
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, LAx;->r()Z

    move-result v0

    return v0
.end method

.method public final s0()LhK0;
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method public final v()LYw;
    .locals 1

    iget-object v0, p0, LNM0;->a:Lo11;

    invoke-interface {v0}, Ldx;->v()LYw;

    move-result-object v0

    return-object v0
.end method

.method public final x(LOg2;)LaZ0;
    .locals 1

    invoke-static {p0}, LGR;->d(LlM;)Ls11;

    move-result-object v0

    invoke-static {v0}, LIR;->i(Ls11;)V

    sget-object v0, LzI0;->a:LzI0;

    invoke-virtual {p0, p1, v0}, LNM0;->D(LOg2;LzI0;)LaZ0;

    move-result-object p1

    return-object p1
.end method
