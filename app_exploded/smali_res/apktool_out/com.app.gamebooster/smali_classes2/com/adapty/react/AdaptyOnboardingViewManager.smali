.class public final Lcom/adapty/react/AdaptyOnboardingViewManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/react/AdaptyOnboardingViewManager$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager<",
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u001d2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0014\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0008J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0008\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0008\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0014R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00178BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/adapty/react/AdaptyOnboardingViewManager;",
        "Lcom/facebook/react/uimanager/SimpleViewManager;",
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        "<init>",
        "()V",
        "view",
        "LTi2;",
        "scheduleSetup",
        "(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V",
        "setupView",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LS92;",
        "reactContext",
        "createViewInstance",
        "(LS92;)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        "onDropViewInstance",
        "id",
        "setViewId",
        "(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Ljava/lang/String;)V",
        "json",
        "setOnboardingJson",
        "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;",
        "onboardingUiManager$delegate",
        "Lcom/adapty/internal/crossplatform/RetryLazyVal;",
        "getOnboardingUiManager",
        "()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;",
        "onboardingUiManager",
        "Companion",
        "react-native-adapty_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/adapty/react/AdaptyOnboardingViewManager$Companion;

.field private static final TAG_KEY_ONBOARDING_JSON:I = 0xad0b101

.field private static final TAG_KEY_SETUP_SCHEDULED:I = 0xad0b102

.field private static final TAG_KEY_VIEW_ID:I = 0xad0b100


# instance fields
.field private final onboardingUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/react/AdaptyOnboardingViewManager$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/react/AdaptyOnboardingViewManager$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/react/AdaptyOnboardingViewManager;->Companion:Lcom/adapty/react/AdaptyOnboardingViewManager$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    sget-object v0, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    new-instance v0, Lcom/adapty/react/AdaptyOnboardingViewManager$special$$inlined$safeInject$crossplatform_release$default$1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/react/AdaptyOnboardingViewManager$special$$inlined$safeInject$crossplatform_release$default$1;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/RetryLazyValKt;->retryLazy(Lte0;)Lcom/adapty/internal/crossplatform/RetryLazyVal;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/react/AdaptyOnboardingViewManager;->onboardingUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    return-void
.end method

.method public static synthetic a(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/react/AdaptyOnboardingViewManager;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/react/AdaptyOnboardingViewManager;->scheduleSetup$lambda$1(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/react/AdaptyOnboardingViewManager;)V

    return-void
.end method

.method public static synthetic b(Ljava/lang/String;LS92;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LTi2;
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/react/AdaptyOnboardingViewManager;->setupView$lambda$2(Ljava/lang/String;LS92;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private final getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;
    .locals 1

    iget-object v0, p0, Lcom/adapty/react/AdaptyOnboardingViewManager;->onboardingUiManager$delegate:Lcom/adapty/internal/crossplatform/RetryLazyVal;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    return-object v0
.end method

.method private final scheduleSetup(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 3

    const v0, 0xad0b102

    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/Boolean;

    if-eqz v2, :cond_0

    check-cast v1, Ljava/lang/Boolean;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p1, v0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    new-instance v0, Ll;

    const/4 v1, 0x4

    invoke-direct {v0, v1, p1, p0}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private static final scheduleSetup$lambda$1(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/react/AdaptyOnboardingViewManager;)V
    .locals 2

    const v0, 0xad0b102

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    invoke-direct {p1, p0}, Lcom/adapty/react/AdaptyOnboardingViewManager;->setupView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    return-void
.end method

.method private final setupView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 9

    const v0, 0xad0b101

    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/String;

    move-object v6, v0

    goto :goto_0

    :cond_0
    move-object v6, v2

    :goto_0
    if-nez v6, :cond_1

    goto :goto_3

    :cond_1
    const v0, 0xad0b100

    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_2

    check-cast v0, Ljava/lang/String;

    move-object v7, v0

    goto :goto_1

    :cond_2
    move-object v7, v2

    :goto_1
    if-nez v7, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v1, v0, LS92;

    if-eqz v1, :cond_4

    check-cast v0, LS92;

    goto :goto_2

    :cond_4
    move-object v0, v2

    :goto_2
    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    iget-object v1, v0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    instance-of v3, v1, Luo2;

    if-eqz v3, :cond_6

    move-object v2, v1

    check-cast v2, Luo2;

    :cond_6
    move-object v5, v2

    if-nez v5, :cond_7

    goto :goto_3

    :cond_7
    invoke-direct {p0}, Lcom/adapty/react/AdaptyOnboardingViewManager;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v3

    if-nez v3, :cond_8

    :goto_3
    return-void

    :cond_8
    new-instance v8, LY5;

    const/4 v1, 0x1

    invoke-direct {v8, v7, v0, v1}, LY5;-><init>(Ljava/lang/String;LS92;I)V

    move-object v4, p1

    invoke-virtual/range {v3 .. v8}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setupOnboardingView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V

    return-void
.end method

.method private static final setupView$lambda$2(Ljava/lang/String;LS92;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LTi2;
    .locals 1

    const-string v0, "eventViewId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventData"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    sget-object p2, LTi2;->a:LTi2;

    if-nez p0, :cond_0

    return-object p2

    :cond_0
    const-class p0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {p1, p0}, LS92;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p0

    check-cast p0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-interface {p0, p3, p4}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p2
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/react/AdaptyOnboardingViewManager;->createViewInstance(LS92;)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;
    .locals 7

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result p1

    invoke-virtual {v1, p1}, Landroid/view/View;->setId(I)V

    return-object v1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "AdaptyOnboardingView"

    return-object v0
.end method

.method public bridge synthetic onDropViewInstance(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-virtual {p0, p1}, Lcom/adapty/react/AdaptyOnboardingViewManager;->onDropViewInstance(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    return-void
.end method

.method public onDropViewInstance(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lcom/adapty/react/AdaptyOnboardingViewManager;->getOnboardingUiManager()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->clearOnboardingView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    .line 3
    :cond_0
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onDropViewInstance(Landroid/view/View;)V

    return-void
.end method

.method public final setOnboardingJson(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "onboardingJson"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_1

    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const v0, 0xad0b101

    invoke-virtual {p1, v0, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    invoke-direct {p0, p1}, Lcom/adapty/react/AdaptyOnboardingViewManager;->scheduleSetup(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final setViewId(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "viewId"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, 0xad0b100

    invoke-virtual {p1, v0, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    invoke-direct {p0, p1}, Lcom/adapty/react/AdaptyOnboardingViewManager;->scheduleSetup(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    return-void
.end method
