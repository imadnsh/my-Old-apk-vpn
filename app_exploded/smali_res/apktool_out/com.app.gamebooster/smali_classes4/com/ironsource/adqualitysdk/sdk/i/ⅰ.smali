.class public final Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ﭸ:Ljava/lang/String;

.field public static final ﮉ:Ljava/lang/String;

.field public static final ﮌ:Ljava/lang/String;


# instance fields
.field public final ﮐ:Lorg/json/JSONObject;

.field public ﱟ:Lorg/json/JSONObject;

.field public final ﱡ:Ljava/lang/String;

.field public final ﺙ:Ljava/lang/String;

.field public final ﻏ:Ljava/lang/String;

.field public final ﻐ:Ljava/lang/String;

.field public final ﻛ:Ljava/lang/String;

.field public final ｋ:Ljava/lang/String;

.field public final ﾇ:Ljava/util/ArrayList;

.field public final ﾒ:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "3WADxA==\n"

    const-string v1, "uRRnsD5/raE=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﮌ:Ljava/lang/String;

    const-string v0, "HqiqSQ==\n"

    const-string v1, "etzMKkwcUeE=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﮉ:Ljava/lang/String;

    const-string v0, "3FeZ\n"

    const-string v1, "vSP1h1FtXbY=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﭸ:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "xBcGCWkg0ODIEQ8JfyvW5M4dHAk=\n"

    const-string v1, "p3hrJwhOtJI=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "QDz+3JWYKVpWN/jFk4Vj\n"

    const-string v2, "IVKarvrxTXQ=\n"

    invoke-static {v1, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﾒ:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﾇ:Ljava/util/ArrayList;

    const-string v0, "py3HCMpbNkamK4RUxls/TLYrxEGNfDVkqyDDZ8d0OF2tNMNS2g==\n"

    const-string v1, "xEKqJqM1Wyk=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "uX1gg6YtkAi4eyPMqzDTFb98aci9KpMA9Ftj4KAhlCa+U27ZpjWUE6M=\n"

    const-string v2, "2hINrc9D/Wc=\n"

    invoke-static {v1, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "XnaO30DUcAlQfI7GXMVmGkRtydtb0G9GfnfUykDCdwFDcMHDc9J3AUFw1NY=\n"

    const-string v3, "NxmgrzKxA2g=\n"

    invoke-static {v2, v3}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "t5v9mngQp8C5kf2DZAGx062Aup5jFLiPq539o2QBsdOtgLqeYxS44L2AupxjAa0=\n"

    const-string v4, "3vTT6gp11KE=\n"

    invoke-static {v3, v4}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const-string v1, "R/oj\n"

    const-string v2, "MIxTjmBDEEs=\n"

    invoke-static {v1, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ｋ:Ljava/lang/String;

    const-string v1, "gng2Vw==\n"

    const-string v2, "9Q5FMzTW4Tw=\n"

    invoke-static {v1, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﻛ:Ljava/lang/String;

    const-string v1, "K5Ih\n"

    const-string v2, "QvFR+TcNJI8=\n"

    invoke-static {v1, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﻐ:Ljava/lang/String;

    const-string v1, "AFmNtA==\n"

    const-string v2, "aTr+0Kb0YF4=\n"

    invoke-static {v1, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﻏ:Ljava/lang/String;

    const-string v1, "rNRp\n"

    const-string/jumbo v2, "yqARDtBUsI4=\n"

    invoke-static {v1, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﺙ:Ljava/lang/String;

    const-string v1, "0XVf\n"

    const-string v2, "tAEnzSiZBAE=\n"

    invoke-static {v1, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱡ:Ljava/lang/String;

    const-string v1, "oburDQ==\n"

    const-string/jumbo v2, "yNrbeTVKOH4=\n"

    invoke-static {v1, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱟ:Lorg/json/JSONObject;

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﮐ:Lorg/json/JSONObject;

    :try_start_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﮐ:Lorg/json/JSONObject;

    const-string v3, "J2s=\n"

    const-string v4, "VQf6RJlpx40=\n"

    invoke-static {v3, v4}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :cond_0
    return-void
.end method
