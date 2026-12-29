.class public final Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;",
        "failure",
        "Log1;",
        "errorTypeFor",
        "(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Log1;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final errorTypeFor(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Log1;
    .locals 3

    const-string v0, "failure"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;->getThrowable()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v1, v0, Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    instance-of v0, v0, Lcom/unity3d/ads/core/data/model/exception/GatewayException;

    if-nez v0, :cond_0

    return-object v2

    :cond_0
    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;->getReason()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "asset_cache"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_0

    :sswitch_1
    const-string v0, "webview_assets_cache"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_0

    :sswitch_2
    const-string v0, "invalid_admarkup"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    sget-object p1, Log1;->g:Log1;

    return-object p1

    :sswitch_3
    const-string v0, "timeout_initialization"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_0

    :sswitch_4
    const-string v0, "gateway"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    sget-object p1, Log1;->d:Log1;

    return-object p1

    :sswitch_5
    const-string v0, "adviewer"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    sget-object p1, Log1;->i:Log1;

    return-object p1

    :sswitch_6
    const-string v0, "invalid_url"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_0

    :sswitch_7
    const-string v0, "no_webview_entry_point"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_0

    :cond_4
    sget-object p1, Log1;->h:Log1;

    return-object p1

    :sswitch_8
    const-string v0, "timeout"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    :goto_0
    return-object v2

    :cond_5
    sget-object p1, Log1;->c:Log1;

    return-object p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4e50b29f -> :sswitch_8
        -0x43723f41 -> :sswitch_7
        -0x38caecd9 -> :sswitch_6
        -0x2a6ba80b -> :sswitch_5
        -0xb45b9bc -> :sswitch_4
        0x5d80b3e -> :sswitch_3
        0x259e4153 -> :sswitch_2
        0x3df0c24c -> :sswitch_1
        0x5e4a0973 -> :sswitch_0
    .end sparse-switch
.end method
