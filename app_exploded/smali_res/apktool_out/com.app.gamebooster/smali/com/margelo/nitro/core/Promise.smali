.class public final Lcom/margelo/nitro/core/Promise;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/margelo/nitro/core/Promise$OnRejectedCallback;,
        Lcom/margelo/nitro/core/Promise$OnResolvedCallback;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation build LkV;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u0000 $*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u0003%&\'B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004B\u0011\u0008\u0013\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0003\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0002H\u0082 \u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000cH\u0082 \u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082 \u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0014H\u0082 \u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005H\u0082 \u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u000bJ\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001a\u0010\u000fJ\'\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u001b\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\'\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\t0\u001b\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00028\u0000H\u0086@\u00a2\u0006\u0004\u0008 \u0010!R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006("
    }
    d2 = {
        "Lcom/margelo/nitro/core/Promise;",
        "T",
        "",
        "<init>",
        "()V",
        "Lcom/facebook/jni/HybridData;",
        "hybridData",
        "(Lcom/facebook/jni/HybridData;)V",
        "result",
        "LTi2;",
        "nativeResolve",
        "(Ljava/lang/Object;)V",
        "",
        "error",
        "nativeReject",
        "(Ljava/lang/Throwable;)V",
        "Lcom/margelo/nitro/core/Promise$OnResolvedCallback;",
        "callback",
        "addOnResolvedListener",
        "(Lcom/margelo/nitro/core/Promise$OnResolvedCallback;)V",
        "Lcom/margelo/nitro/core/Promise$OnRejectedCallback;",
        "addOnRejectedListener",
        "(Lcom/margelo/nitro/core/Promise$OnRejectedCallback;)V",
        "initHybrid",
        "()Lcom/facebook/jni/HybridData;",
        "resolve",
        "reject",
        "Lkotlin/Function1;",
        "listener",
        "then",
        "(Lkotlin/jvm/functions/Function1;)Lcom/margelo/nitro/core/Promise;",
        "catch",
        "await",
        "(LyF;)Ljava/lang/Object;",
        "mHybridData",
        "Lcom/facebook/jni/HybridData;",
        "Companion",
        "OnResolvedCallback",
        "OnRejectedCallback",
        "it1",
        "react-native-nitro-modules_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lit1;

.field private static final defaultScope:LSG;


# instance fields
.field private final mHybridData:Lcom/facebook/jni/HybridData;
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .annotation build LkV;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lit1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/margelo/nitro/core/Promise;->Companion:Lit1;

    sget-object v0, LJU;->a:LAP;

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    sput-object v0, Lcom/margelo/nitro/core/Promise;->defaultScope:LSG;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/margelo/nitro/core/Promise;->initHybrid()Lcom/facebook/jni/HybridData;

    move-result-object v0

    iput-object v0, p0, Lcom/margelo/nitro/core/Promise;->mHybridData:Lcom/facebook/jni/HybridData;

    return-void
.end method

.method private constructor <init>(Lcom/facebook/jni/HybridData;)V
    .locals 0
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .annotation build LkV;
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/margelo/nitro/core/Promise;->mHybridData:Lcom/facebook/jni/HybridData;

    return-void
.end method

.method public static synthetic a(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-static {p1, p0}, Lcom/margelo/nitro/core/Promise;->then$lambda$0(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V

    return-void
.end method

.method public static final synthetic access$getDefaultScope$cp()LSG;
    .locals 1

    sget-object v0, Lcom/margelo/nitro/core/Promise;->defaultScope:LSG;

    return-object v0
.end method

.method private final native addOnRejectedListener(Lcom/margelo/nitro/core/Promise$OnRejectedCallback;)V
.end method

.method private final native addOnResolvedListener(Lcom/margelo/nitro/core/Promise$OnResolvedCallback;)V
.end method

.method private final native initHybrid()Lcom/facebook/jni/HybridData;
.end method

.method private final native nativeReject(Ljava/lang/Throwable;)V
.end method

.method private final native nativeResolve(Ljava/lang/Object;)V
.end method

.method private static final then$lambda$0(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .locals 0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    :cond_0
    if-eqz p1, :cond_1

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_1
    new-instance p0, Ljava/lang/Error;

    const-string p1, "Failed to cast Object to T!"

    invoke-direct {p0, p1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final await(LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, LaL1;

    invoke-static {p1}, Lbv2;->y(LyF;)LyF;

    move-result-object p1

    invoke-direct {v0, p1}, LaL1;-><init>(LyF;)V

    new-instance p1, Ljt1;

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Ljt1;-><init>(LaL1;I)V

    invoke-virtual {p0, p1}, Lcom/margelo/nitro/core/Promise;->then(Lkotlin/jvm/functions/Function1;)Lcom/margelo/nitro/core/Promise;

    new-instance p1, Ljt1;

    const/4 v1, 0x1

    invoke-direct {p1, v0, v1}, Ljt1;-><init>(LaL1;I)V

    invoke-virtual {p0, p1}, Lcom/margelo/nitro/core/Promise;->catch(Lkotlin/jvm/functions/Function1;)Lcom/margelo/nitro/core/Promise;

    invoke-virtual {v0}, LaL1;->b()Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    return-object p1
.end method

.method public final catch(Lkotlin/jvm/functions/Function1;)Lcom/margelo/nitro/core/Promise;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")",
            "Lcom/margelo/nitro/core/Promise<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/margelo/nitro/core/b;

    invoke-direct {v0, p1}, Lcom/margelo/nitro/core/b;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-direct {p0, v0}, Lcom/margelo/nitro/core/Promise;->addOnRejectedListener(Lcom/margelo/nitro/core/Promise$OnRejectedCallback;)V

    return-object p0
.end method

.method public final reject(Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/margelo/nitro/core/Promise;->nativeReject(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final resolve(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    invoke-direct {p0, p1}, Lcom/margelo/nitro/core/Promise;->nativeResolve(Ljava/lang/Object;)V

    return-void
.end method

.method public final then(Lkotlin/jvm/functions/Function1;)Lcom/margelo/nitro/core/Promise;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")",
            "Lcom/margelo/nitro/core/Promise<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/margelo/nitro/core/a;

    invoke-direct {v0, p1}, Lcom/margelo/nitro/core/a;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-direct {p0, v0}, Lcom/margelo/nitro/core/Promise;->addOnResolvedListener(Lcom/margelo/nitro/core/Promise$OnResolvedCallback;)V

    return-object p0
.end method
