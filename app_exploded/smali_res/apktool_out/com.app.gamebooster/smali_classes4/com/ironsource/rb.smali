.class public final Lcom/ironsource/rb;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/Y7;

.field private final b:Lcom/ironsource/ob;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/ironsource/ob$b;Lcom/ironsource/x0;Lcom/ironsource/u6;Lcom/ironsource/Y7;Lcom/ironsource/E4;Lcom/ironsource/L7;Lcom/ironsource/f1;)V
    .locals 11

    move-object/from16 v8, p5

    const-string v0, "adUnitId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adTools"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adControllerFactory"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "provider"

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentTimeProvider"

    move-object/from16 v9, p6

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "idFactory"

    move-object/from16 v10, p7

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitValidator"

    move-object/from16 v6, p8

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v8, p0, Lcom/ironsource/rb;->a:Lcom/ironsource/Y7;

    new-instance v0, Lcom/ironsource/ob;

    sget-object v1, LmN0;->c:LmN0;

    invoke-direct {p0}, Lcom/ironsource/rb;->a()Lcom/ironsource/G0;

    move-result-object v7

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v10}, Lcom/ironsource/ob;-><init>(LmN0;Ljava/lang/String;Lcom/ironsource/ob$b;Lcom/ironsource/x0;Lcom/ironsource/u6;Lcom/ironsource/f1;Lcom/ironsource/G0;Lcom/ironsource/Y7;Lcom/ironsource/E4;Lcom/ironsource/L7;)V

    iput-object v0, p0, Lcom/ironsource/rb;->b:Lcom/ironsource/ob;

    return-void
.end method

.method private final a()Lcom/ironsource/G0;
    .locals 1

    .line 8
    new-instance v0, Lcom/ironsource/rb$a;

    invoke-direct {v0, p0}, Lcom/ironsource/rb$a;-><init>(Lcom/ironsource/rb;)V

    return-object v0
.end method

.method public static final synthetic a(Lcom/ironsource/rb;)Lcom/ironsource/Y7;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/rb;->a:Lcom/ironsource/Y7;

    return-object p0
.end method


# virtual methods
.method public final a(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 3

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LevelPlayInterstitialAd.showAd() placementName: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/rb;->b:Lcom/ironsource/ob;

    invoke-virtual {v0, p1, p2}, Lcom/ironsource/ob;->a(Landroid/app/Activity;Ljava/lang/String;)V

    return-void
.end method

.method public final a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 2

    .line 4
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayInterstitialAd.setImpressionDataListener()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lcom/ironsource/rb;->b:Lcom/ironsource/ob;

    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void
.end method

.method public final a(LwN0;)V
    .locals 2

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayInterstitialAd.setListener()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/rb;->b:Lcom/ironsource/ob;

    if-eqz p1, :cond_0

    invoke-static {p1}, Lcom/ironsource/sb;->a(LwN0;)Lcom/ironsource/pb;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->a(Lcom/ironsource/pb;)V

    return-void
.end method

.method public final b()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/rb;->b:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final c()Z
    .locals 2

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayInterstitialAd.isAdReady()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/rb;->b:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->m()Z

    move-result v0

    return v0
.end method

.method public final d()V
    .locals 2

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "LevelPlayInterstitialAd.loadAd()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/rb;->b:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->n()V

    return-void
.end method
