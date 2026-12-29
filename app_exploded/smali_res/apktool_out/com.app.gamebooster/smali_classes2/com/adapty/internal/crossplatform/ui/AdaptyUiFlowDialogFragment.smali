.class public final Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;
.super Landroidx/fragment/app/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0019\u0010\u0008\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0003J\u0019\u0010\u000c\u001a\u00020\u000b2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0003R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u001d\u0010%\u001a\u0004\u0018\u00010 8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;",
        "Landroidx/fragment/app/i;",
        "<init>",
        "()V",
        "LTi2;",
        "closeView",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "onStart",
        "Landroid/app/Dialog;",
        "onCreateDialog",
        "(Landroid/os/Bundle;)Landroid/app/Dialog;",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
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
.field public static final Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$Companion;

.field public static final VIEW_ID:Ljava/lang/String; = "VIEW_ID"


# instance fields
.field private final flowUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

.field private final flowView$delegate:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/fragment/app/i;-><init>()V

    sget-object v0, LOM0;->c:LOM0;

    new-instance v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$flowView$2;

    invoke-direct {v1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$flowView$2;-><init>(Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->flowView$delegate:Lkotlin/Lazy;

    sget-object v0, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$special$$inlined$safeInject$crossplatform_release$default$1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$special$$inlined$safeInject$crossplatform_release$default$1;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/RetryLazyValKt;->retryLazy(Lte0;)Lcom/adapty/internal/crossplatform/RetryLazyVal;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->flowUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    return-void
.end method

.method private final closeView()V
    .locals 1

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->clearCurrentView()V

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismiss()V

    return-void
.end method

.method private final getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->flowUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    return-object v0
.end method

.method private final getFlowView()Lcom/adapty/ui/AdaptyFlowView;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->flowView$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/AdaptyFlowView;

    return-object v0
.end method


# virtual methods
.method public final close()V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->closeView()V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Landroidx/fragment/app/i;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x2

    sget v0, Lcom/adapty/internal/crossplatform/R$style;->AdaptyVisualPaywallTheme:I

    invoke-virtual {p0, p1, v0}, Landroidx/fragment/app/i;->setStyle(II)V

    return-void
.end method

.method public onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 2

    new-instance p1, LmB;

    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "requireContext()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/fragment/app/i;->getTheme()I

    move-result v1

    invoke-direct {p1, v0, v1}, LmB;-><init>(Landroid/content/Context;I)V

    return-object p1
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    const-string p2, "inflater"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->getFlowView()Lcom/adapty/ui/AdaptyFlowView;

    move-result-object p1

    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setShown(Z)V

    :goto_0
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    return-void
.end method

.method public onStart()V
    .locals 2

    invoke-super {p0}, Landroidx/fragment/app/i;->onStart()V

    invoke-virtual {p0}, Landroidx/fragment/app/i;->getDialog()Landroid/app/Dialog;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_0

    sget v1, Lcom/adapty/internal/crossplatform/R$style;->AdaptyUiScreenTransition:I

    invoke-virtual {v0, v1}, Landroid/view/Window;->setWindowAnimations(I)V

    :cond_0
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 9

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_8

    const-string p2, "VIEW_ID"

    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_2

    :cond_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->getFlowView()Lcom/adapty/ui/AdaptyFlowView;

    move-result-object v0

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p2, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->getData(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    move-result-object p2

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1, v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setCurrentView(Lcom/adapty/ui/AdaptyFlowView;)V

    :cond_2
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object p1

    if-eqz p1, :cond_5

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-static {p1, p2, v2, v1, v2}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->newFlowEventListener$default(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;ILjava/lang/Object;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;

    move-result-object v3

    if-nez v3, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component1()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v1

    move-object p1, v2

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component2()Ljava/util/List;

    move-result-object v2

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component3()Ljava/util/Map;

    move-result-object v5

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component4()Ljava/util/Map;

    move-result-object v6

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->component5()Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object v4

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getEnableSafeAreaPaddings()Z

    move-result v7

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object v8

    if-eqz v8, :cond_4

    invoke-virtual {v8, p2, v3}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerModeHandlerOrNull(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;)Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object p1

    :cond_4
    move-object v8, p1

    invoke-static/range {v0 .. v8}, Lcom/adapty/internal/crossplatform/ui/ExtKt;->show(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/ui/AdaptyCustomAssets;Ljava/util/Map;Ljava/util/Map;ZLcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V

    return-void

    :cond_5
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismissAllowingStateLoss()V

    return-void

    :cond_6
    :goto_1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->getFlowUiManager()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-result-object p2

    if-eqz p2, :cond_7

    invoke-virtual {p2, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->removeData(Ljava/lang/String;)V

    :cond_7
    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismissAllowingStateLoss()V

    return-void

    :cond_8
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismissAllowingStateLoss()V

    return-void
.end method
