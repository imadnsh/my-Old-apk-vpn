.class public final Lcom/ironsource/adqualitysdk/sdk/i/亅;
.super Lcom/ironsource/adqualitysdk/sdk/i/ι;
.source "SourceFile"


# instance fields
.field public final synthetic ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ノ;

.field public final synthetic ｋ:Lorg/json/JSONObject;

.field public final synthetic ﾇ:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/ironsource/adqualitysdk/sdk/i/ノ;Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/亅;->ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ノ;

    iput-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/亅;->ﾇ:Ljava/lang/String;

    iput-object p3, p0, Lcom/ironsource/adqualitysdk/sdk/i/亅;->ｋ:Lorg/json/JSONObject;

    invoke-direct {p0}, Lcom/ironsource/adqualitysdk/sdk/i/ι;-><init>()V

    return-void
.end method


# virtual methods
.method public final ﾒ()V
    .locals 4

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/亅;->ﻛ:Lcom/ironsource/adqualitysdk/sdk/i/ノ;

    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/亅;->ﾇ:Ljava/lang/String;

    iget-object v2, p0, Lcom/ironsource/adqualitysdk/sdk/i/亅;->ｋ:Lorg/json/JSONObject;

    iget-boolean v3, v0, Lcom/ironsource/adqualitysdk/sdk/i/ノ;->ﻏ:Z

    if-eqz v3, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ノ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ە;

    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ە;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ｲ;

    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ｲ;->ﭴ:Lcom/ironsource/adqualitysdk/sdk/i/ᘦ;

    if-nez v0, :cond_1

    sget-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ｲ;->爫:Ljava/lang/String;

    invoke-static {v1}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "VG2muaiEjbcAI+Tt6ZmJtQ13oK7715+4ByOnovzXi6sRYr2o7A==\n"

    const-string v3, "dAPJzYj36Nk=\n"

    invoke-static {v2, v3}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/i/Λ;->ﻛ(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-virtual {v0, v1, v2}, Lcom/ironsource/adqualitysdk/sdk/i/ᘦ;->ﾒ(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void
.end method
