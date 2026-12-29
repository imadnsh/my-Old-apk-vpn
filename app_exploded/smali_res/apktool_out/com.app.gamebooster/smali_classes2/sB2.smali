.class public final LsB2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LqC2;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LGB2;

.field public final c:Ljava/util/concurrent/ConcurrentHashMap;

.field public d:LmB2;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, LsB2;->c:Ljava/util/concurrent/ConcurrentHashMap;

    iput-object p1, p0, LsB2;->a:Landroid/content/Context;

    invoke-static {p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzf;->zza(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, LGB2;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    new-instance v1, Lwg1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const-string v2, "HsdpService"

    invoke-direct {v0, p1, v2, p2, v1}, LGB2;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;LCB2;)V

    iput-object v0, p0, LsB2;->b:LGB2;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "HSDP service is not available."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static b(LsB2;Ljava/lang/String;ILjava/lang/Runnable;)V
    .locals 7

    iget-object v0, p0, LsB2;->b:LGB2;

    iget-object v0, v0, LGB2;->a:Lcom/google/android/gms/internal/playcore_hsdp/zzg;

    invoke-interface {v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzg;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;

    new-instance v1, LnB2;

    const/4 v6, 0x1

    move-object v2, p0

    move-object v3, p1

    move v4, p2

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, LnB2;-><init>(Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;IIZLql0;)V
    .locals 2

    new-instance v0, LxB2;

    invoke-direct {v0, p1, p7}, LxB2;-><init>(Ljava/lang/String;Lql0;)V

    iget-object v1, p0, LsB2;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LxB2;

    if-eqz v0, :cond_0

    iput-object p7, v0, LxB2;->b:Lql0;

    :cond_0
    move p7, p6

    new-instance p6, Landroid/os/Bundle;

    invoke-direct {p6}, Landroid/os/Bundle;-><init>()V

    const-string v0, "windowToken"

    invoke-virtual {p6, v0, p3}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    const-string p3, "clientWindowWidthPx"

    invoke-virtual {p6, p3, p4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string p3, "clientWindowHeightPx"

    invoke-virtual {p6, p3, p5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string p3, "sdkVersion"

    const-string p4, "2.0.0"

    invoke-virtual {p6, p3, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p3, "requestTimestampMs"

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide p4

    invoke-virtual {p6, p3, p4, p5}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    const-string p3, "autoTrigger"

    invoke-virtual {p6, p3, p7}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    move-object p4, p1

    new-instance p1, LMu;

    move-object p5, p2

    const/4 p2, 0x6

    const/4 p7, 0x0

    move-object p3, p0

    invoke-direct/range {p1 .. p7}, LMu;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    iget-object p2, p3, LsB2;->b:LGB2;

    invoke-virtual {p2, p1}, LGB2;->a(Ljava/lang/Runnable;)V

    return-void
.end method
