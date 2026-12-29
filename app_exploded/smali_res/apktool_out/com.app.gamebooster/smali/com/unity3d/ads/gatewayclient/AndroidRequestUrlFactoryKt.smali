.class public final Lcom/unity3d/ads/gatewayclient/AndroidRequestUrlFactoryKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/gatewayclient/AndroidRequestUrlFactoryKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/unity3d/ads/core/data/model/OperationType;",
        "Lkw0;",
        "getRequestUrlOverrideType",
        "(Lcom/unity3d/ads/core/data/model/OperationType;)Lkw0;",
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
.method public static final synthetic access$getRequestUrlOverrideType(Lcom/unity3d/ads/core/data/model/OperationType;)Lkw0;
    .locals 0

    invoke-static {p0}, Lcom/unity3d/ads/gatewayclient/AndroidRequestUrlFactoryKt;->getRequestUrlOverrideType(Lcom/unity3d/ads/core/data/model/OperationType;)Lkw0;

    move-result-object p0

    return-object p0
.end method

.method private static final getRequestUrlOverrideType(Lcom/unity3d/ads/core/data/model/OperationType;)Lkw0;
    .locals 1

    sget-object v0, Lcom/unity3d/ads/gatewayclient/AndroidRequestUrlFactoryKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    packed-switch p0, :pswitch_data_0

    const/4 p0, 0x0

    return-object p0

    :pswitch_0
    sget-object p0, Lkw0;->p:Lkw0;

    return-object p0

    :pswitch_1
    sget-object p0, Lkw0;->e:Lkw0;

    return-object p0

    :pswitch_2
    sget-object p0, Lkw0;->f:Lkw0;

    return-object p0

    :pswitch_3
    sget-object p0, Lkw0;->h:Lkw0;

    return-object p0

    :pswitch_4
    sget-object p0, Lkw0;->n:Lkw0;

    return-object p0

    :pswitch_5
    sget-object p0, Lkw0;->k:Lkw0;

    return-object p0

    :pswitch_6
    sget-object p0, Lkw0;->c:Lkw0;

    return-object p0

    :pswitch_7
    sget-object p0, Lkw0;->i:Lkw0;

    return-object p0

    :pswitch_8
    sget-object p0, Lkw0;->j:Lkw0;

    return-object p0

    :pswitch_9
    sget-object p0, Lkw0;->g:Lkw0;

    return-object p0

    :pswitch_a
    sget-object p0, Lkw0;->d:Lkw0;

    return-object p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
