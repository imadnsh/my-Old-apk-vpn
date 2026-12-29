.class public final Lcom/adapty/internal/utils/Logger;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bH\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adapty/internal/utils/Logger;",
        "",
        "<init>",
        "()V",
        "",
        "messageLogLevelValue",
        "",
        "canLog",
        "(I)Z",
        "Lcom/adapty/utils/AdaptyLogLevel;",
        "messageLogLevel",
        "Lkotlin/Function0;",
        "",
        "msg",
        "LTi2;",
        "log",
        "(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V",
        "logLevel",
        "Lcom/adapty/utils/AdaptyLogLevel;",
        "Lcom/adapty/utils/AdaptyLogHandler;",
        "logHandler",
        "Lcom/adapty/utils/AdaptyLogHandler;",
        "Ljava/util/concurrent/ExecutorService;",
        "logExecutor$delegate",
        "Lkotlin/Lazy;",
        "getLogExecutor",
        "()Ljava/util/concurrent/ExecutorService;",
        "logExecutor",
        "adapty_release"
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
.field public static final INSTANCE:Lcom/adapty/internal/utils/Logger;

.field private static final logExecutor$delegate:Lkotlin/Lazy;

.field public static volatile logHandler:Lcom/adapty/utils/AdaptyLogHandler;

.field public static logLevel:Lcom/adapty/utils/AdaptyLogLevel;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/internal/utils/Logger;

    invoke-direct {v0}, Lcom/adapty/internal/utils/Logger;-><init>()V

    sput-object v0, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->NONE:Lcom/adapty/utils/AdaptyLogLevel;

    sput-object v0, Lcom/adapty/internal/utils/Logger;->logLevel:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/internal/utils/DefaultLogHandler;

    invoke-direct {v0}, Lcom/adapty/internal/utils/DefaultLogHandler;-><init>()V

    sput-object v0, Lcom/adapty/internal/utils/Logger;->logHandler:Lcom/adapty/utils/AdaptyLogHandler;

    sget-object v0, Lcom/adapty/internal/utils/Logger$logExecutor$2;->INSTANCE:Lcom/adapty/internal/utils/Logger$logExecutor$2;

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, Lcom/adapty/internal/utils/Logger;->logExecutor$delegate:Lkotlin/Lazy;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$canLog(Lcom/adapty/internal/utils/Logger;I)Z
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/utils/Logger;->canLog(I)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/utils/Logger;->getLogExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p0

    return-object p0
.end method

.method private final canLog(I)Z
    .locals 1

    sget-object v0, Lcom/adapty/internal/utils/Logger;->logLevel:Lcom/adapty/utils/AdaptyLogLevel;

    iget v0, v0, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    and-int/2addr v0, p1

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private final getLogExecutor()Ljava/util/concurrent/ExecutorService;
    .locals 2

    sget-object v0, Lcom/adapty/internal/utils/Logger;->logExecutor$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "<get-logExecutor>(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/concurrent/ExecutorService;

    return-object v0
.end method


# virtual methods
.method public final log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/utils/AdaptyLogLevel;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "messageLogLevel"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "msg"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p1, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {p0, v0}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p0}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {p1, p2, v0}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_0
    return-void
.end method
