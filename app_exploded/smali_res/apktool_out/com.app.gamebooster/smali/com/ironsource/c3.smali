.class public Lcom/ironsource/c3;
.super Lcom/ironsource/y0;
.source "SourceFile"


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/c3$a;
    }
.end annotation


# instance fields
.field private final i:Lcom/ironsource/p9;

.field private final j:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ironsource/f3;",
            ">;"
        }
    .end annotation
.end field

.field private final k:Lcom/ironsource/c3$a;

.field private final l:Lcom/ironsource/d3;


# direct methods
.method public constructor <init>(Lcom/ironsource/x0;Lcom/ironsource/d3;Lcom/ironsource/f3;Lcom/ironsource/p9;)V
    .locals 1

    const-string v0, "tools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "impressionDataListenerHolder"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/y0;-><init>(Lcom/ironsource/x0;Lcom/ironsource/F0;Lcom/ironsource/R0;)V

    iput-object p4, p0, Lcom/ironsource/c3;->i:Lcom/ironsource/p9;

    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ironsource/c3;->j:Ljava/lang/ref/WeakReference;

    new-instance p1, Lcom/ironsource/c3$a;

    invoke-direct {p1, p0}, Lcom/ironsource/c3$a;-><init>(Lcom/ironsource/c3;)V

    iput-object p1, p0, Lcom/ironsource/c3;->k:Lcom/ironsource/c3$a;

    iput-object p2, p0, Lcom/ironsource/c3;->l:Lcom/ironsource/d3;

    invoke-virtual {p0}, Lcom/ironsource/y0;->g()Lcom/ironsource/Cd;

    move-result-object p1

    sget-object p3, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance p4, Ljava/lang/StringBuilder;

    const-string v0, "placement = "

    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/ironsource/D3;->c()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p3

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    const/16 p2, 0x1fe

    goto :goto_2

    :cond_1
    :goto_0
    if-nez p1, :cond_2

    const-string p1, "placement is null"

    goto :goto_1

    :cond_2
    const-string p1, "placement name is empty"

    :goto_1
    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 p3, 0x1

    invoke-static {p1, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    const-string p3, "can\'t load banner - %s"

    invoke-static {p3, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Lcom/ironsource/d3;->B()Lcom/ironsource/a3;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object p2

    invoke-static {p2}, Lcom/ironsource/I0;->b(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result p2

    :goto_2
    if-eqz p1, :cond_3

    sget-object p3, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0, p1}, Lcom/ironsource/y0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    invoke-virtual {p0, p2, p1}, Lcom/ironsource/y0;->a(ILjava/lang/String;)V

    :cond_3
    return-void
.end method

.method private static final a(Lcom/ironsource/c3;Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;
    .locals 4

    const-string v0, "instanceData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInstancePayload"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lcom/ironsource/S2;

    .line 5
    new-instance v1, Lcom/ironsource/b1;

    invoke-virtual {p0}, Lcom/ironsource/y0;->f()Lcom/ironsource/b1;

    move-result-object v2

    sget-object v3, Lcom/ironsource/M0$b;->b:Lcom/ironsource/M0$b;

    invoke-direct {v1, v2, v3}, Lcom/ironsource/b1;-><init>(Lcom/ironsource/b1;Lcom/ironsource/M0$b;)V

    .line 6
    iget-object p0, p0, Lcom/ironsource/c3;->k:Lcom/ironsource/c3$a;

    .line 7
    invoke-direct {v0, v1, p1, p2, p0}, Lcom/ironsource/S2;-><init>(Lcom/ironsource/b1;Lcom/ironsource/B;Lcom/ironsource/H;Lcom/ironsource/U2;)V

    return-object v0
.end method

.method private final a(Lcom/ironsource/mediationsdk/ISBannerSize;)Lcom/ironsource/mediationsdk/ISBannerSize;
    .locals 1

    .line 8
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/ISBannerSize;->isSmart()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 9
    invoke-static {}, Lcom/ironsource/environment/ContextProvider;->getInstance()Lcom/ironsource/environment/ContextProvider;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/environment/ContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/ironsource/mediationsdk/AdapterUtils;->isLargeScreen(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 10
    invoke-static {}, Lcom/ironsource/mediationsdk/j;->a()Lcom/ironsource/mediationsdk/ISBannerSize;

    move-result-object p1

    return-object p1

    .line 11
    :cond_0
    sget-object p1, Lcom/ironsource/mediationsdk/ISBannerSize;->BANNER:Lcom/ironsource/mediationsdk/ISBannerSize;

    :cond_1
    return-object p1
.end method

.method public static final synthetic a(Lcom/ironsource/c3;)Lcom/ironsource/p9;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/c3;->i:Lcom/ironsource/p9;

    return-object p0
.end method

.method public static final synthetic b(Lcom/ironsource/c3;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/c3;->j:Ljava/lang/ref/WeakReference;

    return-object p0
.end method

.method public static synthetic l(Lcom/ironsource/c3;Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ironsource/c3;->a(Lcom/ironsource/c3;Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;

    move-result-object p0

    return-object p0
.end method

.method private final l()Lcom/ironsource/mediationsdk/ISBannerSize;
    .locals 2

    .line 2
    invoke-virtual {p0}, Lcom/ironsource/y0;->f()Lcom/ironsource/b1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/c3;->l:Lcom/ironsource/d3;

    invoke-virtual {v1}, Lcom/ironsource/d3;->B()Lcom/ironsource/a3;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/a3;->i()Lcom/unity3d/mediation/LevelPlayAdSize;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/x0;->a(Lcom/unity3d/mediation/LevelPlayAdSize;)Lcom/ironsource/mediationsdk/ISBannerSize;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public a()Lcom/ironsource/D;
    .locals 2

    .line 3
    new-instance v0, Lcl2;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, Lcl2;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method

.method public final a(Lcom/ironsource/Sg;Lcom/ironsource/H0;)V
    .locals 1

    const-string v0, "displayListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    new-instance v0, Lcom/ironsource/W2;

    invoke-direct {v0, p1}, Lcom/ironsource/W2;-><init>(Lcom/ironsource/Sg;)V

    invoke-virtual {p0, v0, p2}, Lcom/ironsource/y0;->a(Lcom/ironsource/J;Lcom/ironsource/H0;)V

    :cond_0
    return-void
.end method

.method public b()Lcom/ironsource/A0;
    .locals 3

    .line 2
    new-instance v0, Lcom/ironsource/j3;

    .line 3
    iget-object v1, p0, Lcom/ironsource/c3;->l:Lcom/ironsource/d3;

    invoke-virtual {v1}, Lcom/ironsource/d3;->B()Lcom/ironsource/a3;

    move-result-object v1

    invoke-direct {p0}, Lcom/ironsource/c3;->l()Lcom/ironsource/mediationsdk/ISBannerSize;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/ironsource/c3;->a(Lcom/ironsource/mediationsdk/ISBannerSize;)Lcom/ironsource/mediationsdk/ISBannerSize;

    move-result-object v2

    .line 4
    invoke-direct {v0, v1, v2}, Lcom/ironsource/j3;-><init>(Lcom/ironsource/g0;Lcom/ironsource/mediationsdk/ISBannerSize;)V

    return-object v0
.end method
