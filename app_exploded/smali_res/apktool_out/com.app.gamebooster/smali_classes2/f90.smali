.class public final Lf90;
.super Lkg0;
.source "SourceFile"


# instance fields
.field public final synthetic e:I

.field public final f:F

.field public final g:F

.field public final h:F

.field public final i:F


# direct methods
.method public constructor <init>(Ld62;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lf90;->e:I

    .line 8
    invoke-direct {p0, p1}, Lkg0;-><init>(Ljg0;)V

    .line 9
    iget v0, p1, Ljg0;->s:F

    .line 10
    iput v0, p0, Lf90;->f:F

    .line 11
    iget v0, p1, Ljg0;->t:F

    .line 12
    iput v0, p0, Lf90;->g:F

    .line 13
    invoke-virtual {p1}, Ljg0;->o()F

    move-result v0

    iput v0, p0, Lf90;->h:F

    .line 14
    invoke-virtual {p1}, Ljg0;->p()F

    move-result p1

    iput p1, p0, Lf90;->i:F

    return-void
.end method

.method public constructor <init>(Le90;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lf90;->e:I

    .line 1
    invoke-direct {p0, p1}, Lkg0;-><init>(Ljg0;)V

    .line 2
    iget v0, p1, Ljg0;->s:F

    .line 3
    iput v0, p0, Lf90;->f:F

    .line 4
    iget v0, p1, Ljg0;->t:F

    .line 5
    iput v0, p0, Lf90;->g:F

    .line 6
    invoke-virtual {p1}, Ljg0;->o()F

    move-result v0

    iput v0, p0, Lf90;->h:F

    .line 7
    invoke-virtual {p1}, Ljg0;->p()F

    move-result p1

    iput p1, p0, Lf90;->i:F

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/WritableMap;)V
    .locals 3

    iget v0, p0, Lf90;->e:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Lkg0;->a(Lcom/facebook/react/bridge/WritableMap;)V

    iget v0, p0, Lf90;->f:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "x"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lf90;->g:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "y"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lf90;->h:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteX"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lf90;->i:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteY"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-void

    :pswitch_0
    invoke-super {p0, p1}, Lkg0;->a(Lcom/facebook/react/bridge/WritableMap;)V

    iget v0, p0, Lf90;->f:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "x"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lf90;->g:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "y"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lf90;->h:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteX"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lf90;->i:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteY"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
