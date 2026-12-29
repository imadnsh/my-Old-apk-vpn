.class final synthetic Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$1;
.super LP5;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;-><init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lte0;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP5;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-string v6, "findStrippedConstructor$unity_ads_defaultRelease(Ljava/util/List;)Ljava/lang/String;"

    const/4 v2, 0x0

    const/4 v1, 0x0

    const-class v3, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;

    const-string v5, "findStrippedConstructor"

    move-object v0, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v6}, LP5;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$1;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 3

    .line 2
    iget-object v0, p0, LP5;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {v0, v1, v2, v1}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;->findStrippedConstructor$unity_ads_defaultRelease$default(Lcom/unity3d/ads/core/domain/work/WorkManagerFallback$Companion;Ljava/util/List;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
