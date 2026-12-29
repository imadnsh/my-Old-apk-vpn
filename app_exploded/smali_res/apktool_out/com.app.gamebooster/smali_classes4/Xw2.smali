.class public final LXw2;
.super LD5;


# instance fields
.field public final a:LXx2;

.field public final b:Lsc;

.field public final c:Lkz2;

.field public d:Lkr2;

.field public e:LI5;

.field public f:Z

.field public g:Z

.field public final h:Ljava/lang/String;

.field public i:Z

.field public j:Z


# direct methods
.method public constructor <init>(Lsc;LXx2;)V
    .locals 5

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lkz2;

    invoke-direct {v1}, Lkz2;-><init>()V

    iput-object v1, p0, LXw2;->c:Lkz2;

    const/4 v1, 0x0

    iput-boolean v1, p0, LXw2;->f:Z

    iput-boolean v1, p0, LXw2;->g:Z

    iput-object p1, p0, LXw2;->b:Lsc;

    iput-object p2, p0, LXw2;->a:LXx2;

    iput-object v0, p0, LXw2;->h:Ljava/lang/String;

    new-instance v1, Lkr2;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, LXw2;->d:Lkr2;

    iget-object v1, p2, LXx2;->f:Ljava/lang/Object;

    check-cast v1, LH5;

    sget-object v2, LH5;->b:LH5;

    if-eq v1, v2, :cond_1

    sget-object v2, LH5;->c:LH5;

    if-ne v1, v2, :cond_0

    goto :goto_1

    :cond_0
    new-instance v1, LAx2;

    iget-object p2, p2, LXx2;->d:Ljava/lang/Object;

    check-cast p2, Ljava/util/HashMap;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p2

    invoke-direct {v1, v0, p2}, LAx2;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    :goto_0
    iput-object v1, p0, LXw2;->e:LI5;

    goto :goto_2

    :cond_1
    :goto_1
    new-instance v1, LVw2;

    iget-object p2, p2, LXx2;->b:Ljava/lang/Object;

    check-cast p2, Landroid/webkit/WebView;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LI5;-><init>(Ljava/lang/String;I)V

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    invoke-virtual {v0}, Landroid/webkit/WebSettings;->getJavaScriptEnabled()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    :cond_2
    new-instance v0, Lkr2;

    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, v1, LI5;->e:Ljava/lang/Object;

    goto :goto_0

    :goto_2
    iget-object p2, p0, LXw2;->e:LI5;

    invoke-virtual {p2}, LI5;->i()V

    sget-object p2, LPx2;->c:LPx2;

    iget-object p2, p2, LPx2;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p2, p0, LXw2;->e:LI5;

    sget-object v0, LeZ;->k:LeZ;

    invoke-virtual {p2}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v1

    iget-object p2, p2, LI5;->b:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    iget-object v3, p1, Lsc;->b:Ljava/lang/Object;

    check-cast v3, LHj1;

    const-string v4, "impressionOwner"

    invoke-static {v2, v4, v3}, LUx2;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, p1, Lsc;->c:Ljava/lang/Object;

    check-cast v3, LHj1;

    const-string v4, "mediaEventsOwner"

    invoke-static {v2, v4, v3}, LUx2;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, p1, Lsc;->d:Ljava/lang/Object;

    check-cast v3, LvH;

    const-string v4, "creativeType"

    invoke-static {v2, v4, v3}, LUx2;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, p1, Lsc;->e:Ljava/lang/Object;

    check-cast v3, LBs0;

    const-string v4, "impressionType"

    invoke-static {v2, v4, v3}, LUx2;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean p1, p1, Lsc;->a:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    const-string v3, "isolateVerificationScripts"

    invoke-static {v2, v3, p1}, LUx2;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v2, p2}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "init"

    invoke-virtual {v0, v1, p2, p1}, LeZ;->r(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    iget-boolean v0, p0, LXw2;->f:Z

    if-nez v0, :cond_6

    iget-object v0, p0, LXw2;->e:LI5;

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LXw2;->f:Z

    sget-object v1, LPx2;->c:LPx2;

    iget-object v2, v1, LPx2;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    if-lez v2, :cond_1

    move v2, v0

    goto :goto_0

    :cond_1
    move v2, v3

    :goto_0
    iget-object v1, v1, LPx2;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-nez v2, :cond_4

    invoke-static {}, Lwm;->c()Lwm;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lyx2;->e:Lyx2;

    iput-object v1, v2, Lyy2;->d:Ljava/lang/Object;

    iput-boolean v0, v2, Lyy2;->b:Z

    new-instance v4, Landroid/app/ActivityManager$RunningAppProcessInfo;

    invoke-direct {v4}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    invoke-static {v4}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    iget v4, v4, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    const/16 v5, 0x64

    if-ne v4, v5, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Lyx2;->d()Z

    move-result v4

    if-eqz v4, :cond_3

    :goto_1
    move v3, v0

    :cond_3
    iput-boolean v3, v2, Lyy2;->c:Z

    invoke-virtual {v2, v3}, Lyx2;->a(Z)V

    sget-object v2, LFe2;->g:LFe2;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LFe2;->b()V

    iget-object v1, v1, Lwm;->d:Ljava/lang/Object;

    check-cast v1, LEy2;

    iget-object v2, v1, LEy2;->h:Ljava/util/concurrent/ExecutorService;

    new-instance v3, LK82;

    const/16 v4, 0x9

    invoke-direct {v3, v1, v4}, LK82;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v2, v3}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    iget-object v2, v1, LEy2;->b:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    sget-object v3, Landroid/provider/Settings$System;->CONTENT_URI:Landroid/net/Uri;

    invoke-virtual {v2, v3, v0, v1}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    :cond_4
    invoke-static {}, Lwm;->c()Lwm;

    move-result-object v0

    iget v0, v0, Lwm;->b:F

    iget-object v1, p0, LXw2;->e:LI5;

    sget-object v2, LeZ;->k:LeZ;

    invoke-virtual {v1}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v3

    iget-object v1, v1, LI5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    filled-new-array {v0, v1}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "setDeviceVolume"

    invoke-virtual {v2, v3, v1, v0}, LeZ;->r(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, LXw2;->e:LI5;

    sget-object v1, LQw2;->f:LQw2;

    iget-object v1, v1, LQw2;->b:Ljava/util/Date;

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/util/Date;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Date;

    goto :goto_2

    :cond_5
    const/4 v1, 0x0

    :goto_2
    invoke-virtual {v0, v1}, LI5;->e(Ljava/util/Date;)V

    iget-object v0, p0, LXw2;->e:LI5;

    iget-object v1, p0, LXw2;->a:LXx2;

    invoke-virtual {v0, p0, v1}, LI5;->c(LXw2;LXx2;)V

    :cond_6
    :goto_3
    return-void
.end method
