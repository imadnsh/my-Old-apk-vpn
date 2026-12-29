.class public final LbW1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Lbz;

.field public final c:LKl1;

.field public d:Lkotlin/jvm/functions/Function1;

.field public final e:[F

.field public final f:LLl1;

.field public g:Z

.field public final h:LKl1;

.field public final i:LKl1;

.field public final j:LOl1;

.field public final k:Lma;

.field public final l:LKl1;

.field public final m:LKl1;

.field public final n:LaW1;

.field public final o:Lg41;


# direct methods
.method public constructor <init>(FILbz;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LbW1;->a:I

    iput-object p3, p0, LbW1;->b:Lbz;

    new-instance p3, LKl1;

    invoke-direct {p3, p1}, LKl1;-><init>(F)V

    iput-object p3, p0, LbW1;->c:LKl1;

    const/4 p3, 0x0

    if-nez p2, :cond_0

    new-array p2, p3, [F

    goto :goto_1

    :cond_0
    add-int/lit8 v0, p2, 0x2

    new-array v1, v0, [F

    move v2, p3

    :goto_0
    if-ge v2, v0, :cond_1

    int-to-float v3, v2

    add-int/lit8 v4, p2, 0x1

    int-to-float v4, v4

    div-float/2addr v3, v4

    aput v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    move-object p2, v1

    :goto_1
    iput-object p2, p0, LbW1;->e:[F

    new-instance p2, LLl1;

    invoke-direct {p2, p3}, LLl1;-><init>(I)V

    iput-object p2, p0, LbW1;->f:LLl1;

    new-instance p2, LKl1;

    const/4 p3, 0x0

    invoke-direct {p2, p3}, LKl1;-><init>(F)V

    iput-object p2, p0, LbW1;->h:LKl1;

    new-instance p2, LKl1;

    invoke-direct {p2, p3}, LKl1;-><init>(F)V

    iput-object p2, p0, LbW1;->i:LKl1;

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, LbW1;->j:LOl1;

    new-instance p2, Lma;

    const/16 v0, 0x19

    invoke-direct {p2, p0, v0}, Lma;-><init>(Ljava/lang/Object;I)V

    iput-object p2, p0, LbW1;->k:Lma;

    iget-object p2, p0, LbW1;->b:Lbz;

    iget v0, p2, Lbz;->a:F

    iget p2, p2, Lbz;->b:F

    sub-float/2addr p2, v0

    cmpg-float v1, p2, p3

    if-nez v1, :cond_2

    move p1, p3

    goto :goto_2

    :cond_2
    sub-float/2addr p1, v0

    div-float/2addr p1, p2

    :goto_2
    const/high16 p2, 0x3f800000    # 1.0f

    invoke-static {p1, p3, p2}, Lfk0;->q(FFF)F

    move-result p1

    invoke-static {p3, p3, p1}, LeM;->a0(FFF)F

    move-result p1

    new-instance p2, LKl1;

    invoke-direct {p2, p1}, LKl1;-><init>(F)V

    iput-object p2, p0, LbW1;->l:LKl1;

    new-instance p1, LKl1;

    invoke-direct {p1, p3}, LKl1;-><init>(F)V

    iput-object p1, p0, LbW1;->m:LKl1;

    new-instance p1, LaW1;

    invoke-direct {p1, p0}, LaW1;-><init>(LbW1;)V

    iput-object p1, p0, LbW1;->n:LaW1;

    new-instance p1, Lg41;

    invoke-direct {p1}, Lg41;-><init>()V

    iput-object p1, p0, LbW1;->o:Lg41;

    return-void
.end method


# virtual methods
.method public final a(F)V
    .locals 6

    iget-object v0, p0, LbW1;->f:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    int-to-float v0, v0

    iget-object v1, p0, LbW1;->i:LKl1;

    invoke-virtual {v1}, LKl1;->h()F

    move-result v2

    const/4 v3, 0x2

    int-to-float v3, v3

    div-float/2addr v2, v3

    sub-float/2addr v0, v2

    const/4 v2, 0x0

    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    move-result v0

    invoke-virtual {v1}, LKl1;->h()F

    move-result v1

    div-float/2addr v1, v3

    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    move-result v1

    iget-object v3, p0, LbW1;->l:LKl1;

    invoke-virtual {v3}, LKl1;->h()F

    move-result v4

    add-float/2addr v4, p1

    iget-object p1, p0, LbW1;->m:LKl1;

    invoke-virtual {p1}, LKl1;->h()F

    move-result v5

    add-float/2addr v5, v4

    invoke-virtual {v3, v5}, LKl1;->i(F)V

    invoke-virtual {p1, v2}, LKl1;->i(F)V

    invoke-virtual {v3}, LKl1;->h()F

    move-result p1

    iget-object v3, p0, LbW1;->e:[F

    invoke-static {p1, v3, v1, v0}, LYV1;->d(F[FFF)F

    move-result p1

    iget-object v3, p0, LbW1;->b:Lbz;

    iget v4, v3, Lbz;->a:F

    iget v3, v3, Lbz;->b:F

    sub-float/2addr v0, v1

    cmpg-float v5, v0, v2

    if-nez v5, :cond_0

    move p1, v2

    goto :goto_0

    :cond_0
    sub-float/2addr p1, v1

    div-float/2addr p1, v0

    :goto_0
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {p1, v2, v0}, Lfk0;->q(FFF)F

    move-result p1

    invoke-static {v4, v3, p1}, LeM;->a0(FFF)F

    move-result p1

    iget-object v0, p0, LbW1;->c:LKl1;

    invoke-virtual {v0}, LKl1;->h()F

    move-result v0

    cmpg-float v0, p1, v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LbW1;->d:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_2

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_2
    invoke-virtual {p0, p1}, LbW1;->b(F)V

    return-void
.end method

.method public final b(F)V
    .locals 3

    iget-object v0, p0, LbW1;->b:Lbz;

    iget v1, v0, Lbz;->a:F

    iget v0, v0, Lbz;->b:F

    invoke-static {p1, v1, v0}, Lfk0;->q(FFF)F

    move-result p1

    iget-object v2, p0, LbW1;->e:[F

    invoke-static {p1, v2, v1, v0}, LYV1;->d(F[FFF)F

    move-result p1

    iget-object v0, p0, LbW1;->c:LKl1;

    invoke-virtual {v0, p1}, LKl1;->i(F)V

    return-void
.end method
