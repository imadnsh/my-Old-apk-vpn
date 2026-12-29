.class public final Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001:\u0001\\B!\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ1\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000c\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J1\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000c\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\'\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00062\u0008\u0010\u0016\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001c\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001d\u0010\u001aJ3\u0010!\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020 2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000c\u00a2\u0006\u0004\u0008!\u0010\"J1\u0010\'\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020%0\u000c2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020&0\u000c\u00a2\u0006\u0004\u0008\'\u0010(J1\u0010+\u001a\u00020\r2\u0006\u0010$\u001a\u00020)2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020*0\u000c2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020&0\u000c\u00a2\u0006\u0004\u0008+\u0010,J1\u0010-\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000c\u00a2\u0006\u0004\u0008-\u0010\u0012J1\u0010.\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000c\u00a2\u0006\u0004\u0008.\u0010\u0012J?\u00104\u001a\u00020\r2\u0006\u00100\u001a\u00020/2\u0006\u0010$\u001a\u00020#2\u0010\u0008\u0002\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001012\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020%0\u000cH\u0002\u00a2\u0006\u0004\u00084\u00105J\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u000206H\u0002\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008;\u0010\u001aJ-\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020<2\u0006\u0010$\u001a\u00020)2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020*0\u000cH\u0002\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010B\u001a\u00020\r2\u0006\u0010A\u001a\u00020@H\u0002\u00a2\u0006\u0004\u0008B\u0010CJ\u0017\u0010D\u001a\u00020\r2\u0006\u0010:\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008D\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010J\u001a\u0004\u0008K\u0010L\"\u0004\u0008M\u0010NRF\u0010R\u001a\u0010\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\r\u0018\u00010O2\u0014\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\r\u0018\u00010O8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008R\u0010S\u001a\u0004\u0008T\u0010U\"\u0004\u0008V\u0010WR$\u0010X\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008X\u0010Y\"\u0004\u0008Z\u0010[\u00a8\u0006]"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;",
        "",
        "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
        "flowUiManager",
        "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;",
        "onboardingUiManager",
        "",
        "isPresentationEmbedded",
        "<init>",
        "(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Z)V",
        "",
        "id",
        "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;",
        "LTi2;",
        "onSuccess",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;",
        "onError",
        "handlePresentView",
        "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V",
        "handleDismissView",
        "eventId",
        "granted",
        "detail",
        "answerPermission",
        "(Ljava/lang/String;ZLjava/lang/String;)V",
        "observerPurchaseDidStart",
        "(Ljava/lang/String;)V",
        "observerPurchaseDidFinish",
        "observerRestoreDidStart",
        "observerRestoreDidFinish",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;",
        "config",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;",
        "handleShowDialog",
        "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V",
        "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;",
        "args",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;",
        "Lcom/adapty/errors/AdaptyError;",
        "handleCreateFlowView",
        "(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V",
        "Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;",
        "handleCreateOnboardingView",
        "(Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V",
        "handlePresentOnboardingView",
        "handleDismissOnboardingView",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "viewConfig",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "products",
        "handleCreateViewResult",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V",
        "Lcom/adapty/internal/crossplatform/ui/FlowUiData;",
        "flowUiData",
        "cacheFlowUiData",
        "(Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V",
        "viewId",
        "clearFlowUiDataCache",
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;",
        "onboardingConfig",
        "handleCreateOnboardingViewResult",
        "(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V",
        "Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;",
        "onboardingUiData",
        "cacheOnboardingUiData",
        "(Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;)V",
        "clearOnboardingUiDataCache",
        "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
        "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;",
        "Z",
        "Lcom/adapty/internal/crossplatform/ActivityProvider;",
        "activity",
        "Lcom/adapty/internal/crossplatform/ActivityProvider;",
        "getActivity",
        "()Lcom/adapty/internal/crossplatform/ActivityProvider;",
        "setActivity",
        "(Lcom/adapty/internal/crossplatform/ActivityProvider;)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;",
        "value",
        "uiEventsObserver",
        "Lkotlin/jvm/functions/Function1;",
        "getUiEventsObserver",
        "()Lkotlin/jvm/functions/Function1;",
        "setUiEventsObserver",
        "(Lkotlin/jvm/functions/Function1;)V",
        "isObserverMode",
        "()Z",
        "setObserverMode",
        "(Z)V",
        "Callback",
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


# instance fields
.field private activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

.field private final flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

.field private final isPresentationEmbedded:Z

.field private final onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

.field private uiEventsObserver:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Z)V
    .locals 1

    const-string v0, "flowUiManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onboardingUiManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    iput-boolean p3, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->isPresentationEmbedded:Z

    sget-object p1, Lcom/adapty/internal/crossplatform/ActivityProvider;->Companion:Lcom/adapty/internal/crossplatform/ActivityProvider$Companion;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ActivityProvider$Companion;->getEmpty()Lcom/adapty/internal/crossplatform/ActivityProvider;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    return-void
.end method

.method public static synthetic a(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleCreateFlowView$lambda$15$lambda$14(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method public static synthetic b(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handlePresentOnboardingView$lambda$19$lambda$18(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method public static synthetic c(Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleDismissView$lambda$9$lambda$8(Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V

    return-void
.end method

.method private final cacheFlowUiData(Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->putData(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V

    return-void
.end method

.method private final cacheOnboardingUiData(Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;)V
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->putData(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;)V

    return-void
.end method

.method private final clearFlowUiDataCache(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->removeData(Ljava/lang/String;)V

    return-void
.end method

.method private final clearOnboardingUiDataCache(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->removeData(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic d(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleDismissOnboardingView$lambda$25$lambda$24(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V

    return-void
.end method

.method public static synthetic e(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleDismissView$lambda$6$lambda$5(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V

    return-void
.end method

.method public static synthetic f(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleDismissOnboardingView$lambda$22$lambda$21(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V

    return-void
.end method

.method public static synthetic g(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleCreateFlowView$lambda$15(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method public static synthetic h(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handlePresentView$lambda$3$lambda$2(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method private static final handleCreateFlowView$lambda$15(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$args"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onSuccess"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onError"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewConfigResult"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p4, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v0, :cond_1

    check-cast p4, Lcom/adapty/utils/AdaptyResult$Success;

    invoke-virtual {p4}, Lcom/adapty/utils/AdaptyResult$Success;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getPreloadProducts()Z

    move-result p4

    if-eqz p4, :cond_0

    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object p4

    new-instance v0, LEH;

    invoke-direct {v0, p1, p3, p0, p2}, LEH;-><init>(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    invoke-static {p4, v0}, Lcom/adapty/Adapty;->getPaywallProducts(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ResultCallback;)V

    return-void

    :cond_0
    const/4 p4, 0x0

    invoke-direct {p1, p3, p0, p4, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleCreateViewResult(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void

    :cond_1
    instance-of p0, p4, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz p0, :cond_2

    check-cast p4, Lcom/adapty/utils/AdaptyResult$Error;

    invoke-virtual {p4}, Lcom/adapty/utils/AdaptyResult$Error;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    invoke-interface {p3, p0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    :cond_2
    return-void
.end method

.method private static final handleCreateFlowView$lambda$15$lambda$14(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$viewConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$args"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onSuccess"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productsResult"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p4, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v0, :cond_0

    check-cast p4, Lcom/adapty/utils/AdaptyResult$Success;

    invoke-virtual {p4}, Lcom/adapty/utils/AdaptyResult$Success;->getValue()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/util/List;

    invoke-direct {p0, p1, p2, p4, p3}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleCreateViewResult(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void

    :cond_0
    instance-of p4, p4, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz p4, :cond_1

    const/4 p4, 0x0

    invoke-direct {p0, p1, p2, p4, p3}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleCreateViewResult(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    :cond_1
    return-void
.end method

.method private final handleCreateOnboardingViewResult(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;",
            "Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;->getOnboarding()Lcom/adapty/models/AdaptyOnboarding;

    move-result-object p2

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-direct {v0, p2, v1, v2, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;-><init>(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;

    invoke-direct {p2, p1, v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)V

    invoke-direct {p0, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->cacheOnboardingUiData(Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;)V

    invoke-interface {p3, v0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleCreateViewResult(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;",
            ">;)V"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getLocalizationId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v2, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;-><init>(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v1, Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-direct {v1, p1, p3, p2, v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;)V

    invoke-direct {p0, v1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->cacheFlowUiData(Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V

    invoke-interface {p4, v0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic handleCreateViewResult$default(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_0

    const/4 p3, 0x0

    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleCreateViewResult(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method private static final handleDismissOnboardingView$lambda$22$lambda$21(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V
    .locals 1

    const-string v0, "$activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroidx/fragment/app/x;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object p0

    instance-of p1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;

    if-eqz p1, :cond_0

    check-cast p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->close()V

    :cond_1
    iget-object p0, p2, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setShown(Z)V

    return-void
.end method

.method private static final handleDismissOnboardingView$lambda$25$lambda$24(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V
    .locals 1

    const-string v0, "$activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;->close()V

    iget-object p0, p1, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setShown(Z)V

    return-void
.end method

.method private static final handleDismissView$lambda$6$lambda$5(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V
    .locals 1

    const-string v0, "$activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroidx/fragment/app/x;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object p0

    instance-of p1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;

    if-eqz p1, :cond_0

    check-cast p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->close()V

    :cond_1
    iget-object p0, p2, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setShown(Z)V

    return-void
.end method

.method private static final handleDismissView$lambda$9$lambda$8(Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V
    .locals 1

    const-string v0, "$activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;->close()V

    iget-object p0, p1, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setShown(Z)V

    return-void
.end method

.method private static final handlePresentOnboardingView$lambda$19$lambda$18(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 2

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$id"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onSuccess"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onError"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean p0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->isPresentationEmbedded:Z

    sget-object v0, LTi2;->a:LTi2;

    if-eqz p0, :cond_3

    instance-of p0, p1, Landroidx/fragment/app/FragmentActivity;

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    check-cast p1, Landroidx/fragment/app/FragmentActivity;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    sget-object p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;->Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$Companion;

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$Companion;->newInstance(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;

    move-result-object p0

    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/i;->show(Landroidx/fragment/app/x;Ljava/lang/String;)V

    invoke-interface {p3, v0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    if-nez v0, :cond_2

    new-instance p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewPresentationError;

    invoke-direct {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewPresentationError;-><init>(Ljava/lang/String;)V

    invoke-interface {p4, p0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    :cond_2
    return-void

    :cond_3
    new-instance p0, Landroid/content/Intent;

    const-class p4, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;

    invoke-direct {p0, p1, p4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p4, "VIEW_ID"

    invoke-virtual {p0, p4, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    invoke-static {p1, p0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V

    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x22

    if-lt p0, p2, :cond_4

    sget p0, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_slide_up:I

    sget p2, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_no_anim:I

    invoke-static {p1, p0, p2}, Lc6;->o(Landroid/app/Activity;II)V

    goto :goto_2

    :cond_4
    sget p0, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_slide_up:I

    sget p2, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_no_anim:I

    invoke-virtual {p1, p0, p2}, Landroid/app/Activity;->overridePendingTransition(II)V

    :goto_2
    invoke-interface {p3, v0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handlePresentView$lambda$3$lambda$2(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 2

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$id"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onSuccess"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onError"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean p0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->isPresentationEmbedded:Z

    sget-object v0, LTi2;->a:LTi2;

    if-eqz p0, :cond_3

    instance-of p0, p1, Landroidx/fragment/app/FragmentActivity;

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    check-cast p1, Landroidx/fragment/app/FragmentActivity;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    sget-object p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;->Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$Companion;

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$Companion;->newInstance(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;

    move-result-object p0

    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/i;->show(Landroidx/fragment/app/x;Ljava/lang/String;)V

    invoke-interface {p3, v0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    if-nez v0, :cond_2

    new-instance p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewPresentationError;

    invoke-direct {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewPresentationError;-><init>(Ljava/lang/String;)V

    invoke-interface {p4, p0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    :cond_2
    return-void

    :cond_3
    new-instance p0, Landroid/content/Intent;

    const-class p4, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;

    invoke-direct {p0, p1, p4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p4, "VIEW_ID"

    invoke-virtual {p0, p4, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    invoke-static {p1, p0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V

    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x22

    if-lt p0, p2, :cond_4

    sget p0, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_slide_up:I

    sget p2, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_no_anim:I

    invoke-static {p1, p0, p2}, Lc6;->o(Landroid/app/Activity;II)V

    goto :goto_2

    :cond_4
    sget p0, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_slide_up:I

    sget p2, Lcom/adapty/internal/crossplatform/R$anim;->adapty_ui_no_anim:I

    invoke-virtual {p1, p0, p2}, Landroid/app/Activity;->overridePendingTransition(II)V

    :goto_2
    invoke-interface {p3, v0}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleShowDialog$lambda$12$lambda$11(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;Landroidx/fragment/app/FragmentActivity;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onSuccess"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$config"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$activity"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setOnDialogActionListener(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;)V

    sget-object p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Companion;

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Companion;->newInstance(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;

    move-result-object p0

    invoke-virtual {p3}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object p1

    const-string p2, "AdaptyUIDialog"

    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/i;->show(Landroidx/fragment/app/x;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic i(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleShowDialog$lambda$12$lambda$11(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;Landroidx/fragment/app/FragmentActivity;)V

    return-void
.end method

.method public static safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final answerPermission(Ljava/lang/String;ZLjava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->resolvePermission(Ljava/lang/String;ZLjava/lang/String;)V

    return-void
.end method

.method public final getActivity()Lcom/adapty/internal/crossplatform/ActivityProvider;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    return-object v0
.end method

.method public final getUiEventsObserver()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->uiEventsObserver:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final handleCreateFlowView(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;",
            ">;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/errors/AdaptyError;",
            ">;)V"
        }
    .end annotation

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSuccess"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getLocale()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getLoadTimeout()Lcom/adapty/utils/TimeInterval;

    move-result-object v2

    if-nez v2, :cond_0

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->getDEFAULT_PLACEMENT_TIMEOUT()Lcom/adapty/utils/TimeInterval;

    move-result-object v2

    :cond_0
    new-instance v3, LEH;

    const/4 v8, 0x0

    move-object v5, p0

    move-object v4, p1

    move-object v6, p2

    move-object v7, p3

    invoke-direct/range {v3 .. v8}, LEH;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v0, v1, v2, v3}, Lcom/adapty/ui/AdaptyUI;->getFlowConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V

    return-void
.end method

.method public final handleCreateOnboardingView(Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;",
            ">;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/errors/AdaptyError;",
            ">;)V"
        }
    .end annotation

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSuccess"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;->getOnboarding()Lcom/adapty/models/AdaptyOnboarding;

    move-result-object p3

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;->getExternalUrlsPresentation()Lcom/adapty/models/AdaptyWebPresentation;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/adapty/models/AdaptyWebPresentation;->InAppBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    :cond_0
    invoke-static {p3, v0}, Lcom/adapty/ui/AdaptyUI;->getOnboardingConfiguration(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    move-result-object p3

    invoke-direct {p0, p3, p1, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleCreateOnboardingViewResult(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method public final handleDismissOnboardingView(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "LTi2;",
            ">;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;",
            ">;)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSuccess"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->clearOnboardingUiDataCache(Ljava/lang/String;)V

    iget-boolean v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->isPresentationEmbedded:Z

    sget-object v1, LTi2;->a:LTi2;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    invoke-interface {v0}, Lcom/adapty/internal/crossplatform/ActivityProvider;->invoke()Landroid/app/Activity;

    move-result-object v0

    instance-of v3, v0, Landroidx/fragment/app/FragmentActivity;

    if-eqz v3, :cond_0

    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    new-instance v2, LFH;

    const/4 v3, 0x1

    invoke-direct {v2, v0, p1, p0, v3}, LFH;-><init>(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;I)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    move-object v2, v1

    :cond_1
    if-nez v2, :cond_6

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;

    invoke-direct {p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->getCurrentView()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_1

    :cond_3
    move-object v0, v2

    :goto_1
    instance-of v3, v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;

    if-eqz v3, :cond_4

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;

    goto :goto_2

    :cond_4
    move-object v0, v2

    :goto_2
    if-eqz v0, :cond_5

    new-instance v2, Ll;

    const/16 v3, 0x1b

    invoke-direct {v2, v3, v0, p0}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    move-object v2, v1

    :cond_5
    if-nez v2, :cond_6

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;

    invoke-direct {p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_6
    invoke-interface {p2, v1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method public final handleDismissView(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "LTi2;",
            ">;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;",
            ">;)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSuccess"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->addPendingDismissCallback(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->clearFlowUiDataCache(Ljava/lang/String;)V

    iget-boolean v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->isPresentationEmbedded:Z

    sget-object v1, LTi2;->a:LTi2;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    invoke-interface {v0}, Lcom/adapty/internal/crossplatform/ActivityProvider;->invoke()Landroid/app/Activity;

    move-result-object v0

    instance-of v3, v0, Landroidx/fragment/app/FragmentActivity;

    if-eqz v3, :cond_0

    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    new-instance v2, LFH;

    const/4 v3, 0x0

    invoke-direct {v2, v0, p1, p0, v3}, LFH;-><init>(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;I)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    if-nez v1, :cond_6

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->removePendingDismissCallback(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;

    invoke-direct {p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->getCurrentView()Lcom/adapty/ui/AdaptyFlowView;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_2

    :cond_3
    move-object v0, v2

    :goto_2
    instance-of v3, v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;

    if-eqz v3, :cond_4

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;

    goto :goto_3

    :cond_4
    move-object v0, v2

    :goto_3
    if-eqz v0, :cond_5

    new-instance v2, Ll;

    const/16 v3, 0x1a

    invoke-direct {v2, v3, v0, p0}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_4

    :cond_5
    move-object v1, v2

    :goto_4
    if-nez v1, :cond_6

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->removePendingDismissCallback(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;

    invoke-direct {p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    :cond_6
    return-void
.end method

.method public final handlePresentOnboardingView(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "LTi2;",
            ">;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;",
            ">;)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSuccess"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->hasData(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;

    invoke-direct {p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->isShown()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    invoke-interface {v0}, Lcom/adapty/internal/crossplatform/ActivityProvider;->invoke()Landroid/app/Activity;

    move-result-object v3

    if-eqz v3, :cond_1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setShown(Z)V

    new-instance v1, LDH;

    const/4 v7, 0x1

    move-object v2, p0

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    invoke-direct/range {v1 .. v7}, LDH;-><init>(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;I)V

    invoke-virtual {v3, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    sget-object p1, LTi2;->a:LTi2;

    goto :goto_0

    :cond_1
    move-object v4, p1

    move-object v6, p3

    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_2

    new-instance p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewPresentationError;

    invoke-direct {p1, v4}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewPresentationError;-><init>(Ljava/lang/String;)V

    invoke-interface {v6, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    :cond_2
    return-void

    :cond_3
    move-object v4, p1

    move-object v6, p3

    new-instance p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewAlreadyPresented;

    invoke-direct {p1, v4}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewAlreadyPresented;-><init>(Ljava/lang/String;)V

    invoke-interface {v6, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method public final handlePresentView(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "LTi2;",
            ">;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;",
            ">;)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSuccess"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->hasData(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;

    invoke-direct {p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->isShown()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    invoke-interface {v0}, Lcom/adapty/internal/crossplatform/ActivityProvider;->invoke()Landroid/app/Activity;

    move-result-object v3

    if-eqz v3, :cond_1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setShown(Z)V

    new-instance v1, LDH;

    const/4 v7, 0x0

    move-object v2, p0

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    invoke-direct/range {v1 .. v7}, LDH;-><init>(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;I)V

    invoke-virtual {v3, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    sget-object p1, LTi2;->a:LTi2;

    goto :goto_0

    :cond_1
    move-object v4, p1

    move-object v6, p3

    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_2

    new-instance p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewPresentationError;

    invoke-direct {p1, v4}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewPresentationError;-><init>(Ljava/lang/String;)V

    invoke-interface {v6, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    :cond_2
    return-void

    :cond_3
    move-object v4, p1

    move-object v6, p3

    new-instance p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewAlreadyPresented;

    invoke-direct {p1, v4}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewAlreadyPresented;-><init>(Ljava/lang/String;)V

    invoke-interface {v6, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method public final handleShowDialog(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback<",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;",
            ">;)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSuccess"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->getCurrentView()Lcom/adapty/ui/AdaptyFlowView;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    instance-of v2, v0, Landroidx/fragment/app/FragmentActivity;

    if-eqz v2, :cond_1

    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    move-object v6, v0

    goto :goto_1

    :cond_1
    move-object v6, v1

    :goto_1
    if-eqz v6, :cond_2

    new-instance v2, LV5;

    const/4 v7, 0x2

    move-object v3, p0

    move-object v5, p2

    move-object v4, p3

    invoke-direct/range {v2 .. v7}, LV5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v6, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    sget-object v1, LTi2;->a:LTi2;

    :cond_2
    if-nez v1, :cond_3

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;

    invoke-direct {p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError$ViewNotFound;-><init>(Ljava/lang/String;)V

    invoke-interface {p4, p2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;->invoke(Ljava/lang/Object;)V

    :cond_3
    return-void
.end method

.method public final isObserverMode()Z
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->isObserverMode()Z

    move-result v0

    return v0
.end method

.method public final observerPurchaseDidFinish(Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->resolveObserverPurchaseFinish(Ljava/lang/String;)V

    return-void
.end method

.method public final observerPurchaseDidStart(Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->resolveObserverPurchaseStart(Ljava/lang/String;)V

    return-void
.end method

.method public final observerRestoreDidFinish(Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->resolveObserverRestoreFinish(Ljava/lang/String;)V

    return-void
.end method

.method public final observerRestoreDidStart(Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->resolveObserverRestoreStart(Ljava/lang/String;)V

    return-void
.end method

.method public final setActivity(Lcom/adapty/internal/crossplatform/ActivityProvider;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    return-void
.end method

.method public final setObserverMode(Z)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setObserverMode(Z)V

    return-void
.end method

.method public final setUiEventsObserver(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->uiEventsObserver:Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->flowUiManager:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setUiEventsObserver(Lkotlin/jvm/functions/Function1;)V

    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->onboardingUiManager:Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->uiEventsObserver:Lkotlin/jvm/functions/Function1;

    invoke-virtual {p1, v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setUiEventsObserver(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
