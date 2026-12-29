.class public final Lgc1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUn0;
.implements LKn0;
.implements LVl0;


# instance fields
.field public final a:LWl0;

.field public final b:LLn0;

.field public final c:LRn0;

.field public final d:LFn0;

.field public final e:LPn0;

.field public final f:LSn0;

.field public g:Z

.field public final h:LF20;


# direct methods
.method public constructor <init>(LWl0;LLn0;LRn0;LFn0;LPn0;LSn0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationPermissionController"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationRestoreWorkManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationLifecycleService"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationDataController"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_summaryManager"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgc1;->a:LWl0;

    iput-object p2, p0, Lgc1;->b:LLn0;

    iput-object p3, p0, Lgc1;->c:LRn0;

    iput-object p4, p0, Lgc1;->d:LFn0;

    iput-object p5, p0, Lgc1;->e:LPn0;

    iput-object p6, p0, Lgc1;->f:LSn0;

    sget-object p3, Lta1;->a:Lta1;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p4, p1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p3, 0x0

    invoke-static {p4, p3}, Lta1;->a(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p4

    iput-boolean p4, p0, Lgc1;->g:Z

    new-instance p4, LF20;

    invoke-direct {p4}, LF20;-><init>()V

    iput-object p4, p0, Lgc1;->h:LF20;

    invoke-virtual {p1, p0}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    check-cast p2, Lcb1;

    invoke-virtual {p2, p0}, Lcb1;->i(Ljava/lang/Object;)V

    new-instance p1, Lgc1$a;

    invoke-direct {p1, p0, p3}, Lgc1$a;-><init>(Lgc1;LyF;)V

    const/4 p2, 0x1

    invoke-static {p1, p2}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method


# virtual methods
.method public final a(Lzn0;)V
    .locals 2

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "NotificationsManager.removeClickListener(listener: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lgc1;->d:LFn0;

    check-cast v0, Lva1;

    iget-object v0, v0, Lva1;->m:LF20;

    invoke-virtual {v0, p1}, LF20;->e(Ljava/lang/Object;)V

    return-void
.end method

.method public final b(Lcom/onesignal/rnonesignalandroid/RNOneSignal;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "NotificationsManager.removeForegroundLifecycleListener(listener: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lgc1;->d:LFn0;

    check-cast v0, Lva1;

    iget-object v0, v0, Lva1;->l:LF20;

    invoke-virtual {v0, p1}, LF20;->e(Ljava/lang/Object;)V

    return-void
.end method

.method public final c()V
    .locals 2

    const-string v0, "NotificationsManager.clearAllNotifications()"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lhc1;

    invoke-direct {v0, p0, v1}, Lhc1;-><init>(Lgc1;LyF;)V

    const/4 v1, 0x1

    invoke-static {v0, v1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final d(Lcom/onesignal/rnonesignalandroid/RNOneSignal;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "NotificationsManager.addForegroundLifecycleListener(listener: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lgc1;->d:LFn0;

    check-cast v0, Lva1;

    iget-object v0, v0, Lva1;->l:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method

.method public final e(Lzn0;)V
    .locals 6

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "NotificationsManager.addClickListener(handler: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lgc1;->d:LFn0;

    check-cast v0, Lva1;

    iget-object v1, v0, Lva1;->n:LRh;

    iget-object v2, v0, Lva1;->m:LF20;

    invoke-virtual {v2, p1}, LF20;->i(Ljava/lang/Object;)V

    invoke-virtual {v2}, LF20;->c()Z

    move-result p1

    if-eqz p1, :cond_1

    const-string p1, "<this>"

    invoke-static {v1, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/json/JSONArray;

    sget-object v4, Lta1;->a:Lta1;

    iget-object v5, v0, Lva1;->b:Lkp0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v5}, Lta1;->b(Lorg/json/JSONArray;Lkp0;)LN91;

    move-result-object v3

    new-instance v4, Lwa1;

    invoke-direct {v4, v3}, Lwa1;-><init>(LN91;)V

    invoke-virtual {v2, v4}, LF20;->b(Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LRh;->clear()V

    :cond_1
    return-void
.end method

.method public final f(ZLyF;)Ljava/lang/Object;
    .locals 3

    const-string v0, "NotificationsManager.requestPermission()"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, LlV0;->a:Lqj0;

    new-instance v2, Llc1;

    invoke-direct {v2, p0, p1, v1}, Llc1;-><init>(Lgc1;ZLyF;)V

    invoke-static {v0, v2, p2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final g()V
    .locals 0

    return-void
.end method

.method public final h(Leo0;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "NotificationsManager.addPermissionObserver(observer: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lgc1;->h:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method

.method public final i(Lcom/onesignal/rnonesignalandroid/RNOneSignal;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "NotificationsManager.removePermissionObserver(observer: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lgc1;->h:LF20;

    invoke-virtual {v0, p1}, LF20;->e(Ljava/lang/Object;)V

    return-void
.end method

.method public final j()Z
    .locals 1

    iget-boolean v0, p0, Lgc1;->g:Z

    return v0
.end method

.method public final k(Ljava/lang/String;)V
    .locals 2

    const-string v0, "group"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "NotificationsManager.removeGroupedNotifications(group: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Ljc1;

    invoke-direct {v0, p0, p1, v1}, Ljc1;-><init>(Lgc1;Ljava/lang/String;LyF;)V

    const/4 p1, 0x1

    invoke-static {v0, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final l(I)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "NotificationsManager.removeNotification(id: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lkc1;

    invoke-direct {v0, p0, p1, v1}, Lkc1;-><init>(Lgc1;ILyF;)V

    const/4 p1, 0x1

    invoke-static {v0, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final m()Z
    .locals 4

    iget-object v0, p0, Lgc1;->b:LLn0;

    check-cast v0, Lcb1;

    iget-object v0, v0, Lcb1;->d:LCo0;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    check-cast v0, Llr1;

    const-string v2, "OneSignal"

    const-string v3, "USER_RESOLVED_PERMISSION_android.permission.POST_NOTIFICATIONS"

    invoke-virtual {v0, v2, v3, v1}, Llr1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final n(Z)V
    .locals 1

    iget-boolean v0, p0, Lgc1;->g:Z

    iput-boolean p1, p0, Lgc1;->g:Z

    if-eq v0, p1, :cond_0

    new-instance v0, Lmc1;

    invoke-direct {v0, p1}, Lmc1;-><init>(Z)V

    iget-object p1, p0, Lgc1;->h:LF20;

    invoke-virtual {p1, v0}, LF20;->b(Lkotlin/jvm/functions/Function1;)V

    :cond_0
    return-void
.end method

.method public final p(Z)V
    .locals 0

    new-instance p1, Lic1;

    invoke-direct {p1, p0}, Lic1;-><init>(Lgc1;)V

    invoke-static {p1}, LLV1;->Z(Lte0;)V

    return-void
.end method
