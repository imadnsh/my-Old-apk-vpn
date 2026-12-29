.class public abstract Lcom/vungle/ads/internal/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/load/a;


# static fields
.field public static final o:LtB0;

.field public static final p:LcG1;


# instance fields
.field public final a:Landroid/content/Context;

.field public volatile b:Lcom/vungle/ads/internal/h;

.field public c:Lcom/vungle/ads/internal/model/m0;

.field public d:Lcom/vungle/ads/internal/model/w3;

.field public e:Lcom/vungle/ads/internal/model/u0;

.field public f:Lcom/vungle/ads/internal/load/a;

.field public final g:Lkotlin/Lazy;

.field public h:Lcom/vungle/ads/internal/load/i;

.field public i:Lcom/vungle/ads/internal/n2;

.field public j:Lcom/vungle/ads/internal/n2;

.field public final k:Lcom/vungle/ads/internal/s1;

.field public final l:Lcom/vungle/ads/internal/s1;

.field public m:Lcom/vungle/ads/internal/util/u;

.field public final n:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    sget-object v0, Lcom/vungle/ads/internal/i;->a:Lcom/vungle/ads/internal/i;

    invoke-static {v0}, LpY0;->c(Lkotlin/jvm/functions/Function1;)LXB0;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/u;->o:LtB0;

    new-instance v0, LcG1;

    const-string v1, "\\$\\{[A-Za-z0-9_:.-]+\\}"

    invoke-direct {v0, v1}, LcG1;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/vungle/ads/internal/u;->p:LcG1;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    sget-object v0, Lcom/vungle/ads/internal/h;->a:Lcom/vungle/ads/internal/e;

    iput-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    sget-object v0, LOM0;->a:LOM0;

    new-instance v1, Lcom/vungle/ads/internal/t;

    invoke-direct {v1, p1}, Lcom/vungle/ads/internal/t;-><init>(Landroid/content/Context;)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/u;->g:Lkotlin/Lazy;

    new-instance p1, Lcom/vungle/ads/internal/s1;

    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_SHOW_TO_VALIDATION_DURATION_MS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {p1, v0}, Lcom/vungle/ads/internal/s1;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    iput-object p1, p0, Lcom/vungle/ads/internal/u;->k:Lcom/vungle/ads/internal/s1;

    new-instance p1, Lcom/vungle/ads/internal/s1;

    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_VALIDATION_TO_PRESENT_DURATION_MS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {p1, v0}, Lcom/vungle/ads/internal/s1;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    iput-object p1, p0, Lcom/vungle/ads/internal/u;->l:Lcom/vungle/ads/internal/s1;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/vungle/ads/internal/u;->n:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/u;Lcom/vungle/ads/internal/load/a;Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/VungleCSBData;)V
    .locals 9

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$adLoaderCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$placementId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 28
    sget-object v1, LOM0;->a:LOM0;

    new-instance v2, Lcom/vungle/ads/internal/m;

    invoke-direct {v2, v0}, Lcom/vungle/ads/internal/m;-><init>(Landroid/content/Context;)V

    invoke-static {v1, v2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    .line 29
    sget-object v1, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->b()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    .line 30
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/persistence/FilePreferences;

    .line 31
    invoke-static {v0}, Lcom/vungle/ads/internal/ConfigManager;->a(Lcom/vungle/ads/internal/persistence/FilePreferences;)Ljava/lang/String;

    move-result-object v1

    :cond_0
    if-eqz v1, :cond_1

    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    move-object v4, p0

    move-object v5, p1

    goto :goto_0

    .line 33
    :cond_2
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "AdInternal"

    const-string v2, "SDK not initialized. Auto-initializing with known app ID."

    invoke-static {v0, v2}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    sget-object v0, Lcom/vungle/ads/VungleAds;->Companion:Lcom/vungle/ads/VungleAds$Companion;

    iget-object v2, p0, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    new-instance v3, Lcom/vungle/ads/internal/l;

    move-object v4, p0

    move-object v5, p1

    move-object v6, p2

    move-object v7, p3

    move-object v8, p4

    invoke-direct/range {v3 .. v8}, Lcom/vungle/ads/internal/l;-><init>(Lcom/vungle/ads/internal/u;Lcom/vungle/ads/internal/load/a;Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/VungleCSBData;)V

    invoke-virtual {v0, v2, v1, v3}, Lcom/vungle/ads/VungleAds$Companion;->init(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/InitializationListener;)V

    return-void

    .line 35
    :goto_0
    new-instance p0, Lcom/vungle/ads/SdkNotInitialized;

    const-string p1, "SDK not initialized"

    invoke-direct {p0, p1}, Lcom/vungle/ads/SdkNotInitialized;-><init>(Ljava/lang/String;)V

    iget-object p1, v4, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {p0, p1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object p0

    invoke-virtual {p0}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object p0

    .line 36
    invoke-interface {v5, p0}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void
.end method


# virtual methods
.method public final a(Z)Lcom/vungle/ads/VungleError;
    .locals 3

    .line 12
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->j()Lcom/vungle/ads/InvalidAdStateError;

    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/vungle/ads/internal/u;->c:Lcom/vungle/ads/internal/model/m0;

    if-nez v1, :cond_0

    new-instance v0, Lcom/vungle/ads/AdNotLoadedCantPlay;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "adv is null on onPlay="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/vungle/ads/AdNotLoadedCantPlay;-><init>(Ljava/lang/String;)V

    goto :goto_1

    :cond_0
    if-nez v0, :cond_4

    .line 14
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/m0;->v()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_3

    .line 15
    const-string v0, "Ad expiry: "

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/vungle/ads/internal/u;->c:Lcom/vungle/ads/internal/model/m0;

    if-eqz v1, :cond_1

    .line 17
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/m0;->k()Lcom/vungle/ads/internal/model/i;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 18
    iget-object v2, v1, Lcom/vungle/ads/internal/model/i;->d:Ljava/lang/Integer;

    .line 19
    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", device: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz p1, :cond_2

    .line 20
    new-instance v1, Lcom/vungle/ads/AdExpiredOnPlayError;

    invoke-direct {v1, v0}, Lcom/vungle/ads/AdExpiredOnPlayError;-><init>(Ljava/lang/String;)V

    :goto_0
    move-object v0, v1

    goto :goto_1

    .line 21
    :cond_2
    new-instance v1, Lcom/vungle/ads/AdExpiredError;

    invoke-direct {v1, v0}, Lcom/vungle/ads/AdExpiredError;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    return-object v2

    :cond_4
    :goto_1
    if-eqz p1, :cond_5

    .line 22
    iget-object p1, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v0, p1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object p1

    invoke-virtual {p1}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    :cond_5
    return-object v0
.end method

.method public final a()V
    .locals 1

    .line 37
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->h:Lcom/vungle/ads/internal/load/i;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/load/i;->a()V

    :cond_0
    return-void
.end method

.method public final a(Lcom/vungle/ads/internal/h;)V
    .locals 4

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/vungle/ads/internal/h;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->h:Lcom/vungle/ads/internal/load/i;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/load/i;->a()V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->c:Lcom/vungle/ads/internal/model/m0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/m0;->h()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 5
    iget-object v1, p0, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 6
    sget-object v2, LOM0;->a:LOM0;

    new-instance v3, Lcom/vungle/ads/internal/j;

    invoke-direct {v3, v1}, Lcom/vungle/ads/internal/j;-><init>(Landroid/content/Context;)V

    invoke-static {v2, v3}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x2

    .line 7
    invoke-static {v0, v2, v3}, Lcom/vungle/ads/internal/task/a;->a(Ljava/lang/String;Ljava/util/List;I)Lcom/vungle/ads/internal/task/e;

    move-result-object v0

    .line 8
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/vungle/ads/internal/task/g;

    .line 9
    check-cast v1, Lcom/vungle/ads/internal/task/r;

    invoke-virtual {v1, v0}, Lcom/vungle/ads/internal/task/r;->a(Lcom/vungle/ads/internal/task/e;)V

    .line 10
    :cond_1
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    invoke-virtual {v0, p1}, Lcom/vungle/ads/internal/h;->b(Lcom/vungle/ads/internal/h;)Lcom/vungle/ads/internal/h;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    .line 11
    iget-object p1, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    if-nez p1, :cond_2

    return-void

    :cond_2
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    invoke-virtual {p1, v0}, Lcom/vungle/ads/internal/util/u;->a(Lcom/vungle/ads/internal/h;)V

    return-void
.end method

.method public a(Lcom/vungle/ads/internal/model/m0;)V
    .locals 1

    .line 1
    const-string v0, "advertisement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final a(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/VungleCSBData;Lcom/vungle/ads/internal/load/a;)V
    .locals 8

    .line 23
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 24
    sget-object v1, LOM0;->a:LOM0;

    new-instance v2, Lcom/vungle/ads/internal/k;

    invoke-direct {v2, v0}, Lcom/vungle/ads/internal/k;-><init>(Landroid/content/Context;)V

    invoke-static {v1, v2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    .line 25
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/executor/a;

    .line 26
    check-cast v0, Lcom/vungle/ads/internal/executor/d;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/executor/d;->b()Lcom/vungle/ads/internal/executor/j;

    move-result-object v0

    new-instance v1, Lvg;

    const/16 v7, 0xb

    move-object v2, p0

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    move-object v3, p4

    invoke-direct/range {v1 .. v7}, Lvg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/executor/j;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final a(Ljava/util/List;Ljava/lang/String;DLjava/lang/String;)V
    .locals 7

    .line 39
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->n:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    const-string v1, "AdInternal"

    if-nez v0, :cond_0

    .line 40
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "CSB notification ("

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ") skipped: an outcome was already sent for this ad"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 41
    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 42
    sget-object v2, LOM0;->a:LOM0;

    new-instance v3, Lcom/vungle/ads/internal/s;

    invoke-direct {v3, v0}, Lcom/vungle/ads/internal/s;-><init>(Landroid/content/Context;)V

    invoke-static {v2, v3}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    .line 43
    invoke-static {p3, p4}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v2

    const-string v3, ""

    if-nez v2, :cond_1

    invoke-static {p3, p4}, Ljava/lang/Double;->isNaN(D)Z

    move-result v2

    if-nez v2, :cond_1

    const-wide/16 v4, 0x0

    cmpl-double v2, p3, v4

    if-lez v2, :cond_1

    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object p3

    goto :goto_0

    :cond_1
    move-object p3, v3

    .line 44
    :goto_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    .line 45
    invoke-static {p4, p2, p3}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 46
    sget-object v4, Lcom/vungle/ads/internal/u;->p:LcG1;

    invoke-virtual {v4, v2, v3}, LcG1;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v4, 0x7b

    .line 47
    invoke-static {v2, v4}, Lx12;->z0(Ljava/lang/CharSequence;C)Z

    move-result v4

    const-string v5, ", "

    const-string v6, "tpat key: "

    if-nez v4, :cond_4

    const/16 v4, 0x7d

    invoke-static {v2, v4}, Lx12;->z0(Ljava/lang/CharSequence;C)Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_2

    .line 48
    :cond_2
    invoke-static {v2}, Lcom/vungle/ads/internal/util/p;->a(Ljava/lang/String;)Z

    move-result p4

    if-nez p4, :cond_3

    .line 49
    const-string p4, "Invalid URL skipped: "

    invoke-static {p4, v2}, Lcom/iab/omid/library/vungle/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    .line 50
    invoke-static {v6, p5, v5, p4}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    .line 51
    sget-boolean v2, Lcom/vungle/ads/internal/util/w;->a:Z

    invoke-static {v1, p4}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    new-instance v2, Lcom/vungle/ads/TpatError;

    sget-object v4, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->TPAT_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    invoke-direct {v2, v4, p4}, Lcom/vungle/ads/TpatError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 53
    iget-object p4, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v2, p4}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object p4

    .line 54
    invoke-virtual {p4}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    goto :goto_1

    .line 55
    :cond_3
    new-instance p4, Lcom/vungle/ads/internal/network/p;

    invoke-direct {p4, v2}, Lcom/vungle/ads/internal/network/p;-><init>(Ljava/lang/String;)V

    .line 56
    invoke-virtual {p4, p5}, Lcom/vungle/ads/internal/network/p;->b(Ljava/lang/String;)Lcom/vungle/ads/internal/network/p;

    move-result-object p4

    .line 57
    iget-object v2, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {p4, v2}, Lcom/vungle/ads/internal/network/p;->a(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/internal/network/p;

    move-result-object p4

    .line 58
    invoke-virtual {p4}, Lcom/vungle/ads/internal/network/p;->d()Lcom/vungle/ads/internal/network/p;

    move-result-object p4

    .line 59
    invoke-virtual {p4}, Lcom/vungle/ads/internal/network/p;->a()Lcom/vungle/ads/internal/network/q;

    move-result-object p4

    .line 60
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/vungle/ads/internal/network/r;

    .line 61
    invoke-static {v2, p4}, Lcom/vungle/ads/internal/network/r;->a(Lcom/vungle/ads/internal/network/r;Lcom/vungle/ads/internal/network/q;)V

    goto :goto_1

    .line 62
    :cond_4
    :goto_2
    const-string v2, "Malformed macro in URL: "

    invoke-static {v2, p4}, Lcom/iab/omid/library/vungle/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    .line 63
    invoke-static {v6, p5, v5, p4}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    .line 64
    sget-boolean v2, Lcom/vungle/ads/internal/util/w;->a:Z

    invoke-static {v1, p4}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    new-instance v2, Lcom/vungle/ads/TpatError;

    sget-object v4, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->TPAT_ERROR:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    invoke-direct {v2, v4, p4}, Lcom/vungle/ads/TpatError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 66
    iget-object p4, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v2, p4}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object p4

    .line 67
    invoke-virtual {p4}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    goto/16 :goto_1

    :cond_5
    return-void
.end method

.method public final a(I)Z
    .locals 2

    .line 38
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    sget-object v1, Lcom/vungle/ads/internal/h;->c:Lcom/vungle/ads/internal/g;

    if-ne v0, v1, :cond_0

    const/16 v0, 0x130

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public abstract a(Lcom/vungle/ads/VungleAdSize;)Z
.end method

.method public abstract a(Lcom/vungle/ads/internal/model/w3;)Z
.end method

.method public abstract b()Lcom/vungle/ads/VungleAdSize;
.end method

.method public b(Lcom/vungle/ads/internal/model/m0;)V
    .locals 1

    .line 1
    const-string v0, "advertisement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/VungleCSBData;Lcom/vungle/ads/internal/load/a;)V
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p4

    .line 2
    sget-object v4, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lcom/vungle/ads/internal/ConfigManager;->b(Ljava/lang/String;)Lcom/vungle/ads/internal/model/w3;

    move-result-object v4

    if-eqz v4, :cond_3

    .line 3
    iput-object v4, v1, Lcom/vungle/ads/internal/u;->d:Lcom/vungle/ads/internal/model/w3;

    .line 4
    invoke-virtual {v1, v4}, Lcom/vungle/ads/internal/u;->a(Lcom/vungle/ads/internal/model/w3;)Z

    move-result v5

    if-nez v5, :cond_0

    .line 5
    new-instance v0, Lcom/vungle/ads/PlacementAdTypeMismatchError;

    invoke-virtual {v4}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/vungle/ads/PlacementAdTypeMismatchError;-><init>(Ljava/lang/String;)V

    iget-object v2, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v0, v2}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object v0

    .line 6
    invoke-interface {v3, v0}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void

    :cond_0
    if-nez p3, :cond_2

    .line 7
    invoke-virtual {v4}, Lcom/vungle/ads/internal/model/w3;->a()Z

    move-result v5

    if-eqz v5, :cond_2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_2

    .line 8
    :cond_1
    new-instance v2, Lcom/vungle/ads/EmptyBidPayloadError;

    invoke-direct {v2, v0}, Lcom/vungle/ads/EmptyBidPayloadError;-><init>(Ljava/lang/String;)V

    .line 9
    iget-object v0, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v2, v0}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object v0

    .line 10
    invoke-interface {v3, v0}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void

    :cond_2
    :goto_0
    move-object v6, v4

    goto :goto_2

    .line 11
    :cond_3
    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->a()J

    move-result-wide v4

    const-wide/16 v6, -0x1

    cmp-long v4, v4, v6

    if-eqz v4, :cond_6

    if-eqz v2, :cond_4

    .line 12
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_6

    :cond_4
    if-eqz p3, :cond_5

    goto :goto_1

    .line 13
    :cond_5
    new-instance v2, Lcom/vungle/ads/PlacementNotFoundError;

    invoke-direct {v2, v0}, Lcom/vungle/ads/PlacementNotFoundError;-><init>(Ljava/lang/String;)V

    iget-object v0, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v2, v0}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object v0

    .line 14
    invoke-interface {v3, v0}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void

    .line 15
    :cond_6
    :goto_1
    sget-boolean v4, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Create temp placement for "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "AdInternal"

    invoke-static {v5, v4}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v2, :cond_7

    .line 16
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_8

    :cond_7
    if-eqz p3, :cond_9

    .line 17
    :cond_8
    sget-object v5, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    sget-object v6, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->TEMP_PLACEMENT_BID_LOAD:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    iget-object v9, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    const/4 v10, 0x0

    const/16 v11, 0xa

    const-wide/16 v7, 0x0

    invoke-static/range {v5 .. v11}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;JLcom/vungle/ads/internal/util/u;Ljava/lang/String;I)V

    .line 18
    :cond_9
    new-instance v4, Lcom/vungle/ads/internal/model/w3;

    invoke-direct {v4, v0}, Lcom/vungle/ads/internal/model/w3;-><init>(Ljava/lang/String;)V

    .line 19
    iput-object v4, v1, Lcom/vungle/ads/internal/u;->d:Lcom/vungle/ads/internal/model/w3;

    goto :goto_0

    .line 20
    :goto_2
    invoke-virtual {v1}, Lcom/vungle/ads/internal/u;->b()Lcom/vungle/ads/VungleAdSize;

    move-result-object v8

    .line 21
    invoke-virtual {v1, v8}, Lcom/vungle/ads/internal/u;->a(Lcom/vungle/ads/VungleAdSize;)Z

    move-result v0

    const/4 v4, 0x0

    if-nez v0, :cond_b

    .line 22
    new-instance v0, Lcom/vungle/ads/InvalidBannerSizeError;

    if-eqz v8, :cond_a

    invoke-virtual {v8}, Lcom/vungle/ads/VungleAdSize;->toString()Ljava/lang/String;

    move-result-object v4

    :cond_a
    invoke-direct {v0, v4}, Lcom/vungle/ads/InvalidBannerSizeError;-><init>(Ljava/lang/String;)V

    .line 23
    iget-object v2, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v0, v2}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object v0

    .line 24
    invoke-interface {v3, v0}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void

    .line 25
    :cond_b
    iget-object v0, v1, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    sget-object v5, Lcom/vungle/ads/internal/h;->a:Lcom/vungle/ads/internal/e;

    if-eq v0, v5, :cond_c

    .line 26
    iget-object v0, v1, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    .line 27
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_ALREADY_FAILED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    goto :goto_3

    .line 28
    :pswitch_1
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_CONSUMED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    goto :goto_3

    .line 29
    :pswitch_2
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_IS_PLAYING:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    goto :goto_3

    .line 30
    :pswitch_3
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_IS_PLAYING:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    goto :goto_3

    .line 31
    :pswitch_4
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_ALREADY_LOADED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    goto :goto_3

    .line 32
    :pswitch_5
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_IS_LOADING:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 33
    :goto_3
    new-instance v2, Lcom/vungle/ads/InvalidAdStateError;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v1, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " state is incorrect for load"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v0, v4}, Lcom/vungle/ads/InvalidAdStateError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    .line 34
    iget-object v0, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v2, v0}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object v0

    .line 35
    invoke-interface {v3, v0}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void

    .line 36
    :pswitch_6
    new-instance v0, LA91;

    invoke-direct {v0}, LA91;-><init>()V

    throw v0

    .line 37
    :cond_c
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 38
    new-instance v5, Lcom/vungle/ads/internal/n2;

    invoke-direct {v5, v0}, Lcom/vungle/ads/internal/n2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    iput-object v5, v1, Lcom/vungle/ads/internal/u;->i:Lcom/vungle/ads/internal/n2;

    .line 39
    invoke-virtual {v5}, Lcom/vungle/ads/internal/n2;->e()V

    if-eqz v2, :cond_e

    .line 40
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_d

    goto :goto_6

    .line 41
    :cond_d
    :try_start_0
    sget-object v0, Lcom/vungle/ads/internal/u;->o:LtB0;

    .line 42
    iget-object v5, v0, LtB0;->b:Lyj1;

    .line 43
    const-class v7, Lcom/vungle/ads/internal/model/u0;

    invoke-static {v7}, LIF1;->d(Ljava/lang/Class;)LzF0;

    move-result-object v7

    invoke-static {v5, v7}, LpY0;->F(Lyj1;LzF0;)LyF0;

    move-result-object v5

    .line 44
    invoke-virtual {v0, v5, v2}, LtB0;->b(LyF0;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/model/u0;

    .line 45
    iput-object v0, v1, Lcom/vungle/ads/internal/u;->e:Lcom/vungle/ads/internal/model/u0;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    goto :goto_4

    :catch_0
    move-exception v0

    goto :goto_5

    .line 46
    :goto_4
    new-instance v2, Lcom/vungle/ads/AdMarkupJsonError;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lcom/vungle/ads/AdMarkupJsonError;-><init>(Ljava/lang/String;)V

    .line 47
    iget-object v0, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v2, v0}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object v0

    .line 48
    invoke-interface {v3, v0}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void

    .line 49
    :goto_5
    new-instance v2, Lcom/vungle/ads/AdMarkupInvalidError;

    .line 50
    const-string v4, "Unable to decode payload into BidPayload object. Error: "

    invoke-static {v4}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 51
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lcom/vungle/ads/AdMarkupInvalidError;-><init>(Ljava/lang/String;)V

    .line 52
    iget-object v0, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v2, v0}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object v0

    .line 53
    invoke-interface {v3, v0}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void

    :cond_e
    :goto_6
    if-eqz p3, :cond_1c

    .line 54
    invoke-virtual/range {p3 .. p3}, Lcom/vungle/ads/VungleCSBData;->getBidFloor()D

    move-result-wide v9

    const-wide/16 v11, 0x0

    cmpg-double v0, v9, v11

    if-gez v0, :cond_f

    .line 55
    new-instance v0, Lcom/vungle/ads/InvalidCSBDataError;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v7, "bidFloor must be >= 0, got: "

    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v9, v10}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v0, v5}, Lcom/vungle/ads/InvalidCSBDataError;-><init>(Ljava/lang/String;)V

    goto :goto_7

    :cond_f
    move-object v0, v4

    :goto_7
    if-nez v0, :cond_1b

    .line 56
    invoke-virtual/range {p3 .. p3}, Lcom/vungle/ads/VungleCSBData;->getPhase()I

    move-result v0

    const/4 v5, 0x1

    if-gt v5, v0, :cond_10

    const/4 v5, 0x3

    if-ge v0, v5, :cond_10

    move-object v0, v4

    goto :goto_8

    .line 57
    :cond_10
    new-instance v5, Lcom/vungle/ads/InvalidCSBDataError;

    const-string v7, "phase must be 1 or 2, got: "

    .line 58
    invoke-static {v0, v7}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 59
    invoke-direct {v5, v0}, Lcom/vungle/ads/InvalidCSBDataError;-><init>(Ljava/lang/String;)V

    move-object v0, v5

    :goto_8
    if-nez v0, :cond_1b

    .line 60
    invoke-virtual/range {p3 .. p3}, Lcom/vungle/ads/VungleCSBData;->getAuctionId()Ljava/lang/String;

    move-result-object v0

    .line 61
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v5, 0x1f4

    if-le v0, v5, :cond_11

    .line 62
    new-instance v0, Lcom/vungle/ads/InvalidCSBDataError;

    const-string v7, "auctionId exceeds maximum length of 500"

    invoke-direct {v0, v7}, Lcom/vungle/ads/InvalidCSBDataError;-><init>(Ljava/lang/String;)V

    goto :goto_9

    :cond_11
    move-object v0, v4

    :goto_9
    if-nez v0, :cond_14

    .line 63
    invoke-virtual/range {p3 .. p3}, Lcom/vungle/ads/VungleCSBData;->getCreativeId()Ljava/lang/String;

    move-result-object v0

    .line 64
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-le v0, v5, :cond_12

    .line 65
    new-instance v0, Lcom/vungle/ads/InvalidCSBDataError;

    const-string v7, "creativeId exceeds maximum length of 500"

    invoke-direct {v0, v7}, Lcom/vungle/ads/InvalidCSBDataError;-><init>(Ljava/lang/String;)V

    goto :goto_a

    :cond_12
    move-object v0, v4

    :goto_a
    if-nez v0, :cond_14

    .line 66
    invoke-virtual/range {p3 .. p3}, Lcom/vungle/ads/VungleCSBData;->getAdUnitId()Ljava/lang/String;

    move-result-object v0

    .line 67
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-le v0, v5, :cond_13

    .line 68
    new-instance v0, Lcom/vungle/ads/InvalidCSBDataError;

    const-string v7, "adUnitId exceeds maximum length of 500"

    invoke-direct {v0, v7}, Lcom/vungle/ads/InvalidCSBDataError;-><init>(Ljava/lang/String;)V

    goto :goto_b

    :cond_13
    move-object v0, v4

    :cond_14
    :goto_b
    if-nez v0, :cond_1b

    .line 69
    invoke-virtual/range {p3 .. p3}, Lcom/vungle/ads/VungleCSBData;->getExtras()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_15

    goto/16 :goto_c

    .line 70
    :cond_15
    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v7

    const/16 v9, 0x32

    if-le v7, v9, :cond_16

    .line 71
    new-instance v5, Lcom/vungle/ads/InvalidCSBDataError;

    .line 72
    const-string v7, "extras map exceeds maximum of 50 entries, got: "

    invoke-static {v7}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    .line 73
    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v0}, Lcom/vungle/ads/InvalidCSBDataError;-><init>(Ljava/lang/String;)V

    move-object v0, v5

    goto :goto_d

    .line 74
    :cond_16
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 75
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_18

    .line 76
    new-instance v0, Lcom/vungle/ads/InvalidCSBDataError;

    const-string v5, "extras contains empty key"

    invoke-direct {v0, v5}, Lcom/vungle/ads/InvalidCSBDataError;-><init>(Ljava/lang/String;)V

    goto :goto_d

    .line 77
    :cond_18
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    const/16 v11, 0x64

    if-le v10, v11, :cond_19

    .line 78
    new-instance v0, Lcom/vungle/ads/InvalidCSBDataError;

    .line 79
    const-string v5, "extras key exceeds maximum length of 100: "

    invoke-static {v5, v9}, Lcom/iab/omid/library/vungle/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 80
    invoke-direct {v0, v5}, Lcom/vungle/ads/InvalidCSBDataError;-><init>(Ljava/lang/String;)V

    goto :goto_d

    .line 81
    :cond_19
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-le v7, v5, :cond_17

    .line 82
    new-instance v0, Lcom/vungle/ads/InvalidCSBDataError;

    const-string v5, "extras value for key \'"

    const-string v7, "\' exceeds maximum length of 500"

    .line 83
    invoke-static {v5, v9, v7}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 84
    invoke-direct {v0, v5}, Lcom/vungle/ads/InvalidCSBDataError;-><init>(Ljava/lang/String;)V

    goto :goto_d

    :cond_1a
    :goto_c
    move-object v0, v4

    :cond_1b
    :goto_d
    if-eqz v0, :cond_1c

    .line 85
    iget-object v2, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v0, v2}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object v0

    .line 86
    invoke-interface {v3, v0}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void

    .line 87
    :cond_1c
    sget-object v0, Lcom/vungle/ads/internal/h;->b:Lcom/vungle/ads/internal/d;

    invoke-virtual {v1, v0}, Lcom/vungle/ads/internal/u;->a(Lcom/vungle/ads/internal/h;)V

    .line 88
    iget-object v0, v1, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 89
    sget-object v3, LOM0;->a:LOM0;

    new-instance v5, Lcom/vungle/ads/internal/n;

    invoke-direct {v5, v0}, Lcom/vungle/ads/internal/n;-><init>(Landroid/content/Context;)V

    invoke-static {v3, v5}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    .line 90
    iget-object v5, v1, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 91
    new-instance v7, Lcom/vungle/ads/internal/o;

    invoke-direct {v7, v5}, Lcom/vungle/ads/internal/o;-><init>(Landroid/content/Context;)V

    invoke-static {v3, v7}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v11

    .line 92
    iget-object v5, v1, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 93
    new-instance v7, Lcom/vungle/ads/internal/p;

    invoke-direct {v7, v5}, Lcom/vungle/ads/internal/p;-><init>(Landroid/content/Context;)V

    invoke-static {v3, v7}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v12

    .line 94
    iget-object v5, v1, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 95
    new-instance v7, Lcom/vungle/ads/internal/q;

    invoke-direct {v7, v5}, Lcom/vungle/ads/internal/q;-><init>(Landroid/content/Context;)V

    invoke-static {v3, v7}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v3

    if-eqz p3, :cond_1e

    .line 96
    new-instance v20, Lcom/vungle/ads/internal/load/b;

    .line 97
    iget-object v2, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    if-eqz v2, :cond_1d

    invoke-virtual {v2}, Lcom/vungle/ads/internal/util/u;->k()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1d

    invoke-static {v2}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_1d

    move-object v10, v2

    goto :goto_e

    :cond_1d
    move-object v10, v4

    :goto_e
    const/4 v7, 0x0

    move-object/from16 v9, p3

    move-object/from16 v5, v20

    .line 98
    invoke-direct/range {v5 .. v10}, Lcom/vungle/ads/internal/load/b;-><init>(Lcom/vungle/ads/internal/model/w3;Lcom/vungle/ads/internal/model/u0;Lcom/vungle/ads/VungleAdSize;Lcom/vungle/ads/VungleCSBData;Ljava/lang/String;)V

    .line 99
    new-instance v13, Lcom/vungle/ads/internal/load/j;

    .line 100
    iget-object v14, v1, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 101
    iget-object v2, v1, Lcom/vungle/ads/internal/u;->g:Lkotlin/Lazy;

    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Lcom/vungle/ads/internal/network/VungleApiClient;

    .line 102
    invoke-interface {v11}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v16, v2

    check-cast v16, Lcom/vungle/ads/internal/executor/d;

    .line 103
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v17, v0

    check-cast v17, Lcom/vungle/ads/internal/omsdk/c;

    .line 104
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v18, v0

    check-cast v18, Lcom/vungle/ads/internal/downloader/n;

    .line 105
    invoke-interface {v12}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v19, v0

    check-cast v19, Lcom/vungle/ads/internal/util/PathProvider;

    .line 106
    invoke-direct/range {v13 .. v20}, Lcom/vungle/ads/internal/load/j;-><init>(Landroid/content/Context;Lcom/vungle/ads/internal/network/VungleApiClient;Lcom/vungle/ads/internal/executor/d;Lcom/vungle/ads/internal/omsdk/c;Lcom/vungle/ads/internal/downloader/n;Lcom/vungle/ads/internal/util/PathProvider;Lcom/vungle/ads/internal/load/b;)V

    .line 107
    iput-object v13, v1, Lcom/vungle/ads/internal/u;->h:Lcom/vungle/ads/internal/load/i;

    goto/16 :goto_11

    :cond_1e
    if-eqz v2, :cond_20

    .line 108
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_1f

    goto :goto_f

    .line 109
    :cond_1f
    new-instance v2, Lcom/vungle/ads/internal/load/b;

    iget-object v4, v1, Lcom/vungle/ads/internal/u;->e:Lcom/vungle/ads/internal/model/u0;

    invoke-direct {v2, v6, v4, v8}, Lcom/vungle/ads/internal/load/b;-><init>(Lcom/vungle/ads/internal/model/w3;Lcom/vungle/ads/internal/model/u0;Lcom/vungle/ads/VungleAdSize;)V

    .line 110
    new-instance v13, Lcom/vungle/ads/internal/load/p;

    .line 111
    iget-object v14, v1, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 112
    iget-object v4, v1, Lcom/vungle/ads/internal/u;->g:Lkotlin/Lazy;

    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v15, v4

    check-cast v15, Lcom/vungle/ads/internal/network/VungleApiClient;

    .line 113
    invoke-interface {v11}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v16, v4

    check-cast v16, Lcom/vungle/ads/internal/executor/d;

    .line 114
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v17, v0

    check-cast v17, Lcom/vungle/ads/internal/omsdk/c;

    .line 115
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v18, v0

    check-cast v18, Lcom/vungle/ads/internal/downloader/n;

    .line 116
    invoke-interface {v12}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v19, v0

    check-cast v19, Lcom/vungle/ads/internal/util/PathProvider;

    move-object/from16 v20, v2

    .line 117
    invoke-direct/range {v13 .. v20}, Lcom/vungle/ads/internal/load/p;-><init>(Landroid/content/Context;Lcom/vungle/ads/internal/network/VungleApiClient;Lcom/vungle/ads/internal/executor/d;Lcom/vungle/ads/internal/omsdk/c;Lcom/vungle/ads/internal/downloader/n;Lcom/vungle/ads/internal/util/PathProvider;Lcom/vungle/ads/internal/load/b;)V

    .line 118
    iput-object v13, v1, Lcom/vungle/ads/internal/u;->h:Lcom/vungle/ads/internal/load/i;

    goto :goto_11

    .line 119
    :cond_20
    :goto_f
    new-instance v5, Lcom/vungle/ads/internal/load/b;

    .line 120
    iget-object v2, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    if-eqz v2, :cond_21

    invoke-virtual {v2}, Lcom/vungle/ads/internal/util/u;->k()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_21

    invoke-static {v2}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_21

    move-object v10, v2

    goto :goto_10

    :cond_21
    move-object v10, v4

    :goto_10
    const/4 v7, 0x0

    const/4 v9, 0x0

    .line 121
    invoke-direct/range {v5 .. v10}, Lcom/vungle/ads/internal/load/b;-><init>(Lcom/vungle/ads/internal/model/w3;Lcom/vungle/ads/internal/model/u0;Lcom/vungle/ads/VungleAdSize;Lcom/vungle/ads/VungleCSBData;Ljava/lang/String;)V

    .line 122
    new-instance v2, Lcom/vungle/ads/internal/load/l;

    move-object v4, v3

    .line 123
    iget-object v3, v1, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    .line 124
    iget-object v6, v1, Lcom/vungle/ads/internal/u;->g:Lkotlin/Lazy;

    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/vungle/ads/internal/network/VungleApiClient;

    .line 125
    invoke-interface {v11}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/vungle/ads/internal/executor/d;

    .line 126
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/omsdk/c;

    .line 127
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/vungle/ads/internal/downloader/n;

    .line 128
    invoke-interface {v12}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/vungle/ads/internal/util/PathProvider;

    move-object v9, v5

    move-object v5, v7

    move-object v7, v4

    move-object v4, v6

    move-object v6, v0

    .line 129
    invoke-direct/range {v2 .. v9}, Lcom/vungle/ads/internal/load/l;-><init>(Landroid/content/Context;Lcom/vungle/ads/internal/network/VungleApiClient;Lcom/vungle/ads/internal/executor/d;Lcom/vungle/ads/internal/omsdk/c;Lcom/vungle/ads/internal/downloader/n;Lcom/vungle/ads/internal/util/PathProvider;Lcom/vungle/ads/internal/load/b;)V

    .line 130
    iput-object v2, v1, Lcom/vungle/ads/internal/u;->h:Lcom/vungle/ads/internal/load/i;

    .line 131
    :goto_11
    iget-object v0, v1, Lcom/vungle/ads/internal/u;->h:Lcom/vungle/ads/internal/load/i;

    if-nez v0, :cond_22

    goto :goto_12

    :cond_22
    iget-object v2, v1, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v0, v2}, Lcom/vungle/ads/internal/load/i;->a(Lcom/vungle/ads/internal/util/u;)V

    .line 132
    :goto_12
    iget-object v0, v1, Lcom/vungle/ads/internal/u;->h:Lcom/vungle/ads/internal/load/i;

    if-eqz v0, :cond_23

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/load/i;->a(Lcom/vungle/ads/internal/load/a;)V

    :cond_23
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c()Lcom/vungle/ads/internal/model/m0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->c:Lcom/vungle/ads/internal/model/m0;

    return-object v0
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/VungleCSBData;Lcom/vungle/ads/internal/load/a;)V
    .locals 9

    const-string v0, "placementId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adLoaderCallback"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/util/u;->a(Lcom/vungle/ads/internal/h;)V

    .line 3
    :goto_0
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    sget-object v1, Lcom/vungle/ads/internal/h;->a:Lcom/vungle/ads/internal/e;

    if-ne v0, v1, :cond_6

    .line 4
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    if-nez v0, :cond_1

    goto :goto_4

    :cond_1
    if-eqz p3, :cond_3

    .line 5
    invoke-virtual {p3}, Lcom/vungle/ads/VungleCSBData;->getPhase()I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    const-wide/16 v1, 0x4

    goto :goto_1

    :cond_2
    const-wide/16 v1, 0x3

    :goto_1
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    goto :goto_3

    :cond_3
    if-eqz p2, :cond_5

    .line 6
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    const-wide/16 v1, 0x2

    .line 7
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    goto :goto_3

    :cond_5
    :goto_2
    const-wide/16 v1, 0x1

    .line 8
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 9
    :goto_3
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/util/u;->a(Ljava/lang/Long;)V

    .line 10
    :cond_6
    :goto_4
    sget-object v2, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    sget-object v3, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->LOAD_AD_API:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    iget-object v6, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    const/4 v7, 0x0

    const/16 v8, 0xa

    const-wide/16 v4, 0x0

    invoke-static/range {v2 .. v8}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;JLcom/vungle/ads/internal/util/u;Ljava/lang/String;I)V

    .line 11
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_LOAD_TO_CALLBACK_ADO_DURATION_MS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 12
    new-instance v1, Lcom/vungle/ads/internal/n2;

    invoke-direct {v1, v0}, Lcom/vungle/ads/internal/n2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    iput-object v1, p0, Lcom/vungle/ads/internal/u;->j:Lcom/vungle/ads/internal/n2;

    .line 13
    invoke-virtual {v1}, Lcom/vungle/ads/internal/n2;->e()V

    .line 14
    iput-object p4, p0, Lcom/vungle/ads/internal/u;->f:Lcom/vungle/ads/internal/load/a;

    .line 15
    sget-object v0, Lcom/vungle/ads/VungleAds;->Companion:Lcom/vungle/ads/VungleAds$Companion;

    invoke-virtual {v0}, Lcom/vungle/ads/VungleAds$Companion;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 16
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/vungle/ads/internal/u;->b(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/VungleCSBData;Lcom/vungle/ads/internal/load/a;)V

    return-void

    .line 17
    :cond_7
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/vungle/ads/internal/u;->a(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/VungleCSBData;Lcom/vungle/ads/internal/load/a;)V

    return-void
.end method

.method public final d()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    return-object v0
.end method

.method public final e()Lcom/vungle/ads/internal/util/u;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    return-object v0
.end method

.method public final f()Lcom/vungle/ads/internal/model/w3;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->d:Lcom/vungle/ads/internal/model/w3;

    return-object v0
.end method

.method public final g()Lcom/vungle/ads/internal/s1;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->k:Lcom/vungle/ads/internal/s1;

    return-object v0
.end method

.method public final h()Lcom/vungle/ads/internal/s1;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->l:Lcom/vungle/ads/internal/s1;

    return-object v0
.end method

.method public final i()Z
    .locals 2

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    sget-object v1, Lcom/vungle/ads/internal/h;->d:Lcom/vungle/ads/internal/f;

    if-eq v0, v1, :cond_1

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    sget-object v1, Lcom/vungle/ads/internal/h;->e:Lcom/vungle/ads/internal/c;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public j()Lcom/vungle/ads/InvalidAdStateError;
    .locals 4

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    sget-object v1, Lcom/vungle/ads/internal/h;->d:Lcom/vungle/ads/internal/f;

    if-ne v0, v1, :cond_0

    new-instance v0, Lcom/vungle/ads/InvalidAdStateError;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_IS_PLAYING:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    const-string v2, "Current ad is playing"

    invoke-direct {v0, v1, v2}, Lcom/vungle/ads/InvalidAdStateError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    sget-object v1, Lcom/vungle/ads/internal/h;->e:Lcom/vungle/ads/internal/c;

    if-ne v0, v1, :cond_1

    new-instance v0, Lcom/vungle/ads/InvalidAdStateError;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_IS_PLAYING:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    const-string v2, "Current ad is playing, impression logged"

    invoke-direct {v0, v1, v2}, Lcom/vungle/ads/InvalidAdStateError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    return-object v0

    :cond_1
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    sget-object v1, Lcom/vungle/ads/internal/h;->c:Lcom/vungle/ads/internal/g;

    if-eq v0, v1, :cond_2

    new-instance v0, Lcom/vungle/ads/InvalidAdStateError;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->AD_NOT_LOADED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lcom/vungle/ads/internal/u;->b:Lcom/vungle/ads/internal/h;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " is not READY"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/vungle/ads/InvalidAdStateError;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;)V

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public final onFailure(Lcom/vungle/ads/VungleError;)V
    .locals 5

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/h;->g:Lcom/vungle/ads/internal/a;

    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/u;->a(Lcom/vungle/ads/internal/h;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->j:Lcom/vungle/ads/internal/n2;

    if-eqz v0, :cond_0

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/h1;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    invoke-virtual {v0}, Lcom/vungle/ads/internal/n2;->d()V

    sget-object v1, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    iget-object v2, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/vungle/ads/VungleError;->getCode()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v4, 0x2d

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/vungle/ads/VungleError;->getErrorMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v0, v2, v3}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/n2;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->f:Lcom/vungle/ads/internal/load/a;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    :cond_1
    return-void
.end method

.method public final onSuccess(Lcom/vungle/ads/internal/model/m0;)V
    .locals 5

    const-string v0, "advertisement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/vungle/ads/internal/u;->c:Lcom/vungle/ads/internal/model/m0;

    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    iget-object v1, p0, Lcom/vungle/ads/internal/u;->d:Lcom/vungle/ads/internal/model/w3;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lcom/vungle/ads/internal/ConfigManager;->b(Ljava/lang/String;)Lcom/vungle/ads/internal/model/w3;

    move-result-object v0

    if-eqz v0, :cond_1

    iput-object v0, p0, Lcom/vungle/ads/internal/u;->d:Lcom/vungle/ads/internal/model/w3;

    :cond_1
    invoke-virtual {p0, p1}, Lcom/vungle/ads/internal/u;->b(Lcom/vungle/ads/internal/model/m0;)V

    sget-object v0, Lcom/vungle/ads/internal/h;->c:Lcom/vungle/ads/internal/g;

    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/u;->a(Lcom/vungle/ads/internal/h;)V

    invoke-virtual {p0, p1}, Lcom/vungle/ads/internal/u;->a(Lcom/vungle/ads/internal/model/m0;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/u;->f:Lcom/vungle/ads/internal/load/a;

    if-eqz v0, :cond_2

    invoke-interface {v0, p1}, Lcom/vungle/ads/internal/load/a;->onSuccess(Lcom/vungle/ads/internal/model/m0;)V

    :cond_2
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->j:Lcom/vungle/ads/internal/n2;

    const/4 v1, 0x4

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/m0;->b()Z

    move-result v2

    if-nez v2, :cond_3

    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_LOAD_TO_CALLBACK_DURATION_MS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-virtual {v0, v2}, Lcom/vungle/ads/internal/h1;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    :cond_3
    invoke-virtual {v0}, Lcom/vungle/ads/internal/n2;->d()V

    sget-object v2, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    iget-object v3, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-static {v2, v0, v3, v1}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/n2;Lcom/vungle/ads/internal/util/u;I)V

    :cond_4
    iget-object v0, p0, Lcom/vungle/ads/internal/u;->i:Lcom/vungle/ads/internal/n2;

    if-eqz v0, :cond_6

    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/m0;->b()Z

    move-result v2

    if-nez v2, :cond_5

    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_REQUEST_TO_CALLBACK_DURATION_MS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-virtual {v0, v2}, Lcom/vungle/ads/internal/h1;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    :cond_5
    invoke-virtual {v0}, Lcom/vungle/ads/internal/n2;->d()V

    sget-object v2, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    iget-object v3, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-static {v2, v0, v3, v1}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/n2;Lcom/vungle/ads/internal/util/u;I)V

    iget-object v2, p0, Lcom/vungle/ads/internal/u;->a:Landroid/content/Context;

    sget-object v3, LOM0;->a:LOM0;

    new-instance v4, Lcom/vungle/ads/internal/r;

    invoke-direct {v4, v2}, Lcom/vungle/ads/internal/r;-><init>(Landroid/content/Context;)V

    invoke-static {v3, v4}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v2

    invoke-virtual {v0}, Lcom/vungle/ads/internal/n2;->c()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    const-string v3, "ad.loadDuration"

    invoke-static {p1, v3, v0, v1}, Lcom/vungle/ads/internal/model/m0;->a(Lcom/vungle/ads/internal/model/m0;Ljava/lang/String;Ljava/lang/String;I)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    new-instance v1, Lcom/vungle/ads/internal/network/p;

    invoke-direct {v1, v0}, Lcom/vungle/ads/internal/network/p;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Lcom/vungle/ads/internal/network/p;->b(Ljava/lang/String;)Lcom/vungle/ads/internal/network/p;

    move-result-object v0

    iget-object v1, p0, Lcom/vungle/ads/internal/u;->m:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/network/p;->a(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/internal/network/p;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/network/p;->a()Lcom/vungle/ads/internal/network/q;

    move-result-object v0

    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/vungle/ads/internal/network/r;

    invoke-static {v1, v0}, Lcom/vungle/ads/internal/network/r;->a(Lcom/vungle/ads/internal/network/r;Lcom/vungle/ads/internal/network/q;)V

    goto :goto_1

    :cond_6
    return-void
.end method
