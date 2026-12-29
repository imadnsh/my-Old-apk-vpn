.class public abstract LXk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdO1;


# instance fields
.field public A:J

.field public final B:LPL0;

.field public final C:LV31;

.field public final D:LV31;

.field public final E:LOl1;

.field public final F:LOl1;

.field public final G:LOl1;

.field public final H:LOl1;

.field public a:Z

.field public b:LKk1;

.field public final c:LOl1;

.field public final d:LjG0;

.field public e:I

.field public f:I

.field public g:J

.field public h:J

.field public i:F

.field public j:F

.field public final k:LFP;

.field public final l:Z

.field public m:I

.field public n:LRL0;

.field public o:Z

.field public final p:LOl1;

.field public q:LcR;

.field public final r:Lt31;

.field public final s:LLl1;

.field public final t:LLl1;

.field public final u:LSL0;

.field public final v:LAk1;

.field public final w:LxZ1;

.field public final x:Lpl;

.field public final y:LOl1;

.field public final z:LEK0;


# direct methods
.method public constructor <init>(IF)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    float-to-double v0, p2

    const-wide/high16 v2, -0x4020000000000000L    # -0.5

    cmpg-double v2, v2, v0

    if-gtz v2, :cond_0

    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    cmpg-double v0, v0, v2

    if-gtz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "currentPageOffsetFraction "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, " is not within the range -0.5 to 0.5"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lvw0;->a(Ljava/lang/String;)V

    :goto_0
    new-instance v0, Lsd1;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lsd1;-><init>(J)V

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, LXk1;->c:LOl1;

    new-instance v0, LjG0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p0, v0, LjG0;->b:Ljava/lang/Object;

    new-instance v1, LLl1;

    invoke-direct {v1, p1}, LLl1;-><init>(I)V

    iput-object v1, v0, LjG0;->c:Ljava/lang/Object;

    new-instance v1, LKl1;

    invoke-direct {v1, p2}, LKl1;-><init>(F)V

    iput-object v1, v0, LjG0;->d:Ljava/lang/Object;

    new-instance p2, LJL0;

    const/16 v1, 0x1e

    const/16 v2, 0x64

    invoke-direct {p2, p1, v1, v2}, LJL0;-><init>(III)V

    iput-object p2, v0, LjG0;->f:Ljava/lang/Object;

    iput-object v0, p0, LXk1;->d:LjG0;

    iput p1, p0, LXk1;->e:I

    const-wide v0, 0x7fffffffffffffffL

    iput-wide v0, p0, LXk1;->g:J

    new-instance p2, LQk1;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, LQk1;-><init>(LXk1;I)V

    new-instance v0, LFP;

    invoke-direct {v0, p2}, LFP;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object v0, p0, LXk1;->k:LFP;

    const/4 p2, 0x1

    iput-boolean p2, p0, LXk1;->l:Z

    const/4 p2, -0x1

    iput p2, p0, LXk1;->m:I

    sget-object v0, LZk1;->c:LKk1;

    sget-object v1, LY81;->g:LY81;

    new-instance v2, LOl1;

    invoke-direct {v2, v0, v1}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object v2, p0, LXk1;->p:LOl1;

    sget-object v0, LZk1;->b:LYk1;

    iput-object v0, p0, LXk1;->q:LcR;

    new-instance v0, Lt31;

    invoke-direct {v0}, Lt31;-><init>()V

    iput-object v0, p0, LXk1;->r:Lt31;

    new-instance v0, LLl1;

    invoke-direct {v0, p2}, LLl1;-><init>(I)V

    iput-object v0, p0, LXk1;->s:LLl1;

    new-instance p2, LLl1;

    invoke-direct {p2, p1}, LLl1;-><init>(I)V

    iput-object p2, p0, LXk1;->t:LLl1;

    sget-object p1, LU81;->l:LU81;

    new-instance p2, LKL0;

    const/4 v0, 0x2

    invoke-direct {p2, p0, v0}, LKL0;-><init>(LXk1;I)V

    invoke-static {p2, p1}, Lje0;->u(Lte0;LbX1;)LrR;

    new-instance p2, LKL0;

    const/4 v0, 0x3

    invoke-direct {p2, p0, v0}, LKL0;-><init>(LXk1;I)V

    invoke-static {p2, p1}, Lje0;->u(Lte0;LbX1;)LrR;

    new-instance p1, LSL0;

    new-instance p2, LQk1;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, LQk1;-><init>(LXk1;I)V

    invoke-direct {p1, p2}, LSL0;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object p1, p0, LXk1;->u:LSL0;

    new-instance p2, LTk1;

    const/4 v0, 0x0

    invoke-direct {p2, v0}, LTk1;-><init>(I)V

    new-instance v0, LAk1;

    new-instance v1, LKL0;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, LKL0;-><init>(LXk1;I)V

    invoke-direct {v0, p2, p1, v1}, LAk1;-><init>(LTk1;LSL0;LKL0;)V

    iput-object v0, p0, LXk1;->v:LAk1;

    new-instance p1, LxZ1;

    const/16 p2, 0x14

    invoke-direct {p1, p2}, LxZ1;-><init>(I)V

    iput-object p1, p0, LXk1;->w:LxZ1;

    new-instance p1, Lpl;

    invoke-direct {p1}, Lpl;-><init>()V

    iput-object p1, p0, LXk1;->x:Lpl;

    const/4 p1, 0x0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LXk1;->y:LOl1;

    new-instance p1, LEK0;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, LEK0;-><init>(LdO1;I)V

    iput-object p1, p0, LXk1;->z:LEK0;

    const/16 p1, 0xf

    const/4 p2, 0x0

    invoke-static {p2, p2, p1}, LtE;->b(III)J

    move-result-wide p1

    iput-wide p1, p0, LXk1;->A:J

    new-instance p1, LPL0;

    invoke-direct {p1}, LPL0;-><init>()V

    iput-object p1, p0, LXk1;->B:LPL0;

    invoke-static {}, Lje0;->p()LV31;

    move-result-object p1

    iput-object p1, p0, LXk1;->C:LV31;

    invoke-static {}, Lje0;->p()LV31;

    move-result-object p1

    iput-object p1, p0, LXk1;->D:LV31;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, LXk1;->E:LOl1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, LXk1;->F:LOl1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, LXk1;->G:LOl1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LXk1;->H:LOl1;

    return-void
.end method

.method public static synthetic g(LXk1;ILlf2;LAF;I)Ljava/lang/Object;
    .locals 1

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p2, 0x7

    const/4 p4, 0x0

    const/4 v0, 0x0

    invoke-static {p4, p2, v0}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p2

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LXk1;->f(ILid;LAF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static j(ZLKk1;)I
    .locals 1

    iget-object v0, p1, LKk1;->a:Ljava/util/List;

    iget p1, p1, LKk1;->h:I

    if-eqz p0, :cond_1

    add-int/lit8 p1, p1, 0x1

    if-gez p1, :cond_0

    const p0, 0x7fffffff

    return p0

    :cond_0
    invoke-static {v0}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LqX0;

    iget p0, p0, LqX0;->a:I

    add-int/2addr p0, p1

    return p0

    :cond_1
    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LqX0;

    iget p0, p0, LqX0;->a:I

    sub-int/2addr p0, p1

    add-int/lit8 p0, p0, -0x1

    return p0
.end method

.method public static s(LXk1;LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, LVk1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LVk1;

    iget v1, v0, LVk1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LVk1;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LVk1;

    invoke-direct {v0, p0, p3}, LVk1;-><init>(LXk1;LAF;)V

    :goto_0
    iget-object p3, v0, LVk1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LVk1;->k:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LVk1;->f:LXk1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, LVk1;->h:LP32;

    move-object p2, p0

    check-cast p2, Lkotlin/jvm/functions/Function2;

    iget-object p1, v0, LVk1;->g:LZ31;

    iget-object p0, v0, LVk1;->f:LXk1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LVk1;->f:LXk1;

    iput-object p1, v0, LVk1;->g:LZ31;

    move-object p3, p2

    check-cast p3, LP32;

    iput-object p3, v0, LVk1;->h:LP32;

    iput v4, v0, LVk1;->k:I

    invoke-virtual {p0, v0}, LXk1;->i(LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    iget-object p3, p0, LXk1;->k:LFP;

    invoke-virtual {p3}, LFP;->a()Z

    move-result p3

    if-nez p3, :cond_5

    iget-object p3, p0, LXk1;->d:LjG0;

    iget-object p3, p3, LjG0;->c:Ljava/lang/Object;

    check-cast p3, LLl1;

    invoke-virtual {p3}, LLl1;->h()I

    move-result p3

    iget-object v2, p0, LXk1;->t:LLl1;

    invoke-virtual {v2, p3}, LLl1;->i(I)V

    :cond_5
    iget-object p3, p0, LXk1;->k:LFP;

    iput-object p0, v0, LVk1;->f:LXk1;

    const/4 v2, 0x0

    iput-object v2, v0, LVk1;->g:LZ31;

    iput-object v2, v0, LVk1;->h:LP32;

    iput v3, v0, LVk1;->k:I

    invoke-virtual {p3, p1, p2, v0}, LFP;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    :goto_3
    const/4 p1, -0x1

    iget-object p0, p0, LXk1;->s:LLl1;

    invoke-virtual {p0, p1}, LLl1;->i(I)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static t(LXk1;ILAF;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LWk1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LWk1;-><init>(LXk1;ILyF;)V

    sget-object p1, LZ31;->a:LZ31;

    invoke-virtual {p0, p1, v0, p2}, LXk1;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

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

    iget-object v0, p0, LXk1;->k:LFP;

    invoke-virtual {v0}, LFP;->a()Z

    move-result v0

    return v0
.end method

.method public final b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2, p3}, LXk1;->s(LXk1;LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LXk1;->F:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, LXk1;->E:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e(F)F
    .locals 1

    iget-object v0, p0, LXk1;->k:LFP;

    invoke-virtual {v0, p1}, LFP;->e(F)F

    move-result p1

    return p1
.end method

.method public final f(ILid;LAF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p3, LRk1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LRk1;

    iget v1, v0, LRk1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LRk1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LRk1;

    invoke-direct {v0, p0, p3}, LRk1;-><init>(LXk1;LAF;)V

    :goto_0
    iget-object p3, v0, LRk1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LRk1;->j:I

    const/4 v3, 0x0

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_2

    if-ne v2, v5, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget p1, v0, LRk1;->f:I

    iget-object p2, v0, LRk1;->g:Lid;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    :cond_3
    move-object v10, p2

    goto :goto_2

    :cond_4
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, LXk1;->d:LjG0;

    iget-object v2, p3, LjG0;->c:Ljava/lang/Object;

    check-cast v2, LLl1;

    invoke-virtual {v2}, LLl1;->h()I

    move-result v2

    if-ne p1, v2, :cond_5

    iget-object p3, p3, LjG0;->d:Ljava/lang/Object;

    check-cast p3, LKl1;

    invoke-virtual {p3}, LKl1;->h()F

    move-result p3

    cmpg-float p3, p3, v3

    if-nez p3, :cond_5

    :goto_1
    move-object v7, p0

    goto :goto_5

    :cond_5
    invoke-virtual {p0}, LXk1;->m()I

    move-result p3

    if-nez p3, :cond_6

    goto :goto_1

    :cond_6
    iput-object p2, v0, LRk1;->g:Lid;

    iput p1, v0, LRk1;->f:I

    iput v6, v0, LRk1;->j:I

    invoke-virtual {p0, v0}, LXk1;->i(LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    move-object v7, p0

    goto :goto_4

    :goto_2
    float-to-double p2, v3

    const-wide/high16 v6, -0x4020000000000000L    # -0.5

    cmpg-double v2, v6, p2

    if-gtz v2, :cond_7

    const-wide/high16 v6, 0x3fe0000000000000L    # 0.5

    cmpg-double p2, p2, v6

    if-gtz p2, :cond_7

    goto :goto_3

    :cond_7
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "pageOffsetFraction "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string p3, " is not within the range -0.5 to 0.5"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lvw0;->a(Ljava/lang/String;)V

    :goto_3
    invoke-virtual {p0, p1}, LXk1;->k(I)I

    move-result v8

    invoke-virtual {p0}, LXk1;->o()I

    move-result p1

    int-to-float p1, p1

    mul-float v9, v3, p1

    new-instance v6, LSk1;

    const/4 v11, 0x0

    move-object v7, p0

    invoke-direct/range {v6 .. v11}, LSk1;-><init>(LXk1;IFLid;LyF;)V

    const/4 p1, 0x0

    iput-object p1, v0, LRk1;->g:Lid;

    iput v5, v0, LRk1;->j:I

    sget-object p1, LZ31;->a:LZ31;

    invoke-virtual {p0, p1, v6, v0}, LXk1;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    :goto_4
    return-object v1

    :cond_8
    :goto_5
    return-object v4
.end method

.method public final h(LKk1;ZZ)V
    .locals 10

    iget-object v0, p1, LKk1;->a:Ljava/util/List;

    iget v1, p1, LKk1;->l:I

    iget-object v2, p1, LKk1;->i:LqX0;

    iget-object v3, p1, LKk1;->j:LqX0;

    iget v4, p1, LKk1;->k:F

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    iget-object v6, p0, LXk1;->u:LSL0;

    iput v5, v6, LSL0;->e:I

    if-nez p2, :cond_0

    iget-boolean v5, p0, LXk1;->a:Z

    if-eqz v5, :cond_0

    iput-object p1, p0, LXk1;->b:LKk1;

    return-void

    :cond_0
    const/4 v5, 0x1

    if-eqz p2, :cond_1

    iput-boolean v5, p0, LXk1;->a:Z

    :cond_1
    iget-object p2, p0, LXk1;->d:LjG0;

    const/4 v6, 0x0

    const/4 v7, 0x0

    if-eqz p3, :cond_2

    iget-object p2, p2, LjG0;->d:Ljava/lang/Object;

    check-cast p2, LKl1;

    invoke-virtual {p2, v4}, LKl1;->i(F)V

    goto :goto_2

    :cond_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v3, :cond_3

    iget-object p3, v3, LqX0;->d:Ljava/lang/Object;

    goto :goto_0

    :cond_3
    move-object p3, v6

    :goto_0
    iput-object p3, p2, LjG0;->e:Ljava/lang/Object;

    iget-boolean p3, p2, LjG0;->a:Z

    if-nez p3, :cond_4

    move-object p3, v0

    check-cast p3, Ljava/util/Collection;

    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    move-result p3

    if-nez p3, :cond_6

    :cond_4
    iput-boolean v5, p2, LjG0;->a:Z

    if-eqz v3, :cond_5

    iget p3, v3, LqX0;->a:I

    goto :goto_1

    :cond_5
    move p3, v7

    :goto_1
    iget-object v3, p2, LjG0;->c:Ljava/lang/Object;

    check-cast v3, LLl1;

    invoke-virtual {v3, p3}, LLl1;->i(I)V

    iget-object v3, p2, LjG0;->f:Ljava/lang/Object;

    check-cast v3, LJL0;

    invoke-virtual {v3, p3}, LJL0;->b(I)V

    iget-object p2, p2, LjG0;->d:Ljava/lang/Object;

    check-cast p2, LKl1;

    invoke-virtual {p2, v4}, LKl1;->i(F)V

    :cond_6
    iget p2, p0, LXk1;->m:I

    const/4 p3, -0x1

    if-eq p2, p3, :cond_8

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_8

    iget-boolean p2, p0, LXk1;->o:Z

    invoke-static {p2, p1}, LXk1;->j(ZLKk1;)I

    move-result p2

    iget v0, p0, LXk1;->m:I

    if-eq v0, p2, :cond_8

    iput p3, p0, LXk1;->m:I

    iget-object p2, p0, LXk1;->n:LRL0;

    if-eqz p2, :cond_7

    invoke-interface {p2}, LRL0;->cancel()V

    :cond_7
    iput-object v6, p0, LXk1;->n:LRL0;

    :cond_8
    :goto_2
    iget-object p2, p0, LXk1;->p:LOl1;

    invoke-virtual {p2, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-boolean p2, p1, LKk1;->m:Z

    iget-object p3, p0, LXk1;->E:LOl1;

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p3, p2}, LOl1;->setValue(Ljava/lang/Object;)V

    if-eqz v2, :cond_9

    iget p2, v2, LqX0;->a:I

    goto :goto_3

    :cond_9
    move p2, v7

    :goto_3
    if-nez p2, :cond_b

    if-eqz v1, :cond_a

    goto :goto_4

    :cond_a
    move p2, v7

    goto :goto_5

    :cond_b
    :goto_4
    move p2, v5

    :goto_5
    iget-object p3, p0, LXk1;->F:LOl1;

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p3, p2}, LOl1;->setValue(Ljava/lang/Object;)V

    if-eqz v2, :cond_c

    iget p2, v2, LqX0;->a:I

    iput p2, p0, LXk1;->e:I

    :cond_c
    iput v1, p0, LXk1;->f:I

    invoke-static {}, LeM;->J()LOW1;

    move-result-object p2

    if-eqz p2, :cond_d

    invoke-virtual {p2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v6

    :cond_d
    invoke-static {p2}, LeM;->c0(LOW1;)LOW1;

    move-result-object p3

    :try_start_0
    iget-boolean v0, p0, LXk1;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v1, 0x20

    const-wide v2, 0xffffffffL

    if-nez v0, :cond_e

    :goto_6
    invoke-static {p2, p3, v6}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    goto :goto_8

    :cond_e
    :try_start_1
    iget v0, p1, LKk1;->h:I

    invoke-virtual {p0}, LXk1;->m()I

    move-result v4

    if-lt v0, v4, :cond_f

    goto :goto_6

    :cond_f
    iget v0, p0, LXk1;->j:F

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const/high16 v4, 0x3f000000    # 0.5f

    cmpg-float v0, v0, v4

    if-gtz v0, :cond_10

    goto :goto_6

    :cond_10
    iget v0, p0, LXk1;->j:F

    invoke-virtual {p0}, LXk1;->l()LKk1;

    move-result-object v4

    iget-object v4, v4, LKk1;->e:LFg1;

    sget-object v8, LFg1;->a:LFg1;

    if-ne v4, v8, :cond_11

    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    move-result v0

    invoke-virtual {p0}, LXk1;->p()J

    move-result-wide v8

    and-long/2addr v8, v2

    long-to-int v4, v8

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    neg-float v4, v4

    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    move-result v4

    cmpg-float v0, v0, v4

    if-nez v0, :cond_12

    goto :goto_7

    :cond_11
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    move-result v0

    invoke-virtual {p0}, LXk1;->p()J

    move-result-wide v8

    shr-long/2addr v8, v1

    long-to-int v4, v8

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    neg-float v4, v4

    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    move-result v4

    cmpg-float v0, v0, v4

    if-nez v0, :cond_12

    goto :goto_7

    :cond_12
    invoke-virtual {p0}, LXk1;->q()Z

    move-result v0

    if-eqz v0, :cond_13

    goto :goto_7

    :cond_13
    move v5, v7

    :goto_7
    if-nez v5, :cond_14

    goto :goto_6

    :cond_14
    iget v0, p0, LXk1;->j:F

    invoke-virtual {p0, v0, p1}, LXk1;->r(FLKk1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_6

    :goto_8
    invoke-virtual {p0}, LXk1;->m()I

    move-result p2

    invoke-static {p1, p2}, LZk1;->a(LKk1;I)J

    move-result-wide p2

    iput-wide p2, p0, LXk1;->g:J

    invoke-virtual {p0}, LXk1;->m()I

    iget-object p2, p1, LKk1;->e:LFg1;

    sget-object p3, LFg1;->b:LFg1;

    if-ne p2, p3, :cond_15

    invoke-virtual {p1}, LKk1;->e()J

    move-result-wide p2

    shr-long/2addr p2, v1

    :goto_9
    long-to-int p2, p2

    goto :goto_a

    :cond_15
    invoke-virtual {p1}, LKk1;->e()J

    move-result-wide p2

    and-long/2addr p2, v2

    goto :goto_9

    :goto_a
    iget-object p3, p1, LKk1;->n:LMW1;

    iget v0, p1, LKk1;->b:I

    iget v1, p1, LKk1;->f:I

    neg-int v1, v1

    iget p1, p1, LKk1;->d:I

    invoke-interface {p3, p2, v0, v1, p1}, LMW1;->h(IIII)I

    move-result p1

    invoke-static {p1, v7, p2}, Lfk0;->r(III)I

    move-result p1

    int-to-long p1, p1

    iget-wide v0, p0, LXk1;->g:J

    cmp-long p3, p1, v0

    if-lez p3, :cond_16

    move-wide p1, v0

    :cond_16
    iput-wide p1, p0, LXk1;->h:J

    return-void

    :catchall_0
    move-exception p1

    invoke-static {p2, p3, v6}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p1
.end method

.method public final i(LAF;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LXk1;->p:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LZk1;->c:LKk1;

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LXk1;->x:Lpl;

    invoke-virtual {v0, p1}, Lpl;->d(LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final k(I)I
    .locals 2

    invoke-virtual {p0}, LXk1;->m()I

    move-result v0

    const/4 v1, 0x0

    if-lez v0, :cond_0

    invoke-virtual {p0}, LXk1;->m()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-static {p1, v1, v0}, Lfk0;->r(III)I

    move-result p1

    return p1

    :cond_0
    return v1
.end method

.method public final l()LKk1;
    .locals 1

    iget-object v0, p0, LXk1;->p:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKk1;

    return-object v0
.end method

.method public abstract m()I
.end method

.method public final n()I
    .locals 1

    iget-object v0, p0, LXk1;->p:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKk1;

    iget v0, v0, LKk1;->b:I

    return v0
.end method

.method public final o()I
    .locals 2

    invoke-virtual {p0}, LXk1;->n()I

    move-result v0

    iget-object v1, p0, LXk1;->p:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKk1;

    iget v1, v1, LKk1;->c:I

    add-int/2addr v1, v0

    return v1
.end method

.method public final p()J
    .locals 2

    iget-object v0, p0, LXk1;->c:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsd1;

    iget-wide v0, v0, Lsd1;->a:J

    return-wide v0
.end method

.method public final q()Z
    .locals 4

    invoke-virtual {p0}, LXk1;->p()J

    move-result-wide v0

    const/16 v2, 0x20

    shr-long/2addr v0, v2

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    float-to-int v0, v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, LXk1;->p()J

    move-result-wide v0

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    float-to-int v0, v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final r(FLKk1;)V
    .locals 8

    iget-object v0, p2, LKk1;->a:Ljava/util/List;

    iget-boolean v1, p0, LXk1;->l:Z

    if-nez v1, :cond_0

    goto/16 :goto_1

    :cond_0
    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5

    const/4 v1, 0x0

    cmpl-float v1, p1, v1

    if-lez v1, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1, p2}, LXk1;->j(ZLKk1;)I

    move-result v3

    if-ltz v3, :cond_5

    invoke-virtual {p0}, LXk1;->m()I

    move-result v2

    if-ge v3, v2, :cond_5

    iget v2, p0, LXk1;->m:I

    if-eq v3, v2, :cond_3

    iget-boolean v2, p0, LXk1;->o:Z

    if-eq v2, v1, :cond_2

    iget-object v2, p0, LXk1;->n:LRL0;

    if-eqz v2, :cond_2

    invoke-interface {v2}, LRL0;->cancel()V

    :cond_2
    iput-boolean v1, p0, LXk1;->o:Z

    iput v3, p0, LXk1;->m:I

    iget-wide v4, p0, LXk1;->A:J

    const/4 v6, 0x1

    iget-object v2, p0, LXk1;->u:LSL0;

    const/4 v7, 0x0

    invoke-virtual/range {v2 .. v7}, LSL0;->a(IJZLkotlin/jvm/functions/Function1;)LRL0;

    move-result-object v2

    iput-object v2, p0, LXk1;->n:LRL0;

    :cond_3
    if-eqz v1, :cond_4

    invoke-static {v0}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LqX0;

    iget v1, p2, LKk1;->b:I

    iget v2, p2, LKk1;->c:I

    add-int/2addr v1, v2

    iget v0, v0, LqX0;->j:I

    add-int/2addr v0, v1

    iget p2, p2, LKk1;->g:I

    sub-int/2addr v0, p2

    int-to-float p2, v0

    cmpg-float p1, p2, p1

    if-gez p1, :cond_5

    iget-object p1, p0, LXk1;->n:LRL0;

    if-eqz p1, :cond_5

    invoke-interface {p1}, LRL0;->a()V

    return-void

    :cond_4
    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LqX0;

    iget p2, p2, LKk1;->f:I

    iget v0, v0, LqX0;->j:I

    sub-int/2addr p2, v0

    int-to-float p2, p2

    neg-float p1, p1

    cmpg-float p1, p2, p1

    if-gez p1, :cond_5

    iget-object p1, p0, LXk1;->n:LRL0;

    if-eqz p1, :cond_5

    invoke-interface {p1}, LRL0;->a()V

    :cond_5
    :goto_1
    return-void
.end method

.method public final u(IFZ)V
    .locals 3

    iget-object v0, p0, LXk1;->d:LjG0;

    iget-object v1, v0, LjG0;->c:Ljava/lang/Object;

    check-cast v1, LLl1;

    iget-object v2, v0, LjG0;->d:Ljava/lang/Object;

    check-cast v2, LKl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    if-ne v1, p1, :cond_0

    invoke-virtual {v2}, LKl1;->h()F

    move-result v1

    cmpg-float v1, v1, p2

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LXk1;->v:LAk1;

    invoke-virtual {v1}, LAk1;->b()V

    :goto_0
    iget-object v1, v0, LjG0;->c:Ljava/lang/Object;

    check-cast v1, LLl1;

    invoke-virtual {v1, p1}, LLl1;->i(I)V

    iget-object v1, v0, LjG0;->f:Ljava/lang/Object;

    check-cast v1, LJL0;

    invoke-virtual {v1, p1}, LJL0;->b(I)V

    invoke-virtual {v2, p2}, LKl1;->i(F)V

    const/4 p1, 0x0

    iput-object p1, v0, LjG0;->e:Ljava/lang/Object;

    if-eqz p3, :cond_2

    iget-object p1, p0, LXk1;->y:LOl1;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->l()V

    :cond_1
    return-void

    :cond_2
    iget-object p1, p0, LXk1;->D:LV31;

    sget-object p2, LTi2;->a:LTi2;

    invoke-interface {p1, p2}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method
