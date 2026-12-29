.class public Lcom/swmansion/worklets/AndroidUIScheduler;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final c:Lk5;

.field private final mHybridData:Lcom/facebook/jni/HybridData;
    .annotation build LkV;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/swmansion/worklets/AndroidUIScheduler;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Lk5;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lk5;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lcom/swmansion/worklets/AndroidUIScheduler;->c:Lk5;

    invoke-direct {p0}, Lcom/swmansion/worklets/AndroidUIScheduler;->initHybrid()Lcom/facebook/jni/HybridData;

    move-result-object v0

    iput-object v0, p0, Lcom/swmansion/worklets/AndroidUIScheduler;->mHybridData:Lcom/facebook/jni/HybridData;

    iput-object p1, p0, Lcom/swmansion/worklets/AndroidUIScheduler;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-void
.end method

.method private native initHybrid()Lcom/facebook/jni/HybridData;
.end method

.method private scheduleTriggerOnUI()V
    .locals 2
    .annotation build LkV;
    .end annotation

    new-instance v0, Lgb;

    iget-object v1, p0, Lcom/swmansion/worklets/AndroidUIScheduler;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getExceptionHandler()Lcom/facebook/react/bridge/JSExceptionHandler;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lgb;-><init>(Lcom/swmansion/worklets/AndroidUIScheduler;Lcom/facebook/react/bridge/JSExceptionHandler;)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method


# virtual methods
.method public native invalidate()V
.end method

.method public native triggerUI()V
.end method
