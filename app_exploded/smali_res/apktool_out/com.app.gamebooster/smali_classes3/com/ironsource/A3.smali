.class public final Lcom/ironsource/A3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/m1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/A3$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/d4;

.field private final b:Lcom/ironsource/de;

.field private final c:Lcom/ironsource/mediationsdk/IronSource$a;


# direct methods
.method public constructor <init>(Lcom/ironsource/d4;Lcom/ironsource/de;Lcom/ironsource/mediationsdk/IronSource$a;)V
    .locals 1

    const-string v0, "adFormatConfigurations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adFormat"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/A3;->a:Lcom/ironsource/d4;

    iput-object p2, p0, Lcom/ironsource/A3;->b:Lcom/ironsource/de;

    iput-object p3, p0, Lcom/ironsource/A3;->c:Lcom/ironsource/mediationsdk/IronSource$a;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/Zd;)Lcom/ironsource/H9;
    .locals 5

    const-string v0, "providerName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/A3;->b:Lcom/ironsource/de;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Lcom/ironsource/Zd;->value()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/de;->b(Ljava/lang/String;)Lcom/ironsource/mediationsdk/model/NetworkSettings;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object v0, p0, Lcom/ironsource/A3;->c:Lcom/ironsource/mediationsdk/IronSource$a;

    sget-object v2, Lcom/ironsource/A3$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v2, v0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_2

    const/4 v2, 0x2

    if-eq v0, v2, :cond_1

    const/4 v2, 0x3

    if-eq v0, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/ironsource/A3;->a:Lcom/ironsource/d4;

    invoke-virtual {v0}, Lcom/ironsource/d4;->f()Lcom/ironsource/ye;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v1, Lcom/ironsource/pe;

    new-instance v2, Lcom/ironsource/k1;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getRewardedVideoSettings()Lorg/json/JSONObject;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/A3;->c:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-direct {v2, p1, v3, v4}, Lcom/ironsource/k1;-><init>(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/IronSource$a;)V

    invoke-direct {v1, v2, v0}, Lcom/ironsource/pe;-><init>(Lcom/ironsource/k1;Lcom/ironsource/ye;)V

    return-object v1

    :cond_1
    iget-object v0, p0, Lcom/ironsource/A3;->a:Lcom/ironsource/d4;

    invoke-virtual {v0}, Lcom/ironsource/d4;->d()Lcom/ironsource/X9;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v1, Lcom/ironsource/aa;

    new-instance v2, Lcom/ironsource/k1;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getInterstitialSettings()Lorg/json/JSONObject;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/A3;->c:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-direct {v2, p1, v3, v4}, Lcom/ironsource/k1;-><init>(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/IronSource$a;)V

    invoke-direct {v1, v2, v0}, Lcom/ironsource/aa;-><init>(Lcom/ironsource/k1;Lcom/ironsource/X9;)V

    return-object v1

    :cond_2
    iget-object v0, p0, Lcom/ironsource/A3;->a:Lcom/ironsource/d4;

    invoke-virtual {v0}, Lcom/ironsource/d4;->c()Lcom/ironsource/l3;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v1, Lcom/ironsource/q3;

    new-instance v2, Lcom/ironsource/k1;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getBannerSettings()Lorg/json/JSONObject;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/A3;->c:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-direct {v2, p1, v3, v4}, Lcom/ironsource/k1;-><init>(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/IronSource$a;)V

    invoke-direct {v1, v2, v0}, Lcom/ironsource/q3;-><init>(Lcom/ironsource/k1;Lcom/ironsource/l3;)V

    :cond_3
    :goto_0
    return-object v1
.end method
