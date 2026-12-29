.class public final Lcom/adapty/ui/internal/script/JSStateMachine;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/script/JSStateMachine$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u0000 V2\u00020\u0001:\u0001VB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0013\u0010\u000b\u001a\u00020\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u0011\u001a\u00020\u00102\u0008\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u000cJ\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\nH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u000cJ\u001b\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008 \u0010!J7\u0010\'\u001a\u00020\n2\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u00020#0\"2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\'\u0010(J\u001d\u0010*\u001a\u0004\u0018\u00010\u00012\u0006\u0010)\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008*\u0010!J!\u0010,\u001a\u00020\u00102\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00020#0\"H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008,\u0010-J\u001d\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001f\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008.\u0010!J#\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00081\u00102J\u001b\u00103\u001a\u00020\n2\u0006\u00100\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00083\u0010!J\u001b\u00105\u001a\u00020\n2\u0006\u00104\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00085\u0010!J\u001b\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00087\u0010!J1\u0010:\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000e2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008:\u0010;J1\u0010<\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000e2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008<\u0010;J1\u0010=\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000e2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008=\u0010;J1\u0010>\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000e2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008>\u0010;J\r\u0010?\u001a\u00020\n\u00a2\u0006\u0004\u0008?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u001a\u0010K\u001a\u0008\u0012\u0004\u0012\u00020\n0J8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0016\u0010M\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR*\u0010P\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010O8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010S\"\u0004\u0008T\u0010U\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006W"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/JSStateMachine;",
        "",
        "Landroid/content/Context;",
        "context",
        "Lcom/adapty/ui/internal/script/JSActionBridge;",
        "jsActionBridge",
        "LTi0;",
        "gson",
        "<init>",
        "(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V",
        "LTi2;",
        "initialize",
        "(LyF;)Ljava/lang/Object;",
        "result",
        "",
        "operation",
        "",
        "reportJsErrorIfPresent",
        "(Ljava/lang/Object;Ljava/lang/String;)Z",
        "jsErrorMessage",
        "(Ljava/lang/Object;)Ljava/lang/String;",
        "setupBridgeFunctions",
        "",
        "cause",
        "reportWebViewFallback",
        "(Ljava/lang/Throwable;)V",
        "Lcom/adapty/ui/internal/script/ActionHandler;",
        "handler",
        "setActionHandler",
        "(Lcom/adapty/ui/internal/script/ActionHandler;)V",
        "reset",
        "script",
        "loadScript",
        "(Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "",
        "Lcom/adapty/ui/internal/script/PathComponent;",
        "funcPath",
        "",
        "params",
        "executeAction",
        "(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;",
        "key",
        "getValue",
        "path",
        "hasFunction",
        "(Ljava/util/List;LyF;)Ljava/lang/Object;",
        "executeScript",
        "sdkEnvJson",
        "sdkProductsJson",
        "injectSDKGlobals",
        "(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "updateSDKProducts",
        "eventJson",
        "sendSDKEvent",
        "timerId",
        "invokeTimerCallback",
        "callbackId",
        "response",
        "invokeAlertCallback",
        "(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;",
        "invokePurchaseCallback",
        "invokeRestoreCallback",
        "invokePermissionCallback",
        "close",
        "()V",
        "Landroid/content/Context;",
        "Lcom/adapty/ui/internal/script/JSActionBridge;",
        "LTi0;",
        "Lcom/adapty/ui/internal/script/JSEngine;",
        "jsEngine",
        "Lcom/adapty/ui/internal/script/JSEngine;",
        "LSG;",
        "scope",
        "LSG;",
        "LPA;",
        "initialized",
        "LPA;",
        "freshlyInitialized",
        "Z",
        "Lkotlin/Function0;",
        "onEngineStateLost",
        "Lte0;",
        "getOnEngineStateLost",
        "()Lte0;",
        "setOnEngineStateLost",
        "(Lte0;)V",
        "Companion",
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
.field private static final Companion:Lcom/adapty/ui/internal/script/JSStateMachine$Companion;

.field private static final webViewFallbackReported:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final context:Landroid/content/Context;

.field private volatile freshlyInitialized:Z

.field private final gson:LTi0;

.field private final initialized:LPA;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPA;"
        }
    .end annotation
.end field

.field private final jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

.field private jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

.field private onEngineStateLost:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final scope:LSG;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/script/JSStateMachine$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/script/JSStateMachine;->Companion:Lcom/adapty/ui/internal/script/JSStateMachine$Companion;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    sput-object v0, Lcom/adapty/ui/internal/script/JSStateMachine;->webViewFallbackReported:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jsActionBridge"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "gson"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->context:Landroid/content/Context;

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    iput-object p3, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->gson:LTi0;

    sget-object p1, LJU;->a:LAP;

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->scope:LSG;

    invoke-static {}, LC90;->a()LQA;

    move-result-object p2

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    new-instance p2, Lcom/adapty/ui/internal/script/JSStateMachine$1;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, Lcom/adapty/ui/internal/script/JSStateMachine$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    const/4 v0, 0x3

    invoke-static {p1, p3, p3, p2, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public static final synthetic access$initialize(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine;->initialize(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$setupBridgeFunctions(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine;->setupBridgeFunctions(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final initialize(LyF;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LTi2;->a:LTi2;

    instance-of v1, p1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;

    iget v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->label:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;

    invoke-direct {v1, p0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->result:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->label:I

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v3, :cond_4

    if-eq v3, v6, :cond_3

    if-eq v3, v5, :cond_2

    if-ne v3, v4, :cond_1

    iget-object v1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_6

    :catchall_0
    move-exception p1

    goto/16 :goto_8

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$2:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/script/JSStateMachine;

    iget-object v5, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$1:Ljava/lang/Object;

    check-cast v5, Lcom/adapty/ui/internal/script/JSEngineWebView;

    iget-object v8, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$0:Ljava/lang/Object;

    check-cast v8, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_3

    :catchall_1
    move-exception p1

    move-object v1, v8

    goto/16 :goto_8

    :cond_3
    iget-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$3:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/script/JSStateMachine;

    iget-object v8, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$2:Ljava/lang/Object;

    check-cast v8, Lcom/adapty/ui/internal/script/JSStateMachine;

    iget-object v9, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$1:Ljava/lang/Object;

    check-cast v9, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    iget-object v10, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$0:Ljava/lang/Object;

    check-cast v10, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_1

    :catchall_2
    move-exception p1

    move-object v3, v8

    goto :goto_2

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_3
    new-instance v9, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->context:Landroid/content/Context;

    iget-object v3, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    iget-object v8, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->gson:LTi0;

    invoke-direct {v9, p1, v3, v8}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;-><init>(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    :try_start_4
    iput-object p0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$0:Ljava/lang/Object;

    iput-object v9, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$1:Ljava/lang/Object;

    iput-object p0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$2:Ljava/lang/Object;

    iput-object p0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$3:Ljava/lang/Object;

    iput v6, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->label:I

    invoke-virtual {v9, v1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->initialize(LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    if-ne p1, v2, :cond_5

    goto :goto_5

    :cond_5
    move-object v3, p0

    move-object v8, v3

    move-object v10, v8

    :goto_1
    :try_start_5
    new-instance p1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$2$1;

    invoke-direct {p1, v10, v7}, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$2$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    invoke-virtual {v9, p1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->setOnSandboxDied(Lkotlin/jvm/functions/Function1;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    move-object v8, v10

    goto :goto_4

    :catchall_3
    move-exception p1

    move-object v3, p0

    move-object v10, v3

    :goto_2
    :try_start_6
    sget-object v8, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v11, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$3;

    invoke-direct {v11, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$3;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v8, v11}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    invoke-direct {v10, p1}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportWebViewFallback(Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    :try_start_7
    invoke-virtual {v9}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :catchall_4
    :try_start_8
    new-instance p1, Lcom/adapty/ui/internal/script/JSEngineWebView;

    iget-object v8, v10, Lcom/adapty/ui/internal/script/JSStateMachine;->context:Landroid/content/Context;

    iget-object v9, v10, Lcom/adapty/ui/internal/script/JSStateMachine;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    iget-object v11, v10, Lcom/adapty/ui/internal/script/JSStateMachine;->gson:LTi0;

    invoke-direct {p1, v8, v9, v11}, Lcom/adapty/ui/internal/script/JSEngineWebView;-><init>(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V

    new-instance v8, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$4$1;

    invoke-direct {v8, v10, v7}, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$4$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    invoke-virtual {p1, v8}, Lcom/adapty/ui/internal/script/JSEngineWebView;->setOnRendererGone(Lkotlin/jvm/functions/Function1;)V

    iput-object v10, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$0:Ljava/lang/Object;

    iput-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$1:Ljava/lang/Object;

    iput-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$2:Ljava/lang/Object;

    iput-object v7, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$3:Ljava/lang/Object;

    iput v5, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->label:I

    invoke-virtual {p1, v1}, Lcom/adapty/ui/internal/script/JSEngineWebView;->initialize(LyF;)Ljava/lang/Object;

    move-result-object v5
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    if-ne v5, v2, :cond_6

    goto :goto_5

    :cond_6
    move-object v5, p1

    move-object v8, v10

    :goto_3
    move-object v9, v5

    :goto_4
    :try_start_9
    iput-object v9, v3, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    iput-object v8, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$0:Ljava/lang/Object;

    iput-object v7, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$1:Ljava/lang/Object;

    iput-object v7, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$2:Ljava/lang/Object;

    iput-object v7, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->L$3:Ljava/lang/Object;

    iput v4, v1, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$1;->label:I

    invoke-direct {v8, v1}, Lcom/adapty/ui/internal/script/JSStateMachine;->setupBridgeFunctions(LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    if-ne p1, v2, :cond_7

    :goto_5
    return-object v2

    :cond_7
    move-object v1, v8

    :goto_6
    :try_start_a
    iput-boolean v6, v1, Lcom/adapty/ui/internal/script/JSStateMachine;->freshlyInitialized:Z
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :goto_7
    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    check-cast p1, LQA;

    invoke-virtual {p1, v0}, LnB0;->T(Ljava/lang/Object;)Z

    goto :goto_9

    :catchall_5
    move-exception p1

    move-object v1, v10

    goto :goto_8

    :catchall_6
    move-exception p1

    move-object v1, p0

    :goto_8
    :try_start_b
    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$5;

    invoke-direct {v3, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$initialize$5;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    goto :goto_7

    :goto_9
    return-object v0

    :catchall_7
    move-exception p1

    iget-object v1, v1, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    check-cast v1, LQA;

    invoke-virtual {v1, v0}, LnB0;->T(Ljava/lang/Object;)Z

    throw p1
.end method

.method private final jsErrorMessage(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    instance-of v0, p1, Ljava/util/Map;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Ljava/util/Map;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    const-string v0, "__adapty_js_error__"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    instance-of v0, p1, Ljava/lang/String;

    if-eqz v0, :cond_2

    check-cast p1, Ljava/lang/String;

    return-object p1

    :cond_2
    return-object v1
.end method

.method private final reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z
    .locals 2

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine;->jsErrorMessage(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$reportJsErrorIfPresent$1;

    invoke-direct {v1, p2, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$reportJsErrorIfPresent$1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    invoke-virtual {p2, p1}, Lcom/adapty/ui/internal/script/JSActionBridge;->onJsError(Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method

.method private final reportWebViewFallback(Ljava/lang/Throwable;)V
    .locals 5

    sget-object v0, Lcom/adapty/ui/internal/script/JSStateMachine;->webViewFallbackReported:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    const-string v1, "base"

    const-class v2, Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    sget-object v1, Lcom/adapty/internal/data/models/AnalyticsEvent$InternalEventData;->Companion:Lcom/adapty/internal/data/models/AnalyticsEvent$InternalEventData$Companion;

    const-string v2, "webview_js_engine_fallback"

    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object p1

    const/16 v4, 0xc8

    invoke-static {v4, p1}, Lx12;->k1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Lcom/adapty/internal/data/models/AnalyticsEvent$InternalEventData$Companion;->create(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/models/AnalyticsEvent$InternalEventData;

    move-result-object p1

    const/4 v1, 0x2

    invoke-static {v0, p1, v3, v1, v3}, Lcom/adapty/internal/data/cloud/AnalyticsTracker$DefaultImpls;->trackSystemEvent$default(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    return-void
.end method

.method private final setupBridgeFunctions(LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "function log(message) {\n    const rpc = { method: \'logMessageFromJS\', params: [message, \'DEBUG\'] };\n    postToHost(rpc);\n}\n\n// SDK object - provides functions that call back to Kotlin\nvar SDK = {};\n\nSDK.openUrl = function(params) {\n    const rpc = { method: \'SDK.openUrl\', params: params };\n    postToHost(rpc);\n};\n\nSDK.userCustomAction = function(params) {\n    const rpc = { method: \'SDK.userCustomAction\', params: params };\n    postToHost(rpc);\n};\n\nvar __adapty_purchase_callbacks__ = {};\nvar __adapty_purchase_seq__ = 0;\nSDK.purchaseProduct = function(params) {\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== \'callback\') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === \'function\') {\n        var cbId = \'__purchase_\' + (++__adapty_purchase_seq__);\n        __adapty_purchase_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: \'SDK.purchaseProduct\', params: rpcParams };\n    postToHost(rpc);\n};\n\nSDK.webPurchaseProduct = function(params) {\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== \'callback\') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === \'function\') {\n        var cbId = \'__purchase_\' + (++__adapty_purchase_seq__);\n        __adapty_purchase_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: \'SDK.webPurchaseProduct\', params: rpcParams };\n    postToHost(rpc);\n};\n\nvar __adapty_restore_callbacks__ = {};\nvar __adapty_restore_seq__ = 0;\nSDK.restorePurchases = function(params) {\n    params = params || {};\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== \'callback\') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === \'function\') {\n        var cbId = \'__restore_\' + (++__adapty_restore_seq__);\n        __adapty_restore_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: \'SDK.restorePurchases\', params: rpcParams };\n    postToHost(rpc);\n};\nfunction __adapty_invoke_purchase_callback__(callbackId, response) {\n    var cb = __adapty_purchase_callbacks__[callbackId];\n    if (typeof cb === \'function\') {\n        cb(response);\n        delete __adapty_purchase_callbacks__[callbackId];\n    }\n}\nfunction __adapty_invoke_restore_callback__(callbackId, response) {\n    var cb = __adapty_restore_callbacks__[callbackId];\n    if (typeof cb === \'function\') {\n        cb(response);\n        delete __adapty_restore_callbacks__[callbackId];\n    }\n}\n\nSDK.closeAll = function(params) {\n    const rpc = { method: \'SDK.closeAll\', params: params || {} };\n    postToHost(rpc);\n};\n\nSDK.onSelectProduct = function(params) {\n    const rpc = { method: \'SDK.onSelectProduct\', params: params };\n    postToHost(rpc);\n};\n\nSDK.log = function(params) {\n    const rpc = { method: \'logMessageFromJS\', params: [params.message, params.level || \'DEBUG\'] };\n    postToHost(rpc);\n};\n\n// Screen functions\nSDK.openScreen = function(params) {\n    const rpc = { method: \'SDK.openScreen\', params: params };\n    postToHost(rpc);\n}\n\nSDK.closeScreen = function(params) {\n    const rpc = { method: \'SDK.closeScreen\', params: params || {} };\n    postToHost(rpc);\n}\n\nSDK.moveScroll = function(params) {\n    const rpc = { method: \'SDK.moveScroll\', params: params };\n    postToHost(rpc);\n}\n\nSDK.changeFocus = function(params) {\n    const rpc = { method: \'SDK.changeFocus\', params: params };\n    postToHost(rpc);\n}\n\nvar __adapty_timer_callbacks__ = {};\nSDK.setTimer = function(params) {\n    if (typeof params.callback === \'function\') {\n        __adapty_timer_callbacks__[params.id] = params.callback;\n    }\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== \'callback\') rpcParams[k] = params[k];\n    }\n    const rpc = { method: \'SDK.setTimer\', params: rpcParams };\n    postToHost(rpc);\n}\nfunction __adapty_invoke_timer_callback__(timerId) {\n    var cb = __adapty_timer_callbacks__[timerId];\n    if (typeof cb === \'function\') {\n        delete __adapty_timer_callbacks__[timerId];\n        cb({ timerId: timerId });\n    }\n}\n\n// SDK.sendAnalyticsEvent / SDK.sendEvents / SDK.showAppRate \u2014 fire-and-forget\nSDK.sendAnalyticsEvent = function(params) {\n    const rpc = { method: \'SDK.sendAnalyticsEvent\', params: params || {} };\n    postToHost(rpc);\n}\nSDK.sendEvents = function(params) {\n    const rpc = { method: \'SDK.sendEvents\', params: params || {} };\n    postToHost(rpc);\n}\nSDK.showAppRate = function(params) {\n    const rpc = { method: \'SDK.showAppRate\', params: params || {} };\n    postToHost(rpc);\n}\n\n// SDK.showAlertDialog \u2014 callback receives { actionId: string|null }\nvar __adapty_alert_callbacks__ = {};\nvar __adapty_alert_seq__ = 0;\nSDK.showAlertDialog = function(params) {\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== \'callback\') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === \'function\') {\n        var cbId = \'__alert_\' + (++__adapty_alert_seq__);\n        __adapty_alert_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: \'SDK.showAlertDialog\', params: rpcParams };\n    postToHost(rpc);\n}\nfunction __adapty_invoke_alert_callback__(callbackId, response) {\n    var cb = __adapty_alert_callbacks__[callbackId];\n    if (typeof cb === \'function\') {\n        cb(response);\n        delete __adapty_alert_callbacks__[callbackId];\n    }\n}\n\n// SDK.showRequestPermission \u2014 callback receives { permission, customArgs?, result, detailResult? }\nvar __adapty_perm_callbacks__ = {};\nvar __adapty_perm_seq__ = 0;\nSDK.showRequestPermission = function(params) {\n    var rpcParams = {};\n    for (var k in params) {\n        if (k !== \'callback\') rpcParams[k] = params[k];\n    }\n    if (typeof params.callback === \'function\') {\n        var cbId = \'__perm_\' + (++__adapty_perm_seq__);\n        __adapty_perm_callbacks__[cbId] = params.callback;\n        rpcParams.__callback_id__ = cbId;\n    }\n    const rpc = { method: \'SDK.showRequestPermission\', params: rpcParams };\n    postToHost(rpc);\n}\nfunction __adapty_invoke_permission_callback__(callbackId, response) {\n    var cb = __adapty_perm_callbacks__[callbackId];\n    if (typeof cb === \'function\') {\n        cb(response);\n        delete __adapty_perm_callbacks__[callbackId];\n    }\n}\n\n// Restore-replay gate: while a saved flow state is being restored,\n// the initial script is re-run only to re-create its functions and\n// classes \u2014 its top-level SDK side effects (openScreen, setTimer, ...)\n// must not fire. Gating inside the SDK functions (rather than dropping\n// RPCs on the Kotlin side) keeps the window race-free: the flag flips\n// in the same JS execution sequence as the script replay.\nvar __adapty_suppress_actions__ = false;\n(function() {\n    var gated = [\'openUrl\',\'userCustomAction\',\'purchaseProduct\',\'webPurchaseProduct\',\n                 \'restorePurchases\',\'closeAll\',\'onSelectProduct\',\'openScreen\',\'closeScreen\',\n                 \'moveScroll\',\'changeFocus\',\'setTimer\',\'sendAnalyticsEvent\',\'sendEvents\',\n                 \'showAppRate\',\'showAlertDialog\',\'showRequestPermission\'];\n    for (var i = 0; i < gated.length; i++) {\n        (function(name) {\n            var real = SDK[name];\n            SDK[name] = function(params) {\n                if (__adapty_suppress_actions__) return;\n                return real(params);\n            };\n        })(gated[i]);\n    }\n})();\n\n// Snapshot global keys before user script loads so refreshStateCache\n// can distinguish user-defined variables from browser/engine built-ins.\nvar __adapty_baseline_keys__ = {};\n(function() {\n    var g = (typeof globalThis !== \'undefined\') ? globalThis : this;\n    var names = Object.getOwnPropertyNames(g);\n    for (var i = 0; i < names.length; i++) __adapty_baseline_keys__[names[i]] = 1;\n    __adapty_baseline_keys__[\'__adapty_baseline_keys__\'] = 1;\n})();"

    :try_start_1
    iget-object v2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-eqz v2, :cond_3

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$1;->label:I

    invoke-interface {v2, p1, v0}, Lcom/adapty/ui/internal/script/JSEngine;->loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v1, :cond_3

    return-object v1

    :goto_1
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$2;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$setupBridgeFunctions$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_3
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method


# virtual methods
.method public final close()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    instance-of v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->close()V

    return-void

    :cond_0
    instance-of v1, v0, Lcom/adapty/ui/internal/script/JSEngineWebView;

    if-eqz v1, :cond_1

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/script/JSEngineWebView;->close()V

    :cond_1
    return-void
.end method

.method public final executeAction(Ljava/util/List;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .locals 14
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

    move-object/from16 v0, p3

    const-string v1, "action \'"

    instance-of v2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;

    iget v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;

    invoke-direct {v2, p0, v0}, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object v0, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->label:I

    const/4 v5, 0x2

    const/4 v6, 0x1

    sget-object v7, LTi2;->a:LTi2;

    if-eqz v4, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    iget-object v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$1:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    iget-object v2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception v0

    goto/16 :goto_4

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$2:Ljava/lang/Object;

    check-cast v4, Ljava/util/Map;

    iget-object v6, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$1:Ljava/lang/Object;

    check-cast v6, Ljava/util/List;

    iget-object v8, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$0:Ljava/lang/Object;

    check-cast v8, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    move-object v0, v8

    move-object v8, v4

    move-object v4, v6

    goto :goto_1

    :cond_3
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$0:Ljava/lang/Object;

    move-object v4, p1

    iput-object v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$1:Ljava/lang/Object;

    move-object/from16 v8, p2

    iput-object v8, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$2:Ljava/lang/Object;

    iput v6, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->label:I

    check-cast v0, LQA;

    invoke-virtual {v0, v2}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_4

    goto :goto_2

    :cond_4
    move-object v0, p0

    :goto_1
    iget-object v6, v0, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez v6, :cond_5

    return-object v7

    :cond_5
    iget-object v9, v0, Lcom/adapty/ui/internal/script/JSStateMachine;->gson:LTi0;

    invoke-virtual {v9, v8}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    sget-object v9, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    const-string v10, "paramsJson"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9, v4, v8}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateCallScript(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    :try_start_1
    iput-object v0, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$0:Ljava/lang/Object;

    iput-object v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$1:Ljava/lang/Object;

    const/4 v9, 0x0

    iput-object v9, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->L$2:Ljava/lang/Object;

    iput v5, v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$1;->label:I

    invoke-interface {v6, v8, v2}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    if-ne v2, v3, :cond_6

    :goto_2
    return-object v3

    :cond_6
    move-object v3, v2

    move-object v2, v0

    move-object v0, v3

    move-object v3, v4

    :goto_3
    :try_start_2
    move-object v8, v3

    check-cast v8, Ljava/lang/Iterable;

    const-string v9, "."

    sget-object v12, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$2;->INSTANCE:Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$2;

    const/16 v13, 0x1e

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v8 .. v13}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\'"

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v0, v1}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object v7

    :catch_1
    move-exception v0

    move-object v3, v4

    :goto_4
    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$3;

    invoke-direct {v2, v3, v0}, Lcom/adapty/ui/internal/script/JSStateMachine$executeAction$3;-><init>(Ljava/util/List;Ljava/lang/Exception;)V

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v7
.end method

.method public final executeScript(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->L$1:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->label:I

    check-cast p2, LQA;

    invoke-virtual {p2, v0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p2, p1

    move-object p1, p0

    :goto_1
    iget-object v2, p1, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez v2, :cond_5

    return-object v5

    :cond_5
    :try_start_1
    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->L$0:Ljava/lang/Object;

    iput-object v5, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$1;->label:I

    invoke-interface {v2, p2, v0}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    :goto_3
    const-string v0, "executeScript"

    invoke-direct {p1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z

    move-result p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz p1, :cond_7

    return-object v5

    :cond_7
    return-object p2

    :goto_4
    sget-object p2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$2;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$executeScript$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v5
.end method

.method public final getOnEngineStateLost()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->onEngineStateLost:Lte0;

    return-object v0
.end method

.method public final getValue(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_4

    :catch_1
    move-exception p1

    goto :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->L$1:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->label:I

    check-cast p2, LQA;

    invoke-virtual {p2, v0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p2, p1

    move-object p1, p0

    :goto_1
    iget-object v2, p1, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez v2, :cond_5

    return-object v5

    :cond_5
    :try_start_1
    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->L$0:Ljava/lang/Object;

    iput-object v5, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$1;->label:I

    invoke-interface {v2, p2, v0}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    :goto_3
    const-string v0, "getValue"

    invoke-direct {p1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z

    move-result p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz p1, :cond_7

    return-object v5

    :cond_7
    return-object p2

    :goto_4
    sget-object p2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$2;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$getValue$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v5

    :goto_5
    throw p1
.end method

.method public final hasFunction(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 13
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

    const-string v0, "hasFunction \'"

    instance-of v1, p2, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;

    if-eqz v1, :cond_0

    move-object v1, p2

    check-cast v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;

    iget v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->label:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;

    invoke-direct {v1, p0, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->result:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->label:I

    const/4 v4, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v6, :cond_2

    if-ne v3, v5, :cond_1

    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    iget-object v1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    move-object p2, v0

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    iget-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->L$0:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->L$0:Ljava/lang/Object;

    iput-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->L$1:Ljava/lang/Object;

    iput v6, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->label:I

    check-cast p2, LQA;

    invoke-virtual {p2, v1}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v2, :cond_4

    goto :goto_2

    :cond_4
    move-object v3, p0

    :goto_1
    iget-object p2, v3, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez p2, :cond_5

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_5
    :try_start_1
    sget-object v7, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {v7, p1}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateHasFunctionScript(Ljava/util/List;)Ljava/lang/String;

    move-result-object v7

    iput-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->L$0:Ljava/lang/Object;

    iput-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->L$1:Ljava/lang/Object;

    iput v5, v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$1;->label:I

    invoke-interface {p2, v7, v1}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v2, :cond_6

    :goto_2
    return-object v2

    :cond_6
    move-object v1, v3

    :goto_3
    move-object v7, p1

    check-cast v7, Ljava/lang/Iterable;

    const-string v8, "."

    sget-object v11, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$2;->INSTANCE:Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$2;

    const/16 v12, 0x1e

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v7 .. v12}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\'"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_7
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    const-string v0, "true"

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz p1, :cond_9

    :cond_8
    move v4, v6

    goto :goto_5

    :goto_4
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$3;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$hasFunction$3;-><init>(Ljava/util/List;Ljava/lang/Exception;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_9
    :goto_5
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final injectSDKGlobals(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 7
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

    const-string v0, "\n                var __sdkEnv__ = "

    instance-of v1, p3, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;

    if-eqz v1, :cond_0

    move-object v1, p3

    check-cast v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;

    iget v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->label:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;

    invoke-direct {v1, p0, p3}, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->result:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->label:I

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v6, :cond_2

    if-ne v3, v5, :cond_1

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->L$2:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Ljava/lang/String;

    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->L$0:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->L$0:Ljava/lang/Object;

    iput-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->L$1:Ljava/lang/Object;

    iput-object p2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->L$2:Ljava/lang/Object;

    iput v6, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->label:I

    check-cast p3, LQA;

    invoke-virtual {p3, v1}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v2, :cond_4

    goto :goto_2

    :cond_4
    move-object v3, p0

    :goto_1
    iget-object p3, v3, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez p3, :cond_5

    return-object v4

    :cond_5
    :try_start_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "; Object.freeze(__sdkEnv__);\n                Object.defineProperty(globalThis, \'SDKEnv\', { value: __sdkEnv__, writable: false, configurable: false, enumerable: false });\n                var __sdkProducts__ = "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "; Object.freeze(__sdkProducts__);\n                Object.defineProperty(globalThis, \'SDKProducts\', { value: __sdkProducts__, writable: false, configurable: true, enumerable: false });\n            "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    iput-object p2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->L$0:Ljava/lang/Object;

    iput-object p2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->L$1:Ljava/lang/Object;

    iput-object p2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->L$2:Ljava/lang/Object;

    iput v5, v1, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$1;->label:I

    invoke-interface {p3, p1, v1}, Lcom/adapty/ui/internal/script/JSEngine;->loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v2, :cond_6

    :goto_2
    return-object v2

    :goto_3
    sget-object p2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance p3, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$2;

    invoke-direct {p3, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$injectSDKGlobals$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {p2, p3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_6
    :goto_4
    return-object v4
.end method

.method public final invokeAlertCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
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
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "alert callback \'"

    const-string v1, "__adapty_invoke_alert_callback__(\""

    instance-of v2, p3, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;

    if-eqz v2, :cond_0

    move-object v2, p3

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;

    iget v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;

    invoke-direct {v2, p0, p3}, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->label:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$0:Ljava/lang/Object;

    check-cast p2, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception p2

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$2:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Ljava/util/Map;

    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object p3, p2

    move-object p2, v4

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$1:Ljava/lang/Object;

    iput-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$2:Ljava/lang/Object;

    iput v7, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->label:I

    check-cast p3, LQA;

    invoke-virtual {p3, v2}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v3, :cond_4

    goto :goto_2

    :cond_4
    move-object p3, p2

    move-object p2, p0

    :goto_1
    iget-object v4, p2, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez v4, :cond_5

    return-object v5

    :cond_5
    :try_start_1
    const-string v7, "\\"

    const-string v8, "\\\\"

    invoke-static {p1, v7, v8}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "\""

    const-string v9, "\\\""

    invoke-static {v7, v8, v9}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v8, p2, Lcom/adapty/ui/internal/script/JSStateMachine;->gson:LTi0;

    invoke-virtual {v8, p3}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\", "

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ")"

    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    iput-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$1:Ljava/lang/Object;

    const/4 v1, 0x0

    iput-object v1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->L$2:Ljava/lang/Object;

    iput v6, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$1;->label:I

    invoke-interface {v4, p3, v2}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v3, :cond_6

    :goto_2
    return-object v3

    :cond_6
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\'"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, p3, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v5

    :goto_4
    sget-object p3, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$2;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$invokeAlertCallback$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {p3, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v5
.end method

.method public final invokePermissionCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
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
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "permission callback \'"

    const-string v1, "__adapty_invoke_permission_callback__(\""

    instance-of v2, p3, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;

    if-eqz v2, :cond_0

    move-object v2, p3

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;

    iget v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;

    invoke-direct {v2, p0, p3}, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->label:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$0:Ljava/lang/Object;

    check-cast p2, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception p2

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$2:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Ljava/util/Map;

    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object p3, p2

    move-object p2, v4

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$1:Ljava/lang/Object;

    iput-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$2:Ljava/lang/Object;

    iput v7, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->label:I

    check-cast p3, LQA;

    invoke-virtual {p3, v2}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v3, :cond_4

    goto :goto_2

    :cond_4
    move-object p3, p2

    move-object p2, p0

    :goto_1
    iget-object v4, p2, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez v4, :cond_5

    return-object v5

    :cond_5
    :try_start_1
    const-string v7, "\\"

    const-string v8, "\\\\"

    invoke-static {p1, v7, v8}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "\""

    const-string v9, "\\\""

    invoke-static {v7, v8, v9}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v8, p2, Lcom/adapty/ui/internal/script/JSStateMachine;->gson:LTi0;

    invoke-virtual {v8, p3}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\", "

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ")"

    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    iput-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$1:Ljava/lang/Object;

    const/4 v1, 0x0

    iput-object v1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->L$2:Ljava/lang/Object;

    iput v6, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$1;->label:I

    invoke-interface {v4, p3, v2}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v3, :cond_6

    :goto_2
    return-object v3

    :cond_6
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\'"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, p3, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v5

    :goto_4
    sget-object p3, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$2;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$invokePermissionCallback$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {p3, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v5
.end method

.method public final invokePurchaseCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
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
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "purchase callback \'"

    const-string v1, "__adapty_invoke_purchase_callback__(\""

    instance-of v2, p3, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;

    if-eqz v2, :cond_0

    move-object v2, p3

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;

    iget v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;

    invoke-direct {v2, p0, p3}, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->label:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$0:Ljava/lang/Object;

    check-cast p2, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception p2

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$2:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Ljava/util/Map;

    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object p3, p2

    move-object p2, v4

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$1:Ljava/lang/Object;

    iput-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$2:Ljava/lang/Object;

    iput v7, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->label:I

    check-cast p3, LQA;

    invoke-virtual {p3, v2}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v3, :cond_4

    goto :goto_2

    :cond_4
    move-object p3, p2

    move-object p2, p0

    :goto_1
    iget-object v4, p2, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez v4, :cond_5

    return-object v5

    :cond_5
    :try_start_1
    const-string v7, "\\"

    const-string v8, "\\\\"

    invoke-static {p1, v7, v8}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "\""

    const-string v9, "\\\""

    invoke-static {v7, v8, v9}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v8, p2, Lcom/adapty/ui/internal/script/JSStateMachine;->gson:LTi0;

    invoke-virtual {v8, p3}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\", "

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ")"

    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    iput-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$1:Ljava/lang/Object;

    const/4 v1, 0x0

    iput-object v1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->L$2:Ljava/lang/Object;

    iput v6, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$1;->label:I

    invoke-interface {v4, p3, v2}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v3, :cond_6

    :goto_2
    return-object v3

    :cond_6
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\'"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, p3, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v5

    :goto_4
    sget-object p3, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$2;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$invokePurchaseCallback$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {p3, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v5
.end method

.method public final invokeRestoreCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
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
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "restore callback \'"

    const-string v1, "__adapty_invoke_restore_callback__(\""

    instance-of v2, p3, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;

    if-eqz v2, :cond_0

    move-object v2, p3

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;

    iget v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;

    invoke-direct {v2, p0, p3}, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->label:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$0:Ljava/lang/Object;

    check-cast p2, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception p2

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$2:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Ljava/util/Map;

    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object p3, p2

    move-object p2, v4

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$1:Ljava/lang/Object;

    iput-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$2:Ljava/lang/Object;

    iput v7, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->label:I

    check-cast p3, LQA;

    invoke-virtual {p3, v2}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v3, :cond_4

    goto :goto_2

    :cond_4
    move-object p3, p2

    move-object p2, p0

    :goto_1
    iget-object v4, p2, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez v4, :cond_5

    return-object v5

    :cond_5
    :try_start_1
    const-string v7, "\\"

    const-string v8, "\\\\"

    invoke-static {p1, v7, v8}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "\""

    const-string v9, "\\\""

    invoke-static {v7, v8, v9}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v8, p2, Lcom/adapty/ui/internal/script/JSStateMachine;->gson:LTi0;

    invoke-virtual {v8, p3}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\", "

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ")"

    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    iput-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$1:Ljava/lang/Object;

    const/4 v1, 0x0

    iput-object v1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->L$2:Ljava/lang/Object;

    iput v6, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$1;->label:I

    invoke-interface {v4, p3, v2}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v3, :cond_6

    :goto_2
    return-object v3

    :cond_6
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\'"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, p3, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v5

    :goto_4
    sget-object p3, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$2;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$invokeRestoreCallback$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {p3, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v5
.end method

.method public final invokeTimerCallback(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "timer callback \'"

    const-string v1, "__adapty_invoke_timer_callback__(\""

    instance-of v2, p2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;

    if-eqz v2, :cond_0

    move-object v2, p2

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;

    iget v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;

    invoke-direct {v2, p0, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p2, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->label:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception p2

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->L$1:Ljava/lang/Object;

    iput v7, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->label:I

    check-cast p2, LQA;

    invoke-virtual {p2, v2}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v3, :cond_4

    goto :goto_2

    :cond_4
    move-object v4, p0

    :goto_1
    iget-object p2, v4, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez p2, :cond_5

    return-object v5

    :cond_5
    :try_start_1
    const-string v7, "\\"

    const-string v8, "\\\\"

    invoke-static {p1, v7, v8}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "\""

    const-string v9, "\\\""

    invoke-static {v7, v8, v9}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\")"

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v4, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->L$0:Ljava/lang/Object;

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->L$1:Ljava/lang/Object;

    iput v6, v2, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$1;->label:I

    invoke-interface {p2, v1, v2}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v3, :cond_6

    :goto_2
    return-object v3

    :cond_6
    move-object v1, v4

    :goto_3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\'"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine;->reportJsErrorIfPresent(Ljava/lang/Object;Ljava/lang/String;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v5

    :goto_4
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$2;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$invokeTimerCallback$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v5
.end method

.method public final loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;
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

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-exception p2

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->L$1:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->label:I

    check-cast p2, LQA;

    invoke-virtual {p2, v0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p2, p1

    move-object p1, p0

    :goto_1
    const/4 v2, 0x0

    iput-boolean v2, p1, Lcom/adapty/ui/internal/script/JSStateMachine;->freshlyInitialized:Z

    :try_start_1
    iget-object v2, p1, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-eqz v2, :cond_6

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->L$0:Ljava/lang/Object;

    const/4 v4, 0x0

    iput-object v4, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$1;->label:I

    invoke-interface {v2, p2, v0}, Lcom/adapty/ui/internal/script/JSEngine;->loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v1, :cond_6

    :goto_2
    return-object v1

    :goto_3
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$2;

    invoke-direct {v1, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$loadScript$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    invoke-static {p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidxKt;->isSandboxDead(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object p1, p1, Lcom/adapty/ui/internal/script/JSStateMachine;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_5
    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/script/JSActionBridge;->onJsError(Ljava/lang/String;)V

    :cond_6
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final reset(LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LTi2;->a:LTi2;

    instance-of v1, p1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;

    iget v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->label:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;

    invoke-direct {v1, p0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->result:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->label:I

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v3, :cond_4

    if-eq v3, v6, :cond_3

    if-eq v3, v5, :cond_2

    if-ne v3, v4, :cond_1

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    move-exception p1

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->L$0:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :cond_3
    iget-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->L$0:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/script/JSActionBridge;->reset()V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->L$0:Ljava/lang/Object;

    iput v6, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->label:I

    check-cast p1, LQA;

    invoke-virtual {p1, v1}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_5

    goto :goto_3

    :cond_5
    move-object v3, p0

    :goto_1
    iget-boolean p1, v3, Lcom/adapty/ui/internal/script/JSStateMachine;->freshlyInitialized:Z

    if-eqz p1, :cond_6

    const/4 p1, 0x0

    iput-boolean p1, v3, Lcom/adapty/ui/internal/script/JSStateMachine;->freshlyInitialized:Z

    return-object v0

    :cond_6
    :try_start_2
    iget-object p1, v3, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-eqz p1, :cond_7

    iput-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->L$0:Ljava/lang/Object;

    iput v5, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->label:I

    invoke-interface {p1, v1}, Lcom/adapty/ui/internal/script/JSEngine;->reset(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_7

    goto :goto_3

    :cond_7
    :goto_2
    const/4 p1, 0x0

    iput-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->L$0:Ljava/lang/Object;

    iput v4, v1, Lcom/adapty/ui/internal/script/JSStateMachine$reset$1;->label:I

    invoke-direct {v3, v1}, Lcom/adapty/ui/internal/script/JSStateMachine;->setupBridgeFunctions(LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-ne p1, v2, :cond_8

    :goto_3
    return-object v2

    :goto_4
    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/script/JSStateMachine$reset$2;

    invoke-direct {v2, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$reset$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_8
    :goto_5
    return-object v0
.end method

.method public final sendSDKEvent(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "\n                if (typeof handleSDKEvent === \'function\') { handleSDKEvent("

    instance-of v1, p2, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;

    if-eqz v1, :cond_0

    move-object v1, p2

    check-cast v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;

    iget v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->label:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;

    invoke-direct {v1, p0, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->result:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->label:I

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v6, :cond_2

    if-ne v3, v5, :cond_1

    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSStateMachine;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception p1

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->L$0:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->L$0:Ljava/lang/Object;

    iput-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->L$1:Ljava/lang/Object;

    iput v6, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->label:I

    check-cast p2, LQA;

    invoke-virtual {p2, v1}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v2, :cond_4

    goto :goto_2

    :cond_4
    move-object v3, p0

    :goto_1
    iget-object p2, v3, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez p2, :cond_5

    return-object v4

    :cond_5
    :try_start_1
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "); true; } else { false; }\n            "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->L$0:Ljava/lang/Object;

    iput-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->L$1:Ljava/lang/Object;

    iput v5, v1, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$1;->label:I

    invoke-interface {p2, v0, v1}, Lcom/adapty/ui/internal/script/JSEngine;->execute(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v2, :cond_6

    :goto_2
    return-object v2

    :cond_6
    move-object v0, v3

    :goto_3
    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/script/JSStateMachine;->jsErrorMessage(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_7

    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance p2, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$2;

    invoke-direct {p2, v0}, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$2;-><init>(Ljava/lang/String;)V

    invoke-static {p1, p2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    goto :goto_5

    :cond_7
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    const-string v0, "true"

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_8

    sget-object p2, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$3;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$3;-><init>(Ljava/lang/String;)V

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_5

    :goto_4
    sget-object p2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$4;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$sendSDKEvent$4;-><init>(Ljava/lang/Exception;)V

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_8
    :goto_5
    return-object v4
.end method

.method public final setActionHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/script/JSActionBridge;->setActionHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V

    return-void
.end method

.method public final setOnEngineStateLost(Lte0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->onEngineStateLost:Lte0;

    return-void
.end method

.method public final updateSDKProducts(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "\n                var __sdkProducts__ = "

    instance-of v1, p2, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;

    if-eqz v1, :cond_0

    move-object v1, p2

    check-cast v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;

    iget v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->label:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;

    invoke-direct {v1, p0, p2}, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LyF;)V

    :goto_0
    iget-object p2, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->result:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->label:I

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v6, :cond_2

    if-ne v3, v5, :cond_1

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v3, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->L$0:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/script/JSStateMachine;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSStateMachine;->initialized:LPA;

    iput-object p0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->L$0:Ljava/lang/Object;

    iput-object p1, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->L$1:Ljava/lang/Object;

    iput v6, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->label:I

    check-cast p2, LQA;

    invoke-virtual {p2, v1}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v2, :cond_4

    goto :goto_2

    :cond_4
    move-object v3, p0

    :goto_1
    iget-object p2, v3, Lcom/adapty/ui/internal/script/JSStateMachine;->jsEngine:Lcom/adapty/ui/internal/script/JSEngine;

    if-nez p2, :cond_5

    return-object v4

    :cond_5
    :try_start_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "; Object.freeze(__sdkProducts__);\n                Object.defineProperty(globalThis, \'SDKProducts\', { value: __sdkProducts__, writable: false, configurable: true, enumerable: false });\n            "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    iput-object v0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->L$0:Ljava/lang/Object;

    iput-object v0, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->L$1:Ljava/lang/Object;

    iput v5, v1, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$1;->label:I

    invoke-interface {p2, p1, v1}, Lcom/adapty/ui/internal/script/JSEngine;->loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v2, :cond_6

    :goto_2
    return-object v2

    :goto_3
    sget-object p2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$2;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/script/JSStateMachine$updateSDKProducts$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_6
    :goto_4
    return-object v4
.end method
