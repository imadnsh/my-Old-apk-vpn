.class public final LGB2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/google/android/gms/internal/playcore_hsdp/zzg;

.field public final b:Landroid/content/Context;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/util/ArrayList;

.field public final e:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public f:Z

.field public final g:Landroid/content/Intent;

.field public final h:LCB2;

.field public final i:LFB2;

.field public j:LN21;

.field public k:Landroid/os/IInterface;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;LCB2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LGB2;->d:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, LGB2;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    iput-object p1, p0, LGB2;->b:Landroid/content/Context;

    iput-object p2, p0, LGB2;->c:Ljava/lang/String;

    iput-object p3, p0, LGB2;->g:Landroid/content/Intent;

    iput-object p4, p0, LGB2;->h:LCB2;

    new-instance p1, LxE;

    invoke-direct {p1, p2}, LxE;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzj;->zza(Lcom/google/android/gms/internal/playcore_hsdp/zzg;)Lcom/google/android/gms/internal/playcore_hsdp/zzg;

    move-result-object p1

    iput-object p1, p0, LGB2;->a:Lcom/google/android/gms/internal/playcore_hsdp/zzg;

    new-instance p1, LFB2;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LFB2;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LGB2;->i:LFB2;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Runnable;)V
    .locals 2

    new-instance v0, Lhy2;

    const/16 v1, 0xc

    invoke-direct {v0, v1, p0, p1}, Lhy2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, LGB2;->c(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final b()V
    .locals 5

    iget-object v0, p0, LGB2;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LsB2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "HsdpClientImpl"

    const-string v3, "HSDP bound service disconnected"

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v2, v1, LsB2;->b:LGB2;

    iget-object v2, v2, LGB2;->a:Lcom/google/android/gms/internal/playcore_hsdp/zzg;

    invoke-interface {v2}, Lcom/google/android/gms/internal/playcore_hsdp/zzg;->zza()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Handler;

    new-instance v3, LK82;

    const/16 v4, 0x11

    invoke-direct {v3, v1, v4}, LK82;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final c(Ljava/lang/Runnable;)V
    .locals 3

    iget-object v0, p0, LGB2;->a:Lcom/google/android/gms/internal/playcore_hsdp/zzg;

    invoke-interface {v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzg;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;

    new-instance v1, LU3;

    const/4 v2, 0x3

    invoke-direct {v1, p1, v2}, LU3;-><init>(Ljava/lang/Runnable;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
