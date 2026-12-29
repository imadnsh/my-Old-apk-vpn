.class public final Lcom/onesignal/core/internal/application/impl/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWl0;
.implements Landroid/app/Application$ActivityLifecycleCallbacks;
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/onesignal/core/internal/application/impl/a$a;
    }
.end annotation


# static fields
.field public static final m:Lcom/onesignal/core/internal/application/impl/a$a;

.field public static volatile n:Lcom/onesignal/core/internal/application/impl/a;


# instance fields
.field public final a:LF20;

.field public final b:LF20;

.field public final c:LF20;

.field public d:Lmg;

.field public e:Landroid/content/Context;

.field public f:Landroid/app/Activity;

.field public g:Z

.field public h:I

.field public i:Z

.field public final j:Ljava/util/Set;

.field public k:Z

.field public final l:Lcom/onesignal/core/internal/application/impl/a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/onesignal/core/internal/application/impl/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/onesignal/core/internal/application/impl/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/onesignal/core/internal/application/impl/a;->m:Lcom/onesignal/core/internal/application/impl/a$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LF20;

    invoke-direct {v0}, LF20;-><init>()V

    iput-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->a:LF20;

    new-instance v0, LF20;

    invoke-direct {v0}, LF20;-><init>()V

    iput-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->b:LF20;

    new-instance v0, LF20;

    invoke-direct {v0}, LF20;-><init>()V

    iput-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->c:LF20;

    sget-object v0, Lmg;->APP_CLOSE:Lmg;

    iput-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    const-string v1, "synchronizedSet(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->j:Ljava/util/Set;

    new-instance v0, Lcom/onesignal/core/internal/application/impl/a$b;

    invoke-direct {v0, p0}, Lcom/onesignal/core/internal/application/impl/a$b;-><init>(Lcom/onesignal/core/internal/application/impl/a;)V

    iput-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->l:Lcom/onesignal/core/internal/application/impl/a$b;

    return-void
.end method


# virtual methods
.method public final a(LTl0;)V
    .locals 1

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->a:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    if-eqz v0, :cond_0

    invoke-interface {p1, v0}, LTl0;->a(Landroid/app/Activity;)V

    :cond_0
    return-void
.end method

.method public final b(LVl0;)V
    .locals 1

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->b:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-interface {p1, v0}, LVl0;->p(Z)V

    :cond_0
    return-void
.end method

.method public final c()V
    .locals 3

    invoke-virtual {p0}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/onesignal/core/internal/application/impl/a;->g:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "ApplicationService.handleFocus: application never lost focus"

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "ApplicationService.handleFocus: application is now in focus, nextResumeIsFirstActivity="

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v2, p0, Lcom/onesignal/core/internal/application/impl/a;->g:Z

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/onesignal/core/internal/application/impl/a;->g:Z

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    sget-object v1, Lmg;->NOTIFICATION_CLICK:Lmg;

    if-eq v0, v1, :cond_2

    sget-object v0, Lmg;->APP_OPEN:Lmg;

    invoke-virtual {p0, v0}, Lcom/onesignal/core/internal/application/impl/a;->h(Lmg;)V

    :cond_2
    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->b:LF20;

    sget-object v1, Lmh;->i:Lmh;

    invoke-virtual {v0, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final d()V
    .locals 2

    invoke-virtual {p0}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const-string v0, "ApplicationService.handleLostFocus: application is now out of focus"

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lmg;->APP_CLOSE:Lmg;

    invoke-virtual {p0, v0}, Lcom/onesignal/core/internal/application/impl/a;->h(Lmg;)V

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->b:LF20;

    sget-object v1, Lnh;->i:Lnh;

    invoke-virtual {v0, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void

    :cond_0
    const-string v0, "ApplicationService.handleLostFocus: application already out of focus"

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final e()Z
    .locals 2

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lmg;->APP_OPEN:Lmg;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lmg;->NOTIFICATION_CLICK:Lmg;

    if-ne v0, v1, :cond_1

    :goto_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final f(LTl0;)V
    .locals 1

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->a:LF20;

    invoke-virtual {v0, p1}, LF20;->e(Ljava/lang/Object;)V

    return-void
.end method

.method public final g(Landroid/app/Activity;)V
    .locals 2

    iput-object p1, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ApplicationService: current activity="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz p1, :cond_0

    new-instance v0, Lkh;

    invoke-direct {v0, p1}, Lkh;-><init>(Landroid/app/Activity;)V

    iget-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->a:LF20;

    invoke-virtual {v1, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :try_start_0
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_0
    return-void
.end method

.method public final h(Lmg;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    return-void
.end method

.method public final i(Landroid/content/Context;)V
    .locals 5

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lcom/onesignal/core/internal/application/impl/a;->k:Z

    iput-object p1, p0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.app.Application"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/app/Application;

    iget-boolean v2, p0, Lcom/onesignal/core/internal/application/impl/a;->k:Z

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v3, p0, Lcom/onesignal/core/internal/application/impl/a;->k:Z

    iget-object v2, p0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    if-nez v2, :cond_1

    iput-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    :cond_1
    invoke-virtual {v1, p0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    iget-object v2, p0, Lcom/onesignal/core/internal/application/impl/a;->l:Lcom/onesignal/core/internal/application/impl/a$b;

    invoke-virtual {v1, v2}, Landroid/app/Application;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    :goto_0
    if-nez v0, :cond_5

    instance-of v0, p1, Landroid/app/Activity;

    iget-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    const/4 v2, 0x0

    if-nez v1, :cond_2

    move v1, v3

    goto :goto_1

    :cond_2
    move v1, v2

    :goto_1
    if-eqz v1, :cond_4

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    iput-boolean v3, p0, Lcom/onesignal/core/internal/application/impl/a;->g:Z

    sget-object p1, Lmg;->APP_CLOSE:Lmg;

    invoke-virtual {p0, p1}, Lcom/onesignal/core/internal/application/impl/a;->h(Lmg;)V

    goto :goto_3

    :cond_4
    :goto_2
    sget-object v4, Lmg;->APP_OPEN:Lmg;

    invoke-virtual {p0, v4}, Lcom/onesignal/core/internal/application/impl/a;->h(Lmg;)V

    if-eqz v1, :cond_5

    if-eqz v0, :cond_5

    check-cast p1, Landroid/app/Activity;

    invoke-virtual {p0, p1}, Lcom/onesignal/core/internal/application/impl/a;->g(Landroid/app/Activity;)V

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->j:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iput v3, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    iput-boolean v2, p0, Lcom/onesignal/core/internal/application/impl/a;->g:Z

    :cond_5
    :goto_3
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "ApplicationService.init: entryState="

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final j(LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, Lsh;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lsh;

    iget v1, v0, Lsh;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lsh;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lsh;

    invoke-direct {v0, p0, p1}, Lsh;-><init>(Lcom/onesignal/core/internal/application/impl/a;LyF;)V

    :goto_0
    iget-object p1, v0, Lsh;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lsh;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    if-nez p1, :cond_3

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_3
    new-instance v2, LSq2;

    invoke-direct {v2}, LSq2;-><init>()V

    new-instance v4, Lk5;

    const/16 v5, 0xa

    invoke-direct {v4, v2, v5}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    new-instance v5, LG7;

    const/4 v6, 0x5

    invoke-direct {v5, p0, v4, p0, v6}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v5}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    iput v3, v0, Lsh;->h:I

    iget-object p1, v2, LSq2;->a:Ljr;

    invoke-virtual {p1, v0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1
.end method

.method public final k(LAF;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p1, Lth;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lth;

    iget v1, v0, Lth;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lth;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, Lth;

    invoke-direct {v0, p0, p1}, Lth;-><init>(Lcom/onesignal/core/internal/application/impl/a;LyF;)V

    :goto_0
    iget-object p1, v0, Lth;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lth;->k:I

    const/4 v3, 0x0

    const/16 v4, 0x32

    const/4 v5, 0x3

    const/4 v6, 0x1

    const/4 v7, 0x2

    if-eqz v2, :cond_5

    if-eq v2, v6, :cond_3

    if-eq v2, v7, :cond_2

    if-ne v2, v5, :cond_1

    iget-object v1, v0, Lth;->g:Ljava/lang/Object;

    check-cast v1, Lvh;

    iget-object v0, v0, Lth;->f:Lcom/onesignal/core/internal/application/impl/a;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_9

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lth;->g:Ljava/lang/Object;

    check-cast v2, Landroid/app/Activity;

    iget-object v4, v0, Lth;->f:Lcom/onesignal/core/internal/application/impl/a;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception p1

    goto/16 :goto_6

    :cond_3
    iget v2, v0, Lth;->h:I

    iget-object v8, v0, Lth;->f:Lcom/onesignal/core/internal/application/impl/a;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :cond_4
    move p1, v2

    goto :goto_3

    :cond_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    sget-object v2, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v8

    invoke-virtual {v8}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v8

    invoke-static {v2, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    move v2, v4

    goto :goto_1

    :cond_6
    const/4 v2, 0x0

    :goto_1
    move v8, v2

    move-object v2, p1

    move p1, v8

    move-object v8, p0

    :goto_2
    if-nez v2, :cond_8

    add-int/lit8 v2, p1, 0x1

    if-le v2, v4, :cond_7

    const-string p1, "ApplicationService.waitUntilSystemConditionsAvailable: current is null"

    invoke-static {p1, v3}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_7
    iput-object v8, v0, Lth;->f:Lcom/onesignal/core/internal/application/impl/a;

    iput v2, v0, Lth;->h:I

    iput v6, v0, Lth;->k:I

    const-wide/16 v9, 0x64

    invoke-static {v9, v10, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto/16 :goto_8

    :goto_3
    iget-object v2, v8, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    goto :goto_2

    :cond_8
    :try_start_1
    instance-of p1, v2, Landroidx/appcompat/app/AppCompatActivity;

    if-eqz p1, :cond_a

    move-object p1, v2

    check-cast p1, Landroidx/appcompat/app/AppCompatActivity;

    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object p1

    const-string v4, "getSupportFragmentManager(...)"

    invoke-static {p1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, p1, Landroidx/fragment/app/x;->c:Landroidx/fragment/app/B;

    invoke-virtual {v4}, Landroidx/fragment/app/B;->f()Ljava/util/List;

    move-result-object v4

    const-string v6, "getFragments(...)"

    invoke-static {v4, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/fragment/app/o;

    if-eqz v4, :cond_a

    invoke-virtual {v4}, Landroidx/fragment/app/o;->isVisible()Z

    move-result v6

    if-eqz v6, :cond_a

    instance-of v4, v4, Landroidx/fragment/app/i;

    if-eqz v4, :cond_a

    new-instance v4, LSq2;

    invoke-direct {v4}, LSq2;-><init>()V

    new-instance v6, Luh;

    invoke-direct {v6, p1, v4}, Luh;-><init>(Landroidx/fragment/app/x;LSq2;)V

    invoke-virtual {p1, v6}, Landroidx/fragment/app/x;->W(Lid0;)V

    iput-object v8, v0, Lth;->f:Lcom/onesignal/core/internal/application/impl/a;

    iput-object v2, v0, Lth;->g:Ljava/lang/Object;

    iput v7, v0, Lth;->k:I

    iget-object p1, v4, LSq2;->a:Ljr;

    invoke-virtual {p1, v0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p1, v1, :cond_9

    goto :goto_8

    :cond_9
    move-object v4, v8

    :goto_4
    move-object p1, v0

    move-object v0, v4

    goto :goto_7

    :goto_5
    move-object v4, v8

    goto :goto_6

    :catch_1
    move-exception p1

    goto :goto_5

    :cond_a
    move-object p1, v0

    move-object v0, v8

    goto :goto_7

    :goto_6
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "ApplicationService.waitUntilSystemConditionsAvailable: AppCompatActivity is not used in this app, skipping \'isDialogFragmentShowing\' check: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :goto_7
    new-instance v4, LSq2;

    invoke-direct {v4}, LSq2;-><init>()V

    new-instance v6, Lvh;

    invoke-direct {v6, v0, v4}, Lvh;-><init>(Lcom/onesignal/core/internal/application/impl/a;LSq2;)V

    iget-object v7, v0, Lcom/onesignal/core/internal/application/impl/a;->c:LF20;

    invoke-virtual {v7, v6}, LF20;->i(Ljava/lang/Object;)V

    sget-object v7, LhT;->a:LhT;

    new-instance v8, Ljava/lang/ref/WeakReference;

    invoke-direct {v8, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, LhT;->c(Ljava/lang/ref/WeakReference;)Z

    move-result v2

    if-eqz v2, :cond_c

    const-string v2, "ApplicationService.waitUntilSystemConditionsAvailable: keyboard up detected"

    invoke-static {v2, v3}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v0, p1, Lth;->f:Lcom/onesignal/core/internal/application/impl/a;

    iput-object v6, p1, Lth;->g:Ljava/lang/Object;

    iput v5, p1, Lth;->k:I

    iget-object v2, v4, LSq2;->a:Ljr;

    invoke-virtual {v2, p1}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_b

    :goto_8
    return-object v1

    :cond_b
    move-object v1, v6

    :goto_9
    move-object v6, v1

    :cond_c
    iget-object p1, v0, Lcom/onesignal/core/internal/application/impl/a;->c:LF20;

    invoke-virtual {p1, v6}, LF20;->e(Ljava/lang/Object;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1
.end method

.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    const-string p2, "activity"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "ApplicationService.onActivityCreated("

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v0, 0x2c

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "): "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    invoke-static {p1, p2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ApplicationService.onActivityDestroyed("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "): "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ApplicationService.onActivityPaused("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "): "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ApplicationService.onActivityResumed("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "): "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    instance-of v0, p1, LWe1;

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, p1}, Lcom/onesignal/core/internal/application/impl/a;->g(Landroid/app/Activity;)V

    :cond_1
    invoke-virtual {p0}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lcom/onesignal/core/internal/application/impl/a;->g:Z

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    return-void

    :cond_3
    :goto_0
    iget-boolean v0, p0, Lcom/onesignal/core/internal/application/impl/a;->i:Z

    if-nez v0, :cond_4

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->j:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    iput p1, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    invoke-virtual {p0}, Lcom/onesignal/core/internal/application/impl/a;->c()V

    :cond_4
    :goto_1
    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "p1"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 6

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ApplicationService.onActivityStarted("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "): "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    iget-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->j:Ljava/util/Set;

    if-eqz v0, :cond_0

    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, LWe1;

    iget-boolean v2, p0, Lcom/onesignal/core/internal/application/impl/a;->i:Z

    const/4 v3, 0x1

    if-nez v0, :cond_1

    iget-object v4, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    if-nez v4, :cond_1

    if-nez v2, :cond_1

    iput-boolean v3, p0, Lcom/onesignal/core/internal/application/impl/a;->g:Z

    :cond_1
    if-nez v0, :cond_2

    iget-object v4, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    invoke-static {v4, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-virtual {p0, p1}, Lcom/onesignal/core/internal/application/impl/a;->g(Landroid/app/Activity;)V

    :cond_2
    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v4

    if-nez v0, :cond_4

    invoke-virtual {p0}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v5

    if-eqz v5, :cond_3

    iget-boolean v5, p0, Lcom/onesignal/core/internal/application/impl/a;->g:Z

    if-eqz v5, :cond_4

    :cond_3
    iget-boolean v5, p0, Lcom/onesignal/core/internal/application/impl/a;->i:Z

    if-nez v5, :cond_4

    invoke-interface {v1}, Ljava/util/Set;->clear()V

    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iput v3, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    invoke-virtual {p0}, Lcom/onesignal/core/internal/application/impl/a;->c()V

    return-void

    :cond_4
    if-nez v0, :cond_5

    if-eqz v2, :cond_5

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/onesignal/core/internal/application/impl/a;->i:Z

    return-void

    :cond_5
    if-eqz v4, :cond_6

    iget p1, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    add-int/2addr p1, v3

    iput p1, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    :cond_6
    :goto_0
    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 3

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ApplicationService.onActivityStopped("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "): "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    instance-of v0, p1, LWe1;

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v2

    iput-boolean v2, p0, Lcom/onesignal/core/internal/application/impl/a;->i:Z

    :cond_0
    if-nez v0, :cond_1

    iget-boolean v2, p0, Lcom/onesignal/core/internal/application/impl/a;->i:Z

    if-nez v2, :cond_6

    :cond_1
    iget-object v2, p0, Lcom/onesignal/core/internal/application/impl/a;->j:Ljava/util/Set;

    invoke-interface {v2, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    iget v2, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    add-int/lit8 v2, v2, -0x1

    iput v2, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    if-lez v2, :cond_2

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    iput v2, p0, Lcom/onesignal/core/internal/application/impl/a;->h:I

    if-eqz v0, :cond_4

    iget-object v2, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    if-eqz v2, :cond_3

    goto :goto_0

    :cond_3
    if-eqz v0, :cond_6

    if-nez v2, :cond_6

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    sget-object v1, Lmg;->NOTIFICATION_CLICK:Lmg;

    if-ne v0, v1, :cond_6

    sget-object v0, Lmg;->APP_CLOSE:Lmg;

    invoke-virtual {p0, v0}, Lcom/onesignal/core/internal/application/impl/a;->h(Lmg;)V

    goto :goto_2

    :cond_4
    :goto_0
    invoke-virtual {p0, v1}, Lcom/onesignal/core/internal/application/impl/a;->g(Landroid/app/Activity;)V

    invoke-virtual {p0}, Lcom/onesignal/core/internal/application/impl/a;->d()V

    goto :goto_2

    :cond_5
    :goto_1
    if-eqz v0, :cond_6

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    if-nez v0, :cond_6

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->d:Lmg;

    sget-object v1, Lmg;->NOTIFICATION_CLICK:Lmg;

    if-ne v0, v1, :cond_6

    sget-object v0, Lmg;->APP_CLOSE:Lmg;

    invoke-virtual {p0, v0}, Lcom/onesignal/core/internal/application/impl/a;->h(Lmg;)V

    :cond_6
    :goto_2
    new-instance v0, Loh;

    invoke-direct {v0, p1}, Loh;-><init>(Landroid/app/Activity;)V

    iget-object p1, p0, Lcom/onesignal/core/internal/application/impl/a;->a:LF20;

    invoke-virtual {p1, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final onGlobalLayout()V
    .locals 2

    iget-object v0, p0, Lcom/onesignal/core/internal/application/impl/a;->c:LF20;

    sget-object v1, Lph;->i:Lph;

    invoke-virtual {v0, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
