.class public final Lcom/vungle/ads/internal/presenter/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/ui/view/n;
.implements Lcom/vungle/ads/internal/ui/view/o;


# static fields
.field public static final A:Ljava/util/Set;

.field public static final B:Ljava/util/Map;


# instance fields
.field public final a:Lcom/vungle/ads/internal/ui/view/j;

.field public final b:Lcom/vungle/ads/internal/model/m0;

.field public final c:Lcom/vungle/ads/internal/model/w3;

.field public final d:Lcom/vungle/ads/internal/ui/x;

.field public e:Ljava/util/concurrent/Executor;

.field public final f:Lcom/vungle/ads/internal/omsdk/e;

.field public final g:Lcom/vungle/ads/internal/platform/f;

.field public h:J

.field public i:Lcom/vungle/ads/internal/presenter/a;

.field public j:Lcom/vungle/ads/internal/embeddedbrowser/o;

.field public k:Z

.field public final l:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final m:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public n:Ljava/lang/Long;

.field public o:Ljava/lang/String;

.field public final p:Lkotlin/Lazy;

.field public final q:Lkotlin/Lazy;

.field public final r:Lkotlin/Lazy;

.field public final s:Lkotlin/Lazy;

.field public t:Lcom/vungle/ads/internal/presenter/e0;

.field public u:Lcom/vungle/ads/internal/presenter/d0;

.field public final v:Lkotlin/Lazy;

.field public final w:Lkotlin/Lazy;

.field public x:Z

.field public final y:Lkotlin/Lazy;

.field public z:J


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    const-string v0, "openAppStore"

    const-string v1, "openPrivacy"

    const-string v2, "open"

    const-string v3, "openNonMraid"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/presenter/u;->A:Ljava/util/Set;

    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_START_EVENT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    new-instance v1, Lkotlin/Pair;

    const-string v2, "checkpoint.0"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_CLICK_EVENT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    new-instance v2, Lkotlin/Pair;

    const-string v3, "clickUrl"

    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v2}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/presenter/u;->B:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Lcom/vungle/ads/internal/ui/view/j;Lcom/vungle/ads/internal/model/m0;Lcom/vungle/ads/internal/model/w3;Lcom/vungle/ads/internal/ui/x;Lcom/vungle/ads/internal/executor/j;Lcom/vungle/ads/internal/omsdk/e;Lcom/vungle/ads/internal/platform/f;)V
    .locals 1

    const-string v0, "adWidget"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "advertisement"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "placement"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "vungleWebClient"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "executor"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "omTracker"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platform"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    iput-object p3, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    iput-object p4, p0, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    iput-object p5, p0, Lcom/vungle/ads/internal/presenter/u;->e:Ljava/util/concurrent/Executor;

    iput-object p6, p0, Lcom/vungle/ads/internal/presenter/u;->f:Lcom/vungle/ads/internal/omsdk/e;

    iput-object p7, p0, Lcom/vungle/ads/internal/presenter/u;->g:Lcom/vungle/ads/internal/platform/f;

    sget-object p2, Lcom/vungle/ads/internal/embeddedbrowser/o;->a:Lcom/vungle/ads/internal/embeddedbrowser/o;

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/u;->j:Lcom/vungle/ads/internal/embeddedbrowser/o;

    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p3, 0x0

    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/u;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/u;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    const-string p3, "adWidget.context"

    invoke-static {p2, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p4, LOM0;->a:LOM0;

    new-instance p5, Lcom/vungle/ads/internal/presenter/q;

    invoke-direct {p5, p2}, Lcom/vungle/ads/internal/presenter/q;-><init>(Landroid/content/Context;)V

    invoke-static {p4, p5}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/u;->p:Lkotlin/Lazy;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p5, Lcom/vungle/ads/internal/presenter/r;

    invoke-direct {p5, p2}, Lcom/vungle/ads/internal/presenter/r;-><init>(Landroid/content/Context;)V

    invoke-static {p4, p5}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/u;->q:Lkotlin/Lazy;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p5, Lcom/vungle/ads/internal/presenter/s;

    invoke-direct {p5, p2}, Lcom/vungle/ads/internal/presenter/s;-><init>(Landroid/content/Context;)V

    invoke-static {p4, p5}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/u;->r:Lkotlin/Lazy;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Lcom/vungle/ads/internal/presenter/t;

    invoke-direct {p2, p1}, Lcom/vungle/ads/internal/presenter/t;-><init>(Landroid/content/Context;)V

    invoke-static {p4, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->s:Lkotlin/Lazy;

    sget-object p1, Lcom/vungle/ads/internal/presenter/p;->a:Lcom/vungle/ads/internal/presenter/p;

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->v:Lkotlin/Lazy;

    new-instance p1, Lcom/vungle/ads/internal/presenter/m;

    invoke-direct {p1, p0}, Lcom/vungle/ads/internal/presenter/m;-><init>(Lcom/vungle/ads/internal/presenter/u;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->w:Lkotlin/Lazy;

    new-instance p1, Lcom/vungle/ads/internal/presenter/e;

    invoke-direct {p1, p0}, Lcom/vungle/ads/internal/presenter/e;-><init>(Lcom/vungle/ads/internal/presenter/u;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->y:Lkotlin/Lazy;

    return-void
.end method

.method public static final synthetic a(Lcom/vungle/ads/internal/presenter/u;)Lcom/vungle/ads/internal/ui/view/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    return-object p0
.end method

.method public static final synthetic b(Lcom/vungle/ads/internal/presenter/u;)Lcom/vungle/ads/internal/model/m0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    return-object p0
.end method

.method public static final c(Lcom/vungle/ads/internal/presenter/u;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->j()V

    return-void
.end method

.method public static final d(Lcom/vungle/ads/internal/presenter/u;)V
    .locals 10

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v6

    .line 3
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->e()Ljava/lang/String;

    move-result-object v5

    .line 4
    iget-object v4, p0, Lcom/vungle/ads/internal/presenter/u;->n:Ljava/lang/Long;

    .line 5
    iget-object v7, p0, Lcom/vungle/ads/internal/presenter/u;->o:Ljava/lang/String;

    .line 6
    new-instance v1, Lcom/vungle/ads/internal/model/u1;

    const/4 v8, 0x0

    const/16 v9, 0x87

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v1 .. v9}, Lcom/vungle/ads/internal/model/u1;-><init>(Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/model/h1;I)V

    .line 7
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->p:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/network/VungleApiClient;

    .line 8
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/network/VungleApiClient;->a(Lcom/vungle/ads/internal/model/u1;)Lcom/vungle/ads/internal/network/m;

    move-result-object v0

    if-nez v0, :cond_0

    .line 9
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "MRAIDPresenter"

    const-string v1, "Invalid ri call."

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    new-instance v0, Lcom/vungle/ads/NetworkUnreachable;

    .line 11
    const-string v1, "Error RI API for placement: "

    invoke-static {v1}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 12
    iget-object v2, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/vungle/ads/NetworkUnreachable;-><init>(Ljava/lang/String;)V

    .line 13
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object p0

    invoke-virtual {p0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    return-void

    .line 14
    :cond_0
    new-instance v1, Lcom/vungle/ads/internal/presenter/k;

    invoke-direct {v1, p0}, Lcom/vungle/ads/internal/presenter/k;-><init>(Lcom/vungle/ads/internal/presenter/u;)V

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/network/m;->a(Lcom/vungle/ads/internal/network/a;)V

    return-void
.end method

.method public static final e(Lcom/vungle/ads/internal/presenter/u;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/vungle/ads/internal/presenter/u;->x:Z

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 23
    invoke-static {}, Lcom/vungle/ads/internal/util/a0;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 24
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->e:Ljava/util/concurrent/Executor;

    new-instance v1, LNA2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LNA2;-><init>(Lcom/vungle/ads/internal/presenter/u;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->j()V

    .line 26
    :goto_0
    new-instance v0, Lcom/vungle/ads/internal/presenter/f;

    invoke-direct {v0, p0}, Lcom/vungle/ads/internal/presenter/f;-><init>(Lcom/vungle/ads/internal/presenter/u;)V

    invoke-static {v0}, Lcom/vungle/ads/internal/util/a0;->a(Lte0;)V

    return-void
.end method

.method public final a(I)V
    .locals 5

    .line 5
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "MRAIDPresenter"

    const-string v1, "detach()"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_1

    move p1, v2

    goto :goto_1

    :cond_1
    move p1, v1

    .line 6
    :goto_1
    iget-object v3, p0, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    const/4 v4, 0x0

    .line 7
    iput-object v4, v3, Lcom/vungle/ads/internal/ui/x;->q:Lcom/vungle/ads/internal/omsdk/f;

    .line 8
    iput-object v4, v3, Lcom/vungle/ads/internal/ui/x;->o:Lcom/vungle/ads/internal/ui/view/n;

    if-nez v0, :cond_2

    if-eqz p1, :cond_2

    .line 9
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result p1

    if-nez p1, :cond_2

    .line 10
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->b()V

    .line 11
    :cond_2
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->f:Lcom/vungle/ads/internal/omsdk/e;

    .line 12
    iget-boolean v0, p1, Lcom/vungle/ads/internal/omsdk/e;->b:Z

    if-eqz v0, :cond_3

    .line 13
    iget-object v0, p1, Lcom/vungle/ads/internal/omsdk/e;->c:Lcom/iab/omid/library/vungle/adsession/AdSession;

    if-eqz v0, :cond_3

    .line 14
    invoke-virtual {v0}, Lcom/iab/omid/library/vungle/adsession/AdSession;->finish()V

    .line 15
    sget-wide v2, Lcom/vungle/ads/internal/omsdk/e;->d:J

    goto :goto_2

    :cond_3
    const-wide/16 v2, 0x0

    .line 16
    :goto_2
    iput-boolean v1, p1, Lcom/vungle/ads/internal/omsdk/e;->b:Z

    .line 17
    iput-object v4, p1, Lcom/vungle/ads/internal/omsdk/e;->c:Lcom/iab/omid/library/vungle/adsession/AdSession;

    .line 18
    iget-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {p1, v2, v3}, Lcom/vungle/ads/internal/ui/view/j;->a(J)V

    return-void
.end method

.method public final a(Landroid/view/MotionEvent;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 19
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "MRAIDPresenter"

    const-string v1, "user interaction"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/vungle/ads/internal/presenter/u;->h:J

    .line 21
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->y:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/r0;

    .line 22
    invoke-virtual {v0, p1}, Lcom/vungle/ads/internal/r0;->a(Landroid/view/MotionEvent;)V

    :cond_0
    return-void
.end method

.method public final a(Lcom/vungle/ads/VungleError;ZLjava/lang/String;)V
    .locals 2

    .line 292
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    .line 293
    const-string v0, "handleWebViewException: "

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 294
    invoke-virtual {p1}, Lcom/vungle/ads/VungleError;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", fatal: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", errorMsg: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    .line 295
    const-string v0, "MRAIDPresenter"

    invoke-static {v0, p3}, Lcom/vungle/ads/internal/util/v;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 296
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object p3

    invoke-virtual {p1, p3}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object p3

    invoke-virtual {p3}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    if-eqz p2, :cond_1

    .line 297
    iget-object p2, p0, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz p2, :cond_0

    iget-object p3, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    .line 298
    iget-object p3, p3, Lcom/vungle/ads/internal/model/w3;->a:Ljava/lang/String;

    .line 299
    invoke-virtual {p2, p1, p3}, Lcom/vungle/ads/internal/presenter/a;->a(Lcom/vungle/ads/VungleError;Ljava/lang/String;)V

    .line 300
    :cond_0
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->a()V

    :cond_1
    return-void
.end method

.method public final a(Lcom/vungle/ads/internal/presenter/a;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    return-void
.end method

.method public final a(Lcom/vungle/ads/internal/presenter/e0;)V
    .locals 0

    .line 3
    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->t:Lcom/vungle/ads/internal/presenter/e0;

    return-void
.end method

.method public final a(Lcom/vungle/ads/internal/ui/k;)V
    .locals 0

    .line 4
    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/u;->u:Lcom/vungle/ads/internal/presenter/d0;

    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 3

    .line 27
    sget-object v0, Lcom/vungle/ads/internal/util/a0;->a:Landroid/os/Handler;

    new-instance v0, Lcom/vungle/ads/internal/presenter/n;

    invoke-direct {v0, p0}, Lcom/vungle/ads/internal/presenter/n;-><init>(Lcom/vungle/ads/internal/presenter/u;)V

    invoke-static {v0}, Lcom/vungle/ads/internal/util/a0;->a(Lte0;)V

    .line 28
    new-instance v0, Lcom/vungle/ads/internal/m2;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->INLINE_INSTALL_STATUS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v0, v1}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    const-wide/16 v1, 0x2

    .line 29
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 30
    iput-object v1, v0, Lcom/vungle/ads/internal/m2;->c:Ljava/lang/Long;

    .line 31
    sget-object v1, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    invoke-virtual {v1, v0, v2, p1}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 32
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->INLINE_INSTALL_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    .line 33
    invoke-virtual {v1, v0, p1, v2}, Lcom/vungle/ads/internal/AnalyticsClient;->c(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;Lcom/vungle/ads/internal/util/u;)V

    return-void
.end method

.method public final a(Ljava/lang/String;LfC0;)V
    .locals 26

    move-object/from16 v8, p0

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    const-class v2, Ljava/lang/String;

    const-string v3, "command"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "arguments"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v3

    const-string v4, "adClick"

    const/16 v5, 0x29

    const/4 v6, 0x6

    const-string v7, "MRAIDPresenter"

    const-string v9, "adLeftApplication"

    const/4 v10, 0x4

    const-string v11, "event"

    const-string v12, "url"

    const-string v14, "adWidget.context"

    const/4 v15, 0x1

    move-object/from16 v17, v14

    const-string v13, "open"

    const/4 v14, 0x0

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_18

    :sswitch_0
    const-string v1, "useCustomClose"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_39

    goto/16 :goto_18

    :sswitch_1
    const-string v1, "getAvailableDiskSpace"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_18

    .line 35
    :cond_0
    :try_start_0
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    move-result-object v1

    .line 37
    iget-object v2, v8, Lcom/vungle/ads/internal/presenter/u;->q:Lkotlin/Lazy;

    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/vungle/ads/internal/util/PathProvider;

    .line 38
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v1

    const-string v3, "dir.path"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lcom/vungle/ads/internal/util/PathProvider;->a(Ljava/lang/String;)J

    move-result-wide v1

    .line 39
    invoke-static {v0}, Lcom/vungle/ads/internal/util/b0;->a(Landroid/content/Context;)J

    move-result-wide v3

    .line 40
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/vungle/ads/internal/ui/x;->a(JJ)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 41
    sget-boolean v1, Lcom/vungle/ads/internal/util/w;->a:Z

    .line 42
    const-string v1, "Failed to get available disk space: "

    invoke-static {v1}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 43
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lcom/vungle/ads/internal/util/v;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_17

    .line 44
    :sswitch_2
    const-string v2, "updateSignals"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    goto/16 :goto_18

    .line 45
    :cond_1
    const-string v0, "signals"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_39

    .line 46
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_17

    .line 47
    :cond_2
    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->r:Lkotlin/Lazy;

    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/vungle/ads/internal/signals/j;

    .line 48
    invoke-virtual {v1, v0}, Lcom/vungle/ads/internal/signals/j;->b(Ljava/lang/String;)V

    return-void

    .line 49
    :sswitch_3
    const-string v2, "setOrientationProperties"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    goto/16 :goto_18

    .line 50
    :cond_3
    const-string v0, "forceOrientation"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_39

    .line 51
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_17

    .line 52
    :cond_4
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    const-string v2, "ENGLISH"

    const-string v3, "this as java.lang.String).toLowerCase(locale)"

    .line 53
    invoke-static {v1, v2, v0, v1, v3}, LxM;->i(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 54
    const-string v1, "landscape"

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 56
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {v0, v6}, Lcom/vungle/ads/internal/ui/view/j;->setOrientation(I)V

    return-void

    .line 57
    :cond_5
    const-string v1, "portrait"

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_39

    .line 59
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    const/4 v1, 0x7

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/ui/view/j;->setOrientation(I)V

    return-void

    .line 60
    :sswitch_4
    const-string v2, "error"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    goto/16 :goto_18

    .line 61
    :cond_6
    const-string v0, "code"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    .line 62
    const-string v2, "fatal"

    invoke-static {v2, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v2

    .line 63
    invoke-static {v2}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v2

    .line 64
    const-string v3, "errorMessage"

    invoke-static {v3, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v1

    if-eqz v2, :cond_7

    .line 65
    sget-object v3, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_CLOSED_TEMPLATE_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    goto :goto_0

    .line 66
    :cond_7
    sget-object v3, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->MRAID_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 67
    :goto_0
    const-string v4, " : "

    .line 68
    invoke-static {v0, v4, v1}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 69
    new-instance v1, Lcom/vungle/ads/MraidTemplateError;

    invoke-direct {v1, v3, v0}, Lcom/vungle/ads/MraidTemplateError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 70
    sget-object v3, Lcom/vungle/ads/internal/util/a0;->a:Landroid/os/Handler;

    new-instance v3, Lcom/vungle/ads/internal/presenter/h;

    invoke-direct {v3, v8, v1, v2, v0}, Lcom/vungle/ads/internal/presenter/h;-><init>(Lcom/vungle/ads/internal/presenter/u;Lcom/vungle/ads/MraidTemplateError;ZLjava/lang/String;)V

    invoke-static {v3}, Lcom/vungle/ads/internal/util/a0;->a(Lte0;)V

    return-void

    .line 71
    :sswitch_5
    const-string v1, "close"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_18

    .line 72
    :cond_8
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->a()V

    return-void

    .line 73
    :sswitch_6
    const-string v2, "tpat"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto/16 :goto_18

    .line 74
    :cond_9
    invoke-static {v11, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_10

    .line 75
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_3

    .line 76
    :cond_a
    sget-object v1, Lcom/vungle/ads/internal/presenter/u;->B:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    if-eqz v1, :cond_b

    .line 77
    sget-object v2, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    new-instance v3, Lcom/vungle/ads/internal/m2;

    invoke-direct {v3, v1}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-static {v2, v3, v1, v10}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;I)V

    .line 78
    :cond_b
    const-string v1, "checkpoint.0"

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    .line 79
    iget-object v2, v8, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    .line 80
    iget-object v3, v8, Lcom/vungle/ads/internal/presenter/u;->g:Lcom/vungle/ads/internal/platform/f;

    check-cast v3, Lcom/vungle/ads/internal/platform/c;

    invoke-virtual {v3}, Lcom/vungle/ads/internal/platform/c;->e()Ljava/lang/String;

    move-result-object v3

    .line 81
    iget-object v4, v8, Lcom/vungle/ads/internal/presenter/u;->g:Lcom/vungle/ads/internal/platform/f;

    check-cast v4, Lcom/vungle/ads/internal/platform/c;

    invoke-virtual {v4}, Lcom/vungle/ads/internal/platform/c;->k()F

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v4

    .line 82
    invoke-virtual {v2, v0, v3, v4}, Lcom/vungle/ads/internal/model/m0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    goto :goto_1

    .line 83
    :cond_c
    const-string v2, "video.length"

    .line 84
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 85
    iget-object v2, v8, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    .line 86
    iget-wide v3, v8, Lcom/vungle/ads/internal/presenter/u;->z:J

    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v3

    .line 87
    invoke-static {v2, v0, v3, v10}, Lcom/vungle/ads/internal/model/m0;->a(Lcom/vungle/ads/internal/model/m0;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;

    move-result-object v2

    goto :goto_1

    .line 88
    :cond_d
    iget-object v2, v8, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-static {v2, v0, v14, v6}, Lcom/vungle/ads/internal/model/m0;->a(Lcom/vungle/ads/internal/model/m0;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;

    move-result-object v2

    :goto_1
    if-eqz v2, :cond_e

    .line 89
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 90
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->d()Lcom/vungle/ads/internal/network/r;

    move-result-object v4

    .line 91
    new-instance v5, Lcom/vungle/ads/internal/network/p;

    invoke-direct {v5, v3}, Lcom/vungle/ads/internal/network/p;-><init>(Ljava/lang/String;)V

    .line 92
    invoke-virtual {v5, v0}, Lcom/vungle/ads/internal/network/p;->b(Ljava/lang/String;)Lcom/vungle/ads/internal/network/p;

    move-result-object v3

    .line 93
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v5

    invoke-virtual {v3, v5}, Lcom/vungle/ads/internal/network/p;->a(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/internal/network/p;

    move-result-object v3

    .line 94
    invoke-virtual {v3}, Lcom/vungle/ads/internal/network/p;->a()Lcom/vungle/ads/internal/network/q;

    move-result-object v3

    .line 95
    invoke-static {v4, v3}, Lcom/vungle/ads/internal/network/r;->a(Lcom/vungle/ads/internal/network/r;Lcom/vungle/ads/internal/network/q;)V

    goto :goto_2

    .line 96
    :cond_e
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_39

    .line 97
    iget-boolean v0, v8, Lcom/vungle/ads/internal/presenter/u;->k:Z

    if-nez v0, :cond_39

    .line 98
    iput-boolean v15, v8, Lcom/vungle/ads/internal/presenter/u;->k:Z

    .line 99
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_f

    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v1

    const-string v2, "adViewed"

    invoke-virtual {v0, v2, v14, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    :cond_f
    sget-object v0, Lcom/vungle/ads/internal/util/a0;->a:Landroid/os/Handler;

    new-instance v0, Lcom/vungle/ads/internal/presenter/l;

    invoke-direct {v0, v8}, Lcom/vungle/ads/internal/presenter/l;-><init>(Lcom/vungle/ads/internal/presenter/u;)V

    invoke-static {v0}, Lcom/vungle/ads/internal/util/a0;->a(Lte0;)V

    return-void

    .line 101
    :cond_10
    :goto_3
    new-instance v0, Lcom/vungle/ads/TpatError;

    .line 102
    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMPTY_TPAT_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 103
    const-string v2, "Empty tpat key"

    invoke-direct {v0, v1, v2}, Lcom/vungle/ads/TpatError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 104
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    return-void

    .line 105
    :sswitch_7
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    goto/16 :goto_18

    :sswitch_8
    const-string v1, "useCustomPrivacy"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_39

    goto/16 :goto_18

    :sswitch_9
    const-string v2, "openNonMraid"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    goto/16 :goto_18

    .line 106
    :cond_11
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->c()Lcom/vungle/ads/internal/model/i;

    move-result-object v0

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/i;->a()Ljava/lang/String;

    move-result-object v0

    move-object v2, v0

    goto :goto_4

    :cond_12
    move-object v2, v14

    .line 107
    :goto_4
    invoke-static {v12, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    .line 108
    invoke-static {v0}, Lcom/vungle/ads/internal/util/p;->a(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_15

    .line 109
    new-instance v3, Lcom/vungle/ads/InvalidCTAUrl;

    .line 110
    iget-object v6, v8, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    .line 111
    invoke-virtual {v6}, Lcom/vungle/ads/internal/model/m0;->k()Lcom/vungle/ads/internal/model/i;

    move-result-object v6

    if-eqz v6, :cond_13

    .line 112
    iget-object v6, v6, Lcom/vungle/ads/internal/model/i;->D:Ljava/util/List;

    goto :goto_5

    :cond_13
    move-object v6, v14

    :goto_5
    if-eqz v6, :cond_14

    .line 113
    const-string v5, "Invalid CTA Url"

    goto :goto_6

    :cond_14
    const-string v6, "Invalid CTA Url ("

    .line 114
    invoke-static {v5, v6, v0}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 115
    :goto_6
    invoke-direct {v3, v5}, Lcom/vungle/ads/InvalidCTAUrl;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v5

    invoke-virtual {v3, v5}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v3

    .line 116
    invoke-virtual {v3}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    .line 117
    :cond_15
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->k()Z

    move-result v3

    if-eqz v3, :cond_18

    const-wide/16 v5, 0x0

    .line 118
    iput-wide v5, v8, Lcom/vungle/ads/internal/presenter/u;->h:J

    .line 119
    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    .line 120
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/m0;->k()Lcom/vungle/ads/internal/model/i;

    move-result-object v1

    if-eqz v1, :cond_16

    .line 121
    iget-object v1, v1, Lcom/vungle/ads/internal/model/i;->D:Ljava/util/List;

    goto :goto_7

    :cond_16
    move-object v1, v14

    :goto_7
    if-eqz v1, :cond_17

    goto :goto_8

    :cond_17
    move-object v14, v0

    .line 122
    :goto_8
    invoke-virtual {v8, v13, v14, v15}, Lcom/vungle/ads/internal/presenter/u;->a(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void

    :cond_18
    const-wide/16 v5, 0x0

    .line 123
    iput-wide v5, v8, Lcom/vungle/ads/internal/presenter/u;->h:J

    .line 124
    iget-object v3, v8, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v3}, Lcom/vungle/ads/internal/model/m0;->c()Lcom/vungle/ads/internal/model/i;

    move-result-object v3

    if-eqz v3, :cond_19

    invoke-virtual {v3}, Lcom/vungle/ads/internal/model/i;->b()Ljava/util/List;

    move-result-object v14

    .line 125
    :cond_19
    const-string v3, "index"

    invoke-static {v3, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v1

    .line 126
    invoke-static {v1, v14}, Lcom/vungle/ads/internal/embeddedbrowser/e0;->a(Ljava/lang/String;Ljava/util/List;)Lcom/vungle/ads/internal/embeddedbrowser/d0;

    move-result-object v3

    .line 127
    sget-object v1, Lcom/vungle/ads/internal/embeddedbrowser/c0;->a:Lcom/vungle/ads/internal/embeddedbrowser/c0;

    invoke-static {v3, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    .line 128
    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    move-object/from16 v6, v17

    invoke-static {v1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    sget-object v4, Lcom/vungle/ads/internal/embeddedbrowser/f0;->b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    .line 130
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v5

    .line 131
    new-instance v6, Lcom/vungle/ads/internal/presenter/g;

    invoke-direct {v6, v8, v2}, Lcom/vungle/ads/internal/presenter/g;-><init>(Lcom/vungle/ads/internal/presenter/u;Ljava/lang/String;)V

    .line 132
    iget-object v7, v8, Lcom/vungle/ads/internal/presenter/u;->j:Lcom/vungle/ads/internal/embeddedbrowser/o;

    .line 133
    new-instance v9, Lcom/vungle/ads/internal/presenter/i;

    invoke-direct {v9, v8}, Lcom/vungle/ads/internal/presenter/i;-><init>(Lcom/vungle/ads/internal/presenter/u;)V

    new-instance v10, Lcom/vungle/ads/internal/presenter/j;

    invoke-direct {v10, v8}, Lcom/vungle/ads/internal/presenter/j;-><init>(Lcom/vungle/ads/internal/presenter/u;)V

    move-object/from16 v25, v1

    move-object v1, v0

    move-object/from16 v0, v25

    invoke-static/range {v0 .. v10}, Lcom/vungle/ads/internal/embeddedbrowser/h;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/d0;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;Lcom/vungle/ads/internal/embeddedbrowser/o;Ljava/lang/Object;Lte0;Lte0;)V

    return-void

    :cond_1a
    move-object v1, v0

    move-object/from16 v6, v17

    .line 134
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v21

    .line 135
    new-instance v3, Lcom/vungle/ads/internal/presenter/g;

    invoke-direct {v3, v8, v2}, Lcom/vungle/ads/internal/presenter/g;-><init>(Lcom/vungle/ads/internal/presenter/u;Ljava/lang/String;)V

    const/16 v23, 0x0

    const/16 v24, 0x20

    move-object/from16 v20, v0

    move-object/from16 v19, v1

    move-object/from16 v18, v2

    move-object/from16 v22, v3

    .line 136
    invoke-static/range {v18 .. v24}, Lcom/vungle/ads/internal/util/n;->a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;ZI)Z

    move-result v0

    .line 137
    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v1, :cond_1b

    iget-object v2, v8, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v13, v4, v2}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1b
    if-eqz v0, :cond_39

    .line 138
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_39

    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v13, v9, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :sswitch_a
    move-object/from16 v6, v17

    .line 139
    const-string v2, "openPrivacy"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1c

    goto/16 :goto_18

    .line 140
    :cond_1c
    invoke-static {v12, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    .line 141
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->k()Z

    move-result v1

    if-eqz v1, :cond_1d

    const-wide/16 v3, 0x0

    .line 142
    iput-wide v3, v8, Lcom/vungle/ads/internal/presenter/u;->h:J

    .line 143
    invoke-virtual {v8, v2, v0, v15}, Lcom/vungle/ads/internal/presenter/u;->a(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void

    :cond_1d
    const-wide/16 v3, 0x0

    if-eqz v0, :cond_1e

    .line 144
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_1f

    :cond_1e
    move-object v1, v0

    goto :goto_9

    :cond_1f
    invoke-static {v0}, Lcom/vungle/ads/internal/util/p;->a(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_20

    move-object v1, v0

    move-wide v5, v3

    goto :goto_a

    .line 145
    :cond_20
    iput-wide v3, v8, Lcom/vungle/ads/internal/presenter/u;->h:J

    .line 146
    sget-object v1, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 147
    new-instance v2, Lcom/vungle/ads/internal/m2;

    sget-object v3, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->PRIVACY_URL_OPENED:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v2, v3}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    .line 148
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v3

    .line 149
    invoke-static {v1, v2, v3, v10}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;I)V

    .line 150
    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v21

    const/16 v23, 0x0

    const/16 v24, 0x30

    const/16 v18, 0x0

    const/16 v22, 0x0

    move-object/from16 v19, v0

    move-object/from16 v20, v1

    invoke-static/range {v18 .. v24}, Lcom/vungle/ads/internal/util/n;->a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;ZI)Z

    move-result v0

    move-object/from16 v1, v19

    if-eqz v0, :cond_21

    .line 151
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_39

    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v13, v9, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 152
    :cond_21
    new-instance v0, Lcom/vungle/ads/PrivacyUrlError;

    .line 153
    const-string v2, "Failed to launch privacy url: "

    invoke-static {v2, v1}, Lcom/iab/omid/library/vungle/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 154
    invoke-direct {v0, v1}, Lcom/vungle/ads/PrivacyUrlError;-><init>(Ljava/lang/String;)V

    .line 155
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    return-void

    :goto_9
    const-wide/16 v5, 0x0

    .line 156
    :goto_a
    iput-wide v5, v8, Lcom/vungle/ads/internal/presenter/u;->h:J

    .line 157
    new-instance v0, Lcom/vungle/ads/PrivacyUrlError;

    .line 158
    const-string v2, "Invalid privacy url: "

    invoke-static {v2}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    if-nez v1, :cond_22

    .line 159
    const-string v1, "nonePrivacyUrl"

    :cond_22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/vungle/ads/PrivacyUrlError;-><init>(Ljava/lang/String;)V

    .line 160
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    return-void

    .line 161
    :sswitch_b
    const-string v3, "pingUrl"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_23

    goto/16 :goto_18

    .line 162
    :cond_23
    const-string v0, "requestType"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_24

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v4, "this as java.lang.String).toUpperCase(Locale.ROOT)"

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_b

    :cond_24
    move-object v0, v14

    .line 163
    :goto_b
    const-string v4, "POST"

    const-string v5, "GET"

    filled-new-array {v5, v4}, [Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-static {v4, v0}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_25

    .line 164
    new-instance v1, Lcom/vungle/ads/TpatError;

    .line 165
    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->TPAT_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 166
    const-string v3, "Invalid request type: "

    const-string v4, ". Only \'GET\' and \'POST\' are supported"

    .line 167
    invoke-static {v3, v0, v4}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 168
    invoke-direct {v1, v2, v0}, Lcom/vungle/ads/TpatError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 169
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    return-void

    .line 170
    :cond_25
    invoke-static {v12, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v4

    .line 171
    const-string v6, "requestData"

    invoke-static {v6, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v6

    .line 172
    const-string v7, "retry"

    invoke-static {v7, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v7

    .line 173
    const-string v9, "headers"

    invoke-static {v9, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_26

    .line 174
    :try_start_1
    sget-object v9, LtB0;->d:LsB0;

    .line 175
    iget-object v10, v9, LtB0;->b:Lyj1;

    .line 176
    sget-object v11, LGF0;->c:LGF0;

    invoke-static {v2}, LIF1;->d(Ljava/lang/Class;)LzF0;

    move-result-object v11

    invoke-static {v11}, Lgw2;->I(LzF0;)LGF0;

    move-result-object v11

    invoke-static {v2}, LIF1;->d(Ljava/lang/Class;)LzF0;

    move-result-object v2

    invoke-static {v2}, Lgw2;->I(LzF0;)LGF0;

    move-result-object v2

    invoke-static {v11, v2}, LIF1;->c(LGF0;LGF0;)LzF0;

    move-result-object v2

    invoke-static {v10, v2}, LpY0;->F(Lyj1;LzF0;)LyF0;

    move-result-object v2

    .line 177
    invoke-virtual {v9, v2, v1}, LtB0;->b(LyF0;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Ljava/util/Map;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_c

    .line 178
    :catch_1
    new-instance v0, Lcom/vungle/ads/TpatError;

    .line 179
    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->TPAT_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 180
    const-string v3, "Failed to decode header: "

    invoke-static {v3, v1}, Lcom/iab/omid/library/vungle/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 181
    invoke-direct {v0, v2, v1}, Lcom/vungle/ads/TpatError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 182
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    goto/16 :goto_17

    .line 183
    :cond_26
    :goto_c
    invoke-static {v4}, Lcom/vungle/ads/internal/util/b0;->a(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_27

    .line 184
    new-instance v0, Lcom/vungle/ads/TpatError;

    .line 185
    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMPTY_TPAT_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 186
    const-string v2, "URL is missing in params from a template for generic tpat"

    invoke-direct {v0, v1, v2}, Lcom/vungle/ads/TpatError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 187
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    return-void

    :cond_27
    if-eqz v4, :cond_39

    .line 188
    new-instance v1, Lcom/vungle/ads/internal/network/p;

    invoke-direct {v1, v4}, Lcom/vungle/ads/internal/network/p;-><init>(Ljava/lang/String;)V

    .line 189
    invoke-virtual {v1, v14}, Lcom/vungle/ads/internal/network/p;->a(Ljava/util/Map;)Lcom/vungle/ads/internal/network/p;

    move-result-object v1

    .line 190
    invoke-virtual {v1, v6}, Lcom/vungle/ads/internal/network/p;->a(Ljava/lang/String;)Lcom/vungle/ads/internal/network/p;

    move-result-object v1

    .line 191
    invoke-virtual {v1, v7}, Lcom/vungle/ads/internal/network/p;->a(Z)Lcom/vungle/ads/internal/network/p;

    move-result-object v1

    .line 192
    invoke-virtual {v1, v3}, Lcom/vungle/ads/internal/network/p;->b(Ljava/lang/String;)Lcom/vungle/ads/internal/network/p;

    move-result-object v1

    .line 193
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/vungle/ads/internal/network/p;->a(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/internal/network/p;

    move-result-object v1

    .line 194
    invoke-static {v0, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_28

    invoke-virtual {v1}, Lcom/vungle/ads/internal/network/p;->b()V

    goto :goto_d

    :cond_28
    invoke-virtual {v1}, Lcom/vungle/ads/internal/network/p;->c()V

    .line 195
    :goto_d
    invoke-virtual {v1}, Lcom/vungle/ads/internal/network/p;->a()Lcom/vungle/ads/internal/network/q;

    move-result-object v0

    .line 196
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->d()Lcom/vungle/ads/internal/network/r;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/vungle/ads/internal/network/r;->a(Lcom/vungle/ads/internal/network/r;Lcom/vungle/ads/internal/network/q;)V

    return-void

    :sswitch_c
    move-object/from16 v6, v17

    .line 197
    const-string v2, "openAppStore"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_29

    goto/16 :goto_18

    .line 198
    :cond_29
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->c()Lcom/vungle/ads/internal/model/i;

    move-result-object v0

    if-eqz v0, :cond_2a

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/i;->a()Ljava/lang/String;

    move-result-object v0

    goto :goto_e

    :cond_2a
    move-object v0, v14

    .line 199
    :goto_e
    invoke-static {v12, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v1

    .line 200
    invoke-static {v1}, Lcom/vungle/ads/internal/util/p;->a(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2b

    .line 201
    new-instance v2, Lcom/vungle/ads/InvalidCTAUrl;

    const-string v3, "Invalid InlineInstall Url ("

    .line 202
    invoke-static {v5, v3, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 203
    invoke-direct {v2, v3}, Lcom/vungle/ads/InvalidCTAUrl;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v2

    .line 204
    invoke-virtual {v2}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    .line 205
    :cond_2b
    iget-object v2, v8, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v21

    .line 206
    new-instance v3, Lcom/vungle/ads/internal/presenter/g;

    invoke-direct {v3, v8, v0}, Lcom/vungle/ads/internal/presenter/g;-><init>(Lcom/vungle/ads/internal/presenter/u;Ljava/lang/String;)V

    const/16 v23, 0x0

    const/16 v24, 0x20

    const/16 v19, 0x0

    move-object/from16 v18, v0

    move-object/from16 v20, v2

    move-object/from16 v22, v3

    .line 207
    invoke-static/range {v18 .. v24}, Lcom/vungle/ads/internal/util/n;->a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;ZI)Z

    move-result v0

    if-nez v0, :cond_31

    const-string v0, "url: "

    if-eqz v1, :cond_30

    .line 208
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_2c

    goto/16 :goto_11

    .line 209
    :cond_2c
    iget-object v2, v8, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v1}, Lcom/vungle/ads/internal/presenter/d;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v2

    .line 210
    iget-object v3, v8, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3, v2}, Lcom/vungle/ads/internal/presenter/d;->a(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v3

    if-nez v3, :cond_2d

    .line 211
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", message: play store not installed"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Lcom/vungle/ads/internal/presenter/u;->a(Ljava/lang/String;)V

    :goto_f
    const/16 v16, 0x0

    goto :goto_12

    .line 212
    :cond_2d
    iget-object v3, v8, Lcom/vungle/ads/internal/presenter/u;->u:Lcom/vungle/ads/internal/presenter/d0;

    if-eqz v3, :cond_2e

    check-cast v3, Lcom/vungle/ads/internal/ui/k;

    invoke-virtual {v3, v2}, Lcom/vungle/ads/internal/ui/k;->a(Landroid/content/Intent;)Lkotlin/Pair;

    move-result-object v2

    goto :goto_10

    :cond_2e
    new-instance v2, Lkotlin/Pair;

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v2, v3, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 213
    :goto_10
    iget-object v3, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 214
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    .line 215
    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 216
    check-cast v2, Ljava/lang/String;

    if-nez v3, :cond_2f

    .line 217
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", message: "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Lcom/vungle/ads/internal/presenter/u;->a(Ljava/lang/String;)V

    goto :goto_f

    .line 218
    :cond_2f
    invoke-static {v0, v1}, Lcom/iab/omid/library/vungle/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 219
    new-instance v1, Lcom/vungle/ads/internal/m2;

    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->INLINE_INSTALL_STATUS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v1, v2}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    const-wide/16 v2, 0x1

    .line 220
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    .line 221
    iput-object v2, v1, Lcom/vungle/ads/internal/m2;->c:Ljava/lang/Long;

    .line 222
    sget-object v2, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v3

    invoke-virtual {v2, v1, v3, v0}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    move/from16 v16, v15

    goto :goto_12

    .line 223
    :cond_30
    :goto_11
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", message: url is null/empty"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Lcom/vungle/ads/internal/presenter/u;->a(Ljava/lang/String;)V

    goto :goto_f

    :cond_31
    move/from16 v16, v0

    :goto_12
    if-eqz v16, :cond_39

    const-wide/16 v5, 0x0

    .line 224
    iput-wide v5, v8, Lcom/vungle/ads/internal/presenter/u;->h:J

    .line 225
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_32

    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v13, v4, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    :cond_32
    iget-object v0, v8, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_39

    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v13, v9, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 227
    :sswitch_d
    const-string v2, "consentAction"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_33

    goto/16 :goto_18

    .line 228
    :cond_33
    invoke-static {v11, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    .line 229
    sget-object v1, Lcom/vungle/ads/internal/privacy/PrivacyConsent;->OPT_OUT:Lcom/vungle/ads/internal/privacy/PrivacyConsent;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/privacy/PrivacyConsent;->getValue()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_34

    invoke-virtual {v1}, Lcom/vungle/ads/internal/privacy/PrivacyConsent;->getValue()Ljava/lang/String;

    move-result-object v0

    goto :goto_13

    :cond_34
    sget-object v0, Lcom/vungle/ads/internal/privacy/PrivacyConsent;->OPT_IN:Lcom/vungle/ads/internal/privacy/PrivacyConsent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/privacy/PrivacyConsent;->getValue()Ljava/lang/String;

    move-result-object v0

    .line 230
    :goto_13
    sget-object v1, Lcom/vungle/ads/internal/privacy/PrivacyManager;->INSTANCE:Lcom/vungle/ads/internal/privacy/PrivacyManager;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "vungle_modal"

    invoke-static {v0, v1, v14}, Lcom/vungle/ads/internal/privacy/PrivacyManager;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :sswitch_e
    const-wide/16 v5, 0x0

    .line 231
    const-string v2, "actionWithValue"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_35

    goto :goto_18

    .line 232
    :cond_35
    invoke-static {v11, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    .line 233
    const-string v2, "value"

    invoke-static {v2, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v1

    .line 234
    const-string v2, "videoLength"

    .line 235
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_39

    if-eqz v1, :cond_36

    .line 236
    :try_start_2
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_14

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    goto :goto_14

    :cond_36
    move-object v0, v14

    .line 237
    :goto_14
    instance-of v1, v0, LiI1;

    if-eqz v1, :cond_37

    goto :goto_15

    :cond_37
    move-object v14, v0

    .line 238
    :goto_15
    check-cast v14, Ljava/lang/Long;

    if-eqz v14, :cond_38

    invoke-virtual {v14}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    goto :goto_16

    :cond_38
    move-wide v13, v5

    :goto_16
    iput-wide v13, v8, Lcom/vungle/ads/internal/presenter/u;->z:J

    goto :goto_17

    .line 239
    :sswitch_f
    const-string v1, "action"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_39

    goto :goto_18

    :cond_39
    :goto_17
    return-void

    :sswitch_10
    const-string v1, "successfulView"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3a

    goto :goto_18

    .line 240
    :cond_3a
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->f()V

    return-void

    .line 241
    :sswitch_11
    const-string v2, "detectBlackScreen"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3d

    .line 242
    :goto_18
    new-instance v1, Lcom/vungle/ads/MraidTemplateError;

    .line 243
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_3b

    move v13, v15

    goto :goto_19

    :cond_3b
    const/4 v13, 0x0

    :goto_19
    if-eqz v13, :cond_3c

    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->MRAID_JS_CALL_EMPTY:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    goto :goto_1a

    .line 244
    :cond_3c
    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->MRAID_UNRECOGNIZED_COMMAND:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 245
    :goto_1a
    const-string v3, "Unknown MRAID Command: "

    invoke-static {v3, v0}, Lcom/iab/omid/library/vungle/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 246
    invoke-direct {v1, v2, v3}, Lcom/vungle/ads/MraidTemplateError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 247
    invoke-virtual {v8}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v1

    invoke-virtual {v1}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    .line 248
    sget-boolean v1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v1, "processCommand# Unknown MRAID Command: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 249
    :cond_3d
    const-string v0, "samplingFactor"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/t;->a(Ljava/lang/String;LfC0;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_40

    .line 250
    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_40

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v1

    if-lez v1, :cond_3e

    move v13, v15

    goto :goto_1b

    :cond_3e
    const/4 v13, 0x0

    :goto_1b
    if-eqz v13, :cond_3f

    move-object v14, v0

    :cond_3f
    if-eqz v14, :cond_40

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_1c

    :cond_40
    const/16 v0, 0x64

    .line 251
    :goto_1c
    iget-object v1, v8, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    invoke-virtual {v1, v0}, Lcom/vungle/ads/internal/ui/x;->a(I)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7687f158 -> :sswitch_11
        -0x71fc83a1 -> :sswitch_10
        -0x54d081ca -> :sswitch_f
        -0x2bd2454b -> :sswitch_e
        -0x2762d110 -> :sswitch_d
        -0x26bca456 -> :sswitch_c
        -0x21db0163 -> :sswitch_b
        -0x1e7a3222 -> :sswitch_a
        -0x18f2f4ec -> :sswitch_9
        -0x14bf8370 -> :sswitch_8
        0x34264a -> :sswitch_7
        0x366baf -> :sswitch_6
        0x5a5ddf8 -> :sswitch_5
        0x5c4d208 -> :sswitch_4
        0x7f3dfe1 -> :sswitch_3
        0x234e01c2 -> :sswitch_2
        0x5931f696 -> :sswitch_1
        0x6037d900 -> :sswitch_0
    .end sparse-switch
.end method

.method public final a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "command"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "url"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 276
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance v0, Lcom/vungle/ads/internal/presenter/o;

    invoke-direct {v0, p1, p2}, Lcom/vungle/ads/internal/presenter/o;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "MRAIDPresenter"

    invoke-static {v1, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Lte0;)V

    .line 277
    sget-object v0, Lcom/vungle/ads/internal/presenter/u;->A:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 278
    invoke-virtual {p0, p1, p2, v0}, Lcom/vungle/ads/internal/presenter/u;->a(Ljava/lang/String;Ljava/lang/String;Z)V

    :cond_0
    return-void
.end method

.method public final a(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 3

    .line 279
    new-instance v0, Lcom/vungle/ads/internal/m2;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->BANNER_AUTO_REDIRECT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v0, v1}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    .line 280
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "command: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 281
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    const-string p1, ", mainFrame: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    if-eqz p2, :cond_0

    .line 283
    const-string p1, ", url: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    :cond_0
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "StringBuilder().apply(builderAction).toString()"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Lcom/vungle/ads/internal/h1;->a(Ljava/lang/String;)V

    .line 285
    sget-object p1, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object p2

    const/4 p3, 0x4

    invoke-static {p1, v0, p2, p3}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;I)V

    return-void
.end method

.method public final a(ZLjava/lang/String;)V
    .locals 1

    const-string v0, "errorDesc"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_1

    .line 286
    new-instance p1, Lcom/vungle/ads/WebViewError;

    invoke-direct {p1, p2}, Lcom/vungle/ads/WebViewError;-><init>(Ljava/lang/String;)V

    .line 287
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object p2

    invoke-virtual {p2}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    .line 288
    iget-object p2, p0, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz p2, :cond_0

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    .line 289
    iget-object v0, v0, Lcom/vungle/ads/internal/model/w3;->a:Ljava/lang/String;

    .line 290
    invoke-virtual {p2, p1, v0}, Lcom/vungle/ads/internal/presenter/a;->a(Lcom/vungle/ads/VungleError;Ljava/lang/String;)V

    .line 291
    :cond_0
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->a()V

    :cond_1
    return-void
.end method

.method public final b()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/w3;->e()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/w3;->h()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/w3;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->j:Lcom/vungle/ads/internal/embeddedbrowser/o;

    invoke-virtual {v0, p0}, Lcom/vungle/ads/internal/embeddedbrowser/o;->a(Ljava/lang/Object;)V

    goto :goto_1

    .line 4
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->j:Lcom/vungle/ads/internal/embeddedbrowser/o;

    invoke-virtual {v0, p0}, Lcom/vungle/ads/internal/embeddedbrowser/o;->b(Ljava/lang/Object;)V

    .line 5
    :goto_1
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_2

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    .line 6
    iget-object v1, v1, Lcom/vungle/ads/internal/model/w3;->a:Ljava/lang/String;

    .line 7
    const-string v2, "end"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-void
.end method

.method public final c()Lcom/vungle/ads/internal/util/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->w:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/util/u;

    return-object v0
.end method

.method public final d()Lcom/vungle/ads/internal/network/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->s:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/network/r;

    return-object v0
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/vungle/ads/internal/presenter/u;->x:Z

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    const-string v1, "javascript:window.vungle.mraidBridgeExt.requestMRAIDClose()"

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/ui/view/j;->a(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final f()V
    .locals 4

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    iget-object v1, v1, Lcom/vungle/ads/internal/model/w3;->a:Ljava/lang/String;

    const-string v2, "successfulView"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/w3;->j()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->a:Lcom/vungle/ads/internal/model/j3;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lcom/vungle/ads/internal/model/j3;->i:Ljava/lang/Boolean;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->e:Ljava/util/concurrent/Executor;

    new-instance v1, LNA2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LNA2;-><init>(Lcom/vungle/ads/internal/presenter/u;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_2
    return-void
.end method

.method public final g()V
    .locals 3

    new-instance v0, Lcom/vungle/ads/WebViewRenderProcessUnresponsive;

    const-string v1, "fatal=true"

    invoke-direct {v0, v1}, Lcom/vungle/ads/WebViewRenderProcessUnresponsive;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v1, v2}, Lcom/vungle/ads/internal/presenter/u;->a(Lcom/vungle/ads/VungleError;ZLjava/lang/String;)V

    return-void
.end method

.method public final h()V
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/ui/x;->a()V

    return-void
.end method

.method public final i()V
    .locals 11

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->j()Lcom/vungle/ads/AdConfig;

    move-result-object v0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/vungle/ads/AdConfig;->getSettings()I

    move-result v0

    if-lez v0, :cond_1

    const/4 v3, 0x2

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iput-boolean v0, p0, Lcom/vungle/ads/internal/presenter/u;->x:Z

    :cond_1
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->j()Lcom/vungle/ads/AdConfig;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/vungle/ads/AdConfig;->getAdOrientation()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_1

    :cond_2
    move-object v0, v3

    :goto_1
    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-nez v4, :cond_4

    const/4 v0, 0x7

    goto :goto_4

    :cond_4
    :goto_2
    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne v0, v2, :cond_6

    const/4 v0, 0x6

    goto :goto_4

    :cond_6
    :goto_3
    const/4 v0, 0x4

    :goto_4
    iget-object v4, p0, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    invoke-virtual {v4, v0}, Lcom/vungle/ads/internal/ui/view/j;->setOrientation(I)V

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->f:Lcom/vungle/ads/internal/omsdk/e;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/omsdk/e;->a()V

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    invoke-virtual {v0, p0}, Lcom/vungle/ads/internal/ui/x;->a(Lcom/vungle/ads/internal/ui/view/n;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    invoke-virtual {v0, p0}, Lcom/vungle/ads/internal/ui/x;->a(Lcom/vungle/ads/internal/ui/view/o;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/ui/x;->b(Z)V

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->E()Z

    move-result v0

    if-nez v0, :cond_c

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    iget-object v0, v0, Lcom/vungle/ads/internal/model/m0;->i:Ljava/lang/String;

    if-eqz v0, :cond_7

    new-instance v4, Ljava/io/File;

    invoke-direct {v4, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :cond_7
    move-object v4, v3

    :goto_5
    if-eqz v4, :cond_9

    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_6

    :cond_8
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    iget-object v5, p0, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    iget-object v6, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v6}, Lcom/vungle/ads/internal/model/m0;->u()Lcom/vungle/ads/internal/model/j0;

    move-result-object v6

    invoke-virtual {v0, v5, v6}, Lcom/vungle/ads/internal/ui/view/j;->a(Lcom/vungle/ads/internal/ui/x;Lcom/vungle/ads/internal/model/j0;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    const-string v5, "file://"

    invoke-static {v5}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lcom/vungle/ads/internal/ui/view/j;->a(Ljava/lang/String;)V

    move-object v0, v3

    goto :goto_8

    :cond_9
    :goto_6
    new-instance v0, Lcom/vungle/ads/IndexHtmlError;

    sget-object v5, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_HTML_FAILED_TO_LOAD:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    const-string v6, "Fail to load html "

    invoke-static {v6}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    if-eqz v4, :cond_a

    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v4

    goto :goto_7

    :cond_a
    move-object v4, v3

    :goto_7
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v0, v5, v4}, Lcom/vungle/ads/IndexHtmlError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    :goto_8
    if-eqz v0, :cond_c

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v1

    invoke-virtual {v1}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v1, :cond_b

    iget-object v2, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    iget-object v2, v2, Lcom/vungle/ads/internal/model/w3;->a:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, Lcom/vungle/ads/internal/presenter/a;->a(Lcom/vungle/ads/VungleError;Ljava/lang/String;)V

    :cond_b
    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->a()V

    return-void

    :cond_c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->n:Ljava/lang/Long;

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->t:Lcom/vungle/ads/internal/presenter/e0;

    if-eqz v0, :cond_d

    check-cast v0, Lcom/vungle/ads/internal/t1;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/t1;->p()Ljava/lang/String;

    move-result-object v0

    goto :goto_9

    :cond_d
    move-object v0, v3

    :goto_9
    iput-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->o:Ljava/lang/String;

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->t:Lcom/vungle/ads/internal/presenter/e0;

    const-string v4, ""

    if-eqz v0, :cond_e

    check-cast v0, Lcom/vungle/ads/internal/t1;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/t1;->o()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_f

    :cond_e
    move-object v0, v4

    :cond_f
    iget-object v5, p0, Lcom/vungle/ads/internal/presenter/u;->t:Lcom/vungle/ads/internal/presenter/e0;

    if-eqz v5, :cond_10

    check-cast v5, Lcom/vungle/ads/internal/t1;

    invoke-virtual {v5}, Lcom/vungle/ads/internal/t1;->l()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_11

    :cond_10
    move-object v5, v4

    :cond_11
    iget-object v6, p0, Lcom/vungle/ads/internal/presenter/u;->t:Lcom/vungle/ads/internal/presenter/e0;

    if-eqz v6, :cond_12

    check-cast v6, Lcom/vungle/ads/internal/t1;

    invoke-virtual {v6}, Lcom/vungle/ads/internal/t1;->n()Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_13

    :cond_12
    move-object v6, v4

    :cond_13
    iget-object v7, p0, Lcom/vungle/ads/internal/presenter/u;->t:Lcom/vungle/ads/internal/presenter/e0;

    if-eqz v7, :cond_14

    check-cast v7, Lcom/vungle/ads/internal/t1;

    invoke-virtual {v7}, Lcom/vungle/ads/internal/t1;->m()Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_15

    :cond_14
    move-object v7, v4

    :cond_15
    iget-object v8, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-virtual {v8, v0, v5, v6, v7}, Lcom/vungle/ads/internal/model/m0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->m()Z

    move-result v0

    if-eqz v0, :cond_16

    sget-object v0, Lcom/vungle/ads/internal/privacy/PrivacyManager;->INSTANCE:Lcom/vungle/ads/internal/privacy/PrivacyManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/vungle/ads/internal/privacy/PrivacyManager;->b()Ljava/lang/String;

    move-result-object v0

    const-string v5, "unknown"

    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    move v6, v2

    goto :goto_a

    :cond_16
    move v6, v1

    :goto_a
    iget-object v5, p0, Lcom/vungle/ads/internal/presenter/u;->d:Lcom/vungle/ads/internal/ui/x;

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->l()Ljava/lang/String;

    move-result-object v7

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->k()Ljava/lang/String;

    move-result-object v8

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->i()Ljava/lang/String;

    move-result-object v9

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->j()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {v5 .. v10}, Lcom/vungle/ads/internal/ui/x;->a(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v6, :cond_17

    sget-object v0, Lcom/vungle/ads/internal/privacy/PrivacyManager;->INSTANCE:Lcom/vungle/ads/internal/privacy/PrivacyManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "opted_out_by_timeout"

    const-string v1, "vungle_modal"

    invoke-static {v0, v1, v4}, Lcom/vungle/ads/internal/privacy/PrivacyManager;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_17
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/w3;->j()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/model/m0;->a(Ljava/lang/Boolean;)I

    move-result v0

    if-lez v0, :cond_18

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/u;->v:Lkotlin/Lazy;

    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/vungle/ads/internal/util/q;

    new-instance v2, LNA2;

    const/4 v4, 0x2

    invoke-direct {v2, p0, v4}, LNA2;-><init>(Lcom/vungle/ads/internal/presenter/u;I)V

    int-to-long v4, v0

    invoke-virtual {v1, v2, v4, v5}, Lcom/vungle/ads/internal/util/q;->a(Ljava/lang/Runnable;J)V

    goto :goto_b

    :cond_18
    iput-boolean v2, p0, Lcom/vungle/ads/internal/presenter/u;->x:Z

    :goto_b
    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v0, :cond_19

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v1

    const-string v2, "start"

    invoke-virtual {v0, v2, v3, v1}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_19
    return-void
.end method

.method public final j()V
    .locals 5

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->n:Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/u;->b:Lcom/vungle/ads/internal/model/m0;

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/vungle/ads/internal/presenter/u;->g:Lcom/vungle/ads/internal/platform/f;

    check-cast v2, Lcom/vungle/ads/internal/platform/c;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/platform/c;->k()F

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v2

    const-string v3, "ad.close"

    invoke-virtual {v0, v3, v1, v2}, Lcom/vungle/ads/internal/model/m0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    new-instance v2, Lcom/vungle/ads/internal/network/p;

    invoke-direct {v2, v1}, Lcom/vungle/ads/internal/network/p;-><init>(Ljava/lang/String;)V

    iput-object v3, v2, Lcom/vungle/ads/internal/network/p;->i:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->c()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    iput-object v1, v2, Lcom/vungle/ads/internal/network/p;->j:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/network/p;->a()Lcom/vungle/ads/internal/network/q;

    move-result-object v1

    invoke-virtual {p0}, Lcom/vungle/ads/internal/presenter/u;->d()Lcom/vungle/ads/internal/network/r;

    move-result-object v2

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v4}, Lcom/vungle/ads/internal/network/r;->a(Lcom/vungle/ads/internal/network/q;Z)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final k()Z
    .locals 7

    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->a:Lcom/vungle/ads/internal/model/j3;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/vungle/ads/internal/model/j3;->q:Lcom/vungle/ads/internal/model/c2;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/vungle/ads/internal/model/c2;->a:Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-eqz v0, :cond_1

    return v1

    :cond_1
    iget-wide v2, p0, Lcom/vungle/ads/internal/presenter/u;->h:J

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    const/4 v2, 0x1

    if-nez v0, :cond_2

    return v2

    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-wide v5, p0, Lcom/vungle/ads/internal/presenter/u;->h:J

    sub-long/2addr v3, v5

    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->a:Lcom/vungle/ads/internal/model/j3;

    if-eqz v0, :cond_3

    iget-object v0, v0, Lcom/vungle/ads/internal/model/j3;->q:Lcom/vungle/ads/internal/model/c2;

    if-eqz v0, :cond_3

    iget-object v0, v0, Lcom/vungle/ads/internal/model/c2;->b:Ljava/lang/Long;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    goto :goto_1

    :cond_3
    const-wide v5, 0x7fffffffffffffffL

    :goto_1
    cmp-long v0, v3, v5

    if-lez v0, :cond_4

    return v2

    :cond_4
    return v1
.end method
