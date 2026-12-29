.class final Lcom/adapty/ui/internal/utils/UtilsKt$adoptFlowStateForConfigChange$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/utils/UtilsKt;->adoptFlowStateForConfigChange(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;)V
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
        "\u0000\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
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


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/utils/UtilsKt$adoptFlowStateForConfigChange$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/utils/UtilsKt$adoptFlowStateForConfigChange$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/utils/UtilsKt$adoptFlowStateForConfigChange$1;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/utils/UtilsKt$adoptFlowStateForConfigChange$1;->INSTANCE:Lcom/adapty/ui/internal/utils/UtilsKt$adoptFlowStateForConfigChange$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/UtilsKt$adoptFlowStateForConfigChange$1;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 1

    .line 2
    const-string v0, "UI v4.0.2: adoptFlowStateForConfigChange: handing flow state over to the re-created configuration instance"

    return-object v0
.end method
