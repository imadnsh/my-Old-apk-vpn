.class public abstract Lcom/shopify/reactnative/skia/SkiaBaseViewManager;
.super Lcom/facebook/react/views/view/ReactViewManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "LCV1;",
        ">",
        "Lcom/facebook/react/views/view/ReactViewManager;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/facebook/react/views/view/ReactViewManager;-><init>()V

    return-void
.end method


# virtual methods
.method public onDropViewInstance(LTC1;)V
    .locals 1

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/views/view/ReactViewManager;->onDropViewInstance(LTC1;)V

    .line 3
    check-cast p1, LCV1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Lcom/shopify/reactnative/skia/RNSkiaModule;->isModuleValid()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-virtual {p1}, LCV1;->unregisterView()V

    return-void
.end method

.method public bridge synthetic onDropViewInstance(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1}, Lcom/shopify/reactnative/skia/SkiaBaseViewManager;->onDropViewInstance(LTC1;)V

    return-void
.end method

.method public setDebug(LCV1;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;Z)V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "debug"
    .end annotation

    invoke-virtual {p1, p2}, LCV1;->setDebugMode(Z)V

    return-void
.end method

.method public setHighBitDepth(LCV1;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;Z)V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "highBitDepth"
    .end annotation

    invoke-virtual {p1, p2}, LCV1;->setHighBitDepth(Z)V

    return-void
.end method

.method public setNativeId(LTC1;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/facebook/react/uimanager/BaseViewManager;->setNativeId(Landroid/view/View;Ljava/lang/String;)V

    .line 3
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    .line 4
    check-cast p1, LCV1;

    invoke-virtual {p1, p2}, LCV1;->registerView(I)V

    return-void
.end method

.method public bridge synthetic setNativeId(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2}, Lcom/shopify/reactnative/skia/SkiaBaseViewManager;->setNativeId(LTC1;Ljava/lang/String;)V

    return-void
.end method

.method public setOpaque(LCV1;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;Z)V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "opaque"
    .end annotation

    invoke-virtual {p1, p2}, LCV1;->setOpaque(Z)V

    return-void
.end method

.method public setPointerEvents(LCV1;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "pointerEvents"
    .end annotation

    sget-object v0, LOp1;->a:Lxh1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, Lxh1;->g(Ljava/lang/String;)LOp1;

    move-result-object p2

    invoke-virtual {p1, p2}, LTC1;->setPointerEvents(LOp1;)V

    return-void
.end method
