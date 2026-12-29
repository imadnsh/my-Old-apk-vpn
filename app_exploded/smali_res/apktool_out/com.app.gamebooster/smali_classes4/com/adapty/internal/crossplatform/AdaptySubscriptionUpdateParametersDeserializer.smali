.class public final Lcom/adapty/internal/crossplatform/AdaptySubscriptionUpdateParametersDeserializer;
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
        "Lcom/adapty/internal/crossplatform/AdaptySubscriptionUpdateParametersDeserializer;",
        "LMB0;",
        "Lcom/adapty/models/AdaptySubscriptionUpdateParameters;",
        "<init>",
        "()V",
        "LPB0;",
        "json",
        "Ljava/lang/reflect/Type;",
        "typeOfT",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptySubscriptionUpdateParameters;",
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
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptySubscriptionUpdateParameters;
    .locals 3

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfT"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p2, p1, LgC0;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    check-cast p1, LgC0;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_3

    .line 3
    :try_start_0
    const-string p2, "old_sub_vendor_product_id"

    invoke-virtual {p1, p2}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p2

    invoke-virtual {p2}, LlC0;->n()Ljava/lang/String;

    move-result-object p2

    const-string v1, "jsonObject.getAsJsonPrim\u2026dor_product_id\").asString"

    invoke-static {p2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, ":"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x6

    invoke-static {p2, v1, v2}, Lx12;->X0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    move-result-object p2

    const/4 v1, 0x0

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    .line 4
    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    .line 5
    :goto_1
    instance-of v1, p2, LiI1;

    if-eqz v1, :cond_1

    move-object p2, v0

    .line 6
    :cond_1
    check-cast p2, Ljava/lang/String;

    .line 7
    const-string v1, "replacement_mode"

    invoke-virtual {p1, v1}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p1

    if-eqz p2, :cond_3

    if-nez p1, :cond_2

    goto :goto_2

    .line 8
    :cond_2
    new-instance v0, Lcom/adapty/models/AdaptySubscriptionUpdateParameters;

    .line 9
    const-class v1, Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;

    check-cast p3, LGU1;

    invoke-virtual {p3, p1, v1}, LGU1;->b(LPB0;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    const-string p3, "context.deserialize(repl\u2026lacementMode::class.java)"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;

    .line 10
    invoke-direct {v0, p2, p1}, Lcom/adapty/models/AdaptySubscriptionUpdateParameters;-><init>(Ljava/lang/String;Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;)V

    :cond_3
    :goto_2
    return-object v0
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptySubscriptionUpdateParametersDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptySubscriptionUpdateParameters;

    move-result-object p1

    return-object p1
.end method
