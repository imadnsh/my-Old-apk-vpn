.class public final Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/notifications/services/ADMMessageHandlerJob;->onMessage(Landroid/content/Context;Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public f:I

.field public final synthetic g:Landroid/content/Context;

.field public final synthetic h:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Bundle;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/os/Bundle;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->g:Landroid/content/Context;

    iput-object p2, p0, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->h:Landroid/os/Bundle;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;

    iget-object v1, p0, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->g:Landroid/content/Context;

    iget-object v2, p0, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->h:Landroid/os/Bundle;

    invoke-direct {v0, v1, v2, p1}, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;-><init>(Landroid/content/Context;Landroid/os/Bundle;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->f:I

    const-string v2, "$safeContext"

    iget-object v3, p0, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->g:Landroid/content/Context;

    const/4 v4, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput v4, p0, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->f:I

    invoke-static {v3, p0}, Lre1;->h(Landroid/content/Context;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    sget-object v0, LTi2;->a:LTi2;

    if-nez p1, :cond_3

    const-string p1, "onMessage skipped due to failed OneSignal init"

    const/4 v1, 0x0

    invoke-static {p1, v1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_3
    sget-object p1, Lre1;->a:Lre1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->e()LYo0;

    move-result-object p1

    const-class v1, Lxn0;

    invoke-interface {p1, v1}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lxn0;

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/onesignal/notifications/services/ADMMessageHandlerJob$a;->h:Landroid/os/Bundle;

    check-cast p1, LL91;

    invoke-virtual {p1, v3, v1}, LL91;->a(Landroid/content/Context;Landroid/os/Bundle;)Lwn0;

    return-object v0
.end method
