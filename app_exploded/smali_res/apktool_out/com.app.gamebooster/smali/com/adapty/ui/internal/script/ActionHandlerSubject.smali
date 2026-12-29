.class final Lcom/adapty/ui/internal/script/ActionHandlerSubject;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0003J\u0017\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00052\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0012\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0015\u0010\u0003R&\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00120\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/ActionHandlerSubject;",
        "",
        "<init>",
        "()V",
        "Lkotlin/Function0;",
        "LTi2;",
        "action",
        "executeOnMain",
        "(Lte0;)V",
        "drainQueueIfNeeded",
        "Lcom/adapty/ui/internal/script/ActionHandler;",
        "handler",
        "drainQueue",
        "(Lcom/adapty/ui/internal/script/ActionHandler;)V",
        "clearQueue",
        "setHandler",
        "getHandler",
        "()Lcom/adapty/ui/internal/script/ActionHandler;",
        "Lkotlin/Function1;",
        "execute",
        "(Lkotlin/jvm/functions/Function1;)V",
        "reset",
        "Ljava/util/concurrent/LinkedBlockingQueue;",
        "actionQueue",
        "Ljava/util/concurrent/LinkedBlockingQueue;",
        "Ljava/util/concurrent/atomic/AtomicReference;",
        "handlerRef",
        "Ljava/util/concurrent/atomic/AtomicReference;",
        "",
        "MAX_QUEUE_SIZE",
        "I",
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


# instance fields
.field private final MAX_QUEUE_SIZE:I

.field private final actionQueue:Ljava/util/concurrent/LinkedBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/LinkedBlockingQueue<",
            "Lkotlin/jvm/functions/Function1;",
            ">;"
        }
    .end annotation
.end field

.field private final handlerRef:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lcom/adapty/ui/internal/script/ActionHandler;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v0}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    iput-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->actionQueue:Ljava/util/concurrent/LinkedBlockingQueue;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->handlerRef:Ljava/util/concurrent/atomic/AtomicReference;

    const/16 v0, 0x64

    iput v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->MAX_QUEUE_SIZE:I

    return-void
.end method

.method public static synthetic a(Lte0;)V
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->executeOnMain$lambda$0(Lte0;)V

    return-void
.end method

.method private final clearQueue()V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->actionQueue:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/LinkedBlockingQueue;->clear()V

    return-void
.end method

.method private final drainQueue(Lcom/adapty/ui/internal/script/ActionHandler;)V
    .locals 4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->actionQueue:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->drainTo(Ljava/util/Collection;)I

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function1;

    :try_start_0
    new-instance v2, Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$1;

    invoke-direct {v2, v1, p1}, Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/script/ActionHandler;)V

    invoke-direct {p0, v2}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->executeOnMain(Lte0;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$2;

    invoke-direct {v3, v1}, Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private final drainQueueIfNeeded()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->handlerRef:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/script/ActionHandler;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->actionQueue:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->drainQueue(Lcom/adapty/ui/internal/script/ActionHandler;)V

    :cond_0
    return-void
.end method

.method private final executeOnMain(Lte0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    return-void

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/a;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/script/a;-><init>(Lte0;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->runOnMain(Ljava/lang/Runnable;)V

    return-void
.end method

.method private static final executeOnMain$lambda$0(Lte0;)V
    .locals 1

    const-string v0, "$action"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final execute(Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "action"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->handlerRef:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/script/ActionHandler;

    if-eqz v0, :cond_0

    new-instance v1, Lcom/adapty/ui/internal/script/ActionHandlerSubject$execute$1;

    invoke-direct {v1, p1, v0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject$execute$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/script/ActionHandler;)V

    invoke-direct {p0, v1}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->executeOnMain(Lte0;)V

    invoke-direct {p0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->drainQueueIfNeeded()V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->actionQueue:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/LinkedBlockingQueue;->size()I

    move-result v0

    iget v1, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->MAX_QUEUE_SIZE:I

    if-lt v0, v1, :cond_1

    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v0, Lcom/adapty/ui/internal/script/ActionHandlerSubject$execute$2;->INSTANCE:Lcom/adapty/ui/internal/script/ActionHandlerSubject$execute$2;

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :cond_1
    iget-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->actionQueue:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/LinkedBlockingQueue;->offer(Ljava/lang/Object;)Z

    invoke-direct {p0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->drainQueueIfNeeded()V

    return-void
.end method

.method public final getHandler()Lcom/adapty/ui/internal/script/ActionHandler;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->handlerRef:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/script/ActionHandler;

    return-object v0
.end method

.method public final reset()V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->clearQueue()V

    return-void
.end method

.method public final setHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->handlerRef:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/script/ActionHandler;

    if-eqz p1, :cond_0

    if-nez v0, :cond_0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->drainQueue(Lcom/adapty/ui/internal/script/ActionHandler;)V

    return-void

    :cond_0
    if-nez p1, :cond_1

    if-eqz v0, :cond_1

    invoke-direct {p0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->clearQueue()V

    :cond_1
    return-void
.end method
