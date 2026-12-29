.class public final LBR;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LDR;


# static fields
.field public static final c:LBR;

.field public static final d:LBR;

.field public static final e:LBR;


# instance fields
.field public final a:LER;

.field public final b:Lv42;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LHd;->p:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    sget-object v0, LHd;->r:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    sget-object v0, LHd;->s:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    sget-object v0, LHd;->t:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    sget-object v0, LHd;->u:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    sget-object v0, LHd;->v:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    sget-object v0, LHd;->w:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    move-result-object v0

    sput-object v0, LBR;->c:LBR;

    sget-object v0, LHd;->x:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    sget-object v0, LHd;->y:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    move-result-object v0

    sput-object v0, LBR;->d:LBR;

    sget-object v0, LHd;->z:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    move-result-object v0

    sput-object v0, LBR;->e:LBR;

    sget-object v0, LHd;->q:LHd;

    invoke-static {v0}, Lbv2;->P(Lkotlin/jvm/functions/Function1;)LBR;

    return-void
.end method

.method public constructor <init>(LER;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBR;->a:LER;

    new-instance p1, Li2;

    const/4 v0, 0x7

    invoke-direct {p1, p0, v0}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LBR;->b:Lv42;

    return-void
.end method

.method public static W(Ljava/lang/StringBuilder;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    const/16 v1, 0x20

    if-eqz v0, :cond_1

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result v0

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    return-void
.end method

.method public static i0(LtI0;)Z
    .locals 1

    invoke-static {p0}, LGa2;->V(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    instance-of v0, p0, Ljava/util/Collection;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIg2;

    invoke-virtual {v0}, LIg2;->c()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_2
    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_3
    :goto_1
    const/4 p0, 0x0

    return p0
.end method

.method public static final n(LBR;Lzt1;Ljava/lang/StringBuilder;)V
    .locals 7

    invoke-virtual {p0}, LBR;->r()Z

    move-result v0

    iget-object v1, p0, LBR;->a:LER;

    const-string v2, "getTypeParameters(...)"

    const/4 v3, 0x1

    if-nez v0, :cond_8

    iget-object v0, v1, LER;->g:Lwp;

    sget-object v4, LER;->Y:[LqF0;

    const/4 v5, 0x5

    aget-object v5, v4, v5

    invoke-virtual {v0, v1, v5}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v5, 0x0

    if-nez v0, :cond_7

    invoke-interface {p1}, Lkt;->f0()Ljava/util/List;

    move-result-object v0

    const-string v6, "getContextReceiverParameters(...)"

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0, p2}, LBR;->C(Ljava/util/List;Ljava/lang/StringBuilder;)V

    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object v0

    sget-object v6, LCR;->g:LCR;

    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, p2, p1, v0}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    invoke-interface {p1}, Lzt1;->e0()Ly60;

    move-result-object v0

    if-eqz v0, :cond_1

    sget-object v6, LPd;->b:LPd;

    invoke-virtual {p0, p2, v0, v6}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    :cond_1
    invoke-interface {p1}, Lzt1;->J()Ly60;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v6, LPd;->j:LPd;

    invoke-virtual {p0, p2, v0, v6}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    :cond_2
    iget-object v0, v1, LER;->H:Lwp;

    const/16 v6, 0x20

    aget-object v4, v4, v6

    invoke-virtual {v0, v1, v4}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lvt1;

    sget-object v1, Lvt1;->b:Lvt1;

    if-ne v0, v1, :cond_4

    invoke-interface {p1}, Lzt1;->getGetter()LCt1;

    move-result-object v0

    if-eqz v0, :cond_3

    sget-object v1, LPd;->e:LPd;

    invoke-virtual {p0, p2, v0, v1}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    :cond_3
    invoke-interface {p1}, Lzt1;->getSetter()LIt1;

    move-result-object v0

    if-eqz v0, :cond_4

    sget-object v1, LPd;->f:LPd;

    invoke-virtual {p0, p2, v0, v1}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    invoke-virtual {v0}, LIt1;->z()Ljava/util/List;

    move-result-object v0

    const-string v1, "getValueParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LMl2;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v1, LPd;->i:LPd;

    invoke-virtual {p0, p2, v0, v1}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    :cond_4
    :goto_0
    invoke-interface {p1}, LQY0;->getVisibility()LJR;

    move-result-object v0

    const-string v1, "getVisibility(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0, p2}, LBR;->g0(LJR;Ljava/lang/StringBuilder;)Z

    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object v0

    sget-object v1, LCR;->n:LCR;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, LPl2;->isConst()Z

    move-result v0

    if-eqz v0, :cond_5

    move v0, v3

    goto :goto_1

    :cond_5
    move v0, v5

    :goto_1
    const-string v1, "const"

    invoke-virtual {p0, p2, v0, v1}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LBR;->K(LQY0;Ljava/lang/StringBuilder;)V

    invoke-virtual {p0, p1, p2}, LBR;->M(Lmt;Ljava/lang/StringBuilder;)V

    invoke-virtual {p0, p1, p2}, LBR;->S(Lmt;Ljava/lang/StringBuilder;)V

    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object v0

    sget-object v1, LCR;->o:LCR;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p1}, LPl2;->g0()Z

    move-result v0

    if-eqz v0, :cond_6

    move v0, v3

    goto :goto_2

    :cond_6
    move v0, v5

    :goto_2
    const-string v1, "lateinit"

    invoke-virtual {p0, p2, v0, v1}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LBR;->J(Lmt;Ljava/lang/StringBuilder;)V

    :cond_7
    invoke-virtual {p0, p1, p2, v5}, LBR;->d0(LPl2;Ljava/lang/StringBuilder;Z)V

    invoke-interface {p1}, Lkt;->getTypeParameters()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0, p2, v3}, LBR;->c0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V

    invoke-virtual {p0, p1, p2}, LBR;->U(Lmt;Ljava/lang/StringBuilder;)V

    :cond_8
    invoke-virtual {p0, p1, p2, v3}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    const-string v0, ": "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, LBl2;->getType()LtI0;

    move-result-object v0

    const-string v1, "getType(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1, p2}, LBR;->V(Lmt;Ljava/lang/StringBuilder;)V

    invoke-virtual {p0, p1, p2}, LBR;->H(LPl2;Ljava/lang/StringBuilder;)V

    invoke-interface {p1}, Lkt;->getTypeParameters()Ljava/util/List;

    move-result-object p1

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LBR;->h0(Ljava/util/List;Ljava/lang/StringBuilder;)V

    return-void
.end method

.method public static v(LQY0;)LN01;
    .locals 3

    instance-of v0, p0, Ldx;

    if-eqz v0, :cond_1

    check-cast p0, Ldx;

    invoke-interface {p0}, Ldx;->b()Lmx;

    move-result-object p0

    sget-object v0, Lmx;->b:Lmx;

    if-ne p0, v0, :cond_0

    sget-object p0, LN01;->e:LN01;

    return-object p0

    :cond_0
    sget-object p0, LN01;->b:LN01;

    return-object p0

    :cond_1
    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v0

    instance-of v1, v0, Ldx;

    if-eqz v1, :cond_2

    check-cast v0, Ldx;

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_3

    sget-object p0, LN01;->b:LN01;

    return-object p0

    :cond_3
    instance-of v1, p0, Lmt;

    if-nez v1, :cond_4

    sget-object p0, LN01;->b:LN01;

    return-object p0

    :cond_4
    check-cast p0, Lmt;

    invoke-interface {p0}, Lmt;->g()Ljava/util/Collection;

    move-result-object v1

    const-string v2, "getOverriddenDescriptors(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5

    invoke-interface {v0}, Ldx;->k()LN01;

    move-result-object v1

    sget-object v2, LN01;->b:LN01;

    if-eq v1, v2, :cond_5

    sget-object p0, LN01;->d:LN01;

    return-object p0

    :cond_5
    invoke-interface {v0}, Ldx;->b()Lmx;

    move-result-object v0

    sget-object v1, Lmx;->b:Lmx;

    if-ne v0, v1, :cond_7

    invoke-interface {p0}, LQY0;->getVisibility()LJR;

    move-result-object v0

    sget-object v1, LKR;->a:LJR;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    invoke-interface {p0}, LQY0;->k()LN01;

    move-result-object p0

    sget-object v0, LN01;->e:LN01;

    if-ne p0, v0, :cond_6

    return-object v0

    :cond_6
    sget-object p0, LN01;->d:LN01;

    return-object p0

    :cond_7
    sget-object p0, LN01;->b:LN01;

    return-object p0
.end method

.method public static synthetic z(LBR;Ljava/lang/StringBuilder;Lrd;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    return-void
.end method


# virtual methods
.method public final A(LAx;Ljava/lang/StringBuilder;)V
    .locals 3

    invoke-interface {p1}, LAx;->i()Ljava/util/List;

    move-result-object v0

    const-string v1, "getDeclaredTypeParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lzx;->o()Lig2;

    move-result-object v1

    invoke-interface {v1}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v1

    const-string v2, "getParameters(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LBR;->u()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, LAx;->r()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result p1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-le p1, v2, :cond_0

    const-string p1, " /*captured type parameters: "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {v1, p1, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, LBR;->b0(Ljava/util/List;Ljava/lang/StringBuilder;)V

    const-string p1, "*/"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    return-void
.end method

.method public final B(LKD;)Ljava/lang/String;
    .locals 6

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->v:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x14

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1

    :cond_0
    instance-of v0, p1, Lki;

    if-eqz v0, :cond_3

    check-cast p1, Lki;

    iget-object p1, p1, LKD;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKD;

    invoke-virtual {p0, v1}, LBR;->B(LKD;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    const/4 v4, 0x0

    const/16 v5, 0x38

    const-string v1, ", "

    const-string v2, "{"

    const-string v3, "}"

    invoke-static/range {v0 .. v5}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_3
    instance-of v0, p1, LSd;

    if-eqz v0, :cond_4

    check-cast p1, LSd;

    iget-object p1, p1, LKD;->a:Ljava/lang/Object;

    check-cast p1, LId;

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, LBR;->x(LId;LPd;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "@"

    invoke-static {p1, v0}, Lx12;->R0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_4
    instance-of v0, p1, LjE0;

    if-eqz v0, :cond_8

    check-cast p1, LjE0;

    iget-object p1, p1, LKD;->a:Ljava/lang/Object;

    check-cast p1, LiE0;

    instance-of v0, p1, LgE0;

    const-string v1, "::class"

    if-eqz v0, :cond_5

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    check-cast p1, LgE0;

    iget-object p1, p1, LgE0;->a:LtI0;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_5
    instance-of v0, p1, LhE0;

    if-eqz v0, :cond_7

    check-cast p1, LhE0;

    iget-object v0, p1, LhE0;->a:Lnx;

    iget-object v0, v0, Lnx;->a:Lkx;

    invoke-virtual {v0}, Lkx;->a()LRc0;

    move-result-object v0

    iget-object v0, v0, LRc0;->a:LSc0;

    iget-object v0, v0, LSc0;->a:Ljava/lang/String;

    iget-object p1, p1, LhE0;->a:Lnx;

    iget p1, p1, Lnx;->b:I

    const/4 v2, 0x0

    :goto_1
    if-ge v2, p1, :cond_6

    const-string v3, "kotlin.Array<"

    const/16 v4, 0x3e

    invoke-static {v4, v3, v0}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_6
    invoke-static {v0, v1}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_7
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_8
    invoke-virtual {p1}, LKD;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final C(Ljava/util/List;Ljava/lang/StringBuilder;)V
    .locals 5

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "context("

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object v0, p1

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    add-int/lit8 v2, v1, 0x1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LhK0;

    sget-object v4, LPd;->g:LPd;

    invoke-virtual {p0, p2, v3, v4}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    invoke-virtual {v3}, LhK0;->getType()LtI0;

    move-result-object v3

    const-string v4, "getType(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v3}, LBR;->G(LtI0;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, LUv2;->H(Ljava/util/List;)I

    move-result v3

    if-ne v1, v3, :cond_0

    const-string v1, ") "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    const-string v1, ", "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    move v1, v2

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final D(Ljava/lang/StringBuilder;LKU1;)V
    .locals 6

    invoke-static {p0, p1, p2}, LBR;->z(LBR;Ljava/lang/StringBuilder;Lrd;)V

    invoke-static {p2}, Lpe0;->C(LtI0;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    instance-of v0, p2, LT10;

    iget-object v2, p0, LBR;->a:LER;

    if-eqz v0, :cond_1

    move-object v3, p2

    check-cast v3, LT10;

    iget-object v3, v3, LT10;->d:LW10;

    iget-boolean v3, v3, LW10;->b:Z

    if-eqz v3, :cond_1

    iget-object v3, v2, LER;->V:Lwp;

    sget-object v4, LER;->Y:[LqF0;

    const/16 v5, 0x2f

    aget-object v4, v4, v5

    invoke-virtual {v3, v2, v4}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_1

    sget-object v2, LX10;->a:LX10;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LT10;

    iget-object v0, v0, LT10;->d:LW10;

    iget-boolean v0, v0, LW10;->b:Z

    :cond_0
    invoke-virtual {p2}, LtI0;->r0()Lig2;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LV10;

    iget-object v0, v0, LV10;->b:[Ljava/lang/String;

    aget-object v0, v0, v1

    invoke-virtual {p0, v0}, LBR;->E(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_1
    if-eqz v0, :cond_2

    iget-object v0, v2, LER;->X:Lwp;

    sget-object v1, LER;->Y:[LqF0;

    const/16 v3, 0x31

    aget-object v1, v1, v3

    invoke-virtual {v0, v2, v1}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    move-object v0, p2

    check-cast v0, LT10;

    iget-object v0, v0, LT10;->h:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_2
    invoke-virtual {p2}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_0
    invoke-virtual {p2}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0, v0}, LBR;->Y(Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_3
    invoke-virtual {p2}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-virtual {p2}, LtI0;->r0()Lig2;

    move-result-object v2

    invoke-interface {v2}, Lig2;->c()Lzx;

    move-result-object v2

    instance-of v3, v2, LAx;

    if-eqz v3, :cond_4

    check-cast v2, LAx;

    goto :goto_1

    :cond_4
    const/4 v2, 0x0

    :goto_1
    invoke-static {p2, v2, v1}, LGa2;->h(LKU1;LAx;I)LjU;

    move-result-object v1

    if-nez v1, :cond_5

    invoke-virtual {p0, v0}, LBR;->Z(Lig2;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0, v0}, LBR;->Y(Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_5
    invoke-virtual {p0, p1, v1}, LBR;->T(Ljava/lang/StringBuilder;LjU;)V

    :goto_2
    invoke-virtual {p2}, LtI0;->t0()Z

    move-result v0

    if-eqz v0, :cond_6

    const-string v0, "?"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_6
    instance-of p2, p2, LzQ;

    if-eqz p2, :cond_7

    const-string p2, " & Any"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_7
    return-void
.end method

.method public final E(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, LBR;->s()LZG1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const-string v0, "<font color=red><b>"

    const-string v1, "</b></font>"

    invoke-static {v0, p1, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    return-object p1
.end method

.method public final F(Ljava/lang/String;Ljava/lang/String;LhI0;)Ljava/lang/String;
    .locals 5

    const-string v0, "lowerRendered"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "upperRendered"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, p2}, Lpe0;->a0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    const-string v1, "("

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    invoke-static {p2, v1, p3}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p2

    if-eqz p2, :cond_0

    const-string p2, ")!"

    invoke-static {v1, p1, p2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const-string p2, "!"

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-virtual {p0}, LBR;->p()LCx;

    move-result-object v0

    sget-object v2, LFZ1;->C:LRc0;

    invoke-virtual {p3, v2}, LhI0;->j(LRc0;)Ldx;

    move-result-object v2

    invoke-interface {v0, v2, p0}, LCx;->a(Lzx;LBR;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "Collection"

    invoke-static {v0, v2}, Lx12;->g1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "Mutable"

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "(Mutable)"

    invoke-virtual {v0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {p1, v2, p2, v0, v3}, Lpe0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    return-object v2

    :cond_2
    const-string v2, "MutableMap.MutableEntry"

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "Map.Entry"

    invoke-virtual {v0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "(Mutable)Map.(Mutable)Entry"

    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v2, p2, v3, v0}, Lpe0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    return-object v0

    :cond_3
    invoke-virtual {p0}, LBR;->p()LCx;

    move-result-object v0

    const-string v2, "Array"

    invoke-virtual {p3, v2}, LhI0;->k(Ljava/lang/String;)Ldx;

    move-result-object p3

    invoke-interface {v0, p3, p0}, LCx;->a(Lzx;LBR;)Ljava/lang/String;

    move-result-object p3

    invoke-static {p3, v2}, Lx12;->g1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    const-string v0, "Array<"

    invoke-virtual {p0, v0}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "Array<out "

    invoke-virtual {p0, v2}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "Array<(out) "

    invoke-virtual {p0, v3}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p3, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-static {p1, v0, p2, v2, p3}, Lpe0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    if-eqz p3, :cond_4

    return-object p3

    :cond_4
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".."

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x29

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final G(LtI0;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p0, p1}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, LBR;->i0(LtI0;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p1}, LUg2;->e(LtI0;)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    instance-of p1, p1, LzQ;

    if-eqz p1, :cond_2

    :cond_1
    const-string p1, "("

    const/16 v1, 0x29

    invoke-static {v1, p1, v0}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    return-object v0
.end method

.method public final H(LPl2;Ljava/lang/StringBuilder;)V
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->u:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x13

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, LPl2;->b0()LKD;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, LBR;->B(LKD;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string v0, " = "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    return-void
.end method

.method public final I(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    invoke-virtual {p0}, LBR;->s()LZG1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->W:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x30

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "<b>"

    const-string v1, "</b>"

    invoke-static {v0, p1, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    :goto_0
    return-object p1
.end method

.method public final J(Lmt;Ljava/lang/StringBuilder;)V
    .locals 2

    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object v0

    sget-object v1, LCR;->i:LCR;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, LBR;->u()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Lmt;->b()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_5

    const-string v0, "/*"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Lmt;->b()I

    move-result p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_4

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    const/4 v0, 0x3

    if-eq p1, v0, :cond_2

    const/4 v0, 0x4

    if-ne p1, v0, :cond_1

    const-string p1, "SYNTHESIZED"

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    throw p1

    :cond_2
    const-string p1, "DELEGATION"

    goto :goto_0

    :cond_3
    const-string p1, "FAKE_OVERRIDE"

    goto :goto_0

    :cond_4
    const-string p1, "DECLARATION"

    :goto_0
    invoke-static {p1}, LHP;->T(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "*/ "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_5
    :goto_1
    return-void
.end method

.method public final K(LQY0;Ljava/lang/StringBuilder;)V
    .locals 4

    invoke-interface {p1}, LQY0;->isExternal()Z

    move-result v0

    const-string v1, "external"

    invoke-virtual {p0, p2, v0, v1}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object v0

    sget-object v1, LCR;->l:LCR;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    invoke-interface {p1}, LQY0;->Z()Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    const-string v3, "expect"

    invoke-virtual {p0, p2, v0, v3}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object v0

    sget-object v3, LCR;->m:LCR;

    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, LQY0;->P()Z

    move-result p1

    if-eqz p1, :cond_1

    move v1, v2

    :cond_1
    const-string p1, "actual"

    invoke-virtual {p0, p2, v1, p1}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    return-void
.end method

.method public final L(LN01;Ljava/lang/StringBuilder;LN01;)V
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->p:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0xe

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    if-ne p1, p3, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object p3

    sget-object v0, LCR;->e:LCR;

    invoke-interface {p3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LHP;->T(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p2, p3, p1}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    return-void
.end method

.method public final M(Lmt;Ljava/lang/StringBuilder;)V
    .locals 4

    invoke-static {p1}, LGR;->r(LlM;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, LQY0;->k()LN01;

    move-result-object v0

    sget-object v1, LN01;->b:LN01;

    if-eq v0, v1, :cond_1

    :cond_0
    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->B:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x1a

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lxj1;

    sget-object v1, Lxj1;->a:Lxj1;

    if-ne v0, v1, :cond_2

    invoke-interface {p1}, LQY0;->k()LN01;

    move-result-object v0

    sget-object v1, LN01;->d:LN01;

    if-ne v0, v1, :cond_2

    invoke-interface {p1}, Lmt;->g()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    return-void

    :cond_2
    invoke-interface {p1}, LQY0;->k()LN01;

    move-result-object v0

    const-string v1, "getModality(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LBR;->v(LQY0;)LN01;

    move-result-object p1

    invoke-virtual {p0, v0, p2, p1}, LBR;->L(LN01;Ljava/lang/StringBuilder;LN01;)V

    return-void
.end method

.method public final N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V
    .locals 0

    if-eqz p2, :cond_0

    invoke-virtual {p0, p3}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    return-void
.end method

.method public final O(Lo41;Z)Ljava/lang/String;
    .locals 4

    invoke-static {p1}, Lpe0;->N(Lo41;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->W:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x30

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LBR;->s()LZG1;

    move-result-object v0

    sget-object v1, LZG1;->b:LXG1;

    if-ne v0, v1, :cond_0

    if-eqz p2, :cond_0

    const-string p2, "<b>"

    const-string v0, "</b>"

    invoke-static {p2, p1, v0}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_0
    return-object p1
.end method

.method public final P(LlM;Ljava/lang/StringBuilder;Z)V
    .locals 1

    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object p1

    const-string v0, "getName(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p3}, LBR;->O(Lo41;Z)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method public final Q(Ljava/lang/StringBuilder;LtI0;)V
    .locals 8

    invoke-virtual {p2}, LtI0;->v0()Llk2;

    move-result-object v0

    instance-of v1, v0, Lr;

    if-eqz v1, :cond_0

    check-cast v0, Lr;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_5

    iget-object p2, v0, Lr;->c:LKU1;

    iget-object v0, v0, Lr;->b:LKU1;

    iget-object v1, p0, LBR;->a:LER;

    iget-object v2, v1, LER;->R:Lwp;

    sget-object v3, LER;->Y:[LqF0;

    const/16 v4, 0x2a

    aget-object v4, v3, v4

    invoke-virtual {v2, v1, v4}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const-string v4, "</i></font>"

    const-string v5, " */"

    const-string v6, " /* "

    const-string v7, "<font color=\"808080\"><i>"

    if-eqz v2, :cond_2

    invoke-virtual {p0, p1, v0}, LBR;->R(Ljava/lang/StringBuilder;LtI0;)V

    iget-object v0, v1, LER;->S:Lwp;

    const/16 v2, 0x2b

    aget-object v2, v3, v2

    invoke-virtual {v0, v1, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, LBR;->s()LZG1;

    move-result-object v0

    sget-object v1, LZG1;->b:LXG1;

    if-ne v0, v1, :cond_1

    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "from: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1, p2}, LBR;->R(Ljava/lang/StringBuilder;LtI0;)V

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LBR;->s()LZG1;

    move-result-object p2

    if-ne p2, v1, :cond_4

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void

    :cond_2
    invoke-virtual {p0, p1, p2}, LBR;->R(Ljava/lang/StringBuilder;LtI0;)V

    iget-object p2, v1, LER;->Q:Lwp;

    const/16 v2, 0x29

    aget-object v2, v3, v2

    invoke-virtual {p2, v1, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-virtual {p0}, LBR;->s()LZG1;

    move-result-object p2

    sget-object v1, LZG1;->b:LXG1;

    if-ne p2, v1, :cond_3

    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "= "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1, v0}, LBR;->R(Ljava/lang/StringBuilder;LtI0;)V

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LBR;->s()LZG1;

    move-result-object p2

    if-ne p2, v1, :cond_4

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4
    return-void

    :cond_5
    invoke-virtual {p0, p1, p2}, LBR;->R(Ljava/lang/StringBuilder;LtI0;)V

    return-void
.end method

.method public final R(Ljava/lang/StringBuilder;LtI0;)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v3, v0, LBR;->a:LER;

    instance-of v4, v2, LRM0;

    if-eqz v4, :cond_1

    invoke-virtual {v3}, LER;->n()Z

    move-result v4

    if-eqz v4, :cond_1

    move-object v4, v2

    check-cast v4, LRM0;

    iget-object v4, v4, LRM0;->d:LvR0;

    iget-object v5, v4, LuR0;->c:Ljava/lang/Object;

    sget-object v6, LxR0;->a:LxR0;

    if-eq v5, v6, :cond_0

    iget-object v4, v4, LuR0;->c:Ljava/lang/Object;

    sget-object v5, LxR0;->b:LxR0;

    if-eq v4, v5, :cond_0

    goto :goto_0

    :cond_0
    const-string v2, "<Not computed yet>"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void

    :cond_1
    :goto_0
    invoke-virtual {v2}, LtI0;->v0()Llk2;

    move-result-object v2

    instance-of v4, v2, LW80;

    if-eqz v4, :cond_2

    check-cast v2, LW80;

    invoke-virtual {v2, v0, v0}, LW80;->A0(LBR;LBR;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void

    :cond_2
    instance-of v4, v2, LKU1;

    if-eqz v4, :cond_21

    check-cast v2, LKU1;

    sget-object v4, LUg2;->b:LT10;

    invoke-virtual {v2, v4}, LtI0;->equals(Ljava/lang/Object;)Z

    move-result v4

    const-string v5, "???"

    if-nez v4, :cond_20

    invoke-virtual {v2}, LtI0;->r0()Lig2;

    move-result-object v4

    sget-object v6, LUg2;->a:LT10;

    iget-object v6, v6, LT10;->b:Lig2;

    if-ne v4, v6, :cond_3

    goto/16 :goto_c

    :cond_3
    invoke-virtual {v2}, LtI0;->r0()Lig2;

    move-result-object v4

    instance-of v6, v4, LV10;

    const/4 v7, 0x0

    if-eqz v6, :cond_5

    check-cast v4, LV10;

    iget-object v4, v4, LV10;->a:LW10;

    sget-object v6, LW10;->j:LW10;

    if-ne v4, v6, :cond_5

    iget-object v4, v3, LER;->t:Lwp;

    sget-object v6, LER;->Y:[LqF0;

    const/16 v8, 0x12

    aget-object v6, v6, v8

    invoke-virtual {v4, v3, v6}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v2}, LtI0;->r0()Lig2;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LV10;

    iget-object v2, v2, LV10;->b:[Ljava/lang/String;

    aget-object v2, v2, v7

    invoke-virtual {v0, v2}, LBR;->E(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void

    :cond_4
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void

    :cond_5
    invoke-static {v2}, Lpe0;->C(LtI0;)Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-virtual {v0, v1, v2}, LBR;->D(Ljava/lang/StringBuilder;LKU1;)V

    return-void

    :cond_6
    invoke-static {v2}, LBR;->i0(LtI0;)Z

    move-result v4

    if-eqz v4, :cond_1f

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    iget-object v6, v0, LBR;->b:Lv42;

    invoke-virtual {v6}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LBR;

    invoke-static {v6, v1, v2}, LBR;->z(LBR;Ljava/lang/StringBuilder;Lrd;)V

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v6

    const/4 v8, 0x1

    if-eq v6, v4, :cond_7

    move v6, v8

    goto :goto_1

    :cond_7
    move v6, v7

    :goto_1
    invoke-static {v2}, LGa2;->Q(LtI0;)LtI0;

    move-result-object v9

    invoke-static {v2}, LGa2;->G(LtI0;)Ljava/util/List;

    move-result-object v10

    invoke-static {v2}, LGa2;->Z(LtI0;)Z

    move-result v11

    invoke-virtual {v2}, LtI0;->t0()Z

    move-result v12

    if-nez v12, :cond_9

    if-eqz v6, :cond_8

    if-eqz v9, :cond_8

    goto :goto_2

    :cond_8
    move v13, v7

    goto :goto_3

    :cond_9
    :goto_2
    move v13, v8

    :goto_3
    const-string v14, "("

    if-eqz v13, :cond_c

    if-eqz v11, :cond_a

    const/16 v6, 0x28

    invoke-virtual {v1, v4, v6}, Ljava/lang/StringBuilder;->insert(IC)Ljava/lang/StringBuilder;

    goto :goto_4

    :cond_a
    if-eqz v6, :cond_b

    invoke-static {v1}, Lx12;->L0(Ljava/lang/CharSequence;)C

    move-result v4

    invoke-static {v4}, Lbz0;->M(C)Z

    invoke-static {v1}, Lx12;->E0(Ljava/lang/CharSequence;)I

    move-result v4

    sub-int/2addr v4, v8

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result v4

    const/16 v6, 0x29

    if-eq v4, v6, :cond_b

    invoke-static {v1}, Lx12;->E0(Ljava/lang/CharSequence;)I

    move-result v4

    const-string v6, "()"

    invoke-virtual {v1, v4, v6}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    :cond_b
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_c
    :goto_4
    const-string v4, "suspend"

    invoke-virtual {v0, v1, v11, v4}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    move-object v4, v10

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    const-string v6, ") "

    const-string v11, ", "

    if-nez v4, :cond_e

    const-string v4, "context("

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v10}, LUv2;->H(Ljava/util/List;)I

    move-result v4

    invoke-interface {v10, v7, v4}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_d

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LtI0;

    invoke-virtual {v0, v1, v15}, LBR;->Q(Ljava/lang/StringBuilder;LtI0;)V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_5

    :cond_d
    invoke-static {v10}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LtI0;

    invoke-virtual {v0, v1, v4}, LBR;->Q(Ljava/lang/StringBuilder;LtI0;)V

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_e
    const-string v4, ")"

    if-eqz v9, :cond_15

    invoke-static {v9}, LBR;->i0(LtI0;)Z

    move-result v10

    if-eqz v10, :cond_f

    invoke-virtual {v9}, LtI0;->t0()Z

    move-result v10

    if-eqz v10, :cond_12

    :cond_f
    invoke-static {v9}, LGa2;->Z(LtI0;)Z

    move-result v10

    if-nez v10, :cond_12

    invoke-virtual {v9}, LtI0;->getAnnotations()LUd;

    move-result-object v10

    invoke-interface {v10}, LUd;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_10

    goto :goto_6

    :cond_10
    instance-of v10, v9, LzQ;

    if-eqz v10, :cond_11

    goto :goto_6

    :cond_11
    move v10, v7

    goto :goto_7

    :cond_12
    :goto_6
    move v10, v8

    :goto_7
    if-eqz v10, :cond_13

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_13
    invoke-virtual {v0, v1, v9}, LBR;->Q(Ljava/lang/StringBuilder;LtI0;)V

    if-eqz v10, :cond_14

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_14
    const-string v9, "."

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_15
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, LGa2;->V(LtI0;)Z

    move-result v9

    const-string v10, "getType(...)"

    if-eqz v9, :cond_16

    invoke-virtual {v2}, LtI0;->getAnnotations()LUd;

    move-result-object v9

    sget-object v14, LFZ1;->p:LRc0;

    invoke-interface {v9, v14}, LUd;->Q(LRc0;)LId;

    move-result-object v9

    if-eqz v9, :cond_16

    invoke-virtual {v2}, LtI0;->l0()Ljava/util/List;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v9

    if-gt v9, v8, :cond_16

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_a

    :cond_16
    invoke-static {v2}, LGa2;->T(LtI0;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move v9, v7

    :goto_8
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_1a

    add-int/lit8 v14, v9, 0x1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LIg2;

    if-lez v9, :cond_17

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_17
    iget-object v9, v3, LER;->U:Lwp;

    sget-object v16, LER;->Y:[LqF0;

    const/16 v17, 0x2d

    aget-object v8, v16, v17

    invoke-virtual {v9, v3, v8}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_18

    invoke-virtual {v15}, LIg2;->b()LtI0;

    move-result-object v8

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, LGa2;->C(LtI0;)Lo41;

    move-result-object v8

    goto :goto_9

    :cond_18
    const/4 v8, 0x0

    :goto_9
    if-eqz v8, :cond_19

    invoke-virtual {v0, v8, v7}, LBR;->O(Lo41;Z)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, ": "

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_19
    const-string v8, "typeProjection"

    invoke-static {v15, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v17, Ljava/lang/StringBuilder;

    invoke-direct/range {v17 .. v17}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v15}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    move-object/from16 v16, v8

    check-cast v16, Ljava/lang/Iterable;

    new-instance v8, LAR;

    const/4 v9, 0x0

    invoke-direct {v8, v0, v9}, LAR;-><init>(LBR;I)V

    const/16 v22, 0x3c

    const-string v18, ", "

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v21, v8

    invoke-static/range {v16 .. v22}, Ltz;->W0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual/range {v17 .. v17}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move v9, v14

    const/4 v8, 0x1

    goto :goto_8

    :cond_1a
    :goto_a
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, LBR;->s()LZG1;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eqz v3, :cond_1c

    const/4 v5, 0x1

    if-ne v3, v5, :cond_1b

    const-string v3, "&rarr;"

    goto :goto_b

    :cond_1b
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_1c
    const-string v3, "->"

    invoke-virtual {v0, v3}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :goto_b
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, LGa2;->V(LtI0;)Z

    invoke-virtual {v2}, LtI0;->l0()Ljava/util/List;

    move-result-object v2

    invoke-static {v2}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LIg2;

    invoke-virtual {v2}, LIg2;->b()LtI0;

    move-result-object v2

    invoke-static {v2, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LBR;->Q(Ljava/lang/StringBuilder;LtI0;)V

    if-eqz v13, :cond_1d

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1d
    if-eqz v12, :cond_1e

    const-string v2, "?"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1e
    return-void

    :cond_1f
    invoke-virtual {v0, v1, v2}, LBR;->D(Ljava/lang/StringBuilder;LKU1;)V

    return-void

    :cond_20
    :goto_c
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void

    :cond_21
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1
.end method

.method public final S(Lmt;Ljava/lang/StringBuilder;)V
    .locals 4

    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object v0

    sget-object v1, LCR;->f:LCR;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lmt;->g()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->B:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x1a

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lxj1;

    sget-object v1, Lxj1;->b:Lxj1;

    if-eq v0, v1, :cond_1

    const/4 v0, 0x1

    const-string v1, "override"

    invoke-virtual {p0, p2, v0, v1}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-virtual {p0}, LBR;->u()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "/*"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Lmt;->g()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "*/ "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    :goto_0
    return-void
.end method

.method public final T(Ljava/lang/StringBuilder;LjU;)V
    .locals 2

    iget-object v0, p2, LjU;->d:Ljava/lang/Object;

    check-cast v0, LjU;

    iget-object v1, p2, LjU;->b:Ljava/lang/Object;

    check-cast v1, LAx;

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, v0}, LBR;->T(Ljava/lang/StringBuilder;LjU;)V

    const/16 v0, 0x2e

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-interface {v1}, LlM;->getName()Lo41;

    move-result-object v0

    const-string v1, "getName(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LBR;->O(Lo41;Z)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_0
    invoke-interface {v1}, Lzx;->o()Lig2;

    move-result-object v0

    const-string v1, "getTypeConstructor(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LBR;->Z(Lig2;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_0
    iget-object p2, p2, LjU;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/List;

    invoke-virtual {p0, p2}, LBR;->Y(Ljava/util/List;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method public final U(Lmt;Ljava/lang/StringBuilder;)V
    .locals 1

    invoke-interface {p1}, Lkt;->I()LhK0;

    move-result-object p1

    if-eqz p1, :cond_0

    sget-object v0, LPd;->g:LPd;

    invoke-virtual {p0, p2, p1, v0}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    invoke-virtual {p1}, LhK0;->getType()LtI0;

    move-result-object p1

    const-string v0, "getType(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LBR;->G(LtI0;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    return-void
.end method

.method public final V(Lmt;Ljava/lang/StringBuilder;)V
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->F:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x1e

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lkt;->I()LhK0;

    move-result-object p1

    if-eqz p1, :cond_1

    const-string v0, " on "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, LhK0;->getType()LtI0;

    move-result-object p1

    const-string v0, "getType(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    :goto_0
    return-void
.end method

.method public final X(LtI0;)Ljava/lang/String;
    .locals 5

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LBR;->a:LER;

    iget-object v2, v1, LER;->y:Lwp;

    sget-object v3, LER;->Y:[LqF0;

    const/16 v4, 0x17

    aget-object v3, v3, v4

    invoke-virtual {v2, v1, v3}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtI0;

    invoke-virtual {p0, v0, p1}, LBR;->Q(Ljava/lang/StringBuilder;LtI0;)V

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final Y(Ljava/util/List;)Ljava/lang/String;
    .locals 7

    const-string v0, "typeArguments"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, ""

    return-object p1

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "<"

    invoke-virtual {p0, v0}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object v0, p1

    check-cast v0, Ljava/lang/Iterable;

    new-instance v5, LAR;

    const/4 p1, 0x0

    invoke-direct {v5, p0, p1}, LAR;-><init>(LBR;I)V

    const/16 v6, 0x3c

    const-string v2, ", "

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v0 .. v6}, Ltz;->W0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    const-string p1, ">"

    invoke-virtual {p0, p1}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final Z(Lig2;)Ljava/lang/String;
    .locals 3

    const-string v0, "typeConstructor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v1, v0, LEg2;

    if-nez v1, :cond_3

    instance-of v1, v0, Ldx;

    if-nez v1, :cond_3

    instance-of v1, v0, Lag2;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    if-nez v0, :cond_2

    instance-of v0, p1, LHy0;

    if-eqz v0, :cond_1

    check-cast p1, LHy0;

    sget-object v0, LHd;->A:LHd;

    invoke-virtual {p1, v0}, LHy0;->g(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unexpected classifier: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_0
    const-string p1, "klass"

    invoke-static {v0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LX10;->f(LlM;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-interface {v0}, Lzx;->o()Lig2;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_4
    invoke-virtual {p0}, LBR;->p()LCx;

    move-result-object p1

    invoke-interface {p1, v0, p0}, LCx;->a(Lzx;LBR;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final a()V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0}, LER;->a()V

    return-void
.end method

.method public final a0(LEg2;Ljava/lang/StringBuilder;Z)V
    .locals 7

    if-eqz p3, :cond_0

    const-string v0, "<"

    invoke-virtual {p0, v0}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {p0}, LBR;->u()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "/*"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, LEg2;->getIndex()I

    move-result v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "*/ "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    invoke-interface {p1}, LEg2;->p()Z

    move-result v0

    const-string v1, "reified"

    invoke-virtual {p0, p2, v0, v1}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-interface {p1}, LEg2;->s()LRl2;

    move-result-object v0

    iget-object v0, v0, LRl2;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-lez v1, :cond_2

    move v1, v3

    goto :goto_0

    :cond_2
    move v1, v2

    :goto_0
    invoke-virtual {p0, p2, v1, v0}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p0, p2, p1, v0}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    invoke-virtual {p0, p1, p2, p3}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    invoke-interface {p1}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/16 v4, 0x8d

    const-string v5, " : "

    if-le v1, v3, :cond_3

    if-eqz p3, :cond_4

    :cond_3
    if-ne v1, v3, :cond_7

    :cond_4
    invoke-interface {p1}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtI0;

    if-eqz p1, :cond_6

    invoke-static {p1}, LhI0;->y(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, LtI0;->t0()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_3

    :cond_6
    invoke-static {v4}, LhI0;->a(I)V

    throw v0

    :cond_7
    if-eqz p3, :cond_b

    invoke-interface {p1}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LtI0;

    if-eqz v1, :cond_a

    invoke-static {v1}, LhI0;->y(LtI0;)Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-virtual {v1}, LtI0;->t0()Z

    move-result v6

    if-eqz v6, :cond_8

    goto :goto_1

    :cond_8
    if-eqz v3, :cond_9

    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_9
    const-string v3, " & "

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_2
    invoke-virtual {p0, v1}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move v3, v2

    goto :goto_1

    :cond_a
    invoke-static {v4}, LhI0;->a(I)V

    throw v0

    :cond_b
    :goto_3
    if-eqz p3, :cond_c

    const-string p1, ">"

    invoke-virtual {p0, p1}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_c
    return-void
.end method

.method public final b()V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0}, LER;->b()V

    return-void
.end method

.method public final b0(Ljava/util/List;Ljava/lang/StringBuilder;)V
    .locals 2

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEg2;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p2, v1}, LBR;->a0(LEg2;Ljava/lang/StringBuilder;Z)V

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, ", "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final c()V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0}, LER;->c()V

    return-void
.end method

.method public final c0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->w:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x15

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "<"

    invoke-virtual {p0, v0}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1, p2}, LBR;->b0(Ljava/util/List;Ljava/lang/StringBuilder;)V

    const-string p1, ">"

    invoke-virtual {p0, p1}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p3, :cond_1

    const-string p1, " "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    :goto_0
    return-void
.end method

.method public final d(LCx;)V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0, p1}, LER;->d(LCx;)V

    return-void
.end method

.method public final d0(LPl2;Ljava/lang/StringBuilder;Z)V
    .locals 0

    if-nez p3, :cond_1

    instance-of p3, p1, LMl2;

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-interface {p1}, LPl2;->H()Z

    move-result p1

    if-eqz p1, :cond_2

    const-string p1, "var"

    goto :goto_1

    :cond_2
    const-string p1, "val"

    :goto_1
    invoke-virtual {p0, p1}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method public final e()V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0}, LER;->e()V

    return-void
.end method

.method public final e0(LMl2;ZLjava/lang/StringBuilder;Z)V
    .locals 10

    if-eqz p4, :cond_0

    const-string v0, "value-parameter"

    invoke-virtual {p0, v0}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {p0}, LBR;->u()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "/*"

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p1, LMl2;->g:I

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "*/ "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, p3, p1, v0}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    iget-boolean v1, p1, LMl2;->i:Z

    const-string v2, "crossinline"

    invoke-virtual {p0, p3, v1, v2}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    iget-boolean v1, p1, LMl2;->j:Z

    const-string v2, "noinline"

    invoke-virtual {p0, p3, v1, v2}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    iget-object v1, p0, LBR;->a:LER;

    iget-object v2, v1, LER;->r:Lwp;

    sget-object v3, LER;->Y:[LqF0;

    const/16 v4, 0x10

    aget-object v4, v3, v4

    invoke-virtual {v2, v1, v4}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    invoke-virtual {p1}, LMl2;->J0()Lkt;

    move-result-object v2

    instance-of v6, v2, LYw;

    if-eqz v6, :cond_2

    move-object v0, v2

    check-cast v0, LYw;

    :cond_2
    if-eqz v0, :cond_3

    iget-boolean v0, v0, LYw;->E:Z

    if-ne v0, v5, :cond_3

    move v0, v5

    goto :goto_0

    :cond_3
    move v0, v4

    :goto_0
    if-eqz v0, :cond_4

    iget-object v2, v1, LER;->s:Lwp;

    const/16 v6, 0x11

    aget-object v6, v3, v6

    invoke-virtual {v2, v1, v6}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const-string v6, "actual"

    invoke-virtual {p0, p3, v2, v6}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    :cond_4
    move-object v2, p1

    check-cast v2, LQl2;

    invoke-virtual {v2}, LQl2;->getType()LtI0;

    move-result-object v2

    const-string v6, "getType(...)"

    invoke-static {v2, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v6, p1, LMl2;->k:LtI0;

    if-nez v6, :cond_5

    move-object v7, v2

    goto :goto_1

    :cond_5
    move-object v7, v6

    :goto_1
    if-eqz v6, :cond_6

    move v8, v5

    goto :goto_2

    :cond_6
    move v8, v4

    :goto_2
    const-string v9, "vararg"

    invoke-virtual {p0, p3, v8, v9}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    if-nez v0, :cond_7

    if-eqz p4, :cond_8

    invoke-virtual {p0}, LBR;->r()Z

    move-result v8

    if-nez v8, :cond_8

    :cond_7
    invoke-virtual {p0, p1, p3, v0}, LBR;->d0(LPl2;Ljava/lang/StringBuilder;Z)V

    :cond_8
    if-eqz p2, :cond_9

    invoke-virtual {p0, p1, p3, p4}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    const-string p2, ": "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_9
    invoke-virtual {p0, v7}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1, p3}, LBR;->H(LPl2;Ljava/lang/StringBuilder;)V

    invoke-virtual {p0}, LBR;->u()Z

    move-result p2

    if-eqz p2, :cond_a

    if-eqz v6, :cond_a

    const-string p2, " /*"

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v2}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "*/"

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_a
    iget-object p2, v1, LER;->z:Lwp;

    const/16 p4, 0x18

    aget-object v0, v3, p4

    invoke-virtual {p2, v1, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lkotlin/jvm/functions/Function1;

    if-eqz p2, :cond_c

    invoke-virtual {v1}, LER;->n()Z

    move-result p2

    if-eqz p2, :cond_b

    invoke-virtual {p1}, LMl2;->I0()Z

    move-result p2

    goto :goto_3

    :cond_b
    invoke-static {p1}, LIR;->a(LMl2;)Z

    move-result p2

    :goto_3
    if-eqz p2, :cond_c

    move v4, v5

    :cond_c
    if-eqz v4, :cond_d

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, " = "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v1, LER;->z:Lwp;

    aget-object p4, v3, p4

    invoke-virtual {v0, v1, p4}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lkotlin/jvm/functions/Function1;

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {p4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_d
    return-void
.end method

.method public final f()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0}, LER;->f()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final f0(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V
    .locals 7

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->E:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x1d

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ltl1;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_3

    if-eq v0, v2, :cond_2

    const/4 p2, 0x2

    if-ne v0, p2, :cond_1

    :cond_0
    move p2, v1

    goto :goto_0

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    if-nez p2, :cond_0

    :cond_3
    move p2, v2

    :goto_0
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v0

    invoke-virtual {p0}, LBR;->t()LzR;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "builder"

    invoke-static {p3, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "("

    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move v3, v1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    add-int/lit8 v4, v3, 0x1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LMl2;

    invoke-virtual {p0}, LBR;->t()LzR;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "parameter"

    invoke-static {v5, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v5, p2, p3, v1}, LBR;->e0(LMl2;ZLjava/lang/StringBuilder;Z)V

    invoke-virtual {p0}, LBR;->t()LzR;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v5, v0, -0x1

    if-eq v3, v5, :cond_4

    const-string v3, ", "

    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4
    move v3, v4

    goto :goto_1

    :cond_5
    invoke-virtual {p0}, LBR;->t()LzR;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, ")"

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method public final g()V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0}, LER;->g()V

    return-void
.end method

.method public final g0(LJR;Ljava/lang/StringBuilder;)Z
    .locals 4

    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object v0

    sget-object v1, LCR;->d:LCR;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->n:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0xc

    aget-object v3, v2, v3

    invoke-virtual {v1, v0, v3}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object p1, p1, LJR;->a:LO3;

    invoke-virtual {p1}, LO3;->m()LO3;

    move-result-object p1

    invoke-static {p1}, LKR;->f(LO3;)LJR;

    move-result-object p1

    :cond_1
    iget-object v1, v0, LER;->o:Lwp;

    const/16 v3, 0xd

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, LKR;->j:LJR;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_2
    iget-object p1, p1, LJR;->a:LO3;

    invoke-virtual {p1}, LO3;->d()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 p1, 0x1

    return p1
.end method

.method public final h()V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0}, LER;->h()V

    return-void
.end method

.method public final h0(Ljava/util/List;Ljava/lang/StringBuilder;)V
    .locals 8

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->w:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x15

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_1

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    const/4 v0, 0x0

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LEg2;

    invoke-interface {v2}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v3

    const-string v4, "getUpperBounds(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3}, Ltz;->N0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LtI0;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v2}, LlM;->getName()Lo41;

    move-result-object v6

    const-string v7, "getName(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v6, v0}, LBR;->O(Lo41;Z)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " : "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0, v4}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_3

    const-string p1, " "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "where"

    invoke-virtual {p0, v0}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v6, 0x0

    const/16 v7, 0x7c

    const-string v3, ", "

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v2, p2

    invoke-static/range {v1 .. v7}, Ltz;->W0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    :cond_3
    :goto_1
    return-void
.end method

.method public final i(Ljava/util/Set;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0, p1}, LER;->i(Ljava/util/Set;)V

    return-void
.end method

.method public final j(Ljava/util/LinkedHashSet;)V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0, p1}, LER;->j(Ljava/util/LinkedHashSet;)V

    return-void
.end method

.method public final k(Ltl1;)V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0, p1}, LER;->k(Ltl1;)V

    return-void
.end method

.method public final l()V
    .locals 1

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0}, LER;->l()V

    return-void
.end method

.method public final m()V
    .locals 1

    sget-object v0, LZG1;->a:LYG1;

    iget-object v0, p0, LBR;->a:LER;

    invoke-virtual {v0}, LER;->m()V

    return-void
.end method

.method public final o(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LBR;->s()LZG1;

    move-result-object v0

    invoke-virtual {v0, p1}, LZG1;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final p()LCx;
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->b:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/4 v3, 0x0

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LCx;

    return-object v0
.end method

.method public final q()Ljava/util/Set;
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->e:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/4 v3, 0x3

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    return-object v0
.end method

.method public final r()Z
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->f:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/4 v3, 0x4

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final s()LZG1;
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->D:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x1c

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LZG1;

    return-object v0
.end method

.method public final t()LzR;
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->C:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x1b

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LzR;

    return-object v0
.end method

.method public final u()Z
    .locals 4

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->j:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x8

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final w(LlM;)Ljava/lang/String;
    .locals 7

    const-string v0, "declarationDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v1, LQ71;

    invoke-direct {v1, p0}, LQ71;-><init>(Ljava/lang/Object;)V

    invoke-interface {p1, v1, v0}, LlM;->c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, LBR;->a:LER;

    iget-object v2, v1, LER;->c:Lwp;

    sget-object v3, LER;->Y:[LqF0;

    const/4 v4, 0x1

    aget-object v5, v3, v4

    invoke-virtual {v2, v1, v5}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_4

    instance-of v2, p1, LUj1;

    if-nez v2, :cond_4

    instance-of v2, p1, Lck1;

    if-eqz v2, :cond_0

    goto :goto_2

    :cond_0
    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object v2

    if-eqz v2, :cond_4

    instance-of v5, v2, Ls11;

    if-nez v5, :cond_4

    const-string v5, " "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LBR;->s()LZG1;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    if-eqz v6, :cond_2

    if-ne v6, v4, :cond_1

    const-string v4, "<i>defined in</i>"

    goto :goto_0

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    const-string v4, "defined in"

    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, LGR;->g(LlM;)LSc0;

    move-result-object v4

    const-string v5, "getFqName(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, LSc0;->c()Z

    move-result v5

    if-eqz v5, :cond_3

    const-string v4, "root package"

    goto :goto_1

    :cond_3
    invoke-static {v4}, LSc0;->e(LSc0;)Ljava/util/List;

    move-result-object v4

    invoke-static {v4}, Lpe0;->O(Ljava/util/List;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    :goto_1
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v1, LER;->d:Lwp;

    const/4 v5, 0x2

    aget-object v3, v3, v5

    invoke-virtual {v4, v1, v3}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_4

    instance-of v1, v2, LUj1;

    if-eqz v1, :cond_4

    instance-of v1, p1, LnM;

    if-eqz v1, :cond_4

    check-cast p1, LnM;

    invoke-interface {p1}, LnM;->getSource()LIX1;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_4
    :goto_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final x(LId;LPd;)Ljava/lang/String;
    .locals 11

    iget-object v0, p0, LBR;->a:LER;

    iget-object v1, v0, LER;->N:Lwp;

    const-string v2, "annotation"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v2, 0x40

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    if-eqz p2, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p2, p2, LPd;->a:Ljava/lang/String;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p2, 0x3a

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-interface {p1}, LId;->getType()LtI0;

    move-result-object p2

    invoke-virtual {p0, p2}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x26

    aget-object v5, v2, v3

    invoke-virtual {v1, v0, v5}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LCd;

    iget-boolean v5, v5, LCd;->a:Z

    if-eqz v5, :cond_d

    invoke-interface {p1}, LId;->a()Ljava/util/Map;

    move-result-object v5

    iget-object v6, v0, LER;->I:Lwp;

    const/16 v7, 0x21

    aget-object v2, v2, v7

    invoke-virtual {v6, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v6, 0x0

    if-eqz v2, :cond_1

    invoke-static {p1}, LIR;->d(LId;)Ldx;

    move-result-object p1

    goto :goto_0

    :cond_1
    move-object p1, v6

    :goto_0
    const/16 v2, 0xa

    if-eqz p1, :cond_5

    invoke-interface {p1}, Ldx;->v()LYw;

    move-result-object p1

    if-eqz p1, :cond_5

    check-cast p1, LYe0;

    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_5

    check-cast p1, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LMl2;

    invoke-virtual {v8}, LMl2;->I0()Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/util/ArrayList;

    invoke-static {v6, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {p1, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LMl2;

    check-cast v7, LmM;

    invoke-virtual {v7}, LmM;->getName()Lo41;

    move-result-object v7

    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    move-object v6, p1

    :cond_5
    if-nez v6, :cond_6

    sget-object v6, Ls00;->a:Ls00;

    :cond_6
    move-object p1, v6

    check-cast p1, Ljava/lang/Iterable;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_7
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Lo41;

    invoke-interface {v5, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_8
    new-instance p1, Ljava/util/ArrayList;

    invoke-static {v7, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {p1, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lo41;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8}, Lo41;->b()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, " = ..."

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_9
    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v5, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v7, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lo41;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LKD;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8}, Lo41;->b()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, " = "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v6, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_a

    invoke-virtual {p0, v5}, LBR;->B(LKD;)Ljava/lang/String;

    move-result-object v5

    goto :goto_6

    :cond_a
    const-string v5, "..."

    :goto_6
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_b
    invoke-static {v7, p1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-static {p1}, Ltz;->n1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    sget-object v2, LER;->Y:[LqF0;

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LCd;

    iget-boolean v0, v0, LCd;->b:Z

    if-nez v0, :cond_c

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_d

    :cond_c
    move-object v3, p1

    check-cast v3, Ljava/lang/Iterable;

    const/4 v8, 0x0

    const/16 v9, 0x70

    const-string v5, ", "

    const-string v6, "("

    const-string v7, ")"

    invoke-static/range {v3 .. v9}, Ltz;->W0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    :cond_d
    invoke-virtual {p0}, LBR;->u()Z

    move-result p1

    if-eqz p1, :cond_f

    invoke-static {p2}, Lpe0;->C(LtI0;)Z

    move-result p1

    if-nez p1, :cond_e

    invoke-virtual {p2}, LtI0;->r0()Lig2;

    move-result-object p1

    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object p1

    instance-of p1, p1, Lz91;

    if-eqz p1, :cond_f

    :cond_e
    const-string p1, " /* annotation class not found */"

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_f
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final y(Ljava/lang/StringBuilder;Lrd;LPd;)V
    .locals 6

    invoke-virtual {p0}, LBR;->q()Ljava/util/Set;

    move-result-object v0

    sget-object v1, LCR;->g:LCR;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    instance-of v0, p2, LtI0;

    iget-object v1, p0, LBR;->a:LER;

    if-eqz v0, :cond_1

    invoke-virtual {v1}, LER;->f()Ljava/util/Set;

    move-result-object v0

    goto :goto_0

    :cond_1
    iget-object v0, v1, LER;->K:Lwp;

    sget-object v2, LER;->Y:[LqF0;

    const/16 v3, 0x23

    aget-object v2, v2, v3

    invoke-virtual {v0, v1, v2}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    :goto_0
    iget-object v2, v1, LER;->M:Lwp;

    sget-object v3, LER;->Y:[LqF0;

    const/16 v4, 0x25

    aget-object v3, v3, v4

    invoke-virtual {v2, v1, v3}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {p2}, Lrd;->getAnnotations()LUd;

    move-result-object p2

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_2
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LId;

    move-object v4, v0

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v3}, LId;->b()LRc0;

    move-result-object v5

    invoke-static {v4, v5}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-interface {v3}, LId;->b()LRc0;

    move-result-object v4

    sget-object v5, LFZ1;->r:LRc0;

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    if-eqz v2, :cond_3

    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_2

    :cond_3
    invoke-virtual {p0, v3, p3}, LBR;->x(LId;LPd;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v1, LER;->J:Lwp;

    sget-object v4, LER;->Y:[LqF0;

    const/16 v5, 0x22

    aget-object v4, v4, v5

    invoke-virtual {v3, v1, v4}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0xa

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_4
    const-string v3, " "

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_5
    :goto_2
    return-void
.end method
