.class public final Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements Lbx1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "LhN1;",
        ">;",
        "Lbx1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 $2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u0001%B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0017\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0017\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u000f2\u0008\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\r\u001a\u00020\u00022\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0015\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00020\u001fH\u0014\u00a2\u0006\u0004\u0008 \u0010!R\u001a\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006&"
    }
    d2 = {
        "Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;",
        "Lcom/facebook/react/uimanager/ViewGroupManager;",
        "LhN1;",
        "Lbx1;",
        "<init>",
        "()V",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LS92;",
        "context",
        "createViewInstance",
        "(LS92;)LhN1;",
        "view",
        "type",
        "LTi2;",
        "setType",
        "(LhN1;Ljava/lang/String;)V",
        "",
        "hidesSharedBackground",
        "setHidesSharedBackground",
        "(LhN1;Z)V",
        "value",
        "setSynchronousShadowStateUpdatesEnabled",
        "LiC1;",
        "props",
        "Lt02;",
        "stateWrapper",
        "",
        "updateState",
        "(LhN1;LiC1;Lt02;)Ljava/lang/Object;",
        "LUn2;",
        "getDelegate",
        "()LUn2;",
        "delegate",
        "LUn2;",
        "Companion",
        "iN1",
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
    name = "RNSScreenStackHeaderSubview"
.end annotation


# static fields
.field public static final Companion:LiN1;

.field public static final REACT_CLASS:Ljava/lang/String; = "RNSScreenStackHeaderSubview"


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

    new-instance v0, LiN1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;->Companion:LiN1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v0, Ln9;

    const/16 v1, 0x14

    invoke-direct {v0, p0, v1}, Ln9;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;->delegate:LUn2;

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;->createViewInstance(LS92;)LhN1;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)LhN1;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LhN1;

    .line 3
    invoke-direct {v0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    .line 4
    sget-object p1, LgN1;->a:LgN1;

    iput-object p1, v0, LhN1;->i:LgN1;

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

    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;->delegate:LUn2;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNSScreenStackHeaderSubview"

    return-object v0
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public bridge synthetic setHidesSharedBackground(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LhN1;

    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;->setHidesSharedBackground(LhN1;Z)V

    return-void
.end method

.method public setHidesSharedBackground(LhN1;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "hidesSharedBackground"
    .end annotation

    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    const-string p1, "[RNScreens]"

    const-string p2, "hidesSharedBackground prop is not available on Android"

    invoke-static {p1, p2}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public bridge synthetic setSynchronousShadowStateUpdatesEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LhN1;

    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;->setSynchronousShadowStateUpdatesEnabled(LhN1;Z)V

    return-void
.end method

.method public setSynchronousShadowStateUpdatesEnabled(LhN1;Z)V
    .locals 0

    .line 2
    return-void
.end method

.method public bridge synthetic setType(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LhN1;

    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;->setType(LhN1;Ljava/lang/String;)V

    return-void
.end method

.method public setType(LhN1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "type"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v0, "searchBar"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    sget-object p2, LgN1;->e:LgN1;

    goto :goto_0

    .line 4
    :sswitch_1
    const-string v0, "right"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    sget-object p2, LgN1;->c:LgN1;

    goto :goto_0

    .line 6
    :sswitch_2
    const-string v0, "left"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    sget-object p2, LgN1;->a:LgN1;

    goto :goto_0

    .line 8
    :sswitch_3
    const-string v0, "back"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 9
    sget-object p2, LgN1;->d:LgN1;

    goto :goto_0

    .line 10
    :sswitch_4
    const-string v0, "center"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 11
    sget-object p2, LgN1;->b:LgN1;

    .line 12
    :goto_0
    invoke-virtual {p1, p2}, LhN1;->setType(LgN1;)V

    return-void

    .line 13
    :cond_0
    :goto_1
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v0, "Unknown type "

    .line 14
    invoke-static {v0, p2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 15
    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x514d33ab -> :sswitch_4
        0x2e04e7 -> :sswitch_3
        0x32a007 -> :sswitch_2
        0x677c21c -> :sswitch_1
        0x69fcdd4b -> :sswitch_0
    .end sparse-switch
.end method

.method public bridge synthetic updateState(Landroid/view/View;LiC1;Lt02;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LhN1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;->updateState(LhN1;LiC1;Lt02;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public updateState(LhN1;LiC1;Lt02;)Ljava/lang/Object;
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p3}, Lx50;->setStateWrapper(Lt02;)V

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/ViewManager;->updateState(Landroid/view/View;LiC1;Lt02;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
