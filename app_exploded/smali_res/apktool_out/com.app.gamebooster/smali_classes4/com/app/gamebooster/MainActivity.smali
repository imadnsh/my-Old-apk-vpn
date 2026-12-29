.class public final Lcom/app/gamebooster/MainActivity;
.super Lcom/facebook/react/ReactActivity;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/app/gamebooster/MainActivity;",
        "Lcom/facebook/react/ReactActivity;",
        "<init>",
        "()V",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/facebook/react/ReactActivity;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-gt v0, v1, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/app/Activity;->moveTaskToBack(Z)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0}, Lcom/facebook/react/ReactActivity;->a()V

    :cond_0
    return-void

    :cond_1
    invoke-super {p0}, Lcom/facebook/react/ReactActivity;->a()V

    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1
    .param p1, "me"    # Landroid/view/MotionEvent;

    const-string v0, "com.facebook.react"

    invoke-static {p0, v0, p1}, Lcom/safedk/android/analytics/brandsafety/DetectTouchUtils;->activityOnTouch(Landroid/app/Activity;Ljava/lang/String;Landroid/view/MotionEvent;)V

    invoke-super {p0, p1}, Lcom/facebook/react/ReactActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method

.method public final i()Lzy1;
    .locals 3

    new-instance v0, LPy1;

    new-instance v1, LuP;

    sget-boolean v2, LhP;->b:Z

    invoke-direct {v1, p0, v2}, LuP;-><init>(Lcom/app/gamebooster/MainActivity;Z)V

    invoke-direct {v0, p0, v1}, LPy1;-><init>(Lcom/app/gamebooster/MainActivity;LuP;)V

    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    const-string v0, "main"

    return-object v0
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    const/16 v0, 0x4d2

    if-eq p1, v0, :cond_0

    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/ReactActivity;->onActivityResult(IILandroid/content/Intent;)V

    return-void

    :cond_0
    sget-object p1, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    const/4 p3, -0x1

    if-ne p2, p3, :cond_1

    sget-object v0, LPq2;->b:LPq2;

    goto :goto_0

    :cond_1
    sget-object v0, LPq2;->c:LPq2;

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LQ61;->c(LPq2;)V

    if-eq p2, p3, :cond_2

    return-void

    :cond_2
    sget-object p1, LwN;->g:LjU;

    if-eqz p1, :cond_4

    iget-object p1, p1, LjU;->b:Ljava/lang/Object;

    check-cast p1, LTs;

    iget-object p1, p1, LTs;->e:Ljava/lang/Object;

    check-cast p1, LsM1;

    const-class p2, LOq2;

    sget-object p3, LIF1;->a:LJF1;

    const/4 v0, 0x0

    invoke-static {p3, p2, p1, v0, v0}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOq2;

    iget-object p1, p1, LOq2;->a:Lmq2;

    if-nez p1, :cond_3

    const-string p1, "MainActivity"

    const-string p2, "VPN permission granted without a prepared session; not starting."

    invoke-static {p1, p2}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_3
    sget p2, Lcom/app/gamebooster/SoftrouterService;->j:I

    new-instance p2, Landroid/content/Intent;

    const-class p3, Lcom/app/gamebooster/SoftrouterService;

    invoke-direct {p2, p0, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p3, "com.app.gamebooster.START"

    invoke-virtual {p2, p3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string p3, "com.app.gamebooster.SESSION_CONFIG"

    invoke-virtual {p2, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    invoke-virtual {p0, p2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "KoinApplication has not been started"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 8

    sget-object p1, LwN;->g:LjU;

    if-eqz p1, :cond_4

    iget-object p1, p1, LjU;->b:Ljava/lang/Object;

    check-cast p1, LTs;

    iget-object p1, p1, LTs;->e:Ljava/lang/Object;

    check-cast p1, LsM1;

    const-class v0, LF51;

    sget-object v1, LIF1;->a:LJF1;

    const/4 v2, 0x0

    invoke-static {v1, v0, p1, v2, v2}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LF51;

    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v0

    const-string v1, "getFilesDir(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, LF51;->c(Ljava/io/File;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type com.app.gamebooster.MainApplication"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/app/gamebooster/MainApplication;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Lcom/app/gamebooster/MainApplication;->b(Landroid/content/Context;)V

    new-instance p1, LGU1;

    invoke-direct {p1, p0}, LGU1;-><init>(Lcom/app/gamebooster/MainActivity;)V

    iget-object v0, p1, LGU1;->a:Ljava/lang/Object;

    check-cast v0, LjG0;

    invoke-virtual {v0}, LjG0;->w()V

    sput-object p1, LpY1;->c:LGU1;

    sget-object p1, LpY1;->d:LoY1;

    invoke-static {p1}, Lcom/facebook/react/bridge/ReactMarker;->addListener(Lcom/facebook/react/bridge/ReactMarker$MarkerListener;)V

    const p1, 0x1020002

    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    new-instance v3, LQF;

    const/4 v4, 0x2

    invoke-direct {v3, p1, v4}, LQF;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v3}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    new-instance p1, Lexpo/modules/splashscreen/SplashScreenOptions;

    invoke-direct {p1}, Lexpo/modules/splashscreen/SplashScreenOptions;-><init>()V

    sget-object v0, LpY1;->c:LGU1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lexpo/modules/splashscreen/SplashScreenOptions;->getDuration()J

    move-result-wide v3

    sget-object p1, LpY1;->c:LGU1;

    if-eqz p1, :cond_3

    new-instance v0, LqU1;

    invoke-direct {v0, v3, v4}, LqU1;-><init>(J)V

    iget-object p1, p1, LGU1;->a:Ljava/lang/Object;

    check-cast p1, LjG0;

    invoke-virtual {p1, v0}, LjG0;->D(LqU1;)V

    :goto_0
    invoke-super {p0, v2}, Lcom/facebook/react/ReactActivity;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-static {p1, v0}, Lpe0;->K(Landroid/content/Context;Landroid/content/Intent;)V

    invoke-static {p0}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK;->init(Landroid/content/Context;)V

    new-instance p1, Lxh1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK$SpeedTest;->setOnSpeedTestListener(Lcom/speedchecker/android/sdk/Public/SpeedTestListener;)V

    new-instance p1, Lk62;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lk62;-><init>(I)V

    new-instance v0, Lk62;

    const/4 v2, 0x2

    invoke-direct {v0, v2}, Lk62;-><init>(I)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Landroid/content/IntentFilter;

    invoke-direct {v3}, Landroid/content/IntentFilter;-><init>()V

    const-string v4, "android.intent.action.PACKAGE_ADDED"

    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v4, "android.intent.action.PACKAGE_REMOVED"

    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v4, "android.intent.action.PACKAGE_REPLACED"

    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v4, "package"

    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    new-instance v4, Landroid/content/IntentFilter;

    const-string v5, "android.intent.action.BATTERY_CHANGED"

    invoke-direct {v4, v5}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    new-instance v5, Landroid/content/IntentFilter;

    const-string v6, "com.app.gamebooster.app_VPN_DISCONNECT"

    invoke-direct {v5, v6}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x22

    if-lt v6, v7, :cond_1

    const/4 v7, 0x2

    invoke-virtual {v2, v0, v3, v7}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    invoke-virtual {v2, p1, v4, v7}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    const/4 v0, 0x4

    invoke-virtual {v2, p1, v5, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    goto :goto_1

    :cond_1
    invoke-virtual {v2, v0, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    invoke-virtual {v2, p1, v4}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    invoke-virtual {v2, p1, v5}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    :goto_1
    const-string p1, "ActivityUtils"

    const-string v0, "Registered broadcast receivers"

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x1f

    if-ge v6, v0, :cond_2

    return-void

    :cond_2
    new-instance v0, Landroid/net/NetworkRequest$Builder;

    invoke-direct {v0}, Landroid/net/NetworkRequest$Builder;-><init>()V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/net/NetworkRequest$Builder;->addTransportType(I)Landroid/net/NetworkRequest$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    move-result-object v0

    const-class v1, Landroid/net/ConnectivityManager;

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/ConnectivityManager;

    new-instance v2, LW4;

    const/4 v3, 0x0

    invoke-direct {v2, p1, v3}, LW4;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v0, v2}, Landroid/net/ConnectivityManager;->requestNetwork(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    invoke-virtual {v1, v0, v2}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    return-void

    :cond_3
    const-string p1, "splashScreen"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "KoinApplication has not been started"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 2

    const-string v0, "intent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p1}, Lpe0;->K(Landroid/content/Context;Landroid/content/Intent;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->setIntent(Landroid/content/Intent;)V

    invoke-super {p0, p1}, Lcom/facebook/react/ReactActivity;->onNewIntent(Landroid/content/Intent;)V

    return-void
.end method
