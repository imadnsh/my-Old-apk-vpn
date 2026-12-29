.class public final LRK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCq1;


# static fields
.field public static final synthetic h:[LqF0;


# instance fields
.field public final a:LTs;

.field public final b:LdF1;

.field public final c:LuR0;

.field public final d:LvR0;

.field public final e:LsK1;

.field public final f:LvR0;

.field public final g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LFt1;

    const-class v1, LRK0;

    const-string v2, "fqName"

    const-string v3, "getFqName()Lorg/jetbrains/kotlin/name/FqName;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "type"

    const-string v5, "getType()Lorg/jetbrains/kotlin/types/SimpleType;"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v3

    const-string v5, "allValueArguments"

    const-string v6, "getAllValueArguments()Ljava/util/Map;"

    invoke-static {v1, v5, v6, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x3

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v3, v2, v0

    const/4 v0, 0x2

    aput-object v1, v2, v0

    sput-object v2, LRK0;->h:[LqF0;

    return-void
.end method

.method public constructor <init>(LTs;LdF1;Z)V
    .locals 4

    const-string v0, "c"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaAnnotation"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRK0;->a:LTs;

    iput-object p2, p0, LRK0;->b:LdF1;

    iget-object p1, p1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object v0, p1, LsA0;->a:LV02;

    new-instance v1, LQK0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LQK0;-><init>(LRK0;I)V

    move-object v2, v0

    check-cast v2, LyR0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, LuR0;

    invoke-direct {v3, v2, v1}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v3, p0, LRK0;->c:LuR0;

    new-instance v1, LQK0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LQK0;-><init>(LRK0;I)V

    move-object v2, v0

    check-cast v2, LyR0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, LvR0;

    invoke-direct {v3, v2, v1}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v3, p0, LRK0;->d:LvR0;

    iget-object p1, p1, LsA0;->j:LU81;

    invoke-virtual {p1, p2}, LU81;->m(LlA0;)LsK1;

    move-result-object p1

    iput-object p1, p0, LRK0;->e:LsK1;

    new-instance p1, LQK0;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, LQK0;-><init>(LRK0;I)V

    check-cast v0, LyR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, LvR0;

    invoke-direct {p2, v0, p1}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p2, p0, LRK0;->f:LvR0;

    iput-boolean p3, p0, LRK0;->g:Z

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 2

    sget-object v0, LRK0;->h:[LqF0;

    const/4 v1, 0x2

    aget-object v0, v0, v1

    iget-object v1, p0, LRK0;->f:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0
.end method

.method public final b()LRc0;
    .locals 3

    sget-object v0, LRK0;->h:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    const-string v1, "<this>"

    iget-object v2, p0, LRK0;->c:LuR0;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "p"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, LuR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRc0;

    return-object v0
.end method

.method public final c(LYz0;)LKD;
    .locals 6

    instance-of v0, p1, LuF1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, LuF1;

    iget-object p1, p1, LuF1;->b:Ljava/lang/Object;

    invoke-static {v1, p1}, LeZ;->u(Lt11;Ljava/lang/Object;)LKD;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v0, p1, LsF1;

    if-eqz v0, :cond_2

    check-cast p1, LsF1;

    iget-object v0, p1, LsF1;->b:Ljava/lang/Enum;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->isEnum()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Class;->getEnclosingClass()Ljava/lang/Class;

    move-result-object v0

    :goto_0
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v0

    iget-object p1, p1, LsF1;->b:Ljava/lang/Enum;

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p1

    new-instance v1, LB10;

    invoke-direct {v1, v0, p1}, LB10;-><init>(Lkx;Lo41;)V

    return-object v1

    :cond_2
    instance-of v0, p1, LgF1;

    const/4 v2, 0x0

    iget-object v3, p0, LRK0;->a:LTs;

    if-eqz v0, :cond_9

    check-cast p1, LgF1;

    move-object v0, p1

    check-cast v0, LeF1;

    iget-object v0, v0, LeF1;->a:Lo41;

    if-nez v0, :cond_3

    sget-object v0, LKC0;->b:Lo41;

    :cond_3
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, LgF1;->a()Ljava/util/ArrayList;

    move-result-object p1

    sget-object v4, LRK0;->h:[LqF0;

    const/4 v5, 0x1

    aget-object v4, v4, v5

    iget-object v5, p0, LRK0;->d:LvR0;

    invoke-static {v5, v4}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LKU1;

    invoke-static {v4}, Lpe0;->C(LtI0;)Z

    move-result v4

    if-eqz v4, :cond_4

    goto/16 :goto_5

    :cond_4
    invoke-static {p0}, LIR;->d(LId;)Ldx;

    move-result-object v4

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0, v4}, LUv2;->C(Lo41;Ldx;)LMl2;

    move-result-object v0

    if-eqz v0, :cond_5

    check-cast v0, LQl2;

    invoke-virtual {v0}, LQl2;->getType()LtI0;

    move-result-object v0

    if-nez v0, :cond_6

    :cond_5
    iget-object v0, v3, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->o:Ls11;

    invoke-interface {v0}, Ls11;->e()LhI0;

    move-result-object v0

    sget-object v3, LRl2;->c:LRl2;

    sget-object v3, LW10;->D:LW10;

    new-array v2, v2, [Ljava/lang/String;

    invoke-static {v3, v2}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v2

    invoke-virtual {v0, v2}, LhI0;->h(Llk2;)LKU1;

    move-result-object v0

    :cond_6
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {p1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LYz0;

    invoke-virtual {p0, v3}, LRK0;->c(LYz0;)LKD;

    move-result-object v3

    if-nez v3, :cond_7

    new-instance v3, Luc1;

    invoke-direct {v3, v1}, LKD;-><init>(Ljava/lang/Object;)V

    :cond_7
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_8
    new-instance p1, Lbh2;

    invoke-direct {p1, v2, v0}, Lbh2;-><init>(Ljava/util/List;LtI0;)V

    return-object p1

    :cond_9
    instance-of v0, p1, LfF1;

    if-eqz v0, :cond_a

    check-cast p1, LfF1;

    new-instance v0, LdF1;

    iget-object p1, p1, LfF1;->b:Ljava/lang/annotation/Annotation;

    invoke-direct {v0, p1}, LdF1;-><init>(Ljava/lang/annotation/Annotation;)V

    new-instance p1, LSd;

    new-instance v1, LRK0;

    invoke-direct {v1, v3, v0, v2}, LRK0;-><init>(LTs;LdF1;Z)V

    invoke-direct {p1, v1}, LKD;-><init>(Ljava/lang/Object;)V

    return-object p1

    :cond_a
    instance-of v0, p1, LoF1;

    if-eqz v0, :cond_13

    check-cast p1, LoF1;

    iget-object p1, p1, LoF1;->b:Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Class;->isPrimitive()Z

    move-result v0

    if-eqz v0, :cond_b

    new-instance v0, LyF1;

    invoke-direct {v0, p1}, LyF1;-><init>(Ljava/lang/Class;)V

    goto :goto_3

    :cond_b
    instance-of v0, p1, Ljava/lang/reflect/GenericArrayType;

    if-nez v0, :cond_e

    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    move-result v0

    if-eqz v0, :cond_c

    goto :goto_2

    :cond_c
    instance-of v0, p1, Ljava/lang/reflect/WildcardType;

    if-eqz v0, :cond_d

    new-instance v0, LDF1;

    check-cast p1, Ljava/lang/reflect/WildcardType;

    invoke-direct {v0, p1}, LDF1;-><init>(Ljava/lang/reflect/WildcardType;)V

    goto :goto_3

    :cond_d
    new-instance v0, LpF1;

    invoke-direct {v0, p1}, LpF1;-><init>(Ljava/lang/reflect/Type;)V

    goto :goto_3

    :cond_e
    :goto_2
    new-instance v0, LhF1;

    invoke-direct {v0, p1}, LhF1;-><init>(Ljava/lang/reflect/Type;)V

    :goto_3
    iget-object p1, v3, LTs;->e:Ljava/lang/Object;

    check-cast p1, LjU;

    sget-object v3, LSg2;->b:LSg2;

    const/4 v4, 0x7

    invoke-static {v3, v2, v1, v4}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v3

    invoke-virtual {p1, v0, v3}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object p1

    invoke-static {p1}, Lpe0;->C(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_f

    goto :goto_5

    :cond_f
    move-object v0, p1

    move v3, v2

    :goto_4
    invoke-static {v0}, LhI0;->z(LtI0;)Z

    move-result v4

    if-eqz v4, :cond_10

    invoke-virtual {v0}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIg2;

    invoke-virtual {v0}, LIg2;->b()LtI0;

    move-result-object v0

    const-string v4, "getType(...)"

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_10
    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v4, v0, Ldx;

    if-eqz v4, :cond_12

    invoke-static {v0}, LIR;->f(Lzx;)Lkx;

    move-result-object v0

    if-nez v0, :cond_11

    new-instance v0, LjE0;

    new-instance v1, LgE0;

    invoke-direct {v1, p1}, LgE0;-><init>(LtI0;)V

    invoke-direct {v0, v1}, LKD;-><init>(Ljava/lang/Object;)V

    return-object v0

    :cond_11
    new-instance p1, LjE0;

    invoke-direct {p1, v0, v3}, LjE0;-><init>(Lkx;I)V

    return-object p1

    :cond_12
    instance-of p1, v0, LEg2;

    if-eqz p1, :cond_13

    new-instance p1, LjE0;

    sget-object v0, LFZ1;->a:LSc0;

    invoke-virtual {v0}, LSc0;->g()LRc0;

    move-result-object v0

    new-instance v1, Lkx;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v3

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v0

    invoke-direct {v1, v3, v0}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-direct {p1, v1, v2}, LjE0;-><init>(Lkx;I)V

    return-object p1

    :cond_13
    :goto_5
    return-object v1
.end method

.method public final getSource()LIX1;
    .locals 1

    iget-object v0, p0, LRK0;->e:LsK1;

    return-object v0
.end method

.method public final getType()LtI0;
    .locals 2

    sget-object v0, LRK0;->h:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v1, p0, LRK0;->d:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKU1;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    sget-object v0, LBR;->c:LBR;

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1}, LBR;->x(LId;LPd;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
