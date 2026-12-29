.class final Lcom/adapty/ui/internal/ui/ImageBackgroundNode;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LHW;
.implements LNC;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R(\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u001aR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\"\u0004\u0008\u001e\u0010\u001f\u00a8\u0006 "
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/ImageBackgroundNode;",
        "Lg11;",
        "LHW;",
        "LNC;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;",
        "background",
        "LAS1;",
        "shape",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;LAS1;Landroid/content/Context;)V",
        "LKE;",
        "LTi2;",
        "draw",
        "(LKE;)V",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "getBackground",
        "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "setBackground",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)V",
        "LAS1;",
        "getShape",
        "()LAS1;",
        "setShape",
        "(LAS1;)V",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "setContext",
        "(Landroid/content/Context;)V",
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
.field private background:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;",
            ">;"
        }
    .end annotation
.end field

.field private context:Landroid/content/Context;

.field private shape:LAS1;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;LAS1;Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;",
            ">;",
            "LAS1;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    const-string v0, "background"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "shape"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->background:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->shape:LAS1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public draw(LKE;)V
    .locals 8

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->background:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    const-string v1, "null cannot be cast to non-null type com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Composite<T of com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Composite.cast>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->context:Landroid/content/Context;

    check-cast p1, LwJ0;

    iget-object v2, p1, LwJ0;->a:Lvu;

    invoke-interface {v2}, LIW;->b()J

    move-result-wide v3

    invoke-static {v0, v1, v3, v4}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill-cSwnlzA(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Landroid/content/Context;J)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;

    move-result-object v0

    if-eqz v0, :cond_4

    sget-object v1, LTC;->h:LD02;

    invoke-static {p0, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LcR;

    iget-object v3, v2, Lvu;->b:LHS;

    invoke-virtual {v3}, LHS;->B()Ltu;

    move-result-object v3

    invoke-interface {v3}, Ltu;->n()V

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->shape:LAS1;

    sget-object v5, LeM;->d:Lcl0;

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    invoke-static {}, Lka;->a()Lia;

    move-result-object v4

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->shape:LAS1;

    invoke-interface {v2}, LIW;->b()J

    move-result-wide v6

    invoke-virtual {p1}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v2

    invoke-interface {v5, v6, v7, v2, v1}, LAS1;->createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;

    move-result-object v1

    instance-of v2, v1, Lth1;

    if-eqz v2, :cond_0

    check-cast v1, Lth1;

    iget-object v1, v1, Lth1;->a:LiE1;

    invoke-static {v4, v1}, Lkm1;->a(Lkm1;LiE1;)V

    goto :goto_0

    :cond_0
    instance-of v2, v1, Luh1;

    if-eqz v2, :cond_1

    check-cast v1, Luh1;

    iget-object v1, v1, Luh1;->a:LMJ1;

    invoke-static {v4, v1}, Lkm1;->c(Lkm1;LMJ1;)V

    goto :goto_0

    :cond_1
    instance-of v2, v1, Lsh1;

    if-eqz v2, :cond_2

    check-cast v1, Lsh1;

    iget-object v1, v1, Lsh1;->a:Lkm1;

    invoke-static {v4, v1}, Lkm1;->b(Lia;Lkm1;)V

    :cond_2
    :goto_0
    invoke-interface {v3, v4}, Ltu;->b(Lkm1;)V

    :cond_3
    invoke-static {v3}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object v1

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getImage()Landroid/graphics/Bitmap;

    move-result-object v2

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v4

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Image;->getPaint()Landroid/graphics/Paint;

    move-result-object v0

    invoke-virtual {v1, v2, v4, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    invoke-interface {v3}, Ltu;->h()V

    :cond_4
    invoke-virtual {p1}, LwJ0;->a()V

    return-void
.end method

.method public final getBackground()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->background:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    return-object v0
.end method

.method public final getContext()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->context:Landroid/content/Context;

    return-object v0
.end method

.method public final getShape()LAS1;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->shape:LAS1;

    return-object v0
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

.method public final setBackground(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->background:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    return-void
.end method

.method public final setContext(Landroid/content/Context;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->context:Landroid/content/Context;

    return-void
.end method

.method public final setShape(LAS1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ImageBackgroundNode;->shape:LAS1;

    return-void
.end method
