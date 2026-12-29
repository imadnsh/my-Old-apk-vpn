.class public final synthetic Lqs1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/util/concurrent/ListenableFuture;LmS1;LDi;)V
    .locals 1

    .line 1
    const/16 v0, 0x9

    iput v0, p0, Lqs1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqs1;->c:Ljava/lang/Object;

    iput-object p2, p0, Lqs1;->b:Ljava/lang/Object;

    iput-object p3, p0, Lqs1;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lqs1;->a:I

    iput-object p1, p0, Lqs1;->b:Ljava/lang/Object;

    iput-object p2, p0, Lqs1;->c:Ljava/lang/Object;

    iput-object p3, p0, Lqs1;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget v0, p0, Lqs1;->a:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/k4;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Runnable;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/k4;->a(Lcom/applovin/impl/k4;Ljava/lang/String;Ljava/lang/Runnable;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/k4;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/k4;->f(Lcom/applovin/impl/k4;Landroid/view/View;Ljava/util/List;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/load/l;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/vungle/ads/internal/model/w3;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/vungle/ads/internal/network/o;

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/load/k;->a(Lcom/vungle/ads/internal/load/l;Lcom/vungle/ads/internal/model/w3;Lcom/vungle/ads/internal/network/o;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/jc;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/N2;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/K2;

    invoke-static {v0, v1, v2}, Lcom/ironsource/jc$a;->b(Lcom/ironsource/jc;Lcom/ironsource/N2;Lcom/ironsource/K2;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, [[B

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    iget-object v3, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/CountDownLatch;

    sget-object v4, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v5, Lio/sentry/react/g;->s:Lio/sentry/android/core/T;

    sget-object v6, Lio/sentry/android/core/internal/util/e;->a:Lio/sentry/android/core/internal/util/e;

    invoke-static {v1, v4, v5}, Lio/sentry/config/a;->c(Landroid/app/Activity;Lio/sentry/ILogger;Lio/sentry/android/core/T;)Landroid/graphics/Bitmap;

    move-result-object v1

    invoke-static {v1, v4}, Lio/sentry/config/a;->f(Landroid/graphics/Bitmap;Lio/sentry/ILogger;)[B

    move-result-object v1

    aput-object v1, v0, v2

    invoke-virtual {v3}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :pswitch_4
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/i2;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/i2$d;

    invoke-static {v0, v1, v2}, Lcom/ironsource/i2$c;->c(Lcom/ironsource/i2;Ljava/lang/String;Lcom/ironsource/i2$d;)V

    return-void

    :pswitch_5
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/i2;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/h2;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/i2;->b(Lcom/applovin/impl/i2;Lcom/applovin/impl/h2;Ljava/util/List;)V

    return-void

    :pswitch_6
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/downloader/i;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/vungle/ads/internal/downloader/l;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/vungle/ads/internal/downloader/e;

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/downloader/i;->a(Lcom/vungle/ads/internal/downloader/i;Lcom/vungle/ads/internal/downloader/l;Lcom/vungle/ads/internal/downloader/e;)V

    return-void

    :pswitch_7
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lrv0;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lqv0;

    invoke-static {v0, v1, v2}, Lcom/ironsource/ha;->c(Lrv0;Landroid/content/Context;Lqv0;)V

    return-void

    :pswitch_8
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Je;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lqv0;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/Je;

    invoke-static {v0, v1, v2}, Lcom/ironsource/ha;->b(Lcom/ironsource/Je;Lqv0;Lcom/ironsource/Je;)V

    return-void

    :pswitch_9
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/h;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/c3;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Runnable;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/mediation/h;->p(Lcom/applovin/impl/mediation/h;Lcom/applovin/impl/c3;Ljava/lang/Runnable;)V

    return-void

    :pswitch_a
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/h;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Runnable;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/mediation/h;->q(Lcom/applovin/impl/mediation/h;Ljava/lang/String;Ljava/lang/Runnable;)V

    return-void

    :pswitch_b
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/g1;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, LRI;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/g1;->a(Lcom/applovin/impl/g1;Ljava/util/List;LRI;)V

    return-void

    :pswitch_c
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/g1;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/h1;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, LRI;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/g1;->b(Lcom/applovin/impl/g1;Lcom/applovin/impl/h1;LRI;)V

    return-void

    :pswitch_d
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/d;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/ad/b;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/sdk/d$b;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/sdk/d;->a(Lcom/applovin/impl/sdk/d;Lcom/applovin/impl/sdk/ad/b;Lcom/applovin/impl/sdk/d$b;)V

    return-void

    :pswitch_e
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/network/b;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/network/d;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/sdk/AppLovinPostbackListener;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/sdk/network/b;->e(Lcom/applovin/impl/sdk/network/b;Lcom/applovin/impl/sdk/network/d;Lcom/applovin/sdk/AppLovinPostbackListener;)V

    return-void

    :pswitch_f
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/a1;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/w0;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Landroid/app/Activity;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/a1;->b(Lcom/applovin/impl/a1;Lcom/applovin/impl/w0;Landroid/app/Activity;)V

    return-void

    :pswitch_10
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/adview/a;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/adview/a;->n(Lcom/applovin/impl/adview/a;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_11
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, LhJ1;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/Format;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, LLM;

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Len2;

    invoke-interface {v0, v1, v2}, Len2;->onVideoInputFormatChanged(Landroidx/media3/common/Format;LLM;)V

    return-void

    :pswitch_12
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, LmS1;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/Util;->a(LmS1;Ljava/lang/Runnable;Ljava/lang/Object;)V

    return-void

    :pswitch_13
    iget-object v0, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/ListenableFuture;

    iget-object v1, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v1, LmS1;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, LDi;

    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/Util;->c(Lcom/google/common/util/concurrent/ListenableFuture;LmS1;LDi;)V

    return-void

    :pswitch_14
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/firebase/FirebaseApp;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/gms/tasks/TaskCompletionSource;

    :try_start_0
    new-instance v3, Lcom/google/firebase/remoteconfig/CustomSignals$Builder;

    invoke-direct {v3}, Lcom/google/firebase/remoteconfig/CustomSignals$Builder;-><init>()V

    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    instance-of v7, v6, Ljava/lang/String;

    if-eqz v7, :cond_1

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v3, v4, v6}, Lcom/google/firebase/remoteconfig/CustomSignals$Builder;->put(Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/remoteconfig/CustomSignals$Builder;

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_1
    instance-of v7, v6, Ljava/lang/Long;

    if-eqz v7, :cond_2

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    check-cast v6, Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    invoke-virtual {v3, v4, v5, v6}, Lcom/google/firebase/remoteconfig/CustomSignals$Builder;->put(Ljava/lang/String;J)Lcom/google/firebase/remoteconfig/CustomSignals$Builder;

    goto :goto_0

    :cond_2
    instance-of v7, v6, Ljava/lang/Integer;

    if-eqz v7, :cond_3

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->longValue()J

    move-result-wide v5

    invoke-virtual {v3, v4, v5, v6}, Lcom/google/firebase/remoteconfig/CustomSignals$Builder;->put(Ljava/lang/String;J)Lcom/google/firebase/remoteconfig/CustomSignals$Builder;

    goto :goto_0

    :cond_3
    instance-of v7, v6, Ljava/lang/Double;

    if-eqz v7, :cond_4

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    check-cast v6, Ljava/lang/Double;

    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    invoke-virtual {v3, v4, v5, v6}, Lcom/google/firebase/remoteconfig/CustomSignals$Builder;->put(Ljava/lang/String;D)Lcom/google/firebase/remoteconfig/CustomSignals$Builder;

    goto :goto_0

    :cond_4
    if-nez v6, :cond_0

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v3, v4, v5}, Lcom/google/firebase/remoteconfig/CustomSignals$Builder;->put(Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/remoteconfig/CustomSignals$Builder;

    goto :goto_0

    :cond_5
    invoke-static {v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->getInstance(Lcom/google/firebase/FirebaseApp;)Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;

    move-result-object v0

    invoke-virtual {v3}, Lcom/google/firebase/remoteconfig/CustomSignals$Builder;->build()Lcom/google/firebase/remoteconfig/CustomSignals;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->setCustomSignals(Lcom/google/firebase/remoteconfig/CustomSignals;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    invoke-static {v0}, Lcom/google/android/gms/tasks/Tasks;->await(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;

    invoke-virtual {v2, v5}, Lcom/google/android/gms/tasks/TaskCompletionSource;->setResult(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    invoke-virtual {v2, v0}, Lcom/google/android/gms/tasks/TaskCompletionSource;->setException(Ljava/lang/Exception;)V

    :goto_2
    return-void

    :pswitch_15
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/IUnityAdsLoadListener;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Throwable;

    invoke-static {v0, v1, v2}, Lcom/unity3d/ads/UnityAds;->c(Lcom/unity3d/ads/IUnityAdsLoadListener;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :pswitch_16
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/IUnityAdsShowListener;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Throwable;

    invoke-static {v0, v1, v2}, Lcom/unity3d/ads/UnityAds;->a(Lcom/unity3d/ads/IUnityAdsShowListener;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :pswitch_17
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, LoN0;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, LnN0;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/Ta;

    invoke-static {v0, v1, v2}, Lcom/ironsource/Ta;->f(LoN0;LnN0;Lcom/ironsource/Ta;)V

    return-void

    :pswitch_18
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/cache/SingleMediaHandler;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v1, v2}, Lcom/adapty/ui/internal/cache/SingleMediaHandler;->a(Lcom/adapty/ui/internal/cache/SingleMediaHandler;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :pswitch_19
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/IUnityAdsInitializationListener;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/UnityAds$UnityAdsInitializationError;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/unity3d/services/core/properties/SdkProperties;->a(Lcom/unity3d/ads/IUnityAdsInitializationListener;Lcom/unity3d/ads/UnityAds$UnityAdsInitializationError;Ljava/lang/String;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/S2;

    iget-object v1, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    iget-object v2, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v2, Landroid/widget/FrameLayout$LayoutParams;

    invoke-static {v0, v1, v2}, Lcom/ironsource/S2;->L(Lcom/ironsource/S2;Landroid/view/View;Landroid/widget/FrameLayout$LayoutParams;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, LnA1;

    iget-object v3, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v3, [LjA1;

    iget-object v4, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/bridge/BridgeReactContext;

    monitor-enter v0

    :try_start_1
    iget-object v5, v0, LnA1;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v6, Lcom/facebook/react/common/LifecycleState;->c:Lcom/facebook/react/common/LifecycleState;

    if-ne v5, v6, :cond_6

    invoke-virtual {v0, v1}, LnA1;->i(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v1

    goto :goto_5

    :cond_6
    :goto_3
    monitor-exit v0

    array-length v0, v3

    :goto_4
    if-ge v2, v0, :cond_8

    aget-object v1, v3, v2

    if-eqz v1, :cond_7

    invoke-interface {v1, v4}, LjA1;->a(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    :cond_7
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_8
    return-void

    :goto_5
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1

    :pswitch_1c
    iget-object v0, p0, Lqs1;->b:Ljava/lang/Object;

    check-cast v0, Lrs1;

    iget-object v2, p0, Lqs1;->c:Ljava/lang/Object;

    check-cast v2, Lcom/google/common/util/concurrent/ListenableFuture;

    iget-object v3, p0, Lqs1;->d:Ljava/lang/Object;

    check-cast v3, LAv2;

    :try_start_3
    invoke-interface {v2}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_3 .. :try_end_3} :catch_1

    :catch_1
    iget-object v2, v0, Lrs1;->k:Ljava/lang/Object;

    monitor-enter v2

    :try_start_4
    iget-object v4, v3, LAv2;->d:Lpv2;

    invoke-static {v4}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v4

    iget-object v5, v4, LTu2;->a:Ljava/lang/String;

    invoke-virtual {v0, v5}, Lrs1;->c(Ljava/lang/String;)LAv2;

    move-result-object v6

    if-ne v6, v3, :cond_9

    invoke-virtual {v0, v5}, Lrs1;->b(Ljava/lang/String;)LAv2;

    goto :goto_6

    :catchall_1
    move-exception v0

    goto :goto_8

    :cond_9
    :goto_6
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v3

    sget-object v6, Lrs1;->l:Ljava/lang/String;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-class v8, Lrs1;

    invoke-virtual {v8}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, " "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " executed; reschedule = "

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v6, v5}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v0, Lrs1;->j:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LN20;

    invoke-interface {v3, v4, v1}, LN20;->a(LTu2;Z)V

    goto :goto_7

    :cond_a
    monitor-exit v2

    return-void

    :goto_8
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
