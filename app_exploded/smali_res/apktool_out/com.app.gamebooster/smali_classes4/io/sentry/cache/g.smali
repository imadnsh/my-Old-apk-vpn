.class public final Lio/sentry/cache/g;
.super Lio/sentry/J1;
.source "SourceFile"


# static fields
.field public static final f:Ljava/nio/charset/Charset;

.field public static final g:Ljava/lang/Object;

.field public static final h:Ljava/lang/Object;


# instance fields
.field public final a:Lio/sentry/android/core/SentryAndroidOptions;

.field public final b:Lio/sentry/util/f;

.field public final c:Ljava/util/concurrent/ConcurrentHashMap;

.field public final d:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public final e:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "UTF-8"

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    sput-object v0, Lio/sentry/cache/g;->f:Ljava/nio/charset/Charset;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/cache/g;->g:Ljava/lang/Object;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/cache/g;->h:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/sentry/util/f;

    new-instance v1, Lcl2;

    const/16 v2, 0x1c

    invoke-direct {v1, p0, v2}, Lcl2;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v1}, Lio/sentry/util/f;-><init>(Lio/sentry/util/e;)V

    iput-object v0, p0, Lio/sentry/cache/g;->b:Lio/sentry/util/f;

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/cache/g;->c:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    iput-object v0, p0, Lio/sentry/cache/g;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lio/sentry/cache/g;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p1, p0, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Collection;)V
    .locals 1

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->isEnableScopePersistence()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lio/sentry/cache/g;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    sget-object v0, Lio/sentry/cache/g;->h:Ljava/lang/Object;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->offer(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Lio/sentry/cache/g;->s()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final c(Lio/sentry/h3;Lio/sentry/G1;)V
    .locals 3

    if-nez p1, :cond_0

    iget-object p1, p2, Lio/sentry/G1;->s:LyQ;

    new-instance p2, Lio/sentry/h3;

    iget-object v0, p1, LyQ;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/protocol/w;

    iget-object p1, p1, LyQ;->c:Ljava/lang/Object;

    check-cast p1, Lio/sentry/j3;

    const-string v1, "default"

    const/4 v2, 0x0

    invoke-direct {p2, v0, p1, v1, v2}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/String;Lio/sentry/j3;)V

    const-string p1, "auto"

    iput-object p1, p2, Lio/sentry/h3;->i:Ljava/lang/String;

    move-object p1, p2

    :cond_0
    const-string p2, "trace.json"

    invoke-virtual {p0, p1, p2}, Lio/sentry/cache/g;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final d(Lio/sentry/protocol/e;)V
    .locals 1

    const-string v0, "contexts.json"

    invoke-virtual {p0, p1, v0}, Lio/sentry/cache/g;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final e(Lio/sentry/g;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->isEnableScopePersistence()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lio/sentry/cache/g;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->offer(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Lio/sentry/cache/g;->s()V

    return-void
.end method

.method public final f(Ljava/util/concurrent/ConcurrentHashMap;)V
    .locals 1

    const-string v0, "extras.json"

    invoke-virtual {p0, p1, v0}, Lio/sentry/cache/g;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final i(Ljava/util/List;)V
    .locals 1

    const-string v0, "fingerprint.json"

    invoke-virtual {p0, p1, v0}, Lio/sentry/cache/g;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final j(Ljava/util/concurrent/ConcurrentHashMap;)V
    .locals 1

    const-string v0, "tags.json"

    invoke-virtual {p0, p1, v0}, Lio/sentry/cache/g;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final k(Lio/sentry/protocol/I;)V
    .locals 1

    const-string v0, "user.json"

    invoke-virtual {p0, p1, v0}, Lio/sentry/cache/g;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final l(Ljava/lang/String;)V
    .locals 1

    const-string v0, "transaction.json"

    invoke-virtual {p0, p1, v0}, Lio/sentry/cache/g;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final n(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    const-string v1, ".scope-cache"

    invoke-static {v0, v1, p1}, Lio/sentry/cache/a;->a(Lio/sentry/android/core/SentryAndroidOptions;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final o(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->isEnableScopePersistence()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    sget-object p1, Lio/sentry/cache/g;->g:Ljava/lang/Object;

    :cond_1
    iget-object v0, p0, Lio/sentry/cache/g;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lio/sentry/cache/g;->s()V

    return-void
.end method

.method public final p(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1

    const-string v0, "breadcrumbs.json"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_0
    iget-object p2, p0, Lio/sentry/cache/g;->b:Lio/sentry/util/f;

    invoke-virtual {p2}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lio/sentry/cache/tape/f;

    invoke-virtual {p2}, Lio/sentry/cache/tape/f;->i0()Ljava/util/List;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const/4 p3, 0x0

    new-array p3, p3, [Ljava/lang/Object;

    const-string v0, "Unable to read serialized breadcrumbs from QueueFile"

    invoke-interface {p1, p2, v0, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const-string v0, ".scope-cache"

    invoke-static {p1, v0, p2, p3}, Lio/sentry/cache/a;->c(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final r(Lio/sentry/protocol/w;)V
    .locals 1

    const-string v0, "replay.json"

    invoke-virtual {p0, p1, v0}, Lio/sentry/cache/g;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final s()V
    .locals 6

    iget-object v0, p0, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    const/4 v1, 0x1

    iget-object v2, p0, Lio/sentry/cache/g;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x0

    invoke-virtual {v2, v3, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object v1

    new-instance v4, Lio/sentry/cache/f;

    const/4 v5, 0x0

    invoke-direct {v4, p0, v5}, Lio/sentry/cache/f;-><init>(Lio/sentry/cache/g;I)V

    invoke-interface {v1, v4}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/Future;->isCancelled()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    :goto_0
    return-void

    :goto_1
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Scope persistence flush could not be submitted"

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
