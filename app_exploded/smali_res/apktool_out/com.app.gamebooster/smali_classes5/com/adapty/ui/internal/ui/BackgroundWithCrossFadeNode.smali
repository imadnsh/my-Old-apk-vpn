.class final Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LHW;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0013\u0010\r\u001a\u00020\u000c*\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0019\u001a\u0004\u0008\u0008\u0010\u001a\"\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;",
        "Lg11;",
        "LHW;",
        "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;",
        "crossFadeBrush",
        "LAS1;",
        "shape",
        "",
        "isDarkTheme",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)V",
        "LKE;",
        "LTi2;",
        "draw",
        "(LKE;)V",
        "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;",
        "getCrossFadeBrush",
        "()Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;",
        "setCrossFadeBrush",
        "(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;)V",
        "LAS1;",
        "getShape",
        "()LAS1;",
        "setShape",
        "(LAS1;)V",
        "Z",
        "()Z",
        "setDarkTheme",
        "(Z)V",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

.field private isDarkTheme:Z

.field private shape:LAS1;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)V
    .locals 1

    const-string v0, "crossFadeBrush"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "shape"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->shape:LAS1;

    iput-boolean p3, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->isDarkTheme:Z

    return-void
.end method


# virtual methods
.method public draw(LKE;)V
    .locals 10

    const-string v1, "<this>"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->isDarkTheme:Z

    if-eqz v1, :cond_0

    const-wide v1, 0xff121212L

    invoke-static {v1, v2}, LyB2;->f(J)J

    move-result-wide v1

    goto :goto_0

    :cond_0
    const-wide v1, 0xfff5f5f5L

    invoke-static {v1, v2}, LyB2;->f(J)J

    move-result-wide v1

    :goto_0
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->getCrossFadeProgress()F

    move-result v3

    const/high16 v4, 0x3f800000    # 1.0f

    sub-float v6, v4, v3

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->getCrossFadeProgress()F

    move-result v9

    const-wide/16 v3, 0x0

    const/16 v5, 0x76

    move-object v0, p1

    invoke-static/range {v0 .. v5}, LIW;->l(LIW;JJI)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->getStartBrush()LRq;

    move-result-object v1

    const/4 v7, 0x0

    const/16 v8, 0x76

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x0

    move-object v0, p1

    invoke-static/range {v0 .. v8}, LIW;->o0(LKE;LRq;JJFLJW;I)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->getEndBrush()LRq;

    move-result-object v1

    move-object v0, p1

    move v6, v9

    invoke-static/range {v0 .. v8}, LIW;->o0(LKE;LRq;JJFLJW;I)V

    move-object v0, p1

    check-cast v0, LwJ0;

    invoke-virtual {v0}, LwJ0;->a()V

    return-void
.end method

.method public final getCrossFadeBrush()Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    return-object v0
.end method

.method public final getShape()LAS1;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->shape:LAS1;

    return-object v0
.end method

.method public final isDarkTheme()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->isDarkTheme:Z

    return v0
.end method

.method public bridge synthetic onDensityChange()V
    .locals 0

    return-void
.end method

.method public bridge synthetic onLayoutDirectionChange()V
    .locals 0

    return-void
.end method

.method public bridge synthetic onMeasureResultChanged()V
    .locals 0

    return-void
.end method

.method public final setCrossFadeBrush(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    return-void
.end method

.method public final setDarkTheme(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->isDarkTheme:Z

    return-void
.end method

.method public final setShape(LAS1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->shape:LAS1;

    return-void
.end method
