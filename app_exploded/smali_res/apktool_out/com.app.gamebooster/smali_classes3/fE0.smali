.class public final LfE0;
.super LrE0;
.source "SourceFile"

# interfaces
.implements LXD0;
.implements LlE0;
.implements LEF0;


# static fields
.field public static final d:Ljava/util/HashSet;


# instance fields
.field public final b:Ljava/lang/Class;

.field public final c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, LeY1;->a:Ljava/util/LinkedHashSet;

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkx;

    invoke-virtual {v2}, Lkx;->a()LRc0;

    move-result-object v2

    iget-object v2, v2, LRc0;->a:LSc0;

    invoke-virtual {v2}, LSc0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    sput-object v1, LfE0;->d:Ljava/util/HashSet;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 2

    const-string v0, "jClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LfE0;->b:Ljava/lang/Class;

    sget-object p1, LOM0;->b:LOM0;

    new-instance v0, LZD0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LZD0;-><init>(LfE0;I)V

    invoke-static {p1, v0}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LfE0;->c:Ljava/lang/Object;

    return-void
.end method

.method public static z(Lkx;LrK1;)Lgx;
    .locals 7

    new-instance v0, Lgx;

    new-instance v1, Lu00;

    iget-object p1, p1, LrK1;->a:LMR;

    iget-object v2, p1, LMR;->b:Ljava/lang/Object;

    check-cast v2, Ls11;

    iget-object v3, p0, Lkx;->a:LRc0;

    const/4 v4, 0x0

    invoke-direct {v1, v2, v3, v4}, Lu00;-><init>(Ls11;LRc0;I)V

    invoke-virtual {p0}, Lkx;->f()Lo41;

    move-result-object v2

    sget-object v3, LN01;->b:LN01;

    sget-object v4, Lmx;->a:Lmx;

    iget-object p0, p1, LMR;->b:Ljava/lang/Object;

    check-cast p0, Ls11;

    invoke-interface {p0}, Ls11;->e()LhI0;

    move-result-object p0

    const-string v5, "Any"

    invoke-virtual {p0, v5}, LhI0;->k(Ljava/lang/String;)Ldx;

    move-result-object p0

    invoke-interface {p0}, Ldx;->h()LKU1;

    move-result-object p0

    invoke-static {p0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    move-object v5, p0

    check-cast v5, Ljava/util/Collection;

    iget-object p0, p1, LMR;->a:Ljava/lang/Object;

    move-object v6, p0

    check-cast v6, LyR0;

    invoke-direct/range {v0 .. v6}, Lgx;-><init>(LlM;Lo41;LN01;Lmx;Ljava/util/Collection;LV02;)V

    new-instance p0, LeE0;

    invoke-direct {p0, v6, v0}, LFg0;-><init>(LyR0;LO;)V

    sget-object p1, Ly00;->a:Ly00;

    const/4 v1, 0x0

    invoke-virtual {v0, p0, p1, v1}, Lgx;->l0(LaZ0;Ljava/util/Set;LYw;)V

    return-object v0
.end method


# virtual methods
.method public final A()Lkx;
    .locals 3

    sget-object v0, LtK1;->a:Lkx;

    const-string v0, "klass"

    iget-object v1, p0, LfE0;->b:Ljava/lang/Class;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Class;->isArray()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getComponentType(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Class;->isPrimitive()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LnD0;->b(Ljava/lang/String;)LnD0;

    move-result-object v0

    invoke-virtual {v0}, LnD0;->d()LXr1;

    move-result-object v2

    :cond_0
    if-eqz v2, :cond_1

    new-instance v0, Lkx;

    sget-object v1, LGZ1;->l:LRc0;

    iget-object v2, v2, LXr1;->b:Lo41;

    invoke-direct {v0, v1, v2}, Lkx;-><init>(LRc0;Lo41;)V

    return-object v0

    :cond_1
    sget-object v0, LFZ1;->g:LSc0;

    invoke-virtual {v0}, LSc0;->g()LRc0;

    move-result-object v0

    new-instance v1, Lkx;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v2

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lkx;-><init>(LRc0;Lo41;)V

    return-object v1

    :cond_2
    sget-object v0, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, LtK1;->a:Lkx;

    return-object v0

    :cond_3
    invoke-virtual {v1}, Ljava/lang/Class;->isPrimitive()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LnD0;->b(Ljava/lang/String;)LnD0;

    move-result-object v0

    invoke-virtual {v0}, LnD0;->d()LXr1;

    move-result-object v2

    :cond_4
    if-eqz v2, :cond_5

    new-instance v0, Lkx;

    sget-object v1, LGZ1;->l:LRc0;

    iget-object v2, v2, LXr1;->a:Lo41;

    invoke-direct {v0, v1, v2}, Lkx;-><init>(LRc0;Lo41;)V

    return-object v0

    :cond_5
    invoke-static {v1}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v0

    iget-boolean v1, v0, Lkx;->c:Z

    if-nez v1, :cond_6

    sget-object v1, LJA0;->a:Ljava/lang/String;

    invoke-virtual {v0}, Lkx;->a()LRc0;

    move-result-object v1

    const-string v2, "fqName"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LJA0;->h:Ljava/util/HashMap;

    iget-object v1, v1, LRc0;->a:LSc0;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkx;

    if-eqz v1, :cond_6

    return-object v1

    :cond_6
    return-object v0
.end method

.method public final B()Ldx;
    .locals 1

    iget-object v0, p0, LfE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcE0;

    invoke-virtual {v0}, LcE0;->b()Ldx;

    move-result-object v0

    return-object v0
.end method

.method public final a()Ljava/lang/Class;
    .locals 1

    iget-object v0, p0, LfE0;->b:Ljava/lang/Class;

    return-object v0
.end method

.method public final b()Ljava/util/List;
    .locals 3

    iget-object v0, p0, LfE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcE0;

    iget-object v0, v0, LcE0;->j:LHF1;

    sget-object v1, LcE0;->q:[LqF0;

    const/4 v2, 0x7

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final d()Ljava/util/Collection;
    .locals 3

    iget-object v0, p0, LfE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcE0;

    iget-object v0, v0, LcE0;->h:LHF1;

    sget-object v1, LcE0;->q:[LqF0;

    const/4 v2, 0x4

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/Collection;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LfE0;

    if-eqz v0, :cond_0

    invoke-static {p0}, Ls81;->I(LXD0;)Ljava/lang/Class;

    move-result-object v0

    check-cast p1, LXD0;

    invoke-static {p1}, Ls81;->I(LXD0;)Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final g(Ljava/lang/Object;)Z
    .locals 2

    sget-object v0, LcF1;->a:Ljava/util/List;

    const-string v0, "<this>"

    iget-object v1, p0, LfE0;->b:Ljava/lang/Class;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LcF1;->d:Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-static {v0, p1}, LCg2;->a0(ILjava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    sget-object v0, LcF1;->c:Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Class;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    move-object v1, v0

    :goto_0
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 3

    iget-object v0, p0, LfE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcE0;

    iget-object v0, v0, LcE0;->e:LHF1;

    sget-object v1, LcE0;->q:[LqF0;

    const/4 v2, 0x1

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final bridge synthetic getDescriptor()Lzx;
    .locals 1

    invoke-virtual {p0}, LfE0;->B()Ldx;

    move-result-object v0

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LfE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcE0;

    iget-object v0, v0, LcE0;->g:LHF1;

    sget-object v1, LcE0;->q:[LqF0;

    const/4 v2, 0x3

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    invoke-static {p0}, Ls81;->I(LXD0;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final i()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LfE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcE0;

    iget-object v0, v0, LcE0;->f:LHF1;

    sget-object v1, LcE0;->q:[LqF0;

    const/4 v2, 0x2

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final l()Z
    .locals 4

    iget-object v0, p0, LfE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcE0;

    iget-object v0, v0, LcE0;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LxH0;

    if-eqz v0, :cond_1

    sget-object v1, Ltj;->c:Lgz2;

    sget-object v2, Ltj;->a:[LqF0;

    const/16 v3, 0xe

    aget-object v2, v2, v3

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "property"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v1, Lgz2;->c:Ljava/lang/Object;

    check-cast v2, Lw2;

    iget-object v1, v1, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, LL31;

    invoke-interface {v1, v0}, LhF0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget v1, v2, Lw2;->a:I

    ushr-int/2addr v0, v1

    iget v1, v2, Lw2;->b:I

    const/4 v3, 0x1

    shl-int v1, v3, v1

    sub-int/2addr v1, v3

    and-int/2addr v0, v1

    iget v1, v2, Lw2;->c:I

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    const/4 v0, 0x1

    if-ne v3, v0, :cond_1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final o()Ljava/util/Collection;
    .locals 3

    invoke-virtual {p0}, LfE0;->B()Ldx;

    move-result-object v0

    invoke-interface {v0}, Ldx;->b()Lmx;

    move-result-object v1

    sget-object v2, Lmx;->b:Lmx;

    if-eq v1, v2, :cond_1

    invoke-interface {v0}, Ldx;->b()Lmx;

    move-result-object v1

    sget-object v2, Lmx;->f:Lmx;

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Ldx;->d()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "getConstructors(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_1
    :goto_0
    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final p(Lo41;)Ljava/util/Collection;
    .locals 4

    invoke-virtual {p0}, LfE0;->B()Ldx;

    move-result-object v0

    invoke-interface {v0}, Ldx;->h()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->y()LaZ0;

    move-result-object v0

    sget-object v1, LT81;->b:LT81;

    invoke-interface {v0, p1, v1}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {p0}, LfE0;->B()Ldx;

    move-result-object v2

    invoke-interface {v2}, Ldx;->a0()LaZ0;

    move-result-object v2

    const-string v3, "getStaticScope(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2, p1, v1}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1, v0}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    return-object p1
.end method

.method public final q(I)Lzt1;
    .locals 9

    iget-object v0, p0, LfE0;->b:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DefaultImpls"

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Class;->isInterface()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v0}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object v0

    check-cast v0, LfE0;

    invoke-virtual {v0, p1}, LfE0;->q(I)Lzt1;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0}, LfE0;->B()Ldx;

    move-result-object v0

    instance-of v1, v0, LXR;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    check-cast v0, LXR;

    goto :goto_0

    :cond_1
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_2

    iget-object v1, v0, LXR;->e:LUt1;

    sget-object v3, LED0;->j:LRf0;

    const-string v4, "classLocalVariable"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v3, p1}, LC90;->M(LOf0;LRf0;I)Ljava/lang/Object;

    move-result-object p1

    move-object v4, p1

    check-cast v4, Lsu1;

    if-eqz v4, :cond_2

    iget-object p1, v0, LXR;->l:LBL0;

    iget-object v1, p1, LBL0;->b:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, Lq41;

    iget-object p1, p1, LBL0;->d:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, LQU1;

    iget-object v7, v0, LXR;->f:LRn;

    sget-object v8, LI;->e:LI;

    iget-object v3, p0, LfE0;->b:Ljava/lang/Class;

    invoke-static/range {v3 .. v8}, Lil2;->f(Ljava/lang/Class;LOf0;Lq41;LQU1;LRn;Lkotlin/jvm/functions/Function2;)Lkt;

    move-result-object p1

    check-cast p1, Lzt1;

    return-object p1

    :cond_2
    return-object v2
.end method

.method public final t(Lo41;)Ljava/util/Collection;
    .locals 4

    invoke-virtual {p0}, LfE0;->B()Ldx;

    move-result-object v0

    invoke-interface {v0}, Ldx;->h()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->y()LaZ0;

    move-result-object v0

    sget-object v1, LT81;->b:LT81;

    invoke-interface {v0, p1, v1}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {p0}, LfE0;->B()Ldx;

    move-result-object v2

    invoke-interface {v2}, Ldx;->a0()LaZ0;

    move-result-object v2

    const-string v3, "getStaticScope(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2, p1, v1}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1, v0}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "class "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LfE0;->A()Lkx;

    move-result-object v1

    iget-object v2, v1, Lkx;->a:LRc0;

    iget-object v3, v2, LRc0;->a:LSc0;

    invoke-virtual {v3}, LSc0;->c()Z

    move-result v3

    const/16 v4, 0x2e

    if-eqz v3, :cond_0

    const-string v2, ""

    goto :goto_0

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, v2, LRc0;->a:LSc0;

    iget-object v2, v2, LSc0;->a:Ljava/lang/String;

    invoke-static {v3, v2, v4}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v2

    :goto_0
    iget-object v1, v1, Lkx;->b:LRc0;

    iget-object v1, v1, LRc0;->a:LSc0;

    iget-object v1, v1, LSc0;->a:Ljava/lang/String;

    const/16 v3, 0x24

    invoke-static {v1, v4, v3}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
