.class public final Lgl0;
.super Lkg0;
.source "SourceFile"


# instance fields
.field public final e:F

.field public final f:F

.field public final g:F

.field public final h:F

.field public final i:LK12;


# direct methods
.method public constructor <init>(Lfl0;)V
    .locals 1

    invoke-direct {p0, p1}, Lkg0;-><init>(Ljg0;)V

    iget v0, p1, Ljg0;->s:F

    iput v0, p0, Lgl0;->e:F

    iget v0, p1, Ljg0;->t:F

    iput v0, p0, Lgl0;->f:F

    invoke-virtual {p1}, Ljg0;->o()F

    move-result v0

    iput v0, p0, Lgl0;->g:F

    invoke-virtual {p1}, Ljg0;->p()F

    move-result v0

    iput v0, p0, Lgl0;->h:F

    iget-object p1, p1, Lfl0;->N:LK12;

    iput-object p1, p0, Lgl0;->i:LK12;

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/WritableMap;)V
    .locals 5

    invoke-super {p0, p1}, Lkg0;->a(Lcom/facebook/react/bridge/WritableMap;)V

    iget v0, p0, Lgl0;->e:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "x"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lgl0;->f:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "y"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lgl0;->g:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteX"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v0, p0, Lgl0;->h:F

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "absoluteY"

    invoke-interface {p1, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget-object v0, p0, Lgl0;->i:LK12;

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
