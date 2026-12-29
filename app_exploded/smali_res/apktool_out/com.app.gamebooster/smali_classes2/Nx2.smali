.class public abstract LNx2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;Ljava/lang/Boolean;)Lcom/speedchecker/android/sdk/Public/Server;
    .locals 6

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-object v0, v0, Lxw2;->m:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-static {p0, v1}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2, p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getServersUrl(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v2, p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getServersUrl(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    const-string p1, "2"

    invoke-static {v0, p1}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_1
    new-instance p1, Lcom/speedchecker/android/sdk/Public/Model/UserObjectWrapper;

    new-instance v2, Lcom/speedchecker/android/sdk/Public/Model/UserObject;

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3}, LDz2;->x()Ljava/lang/Integer;

    move-result-object v3

    new-instance v4, Lcom/speedchecker/android/sdk/Public/Model/Client;

    sget v5, Ldr2;->a:I

    invoke-direct {v4, v5}, Lcom/speedchecker/android/sdk/Public/Model/Client;-><init>(I)V

    new-instance v5, Lcom/speedchecker/android/sdk/Public/Model/Location;

    invoke-direct {v5, p0}, Lcom/speedchecker/android/sdk/Public/Model/Location;-><init>(Landroid/content/Context;)V

    invoke-direct {v2, v3, v4, v5}, Lcom/speedchecker/android/sdk/Public/Model/UserObject;-><init>(Ljava/lang/Integer;Lcom/speedchecker/android/sdk/Public/Model/Client;Lcom/speedchecker/android/sdk/Public/Model/Location;)V

    invoke-direct {p1, v2}, Lcom/speedchecker/android/sdk/Public/Model/UserObjectWrapper;-><init>(Lcom/speedchecker/android/sdk/Public/Model/UserObject;)V

    const-string v2, "?packageName="

    invoke-static {v0, v2}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_2

    const-string v4, "&mnc="

    invoke-static {v0, v4, v3}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_2
    const-string v3, "&activeConnection="

    invoke-static {v0, v3}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-static {p0, v2}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_3
    :try_start_0
    invoke-static {}, LTw2;->a()LTw2;

    move-result-object v2

    iget-object v2, v2, LTw2;->a:LTx2;

    invoke-interface {v2, v0, p1}, LTx2;->a(Ljava/lang/String;Lcom/speedchecker/android/sdk/Public/Model/UserObjectWrapper;)Lretrofit2/Call;

    move-result-object p1

    invoke-interface {p1}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object p1

    invoke-virtual {p1}, Lretrofit2/Response;->isSuccessful()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-static {p0, p1}, LNx2;->b(Landroid/content/Context;Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object p0

    return-object p0

    :cond_4
    invoke-virtual {p1}, Lretrofit2/Response;->errorBody()Lokhttp3/ResponseBody;

    move-result-object p0

    invoke-virtual {p0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object p0

    const-string p1, "ISP mismatch"

    invoke-virtual {p0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_5

    new-instance p0, Lcom/speedchecker/android/sdk/Public/Server;

    invoke-direct {p0}, Lcom/speedchecker/android/sdk/Public/Server;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    :cond_5
    return-object v1
.end method

.method public static b(Landroid/content/Context;Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/Server;
    .locals 12

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v4, 0x2

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-ne v0, v8, :cond_0

    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/speedchecker/android/sdk/Public/Server;

    goto :goto_2

    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const-wide/32 v0, 0x186a0

    const/4 v2, 0x0

    move-wide v9, v0

    move-object v0, v2

    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v11, v1

    check-cast v11, Lcom/speedchecker/android/sdk/Public/Server;

    sget v1, Ldr2;->a:I

    const/16 v2, 0x39

    if-ne v1, v2, :cond_2

    iget-object v1, v11, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    invoke-static {v1}, LRs2;->d(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    goto :goto_1

    :cond_2
    iget-object v1, v11, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    const-wide v5, 0x3fc999999999999aL    # 0.2

    const/4 v3, 0x2

    const/4 v2, 0x3

    invoke-static/range {v1 .. v6}, LRs2;->e(Ljava/lang/String;IIID)Lcom/speedchecker/android/sdk/Public/PingResult;

    move-result-object v1

    iget v1, v1, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    float-to-int v1, v1

    int-to-long v1, v1

    :goto_1
    const-wide/16 v5, 0x0

    cmp-long v3, v1, v5

    if-lez v3, :cond_1

    cmp-long v3, v1, v9

    if-gez v3, :cond_1

    move-wide v9, v1

    move-object v0, v11

    goto :goto_0

    :cond_3
    move-object p1, v0

    :goto_2
    invoke-static {p0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_4

    :try_start_0
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object p0

    if-eqz p0, :cond_4

    invoke-virtual {p0}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    move-result-object p0

    iput-object p0, p1, Lcom/speedchecker/android/sdk/Public/Server;->UserISP:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_4
    if-eqz p1, :cond_8

    iget-object p0, p1, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    const-string v0, "loadingtest.com"

    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_8

    const-string p0, "https://"

    :try_start_1
    invoke-static {}, LTw2;->a()LTw2;

    move-result-object v0

    iget-object v0, v0, LTw2;->a:LTx2;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p1, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "/cdn-cgi/trace"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-interface {v0, p0}, LTx2;->c(Ljava/lang/String;)Lretrofit2/Call;

    move-result-object p0

    invoke-interface {p0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object p0

    invoke-virtual {p0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "\\r?\\n"

    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length v1, p0

    move v2, v7

    :goto_3
    if-ge v2, v1, :cond_6

    aget-object v3, p0, v2

    const-string v5, "="

    invoke-virtual {v3, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    array-length v5, v3

    if-ne v5, v4, :cond_5

    aget-object v5, v3, v7

    aget-object v3, v3, v8

    invoke-virtual {v0, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_6
    const-string p0, "colo"

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    const-string v1, "loc"

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz p0, :cond_8

    iget-object v1, p1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    sget-object v2, LMw2;->a:Ljava/util/HashMap;

    invoke-virtual {v2, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iput-object v2, v1, Lcom/speedchecker/android/sdk/Public/Server$Location;->City:Ljava/lang/String;

    if-nez v0, :cond_7

    sget-object v0, LMw2;->b:Ljava/util/HashMap;

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    move-object v0, p0

    check-cast v0, Ljava/lang/String;

    :cond_7
    new-instance p0, Ljava/util/Locale;

    const-string v1, ""

    invoke-direct {p0, v1, v0}, Ljava/util/Locale;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    new-instance v2, Ljava/util/Locale;

    const-string v3, "en"

    invoke-direct {v2, v3}, Ljava/util/Locale;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v2}, Ljava/util/Locale;->getDisplayCountry(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v1, Lcom/speedchecker/android/sdk/Public/Server$Location;->Country:Ljava/lang/String;

    iget-object p0, p1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->CountryCode:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_8
    return-object p1
.end method

.method public static c(Landroid/content/Context;)Lretrofit2/Response;
    .locals 7

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-object v0, v0, Lxw2;->m:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-static {p0, v1}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2, p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getServersUrl(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v2, p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getServersUrl(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    new-instance v2, Lcom/speedchecker/android/sdk/Public/Model/UserObjectWrapper;

    new-instance v3, Lcom/speedchecker/android/sdk/Public/Model/UserObject;

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4}, LDz2;->x()Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Lcom/speedchecker/android/sdk/Public/Model/Client;

    sget v6, Ldr2;->a:I

    invoke-direct {v5, v6}, Lcom/speedchecker/android/sdk/Public/Model/Client;-><init>(I)V

    new-instance v6, Lcom/speedchecker/android/sdk/Public/Model/Location;

    invoke-direct {v6, p0}, Lcom/speedchecker/android/sdk/Public/Model/Location;-><init>(Landroid/content/Context;)V

    invoke-direct {v3, v4, v5, v6}, Lcom/speedchecker/android/sdk/Public/Model/UserObject;-><init>(Ljava/lang/Integer;Lcom/speedchecker/android/sdk/Public/Model/Client;Lcom/speedchecker/android/sdk/Public/Model/Location;)V

    invoke-direct {v2, v3}, Lcom/speedchecker/android/sdk/Public/Model/UserObjectWrapper;-><init>(Lcom/speedchecker/android/sdk/Public/Model/UserObject;)V

    const-string v3, "?packageName="

    invoke-static {v0, v3}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_1

    const-string v5, "&mnc="

    invoke-static {v0, v5, v4}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_1
    const-string v4, "&activeConnection="

    invoke-static {v0, v4}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-static {p0, v3}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_2
    :try_start_0
    invoke-static {}, LTw2;->a()LTw2;

    move-result-object p0

    iget-object p0, p0, LTw2;->a:LTx2;

    invoke-interface {p0, v0, v2}, LTx2;->a(Ljava/lang/String;Lcom/speedchecker/android/sdk/Public/Model/UserObjectWrapper;)Lretrofit2/Call;

    move-result-object p0

    invoke-interface {p0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    return-object v1
.end method
