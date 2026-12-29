.class public final LYs1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoL1;


# instance fields
.field public final a:I

.field public final synthetic b:Lbt1;


# direct methods
.method public constructor <init>(Lbt1;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYs1;->b:Lbt1;

    iput p2, p0, LYs1;->a:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget v0, p0, LYs1;->a:I

    iget-object v1, p0, LYs1;->b:Lbt1;

    iget-object v2, v1, Lbt1;->t:[LnL1;

    aget-object v0, v2, v0

    iget-object v2, v0, LnL1;->h:LoX;

    if-eqz v2, :cond_1

    invoke-interface {v2}, LoX;->getState()I

    move-result v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v0, LnL1;->h:LoX;

    invoke-interface {v0}, LoX;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    move-result-object v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    throw v0

    :cond_1
    :goto_0
    iget-object v0, v1, Lbt1;->l:LHS;

    iget-object v2, v1, Lbt1;->d:LXO;

    iget v1, v1, Lbt1;->D:I

    invoke-virtual {v2, v1}, LXO;->b(I)I

    move-result v1

    iget-object v2, v0, LHS;->c:Ljava/lang/Object;

    check-cast v2, Ljava/io/IOException;

    if-nez v2, :cond_5

    iget-object v0, v0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LdQ0;

    if-eqz v0, :cond_4

    const/high16 v2, -0x80000000

    if-ne v1, v2, :cond_2

    iget v1, v0, LdQ0;->a:I

    :cond_2
    iget-object v2, v0, LdQ0;->e:Ljava/io/IOException;

    if-eqz v2, :cond_4

    iget v0, v0, LdQ0;->f:I

    if-gt v0, v1, :cond_3

    goto :goto_1

    :cond_3
    throw v2

    :cond_4
    :goto_1
    return-void

    :cond_5
    throw v2
.end method

.method public final b(Lgz2;LJM;I)I
    .locals 5

    iget-object v0, p0, LYs1;->b:Lbt1;

    invoke-virtual {v0}, Lbt1;->D()Z

    move-result v1

    const/4 v2, -0x3

    if-eqz v1, :cond_0

    return v2

    :cond_0
    iget v1, p0, LYs1;->a:I

    invoke-virtual {v0, v1}, Lbt1;->z(I)V

    iget-object v3, v0, Lbt1;->t:[LnL1;

    aget-object v3, v3, v1

    iget-boolean v4, v0, Lbt1;->M:Z

    invoke-virtual {v3, p1, p2, p3, v4}, LnL1;->t(Lgz2;LJM;IZ)I

    move-result p1

    if-ne p1, v2, :cond_1

    invoke-virtual {v0, v1}, Lbt1;->A(I)V

    :cond_1
    return p1
.end method

.method public final c(J)I
    .locals 4

    iget-object v0, p0, LYs1;->b:Lbt1;

    invoke-virtual {v0}, Lbt1;->D()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget v1, p0, LYs1;->a:I

    invoke-virtual {v0, v1}, Lbt1;->z(I)V

    iget-object v2, v0, Lbt1;->t:[LnL1;

    aget-object v2, v2, v1

    iget-boolean v3, v0, Lbt1;->M:Z

    invoke-virtual {v2, p1, p2, v3}, LnL1;->n(JZ)I

    move-result p1

    invoke-virtual {v2, p1}, LnL1;->x(I)V

    if-nez p1, :cond_1

    invoke-virtual {v0, v1}, Lbt1;->A(I)V

    :cond_1
    return p1
.end method

.method public final isReady()Z
    .locals 3

    iget-object v0, p0, LYs1;->b:Lbt1;

    invoke-virtual {v0}, Lbt1;->D()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, v0, Lbt1;->t:[LnL1;

    iget v2, p0, LYs1;->a:I

    aget-object v1, v1, v2

    iget-boolean v0, v0, Lbt1;->M:Z

    invoke-virtual {v1, v0}, LnL1;->p(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
