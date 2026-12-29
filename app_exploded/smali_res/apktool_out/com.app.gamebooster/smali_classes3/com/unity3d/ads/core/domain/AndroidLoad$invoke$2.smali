.class final Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.domain.AndroidLoad$invoke$2"
    f = "AndroidLoad.kt"
    l = {
        0x67,
        0x6b,
        0x7e,
        0x88,
        0xb4
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/AndroidLoad;->invoke(Landroid/content/Context;Ljava/lang/String;Lus;LDj0;Lr5;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/LoadContext;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LSG;",
        "Lcom/unity3d/ads/core/data/model/LoadResult;",
        "<anonymous>",
        "(LSG;)Lcom/unity3d/ads/core/data/model/LoadResult;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $bannerSize:Lr5;

.field final synthetic $context:Landroid/content/Context;

.field final synthetic $headerBiddingAdMarkup:LDj0;

.field final synthetic $loadContext:Lcom/unity3d/ads/core/domain/LoadContext;

.field final synthetic $loadOptions:Lcom/unity3d/ads/UnityAdsLoadOptions;

.field final synthetic $opportunityId:Lus;

.field final synthetic $placement:Ljava/lang/String;

.field I$0:I

.field I$1:I

.field I$2:I

.field J$0:J

.field J$1:J

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

.field L$6:Ljava/lang/Object;

.field L$7:Ljava/lang/Object;

.field L$8:Ljava/lang/Object;

.field L$9:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/unity3d/ads/core/domain/AndroidLoad;


# direct methods
.method public constructor <init>(Lr5;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/AndroidLoad;LDj0;Lus;Ljava/lang/String;Landroid/content/Context;Lcom/unity3d/ads/core/domain/LoadContext;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr5;",
            "Lcom/unity3d/ads/UnityAdsLoadOptions;",
            "Lcom/unity3d/ads/core/domain/AndroidLoad;",
            "LDj0;",
            "Lus;",
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "Lcom/unity3d/ads/core/domain/LoadContext;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$bannerSize:Lr5;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$loadOptions:Lcom/unity3d/ads/UnityAdsLoadOptions;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidLoad;

    iput-object p4, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$headerBiddingAdMarkup:LDj0;

    iput-object p5, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$opportunityId:Lus;

    iput-object p6, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$placement:Ljava/lang/String;

    iput-object p7, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$context:Landroid/content/Context;

    iput-object p8, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$loadContext:Lcom/unity3d/ads/core/domain/LoadContext;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p9}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$bannerSize:Lr5;

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$loadOptions:Lcom/unity3d/ads/UnityAdsLoadOptions;

    iget-object v3, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidLoad;

    iget-object v4, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$headerBiddingAdMarkup:LDj0;

    iget-object v5, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$opportunityId:Lus;

    iget-object v6, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$placement:Ljava/lang/String;

    iget-object v7, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$context:Landroid/content/Context;

    iget-object v8, p0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$loadContext:Lcom/unity3d/ads/core/domain/LoadContext;

    move-object v9, p2

    invoke-direct/range {v0 .. v9}, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;-><init>(Lr5;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/AndroidLoad;LDj0;Lus;Ljava/lang/String;Landroid/content/Context;Lcom/unity3d/ads/core/domain/LoadContext;LyF;)V

    iput-object p1, v0, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 46

    move-object/from16 v6, p0

    const-string v9, "getAdData(...)"

    sget-object v10, LTG;->a:LTG;

    iget v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->label:I

    const-string v11, "native_load_config_failure_time"

    const-string v12, "native_load_config_success_time"

    const/4 v13, 0x5

    const/4 v7, 0x4

    const/4 v1, 0x3

    const/4 v8, 0x2

    const/4 v15, 0x1

    if-eqz v0, :cond_5

    if-eq v0, v15, :cond_4

    if-eq v0, v8, :cond_3

    if-eq v0, v1, :cond_2

    if-eq v0, v7, :cond_1

    if-ne v0, v13, :cond_0

    iget-wide v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    iget v3, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I

    iget v4, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    check-cast v0, Lus;

    iget-object v5, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    check-cast v5, Lcom/unity3d/ads/core/domain/AndroidLoad;

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_0 .. :try_end_0} :catch_0

    move-wide v11, v1

    move-object v2, v0

    move-object/from16 v0, p1

    goto/16 :goto_29

    :catch_0
    move-exception v0

    goto/16 :goto_30

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-wide v3, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$1:J

    iget v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$2:I

    iget-wide v7, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    iget v5, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I

    iget v2, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$8:Ljava/lang/Object;

    move-object/from16 v17, v0

    check-cast v17, Lcom/unity3d/ads/core/data/model/AdObject;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$7:Ljava/lang/Object;

    move-object/from16 v18, v0

    check-cast v18, LjT;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$6:Ljava/lang/Object;

    move-object/from16 v19, v0

    check-cast v19, Lcom/unity3d/ads/core/domain/LoadContext;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$5:Ljava/lang/Object;

    move-object/from16 v20, v0

    check-cast v20, Landroid/content/Context;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$4:Ljava/lang/Object;

    move-object/from16 v21, v0

    check-cast v21, Lcom/unity3d/ads/UnityAdsLoadOptions;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$3:Ljava/lang/Object;

    move-object/from16 v22, v0

    check-cast v22, Ljava/lang/String;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$2:Ljava/lang/Object;

    move-object/from16 v23, v0

    check-cast v23, Lus;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, LDj0;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    move-object/from16 v25, v0

    check-cast v25, Lcom/unity3d/ads/core/domain/AndroidLoad;

    :try_start_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object/from16 v0, v22

    move-object/from16 v22, v9

    move-object v9, v0

    move-object/from16 v0, p1

    move-object/from16 v28, v11

    move-object/from16 v29, v12

    move-object/from16 v30, v18

    move-object/from16 v11, v24

    move/from16 v24, v15

    move-object/from16 v15, v17

    goto/16 :goto_1d

    :catchall_0
    move-exception v0

    move/from16 v26, v5

    move-object/from16 v28, v11

    move-object/from16 v29, v12

    move-object/from16 v30, v18

    move-object/from16 v5, v25

    move v11, v2

    move-object/from16 v43, v9

    move v9, v1

    move-wide v1, v7

    move-object/from16 v7, v22

    move-object/from16 v8, v24

    move-object/from16 v22, v43

    move/from16 v24, v15

    move-object/from16 v15, v17

    goto/16 :goto_22

    :cond_2
    iget v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$2:I

    iget-wide v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    iget v3, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I

    iget v4, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iget-object v5, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$9:Ljava/lang/Object;

    check-cast v5, Lcom/unity3d/ads/core/data/model/AdObject;

    iget-object v8, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$8:Ljava/lang/Object;

    check-cast v8, LjT;

    iget-object v14, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$7:Ljava/lang/Object;

    check-cast v14, LSG;

    iget-object v14, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$6:Ljava/lang/Object;

    check-cast v14, Lcom/unity3d/ads/core/domain/LoadContext;

    iget-object v13, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$5:Ljava/lang/Object;

    check-cast v13, Landroid/content/Context;

    iget-object v7, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$4:Ljava/lang/Object;

    check-cast v7, Lcom/unity3d/ads/UnityAdsLoadOptions;

    iget-object v15, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$3:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    move/from16 v21, v0

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$2:Ljava/lang/Object;

    check-cast v0, Lus;

    move-object/from16 v22, v0

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    check-cast v0, LDj0;

    move-object/from16 v23, v0

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Lcom/unity3d/ads/core/domain/AndroidLoad;

    :try_start_2
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_2 .. :try_end_2} :catch_1

    move-object v0, v15

    move-object v15, v5

    move-object v5, v7

    move-object v7, v0

    move-object/from16 v0, p1

    move-object/from16 v28, v11

    move-object/from16 v29, v12

    move-object/from16 v12, v24

    const/16 v24, 0x1

    move v11, v4

    move-object v4, v13

    move-object/from16 v43, v10

    move v10, v3

    move-wide/from16 v44, v1

    move-object v1, v8

    move-object v2, v14

    move-object/from16 v8, v22

    move-wide/from16 v13, v44

    move-object/from16 v22, v9

    move/from16 v9, v21

    move-object/from16 v21, v43

    :goto_0
    move-object/from16 v3, v23

    goto/16 :goto_1b

    :catch_1
    move-exception v0

    move-object/from16 v5, v24

    goto/16 :goto_30

    :cond_3
    iget-wide v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$1:J

    iget v3, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$2:I

    iget-wide v4, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    iget v7, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I

    iget v8, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$7:Ljava/lang/Object;

    move-object v9, v0

    check-cast v9, Lcom/unity3d/ads/core/data/model/AdObject;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$6:Ljava/lang/Object;

    move-object v13, v0

    check-cast v13, LjT;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$5:Ljava/lang/Object;

    move-object v14, v0

    check-cast v14, Lcom/unity3d/ads/core/domain/LoadContext;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$4:Ljava/lang/Object;

    move-object v15, v0

    check-cast v15, Landroid/content/Context;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$3:Ljava/lang/Object;

    move-object/from16 v19, v0

    check-cast v19, Lcom/unity3d/ads/UnityAdsLoadOptions;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$2:Ljava/lang/Object;

    move-object/from16 v21, v0

    check-cast v21, Ljava/lang/String;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    move-object/from16 v22, v0

    check-cast v22, Lus;

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    move-object/from16 v23, v0

    check-cast v23, Lcom/unity3d/ads/core/domain/AndroidLoad;

    :try_start_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    move-object/from16 v0, p1

    move-wide/from16 v30, v4

    move-object v5, v6

    move-object/from16 v28, v11

    move-object/from16 v29, v12

    const/16 v24, 0x1

    goto/16 :goto_e

    :catchall_1
    move-exception v0

    move-wide/from16 v30, v4

    move-object v5, v6

    move v4, v8

    move-object/from16 v28, v11

    move-object/from16 v29, v12

    move-object/from16 v20, v15

    move-object/from16 v15, v23

    const/16 v24, 0x1

    move v11, v3

    move v3, v7

    goto/16 :goto_13

    :cond_4
    iget v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$2:I

    iget-wide v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    iget v3, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I

    iget v4, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iget-object v5, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$8:Ljava/lang/Object;

    check-cast v5, Lcom/unity3d/ads/core/data/model/AdObject;

    iget-object v7, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$7:Ljava/lang/Object;

    check-cast v7, LjT;

    iget-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$6:Ljava/lang/Object;

    check-cast v9, LSG;

    iget-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$5:Ljava/lang/Object;

    check-cast v9, Lcom/unity3d/ads/core/domain/LoadContext;

    iget-object v13, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$4:Ljava/lang/Object;

    check-cast v13, Landroid/content/Context;

    iget-object v14, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$3:Ljava/lang/Object;

    check-cast v14, Lcom/unity3d/ads/UnityAdsLoadOptions;

    iget-object v15, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$2:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v8, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    check-cast v8, Lus;

    move/from16 v19, v0

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    move-object/from16 v22, v0

    check-cast v22, Lcom/unity3d/ads/core/domain/AndroidLoad;

    :try_start_4
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_4
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_4 .. :try_end_4} :catch_2

    move-object/from16 v0, p1

    move-object/from16 v28, v11

    move-object/from16 v29, v12

    move/from16 v11, v19

    move v12, v4

    move-object v4, v9

    move v9, v3

    move-object v3, v10

    move-object v10, v8

    move-object v8, v15

    move-object/from16 v15, v22

    move-wide/from16 v43, v1

    move-object v1, v5

    move-object v5, v6

    move-object v2, v7

    move-object v6, v13

    move-object v7, v14

    move-wide/from16 v13, v43

    goto/16 :goto_c

    :catch_2
    move-exception v0

    move-object/from16 v5, v22

    goto/16 :goto_30

    :cond_5
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    check-cast v0, LSG;

    iget-object v2, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$bannerSize:Lr5;

    if-eqz v2, :cond_6

    const/4 v7, 0x1

    goto :goto_1

    :cond_6
    const/4 v7, 0x0

    :goto_1
    iget-object v2, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$loadOptions:Lcom/unity3d/ads/UnityAdsLoadOptions;

    iget-object v2, v2, Lcom/unity3d/ads/UnityAdsLoadOptions;->loadConfiguration:Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;->getAdType()Lcom/unity3d/ads/core/data/model/LoadAdType;

    move-result-object v2

    goto :goto_2

    :cond_7
    const/4 v2, 0x0

    :goto_2
    sget-object v3, Lcom/unity3d/ads/core/data/model/LoadAdType;->REWARDED_OFFERS:Lcom/unity3d/ads/core/data/model/LoadAdType;

    if-ne v2, v3, :cond_8

    const/4 v8, 0x1

    goto :goto_3

    :cond_8
    const/4 v8, 0x0

    :goto_3
    invoke-static {}, LP11;->a()J

    move-result-wide v13

    iget-object v5, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidLoad;

    iget-object v15, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$headerBiddingAdMarkup:LDj0;

    iget-object v2, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$opportunityId:Lus;

    iget-object v3, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$placement:Ljava/lang/String;

    iget-object v4, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$loadOptions:Lcom/unity3d/ads/UnityAdsLoadOptions;

    move-object/from16 v24, v3

    iget-object v3, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$bannerSize:Lr5;

    move-object/from16 v28, v11

    iget-object v11, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$context:Landroid/content/Context;

    move-object/from16 v29, v12

    iget-object v12, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->$loadContext:Lcom/unity3d/ads/core/domain/LoadContext;

    :try_start_5
    invoke-static {v5}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getSessionRepository$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/data/repository/SessionRepository;

    move-result-object v22

    invoke-interface/range {v22 .. v22}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->isSdkInitialized()Z

    move-result v22
    :try_end_5
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_5 .. :try_end_5} :catch_18

    if-nez v22, :cond_9

    :try_start_6
    new-instance v30, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;

    sget-object v31, LM10;->m:LM10;

    const-string v32, "Unity Ads SDK ad load failed: The Unity Ads SDK is not initialized. Initialize the SDK before loading ads."

    const-string v34, "not_initialized"

    const/16 v37, 0x34

    const/16 v38, 0x0

    const/16 v33, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    invoke-direct/range {v30 .. v38}, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;-><init>(LM10;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;Lus;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :goto_4
    move-object/from16 v0, v30

    goto/16 :goto_31

    :catch_3
    move-exception v0

    move v4, v7

    :goto_5
    move v3, v8

    move-wide v1, v13

    goto/16 :goto_30

    :cond_9
    if-eqz v7, :cond_a

    sget-object v22, LjT;->d:LjT;
    :try_end_6
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_6 .. :try_end_6} :catch_3

    :goto_6
    move-object/from16 v26, v22

    goto :goto_7

    :cond_a
    :try_start_7
    sget-object v22, LjT;->c:LjT;

    goto :goto_6

    :goto_7
    invoke-virtual {v15}, LDj0;->e()Lus;

    move-result-object v22

    invoke-virtual/range {v22 .. v22}, Lus;->isEmpty()Z

    move-result v30
    :try_end_7
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_7 .. :try_end_7} :catch_18

    xor-int/lit8 v25, v30, 0x1

    move-object/from16 v23, v2

    move-object/from16 v27, v4

    move-object/from16 v22, v5

    :try_start_8
    invoke-static/range {v22 .. v27}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getTmpAdObject(Lcom/unity3d/ads/core/domain/AndroidLoad;Lus;Ljava/lang/String;ZLjT;Lcom/unity3d/ads/UnityAdsLoadOptions;)Lcom/unity3d/ads/core/data/model/AdObject;

    move-result-object v2
    :try_end_8
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_8 .. :try_end_8} :catch_17

    move-object v4, v3

    move v3, v1

    move-object/from16 v1, v24

    move-object/from16 v24, v10

    move/from16 v10, v25

    move-object/from16 v25, v4

    move-object/from16 v4, v22

    move-object/from16 v5, v23

    move-object/from16 v22, v9

    move-object/from16 v23, v15

    move-object/from16 v15, v26

    move-object/from16 v9, v27

    :try_start_9
    iget-object v3, v9, Lcom/unity3d/ads/UnityAdsLoadOptions;->loadConfiguration:Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;
    :try_end_9
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_9 .. :try_end_9} :catch_16

    if-eqz v3, :cond_b

    move-object/from16 v27, v3

    :try_start_a
    invoke-static {v4}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getValidateExtrasSize$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/domain/ValidateExtrasSize;

    move-result-object v3

    move/from16 v31, v10

    invoke-virtual/range {v27 .. v27}, Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;->getExtras()Ljava/util/Map;

    move-result-object v10
    :try_end_a
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_a .. :try_end_a} :catch_5

    move-wide/from16 v32, v13

    :try_start_b
    const-string v13, "load"

    invoke-virtual {v3, v10, v13, v2}, Lcom/unity3d/ads/core/domain/ValidateExtrasSize;->invoke(Ljava/util/Map;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;)V

    goto :goto_a

    :catch_4
    move-exception v0

    :goto_8
    move-object v5, v4

    move v4, v7

    move v3, v8

    :goto_9
    move-wide/from16 v1, v32

    goto/16 :goto_30

    :catch_5
    move-exception v0

    move-wide/from16 v32, v13

    goto :goto_8

    :cond_b
    move/from16 v31, v10

    move-wide/from16 v32, v13

    :goto_a
    if-eqz v30, :cond_12

    if-nez v8, :cond_c

    invoke-static {v4, v7}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$incrementLoadRequestCount(Lcom/unity3d/ads/core/domain/AndroidLoad;Z)V
    :try_end_b
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_b .. :try_end_b} :catch_4

    :cond_c
    :try_start_c
    invoke-static {v4}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getGetAdRequest$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/domain/GetAdRequest;

    move-result-object v3

    iget-object v10, v9, Lcom/unity3d/ads/UnityAdsLoadOptions;->loadConfiguration:Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;

    iput-object v4, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    iput-object v5, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    iput-object v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$2:Ljava/lang/Object;

    iput-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$3:Ljava/lang/Object;

    iput-object v11, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$4:Ljava/lang/Object;

    iput-object v12, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$5:Ljava/lang/Object;

    iput-object v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$6:Ljava/lang/Object;

    iput-object v15, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$7:Ljava/lang/Object;

    iput-object v2, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$8:Ljava/lang/Object;

    iput v7, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iput v8, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I
    :try_end_c
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_c .. :try_end_c} :catch_c

    move-wide/from16 v13, v32

    :try_start_d
    iput-wide v13, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    move/from16 v0, v31

    iput v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$2:I
    :try_end_d
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_d .. :try_end_d} :catch_b

    move/from16 p1, v7

    const/4 v7, 0x1

    :try_start_e
    iput v7, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->label:I
    :try_end_e
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_e .. :try_end_e} :catch_a

    move v7, v0

    move-object/from16 v39, v2

    move-object v0, v3

    move-object v2, v5

    move-object v5, v6

    move-object/from16 v3, v25

    move-object v6, v4

    move-object v4, v10

    const/4 v10, 0x0

    :try_start_f
    invoke-interface/range {v0 .. v5}, Lcom/unity3d/ads/core/domain/GetAdRequest;->invoke(Ljava/lang/String;Lus;Lr5;Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_f
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_f .. :try_end_f} :catch_9

    move-object/from16 v3, v24

    if-ne v0, v3, :cond_d

    move-object v10, v3

    :goto_b
    move-object v6, v5

    goto/16 :goto_28

    :cond_d
    move-object v10, v2

    move-object v4, v12

    move-object v2, v15

    move/from16 v12, p1

    move-object v15, v6

    move-object v6, v11

    move v11, v7

    move-object v7, v9

    move v9, v8

    move-object v8, v1

    move-object/from16 v1, v39

    :goto_c
    :try_start_10
    check-cast v0, Lnj2;

    invoke-static {v15}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getGetRequestPolicy$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/domain/GetRequestPolicy;

    move-result-object v19

    invoke-interface/range {v19 .. v19}, Lcom/unity3d/ads/core/domain/GetRequestPolicy;->invoke()Lcom/unity3d/ads/gatewayclient/RequestPolicy;

    move-result-object v19
    :try_end_10
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_10 .. :try_end_10} :catch_8

    move-wide/from16 v22, v13

    :try_start_11
    invoke-static {}, LP11;->a()J

    move-result-wide v13
    :try_end_11
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_11 .. :try_end_11} :catch_7

    move-object/from16 v24, v0

    :try_start_12
    invoke-static {v15}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getGatewayClient$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/gatewayclient/GatewayClient;

    move-result-object v0

    sget-object v25, Lcom/unity3d/ads/core/data/model/OperationType;->LOAD:Lcom/unity3d/ads/core/data/model/OperationType;

    move-object/from16 p1, v0

    iget-object v0, v7, Lcom/unity3d/ads/UnityAdsLoadOptions;->loadConfiguration:Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    if-eqz v0, :cond_e

    :try_start_13
    invoke-virtual {v0}, Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;->getMediationInfo()Lcom/unity3d/ads/MediationInfo;

    move-result-object v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_2

    goto :goto_d

    :catchall_2
    move-exception v0

    move-object/from16 v20, v6

    move-object/from16 v19, v7

    move-object/from16 v21, v8

    move-wide/from16 v30, v22

    const/16 v24, 0x1

    move-object/from16 v22, v10

    move-object v10, v3

    move v3, v9

    move-object v9, v1

    move-wide/from16 v43, v13

    move-object v13, v2

    move-object v14, v4

    move v4, v12

    move-wide/from16 v1, v43

    goto/16 :goto_13

    :cond_e
    const/4 v0, 0x0

    :goto_d
    :try_start_14
    iput-object v15, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    iput-object v10, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    iput-object v8, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$2:Ljava/lang/Object;

    iput-object v7, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$3:Ljava/lang/Object;

    iput-object v6, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$4:Ljava/lang/Object;

    iput-object v4, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$5:Ljava/lang/Object;

    iput-object v2, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$6:Ljava/lang/Object;

    iput-object v1, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$7:Ljava/lang/Object;
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_7

    move-object/from16 v26, v1

    const/4 v1, 0x0

    :try_start_15
    iput-object v1, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$8:Ljava/lang/Object;

    iput v12, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iput v9, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    move-object/from16 v27, v2

    move-wide/from16 v1, v22

    :try_start_16
    iput-wide v1, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    iput v11, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$2:I

    iput-wide v13, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$1:J

    move-object/from16 v22, v0

    const/4 v0, 0x2

    iput v0, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->label:I
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_5

    move-wide/from16 v30, v1

    const/4 v1, 0x0

    move-object v2, v7

    const/4 v7, 0x1

    move-object/from16 v21, v8

    const/4 v8, 0x0

    move-object/from16 v0, p1

    move-object/from16 v20, v6

    move-object/from16 v23, v10

    move-object v10, v3

    move-object v6, v5

    move-object/from16 v3, v19

    move-object/from16 v5, v22

    move-object/from16 v19, v2

    move-object/from16 v22, v4

    move-object/from16 v2, v24

    move-object/from16 v4, v25

    const/16 v24, 0x1

    :try_start_17
    invoke-static/range {v0 .. v8}, Lcom/unity3d/ads/gatewayclient/GatewayClient$DefaultImpls;->request$default(Lcom/unity3d/ads/gatewayclient/GatewayClient;Ljava/lang/String;Lnj2;Lcom/unity3d/ads/gatewayclient/RequestPolicy;Lcom/unity3d/ads/core/data/model/OperationType;Lcom/unity3d/ads/MediationInfo;LyF;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_4

    move-object v5, v6

    if-ne v0, v10, :cond_f

    goto/16 :goto_b

    :cond_f
    move v7, v9

    move v3, v11

    move v8, v12

    move-wide v1, v13

    move-object/from16 v14, v22

    move-object/from16 v22, v23

    move-object/from16 v9, v26

    move-object/from16 v13, v27

    move-object/from16 v23, v15

    move-object/from16 v15, v20

    :goto_e
    :try_start_18
    check-cast v0, Lrj2;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_3

    move v11, v3

    move v3, v7

    move v4, v8

    move-object/from16 v20, v15

    move-object/from16 v15, v23

    :goto_f
    move-object/from16 v37, v9

    goto :goto_14

    :catchall_3
    move-exception v0

    move v11, v3

    move v3, v7

    move v4, v8

    move-object/from16 v20, v15

    move-object/from16 v15, v23

    goto :goto_13

    :catchall_4
    move-exception v0

    move-object v5, v6

    :goto_10
    move v3, v9

    move v4, v12

    move-wide v1, v13

    move-object/from16 v14, v22

    move-object/from16 v22, v23

    move-object/from16 v9, v26

    move-object/from16 v13, v27

    goto :goto_13

    :catchall_5
    move-exception v0

    move-wide/from16 v30, v1

    move-object/from16 v22, v4

    move-object/from16 v20, v6

    move-object/from16 v19, v7

    move-object/from16 v21, v8

    move-object/from16 v23, v10

    const/16 v24, 0x1

    :goto_11
    move-object v10, v3

    goto :goto_10

    :catchall_6
    move-exception v0

    :goto_12
    move-object/from16 v27, v2

    move-object/from16 v20, v6

    move-object/from16 v19, v7

    move-object/from16 v21, v8

    move-wide/from16 v30, v22

    const/16 v24, 0x1

    move-object/from16 v22, v4

    move-object/from16 v23, v10

    goto :goto_11

    :catchall_7
    move-exception v0

    move-object/from16 v26, v1

    goto :goto_12

    :goto_13
    :try_start_19
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    goto :goto_f

    :goto_14
    invoke-static {v1, v2}, LCb2;->b(J)J

    move-result-wide v1

    invoke-static {v15}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getSendDiagnosticEvent$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    move-result-object v32

    instance-of v6, v0, LiI1;

    if-nez v6, :cond_10

    move-object/from16 v33, v29

    goto :goto_15

    :cond_10
    move-object/from16 v33, v28

    :goto_15
    sget-object v6, LdY;->d:LdY;

    invoke-static {v1, v2, v6}, LZX;->j(JLdY;)D

    move-result-wide v1

    new-instance v6, Ljava/lang/Double;

    invoke-direct {v6, v1, v2}, Ljava/lang/Double;-><init>(D)V

    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_11

    invoke-static {v1}, Lcom/unity3d/ads/core/extensions/ErrorExtensionsKt;->getErrorTokenOrNull(Ljava/lang/Throwable;)Lus;

    move-result-object v2

    move-object/from16 v39, v2

    goto :goto_17

    :catch_6
    move-exception v0

    move-object v6, v5

    :goto_16
    move-object v5, v15

    move-wide/from16 v1, v30

    goto/16 :goto_30

    :cond_11
    const/16 v39, 0x0

    :goto_17
    const/16 v41, 0xac

    const/16 v42, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v40, 0x0

    move-object/from16 v34, v6

    invoke-static/range {v32 .. v42}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    check-cast v0, Lrj2;

    invoke-virtual {v0}, Lrj2;->h()Lqj2;

    move-result-object v0

    invoke-virtual {v0}, Lqj2;->g()Lt5;

    move-result-object v0
    :try_end_19
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_19 .. :try_end_19} :catch_6

    move v1, v3

    move-object v3, v0

    move-object v0, v13

    move v13, v1

    move-object v6, v5

    move v9, v11

    move-object v8, v14

    move-object/from16 v2, v22

    move-wide/from16 v11, v30

    move v14, v4

    move-object/from16 v1, v19

    move-object/from16 v5, v21

    move-object/from16 v4, v20

    goto/16 :goto_26

    :catch_7
    move-exception v0

    move-wide/from16 v30, v22

    :goto_18
    move-object v6, v5

    move v3, v9

    move v4, v12

    goto :goto_16

    :catch_8
    move-exception v0

    move-wide/from16 v30, v13

    goto :goto_18

    :catch_9
    move-exception v0

    :goto_19
    move-object v1, v6

    move-object v6, v5

    move-object v5, v1

    move/from16 v4, p1

    goto/16 :goto_5

    :catch_a
    move-exception v0

    move-object v5, v6

    :goto_1a
    move-object v6, v4

    goto :goto_19

    :catch_b
    move-exception v0

    move-object v5, v6

    move/from16 p1, v7

    goto :goto_1a

    :catch_c
    move-exception v0

    move-object v5, v6

    move/from16 p1, v7

    move-wide/from16 v13, v32

    goto :goto_1a

    :cond_12
    move-object/from16 v39, v2

    move-object v2, v5

    move-object v5, v6

    move v3, v7

    move-object/from16 v10, v24

    move/from16 v7, v31

    move-wide/from16 v13, v32

    const/16 v24, 0x1

    move-object v6, v4

    move-object/from16 v4, v25

    :try_start_1a
    invoke-static {v6, v3}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$incrementLoadRequestAdmCount(Lcom/unity3d/ads/core/domain/AndroidLoad;Z)V

    invoke-static {v6}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getGetAdPlayerConfigRequest$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;

    move-result-object v20

    move-object/from16 v21, v10

    invoke-virtual/range {v23 .. v23}, LDj0;->g()Lus;

    move-result-object v10

    move/from16 v25, v7

    const-string v7, "getConfigurationToken(...)"

    invoke-static {v10, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, v9, Lcom/unity3d/ads/UnityAdsLoadOptions;->loadConfiguration:Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;

    invoke-static {v7, v4}, Lcom/unity3d/ads/core/extensions/AdFormatExtensions;->toLoadRequestAdFormat(Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;Lr5;)Le5;

    move-result-object v4

    iget-object v7, v9, Lcom/unity3d/ads/UnityAdsLoadOptions;->loadConfiguration:Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;

    iput-object v6, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    move-object/from16 v27, v7

    move-object/from16 v7, v23

    iput-object v7, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    iput-object v2, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$2:Ljava/lang/Object;

    iput-object v1, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$3:Ljava/lang/Object;

    iput-object v9, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$4:Ljava/lang/Object;

    iput-object v11, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$5:Ljava/lang/Object;

    iput-object v12, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$6:Ljava/lang/Object;

    iput-object v0, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$7:Ljava/lang/Object;

    iput-object v15, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$8:Ljava/lang/Object;

    move-object/from16 v0, v39

    iput-object v0, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$9:Ljava/lang/Object;

    iput v3, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iput v8, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I

    iput-wide v13, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    move-object/from16 v23, v7

    move/from16 v7, v25

    iput v7, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$2:I

    move-object/from16 v39, v0

    const/4 v0, 0x3

    iput v0, v5, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->label:I
    :try_end_1a
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_1a .. :try_end_1a} :catch_15

    move-object/from16 v0, v20

    move/from16 v20, v3

    move-object v3, v10

    move-object v10, v6

    move-object v6, v5

    move-object/from16 v5, v27

    :try_start_1b
    invoke-interface/range {v0 .. v6}, Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;->invoke(Ljava/lang/String;Lus;Lus;Le5;Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1b
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_1b .. :try_end_1b} :catch_14

    move-object/from16 v3, v21

    if-ne v0, v3, :cond_13

    move-object v10, v3

    goto/16 :goto_28

    :cond_13
    move v4, v8

    move-object v8, v2

    move-object v2, v12

    move-object v12, v10

    move v10, v4

    move-object/from16 v21, v3

    move-object v5, v9

    move-object v4, v11

    move/from16 v11, v20

    move v9, v7

    move-object v7, v1

    move-object v1, v15

    move-object/from16 v15, v39

    goto/16 :goto_0

    :goto_1b
    :try_start_1c
    check-cast v0, Lnj2;

    invoke-static {v12}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getGetRequestPolicy$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/domain/GetRequestPolicy;

    move-result-object v20

    invoke-interface/range {v20 .. v20}, Lcom/unity3d/ads/core/domain/GetRequestPolicy;->invoke()Lcom/unity3d/ads/gatewayclient/RequestPolicy;

    move-result-object v20
    :try_end_1c
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_1c .. :try_end_1c} :catch_13

    move-wide/from16 v25, v13

    :try_start_1d
    invoke-static {}, LP11;->a()J

    move-result-wide v13
    :try_end_1d
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_1d .. :try_end_1d} :catch_12

    move-object/from16 v23, v0

    :try_start_1e
    invoke-static {v12}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getGatewayClient$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/gatewayclient/GatewayClient;

    move-result-object v0

    sget-object v27, Lcom/unity3d/ads/core/data/model/OperationType;->LOAD_HEADER_BIDDING:Lcom/unity3d/ads/core/data/model/OperationType;

    move-object/from16 p1, v0

    iget-object v0, v5, Lcom/unity3d/ads/UnityAdsLoadOptions;->loadConfiguration:Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_d

    if-eqz v0, :cond_14

    :try_start_1f
    invoke-virtual {v0}, Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;->getMediationInfo()Lcom/unity3d/ads/MediationInfo;

    move-result-object v0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_8

    goto :goto_1c

    :catchall_8
    move-exception v0

    move-object/from16 v30, v1

    move-object/from16 v19, v2

    move-object/from16 v20, v4

    move-object/from16 v23, v8

    move-wide/from16 v1, v25

    move-object v8, v3

    move/from16 v26, v10

    move-wide v3, v13

    move-object/from16 v10, v21

    move-object/from16 v21, v5

    move-object v5, v12

    goto/16 :goto_22

    :cond_14
    const/4 v0, 0x0

    :goto_1c
    :try_start_20
    iput-object v12, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    iput-object v3, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    iput-object v8, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$2:Ljava/lang/Object;

    iput-object v7, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$3:Ljava/lang/Object;

    iput-object v5, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$4:Ljava/lang/Object;

    iput-object v4, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$5:Ljava/lang/Object;

    iput-object v2, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$6:Ljava/lang/Object;

    iput-object v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$7:Ljava/lang/Object;

    iput-object v15, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$8:Ljava/lang/Object;
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_d

    move-object/from16 v30, v1

    const/4 v1, 0x0

    :try_start_21
    iput-object v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$9:Ljava/lang/Object;

    iput v11, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iput v10, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_c

    move-object/from16 v31, v2

    move-wide/from16 v1, v25

    :try_start_22
    iput-wide v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    iput v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$2:I

    iput-wide v13, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$1:J

    move-object/from16 v25, v0

    const/4 v0, 0x4

    iput v0, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->label:I
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_b

    move-wide/from16 v32, v1

    const/4 v1, 0x0

    move-object v2, v7

    const/4 v7, 0x1

    move-object/from16 v19, v8

    const/4 v8, 0x0

    move-object/from16 v0, p1

    move/from16 v26, v10

    move-object/from16 v10, v21

    move-object/from16 v21, v2

    move-object/from16 v2, v23

    move-object/from16 v23, v3

    move-object/from16 v3, v20

    move-object/from16 v20, v19

    move-object/from16 v19, v5

    move-object/from16 v5, v25

    move-object/from16 v25, v4

    move-object/from16 v4, v27

    :try_start_23
    invoke-static/range {v0 .. v8}, Lcom/unity3d/ads/gatewayclient/GatewayClient$DefaultImpls;->request$default(Lcom/unity3d/ads/gatewayclient/GatewayClient;Ljava/lang/String;Lnj2;Lcom/unity3d/ads/gatewayclient/RequestPolicy;Lcom/unity3d/ads/core/data/model/OperationType;Lcom/unity3d/ads/MediationInfo;LyF;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_a

    if-ne v0, v10, :cond_15

    goto/16 :goto_28

    :cond_15
    move v1, v9

    move v2, v11

    move-wide v3, v13

    move-object/from16 v9, v21

    move-object/from16 v11, v23

    move/from16 v5, v26

    move-wide/from16 v7, v32

    move-object/from16 v21, v19

    move-object/from16 v23, v20

    move-object/from16 v20, v25

    move-object/from16 v19, v31

    move-object/from16 v25, v12

    :goto_1d
    :try_start_24
    check-cast v0, Lrj2;
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_9

    move-object/from16 v14, v19

    move-object/from16 v19, v21

    move-object/from16 v21, v9

    move v9, v1

    move-object/from16 v43, v11

    move v11, v2

    move-wide v1, v7

    move-object/from16 v8, v43

    :goto_1e
    move-object/from16 v35, v15

    move-object/from16 v13, v30

    goto/16 :goto_23

    :catchall_9
    move-exception v0

    move/from16 v26, v5

    move-object/from16 v5, v25

    move-object/from16 v43, v9

    move v9, v1

    move-object/from16 v44, v11

    move v11, v2

    move-wide v1, v7

    move-object/from16 v7, v43

    move-object/from16 v8, v44

    goto :goto_22

    :catchall_a
    move-exception v0

    move-object v5, v12

    move-wide v3, v13

    move-object/from16 v7, v21

    :goto_1f
    move-object/from16 v8, v23

    move-wide/from16 v1, v32

    :goto_20
    move-object/from16 v21, v19

    move-object/from16 v23, v20

    move-object/from16 v20, v25

    move-object/from16 v19, v31

    goto :goto_22

    :catchall_b
    move-exception v0

    move-wide/from16 v32, v1

    move-object/from16 v23, v3

    move-object/from16 v25, v4

    move-object/from16 v19, v5

    move-object/from16 v20, v8

    move/from16 v26, v10

    move-object/from16 v10, v21

    move-object/from16 v21, v7

    move-object v5, v12

    move-wide v3, v13

    move-object/from16 v8, v23

    goto :goto_20

    :catchall_c
    move-exception v0

    :goto_21
    move-object/from16 v31, v2

    move-object/from16 v23, v3

    move-object/from16 v19, v5

    move-object/from16 v20, v8

    move-wide/from16 v32, v25

    move-object/from16 v25, v4

    move/from16 v26, v10

    move-object/from16 v10, v21

    move-object/from16 v21, v7

    move-object v5, v12

    move-wide v3, v13

    goto :goto_1f

    :catchall_d
    move-exception v0

    move-object/from16 v30, v1

    goto :goto_21

    :goto_22
    :try_start_25
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0
    :try_end_25
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_25 .. :try_end_25} :catch_11

    move-object/from16 v25, v5

    move-object/from16 v14, v19

    move-object/from16 v19, v21

    move/from16 v5, v26

    move-object/from16 v21, v7

    goto :goto_1e

    :goto_23
    :try_start_26
    invoke-static {v3, v4}, LCb2;->b(J)J

    move-result-wide v3

    invoke-static/range {v25 .. v25}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getSendDiagnosticEvent$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    move-result-object v30

    instance-of v7, v0, LiI1;

    if-nez v7, :cond_16

    move-object/from16 v31, v29

    goto :goto_24

    :cond_16
    move-object/from16 v31, v28

    :goto_24
    sget-object v7, LdY;->d:LdY;

    invoke-static {v3, v4, v7}, LZX;->j(JLdY;)D

    move-result-wide v3

    new-instance v7, Ljava/lang/Double;

    invoke-direct {v7, v3, v4}, Ljava/lang/Double;-><init>(D)V

    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v3

    if-eqz v3, :cond_17

    invoke-static {v3}, Lcom/unity3d/ads/core/extensions/ErrorExtensionsKt;->getErrorTokenOrNull(Ljava/lang/Throwable;)Lus;

    move-result-object v3

    move-object/from16 v37, v3

    goto :goto_25

    :catch_d
    move-exception v0

    move v3, v5

    move v4, v11

    move-object/from16 v5, v25

    goto/16 :goto_30

    :cond_17
    const/16 v37, 0x0

    :goto_25
    const/16 v39, 0xac

    const/16 v40, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v38, 0x0

    move-object/from16 v32, v7

    invoke-static/range {v30 .. v40}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    check-cast v0, Lrj2;

    invoke-virtual {v0}, Lrj2;->i()Z

    move-result v3
    :try_end_26
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_26 .. :try_end_26} :catch_d

    const-string v4, "getError(...)"

    if-eqz v3, :cond_19

    :try_start_27
    new-instance v26, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;

    invoke-virtual {v0}, Lrj2;->f()LL10;

    move-result-object v3

    invoke-virtual {v3}, LL10;->g()LM10;

    move-result-object v27

    invoke-virtual {v0}, Lrj2;->f()LL10;

    move-result-object v3

    invoke-virtual {v3}, LL10;->g()LM10;

    move-result-object v3

    invoke-static {v3}, Lcom/unity3d/ads/UnityAdsErrorKt;->getLoadErrorMsg(LM10;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_18

    const-string v3, "Internal error"

    :cond_18
    move-object/from16 v28, v3

    const-string v30, "gateway"

    invoke-virtual {v0}, Lrj2;->f()LL10;

    move-result-object v3

    invoke-virtual {v3}, LL10;->h()Ljava/lang/String;

    move-result-object v31

    invoke-virtual {v0}, Lrj2;->f()LL10;

    move-result-object v0

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/unity3d/ads/core/extensions/ErrorExtensionsKt;->getErrorTokenOrNull(LL10;)Lus;

    move-result-object v32

    const/16 v33, 0x4

    const/16 v34, 0x0

    const/16 v29, 0x0

    invoke-direct/range {v26 .. v34}, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;-><init>(LM10;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;Lus;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-wide v13, v1

    move v8, v5

    move v7, v11

    move-object/from16 v0, v26

    goto/16 :goto_31

    :cond_19
    invoke-virtual {v0}, Lrj2;->h()Lqj2;

    move-result-object v0

    invoke-virtual {v0}, Lqj2;->f()Lj5;

    move-result-object v0

    invoke-static {}, Lt5;->x()Ls5;

    move-result-object v3

    const-string v7, "newBuilder(...)"

    invoke-static {v3, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8}, LDj0;->e()Lus;

    move-result-object v7

    move-object/from16 v12, v22

    invoke-static {v7, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v7}, Ls5;->b(Lus;)V

    invoke-virtual {v8}, LDj0;->f()I

    move-result v7

    invoke-virtual {v3, v7}, Ls5;->d(I)V

    invoke-virtual {v0}, Lj5;->m()Lus;

    move-result-object v7

    const-string v8, "getTrackingToken(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v7}, Ls5;->i(Lus;)V

    invoke-virtual {v0}, Lj5;->k()Lus;

    move-result-object v7

    const-string v8, "getImpressionConfiguration(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v7}, Ls5;->g(Lus;)V

    invoke-virtual {v0}, Lj5;->l()I

    move-result v7

    invoke-virtual {v3, v7}, Ls5;->h(I)V

    invoke-virtual {v0}, Lj5;->n()Lrs2;

    move-result-object v7

    const-string v8, "getWebviewConfiguration(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v7}, Ls5;->j(Lrs2;)V

    invoke-virtual {v0}, Lj5;->f()Lus;

    move-result-object v7

    const-string v8, "getAdDataRefreshToken(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v7}, Ls5;->c(Lus;)V

    invoke-virtual {v0}, Lj5;->h()LXt;

    move-result-object v7

    const-string v8, "getCampaignMetadata(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v7}, Ls5;->e(LXt;)V

    invoke-virtual {v0}, Lj5;->o()Z

    move-result v7

    if-eqz v7, :cond_1a

    invoke-virtual {v0}, Lj5;->j()LL10;

    move-result-object v7

    invoke-static {v7, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v7}, Ls5;->f(LL10;)V

    :cond_1a
    invoke-virtual {v0}, Lj5;->e()Lus;

    move-result-object v4

    invoke-static {v4, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Lus;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_1b

    invoke-virtual {v0}, Lj5;->e()Lus;

    move-result-object v4

    invoke-static {v4, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v4}, Ls5;->b(Lus;)V

    invoke-virtual {v0}, Lj5;->g()I

    move-result v0

    invoke-virtual {v3, v0}, Ls5;->d(I)V

    :cond_1b
    invoke-virtual {v3}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v0

    const-string v3, "build(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lt5;
    :try_end_27
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_27 .. :try_end_27} :catch_d

    move-object v3, v0

    move-object v0, v13

    move-object v8, v14

    move-object/from16 v15, v25

    move v13, v5

    move v14, v11

    move-wide v11, v1

    move-object/from16 v2, v23

    move-object/from16 v4, v20

    move-object/from16 v5, v21

    move-object/from16 v1, v19

    :goto_26
    :try_start_28
    invoke-static {v15}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getHandleGatewayAdResponse$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;

    move-result-object v7

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    if-eqz v9, :cond_1c

    move/from16 v17, v24

    goto :goto_27

    :cond_1c
    const/16 v17, 0x0

    :goto_27
    iput-object v15, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$0:Ljava/lang/Object;

    iput-object v2, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$1:Ljava/lang/Object;

    const/4 v9, 0x0

    iput-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$2:Ljava/lang/Object;

    iput-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$3:Ljava/lang/Object;

    iput-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$4:Ljava/lang/Object;

    iput-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$5:Ljava/lang/Object;

    iput-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$6:Ljava/lang/Object;

    iput-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$7:Ljava/lang/Object;

    iput-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$8:Ljava/lang/Object;

    iput-object v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->L$9:Ljava/lang/Object;

    iput v14, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$0:I

    iput v13, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->I$1:I

    iput-wide v11, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->J$0:J

    const/4 v9, 0x5

    iput v9, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->label:I
    :try_end_28
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_28 .. :try_end_28} :catch_10

    move-object v9, v6

    move-object v6, v0

    move-object v0, v7

    move/from16 v7, v17

    :try_start_29
    invoke-interface/range {v0 .. v9}, Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;->invoke(Lcom/unity3d/ads/UnityAdsLoadOptions;Lus;Lt5;Landroid/content/Context;Ljava/lang/String;LjT;ZLcom/unity3d/ads/core/domain/LoadContext;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_29
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_29 .. :try_end_29} :catch_f

    move-object v6, v9

    if-ne v0, v10, :cond_1d

    :goto_28
    return-object v10

    :cond_1d
    move v3, v13

    move v4, v14

    move-object v5, v15

    :goto_29
    :try_start_2a
    check-cast v0, Lcom/unity3d/ads/core/data/model/LoadResult;

    instance-of v1, v0, Lcom/unity3d/ads/core/data/model/LoadResult$Success;

    if-eqz v1, :cond_1f

    invoke-static {v5}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getAdRepository$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/data/repository/AdRepository;

    move-result-object v0

    invoke-interface {v0, v2}, Lcom/unity3d/ads/core/data/repository/AdRepository;->getAd(Lus;)Lcom/unity3d/ads/core/data/model/AdObject;

    move-result-object v0

    if-nez v0, :cond_1e

    new-instance v13, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;

    sget-object v14, LM10;->b:LM10;

    const-string v15, "[UnityAds] Ad not found"

    const-string v17, "ad_object_not_found"

    const/16 v20, 0x34

    const/16 v21, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-direct/range {v13 .. v21}, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;-><init>(LM10;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;Lus;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v0, v13

    goto :goto_2a

    :catch_e
    move-exception v0

    move-wide v1, v11

    goto/16 :goto_30

    :cond_1e
    new-instance v1, Lcom/unity3d/ads/core/data/model/LoadResult$Success;

    invoke-direct {v1, v0}, Lcom/unity3d/ads/core/data/model/LoadResult$Success;-><init>(Lcom/unity3d/ads/core/data/model/AdObject;)V

    move-object v0, v1

    goto :goto_2a

    :cond_1f
    instance-of v1, v0, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;

    if-eqz v1, :cond_20

    :goto_2a
    move-wide v13, v11

    :goto_2b
    move-object/from16 v30, v0

    move v8, v3

    move v7, v4

    goto/16 :goto_4

    :cond_20
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
    :try_end_2a
    .catch Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException; {:try_start_2a .. :try_end_2a} :catch_e

    :catch_f
    move-exception v0

    move-object v6, v9

    :goto_2c
    move-wide v1, v11

    move v3, v13

    move v4, v14

    move-object v5, v15

    goto :goto_30

    :catch_10
    move-exception v0

    goto :goto_2c

    :catch_11
    move-exception v0

    move v4, v11

    move/from16 v3, v26

    goto :goto_30

    :catch_12
    move-exception v0

    move-wide/from16 v32, v25

    move/from16 v26, v10

    :goto_2d
    move v4, v11

    move-object v5, v12

    move/from16 v3, v26

    goto/16 :goto_9

    :catch_13
    move-exception v0

    move/from16 v26, v10

    move-wide/from16 v32, v13

    goto :goto_2d

    :catch_14
    move-exception v0

    :goto_2e
    move v3, v8

    move-object v5, v10

    :goto_2f
    move-wide v1, v13

    move/from16 v4, v20

    goto :goto_30

    :catch_15
    move-exception v0

    move/from16 v20, v3

    move-object v10, v6

    move-object v6, v5

    goto :goto_2e

    :catch_16
    move-exception v0

    move-object v10, v4

    move/from16 v20, v7

    goto :goto_2e

    :catch_17
    move-exception v0

    move/from16 v20, v7

    move-object/from16 v10, v22

    goto :goto_2e

    :catch_18
    move-exception v0

    move-object v10, v5

    move/from16 v20, v7

    move v3, v8

    goto :goto_2f

    :goto_30
    invoke-static {v5, v0}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$handleGatewayException(Lcom/unity3d/ads/core/domain/AndroidLoad;Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException;)Lcom/unity3d/ads/core/data/model/LoadResult$Failure;

    move-result-object v0

    move-wide v13, v1

    goto :goto_2b

    :goto_31
    if-nez v7, :cond_23

    if-nez v8, :cond_23

    iget-object v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidLoad;

    invoke-static {v1}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getSessionRepository$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/data/repository/SessionRepository;

    move-result-object v1

    invoke-static {v13, v14}, LLz;->b(J)D

    move-result-wide v2

    double-to-int v2, v2

    invoke-interface {v1, v2}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setLastLoadLatency(I)V

    instance-of v1, v0, Lcom/unity3d/ads/core/data/model/LoadResult$Success;

    if-eqz v1, :cond_21

    iget-object v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidLoad;

    invoke-static {v1}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getSessionRepository$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/data/repository/SessionRepository;

    move-result-object v1

    invoke-interface {v1}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->incrementSuccessCount()V

    goto :goto_32

    :cond_21
    instance-of v1, v0, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;

    if-eqz v1, :cond_22

    iget-object v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidLoad;

    invoke-static {v1}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getSessionRepository$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/data/repository/SessionRepository;

    move-result-object v1

    invoke-interface {v1}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->incrementAllErrorsCount()V

    iget-object v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidLoad;

    move-object v2, v0

    check-cast v2, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;

    invoke-static {v1, v2}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$isCachePhaseFailure(Lcom/unity3d/ads/core/domain/AndroidLoad;Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Z

    move-result v1

    if-eqz v1, :cond_23

    iget-object v1, v6, Lcom/unity3d/ads/core/domain/AndroidLoad$invoke$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidLoad;

    invoke-static {v1}, Lcom/unity3d/ads/core/domain/AndroidLoad;->access$getSessionRepository$p(Lcom/unity3d/ads/core/domain/AndroidLoad;)Lcom/unity3d/ads/core/data/repository/SessionRepository;

    move-result-object v1

    invoke-interface {v1}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->incrementCacheTimeoutErrorsCount()V

    goto :goto_32

    :cond_22
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_23
    :goto_32
    return-object v0
.end method
