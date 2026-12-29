.class public final Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;
.super Lcom/facebook/react/views/view/ReactViewManager;
.source "SourceFile"

# interfaces
.implements LyG0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/views/view/ReactViewManager;",
        "LyG0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00030\u0002B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0017\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\u0008\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00142\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\u0008\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008\u001d\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R0\u0010#\u001a\u001e\u0012\u000c\u0012\n \"*\u0004\u0018\u00010\u00030\u0003\u0012\u000c\u0012\n \"*\u0004\u0018\u00010\u00000\u00000!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$\u00a8\u0006%"
    }
    d2 = {
        "Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;",
        "Lcom/facebook/react/views/view/ReactViewManager;",
        "LyG0;",
        "LTC1;",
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
        "LzG0;",
        "createViewInstance",
        "(LS92;)LzG0;",
        "view",
        "",
        "value",
        "LTi2;",
        "setOffset",
        "(LTC1;D)V",
        "setInterpolator",
        "(LTC1;Ljava/lang/String;)V",
        "",
        "setShowOnSwipeUp",
        "(LTC1;Z)V",
        "setEnableSwipeToDismiss",
        "setTextInputNativeID",
        "LBG0;",
        "manager",
        "LBG0;",
        "LxG0;",
        "kotlin.jvm.PlatformType",
        "mDelegate",
        "LxG0;",
        "react-native-keyboard-controller_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final mDelegate:LxG0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LxG0;"
        }
    .end annotation
.end field

.field private final manager:LBG0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/facebook/react/views/view/ReactViewManager;-><init>()V

    new-instance v0, LBG0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->manager:LBG0;

    new-instance v0, LxG0;

    invoke-direct {v0, p0}, LA;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    iput-object v0, p0, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->mDelegate:LxG0;

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)LTC1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->createViewInstance(LS92;)LzG0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->createViewInstance(LS92;)LzG0;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)LzG0;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->manager:LBG0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, LzG0;

    invoke-direct {v0, p1}, LzG0;-><init>(LS92;)V

    return-object v0
.end method

.method public getDelegate()LUn2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUn2;"
        }
    .end annotation

    iget-object v0, p0, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->mDelegate:LxG0;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "KeyboardGestureArea"

    return-object v0
.end method

.method public setEnableSwipeToDismiss(LTC1;Z)V
    .locals 2
    .annotation runtime LwB1;
        name = "enableSwipeToDismiss"
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->manager:LBG0;

    const-string v1, "null cannot be cast to non-null type com.reactnativekeyboardcontroller.views.KeyboardGestureAreaReactViewGroup"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LzG0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-virtual {p1, p2}, LzG0;->setScrollKeyboardOffScreenWhenVisible(Z)V

    return-void
.end method

.method public bridge synthetic setEnableSwipeToDismiss(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->setEnableSwipeToDismiss(LTC1;Z)V

    return-void
.end method

.method public setInterpolator(LTC1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "interpolator"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->manager:LBG0;

    check-cast p1, LzG0;

    if-nez p2, :cond_0

    const-string p2, "linear"

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-virtual {p1, p2}, LzG0;->setInterpolator(Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setInterpolator(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->setInterpolator(LTC1;Ljava/lang/String;)V

    return-void
.end method

.method public setOffset(LTC1;D)V
    .locals 1
    .annotation runtime LwB1;
        name = "offset"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->manager:LBG0;

    check-cast p1, LzG0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-virtual {p1, p2, p3}, LzG0;->setOffset(D)V

    return-void
.end method

.method public bridge synthetic setOffset(Landroid/view/View;D)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->setOffset(LTC1;D)V

    return-void
.end method

.method public setShowOnSwipeUp(LTC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "showOnSwipeUp"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->manager:LBG0;

    check-cast p1, LzG0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-virtual {p1, p2}, LzG0;->setScrollKeyboardOnScreenWhenNotVisible(Z)V

    return-void
.end method

.method public bridge synthetic setShowOnSwipeUp(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->setShowOnSwipeUp(LTC1;Z)V

    return-void
.end method

.method public setTextInputNativeID(LTC1;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "textInputNativeID"
    .end annotation

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setTextInputNativeID(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 2
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;->setTextInputNativeID(LTC1;Ljava/lang/String;)V

    return-void
.end method
