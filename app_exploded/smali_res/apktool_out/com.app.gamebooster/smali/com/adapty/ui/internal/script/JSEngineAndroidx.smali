.class public final Lcom/adapty/ui/internal/script/JSEngineAndroidx;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/script/JSEngine;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010#\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u0000 I2\u00020\u0001:\u0001IB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJM\u0010\u0013\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\n2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001bJ\u0013\u0010\u001e\u001a\u00020\u0017H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u0017H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u001d\u0010\"\u001a\u0004\u0018\u00010\u00112\u0006\u0010!\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\"\u0010#J\u001b\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008%\u0010#J\u0013\u0010&\u001a\u00020\u0017H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008&\u0010\u001fJ#\u0010)\u001a\u00020\u00172\u0006\u0010\'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0011H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008)\u0010*J\u001b\u0010,\u001a\u00020+2\u0006\u0010\'\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008,\u0010#J\u001d\u0010-\u001a\u0004\u0018\u00010\u00112\u0006\u0010\'\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008-\u0010#J\r\u0010.\u001a\u00020\u0017\u00a2\u0006\u0004\u0008.\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u001a\u00108\u001a\u0008\u0012\u0004\u0012\u00020\u000b078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0016\u0010@\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR=\u0010C\u001a\u001a\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00170\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010B8\u0006@\u0006X\u0086\u000e\u00f8\u0001\u0000\u00a2\u0006\u0012\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010H\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006J"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/JSEngineAndroidx;",
        "Lcom/adapty/ui/internal/script/JSEngine;",
        "Landroid/content/Context;",
        "context",
        "Lcom/adapty/ui/internal/script/JSActionBridge;",
        "jsActionBridge",
        "LTi0;",
        "gson",
        "<init>",
        "(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V",
        "T",
        "",
        "operationName",
        "default",
        "Lkotlin/Function2;",
        "LwA0;",
        "LyF;",
        "",
        "block",
        "withSandboxRecovery",
        "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;",
        "",
        "failedGeneration",
        "LTi2;",
        "reinitializeSandbox",
        "(JLyF;)Ljava/lang/Object;",
        "tearDownIsolate",
        "()V",
        "tearDown",
        "startPollLoop",
        "setupGlobalBridge",
        "(LyF;)Ljava/lang/Object;",
        "initialize",
        "jsExpr",
        "execute",
        "(Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "script",
        "loadScript",
        "reset",
        "name",
        "value",
        "put",
        "(Ljava/lang/String;Ljava/lang/Object;LyF;)Ljava/lang/Object;",
        "",
        "has",
        "get",
        "close",
        "Landroid/content/Context;",
        "Lcom/adapty/ui/internal/script/JSActionBridge;",
        "LTi0;",
        "LCA0;",
        "jsSandbox",
        "LCA0;",
        "jsIsolate",
        "LwA0;",
        "",
        "addedInterfaces",
        "Ljava/util/Set;",
        "LZA0;",
        "pollJob",
        "LZA0;",
        "Lkotlinx/coroutines/sync/Mutex;",
        "reinitMutex",
        "Lkotlinx/coroutines/sync/Mutex;",
        "sandboxGeneration",
        "J",
        "Lkotlin/Function1;",
        "onSandboxDied",
        "Lkotlin/jvm/functions/Function1;",
        "getOnSandboxDied",
        "()Lkotlin/jvm/functions/Function1;",
        "setOnSandboxDied",
        "(Lkotlin/jvm/functions/Function1;)V",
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
.field public static final Companion:Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;

.field private static final sandboxMutex:Lkotlinx/coroutines/sync/Mutex;

.field private static sharedGeneration:J

.field private static sharedSandbox:LCA0;


# instance fields
.field private final addedInterfaces:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final context:Landroid/content/Context;

.field private final gson:LTi0;

.field private final jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

.field private jsIsolate:LwA0;

.field private jsSandbox:LCA0;

.field private onSandboxDied:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private pollJob:LZA0;

.field private final reinitMutex:Lkotlinx/coroutines/sync/Mutex;

.field private sandboxGeneration:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->Companion:Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;

    new-instance v0, Lj41;

    invoke-direct {v0}, Lj41;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sandboxMutex:Lkotlinx/coroutines/sync/Mutex;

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

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->context:Landroid/content/Context;

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    iput-object p3, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->gson:LTi0;

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->addedInterfaces:Ljava/util/Set;

    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->reinitMutex:Lkotlinx/coroutines/sync/Mutex;

    return-void
.end method

.method public static final synthetic access$getGson$p(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)LTi0;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->gson:LTi0;

    return-object p0
.end method

.method public static final synthetic access$getJsActionBridge$p(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)Lcom/adapty/ui/internal/script/JSActionBridge;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsActionBridge:Lcom/adapty/ui/internal/script/JSActionBridge;

    return-object p0
.end method

.method public static final synthetic access$getJsIsolate$p(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)LwA0;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsIsolate:LwA0;

    return-object p0
.end method

.method public static final synthetic access$getSandboxGeneration$p(Lcom/adapty/ui/internal/script/JSEngineAndroidx;)J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sandboxGeneration:J

    return-wide v0
.end method

.method public static final synthetic access$getSandboxMutex$cp()Lkotlinx/coroutines/sync/Mutex;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sandboxMutex:Lkotlinx/coroutines/sync/Mutex;

    return-object v0
.end method

.method public static final synthetic access$getSharedGeneration$cp()J
    .locals 2

    sget-wide v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sharedGeneration:J

    return-wide v0
.end method

.method public static final synthetic access$getSharedSandbox$cp()LCA0;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sharedSandbox:LCA0;

    return-object v0
.end method

.method public static final synthetic access$reinitializeSandbox(Lcom/adapty/ui/internal/script/JSEngineAndroidx;JLyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->reinitializeSandbox(JLyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$setSharedGeneration$cp(J)V
    .locals 0

    sput-wide p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sharedGeneration:J

    return-void
.end method

.method public static final synthetic access$setSharedSandbox$cp(LCA0;)V
    .locals 0

    sput-object p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sharedSandbox:LCA0;

    return-void
.end method

.method public static final synthetic access$setupGlobalBridge(Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->setupGlobalBridge(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$withSandboxRecovery(Lcom/adapty/ui/internal/script/JSEngineAndroidx;Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->withSandboxRecovery(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final reinitializeSandbox(JLyF;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    instance-of v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;

    iget v3, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;

    invoke-direct {v2, v1, v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V

    :goto_0
    iget-object v0, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->label:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x4

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v4, :cond_5

    if-eq v4, v9, :cond_4

    if-eq v4, v8, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    iget-object v2, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_5

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :catch_0
    move-exception v0

    goto/16 :goto_6

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$1:Ljava/lang/Object;

    check-cast v4, Lkotlinx/coroutines/sync/Mutex;

    iget-object v7, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$0:Ljava/lang/Object;

    check-cast v7, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    :try_start_1
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_3

    :catchall_1
    move-exception v0

    move-object v2, v4

    goto/16 :goto_8

    :catch_1
    move-exception v0

    move-object v2, v4

    goto/16 :goto_6

    :cond_3
    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$1:Ljava/lang/Object;

    check-cast v4, Lkotlinx/coroutines/sync/Mutex;

    iget-object v8, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$0:Ljava/lang/Object;

    check-cast v8, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    :try_start_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_2

    :cond_4
    iget-wide v11, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->J$0:J

    iget-object v4, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$1:Ljava/lang/Object;

    check-cast v4, Lkotlinx/coroutines/sync/Mutex;

    iget-object v9, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$0:Ljava/lang/Object;

    check-cast v9, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_5
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->reinitMutex:Lkotlinx/coroutines/sync/Mutex;

    iput-object v1, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$0:Ljava/lang/Object;

    iput-object v0, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$1:Ljava/lang/Object;

    move-wide/from16 v11, p1

    iput-wide v11, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->J$0:J

    iput v9, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->label:I

    check-cast v0, Lj41;

    invoke-virtual {v0, v2}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v3, :cond_6

    goto :goto_4

    :cond_6
    move-object v4, v0

    move-object v9, v1

    :goto_1
    :try_start_3
    iget-wide v13, v9, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sandboxGeneration:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    cmp-long v0, v13, v11

    if-eqz v0, :cond_7

    check-cast v4, Lj41;

    invoke-virtual {v4, v10}, Lj41;->g(Ljava/lang/Object;)V

    return-object v5

    :cond_7
    const-wide/16 v15, 0x1

    add-long/2addr v13, v15

    :try_start_4
    iput-wide v13, v9, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sandboxGeneration:J

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v13, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$2$1;->INSTANCE:Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$2$1;

    invoke-static {v0, v13}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    invoke-direct {v9}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->tearDownIsolate()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    sget-object v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->Companion:Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;

    iget-object v13, v9, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->context:Landroid/content/Context;

    iput-object v9, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$0:Ljava/lang/Object;

    iput-object v4, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$1:Ljava/lang/Object;

    iput v8, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->label:I

    invoke-virtual {v0, v13, v11, v12, v2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;->reconnectSandbox(Landroid/content/Context;JLyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_8

    goto :goto_4

    :cond_8
    move-object v8, v9

    :goto_2
    check-cast v0, Lkotlin/Pair;

    iget-object v9, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v9, LCA0;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v11

    iput-object v9, v8, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsSandbox:LCA0;

    iput-wide v11, v8, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sandboxGeneration:J

    invoke-virtual {v9}, LCA0;->e()LwA0;

    move-result-object v0

    iput-object v0, v8, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsIsolate:LwA0;

    iput-object v8, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$0:Ljava/lang/Object;

    iput-object v4, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$1:Ljava/lang/Object;

    iput v7, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->label:I

    invoke-direct {v8, v2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->setupGlobalBridge(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_9

    goto :goto_4

    :cond_9
    move-object v7, v8

    :goto_3
    invoke-direct {v7}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->startPollLoop()V

    iget-object v0, v7, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->onSandboxDied:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_a

    iput-object v4, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$0:Ljava/lang/Object;

    iput-object v10, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->L$1:Ljava/lang/Object;

    iput v6, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$1;->label:I

    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-ne v0, v3, :cond_a

    :goto_4
    return-object v3

    :cond_a
    move-object v2, v4

    :goto_5
    :try_start_6
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->INFO:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v3, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$2$2;->INSTANCE:Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$2$2;

    invoke-static {v0, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_7

    :goto_6
    :try_start_7
    sget-object v3, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v4, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$2$3;

    invoke-direct {v4, v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reinitializeSandbox$2$3;-><init>(Ljava/lang/Exception;)V

    invoke-static {v3, v4}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :goto_7
    check-cast v2, Lj41;

    invoke-virtual {v2, v10}, Lj41;->g(Ljava/lang/Object;)V

    return-object v5

    :goto_8
    check-cast v2, Lj41;

    invoke-virtual {v2, v10}, Lj41;->g(Ljava/lang/Object;)V

    throw v0
.end method

.method private final setupGlobalBridge(LyF;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsIsolate:LwA0;

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    const-string v2, "// RPC transport: an outgoing queue plus a single host waiter so the\n// host can long-poll (__nextRpc) instead of busy-polling, avoiding a\n// continuous 50ms IPC round-trip to the out-of-process sandbox.\nconst __rpcQueue = [];\nlet __rpcWaiter = null;\nfunction postToHost(rpc) {\n  const msg = (typeof rpc === \'string\') ? rpc : JSON.stringify(rpc);\n  if (__rpcWaiter) {\n    const resolve = __rpcWaiter;\n    __rpcWaiter = null;\n    resolve(msg);\n  } else {\n    __rpcQueue.push(msg);\n  }\n}\n// Host long-polls this: resolves with the next message as soon as one\n// is available \u2014 immediately if queued, otherwise when postToHost fires.\nfunction __nextRpc() {\n  if (__rpcQueue.length > 0) {\n    return Promise.resolve(__rpcQueue.shift());\n  }\n  return new Promise((resolve) => { __rpcWaiter = resolve; });\n}\n\n// Promise storage for async replies from host\nconst _pendingPromises = {};\nlet _promiseIdCounter = 0;\n\n// Host will call this to resolve/reject JS promises\nfunction _resolveJsPromise(promiseId, result, error) {\n  const promise = _pendingPromises[promiseId];\n  if (!promise) return;\n  if (error) {\n    try { promise.reject(new Error(error)); } catch(e) { /* ignore */ }\n  } else {\n    try { promise.resolve(result); } catch(e) { /* ignore */ }\n  }\n  delete _pendingPromises[promiseId];\n}\n\nfunction logMessageFromJS(message, level) {\n  const rpc = { method: \'logMessageFromJS\', params: [message, level] };\n  postToHost(rpc);\n}"

    invoke-virtual {v0, v2}, LwA0;->g(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0, p1}, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt;->await(Lcom/google/common/util/concurrent/ListenableFuture;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method private final startPollLoop()V
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->pollJob:LZA0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0, v1}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    sget-object v0, LJU;->a:LAP;

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;

    invoke-direct {v2, p0, v1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$startPollLoop$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v1, v1, v2, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->pollJob:LZA0;

    return-void
.end method

.method private final tearDown()V
    .locals 1

    invoke-direct {p0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->tearDownIsolate()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsSandbox:LCA0;

    return-void
.end method

.method private final tearDownIsolate()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->pollJob:LZA0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0, v1}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->pollJob:LZA0;

    :try_start_0
    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsIsolate:LwA0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LwA0;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    iput-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsIsolate:LwA0;

    return-void
.end method

.method private final withSandboxRecovery(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "TT;",
            "Lkotlin/jvm/functions/Function2;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;

    invoke-direct {v0, p0, p4}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V

    :goto_0
    iget-object p4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$0:Ljava/lang/Object;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-wide p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->J$0:J

    iget-object p3, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$2:Ljava/lang/Object;

    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$1:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    :try_start_0
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p4

    :catch_0
    move-exception p4

    move-wide v5, p1

    move-object p2, p3

    move-object p1, v2

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_5

    :cond_3
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p4, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsIsolate:LwA0;

    if-nez p4, :cond_4

    return-object p2

    :cond_4
    iget-wide v5, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sandboxGeneration:J

    :try_start_1
    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$2:Ljava/lang/Object;

    iput-wide v5, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->J$0:J

    iput v4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->label:I

    invoke-interface {p3, p4, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    if-ne p1, v1, :cond_5

    goto :goto_2

    :cond_5
    return-object p1

    :catch_2
    move-exception p4

    move-object v4, p0

    :goto_1
    invoke-static {p4}, Lcom/adapty/ui/internal/script/JSEngineAndroidxKt;->isSandboxDead(Ljava/lang/Throwable;)Z

    move-result p3

    if-eqz p3, :cond_7

    sget-object p3, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$2;

    invoke-direct {v2, p1, p4}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {p3, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$0:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$1:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->L$2:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$1;->label:I

    invoke-direct {v4, v5, v6, v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->reinitializeSandbox(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    move-object p1, p2

    :goto_3
    move-object p2, p1

    goto :goto_4

    :cond_7
    sget-object p3, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$3;

    invoke-direct {v0, p1, p4}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$withSandboxRecovery$3;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {p3, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_4
    return-object p2

    :goto_5
    throw p1
.end method


# virtual methods
.method public final close()V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->tearDown()V

    return-void
.end method

.method public execute(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->gson:LTi0;

    invoke-virtual {v0, p1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\n            (async function() {\n                try {\n                    const result = await (0, eval)("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ");\n                    return JSON.stringify(result);\n                } catch (e) {\n                    return JSON.stringify({ \"__adapty_js_error__\": e.toString() });\n                }\n            })();\n        "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$execute$2;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$execute$2;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V

    const-string p1, "execute"

    invoke-direct {p0, p1, v1, v0, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->withSandboxRecovery(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public get(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/script/JSPathUtils;->parsePath(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateGetJsonScript(Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "get(\'"

    const-string v2, "\')"

    invoke-static {v1, p1, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Lcom/adapty/ui/internal/script/JSEngineAndroidx$get$2;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p0, v2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$get$2;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V

    invoke-direct {p0, p1, v2, v1, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->withSandboxRecovery(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getOnSandboxDied()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->onSandboxDied:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public has(Ljava/lang/String;LyF;)Ljava/lang/Object;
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

    sget-object v0, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/script/JSPathUtils;->parsePath(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateHasScript(Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "has(\'"

    const-string v2, "\')"

    invoke-static {v1, p1, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$has$2;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$has$2;-><init>(Ljava/lang/String;LyF;)V

    invoke-direct {p0, p1, v1, v2, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->withSandboxRecovery(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public initialize(LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->Companion:Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;

    iget-object v2, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->context:Landroid/content/Context;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->label:I

    invoke-virtual {p1, v2, v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;->acquireSandbox(Landroid/content/Context;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, p0

    :goto_1
    check-cast p1, Lkotlin/Pair;

    iget-object v4, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v4, LCA0;

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    iput-object v4, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsSandbox:LCA0;

    iput-wide v5, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sandboxGeneration:J

    invoke-virtual {v4}, LCA0;->e()LwA0;

    move-result-object p1

    iput-object p1, v2, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsIsolate:LwA0;

    iput-object v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$initialize$1;->label:I

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->setupGlobalBridge(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    move-object v0, v2

    :goto_3
    invoke-direct {v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->startPollLoop()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->label:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-wide v5, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->J$0:J

    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception p2

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsIsolate:LwA0;

    if-nez p2, :cond_4

    return-object v3

    :cond_4
    iget-wide v6, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->sandboxGeneration:J

    :try_start_1
    invoke-virtual {p2, p1}, LwA0;->g(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object p1

    const-string p2, "isolate.evaluateJavaScriptAsync(script)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->L$0:Ljava/lang/Object;

    iput-wide v6, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->J$0:J

    iput v5, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->label:I

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/script/ListenableFutureAwaitKt;->await(Lcom/google/common/util/concurrent/ListenableFuture;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p1, v1, :cond_5

    goto :goto_2

    :catch_1
    move-exception p2

    move-object p1, p0

    move-wide v5, v6

    :goto_1
    invoke-static {p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidxKt;->isSandboxDead(Ljava/lang/Throwable;)Z

    move-result v2

    if-eqz v2, :cond_6

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v7, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$2;

    invoke-direct {v7, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$2;-><init>(Ljava/lang/Exception;)V

    invoke-static {v2, v7}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$loadScript$1;->label:I

    invoke-direct {p1, v5, v6, v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->reinitializeSandbox(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    return-object v3

    :cond_6
    throw p2
.end method

.method public put(Ljava/lang/String;Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Ljava/lang/Number;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    instance-of v0, p2, Ljava/lang/Boolean;

    :goto_0
    sget-object v2, LTi2;->a:LTi2;

    if-eqz v0, :cond_1

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_3

    :cond_1
    instance-of v0, p2, Ljava/lang/String;

    if-eqz v0, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    instance-of v0, p2, Ljava/util/Map;

    :goto_1
    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    instance-of v1, p2, Ljava/util/List;

    :goto_2
    if-eqz v1, :cond_5

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->gson:LTi0;

    invoke-virtual {v0, p2}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    :goto_3
    sget-object v0, Lcom/adapty/ui/internal/script/JSPathUtils;->INSTANCE:Lcom/adapty/ui/internal/script/JSPathUtils;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/script/JSPathUtils;->parsePath(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    const-string v3, "scriptValue"

    invoke-static {p2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1, p2}, Lcom/adapty/ui/internal/script/JSPathUtils;->generateSetValueScript(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "put(\'"

    const-string v1, "\')"

    invoke-static {v0, p1, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$put$2;

    const/4 v1, 0x0

    invoke-direct {v0, p2, v1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$put$2;-><init>(Ljava/lang/String;LyF;)V

    invoke-direct {p0, p1, v2, v0, p3}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->withSandboxRecovery(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_4

    return-object p1

    :cond_4
    return-object v2

    :cond_5
    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance p3, Lcom/adapty/ui/internal/script/JSEngineAndroidx$put$scriptValue$1;

    invoke-direct {p3, p2}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$put$scriptValue$1;-><init>(Ljava/lang/Object;)V

    invoke-static {p1, p3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v2
.end method

.method public reset(LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;

    iget v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;-><init>(Lcom/adapty/ui/internal/script/JSEngineAndroidx;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;->label:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v0, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-direct {p0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->tearDownIsolate()V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->addedInterfaces:Ljava/util/Set;

    invoke-interface {p1}, Ljava/util/Set;->clear()V

    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsSandbox:LCA0;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, LCA0;->e()LwA0;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->jsIsolate:LwA0;

    iput-object p0, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;->L$0:Ljava/lang/Object;

    iput v5, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;->label:I

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->setupGlobalBridge(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v0, p0

    :goto_1
    invoke-direct {v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->startPollLoop()V

    return-object v3

    :cond_5
    iput v4, v0, Lcom/adapty/ui/internal/script/JSEngineAndroidx$reset$1;->label:I

    invoke-virtual {p0, v0}, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->initialize(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    :goto_3
    return-object v3
.end method

.method public final setOnSandboxDied(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineAndroidx;->onSandboxDied:Lkotlin/jvm/functions/Function1;

    return-void
.end method
