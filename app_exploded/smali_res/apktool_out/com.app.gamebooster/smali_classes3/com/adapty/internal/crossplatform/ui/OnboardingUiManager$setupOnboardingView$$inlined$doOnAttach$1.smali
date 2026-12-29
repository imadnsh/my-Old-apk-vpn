.class public final Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setupOnboardingView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V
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
        "com/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1",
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

.field final synthetic $id$inlined:Ljava/lang/String;

.field final synthetic $onboardingView$inlined:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

.field final synthetic $platformViewOnEvent$inlined:LHe0;

.field final synthetic $this_doOnAttach:Landroid/view/View;

.field final synthetic this$0:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;


# direct methods
.method public constructor <init>(Landroid/view/View;Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Ljava/lang/String;LHe0;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$this_doOnAttach:Landroid/view/View;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$args$inlined:Ljava/lang/Object;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->this$0:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    iput-object p4, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$id$inlined:Ljava/lang/String;

    iput-object p5, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$platformViewOnEvent$inlined:LHe0;

    iput-object p6, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$onboardingView$inlined:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 5

    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$this_doOnAttach:Landroid/view/View;

    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$args$inlined:Ljava/lang/Object;

    instance-of v0, p1, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_6

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->this$0:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    :try_start_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;

    if-nez p1, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;->getOnboarding()Lcom/adapty/models/AdaptyOnboarding;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;->getExternalUrlsPresentation()Lcom/adapty/models/AdaptyWebPresentation;

    move-result-object v2

    if-nez v2, :cond_4

    sget-object v2, Lcom/adapty/models/AdaptyWebPresentation;->InAppBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    :cond_4
    invoke-static {v0, v2}, Lcom/adapty/ui/AdaptyUI;->getOnboardingConfiguration(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    move-result-object v0

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->this$0:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    new-instance v3, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;->getOnboarding()Lcom/adapty/models/AdaptyOnboarding;

    move-result-object p1

    iget-object v4, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$id$inlined:Ljava/lang/String;

    invoke-direct {v3, p1, v4}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;-><init>(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$platformViewOnEvent$inlined:LHe0;

    if-eqz p1, :cond_5

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$id$inlined:Ljava/lang/String;

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v1, v4

    :cond_5
    invoke-virtual {v2, v3, v1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->newOnboardingEventListener(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;Lkotlin/Pair;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    move-result-object p1

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$onboardingView$inlined:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-virtual {v1, v0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->show(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;)V

    goto :goto_4

    :cond_6
    :goto_3
    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$1$onboardingArgs$2$1;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;->$args$inlined:Ljava/lang/Object;

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$1$onboardingArgs$2$1;-><init>(Ljava/lang/Object;)V

    invoke-static {p1, v0}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_4
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method
