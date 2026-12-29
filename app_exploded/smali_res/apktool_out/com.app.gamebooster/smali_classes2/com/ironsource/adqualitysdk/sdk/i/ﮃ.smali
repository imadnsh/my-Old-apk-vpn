.class public final Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic ﻐ:Lcom/ironsource/adqualitysdk/sdk/i/לּ;

.field public final synthetic ﻛ:I

.field public final synthetic ｋ:J

.field public final synthetic ﾇ:Z

.field public final synthetic ﾒ:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lcom/ironsource/adqualitysdk/sdk/i/לּ;Lorg/json/JSONObject;ZJI)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ﻐ:Lcom/ironsource/adqualitysdk/sdk/i/לּ;

    iput-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ﾒ:Lorg/json/JSONObject;

    iput-boolean p3, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ﾇ:Z

    iput-wide p4, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ｋ:J

    iput p6, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ﻛ:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ﻐ:Lcom/ironsource/adqualitysdk/sdk/i/לּ;

    iget-object v2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ﾒ:Lorg/json/JSONObject;

    iget-boolean v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ﾇ:Z

    iget-wide v3, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ｋ:J

    iget v5, p0, Lcom/ironsource/adqualitysdk/sdk/i/ﮃ;->ﻛ:I

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/ｲ;->ﾇ()Lcom/ironsource/adqualitysdk/sdk/i/ｲ;

    move-result-object v6

    monitor-enter v6

    :try_start_0
    iget-boolean v7, v6, Lcom/ironsource/adqualitysdk/sdk/i/ｲ;->ﻐ:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v6

    if-eqz v7, :cond_0

    return-void

    :cond_0
    :try_start_1
    iget-wide v6, v1, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﱡ:J

    const-wide/16 v8, 0x0

    cmp-long v6, v6, v8

    if-lez v6, :cond_1

    cmp-long v6, v3, v8

    if-lez v6, :cond_1

    const-string/jumbo v6, "xnJP\n"

    const-string v7, "rxY7HKEQmfM=\n"

    invoke-static {v6, v7}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-wide v7, v1, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﱡ:J

    sub-long/2addr v3, v7

    invoke-virtual {v2, v6, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    goto :goto_0

    :catch_0
    move-exception v0

    move-object v6, v0

    goto :goto_1

    :cond_1
    :goto_0
    iget v3, v1, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﱟ:I

    if-lez v3, :cond_2

    if-lez v5, :cond_2

    const-string v3, "EXxYaw==\n"

    const-string v4, "eBE1Dx7P/4w=\n"

    invoke-static {v3, v4}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget v4, v1, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﱟ:I

    sub-int/2addr v5, v4

    invoke-virtual {v2, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    :cond_2
    const-string v3, "0/4N0n4=\n"

    const-string v4, "tZF/sRuV4eQ=\n"

    invoke-static {v3, v4}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :goto_1
    sget-object v3, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﭖ:Ljava/lang/String;

    const-string v0, "0Vn93MYjlQT9R+va2mTXBeR05t3dd6gS+0b/39F3klHkSvbf22KT\n"

    const-string v4, "lCuPs7QD93E=\n"

    invoke-static {v0, v4}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v4, v3

    invoke-static/range {v3 .. v8}, Lcom/ironsource/adqualitysdk/sdk/i/Λ;->ﾒ(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/ironsource/adqualitysdk/sdk/i/ᑉ;Z)V

    :goto_2
    iget-object v0, v1, Lcom/ironsource/adqualitysdk/sdk/i/לּ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/Ϛ;

    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/Ϛ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ε;

    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ε;->ｋ:Lcom/ironsource/adqualitysdk/sdk/i/ч;

    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ч;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/Ξ;

    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/Ξ;->ﺙ:Lcom/ironsource/adqualitysdk/sdk/i/ｲ;

    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ｲ;->ﭴ:Lcom/ironsource/adqualitysdk/sdk/i/ᘦ;

    const-string v1, "HgAjXmxoa+EJHxFHbmRr2w==\n"

    const-string v3, "anB8NwIBH74=\n"

    invoke-static {v1, v3}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/adqualitysdk/sdk/i/ᘦ;->ﾒ(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v6

    throw v0
.end method
