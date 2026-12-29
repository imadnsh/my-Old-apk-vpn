.class public final Lhg;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LE11;

.field public final b:LqK1;

.field public final c:LqA1;

.field public d:Z

.field public final e:LuF;

.field public final f:LuF;

.field public final g:LuF;

.field public h:Ljava/lang/ref/WeakReference;

.field public final i:LQz0;

.field public final j:Lv42;


# direct methods
.method public constructor <init>(LH11;LE11;Ljava/lang/ref/WeakReference;)V
    .locals 9

    const-string v0, "legacyModuleRegistry"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lhg;->a:LE11;

    new-instance v0, LqK1;

    invoke-direct {v0, p0, p3}, LqK1;-><init>(Lhg;Ljava/lang/ref/WeakReference;)V

    iput-object v0, p0, Lhg;->b:LqK1;

    new-instance v1, LqA1;

    invoke-direct {v1, p0}, LqA1;-><init>(Lhg;)V

    iput-object v1, p0, Lhg;->c:LqA1;

    new-instance v2, Landroid/os/HandlerThread;

    const-string v3, "expo.modules.AsyncFunctionQueue"

    invoke-direct {v2, v3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v2

    new-instance v4, Landroid/os/Handler;

    invoke-direct {v4, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sget v2, Lrj0;->a:I

    new-instance v2, Lqj0;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct {v2, v4, v5, v6}, Lqj0;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    sget-object v4, LJU;->a:LAP;

    sget-object v4, LIO;->b:LIO;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v7

    invoke-virtual {v4, v7}, Lr0;->plus(LHG;)LHG;

    move-result-object v4

    new-instance v7, LOG;

    const-string v8, "expo.modules.BackgroundCoroutineScope"

    invoke-direct {v7, v8}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {v4, v7}, LHG;->plus(LHG;)LHG;

    move-result-object v4

    invoke-static {v4}, LZI;->b(LHG;)LuF;

    move-result-object v4

    iput-object v4, p0, Lhg;->e:LuF;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v4

    invoke-virtual {v2, v4}, Lr0;->plus(LHG;)LHG;

    move-result-object v2

    new-instance v4, LOG;

    invoke-direct {v4, v3}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {v2, v4}, LHG;->plus(LHG;)LHG;

    move-result-object v2

    invoke-static {v2}, LZI;->b(LHG;)LuF;

    move-result-object v2

    iput-object v2, p0, Lhg;->f:LuF;

    sget-object v2, LlV0;->a:Lqj0;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v3

    invoke-virtual {v2, v3}, Lr0;->plus(LHG;)LHG;

    move-result-object v2

    new-instance v3, LOG;

    const-string v4, "expo.modules.MainQueue"

    invoke-direct {v3, v4}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {v2, v3}, LHG;->plus(LHG;)LHG;

    move-result-object v2

    invoke-static {v2}, LZI;->b(LHG;)LuF;

    move-result-object v2

    iput-object v2, p0, Lhg;->g:LuF;

    new-instance v2, LQz0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v3, Lig;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v4, Ljava/util/Random;

    invoke-direct {v4}, Ljava/util/Random;-><init>()V

    iput-object v4, v3, Lig;->a:Ljava/lang/Object;

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    iput-object v4, v3, Lig;->b:Ljava/lang/Object;

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    iput-object v4, v3, Lig;->c:Ljava/lang/Object;

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    iput-object v4, v3, Lig;->d:Ljava/lang/Object;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iput-object v4, v3, Lig;->g:Ljava/lang/Object;

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    iput-object v4, v3, Lig;->e:Ljava/lang/Object;

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    iput-object v4, v3, Lig;->f:Ljava/lang/Object;

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    iput-object v4, v3, Lig;->h:Ljava/lang/Object;

    iput-object v3, v2, LQz0;->a:Ljava/lang/Object;

    new-instance v3, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    new-instance v3, Lgz2;

    const/4 v4, 0x4

    invoke-direct {v3, v4, v6}, Lgz2;-><init>(IB)V

    iput-object v3, v2, LQz0;->b:Ljava/lang/Object;

    new-instance v3, LV4;

    invoke-direct {v3, v2, v5}, LV4;-><init>(LQz0;LyF;)V

    const/4 v4, 0x3

    sget-object v7, LHh0;->a:LHh0;

    invoke-static {v7, v5, v5, v3, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    iput-object v2, p0, Lhg;->i:LQz0;

    invoke-virtual {p3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p3

    if-eqz p3, :cond_1

    check-cast p3, Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p3, v1}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    invoke-virtual {p3, v1}, Lcom/facebook/react/bridge/ReactContext;->addActivityEventListener(Lcom/facebook/react/bridge/ActivityEventListener;)V

    new-instance p3, Li61;

    invoke-direct {p3}, Ln11;-><init>()V

    iget-object v0, v0, LqK1;->c:LD11;

    invoke-virtual {v0, p3}, LD11;->j(Ln11;)V

    new-instance p3, LIz0;

    invoke-direct {p3}, Ln11;-><init>()V

    invoke-virtual {v0, p3}, LD11;->j(Ln11;)V

    new-instance p3, Ll70;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2, p3}, LE11;->b(Lty0;)V

    new-instance p3, Llg;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2, p3}, LE11;->b(Lty0;)V

    invoke-interface {p1}, LH11;->getModulesList()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Class;

    invoke-virtual {p2, v5}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p2

    invoke-virtual {p2, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ln11;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p2}, LD11;->j(Ln11;)V

    goto :goto_0

    :cond_0
    sget-object p1, LSF;->a:LT41;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, LxS0;->c:LxS0;

    const-string p3, "\u2705 AppContext was initialized"

    invoke-virtual {p1, p2, p3, v5}, LT41;->t(LxS0;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, Lgg;

    invoke-direct {p1, p0, v6}, Lgg;-><init>(Lhg;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lhg;->j:Lv42;

    new-instance p1, Lgg;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, Lgg;-><init>(Lhg;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The app context should be created with valid react context."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a()Landroid/app/Activity;
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lhg;->a:LE11;

    const-class v2, LKh2;

    iget-object v1, v1, LE11;->a:Ljava/util/HashMap;

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v1, v0

    :goto_0
    check-cast v1, LKh2;

    if-eqz v1, :cond_1

    iget-object v1, v1, LKh2;->a:Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    return-object v1

    :cond_1
    :goto_1
    invoke-virtual {p0}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    move-object v1, v0

    :goto_2
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    :cond_3
    return-object v0
.end method

.method public final b()Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 1

    iget-object v0, p0, Lhg;->b:LqK1;

    iget-object v0, v0, LqK1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    return-object v0
.end method

.method public final c()Landroid/app/Activity;
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lhg;->a:LE11;

    const-class v2, LKh2;

    iget-object v1, v1, LE11;->a:Ljava/util/HashMap;

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v1, v0

    :goto_0
    check-cast v1, LKh2;

    if-eqz v1, :cond_1

    iget-object v1, v1, LKh2;->a:Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    move-object v0, v1

    goto :goto_3

    :cond_1
    :goto_1
    invoke-virtual {p0}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    move-object v1, v0

    :goto_2
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    :cond_3
    :goto_3
    if-eqz v0, :cond_4

    return-object v0

    :cond_4
    new-instance v0, Lexpo/modules/kotlin/exception/Exceptions$MissingActivity;

    invoke-direct {v0}, Lexpo/modules/kotlin/exception/Exceptions$MissingActivity;-><init>()V

    throw v0
.end method
