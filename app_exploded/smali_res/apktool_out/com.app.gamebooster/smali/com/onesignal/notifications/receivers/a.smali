.class public final Lcom/onesignal/notifications/receivers/a;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Landroid/content/Context;

.field public final synthetic h:Landroid/content/BroadcastReceiver$PendingResult;

.field public final synthetic i:Landroid/content/Intent;

.field public final synthetic j:Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver;

.field public final synthetic k:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;Landroid/content/Intent;Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver;Landroid/os/Bundle;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/BroadcastReceiver$PendingResult;",
            "Landroid/content/Intent;",
            "Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver;",
            "Landroid/os/Bundle;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/onesignal/notifications/receivers/a;->g:Landroid/content/Context;

    iput-object p2, p0, Lcom/onesignal/notifications/receivers/a;->h:Landroid/content/BroadcastReceiver$PendingResult;

    iput-object p3, p0, Lcom/onesignal/notifications/receivers/a;->i:Landroid/content/Intent;

    iput-object p4, p0, Lcom/onesignal/notifications/receivers/a;->j:Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver;

    iput-object p5, p0, Lcom/onesignal/notifications/receivers/a;->k:Landroid/os/Bundle;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 7

    new-instance v0, Lcom/onesignal/notifications/receivers/a;

    iget-object v4, p0, Lcom/onesignal/notifications/receivers/a;->j:Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver;

    iget-object v5, p0, Lcom/onesignal/notifications/receivers/a;->k:Landroid/os/Bundle;

    iget-object v1, p0, Lcom/onesignal/notifications/receivers/a;->g:Landroid/content/Context;

    iget-object v2, p0, Lcom/onesignal/notifications/receivers/a;->h:Landroid/content/BroadcastReceiver$PendingResult;

    iget-object v3, p0, Lcom/onesignal/notifications/receivers/a;->i:Landroid/content/Intent;

    move-object v6, p1

    invoke-direct/range {v0 .. v6}, Lcom/onesignal/notifications/receivers/a;-><init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;Landroid/content/Intent;Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver;Landroid/os/Bundle;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcom/onesignal/notifications/receivers/a;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/onesignal/notifications/receivers/a;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcom/onesignal/notifications/receivers/a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/onesignal/notifications/receivers/a;->f:I

    iget-object v2, p0, Lcom/onesignal/notifications/receivers/a;->g:Landroid/content/Context;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string v1, "getApplicationContext(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput v3, p0, Lcom/onesignal/notifications/receivers/a;->f:I

    invoke-static {p1, p0}, Lre1;->h(Landroid/content/Context;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    sget-object v0, LTi2;->a:LTi2;

    iget-object v1, p0, Lcom/onesignal/notifications/receivers/a;->h:Landroid/content/BroadcastReceiver$PendingResult;

    if-nez p1, :cond_3

    const-string p1, "FCMBroadcastReceiver skipped due to failed OneSignal init"

    const/4 v2, 0x0

    invoke-static {p1, v2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    return-object v0

    :cond_3
    sget-object p1, Lre1;->a:Lre1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->e()LYo0;

    move-result-object p1

    const-class v4, Lxn0;

    invoke-interface {p1, v4}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lxn0;

    sget-object v4, Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver;->a:Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver$a;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "com.google.android.c2dm.intent.RECEIVE"

    iget-object v5, p0, Lcom/onesignal/notifications/receivers/a;->i:Landroid/content/Intent;

    invoke-virtual {v5}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    const/4 v6, -0x1

    iget-object v7, p0, Lcom/onesignal/notifications/receivers/a;->j:Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver;

    if-eqz v4, :cond_8

    const-string v4, "message_type"

    invoke-virtual {v5, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_4

    const-string v5, "gcm"

    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_8

    :cond_4
    iget-object v4, p0, Lcom/onesignal/notifications/receivers/a;->k:Landroid/os/Bundle;

    check-cast p1, LL91;

    invoke-virtual {p1, v2, v4}, LL91;->a(Landroid/content/Context;Landroid/os/Bundle;)Lwn0;

    move-result-object p1

    iget-boolean p1, p1, Lwn0;->a:Z

    if-ne p1, v3, :cond_6

    invoke-virtual {v7}, Landroid/content/BroadcastReceiver;->isOrderedBroadcast()Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {v7}, Landroid/content/BroadcastReceiver;->abortBroadcast()V

    invoke-virtual {v7, v6}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    :cond_5
    if-eqz v1, :cond_a

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    return-object v0

    :cond_6
    invoke-virtual {v7}, Landroid/content/BroadcastReceiver;->isOrderedBroadcast()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {v7, v6}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    :cond_7
    if-eqz v1, :cond_a

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    return-object v0

    :cond_8
    invoke-virtual {v7}, Landroid/content/BroadcastReceiver;->isOrderedBroadcast()Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-virtual {v7, v6}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    :cond_9
    if-eqz v1, :cond_a

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    :cond_a
    return-object v0
.end method
