.class public final Lcom/adapty/internal/crossplatform/AdaptyCustomAssetsDeserializer;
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
        "Lcom/adapty/internal/crossplatform/AdaptyCustomAssetsDeserializer;",
        "LMB0;",
        "Lcom/adapty/ui/AdaptyCustomAssets;",
        "<init>",
        "()V",
        "LPB0;",
        "json",
        "Ljava/lang/reflect/Type;",
        "typeOfT",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/ui/AdaptyCustomAssets;",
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
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/ui/AdaptyCustomAssets;
    .locals 5

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfT"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p2, p1, LzB0;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    check-cast p1, LzB0;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_8

    .line 3
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    iget-object p1, p1, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    .line 5
    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 6
    check-cast v1, LPB0;

    .line 7
    instance-of v2, v1, LgC0;

    if-nez v2, :cond_2

    :goto_2
    move-object v3, v0

    goto :goto_4

    .line 8
    :cond_2
    :try_start_0
    move-object v2, v1

    check-cast v2, LgC0;

    const-string v3, "id"

    invoke-virtual {v2, v3}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object v2

    invoke-virtual {v2}, LlC0;->n()Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v2

    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    .line 9
    :goto_3
    instance-of v3, v2, LiI1;

    if-eqz v3, :cond_3

    move-object v2, v0

    .line 10
    :cond_3
    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_4

    goto :goto_2

    .line 11
    :cond_4
    const-class v3, Lcom/adapty/ui/AdaptyCustomAsset;

    move-object v4, p3

    check-cast v4, LGU1;

    invoke-virtual {v4, v1, v3}, LGU1;->b(LPB0;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/AdaptyCustomAsset;

    if-nez v1, :cond_5

    goto :goto_2

    .line 12
    :cond_5
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_4
    if-eqz v3, :cond_1

    .line 13
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 14
    :cond_6
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_7

    .line 15
    sget-object p1, Lcom/adapty/ui/AdaptyCustomAssets;->Companion:Lcom/adapty/ui/AdaptyCustomAssets$Companion;

    invoke-static {p2}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/adapty/ui/AdaptyCustomAssets$Companion;->of(Ljava/util/Map;)Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object p1

    goto :goto_5

    .line 16
    :cond_7
    sget-object p1, Lcom/adapty/ui/AdaptyCustomAssets;->Empty:Lcom/adapty/ui/AdaptyCustomAssets;

    :goto_5
    return-object p1

    :cond_8
    return-object v0
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetsDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object p1

    return-object p1
.end method
