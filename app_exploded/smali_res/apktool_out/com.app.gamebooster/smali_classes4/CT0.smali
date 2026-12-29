.class public final LCT0;
.super Lkg0;
.source "SourceFile"


# instance fields
.field public final e:F

.field public final f:F

.field public final g:F

.field public final h:F

.field public final i:I


# direct methods
.method public constructor <init>(LBT0;)V
    .locals 4

    invoke-direct {p0, p1}, Lkg0;-><init>(Ljg0;)V

    iget v0, p1, Ljg0;->s:F

    iput v0, p0, LCT0;->e:F

    iget v0, p1, Ljg0;->t:F

    iput v0, p0, LCT0;->f:F

    invoke-virtual {p1}, Ljg0;->o()F

    move-result v0

    iput v0, p0, LCT0;->g:F

    invoke-virtual {p1}, Ljg0;->p()F

    move-result v0

    iput v0, p0, LCT0;->h:F

    iget-wide v0, p1, LBT0;->S:J

    iget-wide v2, p1, LBT0;->R:J

    sub-long/2addr v0, v2

    long-to-int p1, v0

    iput p1, p0, LCT0;->i:I

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/WritableMap;)V
    .locals 3

    invoke-super {p0, p1}, Lkg0;->a(Lcom/facebook/react/bridge/WritableMap;)V

    iget v0, p0, LCT0;->e:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "x"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, LCT0;->f:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "y"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, LCT0;->g:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteX"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, LCT0;->h:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteY"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v0, "duration"

    iget v1, p0, LCT0;->i:I

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    return-void
.end method
