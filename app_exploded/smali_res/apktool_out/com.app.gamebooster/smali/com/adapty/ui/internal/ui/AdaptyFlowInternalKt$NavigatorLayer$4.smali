.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$4;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->NavigatorLayer(Lcom/adapty/ui/internal/ui/VisibleNavigator;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LXB;I)V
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $bgActions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $entry:Lcom/adapty/ui/internal/ui/NavigationEntry;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$4;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$4;->$bgActions:Ljava/util/List;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$4;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$4;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$4;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$4;->$bgActions:Ljava/util/List;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$4;->$entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v1, v2, v3}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
