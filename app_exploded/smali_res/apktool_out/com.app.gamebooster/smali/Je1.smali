.class public final LJe1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWn0;
.implements LYo0;


# instance fields
.field public volatile a:LQA;

.field public volatile b:Lsv0;

.field public c:Ljava/lang/IllegalStateException;

.field public d:LGS0;

.field public final e:LcM;

.field public final f:Lv42;

.field public final g:Lv42;

.field public final h:Lv42;

.field public final i:Lv42;

.field public final j:Lv42;

.field public final k:Lv42;

.field public final l:Lv42;

.field public final m:Ljava/util/List;

.field public final n:LeR1;

.field public final o:Lv42;

.field public p:Ljava/lang/Boolean;

.field public q:Ljava/lang/Boolean;

.field public final r:Ljava/lang/Object;

.field public final s:Ljava/lang/Object;

.field public final t:Ljava/lang/Object;

.field public volatile u:Z

.field public final v:Lv42;

.field public final w:Lv42;

.field public final x:Lv42;


# direct methods
.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, LC90;->a()LQA;

    move-result-object v0

    iput-object v0, p0, LJe1;->a:LQA;

    sget-object v0, Lsv0;->NOT_STARTED:Lsv0;

    iput-object v0, p0, LJe1;->b:Lsv0;

    sget-object v0, Laf1;->a:Laf1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    new-instance v0, LcM;

    invoke-direct {v0}, LcM;-><init>()V

    iput-object v0, p0, LJe1;->e:LcM;

    new-instance v0, LJe1$g;

    invoke-direct {v0, p0}, LJe1$g;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->f:Lv42;

    new-instance v0, LJe1$b;

    invoke-direct {v0, p0}, LJe1$b;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->g:Lv42;

    new-instance v0, LJe1$i;

    invoke-direct {v0, p0}, LJe1$i;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->h:Lv42;

    new-instance v0, LJe1$j;

    invoke-direct {v0, p0}, LJe1$j;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->i:Lv42;

    new-instance v0, LJe1$h;

    invoke-direct {v0, p0}, LJe1$h;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->j:Lv42;

    new-instance v0, LJe1$d;

    invoke-direct {v0, p0}, LJe1$d;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->k:Lv42;

    new-instance v0, LJe1$c;

    invoke-direct {v0, p0}, LJe1$c;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->l:Lv42;

    const-string v0, "com.onesignal.inAppMessages.InAppMessagesModule"

    const-string v1, "com.onesignal.location.LocationModule"

    const-string v2, "com.onesignal.notifications.NotificationsModule"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LJe1;->m:Ljava/util/List;

    new-instance v1, LSQ1;

    invoke-direct {v1}, LSQ1;-><init>()V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Lcom/onesignal/core/CoreModule;

    invoke-direct {v3}, Lcom/onesignal/core/CoreModule;-><init>()V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Lcom/onesignal/session/SessionModule;

    invoke-direct {v3}, Lcom/onesignal/session/SessionModule;-><init>()V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Lcom/onesignal/user/UserModule;

    invoke-direct {v3}, Lcom/onesignal/user/UserModule;-><init>()V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    :try_start_0
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v3

    const-string v4, "null cannot be cast to non-null type com.onesignal.common.modules.IModule"

    invoke-static {v3, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Lon0;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    invoke-virtual {v3}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lon0;

    invoke-interface {v2, v1}, Lon0;->a(LSQ1;)V

    goto :goto_1

    :cond_1
    new-instance v0, LeR1;

    iget-object v1, v1, LSQ1;->a:Ljava/util/ArrayList;

    invoke-direct {v0, v1}, LeR1;-><init>(Ljava/util/List;)V

    iput-object v0, p0, LJe1;->n:LeR1;

    new-instance v0, LJe1$a;

    invoke-direct {v0, p0}, LJe1$a;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->o:Lv42;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LJe1;->r:Ljava/lang/Object;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LJe1;->s:Ljava/lang/Object;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LJe1;->t:Ljava/lang/Object;

    new-instance v0, LJe1$k;

    invoke-direct {v0, p0}, LJe1$k;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->v:Lv42;

    new-instance v0, LJe1$e;

    invoke-direct {v0, p0}, LJe1$e;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->w:Lv42;

    new-instance v0, LJe1$f;

    invoke-direct {v0, p0}, LJe1$f;-><init>(LJe1;)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LJe1;->x:Lv42;

    return-void
.end method

.method public static final b(LJe1;Landroid/content/Context;Ljava/lang/String;)Z
    .locals 7

    iget-object v0, p0, LJe1;->n:LeR1;

    const/4 v1, 0x0

    :try_start_0
    sget-object v2, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "appContext"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "user"

    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Landroid/os/UserManager;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    check-cast v2, Landroid/os/UserManager;

    goto :goto_0

    :cond_0
    move-object v2, v4

    :goto_0
    const/4 v3, 0x1

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Landroid/os/UserManager;->isUserUnlocked()Z

    move-result v2

    goto :goto_1

    :cond_1
    move v2, v3

    :goto_1
    if-nez v2, :cond_2

    const-string p1, "initWithContext called when device storage is locked, no user data is accessible!"

    invoke-static {p1, v4}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p1, Lsv0;->FAILED:Lsv0;

    invoke-virtual {p0, p1}, LJe1;->d(Lsv0;)V

    return v1

    :catch_0
    move-exception p1

    goto/16 :goto_4

    :cond_2
    invoke-virtual {p0, p1}, LJe1;->g(Landroid/content/Context;)V

    new-instance p1, LZZ1;

    invoke-direct {p1, v0}, LZZ1;-><init>(LeR1;)V

    iget-object v2, p1, LZZ1;->a:LeR1;

    const-class v5, Lam0;

    invoke-virtual {v2, v5}, LeR1;->b(Ljava/lang/Class;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lam0;

    invoke-interface {v5}, Lam0;->e()V

    goto :goto_2

    :cond_3
    iget-object v2, p0, LJe1;->d:LGS0;

    if-eqz v2, :cond_4

    const-class v5, LpD;

    invoke-virtual {v0, v5}, LeR1;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LpD;

    invoke-virtual {v5, v2}, LmV1;->e(Ldp0;)V

    :cond_4
    const-class v2, LVn0;

    invoke-virtual {v0, v2}, LeR1;->c(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVn0;

    if-eqz v0, :cond_5

    iget-object v2, p0, LJe1;->d:LGS0;

    if-eqz v2, :cond_6

    invoke-virtual {v2, v0}, LGS0;->b(LVn0;)V

    goto :goto_3

    :cond_5
    const-string v0, "OneSignal: event recorder unavailable, observability events will not ship"

    invoke-static {v0, v4}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_6
    :goto_3
    invoke-virtual {p0}, LJe1;->f()LoD;

    move-result-object v0

    iget-object v2, p0, LJe1;->j:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LCo0;

    invoke-static {p2, v0, v2}, Lth0;->S(Ljava/lang/String;LoD;LCo0;)Log;

    move-result-object p2

    iget-boolean v0, p2, Log;->c:Z

    if-eqz v0, :cond_8

    const-string p1, "suspendInitInternal: no appId provided or found in local storage. Please pass a valid appId to initWithContext()."

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LJe1;->c:Ljava/lang/IllegalStateException;

    if-eqz v0, :cond_7

    invoke-static {v0, p2}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_7
    invoke-static {p1, v4}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p1, Lsv0;->FAILED:Lsv0;

    invoke-virtual {p0, p1}, LJe1;->d(Lsv0;)V

    return v1

    :cond_8
    invoke-virtual {p0}, LJe1;->f()LoD;

    move-result-object v0

    iget-object v2, p2, Log;->a:Ljava/lang/String;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "appId"

    const/16 v6, 0xc

    invoke-static {v0, v5, v2, v6}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    iget-boolean p2, p2, Log;->b:Z

    iget-object v0, p0, LJe1;->p:Ljava/lang/Boolean;

    if-eqz v0, :cond_9

    invoke-virtual {p0}, LJe1;->f()LoD;

    move-result-object v0

    iget-object v2, p0, LJe1;->p:Ljava/lang/Boolean;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "consentRequired"

    invoke-static {v0, v5, v2}, LQ01;->G(LQ01;Ljava/lang/String;Ljava/lang/Boolean;)V

    :cond_9
    iget-object v0, p0, LJe1;->q:Ljava/lang/Boolean;

    if-eqz v0, :cond_a

    invoke-virtual {p0}, LJe1;->f()LoD;

    move-result-object v0

    iget-object v2, p0, LJe1;->q:Ljava/lang/Boolean;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "consentGiven"

    invoke-static {v0, v5, v2}, LQ01;->G(LQ01;Ljava/lang/String;Ljava/lang/Boolean;)V

    :cond_a
    iget-object v0, p0, LJe1;->v:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRk2;

    invoke-virtual {v0, p2}, LRk2;->b(Z)V

    sget-object p2, LAe1;->a:LAe1;

    new-instance v0, LYZ1;

    invoke-direct {v0, p1, v4}, LYZ1;-><init>(LZZ1;LyF;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LAe1;->a(Lkotlin/jvm/functions/Function1;)LzZ1;

    sget-object p1, Lsv0;->SUCCESS:Lsv0;

    invoke-virtual {p0, p1}, LJe1;->d(Lsv0;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v3

    :goto_4
    const-string p2, "OneSignal: internalInit threw unexpectedly; marking init FAILED"

    invoke-static {p2, p1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p2, p0, LJe1;->c:Ljava/lang/IllegalStateException;

    if-eqz p2, :cond_b

    invoke-static {p2, p1}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_b
    sget-object p1, Lsv0;->FAILED:Lsv0;

    invoke-virtual {p0, p1}, LJe1;->d(Lsv0;)V

    return v1
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1

    const-string v0, "c"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LJe1;->n:LeR1;

    invoke-virtual {v0, p1}, LeR1;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c(LPA;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p3, LIe1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LIe1;

    iget v1, v0, LIe1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LIe1;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LIe1;

    invoke-direct {v0, p0, p3}, LIe1;-><init>(LJe1;LyF;)V

    :goto_0
    iget-object p3, v0, LIe1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LIe1;->k:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-wide p1, v0, LIe1;->h:J

    iget-object v1, v0, LIe1;->g:Ljava/lang/String;

    iget-object v0, v0, LIe1;->f:LJe1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    const-string p3, "Waiting for init to complete..."

    invoke-static {p3, v3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iput-object p0, v0, LIe1;->f:LJe1;

    iput-object p2, v0, LIe1;->g:Ljava/lang/String;

    iput-wide v5, v0, LIe1;->h:J

    iput v4, v0, LIe1;->k:I

    check-cast p1, LQA;

    invoke-virtual {p1, v0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    move-object v1, p2

    move-wide p1, v5

    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long/2addr v4, p1

    const-string p1, "ms)"

    if-eqz v1, :cond_4

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "OneSignalImp initialization completed before \'"

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "\' (took "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_4
    const-string p2, "OneSignalImp initialization completed (took "

    invoke-static {v4, v5, p2, p1}, LMm1;->m(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_2
    invoke-static {p1, v3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p1, v0, LJe1;->b:Lsv0;

    sget-object p2, Lsv0;->FAILED:Lsv0;

    if-ne p1, p2, :cond_6

    iget-object p1, v0, LJe1;->c:Ljava/lang/IllegalStateException;

    if-eqz p1, :cond_5

    goto :goto_3

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Initialization failed. Cannot proceed."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_3
    throw p1

    :cond_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final d(Lsv0;)V
    .locals 2

    sget-object v0, Lsv0;->SUCCESS:Lsv0;

    if-eq p1, v0, :cond_1

    sget-object v0, Lsv0;->FAILED:Lsv0;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "completeInit requires a terminal state, got "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    iget-object v0, p0, LJe1;->r:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p0, LJe1;->b:Lsv0;

    iget-object p1, p0, LJe1;->a:LQA;

    sget-object v1, LTi2;->a:LTi2;

    invoke-virtual {p1, v1}, LnB0;->T(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final e(Landroid/content/Context;)V
    .locals 3

    iget-boolean v0, p0, LJe1;->u:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LJe1;->t:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, LJe1;->u:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_1

    monitor-exit v0

    return-void

    :cond_1
    :try_start_1
    iget-object v1, p0, LJe1;->n:LeR1;

    const-class v2, LWl0;

    invoke-virtual {v1, v2}, LeR1;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWl0;

    move-object v2, v1

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v2, p1}, Lcom/onesignal/core/internal/application/impl/a;->i(Landroid/content/Context;)V

    sget-object p1, LPS0;->a:LPS0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sput-object v1, LPS0;->b:LWl0;

    const/4 p1, 0x1

    iput-boolean p1, p0, LJe1;->u:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final f()LoD;
    .locals 1

    iget-object v0, p0, LJe1;->o:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoD;

    return-object v0
.end method

.method public final g(Landroid/content/Context;)V
    .locals 12

    new-instance v3, LLe1;

    invoke-direct {v3, p0}, LLe1;-><init>(LJe1;)V

    new-instance v1, LGS0;

    const/16 v10, 0xfc

    const/4 v11, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v2, p1

    invoke-direct/range {v1 .. v11}, LGS0;-><init>(Landroid/content/Context;Lte0;Lkotlin/jvm/functions/Function2;Lkn0;Lkotlin/jvm/functions/Function1;LHe0;LHe0;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sget-object p1, Lid1;->a:Lid1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-boolean p1, Lid1;->b:Z

    const/4 v3, 0x0

    if-nez p1, :cond_0

    const-string p1, "OneSignal: Device SDK < 21, logger module not supported \u2014 skipping"

    invoke-static {p1, v3}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_0
    :try_start_0
    invoke-virtual {v1}, LGS0;->f()Lln0;

    move-result-object p1

    check-cast p1, LKS0;

    iget-object p1, p1, LKS0;->w:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    sget-object v0, LfS0;->Companion:LfS0$a;

    invoke-virtual {v1}, LGS0;->f()Lln0;

    move-result-object v4

    check-cast v4, LKS0;

    iget-object v4, v4, LKS0;->x:Lv42;

    invoke-virtual {v4}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, LfS0$a;->a(Ljava/lang/String;)LfS0;

    move-result-object v0

    new-instance v4, LZc1;

    invoke-direct {v4, p1, v0}, LZc1;-><init>(ZLfS0;)V

    iget-object p1, v1, LGS0;->i:Ljava/lang/Object;

    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget-object v0, Lbd1;->a:Lbd1;

    iget-object v5, v1, LGS0;->q:LZc1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5, v4}, Lbd1;->a(LZc1;LZc1;)Lad1;

    move-result-object v0

    invoke-virtual {v1, v0, v4}, LGS0;->a(Lad1;LZc1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit p1

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_0

    :catchall_1
    move-exception v0

    monitor-exit p1

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v4, "OneSignal: Failed to initialize logger module from cached config: "

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1, v0, p1}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :goto_1
    iput-object v1, p0, LJe1;->d:LGS0;

    const-string p1, "OneSignal init: sdkVersion="

    const-string v0, "context"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    :try_start_3
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_2

    :catchall_2
    :try_start_4
    const-string v0, "unknown"

    :goto_2
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object p1, Laf1;->a:Laf1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " observabilityModule=logger kmpVersion=v0.5.0 os=Android/"

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "(API "

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ") device="

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x2f

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " app="

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x40

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " crashDir="

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, LY51;->C(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception v0

    move-object p1, v0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "OneSignal init: startup diagnostics failed: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1, v0, p1}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :goto_3
    sget-object p1, LYq1;->a:LYq1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_5
    new-instance p1, Ljava/io/File;

    invoke-virtual {v2}, Landroid/content/Context;->getDataDir()Ljava/io/File;

    move-result-object v0

    const-string v3, "shared_prefs"

    invoke-direct {p1, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance v0, Ljava/io/File;

    const-string v3, "OneSignal.xml"

    invoke-direct {v0, p1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_6

    :cond_1
    invoke-virtual {p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_6

    :cond_2
    array-length v3, p1

    move v4, v1

    :goto_4
    if-ge v4, v3, :cond_4

    aget-object v5, p1, v4

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v6

    const-string v7, "getName(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "."

    invoke-static {v6, v7, v6}, Lx12;->i1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v6

    const-string v7, "GT_PLAYER_ID"

    invoke-interface {v6, v7}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {v5, v0}, Ljava/io/File;->renameTo(Ljava/io/File;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_6

    :catchall_4
    move-exception v0

    move-object p1, v0

    goto :goto_5

    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :goto_5
    sget-object v0, LfS0;->ERROR:LfS0;

    const-string v1, "error attempting to fix obfuscated preference store"

    invoke-static {v0, v1, p1}, LPS0;->e(LfS0;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_4
    :goto_6
    invoke-virtual {p0, v2}, LJe1;->e(Landroid/content/Context;)V

    return-void
.end method

.method public final h(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, LJe1;->b:Lsv0;

    sget-object v1, Lsv0;->SUCCESS:Lsv0;

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, LVe1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LVe1;-><init>(LJe1;Ljava/lang/String;LyF;)V

    invoke-static {v0}, Lth0;->U(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    return-void
.end method
