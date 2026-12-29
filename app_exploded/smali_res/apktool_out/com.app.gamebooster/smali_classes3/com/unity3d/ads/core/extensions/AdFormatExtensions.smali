.class public final Lcom/unity3d/ads/core/extensions/AdFormatExtensions;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/core/extensions/AdFormatExtensions$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/unity3d/ads/AdFormat;",
        "Le5;",
        "toProtoAdFormat",
        "(Lcom/unity3d/ads/AdFormat;)Le5;",
        "Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;",
        "Lr5;",
        "bannerSize",
        "toLoadRequestAdFormat",
        "(Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;Lr5;)Le5;",
        "unity-ads_defaultRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final toLoadRequestAdFormat(Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;Lr5;)Le5;
    .locals 0

    if-eqz p1, :cond_0

    sget-object p0, Le5;->e:Le5;

    return-object p0

    :cond_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;->getAdFormat()Lcom/unity3d/ads/AdFormat;

    move-result-object p0

    if-nez p0, :cond_2

    :cond_1
    sget-object p0, Lcom/unity3d/ads/AdFormat;->UNSPECIFIED:Lcom/unity3d/ads/AdFormat;

    :cond_2
    invoke-static {p0}, Lcom/unity3d/ads/core/extensions/AdFormatExtensions;->toProtoAdFormat(Lcom/unity3d/ads/AdFormat;)Le5;

    move-result-object p0

    return-object p0
.end method

.method public static final toProtoAdFormat(Lcom/unity3d/ads/AdFormat;)Le5;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/unity3d/ads/core/extensions/AdFormatExtensions$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    if-eq p0, v0, :cond_3

    const/4 v0, 0x2

    if-eq p0, v0, :cond_2

    const/4 v0, 0x3

    if-eq p0, v0, :cond_1

    const/4 v0, 0x4

    if-ne p0, v0, :cond_0

    sget-object p0, Le5;->d:Le5;

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    sget-object p0, Le5;->c:Le5;

    return-object p0

    :cond_2
    sget-object p0, Le5;->e:Le5;

    return-object p0

    :cond_3
    sget-object p0, Le5;->b:Le5;

    return-object p0
.end method
