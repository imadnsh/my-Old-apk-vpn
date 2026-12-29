.class public final Lcom/reactnativepagerview/PagerViewViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements Ljw1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "LC71;",
        ">;",
        "Ljw1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0002\u0008\u0016\n\u0002\u0010%\n\u0002\u0010$\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 G2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u0001HB\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\t2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\'\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008+\u0010,J!\u0010.\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020*H\u0017\u00a2\u0006\u0004\u0008.\u0010/J#\u00100\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0008\u0010-\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u00080\u00101J!\u00102\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u001aH\u0017\u00a2\u0006\u0004\u00082\u0010)J#\u00103\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0008\u0010-\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u00083\u00101J!\u00104\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u001aH\u0017\u00a2\u0006\u0004\u00084\u0010)J!\u00105\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u001aH\u0017\u00a2\u0006\u0004\u00085\u0010)J#\u00106\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0008\u0010-\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u00086\u00101J!\u00107\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020*H\u0017\u00a2\u0006\u0004\u00087\u0010/J#\u00108\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0008\u0010-\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u00088\u00101J\'\u0010;\u001a\u00020\u00102\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u00022\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020*\u00a2\u0006\u0004\u0008;\u0010<J!\u0010=\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u00109\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008=\u0010)J!\u0010>\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u00109\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008>\u0010)J!\u0010@\u001a\u00020\u00102\u0008\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010?\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008@\u0010/J\'\u0010C\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0B0AH\u0016\u00a2\u0006\u0004\u0008C\u0010DR\u001a\u0010E\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010F\u00a8\u0006I"
    }
    d2 = {
        "Lcom/reactnativepagerview/PagerViewViewManager;",
        "Lcom/facebook/react/uimanager/ViewGroupManager;",
        "LC71;",
        "Ljw1;",
        "<init>",
        "()V",
        "LUn2;",
        "getDelegate",
        "()LUn2;",
        "",
        "getName",
        "()Ljava/lang/String;",
        "root",
        "commandId",
        "Lcom/facebook/react/bridge/ReadableArray;",
        "args",
        "LTi2;",
        "receiveCommand",
        "(LC71;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V",
        "LS92;",
        "reactContext",
        "createViewInstance",
        "(LS92;)LC71;",
        "host",
        "Landroid/view/View;",
        "child",
        "",
        "index",
        "addView",
        "(LC71;Landroid/view/View;I)V",
        "parent",
        "getChildCount",
        "(LC71;)I",
        "getChildAt",
        "(LC71;I)Landroid/view/View;",
        "view",
        "removeView",
        "(LC71;Landroid/view/View;)V",
        "removeAllViews",
        "(LC71;)V",
        "removeViewAt",
        "(LC71;I)V",
        "",
        "needsCustomLayoutForChildren",
        "()Z",
        "value",
        "setScrollEnabled",
        "(LC71;Z)V",
        "setLayoutDirection",
        "(LC71;Ljava/lang/String;)V",
        "setInitialPage",
        "setOrientation",
        "setOffscreenPageLimit",
        "setPageMargin",
        "setOverScrollMode",
        "setOverdrag",
        "setKeyboardDismissMode",
        "selectedPage",
        "scrollWithAnimation",
        "goTo",
        "(LC71;IZ)V",
        "setPage",
        "setPageWithoutAnimation",
        "scrollEnabled",
        "setScrollEnabledImperatively",
        "",
        "",
        "getExportedCustomDirectEventTypeConstants",
        "()Ljava/util/Map;",
        "mDelegate",
        "LUn2;",
        "Companion",
        "al1",
        "react-native-pager-view_release"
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
    name = "RNCViewPager"
.end annotation


# static fields
.field public static final Companion:Lal1;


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

    new-instance v0, Lal1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/reactnativepagerview/PagerViewViewManager;->Companion:Lal1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v0, Ln9;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, Ln9;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/reactnativepagerview/PagerViewViewManager;->mDelegate:LUn2;

    return-void
.end method

.method public static synthetic a(LGo2;LS92;LC71;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->createViewInstance$lambda$0(LGo2;LS92;LC71;)V

    return-void
.end method

.method private static final createViewInstance$lambda$0(LGo2;LS92;LC71;)V
    .locals 2

    new-instance v0, Lxk1;

    invoke-direct {v0, p1, p2}, Lxk1;-><init>(LS92;LC71;)V

    iget-object v1, p0, LGo2;->c:Lyo2;

    iget-object v1, v1, Lyo2;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v0

    invoke-static {p1, v0}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance v0, LmX;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p2

    invoke-virtual {p0}, LGo2;->getCurrentItem()I

    move-result p0

    invoke-direct {v0, p2, p0}, LmX;-><init>(II)V

    invoke-interface {p1, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public addView(LC71;Landroid/view/View;I)V
    .locals 4

    const-string v0, "host"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "child"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_4

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, LGo2;

    .line 3
    invoke-virtual {v1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v2

    check-cast v2, LIo2;

    if-eqz v2, :cond_0

    .line 4
    iget-object v3, v2, LIo2;->i:Ljava/util/ArrayList;

    invoke-virtual {v3, p3, p2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 5
    invoke-virtual {v2, p3}, Landroidx/recyclerview/widget/j;->notifyItemInserted(I)V

    .line 6
    :cond_0
    invoke-virtual {v1}, LGo2;->getCurrentItem()I

    move-result p2

    if-ne p2, p3, :cond_1

    .line 7
    new-instance p2, LoV0;

    const/16 v2, 0xe

    invoke-direct {p2, v1, v2}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 8
    :cond_1
    invoke-virtual {p1}, LC71;->getDidSetInitialIndex()Z

    move-result p2

    if-nez p2, :cond_3

    invoke-virtual {p1}, LC71;->getInitialIndex()Ljava/lang/Integer;

    move-result-object p2

    if-nez p2, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    if-ne p2, p3, :cond_3

    const/4 p2, 0x1

    .line 9
    invoke-virtual {p1, p2}, LC71;->setDidSetInitialIndex(Z)V

    .line 10
    new-instance p1, LoV0;

    const/16 p2, 0xe

    invoke-direct {p1, v1, p2}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 11
    invoke-virtual {v1, p3, v0}, LGo2;->b(IZ)V

    :cond_3
    :goto_0
    return-void

    .line 12
    :cond_4
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic addView(Landroid/view/View;Landroid/view/View;I)V
    .locals 0

    .line 13
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2, p3}, Lcom/reactnativepagerview/PagerViewViewManager;->addView(LC71;Landroid/view/View;I)V

    return-void
.end method

.method public bridge synthetic addView(Landroid/view/ViewGroup;Landroid/view/View;I)V
    .locals 0

    .line 14
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2, p3}, Lcom/reactnativepagerview/PagerViewViewManager;->addView(LC71;Landroid/view/View;I)V

    return-void
.end method

.method public createViewInstance(LS92;)LC71;
    .locals 4

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LC71;

    .line 3
    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 4
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v1

    iput v1, v0, LC71;->c:I

    .line 5
    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 6
    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setSaveEnabled(Z)V

    .line 8
    new-instance v2, LGo2;

    invoke-direct {v2, p1}, LGo2;-><init>(LS92;)V

    .line 9
    new-instance v3, LIo2;

    invoke-direct {v3}, LIo2;-><init>()V

    invoke-virtual {v2, v3}, LGo2;->setAdapter(Landroidx/recyclerview/widget/j;)V

    .line 10
    invoke-virtual {v2, v1}, Landroid/view/View;->setSaveEnabled(Z)V

    .line 11
    new-instance v1, LG7;

    const/16 v3, 0x1b

    invoke-direct {v1, v2, p1, v0, v3}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 12
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-object v0
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/reactnativepagerview/PagerViewViewManager;->createViewInstance(LS92;)LC71;

    move-result-object p1

    return-object p1
.end method

.method public getChildAt(LC71;I)Landroid/view/View;
    .locals 2

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    invoke-virtual {p1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object p1

    check-cast p1, LIo2;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p1, LIo2;->i:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "get(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/view/View;

    return-object p1

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic getChildAt(Landroid/view/View;I)Landroid/view/View;
    .locals 0

    .line 6
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->getChildAt(LC71;I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getChildAt(Landroid/view/ViewGroup;I)Landroid/view/View;
    .locals 0

    .line 7
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->getChildAt(LC71;I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public getChildCount(LC71;)I
    .locals 2

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_1

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v1, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    invoke-virtual {p1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result p1

    return p1

    :cond_0
    return v0

    .line 4
    :cond_1
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string v0, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, v0}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic getChildCount(Landroid/view/View;)I
    .locals 0

    .line 5
    check-cast p1, LC71;

    invoke-virtual {p0, p1}, Lcom/reactnativepagerview/PagerViewViewManager;->getChildCount(LC71;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic getChildCount(Landroid/view/ViewGroup;)I
    .locals 0

    .line 6
    check-cast p1, LC71;

    invoke-virtual {p0, p1}, Lcom/reactnativepagerview/PagerViewViewManager;->getChildCount(LC71;)I

    move-result p1

    return p1
.end method

.method public getDelegate()LUn2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUn2;"
        }
    .end annotation

    iget-object v0, p0, Lcom/reactnativepagerview/PagerViewViewManager;->mDelegate:LUn2;

    return-object v0
.end method

.method public getExportedCustomDirectEventTypeConstants()Ljava/util/Map;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    const-string v0, "onPageScroll"

    const-string v1, "registrationName"

    invoke-static {v1, v0}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    const-string v0, "onPageScrollStateChanged"

    invoke-static {v1, v0}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v5

    const-string v0, "onPageSelected"

    invoke-static {v1, v0}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v7

    const-string v2, "topPageScroll"

    const-string v4, "topPageScrollStateChanged"

    const-string v6, "topPageSelected"

    invoke-static/range {v2 .. v7}, Lbv2;->C(Ljava/lang/String;Ljava/io/Serializable;Ljava/lang/String;Ljava/io/Serializable;Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v0

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNCViewPager"

    return-object v0
.end method

.method public final goTo(LC71;IZ)V
    .locals 2

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_3

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    invoke-virtual {p1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-lez v1, :cond_2

    if-ltz p2, :cond_2

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ge p2, v0, :cond_2

    new-instance v0, LoV0;

    const/16 v1, 0xe

    invoke-direct {v0, p1, v1}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    invoke-virtual {p1, p2, p3}, LGo2;->b(IZ)V

    :cond_2
    :goto_1
    return-void

    :cond_3
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public needsCustomLayoutForChildren()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public receiveCommand(LC71;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    const-string v0, "root"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "commandId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/reactnativepagerview/PagerViewViewManager;->mDelegate:LUn2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p3, :cond_0

    .line 3
    invoke-interface {v0, p1, p2, p3}, LUn2;->D(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2, p3}, Lcom/reactnativepagerview/PagerViewViewManager;->receiveCommand(LC71;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public removeAllViews(LC71;)V
    .locals 7

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_4

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v1, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    invoke-virtual {p1, v0}, LGo2;->setUserInputEnabled(Z)V

    .line 4
    invoke-virtual {p1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object p1

    check-cast p1, LIo2;

    if-eqz p1, :cond_3

    .line 5
    iget-object v1, p1, LIo2;->i:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x1

    if-gt v3, v2, :cond_2

    :goto_0
    add-int/lit8 v4, v3, -0x1

    .line 6
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    const-string v5, "get(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Landroid/view/View;

    .line 7
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    if-eqz v5, :cond_0

    invoke-interface {v5}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    goto :goto_1

    :cond_0
    const/4 v5, 0x0

    :goto_1
    if-eqz v5, :cond_1

    .line 8
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    invoke-interface {v5}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    const-string v6, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v5, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Landroid/view/ViewGroup;

    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    const-string v6, "null cannot be cast to non-null type android.view.View"

    invoke-static {v4, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Landroid/view/View;

    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_1
    if-eq v3, v2, :cond_2

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 9
    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 11
    invoke-virtual {p1, v0, v2}, Landroidx/recyclerview/widget/j;->notifyItemRangeRemoved(II)V

    :cond_3
    return-void

    .line 12
    :cond_4
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string v0, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, v0}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    .line 13
    check-cast p1, LC71;

    invoke-virtual {p0, p1}, Lcom/reactnativepagerview/PagerViewViewManager;->removeAllViews(LC71;)V

    return-void
.end method

.method public removeView(LC71;Landroid/view/View;)V
    .locals 3

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_1

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    invoke-virtual {p1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v0

    check-cast v0, LIo2;

    if-eqz v0, :cond_0

    iget-object v1, v0, LIo2;->i:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result p2

    const/4 v2, -0x1

    if-le p2, v2, :cond_0

    if-ltz p2, :cond_0

    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge p2, v2, :cond_0

    .line 6
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 7
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/j;->notifyItemRemoved(I)V

    .line 8
    :cond_0
    new-instance p2, LoV0;

    const/16 v0, 0xe

    invoke-direct {p2, p1, v0}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void

    .line 9
    :cond_1
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic removeView(Landroid/view/ViewGroup;Landroid/view/View;)V
    .locals 0

    .line 10
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->removeView(LC71;Landroid/view/View;)V

    return-void
.end method

.method public removeViewAt(LC71;I)V
    .locals 5

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_8

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    invoke-virtual {p1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v0

    check-cast v0, LIo2;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 4
    iget-object v2, v0, LIo2;->i:Ljava/util/ArrayList;

    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "get(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroid/view/View;

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz v2, :cond_2

    .line 5
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    if-eqz v3, :cond_2

    .line 6
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v4, v3, Landroid/view/ViewGroup;

    if-eqz v4, :cond_1

    check-cast v3, Landroid/view/ViewGroup;

    goto :goto_1

    :cond_1
    move-object v3, v1

    :goto_1
    if-eqz v3, :cond_2

    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_2
    if-eqz v0, :cond_3

    .line 7
    iget-object v2, v0, LIo2;->i:Ljava/util/ArrayList;

    if-ltz p2, :cond_3

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge p2, v3, :cond_3

    .line 8
    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 9
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/j;->notifyItemRemoved(I)V

    .line 10
    :cond_3
    sget-object p2, LK8;->s:Lcl1;

    if-eqz p2, :cond_4

    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 11
    :cond_4
    invoke-virtual {p1}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object p2

    instance-of v0, p2, LIo2;

    if-eqz v0, :cond_5

    move-object v1, p2

    check-cast v1, LIo2;

    :cond_5
    if-eqz v1, :cond_7

    .line 12
    iget-object p2, v1, LIo2;->i:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-nez p2, :cond_6

    goto :goto_2

    .line 13
    :cond_6
    new-instance p2, Lcl1;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, Lcl1;-><init>(Ljava/lang/Object;I)V

    sput-object p2, LK8;->s:Lcl1;

    .line 14
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object p1

    sget-object p2, LK8;->s:Lcl1;

    invoke-virtual {p1, p2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    :cond_7
    :goto_2
    return-void

    .line 15
    :cond_8
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic removeViewAt(Landroid/view/View;I)V
    .locals 0

    .line 16
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->removeViewAt(LC71;I)V

    return-void
.end method

.method public bridge synthetic removeViewAt(Landroid/view/ViewGroup;I)V
    .locals 0

    .line 17
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->removeViewAt(LC71;I)V

    return-void
.end method

.method public setInitialPage(LC71;I)V
    .locals 2
    .annotation runtime LwB1;
        defaultInt = 0x0
        name = "initialPage"
    .end annotation

    if-eqz p1, :cond_1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LGo2;

    .line 3
    invoke-virtual {p1}, LC71;->getInitialIndex()Ljava/lang/Integer;

    move-result-object v1

    if-nez v1, :cond_1

    .line 4
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {p1, p2}, LC71;->setInitialIndex(Ljava/lang/Integer;)V

    .line 5
    new-instance p2, LoV0;

    const/16 v1, 0xf

    invoke-direct {p2, p1, v1}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    return-void
.end method

.method public bridge synthetic setInitialPage(Landroid/view/View;I)V
    .locals 0

    .line 7
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setInitialPage(LC71;I)V

    return-void
.end method

.method public setKeyboardDismissMode(LC71;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "keyboardDismissMode"
    .end annotation

    .line 2
    return-void
.end method

.method public bridge synthetic setKeyboardDismissMode(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setKeyboardDismissMode(LC71;Ljava/lang/String;)V

    return-void
.end method

.method public setLayoutDirection(LC71;Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "layoutDirection"
    .end annotation

    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_1

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v1, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    const-string v1, "rtl"

    .line 4
    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p2, 0x1

    .line 5
    invoke-virtual {p1, p2}, LGo2;->setLayoutDirection(I)V

    return-void

    .line 6
    :cond_0
    invoke-virtual {p1, v0}, LGo2;->setLayoutDirection(I)V

    return-void

    .line 7
    :cond_1
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    return-void
.end method

.method public bridge synthetic setLayoutDirection(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 8
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setLayoutDirection(LC71;Ljava/lang/String;)V

    return-void
.end method

.method public setOffscreenPageLimit(LC71;I)V
    .locals 2
    .annotation runtime LwB1;
        defaultInt = -0x1
        name = "offscreenPageLimit"
    .end annotation

    if-eqz p1, :cond_1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    invoke-virtual {p1, p2}, LGo2;->setOffscreenPageLimit(I)V

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    return-void
.end method

.method public bridge synthetic setOffscreenPageLimit(Landroid/view/View;I)V
    .locals 0

    .line 5
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setOffscreenPageLimit(LC71;I)V

    return-void
.end method

.method public setOrientation(LC71;Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "orientation"
    .end annotation

    if-eqz p1, :cond_1

    if-eqz p2, :cond_1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    const-string v0, "vertical"

    .line 4
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    .line 5
    invoke-virtual {p1, p2}, LGo2;->setOrientation(I)V

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    return-void
.end method

.method public bridge synthetic setOrientation(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 7
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setOrientation(LC71;Ljava/lang/String;)V

    return-void
.end method

.method public setOverScrollMode(LC71;Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "overScrollMode"
    .end annotation

    if-eqz p1, :cond_3

    if-eqz p2, :cond_3

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_2

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v1, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    .line 4
    const-string v1, "never"

    .line 5
    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p2, 0x2

    .line 6
    invoke-virtual {p1, p2}, Landroid/view/View;->setOverScrollMode(I)V

    return-void

    .line 7
    :cond_0
    const-string v1, "always"

    .line 8
    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setOverScrollMode(I)V

    return-void

    :cond_1
    const/4 p2, 0x1

    .line 10
    invoke-virtual {p1, p2}, Landroid/view/View;->setOverScrollMode(I)V

    return-void

    .line 11
    :cond_2
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    return-void
.end method

.method public bridge synthetic setOverScrollMode(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 12
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setOverScrollMode(LC71;Ljava/lang/String;)V

    return-void
.end method

.method public setOverdrag(LC71;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "overdrag"
    .end annotation

    .line 2
    return-void
.end method

.method public bridge synthetic setOverdrag(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setOverdrag(LC71;Z)V

    return-void
.end method

.method public setPage(LC71;I)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/reactnativepagerview/PagerViewViewManager;->goTo(LC71;IZ)V

    return-void
.end method

.method public bridge synthetic setPage(Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setPage(LC71;I)V

    return-void
.end method

.method public setPageMargin(LC71;I)V
    .locals 2
    .annotation runtime LwB1;
        defaultInt = 0x0
        name = "pageMargin"
    .end annotation

    if-eqz p1, :cond_1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    int-to-double v0, p2

    double-to-float p2, v0

    .line 3
    invoke-static {p2}, Lth0;->X(F)F

    move-result p2

    float-to-int p2, p2

    .line 4
    new-instance v0, Lbl1;

    invoke-direct {v0, p2, p1}, Lbl1;-><init>(ILGo2;)V

    invoke-virtual {p1, v0}, LGo2;->setPageTransformer(LCo2;)V

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    return-void
.end method

.method public bridge synthetic setPageMargin(Landroid/view/View;I)V
    .locals 0

    .line 6
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setPageMargin(LC71;I)V

    return-void
.end method

.method public setPageWithoutAnimation(LC71;I)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/reactnativepagerview/PagerViewViewManager;->goTo(LC71;IZ)V

    return-void
.end method

.method public bridge synthetic setPageWithoutAnimation(Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setPageWithoutAnimation(LC71;I)V

    return-void
.end method

.method public setScrollEnabled(LC71;Z)V
    .locals 2
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "scrollEnabled"
    .end annotation

    if-eqz p1, :cond_1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    invoke-virtual {p1, p2}, LGo2;->setUserInputEnabled(Z)V

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    return-void
.end method

.method public bridge synthetic setScrollEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 5
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setScrollEnabled(LC71;Z)V

    return-void
.end method

.method public setScrollEnabledImperatively(LC71;Z)V
    .locals 2

    if-eqz p1, :cond_1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v1, v1, LGo2;

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LGo2;

    .line 3
    invoke-virtual {p1, p2}, LGo2;->setUserInputEnabled(Z)V

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/ClassNotFoundException;

    const-string p2, "Could not retrieve ViewPager2 instance"

    invoke-direct {p1, p2}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    return-void
.end method

.method public bridge synthetic setScrollEnabledImperatively(Landroid/view/View;Z)V
    .locals 0

    .line 5
    check-cast p1, LC71;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativepagerview/PagerViewViewManager;->setScrollEnabledImperatively(LC71;Z)V

    return-void
.end method
