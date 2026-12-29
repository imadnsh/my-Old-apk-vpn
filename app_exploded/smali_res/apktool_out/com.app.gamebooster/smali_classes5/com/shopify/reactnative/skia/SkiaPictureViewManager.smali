.class public Lcom/shopify/reactnative/skia/SkiaPictureViewManager;
.super Lcom/shopify/reactnative/skia/SkiaBaseViewManager;
.source "SourceFile"

# interfaces
.implements LEV1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/shopify/reactnative/skia/SkiaBaseViewManager<",
        "Lcom/shopify/reactnative/skia/SkiaPictureView;",
        ">;",
        "LEV1;"
    }
.end annotation


# instance fields
.field protected mDelegate:LDV1;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/shopify/reactnative/skia/SkiaBaseViewManager;-><init>()V

    new-instance v0, LDV1;

    invoke-direct {v0, p0}, LA;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    iput-object v0, p0, Lcom/shopify/reactnative/skia/SkiaPictureViewManager;->mDelegate:LDV1;

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)LTC1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/shopify/reactnative/skia/SkiaPictureViewManager;->createViewInstance(LS92;)Lcom/shopify/reactnative/skia/SkiaPictureView;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/shopify/reactnative/skia/SkiaPictureViewManager;->createViewInstance(LS92;)Lcom/shopify/reactnative/skia/SkiaPictureView;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lcom/shopify/reactnative/skia/SkiaPictureView;
    .locals 1

    .line 3
    new-instance v0, Lcom/shopify/reactnative/skia/SkiaPictureView;

    invoke-direct {v0, p1}, Lcom/shopify/reactnative/skia/SkiaPictureView;-><init>(LS92;)V

    return-object v0
.end method

.method public getDelegate()LDV1;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/shopify/reactnative/skia/SkiaPictureViewManager;->mDelegate:LDV1;

    return-object v0
.end method

.method public bridge synthetic getDelegate()LUn2;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/shopify/reactnative/skia/SkiaPictureViewManager;->getDelegate()LDV1;

    move-result-object v0

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "SkiaPictureView"

    return-object v0
.end method

.method public bridge synthetic setAndroidWarmup(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, Lcom/shopify/reactnative/skia/SkiaPictureView;

    invoke-virtual {p0, p1, p2}, Lcom/shopify/reactnative/skia/SkiaPictureViewManager;->setAndroidWarmup(Lcom/shopify/reactnative/skia/SkiaPictureView;Z)V

    return-void
.end method

.method public setAndroidWarmup(Lcom/shopify/reactnative/skia/SkiaPictureView;Z)V
    .locals 0

    .line 2
    invoke-virtual {p1, p2}, Lcom/shopify/reactnative/skia/SkiaPictureView;->setAndroidWarmup(Z)V

    return-void
.end method

.method public bridge synthetic setColorSpace(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 2
    check-cast p1, Lcom/shopify/reactnative/skia/SkiaPictureView;

    invoke-virtual {p0, p1, p2}, Lcom/shopify/reactnative/skia/SkiaPictureViewManager;->setColorSpace(Lcom/shopify/reactnative/skia/SkiaPictureView;Ljava/lang/String;)V

    return-void
.end method

.method public setColorSpace(Lcom/shopify/reactnative/skia/SkiaPictureView;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic setDebug(Landroid/view/View;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "debug"
    .end annotation

    check-cast p1, LCV1;

    invoke-super {p0, p1, p2}, Lcom/shopify/reactnative/skia/SkiaBaseViewManager;->setDebug(LCV1;Z)V

    return-void
.end method

.method public bridge synthetic setHighBitDepth(Landroid/view/View;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "highBitDepth"
    .end annotation

    check-cast p1, LCV1;

    invoke-super {p0, p1, p2}, Lcom/shopify/reactnative/skia/SkiaBaseViewManager;->setHighBitDepth(LCV1;Z)V

    return-void
.end method

.method public bridge synthetic setOpaque(Landroid/view/View;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "opaque"
    .end annotation

    check-cast p1, LCV1;

    invoke-super {p0, p1, p2}, Lcom/shopify/reactnative/skia/SkiaBaseViewManager;->setOpaque(LCV1;Z)V

    return-void
.end method

.method public bridge synthetic setPointerEvents(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "pointerEvents"
    .end annotation

    check-cast p1, LCV1;

    invoke-super {p0, p1, p2}, Lcom/shopify/reactnative/skia/SkiaBaseViewManager;->setPointerEvents(LCV1;Ljava/lang/String;)V

    return-void
.end method
