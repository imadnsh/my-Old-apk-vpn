.class public final Lfm1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/speedchecker/android/sdk/Workers/PassiveWorker;


# direct methods
.method public constructor <init>(Lcom/speedchecker/android/sdk/Workers/PassiveWorker;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfm1;->e:Lcom/speedchecker/android/sdk/Workers/PassiveWorker;

    iput-object p2, p0, Lfm1;->a:Ljava/lang/String;

    iput-object p3, p0, Lfm1;->b:Ljava/lang/String;

    iput-object p4, p0, Lfm1;->c:Ljava/lang/String;

    iput-object p5, p0, Lfm1;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PassiveWorker::onServiceConnected() -> "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/content/ComponentName;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance p1, Landroid/os/Messenger;

    new-instance v0, LL6;

    const/4 v1, 0x4

    iget-object v2, p0, Lfm1;->e:Lcom/speedchecker/android/sdk/Workers/PassiveWorker;

    invoke-direct {v0, v2, v1}, LL6;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p1, v0}, Landroid/os/Messenger;-><init>(Landroid/os/Handler;)V

    iput-object p1, v2, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->c:Landroid/os/Messenger;

    new-instance p1, Landroid/os/Messenger;

    invoke-direct {p1, p2}, Landroid/os/Messenger;-><init>(Landroid/os/IBinder;)V

    iput-object p1, v2, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->a:Landroid/os/Messenger;

    const/4 p1, 0x1

    iput-boolean p1, v2, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->b:Z

    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    const-string v0, "uniqueID"

    iget-object v1, p0, Lfm1;->a:Ljava/lang/String;

    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "customerTag"

    iget-object v1, p0, Lfm1;->c:Ljava/lang/String;

    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "customerID"

    iget-object v1, p0, Lfm1;->d:Ljava/lang/String;

    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "locationStr"

    iget-object v1, p0, Lfm1;->b:Ljava/lang/String;

    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-static {v0, p1, p2}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    iget-object p2, v2, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->c:Landroid/os/Messenger;

    iput-object p2, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    :try_start_0
    iget-object p2, v2, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->a:Landroid/os/Messenger;

    invoke-virtual {p2, p1}, Landroid/os/Messenger;->send(Landroid/os/Message;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PassiveWorker::onServiceDisconnected() -> "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/content/ComponentName;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 p1, 0x0

    iget-object v0, p0, Lfm1;->e:Lcom/speedchecker/android/sdk/Workers/PassiveWorker;

    iput-object p1, v0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->a:Landroid/os/Messenger;

    const/4 p1, 0x0

    iput-boolean p1, v0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->b:Z

    return-void
.end method
