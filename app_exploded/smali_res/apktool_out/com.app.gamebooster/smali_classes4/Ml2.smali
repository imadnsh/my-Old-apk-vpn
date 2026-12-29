.class public LMl2;
.super LQl2;
.source "SourceFile"

# interfaces
.implements Lsl1;
.implements LPl2;


# instance fields
.field public final g:I

.field public final h:Z

.field public final i:Z

.field public final j:Z

.field public final k:LtI0;

.field public final l:LMl2;


# direct methods
.method public constructor <init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;)V
    .locals 6

    const-string v0, "containingDeclaration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotations"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outType"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    move-object/from16 v5, p11

    invoke-static {v5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p4

    move-object v3, p5

    move-object v4, p6

    invoke-direct/range {v0 .. v5}, LQl2;-><init>(LlM;LUd;Lo41;LtI0;LIX1;)V

    iput p3, p0, LMl2;->g:I

    iput-boolean p7, p0, LMl2;->h:Z

    iput-boolean p8, p0, LMl2;->i:Z

    iput-boolean p9, p0, LMl2;->j:Z

    move-object/from16 v1, p10

    iput-object v1, p0, LMl2;->k:LtI0;

    if-nez p2, :cond_0

    move-object v1, p0

    goto :goto_0

    :cond_0
    move-object v1, p2

    :goto_0
    iput-object v1, p0, LMl2;->l:LMl2;

    return-void
.end method


# virtual methods
.method public final bridge synthetic G0()LnM;
    .locals 1

    invoke-virtual {p0}, LMl2;->K0()LMl2;

    move-result-object v0

    return-object v0
.end method

.method public final H()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public H0(LZe0;Lo41;I)LMl2;
    .locals 12

    new-instance v0, LMl2;

    invoke-virtual {p0}, LA;->getAnnotations()LUd;

    move-result-object v4

    const-string v1, "<get-annotations>(...)"

    invoke-static {v4, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LQl2;->getType()LtI0;

    move-result-object v6

    const-string v1, "getType(...)"

    invoke-static {v6, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LMl2;->I0()Z

    move-result v7

    iget-object v10, p0, LMl2;->k:LtI0;

    sget-object v11, LIX1;->j9:Ltd1;

    const/4 v2, 0x0

    iget-boolean v8, p0, LMl2;->i:Z

    iget-boolean v9, p0, LMl2;->j:Z

    move-object v1, p1

    move-object v5, p2

    move v3, p3

    invoke-direct/range {v0 .. v11}, LMl2;-><init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;)V

    return-object v0
.end method

.method public final I0()Z
    .locals 2

    iget-boolean v0, p0, LMl2;->h:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LMl2;->J0()Lkt;

    move-result-object v0

    check-cast v0, Lmt;

    invoke-interface {v0}, Lmt;->b()I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final J0()Lkt;
    .locals 2

    invoke-super {p0}, LoM;->f()LlM;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lkt;

    return-object v0
.end method

.method public final K0()LMl2;
    .locals 1

    iget-object v0, p0, LMl2;->l:LMl2;

    if-ne v0, p0, :cond_0

    return-object p0

    :cond_0
    invoke-virtual {v0}, LMl2;->K0()LMl2;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic a()Lkt;
    .locals 1

    .line 1
    invoke-virtual {p0}, LMl2;->K0()LMl2;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic a()LlM;
    .locals 1

    .line 2
    invoke-virtual {p0}, LMl2;->K0()LMl2;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic b0()LKD;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final c(LQg2;)LnM;
    .locals 1

    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LQg2;->a:LOg2;

    invoke-virtual {p1}, LOg2;->e()Z

    move-result p1

    if-eqz p1, :cond_0

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p1, p0, p2}, LpM;->f(LMl2;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic f()LlM;
    .locals 1

    invoke-virtual {p0}, LMl2;->J0()Lkt;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/util/Collection;
    .locals 4

    invoke-virtual {p0}, LMl2;->J0()Lkt;

    move-result-object v0

    invoke-interface {v0}, Lkt;->g()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "getOverriddenDescriptors(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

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

    check-cast v2, Lkt;

    invoke-interface {v2}, Lkt;->z()Ljava/util/List;

    move-result-object v2

    iget v3, p0, LMl2;->g:I

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMl2;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public final getVisibility()LJR;
    .locals 2

    sget-object v0, LKR;->f:LJR;

    const-string v1, "LOCAL"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
