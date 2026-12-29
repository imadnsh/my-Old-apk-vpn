.class public abstract LJS;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBS;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LWz1;

.field public final c:Ljava/lang/String;

.field public final d:LHS;

.field public final e:LbA2;

.field public f:Lcom/facebook/react/bridge/ReactContext;

.field public final g:LoS;

.field public final h:LxS;

.field public i:Ljava/lang/String;

.field public j:[LoZ1;

.field public k:LU10;

.field public final l:LyS1;

.field public final m:Llf;

.field public final n:Ljava/util/LinkedHashMap;

.field public final o:Ljava/io/File;

.field public final p:Lcom/facebook/react/bridge/DefaultJSExceptionHandler;

.field public q:LTs;

.field public r:Landroid/app/AlertDialog;

.field public s:LHS;

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:Z

.field public final x:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LWz1;Ljava/lang/String;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJS;->a:Landroid/content/Context;

    iput-object p2, p0, LJS;->b:LWz1;

    iput-object p3, p0, LJS;->c:Ljava/lang/String;

    const/4 p3, 0x0

    iput-object p3, p0, LJS;->d:LHS;

    iput-object p3, p0, LJS;->e:LbA2;

    new-instance p3, LoS;

    new-instance v0, LOw2;

    move-object v1, p0

    check-cast v1, Lqq;

    invoke-direct {v0, v1}, LOw2;-><init>(Ljava/lang/Object;)V

    invoke-direct {p3, p1, v0}, LoS;-><init>(Landroid/content/Context;LnS;)V

    iput-object p3, p0, LJS;->g:LoS;

    new-instance v0, LxS;

    iget-object v2, p3, LoS;->c:LTs;

    invoke-direct {v0, p3, p1, v2}, LxS;-><init>(LoS;Landroid/content/Context;LTs;)V

    iput-object v0, p0, LJS;->h:LxS;

    new-instance p3, LyS1;

    new-instance v0, LCS;

    invoke-direct {v0, v1}, LCS;-><init>(Lqq;)V

    invoke-direct {p3, v0}, LyS1;-><init>(LCS;)V

    iput-object p3, p0, LJS;->l:LyS1;

    new-instance p3, Llf;

    const/4 v0, 0x3

    invoke-direct {p3, v1, v0}, Llf;-><init>(Ljava/lang/Object;I)V

    iput-object p3, p0, LJS;->m:Llf;

    new-instance p3, Ljava/util/LinkedHashMap;

    invoke-direct {p3}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p3, p0, LJS;->n:Ljava/util/LinkedHashMap;

    new-instance p3, Lcom/facebook/react/bridge/DefaultJSExceptionHandler;

    invoke-direct {p3}, Lcom/facebook/react/bridge/DefaultJSExceptionHandler;-><init>()V

    iput-object p3, p0, LJS;->p:Lcom/facebook/react/bridge/DefaultJSExceptionHandler;

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, LJS;->x:Ljava/util/ArrayList;

    new-instance p3, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v0

    const-string v2, "BridgelessReactNativeDevBundle.js"

    invoke-direct {p3, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object p3, p0, LJS;->o:Ljava/io/File;

    sget-object p3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v0, "Bridgeless"

    invoke-virtual {v0, p3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p3

    const-string v0, "toLowerCase(...)"

    invoke-static {p3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_dev_js_split_bundles"

    invoke-virtual {p3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    const/4 v0, 0x0

    invoke-virtual {p1, p3, v0}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object p1

    const-string p3, "getDir(...)"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, LJS;->j(Z)V

    new-instance p1, LHS;

    const/4 p3, 0x0

    invoke-direct {p1, p2, p3}, LHS;-><init>(Ljava/lang/Object;Z)V

    iput-object p1, p0, LJS;->d:LHS;

    new-instance p1, LbA2;

    new-instance p2, LCS;

    invoke-direct {p2, v1}, LCS;-><init>(Lqq;)V

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p2, p1, LbA2;->a:Ljava/lang/Object;

    iput-object p1, p0, LJS;->e:LbA2;

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 7

    iget-object v0, p0, LJS;->f:Lcom/facebook/react/bridge/ReactContext;

    iget-object v1, p0, LJS;->a:Landroid/content/Context;

    const v2, 0x7f130087

    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LJS;->h:LxS;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    iget-object v4, v2, LxS;->c:LTs;

    invoke-virtual {v4}, LTs;->Y()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, LxS;->b()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    filled-new-array {v4, v5}, [Ljava/lang/Object;

    move-result-object v4

    const/4 v5, 0x2

    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v4

    const-string v5, "http://%s/open-debugger?device=%s"

    invoke-static {v3, v5, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lokhttp3/Request$Builder;

    invoke-direct {v4}, Lokhttp3/Request$Builder;-><init>()V

    invoke-virtual {v4, v3}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v3

    sget-object v4, Lokhttp3/RequestBody;->Companion:Lokhttp3/RequestBody$Companion;

    const/4 v5, 0x0

    const-string v6, ""

    invoke-virtual {v4, v5, v6}, Lokhttp3/RequestBody$Companion;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    move-result-object v4

    const-string v5, "POST"

    invoke-virtual {v3, v5, v4}, Lokhttp3/Request$Builder;->method(Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    move-result-object v3

    invoke-virtual {v3}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    move-result-object v3

    iget-object v2, v2, LxS;->d:Lokhttp3/OkHttpClient;

    invoke-virtual {v2, v3}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    move-result-object v2

    new-instance v3, LbA2;

    invoke-direct {v3, v0, v1}, LbA2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v2, v3}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    return-void
.end method

.method public final B(Lfk1;)V
    .locals 4

    iget-object v0, p0, LJS;->h:LxS;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, LxS;->f:Lgk1;

    iget-object v0, v0, LxS;->c:LTs;

    invoke-virtual {v0}, LTs;->Y()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    const/4 v3, 0x1

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    const-string v3, "http://%s/status"

    invoke-static {v2, v3, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Lokhttp3/Request$Builder;

    invoke-direct {v2}, Lokhttp3/Request$Builder;-><init>()V

    invoke-virtual {v2, v0}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    move-result-object v0

    iget-object v1, v1, Lgk1;->a:Lokhttp3/OkHttpClient;

    invoke-virtual {v1, v0}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    move-result-object v0

    new-instance v1, LxZ1;

    const/16 v2, 0x17

    invoke-direct {v1, p1, v2}, LxZ1;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v1}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    return-void
.end method

.method public final C()V
    .locals 12

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-boolean v0, p0, LJS;->w:Z

    iget-object v1, p0, LJS;->h:LxS;

    iget-object v2, p0, LJS;->d:LHS;

    iget-object v3, p0, LJS;->m:Llf;

    iget-object v4, p0, LJS;->l:LyS1;

    iget-object v5, p0, LJS;->a:Landroid/content/Context;

    const/4 v6, 0x0

    if-eqz v0, :cond_7

    iget-object v0, p0, LJS;->s:LHS;

    if-eqz v0, :cond_0

    iget-object v7, p0, LJS;->g:LoS;

    iget-object v7, v7, LoS;->b:Landroid/content/SharedPreferences;

    const-string v8, "fps_debug"

    invoke-interface {v7, v8, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    new-instance v8, Ln;

    const/4 v9, 0x2

    invoke-direct {v8, v7, v0, v9}, Ln;-><init>(ZLjava/lang/Object;I)V

    invoke-static {v8}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_0
    iget-boolean v0, p0, LJS;->v:Z

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-nez v0, :cond_2

    const-string v0, "sensor"

    invoke-virtual {v5, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v9, "null cannot be cast to non-null type android.hardware.SensorManager"

    invoke-static {v0, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/hardware/SensorManager;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v8}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object v9

    if-nez v9, :cond_1

    goto :goto_0

    :cond_1
    iput-object v0, v4, LyS1;->e:Landroid/hardware/SensorManager;

    const-wide/16 v10, -0x1

    iput-wide v10, v4, LyS1;->f:J

    invoke-virtual {v0, v4, v9, v7}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    const-wide/16 v9, 0x0

    iput-wide v9, v4, LyS1;->h:J

    iput v6, v4, LyS1;->g:I

    const/4 v0, 0x0

    iput v0, v4, LyS1;->b:F

    iput v0, v4, LyS1;->c:F

    iput v0, v4, LyS1;->d:F

    :goto_0
    iput-boolean v8, p0, LJS;->v:Z

    :cond_2
    iget-boolean v0, p0, LJS;->u:Z

    if-nez v0, :cond_4

    new-instance v0, Landroid/content/IntentFilter;

    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ".RELOAD_APP_ACTION"

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v9, 0x22

    if-lt v4, v9, :cond_3

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v4

    iget v4, v4, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    if-lt v4, v9, :cond_3

    invoke-virtual {v5, v3, v0, v7}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    goto :goto_1

    :cond_3
    invoke-virtual {v5, v3, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    :goto_1
    iput-boolean v8, p0, LJS;->u:Z

    :cond_4
    iget-boolean v0, p0, LJS;->t:Z

    if-eqz v0, :cond_5

    if-eqz v2, :cond_5

    new-instance v0, Ll;

    const/16 v3, 0x1d

    const-string v4, "Reloading..."

    invoke-direct {v0, v3, v2, v4}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Lty2;

    invoke-direct {v2, p0}, Lty2;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v1, LxS;->h:LQz0;

    if-eqz v3, :cond_6

    const-string v0, "ReactNative"

    const-string v1, "Packager connection already open, nooping."

    invoke-static {v0, v1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_6
    new-instance v3, LwS;

    invoke-direct {v3, v2, v0, v1}, LwS;-><init>(Lty2;Ljava/lang/String;LxS;)V

    sget-object v0, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    new-array v1, v6, [Ljava/lang/Void;

    invoke-virtual {v3, v0, v1}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    return-void

    :cond_7
    iget-object v0, p0, LJS;->s:LHS;

    if-eqz v0, :cond_8

    new-instance v7, Ln;

    const/4 v8, 0x2

    invoke-direct {v7, v6, v0, v8}, Ln;-><init>(ZLjava/lang/Object;I)V

    invoke-static {v7}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_8
    iget-boolean v0, p0, LJS;->v:Z

    const/4 v7, 0x0

    if-eqz v0, :cond_a

    iget-object v0, v4, LyS1;->e:Landroid/hardware/SensorManager;

    if-eqz v0, :cond_9

    invoke-virtual {v0, v4}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    :cond_9
    iput-object v7, v4, LyS1;->e:Landroid/hardware/SensorManager;

    iput-boolean v6, p0, LJS;->v:Z

    :cond_a
    iget-boolean v0, p0, LJS;->u:Z

    if-eqz v0, :cond_b

    invoke-virtual {v5, v3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    iput-boolean v6, p0, LJS;->u:Z

    :cond_b
    invoke-virtual {p0}, LJS;->g()V

    iget-object v0, p0, LJS;->r:Landroid/app/AlertDialog;

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    :cond_c
    iput-object v7, p0, LJS;->r:Landroid/app/AlertDialog;

    if-eqz v2, :cond_d

    new-instance v0, Lk5;

    const/16 v3, 0x19

    invoke-direct {v0, v2, v3}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_d
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LuS;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LuS;-><init>(LxS;I)V

    sget-object v1, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    new-array v2, v6, [Ljava/lang/Void;

    invoke-virtual {v0, v1, v2}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    return-void
.end method

.method public final D()V
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->isOnUiThread()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJS;->C()V

    return-void

    :cond_0
    new-instance v0, LES;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LES;-><init>(LJS;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final E(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 8

    iget-object v0, p0, LJS;->f:Lcom/facebook/react/bridge/ReactContext;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iput-object p1, p0, LJS;->f:Lcom/facebook/react/bridge/ReactContext;

    iget-object v0, p0, LJS;->s:LHS;

    if-eqz v0, :cond_1

    new-instance v1, Ln;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-direct {v1, v3, v0, v2}, Ln;-><init>(ZLjava/lang/Object;I)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_1
    if-eqz p1, :cond_2

    new-instance v0, LHS;

    const-string v1, "reactContext"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, LHS;->a:Ljava/lang/Object;

    const-string v1, "window"

    invoke-virtual {p1, v1}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/view/WindowManager;

    iput-object v1, v0, LHS;->b:Ljava/lang/Object;

    iput-object v0, p0, LJS;->s:LHS;

    :cond_2
    if-eqz p1, :cond_5

    :try_start_0
    new-instance v0, Ljava/net/URL;

    invoke-virtual {p0}, LJS;->l()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->getPath()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    if-eqz v1, :cond_3

    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    const-string v3, "substring(...)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_3

    :cond_3
    :goto_0
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0}, Ljava/net/URL;->getPort()I

    move-result v4

    const/4 v5, -0x1

    if-eq v4, v5, :cond_4

    invoke-virtual {v0}, Ljava/net/URL;->getPort()I

    move-result v0

    :goto_1
    move v4, v0

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, Ljava/net/URL;->getDefaultPort()I

    move-result v0

    goto :goto_1

    :goto_2
    const-class v0, Lcom/facebook/react/devsupport/HMRClient;

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Lcom/facebook/react/devsupport/HMRClient;

    move p1, v2

    move-object v2, v1

    const-string v1, "android"

    iget-object v5, p0, LJS;->g:LoS;

    iget-object v5, v5, LoS;->b:Landroid/content/SharedPreferences;

    const-string v7, "hot_module_replacement"

    invoke-interface {v5, v7, p1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    invoke-interface/range {v0 .. v6}, Lcom/facebook/react/devsupport/HMRClient;->setup(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, LJS;->F(Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_5
    :goto_4
    invoke-virtual {p0}, LJS;->D()V

    return-void
.end method

.method public final F(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 8

    const-string v0, "e"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "ReactNative"

    const-string v1, "Exception in native call"

    invoke-static {v0, v1, p2}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget v0, LpZ1;->a:I

    invoke-virtual {p2}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p2

    array-length v0, p2

    new-array v4, v0, [LoZ1;

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    new-instance v2, LoZ1;

    aget-object v3, p2, v1

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v3

    aget-object v5, p2, v1

    invoke-virtual {v5}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    move-result-object v5

    aget-object v6, p2, v1

    invoke-virtual {v6}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    move-result-object v6

    const-string v7, "getMethodName(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v7, p2, v1

    invoke-virtual {v7}, Ljava/lang/StackTraceElement;->getLineNumber()I

    move-result v7

    invoke-direct {v2, v3, v5, v6, v7}, LoZ1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    aput-object v2, v4, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    sget-object v5, LU10;->c:LU10;

    new-instance v1, LV5;

    const/4 v6, 0x4

    move-object v2, p0

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, LV5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final a()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, LJS;->o:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const-string v1, "getAbsolutePath(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LJS;->i:Ljava/lang/String;

    return-object v0
.end method

.method public final c()V
    .locals 3

    iget-object v0, p0, LJS;->h:LxS;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LuS;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LuS;-><init>(LxS;I)V

    sget-object v0, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    new-array v2, v2, [Ljava/lang/Void;

    invoke-virtual {v1, v0, v2}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    return-void
.end method

.method public final d()Z
    .locals 1

    iget-boolean v0, p0, LJS;->w:Z

    return v0
.end method

.method public final e(Ljava/lang/String;LsS;)V
    .locals 1

    const-string v0, "optionHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LJS;->n:Ljava/util/LinkedHashMap;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final f(Z)V
    .locals 2

    iget-boolean v0, p0, LJS;->w:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, LDS;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LDS;-><init>(LJS;ZI)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final g()V
    .locals 1

    iget-object v0, p0, LJS;->q:LTs;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LTs;->N()V

    :cond_0
    return-void
.end method

.method public final getCurrentActivity()Landroid/app/Activity;
    .locals 1

    iget-object v0, p0, LJS;->b:LWz1;

    invoke-virtual {v0}, LWz1;->a()Landroid/app/Activity;

    move-result-object v0

    return-object v0
.end method

.method public final h()V
    .locals 0

    return-void
.end method

.method public final handleException(Ljava/lang/Exception;)V
    .locals 9

    const-string v0, "e"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LJS;->w:Z

    if-eqz v0, :cond_3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Exception in native call from JS"

    if-nez v1, :cond_0

    move-object v1, v2

    :cond_0
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_1

    const-string v3, "\n\n"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    goto :goto_0

    :cond_1
    instance-of v1, p1, Lcom/facebook/react/common/JavascriptException;

    if-eqz v1, :cond_2

    const-string v0, "ReactNative"

    invoke-static {v0, v2, p1}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    const/4 p1, 0x0

    new-array v6, p1, [LoZ1;

    sget-object v7, LU10;->b:LU10;

    new-instance v3, LV5;

    const/4 v8, 0x4

    move-object v4, p0

    invoke-direct/range {v3 .. v8}, LV5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v3}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void

    :cond_2
    move-object v4, p0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, LJS;->F(Ljava/lang/String;Ljava/lang/Exception;)V

    return-void

    :cond_3
    move-object v4, p0

    iget-object v0, v4, LJS;->p:Lcom/facebook/react/bridge/DefaultJSExceptionHandler;

    invoke-virtual {v0, p1}, Lcom/facebook/react/bridge/DefaultJSExceptionHandler;->handleException(Ljava/lang/Exception;)V

    return-void
.end method

.method public final i(Landroid/util/Pair;)Landroid/util/Pair;
    .locals 2

    iget-object v0, p0, LJS;->x:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_0

    return-object p1

    :cond_0
    invoke-static {v0}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1
.end method

.method public final j(Z)V
    .locals 0

    iput-boolean p1, p0, LJS;->w:Z

    invoke-virtual {p0}, LJS;->D()V

    return-void
.end method

.method public final k()LU10;
    .locals 1

    iget-object v0, p0, LJS;->k:LU10;

    return-object v0
.end method

.method public final l()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, LJS;->c:Ljava/lang/String;

    if-eqz v0, :cond_1

    iget-object v1, p0, LJS;->h:LxS;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LtS;->a:[LtS;

    const/4 v2, 0x0

    const/16 v3, 0x1c

    invoke-static {v1, v0, v2, v3}, LxS;->a(LxS;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    const-string v0, ""

    return-object v0
.end method

.method public final m(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public final n()V
    .locals 3

    iget-object v0, p0, LJS;->e:LbA2;

    if-eqz v0, :cond_0

    new-instance v1, LoV0;

    const/16 v2, 0x12

    invoke-direct {v1, v0, v2}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public final o()Landroid/view/View;
    .locals 7

    iget-object v0, p0, LJS;->b:LWz1;

    const-string v1, "LogBox"

    invoke-virtual {v0}, LWz1;->a()Landroid/app/Activity;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v3, v0, LWz1;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v4, v3, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    monitor-enter v4

    :try_start_0
    iget-object v3, v3, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    const/4 v5, 0x0

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/util/HashSet;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LlC1;

    iget-object v6, v6, LlC1;->a:Lcom/facebook/react/fabric/SurfaceHandlerBinding;

    invoke-virtual {v6}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;->getModuleName()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v6, :cond_1

    const/4 v5, 0x1

    :cond_2
    :goto_0
    monitor-exit v4

    if-nez v5, :cond_3

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    new-instance v4, LlC1;

    invoke-direct {v4, v2, v1, v3}, LlC1;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V

    new-instance v1, LmC1;

    invoke-direct {v1, v2, v4}, LmC1;-><init>(Landroid/content/Context;LlC1;)V

    invoke-virtual {v4, v1}, LlC1;->b(LmC1;)V

    iget-object v0, v0, LWz1;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {v4, v0}, LlC1;->a(LGz1;)V

    invoke-virtual {v4}, LlC1;->d()Lr62;

    iget-object v0, v4, LlC1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    return-object v0

    :goto_1
    monitor-exit v4

    throw v0

    :cond_3
    const/4 v0, 0x0

    return-object v0
.end method

.method public final p()V
    .locals 2

    iget-boolean v0, p0, LJS;->w:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, LES;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LES;-><init>(LJS;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final q()V
    .locals 3

    iget-boolean v0, p0, LJS;->w:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LJS;->h:LxS;

    iget-object v1, v0, LxS;->i:Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;

    if-eqz v1, :cond_0

    const-string v0, "ReactNative"

    const-string v1, "Inspector connection already open, nooping."

    invoke-static {v0, v1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    new-instance v1, LuS;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, LuS;-><init>(LxS;I)V

    sget-object v0, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Void;

    invoke-virtual {v1, v0, v2}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    :cond_1
    return-void
.end method

.method public final r()[LoZ1;
    .locals 1

    iget-object v0, p0, LJS;->j:[LoZ1;

    return-object v0
.end method

.method public final s()Lcom/facebook/react/bridge/ReactContext;
    .locals 1

    iget-object v0, p0, LJS;->f:Lcom/facebook/react/bridge/ReactContext;

    return-object v0
.end method

.method public final t(Ljava/lang/String;LAS;)V
    .locals 3

    iget-object v0, p0, LJS;->e:LbA2;

    if-eqz v0, :cond_0

    new-instance v1, LG7;

    const/16 v2, 0x1c

    invoke-direct {v1, v0, p1, p2, v2}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public final v(Z)V
    .locals 2

    iget-boolean v0, p0, LJS;->w:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, LDS;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, LDS;-><init>(LJS;ZI)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final w()Z
    .locals 8

    iget-object v0, p0, LJS;->a:Landroid/content/Context;

    iget-boolean v1, p0, LJS;->w:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v1, p0, LJS;->o:Ljava/io/File;

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v3

    if-eqz v3, :cond_1

    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v3, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    invoke-virtual {v1}, Ljava/io/File;->lastModified()J

    move-result-wide v4

    iget-wide v6, v0, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    cmp-long v0, v4, v6

    if-lez v0, :cond_1

    new-instance v0, Ljava/io/File;

    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v5, "/data/local/tmp/exopackage/%s//secondary-dex"

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const/4 v6, 0x1

    invoke-static {v3, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4, v5, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1}, Ljava/io/File;->lastModified()J

    move-result-wide v3

    invoke-virtual {v0}, Ljava/io/File;->lastModified()J

    move-result-wide v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    cmp-long v0, v3, v0

    if-lez v0, :cond_1

    :cond_0
    return v6

    :catch_0
    const-string v0, "ReactNative"

    const-string v1, "DevSupport is unable to get current app info"

    invoke-static {v0, v1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return v2
.end method

.method public final x()V
    .locals 10

    iget-object v0, p0, LJS;->r:Landroid/app/AlertDialog;

    if-nez v0, :cond_7

    iget-boolean v0, p0, LJS;->w:Z

    if-eqz v0, :cond_7

    invoke-static {}, Landroid/app/ActivityManager;->isUserAMonkey()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_3

    :cond_0
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    const v2, 0x7f13008a

    iget-object v3, p0, LJS;->a:Landroid/content/Context;

    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    new-instance v4, LFS;

    const/4 v5, 0x0

    invoke-direct {v4, p0, v5}, LFS;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, LJS;->g:LoS;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v2, LoS;->b:Landroid/content/SharedPreferences;

    const v4, 0x7f130072

    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    new-instance v5, LFS;

    const/4 v6, 0x1

    invoke-direct {v5, p0, v6}, LFS;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const v4, 0x7f130085

    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    new-instance v5, LFS;

    const/4 v6, 0x2

    invoke-direct {v5, p0, v6}, LFS;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "hot_module_replacement"

    const/4 v5, 0x1

    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_1

    const v4, 0x7f130084

    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    goto :goto_0

    :cond_1
    const v4, 0x7f130081

    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    :goto_0
    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v6, LFS;

    const/4 v7, 0x3

    invoke-direct {v6, p0, v7}, LFS;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "fps_debug"

    const/4 v6, 0x0

    invoke-interface {v2, v4, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_2

    const v2, 0x7f130089

    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_2
    const v2, 0x7f130088

    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    :goto_1
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v4, LFS;

    const/4 v7, 0x4

    invoke-direct {v4, p0, v7}, LFS;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const v2, 0x7f13008f

    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    new-instance v3, LFS;

    const/4 v4, 0x5

    invoke-direct {v3, p0, v4}, LFS;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, LJS;->n:Ljava/util/LinkedHashMap;

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_3

    invoke-virtual {v0, v2}, Ljava/util/AbstractMap;->putAll(Ljava/util/Map;)V

    :cond_3
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v2

    const-string v3, "<get-values>(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v3, v6, [LsS;

    invoke-interface {v2, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [LsS;

    iget-object v3, p0, LJS;->b:LWz1;

    invoke-virtual {v3}, LWz1;->a()Landroid/app/Activity;

    move-result-object v3

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Landroid/app/Activity;->isFinishing()Z

    move-result v4

    if-eqz v4, :cond_4

    goto/16 :goto_2

    :cond_4
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    new-instance v7, Landroid/widget/TextView;

    invoke-direct {v7, v3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v8, "Bridgeless"

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v8

    const v9, 0x7f13007d

    invoke-virtual {v3, v9, v8}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/16 v8, 0x32

    invoke-virtual {v7, v6, v8, v6, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    const/16 v8, 0x11

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setGravity(I)V

    const/high16 v8, 0x41800000    # 16.0f

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setTextSize(F)V

    invoke-virtual {v7}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v8

    invoke-virtual {v7, v8, v5}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    invoke-virtual {v4, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :try_start_0
    new-instance v5, Ljava/lang/IllegalStateException;

    const-string v7, "Not implemented for bridgeless mode"

    invoke-direct {v5, v7}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v5
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    const-string v5, "<get-keys>(...)"

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/Collection;

    new-array v5, v6, [Ljava/lang/String;

    invoke-interface {v0, v5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    new-instance v5, LIS;

    invoke-direct {v5, v3, v1, v0}, LIS;-><init>(Landroid/app/Activity;Ljava/util/HashSet;[Ljava/lang/String;)V

    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, v3}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v4}, Landroid/app/AlertDialog$Builder;->setCustomTitle(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, LGS;

    const/4 v3, 0x0

    invoke-direct {v1, v3, v2, p0}, LGS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v5, v1}, Landroid/app/AlertDialog$Builder;->setAdapter(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, Lf7;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lf7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    iput-object v0, p0, LJS;->r:Landroid/app/AlertDialog;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    :cond_5
    iget-object v0, p0, LJS;->f:Lcom/facebook/react/bridge/ReactContext;

    if-eqz v0, :cond_7

    const-class v1, Lcom/facebook/react/modules/core/RCTNativeAppEventEmitter;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/RCTNativeAppEventEmitter;

    if-eqz v0, :cond_7

    const-string v1, "RCTDevMenuShown"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/modules/core/RCTNativeAppEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_3

    :cond_6
    :goto_2
    const-string v0, "ReactNative"

    const-string v1, "Unable to launch dev options menu because react activity isn\'t available"

    invoke-static {v0, v1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_7
    :goto_3
    return-void
.end method

.method public final y(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    invoke-virtual {p0, p1}, LJS;->E(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    return-void
.end method

.method public final z(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LJS;->f:Lcom/facebook/react/bridge/ReactContext;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LJS;->E(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    :cond_0
    invoke-static {}, Ljava/lang/System;->gc()V

    return-void
.end method
