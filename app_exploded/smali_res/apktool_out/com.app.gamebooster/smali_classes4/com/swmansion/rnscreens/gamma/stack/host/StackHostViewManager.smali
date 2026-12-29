.class public final Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements Ldo2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "LcZ1;",
        ">;",
        "Ldo2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0007\u0018\u0000 %2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u0001&B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\tH\u0014\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008!\u0010\"R\u001a\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;",
        "Lcom/facebook/react/uimanager/ViewGroupManager;",
        "LcZ1;",
        "",
        "<init>",
        "()V",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LUn2;",
        "getDelegate",
        "()LUn2;",
        "LS92;",
        "reactContext",
        "createViewInstance",
        "(LS92;)LcZ1;",
        "parent",
        "Landroid/view/View;",
        "child",
        "",
        "index",
        "LTi2;",
        "addView",
        "(LcZ1;Landroid/view/View;I)V",
        "view",
        "removeView",
        "(LcZ1;Landroid/view/View;)V",
        "removeViewAt",
        "(LcZ1;I)V",
        "removeAllViews",
        "(LcZ1;)V",
        "getChildAt",
        "(LcZ1;I)Landroid/view/View;",
        "getChildCount",
        "(LcZ1;)I",
        "delegate",
        "LUn2;",
        "Companion",
        "dZ1",
        "react-native-screens_release"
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
    name = "RNSStackHost"
.end annotation


# static fields
.field public static final Companion:LdZ1;

.field public static final REACT_CLASS:Ljava/lang/String; = "RNSStackHost"


# instance fields
.field private final delegate:LUn2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUn2;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LdZ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->Companion:LdZ1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v0, Ln9;

    const/16 v1, 0x17

    invoke-direct {v0, p0, v1}, Ln9;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->delegate:LUn2;

    return-void
.end method


# virtual methods
.method public bridge synthetic addView(Landroid/view/View;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->addView(LcZ1;Landroid/view/View;I)V

    return-void
.end method

.method public bridge synthetic addView(Landroid/view/ViewGroup;Landroid/view/View;I)V
    .locals 0

    .line 2
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->addView(LcZ1;Landroid/view/View;I)V

    return-void
.end method

.method public addView(LcZ1;Landroid/view/View;I)V
    .locals 1

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "child"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    instance-of v0, p2, LgZ1;

    if-eqz v0, :cond_1

    .line 4
    check-cast p2, LgZ1;

    .line 5
    iget-object v0, p1, LcZ1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p3, p2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 6
    new-instance p3, Ljava/lang/ref/WeakReference;

    invoke-direct {p3, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p2, p3}, LgZ1;->setStackHost$react_native_screens_release(Ljava/lang/ref/WeakReference;)V

    .line 7
    invoke-virtual {p2}, LgZ1;->getActivityMode()LeZ1;

    move-result-object p3

    sget-object v0, LeZ1;->b:LeZ1;

    if-ne p3, v0, :cond_0

    .line 8
    iget-object p1, p1, LcZ1;->c:LFH0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    iget-object p1, p1, LFH0;->a:Ljava/util/ArrayList;

    new-instance p3, Lmv1;

    invoke-direct {p3, p2}, Lmv1;-><init>(LgZ1;)V

    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void

    .line 10
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "[RNScreens] Attempt to attach child that is not of type javaClass"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->createViewInstance(LS92;)LcZ1;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)LcZ1;
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LcZ1;

    invoke-direct {v0, p1}, LcZ1;-><init>(LS92;)V

    return-object v0
.end method

.method public bridge synthetic getChildAt(Landroid/view/View;I)Landroid/view/View;
    .locals 0

    .line 1
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->getChildAt(LcZ1;I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getChildAt(Landroid/view/ViewGroup;I)Landroid/view/View;
    .locals 0

    .line 2
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->getChildAt(LcZ1;I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public getChildAt(LcZ1;I)Landroid/view/View;
    .locals 1

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, LcZ1;->getRenderedScreens$react_native_screens_release()Ljava/util/ArrayList;

    move-result-object p1

    invoke-static {p2, p1}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    return-object p1
.end method

.method public bridge synthetic getChildCount(Landroid/view/View;)I
    .locals 0

    .line 1
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->getChildCount(LcZ1;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic getChildCount(Landroid/view/ViewGroup;)I
    .locals 0

    .line 2
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->getChildCount(LcZ1;)I

    move-result p1

    return p1
.end method

.method public getChildCount(LcZ1;)I
    .locals 1

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, LcZ1;->getRenderedScreens$react_native_screens_release()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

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

    iget-object v0, p0, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->delegate:LUn2;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNSStackHost"

    return-object v0
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->removeAllViews(LcZ1;)V

    return-void
.end method

.method public removeAllViews(LcZ1;)V
    .locals 4

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p1, LcZ1;->a:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->H0(Ljava/util/List;)LHI1;

    move-result-object v1

    .line 3
    invoke-virtual {v1}, LHI1;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    move-object v2, v1

    check-cast v2, LGI1;

    iget-object v2, v2, LGI1;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/ListIterator;

    .line 4
    invoke-interface {v2}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 5
    invoke-interface {v2}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    .line 6
    check-cast v2, LgZ1;

    .line 7
    invoke-virtual {p1, v2}, LcZ1;->a(LgZ1;)V

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public bridge synthetic removeView(Landroid/view/ViewGroup;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->removeView(LcZ1;Landroid/view/View;)V

    return-void
.end method

.method public removeView(LcZ1;Landroid/view/View;)V
    .locals 1

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p2, LgZ1;

    if-eqz v0, :cond_0

    .line 3
    check-cast p2, LgZ1;

    .line 4
    iget-object v0, p1, LcZ1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p1, p2}, LcZ1;->a(LgZ1;)V

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "[RNScreens] Attempt to attach child that is not of type javaClass"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic removeViewAt(Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->removeViewAt(LcZ1;I)V

    return-void
.end method

.method public bridge synthetic removeViewAt(Landroid/view/ViewGroup;I)V
    .locals 0

    .line 2
    check-cast p1, LcZ1;

    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;->removeViewAt(LcZ1;I)V

    return-void
.end method

.method public removeViewAt(LcZ1;I)V
    .locals 1

    const-string v0, "parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p1, LcZ1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p2

    const-string v0, "removeAt(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LgZ1;

    .line 4
    invoke-virtual {p1, p2}, LcZ1;->a(LgZ1;)V

    return-void
.end method
