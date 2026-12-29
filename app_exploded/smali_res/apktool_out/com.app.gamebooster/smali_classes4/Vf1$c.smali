.class public final LVf1$c;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LVf1;-><init>(Ljava/util/List;LUf1;LpD;Lkp0;LM81;LQD0;LQq0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:LVf1$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LVf1$c;

    invoke-direct {v0}, LVf1$c;-><init>()V

    sput-object v0, LVf1$c;->i:LVf1$c;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    new-instance v1, Lcd;

    invoke-direct {v1, v0}, Lcd;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;)V

    const/4 v0, 0x1

    invoke-static {v0, v1}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    invoke-static {v0}, Ljava/util/concurrent/Executors;->unconfigurableExecutorService(Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    new-instance v1, LU20;

    invoke-direct {v1, v0}, LU20;-><init>(Ljava/util/concurrent/Executor;)V

    invoke-static {v1}, LZI;->b(LHG;)LuF;

    move-result-object v0

    return-object v0
.end method
