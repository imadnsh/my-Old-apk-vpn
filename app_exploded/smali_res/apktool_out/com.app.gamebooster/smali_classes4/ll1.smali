.class public final Lll1;
.super Lkg0;
.source "SourceFile"


# instance fields
.field public final e:F

.field public final f:F

.field public final g:F

.field public final h:F

.field public final i:F

.field public final j:F

.field public final k:F

.field public final l:F

.field public final m:LK12;


# direct methods
.method public constructor <init>(Lkl1;)V
    .locals 2

    invoke-direct {p0, p1}, Lkg0;-><init>(Ljg0;)V

    iget v0, p1, Ljg0;->s:F

    iput v0, p0, Lll1;->e:F

    iget v0, p1, Ljg0;->t:F

    iput v0, p0, Lll1;->f:F

    invoke-virtual {p1}, Ljg0;->o()F

    move-result v0

    iput v0, p0, Lll1;->g:F

    invoke-virtual {p1}, Ljg0;->p()F

    move-result v0

    iput v0, p0, Lll1;->h:F

    iget v0, p1, Lkl1;->g0:F

    iget v1, p1, Lkl1;->c0:F

    sub-float/2addr v0, v1

    iget v1, p1, Lkl1;->e0:F

    add-float/2addr v0, v1

    iput v0, p0, Lll1;->i:F

    iget v0, p1, Lkl1;->h0:F

    iget v1, p1, Lkl1;->d0:F

    sub-float/2addr v0, v1

    iget v1, p1, Lkl1;->f0:F

    add-float/2addr v0, v1

    iput v0, p0, Lll1;->j:F

    iget v0, p1, Lkl1;->L:F

    iput v0, p0, Lll1;->k:F

    iget v0, p1, Lkl1;->M:F

    iput v0, p0, Lll1;->l:F

    iget-object p1, p1, Lkl1;->n0:LK12;

    iput-object p1, p0, Lll1;->m:LK12;

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/WritableMap;)V
    .locals 5

    invoke-super {p0, p1}, Lkg0;->a(Lcom/facebook/react/bridge/WritableMap;)V

    iget v0, p0, Lll1;->e:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "x"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lll1;->f:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "y"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lll1;->g:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteX"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lll1;->h:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteY"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lll1;->i:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "translationX"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lll1;->j:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "translationY"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lll1;->k:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "velocityX"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lll1;->l:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "velocityY"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget-object v0, p0, Lll1;->m:LK12;

    iget-wide v1, v0, LK12;->e:D

    const-wide/high16 v3, -0x4010000000000000L    # -1.0

    cmpg-double v1, v1, v3

    if-nez v1, :cond_0

    return-void

    :cond_0
    const-string v1, "stylusData"

    invoke-virtual {v0}, LK12;->a()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method
