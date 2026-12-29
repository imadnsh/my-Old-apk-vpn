.class public final Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 :2\u00020\u0001:\u0001:BI\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0008\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0008\u0012\u0014\u0008\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\t2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\'\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\'\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001a\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J!\u0010%\u001a\u0004\u0018\u00010\t2\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0#H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\r\u0010\'\u001a\u00020\r\u00a2\u0006\u0004\u0008\'\u0010(J\u0015\u0010)\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010-R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010.R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010/R\u0014\u00100\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0016\u00102\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R&\u00104\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0011\u00109\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\u00089\u0010(\u00a8\u0006;"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;",
        "",
        "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
        "contextProvider",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "sessionRepository",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "sendDiagnosticEvent",
        "Lkotlin/Function0;",
        "",
        "findStrippedConstructor",
        "Lkotlin/Function1;",
        "Landroid/content/Context;",
        "",
        "canGetWorkManager",
        "<init>",
        "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lte0;Lkotlin/jvm/functions/Function1;)V",
        "",
        "throwable",
        "describe",
        "(Ljava/lang/Throwable;)Ljava/lang/String;",
        "reason",
        "reasonDebug",
        "LTi2;",
        "report",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "context",
        "Lkotlin/Pair;",
        "detectFailure",
        "(Landroid/content/Context;)Lkotlin/Pair;",
        "findFailure",
        "findConfigurationFailure",
        "Landroid/os/Bundle;",
        "readStartupMetaData",
        "(Landroid/content/Context;)Landroid/os/Bundle;",
        "LjI1;",
        "startupMetaData",
        "describeInitializerProblem",
        "(Ljava/lang/Object;)Ljava/lang/String;",
        "isEnabled",
        "()Z",
        "reportEnqueueFailure",
        "(Ljava/lang/Throwable;)V",
        "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "Lte0;",
        "Lkotlin/jvm/functions/Function1;",
        "failureCheckLock",
        "Ljava/lang/Object;",
        "failureChecked",
        "Z",
        "detectedFailure",
        "Lkotlin/Pair;",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "reported",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "isFlagOn",
        "Companion",
        "unity-ads_defaultRelease"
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
.field public static final Companion:Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;

.field private static final DEBUG_INITIALIZER_REMOVED:Ljava/lang/String; = "initializer_removed"

.field private static final DEBUG_INITIALIZER_VALUE:Ljava/lang/String; = "initializer_value:"

.field private static final DEBUG_PROVIDER_MISSING:Ljava/lang/String; = "provider_missing"

.field private static final INITIALIZER_META_DATA:Ljava/lang/String; = "androidx.work.WorkManagerInitializer"

.field public static final REASON_CONSTRUCTOR_STRIPPED:Ljava/lang/String; = "constructor_stripped"

.field public static final REASON_ENQUEUE_FAILED:Ljava/lang/String; = "enqueue_failed"

.field public static final REASON_INITIALIZER_MISSING:Ljava/lang/String; = "initializer_missing"

.field public static final REASON_WORKMANAGER_MISSING:Ljava/lang/String; = "workmanager_missing"

.field private static final STARTUP_META_DATA_VALUE:Ljava/lang/String; = "androidx.startup"

.field private static final STARTUP_PROVIDER:Ljava/lang/String; = "androidx.startup.InitializationProvider"


# instance fields
.field private final canGetWorkManager:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private final contextProvider:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

.field private detectedFailure:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final failureCheckLock:Ljava/lang/Object;

.field private volatile failureChecked:Z

.field private final findStrippedConstructor:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final reported:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

.field private final sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->Companion:Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lte0;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
            "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
            "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
            "Lte0;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "contextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sendDiagnosticEvent"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "findStrippedConstructor"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "canGetWorkManager"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->contextProvider:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    .line 3
    iput-object p2, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    .line 4
    iput-object p3, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    .line 5
    iput-object p4, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->findStrippedConstructor:Lte0;

    .line 6
    iput-object p5, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->canGetWorkManager:Lkotlin/jvm/functions/Function1;

    .line 7
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->failureCheckLock:Ljava/lang/Object;

    .line 8
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->reported:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lte0;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_0

    .line 9
    new-instance p4, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$1;

    sget-object p7, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->Companion:Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;

    invoke-direct {p4, p7}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$1;-><init>(Ljava/lang/Object;)V

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x10

    if-eqz p4, :cond_1

    .line 10
    new-instance p5, LYt2;

    const/4 p4, 0x1

    invoke-direct {p5, p4}, LYt2;-><init>(I)V

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p5

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;-><init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lte0;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private static final _init_$lambda$1(Landroid/content/Context;)Z
    .locals 1

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-static {p0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p0

    :goto_0
    instance-of p0, p0, LiI1;

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method public static synthetic a(Landroid/content/Context;)Z
    .locals 0

    invoke-static {p0}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->_init_$lambda$1(Landroid/content/Context;)Z

    move-result p0

    return p0
.end method

.method private final describe(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 6

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    filled-new-array {v0, p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lli;->u0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/4 v4, 0x0

    const/16 v5, 0x3e

    const-string v1, ": "

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final describeInitializerProblem(Ljava/lang/Object;)Ljava/lang/String;
    .locals 8

    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_5

    check-cast p1, Landroid/os/Bundle;

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    const-string v0, "androidx.work.WorkManagerInitializer"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string p1, "initializer_value:"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v0

    const-string v1, "keySet(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "androidx.startup"

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-static {v1}, Ltz;->n1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    :goto_1
    const-string p1, "initializer_removed"

    return-object p1

    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "initializer_removed:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object v2, p1

    check-cast v2, Ljava/lang/Iterable;

    const/4 v6, 0x0

    const/16 v7, 0x3e

    const-string v3, ","

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_5
    instance-of p1, v0, Landroid/content/pm/PackageManager$NameNotFoundException;

    if-eqz p1, :cond_6

    const-string p1, "provider_missing"

    return-object p1

    :cond_6
    const/4 p1, 0x0

    return-object p1
.end method

.method private final detectFailure(Landroid/content/Context;)Lkotlin/Pair;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-boolean v0, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->failureChecked:Z

    if-eqz v0, :cond_0

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->detectedFailure:Lkotlin/Pair;

    return-object p1

    :cond_0
    iget-object v0, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->failureCheckLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->failureChecked:Z

    if-nez v1, :cond_1

    invoke-direct {p0, p1}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->findFailure(Landroid/content/Context;)Lkotlin/Pair;

    move-result-object p1

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->detectedFailure:Lkotlin/Pair;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->failureChecked:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->detectedFailure:Lkotlin/Pair;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p1

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method private final findConfigurationFailure(Landroid/content/Context;)Lkotlin/Pair;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->findStrippedConstructor:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    new-instance p1, Lkotlin/Pair;

    const-string v1, "constructor_stripped"

    invoke-direct {p1, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_0
    :try_start_0
    invoke-direct {p0, p1}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->readStartupMetaData(Landroid/content/Context;)Landroid/os/Bundle;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    instance-of v1, v0, LiI1;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    move-object v1, v2

    goto :goto_1

    :cond_1
    move-object v1, v0

    :goto_1
    check-cast v1, Landroid/os/Bundle;

    if-eqz v1, :cond_2

    const-string v3, "androidx.work.WorkManagerInitializer"

    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_2
    move-object v1, v2

    :goto_2
    const-string v3, "androidx.startup"

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->canGetWorkManager:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_3

    :cond_4
    invoke-direct {p0, v0}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->describeInitializerProblem(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance v2, Lkotlin/Pair;

    const-string v0, "initializer_missing"

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_3
    return-object v2
.end method

.method private final findFailure(Landroid/content/Context;)Lkotlin/Pair;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    :try_start_0
    invoke-direct {p0, p1}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->findConfigurationFailure(Landroid/content/Context;)Lkotlin/Pair;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-direct {p0, p1}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lkotlin/Pair;

    const-string v1, "workmanager_missing"

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method private final readStartupMetaData(Landroid/content/Context;)Landroid/os/Bundle;
    .locals 3

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    new-instance v1, Landroid/content/ComponentName;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    const-string v2, "androidx.startup.InitializationProvider"

    invoke-direct {v1, p1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 p1, 0x80

    invoke-virtual {v0, v1, p1}, Landroid/content/pm/PackageManager;->getProviderInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ProviderInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/ProviderInfo;->metaData:Landroid/os/Bundle;

    return-object p1
.end method

.method private final report(Ljava/lang/String;Ljava/lang/String;)V
    .locals 12

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->reported:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    new-instance v0, LGV0;

    invoke-direct {v0}, LGV0;-><init>()V

    const-string v2, "reason"

    invoke-virtual {v0, v2, p1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p2, :cond_1

    const-string p1, "reason_debug"

    invoke-virtual {v0, p1, p2}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    :cond_1
    iget-object p1, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {p1}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getGameId()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_2

    const-string p1, ""

    :cond_2
    const-string p2, "game_id"

    invoke-virtual {v0, p2, p1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, LGV0;->b()LGV0;

    move-result-object v4

    const/16 v10, 0xfa

    const/4 v11, 0x0

    const-string v2, "native_workmanager_fallback"

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v1 .. v11}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final isEnabled()Z
    .locals 3

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->contextProvider:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    invoke-virtual {v0}, Lcom/unity3d/services/core/properties/ApplicationContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->isFlagOn()Z

    move-result v1

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    invoke-direct {p0, v0}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->detectFailure(Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-direct {p0, v1, v2}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->report(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    if-eqz v0, :cond_2

    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final isFlagOn()Z
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v0}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getFeatureFlags()Ld51;

    move-result-object v0

    invoke-virtual {v0}, Ld51;->r()Z

    move-result v0

    return v0
.end method

.method public final reportEnqueueFailure(Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "throwable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "enqueue_failed"

    invoke-direct {p0, p1}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, v0, p1}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->report(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
