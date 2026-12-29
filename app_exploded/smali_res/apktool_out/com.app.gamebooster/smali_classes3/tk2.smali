.class public final Ltk2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Landroid/content/Context;

.field public final synthetic h:Landroid/content/BroadcastReceiver$PendingResult;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/BroadcastReceiver$PendingResult;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Ltk2;->g:Landroid/content/Context;

    iput-object p2, p0, Ltk2;->h:Landroid/content/BroadcastReceiver$PendingResult;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, Ltk2;

    iget-object v1, p0, Ltk2;->g:Landroid/content/Context;

    iget-object v2, p0, Ltk2;->h:Landroid/content/BroadcastReceiver$PendingResult;

    invoke-direct {v0, v1, v2, p1}, Ltk2;-><init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Ltk2;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Ltk2;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Ltk2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Ltk2;->f:I

    iget-object v2, p0, Ltk2;->g:Landroid/content/Context;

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

    iput v3, p0, Ltk2;->f:I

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

    iget-object v1, p0, Ltk2;->h:Landroid/content/BroadcastReceiver$PendingResult;

    if-nez p1, :cond_3

    const-string p1, "UpgradeReceiver skipped due to failed OneSignal init"

    const/4 v2, 0x0

    invoke-static {p1, v2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    return-object v0

    :cond_3
    sget-object p1, Lre1;->a:Lre1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->e()LYo0;

    move-result-object p1

    const-class v4, LRn0;

    invoke-interface {p1, v4}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRn0;

    check-cast p1, Lcom/onesignal/notifications/internal/restoration/impl/NotificationRestoreWorkManager;

    invoke-virtual {p1, v2, v3}, Lcom/onesignal/notifications/internal/restoration/impl/NotificationRestoreWorkManager;->a(Landroid/content/Context;Z)V

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    :cond_4
    return-object v0
.end method
