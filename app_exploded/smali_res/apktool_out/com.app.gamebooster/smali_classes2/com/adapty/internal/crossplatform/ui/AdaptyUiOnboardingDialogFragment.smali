.class public final Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;
.super Landroidx/fragment/app/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \'2\u00020\u0001:\u0001\'B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u0003J\u0019\u0010\r\u001a\u00020\u000c2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00132\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0003R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\u001d\u0010&\u001a\u0004\u0018\u00010!8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%\u00a8\u0006("
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;",
        "Landroidx/fragment/app/i;",
        "<init>",
        "()V",
        "LTi2;",
        "handleBackPress",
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
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        "onboardingView$delegate",
        "Lkotlin/Lazy;",
        "getOnboardingView",
        "()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        "onboardingView",
        "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;",
        "onboardingUiManager$delegate",
        "Lcom/adapty/internal/crossplatform/RetryLazyVal;",
        "getOnboardingUiManager",
        "()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;",
        "onboardingUiManager",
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
.field public static final Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$Companion;

.field public static final VIEW_ID:Ljava/lang/String; = "VIEW_ID"


# instance fields
.field private final onboardingUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

.field private final onboardingView$delegate:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/fragment/app/i;-><init>()V

    sget-object v0, LOM0;->c:LOM0;

    new-instance v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$onboardingView$2;

    invoke-direct {v1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$onboardingView$2;-><init>(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->onboardingView$delegate:Lkotlin/Lazy;

    sget-object v0, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$special$$inlined$safeInject$crossplatform_release$default$1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$special$$inlined$safeInject$crossplatform_release$default$1;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/RetryLazyValKt;->retryLazy(Lte0;)Lcom/adapty/internal/crossplatform/RetryLazyVal;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->onboardingUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    return-void
.end method

.method public static final synthetic access$handleBackPress(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;)V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->handleBackPress()V

    return-void
.end method

.method private final closeView()V
    .locals 1

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->clearCurrentView()V

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismiss()V

    return-void
.end method

.method private final getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->onboardingUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    return-object v0
.end method

.method private final getOnboardingView()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->onboardingView$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    return-object v0
.end method

.method private final handleBackPress()V
    .locals 2

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_2

    const-string v1, "VIEW_ID"

    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1, v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->handleSystemBack(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    return-void

    :cond_1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->closeView()V

    return-void

    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->closeView()V

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->closeView()V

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

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$onCreateDialog$1;

    invoke-direct {v0, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$onCreateDialog$1;-><init>(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;)V

    iget-object v1, p1, LmB;->c:LUd1;

    invoke-virtual {v1, p0, v0}, LUd1;->a(LXN0;LMd1;)V

    return-object p1
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    const-string p2, "inflater"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->getOnboardingView()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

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
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setShown(Z)V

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
    .locals 4

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_7

    const-string p2, "VIEW_ID"

    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_2

    :cond_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->getOnboardingView()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    move-result-object p2

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->getData(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1, p2}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setCurrentView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    :cond_2
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;

    move-result-object v1

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v1, v3, v2, v3}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->newOnboardingEventListener$default(Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;Lkotlin/Pair;ILjava/lang/Object;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;->getConfig()Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    move-result-object v0

    invoke-virtual {p2, v0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->show(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;)V

    return-void

    :cond_4
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismissAllowingStateLoss()V

    return-void

    :cond_5
    :goto_1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p2, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->removeData(Ljava/lang/String;)V

    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismissAllowingStateLoss()V

    return-void

    :cond_7
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/i;->dismissAllowingStateLoss()V

    return-void
.end method
