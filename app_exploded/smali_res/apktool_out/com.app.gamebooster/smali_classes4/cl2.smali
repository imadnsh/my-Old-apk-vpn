.class public final synthetic Lcl2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/applovin/shadow/okhttp3/EventListener$Factory;
.implements Lt42;
.implements LOe0;
.implements Lcom/ironsource/Yf$a;
.implements Lcom/google/android/gms/tasks/OnSuccessListener;
.implements Lcom/ironsource/D;
.implements Lcom/adjust/sdk/sig/r0;
.implements LgA2;
.implements Lcom/applovin/impl/sdk/d$b;
.implements Lcom/applovin/mediation/adapter/MaxAdapter$OnCompletionListener;
.implements Lcom/applovin/impl/x4$b;
.implements Lio/sentry/i3;
.implements Lio/sentry/I1;
.implements Lio/sentry/android/core/E0;
.implements LE4;
.implements Lio/sentry/util/e;
.implements Lio/sentry/H2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/r0;)V
    .locals 0

    .line 1
    const/16 p1, 0xf

    iput p1, p0, Lcl2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcl2;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Lcl2;->a:I

    iput-object p1, p0, Lcl2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/c3;

    invoke-static {v0, p1, p2}, Lcom/ironsource/c3;->l(Lcom/ironsource/c3;Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;

    move-result-object p1

    return-object p1
.end method

.method public a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 2
    iget v0, p0, Lcl2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/sig/l2;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {v0, p1}, Lcom/adjust/sdk/sig/e2;->a(Lcom/adjust/sdk/sig/l2;I)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/sig/d;

    invoke-static {v0, p1}, Lcom/adjust/sdk/sig/d;->a(Lcom/adjust/sdk/sig/d;Ljava/lang/Object;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_0
    .end packed-switch
.end method

.method public a()V
    .locals 4

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/FeedbackShakeIntegration;

    .line 5
    iget-object v1, v0, Lio/sentry/android/core/FeedbackShakeIntegration;->e:Ljava/lang/ref/WeakReference;

    if-eqz v1, :cond_0

    .line 6
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/Activity;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 7
    :goto_0
    sget-object v2, Lio/sentry/android/core/I;->e:Lio/sentry/android/core/I;

    .line 8
    iget-object v2, v2, Lio/sentry/android/core/I;->d:Ljava/lang/Boolean;

    if-eqz v1, :cond_2

    .line 9
    iget-object v3, v0, Lio/sentry/android/core/FeedbackShakeIntegration;->c:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v3, :cond_2

    iget-boolean v3, v0, Lio/sentry/android/core/FeedbackShakeIntegration;->d:Z

    if-eqz v3, :cond_2

    .line 10
    invoke-virtual {v0, v1}, Lio/sentry/android/core/FeedbackShakeIntegration;->c(Landroid/app/Activity;)Z

    move-result v3

    if-nez v3, :cond_2

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 11
    invoke-virtual {v3, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    .line 12
    :cond_1
    new-instance v2, Lhr2;

    const/16 v3, 0x1d

    invoke-direct {v2, v3, v0, v1}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public a(Lcom/applovin/impl/sdk/d$a;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/e;

    invoke-static {v0, p1}, Lcom/applovin/impl/sdk/e;->d(Lcom/applovin/impl/sdk/e;Lcom/applovin/impl/sdk/d$a;)V

    return-void
.end method

.method public a(ZLjava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 4
    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/h6;

    check-cast p2, Lcom/applovin/impl/t2;

    check-cast p3, Ljava/lang/Exception;

    invoke-static {v0, p1, p2, p3}, Lcom/applovin/impl/h6;->e(Lcom/applovin/impl/h6;ZLcom/applovin/impl/t2;Ljava/lang/Exception;)V

    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lcl2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/c3;

    check-cast p1, Lcom/applovin/impl/m5;

    invoke-static {v0, p1}, Lcom/applovin/impl/c3;->t(Lcom/applovin/impl/c3;Lcom/applovin/impl/m5;)Landroid/os/Bundle;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, LZw2;

    check-cast p1, Lcom/applovin/impl/m5;

    invoke-static {v0, p1}, Lcom/applovin/impl/sdk/ad/b;->A(LZw2;Lcom/applovin/impl/m5;)Ljava/util/List;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public b(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;
    .locals 6

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/H2;

    iget-object v1, p1, Lio/sentry/Y1;->c:Lio/sentry/protocol/u;

    if-eqz v1, :cond_2

    iget-object v1, v1, Lio/sentry/protocol/u;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "sentry.java.android.react-native"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const-string v3, "event.environment"

    const-string v4, "android"

    const-string v5, "event.origin"

    if-nez v2, :cond_1

    const-string v2, "sentry.native.android.react-native"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v5, v4}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "native"

    invoke-virtual {p1, v3, v1}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1, v5, v4}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "java"

    invoke-virtual {p1, v3, v1}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    :goto_0
    if-eqz v0, :cond_3

    check-cast v0, Lcl2;

    invoke-virtual {v0, p1, p2}, Lcl2;->b(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;

    move-result-object p1

    :cond_3
    return-object p1
.end method

.method public c(Lio/sentry/g3;)V
    .locals 3

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/d3;

    iget-object v1, v0, Lio/sentry/d3;->q:Lio/sentry/o;

    if-eqz v1, :cond_0

    invoke-interface {v1, p1}, Lio/sentry/o;->a(Lio/sentry/g3;)V

    :cond_0
    iget-object p1, v0, Lio/sentry/d3;->f:Lio/sentry/c3;

    iget-object v1, v0, Lio/sentry/d3;->r:Lio/sentry/q3;

    iget-object v2, v1, Lio/sentry/q3;->g:Ljava/lang/Long;

    if-eqz v2, :cond_3

    iget-boolean p1, v1, Lio/sentry/q3;->f:Z

    if-eqz p1, :cond_2

    iget-object p1, v0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->listIterator()Ljava/util/ListIterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/ListIterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g3;

    iget-boolean v2, v1, Lio/sentry/g3;->g:Z

    if-nez v2, :cond_1

    iget-object v1, v1, Lio/sentry/g3;->b:Lio/sentry/b2;

    if-nez v1, :cond_1

    return-void

    :cond_2
    invoke-virtual {v0}, Lio/sentry/d3;->r()V

    return-void

    :cond_3
    iget-boolean v1, p1, Lio/sentry/c3;->a:Z

    if-eqz v1, :cond_4

    iget-object p1, p1, Lio/sentry/c3;->b:Lio/sentry/l3;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lio/sentry/d3;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    :cond_4
    return-void
.end method

.method public cancel()V
    .locals 1

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ScheduledFuture;

    invoke-static {v0}, Lcom/ironsource/b6;->b(Ljava/util/concurrent/ScheduledFuture;)V

    return-void
.end method

.method public create(Lcom/applovin/shadow/okhttp3/Call;)Lcom/applovin/shadow/okhttp3/EventListener;
    .locals 1

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/shadow/okhttp3/EventListener;

    invoke-static {v0, p1}, Lcom/applovin/shadow/okhttp3/internal/Util;->a(Lcom/applovin/shadow/okhttp3/EventListener;Lcom/applovin/shadow/okhttp3/Call;)Lcom/applovin/shadow/okhttp3/EventListener;

    move-result-object p1

    return-object p1
.end method

.method public d(ILjava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lsy2;

    const/16 v1, 0x12c

    if-ne p1, v1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "UPnPInternetStats::Error: "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, v0, Lsy2;->R:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lsy2;->R:Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public e()Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lcl2;->a:I

    iget-object v1, p0, Lcl2;->b:Ljava/lang/Object;

    sparse-switch v0, :sswitch_data_0

    check-cast v1, Lio/sentry/cache/g;

    iget-object v0, v1, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    const-string v2, ".scope-cache"

    invoke-static {v0, v2}, Lio/sentry/cache/a;->b(Lio/sentry/U2;Ljava/lang/String;)Ljava/io/File;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v2, "Cache dir is not set, cannot store in scope cache"

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v0, Lio/sentry/cache/tape/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    goto :goto_1

    :cond_0
    new-instance v4, Ljava/io/File;

    const-string v5, "breadcrumbs.json"

    invoke-direct {v4, v2, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v0}, Lio/sentry/U2;->getMaxBreadcrumbs()I

    move-result v2

    invoke-static {v4, v3}, Lio/sentry/cache/tape/i;->h0(Ljava/io/File;Z)Ljava/io/RandomAccessFile;

    move-result-object v5
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    new-instance v6, Lio/sentry/cache/tape/i;

    invoke-direct {v6, v4, v5, v2, v3}, Lio/sentry/cache/tape/i;-><init>(Ljava/io/File;Ljava/io/RandomAccessFile;IZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    :try_start_2
    invoke-virtual {v5}, Ljava/io/RandomAccessFile;->close()V

    throw v2
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    :try_start_3
    invoke-virtual {v4}, Ljava/io/File;->delete()Z

    invoke-virtual {v0}, Lio/sentry/U2;->getMaxBreadcrumbs()I

    move-result v2

    invoke-static {v4, v3}, Lio/sentry/cache/tape/i;->h0(Ljava/io/File;Z)Ljava/io/RandomAccessFile;

    move-result-object v5
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    :try_start_4
    new-instance v6, Lio/sentry/cache/tape/i;

    invoke-direct {v6, v4, v5, v2, v3}, Lio/sentry/cache/tape/i;-><init>(Ljava/io/File;Ljava/io/RandomAccessFile;IZ)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_0
    new-instance v0, Lio/sentry/W1;

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Lio/sentry/W1;-><init>(Ljava/lang/Object;I)V

    new-instance v1, Lio/sentry/cache/tape/d;

    invoke-direct {v1, v6, v0}, Lio/sentry/cache/tape/d;-><init>(Lio/sentry/cache/tape/i;Lio/sentry/cache/tape/e;)V

    move-object v0, v1

    goto :goto_1

    :catchall_1
    move-exception v1

    :try_start_5
    invoke-virtual {v5}, Ljava/io/RandomAccessFile;->close()V

    throw v1
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    :catch_1
    move-exception v1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to create breadcrumbs queue"

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lio/sentry/cache/tape/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :goto_1
    return-object v0

    :sswitch_0
    check-cast v1, Lio/sentry/cache/c;

    iget-object v0, v1, Lio/sentry/cache/c;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v0

    return-object v0

    :sswitch_1
    check-cast v1, Lio/sentry/m2;

    sget v0, Lio/sentry/android/core/SentryPerformanceProvider;->f:I

    return-object v1

    :sswitch_data_0
    .sparse-switch
        0x15 -> :sswitch_1
        0x1b -> :sswitch_0
    .end sparse-switch
.end method

.method public execute()Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, LXu2;

    iget-object v1, v0, LXu2;->b:LH20;

    check-cast v1, LAK1;

    new-instance v2, LmV0;

    const/16 v3, 0x1c

    invoke-direct {v2, v3}, LmV0;-><init>(I)V

    invoke-virtual {v1, v2}, LAK1;->g(LyK1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LXk;

    iget-object v3, v0, LXu2;->c:LbB0;

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-virtual {v3, v2, v5, v4}, LbB0;->a(LXk;IZ)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public h(Lio/sentry/f0;)V
    .locals 5

    iget v0, p0, Lcl2;->a:I

    const-string v1, "it"

    iget-object v2, p0, Lcl2;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    check-cast v2, Lio/sentry/android/replay/capture/m;

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lio/sentry/android/replay/capture/c;->h()Lio/sentry/protocol/w;

    move-result-object v0

    invoke-interface {p1, v0}, Lio/sentry/f0;->r(Lio/sentry/protocol/w;)V

    invoke-interface {p1}, Lio/sentry/f0;->getScreen()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    const/16 v0, 0x2e

    invoke-static {v0, p1, p1}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v0, v2, Lio/sentry/android/replay/capture/c;->l:Lio/sentry/android/replay/capture/b;

    sget-object v1, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v3, 0x2

    aget-object v1, v1, v3

    invoke-virtual {v0, v2, v1, p1}, Lio/sentry/android/replay/capture/b;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void

    :pswitch_1
    check-cast v2, Lio/sentry/protocol/w;

    sget v0, Lio/sentry/android/replay/ReplayIntegration;->p:I

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-interface {p1, v0}, Lio/sentry/f0;->r(Lio/sentry/protocol/w;)V

    :cond_1
    return-void

    :pswitch_2
    check-cast v2, Lio/sentry/android/replay/m;

    sget v0, Lio/sentry/android/replay/ReplayIntegration;->p:I

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v2, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    invoke-interface {p1, v0}, Lio/sentry/f0;->r(Lio/sentry/protocol/w;)V

    return-void

    :pswitch_3
    check-cast v2, [Lio/sentry/r0;

    const/4 v0, 0x0

    invoke-interface {p1}, Lio/sentry/f0;->l()Lio/sentry/r0;

    move-result-object p1

    aput-object p1, v2, v0

    return-void

    :pswitch_4
    check-cast v2, Lio/sentry/android/core/internal/gestures/g;

    new-instance v0, Lio/sentry/android/core/g;

    const/4 v1, 0x4

    invoke-direct {v0, v1, v2, p1}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p1, v0}, Lio/sentry/f0;->U(Lio/sentry/F1;)V

    return-void

    :pswitch_5
    check-cast v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-interface {p1}, Lio/sentry/f0;->I()Lio/sentry/f3;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p1, Lio/sentry/f3;->a:Ljava/util/Date;

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_2
    return-void

    :pswitch_6
    check-cast v2, Lio/sentry/android/core/h0;

    iget-object v0, v2, Lio/sentry/android/core/h0;->a:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-nez v1, :cond_3

    invoke-interface {p1}, Lio/sentry/f0;->I()Lio/sentry/f3;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object p1, p1, Lio/sentry/f3;->a:Ljava/util/Date;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    :cond_3
    return-void

    :pswitch_7
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-interface {p1}, Lio/sentry/f0;->clone()Lio/sentry/f0;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void

    :pswitch_8
    check-cast v2, Lio/sentry/r0;

    sget v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->v:I

    new-instance v0, Lzg;

    const/16 v1, 0x1d

    invoke-direct {v0, v1, v2, p1}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p1, v0}, Lio/sentry/f0;->U(Lio/sentry/F1;)V

    return-void

    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public onActivityResult(Ljava/lang/Object;)V
    .locals 10

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/d;

    move-object v2, p1

    check-cast v2, Landroid/net/Uri;

    if-eqz v2, :cond_3

    iget-object p1, v0, Lio/sentry/android/core/d;->a:Ljava/lang/Object;

    check-cast p1, Lio/sentry/android/core/L0;

    iget-object v1, v0, Lio/sentry/android/core/d;->b:Ljava/lang/Object;

    move-object v7, v1

    check-cast v7, Lio/sentry/U2;

    iget-object v0, v0, Lio/sentry/android/core/d;->c:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Landroid/widget/Button;

    iget-object v9, p1, Lio/sentry/android/core/L0;->d:Lio/sentry/o2;

    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    :try_start_0
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    :try_start_1
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "_size"

    invoke-interface {v1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    const/4 v3, -0x1

    if-eq v0, v3, :cond_0

    invoke-interface {v1, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-interface {v1, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v3, v0

    :try_start_3
    invoke-interface {v1}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v0

    :try_start_4
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v3

    :cond_0
    if-eqz v1, :cond_1

    invoke-interface {v1}, Landroid/database/Cursor;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_2

    :goto_1
    invoke-static {v0}, Lio/sentry/util/b;->u(Ljava/lang/Throwable;)V

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Unable to determine the size of the selected screenshot, the attachment size limit is applied when the feedback is captured."

    invoke-interface {v1, v3, v4, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_2
    const-wide/16 v3, -0x1

    :goto_3
    invoke-virtual {v7}, Lio/sentry/U2;->getMaxAttachmentSize()J

    move-result-wide v0

    cmp-long v0, v3, v0

    if-lez v0, :cond_2

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    invoke-virtual {v7}, Lio/sentry/U2;->getMaxAttachmentSize()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "Selected screenshot is larger than the maxAttachmentSize of %d bytes, dropping it."

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "Screenshot is too large"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_4

    :cond_2
    iput-object v2, p1, Lio/sentry/android/core/L0;->h:Landroid/net/Uri;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "Remove screenshot"

    invoke-virtual {v8, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    :goto_4
    return-void
.end method

.method public onCompletion(Lcom/applovin/mediation/adapter/MaxAdapter$InitializationStatus;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/x4;

    invoke-static {v0, p1, p2}, Lcom/applovin/impl/mediation/f;->b(Lcom/applovin/impl/x4;Lcom/applovin/mediation/adapter/MaxAdapter$InitializationStatus;Ljava/lang/String;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/platform/c;

    check-cast p1, Lcom/google/android/gms/appset/AppSetIdInfo;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/platform/c;->a(Lcom/vungle/ads/internal/platform/c;Lcom/google/android/gms/appset/AppSetIdInfo;)V

    return-void
.end method
