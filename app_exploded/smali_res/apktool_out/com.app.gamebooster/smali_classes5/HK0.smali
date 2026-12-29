.class public final LHK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdO1;


# static fields
.field public static final w:LPH1;


# instance fields
.field public final a:LQO;

.field public b:Z

.field public c:LwK0;

.field public final d:LzK0;

.field public final e:LOl1;

.field public final f:Lt31;

.field public g:F

.field public final h:LFP;

.field public final i:Z

.field public j:Landroidx/compose/ui/node/LayoutNode;

.field public final k:LEK0;

.field public final l:Lpl;

.field public final m:LBL0;

.field public final n:LxZ1;

.field public final o:LSL0;

.field public final p:LQ71;

.field public final q:LPL0;

.field public final r:LV31;

.field public final s:LV31;

.field public final t:LOl1;

.field public final u:LOl1;

.field public final v:LbA2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LIG;

    const/16 v1, 0xe

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LIG;-><init>(IB)V

    new-instance v1, LSB0;

    const/4 v2, 0x3

    invoke-direct {v1, v2}, LSB0;-><init>(I)V

    invoke-static {v0, v1}, Lth0;->H(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)LPH1;

    move-result-object v0

    sput-object v0, LHK0;->w:LPH1;

    return-void
.end method

.method public constructor <init>(II)V
    .locals 4

    new-instance v0, LQO;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, -0x1

    iput v1, v0, LQO;->a:I

    new-instance v2, LX31;

    const/16 v3, 0x10

    new-array v3, v3, [LRL0;

    invoke-direct {v2, v3}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object v2, v0, LQO;->e:Ljava/lang/Object;

    iput v1, v0, LQO;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LHK0;->a:LQO;

    new-instance v0, LzK0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p2, v1}, LzK0;-><init>(III)V

    iput-object v0, p0, LHK0;->d:LzK0;

    sget-object p2, LKK0;->a:LwK0;

    sget-object v0, LY81;->g:LY81;

    new-instance v1, LOl1;

    invoke-direct {v1, p2, v0}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object v1, p0, LHK0;->e:LOl1;

    new-instance p2, Lt31;

    invoke-direct {p2}, Lt31;-><init>()V

    iput-object p2, p0, LHK0;->f:Lt31;

    new-instance p2, Lk0;

    const/16 v0, 0x16

    invoke-direct {p2, p0, v0}, Lk0;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LFP;

    invoke-direct {v0, p2}, LFP;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object v0, p0, LHK0;->h:LFP;

    const/4 p2, 0x1

    iput-boolean p2, p0, LHK0;->i:Z

    new-instance p2, LEK0;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, LEK0;-><init>(LdO1;I)V

    iput-object p2, p0, LHK0;->k:LEK0;

    new-instance p2, Lpl;

    invoke-direct {p2}, Lpl;-><init>()V

    iput-object p2, p0, LHK0;->l:Lpl;

    new-instance p2, LBL0;

    invoke-direct {p2}, LBL0;-><init>()V

    iput-object p2, p0, LHK0;->m:LBL0;

    new-instance p2, LxZ1;

    const/16 v0, 0x14

    invoke-direct {p2, v0}, LxZ1;-><init>(I)V

    iput-object p2, p0, LHK0;->n:LxZ1;

    new-instance p2, LSL0;

    new-instance v0, LDK0;

    invoke-direct {v0, p0, p1}, LDK0;-><init>(LHK0;I)V

    invoke-direct {p2, v0}, LSL0;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object p2, p0, LHK0;->o:LSL0;

    new-instance p1, LQ71;

    invoke-direct {p1, p0}, LQ71;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LHK0;->p:LQ71;

    new-instance p1, LPL0;

    invoke-direct {p1}, LPL0;-><init>()V

    iput-object p1, p0, LHK0;->q:LPL0;

    invoke-static {}, Lje0;->p()LV31;

    move-result-object p1

    iput-object p1, p0, LHK0;->r:LV31;

    invoke-static {}, Lje0;->p()LV31;

    move-result-object p1

    iput-object p1, p0, LHK0;->s:LV31;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, LHK0;->t:LOl1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LHK0;->u:LOl1;

    new-instance p1, LbA2;

    const/16 p2, 0x13

    invoke-direct {p1, p2}, LbA2;-><init>(I)V

    iput-object p1, p0, LHK0;->v:LbA2;

    return-void
.end method

.method public static i(LHK0;ILP32;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LGK0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LGK0;-><init>(LHK0;ILyF;)V

    sget-object p1, LZ31;->a:LZ31;

    invoke-virtual {p0, p1, v0, p2}, LHK0;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, LHK0;->h:LFP;

    invoke-virtual {v0}, LFP;->a()Z

    move-result v0

    return v0
.end method

.method public final b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, LFK0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LFK0;

    iget v1, v0, LFK0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LFK0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LFK0;

    invoke-direct {v0, p0, p3}, LFK0;-><init>(LHK0;LAF;)V

    :goto_0
    iget-object p3, v0, LFK0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LFK0;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LFK0;->g:LP32;

    move-object p2, p1

    check-cast p2, Lkotlin/jvm/functions/Function2;

    iget-object p1, v0, LFK0;->f:LZ31;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, LHK0;->e:LOl1;

    invoke-virtual {p3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p3

    sget-object v2, LKK0;->a:LwK0;

    if-ne p3, v2, :cond_4

    iput-object p1, v0, LFK0;->f:LZ31;

    move-object p3, p2

    check-cast p3, LP32;

    iput-object p3, v0, LFK0;->g:LP32;

    iput v4, v0, LFK0;->j:I

    iget-object p3, p0, LHK0;->l:Lpl;

    invoke-virtual {p3, v0}, Lpl;->d(LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    const/4 p3, 0x0

    iput-object p3, v0, LFK0;->f:LZ31;

    iput-object p3, v0, LFK0;->g:LP32;

    iput v3, v0, LFK0;->j:I

    iget-object p3, p0, LHK0;->h:LFP;

    invoke-virtual {p3, p1, p2, v0}, LFP;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LHK0;->u:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, LHK0;->t:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e(F)F
    .locals 1

    iget-object v0, p0, LHK0;->h:LFP;

    invoke-virtual {v0, p1}, LFP;->e(F)F

    move-result p1

    return p1
.end method

.method public final f(LwK0;ZZ)V
    .locals 11

    iget-object v0, p1, LwK0;->m:Ljava/lang/Object;

    iget v1, p1, LwK0;->p:I

    iget v2, p1, LwK0;->b:I

    iget-object v3, p1, LwK0;->a:LyK0;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v4

    iget-object v5, p0, LHK0;->o:LSL0;

    iput v4, v5, LSL0;->e:I

    if-nez p2, :cond_0

    iget-boolean v4, p0, LHK0;->b:Z

    if-eqz v4, :cond_0

    iput-object p1, p0, LHK0;->c:LwK0;

    return-void

    :cond_0
    const/4 v4, 0x1

    if-eqz p2, :cond_1

    iput-boolean v4, p0, LHK0;->b:Z

    :cond_1
    iget v5, p0, LHK0;->g:F

    iget v6, p1, LwK0;->d:F

    sub-float/2addr v5, v6

    iput v5, p0, LHK0;->g:F

    iget-object v5, p0, LHK0;->e:LOl1;

    invoke-virtual {v5, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v5, 0x0

    if-eqz v3, :cond_2

    iget v6, v3, LyK0;->a:I

    goto :goto_0

    :cond_2
    move v6, v5

    :goto_0
    if-nez v6, :cond_4

    if-eqz v2, :cond_3

    goto :goto_1

    :cond_3
    move v6, v5

    goto :goto_2

    :cond_4
    :goto_1
    move v6, v4

    :goto_2
    iget-object v7, p0, LHK0;->u:LOl1;

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v7, v6}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-boolean v6, p1, LwK0;->c:Z

    iget-object v7, p0, LHK0;->t:LOl1;

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v7, v6}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v6, p0, LHK0;->d:LzK0;

    const/4 v7, 0x0

    if-eqz p3, :cond_7

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    int-to-float p3, v2

    cmpl-float p3, p3, v7

    if-ltz p3, :cond_5

    goto :goto_3

    :cond_5
    move v4, v5

    :goto_3
    if-nez v4, :cond_6

    const-string p3, "scrollOffset should be non-negative"

    invoke-static {p3}, Lvw0;->c(Ljava/lang/String;)V

    :cond_6
    iget-object p3, v6, LzK0;->c:LLl1;

    invoke-virtual {p3, v2}, LLl1;->i(I)V

    goto/16 :goto_b

    :cond_7
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v3, :cond_8

    iget-object p3, v3, LyK0;->b:[LxK0;

    invoke-static {p3}, Lli;->w0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LxK0;

    if-eqz p3, :cond_8

    iget-object p3, p3, LxK0;->b:Ljava/lang/Object;

    goto :goto_4

    :cond_8
    const/4 p3, 0x0

    :goto_4
    iput-object p3, v6, LzK0;->e:Ljava/lang/Object;

    iget-boolean p3, v6, LzK0;->d:Z

    if-nez p3, :cond_9

    if-lez v1, :cond_d

    :cond_9
    iput-boolean v4, v6, LzK0;->d:Z

    int-to-float p3, v2

    cmpl-float p3, p3, v7

    if-ltz p3, :cond_a

    move p3, v4

    goto :goto_5

    :cond_a
    move p3, v5

    :goto_5
    if-nez p3, :cond_b

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v8, "scrollOffset should be non-negative ("

    invoke-direct {p3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v8, 0x29

    invoke-virtual {p3, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3}, Lvw0;->c(Ljava/lang/String;)V

    :cond_b
    if-eqz v3, :cond_c

    iget-object p3, v3, LyK0;->b:[LxK0;

    invoke-static {p3}, Lli;->w0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LxK0;

    if-eqz p3, :cond_c

    iget p3, p3, LxK0;->a:I

    goto :goto_6

    :cond_c
    move p3, v5

    :goto_6
    invoke-virtual {v6, p3, v2}, LzK0;->a(II)V

    :cond_d
    iget-boolean p3, p0, LHK0;->i:Z

    if-eqz p3, :cond_14

    iget-object p3, p0, LHK0;->a:LQO;

    iget-object v2, p3, LQO;->e:Ljava/lang/Object;

    check-cast v2, LX31;

    iget v3, p3, LQO;->a:I

    iget-boolean v6, p3, LQO;->b:Z

    const/4 v8, -0x1

    if-eq v3, v8, :cond_f

    move-object v9, v0

    check-cast v9, Ljava/util/Collection;

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_f

    invoke-static {p1, v6}, LQO;->c(LwK0;Z)I

    move-result v6

    if-eq v3, v6, :cond_f

    iput v8, p3, LQO;->a:I

    iget-object v3, v2, LX31;->a:[Ljava/lang/Object;

    iget v6, v2, LX31;->c:I

    move v9, v5

    :goto_7
    if-ge v9, v6, :cond_e

    aget-object v10, v3, v9

    check-cast v10, LRL0;

    invoke-interface {v10}, LRL0;->cancel()V

    add-int/lit8 v9, v9, 0x1

    goto :goto_7

    :cond_e
    invoke-virtual {v2}, LX31;->h()V

    :cond_f
    iget v3, p3, LQO;->c:I

    if-eq v3, v8, :cond_13

    iget v6, p3, LQO;->d:F

    cmpg-float v6, v6, v7

    if-nez v6, :cond_10

    goto :goto_a

    :cond_10
    if-eq v3, v1, :cond_13

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_13

    iget v0, p3, LQO;->d:F

    cmpg-float v0, v0, v7

    if-gez v0, :cond_11

    move v0, v4

    goto :goto_8

    :cond_11
    move v0, v5

    :goto_8
    invoke-static {p1, v0}, LQO;->c(LwK0;Z)I

    move-result v0

    iget v3, p3, LQO;->d:F

    cmpg-float v3, v3, v7

    if-gez v3, :cond_12

    goto :goto_9

    :cond_12
    move v4, v5

    :goto_9
    invoke-static {p1, v4}, LQO;->a(LwK0;Z)I

    move-result v3

    if-ltz v3, :cond_13

    if-ge v3, v1, :cond_13

    iget v3, p3, LQO;->a:I

    if-eq v0, v3, :cond_13

    if-ltz v0, :cond_13

    iput v0, p3, LQO;->a:I

    invoke-virtual {v2}, LX31;->h()V

    iget-object v3, p0, LHK0;->p:LQ71;

    invoke-virtual {v3, v0}, LQ71;->z(I)Ljava/util/ArrayList;

    move-result-object v0

    iget v3, v2, LX31;->c:I

    invoke-virtual {v2, v3, v0}, LX31;->d(ILjava/util/List;)V

    :cond_13
    :goto_a
    iput v1, p3, LQO;->c:I

    :cond_14
    :goto_b
    if-eqz p2, :cond_15

    iget p2, p1, LwK0;->f:F

    iget-object p3, p1, LwK0;->i:LcR;

    iget-object p1, p1, LwK0;->h:LSG;

    iget-object v0, p0, LHK0;->v:LbA2;

    invoke-virtual {v0, p2, p3, p1}, LbA2;->W(FLcR;LSG;)V

    :cond_15
    return-void
.end method

.method public final g()LwK0;
    .locals 1

    iget-object v0, p0, LHK0;->e:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LwK0;

    return-object v0
.end method

.method public final h(FLwK0;)V
    .locals 11

    iget-boolean v0, p0, LHK0;->i:Z

    if-eqz v0, :cond_6

    iget-object v0, p0, LHK0;->a:LQO;

    iget-object v1, v0, LQO;->e:Ljava/lang/Object;

    check-cast v1, LX31;

    iget-object v2, p2, LwK0;->m:Ljava/lang/Object;

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_5

    const/4 v2, 0x0

    cmpg-float v2, p1, v2

    const/4 v3, 0x0

    if-gez v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    invoke-static {p2, v2}, LQO;->c(LwK0;Z)I

    move-result v4

    invoke-static {p2, v2}, LQO;->a(LwK0;Z)I

    move-result v5

    if-ltz v5, :cond_5

    iget-object v6, p2, LwK0;->q:LFg1;

    iget-object v7, p2, LwK0;->m:Ljava/lang/Object;

    iget v8, p2, LwK0;->p:I

    if-ge v5, v8, :cond_5

    iget v5, v0, LQO;->a:I

    if-eq v4, v5, :cond_2

    if-ltz v4, :cond_2

    iget-boolean v5, v0, LQO;->b:Z

    if-eq v5, v2, :cond_1

    iget-object v5, v1, LX31;->a:[Ljava/lang/Object;

    iget v8, v1, LX31;->c:I

    move v9, v3

    :goto_1
    if-ge v9, v8, :cond_1

    aget-object v10, v5, v9

    check-cast v10, LRL0;

    invoke-interface {v10}, LRL0;->cancel()V

    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_1
    iput-boolean v2, v0, LQO;->b:Z

    iput v4, v0, LQO;->a:I

    invoke-virtual {v1}, LX31;->h()V

    iget-object v5, p0, LHK0;->p:LQ71;

    invoke-virtual {v5, v4}, LQ71;->z(I)Ljava/util/ArrayList;

    move-result-object v4

    iget v5, v1, LX31;->c:I

    invoke-virtual {v1, v5, v4}, LX31;->d(ILjava/util/List;)V

    :cond_2
    if-eqz v2, :cond_4

    invoke-static {v7}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LxK0;

    sget-object v4, LFg1;->a:LFg1;

    if-ne v6, v4, :cond_3

    iget-wide v4, v2, LxK0;->n:J

    const-wide v7, 0xffffffffL

    and-long/2addr v4, v7

    :goto_2
    long-to-int v4, v4

    goto :goto_3

    :cond_3
    iget-wide v4, v2, LxK0;->n:J

    const/16 v7, 0x20

    shr-long/2addr v4, v7

    goto :goto_2

    :goto_3
    iget v5, p2, LwK0;->s:I

    invoke-static {v2, v6}, LU51;->B(LxK0;LFg1;)I

    move-result v2

    add-int/2addr v2, v4

    add-int/2addr v2, v5

    iget p2, p2, LwK0;->o:I

    sub-int/2addr v2, p2

    int-to-float p2, v2

    neg-float v2, p1

    cmpg-float p2, p2, v2

    if-gez p2, :cond_5

    iget-object p2, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    :goto_4
    if-ge v3, v1, :cond_5

    aget-object v2, p2, v3

    check-cast v2, LRL0;

    invoke-interface {v2}, LRL0;->a()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_4
    invoke-static {v7}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LxK0;

    iget p2, p2, LwK0;->n:I

    invoke-static {v2, v6}, LU51;->B(LxK0;LFg1;)I

    move-result v2

    sub-int/2addr p2, v2

    int-to-float p2, p2

    cmpg-float p2, p2, p1

    if-gez p2, :cond_5

    iget-object p2, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    :goto_5
    if-ge v3, v1, :cond_5

    aget-object v2, p2, v3

    check-cast v2, LRL0;

    invoke-interface {v2}, LRL0;->a()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :cond_5
    iput p1, v0, LQO;->d:F

    :cond_6
    return-void
.end method
