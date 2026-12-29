.class public Lorg/reactnative/maskedview/RNCMaskedViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "Lhw1;",
        ">;"
    }
.end annotation


# static fields
.field private static final REACT_CLASS:Ljava/lang/String; = "RNCMaskedView"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/reactnative/maskedview/RNCMaskedViewManager;->createViewInstance(LS92;)Lhw1;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lhw1;
    .locals 2

    .line 2
    new-instance v0, Lhw1;

    .line 3
    invoke-direct {v0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 4
    iput-object p1, v0, Lhw1;->a:Landroid/graphics/Bitmap;

    const/4 p1, 0x0

    .line 5
    iput-boolean p1, v0, Lhw1;->b:Z

    const/4 p1, 0x2

    .line 6
    iput p1, v0, Lhw1;->e:I

    .line 7
    new-instance p1, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {p1, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, v0, Lhw1;->c:Landroid/graphics/Paint;

    .line 8
    new-instance p1, Landroid/graphics/PorterDuffXfermode;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {p1, v1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    iput-object p1, v0, Lhw1;->d:Landroid/graphics/PorterDuffXfermode;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNCMaskedView"

    return-object v0
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public setAndroidRenderingMode(Lhw1;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "androidRenderingMode"
    .end annotation

    if-eqz p2, :cond_0

    invoke-virtual {p1, p2}, Lhw1;->setRenderingMode(Ljava/lang/String;)V

    :cond_0
    return-void
.end method
