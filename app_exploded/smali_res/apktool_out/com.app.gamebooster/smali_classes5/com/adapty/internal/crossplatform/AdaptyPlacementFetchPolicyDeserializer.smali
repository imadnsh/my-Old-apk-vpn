.class public final Lcom/adapty/internal/crossplatform/AdaptyPlacementFetchPolicyDeserializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMB0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LMB0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyPlacementFetchPolicyDeserializer;",
        "LMB0;",
        "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
        "<init>",
        "()V",
        "LPB0;",
        "json",
        "Ljava/lang/reflect/Type;",
        "typeOfT",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptyPlacementFetchPolicy;
    .locals 2

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfT"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p2, p1, LgC0;

    const/4 p3, 0x0

    if-eqz p2, :cond_0

    check-cast p1, LgC0;

    goto :goto_0

    :cond_0
    move-object p1, p3

    :goto_0
    if-nez p1, :cond_1

    sget-object p1, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->Default:Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    return-object p1

    .line 3
    :cond_1
    const-string p2, "type"

    invoke-virtual {p1, p2}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p2

    if-eqz p2, :cond_3

    .line 4
    instance-of v0, p2, LlC0;

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    move-object p2, p3

    :goto_1
    if-eqz p2, :cond_3

    .line 5
    invoke-virtual {p2}, LPB0;->n()Ljava/lang/String;

    move-result-object p2

    goto :goto_2

    :cond_3
    move-object p2, p3

    :goto_2
    if-eqz p2, :cond_c

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, -0x3e509513

    if-eq v0, v1, :cond_7

    const p1, 0x274970ba

    if-eq v0, p1, :cond_5

    const p1, 0x692cafe3

    if-eq v0, p1, :cond_4

    goto :goto_4

    :cond_4
    const-string p1, "return_cache_data_else_load"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_c

    .line 6
    sget-object p1, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->ReturnCacheDataElseLoad:Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    return-object p1

    .line 7
    :cond_5
    const-string p1, "reload_revalidating_cache_data"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_4

    .line 8
    :cond_6
    sget-object p1, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->ReloadRevalidatingCacheData:Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    return-object p1

    .line 9
    :cond_7
    const-string v0, "return_cache_data_if_not_expired_else_load"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_8

    goto :goto_4

    .line 10
    :cond_8
    const-string p2, "max_age"

    invoke-virtual {p1, p2}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p1

    if-eqz p1, :cond_a

    .line 11
    instance-of p2, p1, LlC0;

    if-eqz p2, :cond_9

    goto :goto_3

    :cond_9
    move-object p1, p3

    :goto_3
    if-eqz p1, :cond_a

    .line 12
    invoke-virtual {p1}, LPB0;->m()Ljava/lang/Number;

    move-result-object p1

    if-eqz p1, :cond_a

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p1

    const/16 p3, 0x3e8

    int-to-double v0, p3

    mul-double/2addr p1, v0

    double-to-long p1, p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    :cond_a
    if-eqz p3, :cond_b

    .line 13
    sget-object p1, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->Companion:Lcom/adapty/models/AdaptyPlacementFetchPolicy$Companion;

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide p2

    invoke-virtual {p1, p2, p3}, Lcom/adapty/models/AdaptyPlacementFetchPolicy$Companion;->ReturnCacheDataIfNotExpiredElseLoad(J)Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    move-result-object p1

    return-object p1

    .line 14
    :cond_b
    sget-object p1, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->Default:Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    return-object p1

    .line 15
    :cond_c
    :goto_4
    sget-object p1, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->Default:Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    return-object p1
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyPlacementFetchPolicyDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    move-result-object p1

    return-object p1
.end method
