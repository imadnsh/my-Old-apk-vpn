.class public final Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor;",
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
.field private static final Companion:Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor$Companion;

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

.field public static final placementKey:Ljava/lang/String; = "placement"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final responseCreatedAtKey:Ljava/lang/String; = "response_created_at"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final snapshotAtKey:Ljava/lang/String; = "snapshot_at"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final versionKey:Ljava/lang/String; = "version"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor;->Companion:Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V
    .locals 1

    const-string v0, "singleVariationExtractHelper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    return-void
.end method


# virtual methods
.method public extract(LPB0;)LPB0;
    .locals 13

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "jsonElement"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, p1, LgC0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v3, p1

    check-cast v3, LgC0;

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    if-eqz v3, :cond_1

    const-string v4, "meta"

    invoke-virtual {v3, v4}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v3

    goto :goto_1

    :cond_1
    move-object v3, v2

    :goto_1
    instance-of v4, v3, LgC0;

    if-eqz v4, :cond_2

    check-cast v3, LgC0;

    goto :goto_2

    :cond_2
    move-object v3, v2

    :goto_2
    if-eqz v3, :cond_3

    const-string v4, "response_created_at"

    invoke-virtual {v3, v4}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v4

    goto :goto_3

    :cond_3
    move-object v4, v2

    :goto_3
    instance-of v5, v4, LlC0;

    if-eqz v5, :cond_4

    check-cast v4, LlC0;

    goto :goto_4

    :cond_4
    move-object v4, v2

    :goto_4
    if-nez v4, :cond_5

    new-instance v4, LlC0;

    invoke-direct {v4, v0}, LlC0;-><init>(Ljava/lang/Number;)V

    :cond_5
    const-string v5, "version"

    if-eqz v3, :cond_6

    invoke-virtual {v3, v5}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v6

    goto :goto_5

    :cond_6
    move-object v6, v2

    :goto_5
    instance-of v7, v6, LlC0;

    if-eqz v7, :cond_7

    check-cast v6, LlC0;

    goto :goto_6

    :cond_7
    move-object v6, v2

    :goto_6
    if-nez v6, :cond_8

    new-instance v6, LlC0;

    invoke-direct {v6, v0}, LlC0;-><init>(Ljava/lang/Number;)V

    :cond_8
    if-eqz v3, :cond_9

    const-string v0, "placement"

    invoke-virtual {v3, v0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v0

    goto :goto_7

    :cond_9
    move-object v0, v2

    :goto_7
    instance-of v3, v0, LgC0;

    if-eqz v3, :cond_a

    check-cast v0, LgC0;

    goto :goto_8

    :cond_a
    move-object v0, v2

    :goto_8
    if-eqz v0, :cond_13

    new-instance v3, LzB0;

    invoke-direct {v3}, LzB0;-><init>()V

    if-eqz v1, :cond_b

    check-cast p1, LgC0;

    goto :goto_9

    :cond_b
    move-object p1, v2

    :goto_9
    const-string v1, "data"

    if-eqz p1, :cond_c

    invoke-virtual {p1, v1}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p1

    goto :goto_a

    :cond_c
    move-object p1, v2

    :goto_a
    instance-of v7, p1, LzB0;

    if-eqz v7, :cond_d

    check-cast p1, LzB0;

    goto :goto_b

    :cond_d
    move-object p1, v2

    :goto_b
    if-eqz p1, :cond_12

    iget-object p1, p1, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_e
    :goto_c
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_12

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LPB0;

    instance-of v8, v7, LgC0;

    if-eqz v8, :cond_f

    check-cast v7, LgC0;

    goto :goto_d

    :cond_f
    move-object v7, v2

    :goto_d
    if-eqz v7, :cond_e

    const-string v8, "attributes"

    invoke-virtual {v7, v8}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v8

    instance-of v9, v8, LgC0;

    if-eqz v9, :cond_10

    check-cast v8, LgC0;

    goto :goto_e

    :cond_10
    move-object v8, v2

    :goto_e
    if-nez v8, :cond_11

    goto :goto_f

    :cond_11
    move-object v7, v8

    :goto_f
    iget-object v8, p0, Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    invoke-virtual {v8, v7, v4}, Lcom/adapty/internal/utils/SingleVariationExtractHelper;->addSnapshotAtIfMissing(LgC0;LlC0;)V

    iget-object v8, p0, Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    invoke-virtual {v8, v7, v0}, Lcom/adapty/internal/utils/SingleVariationExtractHelper;->addPlacementIfMissing(LgC0;LgC0;)V

    iget-object v8, v3, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_12
    new-instance p1, LgC0;

    invoke-direct {p1}, LgC0;-><init>()V

    invoke-virtual {p1, v1, v3}, LgC0;->o(Ljava/lang/String;LPB0;)V

    const-string v0, "snapshot_at"

    invoke-virtual {p1, v0, v4}, LgC0;->o(Ljava/lang/String;LPB0;)V

    invoke-virtual {p1, v5, v6}, LgC0;->o(Ljava/lang/String;LPB0;)V

    return-object p1

    :cond_13
    new-instance v7, Lcom/adapty/errors/AdaptyError;

    sget-object v10, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v11, 0x1

    const/4 v12, 0x0

    const/4 v8, 0x0

    const-string v9, "placement in meta should not be null"

    invoke-direct/range {v7 .. v12}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v7
.end method
