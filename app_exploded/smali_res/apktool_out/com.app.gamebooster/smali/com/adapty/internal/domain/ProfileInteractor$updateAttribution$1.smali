.class final Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/ProfileInteractor;->updateAttribution(Ljava/util/Map;Ljava/lang/String;)Ly90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "Lcom/adapty/internal/data/models/AttributionData;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $attribution:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $source:Ljava/lang/String;

.field final synthetic this$0:Lcom/adapty/internal/domain/ProfileInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/ProfileInteractor;Ljava/util/Map;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/ProfileInteractor;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;->$attribution:Ljava/util/Map;

    iput-object p3, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;->$source:Ljava/lang/String;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/data/models/AttributionData;
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    invoke-static {v0}, Lcom/adapty/internal/domain/ProfileInteractor;->access$getAttributionHelper$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/utils/AttributionHelper;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;->$attribution:Ljava/util/Map;

    iget-object v2, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;->$source:Ljava/lang/String;

    iget-object v3, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    invoke-static {v3}, Lcom/adapty/internal/domain/ProfileInteractor;->access$getCacheRepository$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, Lcom/adapty/internal/utils/AttributionHelper;->createAttributionData(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/models/AttributionData;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;->invoke()Lcom/adapty/internal/data/models/AttributionData;

    move-result-object v0

    return-object v0
.end method
