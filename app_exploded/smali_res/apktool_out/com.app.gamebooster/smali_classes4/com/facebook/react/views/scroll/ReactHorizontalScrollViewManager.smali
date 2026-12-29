.class public Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements LMB1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "LDz1;",
        ">;",
        "LMB1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0017\u0018\u0000 h2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u0001iB\u0015\u0008\u0007\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ)\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008\"\u0010\u001bJ\u001f\u0010$\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u001dH\u0007\u00a2\u0006\u0004\u0008$\u0010 J!\u0010&\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0008\u0010%\u001a\u0004\u0018\u00010\u0008H\u0007\u00a2\u0006\u0004\u0008&\u0010\'J!\u0010*\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0008\u0010)\u001a\u0004\u0018\u00010(H\u0007\u00a2\u0006\u0004\u0008*\u0010+J\u001f\u0010-\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008-\u0010\u001bJ\u001f\u0010/\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008/\u0010\u001bJ\u001f\u00101\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u00081\u0010\u001bJ\u001f\u00103\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u00083\u0010\u001bJ!\u00105\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0008\u00104\u001a\u0004\u0018\u00010\u0008H\u0007\u00a2\u0006\u0004\u00085\u0010\'J\u001f\u00107\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u00087\u0010\u001bJ!\u00108\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0008H\u0017\u00a2\u0006\u0004\u00088\u0010\'J!\u00109\u001a\u00020\u00192\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u00089\u0010\u001bJ)\u0010>\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;2\u0008\u0010=\u001a\u0004\u0018\u00010(H\u0017\u00a2\u0006\u0004\u0008>\u0010?J)\u0010>\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u00082\u0008\u0010=\u001a\u0004\u0018\u00010(H\u0016\u00a2\u0006\u0004\u0008>\u0010@J\u0017\u0010A\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\u001f\u0010E\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010D\u001a\u00020CH\u0016\u00a2\u0006\u0004\u0008E\u0010FJ\u001f\u0010H\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010D\u001a\u00020GH\u0016\u00a2\u0006\u0004\u0008H\u0010IJ\u001f\u0010K\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010J\u001a\u00020;H\u0007\u00a2\u0006\u0004\u0008K\u0010LJ)\u0010O\u001a\u00020\u00192\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010M\u001a\u00020;2\u0006\u0010N\u001a\u00020\u001dH\u0007\u00a2\u0006\u0004\u0008O\u0010PJ#\u0010R\u001a\u00020\u00192\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0008\u0010Q\u001a\u0004\u0018\u00010\u0008H\u0007\u00a2\u0006\u0004\u0008R\u0010\'J)\u0010T\u001a\u00020\u00192\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010M\u001a\u00020;2\u0006\u0010S\u001a\u00020\u001dH\u0007\u00a2\u0006\u0004\u0008T\u0010PJ)\u0010U\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010M\u001a\u00020;2\u0008\u0010J\u001a\u0004\u0018\u00010;H\u0007\u00a2\u0006\u0004\u0008U\u0010VJ!\u0010X\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0008\u0010W\u001a\u0004\u0018\u00010\u0008H\u0007\u00a2\u0006\u0004\u0008X\u0010\'J\u001f\u0010Y\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008Y\u0010\u001bJ\u001f\u0010[\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020ZH\u0007\u00a2\u0006\u0004\u0008[\u0010\\J!\u0010^\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0008\u0010\u0018\u001a\u0004\u0018\u00010]H\u0007\u00a2\u0006\u0004\u0008^\u0010_J!\u0010`\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0008\u0010\u0018\u001a\u0004\u0018\u00010]H\u0007\u00a2\u0006\u0004\u0008`\u0010_J!\u0010b\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0008\u0010a\u001a\u0004\u0018\u00010\u0008H\u0007\u00a2\u0006\u0004\u0008b\u0010\'J\u001f\u0010d\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010c\u001a\u00020;H\u0007\u00a2\u0006\u0004\u0008d\u0010LJ!\u0010f\u001a\u00020\u00192\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010e\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008f\u0010\u001bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010g\u00a8\u0006j"
    }
    d2 = {
        "Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;",
        "Lcom/facebook/react/uimanager/ViewGroupManager;",
        "LDz1;",
        "LMB1;",
        "LOc0;",
        "fpsListener",
        "<init>",
        "(LOc0;)V",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LS92;",
        "context",
        "createViewInstance",
        "(LS92;)LDz1;",
        "view",
        "LiC1;",
        "props",
        "Lt02;",
        "stateWrapper",
        "",
        "updateState",
        "(LDz1;LiC1;Lt02;)Ljava/lang/Object;",
        "",
        "value",
        "LTi2;",
        "setScrollEnabled",
        "(LDz1;Z)V",
        "setShowsHorizontalScrollIndicator",
        "",
        "decelerationRate",
        "setDecelerationRate",
        "(LDz1;F)V",
        "disableIntervalMomentum",
        "setDisableIntervalMomentum",
        "snapToInterval",
        "setSnapToInterval",
        "alignment",
        "setSnapToAlignment",
        "(LDz1;Ljava/lang/String;)V",
        "Lcom/facebook/react/bridge/ReadableArray;",
        "snapToOffsets",
        "setSnapToOffsets",
        "(LDz1;Lcom/facebook/react/bridge/ReadableArray;)V",
        "snapToStart",
        "setSnapToStart",
        "snapToEnd",
        "setSnapToEnd",
        "removeClippedSubviews",
        "setRemoveClippedSubviews",
        "sendMomentumEvents",
        "setSendMomentumEvents",
        "scrollPerfTag",
        "setScrollPerfTag",
        "pagingEnabled",
        "setPagingEnabled",
        "setOverScrollMode",
        "setNestedScrollEnabled",
        "scrollView",
        "",
        "commandId",
        "args",
        "receiveCommand",
        "(LDz1;ILcom/facebook/react/bridge/ReadableArray;)V",
        "(LDz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V",
        "flashScrollIndicators",
        "(LDz1;)V",
        "LNB1;",
        "data",
        "scrollTo",
        "(LDz1;LNB1;)V",
        "LOB1;",
        "scrollToEnd",
        "(LDz1;LOB1;)V",
        "color",
        "setBottomFillColor",
        "(LDz1;I)V",
        "index",
        "borderRadius",
        "setBorderRadius",
        "(LDz1;IF)V",
        "borderStyle",
        "setBorderStyle",
        "width",
        "setBorderWidth",
        "setBorderColor",
        "(LDz1;ILjava/lang/Integer;)V",
        "overflow",
        "setOverflow",
        "setPersistentScrollbar",
        "Lcom/facebook/react/bridge/Dynamic;",
        "setFadingEdgeLength",
        "(LDz1;Lcom/facebook/react/bridge/Dynamic;)V",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "setContentOffset",
        "(LDz1;Lcom/facebook/react/bridge/ReadableMap;)V",
        "setMaintainVisibleContentPosition",
        "pointerEventsStr",
        "setPointerEvents",
        "scrollEventThrottle",
        "setScrollEventThrottle",
        "horizontal",
        "setHorizontal",
        "LOc0;",
        "Companion",
        "Ez1",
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
    name = "AndroidHorizontalScrollView"
.end annotation


# static fields
.field public static final Companion:LEz1;

.field public static final REACT_CLASS:Ljava/lang/String; = "AndroidHorizontalScrollView"


# instance fields
.field private final fpsListener:LOc0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LEz1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;->Companion:LEz1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;-><init>(LOc0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LOc0;)V
    .locals 1

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 3
    invoke-direct {p0, p1, v0, p1}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public synthetic constructor <init>(LOc0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;-><init>(LOc0;)V

    return-void
.end method


# virtual methods
.method public createViewInstance(LS92;)LDz1;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LDz1;

    invoke-direct {v0, p1}, LDz1;-><init>(LS92;)V

    return-object v0
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;->createViewInstance(LS92;)LDz1;

    move-result-object p1

    return-object p1
.end method

.method public flashScrollIndicators(LDz1;)V
    .locals 1

    const-string v0, "scrollView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LDz1;->f()V

    return-void
.end method

.method public bridge synthetic flashScrollIndicators(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LDz1;

    invoke-virtual {p0, p1}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;->flashScrollIndicators(LDz1;)V

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "AndroidHorizontalScrollView"

    return-object v0
.end method

.method public receiveCommand(LDz1;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .annotation runtime LlR;
    .end annotation

    const-string v0, "scrollView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-static {p0, p1, p2, p3}, Ls81;->b0(LMB1;Landroid/widget/FrameLayout;ILcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public receiveCommand(LDz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    const-string v0, "scrollView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "commandId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-static {p0, p1, p2, p3}, Ls81;->c0(LMB1;Landroid/widget/FrameLayout;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, LDz1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;->receiveCommand(LDz1;ILcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    check-cast p1, LDz1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;->receiveCommand(LDz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public scrollTo(LDz1;LNB1;)V
    .locals 4

    const-string v0, "scrollView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "data"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p2, LNB1;->b:I

    iget v1, p2, LNB1;->a:I

    .line 2
    iget-object v2, p1, LDz1;->c:Landroid/widget/OverScroller;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Landroid/widget/OverScroller;->isFinished()Z

    move-result v3

    if-nez v3, :cond_0

    .line 3
    invoke-virtual {v2}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 4
    :cond_0
    iget-boolean p2, p2, LNB1;->c:Z

    if-eqz p2, :cond_1

    .line 5
    invoke-virtual {p1, v1, v0}, LDz1;->b(II)V

    return-void

    .line 6
    :cond_1
    invoke-virtual {p1, v1, v0}, LDz1;->scrollTo(II)V

    return-void
.end method

.method public bridge synthetic scrollTo(Ljava/lang/Object;LNB1;)V
    .locals 0

    .line 1
    check-cast p1, LDz1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;->scrollTo(LDz1;LNB1;)V

    return-void
.end method

.method public scrollToEnd(LDz1;LOB1;)V
    .locals 3

    const-string v0, "scrollView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "data"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    move-result v1

    add-int/2addr v1, v0

    .line 4
    iget-object v0, p1, LDz1;->c:Landroid/widget/OverScroller;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/widget/OverScroller;->isFinished()Z

    move-result v2

    if-nez v2, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 6
    :cond_0
    iget-boolean p2, p2, LOB1;->a:Z

    if-eqz p2, :cond_1

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    move-result p2

    invoke-virtual {p1, v1, p2}, LDz1;->b(II)V

    return-void

    .line 8
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    move-result p2

    invoke-virtual {p1, v1, p2}, LDz1;->scrollTo(II)V

    return-void

    .line 9
    :cond_2
    new-instance p1, Lcom/facebook/react/bridge/RetryableMountingLayerException;

    .line 10
    const-string p2, "scrollToEnd called on HorizontalScrollView without child"

    .line 11
    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/RetryableMountingLayerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic scrollToEnd(Ljava/lang/Object;LOB1;)V
    .locals 0

    .line 1
    check-cast p1, LDz1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;->scrollToEnd(LDz1;LOB1;)V

    return-void
.end method

.method public final setBorderColor(LDz1;ILjava/lang/Integer;)V
    .locals 0
    .annotation runtime LxB1;
        customType = "Color"
        names = {
            "borderColor",
            "borderLeftColor",
            "borderRightColor",
            "borderTopColor",
            "borderBottomColor"
        }
    .end annotation

    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LcT0;->b:LQS0;

    invoke-static {p1, p2, p3}, LGa2;->j0(Landroid/view/View;LcT0;Ljava/lang/Integer;)V

    return-void
.end method

.method public final setBorderRadius(LDz1;IF)V
    .locals 2
    .annotation runtime LxB1;
        defaultFloat = NaNf
        names = {
            "borderRadius",
            "borderTopLeftRadius",
            "borderTopRightRadius",
            "borderBottomRightRadius",
            "borderBottomLeftRadius"
        }
    .end annotation

    if-eqz p1, :cond_1

    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, LhN0;

    sget-object v1, LiN0;->a:LiN0;

    invoke-direct {v0, p3, v1}, LhN0;-><init>(FLiN0;)V

    move-object p3, v0

    :goto_0
    sget-object v0, LDp;->g:Lv10;

    invoke-virtual {v0, p2}, Lv10;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LDp;

    invoke-static {p1, p2, p3}, LGa2;->k0(Landroid/view/View;LDp;LhN0;)V

    :cond_1
    return-void
.end method

.method public final setBorderStyle(LDz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "borderStyle"
    .end annotation

    if-eqz p1, :cond_1

    if-nez p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    sget-object v0, LGp;->a:LW81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LW81;->l(Ljava/lang/String;)LGp;

    move-result-object p2

    :goto_0
    invoke-static {p1, p2}, LGa2;->l0(Landroid/view/View;LGp;)V

    :cond_1
    return-void
.end method

.method public final setBorderWidth(LDz1;IF)V
    .locals 1
    .annotation runtime LxB1;
        defaultFloat = NaNf
        names = {
            "borderWidth",
            "borderLeftWidth",
            "borderRightWidth",
            "borderTopWidth",
            "borderBottomWidth"
        }
    .end annotation

    if-eqz p1, :cond_0

    sget-object v0, LcT0;->o:Lv10;

    invoke-virtual {v0, p2}, Lv10;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LcT0;

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    invoke-static {p1, p2, p3}, LGa2;->m0(Landroid/view/View;LcT0;Ljava/lang/Float;)V

    :cond_0
    return-void
.end method

.method public final setBottomFillColor(LDz1;I)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        defaultInt = 0x0
        name = "endFillColor"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setEndFillColor(I)V

    return-void
.end method

.method public final setContentOffset(LDz1;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 6
    .annotation runtime LwB1;
        name = "contentOffset"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_2

    const-string v0, "x"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    const-wide/16 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    goto :goto_0

    :cond_0
    move-wide v0, v2

    :goto_0
    const-string/jumbo v4, "y"

    invoke-interface {p2, v4}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {p2, v4}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v2

    :cond_1
    double-to-float p2, v0

    invoke-static {p2}, Lth0;->X(F)F

    move-result p2

    float-to-int p2, p2

    double-to-float v0, v2

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p1, p2, v0}, LDz1;->scrollTo(II)V

    return-void

    :cond_2
    const/4 p2, 0x0

    invoke-virtual {p1, p2, p2}, LDz1;->scrollTo(II)V

    return-void
.end method

.method public final setDecelerationRate(LDz1;F)V
    .locals 1
    .annotation runtime LwB1;
        name = "decelerationRate"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setDecelerationRate(F)V

    return-void
.end method

.method public final setDisableIntervalMomentum(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "disableIntervalMomentum"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setDisableIntervalMomentum(Z)V

    return-void
.end method

.method public final setFadingEdgeLength(LDz1;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 5
    .annotation runtime LwB1;
        name = "fadingEdgeLength"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    sget-object v1, LFz1;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_3

    const/4 v3, 0x2

    if-eq v0, v3, :cond_0

    goto :goto_2

    :cond_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asMap()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p2

    if-eqz p2, :cond_4

    const-string v0, "start"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v3

    if-lez v3, :cond_1

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    const-string v3, "end"

    invoke-interface {p2, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {p2, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v4

    if-lez v4, :cond_2

    invoke-interface {p2, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    goto :goto_1

    :cond_2
    move p2, v1

    :goto_1
    invoke-virtual {p1, v0}, LDz1;->setFadingEdgeLengthStart(I)V

    invoke-virtual {p1, p2}, LDz1;->setFadingEdgeLengthEnd(I)V

    goto :goto_2

    :cond_3
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asInt()I

    move-result v0

    invoke-virtual {p1, v0}, LDz1;->setFadingEdgeLengthStart(I)V

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asInt()I

    move-result p2

    invoke-virtual {p1, p2}, LDz1;->setFadingEdgeLengthEnd(I)V

    :cond_4
    :goto_2
    invoke-virtual {p1}, LDz1;->getFadingEdgeLengthStart()I

    move-result p2

    if-gtz p2, :cond_6

    invoke-virtual {p1}, LDz1;->getFadingEdgeLengthEnd()I

    move-result p2

    if-lez p2, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p1, v1}, Landroid/view/View;->setHorizontalFadingEdgeEnabled(Z)V

    invoke-virtual {p1, v1}, Landroid/view/View;->setFadingEdgeLength(I)V

    return-void

    :cond_6
    :goto_3
    invoke-virtual {p1, v2}, Landroid/view/View;->setHorizontalFadingEdgeEnabled(Z)V

    invoke-virtual {p1}, LDz1;->getFadingEdgeLengthStart()I

    move-result p2

    invoke-virtual {p1}, LDz1;->getFadingEdgeLengthEnd()I

    move-result v0

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    int-to-float p2, p2

    invoke-static {p2}, Lth0;->X(F)F

    move-result p2

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/View;->setFadingEdgeLength(I)V

    return-void
.end method

.method public final setHorizontal(LDz1;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "horizontal"
    .end annotation

    return-void
.end method

.method public final setMaintainVisibleContentPosition(LDz1;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 4
    .annotation runtime LwB1;
        name = "maintainVisibleContentPosition"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-eqz p2, :cond_1

    const-string v1, "minIndexForVisible"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    const-string v2, "autoscrollToTopThreshold"

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    :cond_0
    new-instance p2, LpV0;

    invoke-direct {p2, v1, v0}, LpV0;-><init>(ILjava/lang/Integer;)V

    invoke-virtual {p1, p2}, LDz1;->setMaintainVisibleContentPosition(LpV0;)V

    return-void

    :cond_1
    invoke-virtual {p1, v0}, LDz1;->setMaintainVisibleContentPosition(LpV0;)V

    return-void
.end method

.method public final setNestedScrollEnabled(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "nestedScrollEnabled"
    .end annotation

    if-eqz p1, :cond_0

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1, p2}, Lpn2;->l(Landroid/view/View;Z)V

    :cond_0
    return-void
.end method

.method public setOverScrollMode(LDz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "overScrollMode"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, LbC1;->h(Ljava/lang/String;)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/View;->setOverScrollMode(I)V

    return-void
.end method

.method public final setOverflow(LDz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "overflow"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setOverflow(Ljava/lang/String;)V

    return-void
.end method

.method public final setPagingEnabled(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "pagingEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setPagingEnabled(Z)V

    return-void
.end method

.method public final setPersistentScrollbar(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "persistentScrollbar"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    xor-int/lit8 p2, p2, 0x1

    invoke-virtual {p1, p2}, Landroid/view/View;->setScrollbarFadingEnabled(Z)V

    return-void
.end method

.method public final setPointerEvents(LDz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "pointerEvents"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LOp1;->a:Lxh1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, Lxh1;->g(Ljava/lang/String;)LOp1;

    move-result-object p2

    invoke-virtual {p1, p2}, LDz1;->setPointerEvents(LOp1;)V

    return-void
.end method

.method public final setRemoveClippedSubviews(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "removeClippedSubviews"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setRemoveClippedSubviews(Z)V

    return-void
.end method

.method public final setScrollEnabled(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "scrollEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setScrollEnabled(Z)V

    return-void
.end method

.method public final setScrollEventThrottle(LDz1;I)V
    .locals 1
    .annotation runtime LwB1;
        name = "scrollEventThrottle"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setScrollEventThrottle(I)V

    return-void
.end method

.method public final setScrollPerfTag(LDz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "scrollPerfTag"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setScrollPerfTag(Ljava/lang/String;)V

    return-void
.end method

.method public final setSendMomentumEvents(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "sendMomentumEvents"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setSendMomentumEvents(Z)V

    return-void
.end method

.method public final setShowsHorizontalScrollIndicator(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "showsHorizontalScrollIndicator"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    return-void
.end method

.method public final setSnapToAlignment(LDz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "snapToAlignment"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, LbC1;->i(Ljava/lang/String;)I

    move-result p2

    invoke-virtual {p1, p2}, LDz1;->setSnapToAlignment(I)V

    return-void
.end method

.method public final setSnapToEnd(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "snapToEnd"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setSnapToEnd(Z)V

    return-void
.end method

.method public final setSnapToInterval(LDz1;F)V
    .locals 1
    .annotation runtime LwB1;
        name = "snapToInterval"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LZI;->A()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p2, v0

    float-to-int p2, p2

    invoke-virtual {p1, p2}, LDz1;->setSnapInterval(I)V

    return-void
.end method

.method public final setSnapToOffsets(LDz1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 8
    .annotation runtime LwB1;
        name = "snapToOffsets"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_2

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {}, LZI;->A()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    invoke-interface {p2, v3}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v4

    float-to-double v6, v0

    mul-double/2addr v4, v6

    double-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p1, v1}, LDz1;->setSnapOffsets(Ljava/util/List;)V

    return-void

    :cond_2
    :goto_1
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LDz1;->setSnapOffsets(Ljava/util/List;)V

    return-void
.end method

.method public final setSnapToStart(LDz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "snapToStart"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LDz1;->setSnapToStart(Z)V

    return-void
.end method

.method public updateState(LDz1;LiC1;Lt02;)Ljava/lang/Object;
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "props"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "stateWrapper"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p3}, LDz1;->setStateWrapper(Lt02;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic updateState(Landroid/view/View;LiC1;Lt02;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LDz1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;->updateState(LDz1;LiC1;Lt02;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
