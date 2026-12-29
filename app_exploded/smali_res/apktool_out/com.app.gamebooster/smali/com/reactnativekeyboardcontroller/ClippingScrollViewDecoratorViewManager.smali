.class public final Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements LAy;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "Lxy;",
        ">;",
        "LAy;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00132\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J!\u0010\u0018\u001a\u00020\u00132\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR0\u0010\u001f\u001a\u001e\u0012\u000c\u0012\n \u001e*\u0004\u0018\u00010\u00020\u0002\u0012\u000c\u0012\n \u001e*\u0004\u0018\u00010\u00000\u00000\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 \u00a8\u0006!"
    }
    d2 = {
        "Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;",
        "Lcom/facebook/react/uimanager/ViewGroupManager;",
        "Lxy;",
        "LAy;",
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
        "(LS92;)Lxy;",
        "view",
        "",
        "value",
        "LTi2;",
        "setContentInsetBottom",
        "(Lxy;D)V",
        "setContentInsetTop",
        "",
        "setApplyWorkaroundForContentInsetHitTestBug",
        "(Lxy;Z)V",
        "Lzy;",
        "manager",
        "Lzy;",
        "Lyy;",
        "kotlin.jvm.PlatformType",
        "mDelegate",
        "Lyy;",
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
.field private final mDelegate:Lyy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyy;"
        }
    .end annotation
.end field

.field private final manager:Lzy;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v0, Lzy;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;->manager:Lzy;

    new-instance v0, Lyy;

    invoke-direct {v0, p0}, LA;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    iput-object v0, p0, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;->mDelegate:Lyy;

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;->createViewInstance(LS92;)Lxy;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lxy;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;->manager:Lzy;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    new-instance v0, Lxy;

    invoke-direct {v0, p1}, Lxy;-><init>(LS92;)V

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

    iget-object v0, p0, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;->mDelegate:Lyy;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "ClippingScrollViewDecoratorView"

    return-object v0
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public bridge synthetic setApplyWorkaroundForContentInsetHitTestBug(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, Lxy;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;->setApplyWorkaroundForContentInsetHitTestBug(Lxy;Z)V

    return-void
.end method

.method public setApplyWorkaroundForContentInsetHitTestBug(Lxy;Z)V
    .locals 0

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2}, Lxy;->setApplyWorkaroundForContentInsetHitTestBug(Z)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setContentInsetBottom(Landroid/view/View;D)V
    .locals 0

    .line 1
    check-cast p1, Lxy;

    invoke-virtual {p0, p1, p2, p3}, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;->setContentInsetBottom(Lxy;D)V

    return-void
.end method

.method public setContentInsetBottom(Lxy;D)V
    .locals 0

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2, p3}, Lxy;->setContentInsetBottom(D)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setContentInsetTop(Landroid/view/View;D)V
    .locals 0

    .line 1
    check-cast p1, Lxy;

    invoke-virtual {p0, p1, p2, p3}, Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;->setContentInsetTop(Lxy;D)V

    return-void
.end method

.method public setContentInsetTop(Lxy;D)V
    .locals 0

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2, p3}, Lxy;->setContentInsetTop(D)V

    :cond_0
    return-void
.end method
