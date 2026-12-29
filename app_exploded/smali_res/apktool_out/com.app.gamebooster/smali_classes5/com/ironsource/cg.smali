.class public final Lcom/ironsource/cg;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/h9$a;

.field private final b:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroid/os/Handler;

.field private final d:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LvN0;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LzN0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Landroid/os/Handler;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "handler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->a()Lcom/ironsource/X7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/X7;->d()Lcom/ironsource/h9$a;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/cg;->a:Lcom/ironsource/h9$a;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/ironsource/cg;->b:Ljava/lang/ref/WeakReference;

    iput-object p2, p0, Lcom/ironsource/cg;->c:Landroid/os/Handler;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object p1, p0, Lcom/ironsource/cg;->d:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object p1, p0, Lcom/ironsource/cg;->e:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object p1, p0, Lcom/ironsource/cg;->f:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method

.method private final a(Lcom/ironsource/kg;)V
    .locals 2

    .line 24
    invoke-virtual {p1}, Lcom/ironsource/kg;->a()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 25
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v1

    invoke-virtual {p1}, Lcom/ironsource/kg;->c()Z

    move-result p1

    invoke-virtual {v1, p1, v0}, Lcom/ironsource/mediationsdk/c;->a(ZLjava/lang/String;)V

    return-void

    .line 26
    :cond_0
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v0, "applyTestMode: adNetworkName is null"

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;)V
    .locals 2

    .line 18
    invoke-virtual {p0}, Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;->getContainer()Landroid/widget/RelativeLayout;

    move-result-object v0

    .line 19
    sget-object v1, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    invoke-virtual {v1, p0}, Lcom/ironsource/sg;->a(Landroid/content/Context;)Landroid/view/ViewGroup$LayoutParams;

    move-result-object p0

    invoke-virtual {v0, p1, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private final b()Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;
    .locals 1

    .line 10
    iget-object v0, p0, Lcom/ironsource/cg;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;

    return-object v0
.end method

.method private static final b(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;)V
    .locals 0

    .line 9
    invoke-virtual {p0}, Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;->getContainer()Landroid/widget/RelativeLayout;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/cg;->a(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;)V

    return-void
.end method

.method public static synthetic d(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/cg;->b(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 20
    invoke-direct {p0}, Lcom/ironsource/cg;->b()Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 21
    :cond_0
    iget-object v1, p0, Lcom/ironsource/cg;->d:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;

    if-eqz v1, :cond_1

    .line 22
    iget-object v2, v1, Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;->a:Lcom/ironsource/Ta;

    invoke-virtual {v2}, Lcom/ironsource/Ta;->b()V

    .line 23
    iget-object v2, p0, Lcom/ironsource/cg;->c:Landroid/os/Handler;

    new-instance v3, LZx2;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v1, v4}, LZx2;-><init>(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;I)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    :goto_0
    return-void
.end method

.method public final a(D)V
    .locals 3

    .line 14
    invoke-direct {p0}, Lcom/ironsource/cg;->b()Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 15
    :cond_0
    iget-object p2, p0, Lcom/ironsource/cg;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;

    if-eqz p2, :cond_2

    .line 16
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    .line 17
    :cond_1
    iget-object v0, p0, Lcom/ironsource/cg;->c:Landroid/os/Handler;

    new-instance v1, LZx2;

    const/4 v2, 0x1

    invoke-direct {v1, p1, p2, v2}, LZx2;-><init>(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    :goto_0
    return-void
.end method

.method public final a(Lcom/ironsource/kg;Ljava/lang/String;II)V
    .locals 2

    const-string v0, "loadAdConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "description"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/ironsource/cg;->a()V

    .line 2
    invoke-direct {p0}, Lcom/ironsource/cg;->b()Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/ironsource/cg;->a:Lcom/ironsource/h9$a;

    invoke-interface {v1, p1}, Lcom/ironsource/h9$a;->a(Lcom/ironsource/kg;)V

    .line 4
    invoke-direct {p0, p1}, Lcom/ironsource/cg;->a(Lcom/ironsource/kg;)V

    .line 5
    sget-object v1, Lcom/ironsource/ng;->a:Lcom/ironsource/ng;

    invoke-virtual {v1, p2, p3, p4}, Lcom/ironsource/ng;->b(Ljava/lang/String;II)Lcom/unity3d/mediation/LevelPlayAdSize;

    move-result-object p2

    .line 6
    const-string p3, "adSize"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    new-instance p3, LpN0;

    const/4 p4, 0x0

    invoke-direct {p3, p2, p4}, LpN0;-><init>(Lcom/unity3d/mediation/LevelPlayAdSize;Ljava/lang/Double;)V

    .line 8
    iget-object p2, p0, Lcom/ironsource/cg;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    new-instance p4, Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;

    invoke-virtual {p1}, Lcom/ironsource/kg;->b()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    const-string p1, ""

    :cond_1
    invoke-direct {p4, v0, p1, p3}, Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;-><init>(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Ljava/lang/String;LpN0;)V

    .line 10
    new-instance p1, Lcom/ironsource/dg;

    invoke-direct {p1}, Lcom/ironsource/dg;-><init>()V

    invoke-virtual {p4, p1}, Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;->setBannerListener(LqN0;)V

    .line 11
    iget-object p1, p4, Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;->a:Lcom/ironsource/Ta;

    invoke-virtual {p1}, Lcom/ironsource/Ta;->j()V

    .line 12
    invoke-virtual {p1}, Lcom/ironsource/Ta;->i()V

    .line 13
    invoke-virtual {p2, p4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method

.method public final b(Lcom/ironsource/kg;)V
    .locals 3

    const-string v0, "loadAdConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/cg;->a:Lcom/ironsource/h9$a;

    invoke-interface {v0, p1}, Lcom/ironsource/h9$a;->a(Lcom/ironsource/kg;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/ironsource/cg;->a(Lcom/ironsource/kg;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/cg;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    new-instance v1, LvN0;

    invoke-virtual {p1}, Lcom/ironsource/kg;->b()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    invoke-direct {v1, p1}, LvN0;-><init>(Ljava/lang/String;)V

    .line 5
    new-instance p1, Lcom/ironsource/hg;

    invoke-direct {p1}, Lcom/ironsource/hg;-><init>()V

    .line 6
    iget-object v2, v1, LvN0;->a:Lcom/ironsource/rb;

    invoke-virtual {v2, p1}, Lcom/ironsource/rb;->a(LwN0;)V

    .line 7
    invoke-virtual {v2}, Lcom/ironsource/rb;->d()V

    .line 8
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method

.method public final c(Lcom/ironsource/kg;)V
    .locals 3

    const-string v0, "loadAdConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/cg;->a:Lcom/ironsource/h9$a;

    invoke-interface {v0, p1}, Lcom/ironsource/h9$a;->a(Lcom/ironsource/kg;)V

    .line 5
    invoke-direct {p0, p1}, Lcom/ironsource/cg;->a(Lcom/ironsource/kg;)V

    .line 6
    iget-object v0, p0, Lcom/ironsource/cg;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    new-instance v1, LzN0;

    invoke-virtual {p1}, Lcom/ironsource/kg;->b()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    invoke-direct {v1, p1}, LzN0;-><init>(Ljava/lang/String;)V

    .line 8
    new-instance p1, Lcom/ironsource/qg;

    invoke-direct {p1}, Lcom/ironsource/qg;-><init>()V

    .line 9
    iget-object v2, v1, LzN0;->a:Lcom/ironsource/Db;

    invoke-virtual {v2, p1}, Lcom/ironsource/Db;->a(LAN0;)V

    .line 10
    invoke-virtual {v2}, Lcom/ironsource/Db;->c()V

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method

.method public final c()Z
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/cg;->e:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvN0;

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, v0, LvN0;->a:Lcom/ironsource/rb;

    invoke-virtual {v0}, Lcom/ironsource/rb;->c()Z

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final d()Z
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/cg;->f:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LzN0;

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, v0, LzN0;->a:Lcom/ironsource/Db;

    invoke-virtual {v0}, Lcom/ironsource/Db;->b()Z

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final e()V
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/cg;->b()Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/ironsource/cg;->e:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvN0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, LvN0;->a:Lcom/ironsource/rb;

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Lcom/ironsource/rb;->a(Landroid/app/Activity;Ljava/lang/String;)V

    return-void
.end method

.method public final f()V
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/cg;->b()Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/ironsource/cg;->f:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LzN0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, LzN0;->a:Lcom/ironsource/Db;

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Lcom/ironsource/Db;->a(Landroid/app/Activity;Ljava/lang/String;)V

    return-void
.end method
