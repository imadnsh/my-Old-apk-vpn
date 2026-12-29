.class public final Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;
.super LqS1;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B+\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ!\u0010\u0010\u001a\u00060\u000cj\u0002`\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0011R\u001a\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u00138F\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00138F\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0015R\u0011\u0010\u001b\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u001c8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001e\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;",
        "LqS1;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;",
        "startGradient",
        "endGradient",
        "",
        "progress",
        "<init>",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)V",
        "LoV1;",
        "size",
        "Landroid/graphics/Shader;",
        "Landroidx/compose/ui/graphics/Shader;",
        "createShader-uvyYCjk",
        "(J)Landroid/graphics/Shader;",
        "createShader",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "F",
        "LRq;",
        "getStartBrush",
        "()LRq;",
        "startBrush",
        "getEndBrush",
        "endBrush",
        "getCrossFadeProgress",
        "()F",
        "crossFadeProgress",
        "",
        "isCrossFade",
        "()Z",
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
.field private final endGradient:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;",
            ">;"
        }
    .end annotation
.end field

.field private final progress:F

.field private final startGradient:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;",
            ">;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;",
            ">;F)V"
        }
    .end annotation

    const-string v0, "startGradient"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "endGradient"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, LqS1;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->startGradient:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->endGradient:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    iput p3, p0, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->progress:F

    return-void
.end method


# virtual methods
.method public createShader-uvyYCjk(J)Landroid/graphics/Shader;
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->startGradient:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;->getShader()LRq;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.graphics.ShaderBrush"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LqS1;

    invoke-virtual {v0, p1, p2}, LqS1;->createShader-uvyYCjk(J)Landroid/graphics/Shader;

    move-result-object p1

    return-object p1
.end method

.method public final getCrossFadeProgress()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->progress:F

    return v0
.end method

.method public final getEndBrush()LRq;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->endGradient:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;->getShader()LRq;

    move-result-object v0

    return-object v0
.end method

.method public final getStartBrush()LRq;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;->startGradient:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;->getShader()LRq;

    move-result-object v0

    return-object v0
.end method

.method public final isCrossFade()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
