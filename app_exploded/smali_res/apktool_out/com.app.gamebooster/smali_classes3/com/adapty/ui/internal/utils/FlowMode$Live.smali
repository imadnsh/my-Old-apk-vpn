.class public final Lcom/adapty/ui/internal/utils/FlowMode$Live;
.super Lcom/adapty/ui/internal/utils/FlowMode;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/utils/FlowMode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Live"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00088VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/FlowMode$Live;",
        "Lcom/adapty/ui/internal/utils/FlowMode;",
        "flow",
        "Lcom/adapty/models/AdaptyFlow;",
        "(Lcom/adapty/models/AdaptyFlow;)V",
        "getFlow",
        "()Lcom/adapty/models/AdaptyFlow;",
        "placementId",
        "",
        "getPlacementId",
        "()Ljava/lang/String;",
        "adapty-ui_release"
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
.field public static final $stable:I = 0x8


# instance fields
.field private final flow:Lcom/adapty/models/AdaptyFlow;


# direct methods
.method public constructor <init>(Lcom/adapty/models/AdaptyFlow;)V
    .locals 1

    const-string v0, "flow"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/utils/FlowMode;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/FlowMode$Live;->flow:Lcom/adapty/models/AdaptyFlow;

    return-void
.end method


# virtual methods
.method public final getFlow()Lcom/adapty/models/AdaptyFlow;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/FlowMode$Live;->flow:Lcom/adapty/models/AdaptyFlow;

    return-object v0
.end method

.method public getPlacementId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/FlowMode$Live;->flow:Lcom/adapty/models/AdaptyFlow;

    invoke-virtual {v0}, Lcom/adapty/models/AdaptyFlow;->getPlacement()Lcom/adapty/models/AdaptyPlacement;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/models/AdaptyPlacement;->getId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
