.class public final Lcom/adapty/internal/crossplatform/AdaptyReplacementModeDeserializer;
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
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyReplacementModeDeserializer;",
        "LMB0;",
        "Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;",
        "<init>",
        "()V",
        "LPB0;",
        "json",
        "Ljava/lang/reflect/Type;",
        "typeOfT",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;",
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
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;
    .locals 1

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfT"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LPB0;->n()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result p2

    sparse-switch p2, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string p2, "with_time_proration"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    sget-object p1, Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;->WITH_TIME_PRORATION:Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;

    return-object p1

    .line 4
    :sswitch_1
    const-string p2, "without_proration"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    sget-object p1, Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;->WITHOUT_PRORATION:Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;

    return-object p1

    .line 6
    :sswitch_2
    const-string p2, "deferred"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    .line 7
    :cond_2
    sget-object p1, Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;->DEFERRED:Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;

    return-object p1

    .line 8
    :sswitch_3
    const-string p2, "charge_prorated_price"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_0

    .line 9
    :cond_3
    sget-object p1, Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;->CHARGE_PRORATED_PRICE:Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;

    return-object p1

    .line 10
    :sswitch_4
    const-string p2, "charge_full_price"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_0

    .line 11
    :cond_4
    sget-object p1, Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;->CHARGE_FULL_PRICE:Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;

    return-object p1

    :cond_5
    :goto_0
    const/4 p1, 0x0

    return-object p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6453f5fc -> :sswitch_4
        -0xceb7314 -> :sswitch_3
        0x269e07df -> :sswitch_2
        0x63528ff9 -> :sswitch_1
        0x732c3857 -> :sswitch_0
    .end sparse-switch
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyReplacementModeDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;

    move-result-object p1

    return-object p1
.end method
