.class public final Lcom/ironsource/F2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/G2;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lcom/ironsource/Zd;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/ironsource/Zd;)V
    .locals 1

    const-string v0, "encryptedAuctionResponse"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "providerName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/F2;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/ironsource/F2;->b:Lcom/ironsource/Zd;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 4

    invoke-static {}, Lcom/ironsource/A5;->b()Lcom/ironsource/A5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/A5;->c()Ljava/lang/String;

    move-result-object v0

    const-string v1, "getMediationKey(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/ironsource/Ja;

    new-instance v2, Lcom/ironsource/U4;

    iget-object v3, p0, Lcom/ironsource/F2;->a:Ljava/lang/String;

    invoke-direct {v2, v3, v0}, Lcom/ironsource/U4;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lcom/ironsource/Ja;-><init>(Lcom/ironsource/kf;)V

    :try_start_0
    invoke-virtual {v1}, Lcom/ironsource/Ja;->b()Lorg/json/JSONObject;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_0

    check-cast v0, Lorg/json/JSONObject;

    sget-object v1, Lcom/ironsource/D2;->h:Lcom/ironsource/D2$b;

    iget-object v2, p0, Lcom/ironsource/F2;->b:Lcom/ironsource/Zd;

    invoke-interface {v2}, Lcom/ironsource/Zd;->value()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Lcom/ironsource/D2$b;->a(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    instance-of v0, v1, Ljava/lang/IllegalArgumentException;

    if-eqz v0, :cond_1

    new-instance v0, Lcom/ironsource/r8;

    sget-object v1, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    invoke-virtual {v1}, Lcom/ironsource/K5;->d()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ironsource/r8;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    return-object v0

    :cond_1
    new-instance v0, Lcom/ironsource/r8;

    sget-object v1, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    invoke-virtual {v1}, Lcom/ironsource/K5;->h()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ironsource/r8;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    return-object v0
.end method
