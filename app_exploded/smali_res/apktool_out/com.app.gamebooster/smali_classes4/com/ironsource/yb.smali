.class public final Lcom/ironsource/yb;
.super Lcom/ironsource/Oa;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/qc;


# instance fields
.field private final d:Ljava/util/UUID;

.field private final e:Lcom/ironsource/wb;

.field private f:Lcom/ironsource/nc;

.field private g:Ljava/lang/String;

.field private h:Lcom/ironsource/Cd;

.field private i:Lcom/ironsource/Ab;

.field private j:Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

.field private k:Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;


# direct methods
.method public constructor <init>(Ljava/util/UUID;Lcom/ironsource/wb;)V
    .locals 3

    const-string v0, "adId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nativeAd"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/ironsource/x0;

    sget-object v1, Lcom/ironsource/mediationsdk/IronSource$a;->e:Lcom/ironsource/mediationsdk/IronSource$a;

    sget-object v2, Lcom/ironsource/M0$b;->a:Lcom/ironsource/M0$b;

    invoke-direct {v0, v1, v2}, Lcom/ironsource/x0;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/M0$b;)V

    invoke-direct {p0, v0}, Lcom/ironsource/Oa;-><init>(Lcom/ironsource/x0;)V

    .line 4
    iput-object p1, p0, Lcom/ironsource/yb;->d:Ljava/util/UUID;

    .line 5
    iput-object p2, p0, Lcom/ironsource/yb;->e:Lcom/ironsource/wb;

    .line 6
    const-string p1, ""

    iput-object p1, p0, Lcom/ironsource/yb;->g:Ljava/lang/String;

    .line 7
    invoke-virtual {p0}, Lcom/ironsource/Oa;->a()Lcom/ironsource/x0;

    move-result-object p1

    new-instance p2, LeB2;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, LeB2;-><init>(Lcom/ironsource/yb;I)V

    invoke-virtual {p1, p2}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/UUID;Lcom/ironsource/wb;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    .line 1
    sget-object p1, Lcom/ironsource/L7;->a:Lcom/ironsource/L7;

    invoke-virtual {p1}, Lcom/ironsource/L7;->a()Ljava/util/UUID;

    move-result-object p1

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ironsource/yb;-><init>(Ljava/util/UUID;Lcom/ironsource/wb;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/yb;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ironsource/Oa;->a()Lcom/ironsource/x0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    new-instance v1, Lcom/ironsource/n;

    sget-object v2, Lcom/ironsource/mediationsdk/IronSource$a;->e:Lcom/ironsource/mediationsdk/IronSource$a;

    iget-object v3, p0, Lcom/ironsource/yb;->d:Ljava/util/UUID;

    invoke-virtual {p0}, Lcom/ironsource/Oa;->b()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, v2, v3, p0}, Lcom/ironsource/n;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/P5;->a(Lcom/ironsource/L0;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/yb;Lcom/ironsource/Ab;)V
    .locals 0

    .line 3
    iput-object p1, p0, Lcom/ironsource/yb;->i:Lcom/ironsource/Ab;

    return-void
.end method

.method private static final a(Lcom/ironsource/yb;Ljava/lang/String;)V
    .locals 0

    .line 13
    iput-object p1, p0, Lcom/ironsource/yb;->g:Ljava/lang/String;

    return-void
.end method

.method private static final a(Lcom/ironsource/yb;LnN0;)V
    .locals 1

    .line 11
    iget-object v0, p0, Lcom/ironsource/yb;->i:Lcom/ironsource/Ab;

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/ironsource/yb;->e:Lcom/ironsource/wb;

    invoke-interface {v0, p0, p1}, Lcom/ironsource/Ab;->a(Lcom/ironsource/wb;LnN0;)V

    :cond_0
    return-void
.end method

.method private static final a(Lcom/ironsource/yb;LoN0;)V
    .locals 1

    .line 12
    iget-object v0, p0, Lcom/ironsource/yb;->i:Lcom/ironsource/Ab;

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/ironsource/yb;->e:Lcom/ironsource/wb;

    invoke-interface {v0, p0, p1}, Lcom/ironsource/Ab;->c(Lcom/ironsource/wb;LoN0;)V

    :cond_0
    return-void
.end method

.method private static final b(Lcom/ironsource/yb;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ironsource/yb;->f:Lcom/ironsource/nc;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/nc;->n()V

    .line 3
    iput-object v1, p0, Lcom/ironsource/yb;->i:Lcom/ironsource/Ab;

    return-void

    .line 4
    :cond_0
    const-string p0, "nativeAdController"

    invoke-static {p0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    move-exception p0

    .line 5
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 6
    sget-object p0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v0, "destroyNativeAd()"

    invoke-virtual {p0, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method private static final b(Lcom/ironsource/yb;LoN0;)V
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/ironsource/yb;->i:Lcom/ironsource/Ab;

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/ironsource/yb;->e:Lcom/ironsource/wb;

    invoke-interface {v0, p0, p1}, Lcom/ironsource/Ab;->b(Lcom/ironsource/wb;LoN0;)V

    :cond_0
    return-void
.end method

.method private static final c(Lcom/ironsource/yb;)V
    .locals 4

    invoke-virtual {p0}, Lcom/ironsource/Oa;->c()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/Oa;->a()Lcom/ironsource/x0;

    move-result-object p0

    const-string v2, "Native ad load already called"

    const/4 v3, 0x2

    invoke-static {p0, v2, v1, v3, v1}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-void

    :cond_0
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcom/ironsource/Oa;->a(Z)V

    invoke-virtual {p0}, Lcom/ironsource/yb;->d()Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object p0, p0, Lcom/ironsource/yb;->f:Lcom/ironsource/nc;

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Lcom/ironsource/nc;->o()V

    return-void

    :cond_2
    const-string p0, "nativeAdController"

    invoke-static {p0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method private final e()Lcom/ironsource/nc;
    .locals 4
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/ironsource/Oa;->a()Lcom/ironsource/x0;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/yb;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/ironsource/x0;->c(Ljava/lang/String;)Lcom/ironsource/Cd;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/yb;->h:Lcom/ironsource/Cd;

    .line 3
    new-instance v0, Lcom/ironsource/xc;

    .line 4
    iget-object v1, p0, Lcom/ironsource/yb;->d:Ljava/util/UUID;

    .line 5
    invoke-virtual {p0}, Lcom/ironsource/Oa;->b()Ljava/lang/String;

    move-result-object v2

    .line 6
    iget-object v3, p0, Lcom/ironsource/yb;->h:Lcom/ironsource/Cd;

    if-eqz v3, :cond_0

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/ironsource/xc;-><init>(Ljava/util/UUID;Ljava/lang/String;Lcom/ironsource/Cd;)V

    .line 8
    invoke-virtual {p0, v0}, Lcom/ironsource/Oa;->a(Lcom/ironsource/g0;)V

    .line 9
    new-instance v1, Lcom/ironsource/nc;

    invoke-virtual {p0}, Lcom/ironsource/Oa;->a()Lcom/ironsource/x0;

    move-result-object v2

    invoke-direct {v1, p0, v2, v0}, Lcom/ironsource/nc;-><init>(Lcom/ironsource/qc;Lcom/ironsource/x0;Lcom/ironsource/xc;)V

    return-object v1

    .line 10
    :cond_0
    const-string v0, "placement"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public static synthetic e(Lcom/ironsource/yb;LoN0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/yb;->b(Lcom/ironsource/yb;LoN0;)V

    return-void
.end method

.method public static synthetic f(Lcom/ironsource/yb;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/yb;->a(Lcom/ironsource/yb;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic g(Lcom/ironsource/yb;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/yb;->c(Lcom/ironsource/yb;)V

    return-void
.end method

.method public static synthetic h(Lcom/ironsource/yb;LoN0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/yb;->a(Lcom/ironsource/yb;LoN0;)V

    return-void
.end method

.method public static synthetic i(Lcom/ironsource/yb;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/yb;->a(Lcom/ironsource/yb;)V

    return-void
.end method

.method public static synthetic j(Lcom/ironsource/yb;Lcom/ironsource/Ab;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/yb;->a(Lcom/ironsource/yb;Lcom/ironsource/Ab;)V

    return-void
.end method

.method public static synthetic k(Lcom/ironsource/yb;LnN0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/yb;->a(Lcom/ironsource/yb;LnN0;)V

    return-void
.end method

.method public static synthetic l(Lcom/ironsource/yb;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/yb;->b(Lcom/ironsource/yb;)V

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/Ab;)V
    .locals 2

    .line 2
    new-instance v0, LaB2;

    const/4 v1, 0x4

    invoke-direct {v0, v1, p0, p1}, LaB2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/ironsource/Oa;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(LoN0;)V
    .locals 2

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 5
    new-instance v0, Lcom/ironsource/kc;

    invoke-direct {v0}, Lcom/ironsource/kc;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/ironsource/yb;->f:Lcom/ironsource/nc;

    if-eqz v1, :cond_0

    invoke-virtual {v1, v0}, Lcom/ironsource/nc;->a(Lcom/ironsource/kc;)V

    .line 7
    invoke-virtual {v0}, Lcom/ironsource/kc;->a()Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/yb;->j:Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

    .line 8
    invoke-virtual {v0}, Lcom/ironsource/kc;->b()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/yb;->k:Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;

    .line 9
    new-instance v0, LfB2;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, LfB2;-><init>(Lcom/ironsource/yb;LoN0;I)V

    invoke-virtual {p0, v0}, Lcom/ironsource/Oa;->b(Ljava/lang/Runnable;)V

    return-void

    .line 10
    :cond_0
    const-string p1, "nativeAdController"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final b(Ljava/lang/String;)V
    .locals 2

    const-string v0, "placementName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    new-instance v0, LaB2;

    const/4 v1, 0x3

    invoke-direct {v0, v1, p0, p1}, LaB2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/ironsource/Oa;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public b(LoN0;)V
    .locals 2

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v0, LfB2;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LfB2;-><init>(Lcom/ironsource/yb;LoN0;I)V

    invoke-virtual {p0, v0}, Lcom/ironsource/Oa;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public d()Z
    .locals 1

    invoke-direct {p0}, Lcom/ironsource/yb;->e()Lcom/ironsource/nc;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/yb;->f:Lcom/ironsource/nc;

    const/4 v0, 0x1

    return v0
.end method

.method public final f()V
    .locals 3

    .line 2
    invoke-virtual {p0}, Lcom/ironsource/Oa;->a()Lcom/ironsource/x0;

    move-result-object v0

    new-instance v1, LeB2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LeB2;-><init>(Lcom/ironsource/yb;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final g()Ljava/util/UUID;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/yb;->d:Ljava/util/UUID;

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/yb;->j:Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface;->getAdvertiser()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/yb;->j:Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface;->getBody()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/yb;->j:Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface;->getCallToAction()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final k()Lcom/ironsource/xb$a;
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/ironsource/yb;->j:Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface;->getIcon()Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface$Image;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/ironsource/xb$a;

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface$Image;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface$Image;->getUri()Landroid/net/Uri;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lcom/ironsource/xb$a;-><init>(Landroid/graphics/drawable/Drawable;Landroid/net/Uri;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final l()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/yb;->k:Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;

    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/yb;->j:Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface;->getTitle()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final n()V
    .locals 3

    invoke-virtual {p0}, Lcom/ironsource/Oa;->a()Lcom/ironsource/x0;

    move-result-object v0

    new-instance v1, LeB2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, LeB2;-><init>(Lcom/ironsource/yb;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onNativeAdLoadFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 3

    new-instance v0, LnN0;

    iget-object v1, p0, Lcom/ironsource/yb;->d:Ljava/util/UUID;

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/ironsource/Oa;->b()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, p1, v1, v2}, LnN0;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;Ljava/lang/String;Ljava/lang/String;)V

    new-instance p1, LaB2;

    const/4 v1, 0x2

    invoke-direct {p1, v1, p0, v0}, LaB2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Lcom/ironsource/Oa;->b(Ljava/lang/Runnable;)V

    return-void
.end method
