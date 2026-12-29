.class public final Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setupFlowView(Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "com/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1",
        "Landroid/view/View$OnAttachStateChangeListener;",
        "Landroid/view/View;",
        "view",
        "LTi2;",
        "onViewAttachedToWindow",
        "(Landroid/view/View;)V",
        "onViewDetachedFromWindow",
        "core-ktx_release"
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
.field final synthetic $args$inlined:Ljava/lang/Object;

.field final synthetic $flowView$inlined:Lcom/adapty/ui/AdaptyFlowView;

.field final synthetic $id$inlined:Ljava/lang/String;

.field final synthetic $platformViewOnEvent$inlined:LHe0;

.field final synthetic $this_doOnAttach:Landroid/view/View;

.field final synthetic $viewModelStoreOwner$inlined:Luo2;

.field final synthetic this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Ljava/lang/String;LHe0;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$this_doOnAttach:Landroid/view/View;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$flowView$inlined:Lcom/adapty/ui/AdaptyFlowView;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$viewModelStoreOwner$inlined:Luo2;

    iput-object p4, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$args$inlined:Ljava/lang/Object;

    iput-object p5, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    iput-object p6, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$id$inlined:Ljava/lang/String;

    iput-object p7, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$platformViewOnEvent$inlined:LHe0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 10

    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$this_doOnAttach:Landroid/view/View;

    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$flowView$inlined:Lcom/adapty/ui/AdaptyFlowView;

    invoke-static {p1}, Lap2;->a(Landroid/view/View;)Luo2;

    move-result-object p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$flowView$inlined:Lcom/adapty/ui/AdaptyFlowView;

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$viewModelStoreOwner$inlined:Luo2;

    invoke-static {p1, v0}, Lap2;->b(Landroid/view/View;Luo2;)V

    :cond_0
    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$args$inlined:Ljava/lang/Object;

    instance-of v0, p1, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_1
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_5

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    :try_start_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_2

    goto :goto_1

    :cond_2
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_3

    const-class v2, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_3
    move-object v3, v1

    check-cast v3, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    if-nez v3, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v3}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v4

    invoke-virtual {v3}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getLocale()Ljava/lang/String;

    move-result-object p1

    new-instance v2, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;

    iget-object v5, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    iget-object v6, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$flowView$inlined:Lcom/adapty/ui/AdaptyFlowView;

    iget-object v7, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$id$inlined:Ljava/lang/String;

    iget-object v8, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$platformViewOnEvent$inlined:LHe0;

    invoke-direct/range {v2 .. v8}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;-><init>(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Ljava/lang/String;LHe0;)V

    const/4 v8, 0x4

    const/4 v9, 0x0

    const/4 v6, 0x0

    move-object v5, p1

    move-object v7, v2

    invoke-static/range {v4 .. v9}, Lcom/adapty/ui/AdaptyUI;->getFlowConfiguration$default(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;ILjava/lang/Object;)V

    goto :goto_3

    :cond_5
    :goto_2
    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$createFlowViewArgs$2$1;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$$inlined$doOnAttach$1;->$args$inlined:Ljava/lang/Object;

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$createFlowViewArgs$2$1;-><init>(Ljava/lang/Object;)V

    invoke-static {p1, v0}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_3
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method
