.class public final Lcom/adapty/ui/AdaptyFlowView;
.super Lo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/AdaptyFlowView$SavedState;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u00002\u00020\u0001:\u0001EB\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\u0010\u001a\u00020\u000e2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011Jc\u0010#\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0007\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0017\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010(\u001a\u00020\'H\u0014\u00a2\u0006\u0004\u0008(\u0010)J\u0019\u0010+\u001a\u00020\u000e2\u0008\u0010*\u001a\u0004\u0018\u00010\'H\u0014\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020\u000eH\u0014\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\u000eH\u0014\u00a2\u0006\u0004\u0008/\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u001d\u00107\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00083\u00104\u001a\u0004\u00085\u00106R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u000109088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u00104R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008<\u00104\u001a\u0004\u0008=\u0010>R\u001d\u0010D\u001a\u0004\u0018\u0001098BX\u0082\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010A*\u0004\u0008B\u0010C\u00a8\u0006F"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyFlowView;",
        "Lo0;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "",
        "resolveViewModelKey",
        "()Ljava/lang/String;",
        "Lkotlin/Function0;",
        "LTi2;",
        "action",
        "runOnceWhenAttached",
        "(Lte0;)V",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "flowConfiguration",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "products",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
        "eventListener",
        "Lcom/adapty/ui/AdaptyFlowInsets;",
        "insets",
        "Lcom/adapty/ui/AdaptyCustomAssets;",
        "customAssets",
        "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
        "tagResolver",
        "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
        "timerResolver",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
        "observerModeHandler",
        "showFlow",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V",
        "Content",
        "(LXB;I)V",
        "Landroid/os/Parcelable;",
        "onSaveInstanceState",
        "()Landroid/os/Parcelable;",
        "state",
        "onRestoreInstanceState",
        "(Landroid/os/Parcelable;)V",
        "onAttachedToWindow",
        "()V",
        "onDetachedFromWindow",
        "instanceId",
        "Ljava/lang/String;",
        "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;",
        "viewModelArgs$delegate",
        "Lkotlin/Lazy;",
        "getViewModelArgs",
        "()Lcom/adapty/ui/internal/ui/FlowViewModelArgs;",
        "viewModelArgs",
        "Lkotlin/Lazy;",
        "Lcom/adapty/ui/internal/ui/FlowViewModel;",
        "viewModelLazy",
        "Lcom/adapty/ui/internal/script/StateHandler;",
        "stateHandler$delegate",
        "getStateHandler",
        "()Lcom/adapty/ui/internal/script/StateHandler;",
        "stateHandler",
        "getViewModel",
        "()Lcom/adapty/ui/internal/ui/FlowViewModel;",
        "getViewModel$delegate",
        "(Lcom/adapty/ui/AdaptyFlowView;)Ljava/lang/Object;",
        "viewModel",
        "SavedState",
        "adapty-ui_release"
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
.field public static final $stable:I = 0x8


# instance fields
.field private instanceId:Ljava/lang/String;

.field private final stateHandler$delegate:Lkotlin/Lazy;

.field private final viewModelArgs$delegate:Lkotlin/Lazy;

.field private final viewModelLazy:Lkotlin/Lazy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Lazy;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/AdaptyFlowView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/AdaptyFlowView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lo0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    new-instance p2, Lcom/adapty/ui/AdaptyFlowView$viewModelArgs$2;

    invoke-direct {p2, p1}, Lcom/adapty/ui/AdaptyFlowView$viewModelArgs$2;-><init>(Landroid/content/Context;)V

    invoke-static {p2}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowView;->viewModelArgs$delegate:Lkotlin/Lazy;

    .line 6
    new-instance p1, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1;

    invoke-direct {p1, p0}, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1;-><init>(Lcom/adapty/ui/AdaptyFlowView;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowView;->viewModelLazy:Lkotlin/Lazy;

    .line 7
    sget-object p1, Lcom/adapty/ui/AdaptyFlowView$stateHandler$2;->INSTANCE:Lcom/adapty/ui/AdaptyFlowView$stateHandler$2;

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowView;->stateHandler$delegate:Lkotlin/Lazy;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 3
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/AdaptyFlowView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static final synthetic access$getStateHandler(Lcom/adapty/ui/AdaptyFlowView;)Lcom/adapty/ui/internal/script/StateHandler;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/AdaptyFlowView;->getStateHandler()Lcom/adapty/ui/internal/script/StateHandler;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getViewModel(Lcom/adapty/ui/AdaptyFlowView;)Lcom/adapty/ui/internal/ui/FlowViewModel;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/AdaptyFlowView;->getViewModel()Lcom/adapty/ui/internal/ui/FlowViewModel;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getViewModelArgs(Lcom/adapty/ui/AdaptyFlowView;)Lcom/adapty/ui/internal/ui/FlowViewModelArgs;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/AdaptyFlowView;->getViewModelArgs()Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$resolveViewModelKey(Lcom/adapty/ui/AdaptyFlowView;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/AdaptyFlowView;->resolveViewModelKey()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$runOnceWhenAttached(Lcom/adapty/ui/AdaptyFlowView;Lte0;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/AdaptyFlowView;->runOnceWhenAttached(Lte0;)V

    return-void
.end method

.method private final getStateHandler()Lcom/adapty/ui/internal/script/StateHandler;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView;->stateHandler$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/script/StateHandler;

    return-object v0
.end method

.method private final getViewModel()Lcom/adapty/ui/internal/ui/FlowViewModel;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView;->viewModelLazy:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/FlowViewModel;

    return-object v0
.end method

.method private static getViewModel$delegate(Lcom/adapty/ui/AdaptyFlowView;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/AdaptyFlowView;->viewModelLazy:Lkotlin/Lazy;

    return-object p0
.end method

.method private final getViewModelArgs()Lcom/adapty/ui/internal/ui/FlowViewModelArgs;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView;->viewModelArgs$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    return-object v0
.end method

.method private final resolveViewModelKey()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView;->instanceId:Ljava/lang/String;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/AdaptyFlowView$resolveViewModelKey$2;

    invoke-direct {v1, p0}, Lcom/adapty/ui/AdaptyFlowView$resolveViewModelKey$2;-><init>(Lcom/adapty/ui/AdaptyFlowView;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 v0, 0x0

    return-object v0

    :cond_1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/ui/AdaptyFlowView;->instanceId:Ljava/lang/String;

    return-object v0
.end method

.method private final runOnceWhenAttached(Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    return-void

    :cond_0
    new-instance v0, Lcom/adapty/ui/AdaptyFlowView$runOnceWhenAttached$1;

    invoke-direct {v0, p1, p0}, Lcom/adapty/ui/AdaptyFlowView$runOnceWhenAttached$1;-><init>(Lte0;Lcom/adapty/ui/AdaptyFlowView;)V

    invoke-virtual {p0, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method

.method public static synthetic showFlow$default(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;ILjava/lang/Object;)V
    .locals 9

    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_0

    sget-object p4, Lcom/adapty/ui/AdaptyFlowInsets;->Unspecified:Lcom/adapty/ui/AdaptyFlowInsets;

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, v0, 0x10

    if-eqz p4, :cond_1

    sget-object p4, Lcom/adapty/ui/AdaptyCustomAssets;->Empty:Lcom/adapty/ui/AdaptyCustomAssets;

    move-object v5, p4

    goto :goto_0

    :cond_1
    move-object v5, p5

    :goto_0
    and-int/lit8 p4, v0, 0x20

    if-eqz p4, :cond_2

    sget-object p4, Lcom/adapty/ui/listeners/AdaptyUiTagResolver;->Default:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    move-object v6, p4

    goto :goto_1

    :cond_2
    move-object v6, p6

    :goto_1
    and-int/lit8 p4, v0, 0x40

    if-eqz p4, :cond_3

    sget-object p4, Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;->Default:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    move-object v7, p4

    goto :goto_2

    :cond_3
    move-object/from16 v7, p7

    :goto_2
    and-int/lit16 p4, v0, 0x80

    if-eqz p4, :cond_4

    const/4 p4, 0x0

    move-object v8, p4

    :goto_3
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    goto :goto_4

    :cond_4
    move-object/from16 v8, p8

    goto :goto_3

    :goto_4
    invoke-virtual/range {v0 .. v8}, Lcom/adapty/ui/AdaptyFlowView;->showFlow(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V

    return-void
.end method


# virtual methods
.method public Content(LXB;I)V
    .locals 2

    check-cast p1, LfC;

    const v0, -0x7078f021

    invoke-virtual {p1, v0}, LfC;->a0(I)LfC;

    invoke-direct {p0}, Lcom/adapty/ui/AdaptyFlowView;->getViewModel()Lcom/adapty/ui/internal/ui/FlowViewModel;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, LfC;->r()LND1;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/AdaptyFlowView$Content$viewModel$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/AdaptyFlowView$Content$viewModel$1;-><init>(Lcom/adapty/ui/AdaptyFlowView;I)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_1
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getDataState()LV31;

    move-result-object v1

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_2

    const/16 v1, 0x8

    invoke-static {v0, p1, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->AdaptyFlowInternal(Lcom/adapty/ui/internal/ui/FlowViewModel;LXB;I)V

    :cond_2
    invoke-virtual {p1}, LfC;->r()LND1;

    move-result-object p1

    if-nez p1, :cond_3

    :goto_0
    return-void

    :cond_3
    new-instance v0, Lcom/adapty/ui/AdaptyFlowView$Content$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/AdaptyFlowView$Content$1;-><init>(Lcom/adapty/ui/AdaptyFlowView;I)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Lo0;->onAttachedToWindow()V

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/AdaptyFlowView$onAttachedToWindow$1;

    invoke-direct {v1, p0}, Lcom/adapty/ui/AdaptyFlowView$onAttachedToWindow$1;-><init>(Lcom/adapty/ui/AdaptyFlowView;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/AdaptyFlowView$onDetachedFromWindow$1;

    invoke-direct {v1, p0}, Lcom/adapty/ui/AdaptyFlowView$onDetachedFromWindow$1;-><init>(Lcom/adapty/ui/AdaptyFlowView;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView;->viewModelLazy:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "context"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->getActivityOrNull(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView;->viewModelLazy:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/FlowViewModel;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setConfigChangeHandoffPending(Z)V

    :cond_1
    :goto_0
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    instance-of v0, p1, Lcom/adapty/ui/AdaptyFlowView$SavedState;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/adapty/ui/AdaptyFlowView$SavedState;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyFlowView$SavedState;->getInstanceId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/ui/AdaptyFlowView;->instanceId:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    move-result-object p1

    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3

    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_0

    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowView;->instanceId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    new-instance v2, Lcom/adapty/ui/AdaptyFlowView$SavedState;

    invoke-direct {v2, v0, v1}, Lcom/adapty/ui/AdaptyFlowView$SavedState;-><init>(Landroid/os/Parcelable;Ljava/lang/String;)V

    return-object v2
.end method

.method public final showFlow(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
            ")V"
        }
    .end annotation

    const-string v0, "flowConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "insets"

    move-object/from16 v6, p4

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customAssets"

    move-object/from16 v7, p5

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tagResolver"

    move-object/from16 v8, p6

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timerResolver"

    move-object/from16 v9, p7

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/ui/AdaptyFlowView;->getViewModelArgs()Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    move-result-object v4

    if-nez v4, :cond_0

    return-void

    :cond_0
    new-instance v1, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;

    move-object v2, p0

    move-object v3, p1

    move-object v11, p2

    move-object v5, p3

    move-object/from16 v10, p8

    invoke-direct/range {v1 .. v11}, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;-><init>(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/internal/ui/FlowViewModelArgs;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V

    invoke-direct {p0, v1}, Lcom/adapty/ui/AdaptyFlowView;->runOnceWhenAttached(Lte0;)V

    return-void
.end method
