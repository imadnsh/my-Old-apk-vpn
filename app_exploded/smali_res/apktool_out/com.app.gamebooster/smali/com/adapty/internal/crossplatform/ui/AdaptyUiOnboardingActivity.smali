.class public final Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;
.super Landroidx/fragment/app/FragmentActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0019\u0010\u0008\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\n\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u0003J\u000f\u0010\u000c\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\u0003R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;",
        "Landroidx/fragment/app/FragmentActivity;",
        "<init>",
        "()V",
        "LTi2;",
        "performBackPress",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "close",
        "onBackPressed",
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
.field public static final Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$Companion;

.field public static final VIEW_ID:Ljava/lang/String; = "VIEW_ID"


# instance fields
.field private final onboardingUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

.field private final onboardingView$delegate:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/fragment/app/FragmentActivity;-><init>()V

    sget-object v0, LOM0;->c:LOM0;

    new-instance v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$onboardingView$2;

    invoke-direct {v1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$onboardingView$2;-><init>(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->onboardingView$delegate:Lkotlin/Lazy;

    sget-object v0, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$special$$inlined$safeInject$crossplatform_release$default$1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$special$$inlined$safeInject$crossplatform_release$default$1;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/RetryLazyValKt;->retryLazy(Lte0;)Lcom/adapty/internal/crossplatform/RetryLazyVal;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->onboardingUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    return-void
.end method

.method public static final synthetic access$getOnboardingUiManager(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;)Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$performBackPress(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;)V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->performBackPress()V

    return-void
.end method

.method private final getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->onboardingUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    return-object v0
.end method

.method private final getOnboardingView()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->onboardingView$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    return-object v0
.end method

.method private final performBackPress()V
    .locals 1

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->clearCurrentView()V

    :cond_0
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->performBackPress()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    sget v0, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_no_anim:I

    sget v1, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_slide_down:I

    invoke-static {p0, v0, v1}, Lc6;->t(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;II)V

    return-void

    :cond_0
    sget v0, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_no_anim:I

    sget v1, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_slide_down:I

    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    return-void
.end method

.method public onBackPressed()V
    .locals 0

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    new-instance p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$onCreate$onBackPressedCallback$1;

    invoke-direct {p1, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity$onCreate$onBackPressedCallback$1;-><init>(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;)V

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->getOnBackPressedDispatcher()LUd1;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, LUd1;->a(LXN0;LMd1;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    if-eqz p1, :cond_7

    const-string v0, "VIEW_ID"

    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_2

    :cond_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->getOnboardingView()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->setContentView(Landroid/view/View;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v1, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->getData(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1, v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setCurrentView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    :cond_2
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;

    move-result-object v2

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-static {p1, v2, v4, v3, v4}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->newOnboardingEventListener$default(Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;Lkotlin/Pair;ILjava/lang/Object;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;->getConfig()Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->show(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;)V

    return-void

    :cond_4
    :goto_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->performBackPress()V

    return-void

    :cond_5
    :goto_1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->removeData(Ljava/lang/String;)V

    :cond_6
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->performBackPress()V

    return-void

    :cond_7
    :goto_2
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->performBackPress()V

    return-void
.end method

.method public onDestroy()V
    .locals 2

    invoke-virtual {p0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setShown(Z)V

    :cond_1
    :goto_0
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onDestroy()V

    return-void
.end method
