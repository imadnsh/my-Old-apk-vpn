.class public final Lv60;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ltm0;


# instance fields
.field public final a:LWl0;

.field public final b:LpD;

.field public final c:Lv42;

.field public final d:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(LWl0;LpD;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv60;->a:LWl0;

    iput-object p2, p0, Lv60;->b:LpD;

    new-instance p1, Lv60$a;

    invoke-direct {p1, p0}, Lv60$a;-><init>(Lv60;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lv60;->c:Lv42;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lv60;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 6

    const-string v0, "HttpClient: OneSignal-Fid-Env "

    :try_start_0
    iget-object v1, p0, Lv60;->b:LpD;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->isInitializedWithRemote()Z

    move-result v2

    invoke-virtual {v1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, LoD;->getDashboardSenderAppId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, LoD;->getGoogleProjectNumber()Ljava/lang/String;

    move-result-object v1

    const-string v5, "appId"

    invoke-static {v3, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x0

    if-eqz v2, :cond_0

    invoke-static {v4, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, v5

    :goto_0
    iget-object v2, p0, Lv60;->c:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lx9;

    invoke-virtual {v2, v1}, Lx9;->a(Ljava/lang/String;)Lw60;

    move-result-object v1

    invoke-virtual {v1}, Lw60;->a()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lv60;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v5}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v1

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    return-object v1

    :goto_1
    const-string v1, "HttpClient: OneSignal-Fid-Env probe failed"

    invoke-static {v1, v0}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string v0, ""

    return-object v0
.end method
