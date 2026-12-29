.class public Lcom/facebook/react/views/view/ReactViewManager;
.super Lcom/facebook/react/views/view/ReactClippingViewManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/views/view/ReactClippingViewManager<",
        "LTC1;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\"\n\u0002\u0010%\n\u0002\u0008\u0010\u0008\u0017\u0018\u0000 c2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001dB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J!\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u0008\u0016\u0010\u0010J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0017\u00a2\u0006\u0004\u0008\u0018\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\u001e\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008\u001f\u0010\u001cJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017\u00a2\u0006\u0004\u0008 \u0010\u001cJ\'\u0010$\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\"H\u0017\u00a2\u0006\u0004\u0008$\u0010%J\'\u0010$\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020&H\u0017\u00a2\u0006\u0004\u0008$\u0010(J!\u0010+\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010*\u001a\u0004\u0018\u00010)H\u0017\u00a2\u0006\u0004\u0008+\u0010,J\u001f\u0010.\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\"H\u0017\u00a2\u0006\u0004\u0008.\u0010/J!\u00101\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u00100\u001a\u0004\u0018\u00010)H\u0017\u00a2\u0006\u0004\u00081\u0010,J!\u00104\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u00103\u001a\u0004\u0018\u000102H\u0017\u00a2\u0006\u0004\u00084\u00105J!\u00107\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u00106\u001a\u0004\u0018\u000102H\u0017\u00a2\u0006\u0004\u00087\u00105J\u001f\u00109\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u00108\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u00089\u0010\u0010J\'\u0010;\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\u0006\u0010:\u001a\u00020&H\u0017\u00a2\u0006\u0004\u0008;\u0010(J)\u0010=\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\u0008\u0010<\u001a\u0004\u0018\u00010\u0019H\u0017\u00a2\u0006\u0004\u0008=\u0010>J\u001f\u0010@\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u0008@\u0010\u0010J\u001f\u0010B\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u0008B\u0010\u0010J\u001f\u0010D\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u0008D\u0010\u0010J!\u0010F\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010E\u001a\u0004\u0018\u00010)H\u0017\u00a2\u0006\u0004\u0008F\u0010,J\u001f\u0010H\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010G\u001a\u00020)H\u0017\u00a2\u0006\u0004\u0008H\u0010,J\u001f\u0010J\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010I\u001a\u00020&H\u0016\u00a2\u0006\u0004\u0008J\u0010KJ+\u0010N\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0008\u0010L\u001a\u0004\u0018\u00010\u00112\u0008\u0010M\u001a\u0004\u0018\u00010\u0011H\u0014\u00a2\u0006\u0004\u0008N\u0010OJ\u000f\u0010P\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008P\u0010QJ\u0017\u0010S\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008S\u0010TJ\u001b\u0010V\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00190UH\u0016\u00a2\u0006\u0004\u0008V\u0010WJ)\u0010[\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020\u00192\u0008\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0017\u00a2\u0006\u0004\u0008[\u0010\\J)\u0010[\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020)2\u0008\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0016\u00a2\u0006\u0004\u0008[\u0010]J\u001b\u0010_\u001a\u00020\u0019*\u0002022\u0006\u0010^\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008_\u0010`J!\u0010a\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00022\u0008\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0002\u00a2\u0006\u0004\u0008a\u0010\u0014J!\u0010b\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00022\u0008\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0002\u00a2\u0006\u0004\u0008b\u0010\u0014\u00a8\u0006e"
    }
    d2 = {
        "Lcom/facebook/react/views/view/ReactViewManager;",
        "Lcom/facebook/react/views/view/ReactClippingViewManager;",
        "LTC1;",
        "<init>",
        "()V",
        "LS92;",
        "reactContext",
        "view",
        "prepareToRecycleView",
        "(LS92;LTC1;)LTC1;",
        "LTi2;",
        "onDropViewInstance",
        "(LTC1;)V",
        "",
        "accessible",
        "setAccessible",
        "(LTC1;Z)V",
        "Lcom/facebook/react/bridge/ReadableArray;",
        "nativeIds",
        "setAccessibilityOrder",
        "(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V",
        "hasTVPreferredFocus",
        "setTVPreferredFocus",
        "backgroundImage",
        "setBackgroundImage",
        "",
        "viewId",
        "nextFocusDown",
        "(LTC1;I)V",
        "nextFocusForward",
        "nextFocusLeft",
        "nextFocusRight",
        "nextFocusUp",
        "index",
        "Lcom/facebook/react/bridge/Dynamic;",
        "rawBorderRadius",
        "setBorderRadius",
        "(LTC1;ILcom/facebook/react/bridge/Dynamic;)V",
        "",
        "borderRadius",
        "(LTC1;IF)V",
        "",
        "borderStyle",
        "setBorderStyle",
        "(LTC1;Ljava/lang/String;)V",
        "hitSlop",
        "setHitSlop",
        "(LTC1;Lcom/facebook/react/bridge/Dynamic;)V",
        "pointerEventsStr",
        "setPointerEvents",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "background",
        "setNativeBackground",
        "(LTC1;Lcom/facebook/react/bridge/ReadableMap;)V",
        "foreground",
        "setNativeForeground",
        "needsOffscreenAlphaCompositing",
        "setNeedsOffscreenAlphaCompositing",
        "width",
        "setBorderWidth",
        "color",
        "setBorderColor",
        "(LTC1;ILjava/lang/Integer;)V",
        "collapsable",
        "setCollapsable",
        "collapsableChildren",
        "setCollapsableChildren",
        "focusable",
        "setFocusable",
        "overflow",
        "setOverflow",
        "backfaceVisibility",
        "setBackfaceVisibility",
        "opacity",
        "setOpacity",
        "(LTC1;F)V",
        "transforms",
        "transformOrigin",
        "setTransformProperty",
        "(LTC1;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V",
        "getName",
        "()Ljava/lang/String;",
        "context",
        "createViewInstance",
        "(LS92;)LTC1;",
        "",
        "getCommandsMap",
        "()Ljava/util/Map;",
        "root",
        "commandId",
        "args",
        "receiveCommand",
        "(LTC1;ILcom/facebook/react/bridge/ReadableArray;)V",
        "(LTC1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V",
        "key",
        "px",
        "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I",
        "handleSetPressed",
        "handleHotspotUpdate",
        "Companion",
        "UC1",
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
    name = "RCTView"
.end annotation


# static fields
.field private static final CMD_HOTSPOT_UPDATE:I = 0x1

.field private static final CMD_SET_PRESSED:I = 0x2

.field public static final Companion:LUC1;

.field private static final HOTSPOT_UPDATE_KEY:Ljava/lang/String; = "hotspotUpdate"

.field public static final REACT_CLASS:Ljava/lang/String; = "RCTView"

.field private static final SPACING_TYPES:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LUC1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/facebook/react/views/view/ReactViewManager;->Companion:LUC1;

    const/16 v0, 0xa

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/facebook/react/views/view/ReactViewManager;->SPACING_TYPES:[I

    return-void

    nop

    :array_0
    .array-data 4
        0x8
        0x0
        0x2
        0x1
        0x3
        0x4
        0x5
        0x9
        0xa
        0xb
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/facebook/react/views/view/ReactClippingViewManager;-><init>()V

    sget-object v0, LZI;->f:LIA1;

    check-cast v0, LJA1;

    invoke-virtual {v0}, LJA1;->enableViewRecyclingForView()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/ViewManager;->setupViewRecycling()V

    :cond_0
    return-void
.end method

.method public static synthetic a(LTC1;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/facebook/react/views/view/ReactViewManager;->setFocusable$lambda$2(LTC1;Landroid/view/View;)V

    return-void
.end method

.method private final handleHotspotUpdate(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 3

    if-eqz p2, :cond_0

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    const/4 v1, 0x1

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v1

    double-to-float p2, v1

    invoke-static {p2}, Lth0;->X(F)F

    move-result p2

    invoke-virtual {p1, v0, p2}, Landroid/view/View;->drawableHotspotChanged(FF)V

    return-void

    :cond_0
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string p2, "Illegal number of arguments for \'updateHotspot\' command"

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final handleSetPressed(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 2

    if-eqz p2, :cond_0

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/View;->setPressed(Z)V

    return-void

    :cond_0
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string p2, "Illegal number of arguments for \'setPressed\' command"

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final px(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I
    .locals 1

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide p1

    double-to-float p1, p1

    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    float-to-int p1, p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private static final setFocusable$lambda$2(LTC1;Landroid/view/View;)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-static {p1, v0}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance v0, Lr52;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    const/16 v2, 0x1a

    invoke-direct {v0, v1, p0, v2}, Lr52;-><init>(III)V

    invoke-interface {p1, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public createViewInstance(LS92;)LTC1;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LTC1;

    invoke-direct {v0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/views/view/ReactViewManager;->createViewInstance(LS92;)LTC1;

    move-result-object p1

    return-object p1
.end method

.method public getCommandsMap()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "hotspotUpdate"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v2, Lkotlin/Pair;

    const-string v3, "setPressed"

    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v2}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v0

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RCTView"

    return-object v0
.end method

.method public nextFocusDown(LTC1;I)V
    .locals 1
    .annotation runtime LwB1;
        defaultInt = -0x1
        name = "nextFocusDown"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setNextFocusDownId(I)V

    return-void
.end method

.method public nextFocusForward(LTC1;I)V
    .locals 1
    .annotation runtime LwB1;
        defaultInt = -0x1
        name = "nextFocusForward"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setNextFocusForwardId(I)V

    return-void
.end method

.method public nextFocusLeft(LTC1;I)V
    .locals 1
    .annotation runtime LwB1;
        defaultInt = -0x1
        name = "nextFocusLeft"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setNextFocusLeftId(I)V

    return-void
.end method

.method public nextFocusRight(LTC1;I)V
    .locals 1
    .annotation runtime LwB1;
        defaultInt = -0x1
        name = "nextFocusRight"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setNextFocusRightId(I)V

    return-void
.end method

.method public nextFocusUp(LTC1;I)V
    .locals 1
    .annotation runtime LwB1;
        defaultInt = -0x1
        name = "nextFocusUp"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setNextFocusUpId(I)V

    return-void
.end method

.method public onDropViewInstance(LTC1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onDropViewInstance(Landroid/view/View;)V

    .line 3
    invoke-virtual {p1}, LTC1;->cleanUpAxOrderListener()V

    return-void
.end method

.method public bridge synthetic onDropViewInstance(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1}, Lcom/facebook/react/views/view/ReactViewManager;->onDropViewInstance(LTC1;)V

    return-void
.end method

.method public prepareToRecycleView(LS92;LTC1;)LTC1;
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p2, v0}, LTC1;->setRemoveClippedSubviews(Z)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/facebook/react/uimanager/BaseViewManager;->prepareToRecycleView(LS92;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    check-cast p1, LTC1;

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {p1}, LTC1;->recycleView$ReactAndroid_release()V

    :cond_0
    return-object p1
.end method

.method public bridge synthetic prepareToRecycleView(LS92;Landroid/view/View;)Landroid/view/View;
    .locals 0

    .line 1
    check-cast p2, LTC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/view/ReactViewManager;->prepareToRecycleView(LS92;LTC1;)LTC1;

    move-result-object p1

    return-object p1
.end method

.method public receiveCommand(LTC1;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .annotation runtime LlR;
    .end annotation

    const-string v0, "root"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    if-eq p2, v0, :cond_1

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-direct {p0, p1, p3}, Lcom/facebook/react/views/view/ReactViewManager;->handleSetPressed(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    .line 4
    :cond_1
    invoke-direct {p0, p1, p3}, Lcom/facebook/react/views/view/ReactViewManager;->handleHotspotUpdate(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public receiveCommand(LTC1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    const-string v0, "root"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "commandId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "hotspotUpdate"

    .line 6
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0, p1, p3}, Lcom/facebook/react/views/view/ReactViewManager;->handleHotspotUpdate(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    .line 8
    :cond_0
    const-string v0, "setPressed"

    .line 9
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    .line 10
    invoke-direct {p0, p1, p3}, Lcom/facebook/react/views/view/ReactViewManager;->handleSetPressed(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/view/ReactViewManager;->receiveCommand(LTC1;ILcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/view/ReactViewManager;->receiveCommand(LTC1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setAccessibilityOrder(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 5
    .annotation runtime LwB1;
        name = "experimental_accessibilityOrder"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LZI;->f:LIA1;

    check-cast v0, LJA1;

    invoke-virtual {v0}, LJA1;->enableAccessibilityOrder()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    const-string v4, "getChildAt(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, LwN;->u(Landroid/view/View;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    if-nez p2, :cond_2

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LTC1;->setAxOrderList(Ljava/util/List;)V

    return-void

    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    :goto_1
    if-ge v1, v2, :cond_4

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    invoke-virtual {p1, v0}, LTC1;->setAxOrderList(Ljava/util/List;)V

    return-void
.end method

.method public setAccessible(LTC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "accessible"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    return-void
.end method

.method public setBackfaceVisibility(LTC1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "backfaceVisibility"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "backfaceVisibility"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LTC1;->setBackfaceVisibility(Ljava/lang/String;)V

    return-void
.end method

.method public setBackgroundImage(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 25
    .annotation runtime LwB1;
        customType = "BackgroundImage"
        name = "experimental_backgroundImage"
    .end annotation

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    const-string v2, "view"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lbp2;->b(Landroid/view/View;)I

    move-result v2

    const/4 v3, 0x2

    if-ne v2, v3, :cond_2f

    if-eqz v1, :cond_2e

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v4

    if-lez v4, :cond_2e

    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v5

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v5, :cond_2d

    invoke-interface {v1, v7}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v8

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v9

    const-string v10, "getContext(...)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v8, :cond_0

    :goto_1
    const/4 v3, 0x0

    goto/16 :goto_20

    :cond_0
    const-string v10, "type"

    invoke-interface {v8, v10}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_10

    invoke-interface {v8, v10}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v11

    sget-object v12, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-eq v11, v12, :cond_1

    goto/16 :goto_b

    :cond_1
    invoke-interface {v8, v10}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "linear-gradient"

    invoke-static {v11, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    const-string v13, "position"

    const-string v14, "color"

    const-string v15, "colorStops"

    if-eqz v12, :cond_11

    const-string v11, "direction"

    invoke-interface {v8, v11}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_2

    move-object v12, v8

    goto :goto_2

    :cond_2
    const/4 v12, 0x0

    :goto_2
    if-eqz v12, :cond_7

    invoke-interface {v12, v11}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v11

    if-nez v11, :cond_3

    goto/16 :goto_b

    :cond_3
    invoke-interface {v11, v10}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v12, "angle"

    invoke-static {v10, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    const-string v6, "value"

    if-eqz v12, :cond_4

    invoke-interface {v11, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v10

    new-instance v6, LuO0;

    invoke-direct {v6, v10, v11}, LuO0;-><init>(D)V

    goto :goto_5

    :cond_4
    const-string v12, "keyword"

    invoke-static {v10, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7

    sget-object v10, LwO0;->b:LW81;

    invoke-interface {v11, v6}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LwO0;->values()[LwO0;

    move-result-object v10

    array-length v11, v10

    const/4 v12, 0x0

    :goto_3
    if-ge v12, v11, :cond_6

    aget-object v2, v10, v12

    iget-object v3, v2, LwO0;->a:Ljava/lang/String;

    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    goto :goto_4

    :cond_5
    add-int/lit8 v12, v12, 0x1

    const/4 v3, 0x2

    goto :goto_3

    :cond_6
    const/4 v2, 0x0

    :goto_4
    if-eqz v2, :cond_7

    new-instance v3, LvO0;

    invoke-direct {v3, v2}, LvO0;-><init>(LwO0;)V

    move-object v6, v3

    goto :goto_5

    :cond_7
    const/4 v6, 0x0

    :goto_5
    invoke-interface {v8, v15}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_8

    goto :goto_6

    :cond_8
    const/4 v8, 0x0

    :goto_6
    if-eqz v8, :cond_e

    invoke-interface {v8, v15}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v2

    if-nez v2, :cond_9

    goto :goto_b

    :cond_9
    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v8

    invoke-direct {v3, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v8

    const/4 v10, 0x0

    :goto_7
    if-ge v10, v8, :cond_f

    invoke-interface {v2, v10}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v11

    if-nez v11, :cond_a

    goto :goto_a

    :cond_a
    invoke-interface {v11, v14}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_d

    invoke-interface {v11, v14}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_b

    goto :goto_8

    :cond_b
    invoke-interface {v11, v14}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v12

    sget-object v15, Lcom/facebook/react/bridge/ReadableType;->Map:Lcom/facebook/react/bridge/ReadableType;

    if-ne v12, v15, :cond_c

    invoke-interface {v11, v14}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v12

    invoke-static {v12, v9}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v12

    goto :goto_9

    :cond_c
    invoke-interface {v11, v14}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    goto :goto_9

    :cond_d
    :goto_8
    const/4 v12, 0x0

    :goto_9
    invoke-interface {v11, v13}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v11

    invoke-static {v11}, LZI;->O(Lcom/facebook/react/bridge/Dynamic;)LhN0;

    move-result-object v11

    new-instance v15, LRz;

    invoke-direct {v15, v12, v11}, LRz;-><init>(Ljava/lang/Integer;LhN0;)V

    invoke-virtual {v3, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_a
    add-int/lit8 v10, v10, 0x1

    goto :goto_7

    :cond_e
    const/4 v3, 0x0

    :cond_f
    if-eqz v6, :cond_10

    if-eqz v3, :cond_10

    new-instance v2, LQz0;

    invoke-direct {v2, v6, v3}, LQz0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :cond_10
    :goto_b
    const/4 v2, 0x0

    goto/16 :goto_1f

    :cond_11
    const-string v2, "radial-gradient"

    invoke-static {v11, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    const-string v2, "shape"

    invoke-interface {v8, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_12

    move-object v3, v8

    goto :goto_c

    :cond_12
    const/4 v3, 0x0

    :goto_c
    if-eqz v3, :cond_15

    invoke-interface {v3, v2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_14

    sget-object v3, LZx1;->a:Lxh1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "circle"

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_13

    sget-object v2, LZx1;->b:LZx1;

    goto :goto_d

    :cond_13
    const-string v3, "ellipse"

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_14

    sget-object v2, LZx1;->c:LZx1;

    goto :goto_d

    :cond_14
    const/4 v2, 0x0

    :goto_d
    move-object/from16 v17, v2

    goto :goto_e

    :cond_15
    const/16 v17, 0x0

    :goto_e
    const-string v2, "size"

    invoke-interface {v8, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_16

    move-object v3, v8

    goto :goto_f

    :cond_16
    const/4 v3, 0x0

    :goto_f
    if-eqz v3, :cond_1d

    invoke-interface {v3, v2}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v6

    sget-object v10, LVx1;->a:[I

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v6, v10, v6

    const/4 v10, 0x1

    if-eq v6, v10, :cond_1a

    const/4 v10, 0x2

    if-eq v6, v10, :cond_18

    :cond_17
    const/4 v6, 0x0

    goto :goto_13

    :cond_18
    invoke-interface {v3, v2}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v2

    if-eqz v2, :cond_17

    const-string v3, "x"

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v6

    const-string/jumbo v11, "y"

    if-eqz v6, :cond_19

    invoke-interface {v2, v11}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_19

    goto :goto_10

    :cond_19
    const/4 v2, 0x0

    :goto_10
    if-eqz v2, :cond_17

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v3

    invoke-static {v3}, LZI;->O(Lcom/facebook/react/bridge/Dynamic;)LhN0;

    move-result-object v3

    invoke-interface {v2, v11}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v2

    invoke-static {v2}, LZI;->O(Lcom/facebook/react/bridge/Dynamic;)LhN0;

    move-result-object v2

    if-eqz v3, :cond_17

    if-eqz v2, :cond_17

    new-instance v6, LWx1;

    invoke-direct {v6, v3, v2}, LWx1;-><init>(LhN0;LhN0;)V

    goto :goto_13

    :cond_1a
    const/4 v10, 0x2

    sget-object v6, LYx1;->b:Lwg1;

    invoke-interface {v3, v2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LYx1;->values()[LYx1;

    move-result-object v3

    array-length v6, v3

    const/4 v11, 0x0

    :goto_11
    if-ge v11, v6, :cond_1c

    aget-object v12, v3, v11

    iget-object v10, v12, LYx1;->a:Ljava/lang/String;

    invoke-virtual {v10, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1b

    goto :goto_12

    :cond_1b
    add-int/lit8 v11, v11, 0x1

    const/4 v10, 0x2

    goto :goto_11

    :cond_1c
    const/4 v12, 0x0

    :goto_12
    if-eqz v12, :cond_17

    new-instance v2, LXx1;

    invoke-direct {v2, v12}, LXx1;-><init>(LYx1;)V

    move-object v6, v2

    :goto_13
    move-object/from16 v18, v6

    goto :goto_14

    :cond_1d
    const/16 v18, 0x0

    :goto_14
    invoke-interface {v8, v13}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1e

    move-object v2, v8

    goto :goto_15

    :cond_1e
    const/4 v2, 0x0

    :goto_15
    if-eqz v2, :cond_22

    invoke-interface {v2, v13}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v2

    if-nez v2, :cond_1f

    goto/16 :goto_b

    :cond_1f
    const-string v3, "top"

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_20

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v3

    invoke-static {v3}, LZI;->O(Lcom/facebook/react/bridge/Dynamic;)LhN0;

    move-result-object v3

    move-object/from16 v20, v3

    const/16 v23, 0x0

    goto :goto_16

    :cond_20
    const-string v3, "bottom"

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_10

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v3

    invoke-static {v3}, LZI;->O(Lcom/facebook/react/bridge/Dynamic;)LhN0;

    move-result-object v3

    move-object/from16 v23, v3

    const/16 v20, 0x0

    :goto_16
    const-string v3, "left"

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_21

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v2

    invoke-static {v2}, LZI;->O(Lcom/facebook/react/bridge/Dynamic;)LhN0;

    move-result-object v2

    move-object/from16 v21, v2

    const/16 v22, 0x0

    goto :goto_17

    :cond_21
    const-string v3, "right"

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_10

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v2

    invoke-static {v2}, LZI;->O(Lcom/facebook/react/bridge/Dynamic;)LhN0;

    move-result-object v2

    move-object/from16 v22, v2

    const/16 v21, 0x0

    :goto_17
    new-instance v19, LTs;

    const/16 v24, 0x19

    invoke-direct/range {v19 .. v24}, LTs;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    goto :goto_18

    :cond_22
    const/16 v19, 0x0

    :goto_18
    invoke-interface {v8, v15}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_23

    goto :goto_19

    :cond_23
    const/4 v8, 0x0

    :goto_19
    if-eqz v8, :cond_2a

    invoke-interface {v8, v15}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v2

    if-nez v2, :cond_24

    goto/16 :goto_b

    :cond_24
    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v6

    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v6

    const/4 v8, 0x0

    :goto_1a
    if-ge v8, v6, :cond_29

    invoke-interface {v2, v8}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v10

    if-nez v10, :cond_25

    goto :goto_1d

    :cond_25
    invoke-interface {v10, v14}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_28

    invoke-interface {v10, v14}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_26

    goto :goto_1b

    :cond_26
    invoke-interface {v10, v14}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v11

    sget-object v12, Lcom/facebook/react/bridge/ReadableType;->Map:Lcom/facebook/react/bridge/ReadableType;

    if-ne v11, v12, :cond_27

    invoke-interface {v10, v14}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v11

    invoke-static {v11, v9}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v11

    goto :goto_1c

    :cond_27
    invoke-interface {v10, v14}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v11

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    goto :goto_1c

    :cond_28
    :goto_1b
    const/4 v11, 0x0

    :goto_1c
    invoke-interface {v10, v13}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    move-result-object v10

    invoke-static {v10}, LZI;->O(Lcom/facebook/react/bridge/Dynamic;)LhN0;

    move-result-object v10

    new-instance v12, LRz;

    invoke-direct {v12, v11, v10}, LRz;-><init>(Ljava/lang/Integer;LhN0;)V

    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1d
    add-int/lit8 v8, v8, 0x1

    goto :goto_1a

    :cond_29
    move-object/from16 v20, v3

    goto :goto_1e

    :cond_2a
    const/16 v20, 0x0

    :goto_1e
    if-eqz v17, :cond_10

    if-eqz v18, :cond_10

    if-eqz v19, :cond_10

    if-eqz v20, :cond_10

    new-instance v16, LTs;

    const/16 v21, 0x1a

    invoke-direct/range {v16 .. v21}, LTs;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object/from16 v2, v16

    :goto_1f
    if-nez v2, :cond_2b

    goto/16 :goto_1

    :cond_2b
    new-instance v3, Lxl;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v2, v3, Lxl;->a:Lfi0;

    :goto_20
    if-eqz v3, :cond_2c

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2c
    add-int/lit8 v7, v7, 0x1

    const/4 v3, 0x2

    goto/16 :goto_0

    :cond_2d
    invoke-static {v0, v4}, LGa2;->i0(LTC1;Ljava/util/ArrayList;)V

    return-void

    :cond_2e
    const/4 v1, 0x0

    invoke-static {v0, v1}, LGa2;->i0(LTC1;Ljava/util/ArrayList;)V

    :cond_2f
    return-void
.end method

.method public setBorderColor(LTC1;ILjava/lang/Integer;)V
    .locals 2
    .annotation runtime LxB1;
        customType = "Color"
        names = {
            "borderColor",
            "borderLeftColor",
            "borderRightColor",
            "borderTopColor",
            "borderBottomColor",
            "borderStartColor",
            "borderEndColor",
            "borderBlockColor",
            "borderBlockEndColor",
            "borderBlockStartColor"
        }
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LcT0;->a:LwN;

    sget-object v1, Lcom/facebook/react/views/view/ReactViewManager;->SPACING_TYPES:[I

    aget p2, v1, p2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LwN;->C(I)LcT0;

    move-result-object p2

    invoke-static {p1, p2, p3}, LGa2;->j0(Landroid/view/View;LcT0;Ljava/lang/Integer;)V

    return-void
.end method

.method public setBorderRadius(LTC1;IF)V
    .locals 1
    .annotation runtime LlR;
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lcom/facebook/react/bridge/DynamicFromObject;

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    invoke-direct {v0, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2, v0}, Lcom/facebook/react/views/view/ReactViewManager;->setBorderRadius(LTC1;ILcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public setBorderRadius(LTC1;ILcom/facebook/react/bridge/Dynamic;)V
    .locals 2
    .annotation runtime LxB1;
        names = {
            "borderRadius",
            "borderTopLeftRadius",
            "borderTopRightRadius",
            "borderBottomRightRadius",
            "borderBottomLeftRadius",
            "borderTopStartRadius",
            "borderTopEndRadius",
            "borderBottomStartRadius",
            "borderBottomEndRadius",
            "borderEndEndRadius",
            "borderEndStartRadius",
            "borderStartEndRadius",
            "borderStartStartRadius"
        }
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "rawBorderRadius"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p3}, LZI;->O(Lcom/facebook/react/bridge/Dynamic;)LhN0;

    move-result-object p3

    .line 2
    invoke-static {p1}, Lbp2;->b(Landroid/view/View;)I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    if-eqz p3, :cond_0

    .line 3
    iget-object v0, p3, LhN0;->b:LiN0;

    .line 4
    sget-object v1, LiN0;->b:LiN0;

    if-ne v0, v1, :cond_0

    const/4 p3, 0x0

    .line 5
    :cond_0
    invoke-static {}, LDp;->values()[LDp;

    move-result-object v0

    aget-object p2, v0, p2

    invoke-static {p1, p2, p3}, LGa2;->k0(Landroid/view/View;LDp;LhN0;)V

    return-void
.end method

.method public setBorderStyle(LTC1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "borderStyle"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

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

    return-void
.end method

.method public setBorderWidth(LTC1;IF)V
    .locals 1
    .annotation runtime LxB1;
        defaultFloat = NaNf
        names = {
            "borderWidth",
            "borderLeftWidth",
            "borderRightWidth",
            "borderTopWidth",
            "borderBottomWidth",
            "borderStartWidth",
            "borderEndWidth"
        }
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LcT0;->values()[LcT0;

    move-result-object v0

    aget-object p2, v0, p2

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    invoke-static {p1, p2, p3}, LGa2;->m0(Landroid/view/View;LcT0;Ljava/lang/Float;)V

    return-void
.end method

.method public setCollapsable(LTC1;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "collapsable"
    .end annotation

    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public setCollapsableChildren(LTC1;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "collapsableChildren"
    .end annotation

    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public setFocusable(LTC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "focusable"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    new-instance p2, Lpv;

    const/16 v0, 0x11

    invoke-direct {p2, p1, v0}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    return-void

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setClickable(Z)V

    return-void
.end method

.method public setHitSlop(LTC1;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 5
    .annotation runtime LwB1;
        name = "hitSlop"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hitSlop"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    sget-object v1, LVC1;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object p2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid type for \'hitSlop\' value "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "ReactNative"

    invoke-static {v0, p2}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v2}, LTC1;->setHitSlopRect(Landroid/graphics/Rect;)V

    return-void

    :cond_0
    invoke-virtual {p1, v2}, LTC1;->setHitSlopRect(Landroid/graphics/Rect;)V

    return-void

    :cond_1
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide v0

    double-to-float p2, v0

    invoke-static {p2}, Lth0;->X(F)F

    move-result p2

    float-to-int p2, p2

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0, p2, p2, p2, p2}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {p1, v0}, LTC1;->setHitSlopRect(Landroid/graphics/Rect;)V

    return-void

    :cond_2
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asMap()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p2

    if-nez p2, :cond_3

    invoke-virtual {p1, v2}, LTC1;->setHitSlopRect(Landroid/graphics/Rect;)V

    return-void

    :cond_3
    new-instance v0, Landroid/graphics/Rect;

    const-string v1, "left"

    invoke-direct {p0, p2, v1}, Lcom/facebook/react/views/view/ReactViewManager;->px(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I

    move-result v1

    const-string v2, "top"

    invoke-direct {p0, p2, v2}, Lcom/facebook/react/views/view/ReactViewManager;->px(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I

    move-result v2

    const-string v3, "right"

    invoke-direct {p0, p2, v3}, Lcom/facebook/react/views/view/ReactViewManager;->px(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I

    move-result v3

    const-string v4, "bottom"

    invoke-direct {p0, p2, v4}, Lcom/facebook/react/views/view/ReactViewManager;->px(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I

    move-result p2

    invoke-direct {v0, v1, v2, v3, p2}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {p1, v0}, LTC1;->setHitSlopRect(Landroid/graphics/Rect;)V

    return-void
.end method

.method public setNativeBackground(LTC1;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime LwB1;
        name = "nativeBackgroundAndroid"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p2}, Lkz1;->a(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-static {p1, p2}, LGa2;->o0(LTC1;Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setNativeForeground(LTC1;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime LwB1;
        name = "nativeForegroundAndroid"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p2}, Lkz1;->a(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-virtual {p1, p2}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setNeedsOffscreenAlphaCompositing(LTC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "needsOffscreenAlphaCompositing"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LTC1;->setNeedsOffscreenAlphaCompositing(Z)V

    return-void
.end method

.method public setOpacity(LTC1;F)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p2}, LTC1;->setOpacityIfPossible(F)V

    return-void
.end method

.method public bridge synthetic setOpacity(Landroid/view/View;F)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/view/ReactViewManager;->setOpacity(LTC1;F)V

    return-void
.end method

.method public setOverflow(LTC1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "overflow"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LTC1;->setOverflow(Ljava/lang/String;)V

    return-void
.end method

.method public setPointerEvents(LTC1;Ljava/lang/String;)V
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

    invoke-virtual {p1, p2}, LTC1;->setPointerEvents(LOp1;)V

    return-void
.end method

.method public setTVPreferredFocus(LTC1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "hasTVPreferredFocus"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    :cond_0
    return-void
.end method

.method public setTransformProperty(LTC1;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/BaseViewManager;->setTransformProperty(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 3
    invoke-virtual {p1}, LTC1;->setBackfaceVisibilityDependantOpacity()V

    return-void
.end method

.method public bridge synthetic setTransformProperty(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, LTC1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/view/ReactViewManager;->setTransformProperty(LTC1;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method
