.class public abstract LnW;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LXp1;
.implements Lav0;
.implements LNC;


# instance fields
.field public c:LFg1;

.field public d:Lkotlin/jvm/functions/Function1;

.field public e:Z

.field public f:Ls31;

.field public g:Ljr;

.field public h:LpW;

.field public i:Z

.field public j:Z

.field public k:LQV;

.field public l:LTV;

.field public m:LSV;

.field public n:LRV;

.field public o:Luh0;

.field public p:LCY1;

.field public q:J

.field public r:Lrw;

.field public s:LYu0;

.field public t:J


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;ZLs31;LFg1;)V
    .locals 0

    invoke-direct {p0}, LLQ;-><init>()V

    iput-object p4, p0, LnW;->c:LFg1;

    iput-object p1, p0, LnW;->d:Lkotlin/jvm/functions/Function1;

    iput-boolean p2, p0, LnW;->e:Z

    iput-object p3, p0, LnW;->f:Ls31;

    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide p1, p0, LnW;->q:J

    const-wide/16 p1, 0x0

    iput-wide p1, p0, LnW;->t:J

    return-void
.end method

.method public static B0(LnW;LUp1;JJI)V
    .locals 3

    and-int/lit8 p6, p6, 0x4

    if-eqz p6, :cond_0

    const-wide/16 p4, 0x0

    :cond_0
    iget-object p6, p0, LnW;->m:LSV;

    const/4 v0, 0x0

    if-nez p6, :cond_1

    new-instance p6, LSV;

    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-object v1, p6, LSV;->f:LUp1;

    const-wide v1, 0x7fffffffffffffffL

    iput-wide v1, p6, LSV;->g:J

    iput-boolean v0, p6, LSV;->h:Z

    iput-object p6, p0, LnW;->m:LSV;

    :cond_1
    iput-object p1, p6, LSV;->f:LUp1;

    iput-wide p2, p6, LSV;->g:J

    iget-object p1, p0, LnW;->r:Lrw;

    if-nez p1, :cond_2

    new-instance p1, Lrw;

    iget-object p2, p0, LnW;->c:LFg1;

    invoke-direct {p1, p2}, Lrw;-><init>(LFg1;)V

    iput-object p1, p0, LnW;->r:Lrw;

    goto :goto_0

    :cond_2
    iget-object p2, p0, LnW;->c:LFg1;

    iput-object p2, p1, Lrw;->c:Ljava/lang/Object;

    iput-wide p4, p1, Lrw;->b:J

    :goto_0
    iput-boolean v0, p6, LSV;->h:Z

    iput-object p6, p0, LnW;->o:Luh0;

    return-void
.end method

.method public static final u0(LnW;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, LiW;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LiW;

    iget v1, v0, LiW;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LiW;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LiW;

    invoke-direct {v0, p0, p1}, LiW;-><init>(LnW;LAF;)V

    :goto_0
    iget-object p1, v0, LiW;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LiW;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LnW;->h:LpW;

    if-eqz p1, :cond_4

    iget-object v2, p0, LnW;->f:Ls31;

    if-eqz v2, :cond_3

    new-instance v4, LoW;

    invoke-direct {v4, p1}, LoW;-><init>(LpW;)V

    iput v3, v0, LiW;->h:I

    check-cast v2, Lt31;

    invoke-virtual {v2, v4, v0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    iput-object p1, p0, LnW;->h:LpW;

    :cond_4
    new-instance p1, LXV;

    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    invoke-direct {p1, v0, v1, v2}, LXV;-><init>(JZ)V

    invoke-virtual {p0, p1}, LnW;->E0(LXV;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final v0(LnW;LWV;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, LjW;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LjW;

    iget v1, v0, LjW;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LjW;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LjW;

    invoke-direct {v0, p0, p2}, LjW;-><init>(LnW;LAF;)V

    :goto_0
    iget-object p2, v0, LjW;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LjW;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LjW;->g:LpW;

    iget-object v0, v0, LjW;->f:LWV;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p1, v0, LjW;->f:LWV;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LnW;->h:LpW;

    if-eqz p2, :cond_4

    iget-object v2, p0, LnW;->f:Ls31;

    if-eqz v2, :cond_4

    new-instance v5, LoW;

    invoke-direct {v5, p2}, LoW;-><init>(LpW;)V

    iput-object p1, v0, LjW;->f:LWV;

    iput v4, v0, LjW;->j:I

    check-cast v2, Lt31;

    invoke-virtual {v2, v5, v0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    new-instance p2, LpW;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iget-object v2, p0, LnW;->f:Ls31;

    if-eqz v2, :cond_6

    iput-object p1, v0, LjW;->f:LWV;

    iput-object p2, v0, LjW;->g:LpW;

    iput v3, v0, LjW;->j:I

    check-cast v2, Lt31;

    invoke-virtual {v2, p2, v0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    move-object v0, p1

    move-object p1, p2

    :goto_3
    move-object p2, p1

    move-object p1, v0

    :cond_6
    iput-object p2, p0, LnW;->h:LpW;

    iget-wide p1, p1, LWV;->a:J

    invoke-virtual {p0, p1, p2}, LnW;->D0(J)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final w0(LnW;LXV;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, LkW;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LkW;

    iget v1, v0, LkW;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LkW;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LkW;

    invoke-direct {v0, p0, p2}, LkW;-><init>(LnW;LAF;)V

    :goto_0
    iget-object p2, v0, LkW;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LkW;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LkW;->f:LXV;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LnW;->h:LpW;

    if-eqz p2, :cond_4

    iget-object v2, p0, LnW;->f:Ls31;

    if-eqz v2, :cond_3

    new-instance v4, LqW;

    invoke-direct {v4, p2}, LqW;-><init>(LpW;)V

    iput-object p1, v0, LkW;->f:LXV;

    iput v3, v0, LkW;->i:I

    check-cast v2, Lt31;

    invoke-virtual {v2, v4, v0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 p2, 0x0

    iput-object p2, p0, LnW;->h:LpW;

    :cond_4
    invoke-virtual {p0, p1}, LnW;->E0(LXV;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final A0(LUp1;JLrw;)V
    .locals 3

    iget-object v0, p0, LnW;->n:LRV;

    if-nez v0, :cond_0

    new-instance v0, LRV;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-object v1, v0, LRV;->f:LUp1;

    const-wide v1, 0x7fffffffffffffffL

    iput-wide v1, v0, LRV;->g:J

    iput-object v0, p0, LnW;->n:LRV;

    :cond_0
    iput-object p1, v0, LRV;->f:LUp1;

    iput-wide p2, v0, LRV;->g:J

    const-wide/16 p1, 0x0

    iput-wide p1, p4, Lrw;->b:J

    iput-object v0, p0, LnW;->o:Luh0;

    return-void
.end method

.method public final C0(LYV;)V
    .locals 1

    instance-of v0, p1, LWV;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LnW;->i:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LnW;->i:Z

    invoke-virtual {p0}, LnW;->K0()V

    :cond_0
    invoke-virtual {p0}, LnW;->F0()Ltv;

    move-result-object v0

    invoke-interface {v0, p1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public abstract D0(J)V
.end method

.method public abstract E0(LXV;)V
.end method

.method public final F0()Ltv;
    .locals 2

    iget-object v0, p0, LnW;->g:Ljr;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Events channel not initialized."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final G0()LCY1;
    .locals 2

    iget-object v0, p0, LnW;->p:LCY1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Velocity Tracker not initialized."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final H0(LUp1;J)V
    .locals 6

    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object v0

    invoke-static {v0}, LIK1;->r0(LJQ;)Lk91;

    move-result-object v0

    const-wide/16 v1, 0x0

    invoke-virtual {v0, v1, v2}, Lk91;->O(J)J

    move-result-wide v0

    iget-wide v2, p0, LnW;->q:J

    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static {v2, v3, v4, v5}, Lsd1;->b(JJ)Z

    move-result v2

    if-nez v2, :cond_0

    iget-wide v2, p0, LnW;->q:J

    invoke-static {v0, v1, v2, v3}, Lsd1;->b(JJ)Z

    move-result v2

    if-nez v2, :cond_0

    iget-wide v2, p0, LnW;->q:J

    invoke-static {v0, v1, v2, v3}, Lsd1;->f(JJ)J

    move-result-wide v2

    iget-wide v4, p0, LnW;->t:J

    invoke-static {v4, v5, v2, v3}, Lsd1;->g(JJ)J

    move-result-wide v2

    iput-wide v2, p0, LnW;->t:J

    :cond_0
    iput-wide v0, p0, LnW;->q:J

    invoke-virtual {p0}, LnW;->G0()LCY1;

    move-result-object v0

    iget-wide v1, p0, LnW;->t:J

    invoke-static {v0, p1, v1, v2}, LH02;->f(LCY1;LUp1;J)V

    invoke-virtual {p0}, LnW;->F0()Ltv;

    move-result-object p1

    new-instance v0, LVV;

    const/4 v1, 0x0

    invoke-direct {v0, p2, p3, v1}, LVV;-><init>(JZ)V

    invoke-interface {p1, v0}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final I0(LUp1;LUp1;J)V
    .locals 5

    iget-object v0, p0, LnW;->p:LCY1;

    if-nez v0, :cond_0

    new-instance v0, LCY1;

    invoke-direct {v0}, LCY1;-><init>()V

    iput-object v0, p0, LnW;->p:LCY1;

    :cond_0
    invoke-virtual {p0}, LnW;->G0()LCY1;

    move-result-object v0

    const-wide/16 v1, 0x0

    invoke-static {v0, p1, v1, v2}, LH02;->f(LCY1;LUp1;J)V

    iget-wide v3, p2, LUp1;->c:J

    invoke-static {v3, v4, p3, p4}, Lsd1;->f(JJ)J

    move-result-wide p2

    iput-wide v1, p0, LnW;->t:J

    iget-object p4, p0, LnW;->d:Lkotlin/jvm/functions/Function1;

    iget p1, p1, LUp1;->i:I

    new-instance v0, Ldq1;

    invoke-direct {v0, p1}, Ldq1;-><init>(I)V

    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-boolean p1, p0, LnW;->i:Z

    if-nez p1, :cond_2

    iget-object p1, p0, LnW;->g:Ljr;

    if-nez p1, :cond_1

    const p1, 0x7fffffff

    const/4 p4, 0x6

    const/4 v0, 0x0

    invoke-static {p1, p4, v0}, Luh0;->a(IILcr;)Ljr;

    move-result-object p1

    iput-object p1, p0, LnW;->g:Ljr;

    :cond_1
    invoke-virtual {p0}, LnW;->K0()V

    :cond_2
    invoke-static {p0}, LIK1;->r0(LJQ;)Lk91;

    move-result-object p1

    invoke-virtual {p1, v1, v2}, Lk91;->O(J)J

    move-result-wide v0

    iput-wide v0, p0, LnW;->q:J

    invoke-virtual {p0}, LnW;->F0()Ltv;

    move-result-object p1

    new-instance p4, LWV;

    invoke-direct {p4, p2, p3}, LWV;-><init>(J)V

    invoke-interface {p1, p4}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    return-void
.end method

.method public abstract J0()Z
.end method

.method public final K0()V
    .locals 4

    const/4 v0, 0x1

    iput-boolean v0, p0, LnW;->i:Z

    iget-object v0, p0, LnW;->g:Ljr;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const v0, 0x7fffffff

    const/4 v2, 0x6

    invoke-static {v0, v2, v1}, Luh0;->a(IILcr;)Ljr;

    move-result-object v0

    iput-object v0, p0, LnW;->g:Ljr;

    :cond_0
    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    new-instance v2, LmW;

    invoke-direct {v2, p0, v1}, LmW;-><init>(LnW;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v1, v1, v2, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final L0(Lkotlin/jvm/functions/Function1;ZLs31;LFg1;Z)V
    .locals 2

    iput-object p1, p0, LnW;->d:Lkotlin/jvm/functions/Function1;

    iget-boolean p1, p0, LnW;->e:Z

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eq p1, p2, :cond_1

    iput-boolean p2, p0, LnW;->e:Z

    if-nez p2, :cond_0

    invoke-virtual {p0}, LnW;->x0()V

    iput-object v1, p0, LnW;->s:LYu0;

    :cond_0
    move p5, v0

    :cond_1
    iget-object p1, p0, LnW;->f:Ls31;

    invoke-static {p1, p3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    invoke-virtual {p0}, LnW;->x0()V

    iput-object p3, p0, LnW;->f:Ls31;

    :cond_2
    iget-object p1, p0, LnW;->c:LFg1;

    if-eq p1, p4, :cond_3

    iput-object p4, p0, LnW;->c:LFg1;

    goto :goto_0

    :cond_3
    move v0, p5

    :goto_0
    if-eqz v0, :cond_7

    iget-boolean p1, p0, LnW;->j:Z

    sget-object p2, LUV;->a:LUV;

    if-eqz p1, :cond_5

    invoke-virtual {p0}, LnW;->z0()V

    iget-boolean p1, p0, LnW;->i:Z

    if-eqz p1, :cond_4

    invoke-virtual {p0}, LnW;->F0()Ltv;

    move-result-object p1

    invoke-interface {p1, p2}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    iput-object v1, p0, LnW;->p:LCY1;

    :cond_5
    iget-object p1, p0, LnW;->s:LYu0;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, LYu0;->a()V

    iget-object p3, p1, LYu0;->a:LnW;

    iget-boolean p4, p3, LnW;->i:Z

    if-eqz p4, :cond_6

    invoke-virtual {p3, p2}, LnW;->C0(LYV;)V

    :cond_6
    iput-object v1, p1, LYu0;->g:LCY1;

    iget-object p1, p1, LYu0;->k:LZu0;

    const/4 p2, 0x0

    iput p2, p1, LZu0;->a:I

    iget-object p1, p1, LZu0;->b:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    :cond_7
    return-void
.end method

.method public final V()V
    .locals 2

    iget-boolean v0, p0, LnW;->j:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LnW;->z0()V

    iget-boolean v0, p0, LnW;->i:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LnW;->F0()Ltv;

    move-result-object v0

    sget-object v1, LUV;->a:LUV;

    invoke-interface {v0, v1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LnW;->p:LCY1;

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, LnW;->j:Z

    return-void
.end method

.method public final g0()V
    .locals 3

    iget-object v0, p0, LnW;->s:LYu0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LYu0;->a()V

    iget-object v1, v0, LYu0;->a:LnW;

    iget-boolean v2, v1, LnW;->i:Z

    if-eqz v2, :cond_0

    sget-object v2, LUV;->a:LUV;

    invoke-virtual {v1, v2}, LnW;->C0(LYV;)V

    :cond_0
    const/4 v1, 0x0

    iput-object v1, v0, LYu0;->g:LCY1;

    iget-object v0, v0, LYu0;->k:LZu0;

    const/4 v1, 0x0

    iput v1, v0, LZu0;->a:I

    iget-object v0, v0, LZu0;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    :cond_1
    return-void
.end method

.method public final k(LH9;LNp1;)V
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget v3, v1, LH9;->b:I

    iget-object v1, v1, LH9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    iget-boolean v4, v0, LnW;->e:Z

    if-eqz v4, :cond_3c

    iget-object v4, v0, LnW;->s:LYu0;

    if-nez v4, :cond_0

    new-instance v4, LYu0;

    invoke-direct {v4, v0}, LYu0;-><init>(LnW;)V

    iput-object v4, v0, LnW;->s:LYu0;

    :cond_0
    iget-object v5, v0, LnW;->s:LYu0;

    if-eqz v5, :cond_3c

    iget-object v4, v5, LYu0;->a:LnW;

    iget-object v6, v5, LYu0;->f:Laz0;

    const/4 v11, 0x0

    if-nez v6, :cond_2

    iget-object v6, v5, LYu0;->b:LTu0;

    if-nez v6, :cond_1

    new-instance v6, LTu0;

    sget-object v7, LSu0;->c:LSu0;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    iput-object v7, v6, LTu0;->k:LSu0;

    iput-boolean v11, v6, LTu0;->l:Z

    iput-object v6, v5, LYu0;->b:LTu0;

    :cond_1
    iput-object v6, v5, LYu0;->f:Laz0;

    :cond_2
    iget-object v6, v5, LYu0;->f:Laz0;

    if-eqz v6, :cond_3b

    instance-of v7, v6, LTu0;

    const-wide v12, 0x7fffffffffffffffL

    const/4 v8, 0x1

    const-wide/16 v14, 0x0

    if-eqz v7, :cond_b

    check-cast v6, LTu0;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_3

    goto/16 :goto_18

    :cond_3
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v7

    :goto_0
    if-ge v11, v7, :cond_5

    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LRu0;

    iget-boolean v10, v9, LRu0;->h:Z

    if-nez v10, :cond_4

    iget-boolean v9, v9, LRu0;->d:Z

    if-eqz v9, :cond_4

    add-int/lit8 v11, v11, 0x1

    goto :goto_0

    :cond_4
    return-void

    :cond_5
    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRu0;

    iget-object v7, v6, LTu0;->k:LSu0;

    sget-object v9, LXu0;->a:[I

    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v7, v9, v7

    if-ne v7, v8, :cond_7

    invoke-virtual {v4}, LnW;->J0()Z

    move-result v4

    if-nez v4, :cond_6

    sget-object v4, LSu0;->a:LSu0;

    goto :goto_1

    :cond_6
    sget-object v4, LSu0;->b:LSu0;

    goto :goto_1

    :cond_7
    iget-object v4, v6, LTu0;->k:LSu0;

    :goto_1
    iput-object v4, v6, LTu0;->k:LSu0;

    sget-object v7, LNp1;->a:LNp1;

    if-ne v2, v7, :cond_8

    sget-object v7, LSu0;->b:LSu0;

    if-ne v4, v7, :cond_8

    iput-boolean v8, v1, LRu0;->i:Z

    iput-boolean v8, v6, LTu0;->l:Z

    :cond_8
    sget-object v7, LNp1;->b:LNp1;

    if-ne v2, v7, :cond_3c

    sget-object v2, LSu0;->a:LSu0;

    if-ne v4, v2, :cond_9

    iget-wide v7, v1, LRu0;->a:J

    const-wide/16 v9, 0x0

    const/16 v11, 0xc

    move-object v6, v1

    invoke-static/range {v5 .. v11}, LYu0;->c(LYu0;LRu0;JJI)V

    return-void

    :cond_9
    iget-boolean v2, v6, LTu0;->l:Z

    if-eqz v2, :cond_3c

    new-instance v8, LQu0;

    invoke-direct {v8, v3}, LQu0;-><init>(I)V

    const-wide/16 v9, 0x0

    move-object v7, v1

    move-object v6, v1

    invoke-virtual/range {v5 .. v10}, LYu0;->f(LRu0;LRu0;LQu0;J)V

    new-instance v1, LQu0;

    invoke-direct {v1, v3}, LQu0;-><init>(I)V

    invoke-virtual {v5, v6, v1, v14, v15}, LYu0;->e(LRu0;LQu0;J)V

    iget-wide v1, v6, LRu0;->a:J

    iget-object v3, v5, LYu0;->c:LWu0;

    if-nez v3, :cond_a

    new-instance v3, LWu0;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-wide v12, v3, LWu0;->k:J

    iput-object v3, v5, LYu0;->c:LWu0;

    :cond_a
    iput-wide v1, v3, LWu0;->k:J

    iput-object v3, v5, LYu0;->f:Laz0;

    return-void

    :cond_b
    instance-of v7, v6, LVu0;

    if-eqz v7, :cond_25

    move-object v14, v6

    check-cast v14, LVu0;

    sget-object v6, LNp1;->a:LNp1;

    if-ne v2, v6, :cond_c

    goto/16 :goto_18

    :cond_c
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v6

    move v7, v11

    :goto_2
    if-ge v7, v6, :cond_e

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v15

    const/16 p1, 0x0

    move-object v9, v15

    check-cast v9, LRu0;

    iget-wide v10, v9, LRu0;->a:J

    iget-wide v12, v14, LVu0;->l:J

    invoke-static {v10, v11, v12, v13}, LY51;->w(JJ)Z

    move-result v9

    if-eqz v9, :cond_d

    goto :goto_3

    :cond_d
    add-int/lit8 v7, v7, 0x1

    const/4 v11, 0x0

    const-wide v12, 0x7fffffffffffffffL

    goto :goto_2

    :cond_e
    const/16 p1, 0x0

    const/4 v15, 0x0

    :goto_3
    check-cast v15, LRu0;

    if-nez v15, :cond_12

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v7, 0x0

    :goto_4
    if-ge v7, v6, :cond_10

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, LRu0;

    iget-boolean v10, v10, LRu0;->d:Z

    if-eqz v10, :cond_f

    goto :goto_5

    :cond_f
    add-int/lit8 v7, v7, 0x1

    goto :goto_4

    :cond_10
    const/4 v9, 0x0

    :goto_5
    move-object v15, v9

    check-cast v15, LRu0;

    if-nez v15, :cond_11

    invoke-virtual {v5}, LYu0;->a()V

    return-void

    :cond_11
    iget-wide v6, v15, LRu0;->a:J

    iput-wide v6, v14, LVu0;->l:J

    :cond_12
    move-object v7, v15

    sget-object v6, LNp1;->b:LNp1;

    const-string v11, "AwaitTouchSlop.touchSlopDetector was not initialized"

    const-string v12, "AwaitTouchSlop.initialDown was not initialized"

    if-ne v2, v6, :cond_15

    iget-boolean v6, v7, LRu0;->i:Z

    if-nez v6, :cond_1f

    invoke-static {v7}, Lbz0;->g(LRu0;)Z

    move-result v6

    if-eqz v6, :cond_17

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_6
    if-ge v4, v3, :cond_14

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, LRu0;

    iget-boolean v8, v8, LRu0;->d:Z

    if-eqz v8, :cond_13

    move-object v10, v6

    goto :goto_7

    :cond_13
    add-int/lit8 v4, v4, 0x1

    goto :goto_6

    :cond_14
    const/4 v10, 0x0

    :goto_7
    check-cast v10, LRu0;

    if-nez v10, :cond_16

    invoke-virtual {v5}, LYu0;->a()V

    :cond_15
    :goto_8
    move-object v13, v7

    goto/16 :goto_d

    :cond_16
    iget-wide v3, v10, LRu0;->a:J

    iput-wide v3, v14, LVu0;->l:J

    goto :goto_8

    :cond_17
    sget-object v1, LTC;->s:LD02;

    invoke-static {v4, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LBn2;

    sget v6, LgW;->a:F

    invoke-interface {v1}, LBn2;->f()F

    move-result v23

    iget-object v1, v5, LYu0;->i:Lrw;

    if-eqz v1, :cond_1e

    iget-object v6, v4, LnW;->c:LFg1;

    new-instance v9, LQu0;

    invoke-direct {v9, v3}, LQu0;-><init>(I)V

    invoke-static {v7, v6, v9}, Lbz0;->R(LRu0;LFg1;LQu0;)J

    move-result-wide v19

    iget-object v4, v4, LnW;->c:LFg1;

    iget-wide v9, v7, LRu0;->g:J

    if-nez v4, :cond_18

    move-object/from16 v18, v1

    move-object v13, v7

    :goto_9
    move-wide/from16 v21, v9

    goto :goto_c

    :cond_18
    const-wide v21, 0xffffffffL

    const/16 v6, 0x20

    if-ne v3, v8, :cond_19

    shr-long/2addr v9, v6

    long-to-int v9, v9

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    goto :goto_a

    :cond_19
    const/4 v13, 0x2

    if-ne v3, v13, :cond_1b

    and-long v9, v9, v21

    long-to-int v9, v9

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    :goto_a
    sget-object v10, LFg1;->b:LFg1;

    if-ne v4, v10, :cond_1a

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v9, v4

    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    move v15, v6

    move-object v13, v7

    int-to-long v6, v4

    shl-long/2addr v9, v15

    and-long v6, v6, v21

    or-long/2addr v9, v6

    :goto_b
    move-object/from16 v18, v1

    goto :goto_9

    :cond_1a
    move v15, v6

    move-object v13, v7

    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v6, v4

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v9, v4

    shl-long/2addr v6, v15

    and-long v9, v9, v21

    or-long/2addr v9, v6

    goto :goto_b

    :cond_1b
    move-object v13, v7

    goto :goto_b

    :goto_c
    invoke-virtual/range {v18 .. v23}, Lrw;->a(JJF)J

    move-result-wide v9

    const-wide v6, 0x7fffffff7fffffffL

    and-long/2addr v6, v9

    const-wide v18, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v1, v6, v18

    if-eqz v1, :cond_1d

    iput-boolean v8, v13, LRu0;->i:Z

    iget-object v6, v14, LVu0;->k:LRu0;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v8, LQu0;

    invoke-direct {v8, v3}, LQu0;-><init>(I)V

    move-object v7, v13

    invoke-virtual/range {v5 .. v10}, LYu0;->f(LRu0;LRu0;LQu0;J)V

    new-instance v1, LQu0;

    invoke-direct {v1, v3}, LQu0;-><init>(I)V

    invoke-virtual {v5, v13, v1, v9, v10}, LYu0;->e(LRu0;LQu0;J)V

    iget-wide v3, v13, LRu0;->a:J

    iget-object v1, v5, LYu0;->c:LWu0;

    if-nez v1, :cond_1c

    new-instance v1, LWu0;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const-wide v6, 0x7fffffffffffffffL

    iput-wide v6, v1, LWu0;->k:J

    iput-object v1, v5, LYu0;->c:LWu0;

    :cond_1c
    iput-wide v3, v1, LWu0;->k:J

    iput-object v1, v5, LYu0;->f:Laz0;

    goto :goto_d

    :cond_1d
    iput-boolean v8, v14, LVu0;->m:Z

    goto :goto_d

    :cond_1e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Touch slop detector not initialized."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1f
    move-object v13, v7

    iget-object v1, v14, LVu0;->k:LRu0;

    if-eqz v1, :cond_21

    iget-wide v3, v14, LVu0;->l:J

    iget-object v6, v5, LYu0;->i:Lrw;

    if-eqz v6, :cond_20

    invoke-virtual {v5, v1, v3, v4, v6}, LYu0;->b(LRu0;JLrw;)V

    goto :goto_d

    :cond_20
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_21
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :goto_d
    sget-object v1, LNp1;->c:LNp1;

    if-ne v2, v1, :cond_3c

    iget-boolean v1, v14, LVu0;->m:Z

    if-eqz v1, :cond_3c

    iget-boolean v1, v13, LRu0;->i:Z

    if-eqz v1, :cond_24

    iget-object v1, v14, LVu0;->k:LRu0;

    if-eqz v1, :cond_23

    iget-wide v2, v14, LVu0;->l:J

    iget-object v4, v5, LYu0;->i:Lrw;

    if-eqz v4, :cond_22

    invoke-virtual {v5, v1, v2, v3, v4}, LYu0;->b(LRu0;JLrw;)V

    return-void

    :cond_22
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_23
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_24
    const/4 v1, 0x0

    iput-boolean v1, v14, LVu0;->m:Z

    return-void

    :cond_25
    const/16 p1, 0x0

    instance-of v7, v6, LUu0;

    if-eqz v7, :cond_2d

    check-cast v6, LUu0;

    sget-object v7, LNp1;->c:LNp1;

    if-eq v2, v7, :cond_26

    goto/16 :goto_18

    :cond_26
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v7, 0x0

    :goto_e
    if-ge v7, v2, :cond_28

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LRu0;

    iget-boolean v9, v9, LRu0;->i:Z

    if-eqz v9, :cond_27

    const/4 v8, 0x0

    goto :goto_f

    :cond_27
    add-int/lit8 v7, v7, 0x1

    goto :goto_e

    :cond_28
    :goto_f
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v11, 0x0

    :goto_10
    if-ge v11, v2, :cond_2c

    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LRu0;

    iget-boolean v7, v7, LRu0;->d:Z

    if-eqz v7, :cond_2b

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_29

    goto :goto_11

    :cond_29
    if-eqz v8, :cond_3c

    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRu0;

    iget-object v2, v4, LnW;->c:LFg1;

    new-instance v7, LQu0;

    invoke-direct {v7, v3}, LQu0;-><init>(I)V

    invoke-static {v1, v2, v7}, Lbz0;->R(LRu0;LFg1;LQu0;)J

    move-result-wide v1

    iget-object v7, v6, LUu0;->k:LRu0;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v4, v4, LnW;->c:LFg1;

    new-instance v8, LQu0;

    invoke-direct {v8, v3}, LQu0;-><init>(I)V

    invoke-static {v7, v4, v8}, Lbz0;->R(LRu0;LFg1;LQu0;)J

    move-result-wide v3

    invoke-static {v1, v2, v3, v4}, Lsd1;->f(JJ)J

    move-result-wide v9

    iget-object v1, v6, LUu0;->k:LRu0;

    if-eqz v1, :cond_2a

    iget-wide v7, v6, LUu0;->l:J

    const/16 v11, 0x8

    move-object v6, v1

    invoke-static/range {v5 .. v11}, LYu0;->c(LYu0;LRu0;JJI)V

    return-void

    :cond_2a
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "AwaitGesturePickup.initialDown was not initialized."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2b
    add-int/lit8 v11, v11, 0x1

    goto :goto_10

    :cond_2c
    :goto_11
    invoke-virtual {v5}, LYu0;->a()V

    return-void

    :cond_2d
    instance-of v7, v6, LWu0;

    if-eqz v7, :cond_3a

    check-cast v6, LWu0;

    sget-object v7, LNp1;->b:LNp1;

    if-eq v2, v7, :cond_2e

    goto/16 :goto_18

    :cond_2e
    iget-wide v9, v6, LWu0;->k:J

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v7, 0x0

    :goto_12
    if-ge v7, v2, :cond_30

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, LRu0;

    iget-wide v12, v12, LRu0;->a:J

    invoke-static {v12, v13, v9, v10}, LY51;->w(JJ)Z

    move-result v12

    if-eqz v12, :cond_2f

    goto :goto_13

    :cond_2f
    add-int/lit8 v7, v7, 0x1

    goto :goto_12

    :cond_30
    const/4 v11, 0x0

    :goto_13
    check-cast v11, LRu0;

    if-nez v11, :cond_31

    goto/16 :goto_18

    :cond_31
    invoke-static {v11}, Lbz0;->g(LRu0;)Z

    move-result v2

    sget-object v7, LUV;->a:LUV;

    if-eqz v2, :cond_36

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v9, 0x0

    :goto_14
    if-ge v9, v2, :cond_33

    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    move-object v12, v10

    check-cast v12, LRu0;

    iget-boolean v12, v12, LRu0;->d:Z

    if-eqz v12, :cond_32

    goto :goto_15

    :cond_32
    add-int/lit8 v9, v9, 0x1

    goto :goto_14

    :cond_33
    const/4 v10, 0x0

    :goto_15
    check-cast v10, LRu0;

    if-nez v10, :cond_35

    iget-boolean v1, v11, LRu0;->i:Z

    if-nez v1, :cond_34

    invoke-static {v11}, Lbz0;->g(LRu0;)Z

    move-result v1

    if-eqz v1, :cond_34

    new-instance v1, LQu0;

    invoke-direct {v1, v3}, LQu0;-><init>(I)V

    invoke-virtual {v5}, LYu0;->d()LCY1;

    move-result-object v16

    iget-object v2, v4, LnW;->c:LFg1;

    iget-object v3, v5, LYu0;->j:LZu0;

    iget-wide v6, v5, LYu0;->l:J

    move-object/from16 v19, v1

    move-object/from16 v18, v2

    move-object/from16 v20, v3

    move-wide/from16 v21, v6

    move-object/from16 v17, v11

    invoke-static/range {v16 .. v22}, Lbz0;->e(LCY1;LRu0;LFg1;LQu0;LZu0;J)V

    sget-object v1, LTC;->s:LD02;

    invoke-static {v4, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LBn2;

    invoke-interface {v1}, LBn2;->e()F

    move-result v1

    invoke-virtual {v5}, LYu0;->d()LCY1;

    move-result-object v2

    invoke-static {v1, v1}, LIK1;->J(FF)J

    move-result-wide v6

    invoke-virtual {v2, v6, v7}, LCY1;->l(J)J

    move-result-wide v1

    invoke-virtual {v5}, LYu0;->d()LCY1;

    move-result-object v3

    iget-object v3, v3, LCY1;->a:Ljava/lang/Object;

    check-cast v3, LtQ;

    iget-object v6, v3, LtQ;->b:Ljava/lang/Object;

    check-cast v6, Lwm2;

    iget-object v7, v6, Lwm2;->d:[LGJ;

    const/4 v9, 0x0

    invoke-static {v7, v9}, Lli;->t0([Ljava/lang/Object;LpV;)V

    const/4 v7, 0x0

    iput v7, v6, Lwm2;->e:I

    iget-object v6, v3, LtQ;->c:Ljava/lang/Object;

    check-cast v6, Lwm2;

    iget-object v10, v6, Lwm2;->d:[LGJ;

    invoke-static {v10, v9}, Lli;->t0([Ljava/lang/Object;LpV;)V

    iput v7, v6, Lwm2;->e:I

    iput-wide v14, v3, LtQ;->a:J

    new-instance v3, LXV;

    invoke-static {v1, v2}, LvW;->a(J)J

    move-result-wide v1

    invoke-direct {v3, v1, v2, v8}, LXV;-><init>(JZ)V

    invoke-virtual {v4, v3}, LnW;->C0(LYV;)V

    goto :goto_16

    :cond_34
    invoke-virtual {v4, v7}, LnW;->C0(LYV;)V

    :goto_16
    invoke-virtual {v5}, LYu0;->a()V

    return-void

    :cond_35
    iget-wide v1, v10, LRu0;->a:J

    iput-wide v1, v6, LWu0;->k:J

    return-void

    :cond_36
    iget-boolean v1, v11, LRu0;->i:Z

    if-eqz v1, :cond_37

    invoke-virtual {v4, v7}, LnW;->C0(LYV;)V

    return-void

    :cond_37
    iget-object v1, v4, LnW;->c:LFg1;

    new-instance v2, LQu0;

    invoke-direct {v2, v3}, LQu0;-><init>(I)V

    invoke-static {v11, v1, v2}, Lbz0;->S(LRu0;LFg1;LQu0;)J

    move-result-wide v6

    invoke-static {v11, v1, v2}, Lbz0;->R(LRu0;LFg1;LQu0;)J

    move-result-wide v1

    invoke-static {v1, v2, v6, v7}, Lsd1;->f(JJ)J

    move-result-wide v1

    invoke-static {v1, v2}, Lsd1;->c(J)F

    move-result v1

    cmpg-float v1, v1, p1

    if-nez v1, :cond_38

    goto :goto_18

    :cond_38
    iget-object v1, v4, LnW;->c:LFg1;

    new-instance v2, LQu0;

    invoke-direct {v2, v3}, LQu0;-><init>(I)V

    invoke-static {v11, v1, v2}, Lbz0;->S(LRu0;LFg1;LQu0;)J

    move-result-wide v6

    invoke-static {v11, v1, v2}, Lbz0;->R(LRu0;LFg1;LQu0;)J

    move-result-wide v1

    invoke-static {v1, v2, v6, v7}, Lsd1;->f(JJ)J

    move-result-wide v1

    iget-boolean v4, v11, LRu0;->i:Z

    if-eqz v4, :cond_39

    goto :goto_17

    :cond_39
    move-wide v14, v1

    :goto_17
    new-instance v1, LQu0;

    invoke-direct {v1, v3}, LQu0;-><init>(I)V

    invoke-virtual {v5, v11, v1, v14, v15}, LYu0;->e(LRu0;LQu0;J)V

    iput-boolean v8, v11, LRu0;->i:Z

    return-void

    :cond_3a
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_3b
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "currentDragState should not be null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3c
    :goto_18
    return-void
.end method

.method public m(LLp1;LNp1;J)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const/4 v3, 0x1

    iput-boolean v3, v0, LnW;->j:Z

    iget-boolean v4, v0, LnW;->e:Z

    if-eqz v4, :cond_35

    iget-object v4, v0, LnW;->o:Luh0;

    const/4 v5, 0x0

    if-nez v4, :cond_1

    iget-object v4, v0, LnW;->k:LQV;

    if-nez v4, :cond_0

    new-instance v4, LQV;

    sget-object v6, LPV;->c:LPV;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iput-object v6, v4, LQV;->f:LPV;

    iput-boolean v5, v4, LQV;->g:Z

    iput-object v4, v0, LnW;->k:LQV;

    :cond_0
    iput-object v4, v0, LnW;->o:Luh0;

    :cond_1
    iget-object v4, v0, LnW;->o:Luh0;

    if-eqz v4, :cond_34

    instance-of v6, v4, LQV;

    const-wide v7, 0x7fffffffffffffffL

    const-wide/16 v9, 0x0

    if-eqz v6, :cond_9

    check-cast v4, LQV;

    iget-object v6, v1, LLp1;->a:Ljava/lang/Object;

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_2

    goto/16 :goto_11

    :cond_2
    invoke-static {v1, v5}, Lc62;->e(LLp1;Z)Z

    move-result v5

    if-nez v5, :cond_3

    goto/16 :goto_11

    :cond_3
    iget-object v1, v1, LLp1;->a:Ljava/lang/Object;

    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUp1;

    iget-object v5, v4, LQV;->f:LPV;

    sget-object v6, LhW;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    if-ne v5, v3, :cond_5

    invoke-virtual {v0}, LnW;->J0()Z

    move-result v5

    if-nez v5, :cond_4

    sget-object v5, LPV;->a:LPV;

    goto :goto_0

    :cond_4
    sget-object v5, LPV;->b:LPV;

    goto :goto_0

    :cond_5
    iget-object v5, v4, LQV;->f:LPV;

    :goto_0
    iput-object v5, v4, LQV;->f:LPV;

    sget-object v6, LNp1;->a:LNp1;

    if-ne v2, v6, :cond_6

    sget-object v6, LPV;->b:LPV;

    if-ne v5, v6, :cond_6

    invoke-virtual {v1}, LUp1;->a()V

    iput-boolean v3, v4, LQV;->g:Z

    :cond_6
    sget-object v3, LNp1;->b:LNp1;

    if-ne v2, v3, :cond_35

    sget-object v2, LPV;->a:LPV;

    if-ne v5, v2, :cond_7

    iget-wide v2, v1, LUp1;->a:J

    const-wide/16 v4, 0x0

    const/16 v6, 0xc

    invoke-static/range {v0 .. v6}, LnW;->B0(LnW;LUp1;JJI)V

    return-void

    :cond_7
    iget-boolean v2, v4, LQV;->g:Z

    if-eqz v2, :cond_35

    invoke-virtual {v0, v1, v1, v9, v10}, LnW;->I0(LUp1;LUp1;J)V

    invoke-virtual {v0, v1, v9, v10}, LnW;->H0(LUp1;J)V

    iget-wide v1, v1, LUp1;->a:J

    iget-object v3, v0, LnW;->l:LTV;

    if-nez v3, :cond_8

    new-instance v3, LTV;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-wide v7, v3, LTV;->f:J

    iput-object v3, v0, LnW;->l:LTV;

    :cond_8
    iput-wide v1, v3, LTV;->f:J

    iput-object v3, v0, LnW;->o:Luh0;

    return-void

    :cond_9
    instance-of v6, v4, LSV;

    if-eqz v6, :cond_1f

    check-cast v4, LSV;

    sget-object v6, LNp1;->a:LNp1;

    if-ne v2, v6, :cond_a

    goto/16 :goto_11

    :cond_a
    iget-object v1, v1, LLp1;->a:Ljava/lang/Object;

    move-object v6, v1

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v9

    move v10, v5

    :goto_1
    if-ge v10, v9, :cond_c

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, LUp1;

    iget-wide v13, v13, LUp1;->a:J

    move-object/from16 p1, v12

    iget-wide v11, v4, LSV;->g:J

    invoke-static {v13, v14, v11, v12}, LY51;->w(JJ)Z

    move-result v11

    if-eqz v11, :cond_b

    move-object/from16 v12, p1

    goto :goto_2

    :cond_b
    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_c
    const/4 v12, 0x0

    :goto_2
    check-cast v12, LUp1;

    if-nez v12, :cond_10

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v9

    move v10, v5

    :goto_3
    if-ge v10, v9, :cond_e

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, LUp1;

    iget-boolean v12, v12, LUp1;->d:Z

    if-eqz v12, :cond_d

    goto :goto_4

    :cond_d
    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    :cond_e
    const/4 v11, 0x0

    :goto_4
    move-object v12, v11

    check-cast v12, LUp1;

    if-nez v12, :cond_f

    invoke-virtual {v0}, LnW;->z0()V

    return-void

    :cond_f
    iget-wide v9, v12, LUp1;->a:J

    iput-wide v9, v4, LSV;->g:J

    :cond_10
    sget-object v9, LNp1;->b:LNp1;

    const-string v10, "AwaitTouchSlop.touchSlopDetector was not initialized"

    const-string v11, "AwaitTouchSlop.initialDown was not initialized"

    if-ne v2, v9, :cond_1b

    invoke-virtual {v12}, LUp1;->b()Z

    move-result v9

    if-nez v9, :cond_18

    invoke-static {v12}, LpY0;->i(LUp1;)Z

    move-result v9

    if-eqz v9, :cond_14

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v3

    move v6, v5

    :goto_5
    if-ge v6, v3, :cond_12

    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LUp1;

    iget-boolean v8, v8, LUp1;->d:Z

    if-eqz v8, :cond_11

    goto :goto_6

    :cond_11
    add-int/lit8 v6, v6, 0x1

    goto :goto_5

    :cond_12
    const/4 v7, 0x0

    :goto_6
    check-cast v7, LUp1;

    if-nez v7, :cond_13

    invoke-virtual {v0}, LnW;->z0()V

    goto/16 :goto_7

    :cond_13
    iget-wide v6, v7, LUp1;->a:J

    iput-wide v6, v4, LSV;->g:J

    goto/16 :goto_7

    :cond_14
    sget-object v1, LTC;->s:LD02;

    invoke-static {v0, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LBn2;

    iget v6, v12, LUp1;->i:I

    invoke-static {v1, v6}, LgW;->g(LBn2;I)F

    move-result v18

    iget-object v13, v0, LnW;->r:Lrw;

    if-eqz v13, :cond_17

    iget-wide v14, v12, LUp1;->c:J

    iget-wide v5, v12, LUp1;->g:J

    move-wide/from16 v16, v5

    invoke-virtual/range {v13 .. v18}, Lrw;->a(JJF)J

    move-result-wide v5

    const-wide v13, 0x7fffffff7fffffffL

    and-long/2addr v13, v5

    const-wide v15, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v1, v13, v15

    if-eqz v1, :cond_16

    invoke-virtual {v12}, LUp1;->a()V

    iget-object v1, v4, LSV;->f:LUp1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, v1, v12, v5, v6}, LnW;->I0(LUp1;LUp1;J)V

    invoke-virtual {v0, v12, v5, v6}, LnW;->H0(LUp1;J)V

    iget-wide v5, v12, LUp1;->a:J

    iget-object v1, v0, LnW;->l:LTV;

    if-nez v1, :cond_15

    new-instance v1, LTV;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-wide v7, v1, LTV;->f:J

    iput-object v1, v0, LnW;->l:LTV;

    :cond_15
    iput-wide v5, v1, LTV;->f:J

    iput-object v1, v0, LnW;->o:Luh0;

    goto :goto_7

    :cond_16
    iput-boolean v3, v4, LSV;->h:Z

    goto :goto_7

    :cond_17
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Touch slop detector not initialized."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_18
    iget-object v1, v4, LSV;->f:LUp1;

    if-eqz v1, :cond_1a

    iget-wide v5, v4, LSV;->g:J

    iget-object v3, v0, LnW;->r:Lrw;

    if-eqz v3, :cond_19

    invoke-virtual {v0, v1, v5, v6, v3}, LnW;->A0(LUp1;JLrw;)V

    goto :goto_7

    :cond_19
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v10}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1a
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1b
    :goto_7
    sget-object v1, LNp1;->c:LNp1;

    if-ne v2, v1, :cond_35

    iget-boolean v1, v4, LSV;->h:Z

    if-eqz v1, :cond_35

    invoke-virtual {v12}, LUp1;->b()Z

    move-result v1

    if-eqz v1, :cond_1e

    iget-object v1, v4, LSV;->f:LUp1;

    if-eqz v1, :cond_1d

    iget-wide v2, v4, LSV;->g:J

    iget-object v4, v0, LnW;->r:Lrw;

    if-eqz v4, :cond_1c

    invoke-virtual {v0, v1, v2, v3, v4}, LnW;->A0(LUp1;JLrw;)V

    return-void

    :cond_1c
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v10}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1d
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1e
    const/4 v1, 0x0

    iput-boolean v1, v4, LSV;->h:Z

    return-void

    :cond_1f
    instance-of v5, v4, LRV;

    if-eqz v5, :cond_27

    check-cast v4, LRV;

    sget-object v5, LNp1;->c:LNp1;

    if-eq v2, v5, :cond_20

    goto/16 :goto_11

    :cond_20
    iget-object v1, v1, LLp1;->a:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_8
    if-ge v6, v5, :cond_22

    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LUp1;

    invoke-virtual {v7}, LUp1;->b()Z

    move-result v7

    if-eqz v7, :cond_21

    const/4 v3, 0x0

    goto :goto_9

    :cond_21
    add-int/lit8 v6, v6, 0x1

    goto :goto_8

    :cond_22
    :goto_9
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v5, 0x0

    :goto_a
    if-ge v5, v2, :cond_26

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUp1;

    iget-boolean v6, v6, LUp1;->d:Z

    if-eqz v6, :cond_25

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_23

    goto :goto_b

    :cond_23
    if-eqz v3, :cond_35

    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUp1;

    iget-wide v1, v1, LUp1;->c:J

    iget-object v3, v4, LRV;->f:LUp1;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v5, v3, LUp1;->c:J

    invoke-static {v1, v2, v5, v6}, Lsd1;->f(JJ)J

    move-result-wide v1

    move-wide v2, v1

    iget-object v1, v4, LRV;->f:LUp1;

    if-eqz v1, :cond_24

    move-wide v5, v2

    iget-wide v2, v4, LRV;->g:J

    move-wide v4, v5

    const/16 v6, 0x8

    invoke-static/range {v0 .. v6}, LnW;->B0(LnW;LUp1;JJI)V

    return-void

    :cond_24
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "AwaitGesturePickup.initialDown was not initialized."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_25
    add-int/lit8 v5, v5, 0x1

    goto :goto_a

    :cond_26
    :goto_b
    invoke-virtual {v0}, LnW;->z0()V

    return-void

    :cond_27
    instance-of v5, v4, LTV;

    if-eqz v5, :cond_33

    check-cast v4, LTV;

    sget-object v5, LNp1;->b:LNp1;

    if-eq v2, v5, :cond_28

    goto/16 :goto_11

    :cond_28
    iget-wide v5, v4, LTV;->f:J

    iget-object v2, v1, LLp1;->a:Ljava/lang/Object;

    move-object v7, v2

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v8, 0x0

    :goto_c
    if-ge v8, v7, :cond_2a

    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, LUp1;

    iget-wide v12, v12, LUp1;->a:J

    invoke-static {v12, v13, v5, v6}, LY51;->w(JJ)Z

    move-result v12

    if-eqz v12, :cond_29

    goto :goto_d

    :cond_29
    add-int/lit8 v8, v8, 0x1

    goto :goto_c

    :cond_2a
    const/4 v11, 0x0

    :goto_d
    check-cast v11, LUp1;

    if-nez v11, :cond_2b

    goto/16 :goto_11

    :cond_2b
    invoke-static {v11}, LpY0;->i(LUp1;)Z

    move-result v2

    sget-object v5, LUV;->a:LUV;

    if-eqz v2, :cond_30

    iget-object v1, v1, LLp1;->a:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_e
    if-ge v3, v2, :cond_2d

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LUp1;

    iget-boolean v7, v7, LUp1;->d:Z

    if-eqz v7, :cond_2c

    goto :goto_f

    :cond_2c
    add-int/lit8 v3, v3, 0x1

    goto :goto_e

    :cond_2d
    const/4 v6, 0x0

    :goto_f
    check-cast v6, LUp1;

    if-nez v6, :cond_2f

    invoke-virtual {v11}, LUp1;->b()Z

    move-result v1

    if-nez v1, :cond_2e

    invoke-static {v11}, LpY0;->i(LUp1;)Z

    move-result v1

    if-eqz v1, :cond_2e

    invoke-virtual {v0}, LnW;->G0()LCY1;

    move-result-object v1

    invoke-static {v1, v11, v9, v10}, LH02;->f(LCY1;LUp1;J)V

    sget-object v1, LTC;->s:LD02;

    invoke-static {v0, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LBn2;

    invoke-interface {v1}, LBn2;->e()F

    move-result v1

    invoke-virtual {v0}, LnW;->G0()LCY1;

    move-result-object v2

    invoke-static {v1, v1}, LIK1;->J(FF)J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, LCY1;->l(J)J

    move-result-wide v1

    invoke-virtual {v0}, LnW;->G0()LCY1;

    move-result-object v3

    iget-object v3, v3, LCY1;->a:Ljava/lang/Object;

    check-cast v3, LtQ;

    iget-object v4, v3, LtQ;->b:Ljava/lang/Object;

    check-cast v4, Lwm2;

    iget-object v5, v4, Lwm2;->d:[LGJ;

    const/4 v6, 0x0

    invoke-static {v5, v6}, Lli;->t0([Ljava/lang/Object;LpV;)V

    const/4 v5, 0x0

    iput v5, v4, Lwm2;->e:I

    iget-object v4, v3, LtQ;->c:Ljava/lang/Object;

    check-cast v4, Lwm2;

    iget-object v7, v4, Lwm2;->d:[LGJ;

    invoke-static {v7, v6}, Lli;->t0([Ljava/lang/Object;LpV;)V

    iput v5, v4, Lwm2;->e:I

    iput-wide v9, v3, LtQ;->a:J

    invoke-virtual {v0}, LnW;->F0()Ltv;

    move-result-object v3

    new-instance v4, LXV;

    invoke-static {v1, v2}, LvW;->a(J)J

    move-result-wide v1

    invoke-direct {v4, v1, v2, v5}, LXV;-><init>(JZ)V

    invoke-interface {v3, v4}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    iput-boolean v5, v0, LnW;->j:Z

    goto :goto_10

    :cond_2e
    invoke-virtual {v0}, LnW;->F0()Ltv;

    move-result-object v1

    invoke-interface {v1, v5}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_10
    invoke-virtual {v0}, LnW;->z0()V

    return-void

    :cond_2f
    iget-wide v1, v6, LUp1;->a:J

    iput-wide v1, v4, LTV;->f:J

    return-void

    :cond_30
    invoke-virtual {v11}, LUp1;->b()Z

    move-result v1

    if-eqz v1, :cond_31

    invoke-virtual {v0}, LnW;->F0()Ltv;

    move-result-object v1

    invoke-interface {v1, v5}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_31
    invoke-static {v11, v3}, LpY0;->B(LUp1;Z)J

    move-result-wide v1

    invoke-static {v1, v2}, Lsd1;->c(J)F

    move-result v1

    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-nez v1, :cond_32

    goto :goto_11

    :cond_32
    const/4 v1, 0x0

    invoke-static {v11, v1}, LpY0;->B(LUp1;Z)J

    move-result-wide v1

    invoke-virtual {v0, v11, v1, v2}, LnW;->H0(LUp1;J)V

    invoke-virtual {v11}, LUp1;->a()V

    return-void

    :cond_33
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_34
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "currentDragState should not be null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_35
    :goto_11
    return-void
.end method

.method public final onDetach()V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, LnW;->i:Z

    invoke-virtual {p0}, LnW;->x0()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LnW;->t:J

    return-void
.end method

.method public final x0()V
    .locals 3

    iget-object v0, p0, LnW;->h:LpW;

    if-eqz v0, :cond_1

    iget-object v1, p0, LnW;->f:Ls31;

    if-eqz v1, :cond_0

    new-instance v2, LoW;

    invoke-direct {v2, v0}, LoW;-><init>(LpW;)V

    check-cast v1, Lt31;

    invoke-virtual {v1, v2}, Lt31;->b(LRx0;)Z

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LnW;->h:LpW;

    :cond_1
    return-void
.end method

.method public abstract y0(LlW;LmW;)Ljava/lang/Object;
.end method

.method public final z0()V
    .locals 3

    iget-object v0, p0, LnW;->k:LQV;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    new-instance v0, LQV;

    sget-object v2, LPV;->c:LPV;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v2, v0, LQV;->f:LPV;

    iput-boolean v1, v0, LQV;->g:Z

    iput-object v0, p0, LnW;->k:LQV;

    :cond_0
    sget-object v2, LPV;->c:LPV;

    iput-object v2, v0, LQV;->f:LPV;

    iput-boolean v1, v0, LQV;->g:Z

    iput-object v0, p0, LnW;->o:Luh0;

    return-void
.end method
