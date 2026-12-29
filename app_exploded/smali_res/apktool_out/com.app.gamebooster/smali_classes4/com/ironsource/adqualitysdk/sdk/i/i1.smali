.class public abstract Lcom/ironsource/adqualitysdk/sdk/i/i1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/h1;

.field public static ﺙ:Lcom/ironsource/adqualitysdk/sdk/i/h1;

.field public static ﻏ:Z

.field public static ﻐ:Z

.field public static ﻛ:Z

.field public static ｋ:Z

.field public static ﾇ:Z

.field public static final ﾒ:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "L5QXz5pTqqQMmBnq\n"

    const-string v1, "ePF1mfM23fE=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ:Ljava/lang/String;

    const/4 v0, 0x1

    sput-boolean v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾇ:Z

    sput-boolean v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ｋ:Z

    sput-boolean v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﻛ:Z

    const/4 v0, 0x0

    sput-boolean v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﻐ:Z

    sput-boolean v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﻏ:Z

    new-instance v0, Lcom/ironsource/adqualitysdk/sdk/i/h1;

    invoke-direct {v0}, Lcom/ironsource/adqualitysdk/sdk/i/h1;-><init>()V

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﺙ:Lcom/ironsource/adqualitysdk/sdk/i/h1;

    new-instance v0, Lcom/ironsource/adqualitysdk/sdk/i/h1;

    invoke-direct {v0}, Lcom/ironsource/adqualitysdk/sdk/i/h1;-><init>()V

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/h1;

    return-void
.end method

.method public static ﾇ(Landroid/webkit/WebView;)Landroid/webkit/WebViewClient;
    .locals 6

    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object v0

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾒ:Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v0

    const-string v0, "4+VyLA==\n"

    const-string v2, "hJIET7XlM0s=\n"

    invoke-static {v0, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-boolean v1, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ｋ:Z

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    :try_start_1
    sput-boolean v1, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ｋ:Z

    new-instance v3, Landroid/webkit/WebView;

    invoke-direct {v3, v0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    new-instance v0, Lcom/ironsource/adqualitysdk/sdk/i/P0;

    new-instance v4, Lcom/ironsource/adqualitysdk/sdk/i/c1;

    invoke-direct {v4}, Lcom/ironsource/adqualitysdk/sdk/i/c1;-><init>()V

    const/4 v5, 0x0

    invoke-direct {v0, v5, v4}, Lcom/ironsource/adqualitysdk/sdk/i/P0;-><init>(Landroid/webkit/WebViewClient;Landroid/webkit/WebViewClient;)V

    invoke-virtual {v3, v0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    invoke-virtual {v3}, Landroid/webkit/WebView;->getWebViewClient()Landroid/webkit/WebViewClient;

    move-result-object v3

    if-ne v0, v3, :cond_0

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    sput-boolean v2, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﻐ:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    sget-object v2, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ:Ljava/lang/String;

    const-string v3, "+ku8F4MXDn/aWqURn1BNftkZvRmcUk1A2luYEZRALnvWXKAM\n"

    const-string v4, "vznOePE3bRc=\n"

    invoke-static {v3, v4}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3, v0, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ﻤ;->ﾒ(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)V

    :cond_1
    :goto_1
    sget-boolean v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﻐ:Z

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/webkit/WebView;->getWebViewClient()Landroid/webkit/WebViewClient;

    move-result-object p0

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Landroid/content/Context;)V

    new-instance v0, Lcom/ironsource/adqualitysdk/sdk/i/f1;

    invoke-direct {v0}, Lcom/ironsource/adqualitysdk/sdk/i/f1;-><init>()V

    sget-object v1, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﺙ:Lcom/ironsource/adqualitysdk/sdk/i/h1;

    invoke-static {p0, v0, v1}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Landroid/webkit/WebView;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;Lcom/ironsource/adqualitysdk/sdk/i/h1;)Lcom/ironsource/adqualitysdk/sdk/i/ᓴ;

    move-result-object p0

    if-eqz p0, :cond_3

    check-cast p0, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;

    invoke-virtual {p0}, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;->ﾒ()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/webkit/WebViewClient;

    :goto_2
    return-object p0

    :cond_3
    new-instance p0, Ljava/lang/RuntimeException;

    const-string v0, "7V5Kgmc5DyuOV1aAZ3d/OsxnVot0FEQ2y19LzmU+TTPK\n"

    const-string v1, "rjE/7gNXKF8=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0

    :catchall_1
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static ﾒ(Landroid/webkit/WebView;)Landroid/webkit/WebChromeClient;
    .locals 5

    .line 3
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object v0

    .line 4
    monitor-enter v0

    .line 5
    :try_start_0
    iget-object v1, v0, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾒ:Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    .line 6
    const-string v0, "PCfgUw==\n"

    const-string v2, "W1CDMOPbBhE=\n"

    invoke-static {v0, v2}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 8
    sget-boolean v1, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﻛ:Z

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    .line 9
    sput-boolean v1, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﻛ:Z

    .line 10
    new-instance v3, Landroid/webkit/WebView;

    invoke-direct {v3, v0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    .line 11
    new-instance v0, Lcom/ironsource/adqualitysdk/sdk/i/H0;

    new-instance v4, Lcom/ironsource/adqualitysdk/sdk/i/d1;

    invoke-direct {v4}, Lcom/ironsource/adqualitysdk/sdk/i/d1;-><init>()V

    invoke-direct {v0, v4}, Lcom/ironsource/adqualitysdk/sdk/i/H0;-><init>(Landroid/webkit/WebChromeClient;)V

    .line 12
    invoke-virtual {v3, v0}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 13
    invoke-virtual {v3}, Landroid/webkit/WebView;->getWebChromeClient()Landroid/webkit/WebChromeClient;

    move-result-object v3

    if-ne v0, v3, :cond_0

    goto :goto_0

    :cond_0
    move v2, v1

    .line 14
    :goto_0
    sput-boolean v2, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﻏ:Z

    .line 15
    :cond_1
    sget-boolean v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﻏ:Z

    if-eqz v0, :cond_2

    .line 16
    invoke-virtual {p0}, Landroid/webkit/WebView;->getWebChromeClient()Landroid/webkit/WebChromeClient;

    move-result-object p0

    return-object p0

    .line 17
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Landroid/content/Context;)V

    .line 18
    new-instance v0, Lcom/ironsource/adqualitysdk/sdk/i/g1;

    invoke-direct {v0}, Lcom/ironsource/adqualitysdk/sdk/i/g1;-><init>()V

    .line 19
    sget-object v1, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/h1;

    invoke-static {p0, v0, v1}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Landroid/webkit/WebView;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;Lcom/ironsource/adqualitysdk/sdk/i/h1;)Lcom/ironsource/adqualitysdk/sdk/i/ᓴ;

    move-result-object p0

    if-eqz p0, :cond_3

    .line 20
    check-cast p0, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;

    invoke-virtual {p0}, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;->ﾒ()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/webkit/WebChromeClient;

    return-object p0

    .line 21
    :cond_3
    new-instance p0, Ljava/lang/RuntimeException;

    const-string v0, "4+y5bzn4cQ2A5aVtObYBHMLApHEy+zM6zOqpbSm2MBDF76g=\n"

    const-string v1, "oIPMA12WVnk=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0

    :catchall_0
    move-exception p0

    .line 22
    monitor-exit v0

    throw p0
.end method

.method public static declared-synchronized ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;
    .locals 2

    const-class v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;

    monitor-enter v0

    .line 1
    :try_start_0
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/ἴ;->ﱡ()Lcom/ironsource/adqualitysdk/sdk/i/ἴ;

    move-result-object v1

    check-cast v1, Lcom/ironsource/adqualitysdk/sdk/i/ἵ;

    .line 2
    iget-object v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/ἵ;->K:Lcom/ironsource/adqualitysdk/sdk/i/Z0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public static ﾒ(Landroid/webkit/WebView;Lcom/ironsource/adqualitysdk/sdk/i/ٲ;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;)Lcom/ironsource/adqualitysdk/sdk/i/h1;
    .locals 6

    .line 35
    new-instance v0, Lcom/ironsource/adqualitysdk/sdk/i/h1;

    invoke-direct {v0}, Lcom/ironsource/adqualitysdk/sdk/i/h1;-><init>()V

    .line 36
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object v1

    .line 37
    iget-object v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;

    .line 38
    iget-object v2, v1, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱟ:Lorg/json/JSONObject;

    .line 39
    iget-object v3, v1, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ｋ:Ljava/lang/String;

    iget-object v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﾒ:Ljava/util/List;

    sget-object v4, Lcom/ironsource/adqualitysdk/sdk/i/Ⅼ;->ﾒ:Ljava/lang/String;

    .line 40
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 41
    :cond_0
    invoke-static {v2}, Lcom/ironsource/adqualitysdk/sdk/i/Ⅼ;->ﾒ(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v1

    .line 42
    :goto_0
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object v2

    .line 43
    iget-object v2, v2, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;

    .line 44
    iget-object v3, v2, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱟ:Lorg/json/JSONObject;

    .line 45
    iget-object v2, v2, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﻛ:Ljava/lang/String;

    const/4 v4, 0x7

    invoke-virtual {v3, v2, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v2

    .line 46
    invoke-static {p0, p2, v1, v2}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Ljava/lang/Object;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;Ljava/util/List;I)Lcom/ironsource/adqualitysdk/sdk/i/ᓴ;

    move-result-object p0

    if-eqz p0, :cond_3

    .line 47
    check-cast p0, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;

    invoke-virtual {p0}, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;->ﾒ()Ljava/lang/Object;

    move-result-object p0

    const/4 v1, 0x1

    if-ne p0, p1, :cond_1

    .line 48
    iput-boolean v1, v0, Lcom/ironsource/adqualitysdk/sdk/i/h1;->ﾒ:Z

    return-object v0

    .line 49
    :cond_1
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object v2

    .line 50
    iget-object v2, v2, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;

    .line 51
    iget-object v3, v2, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱟ:Lorg/json/JSONObject;

    .line 52
    iget-object v4, v2, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﻐ:Ljava/lang/String;

    iget-object v2, v2, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﾇ:Ljava/util/ArrayList;

    .line 53
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v3

    if-nez v3, :cond_2

    goto :goto_1

    .line 54
    :cond_2
    invoke-static {v3}, Lcom/ironsource/adqualitysdk/sdk/i/Ⅼ;->ﾒ(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v2

    .line 55
    :goto_1
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object v3

    .line 56
    iget-object v3, v3, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;

    .line 57
    iget-object v4, v3, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱟ:Lorg/json/JSONObject;

    .line 58
    iget-object v3, v3, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﻏ:Ljava/lang/String;

    const/4 v5, 0x2

    invoke-virtual {v4, v3, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v3

    .line 59
    invoke-static {p0, p2, v2, v3}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Ljava/lang/Object;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;Ljava/util/List;I)Lcom/ironsource/adqualitysdk/sdk/i/ᓴ;

    move-result-object p0

    if-eqz p0, :cond_3

    .line 60
    check-cast p0, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;

    invoke-virtual {p0}, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;->ﾒ()Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p1, :cond_3

    .line 61
    iput-boolean v1, v0, Lcom/ironsource/adqualitysdk/sdk/i/h1;->ﾇ:Z

    :cond_3
    return-object v0
.end method

.method public static ﾒ(Landroid/webkit/WebView;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;Lcom/ironsource/adqualitysdk/sdk/i/h1;)Lcom/ironsource/adqualitysdk/sdk/i/ᓴ;
    .locals 4

    .line 78
    :try_start_0
    iget-boolean v0, p2, Lcom/ironsource/adqualitysdk/sdk/i/h1;->ﾒ:Z

    if-nez v0, :cond_0

    .line 79
    iget-boolean v0, p2, Lcom/ironsource/adqualitysdk/sdk/i/h1;->ﾇ:Z

    if-eqz v0, :cond_5

    .line 80
    :cond_0
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object v0

    .line 81
    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;

    .line 82
    iget-object v1, v0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱟ:Lorg/json/JSONObject;

    .line 83
    iget-object v2, v0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ｋ:Ljava/lang/String;

    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﾒ:Ljava/util/List;

    sget-object v3, Lcom/ironsource/adqualitysdk/sdk/i/Ⅼ;->ﾒ:Ljava/lang/String;

    .line 84
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_0

    .line 85
    :cond_1
    invoke-static {v1}, Lcom/ironsource/adqualitysdk/sdk/i/Ⅼ;->ﾒ(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v0

    .line 86
    :goto_0
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object v1

    .line 87
    iget-object v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;

    .line 88
    iget-object v2, v1, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱟ:Lorg/json/JSONObject;

    .line 89
    iget-object v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﻛ:Ljava/lang/String;

    const/4 v3, 0x7

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    .line 90
    invoke-static {p0, p1, v0, v1}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Ljava/lang/Object;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;Ljava/util/List;I)Lcom/ironsource/adqualitysdk/sdk/i/ᓴ;

    move-result-object p0

    .line 91
    iget-boolean p2, p2, Lcom/ironsource/adqualitysdk/sdk/i/h1;->ﾇ:Z

    if-eqz p2, :cond_4

    if-eqz p0, :cond_4

    .line 92
    move-object p2, p0

    check-cast p2, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;

    invoke-virtual {p2}, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;->ﾒ()Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_4

    .line 93
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    move-object v1, p0

    check-cast v1, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;

    .line 94
    iget-object v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/ᓭ;->ﾒ:Ljava/lang/reflect/Field;

    .line 95
    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_2

    .line 96
    :cond_2
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object p0

    .line 97
    iget-object p0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;

    .line 98
    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱟ:Lorg/json/JSONObject;

    .line 99
    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﻐ:Ljava/lang/String;

    iget-object p0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﾇ:Ljava/util/ArrayList;

    .line 100
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    if-nez v0, :cond_3

    goto :goto_1

    .line 101
    :cond_3
    invoke-static {v0}, Lcom/ironsource/adqualitysdk/sdk/i/Ⅼ;->ﾒ(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object p0

    .line 102
    :goto_1
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/Z0;

    move-result-object v0

    .line 103
    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ᘢ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;

    .line 104
    iget-object v1, v0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﱟ:Lorg/json/JSONObject;

    .line 105
    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ⅰ;->ﻏ:Ljava/lang/String;

    const/4 v2, 0x2

    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    .line 106
    invoke-static {p2, p1, p0, v0}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Ljava/lang/Object;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;Ljava/util/List;I)Lcom/ironsource/adqualitysdk/sdk/i/ᓴ;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    :goto_2
    return-object p0

    :catchall_0
    move-exception p0

    .line 107
    sget-object p1, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ:Ljava/lang/String;

    const-string p2, "W5m3bWsL0I5qn6xsfgvUh3eOq3Y5Td6Oco8=\n"

    const-string v0, "HuvFAhkrt+s=\n"

    invoke-static {p2, v0}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    invoke-static {p1, p2, p0, v0}, Lcom/ironsource/adqualitysdk/sdk/i/ﻤ;->ﾒ(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)V

    :cond_5
    const/4 p0, 0x0

    return-object p0
.end method

.method public static ﾒ(Ljava/lang/Object;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;Ljava/util/List;I)Lcom/ironsource/adqualitysdk/sdk/i/ᓴ;
    .locals 5

    .line 62
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/ᔥ;->ﾒ()Lcom/ironsource/adqualitysdk/sdk/i/ᔥ;

    move-result-object v0

    .line 63
    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ᔥ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ۃ;

    .line 64
    new-instance v1, Lcom/ironsource/adqualitysdk/sdk/i/e1;

    invoke-direct {v1, p2}, Lcom/ironsource/adqualitysdk/sdk/i/e1;-><init>(Ljava/util/List;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    new-instance v2, Lcom/ironsource/adqualitysdk/sdk/i/ๅ;

    invoke-direct {v2}, Lcom/ironsource/adqualitysdk/sdk/i/ๅ;-><init>()V

    .line 66
    iget-object v3, v2, Lcom/ironsource/adqualitysdk/sdk/i/ๅ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ᐞ;

    const/4 v4, -0x1

    .line 67
    iput v4, v3, Lcom/ironsource/adqualitysdk/sdk/i/ᐞ;->ﱟ:I

    .line 68
    iput-object p1, v2, Lcom/ironsource/adqualitysdk/sdk/i/ๅ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;

    .line 69
    iput-object v1, v2, Lcom/ironsource/adqualitysdk/sdk/i/ๅ;->ｋ:Lcom/ironsource/adqualitysdk/sdk/i/e1;

    .line 70
    iput-object p2, v3, Lcom/ironsource/adqualitysdk/sdk/i/ᐞ;->ﻛ:Ljava/util/List;

    .line 71
    iput p3, v3, Lcom/ironsource/adqualitysdk/sdk/i/ᐞ;->ﻐ:I

    .line 72
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    .line 73
    iput-object p1, v3, Lcom/ironsource/adqualitysdk/sdk/i/ᐞ;->ﾇ:Ljava/lang/Class;

    .line 74
    iget-object p1, v2, Lcom/ironsource/adqualitysdk/sdk/i/ๅ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ᐞ;

    .line 75
    const-class p2, Lcom/ironsource/adqualitysdk/sdk/i/e1;

    .line 76
    iput-object p2, p1, Lcom/ironsource/adqualitysdk/sdk/i/ᐞ;->ｋ:Ljava/lang/Class;

    .line 77
    invoke-virtual {v0, p0, v2}, Lcom/ironsource/adqualitysdk/sdk/i/ۃ;->ﾒ(Ljava/lang/Object;Lcom/ironsource/adqualitysdk/sdk/i/ๅ;)Lcom/ironsource/adqualitysdk/sdk/i/ᓴ;

    move-result-object p0

    return-object p0
.end method

.method public static ﾒ(Landroid/content/Context;)V
    .locals 4

    .line 23
    sget-boolean v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾇ:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 24
    sput-boolean v0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾇ:Z

    .line 25
    :try_start_0
    new-instance v1, Landroid/webkit/WebView;

    invoke-direct {v1, p0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    .line 26
    new-instance p0, Lcom/ironsource/adqualitysdk/sdk/i/P0;

    new-instance v2, Lcom/ironsource/adqualitysdk/sdk/i/a1;

    invoke-direct {v2}, Lcom/ironsource/adqualitysdk/sdk/i/a1;-><init>()V

    const/4 v3, 0x0

    invoke-direct {p0, v3, v2}, Lcom/ironsource/adqualitysdk/sdk/i/P0;-><init>(Landroid/webkit/WebViewClient;Landroid/webkit/WebViewClient;)V

    .line 27
    invoke-virtual {v1, p0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 28
    new-instance v2, Lcom/ironsource/adqualitysdk/sdk/i/H0;

    new-instance v3, Lcom/ironsource/adqualitysdk/sdk/i/b1;

    invoke-direct {v3}, Lcom/ironsource/adqualitysdk/sdk/i/b1;-><init>()V

    invoke-direct {v2, v3}, Lcom/ironsource/adqualitysdk/sdk/i/H0;-><init>(Landroid/webkit/WebChromeClient;)V

    .line 29
    invoke-virtual {v1, v2}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 30
    new-instance v3, Lcom/ironsource/adqualitysdk/sdk/i/f1;

    invoke-direct {v3}, Lcom/ironsource/adqualitysdk/sdk/i/f1;-><init>()V

    .line 31
    invoke-static {v1, p0, v3}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Landroid/webkit/WebView;Lcom/ironsource/adqualitysdk/sdk/i/ٲ;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;)Lcom/ironsource/adqualitysdk/sdk/i/h1;

    move-result-object p0

    sput-object p0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﺙ:Lcom/ironsource/adqualitysdk/sdk/i/h1;

    .line 32
    new-instance p0, Lcom/ironsource/adqualitysdk/sdk/i/g1;

    invoke-direct {p0}, Lcom/ironsource/adqualitysdk/sdk/i/g1;-><init>()V

    .line 33
    invoke-static {v1, v2, p0}, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ(Landroid/webkit/WebView;Lcom/ironsource/adqualitysdk/sdk/i/ٲ;Lcom/ironsource/adqualitysdk/sdk/i/ᓱ;)Lcom/ironsource/adqualitysdk/sdk/i/h1;

    move-result-object p0

    sput-object p0, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﱡ:Lcom/ironsource/adqualitysdk/sdk/i/h1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 34
    sget-object v1, Lcom/ironsource/adqualitysdk/sdk/i/i1;->ﾒ:Ljava/lang/String;

    const-string v2, "FiRgvCOSFEI2NXm6P9VXTDwkMro/3BJYczV+ujTcA1k=\n"

    const-string v3, "U1YS01Gydyo=\n"

    invoke-static {v2, v3}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, p0, v0}, Lcom/ironsource/adqualitysdk/sdk/i/ﻤ;->ﾒ(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)V

    :cond_0
    return-void
.end method
