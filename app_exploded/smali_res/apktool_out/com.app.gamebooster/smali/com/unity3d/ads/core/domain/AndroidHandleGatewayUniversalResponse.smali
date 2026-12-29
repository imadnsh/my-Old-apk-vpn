.class public final Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/HandleGatewayUniversalResponse;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0096B\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;",
        "Lcom/unity3d/ads/core/domain/HandleGatewayUniversalResponse;",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "sessionRepository",
        "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;",
        "deviceInfoRepository",
        "Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;",
        "appSetIdDataSource",
        "Lcom/unity3d/ads/core/domain/adquality/UpdateAdQualitySessionToken;",
        "updateAdQualitySessionToken",
        "<init>",
        "(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;Lcom/unity3d/ads/core/domain/adquality/UpdateAdQualitySessionToken;)V",
        "Lrj2;",
        "response",
        "LTi2;",
        "invoke",
        "(Lrj2;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;",
        "Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;",
        "Lcom/unity3d/ads/core/domain/adquality/UpdateAdQualitySessionToken;",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final appSetIdDataSource:Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;

.field private final deviceInfoRepository:Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;

.field private final sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

.field private final updateAdQualitySessionToken:Lcom/unity3d/ads/core/domain/adquality/UpdateAdQualitySessionToken;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;Lcom/unity3d/ads/core/domain/adquality/UpdateAdQualitySessionToken;)V
    .locals 1

    const-string v0, "sessionRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceInfoRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appSetIdDataSource"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "updateAdQualitySessionToken"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->deviceInfoRepository:Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->appSetIdDataSource:Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;

    iput-object p4, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->updateAdQualitySessionToken:Lcom/unity3d/ads/core/domain/adquality/UpdateAdQualitySessionToken;

    return-void
.end method


# virtual methods
.method public invoke(Lrj2;LyF;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lrj2;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    instance-of v2, v1, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;

    iget v3, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;

    invoke-direct {v2, v0, v1}, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;-><init>(Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;LyF;)V

    :goto_0
    iget-object v1, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->label:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v8, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v5

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-object v4, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v4, Ll31;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_3
    iget-object v4, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->L$0:Ljava/lang/Object;

    check-cast v4, Ll31;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_4
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual/range {p1 .. p1}, Lrj2;->i()Z

    move-result v1

    if-eqz v1, :cond_6

    new-instance v9, Lcom/unity3d/ads/core/data/model/exception/GatewayException;

    invoke-virtual/range {p1 .. p1}, Lrj2;->f()LL10;

    move-result-object v1

    invoke-virtual {v1}, LL10;->g()LM10;

    move-result-object v1

    iget-object v2, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v2}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getGameId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/unity3d/ads/UnityAdsErrorKt;->getInitErrorMsg(LM10;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_5

    invoke-virtual/range {p1 .. p1}, Lrj2;->f()LL10;

    move-result-object v1

    invoke-virtual {v1}, LL10;->h()Ljava/lang/String;

    move-result-object v1

    :cond_5
    move-object v10, v1

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v11, Ljava/lang/IllegalStateException;

    invoke-virtual/range {p1 .. p1}, Lrj2;->f()LL10;

    move-result-object v1

    invoke-virtual {v1}, LL10;->h()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v11, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lrj2;->f()LL10;

    move-result-object v1

    invoke-virtual {v1}, LL10;->h()Ljava/lang/String;

    move-result-object v13

    invoke-virtual/range {p1 .. p1}, Lrj2;->f()LL10;

    move-result-object v1

    invoke-virtual {v1}, LL10;->g()LM10;

    move-result-object v14

    invoke-virtual/range {p1 .. p1}, Lrj2;->f()LL10;

    move-result-object v1

    const-string v2, "getError(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lcom/unity3d/ads/core/extensions/ErrorExtensionsKt;->getErrorTokenOrNull(LL10;)Lus;

    move-result-object v15

    const-string v12, "gateway_universal"

    invoke-direct/range {v9 .. v15}, Lcom/unity3d/ads/core/data/model/exception/GatewayException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;LM10;Lus;)V

    throw v9

    :cond_6
    invoke-virtual/range {p1 .. p1}, Lrj2;->j()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-virtual/range {p1 .. p1}, Lrj2;->g()Ll31;

    move-result-object v4

    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->deviceInfoRepository:Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;

    invoke-interface {v1}, Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;->getAllowedPii()LW31;

    move-result-object v1

    :cond_7
    move-object v9, v1

    check-cast v9, Lg02;

    invoke-virtual {v9}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, LA7;

    invoke-virtual {v4}, Ll31;->e()LA7;

    move-result-object v11

    const-string v12, "getAllowedPii(...)"

    invoke-static {v11, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9, v10, v11}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-virtual {v4}, Ll31;->e()LA7;

    move-result-object v1

    invoke-virtual {v1}, LA7;->h()Z

    move-result v1

    if-eqz v1, :cond_8

    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->appSetIdDataSource:Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;

    invoke-virtual {v1}, Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;->invoke()V

    :cond_8
    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-virtual {v4}, Ll31;->g()Lus;

    move-result-object v9

    const-string v10, "getCurrentState(...)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v9}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setGatewayState(Lus;)V

    invoke-virtual {v4}, Ll31;->q()Z

    move-result v1

    if-eqz v1, :cond_9

    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-virtual {v4}, Ll31;->l()Lus;

    move-result-object v9

    const-string v10, "getSessionToken(...)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v9}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setSessionToken(Lus;)V

    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->updateAdQualitySessionToken:Lcom/unity3d/ads/core/domain/adquality/UpdateAdQualitySessionToken;

    invoke-virtual {v4}, Ll31;->l()Lus;

    move-result-object v9

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v9}, Lcom/unity3d/ads/core/domain/adquality/UpdateAdQualitySessionToken;->invoke(Lus;)V

    :cond_9
    invoke-virtual {v4}, Ll31;->n()Z

    move-result v1

    if-eqz v1, :cond_a

    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-virtual {v4}, Ll31;->i()Lus;

    move-result-object v9

    const-string v10, "getPrivacy(...)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v4, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->L$0:Ljava/lang/Object;

    iput v8, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->label:I

    invoke-interface {v1, v9, v2}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setPrivacy(Lus;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_a

    goto :goto_3

    :cond_a
    :goto_1
    invoke-virtual {v4}, Ll31;->p()Z

    move-result v1

    if-eqz v1, :cond_b

    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-virtual {v4}, Ll31;->k()LkR1;

    move-result-object v8

    const-string v9, "getSessionCounters(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v8}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setSessionCounters(LkR1;)V

    :cond_b
    invoke-virtual {v4}, Ll31;->m()Z

    move-result v1

    if-eqz v1, :cond_c

    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-virtual {v4}, Ll31;->f()Lus;

    move-result-object v8

    const-string v9, "getCache(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v4, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->L$0:Ljava/lang/Object;

    iput v7, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->label:I

    invoke-interface {v1, v8, v2}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setGatewayCache(Lus;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_c

    goto :goto_3

    :cond_c
    :goto_2
    invoke-virtual {v4}, Ll31;->o()Z

    move-result v1

    if-eqz v1, :cond_d

    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-virtual {v4}, Ll31;->j()Lus;

    move-result-object v4

    const-string v7, "getPrivacyFsm(...)"

    invoke-static {v4, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v7, 0x0

    iput-object v7, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->L$0:Ljava/lang/Object;

    iput v6, v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse$invoke$1;->label:I

    invoke-interface {v1, v4, v2}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setPrivacyFsm(Lus;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_d

    :goto_3
    return-object v3

    :cond_d
    return-object v5
.end method
