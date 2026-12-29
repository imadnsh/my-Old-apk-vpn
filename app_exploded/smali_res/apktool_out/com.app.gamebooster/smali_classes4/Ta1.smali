.class public final LTa1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;


# direct methods
.method public constructor <init>(Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LTa1;->g:Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, LTa1;

    iget-object v1, p0, LTa1;->g:Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;

    invoke-direct {v0, v1, p1}, LTa1;-><init>(Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LTa1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LTa1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LTa1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LTa1;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, LTa1;->g:Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string v1, "getApplicationContext(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput v4, p0, LTa1;->f:I

    invoke-static {p1, p0}, Lre1;->h(Landroid/content/Context;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez p1, :cond_4

    new-instance p1, LoV0;

    const/16 v0, 0xb

    invoke-direct {p1, v5, v0}, LoV0;-><init>(Ljava/lang/Object;I)V

    :goto_1
    invoke-virtual {v5, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-object v2

    :cond_4
    :try_start_3
    sget-object p1, Lre1;->a:Lre1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->e()LYo0;

    move-result-object p1

    const-class v1, LIn0;

    invoke-interface {p1, v1}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LIn0;

    invoke-virtual {v5}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    const-string v4, "getIntent(...)"

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput v3, p0, LTa1;->f:I

    check-cast p1, LZa1;

    invoke-virtual {p1, v5, v1, p0}, LZa1;->c(Landroid/content/Context;Landroid/content/Intent;LP32;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-ne p1, v0, :cond_5

    :goto_2
    return-object v0

    :cond_5
    :goto_3
    new-instance p1, LoV0;

    const/16 v0, 0xb

    invoke-direct {p1, v5, v0}, LoV0;-><init>(Ljava/lang/Object;I)V

    goto :goto_1

    :goto_4
    new-instance v0, LoV0;

    const/16 v1, 0xb

    invoke-direct {v0, v5, v1}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v5, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    throw p1
.end method
