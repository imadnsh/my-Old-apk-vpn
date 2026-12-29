.class public final LBI1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lvi0;


# instance fields
.field public a:I

.field public b:F

.field public c:F

.field public d:F

.field public e:F

.field public f:F

.field public g:J

.field public h:J

.field public i:F

.field public j:F

.field public k:F

.field public l:J

.field public m:LAS1;

.field public n:Z

.field public o:I

.field public p:J

.field public q:LcR;

.field public r:LbJ0;

.field public s:I

.field public t:Lvh1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, LBI1;->b:F

    iput v0, p0, LBI1;->c:F

    iput v0, p0, LBI1;->d:F

    sget-wide v0, Lwi0;->a:J

    iput-wide v0, p0, LBI1;->g:J

    iput-wide v0, p0, LBI1;->h:J

    const/high16 v0, 0x41000000    # 8.0f

    iput v0, p0, LBI1;->k:F

    sget-wide v0, LGd2;->b:J

    iput-wide v0, p0, LBI1;->l:J

    sget-object v0, LeM;->d:Lcl0;

    iput-object v0, p0, LBI1;->m:LAS1;

    const/4 v0, 0x0

    iput v0, p0, LBI1;->o:I

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, LBI1;->p:J

    invoke-static {}, LGa2;->b()LdR;

    move-result-object v0

    iput-object v0, p0, LBI1;->q:LcR;

    sget-object v0, LbJ0;->a:LbJ0;

    iput-object v0, p0, LBI1;->r:LbJ0;

    const/4 v0, 0x3

    iput v0, p0, LBI1;->s:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p0, v0}, LBI1;->o(F)V

    invoke-virtual {p0, v0}, LBI1;->q(F)V

    invoke-virtual {p0, v0}, LBI1;->c(F)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LBI1;->y(F)V

    invoke-virtual {p0, v0}, LBI1;->t(F)V

    sget-wide v1, Lwi0;->a:J

    invoke-virtual {p0, v1, v2}, LBI1;->f(J)V

    invoke-virtual {p0, v1, v2}, LBI1;->w(J)V

    invoke-virtual {p0, v0}, LBI1;->m(F)V

    iget v1, p0, LBI1;->j:F

    cmpg-float v1, v1, v0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget v1, p0, LBI1;->a:I

    or-int/lit16 v1, v1, 0x400

    iput v1, p0, LBI1;->a:I

    iput v0, p0, LBI1;->j:F

    :goto_0
    const/high16 v0, 0x41000000    # 8.0f

    invoke-virtual {p0, v0}, LBI1;->j(F)V

    sget-wide v0, LGd2;->b:J

    invoke-virtual {p0, v0, v1}, LBI1;->x(J)V

    sget-object v0, LeM;->d:Lcl0;

    invoke-virtual {p0, v0}, LBI1;->v(LAS1;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LBI1;->k(Z)V

    iget v1, p0, LBI1;->s:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_1

    goto :goto_1

    :cond_1
    iget v1, p0, LBI1;->a:I

    const/high16 v3, 0x80000

    or-int/2addr v1, v3

    iput v1, p0, LBI1;->a:I

    iput v2, p0, LBI1;->s:I

    :goto_1
    iget v1, p0, LBI1;->o:I

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    iget v1, p0, LBI1;->a:I

    const v2, 0x8000

    or-int/2addr v1, v2

    iput v1, p0, LBI1;->a:I

    iput v0, p0, LBI1;->o:I

    :goto_2
    const-wide v1, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v1, p0, LBI1;->p:J

    const/4 v1, 0x0

    iput-object v1, p0, LBI1;->t:Lvh1;

    iput v0, p0, LBI1;->a:I

    return-void
.end method

.method public final c(F)V
    .locals 1

    iget v0, p0, LBI1;->d:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, LBI1;->a:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LBI1;->a:I

    iput p1, p0, LBI1;->d:F

    return-void
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, LBI1;->q:LcR;

    invoke-interface {v0}, LcR;->d0()F

    move-result v0

    return v0
.end method

.method public final f(J)V
    .locals 2

    iget-wide v0, p0, LBI1;->g:J

    invoke-static {v0, v1, p1, p2}, Lzz;->c(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, LBI1;->a:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, LBI1;->a:I

    iput-wide p1, p0, LBI1;->g:J

    :cond_0
    return-void
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, LBI1;->q:LcR;

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    return v0
.end method

.method public final j(F)V
    .locals 1

    iget v0, p0, LBI1;->k:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, LBI1;->a:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, LBI1;->a:I

    iput p1, p0, LBI1;->k:F

    return-void
.end method

.method public final k(Z)V
    .locals 1

    iget-boolean v0, p0, LBI1;->n:Z

    if-eq v0, p1, :cond_0

    iget v0, p0, LBI1;->a:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, LBI1;->a:I

    iput-boolean p1, p0, LBI1;->n:Z

    :cond_0
    return-void
.end method

.method public final m(F)V
    .locals 1

    iget v0, p0, LBI1;->i:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, LBI1;->a:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, LBI1;->a:I

    iput p1, p0, LBI1;->i:F

    return-void
.end method

.method public final o(F)V
    .locals 1

    iget v0, p0, LBI1;->b:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, LBI1;->a:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LBI1;->a:I

    iput p1, p0, LBI1;->b:F

    return-void
.end method

.method public final q(F)V
    .locals 1

    iget v0, p0, LBI1;->c:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, LBI1;->a:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, LBI1;->a:I

    iput p1, p0, LBI1;->c:F

    return-void
.end method

.method public final t(F)V
    .locals 1

    iget v0, p0, LBI1;->f:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, LBI1;->a:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, LBI1;->a:I

    iput p1, p0, LBI1;->f:F

    return-void
.end method

.method public final v(LAS1;)V
    .locals 1

    iget-object v0, p0, LBI1;->m:LAS1;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, LBI1;->a:I

    or-int/lit16 v0, v0, 0x2000

    iput v0, p0, LBI1;->a:I

    iput-object p1, p0, LBI1;->m:LAS1;

    :cond_0
    return-void
.end method

.method public final w(J)V
    .locals 2

    iget-wide v0, p0, LBI1;->h:J

    invoke-static {v0, v1, p1, p2}, Lzz;->c(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, LBI1;->a:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, LBI1;->a:I

    iput-wide p1, p0, LBI1;->h:J

    :cond_0
    return-void
.end method

.method public final x(J)V
    .locals 2

    iget-wide v0, p0, LBI1;->l:J

    invoke-static {v0, v1, p1, p2}, LGd2;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, LBI1;->a:I

    or-int/lit16 v0, v0, 0x1000

    iput v0, p0, LBI1;->a:I

    iput-wide p1, p0, LBI1;->l:J

    :cond_0
    return-void
.end method

.method public final y(F)V
    .locals 1

    iget v0, p0, LBI1;->e:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, LBI1;->a:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, LBI1;->a:I

    iput p1, p0, LBI1;->e:F

    return-void
.end method
