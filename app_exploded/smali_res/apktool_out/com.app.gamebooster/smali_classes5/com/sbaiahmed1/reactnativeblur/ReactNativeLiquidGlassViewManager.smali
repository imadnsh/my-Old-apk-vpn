.class public final Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements LZA1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "LXA1;",
        ">;",
        "LZA1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0008\u0014\u0008\u0007\u0018\u0000 72\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u00018B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0017\u00a2\u0006\u0004\u0008\u001f\u0010 J#\u0010\"\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0008\u0010!\u001a\u0004\u0018\u00010\u0015H\u0017\u00a2\u0006\u0004\u0008\"\u0010\u0018J!\u0010$\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020\u001dH\u0017\u00a2\u0006\u0004\u0008$\u0010 J!\u0010\'\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010&\u001a\u00020%H\u0017\u00a2\u0006\u0004\u0008\'\u0010(J!\u0010*\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010)\u001a\u00020%H\u0017\u00a2\u0006\u0004\u0008*\u0010(J!\u0010,\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010+\u001a\u00020%H\u0017\u00a2\u0006\u0004\u0008,\u0010(J!\u0010.\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020%H\u0017\u00a2\u0006\u0004\u0008.\u0010(J!\u00100\u001a\u00020\u00122\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010/\u001a\u00020%H\u0017\u00a2\u0006\u0004\u00080\u0010(J\u0017\u00101\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u00081\u00102J\u000f\u00103\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u00083\u00104R\u001a\u00105\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106\u00a8\u00069"
    }
    d2 = {
        "Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;",
        "Lcom/facebook/react/uimanager/ViewGroupManager;",
        "LXA1;",
        "LZA1;",
        "<init>",
        "()V",
        "LUn2;",
        "getDelegate",
        "()LUn2;",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LS92;",
        "context",
        "createViewInstance",
        "(LS92;)LXA1;",
        "view",
        "glassType",
        "LTi2;",
        "setGlassType",
        "(LXA1;Ljava/lang/String;)V",
        "",
        "glassTintColor",
        "setGlassTintColor",
        "(LXA1;Ljava/lang/Integer;)V",
        "",
        "glassOpacity",
        "setGlassOpacity",
        "(LXA1;D)V",
        "",
        "isInteractive",
        "setIsInteractive",
        "(LXA1;Z)V",
        "reducedTransparencyFallbackColor",
        "setReducedTransparencyFallbackColor",
        "ignoreSafeArea",
        "setIgnoreSafeArea",
        "",
        "borderRadius",
        "setBorderRadius",
        "(LXA1;F)V",
        "borderTopLeftRadius",
        "setBorderTopLeftRadius",
        "borderTopRightRadius",
        "setBorderTopRightRadius",
        "borderBottomLeftRadius",
        "setBorderBottomLeftRadius",
        "borderBottomRightRadius",
        "setBorderBottomRightRadius",
        "onDropViewInstance",
        "(LXA1;)V",
        "needsCustomLayoutForChildren",
        "()Z",
        "mDelegate",
        "LUn2;",
        "Companion",
        "YA1",
        "sbaiahmed1_react-native-blur_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime LxA1;
    name = "ReactNativeLiquidGlassView"
.end annotation


# static fields
.field public static final Companion:LYA1;

.field public static final NAME:Ljava/lang/String; = "ReactNativeLiquidGlassView"


# instance fields
.field private final mDelegate:LUn2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUn2;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LYA1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->Companion:LYA1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v0, Lkx1;

    const/16 v1, 0x1c

    invoke-direct {v0, p0, v1}, Lkx1;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->mDelegate:LUn2;

    return-void
.end method


# virtual methods
.method public createViewInstance(LS92;)LXA1;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LXA1;

    invoke-direct {v0, p1}, LXA1;-><init>(LS92;)V

    return-object v0
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->createViewInstance(LS92;)LXA1;

    move-result-object p1

    return-object p1
.end method

.method public getDelegate()LUn2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUn2;"
        }
    .end annotation

    iget-object v0, p0, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->mDelegate:LUn2;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "ReactNativeLiquidGlassView"

    return-object v0
.end method

.method public needsCustomLayoutForChildren()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onDropViewInstance(LXA1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onDropViewInstance(Landroid/view/View;)V

    .line 3
    invoke-virtual {p1}, LXA1;->c()V

    return-void
.end method

.method public bridge synthetic onDropViewInstance(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->onDropViewInstance(LXA1;)V

    return-void
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public setBorderBottomLeftRadius(LXA1;F)V
    .locals 0
    .annotation runtime LwB1;
        name = "borderBottomLeftRadius"
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2}, LXA1;->setBorderBottomLeftRadius(F)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setBorderBottomLeftRadius(Landroid/view/View;F)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setBorderBottomLeftRadius(LXA1;F)V

    return-void
.end method

.method public setBorderBottomRightRadius(LXA1;F)V
    .locals 0
    .annotation runtime LwB1;
        name = "borderBottomRightRadius"
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2}, LXA1;->setBorderBottomRightRadius(F)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setBorderBottomRightRadius(Landroid/view/View;F)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setBorderBottomRightRadius(LXA1;F)V

    return-void
.end method

.method public setBorderRadius(LXA1;F)V
    .locals 0
    .annotation runtime LwB1;
        name = "borderRadius"
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2}, LXA1;->setBorderRadius(F)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setBorderRadius(Landroid/view/View;F)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setBorderRadius(LXA1;F)V

    return-void
.end method

.method public setBorderTopLeftRadius(LXA1;F)V
    .locals 0
    .annotation runtime LwB1;
        name = "borderTopLeftRadius"
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2}, LXA1;->setBorderTopLeftRadius(F)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setBorderTopLeftRadius(Landroid/view/View;F)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setBorderTopLeftRadius(LXA1;F)V

    return-void
.end method

.method public setBorderTopRightRadius(LXA1;F)V
    .locals 0
    .annotation runtime LwB1;
        name = "borderTopRightRadius"
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2}, LXA1;->setBorderTopRightRadius(F)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setBorderTopRightRadius(Landroid/view/View;F)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setBorderTopRightRadius(LXA1;F)V

    return-void
.end method

.method public setGlassOpacity(LXA1;D)V
    .locals 0
    .annotation runtime LwB1;
        name = "glassOpacity"
    .end annotation

    if-eqz p1, :cond_0

    double-to-float p2, p2

    .line 2
    invoke-virtual {p1, p2}, LXA1;->setGlassOpacity(F)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setGlassOpacity(Landroid/view/View;D)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setGlassOpacity(LXA1;D)V

    return-void
.end method

.method public setGlassTintColor(LXA1;Ljava/lang/Integer;)V
    .locals 0
    .annotation runtime LwB1;
        customType = "Color"
        name = "glassTintColor"
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2}, LXA1;->setGlassTintColor(Ljava/lang/Integer;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setGlassTintColor(Landroid/view/View;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setGlassTintColor(LXA1;Ljava/lang/Integer;)V

    return-void
.end method

.method public setGlassType(LXA1;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "glassType"
    .end annotation

    if-eqz p1, :cond_1

    if-nez p2, :cond_0

    .line 2
    const-string p2, "clear"

    :cond_0
    invoke-virtual {p1, p2}, LXA1;->setGlassType(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic setGlassType(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setGlassType(LXA1;Ljava/lang/String;)V

    return-void
.end method

.method public setIgnoreSafeArea(LXA1;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "ignoreSafeArea"
    .end annotation

    .line 2
    return-void
.end method

.method public bridge synthetic setIgnoreSafeArea(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setIgnoreSafeArea(LXA1;Z)V

    return-void
.end method

.method public setIsInteractive(LXA1;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "isInteractive"
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2}, LXA1;->setIsInteractive(Z)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setIsInteractive(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setIsInteractive(LXA1;Z)V

    return-void
.end method

.method public setReducedTransparencyFallbackColor(LXA1;Ljava/lang/Integer;)V
    .locals 0
    .annotation runtime LwB1;
        customType = "Color"
        name = "reducedTransparencyFallbackColor"
    .end annotation

    .line 2
    return-void
.end method

.method public bridge synthetic setReducedTransparencyFallbackColor(Landroid/view/View;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    check-cast p1, LXA1;

    invoke-virtual {p0, p1, p2}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;->setReducedTransparencyFallbackColor(LXA1;Ljava/lang/Integer;)V

    return-void
.end method
