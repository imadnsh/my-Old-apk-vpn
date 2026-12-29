.class public final Lcom/adapty/internal/data/models/FlowDto;
.super Lcom/adapty/internal/data/models/Variation;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\t\u0008\u0001\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u000c\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0016R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t8\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019R\u001e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u0016\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adapty/internal/data/models/FlowDto;",
        "Lcom/adapty/internal/data/models/Variation;",
        "name",
        "",
        "variationId",
        "id",
        "placement",
        "Lcom/adapty/internal/data/models/Placement;",
        "remoteConfigs",
        "",
        "Lcom/adapty/internal/data/models/RemoteConfigDto;",
        "weight",
        "",
        "viewConfigurationId",
        "paywalls",
        "Lcom/adapty/internal/data/models/FlowPaywallDto;",
        "crossPlacementInfo",
        "Lcom/adapty/internal/data/models/CrossPlacementInfo;",
        "snapshotAt",
        "",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/data/models/Placement;Ljava/util/List;ILjava/lang/String;Ljava/util/List;Lcom/adapty/internal/data/models/CrossPlacementInfo;J)V",
        "getId",
        "()Ljava/lang/String;",
        "getName",
        "getPaywalls",
        "()Ljava/util/List;",
        "getRemoteConfigs",
        "getViewConfigurationId",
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


# instance fields
.field private final id:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "flow_id"
    .end annotation
.end field

.field private final name:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "flow_name"
    .end annotation
.end field

.field private final paywalls:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "variations"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/FlowPaywallDto;",
            ">;"
        }
    .end annotation
.end field

.field private final remoteConfigs:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "remote_configs"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/RemoteConfigDto;",
            ">;"
        }
    .end annotation
.end field

.field private final viewConfigurationId:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "flow_version_id"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/data/models/Placement;Ljava/util/List;ILjava/lang/String;Ljava/util/List;Lcom/adapty/internal/data/models/CrossPlacementInfo;J)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/data/models/Placement;",
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/RemoteConfigDto;",
            ">;I",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/FlowPaywallDto;",
            ">;",
            "Lcom/adapty/internal/data/models/CrossPlacementInfo;",
            "J)V"
        }
    .end annotation

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "id"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "placement"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x0

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p2

    move-object v2, p4

    move v4, p6

    move-object/from16 v5, p9

    move-wide/from16 v6, p10

    invoke-direct/range {v0 .. v8}, Lcom/adapty/internal/data/models/Variation;-><init>(Ljava/lang/String;Lcom/adapty/internal/data/models/Placement;Lcom/adapty/internal/data/models/RemoteConfigDto;ILcom/adapty/internal/data/models/CrossPlacementInfo;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/internal/data/models/FlowDto;->name:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/internal/data/models/FlowDto;->id:Ljava/lang/String;

    move-object v1, p5

    iput-object v1, p0, Lcom/adapty/internal/data/models/FlowDto;->remoteConfigs:Ljava/util/List;

    move-object/from16 v1, p7

    iput-object v1, p0, Lcom/adapty/internal/data/models/FlowDto;->viewConfigurationId:Ljava/lang/String;

    move-object/from16 v1, p8

    iput-object v1, p0, Lcom/adapty/internal/data/models/FlowDto;->paywalls:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowDto;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowDto;->name:Ljava/lang/String;

    return-object v0
.end method

.method public final getPaywalls()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/FlowPaywallDto;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowDto;->paywalls:Ljava/util/List;

    return-object v0
.end method

.method public final getRemoteConfigs()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/RemoteConfigDto;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowDto;->remoteConfigs:Ljava/util/List;

    return-object v0
.end method

.method public final getViewConfigurationId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowDto;->viewConfigurationId:Ljava/lang/String;

    return-object v0
.end method
