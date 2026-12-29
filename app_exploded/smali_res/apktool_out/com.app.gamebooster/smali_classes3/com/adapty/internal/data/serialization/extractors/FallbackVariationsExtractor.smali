.class public final Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor;",
        "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;",
        "Lcom/adapty/internal/utils/SingleVariationExtractHelper;",
        "singleVariationExtractHelper",
        "<init>",
        "(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V",
        "LPB0;",
        "jsonElement",
        "extract",
        "(LPB0;)LPB0;",
        "Lcom/adapty/internal/utils/SingleVariationExtractHelper;",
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
.field private static final Companion:Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor$Companion;

.field public static final attributesKey:Ljava/lang/String; = "attributes"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final dataKey:Ljava/lang/String; = "data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final metaKey:Ljava/lang/String; = "meta"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final placementIdKey:Ljava/lang/String; = "placement_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final placementKey:Ljava/lang/String; = "placement"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final responseCreatedAtKey:Ljava/lang/String; = "response_created_at"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor;->Companion:Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V
    .locals 1

    const-string v0, "singleVariationExtractHelper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    return-void
.end method


# virtual methods
.method public extract(LPB0;)LPB0;
    .locals 11

    const-string v0, "jsonElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    const-string v0, "meta"

    invoke-virtual {p1, v0}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v1

    instance-of v2, v1, LgC0;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v1, LgC0;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_1

    const-string v2, "response_created_at"

    invoke-virtual {v1, v2}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v3

    :goto_1
    instance-of v2, v1, LlC0;

    if-eqz v2, :cond_2

    check-cast v1, LlC0;

    goto :goto_2

    :cond_2
    move-object v1, v3

    :goto_2
    const/4 v2, 0x0

    if-nez v1, :cond_3

    new-instance v1, LlC0;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-direct {v1, v4}, LlC0;-><init>(Ljava/lang/Number;)V

    :cond_3
    new-instance v4, LzB0;

    invoke-direct {v4}, LzB0;-><init>()V

    const-string v5, "data"

    invoke-virtual {p1, v5}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object v6

    iget-object v6, v6, LgC0;->a:LRO0;

    invoke-virtual {v6}, LRO0;->entrySet()Ljava/util/Set;

    move-result-object v6

    check-cast v6, LPO0;

    invoke-virtual {v6}, LPO0;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    const-string v8, "(key, value)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LPB0;

    instance-of v10, v9, LgC0;

    if-eqz v10, :cond_5

    check-cast v9, LgC0;

    goto :goto_3

    :cond_5
    move-object v9, v3

    :goto_3
    if-eqz v9, :cond_6

    iget-object v9, v9, LgC0;->a:LRO0;

    iget v9, v9, LRO0;->d:I

    if-nez v9, :cond_7

    :cond_6
    move v9, v2

    goto :goto_4

    :cond_7
    const/4 v9, 0x1

    :goto_4
    if-eqz v9, :cond_8

    const-string v10, "placement_id"

    invoke-virtual {p1, v10, v8}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_8
    if-eqz v9, :cond_4

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LPB0;

    invoke-virtual {v2}, LPB0;->j()LgC0;

    move-result-object v2

    invoke-virtual {v2, v0}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object v0

    const-string v6, "placement"

    invoke-virtual {v0, v6}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object v0

    invoke-virtual {v2, v5}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object v2

    const-string v7, "value.getAsJsonArray(dataKey)"

    invoke-static {v2, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_9
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LPB0;

    instance-of v8, v7, LgC0;

    if-eqz v8, :cond_9

    check-cast v7, LgC0;

    const-string v8, "attributes"

    invoke-virtual {v7, v8}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v8

    instance-of v9, v8, LgC0;

    if-eqz v9, :cond_a

    check-cast v8, LgC0;

    goto :goto_6

    :cond_a
    move-object v8, v3

    :goto_6
    if-nez v8, :cond_b

    goto :goto_7

    :cond_b
    move-object v7, v8

    :goto_7
    iget-object v8, p0, Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    invoke-virtual {v8, v7, v1}, Lcom/adapty/internal/utils/SingleVariationExtractHelper;->addSnapshotAtIfMissing(LgC0;LlC0;)V

    iget-object v8, p0, Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v7, v0}, Lcom/adapty/internal/utils/SingleVariationExtractHelper;->addPlacementIfMissing(LgC0;LgC0;)V

    iget-object v8, v4, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_c
    invoke-virtual {p1, v5, v4}, LgC0;->o(Ljava/lang/String;LPB0;)V

    return-object p1

    :cond_d
    new-instance p1, Ljava/util/NoSuchElementException;

    const-string v0, "Collection contains no element matching the predicate."

    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
