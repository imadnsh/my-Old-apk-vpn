.class public final LUK0;
.super Lex;
.source "SourceFile"

# interfaces
.implements LfA0;


# instance fields
.field public final g:LTs;

.field public final h:LnF1;

.field public final i:Ldx;

.field public final j:LTs;

.field public final k:Lv42;

.field public final l:Lmx;

.field public final m:LN01;

.field public final n:LO3;

.field public final o:Z

.field public final p:LVR;

.field public final q:LYK0;

.field public final r:LwM1;

.field public final s:LAw0;

.field public final t:LnL0;

.field public final u:LSK0;

.field public final v:LvR0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    const-string v5, "notifyAll"

    const-string v6, "toString"

    const-string v0, "equals"

    const-string v1, "hashCode"

    const-string v2, "getClass"

    const-string v3, "wait"

    const-string v4, "notify"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(LTs;LlM;LnF1;Ldx;)V
    .locals 9

    const-string v0, "outerContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containingDeclaration"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jClass"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v1, v0, LsA0;->a:LV02;

    invoke-virtual {p3}, LnF1;->e()Lo41;

    move-result-object v2

    iget-object v0, v0, LsA0;->j:LU81;

    invoke-virtual {v0, p3}, LU81;->m(LlA0;)LsK1;

    move-result-object v0

    invoke-direct {p0, v1, p2, v2, v0}, Lex;-><init>(LV02;LlM;Lo41;LIX1;)V

    iput-object p1, p0, LUK0;->g:LTs;

    iput-object p3, p0, LUK0;->h:LnF1;

    iput-object p4, p0, LUK0;->i:Ldx;

    const/4 p2, 0x4

    invoke-static {p1, p0, p3, p2}, LFB1;->R(LTs;Lpx;LnF1;I)LTs;

    move-result-object v1

    iput-object v1, p0, LUK0;->j:LTs;

    iget-object p1, v1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object p2, p1, LsA0;->a:LV02;

    iget-object v0, p1, LsA0;->g:LeZ;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LTK0;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, LTK0;-><init>(LUK0;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LUK0;->k:Lv42;

    iget-object v0, p3, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->isAnnotation()Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v2, Lmx;->e:Lmx;

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Class;->isInterface()Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v2, Lmx;->b:Lmx;

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Class;->isEnum()Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object v2, Lmx;->c:Lmx;

    goto :goto_0

    :cond_2
    sget-object v2, Lmx;->a:Lmx;

    :goto_0
    iput-object v2, p0, LUK0;->l:Lmx;

    invoke-virtual {v0}, Ljava/lang/Class;->isAnnotation()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-nez v2, :cond_d

    invoke-virtual {v0}, Ljava/lang/Class;->isEnum()Z

    move-result v2

    if-eqz v2, :cond_3

    goto/16 :goto_7

    :cond_3
    sget-object v2, LN01;->a:LZ81;

    const-string v6, "clazz"

    invoke-static {v0, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LHP;->A()LTs;

    move-result-object v7

    iget-object v7, v7, LTs;->b:Ljava/lang/Object;

    check-cast v7, Ljava/lang/reflect/Method;

    const-string v8, "null cannot be cast to non-null type kotlin.Boolean"

    if-nez v7, :cond_4

    move-object v7, v3

    goto :goto_1

    :cond_4
    invoke-virtual {v7, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/Boolean;

    :goto_1
    if-eqz v7, :cond_5

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    goto :goto_2

    :cond_5
    move v7, v4

    :goto_2
    invoke-static {v0, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LHP;->A()LTs;

    move-result-object v6

    iget-object v6, v6, LTs;->b:Ljava/lang/Object;

    check-cast v6, Ljava/lang/reflect/Method;

    if-nez v6, :cond_6

    move-object v6, v3

    goto :goto_3

    :cond_6
    invoke-virtual {v6, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/Boolean;

    :goto_3
    if-eqz v6, :cond_7

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    goto :goto_4

    :cond_7
    move v6, v4

    :goto_4
    if-nez v6, :cond_9

    invoke-virtual {v0}, Ljava/lang/Class;->getModifiers()I

    move-result v6

    invoke-static {v6}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    move-result v6

    if-nez v6, :cond_9

    invoke-virtual {v0}, Ljava/lang/Class;->isInterface()Z

    move-result v6

    if-eqz v6, :cond_8

    goto :goto_5

    :cond_8
    move v6, v4

    goto :goto_6

    :cond_9
    :goto_5
    move v6, v5

    :goto_6
    invoke-virtual {v0}, Ljava/lang/Class;->getModifiers()I

    move-result v8

    invoke-static {v8}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    move-result v8

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v7, :cond_a

    sget-object v2, LN01;->c:LN01;

    goto :goto_8

    :cond_a
    if-eqz v6, :cond_b

    sget-object v2, LN01;->e:LN01;

    goto :goto_8

    :cond_b
    if-nez v8, :cond_c

    sget-object v2, LN01;->d:LN01;

    goto :goto_8

    :cond_c
    sget-object v2, LN01;->b:LN01;

    goto :goto_8

    :cond_d
    :goto_7
    sget-object v2, LN01;->b:LN01;

    :goto_8
    iput-object v2, p0, LUK0;->m:LN01;

    invoke-virtual {v0}, Ljava/lang/Class;->getModifiers()I

    move-result v2

    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    move-result v6

    if-eqz v6, :cond_e

    sget-object v2, LFp2;->d:LFp2;

    goto :goto_9

    :cond_e
    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isPrivate(I)Z

    move-result v6

    if-eqz v6, :cond_f

    sget-object v2, LCp2;->d:LCp2;

    goto :goto_9

    :cond_f
    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isProtected(I)Z

    move-result v6

    if-eqz v6, :cond_11

    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v2

    if-eqz v2, :cond_10

    sget-object v2, LYA0;->d:LYA0;

    goto :goto_9

    :cond_10
    sget-object v2, LXA0;->d:LXA0;

    goto :goto_9

    :cond_11
    sget-object v2, LWA0;->d:LWA0;

    :goto_9
    iput-object v2, p0, LUK0;->n:LO3;

    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v2

    if-eqz v2, :cond_12

    new-instance v3, LnF1;

    invoke-direct {v3, v2}, LnF1;-><init>(Ljava/lang/Class;)V

    :cond_12
    if-eqz v3, :cond_13

    invoke-virtual {v0}, Ljava/lang/Class;->getModifiers()I

    move-result v0

    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v0

    if-nez v0, :cond_13

    move v0, v5

    goto :goto_a

    :cond_13
    move v0, v4

    :goto_a
    iput-boolean v0, p0, LUK0;->o:Z

    new-instance v0, LVR;

    invoke-direct {v0, p0}, LVR;-><init>(LUK0;)V

    iput-object v0, p0, LUK0;->p:LVR;

    new-instance v0, LYK0;

    if-eqz p4, :cond_14

    move v4, v5

    :cond_14
    const/4 v5, 0x0

    move-object v2, p0

    move-object v3, p3

    invoke-direct/range {v0 .. v5}, LYK0;-><init>(LTs;Ldx;LnF1;ZLYK0;)V

    iput-object v0, v2, LUK0;->q:LYK0;

    sget-object p3, LwM1;->d:Ltd1;

    iget-object p1, p1, LsA0;->u:LK81;

    check-cast p1, LL81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LH;

    const/16 p4, 0x12

    invoke-direct {p1, p0, p4}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p3, "storageManager"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p3, LwM1;

    invoke-direct {p3, p0, p2, p1}, LwM1;-><init>(LO;LV02;Lkotlin/jvm/functions/Function1;)V

    iput-object p3, v2, LUK0;->r:LwM1;

    new-instance p1, LAw0;

    invoke-direct {p1, v0}, LAw0;-><init>(LaZ0;)V

    iput-object p1, v2, LUK0;->s:LAw0;

    new-instance p1, LnL0;

    invoke-direct {p1, v1, v3, p0}, LnL0;-><init>(LTs;LnF1;LUK0;)V

    iput-object p1, v2, LUK0;->t:LnL0;

    invoke-static {v1, v3}, LY51;->M(LTs;LbA0;)LSK0;

    move-result-object p1

    iput-object p1, v2, LUK0;->u:LSK0;

    new-instance p1, LTK0;

    const/4 p3, 0x1

    invoke-direct {p1, p0, p3}, LTK0;-><init>(LUK0;I)V

    check-cast p2, LyR0;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p3, LvR0;

    invoke-direct {p3, p2, p1}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p3, v2, LUK0;->v:LvR0;

    return-void
.end method


# virtual methods
.method public final G(LzI0;)LaZ0;
    .locals 2

    iget-object p1, p0, LUK0;->r:LwM1;

    iget-object v0, p1, LwM1;->a:LO;

    invoke-static {v0}, LIR;->j(LlM;)Ls11;

    iget-object p1, p1, LwM1;->c:LvR0;

    sget-object v0, LwM1;->e:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-static {p1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LaZ0;

    check-cast p1, LYK0;

    return-object p1
.end method

.method public final M()LaZ0;
    .locals 1

    iget-object v0, p0, LUK0;->s:LAw0;

    return-object v0
.end method

.method public final N()LAl2;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final O()LaZ0;
    .locals 1

    invoke-super {p0}, LO;->O()LaZ0;

    move-result-object v0

    check-cast v0, LYK0;

    return-object v0
.end method

.method public final P()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final S()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final V()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final Z()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final a0()LaZ0;
    .locals 1

    iget-object v0, p0, LUK0;->t:LnL0;

    return-object v0
.end method

.method public final b()Lmx;
    .locals 1

    iget-object v0, p0, LUK0;->l:Lmx;

    return-object v0
.end method

.method public final d()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, LUK0;->q:LYK0;

    iget-object v0, v0, LYK0;->q:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/util/Collection;

    return-object v0
.end method

.method public final getAnnotations()LUd;
    .locals 1

    iget-object v0, p0, LUK0;->u:LSK0;

    return-object v0
.end method

.method public final getVisibility()LJR;
    .locals 3

    sget-object v0, LKR;->a:LJR;

    iget-object v1, p0, LUK0;->n:LO3;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LUK0;->h:LnF1;

    iget-object v0, v0, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v2, LnF1;

    invoke-direct {v2, v0}, LnF1;-><init>(Ljava/lang/Class;)V

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-nez v2, :cond_1

    sget-object v0, LkA0;->a:LJR;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0

    :cond_1
    invoke-static {v1}, LpY0;->K(LO3;)LJR;

    move-result-object v0

    return-object v0
.end method

.method public final i()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LUK0;->v:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final isInline()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final k()LN01;
    .locals 1

    iget-object v0, p0, LUK0;->m:LN01;

    return-object v0
.end method

.method public final l()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final l0()LYK0;
    .locals 1

    invoke-super {p0}, LO;->O()LaZ0;

    move-result-object v0

    check-cast v0, LYK0;

    return-object v0
.end method

.method public final o()Lig2;
    .locals 1

    iget-object v0, p0, LUK0;->p:LVR;

    return-object v0
.end method

.method public final p0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final r()Z
    .locals 1

    iget-boolean v0, p0, LUK0;->o:Z

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Lazy Java class "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, LIR;->h(LlM;)LSc0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final v()LYw;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
