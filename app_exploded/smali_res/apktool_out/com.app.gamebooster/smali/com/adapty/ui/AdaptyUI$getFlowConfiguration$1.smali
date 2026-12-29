.class final Lcom/adapty/ui/AdaptyUI$getFlowConfiguration$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyUI;->getFlowConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n\u00a2\u0006\u0002\u0008\u0006"
    }
    d2 = {
        "<anonymous>",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "rawConfig",
        "",
        "",
        "",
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
.field final synthetic $flow:Lcom/adapty/models/AdaptyFlow;


# direct methods
.method public constructor <init>(Lcom/adapty/models/AdaptyFlow;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$getFlowConfiguration$1;->$flow:Lcom/adapty/models/AdaptyFlow;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/util/Map;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;"
        }
    .end annotation

    const-string v0, "rawConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/adapty/ui/AdaptyUI;->INSTANCE:Lcom/adapty/ui/AdaptyUI;

    invoke-static {v0}, Lcom/adapty/ui/AdaptyUI;->access$getViewConfigMapper(Lcom/adapty/ui/AdaptyUI;)Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/AdaptyUI$getFlowConfiguration$1;->$flow:Lcom/adapty/models/AdaptyFlow;

    invoke-virtual {v0, p1, v1}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->map(Ljava/util/Map;Lcom/adapty/models/AdaptyFlow;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/Map;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/AdaptyUI$getFlowConfiguration$1;->invoke(Ljava/util/Map;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object p1

    return-object p1
.end method
