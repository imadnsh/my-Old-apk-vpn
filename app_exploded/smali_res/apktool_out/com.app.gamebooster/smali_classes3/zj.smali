.class public final Lzj;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lxj;

.field public c:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;Lyj;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lzj;->a:Landroid/content/Context;

    new-instance p1, Lxj;

    invoke-direct {p1, p0, p2, p3}, Lxj;-><init>(Lzj;Landroid/os/Handler;Lyj;)V

    iput-object p1, p0, Lzj;->b:Lxj;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 3

    iget-object v0, p0, Lzj;->b:Lxj;

    iget-object v1, p0, Lzj;->a:Landroid/content/Context;

    if-eqz p1, :cond_0

    iget-boolean v2, p0, Lzj;->c:Z

    if-nez v2, :cond_0

    new-instance p1, Landroid/content/IntentFilter;

    const-string v2, "android.media.AUDIO_BECOMING_NOISY"

    invoke-direct {p1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lzj;->c:Z

    return-void

    :cond_0
    if-nez p1, :cond_1

    iget-boolean p1, p0, Lzj;->c:Z

    if-eqz p1, :cond_1

    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lzj;->c:Z

    :cond_1
    return-void
.end method
