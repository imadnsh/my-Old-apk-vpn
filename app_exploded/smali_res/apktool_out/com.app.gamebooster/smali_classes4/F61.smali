.class public final LF61;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;)V
    .locals 6

    const-string v0, "result"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getServer()Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadSpeed()Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    float-to-double v3, v3

    const-string v5, "downloadSpeed"

    invoke-interface {v2, v5, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadSpeed()Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    float-to-double v3, v3

    const-string v5, "uploadSpeed"

    invoke-interface {v2, v5, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPing()Ljava/lang/Integer;

    move-result-object v3

    const-string v4, "getPing(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const-string v4, "ping"

    invoke-interface {v2, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    iget-object v3, v1, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    const-string v4, ""

    if-nez v3, :cond_1

    move-object v3, v4

    :cond_1
    const-string v5, "domain"

    invoke-interface {v2, v5, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, v1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iget-object v3, v3, Lcom/speedchecker/android/sdk/Public/Server$Location;->CountryCode:Ljava/lang/String;

    if-nez v3, :cond_2

    move-object v3, v4

    :cond_2
    const-string v5, "countryCode"

    invoke-interface {v2, v5, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getCityName()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_3

    move-object v3, v4

    :cond_3
    const-string v5, "cityName"

    invoke-interface {v2, v5, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, v1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iget-object v3, v3, Lcom/speedchecker/android/sdk/Public/Server$Location;->Country:Ljava/lang/String;

    if-nez v3, :cond_4

    move-object v3, v4

    :cond_4
    const-string v5, "country"

    invoke-interface {v2, v5, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Public/Server$Location;->City:Ljava/lang/String;

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    move-object v4, v1

    :goto_0
    const-string v1, "city"

    invoke-interface {v2, v1, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getsCellInfoList()Ljava/util/List;

    move-result-object p0

    const-string v1, "getsCellInfoList(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {p0, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;->getType()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    invoke-static {v1}, Lcom/facebook/react/bridge/Arguments;->fromList(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    const-string v1, "connectionsType"

    invoke-interface {v2, v1, p0}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    const-string p0, "networkType"

    invoke-interface {v2, p0}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    invoke-static {v0, v2}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_7
    :goto_2
    return-void
.end method
