.class public final Lcom/adapty/internal/crossplatform/ui/FlowUiManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d2\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\'\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0008\u0010\n\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\u000fJ#\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00062\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00062\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001f\u0010\u000fJ\u0015\u0010 \u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010#\u001a\u0004\u0018\u00010\"\u00a2\u0006\u0004\u0008#\u0010$J\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\"\u00a2\u0006\u0004\u0008&\u0010\'J\r\u0010(\u001a\u00020\u000b\u00a2\u0006\u0004\u0008(\u0010)JU\u00102\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\u0008\u0010-\u001a\u0004\u0018\u00010,2\u0008\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010/\u001a\u00020\u00062\"\u0008\u0002\u00101\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u000100\u00a2\u0006\u0004\u00082\u00103JU\u00102\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\"2\u0008\u0010-\u001a\u0004\u0018\u00010,2\u0008\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010/\u001a\u00020\u00062\"\u0008\u0002\u00101\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u000100\u00a2\u0006\u0004\u00082\u00104J\u001f\u00109\u001a\u0004\u0018\u0001082\u0006\u00105\u001a\u00020\u00192\u0006\u00107\u001a\u000206\u00a2\u0006\u0004\u00089\u0010:J\u0015\u0010;\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*\u00a2\u0006\u0004\u0008;\u0010<J\u0015\u0010;\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\"\u00a2\u0006\u0004\u0008;\u0010\'JE\u0010>\u001a\u0002062\u0006\u00105\u001a\u00020\u00192.\u0008\u0002\u00101\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b00\u0018\u00010=\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010A\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020@H\u0002\u00a2\u0006\u0004\u0008A\u0010BJ\u001f\u0010G\u001a\u00020\u00062\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0002\u00a2\u0006\u0004\u0008G\u0010HJ\u001f\u0010M\u001a\u00020\u00062\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020KH\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u0017\u0010O\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008O\u0010\u000fJc\u0010W\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\"2\u0006\u0010Q\u001a\u00020P2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010R2\u0006\u0010V\u001a\u00020U2\u0006\u0010/\u001a\u00020\u00062\"\u0008\u0002\u00101\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u000100H\u0002\u00a2\u0006\u0004\u0008W\u0010XR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010YR \u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R,\u0010^\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\u00140]0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010\\R \u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020@0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010\\R,\u0010`\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020E0=0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010\\R,\u0010a\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020K0=0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010\\R\"\u0010b\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010c\u001a\u0004\u0008b\u0010d\"\u0004\u0008e\u0010fR\"\u0010g\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008g\u0010c\u001a\u0004\u0008g\u0010d\"\u0004\u0008h\u0010fR0\u0010k\u001a\u0010\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020\u000b\u0018\u00010i8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008k\u0010l\u001a\u0004\u0008m\u0010n\"\u0004\u0008o\u0010pR$\u0010r\u001a\u0004\u0018\u00010q8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008r\u0010s\u001a\u0004\u0008t\u0010u\"\u0004\u0008v\u0010wR\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010x8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010y\u00a8\u0006z"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
        "",
        "Lcom/adapty/internal/crossplatform/SerializationHelper;",
        "serializationHelper",
        "<init>",
        "(Lcom/adapty/internal/crossplatform/SerializationHelper;)V",
        "",
        "eventId",
        "",
        "granted",
        "detail",
        "LTi2;",
        "resolvePermission",
        "(Ljava/lang/String;ZLjava/lang/String;)V",
        "resolveObserverPurchaseStart",
        "(Ljava/lang/String;)V",
        "resolveObserverPurchaseFinish",
        "resolveObserverRestoreStart",
        "resolveObserverRestoreFinish",
        "key",
        "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;",
        "callback",
        "addPendingDismissCallback",
        "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V",
        "removePendingDismissCallback",
        "Lcom/adapty/internal/crossplatform/ui/FlowUiData;",
        "getData",
        "(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/FlowUiData;",
        "data",
        "putData",
        "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V",
        "removeData",
        "hasData",
        "(Ljava/lang/String;)Z",
        "Lcom/adapty/ui/AdaptyFlowView;",
        "getCurrentView",
        "()Lcom/adapty/ui/AdaptyFlowView;",
        "view",
        "setCurrentView",
        "(Lcom/adapty/ui/AdaptyFlowView;)V",
        "clearCurrentView",
        "()V",
        "Lcom/adapty/internal/crossplatform/ui/FlowView;",
        "flowView",
        "Luo2;",
        "viewModelStoreOwner",
        "args",
        "id",
        "Lkotlin/Function3;",
        "platformViewOnEvent",
        "setupFlowView",
        "(Lcom/adapty/internal/crossplatform/ui/FlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V",
        "(Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V",
        "currentData",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;",
        "eventListener",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
        "observerModeHandlerOrNull",
        "(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;)Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
        "clearFlowView",
        "(Lcom/adapty/internal/crossplatform/ui/FlowView;)V",
        "Lkotlin/Pair;",
        "newFlowEventListener",
        "(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;",
        "registerPermissionRequest",
        "(Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;)Ljava/lang/String;",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;",
        "onStartPurchase",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;",
        "onFinishPurchase",
        "registerObserverPurchase",
        "(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)Ljava/lang/String;",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;",
        "onStartRestore",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;",
        "onFinishRestore",
        "registerObserverRestore",
        "(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)Ljava/lang/String;",
        "invokePendingDismissCallbacks",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "viewConfig",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "products",
        "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;",
        "createFlowViewArgs",
        "showFlowWithConfig",
        "(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V",
        "Lcom/adapty/internal/crossplatform/SerializationHelper;",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "cachedFlowUiData",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "",
        "pendingDismissCallbacks",
        "permissionCallbacks",
        "observerPurchaseCallbacks",
        "observerRestoreCallbacks",
        "isObserverMode",
        "Z",
        "()Z",
        "setObserverMode",
        "(Z)V",
        "isShown",
        "setShown",
        "Lkotlin/Function1;",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;",
        "uiEventsObserver",
        "Lkotlin/jvm/functions/Function1;",
        "getUiEventsObserver",
        "()Lkotlin/jvm/functions/Function1;",
        "setUiEventsObserver",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;",
        "onDialogActionListener",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;",
        "getOnDialogActionListener",
        "()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;",
        "setOnDialogActionListener",
        "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;)V",
        "Ljava/lang/ref/WeakReference;",
        "Ljava/lang/ref/WeakReference;",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final cachedFlowUiData:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ui/FlowUiData;",
            ">;"
        }
    .end annotation
.end field

.field private flowView:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/adapty/ui/AdaptyFlowView;",
            ">;"
        }
    .end annotation
.end field

.field private isObserverMode:Z

.field private isShown:Z

.field private final observerPurchaseCallbacks:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lkotlin/Pair<",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;",
            ">;>;"
        }
    .end annotation
.end field

.field private final observerRestoreCallbacks:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lkotlin/Pair<",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;",
            ">;>;"
        }
    .end annotation
.end field

.field private onDialogActionListener:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;

.field private final pendingDismissCallbacks:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "LTi2;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private final permissionCallbacks:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;",
            ">;"
        }
    .end annotation
.end field

.field private final serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

.field private uiEventsObserver:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/SerializationHelper;)V
    .locals 1

    const-string v0, "serializationHelper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->cachedFlowUiData:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->pendingDismissCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->permissionCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerPurchaseCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerRestoreCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static final synthetic access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;)Lcom/adapty/internal/crossplatform/SerializationHelper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    return-object p0
.end method

.method public static final synthetic access$invokePendingDismissCallbacks(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->invokePendingDismissCallbacks(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$registerObserverPurchase(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->registerObserverPurchase(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$registerObserverRestore(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->registerObserverRestore(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$registerPermissionRequest(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->registerPermissionRequest(Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$showFlowWithConfig(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V
    .locals 0

    invoke-direct/range {p0 .. p6}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->showFlowWithConfig(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V

    return-void
.end method

.method private final invokePendingDismissCallbacks(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->pendingDismissCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-nez p1, :cond_0

    return-void

    :cond_0
    monitor-enter p1

    :try_start_0
    move-object v0, p1

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    sget-object v2, LTi2;->a:LTi2;

    invoke-interface {v1, v2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    monitor-exit p1

    return-void

    :goto_1
    monitor-exit p1

    throw v0
.end method

.method public static synthetic newFlowEventListener$default(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;ILjava/lang/Object;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->newFlowEventListener(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;

    move-result-object p0

    return-object p0
.end method

.method private final registerObserverPurchase(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)Ljava/lang/String;
    .locals 3

    const-string v0, "randomUUID().toString()"

    invoke-static {v0}, LxM;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerPurchaseCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method private final registerObserverRestore(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)Ljava/lang/String;
    .locals 3

    const-string v0, "randomUUID().toString()"

    invoke-static {v0}, LxM;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerRestoreCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method private final registerPermissionRequest(Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;)Ljava/lang/String;
    .locals 2

    const-string v0, "randomUUID().toString()"

    invoke-static {v0}, LxM;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->permissionCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v1, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public static synthetic setupFlowView$default(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/FlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;ILjava/lang/Object;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 1
    invoke-virtual/range {v0 .. v5}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setupFlowView(Lcom/adapty/internal/crossplatform/ui/FlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V

    return-void
.end method

.method public static synthetic setupFlowView$default(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;ILjava/lang/Object;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 2
    invoke-virtual/range {v0 .. v5}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setupFlowView(Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V

    return-void
.end method

.method private final showFlowWithConfig(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyFlowView;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;",
            "Ljava/lang/String;",
            "LHe0;",
            ")V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p5

    move-object/from16 v2, p6

    new-instance v3, Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    new-instance v4, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    invoke-virtual/range {p4 .. p4}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v5

    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getLocalizationId$adapty_ui_release()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v4, v5, v1, v6}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;-><init>(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v5, p4

    invoke-direct {v3, v8, v9, v5, v4}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;)V

    if-eqz v2, :cond_0

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    invoke-virtual {v0, v3, v4}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->newFlowEventListener(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;

    move-result-object v10

    invoke-virtual {v5}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getCustomAssets()Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object v11

    invoke-virtual {v5}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getCustomTags()Ljava/util/Map;

    move-result-object v12

    invoke-virtual {v5}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getCustomTimers()Ljava/util/Map;

    move-result-object v13

    invoke-virtual {v5}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getEnableSafeAreaPaddings()Z

    move-result v14

    invoke-virtual {v0, v3, v10}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerModeHandlerOrNull(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;)Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v15

    move-object/from16 v7, p1

    invoke-static/range {v7 .. v15}, Lcom/adapty/internal/crossplatform/ui/ExtKt;->show(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/ui/AdaptyCustomAssets;Ljava/util/Map;Ljava/util/Map;ZLcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V

    return-void
.end method

.method public static synthetic showFlowWithConfig$default(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;ILjava/lang/Object;)V
    .locals 7

    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_0

    const/4 p6, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->showFlowWithConfig(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V

    return-void
.end method


# virtual methods
.method public final addPendingDismissCallback(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "LTi2;",
            ">;)V"
        }
    .end annotation

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->pendingDismissCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, p1

    :cond_1
    :goto_0
    check-cast v1, Ljava/util/List;

    monitor-enter v1

    :try_start_0
    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final clearCurrentView()V
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->flowView:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->clear()V

    :cond_0
    return-void
.end method

.method public final clearFlowView(Lcom/adapty/internal/crossplatform/ui/FlowView;)V
    .locals 1

    const-string v0, "flowView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/FlowView;->getFlowView$crossplatform_release()Lcom/adapty/ui/AdaptyFlowView;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->clearFlowView(Lcom/adapty/ui/AdaptyFlowView;)V

    return-void
.end method

.method public final clearFlowView(Lcom/adapty/ui/AdaptyFlowView;)V
    .locals 3

    const-string v0, "flowView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-class v1, Lcom/adapty/ui/AdaptyFlowView;

    const-string v2, "getViewModel"

    invoke-virtual {v1, v2, v0}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    const/4 v2, 0x1

    .line 3
    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 4
    invoke-virtual {v1, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Lcom/adapty/ui/internal/ui/FlowViewModel;

    if-eqz v2, :cond_0

    check-cast v1, Lcom/adapty/ui/internal/ui/FlowViewModel;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_0
    move-object v1, v0

    :goto_0
    if-eqz v1, :cond_1

    .line 5
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getDataState()LV31;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v0

    :goto_1
    if-nez v1, :cond_2

    goto :goto_3

    .line 6
    :cond_2
    invoke-interface {v1, v0}, LV31;->setValue(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    .line 7
    :goto_2
    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    .line 8
    :goto_3
    invoke-static {p1, v0}, Lap2;->b(Landroid/view/View;Luo2;)V

    return-void
.end method

.method public final getCurrentView()Lcom/adapty/ui/AdaptyFlowView;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->flowView:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/AdaptyFlowView;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getData(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/FlowUiData;
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->cachedFlowUiData:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    return-object p1
.end method

.method public final getOnDialogActionListener()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->onDialogActionListener:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;

    return-object v0
.end method

.method public final getUiEventsObserver()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->uiEventsObserver:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final hasData(Ljava/lang/String;)Z
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->cachedFlowUiData:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final isObserverMode()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->isObserverMode:Z

    return v0
.end method

.method public final isShown()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->isShown:Z

    return v0
.end method

.method public final newFlowEventListener(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ui/FlowUiData;",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "+",
            "LHe0;",
            ">;)",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;"
        }
    .end annotation

    const-string v0, "currentData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;

    invoke-direct {v0, p1, p2, p0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;-><init>(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;Lcom/adapty/internal/crossplatform/ui/FlowUiManager;)V

    return-object v0
.end method

.method public final observerModeHandlerOrNull(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;)Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;
    .locals 1

    const-string v0, "currentData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->isObserverMode:Z

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;

    invoke-direct {v0, p0, p2, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;-><init>(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V

    return-object v0
.end method

.method public final putData(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "data"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->cachedFlowUiData:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final removeData(Ljava/lang/String;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->cachedFlowUiData:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final removePendingDismissCallback(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "LTi2;",
            ">;)V"
        }
    .end annotation

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->pendingDismissCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_0

    monitor-enter p1

    :try_start_0
    invoke-interface {p1, p2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2

    :cond_0
    return-void
.end method

.method public final resolveObserverPurchaseFinish(Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerPurchaseCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/Pair;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;->invoke()V

    :cond_0
    return-void
.end method

.method public final resolveObserverPurchaseStart(Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerPurchaseCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/Pair;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;->invoke()V

    :cond_0
    return-void
.end method

.method public final resolveObserverRestoreFinish(Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerRestoreCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/Pair;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;->invoke()V

    :cond_0
    return-void
.end method

.method public final resolveObserverRestoreStart(Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerRestoreCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/Pair;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;->invoke()V

    :cond_0
    return-void
.end method

.method public final resolvePermission(Ljava/lang/String;ZLjava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->permissionCallbacks:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;

    if-eqz p1, :cond_0

    invoke-interface {p1, p2, p3}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;->invoke(ZLjava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final setCurrentView(Lcom/adapty/ui/AdaptyFlowView;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->flowView:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public final setObserverMode(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->isObserverMode:Z

    return-void
.end method

.method public final setOnDialogActionListener(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->onDialogActionListener:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;

    return-void
.end method

.method public final setShown(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->isShown:Z

    return-void
.end method

.method public final setUiEventsObserver(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->uiEventsObserver:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public final setupFlowView(Lcom/adapty/internal/crossplatform/ui/FlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ui/FlowView;",
            "Luo2;",
            "Ljava/lang/Object;",
            "Ljava/lang/String;",
            "LHe0;",
            ")V"
        }
    .end annotation

    const-string v0, "flowView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "id"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/FlowView;->getFlowView$crossplatform_release()Lcom/adapty/ui/AdaptyFlowView;

    move-result-object v2

    move-object v1, p0

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setupFlowView(Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V

    return-void
.end method

.method public final setupFlowView(Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyFlowView;",
            "Luo2;",
            "Ljava/lang/Object;",
            "Ljava/lang/String;",
            "LHe0;",
            ")V"
        }
    .end annotation

    const-string v0, "flowView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "id"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    const/4 v2, -0x1

    if-ne v0, v2, :cond_0

    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setId(I)V

    .line 3
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 4
    invoke-static {p1}, Lap2;->a(Landroid/view/View;)Luo2;

    move-result-object v0

    if-nez v0, :cond_1

    .line 5
    invoke-static/range {p1 .. p2}, Lap2;->b(Landroid/view/View;Luo2;)V

    .line 6
    :cond_1
    instance-of v0, p3, Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    move-object v0, p3

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :cond_2
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_6

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v3

    .line 7
    :try_start_0
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-lez v6, :cond_3

    goto :goto_1

    :cond_3
    move-object v0, v2

    :goto_1
    if-eqz v0, :cond_4

    .line 8
    const-class v6, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    invoke-virtual {v3, v0, v6}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    :catchall_0
    :cond_4
    check-cast v2, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    if-nez v2, :cond_5

    goto :goto_2

    .line 10
    :cond_5
    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v3

    .line 11
    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getLocale()Ljava/lang/String;

    move-result-object v7

    .line 12
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;

    move-object v4, p1

    move-object v5, p4

    move-object v6, p5

    move-object v1, v2

    move-object v2, v3

    move-object v3, p0

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;-><init>(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Ljava/lang/String;LHe0;)V

    move-object v4, v7

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v5, 0x0

    move-object v6, v0

    move-object v3, v2

    invoke-static/range {v3 .. v8}, Lcom/adapty/ui/AdaptyUI;->getFlowConfiguration$default(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;ILjava/lang/Object;)V

    goto :goto_3

    .line 13
    :cond_6
    :goto_2
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$createFlowViewArgs$2$1;

    invoke-direct {v1, p3}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$createFlowViewArgs$2$1;-><init>(Ljava/lang/Object;)V

    invoke-static {v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_3
    return-void

    .line 14
    :cond_7
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;

    move-object v2, p1

    move-object v5, p0

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    move-object v7, p5

    invoke-direct/range {v0 .. v7}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;-><init>(Landroid/view/View;Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Ljava/lang/String;LHe0;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method
