.class public final LvE0;
.super LWD0;
.source "SourceFile"

# interfaces
.implements LQe0;
.implements LtE0;
.implements Ljf0;


# static fields
.field public static final synthetic m:[LqF0;


# instance fields
.field public final g:LrE0;

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/Object;

.field public final j:LHF1;

.field public final k:Ljava/lang/Object;

.field public final l:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LvE0;

    const-string v2, "descriptor"

    const-string v3, "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LvE0;->m:[LqF0;

    return-void
.end method

.method public constructor <init>(LrE0;LWe0;)V
    .locals 7

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    move-object v0, p2

    check-cast v0, LmM;

    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v3

    const-string v0, "asString(...)"

    invoke-static {v3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-static {p2}, LtK1;->c(LWe0;)LR81;

    move-result-object v0

    invoke-virtual {v0}, LR81;->j()Ljava/lang/String;

    move-result-object v4

    .line 10
    sget-object v6, Lot;->NO_RECEIVER:Ljava/lang/Object;

    move-object v1, p0

    move-object v2, p1

    move-object v5, p2

    .line 11
    invoke-direct/range {v1 .. v6}, LvE0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;LWe0;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(LrE0;Ljava/lang/String;Ljava/lang/String;LWe0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LWD0;-><init>()V

    .line 2
    iput-object p1, p0, LvE0;->g:LrE0;

    .line 3
    iput-object p3, p0, LvE0;->h:Ljava/lang/String;

    .line 4
    iput-object p5, p0, LvE0;->i:Ljava/lang/Object;

    .line 5
    new-instance p1, Ln2;

    const/16 p3, 0xb

    invoke-direct {p1, p3, p0, p2}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p4, p1}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object p1

    iput-object p1, p0, LvE0;->j:LHF1;

    .line 6
    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, LuE0;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, LuE0;-><init>(LvE0;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, LvE0;->k:Ljava/lang/Object;

    .line 7
    new-instance p2, LuE0;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, LuE0;-><init>(LvE0;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LvE0;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    invoke-static {p1}, Lil2;->b(Ljava/lang/Object;)LvE0;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    iget-object v1, p0, LvE0;->g:LrE0;

    iget-object v2, p1, LvE0;->g:LrE0;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, LvE0;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvE0;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LvE0;->h:Ljava/lang/String;

    iget-object v2, p1, LvE0;->h:Ljava/lang/String;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LvE0;->i:Ljava/lang/Object;

    iget-object p1, p1, LvE0;->i:Ljava/lang/Object;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    return v0
.end method

.method public final getArity()I
    .locals 1

    invoke-virtual {p0}, LvE0;->m()LAt;

    move-result-object v0

    invoke-static {v0}, LsC2;->A(LAt;)I

    move-result v0

    return v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v0

    check-cast v0, LmM;

    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LvE0;->g:LrE0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, LvE0;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, LvE0;->h:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public final invoke()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    .line 1
    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p0, v0}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 3
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 4
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 5
    filled-new-array {p1, p2, p3, p4}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 6
    filled-new-array {p1, p2, p3, p4, p5}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 7
    filled-new-array/range {p1 .. p6}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final isExternal()Z
    .locals 1

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v0

    invoke-interface {v0}, LQY0;->isExternal()Z

    move-result v0

    return v0
.end method

.method public final isInfix()Z
    .locals 1

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v0

    invoke-interface {v0}, LWe0;->isInfix()Z

    move-result v0

    return v0
.end method

.method public final isInline()Z
    .locals 1

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v0

    invoke-interface {v0}, LWe0;->isInline()Z

    move-result v0

    return v0
.end method

.method public final isOperator()Z
    .locals 1

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v0

    invoke-interface {v0}, LWe0;->isOperator()Z

    move-result v0

    return v0
.end method

.method public final isSuspend()Z
    .locals 1

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v0

    invoke-interface {v0}, LWe0;->isSuspend()Z

    move-result v0

    return v0
.end method

.method public final k(Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LfC;Ljava/lang/Integer;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Le11;->a:Le11;

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    move-object v7, p7

    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final m()LAt;
    .locals 1

    iget-object v0, p0, LvE0;->k:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAt;

    return-object v0
.end method

.method public final n()LrE0;
    .locals 1

    iget-object v0, p0, LvE0;->g:LrE0;

    return-object v0
.end method

.method public final o()LAt;
    .locals 1

    iget-object v0, p0, LvE0;->l:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAt;

    return-object v0
.end method

.method public final bridge synthetic p()Lmt;
    .locals 1

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v0

    return-object v0
.end method

.method public final s()Z
    .locals 2

    iget-object v0, p0, LvE0;->i:Ljava/lang/Object;

    sget-object v1, Lot;->NO_RECEIVER:Ljava/lang/Object;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final t(Ljava/lang/reflect/Constructor;LWe0;Z)LRt;
    .locals 10

    iget-object v2, p0, LvE0;->i:Ljava/lang/Object;

    const-string v3, "getGenericParameterTypes(...)"

    const-string v4, "getDeclaringClass(...)"

    const-string v5, "constructor"

    const/4 v6, 0x0

    if-nez p3, :cond_9

    instance-of v7, p2, LYw;

    if-eqz v7, :cond_0

    move-object v0, p2

    check-cast v0, LYw;

    goto :goto_0

    :cond_0
    move-object v0, v6

    :goto_0
    if-nez v0, :cond_1

    goto/16 :goto_2

    :cond_1
    move-object v7, v0

    check-cast v7, LYe0;

    invoke-virtual {v7}, LYe0;->getVisibility()LJR;

    move-result-object v8

    invoke-static {v8}, LKR;->e(LJR;)Z

    move-result v8

    if-eqz v8, :cond_2

    goto/16 :goto_2

    :cond_2
    invoke-virtual {v0}, LYw;->U()Ldx;

    move-result-object v8

    const-string v9, "getConstructedClass(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Lxw0;->f(LlM;)Z

    move-result v8

    if-eqz v8, :cond_3

    goto/16 :goto_2

    :cond_3
    invoke-virtual {v0}, LYw;->U()Ldx;

    move-result-object v0

    invoke-static {v0}, LGR;->p(LlM;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto/16 :goto_2

    :cond_4
    invoke-virtual {v7}, LYe0;->z()Ljava/util/List;

    move-result-object v0

    const-string v7, "getValueParameters(...)"

    invoke-static {v0, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    instance-of v7, v0, Ljava/util/Collection;

    if-eqz v7, :cond_5

    move-object v7, v0

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_5

    goto :goto_2

    :cond_5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LMl2;

    check-cast v7, LQl2;

    invoke-virtual {v7}, LQl2;->getType()LtI0;

    move-result-object v7

    const-string v8, "getType(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7}, Lfk0;->i0(LtI0;)Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-virtual {p0}, LvE0;->s()Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v0, LBt;

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v3

    invoke-static {v2, v3}, Ls81;->s(Ljava/lang/Object;Lmt;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v0, p1, v2, v3}, LBt;-><init>(Ljava/lang/reflect/Constructor;Ljava/lang/Object;I)V

    return-object v0

    :cond_7
    new-instance v0, LCt;

    invoke-static {p1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v3, v4

    const/4 v5, 0x0

    const/4 v7, 0x1

    if-gt v3, v7, :cond_8

    new-array v3, v5, [Ljava/lang/reflect/Type;

    goto :goto_1

    :cond_8
    array-length v3, v4

    sub-int/2addr v3, v7

    invoke-static {v4, v5, v3}, Lli;->o0([Ljava/lang/Object;II)[Ljava/lang/Object;

    move-result-object v3

    :goto_1
    move-object v4, v3

    check-cast v4, [Ljava/lang/reflect/Type;

    const/4 v5, 0x0

    move-object v1, p1

    move-object v3, v6

    invoke-direct/range {v0 .. v5}, LCt;-><init>(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;I)V

    return-object v0

    :cond_9
    :goto_2
    invoke-virtual {p0}, LvE0;->s()Z

    move-result v0

    if-eqz v0, :cond_a

    new-instance v0, LBt;

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v3

    invoke-static {v2, v3}, Ls81;->s(Ljava/lang/Object;Lmt;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x1

    invoke-direct {v0, p1, v2, v3}, LBt;-><init>(Ljava/lang/reflect/Constructor;Ljava/lang/Object;I)V

    return-object v0

    :cond_a
    new-instance v0, LCt;

    invoke-static {p1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v5

    if-eqz v5, :cond_b

    invoke-virtual {v4}, Ljava/lang/Class;->getModifiers()I

    move-result v4

    invoke-static {v4}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v4

    if-nez v4, :cond_b

    move-object v6, v5

    :cond_b
    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x1

    move-object v1, p1

    move-object v3, v6

    invoke-direct/range {v0 .. v5}, LCt;-><init>(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;I)V

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    sget-object v0, LPF1;->a:LBR;

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v0

    invoke-static {v0}, LPF1;->b(LWe0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u(Ljava/lang/reflect/Method;Z)LQt;
    .locals 5

    invoke-virtual {p0}, LvE0;->s()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, LNt;

    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-interface {v1}, Lkt;->E()LhK0;

    move-result-object v1

    iget-object v2, p0, LvE0;->i:Ljava/lang/Object;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LhK0;->getType()LtI0;

    move-result-object v1

    invoke-static {v1}, Lxw0;->c(LtI0;)Z

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_0

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v1

    const-string v4, "getParameterTypes(...)"

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lli;->w0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Class;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Class;->isInterface()Z

    move-result v1

    if-ne v1, v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LvE0;->v()LWe0;

    move-result-object v1

    invoke-static {v2, v1}, Ls81;->s(Ljava/lang/Object;Lmt;)Ljava/lang/Object;

    move-result-object v2

    :goto_0
    invoke-direct {v0, p1, p2, v2}, LNt;-><init>(Ljava/lang/reflect/Method;ZLjava/lang/Object;)V

    return-object v0

    :cond_1
    new-instance p2, LPt;

    const/4 v0, 0x2

    invoke-direct {p2, p1, v0}, LPt;-><init>(Ljava/lang/reflect/Method;I)V

    return-object p2
.end method

.method public final v()LWe0;
    .locals 2

    sget-object v0, LvE0;->m:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v0, p0, LvE0;->j:LHF1;

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LWe0;

    return-object v0
.end method
