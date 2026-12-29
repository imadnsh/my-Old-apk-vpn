.class public final LBA0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public a:Lut;

.field public b:LCA0;

.field public final c:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lut;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBA0;->c:Landroid/content/Context;

    iput-object p2, p0, LBA0;->a:Lut;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;)V
    .locals 2

    iget-object v0, p0, LBA0;->b:LCA0;

    if-eqz v0, :cond_0

    const-string v0, "JavaScriptSandbox"

    const-string v1, "Sandbox has died"

    invoke-static {v0, v1, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v0, p0, LBA0;->b:LCA0;

    invoke-virtual {v0}, LCA0;->i()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, LBA0;->c:Landroid/content/Context;

    invoke-virtual {v0, p0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    sget-object v0, LCA0;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :goto_0
    iget-object v0, p0, LBA0;->a:Lut;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lut;->b(Ljava/lang/Throwable;)V

    :cond_1
    const/4 p1, 0x0

    iput-object p1, p0, LBA0;->a:Lut;

    return-void
.end method

.method public final onBindingDied(Landroid/content/ComponentName;)V
    .locals 1

    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "JavaScriptSandbox internal error: onBindingDied()"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LBA0;->a(Ljava/lang/Exception;)V

    return-void
.end method

.method public final onNullBinding(Landroid/content/ComponentName;)V
    .locals 1

    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "JavaScriptSandbox internal error: onNullBinding()"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LBA0;->a(Ljava/lang/Exception;)V

    return-void
.end method

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 2

    iget-object p1, p0, LBA0;->a:Lut;

    if-nez p1, :cond_0

    return-void

    :cond_0
    sget p1, LWm0;->a:I

    const/4 p1, 0x0

    if-nez p2, :cond_1

    move-object v0, p1

    goto :goto_0

    :cond_1
    sget-object v0, LXm0;->d9:Ljava/lang/String;

    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    if-eqz v0, :cond_2

    instance-of v1, v0, LXm0;

    if-eqz v1, :cond_2

    check-cast v0, LXm0;

    goto :goto_0

    :cond_2
    new-instance v0, LVm0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p2, v0, LVm0;->a:Landroid/os/IBinder;

    :goto_0
    :try_start_0
    new-instance p2, LCA0;

    iget-object v1, p0, LBA0;->c:Landroid/content/Context;

    invoke-direct {p2, v1, p0, v0}, LCA0;-><init>(Landroid/content/Context;LBA0;LXm0;)V

    iput-object p2, p0, LBA0;->b:LCA0;
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v0, p0, LBA0;->a:Lut;

    invoke-virtual {v0, p2}, Lut;->a(Ljava/lang/Object;)V

    iput-object p1, p0, LBA0;->a:Lut;

    return-void

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_1

    :catch_2
    move-exception p1

    goto :goto_3

    :goto_1
    invoke-virtual {p0, p1}, LBA0;->a(Ljava/lang/Exception;)V

    instance-of p2, p1, Ljava/lang/RuntimeException;

    if-eqz p2, :cond_3

    check-cast p1, Ljava/lang/RuntimeException;

    goto :goto_2

    :cond_3
    new-instance p2, Ljava/lang/RuntimeException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    move-object p1, p2

    :goto_2
    throw p1

    :goto_3
    invoke-virtual {p0, p1}, LBA0;->a(Ljava/lang/Exception;)V

    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "JavaScriptSandbox internal error: onServiceDisconnected()"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LBA0;->a(Ljava/lang/Exception;)V

    return-void
.end method
