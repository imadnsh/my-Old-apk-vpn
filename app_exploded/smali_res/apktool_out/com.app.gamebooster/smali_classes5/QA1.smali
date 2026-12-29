.class public final LQA1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:LQA1;


# instance fields
.field public a:Lorg/json/JSONObject;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LQA1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    const-string v2, "{\"analytics_auto_collection_enabled\":false,\"analytics_default_allow_ad_storage\":false,\"analytics_default_allow_analytics_storage\":false,\"analytics_default_allow_ad_user_data\":false,\"analytics_default_allow_ad_personalization_signals\":false}"

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v1, v0, LQA1;->a:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    sput-object v0, LQA1;->b:LQA1;

    return-void
.end method
