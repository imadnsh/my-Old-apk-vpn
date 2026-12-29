.class public final Lcom/facebook/react/views/switchview/ReactSwitchManager;
.super Lcom/facebook/react/uimanager/BaseViewManager;
.source "SourceFile"

# interfaces
.implements LRa;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/BaseViewManager<",
        "LoC1;",
        "LrC1;",
        ">;",
        "LRa;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0015\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0008\u0008\u0000\u0018\u0000 I2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0004:\u0001JB\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0014\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0008\u0008\u0001\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\u001e\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008 \u0010\u001cJ\u001f\u0010\"\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\"\u0010\u001cJ!\u0010$\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0008\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017\u00a2\u0006\u0004\u0008$\u0010%J!\u0010&\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0008\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017\u00a2\u0006\u0004\u0008&\u0010%J!\u0010\'\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0008\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017\u00a2\u0006\u0004\u0008\'\u0010%J!\u0010(\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0008\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017\u00a2\u0006\u0004\u0008(\u0010%J!\u0010)\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0008\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017\u00a2\u0006\u0004\u0008)\u0010%J\u001f\u0010*\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008*\u0010\u001cJ\u001f\u0010,\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008,\u0010-J\u001f\u00101\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00022\u0006\u00100\u001a\u00020/H\u0016\u00a2\u0006\u0004\u00081\u00102J\u0015\u00104\u001a\u0008\u0012\u0004\u0012\u00020\u000203H\u0014\u00a2\u0006\u0004\u00084\u00105J_\u0010D\u001a\u00020C2\u0006\u0010\u0010\u001a\u0002062\u0008\u00108\u001a\u0004\u0018\u0001072\u0008\u00109\u001a\u0004\u0018\u0001072\u0008\u0010:\u001a\u0004\u0018\u0001072\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020;2\u0006\u0010@\u001a\u00020=2\u0008\u0010B\u001a\u0004\u0018\u00010AH\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u001f\u0010F\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008F\u0010\u001cR\u001a\u0010G\u001a\u0008\u0012\u0004\u0012\u00020\u0002038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010H\u00a8\u0006K"
    }
    d2 = {
        "Lcom/facebook/react/views/switchview/ReactSwitchManager;",
        "Lcom/facebook/react/uimanager/BaseViewManager;",
        "LoC1;",
        "LrC1;",
        "LRa;",
        "<init>",
        "()V",
        "",
        "getName",
        "()Ljava/lang/String;",
        "createShadowNodeInstance",
        "()LrC1;",
        "Ljava/lang/Class;",
        "getShadowNodeClass",
        "()Ljava/lang/Class;",
        "LS92;",
        "context",
        "createViewInstance",
        "(LS92;)LoC1;",
        "view",
        "",
        "backgroundColor",
        "LTi2;",
        "setBackgroundColor",
        "(LoC1;I)V",
        "",
        "disabled",
        "setDisabled",
        "(LoC1;Z)V",
        "enabled",
        "setEnabled",
        "on",
        "setOn",
        "value",
        "setValue",
        "color",
        "setThumbTintColor",
        "(LoC1;Ljava/lang/Integer;)V",
        "setThumbColor",
        "setTrackColorForFalse",
        "setTrackColorForTrue",
        "setTrackTintColor",
        "setNativeValue",
        "reactContext",
        "addEventEmitters",
        "(LS92;LoC1;)V",
        "root",
        "",
        "extraData",
        "updateExtraData",
        "(LoC1;Ljava/lang/Object;)V",
        "LUn2;",
        "getDelegate",
        "()LUn2;",
        "Landroid/content/Context;",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "localData",
        "props",
        "state",
        "",
        "width",
        "Lbw2;",
        "widthMode",
        "height",
        "heightMode",
        "",
        "attachmentsPositions",
        "",
        "measure",
        "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLbw2;FLbw2;[F)J",
        "setValueInternal",
        "delegate",
        "LUn2;",
        "Companion",
        "qC1",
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


# static fields
.field public static final Companion:LqC1;

.field private static final ON_CHECKED_CHANGE_LISTENER:Landroid/widget/CompoundButton$OnCheckedChangeListener;

.field public static final REACT_CLASS:Ljava/lang/String; = "AndroidSwitch"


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

    new-instance v0, LqC1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/facebook/react/views/switchview/ReactSwitchManager;->Companion:LqC1;

    new-instance v0, LpC1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/facebook/react/views/switchview/ReactSwitchManager;->ON_CHECKED_CHANGE_LISTENER:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/facebook/react/uimanager/BaseViewManager;-><init>()V

    new-instance v0, Ln9;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, Ln9;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/facebook/react/views/switchview/ReactSwitchManager;->delegate:LUn2;

    return-void
.end method

.method private static final ON_CHECKED_CHANGE_LISTENER$lambda$2(Landroid/widget/CompoundButton;Z)V
    .locals 4

    const-string v0, "buttonView"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-static {v0, p0}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v2, LKd1;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v0

    const/4 v3, 0x1

    invoke-direct {v2, v0, p0, v3, p1}, LKd1;-><init>(IIIZ)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method

.method public static synthetic a(Landroid/widget/CompoundButton;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->ON_CHECKED_CHANGE_LISTENER$lambda$2(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method private final setValueInternal(LoC1;Z)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    invoke-virtual {p1, p2}, LoC1;->setOn(Z)V

    sget-object p2, Lcom/facebook/react/views/switchview/ReactSwitchManager;->ON_CHECKED_CHANGE_LISTENER:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    invoke-virtual {p1, p2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic addEventEmitters(LS92;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p2, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->addEventEmitters(LS92;LoC1;)V

    return-void
.end method

.method public addEventEmitters(LS92;LoC1;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "view"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object p1, Lcom/facebook/react/views/switchview/ReactSwitchManager;->ON_CHECKED_CHANGE_LISTENER:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    invoke-virtual {p2, p1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    return-void
.end method

.method public bridge synthetic createShadowNodeInstance()LeC1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->createShadowNodeInstance()LrC1;

    move-result-object v0

    return-object v0
.end method

.method public createShadowNodeInstance()LrC1;
    .locals 1

    .line 2
    new-instance v0, LrC1;

    .line 3
    invoke-direct {v0}, LYJ0;-><init>()V

    .line 4
    invoke-virtual {v0, v0}, LfC1;->D(Law2;)V

    return-object v0
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->createViewInstance(LS92;)LoC1;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)LoC1;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LoC1;

    invoke-direct {v0, p1}, LoC1;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lm42;->setShowText(Z)V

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

    iget-object v0, p0, Lcom/facebook/react/views/switchview/ReactSwitchManager;->delegate:LUn2;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "AndroidSwitch"

    return-object v0
.end method

.method public getShadowNodeClass()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "LrC1;",
            ">;"
        }
    .end annotation

    const-class v0, LrC1;

    return-object v0
.end method

.method public measure(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLbw2;FLbw2;[F)J
    .locals 0

    const-string p2, "context"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "widthMode"

    invoke-static {p6, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "heightMode"

    invoke-static {p8, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, LoC1;

    invoke-direct {p2, p1}, LoC1;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    invoke-virtual {p2, p1}, Lm42;->setShowText(Z)V

    invoke-static {p1, p1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    invoke-virtual {p2, p1, p1}, Landroid/view/View;->measure(II)V

    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    move-result p1

    int-to-float p1, p1

    invoke-static {p1}, Lth0;->W(F)F

    move-result p1

    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    move-result p2

    int-to-float p2, p2

    invoke-static {p2}, Lth0;->W(F)F

    move-result p2

    invoke-static {p1, p2}, Lhp2;->b(FF)J

    move-result-wide p1

    return-wide p1
.end method

.method public bridge synthetic setBackgroundColor(Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setBackgroundColor(LoC1;I)V

    return-void
.end method

.method public setBackgroundColor(LoC1;I)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p2}, LoC1;->setBackgroundColor(I)V

    return-void
.end method

.method public bridge synthetic setDisabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setDisabled(LoC1;Z)V

    return-void
.end method

.method public setDisabled(LoC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "disabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    xor-int/lit8 p2, p2, 0x1

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setEnabled(LoC1;Z)V

    return-void
.end method

.method public setEnabled(LoC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "enabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setNativeValue(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setNativeValue(LoC1;Z)V

    return-void
.end method

.method public setNativeValue(LoC1;Z)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setValueInternal(LoC1;Z)V

    return-void
.end method

.method public bridge synthetic setOn(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setOn(LoC1;Z)V

    return-void
.end method

.method public setOn(LoC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "on"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setValueInternal(LoC1;Z)V

    return-void
.end method

.method public bridge synthetic setThumbColor(Landroid/view/View;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setThumbColor(LoC1;Ljava/lang/Integer;)V

    return-void
.end method

.method public setThumbColor(LoC1;Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        name = "thumbColor"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p2}, LoC1;->setThumbColor(Ljava/lang/Integer;)V

    return-void
.end method

.method public bridge synthetic setThumbTintColor(Landroid/view/View;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setThumbTintColor(LoC1;Ljava/lang/Integer;)V

    return-void
.end method

.method public setThumbTintColor(LoC1;Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        name = "thumbTintColor"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setThumbColor(LoC1;Ljava/lang/Integer;)V

    return-void
.end method

.method public bridge synthetic setTrackColorForFalse(Landroid/view/View;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setTrackColorForFalse(LoC1;Ljava/lang/Integer;)V

    return-void
.end method

.method public setTrackColorForFalse(LoC1;Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        name = "trackColorForFalse"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p2}, LoC1;->setTrackColorForFalse(Ljava/lang/Integer;)V

    return-void
.end method

.method public bridge synthetic setTrackColorForTrue(Landroid/view/View;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setTrackColorForTrue(LoC1;Ljava/lang/Integer;)V

    return-void
.end method

.method public setTrackColorForTrue(LoC1;Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        name = "trackColorForTrue"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p2}, LoC1;->setTrackColorForTrue(Ljava/lang/Integer;)V

    return-void
.end method

.method public bridge synthetic setTrackTintColor(Landroid/view/View;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setTrackTintColor(LoC1;Ljava/lang/Integer;)V

    return-void
.end method

.method public setTrackTintColor(LoC1;Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        name = "trackTintColor"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p2}, LoC1;->setTrackColor(Ljava/lang/Integer;)V

    return-void
.end method

.method public bridge synthetic setValue(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setValue(LoC1;Z)V

    return-void
.end method

.method public setValue(LoC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "value"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->setValueInternal(LoC1;Z)V

    return-void
.end method

.method public bridge synthetic updateExtraData(Landroid/view/View;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p1, LoC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/switchview/ReactSwitchManager;->updateExtraData(LoC1;Ljava/lang/Object;)V

    return-void
.end method

.method public updateExtraData(LoC1;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "root"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "extraData"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
