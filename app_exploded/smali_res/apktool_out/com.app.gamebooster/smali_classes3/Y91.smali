.class public final LY91;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Landroid/content/Context;

.field public final synthetic h:Landroid/content/BroadcastReceiver$PendingResult;

.field public final synthetic i:Landroid/content/Intent;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;Landroid/content/Intent;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/BroadcastReceiver$PendingResult;",
            "Landroid/content/Intent;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LY91;->g:Landroid/content/Context;

    iput-object p2, p0, LY91;->h:Landroid/content/BroadcastReceiver$PendingResult;

    iput-object p3, p0, LY91;->i:Landroid/content/Intent;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, LY91;

    iget-object v1, p0, LY91;->h:Landroid/content/BroadcastReceiver$PendingResult;

    iget-object v2, p0, LY91;->i:Landroid/content/Intent;

    iget-object v3, p0, LY91;->g:Landroid/content/Context;

    invoke-direct {v0, v3, v1, v2, p1}, LY91;-><init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;Landroid/content/Intent;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LY91;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LY91;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LY91;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LY91;->f:I

    sget-object v2, LTi2;->a:LTi2;

    iget-object v3, p0, LY91;->h:Landroid/content/BroadcastReceiver$PendingResult;

    iget-object v4, p0, LY91;->g:Landroid/content/Context;

    const/4 v5, 0x1

    const/4 v6, 0x2

    if-eqz v1, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v6, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string v1, "getApplicationContext(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput v5, p0, LY91;->f:I

    invoke-static {p1, p0}, Lre1;->h(Landroid/content/Context;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const/4 v1, 0x0

    if-nez p1, :cond_4

    const-string p1, "NotificationOpenedReceiver skipped due to failed OneSignal init"

    invoke-static {p1, v1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    return-object v2

    :cond_4
    sget-object p1, Lre1;->a:Lre1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->e()LYo0;

    move-result-object p1

    const-class v5, LIn0;

    invoke-interface {p1, v5}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LIn0;

    sget-object v5, LJU;->a:LAP;

    sget-object v5, LlV0;->a:Lqj0;

    new-instance v7, LX91;

    iget-object v8, p0, LY91;->i:Landroid/content/Intent;

    invoke-direct {v7, p1, v4, v8, v1}, LX91;-><init>(LIn0;Landroid/content/Context;Landroid/content/Intent;LyF;)V

    iput v6, p0, LY91;->f:I

    invoke-static {v5, v7, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    :goto_1
    return-object v0

    :cond_5
    :goto_2
    if-eqz v3, :cond_6

    invoke-virtual {v3}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    :cond_6
    return-object v2
.end method
