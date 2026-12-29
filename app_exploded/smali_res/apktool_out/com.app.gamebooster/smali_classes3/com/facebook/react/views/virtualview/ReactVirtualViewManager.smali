.class public final Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements Ltp2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "LZC1;",
        ">;",
        "Ltp2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u0000 $2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u0001%B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0017\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0008\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR0\u0010\"\u001a\u001e\u0012\u000c\u0012\n !*\u0004\u0018\u00010\u00020\u0002\u0012\u000c\u0012\n !*\u0004\u0018\u00010\u00000\u00000 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006&"
    }
    d2 = {
        "Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;",
        "Lcom/facebook/react/uimanager/ViewGroupManager;",
        "LZC1;",
        "Ltp2;",
        "<init>",
        "()V",
        "LUn2;",
        "getDelegate",
        "()LUn2;",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LS92;",
        "reactContext",
        "createViewInstance",
        "(LS92;)LZC1;",
        "view",
        "",
        "value",
        "LTi2;",
        "setInitialHidden",
        "(LZC1;Z)V",
        "",
        "setRenderState",
        "(LZC1;I)V",
        "nativeId",
        "setNativeId",
        "(LZC1;Ljava/lang/String;)V",
        "addEventEmitters",
        "(LS92;LZC1;)V",
        "prepareToRecycleView",
        "(LS92;LZC1;)LZC1;",
        "Lsp2;",
        "kotlin.jvm.PlatformType",
        "_delegate",
        "Lsp2;",
        "Companion",
        "aD1",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime LxA1;
    name = "VirtualView"
.end annotation


# static fields
.field public static final Companion:LaD1;

.field public static final REACT_CLASS:Ljava/lang/String; = "VirtualView"


# instance fields
.field private final _delegate:Lsp2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lsp2;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LaD1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;->Companion:LaD1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v0, Lsp2;

    invoke-direct {v0, p0}, LA;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    iput-object v0, p0, Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;->_delegate:Lsp2;

    return-void
.end method


# virtual methods
.method public addEventEmitters(LS92;LZC1;)V
    .locals 3

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v0

    invoke-static {p1, v0}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance v1, LAd1;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {p1}, LLV1;->E(Landroid/content/Context;)I

    move-result p1

    invoke-direct {v1, v2, p1, v0}, LAd1;-><init>(IILjava/lang/Object;)V

    .line 4
    invoke-virtual {p2, v1}, LZC1;->setModeChangeEmitter$ReactAndroid_release(LO01;)V

    return-void
.end method

.method public bridge synthetic addEventEmitters(LS92;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p2, LZC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;->addEventEmitters(LS92;LZC1;)V

    return-void
.end method

.method public createViewInstance(LS92;)LZC1;
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LZC1;

    invoke-direct {v0, p1}, LZC1;-><init>(LS92;)V

    return-object v0
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;->createViewInstance(LS92;)LZC1;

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

    iget-object v0, p0, Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;->_delegate:Lsp2;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "VirtualView"

    return-object v0
.end method

.method public prepareToRecycleView(LS92;LZC1;)LZC1;
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2}, LZC1;->recycleView$ReactAndroid_release()V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/facebook/react/uimanager/BaseViewManager;->prepareToRecycleView(LS92;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    check-cast p1, LZC1;

    return-object p1
.end method

.method public bridge synthetic prepareToRecycleView(LS92;Landroid/view/View;)Landroid/view/View;
    .locals 0

    .line 1
    check-cast p2, LZC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;->prepareToRecycleView(LS92;LZC1;)LZC1;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public setInitialHidden(LZC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "initialHidden"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LZC1;->getMode$ReactAndroid_release()Lup2;

    move-result-object v0

    if-nez v0, :cond_1

    if-eqz p2, :cond_0

    .line 3
    sget-object p2, Lup2;->d:Lup2;

    goto :goto_0

    :cond_0
    sget-object p2, Lup2;->b:Lup2;

    :goto_0
    invoke-virtual {p1, p2}, LZC1;->setMode$ReactAndroid_release(Lup2;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic setInitialHidden(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LZC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;->setInitialHidden(LZC1;Z)V

    return-void
.end method

.method public setNativeId(LZC1;Ljava/lang/String;)V
    .locals 2

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1, p2}, Lcom/facebook/react/uimanager/BaseViewManager;->setNativeId(Landroid/view/View;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, LZC1;->getDebugLogEnabled$ReactAndroid_release()Z

    move-result p2

    if-eqz p2, :cond_0

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p2

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p1}, LZC1;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " ["

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, "]["

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "]"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "ReactVirtualView:setNativeId"

    invoke-static {p2, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic setNativeId(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LZC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;->setNativeId(LZC1;Ljava/lang/String;)V

    return-void
.end method

.method public setRenderState(LZC1;I)V
    .locals 1
    .annotation runtime LwB1;
        name = "renderState"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, LZI;->f:LIA1;

    check-cast v0, LJA1;

    invoke-virtual {v0}, LJA1;->enableVirtualViewRenderState()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_1

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    .line 3
    sget-object p2, Lxp2;->a:Lxp2;

    goto :goto_0

    .line 4
    :cond_0
    sget-object p2, Lxp2;->c:Lxp2;

    goto :goto_0

    .line 5
    :cond_1
    sget-object p2, Lxp2;->b:Lxp2;

    .line 6
    :goto_0
    invoke-virtual {p1, p2}, LZC1;->setRenderState$ReactAndroid_release(Lxp2;)V

    :cond_2
    return-void
.end method

.method public bridge synthetic setRenderState(Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, LZC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;->setRenderState(LZC1;I)V

    return-void
.end method
