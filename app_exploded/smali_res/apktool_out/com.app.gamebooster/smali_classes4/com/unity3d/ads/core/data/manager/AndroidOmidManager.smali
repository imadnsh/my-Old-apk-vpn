.class public final Lcom/unity3d/ads/core/data/manager/AndroidOmidManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/data/manager/OmidManager;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J7\u0010\u0011\u001a\u00020\u00102\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\u00102\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J7\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008&\u0010\'R\u0014\u0010(\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008(\u0010)R\u0014\u0010,\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008*\u0010+\u00a8\u0006-"
    }
    d2 = {
        "Lcom/unity3d/ads/core/data/manager/AndroidOmidManager;",
        "Lcom/unity3d/ads/core/data/manager/OmidManager;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "LTi2;",
        "activate",
        "(Landroid/content/Context;)V",
        "Lbm1;",
        "partner",
        "Landroid/webkit/WebView;",
        "adView",
        "",
        "contentUrl",
        "customReferenceData",
        "LF5;",
        "createHtmlAdSessionContext",
        "(Lbm1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)LF5;",
        "createJavaScriptAdSessionContext",
        "LuH;",
        "creativeType",
        "LAs0;",
        "impressionType",
        "LIj1;",
        "owner",
        "mediaEventsOwner",
        "",
        "isolateVerificationScripts",
        "LE5;",
        "createAdSessionConfiguration",
        "(LuH;LAs0;LIj1;LIj1;Z)LE5;",
        "adSessionConfiguration",
        "LC5;",
        "createAdSession",
        "(LE5;LF5;)LC5;",
        "adSession",
        "Ld5;",
        "createAdEvents",
        "(LC5;)Ld5;",
        "isActive",
        "()Z",
        "getVersion",
        "()Ljava/lang/String;",
        "version",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public activate(Landroid/content/Context;)V
    .locals 5

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "Application Context cannot be null"

    invoke-static {p1, v0}, LTs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/iab/omid/library/unity3d/Omid;->a:LCU1;

    iget-boolean v1, v0, LCU1;->a:Z

    if-nez v1, :cond_3

    const/4 v1, 0x1

    iput-boolean v1, v0, LCU1;->a:Z

    invoke-static {}, Lwm;->b()Lwm;

    move-result-object v0

    iget-object v2, v0, Lwm;->c:Ljava/lang/Object;

    new-instance v2, Ltd1;

    const/16 v3, 0xb

    invoke-direct {v2, v3}, Ltd1;-><init>(I)V

    new-instance v3, Landroid/os/Handler;

    invoke-direct {v3}, Landroid/os/Handler;-><init>()V

    new-instance v4, LBy2;

    invoke-direct {v4, v3, p1, v2, v0}, LBy2;-><init>(Landroid/os/Handler;Landroid/content/Context;Ltd1;Lwm;)V

    iput-object v4, v0, Lwm;->d:Ljava/lang/Object;

    instance-of v0, p1, Landroid/app/Application;

    if-eqz v0, :cond_0

    move-object v2, p1

    check-cast v2, Landroid/app/Application;

    sget-object v3, Ljx2;->e:Ljx2;

    invoke-virtual {v2, v3}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    :cond_0
    const-string v2, "uimode"

    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/UiModeManager;

    sput-object v2, Lkp2;->d:Landroid/app/UiModeManager;

    sget-object v2, LWx2;->a:Landroid/view/WindowManager;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    sput v2, LWx2;->c:F

    const-string v2, "window"

    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/WindowManager;

    sput-object v2, LWx2;->a:Landroid/view/WindowManager;

    new-instance v2, Landroid/content/IntentFilter;

    const-string v3, "android.media.action.HDMI_AUDIO_PLUG"

    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    new-instance v3, Lk62;

    const/4 v4, 0x5

    invoke-direct {v3, v4}, Lk62;-><init>(I)V

    invoke-virtual {p1, v3, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    sget-object v2, Lfz2;->b:Lfz2;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    iput-object v3, v2, Lfz2;->a:Landroid/content/Context;

    sget-object v2, LCw2;->f:LCw2;

    iget-object v3, v2, LCw2;->d:Lyy2;

    iget-boolean v4, v2, LCw2;->c:Z

    if-nez v4, :cond_3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v0, :cond_1

    check-cast p1, Landroid/app/Application;

    invoke-virtual {p1, v3}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    :cond_1
    iput-object v2, v3, Lyy2;->d:Ljava/lang/Object;

    iput-boolean v1, v3, Lyy2;->b:Z

    new-instance p1, Landroid/app/ActivityManager$RunningAppProcessInfo;

    invoke-direct {p1}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    invoke-static {p1}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    iget p1, p1, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    const/16 v0, 0x64

    if-ne p1, v0, :cond_2

    move p1, v1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, v3, Lyy2;->c:Z

    iget-boolean p1, v3, Lyy2;->c:Z

    iput-boolean p1, v2, LCw2;->e:Z

    iput-boolean v1, v2, LCw2;->c:Z

    :cond_3
    return-void
.end method

.method public createAdEvents(LC5;)Ld5;
    .locals 2

    const-string v0, "adSession"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LWw2;

    iget-object v0, p1, LWw2;->e:LI5;

    iget-object v1, v0, LI5;->f:Ljava/lang/Object;

    check-cast v1, Ld5;

    if-nez v1, :cond_1

    iget-boolean v1, p1, LWw2;->g:Z

    if-nez v1, :cond_0

    new-instance v1, Ld5;

    invoke-direct {v1, p1}, Ld5;-><init>(LWw2;)V

    iput-object v1, v0, LI5;->f:Ljava/lang/Object;

    return-object v1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "AdSession is finished"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "AdEvents already exists for AdSession"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public createAdSession(LE5;LF5;)LC5;
    .locals 1

    const-string v0, "adSessionConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/iab/omid/library/unity3d/Omid;->a:LCU1;

    iget-boolean v0, v0, LCU1;->a:Z

    if-eqz v0, :cond_0

    new-instance v0, LWw2;

    invoke-direct {v0, p1, p2}, LWw2;-><init>(LE5;LF5;)V

    return-object v0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Method called before OM SDK activation"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public createAdSessionConfiguration(LuH;LAs0;LIj1;LIj1;Z)LE5;
    .locals 8

    const-string v0, "creativeType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "impressionType"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "owner"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mediaEventsOwner"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LIj1;->d:LIj1;

    if-eq p3, v0, :cond_4

    sget-object v0, LuH;->b:LuH;

    const-string v1, "ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript"

    sget-object v2, LIj1;->b:LIj1;

    if-ne p1, v0, :cond_1

    if-eq p3, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    sget-object v0, LAs0;->b:LAs0;

    if-ne p2, v0, :cond_3

    if-eq p3, v2, :cond_2

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_1
    new-instance v2, LE5;

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    invoke-direct/range {v2 .. v7}, LE5;-><init>(LuH;LAs0;LIj1;LIj1;Z)V

    return-object v2

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Impression owner is none"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public createHtmlAdSessionContext(Lbm1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)LF5;
    .locals 6

    const-string v0, "Partner is null"

    invoke-static {p1, v0}, LTs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "WebView is null"

    invoke-static {p2, v0}, LTs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p4, :cond_1

    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x100

    if-gt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "CustomReferenceData is greater than 256 characters"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    new-instance v0, LF5;

    sget-object v5, LG5;->b:LG5;

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, LF5;-><init>(Lbm1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;LG5;)V

    return-object v0
.end method

.method public createJavaScriptAdSessionContext(Lbm1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)LF5;
    .locals 6

    const-string v0, "Partner is null"

    invoke-static {p1, v0}, LTs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "WebView is null"

    invoke-static {p2, v0}, LTs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p4, :cond_1

    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x100

    if-gt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "CustomReferenceData is greater than 256 characters"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    new-instance v0, LF5;

    sget-object v5, LG5;->c:LG5;

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, LF5;-><init>(Lbm1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;LG5;)V

    return-object v0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 1

    const-string v0, "1.4.9-Unity3d"

    return-object v0
.end method

.method public isActive()Z
    .locals 1

    sget-object v0, Lcom/iab/omid/library/unity3d/Omid;->a:LCU1;

    iget-boolean v0, v0, LCU1;->a:Z

    return v0
.end method
