.class public abstract LuJ1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Companion:LtJ1;

.field public static final MAX_BIND_PARAMETER_CNT:I = 0x3e7


# instance fields
.field private allowMainThreadQueries:Z

.field private autoCloser:Ltk;

.field private autoMigrationSpecs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final backingFieldMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private internalOpenHelper:Lx32;

.field private internalQueryExecutor:Ljava/util/concurrent/Executor;

.field private internalTransactionExecutor:Ljava/util/concurrent/Executor;

.field private final invalidationTracker:Lnz0;

.field protected mCallbacks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "LDx;",
            ">;"
        }
    .end annotation
.end field

.field protected volatile mDatabase:Lv32;

.field private final readWriteLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field private final suspendingTransactionId:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final typeConverters:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private writeAheadLoggingEnabled:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LtJ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LuJ1;->Companion:LtJ1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0}, LuJ1;->createInvalidationTracker()Lnz0;

    move-result-object v0

    iput-object v0, p0, LuJ1;->invalidationTracker:Lnz0;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, LuJ1;->autoMigrationSpecs:Ljava/util/Map;

    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, LuJ1;->readWriteLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, LuJ1;->suspendingTransactionId:Ljava/lang/ThreadLocal;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    const-string v1, "synchronizedMap(mutableMapOf())"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, LuJ1;->backingFieldMap:Ljava/util/Map;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, LuJ1;->typeConverters:Ljava/util/Map;

    return-void
.end method

.method public static final access$internalBeginTransaction(LuJ1;)V
    .locals 1

    invoke-virtual {p0}, LuJ1;->assertNotMainThread()V

    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v0

    invoke-interface {v0}, Lx32;->U()Lv32;

    move-result-object v0

    invoke-virtual {p0}, LuJ1;->getInvalidationTracker()Lnz0;

    move-result-object p0

    invoke-virtual {p0, v0}, Lnz0;->f(Lv32;)V

    invoke-interface {v0}, Lv32;->e0()Z

    move-result p0

    if-eqz p0, :cond_0

    invoke-interface {v0}, Lv32;->u()V

    return-void

    :cond_0
    invoke-interface {v0}, Lv32;->k()V

    return-void
.end method

.method public static final synthetic access$internalEndTransaction(LuJ1;)V
    .locals 0

    invoke-virtual {p0}, LuJ1;->a()V

    return-void
.end method

.method public static b(Ljava/lang/Class;Lx32;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    instance-of v0, p1, LMQ;

    if-eqz v0, :cond_1

    check-cast p1, LMQ;

    invoke-interface {p1}, LMQ;->getDelegate()Lx32;

    move-result-object p1

    invoke-static {p0, p1}, LuJ1;->b(Ljava/lang/Class;Lx32;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static synthetic getMCallbacks$annotations()V
    .locals 0
    .annotation runtime LlR;
    .end annotation

    return-void
.end method

.method public static synthetic getMDatabase$annotations()V
    .locals 0
    .annotation runtime LlR;
    .end annotation

    return-void
.end method

.method public static synthetic isOpen$annotations()V
    .locals 0

    return-void
.end method

.method public static synthetic query$default(LuJ1;Lz32;Landroid/os/CancellationSignal;ILjava/lang/Object;)Landroid/database/Cursor;
    .locals 0

    if-nez p4, :cond_1

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, LuJ1;->query(Lz32;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Super calls with default arguments not supported in this target, function: query"

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final a()V
    .locals 4

    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v0

    invoke-interface {v0}, Lx32;->U()Lv32;

    move-result-object v0

    invoke-interface {v0}, Lv32;->x()V

    invoke-virtual {p0}, LuJ1;->inTransaction()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, LuJ1;->getInvalidationTracker()Lnz0;

    move-result-object v0

    iget-object v1, v0, Lnz0;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, Lnz0;->a:LuJ1;

    invoke-virtual {v1}, LuJ1;->getQueryExecutor()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v0, v0, Lnz0;->n:LW3;

    invoke-interface {v1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public assertNotMainThread()V
    .locals 2

    iget-boolean v0, p0, LuJ1;->allowMainThreadQueries:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LuJ1;->isMainThread$room_runtime_release()Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot access database on the main thread since it may potentially lock the UI for a long period of time."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public assertNotSuspendingTransaction()V
    .locals 2

    invoke-virtual {p0}, LuJ1;->inTransaction()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LuJ1;->suspendingTransactionId:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot access database on a different coroutine context inherited from a suspending transaction."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    return-void
.end method

.method public beginTransaction()V
    .locals 2
    .annotation runtime LlR;
    .end annotation

    invoke-virtual {p0}, LuJ1;->assertNotMainThread()V

    invoke-virtual {p0}, LuJ1;->assertNotMainThread()V

    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v0

    invoke-interface {v0}, Lx32;->U()Lv32;

    move-result-object v0

    invoke-virtual {p0}, LuJ1;->getInvalidationTracker()Lnz0;

    move-result-object v1

    invoke-virtual {v1, v0}, Lnz0;->f(Lv32;)V

    invoke-interface {v0}, Lv32;->e0()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Lv32;->u()V

    return-void

    :cond_0
    invoke-interface {v0}, Lv32;->k()V

    return-void
.end method

.method public close()V
    .locals 2

    invoke-virtual {p0}, LuJ1;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LuJ1;->readWriteLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    const-string v1, "readWriteLock.writeLock()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    invoke-virtual {p0}, LuJ1;->getInvalidationTracker()Lnz0;

    move-result-object v1

    invoke-virtual {v1}, Lnz0;->e()V

    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v1

    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-void

    :catchall_0
    move-exception v1

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v1

    :cond_0
    return-void
.end method

.method public compileStatement(Ljava/lang/String;)LA32;
    .locals 1

    const-string v0, "sql"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LuJ1;->assertNotMainThread()V

    invoke-virtual {p0}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v0

    invoke-interface {v0}, Lx32;->U()Lv32;

    move-result-object v0

    invoke-interface {v0, p1}, Lv32;->L(Ljava/lang/String;)LA32;

    move-result-object p1

    return-object p1
.end method

.method public abstract createInvalidationTracker()Lnz0;
.end method

.method public abstract createOpenHelper(LJK;)Lx32;
.end method

.method public endTransaction()V
    .locals 0
    .annotation runtime LlR;
    .end annotation

    invoke-virtual {p0}, LuJ1;->a()V

    return-void
.end method

.method public final getAutoMigrationSpecs()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, LuJ1;->autoMigrationSpecs:Ljava/util/Map;

    return-object v0
.end method

.method public getAutoMigrations(Ljava/util/Map;)Ljava/util/List;
    .locals 1

    const-string v0, "autoMigrationSpecs"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final getBackingFieldMap()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, LuJ1;->backingFieldMap:Ljava/util/Map;

    return-object v0
.end method

.method public final getCloseLock$room_runtime_release()Ljava/util/concurrent/locks/Lock;
    .locals 2

    iget-object v0, p0, LuJ1;->readWriteLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    const-string v1, "readWriteLock.readLock()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public getInvalidationTracker()Lnz0;
    .locals 1

    iget-object v0, p0, LuJ1;->invalidationTracker:Lnz0;

    return-object v0
.end method

.method public getOpenHelper()Lx32;
    .locals 1

    iget-object v0, p0, LuJ1;->internalOpenHelper:Lx32;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "internalOpenHelper"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public getQueryExecutor()Ljava/util/concurrent/Executor;
    .locals 1

    iget-object v0, p0, LuJ1;->internalQueryExecutor:Ljava/util/concurrent/Executor;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "internalQueryExecutor"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public getRequiredAutoMigrationSpecs()Ljava/util/Set;
    .locals 1

    sget-object v0, Ly00;->a:Ly00;

    return-object v0
.end method

.method public getRequiredTypeConverters()Ljava/util/Map;
    .locals 1

    sget-object v0, Lt00;->a:Lt00;

    return-object v0
.end method

.method public final getSuspendingTransactionId()Ljava/lang/ThreadLocal;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/ThreadLocal<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, LuJ1;->suspendingTransactionId:Ljava/lang/ThreadLocal;

    return-object v0
.end method

.method public getTransactionExecutor()Ljava/util/concurrent/Executor;
    .locals 1

    iget-object v0, p0, LuJ1;->internalTransactionExecutor:Ljava/util/concurrent/Executor;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "internalTransactionExecutor"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public getTypeConverter(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    const-string v0, "klass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LuJ1;->typeConverters:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public inTransaction()Z
    .locals 1

    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v0

    invoke-interface {v0}, Lx32;->U()Lv32;

    move-result-object v0

    invoke-interface {v0}, Lv32;->b0()Z

    move-result v0

    return v0
.end method

.method public init(LJK;)V
    .locals 12

    const-string v0, "configuration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p1, LJK;->b:Ljava/lang/String;

    iget-object v4, p1, LJK;->j:Landroid/content/Intent;

    iget-object v0, p1, LJK;->d:LK71;

    iget-object v1, p1, LJK;->o:Ljava/util/List;

    iget-object v7, p1, LJK;->n:Ljava/util/List;

    invoke-virtual {p0, p1}, LuJ1;->createOpenHelper(LJK;)Lx32;

    move-result-object v2

    iput-object v2, p0, LuJ1;->internalOpenHelper:Lx32;

    invoke-virtual {p0}, LuJ1;->getRequiredAutoMigrationSpecs()Ljava/util/Set;

    move-result-object v2

    new-instance v5, Ljava/util/BitSet;

    invoke-direct {v5}, Ljava/util/BitSet;-><init>()V

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    const/4 v8, -0x1

    if-eqz v6, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Class;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v9

    add-int/2addr v9, v8

    if-ltz v9, :cond_2

    :goto_1
    add-int/lit8 v10, v9, -0x1

    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v11

    invoke-virtual {v6, v11}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v11

    if-eqz v11, :cond_0

    invoke-virtual {v5, v9}, Ljava/util/BitSet;->set(I)V

    move v8, v9

    goto :goto_2

    :cond_0
    if-gez v10, :cond_1

    goto :goto_2

    :cond_1
    move v9, v10

    goto :goto_1

    :cond_2
    :goto_2
    if-ltz v8, :cond_3

    iget-object v9, p0, LuJ1;->autoMigrationSpecs:Ljava/util/Map;

    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    invoke-interface {v9, v6, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "A required auto migration spec ("

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ") is missing in the database configuration."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/2addr v1, v8

    if-ltz v1, :cond_7

    :goto_3
    add-int/lit8 v2, v1, -0x1

    invoke-virtual {v5, v1}, Ljava/util/BitSet;->get(I)Z

    move-result v1

    if-eqz v1, :cond_6

    if-gez v2, :cond_5

    goto :goto_4

    :cond_5
    move v1, v2

    goto :goto_3

    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    :goto_4
    iget-object v1, p0, LuJ1;->autoMigrationSpecs:Ljava/util/Map;

    invoke-virtual {p0, v1}, LuJ1;->getAutoMigrations(Ljava/util/Map;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_8
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v9, 0x0

    if-eqz v2, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp01;

    iget v5, v2, Lp01;->a:I

    iget v6, v2, Lp01;->b:I

    iget-object v10, v0, LK71;->b:Ljava/lang/Object;

    check-cast v10, Ljava/util/LinkedHashMap;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-interface {v10, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_a

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v10, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map;

    if-nez v5, :cond_9

    sget-object v5, Lt00;->a:Lt00;

    :cond_9
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    :cond_a
    if-nez v9, :cond_8

    filled-new-array {v2}, [Lp01;

    move-result-object v2

    invoke-virtual {v0, v2}, LK71;->o([Lp01;)V

    goto :goto_5

    :cond_b
    const-class v0, LxK1;

    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v1

    invoke-static {v0, v1}, LuJ1;->b(Ljava/lang/Class;Lx32;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LxK1;

    const-class v0, Luk;

    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v1

    invoke-static {v0, v1}, LuJ1;->b(Ljava/lang/Class;Lx32;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Luk;

    iget v0, p1, LJK;->g:I

    const/4 v1, 0x3

    const/4 v10, 0x1

    if-ne v0, v1, :cond_c

    move v0, v10

    goto :goto_6

    :cond_c
    move v0, v9

    :goto_6
    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v1

    invoke-interface {v1, v0}, Lx32;->setWriteAheadLoggingEnabled(Z)V

    iget-object v1, p1, LJK;->e:Ljava/util/List;

    iput-object v1, p0, LuJ1;->mCallbacks:Ljava/util/List;

    iget-object v1, p1, LJK;->h:Ljava/util/concurrent/Executor;

    iput-object v1, p0, LuJ1;->internalQueryExecutor:Ljava/util/concurrent/Executor;

    new-instance v1, LDQ1;

    iget-object v2, p1, LJK;->i:Ljava/util/concurrent/Executor;

    const/4 v5, 0x1

    invoke-direct {v1, v2, v5}, LDQ1;-><init>(Ljava/util/concurrent/Executor;I)V

    iput-object v1, p0, LuJ1;->internalTransactionExecutor:Ljava/util/concurrent/Executor;

    iget-boolean v1, p1, LJK;->f:Z

    iput-boolean v1, p0, LuJ1;->allowMainThreadQueries:Z

    iput-boolean v0, p0, LuJ1;->writeAheadLoggingEnabled:Z

    if-eqz v4, :cond_e

    if-eqz v3, :cond_d

    invoke-virtual {p0}, LuJ1;->getInvalidationTracker()Lnz0;

    move-result-object v5

    iget-object v2, p1, LJK;->a:Landroid/content/Context;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "context"

    invoke-static {v2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lwb0;

    iget-object p1, v5, Lnz0;->a:LuJ1;

    invoke-virtual {p1}, LuJ1;->getQueryExecutor()Ljava/util/concurrent/Executor;

    move-result-object v6

    invoke-direct/range {v1 .. v6}, Lwb0;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Lnz0;Ljava/util/concurrent/Executor;)V

    iput-object v1, v5, Lnz0;->k:Lwb0;

    goto :goto_7

    :cond_d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_e
    :goto_7
    invoke-virtual {p0}, LuJ1;->getRequiredTypeConverters()Ljava/util/Map;

    move-result-object p1

    new-instance v0, Ljava/util/BitSet;

    invoke-direct {v0}, Ljava/util/BitSet;-><init>()V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_f
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_15

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Class;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Class;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v4

    add-int/2addr v4, v8

    if-ltz v4, :cond_12

    :goto_9
    add-int/lit8 v5, v4, -0x1

    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v6

    if-eqz v6, :cond_10

    invoke-virtual {v0, v4}, Ljava/util/BitSet;->set(I)V

    goto :goto_b

    :cond_10
    if-gez v5, :cond_11

    goto :goto_a

    :cond_11
    move v4, v5

    goto :goto_9

    :cond_12
    :goto_a
    move v4, v8

    :goto_b
    if-ltz v4, :cond_13

    move v5, v10

    goto :goto_c

    :cond_13
    move v5, v9

    :goto_c
    if-eqz v5, :cond_14

    iget-object v5, p0, LuJ1;->typeConverters:Ljava/util/Map;

    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_8

    :cond_14
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "A required type converter ("

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ") for "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " is missing in the database configuration."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_15
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result p1

    add-int/2addr p1, v8

    if-ltz p1, :cond_18

    :goto_d
    add-int/lit8 v1, p1, -0x1

    invoke-virtual {v0, p1}, Ljava/util/BitSet;->get(I)Z

    move-result v2

    if-eqz v2, :cond_17

    if-gez v1, :cond_16

    goto :goto_e

    :cond_16
    move p1, v1

    goto :goto_d

    :cond_17
    invoke-interface {v7, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unexpected type converter "

    const-string v2, ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder."

    invoke-static {p1, v1, v2}, LMm1;->q(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_18
    :goto_e
    return-void
.end method

.method public internalInitInvalidationTracker(Lv32;)V
    .locals 3

    const-string v0, "db"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LuJ1;->getInvalidationTracker()Lnz0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, Lnz0;->m:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-boolean v2, v0, Lnz0;->g:Z

    if-eqz v2, :cond_0

    const-string p1, "ROOM"

    const-string v0, "Invalidation tracker is initialized twice :/."

    invoke-static {p1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    :try_start_1
    const-string v2, "PRAGMA temp_store = MEMORY;"

    invoke-interface {p1, v2}, Lv32;->m(Ljava/lang/String;)V

    const-string v2, "PRAGMA recursive_triggers=\'ON\';"

    invoke-interface {p1, v2}, Lv32;->m(Ljava/lang/String;)V

    const-string v2, "CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)"

    invoke-interface {p1, v2}, Lv32;->m(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Lnz0;->f(Lv32;)V

    const-string v2, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"

    invoke-interface {p1, v2}, Lv32;->L(Ljava/lang/String;)LA32;

    move-result-object p1

    iput-object p1, v0, Lnz0;->h:LA32;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lnz0;->g:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    return-void

    :goto_0
    monitor-exit v1

    throw p1
.end method

.method public final isMainThread$room_runtime_release()Z
    .locals 2

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public isOpen()Z
    .locals 2

    iget-object v0, p0, LuJ1;->mDatabase:Lv32;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lv32;->isOpen()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method public query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;
    .locals 2

    const-string v0, "query"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v0

    invoke-interface {v0}, Lx32;->U()Lv32;

    move-result-object v0

    new-instance v1, LHU1;

    invoke-direct {v1, p1, p2}, LHU1;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Lv32;->l(Lz32;)Landroid/database/Cursor;

    move-result-object p1

    return-object p1
.end method

.method public final query(Lz32;)Landroid/database/Cursor;
    .locals 2

    .line 1
    const-string v0, "query"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x2

    invoke-static {p0, p1, v0, v1, v0}, LuJ1;->query$default(LuJ1;Lz32;Landroid/os/CancellationSignal;ILjava/lang/Object;)Landroid/database/Cursor;

    move-result-object p1

    return-object p1
.end method

.method public query(Lz32;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 1

    const-string v0, "query"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, LuJ1;->assertNotMainThread()V

    .line 4
    invoke-virtual {p0}, LuJ1;->assertNotSuspendingTransaction()V

    if-eqz p2, :cond_0

    .line 5
    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v0

    invoke-interface {v0}, Lx32;->U()Lv32;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lv32;->S(Lz32;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p1

    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object p2

    invoke-interface {p2}, Lx32;->U()Lv32;

    move-result-object p2

    invoke-interface {p2, p1}, Lv32;->l(Lz32;)Landroid/database/Cursor;

    move-result-object p1

    return-object p1
.end method

.method public runInTransaction(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TV;>;)TV;"
        }
    .end annotation

    const-string v0, "body"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0}, LuJ1;->beginTransaction()V

    .line 6
    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p1

    .line 7
    invoke-virtual {p0}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-virtual {p0}, LuJ1;->endTransaction()V

    return-object p1

    :catchall_0
    move-exception p1

    invoke-virtual {p0}, LuJ1;->endTransaction()V

    throw p1
.end method

.method public runInTransaction(Ljava/lang/Runnable;)V
    .locals 1

    const-string v0, "body"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, LuJ1;->beginTransaction()V

    .line 2
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 3
    invoke-virtual {p0}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-virtual {p0}, LuJ1;->endTransaction()V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {p0}, LuJ1;->endTransaction()V

    throw p1
.end method

.method public final setAutoMigrationSpecs(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LuJ1;->autoMigrationSpecs:Ljava/util/Map;

    return-void
.end method

.method public setTransactionSuccessful()V
    .locals 1
    .annotation runtime LlR;
    .end annotation

    invoke-virtual {p0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v0

    invoke-interface {v0}, Lx32;->U()Lv32;

    move-result-object v0

    invoke-interface {v0}, Lv32;->t()V

    return-void
.end method
