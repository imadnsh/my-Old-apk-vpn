.class public final Lcom/ironsource/if;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/jf;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Lcom/ironsource/u7$a;)Lcom/ironsource/Je;
    .locals 2

    .line 69
    invoke-interface {p1}, Lcom/ironsource/u7$a;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x816

    goto :goto_0

    :cond_0
    const/16 v0, 0x83e

    .line 70
    :goto_0
    new-instance v1, Lcom/ironsource/Je;

    invoke-interface {p1}, Lcom/ironsource/u7$a;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, v0, p1}, Lcom/ironsource/Je;-><init>(ILjava/lang/String;)V

    return-object v1
.end method

.method private final a(Landroid/content/Context;Lcom/ironsource/bf;Lcom/ironsource/Qe;)Lcom/ironsource/Ve;
    .locals 10

    const-string v0, "HTTP init request failed: "

    const/16 v1, 0x820

    .line 12
    :try_start_0
    invoke-interface {p2, p1}, Lcom/ironsource/bf;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    .line 13
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 14
    invoke-interface {p2, p1}, Lcom/ironsource/bf;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    .line 15
    invoke-static {}, Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;->getLogger()Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;

    move-result-object v3

    .line 16
    sget-object v4, Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;

    .line 17
    const-string v5, "using custom identifier"

    const/4 v6, 0x1

    .line 18
    invoke-virtual {v3, v4, v5, v6}, Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;->log(Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;Ljava/lang/String;I)V

    :cond_0
    move-object v5, v2

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p1, v0

    goto/16 :goto_3

    .line 19
    :goto_0
    invoke-interface {p2}, Lcom/ironsource/bf;->c()Lcom/ironsource/ua;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lcom/ironsource/ua;->f()Ljava/util/ArrayList;

    move-result-object v2

    :goto_1
    move-object v8, v2

    goto :goto_2

    :cond_1
    const/4 v2, 0x0

    goto :goto_1

    .line 20
    :goto_2
    invoke-virtual {p3}, Lcom/ironsource/Qe;->d()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p3}, Lcom/ironsource/Qe;->f()Ljava/lang/String;

    move-result-object v4

    const/4 v7, 0x1

    const/4 v9, 0x0

    const/4 v6, 0x0

    move-object v2, p1

    .line 21
    invoke-static/range {v2 .. v9}, Lcom/ironsource/nf;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)Ljava/lang/String;

    move-result-object p1

    .line 22
    invoke-static {}, Lcom/ironsource/y9;->a()Lorg/json/JSONObject;

    move-result-object v3

    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "toString(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    invoke-static {p1, v3}, Lcom/ironsource/s7;->a(Ljava/lang/String;Ljava/lang/String;)Lcom/ironsource/u7;

    move-result-object p1

    .line 24
    instance-of v3, p1, Lcom/ironsource/u7$a;

    if-eqz v3, :cond_2

    .line 25
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    move-object p3, p1

    check-cast p3, Lcom/ironsource/u7$a;

    invoke-interface {p3}, Lcom/ironsource/u7$a;->a()Ljava/lang/String;

    move-result-object p3

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    .line 26
    check-cast p1, Lcom/ironsource/u7$a;

    invoke-direct {p0, p1}, Lcom/ironsource/if;->a(Lcom/ironsource/u7$a;)Lcom/ironsource/Je;

    move-result-object p1

    .line 27
    new-instance p2, Lcom/ironsource/Ve$a;

    invoke-direct {p2, p1}, Lcom/ironsource/Ve$a;-><init>(Lcom/ironsource/Je;)V

    return-object p2

    .line 28
    :cond_2
    instance-of v0, p1, Lcom/ironsource/u7$b;

    if-eqz v0, :cond_7

    .line 29
    check-cast p1, Lcom/ironsource/u7$b;

    invoke-virtual {p1}, Lcom/ironsource/u7$b;->d()Ljava/lang/String;

    move-result-object p1

    .line 30
    invoke-interface {p2}, Lcom/ironsource/bf;->d()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 31
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v3, "encrypt"

    invoke-virtual {v0, v3}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 32
    invoke-static {p1}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    .line 33
    const-string p1, "response"

    invoke-virtual {v3, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 34
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_3

    .line 35
    const-string p1, "encryptedResponse is empty - return null"

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    .line 36
    new-instance p1, Lcom/ironsource/Je;

    .line 37
    const-string p2, "noResponseKey"

    const/16 p3, 0x834

    .line 38
    invoke-direct {p1, p3, p2}, Lcom/ironsource/Je;-><init>(ILjava/lang/String;)V

    .line 39
    new-instance p2, Lcom/ironsource/Ve$a;

    invoke-direct {p2, p1}, Lcom/ironsource/Ve$a;-><init>(Lcom/ironsource/Je;)V

    return-object p2

    .line 40
    :cond_3
    const-string v4, "compression"

    const/4 v5, 0x0

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v3

    .line 41
    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p0, p1, v3}, Lcom/ironsource/if;->a(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p1

    .line 42
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_4

    .line 43
    const-string p1, "encoded response invalid - return null"

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    .line 44
    invoke-interface {p2}, Lcom/ironsource/bf;->g()V

    .line 45
    new-instance p1, Lcom/ironsource/Je;

    .line 46
    const-string p2, "decryptionFailed"

    const/16 p3, 0x82a

    .line 47
    invoke-direct {p1, p3, p2}, Lcom/ironsource/Je;-><init>(ILjava/lang/String;)V

    .line 48
    new-instance p2, Lcom/ironsource/Ve$a;

    invoke-direct {p2, p1}, Lcom/ironsource/Ve$a;-><init>(Lcom/ironsource/Je;)V

    return-object p2

    .line 49
    :cond_4
    new-instance p2, Lcom/ironsource/lf;

    invoke-virtual {p3}, Lcom/ironsource/Qe;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3}, Lcom/ironsource/Qe;->f()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, v2, v0, p3, p1}, Lcom/ironsource/lf;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    sget-object p1, Lcom/ironsource/lf$a;->d:Lcom/ironsource/lf$a;

    invoke-virtual {p2, p1}, Lcom/ironsource/lf;->a(Lcom/ironsource/lf$a;)V

    .line 51
    invoke-virtual {p2}, Lcom/ironsource/lf;->q()Z

    move-result p1

    if-nez p1, :cond_6

    .line 52
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string p3, "response invalid - return null"

    invoke-virtual {p1, p3}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    .line 53
    new-instance p1, Lcom/ironsource/Je;

    invoke-virtual {p2}, Lcom/ironsource/lf;->e()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_5

    const-string p2, "Unknown"

    :cond_5
    invoke-direct {p1, v1, p2}, Lcom/ironsource/Je;-><init>(ILjava/lang/String;)V

    .line 54
    new-instance p2, Lcom/ironsource/Ve$a;

    invoke-direct {p2, p1}, Lcom/ironsource/Ve$a;-><init>(Lcom/ironsource/Je;)V

    return-object p2

    .line 55
    :cond_6
    new-instance p1, Lcom/ironsource/Re;

    invoke-direct {p1, p2}, Lcom/ironsource/Re;-><init>(Lcom/ironsource/lf;)V

    .line 56
    new-instance p2, Lcom/ironsource/Ve$b;

    invoke-direct {p2, p1}, Lcom/ironsource/Ve$b;-><init>(Lcom/ironsource/Re;)V

    return-object p2

    .line 57
    :cond_7
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    :goto_3
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 59
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "exception = "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    .line 60
    instance-of p1, p1, Lorg/json/JSONException;

    if-eqz p1, :cond_8

    .line 61
    new-instance p1, Lcom/ironsource/Je;

    const-string p2, "serverResponseIsNotValid"

    invoke-direct {p1, v1, p2}, Lcom/ironsource/Je;-><init>(ILjava/lang/String;)V

    goto :goto_4

    .line 62
    :cond_8
    new-instance p1, Lcom/ironsource/Je;

    const/16 p2, 0x1fe

    const-string p3, "internal error"

    invoke-direct {p1, p2, p3}, Lcom/ironsource/Je;-><init>(ILjava/lang/String;)V

    .line 63
    :goto_4
    new-instance p2, Lcom/ironsource/Ve$a;

    invoke-direct {p2, p1}, Lcom/ironsource/Ve$a;-><init>(Lcom/ironsource/Je;)V

    return-object p2
.end method

.method private final a(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 0

    if-eqz p2, :cond_0

    .line 64
    invoke-static {}, Lcom/ironsource/A5;->b()Lcom/ironsource/A5;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ironsource/A5;->c()Ljava/lang/String;

    move-result-object p2

    .line 65
    invoke-static {p2, p1}, Lcom/ironsource/ca;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 66
    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p1

    .line 67
    :cond_0
    invoke-static {}, Lcom/ironsource/A5;->b()Lcom/ironsource/A5;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ironsource/A5;->c()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, p1}, Lcom/ironsource/ca;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 68
    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p1
.end method

.method private final b(Landroid/content/Context;Lcom/ironsource/bf;Lcom/ironsource/Qe;)Lcom/ironsource/Ve;
    .locals 5

    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/if;->a(Landroid/content/Context;Lcom/ironsource/bf;Lcom/ironsource/Qe;)Lcom/ironsource/Ve;

    move-result-object v0

    instance-of v1, v0, Lcom/ironsource/Ve$a;

    if-eqz v1, :cond_0

    invoke-static {}, Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;->getLogger()Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;

    move-result-object v1

    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;

    const-string v3, "Null or invalid response. Trying to get cached response"

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v3, v4}, Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;->log(Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;Ljava/lang/String;I)V

    invoke-virtual {p3}, Lcom/ironsource/Qe;->d()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, p1, v1}, Lcom/ironsource/bf;->a(Landroid/content/Context;Ljava/lang/String;)Lcom/ironsource/lf;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/ironsource/lf;->q()Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v0, Lcom/ironsource/Re;

    invoke-direct {v0, p1}, Lcom/ironsource/Re;-><init>(Lcom/ironsource/lf;)V

    new-instance p1, Lcom/ironsource/Ve$b;

    invoke-direct {p1, v0}, Lcom/ironsource/Ve$b;-><init>(Lcom/ironsource/Re;)V

    invoke-virtual {p3}, Lcom/ironsource/Qe;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3}, Lcom/ironsource/Qe;->f()Ljava/lang/String;

    move-result-object p3

    invoke-static {v0, p3}, Lcom/ironsource/mediationsdk/utils/ErrorBuilder;->buildUsingCachedConfigurationError(Ljava/lang/String;Ljava/lang/String;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p3

    invoke-static {}, Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;->getLogger()Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;

    move-result-object v0

    invoke-virtual {p1}, Lcom/ironsource/Ve$b;->b()Lcom/ironsource/Re;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, ": "

    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    const/4 v1, 0x1

    invoke-virtual {v0, v2, p3, v1}, Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;->log(Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;Ljava/lang/String;I)V

    invoke-interface {p2}, Lcom/ironsource/bf;->b()V

    return-object p1

    :cond_0
    return-object v0
.end method


# virtual methods
.method public a(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/bf;Lcom/ironsource/Oe;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "request"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tools"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p2}, Lcom/ironsource/Qe;->f()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    const-string v1, "userId"

    invoke-interface {p3, v1, v0}, Lcom/ironsource/bf;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2}, Lcom/ironsource/Qe;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "appKey"

    invoke-interface {p3, v1, v0}, Lcom/ironsource/bf;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-interface {p3}, Lcom/ironsource/bf;->i()Lcom/ironsource/na;

    move-result-object v0

    invoke-virtual {p2}, Lcom/ironsource/Qe;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/na;->i(Ljava/lang/String;)V

    .line 4
    invoke-interface {p3}, Lcom/ironsource/bf;->h()V

    .line 5
    invoke-direct {p0, p1, p3, p2}, Lcom/ironsource/if;->b(Landroid/content/Context;Lcom/ironsource/bf;Lcom/ironsource/Qe;)Lcom/ironsource/Ve;

    move-result-object p1

    .line 6
    instance-of p2, p1, Lcom/ironsource/Ve$b;

    if-eqz p2, :cond_1

    .line 7
    new-instance p2, Lcom/ironsource/He;

    check-cast p1, Lcom/ironsource/Ve$b;

    invoke-virtual {p1}, Lcom/ironsource/Ve$b;->b()Lcom/ironsource/Re;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/ironsource/He;-><init>(Lcom/ironsource/Re;)V

    .line 8
    invoke-interface {p4, p2}, Lcom/ironsource/Oe;->a(Lcom/ironsource/He;)V

    return-void

    .line 9
    :cond_1
    instance-of p2, p1, Lcom/ironsource/Ve$a;

    if-eqz p2, :cond_2

    .line 10
    check-cast p1, Lcom/ironsource/Ve$a;

    invoke-virtual {p1}, Lcom/ironsource/Ve$a;->b()Lcom/ironsource/Je;

    move-result-object p1

    invoke-interface {p4, p1}, Lcom/ironsource/Oe;->a(Lcom/ironsource/Je;)V

    return-void

    .line 11
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method
