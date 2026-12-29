.class public final LDr1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LcR;


# instance fields
.field public final synthetic a:LcR;

.field public b:Z

.field public c:Z

.field public final d:Lj41;


# direct methods
.method public constructor <init>(LcR;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDr1;->a:LcR;

    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    iput-object p1, p0, LDr1;->d:Lj41;

    return-void
.end method


# virtual methods
.method public final G(F)I
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1}, LcR;->G(F)I

    move-result p1

    return p1
.end method

.method public final I(J)F
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1, p2}, LcR;->I(J)F

    move-result p1

    return p1
.end method

.method public final X(I)F
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1}, LcR;->X(I)F

    move-result p1

    return p1
.end method

.method public final Y(F)F
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1}, LcR;->Y(F)F

    move-result p1

    return p1
.end method

.method public final a()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, LDr1;->c:Z

    iget-object v0, p0, LDr1;->d:Lj41;

    invoke-virtual {v0}, Lj41;->d()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lj41;->g(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final c()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, LDr1;->b:Z

    iget-object v0, p0, LDr1;->d:Lj41;

    invoke-virtual {v0}, Lj41;->d()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lj41;->g(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0}, LcR;->d0()F

    move-result v0

    return v0
.end method

.method public final f(LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p1, LBr1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LBr1;

    iget v1, v0, LBr1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LBr1;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LBr1;

    invoke-direct {v0, p0, p1}, LBr1;-><init>(LDr1;LAF;)V

    :goto_0
    iget-object p1, v0, LBr1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LBr1;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, v0, LBr1;->h:I

    iget-object p1, p0, LDr1;->d:Lj41;

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    iput-boolean p1, p0, LDr1;->b:Z

    iput-boolean p1, p0, LDr1;->c:Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final f0(F)F
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1}, LcR;->f0(F)F

    move-result p1

    return p1
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    return v0
.end method

.method public final h(F)J
    .locals 2

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1}, LcR;->h(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final i(J)J
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1, p2}, LcR;->i(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final j(LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, LCr1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LCr1;

    iget v1, v0, LCr1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LCr1;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LCr1;

    invoke-direct {v0, p0, p1}, LCr1;-><init>(LDr1;LAF;)V

    :goto_0
    iget-object p1, v0, LCr1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LCr1;->h:I

    iget-object v3, p0, LDr1;->d:Lj41;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p1, p0, LDr1;->b:Z

    if-nez p1, :cond_4

    iget-boolean p1, p0, LDr1;->c:Z

    if-nez p1, :cond_4

    iput v4, v0, LCr1;->h:I

    invoke-virtual {v3, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    invoke-virtual {v3, p1}, Lj41;->g(Ljava/lang/Object;)V

    :cond_4
    iget-boolean p1, p0, LDr1;->b:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final m0(J)J
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1, p2}, LcR;->m0(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final n(J)F
    .locals 1

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1, p2}, LcR;->n(J)F

    move-result p1

    return p1
.end method

.method public final u(F)J
    .locals 2

    iget-object v0, p0, LDr1;->a:LcR;

    invoke-interface {v0, p1}, LcR;->u(F)J

    move-result-wide v0

    return-wide v0
.end method
