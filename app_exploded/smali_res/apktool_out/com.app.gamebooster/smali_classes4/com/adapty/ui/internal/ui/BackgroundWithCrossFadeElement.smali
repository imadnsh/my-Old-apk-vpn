.class final Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0007\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003H\u00c2\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\r\u001a\u00020\u0005H\u00c2\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007H\u00c2\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J.\u0010\u0017\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cH\u00d6\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00072\u0008\u0010 \u001a\u0004\u0018\u00010\u001fH\u00d6\u0003\u00a2\u0006\u0004\u0008!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010$R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010%\u00a8\u0006&"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;",
        "Ll11;",
        "Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;",
        "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;",
        "crossFadeBrush",
        "LAS1;",
        "shape",
        "",
        "isDarkTheme",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)V",
        "component1",
        "()Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;",
        "component2",
        "()LAS1;",
        "component3",
        "()Z",
        "create",
        "()Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;",
        "node",
        "LTi2;",
        "update",
        "(Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;)V",
        "copy",
        "(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;",
        "LAS1;",
        "Z",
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
.field private final crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

.field private final isDarkTheme:Z

.field private final shape:LAS1;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)V
    .locals 1

    const-string v0, "crossFadeBrush"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "shape"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->shape:LAS1;

    iput-boolean p3, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->isDarkTheme:Z

    return-void
.end method

.method private final component1()Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    return-object v0
.end method

.method private final component2()LAS1;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->shape:LAS1;

    return-object v0
.end method

.method private final component3()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->isDarkTheme:Z

    return v0
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;ZILjava/lang/Object;)Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->shape:LAS1;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-boolean p3, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->isDarkTheme:Z

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->copy(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public bridge synthetic all(Lkotlin/jvm/functions/Function1;)Z
    .locals 0

    invoke-super {p0, p1}, Lf11;->all(Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic any(Lkotlin/jvm/functions/Function1;)Z
    .locals 0

    invoke-super {p0, p1}, Lf11;->any(Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

.method public final copy(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;
    .locals 1

    const-string v0, "crossFadeBrush"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "shape"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;

    invoke-direct {v0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;-><init>(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)V

    return-object v0
.end method

.method public create()Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;
    .locals 4

    .line 2
    new-instance v0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->shape:LAS1;

    iget-boolean v3, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->isDarkTheme:Z

    invoke-direct {v0, v1, v2, v3}, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;-><init>(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)V

    return-object v0
.end method

.method public bridge synthetic create()Lg11;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->create()Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;

    move-result-object v0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->shape:LAS1;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->shape:LAS1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-boolean v1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->isDarkTheme:Z

    iget-boolean p1, p1, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->isDarkTheme:Z

    if-eq v1, p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public foldOut(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->shape:LAS1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->isDarkTheme:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    :cond_0
    add-int/2addr v1, v0

    return v1
.end method

.method public bridge synthetic then(Lh11;)Lh11;
    .locals 0

    invoke-super {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->shape:LAS1;

    iget-boolean v2, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->isDarkTheme:Z

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "BackgroundWithCrossFadeElement(crossFadeBrush="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", shape="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", isDarkTheme="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public update(Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;)V
    .locals 1

    const-string v0, "node"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->crossFadeBrush:Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->setCrossFadeBrush(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;)V

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->shape:LAS1;

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->setShape(LAS1;)V

    .line 4
    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->isDarkTheme:Z

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;->setDarkTheme(Z)V

    return-void
.end method

.method public bridge synthetic update(Lg11;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;->update(Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;)V

    return-void
.end method
