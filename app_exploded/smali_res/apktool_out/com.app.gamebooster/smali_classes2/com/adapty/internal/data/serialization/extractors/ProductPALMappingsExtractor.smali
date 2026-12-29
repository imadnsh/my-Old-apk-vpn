.class public final Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 \u00082\u00020\u0001:\u0001\u0008B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor;",
        "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;",
        "<init>",
        "()V",
        "LPB0;",
        "jsonElement",
        "extract",
        "(LPB0;)LPB0;",
        "Companion",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final Companion:Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor$Companion;

.field public static final accessLevelIdKey:Ljava/lang/String; = "access_level_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final dataKey:Ljava/lang/String; = "data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final itemsKey:Ljava/lang/String; = "items"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final productTypeKey:Ljava/lang/String; = "product_type"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final vendorProductIdKey:Ljava/lang/String; = "vendor_product_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor;->Companion:Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public extract(LPB0;)LPB0;
    .locals 9

    const-string v0, "access_level_id"

    const-string v1, "product_type"

    const-string v2, "jsonElement"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    instance-of v2, p1, LiI1;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    move-object p1, v3

    :cond_0
    check-cast p1, LgC0;

    if-nez p1, :cond_1

    goto :goto_2

    :cond_1
    iget-object v2, p1, LgC0;->a:LRO0;

    const-string v4, "items"

    invoke-virtual {v2, v4}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    return-object p1

    :cond_2
    :try_start_1
    const-string v2, "data"

    invoke-virtual {p1, v2}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_1
    instance-of v2, p1, LiI1;

    if-eqz v2, :cond_3

    move-object p1, v3

    :cond_3
    check-cast p1, LzB0;

    if-nez p1, :cond_4

    :goto_2
    return-object v3

    :cond_4
    new-instance v2, LgC0;

    invoke-direct {v2}, LgC0;-><init>()V

    iget-object p1, p1, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LPB0;

    :try_start_2
    invoke-virtual {v5}, LPB0;->j()LgC0;

    move-result-object v5

    const-string v6, "vendor_product_id"

    invoke-virtual {v5, v6}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object v6

    invoke-virtual {v5, v1}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object v7

    invoke-virtual {v5, v0}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object v5

    invoke-virtual {v6}, LlC0;->n()Ljava/lang/String;

    move-result-object v6

    new-instance v8, LgC0;

    invoke-direct {v8}, LgC0;-><init>()V

    invoke-virtual {v8, v1, v7}, LgC0;->o(Ljava/lang/String;LPB0;)V

    invoke-virtual {v8, v0, v5}, LgC0;->o(Ljava/lang/String;LPB0;)V

    invoke-virtual {v2, v6, v8}, LgC0;->o(Ljava/lang/String;LPB0;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception v5

    invoke-static {v5}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    goto :goto_3

    :cond_5
    iget-object p1, v2, LgC0;->a:LRO0;

    iget p1, p1, LRO0;->d:I

    if-nez p1, :cond_6

    return-object v3

    :cond_6
    new-instance p1, LgC0;

    invoke-direct {p1}, LgC0;-><init>()V

    invoke-virtual {p1, v4, v2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    return-object p1
.end method
