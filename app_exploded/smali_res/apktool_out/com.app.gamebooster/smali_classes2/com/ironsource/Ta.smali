.class public final Lcom/ironsource/Ta;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/R2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Ta$a;
    }
.end annotation


# static fields
.field public static final o:Lcom/ironsource/Ta$a;


# instance fields
.field private final a:Ljava/util/UUID;

.field private final b:Ljava/lang/String;

.field private final c:Lcom/ironsource/n3;

.field private final d:LpN0;

.field private final e:Lcom/ironsource/x0;

.field private final f:Lcom/ironsource/p9;

.field private final g:Lcom/ironsource/h9;

.field private final h:Lcom/unity3d/mediation/LevelPlayAdSize;

.field private i:LqN0;

.field private final j:Ljava/lang/String;

.field private k:Lcom/ironsource/Qa;

.field private l:Ljava/lang/Boolean;

.field private m:Lcom/ironsource/Cd;

.field private n:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/Ta$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/Ta$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/Ta;->o:Lcom/ironsource/Ta$a;

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;Ljava/lang/String;Lcom/ironsource/n3;LpN0;Lcom/ironsource/x0;Lcom/ironsource/p9;)V
    .locals 1

    const-string v0, "adId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bannerContainer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adTools"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "impressionDataListenerHolder"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/Ta;->a:Ljava/util/UUID;

    .line 3
    iput-object p2, p0, Lcom/ironsource/Ta;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/ironsource/Ta;->c:Lcom/ironsource/n3;

    .line 5
    iput-object p4, p0, Lcom/ironsource/Ta;->d:LpN0;

    .line 6
    iput-object p5, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    .line 7
    iput-object p6, p0, Lcom/ironsource/Ta;->f:Lcom/ironsource/p9;

    .line 8
    sget-object p1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {p1}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object p1

    invoke-interface {p1}, Lcom/ironsource/Y7;->D()Lcom/ironsource/h9;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/Ta;->g:Lcom/ironsource/h9;

    .line 9
    iget-object p1, p4, LpN0;->a:Lcom/unity3d/mediation/LevelPlayAdSize;

    if-nez p1, :cond_0

    .line 10
    sget-object p1, Lcom/unity3d/mediation/LevelPlayAdSize;->BANNER:Lcom/unity3d/mediation/LevelPlayAdSize;

    :cond_0
    iput-object p1, p0, Lcom/ironsource/Ta;->h:Lcom/unity3d/mediation/LevelPlayAdSize;

    .line 11
    const-string p1, ""

    iput-object p1, p0, Lcom/ironsource/Ta;->j:Ljava/lang/String;

    .line 12
    new-instance p1, LX42;

    const/4 p2, 0x3

    invoke-direct {p1, p0, p2}, LX42;-><init>(Lcom/ironsource/Ta;I)V

    invoke-virtual {p5, p1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/UUID;Ljava/lang/String;Lcom/ironsource/n3;LpN0;Lcom/ironsource/x0;Lcom/ironsource/p9;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p8, p7, 0x1

    if-eqz p8, :cond_0

    .line 13
    sget-object p1, Lcom/ironsource/L7;->a:Lcom/ironsource/L7;

    invoke-virtual {p1}, Lcom/ironsource/L7;->a()Ljava/util/UUID;

    move-result-object p1

    :cond_0
    and-int/lit8 p8, p7, 0x10

    if-eqz p8, :cond_1

    .line 14
    new-instance p5, Lcom/ironsource/x0;

    sget-object p8, Lcom/ironsource/mediationsdk/IronSource$a;->d:Lcom/ironsource/mediationsdk/IronSource$a;

    sget-object v0, Lcom/ironsource/M0$b;->a:Lcom/ironsource/M0$b;

    invoke-direct {p5, p8, v0}, Lcom/ironsource/x0;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/M0$b;)V

    :cond_1
    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_2

    .line 15
    new-instance p6, Lcom/ironsource/p9;

    invoke-direct {p6, p5}, Lcom/ironsource/p9;-><init>(Lcom/ironsource/x0;)V

    :cond_2
    move-object p7, p5

    move-object p8, p6

    move-object p5, p3

    move-object p6, p4

    move-object p3, p1

    move-object p4, p2

    move-object p2, p0

    .line 16
    invoke-direct/range {p2 .. p8}, Lcom/ironsource/Ta;-><init>(Ljava/util/UUID;Ljava/lang/String;Lcom/ironsource/n3;LpN0;Lcom/ironsource/x0;Lcom/ironsource/p9;)V

    return-void
.end method

.method private final a()Lcom/ironsource/Qa;
    .locals 13
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    .line 15
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    iget-object v1, p0, Lcom/ironsource/Ta;->j:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/ironsource/x0;->a(Ljava/lang/String;)Lcom/ironsource/Cd;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/Ta;->m:Lcom/ironsource/Cd;

    .line 16
    iget-object v0, p0, Lcom/ironsource/Ta;->c:Lcom/ironsource/n3;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 17
    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_0

    .line 18
    invoke-static {}, Lcom/ironsource/environment/ContextProvider;->getInstance()Lcom/ironsource/environment/ContextProvider;

    move-result-object v1

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v1, v0}, Lcom/ironsource/environment/ContextProvider;->updateActivity(Landroid/app/Activity;)V

    .line 19
    :cond_0
    new-instance v2, Lcom/ironsource/a3;

    .line 20
    iget-object v3, p0, Lcom/ironsource/Ta;->a:Ljava/util/UUID;

    .line 21
    iget-object v4, p0, Lcom/ironsource/Ta;->b:Ljava/lang/String;

    .line 22
    iget-object v5, p0, Lcom/ironsource/Ta;->m:Lcom/ironsource/Cd;

    const/4 v0, 0x0

    const-string v1, "bannerPlacement"

    if-eqz v5, :cond_2

    .line 23
    iget-object v6, p0, Lcom/ironsource/Ta;->h:Lcom/unity3d/mediation/LevelPlayAdSize;

    .line 24
    iget-object v7, p0, Lcom/ironsource/Ta;->g:Lcom/ironsource/h9;

    invoke-interface {v7}, Lcom/ironsource/h9;->a()Lcom/ironsource/kg;

    move-result-object v9

    .line 25
    iget-object v7, p0, Lcom/ironsource/Ta;->d:LpN0;

    .line 26
    iget-object v10, v7, LpN0;->b:Ljava/lang/Double;

    const/16 v11, 0x30

    const/4 v12, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    .line 27
    invoke-direct/range {v2 .. v12}, Lcom/ironsource/a3;-><init>(Ljava/util/UUID;Ljava/lang/String;Lcom/ironsource/Cd;Lcom/unity3d/mediation/LevelPlayAdSize;Ljava/lang/Boolean;Ljava/lang/Long;Lcom/ironsource/kg;Ljava/lang/Double;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    iget-object v3, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    invoke-virtual {v3}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v8

    move-object v4, v2

    new-instance v2, Lcom/ironsource/K0;

    iget-object v3, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    const/4 v6, 0x4

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/ironsource/K0;-><init>(Lcom/ironsource/x0;Lcom/ironsource/g0;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v3, v2

    move-object v2, v4

    invoke-virtual {v8, v3}, Lcom/ironsource/P5;->a(Lcom/ironsource/L0;)V

    .line 29
    iget-object v3, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    invoke-virtual {v2}, Lcom/ironsource/a3;->i()Lcom/unity3d/mediation/LevelPlayAdSize;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/ironsource/x0;->a(Lcom/unity3d/mediation/LevelPlayAdSize;)Lcom/ironsource/mediationsdk/ISBannerSize;

    move-result-object v3

    .line 30
    iget-object v4, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    invoke-virtual {v4}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v4

    .line 31
    new-instance v5, Lcom/ironsource/p3;

    iget-object v6, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    iget-object v7, p0, Lcom/ironsource/Ta;->m:Lcom/ironsource/Cd;

    if-eqz v7, :cond_1

    invoke-virtual {v7}, Lcom/ironsource/D3;->c()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v6, v3, v0}, Lcom/ironsource/p3;-><init>(Lcom/ironsource/x0;Lcom/ironsource/mediationsdk/ISBannerSize;Ljava/lang/String;)V

    .line 32
    invoke-virtual {v4, v5}, Lcom/ironsource/P5;->a(Lcom/ironsource/L0;)V

    move-object v4, v2

    .line 33
    new-instance v2, Lcom/ironsource/Qa;

    move-object v5, v4

    .line 34
    iget-object v4, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    iget-object v6, p0, Lcom/ironsource/Ta;->c:Lcom/ironsource/n3;

    iget-object v7, p0, Lcom/ironsource/Ta;->f:Lcom/ironsource/p9;

    move-object v3, p0

    .line 35
    invoke-direct/range {v2 .. v7}, Lcom/ironsource/Qa;-><init>(Lcom/ironsource/R2;Lcom/ironsource/x0;Lcom/ironsource/a3;Lcom/ironsource/n3;Lcom/ironsource/p9;)V

    return-object v2

    .line 36
    :cond_1
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    .line 37
    :cond_2
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0
.end method

.method private static final a(Lcom/ironsource/Ta;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/ironsource/n;

    sget-object v2, Lcom/ironsource/mediationsdk/IronSource$a;->d:Lcom/ironsource/mediationsdk/IronSource$a;

    iget-object v3, p0, Lcom/ironsource/Ta;->a:Ljava/util/UUID;

    iget-object v4, p0, Lcom/ironsource/Ta;->b:Ljava/lang/String;

    invoke-direct {v1, v2, v3, v4}, Lcom/ironsource/n;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;Ljava/lang/String;)V

    .line 3
    invoke-virtual {v0, v1}, Lcom/ironsource/P5;->a(Lcom/ironsource/L0;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/Ta;->d:LpN0;

    .line 5
    iget-object v0, v0, LpN0;->b:Ljava/lang/Double;

    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    iget-object p0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    invoke-virtual {p0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/P5;->f()Lcom/ironsource/pd;

    move-result-object p0

    invoke-virtual {p0, v0, v1}, Lcom/ironsource/pd;->a(D)V

    :cond_0
    return-void
.end method

.method private static final a(Lcom/ironsource/Ta;Lcom/ironsource/Qa;)V
    .locals 0

    .line 13
    iget-object p0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    invoke-virtual {p0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/P5;->f()Lcom/ironsource/pd;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/pd;->b()V

    .line 14
    invoke-virtual {p1}, Lcom/ironsource/Qa;->d()V

    return-void
.end method

.method private static final a(Lcom/ironsource/Ta;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 0

    .line 12
    iget-object p0, p0, Lcom/ironsource/Ta;->f:Lcom/ironsource/p9;

    invoke-virtual {p0, p1}, Lcom/ironsource/p9;->a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Ta;LqN0;)V
    .locals 0

    .line 9
    iput-object p1, p0, Lcom/ironsource/Ta;->i:LqN0;

    return-void
.end method

.method private static final a(LnN0;Lcom/ironsource/Ta;)V
    .locals 3

    .line 44
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LevelPlayBannerAdViewListener.onBannerAdLoadFailed() error: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 45
    iget-object p1, p1, Lcom/ironsource/Ta;->i:LqN0;

    if-eqz p1, :cond_0

    invoke-interface {p1, p0}, LqN0;->onAdLoadFailed(LnN0;)V

    :cond_0
    return-void
.end method

.method private static final a(LoN0;Lcom/ironsource/Ta;)V
    .locals 3

    .line 51
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LevelPlayBannerAdViewListener.onBannerAdClicked() adInfo: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 52
    iget-object p1, p1, Lcom/ironsource/Ta;->i:LqN0;

    if-eqz p1, :cond_0

    invoke-interface {p1, p0}, LqN0;->onAdClicked(LoN0;)V

    :cond_0
    return-void
.end method

.method private static final a(LoN0;LnN0;Lcom/ironsource/Ta;)V
    .locals 3

    .line 47
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LevelPlayBannerAdViewListener.onBannerAdDisplayFailed() adInfo "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " error: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 50
    iget-object p2, p2, Lcom/ironsource/Ta;->i:LqN0;

    if-eqz p2, :cond_0

    invoke-interface {p2, p0, p1}, LqN0;->onAdDisplayFailed(LoN0;LnN0;)V

    :cond_0
    return-void
.end method

.method private static final a(ZLoN0;Lcom/ironsource/Ta;)V
    .locals 3

    .line 39
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LevelPlayBannerAdViewListener.onBannerAdLoaded() isReload: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p0, " adInfo: "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 41
    invoke-virtual {v0, p0}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 42
    iget-object p0, p2, Lcom/ironsource/Ta;->i:LqN0;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, LqN0;->onAdLoaded(LoN0;)V

    :cond_0
    return-void
.end method

.method private static final b(Lcom/ironsource/Ta;)V
    .locals 9

    .line 3
    iget-boolean v0, p0, Lcom/ironsource/Ta;->n:Z

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-nez v0, :cond_0

    .line 4
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object p0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    const-string v3, "Banner not loaded"

    invoke-static {p0, v3, v2, v1, v2}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Ta;->k:Lcom/ironsource/Qa;

    if-nez v0, :cond_1

    .line 6
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object p0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    const-string v3, "Banner already destroyed"

    invoke-static {p0, v3, v2, v1, v2}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-void

    .line 7
    :cond_1
    iget-object v3, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v4, LX42;

    const/4 v0, 0x2

    invoke-direct {v4, p0, v0}, LX42;-><init>(Lcom/ironsource/Ta;I)V

    const/4 v7, 0x2

    const/4 v8, 0x0

    const-wide/16 v5, 0x0

    invoke-static/range {v3 .. v8}, Lcom/ironsource/Kb;->a(Lcom/ironsource/Kb;Ljava/lang/Runnable;JILjava/lang/Object;)V

    .line 8
    iget-object v0, p0, Lcom/ironsource/Ta;->k:Lcom/ironsource/Qa;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/ironsource/Qa;->c()V

    .line 9
    :cond_2
    iput-object v2, p0, Lcom/ironsource/Ta;->k:Lcom/ironsource/Qa;

    .line 10
    iput-object v2, p0, Lcom/ironsource/Ta;->l:Ljava/lang/Boolean;

    .line 11
    iput-object v2, p0, Lcom/ironsource/Ta;->i:LqN0;

    .line 12
    iget-object p0, p0, Lcom/ironsource/Ta;->f:Lcom/ironsource/p9;

    invoke-virtual {p0}, Lcom/ironsource/p9;->b()V

    return-void
.end method

.method private static final b(Lcom/ironsource/Ta;Lcom/ironsource/Qa;)V
    .locals 0

    .line 13
    iget-object p0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    invoke-virtual {p0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/P5;->f()Lcom/ironsource/pd;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/pd;->c()V

    .line 14
    invoke-virtual {p1}, Lcom/ironsource/Qa;->f()V

    return-void
.end method

.method private static final b(LoN0;Lcom/ironsource/Ta;)V
    .locals 3

    .line 16
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LevelPlayBannerAdViewListener.onBannerAdDisplayed() adInfo: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 17
    iget-object p1, p1, Lcom/ironsource/Ta;->i:LqN0;

    if-eqz p1, :cond_0

    invoke-interface {p1, p0}, LqN0;->onAdDisplayed(LoN0;)V

    :cond_0
    return-void
.end method

.method private static final c(Lcom/ironsource/Ta;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ta;->c:Lcom/ironsource/n3;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 3
    iget-object v0, p0, Lcom/ironsource/Ta;->c:Lcom/ironsource/n3;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object p0, p0, Lcom/ironsource/Ta;->c:Lcom/ironsource/n3;

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_1
    return-void
.end method

.method private static final c(LoN0;Lcom/ironsource/Ta;)V
    .locals 3

    .line 4
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LevelPlayBannerAdViewListener.onBannerAdLeftApplication() adInfo: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 6
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 7
    iget-object p1, p1, Lcom/ironsource/Ta;->i:LqN0;

    if-eqz p1, :cond_0

    invoke-interface {p1, p0}, LqN0;->onAdLeftApplication(LoN0;)V

    :cond_0
    return-void
.end method

.method private static final d(Lcom/ironsource/Ta;)V
    .locals 4

    .line 2
    iget-boolean v0, p0, Lcom/ironsource/Ta;->n:Z

    if-eqz v0, :cond_0

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object p0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    const-string v1, "Banner load already called"

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p0, v1, v3, v2, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/ironsource/Ta;->n:Z

    .line 5
    invoke-direct {p0}, Lcom/ironsource/Ta;->h()Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    .line 6
    :cond_1
    invoke-direct {p0}, Lcom/ironsource/Ta;->a()Lcom/ironsource/Qa;

    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/ironsource/Ta;->k:Lcom/ironsource/Qa;

    .line 8
    iget-object p0, p0, Lcom/ironsource/Ta;->l:Ljava/lang/Boolean;

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_2

    .line 9
    invoke-virtual {v0}, Lcom/ironsource/Qa;->f()V

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Lcom/ironsource/Qa;->d()V

    .line 10
    :cond_3
    :goto_0
    invoke-virtual {v0}, Lcom/ironsource/Qa;->b()V

    return-void
.end method

.method private static final d(LoN0;Lcom/ironsource/Ta;)V
    .locals 3

    .line 12
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LevelPlayBannerAdViewListener.onBannerAdScreenDismissed() adInfo: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 15
    iget-object p1, p1, Lcom/ironsource/Ta;->i:LqN0;

    if-eqz p1, :cond_0

    invoke-interface {p1, p0}, LqN0;->onAdCollapsed(LoN0;)V

    :cond_0
    return-void
.end method

.method public static synthetic e(Lcom/ironsource/Ta;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/Ta;->a(Lcom/ironsource/Ta;)V

    return-void
.end method

.method private static final e(LoN0;Lcom/ironsource/Ta;)V
    .locals 3

    .line 4
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LevelPlayBannerAdViewListener.onBannerAdScreenPresented() adInfo: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 6
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 7
    iget-object p1, p1, Lcom/ironsource/Ta;->i:LqN0;

    if-eqz p1, :cond_0

    invoke-interface {p1, p0}, LqN0;->onAdExpanded(LoN0;)V

    :cond_0
    return-void
.end method

.method public static synthetic f(LoN0;LnN0;Lcom/ironsource/Ta;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ironsource/Ta;->a(LoN0;LnN0;Lcom/ironsource/Ta;)V

    return-void
.end method

.method public static synthetic g(Lcom/ironsource/Ta;Lcom/ironsource/Qa;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/Ta;->b(Lcom/ironsource/Ta;Lcom/ironsource/Qa;)V

    return-void
.end method

.method public static synthetic h(Lcom/ironsource/Ta;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/Ta;->b(Lcom/ironsource/Ta;)V

    return-void
.end method

.method private final h()Z
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ta;->b:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    const-string v2, "toString(...)"

    if-nez v0, :cond_0

    .line 3
    new-instance v0, LnN0;

    .line 4
    iget-object v3, p0, Lcom/ironsource/Ta;->a:Ljava/util/UUID;

    invoke-virtual {v3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v2, p0, Lcom/ironsource/Ta;->b:Ljava/lang/String;

    const/16 v4, 0x270

    .line 6
    const-string v5, "Ad unit ID should be specified"

    invoke-direct {v0, v4, v3, v2, v5}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p0, v0}, Lcom/ironsource/Ta;->a(LnN0;)V

    return v1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    invoke-virtual {v0}, Lcom/ironsource/Kb;->a()Z

    move-result v0

    if-nez v0, :cond_1

    .line 9
    new-instance v0, LnN0;

    .line 10
    iget-object v3, p0, Lcom/ironsource/Ta;->a:Ljava/util/UUID;

    invoke-virtual {v3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v2, p0, Lcom/ironsource/Ta;->b:Ljava/lang/String;

    const/16 v4, 0x271

    .line 12
    const-string v5, "load must be called after init success callback"

    invoke-direct {v0, v4, v3, v2, v5}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    invoke-virtual {p0, v0}, Lcom/ironsource/Ta;->a(LnN0;)V

    return v1

    .line 14
    :cond_1
    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->f()Lcom/ironsource/Y8;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y8;->a()Lcom/ironsource/mb;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 15
    iget-object v3, p0, Lcom/ironsource/Ta;->b:Ljava/lang/String;

    sget-object v4, LmN0;->b:LmN0;

    invoke-virtual {v0, v3, v4}, Lcom/ironsource/mb;->a(Ljava/lang/String;LmN0;)Z

    move-result v0

    const/4 v3, 0x1

    if-ne v0, v3, :cond_2

    return v3

    .line 16
    :cond_2
    iget-object v0, p0, Lcom/ironsource/Ta;->i:LqN0;

    if-eqz v0, :cond_3

    .line 17
    new-instance v3, LnN0;

    .line 18
    iget-object v4, p0, Lcom/ironsource/Ta;->a:Ljava/util/UUID;

    invoke-virtual {v4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    iget-object v2, p0, Lcom/ironsource/Ta;->b:Ljava/lang/String;

    const/16 v5, 0x272

    .line 20
    const-string v6, "Invalid ad unit id"

    invoke-direct {v3, v5, v4, v2, v6}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    invoke-interface {v0, v3}, LqN0;->onAdLoadFailed(LnN0;)V

    :cond_3
    return v1
.end method

.method public static synthetic i(LoN0;Lcom/ironsource/Ta;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/Ta;->c(LoN0;Lcom/ironsource/Ta;)V

    return-void
.end method

.method public static synthetic j(LoN0;Lcom/ironsource/Ta;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/Ta;->b(LoN0;Lcom/ironsource/Ta;)V

    return-void
.end method

.method public static synthetic k(LoN0;Lcom/ironsource/Ta;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/Ta;->a(LoN0;Lcom/ironsource/Ta;)V

    return-void
.end method

.method public static synthetic l(LoN0;Lcom/ironsource/Ta;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Ta;->e(LoN0;Lcom/ironsource/Ta;)V

    return-void
.end method

.method public static synthetic m(Lcom/ironsource/Ta;LqN0;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Ta;->a(Lcom/ironsource/Ta;LqN0;)V

    return-void
.end method

.method public static synthetic n(Lcom/ironsource/Ta;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/Ta;->c(Lcom/ironsource/Ta;)V

    return-void
.end method

.method public static synthetic o(LnN0;Lcom/ironsource/Ta;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Ta;->a(LnN0;Lcom/ironsource/Ta;)V

    return-void
.end method

.method public static synthetic p(Lcom/ironsource/Ta;Lcom/ironsource/Qa;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Ta;->a(Lcom/ironsource/Ta;Lcom/ironsource/Qa;)V

    return-void
.end method

.method public static synthetic q(Lcom/ironsource/Ta;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Ta;->a(Lcom/ironsource/Ta;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void
.end method

.method public static synthetic r(LoN0;Lcom/ironsource/Ta;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Ta;->d(LoN0;Lcom/ironsource/Ta;)V

    return-void
.end method

.method public static synthetic s(ZLoN0;Lcom/ironsource/Ta;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/Ta;->a(ZLoN0;Lcom/ironsource/Ta;)V

    return-void
.end method

.method public static synthetic t(Lcom/ironsource/Ta;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/Ta;->d(Lcom/ironsource/Ta;)V

    return-void
.end method


# virtual methods
.method public final a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 3

    .line 10
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayBannerAdView.setImpressionDataListener()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LQI1;

    const/16 v2, 0x10

    invoke-direct {v1, v2, p0, p1}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(LnN0;)V
    .locals 3

    if-eqz p1, :cond_0

    .line 43
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LQI1;

    const/16 v2, 0xf

    invoke-direct {v1, v2, p1, p0}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public a(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LZ42;

    const/4 v2, 0x1

    invoke-direct {v1, p1, p0, v2}, LZ42;-><init>(LoN0;Lcom/ironsource/Ta;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(LoN0;LnN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 46
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, Lqs1;

    const/4 v2, 0x5

    invoke-direct {v1, p1, p2, p0, v2}, Lqs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public a(LoN0;Z)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, La52;

    const/4 v2, 0x0

    invoke-direct {v1, p2, p1, p0, v2}, La52;-><init>(ZLjava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final a(LqN0;)V
    .locals 3

    .line 7
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayBannerAdView.setBannerListener()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LQI1;

    const/16 v2, 0x11

    invoke-direct {v1, v2, p0, p1}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayBannerAdView.destroyBanner()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LX42;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LX42;-><init>(Lcom/ironsource/Ta;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public b(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LZ42;

    const/4 v2, 0x4

    invoke-direct {v1, p1, p0, v2}, LZ42;-><init>(LoN0;Lcom/ironsource/Ta;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final c()Ljava/util/UUID;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Ta;->a:Ljava/util/UUID;

    return-object v0
.end method

.method public c(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LZ42;

    const/4 v2, 0x3

    invoke-direct {v1, p1, p0, v2}, LZ42;-><init>(LoN0;Lcom/ironsource/Ta;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final d()Lcom/unity3d/mediation/LevelPlayAdSize;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Ta;->h:Lcom/unity3d/mediation/LevelPlayAdSize;

    return-object v0
.end method

.method public d(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LZ42;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v2}, LZ42;-><init>(LoN0;Lcom/ironsource/Ta;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ta;->b:Ljava/lang/String;

    return-object v0
.end method

.method public e(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LZ42;

    const/4 v2, 0x2

    invoke-direct {v1, p1, p0, v2}, LZ42;-><init>(LoN0;Lcom/ironsource/Ta;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final f()LqN0;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ta;->i:LqN0;

    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ta;->j:Ljava/lang/String;

    return-object v0
.end method

.method public final i()V
    .locals 3

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayBannerAdView.loadAd()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v1, LX42;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LX42;-><init>(Lcom/ironsource/Ta;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final j()V
    .locals 4

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayBannerAdView.pauseAutoRefresh()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/Ta;->k:Lcom/ironsource/Qa;

    if-eqz v0, :cond_0

    .line 4
    iget-object v1, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v2, LY42;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v0, v3}, LY42;-><init>(Lcom/ironsource/Ta;Lcom/ironsource/Qa;I)V

    invoke-virtual {v1, v2}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void

    .line 5
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/ironsource/Ta;->l:Ljava/lang/Boolean;

    return-void
.end method

.method public final k()V
    .locals 4

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayBannerAdView.resumeAutoRefresh()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/Ta;->k:Lcom/ironsource/Qa;

    if-eqz v0, :cond_0

    .line 4
    iget-object v1, p0, Lcom/ironsource/Ta;->e:Lcom/ironsource/x0;

    new-instance v2, LY42;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v0, v3}, LY42;-><init>(Lcom/ironsource/Ta;Lcom/ironsource/Qa;I)V

    invoke-virtual {v1, v2}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void

    .line 5
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/ironsource/Ta;->l:Ljava/lang/Boolean;

    return-void
.end method
