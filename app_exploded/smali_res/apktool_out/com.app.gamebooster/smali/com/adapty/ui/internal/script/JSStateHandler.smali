.class public final Lcom/adapty/ui/internal/script/JSStateHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/script/StateHandler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;,
        Lcom/adapty/ui/internal/script/JSStateHandler$WhenMappings;,
        Lcom/adapty/ui/internal/script/JSStateHandler$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0000\u0018\u0000 o2\u00020\u0001:\u0002opB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0017\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0013\u0010\u000c\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\rJ#\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\rJ)\u0010\u0013\u001a\u00020\u000b2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\rJA\u0010#\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008#\u0010$J-\u0010(\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%2\u0008\u0010\'\u001a\u0004\u0018\u00010\u00102\u0006\u0010\"\u001a\u00020!H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008(\u0010)J\u001b\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008+\u0010\u001bJ\u001b\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008-\u0010\u001bJ1\u00100\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00080\u00101J1\u00102\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00082\u00101J1\u00103\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00083\u00101J1\u00104\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00084\u00101J#\u00107\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00087\u00108J\u001b\u00109\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00089\u0010\u001bJ\u0019\u0010<\u001a\u00020\u000b2\u0008\u0010;\u001a\u0004\u0018\u00010:H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u001f\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100?2\u0006\u0010>\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008@\u0010AJ!\u0010E\u001a\u00020\u00152\u000c\u0010D\u001a\u0008\u0012\u0004\u0012\u00020C0BH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008E\u0010FJ7\u0010G\u001a\u00020\u000b2\u000c\u0010D\u001a\u0008\u0012\u0004\u0012\u00020C0B2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008G\u0010HJ+\u0010J\u001a\u00020\u000b2\u000c\u0010I\u001a\u0008\u0012\u0004\u0012\u00020C0B2\u0008\u0010\'\u001a\u0004\u0018\u00010\u0010H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008J\u0010KJ-\u0010M\u001a\u0004\u0018\u00010\u00102\u0008\u0010\'\u001a\u0004\u0018\u00010\u00102\u0006\u0010L\u001a\u00020\u000f2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0004\u0008M\u0010NJ!\u0010O\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000f2\u0008\u0010\'\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0004\u0008O\u0010PJ\u0013\u0010Q\u001a\u00020\u000bH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008Q\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010SR\u0018\u0010U\u001a\u00060TR\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR*\u0010X\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010W8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u0010Y\u001a\u0004\u0008Z\u0010[\"\u0004\u0008\\\u0010]R(\u0010_\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100?0^8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010`R8\u0010d\u001a&\u0012\u000c\u0012\n b*\u0004\u0018\u00010\u000f0\u000f b*\u0012\u0012\u000c\u0012\n b*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010c0a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150^8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008f\u0010`R\u001e\u0010h\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010g8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010iR(\u0010n\u001a\u0004\u0018\u00010\u00102\u0008\u0010\'\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008j\u0010k\"\u0004\u0008l\u0010m\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006q"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/JSStateHandler;",
        "Lcom/adapty/ui/internal/script/StateHandler;",
        "Lcom/adapty/ui/internal/script/JSStateMachine;",
        "stateMachine",
        "LTi0;",
        "gson",
        "<init>",
        "(Lcom/adapty/ui/internal/script/JSStateMachine;LTi0;)V",
        "Lcom/adapty/ui/internal/script/StateAccessor;",
        "observeState",
        "(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;",
        "LTi2;",
        "reset",
        "(LyF;)Ljava/lang/Object;",
        "",
        "",
        "",
        "collectStateSnapshot",
        "snapshot",
        "applyStateSnapshot",
        "(Ljava/util/Map;LyF;)Ljava/lang/Object;",
        "",
        "suppressed",
        "setActionsSuppressed",
        "(ZLyF;)Ljava/lang/Object;",
        "script",
        "loadScript",
        "(Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "refreshState",
        "func",
        "params",
        "Lcom/adapty/ui/internal/utils/Scope;",
        "scope",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "screen",
        "executeAction",
        "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "binding",
        "value",
        "setValue",
        "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;",
        "timerId",
        "invokeTimerCallback",
        "eventJson",
        "sendSDKEvent",
        "callbackId",
        "response",
        "invokePurchaseCallback",
        "(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;",
        "invokeRestoreCallback",
        "invokeAlertCallback",
        "invokePermissionCallback",
        "sdkEnvJson",
        "sdkProductsJson",
        "injectSDKGlobals",
        "(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "updateSDKProducts",
        "Lcom/adapty/ui/internal/script/ActionHandler;",
        "handler",
        "setActionHandler",
        "(Lcom/adapty/ui/internal/script/ActionHandler;)V",
        "key",
        "LV31;",
        "cell",
        "(Ljava/lang/String;)LV31;",
        "",
        "Lcom/adapty/ui/internal/script/PathComponent;",
        "setterPath",
        "checkSetterExists",
        "(Ljava/util/List;LyF;)Ljava/lang/Object;",
        "callSetter",
        "(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;",
        "fullPath",
        "setValueDirectly",
        "(Ljava/util/List;Ljava/lang/Object;LyF;)Ljava/lang/Object;",
        "converter",
        "applyReverseConverter",
        "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;",
        "setStaticValue",
        "(Ljava/lang/String;Ljava/lang/Object;)V",
        "refreshStateCache",
        "Lcom/adapty/ui/internal/script/JSStateMachine;",
        "LTi0;",
        "Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;",
        "stateAccessor",
        "Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;",
        "Lkotlin/Function0;",
        "onStateRefreshed",
        "Lte0;",
        "getOnStateRefreshed",
        "()Lte0;",
        "setOnStateRefreshed",
        "(Lte0;)V",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "stateCells",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "",
        "kotlin.jvm.PlatformType",
        "",
        "staticKeys",
        "Ljava/util/Set;",
        "setterExistsCache",
        "Ljava/lang/ref/WeakReference;",
        "stateOwnerRef",
        "Ljava/lang/ref/WeakReference;",
        "getStateOwner",
        "()Ljava/lang/Object;",
        "setStateOwner",
        "(Ljava/lang/Object;)V",
        "stateOwner",
        "Companion",
        "JSStateAccessor",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final COLLECT_STATE_SCRIPT:Ljava/lang/String;

.field public static final Companion:Lcom/adapty/ui/internal/script/JSStateHandler$Companion;


# instance fields
.field private final gson:LTi0;

.field private onStateRefreshed:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final setterExistsCache:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final stateAccessor:Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;

.field private final stateCells:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "LV31;",
            ">;"
        }
    .end annotation
.end field

.field private final stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

.field private stateOwnerRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final staticKeys:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/script/JSStateHandler$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/script/JSStateHandler;->Companion:Lcom/adapty/ui/internal/script/JSStateHandler$Companion;

    const-string v0, "(function() {\n    var result = {};\n    var g = (typeof globalThis !== \'undefined\') ? globalThis : this;\n    var skip = (typeof __adapty_baseline_keys__ !== \'undefined\')\n        ? __adapty_baseline_keys__\n        : {\'SDK\':1,\'console\':1,\'undefined\':1,\'NaN\':1,\'Infinity\':1,\n           \'window\':1,\'self\':1,\'globalThis\':1,\'document\':1,\n           \'navigator\':1,\'location\':1,\'history\':1,\'screen\':1,\n           \'postToHost\':1,\'log\':1};\n    skip[\'SDKEnv\'] = 1;\n    skip[\'SDKProducts\'] = 1;\n    function collect(obj, name) {\n        result[name] = {};\n        var keys = Object.keys(obj);\n        for (var j = 0; j < keys.length; j++) {\n            try {\n                var v = obj[keys[j]];\n                if (typeof v !== \'function\' && v !== g) {\n                    result[name][keys[j]] = v;\n                }\n            } catch(e) {}\n        }\n    }\n    var names = Object.getOwnPropertyNames(g);\n    for (var i = 0; i < names.length; i++) {\n        var key = names[i];\n        if (skip[key]) continue;\n        try {\n            var val_ = g[key];\n            if (val_ === null || val_ === undefined || val_ === g) continue;\n            if (typeof val_ === \'function\') continue;\n            if (typeof val_ === \'object\' && !Array.isArray(val_)) {\n                collect(val_, key);\n            } else {\n                result[key] = val_;\n            }\n        } catch(e) {}\n    }\n    try { if (typeof Legacy !== \'undefined\' && !result[\'Legacy\']) collect(Legacy, \'Legacy\'); } catch(e) {}\n    return result;\n})()"

    sput-object v0, Lcom/adapty/ui/internal/script/JSStateHandler;->COLLECT_STATE_SCRIPT:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/ui/internal/script/JSStateMachine;LTi0;)V
    .locals 1

    const-string v0, "stateMachine"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "gson"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->gson:LTi0;

    new-instance p2, Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;

    invoke-direct {p2, p0}, Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;)V

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateAccessor:Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;

    new-instance p2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateCells:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {}, Ljava/util/concurrent/ConcurrentHashMap;->newKeySet()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    move-result-object p2

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->staticKeys:Ljava/util/Set;

    new-instance p2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->setterExistsCache:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance p2, Lcom/adapty/ui/internal/script/JSStateHandler$1;

    invoke-direct {p2, p0}, Lcom/adapty/ui/internal/script/JSStateHandler$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;)V

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/script/JSStateMachine;->setOnEngineStateLost(Lte0;)V

    return-void
.end method

.method public static final synthetic access$callSetter(Lcom/adapty/ui/internal/script/JSStateHandler;Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/internal/script/JSStateHandler;->callSetter(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$cell(Lcom/adapty/ui/internal/script/JSStateHandler;Ljava/lang/String;)LV31;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSStateHandler;->cell(Ljava/lang/String;)LV31;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$checkSetterExists(Lcom/adapty/ui/internal/script/JSStateHandler;Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/script/JSStateHandler;->checkSetterExists(Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$refreshStateCache(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$setStateOwnerRef$p(Lcom/adapty/ui/internal/script/JSStateHandler;Ljava/lang/ref/WeakReference;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateOwnerRef:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public static final synthetic access$setValueDirectly(Lcom/adapty/ui/internal/script/JSStateHandler;Ljava/util/List;Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/internal/script/JSStateHandler;->setValueDirectly(Ljava/util/List;Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final applyReverseConverter(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    const-string v0, "is_equal"

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    instance-of p2, p3, Ljava/util/Map;

    if-eqz p2, :cond_1

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    check-cast p3, Ljava/util/Map;

    if-eqz p1, :cond_0

    const-string p1, "value"

    :goto_0
    invoke-interface {p3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    const-string p1, "false_value"

    goto :goto_0

    :cond_1
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return-object p3

    :cond_2
    const/4 p1, 0x0

    :cond_3
    return-object p1
.end method

.method private final callSetter(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/script/PathComponent;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->gson:LTi0;

    invoke-virtual {p3, p2}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    sget-object p3, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    const-string v2, "paramsJson"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3, p1, p2}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateCallScript(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;->label:I

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->executeScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$callSetter$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method private final cell(Ljava/lang/String;)LV31;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LV31;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateCells:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1

    const/4 v1, 0x0

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, p1

    :cond_1
    :goto_0
    check-cast v1, LV31;

    return-object v1
.end method

.method private final checkSetterExists(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/script/PathComponent;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v4, p1

    check-cast v4, Ljava/lang/Iterable;

    sget-object v8, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$cacheKey$1;->INSTANCE:Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$cacheKey$1;

    const/16 v9, 0x1e

    const-string v5, "."

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v4 .. v9}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p2

    iget-object v2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->setterExistsCache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, p2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    if-eqz v2, :cond_3

    return-object v2

    :cond_3
    iget-object v2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$checkSetterExists$1;->label:I

    invoke-virtual {v2, p1, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->hasFunction(Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v0, p2

    move-object p2, p1

    move-object p1, v0

    move-object v0, p0

    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSStateHandler;->setterExistsCache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method private final refreshStateCache(LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;->label:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto/16 :goto_5

    :catch_1
    move-exception p1

    goto/16 :goto_7

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    sget-object v2, Lcom/adapty/ui/internal/script/JSStateHandler;->COLLECT_STATE_SCRIPT:Ljava/lang/String;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$1;->label:I

    invoke-virtual {p1, v2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->getValue(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    instance-of v1, p1, Ljava/util/Map;

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    check-cast p1, Ljava/util/Map;

    goto :goto_2

    :cond_4
    move-object p1, v2

    :goto_2
    if-nez p1, :cond_5

    return-object v3

    :cond_5
    new-instance v1, Ljava/util/HashSet;

    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v4

    invoke-direct {v1, v4}, Ljava/util/HashSet;-><init>(I)V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-direct {v0, v5}, Lcom/adapty/ui/internal/script/JSStateHandler;->cell(Ljava/lang/String;)LV31;

    move-result-object v5

    invoke-interface {v5, v4}, LV31;->setValue(Ljava/lang/Object;)V

    goto :goto_3

    :cond_6
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateCells:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_7
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV31;

    invoke-virtual {v1, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7

    iget-object v6, v0, Lcom/adapty/ui/internal/script/JSStateHandler;->staticKeys:Ljava/util/Set;

    invoke-interface {v6, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    invoke-interface {v4, v2}, LV31;->setValue(Ljava/lang/Object;)V

    goto :goto_4

    :cond_8
    invoke-virtual {v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->getOnStateRefreshed()Lte0;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_6

    :goto_5
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$4;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/script/JSStateHandler$refreshStateCache$4;-><init>(Ljava/lang/Exception;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_9
    :goto_6
    return-object v3

    :goto_7
    throw p1
.end method

.method private final setStaticValue(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->staticKeys:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSStateHandler;->cell(Ljava/lang/String;)LV31;

    move-result-object p1

    invoke-interface {p1, p2}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private final setValueDirectly(Ljava/util/List;Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/script/PathComponent;",
            ">;",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->gson:LTi0;

    invoke-virtual {p3, p2}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    sget-object p3, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    const-string v2, "valueJson"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3, p1, p2}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateSetValueScript(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;->label:I

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->executeScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$setValueDirectly$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method


# virtual methods
.method public applyStateSnapshot(Ljava/util/Map;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->gson:LTi0;

    invoke-virtual {p2, p1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v2, "\n            (function(saved) {\n                var g = (typeof globalThis !== \'undefined\') ? globalThis : this;\n                function mergeInto(target, source) {\n                    for (var p in source) {\n                        if (Object.prototype.hasOwnProperty.call(source, p)) target[p] = source[p];\n                    }\n                }\n                for (var key in saved) {\n                    if (!Object.prototype.hasOwnProperty.call(saved, key)) continue;\n                    var v = saved[key];\n                    if (key === \'Legacy\') {\n                        try {\n                            if (typeof Legacy !== \'undefined\' && v !== null && typeof v === \'object\' && !Array.isArray(v)) {\n                                mergeInto(Legacy, v);\n                                continue;\n                            }\n                        } catch (e) {}\n                    }\n                    var cur = g[key];\n                    if (v !== null && typeof v === \'object\' && !Array.isArray(v)\n                            && cur !== null && cur !== undefined && typeof cur === \'object\' && !Array.isArray(cur)) {\n                        mergeInto(cur, v);\n                    } else {\n                        g[key] = v;\n                    }\n                }\n            })("

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ")\n        "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;->label:I

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->executeScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$applyStateSnapshot$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public collectStateSnapshot(LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSStateHandler$collectStateSnapshot$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$collectStateSnapshot$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$collectStateSnapshot$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$collectStateSnapshot$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$collectStateSnapshot$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSStateHandler$collectStateSnapshot$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$collectStateSnapshot$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$collectStateSnapshot$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    sget-object v2, Lcom/adapty/ui/internal/script/JSStateHandler;->COLLECT_STATE_SCRIPT:Ljava/lang/String;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$collectStateSnapshot$1;->label:I

    invoke-virtual {p1, v2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->getValue(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    instance-of v0, p1, Ljava/util/Map;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    check-cast p1, Ljava/util/Map;

    goto :goto_2

    :cond_4
    move-object p1, v1

    :goto_2
    if-nez p1, :cond_5

    return-object v1

    :cond_5
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    const/16 v0, 0xa

    invoke-static {p1, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, LgW0;->e0(I)I

    move-result v0

    const/16 v1, 0x10

    if-ge v0, v1, :cond_6

    move v0, v1

    :cond_6
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_7
    return-object v1
.end method

.method public executeAction(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/adapty/ui/internal/utils/Scope;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p5, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;

    invoke-direct {v0, p0, p5}, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p5, v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_3
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {p4}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object p5

    new-instance v2, Lkotlin/Pair;

    const-string v6, "instanceId"

    invoke-direct {v2, v6, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p4}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenType()Ljava/lang/String;

    move-result-object p5

    new-instance v6, Lkotlin/Pair;

    const-string v7, "type"

    invoke-direct {v6, v7, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p4}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getContextPath()Ljava/lang/String;

    move-result-object p5

    new-instance v7, Lkotlin/Pair;

    const-string v8, "contextPath"

    invoke-direct {v7, v8, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p4}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getNavigatorId()Ljava/lang/String;

    move-result-object p5

    new-instance v8, Lkotlin/Pair;

    const-string v9, "navigatorId"

    invoke-direct {v8, v9, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v6, v7, v8}, [Lkotlin/Pair;

    move-result-object p5

    invoke-static {p5}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p5

    new-instance v2, Lkotlin/Pair;

    const-string v6, "_screen"

    invoke-direct {v2, v6, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p2, v2}, LfW0;->o0(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p2

    sget-object p5, Lcom/adapty/ui/internal/script/JSStateHandler$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    aget p3, p5, p3

    if-eq p3, v4, :cond_4

    if-ne p3, v3, :cond_5

    invoke-virtual {p4}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getContextPath()Ljava/lang/String;

    move-result-object p3

    if-eqz p3, :cond_4

    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    move-result p4

    if-lez p4, :cond_4

    goto :goto_1

    :cond_4
    move-object p3, v5

    goto :goto_1

    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :goto_1
    sget-object p4, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {p4, p3, p1}, Lcom/adapty/ui/internal/script/JSPathUtils;->buildPath(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->label:I

    invoke-virtual {p3, p1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->executeAction(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_3

    :cond_6
    move-object p1, p0

    :goto_2
    iput-object v5, v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$executeAction$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_3
    return-object v1

    :cond_7
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public getOnStateRefreshed()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->onStateRefreshed:Lte0;

    return-object v0
.end method

.method public getStateOwner()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateOwnerRef:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public injectSDKGlobals(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->L$2:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Ljava/lang/String;

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->L$2:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$injectSDKGlobals$1;->label:I

    invoke-virtual {p3, p1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->injectSDKGlobals(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    iget-object p3, v0, Lcom/adapty/ui/internal/script/JSStateHandler;->gson:LTi0;

    const-class v1, Ljava/util/Map;

    invoke-virtual {p3, p1, v1}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    const-string p3, "SDKEnv"

    invoke-direct {v0, p3, p1}, Lcom/adapty/ui/internal/script/JSStateHandler;->setStaticValue(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler;->gson:LTi0;

    invoke-virtual {p1, p2, v1}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "SDKProducts"

    invoke-direct {v0, p2, p1}, Lcom/adapty/ui/internal/script/JSStateHandler;->setStaticValue(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public invokeAlertCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;->label:I

    invoke-virtual {p3, p1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->invokeAlertCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeAlertCallback$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public invokePermissionCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;->label:I

    invoke-virtual {p3, p1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->invokePermissionCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePermissionCallback$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public invokePurchaseCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;->label:I

    invoke-virtual {p3, p1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->invokePurchaseCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokePurchaseCallback$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public invokeRestoreCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;->label:I

    invoke-virtual {p3, p1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->invokeRestoreCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeRestoreCallback$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public invokeTimerCallback(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;->label:I

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->invokeTimerCallback(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$invokeTimerCallback$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;->label:I

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$loadScript$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public observeState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;
    .locals 1

    check-cast p1, LfC;

    const p2, -0x13d7bb7b

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateAccessor:Lcom/adapty/ui/internal/script/JSStateHandler$JSStateAccessor;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-object p2
.end method

.method public refreshState(LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public reset(LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;->label:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateCells:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    move-result-object p1

    const-string v2, "stateCells.values"

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV31;

    invoke-interface {v2, v3}, LV31;->setValue(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->staticKeys:Ljava/util/Set;

    invoke-interface {p1}, Ljava/util/Set;->clear()V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->setterExistsCache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$reset$1;->label:I

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->reset(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v0, p0

    :goto_2
    iput-object v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateOwnerRef:Ljava/lang/ref/WeakReference;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public sendSDKEvent(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;->label:I

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->sendSDKEvent(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$sendSDKEvent$1;->label:I

    invoke-direct {p1, v0}, Lcom/adapty/ui/internal/script/JSStateHandler;->refreshStateCache(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public setActionHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine;->setActionHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V

    return-void
.end method

.method public setActionsSuppressed(ZLyF;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "globalThis.__adapty_suppress_actions__ = "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Lcom/adapty/ui/internal/script/JSStateMachine;->executeScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public setOnStateRefreshed(Lte0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->onStateRefreshed:Lte0;

    return-void
.end method

.method public setStateOwner(Ljava/lang/Object;)V
    .locals 1

    if-eqz p1, :cond_0

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateOwnerRef:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public setValue(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
            "Ljava/lang/Object;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p4

    instance-of v2, v1, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;

    iget v3, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;

    invoke-direct {v2, v0, v1}, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object v1, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->label:I

    const/4 v5, 0x5

    const/4 v6, 0x4

    const/4 v7, 0x3

    const/4 v8, 0x2

    sget-object v9, LTi2;->a:LTi2;

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v4, :cond_6

    if-eq v4, v10, :cond_5

    if-eq v4, v8, :cond_4

    if-eq v4, v7, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_8

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_3
    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$5:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    iget-object v7, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$4:Ljava/lang/Object;

    check-cast v7, Ljava/util/Map;

    iget-object v8, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$3:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v10, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$2:Ljava/lang/Object;

    iget-object v12, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$1:Ljava/lang/Object;

    check-cast v12, Lcom/adapty/ui/internal/utils/TwoWayBinding;

    iget-object v13, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$0:Ljava/lang/Object;

    check-cast v13, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_4
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_5
    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$2:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    iget-object v5, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$1:Ljava/lang/Object;

    check-cast v5, Ljava/util/Map;

    iget-object v6, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_6
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/utils/TwoWayBinding;->getConverter()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/utils/TwoWayBinding;->getConverter()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/utils/TwoWayBinding;->getConverterParams()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v12, p2

    invoke-direct {v0, v12, v1, v4}, Lcom/adapty/ui/internal/script/JSStateHandler;->applyReverseConverter(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v12, v1

    goto :goto_1

    :cond_7
    move-object/from16 v12, p2

    :goto_1
    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/utils/TwoWayBinding;->getScope()Lcom/adapty/ui/internal/utils/Scope;

    move-result-object v1

    sget-object v4, Lcom/adapty/ui/internal/script/JSStateHandler$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v4, v1

    if-eq v1, v10, :cond_8

    if-ne v1, v8, :cond_9

    invoke-virtual/range {p3 .. p3}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getContextPath()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_8

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-lez v4, :cond_8

    goto :goto_2

    :cond_8
    move-object v1, v11

    goto :goto_2

    :cond_9
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :goto_2
    invoke-virtual/range {p3 .. p3}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v4

    new-instance v13, Lkotlin/Pair;

    const-string v14, "instanceId"

    invoke-direct {v13, v14, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual/range {p3 .. p3}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenType()Ljava/lang/String;

    move-result-object v4

    new-instance v14, Lkotlin/Pair;

    const-string v15, "type"

    invoke-direct {v14, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual/range {p3 .. p3}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getContextPath()Ljava/lang/String;

    move-result-object v4

    new-instance v15, Lkotlin/Pair;

    const-string v5, "contextPath"

    invoke-direct {v15, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual/range {p3 .. p3}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getNavigatorId()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    const-string v6, "navigatorId"

    invoke-direct {v5, v6, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v13, v14, v15, v5}, [Lkotlin/Pair;

    move-result-object v4

    invoke-static {v4}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/utils/TwoWayBinding;->getVariable()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Lkotlin/Pair;

    const-string v13, "name"

    invoke-direct {v6, v13, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lkotlin/Pair;

    const-string v13, "value"

    invoke-direct {v5, v13, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, Lkotlin/Pair;

    const-string v14, "_screen"

    invoke-direct {v13, v14, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v6, v5, v13}, [Lkotlin/Pair;

    move-result-object v4

    invoke-static {v4}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/utils/TwoWayBinding;->getSetter()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_d

    sget-object v6, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {v6, v1, v5}, Lcom/adapty/ui/internal/script/JSPathUtils;->buildPath(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    iput-object v0, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$0:Ljava/lang/Object;

    iput-object v4, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$1:Ljava/lang/Object;

    iput-object v1, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$2:Ljava/lang/Object;

    iput v10, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->label:I

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/script/JSStateHandler;->checkSetterExists(Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v3, :cond_a

    goto/16 :goto_7

    :cond_a
    move-object v6, v4

    move-object v4, v1

    move-object v1, v5

    move-object v5, v6

    move-object v6, v0

    :goto_3
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_c

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$0:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$1:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$2:Ljava/lang/Object;

    iput v8, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->label:I

    invoke-direct {v6, v4, v5, v2}, Lcom/adapty/ui/internal/script/JSStateHandler;->callSetter(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_b

    goto/16 :goto_7

    :cond_b
    :goto_4
    return-object v9

    :cond_c
    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$2;

    invoke-direct {v2, v4}, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$2;-><init>(Ljava/util/List;)V

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v9

    :cond_d
    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/utils/TwoWayBinding;->getVariable()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-lez v6, :cond_e

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v8, 0x0

    invoke-virtual {v5, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    int-to-char v8, v8

    invoke-static {v8}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v8

    const-string v13, "null cannot be cast to non-null type java.lang.String"

    invoke-static {v8, v13}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v13, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v8, v13}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    const-string v13, "toUpperCase(...)"

    invoke-static {v8, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    const-string v8, "substring(...)"

    invoke-static {v5, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    :cond_e
    const-string v6, "set"

    invoke-static {v6, v5}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    sget-object v6, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {v6, v1, v5}, Lcom/adapty/ui/internal/script/JSPathUtils;->buildPath(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    iput-object v0, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$0:Ljava/lang/Object;

    move-object/from16 v6, p1

    iput-object v6, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$1:Ljava/lang/Object;

    iput-object v12, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$2:Ljava/lang/Object;

    iput-object v1, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$3:Ljava/lang/Object;

    iput-object v4, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$4:Ljava/lang/Object;

    iput-object v5, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$5:Ljava/lang/Object;

    iput v7, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->label:I

    invoke-direct {v0, v5, v2}, Lcom/adapty/ui/internal/script/JSStateHandler;->checkSetterExists(Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v3, :cond_f

    goto :goto_7

    :cond_f
    move-object v13, v0

    move-object v8, v1

    move-object v1, v7

    move-object v10, v12

    move-object v7, v4

    move-object v4, v5

    move-object v12, v6

    :goto_5
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_11

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$0:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$1:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$2:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$3:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$4:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$5:Ljava/lang/Object;

    const/4 v1, 0x4

    iput v1, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->label:I

    invoke-direct {v13, v4, v7, v2}, Lcom/adapty/ui/internal/script/JSStateHandler;->callSetter(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_10

    goto :goto_7

    :cond_10
    :goto_6
    return-object v9

    :cond_11
    sget-object v1, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {v12}, Lcom/adapty/ui/internal/utils/TwoWayBinding;->getVariable()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v8, v4}, Lcom/adapty/ui/internal/script/JSPathUtils;->buildPath(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$0:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$1:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$2:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$3:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$4:Ljava/lang/Object;

    iput-object v11, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->L$5:Ljava/lang/Object;

    const/4 v4, 0x5

    iput v4, v2, Lcom/adapty/ui/internal/script/JSStateHandler$setValue$1;->label:I

    invoke-direct {v13, v1, v10, v2}, Lcom/adapty/ui/internal/script/JSStateHandler;->setValueDirectly(Ljava/util/List;Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_12

    :goto_7
    return-object v3

    :cond_12
    :goto_8
    return-object v9
.end method

.method public updateSDKProducts(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;-><init>(Lcom/adapty/ui/internal/script/JSStateHandler;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateHandler;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateHandler;->stateMachine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateHandler$updateSDKProducts$1;->label:I

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->updateSDKProducts(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateHandler;->gson:LTi0;

    const-class v1, Ljava/util/Map;

    invoke-virtual {p2, p1, v1}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "SDKProducts"

    invoke-direct {v0, p2, p1}, Lcom/adapty/ui/internal/script/JSStateHandler;->setStaticValue(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
