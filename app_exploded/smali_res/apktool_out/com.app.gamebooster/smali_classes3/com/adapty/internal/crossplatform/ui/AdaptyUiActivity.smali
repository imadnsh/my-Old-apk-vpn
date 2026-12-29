.class public final Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;
.super Landroidx/fragment/app/FragmentActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0019\u0010\u0008\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\n\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u0003R\u001b\u0010\u0011\u001a\u00020\u000c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;",
        "Landroidx/fragment/app/FragmentActivity;",
        "<init>",
        "()V",
        "LTi2;",
        "closeView",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "close",
        "onDestroy",
        "Lcom/adapty/ui/AdaptyFlowView;",
        "flowView$delegate",
        "Lkotlin/Lazy;",
        "getFlowView",
        "()Lcom/adapty/ui/AdaptyFlowView;",
        "flowView",
        "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
        "flowUiManager$delegate",
        "Lcom/adapty/internal/crossplatform/RetryLazyVal;",
        "getFlowUiManager",
        "()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
        "flowUiManager",
        "Companion",
        "crossplatform_release"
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
.field public static final Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity$Companion;

.field public static final VIEW_ID:Ljava/lang/String; = "VIEW_ID"


# instance fields
.field private final flowUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

.field private final flowView$delegate:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/fragment/app/FragmentActivity;-><init>()V

    sget-object v0, LOM0;->c:LOM0;

    new-instance v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity$flowView$2;

    invoke-direct {v1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity$flowView$2;-><init>(Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->flowView$delegate:Lkotlin/Lazy;

    sget-object v0, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity$special$$inlined$safeInject$crossplatform_release$default$1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity$special$$inlined$safeInject$crossplatform_release$default$1;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/RetryLazyValKt;->retryLazy(Lte0;)Lcom/adapty/internal/crossplatform/RetryLazyVal;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->flowUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    return-void
.end method

.method private final closeView()V
    .locals 1

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->clearCurrentView()V

    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method private final getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->flowUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    return-object v0
.end method

.method private final getFlowView()Lcom/adapty/ui/AdaptyFlowView;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->flowView$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/AdaptyFlowView;

    return-object v0
.end method


# virtual methods
.method public final close()V
    .locals 2

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->closeView()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    sget v0, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_no_anim:I

    sget v1, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_slide_down:I

    invoke-static {p0, v0, v1}, Lc6;->s(Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;II)V

    return-void

    :cond_0
    sget v0, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_no_anim:I

    sget v1, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_slide_down:I

    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 10

    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    if-eqz p1, :cond_8

    const-string v0, "VIEW_ID"

    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->getFlowView()Lcom/adapty/ui/AdaptyFlowView;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->setContentView(Landroid/view/View;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object v1

    if-eqz v1, :cond_6

    invoke-virtual {v1, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->getData(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1, v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setCurrentView(Lcom/adapty/ui/AdaptyFlowView;)V

    :cond_2
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object p1

    if-eqz p1, :cond_5

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v1, v3, v2, v3}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->newFlowEventListener$default(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;ILjava/lang/Object;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    move-object v2, v1

    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component1()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v1

    move-object v4, v2

    invoke-virtual {v4}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component2()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v4}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component3()Ljava/util/Map;

    move-result-object v5

    invoke-virtual {v4}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component4()Ljava/util/Map;

    move-result-object v6

    move-object v7, v4

    invoke-virtual {v7}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component5()Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object v4

    move-object v8, v7

    invoke-virtual {v8}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getEnableSafeAreaPaddings()Z

    move-result v7

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object v9

    if-eqz v9, :cond_4

    invoke-virtual {v9, v8, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerModeHandlerOrNull(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;)Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v3

    :cond_4
    move-object v8, v3

    move-object v3, p1

    invoke-static/range {v0 .. v8}, Lcom/adapty/internal/crossplatform/ui/ExtKt;->show(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/ui/AdaptyCustomAssets;Ljava/util/Map;Ljava/util/Map;ZLcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V

    return-void

    :cond_5
    :goto_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->closeView()V

    return-void

    :cond_6
    :goto_1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->removeData(Ljava/lang/String;)V

    :cond_7
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->closeView()V

    return-void

    :cond_8
    :goto_2
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->closeView()V

    return-void
.end method

.method public onDestroy()V
    .locals 2

    invoke-virtual {p0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setShown(Z)V

    :cond_1
    :goto_0
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onDestroy()V

    return-void
.end method
