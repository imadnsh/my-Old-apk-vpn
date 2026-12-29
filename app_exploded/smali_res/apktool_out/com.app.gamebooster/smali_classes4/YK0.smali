.class public final LYK0;
.super LlL0;
.source "SourceFile"


# static fields
.field public static final synthetic v:I


# instance fields
.field public final n:Ldx;

.field public final o:LnF1;

.field public final p:Z

.field public final q:LvR0;

.field public final r:LvR0;

.field public final s:LvR0;

.field public final t:LvR0;

.field public final u:LwR0;


# direct methods
.method public constructor <init>(LTs;Ldx;LnF1;ZLYK0;)V
    .locals 1

    const-string v0, "c"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jClass"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p5}, LlL0;-><init>(LTs;LYK0;)V

    iput-object p2, p0, LYK0;->n:Ldx;

    iput-object p3, p0, LYK0;->o:LnF1;

    iput-boolean p4, p0, LYK0;->p:Z

    iget-object p2, p1, LTs;->b:Ljava/lang/Object;

    check-cast p2, LsA0;

    iget-object p2, p2, LsA0;->a:LV02;

    new-instance p3, LVK0;

    invoke-direct {p3, p0, p1}, LVK0;-><init>(LYK0;LTs;)V

    move-object p4, p2

    check-cast p4, LyR0;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p5, LvR0;

    invoke-direct {p5, p4, p3}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p5, p0, LYK0;->q:LvR0;

    new-instance p3, LWK0;

    const/4 p4, 0x0

    invoke-direct {p3, p0, p4}, LWK0;-><init>(LYK0;I)V

    move-object p4, p2

    check-cast p4, LyR0;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p5, LvR0;

    invoke-direct {p5, p4, p3}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p5, p0, LYK0;->r:LvR0;

    new-instance p3, LVK0;

    invoke-direct {p3, p1, p0}, LVK0;-><init>(LTs;LYK0;)V

    move-object p4, p2

    check-cast p4, LyR0;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p5, LvR0;

    invoke-direct {p5, p4, p3}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p5, p0, LYK0;->s:LvR0;

    new-instance p3, LWK0;

    const/4 p4, 0x1

    invoke-direct {p3, p0, p4}, LWK0;-><init>(LYK0;I)V

    move-object p4, p2

    check-cast p4, LyR0;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p5, LvR0;

    invoke-direct {p5, p4, p3}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p5, p0, LYK0;->t:LvR0;

    new-instance p3, Ld2;

    const/16 p4, 0x8

    invoke-direct {p3, p4, p0, p1}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    check-cast p2, LyR0;

    invoke-virtual {p2, p3}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, LYK0;->u:LwR0;

    return-void
.end method

.method public static A(LAU1;LWe0;Ljava/util/AbstractCollection;)LAU1;
    .locals 2

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAU1;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, v0, LYe0;->C:LWe0;

    if-nez v1, :cond_1

    invoke-static {v0, p1}, LYK0;->D(LWe0;LWe0;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, LWe0;->m0()LVe0;

    move-result-object p0

    invoke-interface {p0}, LVe0;->s()LVe0;

    move-result-object p0

    invoke-interface {p0}, LVe0;->build()LWe0;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p0, LAU1;

    :cond_2
    :goto_0
    return-object p0
.end method

.method public static B(LAU1;)LAU1;
    .locals 5

    invoke-virtual {p0}, LYe0;->z()Ljava/util/List;

    move-result-object v0

    const-string v1, "getValueParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LMl2;

    const/4 v2, 0x0

    if-eqz v0, :cond_5

    move-object v3, v0

    check-cast v3, LQl2;

    invoke-virtual {v3}, LQl2;->getType()LtI0;

    move-result-object v3

    invoke-virtual {v3}, LtI0;->r0()Lig2;

    move-result-object v3

    invoke-interface {v3}, Lig2;->c()Lzx;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-static {v3}, LIR;->h(LlM;)LSc0;

    move-result-object v3

    invoke-virtual {v3}, LSc0;->d()Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    if-eqz v3, :cond_1

    invoke-virtual {v3}, LSc0;->g()LRc0;

    move-result-object v3

    goto :goto_1

    :cond_1
    move-object v3, v2

    :goto_1
    sget-object v4, LGZ1;->g:LRc0;

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_2

    :cond_2
    move-object v0, v2

    :goto_2
    if-nez v0, :cond_3

    goto :goto_3

    :cond_3
    invoke-interface {p0}, LWe0;->m0()LVe0;

    move-result-object v2

    invoke-virtual {p0}, LYe0;->z()Ljava/util/List;

    move-result-object p0

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x1

    invoke-static {v1, p0}, Ltz;->O0(ILjava/util/List;)Ljava/util/List;

    move-result-object p0

    invoke-interface {v2, p0}, LVe0;->b(Ljava/util/List;)LVe0;

    move-result-object p0

    check-cast v0, LQl2;

    invoke-virtual {v0}, LQl2;->getType()LtI0;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIg2;

    invoke-virtual {v0}, LIg2;->b()LtI0;

    move-result-object v0

    invoke-interface {p0, v0}, LVe0;->F(LtI0;)LVe0;

    move-result-object p0

    invoke-interface {p0}, LVe0;->build()LWe0;

    move-result-object p0

    check-cast p0, LAU1;

    if-eqz p0, :cond_4

    iput-boolean v1, p0, LYe0;->v:Z

    :cond_4
    return-object p0

    :cond_5
    :goto_3
    return-object v2
.end method

.method public static D(LWe0;LWe0;)Z
    .locals 3

    sget-object v0, LAj1;->c:LAj1;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, p0, v1}, LAj1;->n(Lkt;Lkt;Z)Lzj1;

    move-result-object v0

    invoke-virtual {v0}, Lzj1;->b()I

    move-result v0

    const-string v2, "getResult(...)"

    invoke-static {v0, v2}, LxM;->w(ILjava/lang/String;)V

    if-ne v0, v1, :cond_0

    invoke-static {p1, p0}, Lje0;->w(Lkt;Lkt;)Z

    move-result p0

    if-nez p0, :cond_0

    return v1

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static E(LAU1;LAU1;)Z
    .locals 2

    sget v0, LCr;->l:I

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "removeAt"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, La61;->y(Lkt;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, LdY1;->g:LZX1;

    iget-object v1, v1, LZX1;->e:Ljava/lang/String;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, LAU1;->T0()LAU1;

    move-result-object p1

    :cond_0
    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p1, p0}, LYK0;->D(LWe0;LWe0;)Z

    move-result p0

    return p0
.end method

.method public static F(Lzt1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LAU1;
    .locals 4

    invoke-static {p1}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p1

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    const/4 v0, 0x0

    if-eqz p2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LAU1;

    invoke-virtual {p2}, LYe0;->z()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    sget-object v1, LvI0;->a:LL81;

    iget-object v2, p2, LYe0;->h:LtI0;

    if-nez v2, :cond_2

    const/4 v1, 0x0

    goto :goto_0

    :cond_2
    invoke-interface {p0}, LBl2;->getType()LtI0;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LL81;->b(LtI0;LtI0;)Z

    move-result v1

    :goto_0
    if-eqz v1, :cond_3

    move-object v0, p2

    :cond_3
    :goto_1
    if-eqz v0, :cond_0

    :cond_4
    return-object v0
.end method

.method public static H(Lzt1;Lkotlin/jvm/functions/Function1;)LAU1;
    .locals 5

    invoke-interface {p0}, LlM;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LJC0;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAU1;

    invoke-virtual {v0}, LYe0;->z()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, v0, LYe0;->h:LtI0;

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    sget-object v3, LhI0;->e:Lo41;

    sget-object v3, LFZ1;->d:LSc0;

    invoke-static {v2, v3}, LhI0;->E(LtI0;LSc0;)Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    sget-object v2, LvI0;->a:LL81;

    invoke-virtual {v0}, LYe0;->z()Ljava/util/List;

    move-result-object v3

    const-string v4, "getValueParameters(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LMl2;

    check-cast v3, LQl2;

    invoke-virtual {v3}, LQl2;->getType()LtI0;

    move-result-object v3

    invoke-interface {p0}, LBl2;->getType()LtI0;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LL81;->a(LtI0;LtI0;)Z

    move-result v2

    if-eqz v2, :cond_4

    move-object v1, v0

    :cond_4
    :goto_0
    if-eqz v1, :cond_0

    :cond_5
    return-object v1
.end method

.method public static K(LAU1;LWe0;)Z
    .locals 4

    const/4 v0, 0x2

    invoke-static {p0, v0}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1}, LWe0;->a()LWe0;

    move-result-object v2

    const-string v3, "getOriginal(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v0}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0, p1}, LYK0;->D(LWe0;LWe0;)Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final C(Lzt1;Lkotlin/jvm/functions/Function1;)Z
    .locals 1

    invoke-static {p1}, LC90;->Q(Lzt1;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0, p1, p2}, LYK0;->G(Lzt1;Lkotlin/jvm/functions/Function1;)LAU1;

    move-result-object v0

    invoke-static {p1, p2}, LYK0;->H(Lzt1;Lkotlin/jvm/functions/Function1;)LAU1;

    move-result-object p2

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {p1}, LPl2;->H()Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    if-eqz p2, :cond_3

    invoke-virtual {p2}, LYe0;->k()LN01;

    move-result-object p1

    invoke-virtual {v0}, LYe0;->k()LN01;

    move-result-object p2

    if-ne p1, p2, :cond_3

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final G(Lzt1;Lkotlin/jvm/functions/Function1;)LAU1;
    .locals 4

    invoke-interface {p1}, Lzt1;->getGetter()LCt1;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0}, LpY0;->p(Lmt;)Lmt;

    move-result-object v0

    check-cast v0, LCt1;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_2

    invoke-static {v0}, LhI0;->A(LlM;)Z

    invoke-static {v0}, LIR;->k(Lmt;)Lmt;

    move-result-object v2

    sget-object v3, LHd;->n:LHd;

    invoke-static {v2, v3}, LIR;->b(Lmt;Lkotlin/jvm/functions/Function1;)Lmt;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    sget-object v3, LEr;->a:Ljava/lang/Object;

    invoke-static {v2}, LIR;->g(LlM;)LRc0;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo41;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Lo41;->b()Ljava/lang/String;

    move-result-object v1

    :cond_2
    :goto_1
    if-eqz v1, :cond_3

    iget-object v2, p0, LYK0;->n:Ldx;

    invoke-static {v2, v0}, LpY0;->u(Ldx;Lmt;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-static {p1, v1, p2}, LYK0;->F(Lzt1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LAU1;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LJC0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, p2}, LYK0;->F(Lzt1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LAU1;

    move-result-object p1

    return-object p1
.end method

.method public final I(Lo41;)Ljava/util/LinkedHashSet;
    .locals 4

    invoke-virtual {p0}, LYK0;->z()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LtI0;

    invoke-virtual {v2}, LtI0;->y()LaZ0;

    move-result-object v2

    sget-object v3, LT81;->e:LT81;

    invoke-interface {v2, p1, v3}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public final J(Lo41;)Ljava/util/Set;
    .locals 5

    invoke-virtual {p0}, LYK0;->z()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LtI0;

    invoke-virtual {v2}, LtI0;->y()LaZ0;

    move-result-object v2

    sget-object v3, LT81;->e:LT81;

    invoke-interface {v2, p1, v3}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lzt1;

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_0
    invoke-static {v3, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_1
    invoke-static {v1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method

.method public final L(LAU1;)Z
    .locals 10

    invoke-virtual {p1}, LmM;->getName()Lo41;

    move-result-object v0

    const-string v1, "getName(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v2

    const-string v3, "asString(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, LJC0;->a:LRc0;

    const-string v4, "get"

    const/4 v5, 0x0

    invoke-static {v2, v4, v5}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    const/4 v7, 0x0

    const-string v8, "is"

    const-string v9, "set"

    if-nez v6, :cond_2

    invoke-static {v2, v8, v5}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v2, v9, v5}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    invoke-static {v0, v9, v7, v2}, LHP;->M(Lo41;Ljava/lang/String;Ljava/lang/String;I)Lo41;

    move-result-object v4

    invoke-static {v0, v9, v8, v2}, LHP;->M(Lo41;Ljava/lang/String;Ljava/lang/String;I)Lo41;

    move-result-object v0

    filled-new-array {v4, v0}, [Lo41;

    move-result-object v0

    invoke-static {v0}, Lli;->u0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_1

    :cond_1
    sget-object v2, LEr;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_4

    sget-object v0, Ls00;->a:Ls00;

    goto :goto_1

    :cond_2
    :goto_0
    const/16 v2, 0xc

    invoke-static {v0, v4, v7, v2}, LHP;->M(Lo41;Ljava/lang/String;Ljava/lang/String;I)Lo41;

    move-result-object v2

    if-nez v2, :cond_3

    const/16 v2, 0x8

    invoke-static {v0, v8, v7, v2}, LHP;->M(Lo41;Ljava/lang/String;Ljava/lang/String;I)Lo41;

    move-result-object v2

    :cond_3
    invoke-static {v2}, LUv2;->T(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    :cond_4
    :goto_1
    check-cast v0, Ljava/lang/Iterable;

    instance-of v2, v0, Ljava/util/Collection;

    if-eqz v2, :cond_5

    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_3

    :cond_5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo41;

    invoke-virtual {p0, v2}, LYK0;->J(Lo41;)Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    instance-of v4, v2, Ljava/util/Collection;

    if-eqz v4, :cond_7

    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_7

    goto :goto_2

    :cond_7
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lzt1;

    new-instance v6, Ld2;

    const/16 v7, 0x9

    invoke-direct {v6, v7, p1, p0}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0, v4, v6}, LYK0;->C(Lzt1;Lkotlin/jvm/functions/Function1;)Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-interface {v4}, LPl2;->H()Z

    move-result v4

    if-nez v4, :cond_1a

    invoke-virtual {p1}, LmM;->getName()Lo41;

    move-result-object v4

    invoke-virtual {v4}, Lo41;->b()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, v9, v5}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-nez v4, :cond_8

    goto/16 :goto_8

    :cond_9
    :goto_3
    sget-object v0, LdY1;->a:Ljava/util/ArrayList;

    invoke-virtual {p1}, LmM;->getName()Lo41;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LdY1;->k:Ljava/util/LinkedHashMap;

    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo41;

    if-nez v0, :cond_a

    goto :goto_5

    :cond_a
    invoke-virtual {p0, v0}, LYK0;->I(Lo41;)Ljava/util/LinkedHashSet;

    move-result-object v2

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_b
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LAU1;

    const-string v7, "<this>"

    invoke-static {v6, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, LpY0;->p(Lmt;)Lmt;

    move-result-object v6

    if-eqz v6, :cond_b

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_c
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_d

    goto :goto_5

    :cond_d
    invoke-interface {p1}, LWe0;->m0()LVe0;

    move-result-object v2

    invoke-interface {v2, v0}, LVe0;->K(Lo41;)LVe0;

    invoke-interface {v2}, LVe0;->O()LVe0;

    invoke-interface {v2}, LVe0;->z()LVe0;

    invoke-interface {v2}, LVe0;->build()LWe0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v0, LAU1;

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_e

    goto :goto_5

    :cond_e
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LAU1;

    invoke-static {v3, v0}, LYK0;->E(LAU1;LAU1;)Z

    move-result v3

    if-eqz v3, :cond_f

    goto/16 :goto_8

    :cond_10
    :goto_5
    sget v0, LDr;->l:I

    invoke-virtual {p1}, LmM;->getName()Lo41;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LDr;->b(Lo41;)Z

    move-result v0

    if-nez v0, :cond_11

    goto :goto_7

    :cond_11
    invoke-virtual {p1}, LmM;->getName()Lo41;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LYK0;->I(Lo41;)Ljava/util/LinkedHashSet;

    move-result-object v0

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_12
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_13

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LAU1;

    invoke-static {v3}, LDr;->a(LWe0;)LWe0;

    move-result-object v3

    if-eqz v3, :cond_12

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_13
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_14

    goto :goto_7

    :cond_14
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_16

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LWe0;

    invoke-static {p1, v2}, LYK0;->K(LAU1;LWe0;)Z

    move-result v2

    if-eqz v2, :cond_15

    goto :goto_8

    :cond_16
    :goto_7
    invoke-static {p1}, LYK0;->B(LAU1;)LAU1;

    move-result-object v0

    if-nez v0, :cond_17

    goto :goto_9

    :cond_17
    invoke-virtual {p1}, LmM;->getName()Lo41;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LYK0;->I(Lo41;)Ljava/util/LinkedHashSet;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_18

    goto :goto_9

    :cond_18
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_19
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LAU1;

    invoke-interface {v1}, LWe0;->isSuspend()Z

    move-result v2

    if-eqz v2, :cond_19

    invoke-static {v0, v1}, LYK0;->D(LWe0;LWe0;)Z

    move-result v1

    if-eqz v1, :cond_19

    :cond_1a
    :goto_8
    return v5

    :cond_1b
    :goto_9
    const/4 p1, 0x1

    return p1
.end method

.method public final M(Lo41;LfU0;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "location"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LlL0;->b:LTs;

    iget-object p1, p1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object p1, p1, LsA0;->n:LyV0;

    const-string p2, "<this>"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "scopeOwner"

    iget-object p2, p0, LYK0;->n:Ldx;

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final N(Lo41;)Ljava/util/ArrayList;
    .locals 2

    iget-object v0, p0, LlL0;->e:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LsM;

    invoke-interface {v0, p1}, LsM;->f(Lo41;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LwF1;

    invoke-virtual {p0, v1}, LlL0;->t(LwF1;)LoA0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final O(Lo41;)Ljava/util/ArrayList;
    .locals 4

    invoke-virtual {p0, p1}, LYK0;->I(Lo41;)Ljava/util/LinkedHashSet;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LAU1;

    const-string v3, "<this>"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LpY0;->p(Lmt;)Lmt;

    move-result-object v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v2}, LDr;->a(LWe0;)LWe0;

    move-result-object v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    return-object v0
.end method

.method public final b(Lo41;LT81;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LYK0;->M(Lo41;LfU0;)V

    invoke-super {p0, p1, p2}, LlL0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LYK0;->M(Lo41;LfU0;)V

    invoke-super {p0, p1, p2}, LlL0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final e(Lo41;LfU0;)Lzx;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "location"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LYK0;->M(Lo41;LfU0;)V

    iget-object p2, p0, LlL0;->c:LlL0;

    check-cast p2, LYK0;

    if-eqz p2, :cond_0

    iget-object p2, p2, LYK0;->u:LwR0;

    if-eqz p2, :cond_0

    invoke-virtual {p2, p1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ldx;

    if-eqz p2, :cond_0

    return-object p2

    :cond_0
    iget-object p2, p0, LYK0;->u:LwR0;

    invoke-virtual {p2, p1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lzx;

    return-object p1
.end method

.method public final h(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;
    .locals 0

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LYK0;->r:LvR0;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Set;

    iget-object p2, p0, LYK0;->t:LvR0;

    invoke-virtual {p2}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map;

    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    invoke-static {p1, p2}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object p1

    return-object p1
.end method

.method public final i(LyR;LC10;)Ljava/util/Set;
    .locals 4

    const-string v0, "kindFilter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LYK0;->n:Ldx;

    invoke-interface {v0}, Lzx;->o()Lig2;

    move-result-object v1

    invoke-interface {v1}, Lig2;->b()Ljava/util/Collection;

    move-result-object v1

    const-string v2, "getSupertypes(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LtI0;

    invoke-virtual {v3}, LtI0;->y()LaZ0;

    move-result-object v3

    invoke-interface {v3}, LaZ0;->a()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3, v2}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, LlL0;->e:LvR0;

    invoke-virtual {v1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LsM;

    invoke-interface {v3}, LsM;->a()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    invoke-virtual {v2, v3}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LsM;

    invoke-interface {v1}, LsM;->c()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-virtual {v2, v1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p0, p1, p2}, LYK0;->h(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    iget-object p1, p0, LlL0;->b:LTs;

    iget-object p2, p1, LTs;->b:Ljava/lang/Object;

    check-cast p2, LsA0;

    iget-object p2, p2, LsA0;->x:Ly42;

    check-cast p2, LsC;

    invoke-virtual {p2, v0, p1}, LsC;->e(Ldx;LTs;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    return-object v2
.end method

.method public final j(Lo41;Ljava/util/ArrayList;)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "name"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v0, LYK0;->o:LnF1;

    invoke-virtual {v3}, LnF1;->g()Z

    move-result v3

    iget-object v4, v0, LYK0;->n:Ldx;

    iget-object v5, v0, LlL0;->b:LTs;

    if-eqz v3, :cond_3

    iget-object v3, v0, LlL0;->e:LvR0;

    invoke-virtual {v3}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LsM;

    invoke-interface {v6, v1}, LsM;->e(Lo41;)LzF1;

    move-result-object v6

    if-eqz v6, :cond_3

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LAU1;

    invoke-virtual {v7}, LYe0;->z()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_1

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {v3}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LsM;

    invoke-interface {v3, v1}, LsM;->e(Lo41;)LzF1;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v5, v3}, LY51;->M(LTs;LbA0;)LSK0;

    move-result-object v6

    iget-object v7, v5, LTs;->b:Ljava/lang/Object;

    check-cast v7, LsA0;

    invoke-virtual {v3}, LvF1;->c()Lo41;

    move-result-object v8

    iget-object v9, v7, LsA0;->j:LU81;

    invoke-virtual {v9, v3}, LU81;->m(LlA0;)LsK1;

    move-result-object v9

    const/4 v10, 0x1

    invoke-static {v4, v6, v8, v9, v10}, LoA0;->W0(LlM;LSK0;Lo41;LsK1;Z)LoA0;

    move-result-object v11

    sget-object v6, LSg2;->b:LSg2;

    const/4 v8, 0x0

    const/4 v9, 0x6

    const/4 v12, 0x0

    invoke-static {v6, v12, v8, v9}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v6

    iget-object v8, v5, LTs;->e:Ljava/lang/Object;

    check-cast v8, LjU;

    invoke-virtual {v3}, LzF1;->f()LMA0;

    move-result-object v3

    invoke-virtual {v8, v3, v6}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v17

    invoke-virtual {v0}, LYK0;->p()LhK0;

    move-result-object v13

    sget-object v3, LN01;->a:LZ81;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v18, LN01;->d:LN01;

    sget-object v19, LKR;->e:LJR;

    const/16 v20, 0x0

    const/4 v12, 0x0

    sget-object v14, Ls00;->a:Ls00;

    move-object v15, v14

    move-object/from16 v16, v14

    invoke-virtual/range {v11 .. v20}, LoA0;->V0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;Ljava/util/Map;)LAU1;

    iput v10, v11, LoA0;->E:I

    iget-object v3, v7, LsA0;->g:LeZ;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    :goto_1
    iget-object v3, v5, LTs;->b:Ljava/lang/Object;

    check-cast v3, LsA0;

    iget-object v3, v3, LsA0;->x:Ly42;

    check-cast v3, LsC;

    invoke-virtual {v3, v4, v1, v2, v5}, LsC;->b(Ldx;Lo41;Ljava/util/ArrayList;LTs;)V

    return-void
.end method

.method public final k()LsM;
    .locals 3

    new-instance v0, Lbx;

    iget-object v1, p0, LYK0;->o:LnF1;

    sget-object v2, LC10;->o:LC10;

    invoke-direct {v0, v1, v2}, Lbx;-><init>(LnF1;Lkotlin/jvm/functions/Function1;)V

    return-object v0
.end method

.method public final m(Ljava/util/LinkedHashSet;Lo41;)V
    .locals 12

    const-string v2, "name"

    invoke-static {p2, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p2}, LYK0;->I(Lo41;)Ljava/util/LinkedHashSet;

    move-result-object v2

    sget-object v3, LdY1;->a:Ljava/util/ArrayList;

    sget-object v3, LdY1;->j:Ljava/util/HashSet;

    invoke-virtual {v3, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    invoke-static {p2}, LDr;->b(Lo41;)Z

    move-result v3

    if-nez v3, :cond_5

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LWe0;

    invoke-interface {v4}, LWe0;->isSuspend()Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_2

    :cond_2
    :goto_0
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LAU1;

    invoke-virtual {p0, v5}, LYK0;->L(LAU1;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    const/4 v2, 0x0

    invoke-virtual {p0, p1, p2, v3, v2}, LYK0;->w(Ljava/util/LinkedHashSet;Lo41;Ljava/util/ArrayList;Z)V

    return-void

    :cond_5
    :goto_2
    sget v3, LyW1;->c:I

    invoke-static {}, LZI;->n()LyW1;

    move-result-object v9

    iget-object v3, p0, LlL0;->b:LTs;

    iget-object v3, v3, LTs;->b:Ljava/lang/Object;

    check-cast v3, LsA0;

    iget-object v3, v3, LsA0;->u:LK81;

    check-cast v3, LL81;

    iget-object v6, v3, LL81;->d:LAj1;

    sget-object v3, Ls00;->a:Ls00;

    iget-object v4, p0, LYK0;->n:Ldx;

    sget-object v5, LO10;->V8:LyV0;

    move-object v1, p2

    invoke-static/range {v1 .. v6}, LUv2;->g0(Lo41;Ljava/util/AbstractCollection;Ljava/util/Collection;Ldx;LO10;LAj1;)Ljava/util/LinkedHashSet;

    move-result-object v10

    move-object v11, v2

    new-instance v5, LV;

    const/4 v6, 0x0

    const/16 v7, 0x9

    const/4 v1, 0x1

    const-class v3, LYK0;

    const-string v4, "searchMethodsByNameWithoutBuiltinMagic"

    move-object v0, v5

    const-string v5, "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;"

    move-object v2, p0

    invoke-direct/range {v0 .. v7}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    move-object v4, p1

    move-object v2, p1

    move-object v1, p2

    move-object v5, v0

    move-object v3, v10

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, LYK0;->x(Lo41;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;Ljava/util/AbstractSet;Lkotlin/jvm/functions/Function1;)V

    move-object v8, v3

    new-instance v0, LV;

    const/16 v7, 0xa

    const/4 v1, 0x1

    const-class v3, LYK0;

    const-string v4, "searchMethodsInSupertypesWithoutBuiltinMagic"

    const-string v5, "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;"

    move-object v2, p0

    invoke-direct/range {v0 .. v7}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    move-object v1, p2

    move-object v5, v0

    move-object v0, v2

    move-object v3, v8

    move-object v4, v9

    move-object v2, p1

    invoke-virtual/range {v0 .. v5}, LYK0;->x(Lo41;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;Ljava/util/AbstractSet;Lkotlin/jvm/functions/Function1;)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_6
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LAU1;

    invoke-virtual {p0, v7}, LYK0;->L(LAU1;)Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    invoke-static {v4, v3}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v3

    const/4 v4, 0x1

    invoke-virtual {p0, p1, p2, v3, v4}, LYK0;->w(Ljava/util/LinkedHashSet;Lo41;Ljava/util/ArrayList;Z)V

    return-void
.end method

.method public final n(Lo41;Ljava/util/ArrayList;)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v3, p2

    const-string v2, "name"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LYK0;->o:LnF1;

    iget-object v2, v2, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Class;->isAnnotation()Z

    move-result v2

    const/4 v4, 0x0

    iget-object v5, v0, LlL0;->b:LTs;

    const/4 v6, 0x0

    if-eqz v2, :cond_1

    iget-object v2, v0, LlL0;->e:LvR0;

    invoke-virtual {v2}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LsM;

    invoke-interface {v2, v1}, LsM;->f(Lo41;)Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2}, Ltz;->k1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LwF1;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    sget-object v7, LN01;->a:LZ81;

    invoke-static {v5, v2}, LY51;->M(LTs;LbA0;)LSK0;

    move-result-object v9

    invoke-virtual {v2}, LvF1;->e()LO3;

    move-result-object v7

    invoke-static {v7}, LpY0;->K(LO3;)LJR;

    move-result-object v10

    invoke-virtual {v2}, LvF1;->c()Lo41;

    move-result-object v12

    iget-object v7, v5, LTs;->b:Ljava/lang/Object;

    check-cast v7, LsA0;

    iget-object v7, v7, LsA0;->j:LU81;

    invoke-virtual {v7, v2}, LU81;->m(LlA0;)LsK1;

    move-result-object v13

    const/4 v14, 0x0

    iget-object v8, v0, LYK0;->n:Ldx;

    const/4 v11, 0x0

    invoke-static/range {v8 .. v14}, LrA0;->P0(LlM;LSK0;LJR;ZLo41;LsK1;Z)LrA0;

    move-result-object v15

    sget-object v7, LW81;->c:LTd;

    invoke-static {v15, v7}, Lqh2;->v(Lzt1;LUd;)LCt1;

    move-result-object v7

    invoke-virtual {v15, v7, v6, v6, v6}, LBt1;->L0(LCt1;LIt1;Ly60;Ly60;)V

    const-string v8, "<this>"

    invoke-static {v5, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v8, v5, LTs;->d:Ljava/lang/Object;

    iget-object v9, v5, LTs;->b:Ljava/lang/Object;

    check-cast v9, LsA0;

    new-instance v10, LCK0;

    invoke-direct {v10, v5, v15, v2, v4}, LCK0;-><init>(LTs;LnM;LQA0;I)V

    new-instance v11, LTs;

    invoke-direct {v11, v9, v10, v8}, LTs;-><init>(LsA0;LGg2;Lkotlin/Lazy;)V

    invoke-static {v2, v11}, LlL0;->l(LwF1;LTs;)LtI0;

    move-result-object v16

    invoke-virtual {v0}, LYK0;->p()LhK0;

    move-result-object v18

    const/16 v19, 0x0

    sget-object v17, Ls00;->a:Ls00;

    move-object/from16 v20, v17

    invoke-virtual/range {v15 .. v20}, LBt1;->O0(LtI0;Ljava/util/List;LhK0;LhK0;Ljava/util/List;)V

    move-object/from16 v2, v16

    iput-object v2, v7, LCt1;->n:LtI0;

    invoke-virtual {v3, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_0
    invoke-virtual/range {p0 .. p1}, LYK0;->J(Lo41;)Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_2

    return-void

    :cond_2
    sget v7, LyW1;->c:I

    invoke-static {}, LZI;->n()LyW1;

    move-result-object v7

    invoke-static {}, LZI;->n()LyW1;

    move-result-object v8

    new-instance v9, LXK0;

    invoke-direct {v9, v0, v4}, LXK0;-><init>(LYK0;I)V

    invoke-virtual {v0, v2, v3, v7, v9}, LYK0;->y(Ljava/util/Set;Ljava/util/AbstractCollection;LyW1;Lkotlin/jvm/functions/Function1;)V

    invoke-static {v2, v7}, LlS1;->s0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v4

    new-instance v7, LXK0;

    const/4 v9, 0x1

    invoke-direct {v7, v0, v9}, LXK0;-><init>(LYK0;I)V

    invoke-virtual {v0, v4, v8, v6, v7}, LYK0;->y(Ljava/util/Set;Ljava/util/AbstractCollection;LyW1;Lkotlin/jvm/functions/Function1;)V

    invoke-static {v2, v8}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v2

    iget-object v4, v5, LTs;->b:Ljava/lang/Object;

    check-cast v4, LsA0;

    iget-object v5, v4, LsA0;->f:LO10;

    iget-object v4, v4, LsA0;->u:LK81;

    check-cast v4, LL81;

    iget-object v6, v4, LL81;->d:LAj1;

    iget-object v4, v0, LYK0;->n:Ldx;

    invoke-static/range {v1 .. v6}, LUv2;->g0(Lo41;Ljava/util/AbstractCollection;Ljava/util/Collection;Ldx;LO10;LAj1;)Ljava/util/LinkedHashSet;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    return-void
.end method

.method public final o(LyR;)Ljava/util/Set;
    .locals 2

    const-string v0, "kindFilter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LYK0;->o:LnF1;

    iget-object p1, p1, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Class;->isAnnotation()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LlL0;->a()Ljava/util/Set;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/util/LinkedHashSet;

    iget-object v0, p0, LlL0;->e:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LsM;

    invoke-interface {v0}, LsM;->d()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-direct {p1, v0}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    iget-object v0, p0, LYK0;->n:Ldx;

    invoke-interface {v0}, Lzx;->o()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->b()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "getSupertypes(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LtI0;

    invoke-virtual {v1}, LtI0;->y()LaZ0;

    move-result-object v1

    invoke-interface {v1}, LaZ0;->g()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1, p1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_1
    return-object p1
.end method

.method public final p()LhK0;
    .locals 2

    iget-object v0, p0, LYK0;->n:Ldx;

    if-eqz v0, :cond_0

    sget v1, LGR;->a:I

    invoke-interface {v0}, Ldx;->s0()LhK0;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    invoke-static {v0}, LGR;->a(I)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final q()LlM;
    .locals 1

    iget-object v0, p0, LYK0;->n:Ldx;

    return-object v0
.end method

.method public final r(LoA0;)Z
    .locals 1

    iget-object v0, p0, LYK0;->o:LnF1;

    iget-object v0, v0, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->isAnnotation()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p0, p1}, LYK0;->L(LAU1;)Z

    move-result p1

    return p1
.end method

.method public final s(LwF1;Ljava/util/ArrayList;LtI0;Ljava/util/List;)LkL0;
    .locals 1

    const-string v0, "method"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LlL0;->b:LTs;

    iget-object p1, p1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object p1, p1, LsA0;->e:Lbz2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    iget-object v0, p0, LYK0;->n:Ldx;

    if-eqz v0, :cond_1

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    if-eqz v0, :cond_0

    new-instance p1, LkL0;

    invoke-direct {p1, p3, p4, p2, v0}, LkL0;-><init>(LtI0;Ljava/util/List;Ljava/util/ArrayList;Ljava/util/List;)V

    return-object p1

    :cond_0
    const/4 p2, 0x3

    new-array p2, p2, [Ljava/lang/Object;

    const-string p3, "signatureErrors"

    const/4 p4, 0x0

    aput-object p3, p2, p4

    const-string p3, "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature"

    aput-object p3, p2, p1

    const-string p1, "<init>"

    const/4 p3, 0x2

    aput-object p1, p2, p3

    const-string p1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    const/4 p2, 0x3

    new-array p2, p2, [Ljava/lang/Object;

    const/4 p3, 0x0

    packed-switch p1, :pswitch_data_0

    const-string p1, "method"

    aput-object p1, p2, p3

    goto :goto_0

    :pswitch_0
    const-string p1, "signatureErrors"

    aput-object p1, p2, p3

    goto :goto_0

    :pswitch_1
    const-string p1, "descriptor"

    aput-object p1, p2, p3

    goto :goto_0

    :pswitch_2
    const-string p1, "typeParameters"

    aput-object p1, p2, p3

    goto :goto_0

    :pswitch_3
    const-string p1, "valueParameters"

    aput-object p1, p2, p3

    goto :goto_0

    :pswitch_4
    const-string p1, "returnType"

    aput-object p1, p2, p3

    goto :goto_0

    :pswitch_5
    const-string p1, "owner"

    aput-object p1, p2, p3

    :goto_0
    const/4 p1, 0x1

    const-string p3, "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1"

    aput-object p3, p2, p1

    const/4 p1, 0x2

    const-string p3, "resolvePropagatedSignature"

    aput-object p3, p2, p1

    const-string p1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Lazy Java member scope for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LYK0;->o:LnF1;

    invoke-virtual {v1}, LnF1;->c()LRc0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final v(Ljava/util/ArrayList;LeA0;ILwF1;LtI0;LtI0;)V
    .locals 12

    move-object/from16 v0, p4

    move-object/from16 v1, p5

    move-object/from16 v2, p6

    sget-object v4, LW81;->c:LTd;

    invoke-virtual {v0}, LvF1;->c()Lo41;

    move-result-object v5

    const/4 v3, 0x0

    if-eqz v1, :cond_7

    const/4 v6, 0x0

    invoke-static {v1, v6}, LUg2;->g(LtI0;Z)Llk2;

    move-result-object v1

    iget-object v7, v0, LwF1;->a:Ljava/lang/reflect/Method;

    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getDefaultValue()Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_4

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    sget-object v9, LcF1;->a:Ljava/util/List;

    const-class v9, Ljava/lang/Enum;

    invoke-virtual {v9, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v8

    if-eqz v8, :cond_0

    new-instance v8, LsF1;

    check-cast v7, Ljava/lang/Enum;

    invoke-direct {v8, v3, v7}, LsF1;-><init>(Lo41;Ljava/lang/Enum;)V

    goto :goto_0

    :cond_0
    instance-of v8, v7, Ljava/lang/annotation/Annotation;

    if-eqz v8, :cond_1

    new-instance v8, LfF1;

    check-cast v7, Ljava/lang/annotation/Annotation;

    invoke-direct {v8, v3, v7}, LfF1;-><init>(Lo41;Ljava/lang/annotation/Annotation;)V

    goto :goto_0

    :cond_1
    instance-of v8, v7, [Ljava/lang/Object;

    if-eqz v8, :cond_2

    new-instance v8, LgF1;

    check-cast v7, [Ljava/lang/Object;

    invoke-direct {v8, v3, v7}, LgF1;-><init>(Lo41;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    instance-of v8, v7, Ljava/lang/Class;

    if-eqz v8, :cond_3

    new-instance v8, LoF1;

    check-cast v7, Ljava/lang/Class;

    invoke-direct {v8, v3, v7}, LoF1;-><init>(Lo41;Ljava/lang/Class;)V

    goto :goto_0

    :cond_3
    new-instance v8, LuF1;

    invoke-direct {v8, v3, v7}, LuF1;-><init>(Lo41;Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    move-object v8, v3

    :goto_0
    if-eqz v8, :cond_5

    const/4 v7, 0x1

    goto :goto_1

    :cond_5
    move v7, v6

    :goto_1
    if-eqz v2, :cond_6

    invoke-static {v2, v6}, LUg2;->g(LtI0;Z)Llk2;

    move-result-object v3

    :cond_6
    move-object v10, v3

    iget-object v2, p0, LlL0;->b:LTs;

    iget-object v2, v2, LTs;->b:Ljava/lang/Object;

    check-cast v2, LsA0;

    iget-object v2, v2, LsA0;->j:LU81;

    invoke-virtual {v2, v0}, LU81;->m(LlA0;)LsK1;

    move-result-object v11

    new-instance v0, LMl2;

    const/4 v2, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move v3, p3

    move-object v6, v1

    move-object v1, p2

    invoke-direct/range {v0 .. v11}, LMl2;-><init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;)V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_7
    const/4 p1, 0x2

    invoke-static {p1}, LUg2;->a(I)V

    throw v3
.end method

.method public final w(Ljava/util/LinkedHashSet;Lo41;Ljava/util/ArrayList;Z)V
    .locals 7

    iget-object v0, p0, LlL0;->b:LTs;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v5, v0, LsA0;->f:LO10;

    iget-object v0, v0, LsA0;->u:LK81;

    check-cast v0, LL81;

    iget-object v6, v0, LL81;->d:LAj1;

    iget-object v4, p0, LYK0;->n:Ldx;

    move-object v3, p1

    move-object v1, p2

    move-object v2, p3

    invoke-static/range {v1 .. v6}, LUv2;->g0(Lo41;Ljava/util/AbstractCollection;Ljava/util/Collection;Ldx;LO10;LAj1;)Ljava/util/LinkedHashSet;

    move-result-object p1

    if-nez p4, :cond_0

    invoke-interface {v3, p1}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    return-void

    :cond_0
    invoke-static {p1, v3}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p2

    new-instance p3, Ljava/util/ArrayList;

    const/16 p4, 0xa

    invoke-static {p1, p4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p4

    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, LAU1;

    invoke-static {p4}, LpY0;->q(Lmt;)Lmt;

    move-result-object v0

    check-cast v0, LAU1;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p4, v0, p2}, LYK0;->A(LAU1;LWe0;Ljava/util/AbstractCollection;)LAU1;

    move-result-object p4

    :goto_1
    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-interface {v3, p3}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    return-void
.end method

.method public final x(Lo41;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;Ljava/util/AbstractSet;Lkotlin/jvm/functions/Function1;)V
    .locals 10

    invoke-interface {p3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAU1;

    invoke-static {v0}, LpY0;->p(Lmt;)Lmt;

    move-result-object v1

    check-cast v1, LAU1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    :cond_0
    move-object v1, v2

    goto :goto_1

    :cond_1
    invoke-static {v1}, LpY0;->o(LWe0;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v3}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v3

    invoke-interface {p5, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LAU1;

    invoke-interface {v4}, LWe0;->m0()LVe0;

    move-result-object v4

    invoke-interface {v4, p1}, LVe0;->K(Lo41;)LVe0;

    invoke-interface {v4}, LVe0;->O()LVe0;

    invoke-interface {v4}, LVe0;->z()LVe0;

    invoke-interface {v4}, LVe0;->build()LWe0;

    move-result-object v4

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v4, LAU1;

    invoke-static {v1, v4}, LYK0;->E(LAU1;LAU1;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-static {v4, v1, p2}, LYK0;->A(LAU1;LWe0;Ljava/util/AbstractCollection;)LAU1;

    move-result-object v1

    :goto_1
    invoke-static {p4, v1}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    invoke-static {v0}, LDr;->a(LWe0;)LWe0;

    move-result-object v1

    const-string v3, "getName(...)"

    if-nez v1, :cond_4

    :cond_3
    move-object v1, v2

    goto/16 :goto_6

    :cond_4
    move-object v4, v1

    check-cast v4, LmM;

    invoke-virtual {v4}, LmM;->getName()Lo41;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p5, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LAU1;

    invoke-static {v6, v1}, LYK0;->K(LAU1;LWe0;)Z

    move-result v6

    if-eqz v6, :cond_5

    goto :goto_2

    :cond_6
    move-object v5, v2

    :goto_2
    check-cast v5, LAU1;

    if-eqz v5, :cond_8

    invoke-interface {v5}, LWe0;->m0()LVe0;

    move-result-object v4

    invoke-interface {v1}, Lkt;->z()Ljava/util/List;

    move-result-object v6

    const-string v7, "getValueParameters(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/Iterable;

    new-instance v8, Ljava/util/ArrayList;

    const/16 v9, 0xa

    invoke-static {v6, v9}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LMl2;

    check-cast v9, LQl2;

    invoke-virtual {v9}, LQl2;->getType()LtI0;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    invoke-virtual {v5}, LYe0;->z()Ljava/util/List;

    move-result-object v5

    invoke-static {v5, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/util/Collection;

    invoke-static {v8, v5, v1}, Lbz0;->x(Ljava/util/ArrayList;Ljava/util/Collection;LWe0;)Ljava/util/ArrayList;

    move-result-object v5

    invoke-interface {v4, v5}, LVe0;->b(Ljava/util/List;)LVe0;

    invoke-interface {v4}, LVe0;->O()LVe0;

    invoke-interface {v4}, LVe0;->z()LVe0;

    invoke-interface {v4}, LVe0;->D()LVe0;

    invoke-interface {v4}, LVe0;->build()LWe0;

    move-result-object v4

    check-cast v4, LAU1;

    goto :goto_4

    :cond_8
    move-object v4, v2

    :goto_4
    if-eqz v4, :cond_3

    invoke-virtual {p0, v4}, LYK0;->L(LAU1;)Z

    move-result v5

    if-eqz v5, :cond_9

    goto :goto_5

    :cond_9
    move-object v4, v2

    :goto_5
    if-eqz v4, :cond_3

    invoke-static {v4, v1, p2}, LYK0;->A(LAU1;LWe0;Ljava/util/AbstractCollection;)LAU1;

    move-result-object v1

    :goto_6
    invoke-static {p4, v1}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    invoke-interface {v0}, LWe0;->isSuspend()Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_8

    :cond_a
    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v1

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p5, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LAU1;

    invoke-static {v3}, LYK0;->B(LAU1;)LAU1;

    move-result-object v3

    if-eqz v3, :cond_c

    invoke-static {v3, v0}, LYK0;->D(LWe0;LWe0;)Z

    move-result v4

    if-eqz v4, :cond_c

    goto :goto_7

    :cond_c
    move-object v3, v2

    :goto_7
    if-eqz v3, :cond_b

    move-object v2, v3

    :cond_d
    :goto_8
    invoke-static {p4, v2}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    goto/16 :goto_0

    :cond_e
    return-void
.end method

.method public final y(Ljava/util/Set;Ljava/util/AbstractCollection;LyW1;Lkotlin/jvm/functions/Function1;)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    invoke-interface/range {p1 .. p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lzt1;

    invoke-virtual {v0, v4, v2}, LYK0;->C(Lzt1;Lkotlin/jvm/functions/Function1;)Z

    move-result v5

    if-nez v5, :cond_1

    const/4 v6, 0x0

    goto/16 :goto_4

    :cond_1
    invoke-virtual {v0, v4, v2}, LYK0;->G(Lzt1;Lkotlin/jvm/functions/Function1;)LAU1;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v4}, LPl2;->H()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-static {v4, v2}, LYK0;->H(Lzt1;Lkotlin/jvm/functions/Function1;)LAU1;

    move-result-object v7

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    const/4 v7, 0x0

    :goto_0
    if-eqz v7, :cond_3

    invoke-virtual {v7}, LYe0;->k()LN01;

    invoke-virtual {v5}, LYe0;->k()LN01;

    :cond_3
    new-instance v8, LmA0;

    const-string v9, "ownerDescriptor"

    iget-object v10, v0, LYK0;->n:Ldx;

    invoke-static {v10, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v9, v10

    sget-object v10, LW81;->c:LTd;

    invoke-virtual {v5}, LYe0;->k()LN01;

    move-result-object v11

    invoke-virtual {v5}, LYe0;->getVisibility()LJR;

    move-result-object v12

    const/4 v13, 0x0

    if-eqz v7, :cond_4

    const/4 v14, 0x1

    goto :goto_1

    :cond_4
    move v14, v13

    :goto_1
    invoke-interface {v4}, LlM;->getName()Lo41;

    move-result-object v15

    move/from16 v16, v13

    move v13, v14

    move-object v14, v15

    invoke-virtual {v5}, LoM;->getSource()LIX1;

    move-result-object v15

    const/16 v18, 0x0

    const/16 v19, 0x0

    move/from16 v17, v16

    const/16 v16, 0x0

    move/from16 v20, v17

    const/16 v17, 0x1

    move/from16 v6, v20

    invoke-direct/range {v8 .. v19}, LrA0;-><init>(LlM;LUd;LN01;LJR;ZLo41;LIX1;Lzt1;IZLkotlin/Pair;)V

    iget-object v9, v5, LYe0;->h:LtI0;

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, LYK0;->p()LhK0;

    move-result-object v11

    const/4 v12, 0x0

    sget-object v10, Ls00;->a:Ls00;

    move-object v13, v10

    invoke-virtual/range {v8 .. v13}, LBt1;->O0(LtI0;Ljava/util/List;LhK0;LhK0;Ljava/util/List;)V

    invoke-virtual {v5}, LA;->getAnnotations()LUd;

    move-result-object v9

    invoke-virtual {v5}, LoM;->getSource()LIX1;

    move-result-object v10

    invoke-static {v8, v9, v6, v10}, Lqh2;->B(Lzt1;LUd;ZLIX1;)LCt1;

    move-result-object v6

    iput-object v5, v6, Lut1;->m:LWe0;

    invoke-virtual {v8}, LQl2;->getType()LtI0;

    move-result-object v5

    invoke-virtual {v6, v5}, LCt1;->K0(LtI0;)V

    if-eqz v7, :cond_6

    invoke-virtual {v7}, LYe0;->z()Ljava/util/List;

    move-result-object v5

    const-string v9, "getValueParameters(...)"

    invoke-static {v5, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v5}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LMl2;

    if-eqz v5, :cond_5

    invoke-virtual {v7}, LA;->getAnnotations()LUd;

    move-result-object v9

    check-cast v5, LA;

    invoke-virtual {v5}, LA;->getAnnotations()LUd;

    move-result-object v10

    invoke-virtual {v7}, LYe0;->getVisibility()LJR;

    move-result-object v12

    invoke-virtual {v7}, LoM;->getSource()LIX1;

    move-result-object v13

    const/4 v11, 0x0

    invoke-static/range {v8 .. v13}, Lqh2;->D(Lzt1;LUd;LUd;ZLJR;LIX1;)LIt1;

    move-result-object v5

    iput-object v7, v5, Lut1;->m:LWe0;

    :goto_2
    const/4 v7, 0x0

    goto :goto_3

    :cond_5
    new-instance v1, Ljava/lang/AssertionError;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "No parameter found for "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v1

    :cond_6
    const/4 v5, 0x0

    goto :goto_2

    :goto_3
    invoke-virtual {v8, v6, v5, v7, v7}, LBt1;->L0(LCt1;LIt1;Ly60;Ly60;)V

    move-object v6, v8

    :goto_4
    move-object/from16 v5, p2

    if-eqz v6, :cond_0

    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    if-eqz v1, :cond_7

    invoke-virtual {v1, v4}, LyW1;->add(Ljava/lang/Object;)Z

    :cond_7
    return-void
.end method

.method public final z()Ljava/util/Collection;
    .locals 3

    iget-boolean v0, p0, LYK0;->p:Z

    const-string v1, "getSupertypes(...)"

    iget-object v2, p0, LYK0;->n:Ldx;

    if-eqz v0, :cond_0

    invoke-interface {v2}, Lzx;->o()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->b()Ljava/util/Collection;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_0
    iget-object v0, p0, LlL0;->b:LTs;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->u:LK81;

    check-cast v0, LL81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "classDescriptor"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2}, Lzx;->o()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->b()Ljava/util/Collection;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
