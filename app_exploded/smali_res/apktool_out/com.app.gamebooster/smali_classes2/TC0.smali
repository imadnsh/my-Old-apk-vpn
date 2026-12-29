.class public final LTC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm6;
.implements Lpo1;


# static fields
.field public static final synthetic h:[LqF0;


# instance fields
.field public final a:Lt11;

.field public final b:LvR0;

.field public final c:LKU1;

.field public final d:LvR0;

.field public final e:LsR0;

.field public final f:LvR0;

.field public final g:LsR0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LFt1;

    const-class v1, LTC0;

    const-string v2, "settings"

    const-string v3, "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "cloneableType"

    const-string v5, "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v3

    const-string v5, "notConsideredDeprecation"

    const-string v6, "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"

    invoke-static {v1, v5, v6, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x3

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v3, v2, v0

    const/4 v0, 0x2

    aput-object v1, v2, v0

    sput-object v2, LTC0;->h:[LqF0;

    return-void
.end method

.method public constructor <init>(Lt11;LyR0;Li2;)V
    .locals 8

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTC0;->a:Lt11;

    new-instance v0, LvR0;

    invoke-direct {v0, p2, p3}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v0, p0, LTC0;->b:LvR0;

    new-instance p3, LRc0;

    const-string v0, "java.io"

    invoke-direct {p3, v0}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v2, Lu00;

    const/4 v0, 0x1

    invoke-direct {v2, p1, p3, v0}, Lu00;-><init>(Ls11;LRc0;I)V

    new-instance p1, LRM0;

    new-instance p3, LRC0;

    invoke-direct {p3, p0, v0}, LRC0;-><init>(LTC0;I)V

    invoke-direct {p1, p2, p3}, LRM0;-><init>(LV02;Lte0;)V

    invoke-static {p1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    new-instance v1, Lgx;

    const-string p3, "Serializable"

    invoke-static {p3}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v3

    sget-object v4, LN01;->e:LN01;

    sget-object v5, Lmx;->b:Lmx;

    move-object v6, p1

    check-cast v6, Ljava/util/Collection;

    move-object v7, p2

    invoke-direct/range {v1 .. v7}, Lgx;-><init>(LlM;Lo41;LN01;Lmx;Ljava/util/Collection;LV02;)V

    sget-object p1, Ly00;->a:Ly00;

    const/4 p2, 0x0

    sget-object p3, LZY0;->b:LZY0;

    invoke-virtual {v1, p3, p1, p2}, Lgx;->l0(LaZ0;Ljava/util/Set;LYw;)V

    invoke-virtual {v1}, LO;->h()LKU1;

    move-result-object p1

    iput-object p1, p0, LTC0;->c:LKU1;

    new-instance p1, Ln2;

    const/16 p2, 0x9

    invoke-direct {p1, p2, p0, v7}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance p2, LvR0;

    invoke-direct {p2, v7, p1}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p2, p0, LTC0;->d:LvR0;

    new-instance p1, LsR0;

    new-instance p2, Ljava/util/concurrent/ConcurrentHashMap;

    const/high16 p3, 0x3f800000    # 1.0f

    const/4 v0, 0x2

    const/4 v1, 0x3

    invoke-direct {p2, v1, p3, v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    new-instance p3, LMH;

    const/16 v0, 0x12

    invoke-direct {p3, v0}, LMH;-><init>(I)V

    const/4 v0, 0x0

    invoke-direct {p1, v7, p2, p3, v0}, LsR0;-><init>(LyR0;Ljava/util/concurrent/ConcurrentHashMap;Lkotlin/jvm/functions/Function1;I)V

    iput-object p1, p0, LTC0;->e:LsR0;

    new-instance p1, LRC0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LRC0;-><init>(LTC0;I)V

    new-instance p2, LvR0;

    invoke-direct {p2, v7, p1}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p2, p0, LTC0;->f:LvR0;

    new-instance p1, LH;

    const/16 p2, 0x10

    invoke-direct {p1, p0, p2}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v7, p1}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object p1

    iput-object p1, p0, LTC0;->g:LsR0;

    return-void
.end method


# virtual methods
.method public final a(Ldx;)Ljava/util/Collection;
    .locals 6

    invoke-static {p1}, LIR;->h(LlM;)LSc0;

    move-result-object p1

    sget-object v0, LWC0;->a:Ljava/util/LinkedHashSet;

    sget-object v0, LFZ1;->g:LSc0;

    invoke-virtual {p1, v0}, LSc0;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    iget-object v4, p0, LTC0;->c:LKU1;

    if-nez v1, :cond_5

    sget-object v1, LFZ1;->g0:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_0

    goto :goto_3

    :cond_0
    invoke-virtual {p1, v0}, LSc0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    sget-object v0, LJA0;->a:Ljava/lang/String;

    invoke-static {p1}, LJA0;->f(LSc0;)Lkx;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    :try_start_0
    invoke-virtual {p1}, Lkx;->a()LRc0;

    move-result-object p1

    iget-object p1, p1, LRc0;->a:LSc0;

    iget-object p1, p1, LSc0;->a:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    const-class v0, Ljava/io/Serializable;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    goto :goto_1

    :cond_3
    :goto_0
    move v2, v3

    :catch_0
    :goto_1
    if-eqz v2, :cond_4

    invoke-static {v4}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    goto :goto_2

    :cond_4
    sget-object p1, Ls00;->a:Ls00;

    :goto_2
    return-object p1

    :cond_5
    :goto_3
    sget-object p1, LTC0;->h:[LqF0;

    aget-object p1, p1, v3

    iget-object v0, p0, LTC0;->d:LvR0;

    invoke-static {v0, p1}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LKU1;

    const/4 v0, 0x2

    new-array v0, v0, [LtI0;

    aput-object p1, v0, v2

    aput-object v4, v0, v3

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public final b(Ldx;)LUK0;
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_5

    sget-object v1, LFZ1;->a:LSc0;

    invoke-static {p1, v1}, LhI0;->b(Ldx;LSc0;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, LhI0;->J(Lzx;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p1}, LIR;->h(LlM;)LSc0;

    move-result-object p1

    invoke-virtual {p1}, LSc0;->d()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    sget-object v1, LJA0;->a:Ljava/lang/String;

    invoke-static {p1}, LJA0;->f(LSc0;)Lkx;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lkx;->a()LRc0;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, LTC0;->c()LPC0;

    move-result-object v1

    iget-object v1, v1, LPC0;->a:Lt11;

    sget-object v2, LT81;->a:LT81;

    invoke-static {v1, p1}, LyB2;->X(Ls11;LRc0;)Ldx;

    move-result-object p1

    instance-of v1, p1, LUK0;

    if-eqz v1, :cond_4

    check-cast p1, LUK0;

    return-object p1

    :cond_4
    :goto_0
    return-object v0

    :cond_5
    const/16 p1, 0x6c

    invoke-static {p1}, LhI0;->a(I)V

    throw v0
.end method

.method public final c()LPC0;
    .locals 2

    sget-object v0, LTC0;->h:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, LTC0;->b:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LPC0;

    return-object v0
.end method

.method public final f(Ldx;)Ljava/util/Collection;
    .locals 1

    const-string v0, "classDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LTC0;->c()LPC0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, p1}, LTC0;->b(Ldx;)LUK0;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LUK0;->l0()LYK0;

    move-result-object p1

    invoke-virtual {p1}, LlL0;->a()Ljava/util/Set;

    move-result-object p1

    if-nez p1, :cond_1

    :cond_0
    sget-object p1, Ly00;->a:Ly00;

    :cond_1
    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public final h(Ldx;LkS;)Z
    .locals 3

    const-string v0, "classDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LTC0;->b(Ldx;)LUK0;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LA;->getAnnotations()LUd;

    move-result-object v0

    sget-object v1, Lqo1;->a:LRc0;

    invoke-interface {v0, v1}, LUd;->M(LRc0;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, LTC0;->c()LPC0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x3

    invoke-static {p2, v0}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LUK0;->l0()LYK0;

    move-result-object p1

    invoke-virtual {p2}, LmM;->getName()Lo41;

    move-result-object p2

    const-string v2, "getName(...)"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LT81;->a:LT81;

    invoke-virtual {p1, p2, v2}, LYK0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    instance-of p2, p1, Ljava/util/Collection;

    if-eqz p2, :cond_2

    move-object p2, p1

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_1

    :cond_2
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LAU1;

    invoke-static {p2, v0}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_4
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final i(Lo41;Ldx;)Ljava/util/Collection;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "name"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "classDescriptor"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LPy;->e:Lo41;

    invoke-virtual {v1, v3}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result v3

    sget-object v4, LTC0;->h:[LqF0;

    const/4 v5, 0x1

    sget-object v6, Ls00;->a:Ls00;

    if-eqz v3, :cond_4

    instance-of v3, v2, LXR;

    if-eqz v3, :cond_4

    sget-object v3, LFZ1;->g:LSc0;

    invoke-static {v2, v3}, LhI0;->b(Ldx;LSc0;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static {v2}, LhI0;->s(Lzx;)LXr1;

    move-result-object v3

    if-eqz v3, :cond_4

    :cond_0
    check-cast v2, LXR;

    iget-object v3, v2, LXR;->e:LUt1;

    iget-object v3, v3, LUt1;->q:Ljava/util/List;

    const-string v7, "getFunctionList(...)"

    invoke-static {v3, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Iterable;

    instance-of v7, v3, Ljava/util/Collection;

    if-eqz v7, :cond_1

    move-object v7, v3

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lku1;

    iget-object v8, v2, LXR;->l:LBL0;

    iget-object v8, v8, LBL0;->b:Ljava/lang/Object;

    check-cast v8, Lq41;

    iget v7, v7, Lku1;->f:I

    invoke-static {v8, v7}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v7

    sget-object v8, LPy;->e:Lo41;

    invoke-virtual {v7, v8}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    return-object v6

    :cond_3
    :goto_0
    iget-object v3, v0, LTC0;->d:LvR0;

    aget-object v4, v4, v5

    invoke-static {v3, v4}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LKU1;

    invoke-virtual {v3}, LtI0;->y()LaZ0;

    move-result-object v3

    sget-object v4, LT81;->a:LT81;

    invoke-interface {v3, v1, v4}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->i1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LAU1;

    invoke-interface {v1}, LWe0;->m0()LVe0;

    move-result-object v1

    invoke-interface {v1, v2}, LVe0;->t(LlM;)LVe0;

    sget-object v3, LKR;->e:LJR;

    invoke-interface {v1, v3}, LVe0;->k(LJR;)LVe0;

    invoke-virtual {v2}, LO;->h()LKU1;

    move-result-object v3

    invoke-interface {v1, v3}, LVe0;->F(LtI0;)LVe0;

    invoke-virtual {v2}, LO;->s0()LhK0;

    move-result-object v2

    invoke-interface {v1, v2}, LVe0;->y(LhK0;)LVe0;

    invoke-interface {v1}, LVe0;->build()LWe0;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v1, LAU1;

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    return-object v1

    :cond_4
    invoke-virtual {v0}, LTC0;->c()LPC0;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v2}, LTC0;->b(Ldx;)LUK0;

    move-result-object v3

    const/4 v7, 0x2

    const/4 v8, 0x0

    const/4 v9, 0x3

    const-string v10, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    if-nez v3, :cond_5

    :goto_1
    const/16 v16, 0x0

    goto/16 :goto_9

    :cond_5
    invoke-static {v3}, LIR;->g(LlM;)LRc0;

    move-result-object v12

    sget-object v13, LM50;->f:LM50;

    const-string v14, "builtIns"

    invoke-static {v13, v14}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v12, v13}, LU81;->k(LRc0;LhI0;)Ldx;

    move-result-object v12

    if-nez v12, :cond_6

    sget-object v12, Ly00;->a:Ly00;

    goto :goto_2

    :cond_6
    sget-object v14, LJA0;->a:Ljava/lang/String;

    invoke-static {v12}, LIR;->h(LlM;)LSc0;

    move-result-object v14

    sget-object v15, LJA0;->k:Ljava/util/HashMap;

    invoke-virtual {v15, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LRc0;

    if-nez v14, :cond_7

    invoke-static {v12}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v12

    check-cast v12, Ljava/util/Collection;

    goto :goto_2

    :cond_7
    invoke-virtual {v13, v14}, LhI0;->j(LRc0;)Ldx;

    move-result-object v13

    new-array v14, v7, [Ldx;

    aput-object v12, v14, v8

    aput-object v13, v14, v5

    invoke-static {v14}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    check-cast v12, Ljava/util/Collection;

    :goto_2
    check-cast v12, Ljava/lang/Iterable;

    invoke-static {v12}, Ltz;->a1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ldx;

    if-nez v13, :cond_8

    goto :goto_1

    :cond_8
    sget v6, LyW1;->c:I

    new-instance v6, Ljava/util/ArrayList;

    const/16 v14, 0xa

    invoke-static {v12, v14}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v15

    invoke-direct {v6, v15}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_3
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_9

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ldx;

    invoke-static {v15}, LIR;->g(LlM;)LRc0;

    move-result-object v15

    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_9
    new-instance v12, LyW1;

    invoke-direct {v12, v8}, LyW1;-><init>(I)V

    invoke-virtual {v12, v6}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    sget-object v6, LJA0;->a:Ljava/lang/String;

    invoke-static {v2}, LGR;->g(LlM;)LSc0;

    move-result-object v6

    sget-object v15, LJA0;->j:Ljava/util/HashMap;

    invoke-virtual {v15, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    invoke-static {v3}, LIR;->g(LlM;)LRc0;

    move-result-object v15

    new-instance v8, Ln2;

    invoke-direct {v8, v14, v3, v13}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v3, v0, LTC0;->e:LsR0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v13, LtR0;

    invoke-direct {v13, v15, v8}, LtR0;-><init>(Ljava/lang/Object;Lte0;)V

    invoke-virtual {v3, v13}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1f

    check-cast v3, Ldx;

    invoke-interface {v3}, Ldx;->O()LaZ0;

    move-result-object v3

    const-string v8, "getUnsubstitutedMemberScope(...)"

    invoke-static {v3, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, LT81;->a:LT81;

    invoke-interface {v3, v1, v8}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_a
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_13

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v13, v8

    check-cast v13, LAU1;

    invoke-virtual {v13}, LYe0;->b()I

    move-result v14

    if-eq v14, v5, :cond_b

    :goto_5
    const/4 v11, 0x0

    const/16 v16, 0x0

    goto/16 :goto_8

    :cond_b
    invoke-virtual {v13}, LYe0;->getVisibility()LJR;

    move-result-object v14

    iget-object v14, v14, LJR;->a:LO3;

    iget-boolean v14, v14, LO3;->b:Z

    if-nez v14, :cond_c

    goto :goto_5

    :cond_c
    invoke-static {v13}, LhI0;->D(LWe0;)Z

    move-result v14

    if-eqz v14, :cond_d

    goto :goto_5

    :cond_d
    invoke-virtual {v13}, LYe0;->g()Ljava/util/Collection;

    move-result-object v14

    check-cast v14, Ljava/lang/Iterable;

    instance-of v15, v14, Ljava/util/Collection;

    if-eqz v15, :cond_f

    move-object v15, v14

    check-cast v15, Ljava/util/Collection;

    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    move-result v15

    if-eqz v15, :cond_f

    :cond_e
    const/16 v16, 0x0

    goto :goto_6

    :cond_f
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :cond_10
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_e

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LWe0;

    invoke-interface {v15}, LlM;->f()LlM;

    move-result-object v15

    const/16 v16, 0x0

    const-string v11, "getContainingDeclaration(...)"

    invoke-static {v15, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v15}, LIR;->g(LlM;)LRc0;

    move-result-object v11

    invoke-virtual {v12, v11}, LyW1;->contains(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_10

    :cond_11
    const/4 v11, 0x0

    goto :goto_8

    :goto_6
    invoke-virtual {v13}, LoM;->f()LlM;

    move-result-object v11

    invoke-static {v11, v10}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, Ldx;

    invoke-static {v13, v9}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v14

    sget-object v15, LWC0;->e:Ljava/util/LinkedHashSet;

    invoke-static {v11, v14}, LY51;->P(Ldx;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v15, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v11

    xor-int/2addr v11, v6

    if-eqz v11, :cond_12

    move v11, v5

    goto :goto_7

    :cond_12
    invoke-static {v13}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    check-cast v11, Ljava/util/Collection;

    sget-object v13, LY81;->f:LY81;

    new-instance v14, LMH;

    const/16 v15, 0x10

    invoke-direct {v14, v0, v15}, LMH;-><init>(Ljava/lang/Object;I)V

    invoke-static {v11, v13, v14}, Laz0;->r(Ljava/util/Collection;LdJ;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    move-result-object v11

    const-string v13, "ifAny(...)"

    invoke-static {v11, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    :goto_7
    if-nez v11, :cond_11

    move v11, v5

    :goto_8
    if-eqz v11, :cond_a

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :cond_13
    const/16 v16, 0x0

    move-object v6, v3

    :goto_9
    check-cast v6, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_14
    :goto_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LAU1;

    invoke-virtual {v6}, LoM;->f()LlM;

    move-result-object v8

    invoke-static {v8, v10}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Ldx;

    invoke-static {v8, v2}, Lgw2;->n(Ldx;Ldx;)LJZ1;

    move-result-object v8

    new-instance v11, LQg2;

    invoke-direct {v11, v8}, LQg2;-><init>(LOg2;)V

    invoke-virtual {v6, v11}, LYe0;->c(LQg2;)LWe0;

    move-result-object v8

    const-string v11, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor"

    invoke-static {v8, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, LAU1;

    invoke-interface {v8}, LWe0;->m0()LVe0;

    move-result-object v8

    invoke-interface {v8, v2}, LVe0;->t(LlM;)LVe0;

    invoke-interface {v2}, Ldx;->s0()LhK0;

    move-result-object v11

    invoke-interface {v8, v11}, LVe0;->y(LhK0;)LVe0;

    invoke-interface {v8}, LVe0;->z()LVe0;

    invoke-virtual {v6}, LoM;->f()LlM;

    move-result-object v11

    invoke-static {v11, v10}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, Ldx;

    invoke-static {v6, v9}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v12

    new-instance v13, LYE1;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    invoke-static {v11}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    check-cast v11, Ljava/util/Collection;

    new-instance v14, LOw2;

    invoke-direct {v14, v0}, LOw2;-><init>(Ljava/lang/Object;)V

    new-instance v15, LcJ;

    invoke-direct {v15, v12, v13, v7}, LcJ;-><init>(Ljava/lang/Object;Ljava/io/Serializable;I)V

    invoke-static {v11, v14, v15}, Laz0;->i(Ljava/util/Collection;LdJ;Luh0;)Ljava/lang/Object;

    move-result-object v11

    const-string v12, "dfs(...)"

    invoke-static {v11, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, LSC0;

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    if-eqz v11, :cond_1a

    if-eq v11, v5, :cond_1d

    if-eq v11, v7, :cond_17

    if-eq v11, v9, :cond_16

    const/4 v6, 0x4

    if-ne v11, v6, :cond_15

    :goto_b
    move-object/from16 v6, v16

    goto/16 :goto_f

    :cond_15
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_16
    iget-object v6, v0, LTC0;->f:LvR0;

    aget-object v11, v4, v7

    invoke-static {v6, v11}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUd;

    invoke-interface {v8, v6}, LVe0;->h(LUd;)LVe0;

    goto/16 :goto_e

    :cond_17
    invoke-virtual {v6}, LmM;->getName()Lo41;

    move-result-object v11

    sget-object v12, LUC0;->a:Lo41;

    invoke-static {v11, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    iget-object v13, v0, LTC0;->g:LsR0;

    if-eqz v12, :cond_18

    invoke-virtual {v6}, LmM;->getName()Lo41;

    move-result-object v6

    invoke-virtual {v6}, Lo41;->b()Ljava/lang/String;

    move-result-object v6

    new-instance v11, Lkotlin/Pair;

    const-string v12, "first"

    invoke-direct {v11, v6, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v13, v11}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUd;

    goto :goto_c

    :cond_18
    sget-object v12, LUC0;->b:Lo41;

    invoke-static {v11, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_19

    invoke-virtual {v6}, LmM;->getName()Lo41;

    move-result-object v6

    invoke-virtual {v6}, Lo41;->b()Ljava/lang/String;

    move-result-object v6

    new-instance v11, Lkotlin/Pair;

    const-string v12, "last"

    invoke-direct {v11, v6, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v13, v11}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUd;

    :goto_c
    invoke-interface {v8, v6}, LVe0;->h(LUd;)LVe0;

    goto :goto_e

    :cond_19
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unexpected name: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, LmM;->getName()Lo41;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1a
    invoke-interface {v2}, Ldx;->k()LN01;

    move-result-object v6

    sget-object v11, LN01;->b:LN01;

    if-ne v6, v11, :cond_1b

    invoke-interface {v2}, Ldx;->b()Lmx;

    move-result-object v6

    sget-object v11, Lmx;->c:Lmx;

    if-eq v6, v11, :cond_1b

    move v6, v5

    goto :goto_d

    :cond_1b
    const/4 v6, 0x0

    :goto_d
    if-eqz v6, :cond_1c

    goto/16 :goto_b

    :cond_1c
    invoke-interface {v8}, LVe0;->f()LVe0;

    :cond_1d
    :goto_e
    invoke-interface {v8}, LVe0;->build()LWe0;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v6, LAU1;

    :goto_f
    if-eqz v6, :cond_14

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_a

    :cond_1e
    return-object v1

    :cond_1f
    const/16 v16, 0x0

    invoke-static {v9}, LsR0;->a(I)V

    throw v16
.end method

.method public final j(Ldx;)Ljava/util/Collection;
    .locals 14

    invoke-interface {p1}, Ldx;->b()Lmx;

    move-result-object v0

    sget-object v1, Lmx;->a:Lmx;

    if-ne v0, v1, :cond_c

    invoke-virtual {p0}, LTC0;->c()LPC0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, p1}, LTC0;->b(Ldx;)LUK0;

    move-result-object v0

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    invoke-static {v0}, LIR;->g(LlM;)LRc0;

    move-result-object v1

    sget-object v2, LM50;->f:LM50;

    invoke-static {v1, v2}, LU81;->k(LRc0;LhI0;)Ldx;

    move-result-object v1

    if-nez v1, :cond_1

    goto/16 :goto_3

    :cond_1
    invoke-static {v1, v0}, Lgw2;->n(Ldx;Ldx;)LJZ1;

    move-result-object v2

    new-instance v3, LQg2;

    invoke-direct {v3, v2}, LQg2;-><init>(LOg2;)V

    iget-object v2, v0, LUK0;->q:LYK0;

    iget-object v2, v2, LYK0;->q:LvR0;

    invoke-virtual {v2}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x3

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-eqz v5, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, LYw;

    move-object v10, v9

    check-cast v10, LYe0;

    invoke-virtual {v10}, LYe0;->getVisibility()LJR;

    move-result-object v11

    iget-object v11, v11, LJR;->a:LO3;

    iget-boolean v11, v11, LO3;->b:Z

    if-eqz v11, :cond_2

    invoke-interface {v1}, Ldx;->d()Ljava/util/Collection;

    move-result-object v11

    const-string v12, "getConstructors(...)"

    invoke-static {v11, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, Ljava/lang/Iterable;

    instance-of v12, v11, Ljava/util/Collection;

    if-eqz v12, :cond_3

    move-object v12, v11

    check-cast v12, Ljava/util/Collection;

    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_4
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_5

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LYw;

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9, v3}, LYw;->X0(LQg2;)LYw;

    move-result-object v13

    invoke-static {v12, v13}, LAj1;->j(Lkt;Lkt;)I

    move-result v12

    if-ne v12, v7, :cond_4

    goto :goto_0

    :cond_5
    :goto_1
    invoke-virtual {v10}, LYe0;->z()Ljava/util/List;

    move-result-object v11

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v11

    if-ne v11, v7, :cond_7

    invoke-virtual {v10}, LYe0;->z()Ljava/util/List;

    move-result-object v7

    const-string v10, "getValueParameters(...)"

    invoke-static {v7, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LMl2;

    check-cast v7, LQl2;

    invoke-virtual {v7}, LQl2;->getType()LtI0;

    move-result-object v7

    invoke-virtual {v7}, LtI0;->r0()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->c()Lzx;

    move-result-object v7

    if-eqz v7, :cond_6

    invoke-static {v7}, LIR;->h(LlM;)LSc0;

    move-result-object v8

    :cond_6
    invoke-static {p1}, LIR;->h(LlM;)LSc0;

    move-result-object v7

    invoke-static {v8, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    goto/16 :goto_0

    :cond_7
    invoke-static {v9}, LhI0;->D(LWe0;)Z

    move-result v7

    if-nez v7, :cond_2

    sget-object v7, LWC0;->f:Ljava/util/LinkedHashSet;

    invoke-static {v9, v6}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v6

    invoke-static {v0, v6}, LY51;->P(Ldx;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v7, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_8
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v4, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LYw;

    move-object v5, v4

    check-cast v5, LYe0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, LQg2;->b:LQg2;

    invoke-virtual {v5, v9}, LYe0;->N0(LQg2;)LXe0;

    move-result-object v5

    iput-object p1, v5, LXe0;->b:LlM;

    invoke-interface {p1}, Ldx;->h()LKU1;

    move-result-object v9

    invoke-virtual {v5, v9}, LXe0;->F(LtI0;)LVe0;

    iput-boolean v7, v5, LXe0;->o:Z

    invoke-virtual {v3}, LQg2;->f()LOg2;

    move-result-object v9

    if-eqz v9, :cond_a

    iput-object v9, v5, LXe0;->a:LOg2;

    sget-object v9, LWC0;->g:Ljava/util/LinkedHashSet;

    invoke-static {v4, v6}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, LY51;->P(Ldx;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v9, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_9

    sget-object v4, LTC0;->h:[LqF0;

    const/4 v9, 0x2

    aget-object v4, v4, v9

    iget-object v9, p0, LTC0;->f:LvR0;

    invoke-static {v9, v4}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUd;

    invoke-virtual {v5, v4}, LXe0;->h(LUd;)LVe0;

    :cond_9
    iget-object v4, v5, LXe0;->x:LYe0;

    invoke-virtual {v4, v5}, LYe0;->K0(LXe0;)LYe0;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, LYw;

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_a
    const/16 p1, 0x25

    invoke-static {p1}, LXe0;->a(I)V

    throw v8

    :cond_b
    return-object v1

    :cond_c
    :goto_3
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method
