.class public Lcom/shopify/reactnative/skia/WebGPUViewManager;
.super Lcom/facebook/react/views/view/ReactViewManager;
.source "SourceFile"

# interfaces
.implements LIV1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/views/view/ReactViewManager;",
        "LIV1;"
    }
.end annotation

.annotation runtime LxA1;
    name = "SkiaWebGPUView"
.end annotation


# static fields
.field public static final NAME:Ljava/lang/String; = "SkiaWebGPUView"


# instance fields
.field protected mDelegate:LHV1;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/facebook/react/views/view/ReactViewManager;-><init>()V

    new-instance v0, LHV1;

    invoke-direct {v0, p0}, LA;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    iput-object v0, p0, Lcom/shopify/reactnative/skia/WebGPUViewManager;->mDelegate:LHV1;

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)LTC1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/shopify/reactnative/skia/WebGPUViewManager;->createViewInstance(LS92;)Lcom/shopify/reactnative/skia/WebGPUView;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/shopify/reactnative/skia/WebGPUViewManager;->createViewInstance(LS92;)Lcom/shopify/reactnative/skia/WebGPUView;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lcom/shopify/reactnative/skia/WebGPUView;
    .locals 1

    .line 3
    new-instance v0, Lcom/shopify/reactnative/skia/WebGPUView;

    .line 4
    invoke-direct {v0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 5
    iput-boolean p1, v0, Lcom/shopify/reactnative/skia/WebGPUView;->b:Z

    const/4 p1, 0x0

    .line 6
    iput-object p1, v0, Lcom/shopify/reactnative/skia/WebGPUView;->c:Landroid/view/View;

    return-object v0
.end method

.method public getDelegate()LHV1;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/shopify/reactnative/skia/WebGPUViewManager;->mDelegate:LHV1;

    return-object v0
.end method

.method public bridge synthetic getDelegate()LUn2;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/shopify/reactnative/skia/WebGPUViewManager;->getDelegate()LHV1;

    move-result-object v0

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "SkiaWebGPUView"

    return-object v0
.end method

.method public onDropViewInstance(LTC1;)V
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/views/view/ReactViewManager;->onDropViewInstance(LTC1;)V

    .line 3
    check-cast p1, Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-virtual {p1}, Lcom/shopify/reactnative/skia/WebGPUView;->destroy()V

    return-void
.end method

.method public bridge synthetic onDropViewInstance(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1}, Lcom/shopify/reactnative/skia/WebGPUViewManager;->onDropViewInstance(LTC1;)V

    return-void
.end method

.method public bridge synthetic setContextId(Landroid/view/View;I)V
    .locals 0
    .annotation runtime LwB1;
        name = "contextId"
    .end annotation

    .line 1
    check-cast p1, Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-virtual {p0, p1, p2}, Lcom/shopify/reactnative/skia/WebGPUViewManager;->setContextId(Lcom/shopify/reactnative/skia/WebGPUView;I)V

    return-void
.end method

.method public setContextId(Lcom/shopify/reactnative/skia/WebGPUView;I)V
    .locals 0
    .annotation runtime LwB1;
        name = "contextId"
    .end annotation

    .line 2
    invoke-virtual {p1, p2}, Lcom/shopify/reactnative/skia/WebGPUView;->setContextId(I)V

    return-void
.end method

.method public bridge synthetic setTransparent(Landroid/view/View;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "transparent"
    .end annotation

    .line 1
    check-cast p1, Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-virtual {p0, p1, p2}, Lcom/shopify/reactnative/skia/WebGPUViewManager;->setTransparent(Lcom/shopify/reactnative/skia/WebGPUView;Z)V

    return-void
.end method

.method public setTransparent(Lcom/shopify/reactnative/skia/WebGPUView;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "transparent"
    .end annotation

    .line 2
    invoke-virtual {p1, p2}, Lcom/shopify/reactnative/skia/WebGPUView;->setTransparent(Z)V

    return-void
.end method
