.class public final Lcom/adapty/react/AdaptyReactModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u000c2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u000c2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\'\u0010!\u001a\u00020\u000c2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0007\u00a2\u0006\u0004\u0008!\u0010\"R\u0016\u0010#\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)\u00a8\u0006+"
    }
    d2 = {
        "Lcom/adapty/react/AdaptyReactModule;",
        "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;)V",
        "Lcom/adapty/utils/FileLocation$Companion;",
        "",
        "value",
        "Lcom/adapty/utils/FileLocation;",
        "extract",
        "(Lcom/adapty/utils/FileLocation$Companion;Ljava/lang/String;)Lcom/adapty/utils/FileLocation;",
        "LTi2;",
        "initialize",
        "()V",
        "getName",
        "()Ljava/lang/String;",
        "",
        "",
        "getConstants",
        "()Ljava/util/Map;",
        "eventName",
        "addListener",
        "(Ljava/lang/String;)V",
        "",
        "count",
        "removeListeners",
        "(Ljava/lang/Integer;)V",
        "methodName",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "args",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "handle",
        "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V",
        "listenerCount",
        "I",
        "Lcom/adapty/internal/crossplatform/CrossplatformHelper;",
        "crossplatformHelper$delegate",
        "Lkotlin/Lazy;",
        "getCrossplatformHelper",
        "()Lcom/adapty/internal/crossplatform/CrossplatformHelper;",
        "crossplatformHelper",
        "react-native-adapty_release"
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
.field private final crossplatformHelper$delegate:Lkotlin/Lazy;

.field private listenerCount:I


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    new-instance p1, Ly2;

    const/4 v0, 0x2

    invoke-direct {p1, v0}, Ly2;-><init>(I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/react/AdaptyReactModule;->crossplatformHelper$delegate:Lkotlin/Lazy;

    return-void
.end method

.method public static synthetic a(Lcom/adapty/react/AdaptyReactModule;)Landroid/app/Activity;
    .locals 0

    invoke-static {p0}, Lcom/adapty/react/AdaptyReactModule;->initialize$lambda$3(Lcom/adapty/react/AdaptyReactModule;)Landroid/app/Activity;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Lcom/adapty/react/AdaptyReactModule;Ljava/lang/String;)Lcom/adapty/utils/FileLocation;
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/react/AdaptyReactModule;->initialize$lambda$2(Lcom/adapty/react/AdaptyReactModule;Ljava/lang/String;)Lcom/adapty/utils/FileLocation;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Lcom/adapty/react/AdaptyReactModule;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/react/AdaptyReactModule;->initialize$lambda$1(Lcom/adapty/react/AdaptyReactModule;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private static final crossplatformHelper_delegate$lambda$0()Lcom/adapty/internal/crossplatform/CrossplatformHelper;
    .locals 1

    sget-object v0, Lcom/adapty/internal/crossplatform/CrossplatformHelper;->Companion:Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;->getShared()Lcom/adapty/internal/crossplatform/CrossplatformHelper;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic d(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/react/AdaptyReactModule;->handle$lambda$4(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic e()Lcom/adapty/internal/crossplatform/CrossplatformHelper;
    .locals 1

    invoke-static {}, Lcom/adapty/react/AdaptyReactModule;->crossplatformHelper_delegate$lambda$0()Lcom/adapty/internal/crossplatform/CrossplatformHelper;

    move-result-object v0

    return-object v0
.end method

.method private final extract(Lcom/adapty/utils/FileLocation$Companion;Ljava/lang/String;)Lcom/adapty/utils/FileLocation;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    sub-int/2addr v0, v1

    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v0

    :goto_0
    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    move-result v0

    const/16 v2, 0x72

    if-ne v0, v2, :cond_2

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v2, "getReactApplicationContext(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-static {v1, p2}, Lx12;->B0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const-string v3, "raw"

    invoke-virtual {v2, p2, v3, v1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    invoke-virtual {p1, v0, p2}, Lcom/adapty/utils/FileLocation$Companion;->fromResId(Landroid/content/Context;I)Lcom/adapty/utils/FileLocation;

    move-result-object p1

    return-object p1

    :cond_2
    :goto_1
    invoke-static {v1, p2}, Lx12;->B0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/adapty/utils/FileLocation$Companion;->fromAsset(Ljava/lang/String;)Lcom/adapty/utils/FileLocation;

    move-result-object p1

    return-object p1
.end method

.method private final getCrossplatformHelper()Lcom/adapty/internal/crossplatform/CrossplatformHelper;
    .locals 1

    iget-object v0, p0, Lcom/adapty/react/AdaptyReactModule;->crossplatformHelper$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/crossplatform/CrossplatformHelper;

    return-object v0
.end method

.method private static final handle$lambda$4(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V
    .locals 1

    const-string v0, "data"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method private static final initialize$lambda$1(Lcom/adapty/react/AdaptyReactModule;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lcom/adapty/react/AdaptyReactModule;->listenerCount:I

    if-lez v0, :cond_0

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    const-class v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {p0, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p0

    check-cast p0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-interface {p0, p1, p2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method private static final initialize$lambda$2(Lcom/adapty/react/AdaptyReactModule;Ljava/lang/String;)Lcom/adapty/utils/FileLocation;
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/utils/FileLocation;->Companion:Lcom/adapty/utils/FileLocation$Companion;

    invoke-direct {p0, v0, p1}, Lcom/adapty/react/AdaptyReactModule;->extract(Lcom/adapty/utils/FileLocation$Companion;Ljava/lang/String;)Lcom/adapty/utils/FileLocation;

    move-result-object p0

    return-object p0
.end method

.method private static final initialize$lambda$3(Lcom/adapty/react/AdaptyReactModule;)Landroid/app/Activity;
    .locals 0

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final addListener(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    iget p1, p0, Lcom/adapty/react/AdaptyReactModule;->listenerCount:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/adapty/react/AdaptyReactModule;->listenerCount:I

    return-void
.end method

.method public getConstants()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    new-instance v0, Lkotlin/Pair;

    const-string v1, "HANDLER"

    const-string v2, "handle"

    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->i0([Lkotlin/Pair;)Ljava/util/HashMap;

    move-result-object v0

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNAdapty"

    return-object v0
.end method

.method public final handle(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "methodName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "args"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "promise"

    invoke-static {p3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/react/AdaptyReactModule;->getCrossplatformHelper()Lcom/adapty/internal/crossplatform/CrossplatformHelper;

    move-result-object v1

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_0

    const-string p2, ""

    :cond_0
    new-instance v0, Lb6;

    const/4 v2, 0x0

    invoke-direct {v0, v2, p3}, Lb6;-><init>(ILcom/facebook/react/bridge/Promise;)V

    invoke-virtual {v1, p2, p1, v0}, Lcom/adapty/internal/crossplatform/CrossplatformHelper;->onMethodCall(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    return-void
.end method

.method public initialize()V
    .locals 7

    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->initialize()V

    sget-object v0, Lcom/adapty/internal/crossplatform/CrossplatformHelper;->Companion:Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    const-string v2, "getReactApplicationContext(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LZ5;

    invoke-direct {v2, p0}, LZ5;-><init>(Lcom/adapty/react/AdaptyReactModule;)V

    new-instance v3, La6;

    invoke-direct {v3, p0}, La6;-><init>(Lcom/adapty/react/AdaptyReactModule;)V

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-static/range {v0 .. v6}, Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;->init$default(Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;Landroid/content/Context;Lcom/adapty/internal/crossplatform/EventCallback;Lcom/adapty/internal/crossplatform/FileLocationTransformer;ZILjava/lang/Object;)Z

    invoke-direct {p0}, Lcom/adapty/react/AdaptyReactModule;->getCrossplatformHelper()Lcom/adapty/internal/crossplatform/CrossplatformHelper;

    move-result-object v0

    new-instance v1, La6;

    invoke-direct {v1, p0}, La6;-><init>(Lcom/adapty/react/AdaptyReactModule;)V

    invoke-virtual {v0, v1}, Lcom/adapty/internal/crossplatform/CrossplatformHelper;->setActivity(Lcom/adapty/internal/crossplatform/ActivityProvider;)V

    return-void
.end method

.method public final removeListeners(Ljava/lang/Integer;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    iget p1, p0, Lcom/adapty/react/AdaptyReactModule;->listenerCount:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lcom/adapty/react/AdaptyReactModule;->listenerCount:I

    if-nez p1, :cond_0

    const/4 p1, 0x0

    invoke-static {p1}, Lcom/adapty/Adapty;->setOnProfileUpdatedListener(Lcom/adapty/listeners/OnProfileUpdatedListener;)V

    :cond_0
    return-void
.end method
