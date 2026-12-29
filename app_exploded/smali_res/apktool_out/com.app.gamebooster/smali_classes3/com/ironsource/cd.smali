.class public Lcom/ironsource/cd;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/cd$a;
    }
.end annotation


# static fields
.field public static final d:Ljava/lang/String; = "Ironsrc"

.field public static final e:Ljava/lang/String; = "7"

.field public static final f:Ljava/lang/String; = "1.5.7-Ironsrc"

.field public static final g:Ljava/lang/String; = "omidVersion"

.field public static final h:Ljava/lang/String; = "omidPartnerName"

.field public static final i:Ljava/lang/String; = "omidPartnerVersion"

.field public static final j:Ljava/lang/String; = "omidActiveAdSessions"

.field private static final k:Ljava/lang/String; = "Invalid OMID impressionOwner"

.field private static final l:Ljava/lang/String; = "Invalid OMID videoEventsOwner"

.field private static final m:Ljava/lang/String; = "Missing OMID impressionOwner"

.field private static final n:Ljava/lang/String; = "Missing OMID videoEventsOwner"

.field private static final o:Ljava/lang/String; = "OMID has not been activated"

.field private static final p:Ljava/lang/String; = "Missing OMID creativeType"

.field private static final q:Ljava/lang/String; = "Missing adview id in OMID params"

.field private static final r:Ljava/lang/String; = "No adview found with the provided adViewId"

.field private static final s:Ljava/lang/String; = "OMID Session has already started"

.field private static final t:Ljava/lang/String; = "OMID Session has not started"


# instance fields
.field private final a:Lcm1;

.field private final b:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LD5;",
            ">;"
        }
    .end annotation
.end field

.field private c:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Ironsrc"

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "7"

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lcm1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/ironsource/cd;->a:Lcm1;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ironsource/cd;->c:Z

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/ironsource/cd;->b:Ljava/util/HashMap;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Version is null or empty"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Name is null or empty"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private a(Lcom/ironsource/cd$a;Lcom/ironsource/X8;)LD5;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 56
    iget-object v0, p1, Lcom/ironsource/cd$a;->f:LvH;

    iget-object v1, p1, Lcom/ironsource/cd$a;->e:LBs0;

    iget-object v2, p1, Lcom/ironsource/cd$a;->b:LHj1;

    iget-object v3, p1, Lcom/ironsource/cd$a;->c:LHj1;

    iget-boolean v4, p1, Lcom/ironsource/cd$a;->a:Z

    .line 57
    const-string v5, "CreativeType is null"

    invoke-static {v0, v5}, LSs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "ImpressionType is null"

    invoke-static {v1, v5}, LSs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "Impression owner is null"

    invoke-static {v2, v5}, LSs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    sget-object v5, LHj1;->c:LHj1;

    if-eq v2, v5, :cond_c

    sget-object v5, LvH;->b:LvH;

    const-string v6, "ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript"

    sget-object v7, LHj1;->b:LHj1;

    if-ne v0, v5, :cond_1

    if-eq v2, v7, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    sget-object v5, LBs0;->b:LBs0;

    if-ne v1, v5, :cond_3

    if-eq v2, v7, :cond_2

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 59
    :cond_3
    :goto_1
    new-instance v5, Lsc;

    .line 60
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v0, v5, Lsc;->d:Ljava/lang/Object;

    iput-object v1, v5, Lsc;->e:Ljava/lang/Object;

    iput-object v2, v5, Lsc;->b:Ljava/lang/Object;

    if-nez v3, :cond_4

    sget-object v0, LHj1;->c:LHj1;

    iput-object v0, v5, Lsc;->c:Ljava/lang/Object;

    goto :goto_2

    :cond_4
    iput-object v3, v5, Lsc;->c:Ljava/lang/Object;

    :goto_2
    iput-boolean v4, v5, Lsc;->a:Z

    .line 61
    iget-object v0, p0, Lcom/ironsource/cd;->a:Lcm1;

    .line 62
    invoke-interface {p2}, Lcom/ironsource/X8;->getPresentingView()Landroid/webkit/WebView;

    move-result-object v1

    iget-object p1, p1, Lcom/ironsource/cd$a;->d:Ljava/lang/String;

    .line 63
    const-string v2, "Partner is null"

    invoke-static {v0, v2}, LSs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "WebView is null"

    invoke-static {v1, v2}, LSs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_6

    .line 64
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0x100

    if-gt v2, v3, :cond_5

    goto :goto_3

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "CustomReferenceData is greater than 256 characters"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 65
    :cond_6
    :goto_3
    new-instance v2, LXx2;

    .line 66
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v2, LXx2;->c:Ljava/lang/Object;

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    iput-object v3, v2, LXx2;->d:Ljava/lang/Object;

    iput-object v0, v2, LXx2;->a:Ljava/lang/Object;

    iput-object v1, v2, LXx2;->b:Ljava/lang/Object;

    sget-object v0, LH5;->b:LH5;

    iput-object v0, v2, LXx2;->f:Ljava/lang/Object;

    iput-object p1, v2, LXx2;->e:Ljava/lang/Object;

    .line 67
    sget-object p1, Ls81;->f:LCU1;

    .line 68
    iget-boolean p1, p1, LCU1;->a:Z

    if-eqz p1, :cond_b

    .line 69
    new-instance p1, LXw2;

    invoke-direct {p1, v5, v2}, LXw2;-><init>(Lsc;LXx2;)V

    .line 70
    invoke-interface {p2}, Lcom/ironsource/X8;->getPresentingView()Landroid/webkit/WebView;

    move-result-object p2

    .line 71
    iget-boolean v0, p1, LXw2;->g:Z

    if-eqz v0, :cond_7

    goto :goto_5

    .line 72
    :cond_7
    iget-object v0, p1, LXw2;->d:Lkr2;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-ne v0, p2, :cond_8

    goto :goto_5

    .line 73
    :cond_8
    new-instance v0, Lkr2;

    .line 74
    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 75
    iput-object v0, p1, LXw2;->d:Lkr2;

    .line 76
    iget-object v0, p1, LXw2;->e:LI5;

    .line 77
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    .line 79
    iput-wide v1, v0, LI5;->d:J

    const/4 v1, 0x1

    iput v1, v0, LI5;->c:I

    .line 80
    sget-object v0, LPx2;->c:LPx2;

    .line 81
    iget-object v0, v0, LPx2;->a:Ljava/util/ArrayList;

    .line 82
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    if-eqz v0, :cond_a

    .line 83
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_a

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_9
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXw2;

    if-eq v1, p1, :cond_9

    .line 84
    iget-object v2, v1, LXw2;->d:Lkr2;

    .line 85
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-ne v2, p2, :cond_9

    .line 86
    iget-object v1, v1, LXw2;->d:Lkr2;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->clear()V

    goto :goto_4

    :cond_a
    :goto_5
    return-object p1

    .line 87
    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Method called before OM SDK activation"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 88
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Impression owner is none"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private a(Lorg/json/JSONObject;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 89
    iget-boolean v0, p0, Lcom/ironsource/cd;->c:Z

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    return-void

    .line 90
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "OMID Session has not started"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 91
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "OMID has not been activated"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public a()Lcom/ironsource/Ce;
    .locals 3

    .line 37
    new-instance v0, Lcom/ironsource/Ce;

    invoke-direct {v0}, Lcom/ironsource/Ce;-><init>()V

    .line 38
    sget-object v1, Lcom/ironsource/cd;->f:Ljava/lang/String;

    invoke-static {v1}, Lcom/ironsource/sdk/utils/SDKUtils;->encodeString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "omidVersion"

    invoke-virtual {v0, v2, v1}, Lcom/ironsource/Ce;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    const-string v1, "Ironsrc"

    invoke-static {v1}, Lcom/ironsource/sdk/utils/SDKUtils;->encodeString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "omidPartnerName"

    invoke-virtual {v0, v2, v1}, Lcom/ironsource/Ce;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    const-string v1, "7"

    invoke-static {v1}, Lcom/ironsource/sdk/utils/SDKUtils;->encodeString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "omidPartnerVersion"

    invoke-virtual {v0, v2, v1}, Lcom/ironsource/Ce;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    iget-object v1, p0, Lcom/ironsource/cd;->b:Ljava/util/HashMap;

    .line 42
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->toArray()[Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/ironsource/sdk/utils/SDKUtils;->encodeString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 43
    const-string v2, "omidActiveAdSessions"

    invoke-virtual {v0, v2, v1}, Lcom/ironsource/Ce;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public a(Landroid/content/Context;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ironsource/cd;->c:Z

    if-nez v0, :cond_5

    .line 2
    sget-object v0, Ls81;->f:LCU1;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    .line 3
    const-string v1, "Application Context cannot be null"

    invoke-static {p1, v1}, LSs2;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-boolean v1, v0, LCU1;->a:Z

    const/4 v2, 0x1

    if-nez v1, :cond_4

    .line 5
    iput-boolean v2, v0, LCU1;->a:Z

    .line 6
    invoke-static {}, Lwm;->c()Lwm;

    move-result-object v0

    .line 7
    iget-object v1, v0, Lwm;->c:Ljava/lang/Object;

    .line 8
    new-instance v1, LQc1;

    const/16 v3, 0xb

    .line 9
    invoke-direct {v1, v3}, LQc1;-><init>(I)V

    .line 10
    new-instance v3, Landroid/os/Handler;

    invoke-direct {v3}, Landroid/os/Handler;-><init>()V

    .line 11
    new-instance v4, LEy2;

    invoke-direct {v4, v3, p1, v1, v0}, LEy2;-><init>(Landroid/os/Handler;Landroid/content/Context;LQc1;Lwm;)V

    .line 12
    iput-object v4, v0, Lwm;->d:Ljava/lang/Object;

    .line 13
    instance-of v0, p1, Landroid/app/Application;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, Landroid/app/Application;

    sget-object v3, Lyx2;->e:Lyx2;

    invoke-virtual {v1, v3}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 14
    :cond_0
    const-string v1, "uimode"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/UiModeManager;

    sput-object v1, LKr2;->b:Landroid/app/UiModeManager;

    .line 15
    sget-object v1, LUx2;->a:Landroid/view/WindowManager;

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    sput v1, LUx2;->c:F

    const-string v1, "window"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/WindowManager;

    sput-object v1, LUx2;->a:Landroid/view/WindowManager;

    .line 17
    new-instance v1, Landroid/content/IntentFilter;

    const-string v3, "android.media.action.HDMI_AUDIO_PLUG"

    invoke-direct {v1, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    new-instance v3, Lk62;

    const/4 v4, 0x6

    .line 18
    invoke-direct {v3, v4}, Lk62;-><init>(I)V

    .line 19
    invoke-virtual {p1, v3, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 20
    sget-object v1, LEz2;->b:LEz2;

    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    iput-object v3, v1, LEz2;->a:Landroid/content/Context;

    .line 22
    sget-object v1, LQw2;->f:LQw2;

    .line 23
    iget-object v3, v1, LQw2;->d:Lyy2;

    iget-boolean v4, v1, LQw2;->c:Z

    if-nez v4, :cond_3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v0, :cond_1

    .line 24
    move-object v0, p1

    check-cast v0, Landroid/app/Application;

    invoke-virtual {v0, v3}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 25
    :cond_1
    iput-object v1, v3, Lyy2;->d:Ljava/lang/Object;

    .line 26
    iput-boolean v2, v3, Lyy2;->b:Z

    .line 27
    new-instance v0, Landroid/app/ActivityManager$RunningAppProcessInfo;

    invoke-direct {v0}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    invoke-static {v0}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 28
    iget v0, v0, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    const/16 v4, 0x64

    if-ne v0, v4, :cond_2

    move v0, v2

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    .line 29
    :goto_0
    iput-boolean v0, v3, Lyy2;->c:Z

    .line 30
    iget-boolean v0, v3, Lyy2;->c:Z

    .line 31
    iput-boolean v0, v1, LQw2;->e:Z

    iput-boolean v2, v1, LQw2;->c:Z

    .line 32
    :cond_3
    sget-object v0, LdA2;->d:LdA2;

    .line 33
    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v1, v0, LdA2;->a:Ljava/lang/ref/WeakReference;

    new-instance v0, Landroid/content/IntentFilter;

    const-string v1, "android.intent.action.SCREEN_OFF"

    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    const-string v1, "android.intent.action.SCREEN_ON"

    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    new-instance v1, Lk62;

    const/16 v3, 0x8

    .line 34
    invoke-direct {v1, v3}, Lk62;-><init>(I)V

    .line 35
    invoke-virtual {p1, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 36
    :cond_4
    iput-boolean v2, p0, Lcom/ironsource/cd;->c:Z

    :cond_5
    return-void
.end method

.method public a(Lcom/ironsource/cd$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 44
    iget-boolean v0, p0, Lcom/ironsource/cd;->c:Z

    if-eqz v0, :cond_3

    .line 45
    iget-object v0, p1, Lcom/ironsource/cd$a;->g:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    .line 46
    iget-object v0, p1, Lcom/ironsource/cd$a;->g:Ljava/lang/String;

    .line 47
    iget-object v1, p0, Lcom/ironsource/cd;->b:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    .line 48
    invoke-static {}, Lcom/ironsource/C8;->a()Lcom/ironsource/C8;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ironsource/C8;->a(Ljava/lang/String;)Lcom/ironsource/X8;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 49
    invoke-direct {p0, p1, v1}, Lcom/ironsource/cd;->a(Lcom/ironsource/cd$a;Lcom/ironsource/X8;)LD5;

    move-result-object p1

    .line 50
    invoke-virtual {p1}, LD5;->a()V

    .line 51
    iget-object v1, p0, Lcom/ironsource/cd;->b:Ljava/util/HashMap;

    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 52
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "No adview found with the provided adViewId"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 53
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "OMID Session has already started"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 54
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Missing adview id in OMID params"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 55
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "OMID has not been activated"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public b(Lorg/json/JSONObject;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    invoke-direct {p0, p1}, Lcom/ironsource/cd;->a(Lorg/json/JSONObject;)V

    const-string v0, "adViewId"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/cd;->b:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD5;

    if-eqz v0, :cond_6

    check-cast v0, LXw2;

    iget-boolean v1, v0, LXw2;->g:Z

    if-eqz v1, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v1, v0, LXw2;->d:Lkr2;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->clear()V

    iget-boolean v1, v0, LXw2;->g:Z

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, v0, LXw2;->c:Lkz2;

    iget-object v1, v1, Lkz2;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    :goto_0
    const/4 v1, 0x1

    iput-boolean v1, v0, LXw2;->g:Z

    iget-object v2, v0, LXw2;->e:LI5;

    sget-object v3, LeZ;->k:LeZ;

    invoke-virtual {v2}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v4

    iget-object v2, v2, LI5;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v5, "finishSession"

    invoke-virtual {v3, v4, v5, v2}, LeZ;->r(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v2, LPx2;->c:LPx2;

    iget-object v3, v2, LPx2;->b:Ljava/util/ArrayList;

    iget-object v4, v2, LPx2;->b:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v5, 0x0

    if-lez v3, :cond_2

    goto :goto_1

    :cond_2
    move v1, v5

    :goto_1
    iget-object v2, v2, LPx2;->a:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 v2, 0x0

    if-eqz v1, :cond_5

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {}, Lwm;->c()Lwm;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LFe2;->g:LFe2;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LFe2;->i:Landroid/os/Handler;

    if-eqz v4, :cond_4

    sget-object v6, LFe2;->k:LRZ;

    invoke-virtual {v4, v6}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    sput-object v2, LFe2;->i:Landroid/os/Handler;

    :cond_4
    iget-object v4, v3, LFe2;->a:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    sget-object v4, LFe2;->h:Landroid/os/Handler;

    new-instance v6, LK82;

    const/4 v7, 0x6

    invoke-direct {v6, v3, v7}, LK82;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v4, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    sget-object v3, Lyx2;->e:Lyx2;

    iput-boolean v5, v3, Lyy2;->b:Z

    iput-object v2, v3, Lyy2;->d:Ljava/lang/Object;

    iget-object v1, v1, Lwm;->d:Ljava/lang/Object;

    check-cast v1, LEy2;

    iget-object v3, v1, LEy2;->b:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v3

    invoke-virtual {v3, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    :cond_5
    :goto_2
    iget-object v1, v0, LXw2;->e:LI5;

    invoke-virtual {v1}, LI5;->f()V

    iput-object v2, v0, LXw2;->e:LI5;

    :goto_3
    iget-object v0, p0, Lcom/ironsource/cd;->b:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "OMID Session has not started"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public c(Lorg/json/JSONObject;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    sget-object v0, LeZ;->k:LeZ;

    invoke-direct {p0, p1}, Lcom/ironsource/cd;->a(Lorg/json/JSONObject;)V

    iget-object v1, p0, Lcom/ironsource/cd;->b:Ljava/util/HashMap;

    const-string v2, "adViewId"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD5;

    if-eqz v1, :cond_c

    check-cast v1, LXw2;

    iget-object v2, v1, LXw2;->b:Lsc;

    iget-object v3, v1, LXw2;->e:LI5;

    iget-object v4, v3, LI5;->f:Ljava/lang/Object;

    check-cast v4, LW81;

    if-nez v4, :cond_b

    iget-boolean v4, v1, LXw2;->g:Z

    const-string v5, "AdSession is finished"

    if-nez v4, :cond_a

    new-instance v4, LW81;

    const/16 v6, 0xb

    invoke-direct {v4, v6}, LW81;-><init>(I)V

    iput-object v4, v3, LI5;->f:Ljava/lang/Object;

    const-string v3, "signalLoaded"

    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result p1

    const-string v3, "Impression event is not expected from the Native AdSession"

    sget-object v4, LHj1;->b:LHj1;

    const/4 v6, 0x1

    if-eqz p1, :cond_4

    iget-boolean p1, v1, LXw2;->f:Z

    if-eqz p1, :cond_3

    iget-boolean p1, v1, LXw2;->g:Z

    if-nez p1, :cond_2

    iget-object p1, v2, Lsc;->b:Ljava/lang/Object;

    check-cast p1, LHj1;

    if-ne v4, p1, :cond_1

    iget-boolean p1, v1, LXw2;->j:Z

    if-nez p1, :cond_0

    iget-object p1, v1, LXw2;->e:LI5;

    invoke-virtual {p1}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v7

    iget-object p1, p1, LI5;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    const/4 v8, 0x0

    filled-new-array {v8, p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v8, "publishLoadedEvent"

    invoke-virtual {v0, v7, v8, p1}, LeZ;->r(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    iput-boolean v6, v1, LXw2;->j:Z

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Loaded event can only be sent once"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "AdSession is not started"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_0
    iget-boolean p1, v1, LXw2;->g:Z

    if-nez p1, :cond_9

    iget-object v2, v2, Lsc;->b:Ljava/lang/Object;

    check-cast v2, LHj1;

    if-ne v4, v2, :cond_8

    iget-boolean v2, v1, LXw2;->f:Z

    if-eqz v2, :cond_5

    if-nez p1, :cond_5

    goto :goto_1

    :cond_5
    :try_start_0
    invoke-virtual {v1}, LXw2;->a()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_1
    iget-boolean p1, v1, LXw2;->f:Z

    if-eqz p1, :cond_7

    iget-boolean p1, v1, LXw2;->g:Z

    if-nez p1, :cond_7

    iget-boolean p1, v1, LXw2;->i:Z

    if-nez p1, :cond_6

    iget-object p1, v1, LXw2;->e:LI5;

    invoke-virtual {p1}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v2

    iget-object p1, p1, LI5;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v3, "publishImpressionEvent"

    invoke-virtual {v0, v2, v3, p1}, LeZ;->r(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    iput-boolean v6, v1, LXw2;->i:Z

    goto :goto_2

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Impression event can only be sent once"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    :goto_2
    return-void

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "AdEvents already exists for AdSession"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "OMID Session has not started"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public d(Lorg/json/JSONObject;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    invoke-static {p1}, Lcom/ironsource/cd$a;->a(Lorg/json/JSONObject;)Lcom/ironsource/cd$a;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ironsource/cd;->a(Lcom/ironsource/cd$a;)V

    return-void
.end method
