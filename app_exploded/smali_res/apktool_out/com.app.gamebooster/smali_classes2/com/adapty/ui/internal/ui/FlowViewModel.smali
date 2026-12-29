.class public final Lcom/adapty/ui/internal/ui/FlowViewModel;
.super Lno2;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00bc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0008\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0007\u00a2\u0006\u0004\u0008$\u0010%J#\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\'\u001a\u00020&2\u0008\u0010)\u001a\u0004\u0018\u00010(H\u0007\u00a2\u0006\u0004\u0008+\u0010,J_\u00106\u001a\u0004\u0018\u00010*2\u0006\u0010\'\u001a\u00020&2\u0008\u0010)\u001a\u0004\u0018\u00010(2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020.0-2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002000-2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002020-H\u0001\u00a2\u0006\u0004\u00084\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u00107\u001a\u0004\u00088\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010;R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010<R(\u0010?\u001a\u0008\u0012\u0004\u0012\u00020>0=8\u0000@\u0000X\u0080.\u00a2\u0006\u0012\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010DR\u001f\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0E8\u0006\u00a2\u0006\u000c\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010IR\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0E8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010GR\"\u0010L\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008L\u0010:\u001a\u0004\u0008M\u0010N\"\u0004\u0008O\u0010PR*\u0010S\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010Q8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010XR(\u0010Z\u001a\u0004\u0018\u00010\u00132\u0008\u0010Y\u001a\u0004\u0018\u00010\u00138\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008Z\u0010[\u001a\u0004\u0008\\\u0010]R\u0017\u0010_\u001a\u00020^8\u0006\u00a2\u0006\u000c\n\u0004\u0008_\u0010`\u001a\u0004\u0008a\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u0013\u0010h\u001a\u0004\u0018\u00010J8F\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010gR\u0011\u0010i\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010N\u00a8\u0006j"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/FlowViewModel;",
        "Lno2;",
        "",
        "flowKey",
        "",
        "isObserverMode",
        "Lcom/adapty/ui/internal/text/TextResolver;",
        "textResolver",
        "Lcom/adapty/ui/internal/script/StateHandler;",
        "stateHandler",
        "<init>",
        "(Ljava/lang/String;ZLcom/adapty/ui/internal/text/TextResolver;Lcom/adapty/ui/internal/script/StateHandler;)V",
        "Lcom/adapty/ui/internal/store/Effect;",
        "effect",
        "LTi2;",
        "handleEffect",
        "(Lcom/adapty/ui/internal/store/Effect;)V",
        "onCleared",
        "()V",
        "Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;",
        "listener",
        "setContextAwareListener",
        "(Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;)V",
        "Lcom/adapty/ui/internal/store/Message;",
        "message",
        "dispatch",
        "(Lcom/adapty/ui/internal/store/Message;)V",
        "Lcom/adapty/ui/internal/ui/UserArgs;",
        "newData",
        "setNewData",
        "(Lcom/adapty/ui/internal/ui/UserArgs;)V",
        "Lcom/adapty/ui/internal/script/ActionHandler;",
        "handler",
        "setActionHandler",
        "(Lcom/adapty/ui/internal/script/ActionHandler;)V",
        "Lcom/adapty/ui/internal/script/StateAccessor;",
        "resolveState",
        "(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;",
        "Lcom/adapty/ui/internal/text/StringId;",
        "stringId",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "textAttrs",
        "Lcom/adapty/ui/internal/text/StringWrapper;",
        "resolveText",
        "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
        "texts",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "products",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "assets",
        "resolveTextWith$adapty_ui_release",
        "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;",
        "resolveTextWith",
        "Ljava/lang/String;",
        "getFlowKey",
        "()Ljava/lang/String;",
        "Z",
        "Lcom/adapty/ui/internal/text/TextResolver;",
        "Lcom/adapty/ui/internal/script/StateHandler;",
        "",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "effectHandlers",
        "Ljava/util/List;",
        "getEffectHandlers$adapty_ui_release",
        "()Ljava/util/List;",
        "setEffectHandlers$adapty_ui_release",
        "(Ljava/util/List;)V",
        "LV31;",
        "dataState",
        "LV31;",
        "getDataState",
        "()LV31;",
        "Lcom/adapty/ui/internal/store/FlowState;",
        "_state",
        "configChangeHandoffPending",
        "getConfigChangeHandoffPending",
        "()Z",
        "setConfigChangeHandoffPending",
        "(Z)V",
        "Lkotlin/Function0;",
        "Landroid/app/Activity;",
        "activityProvider",
        "Lte0;",
        "getActivityProvider",
        "()Lte0;",
        "setActivityProvider",
        "(Lte0;)V",
        "<set-?>",
        "contextAwareListener",
        "Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;",
        "getContextAwareListener$adapty_ui_release",
        "()Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;",
        "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
        "eventDispatcher",
        "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
        "getEventDispatcher",
        "()Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
        "",
        "closeNotificationDepth",
        "I",
        "getState",
        "()Lcom/adapty/ui/internal/store/FlowState;",
        "state",
        "isNotifyingClose",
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


# instance fields
.field private final _state:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field private activityProvider:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private closeNotificationDepth:I

.field private configChangeHandoffPending:Z

.field private contextAwareListener:Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

.field private final dataState:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field public effectHandlers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/store/EffectHandler;",
            ">;"
        }
    .end annotation
.end field

.field private final eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

.field private final flowKey:Ljava/lang/String;

.field private final isObserverMode:Z

.field private final stateHandler:Lcom/adapty/ui/internal/script/StateHandler;

.field private final textResolver:Lcom/adapty/ui/internal/text/TextResolver;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLcom/adapty/ui/internal/text/TextResolver;Lcom/adapty/ui/internal/script/StateHandler;)V
    .locals 1

    const-string v0, "flowKey"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "textResolver"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "stateHandler"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lno2;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->flowKey:Ljava/lang/String;

    iput-boolean p2, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->isObserverMode:Z

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->textResolver:Lcom/adapty/ui/internal/text/TextResolver;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->stateHandler:Lcom/adapty/ui/internal/script/StateHandler;

    new-instance p1, Lcom/adapty/ui/internal/ui/FlowViewModel$1;

    invoke-direct {p1, p0}, Lcom/adapty/ui/internal/ui/FlowViewModel$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-interface {p4, p1}, Lcom/adapty/ui/internal/script/StateHandler;->setOnStateRefreshed(Lte0;)V

    const/4 p1, 0x0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->dataState:LV31;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->_state:LV31;

    new-instance p1, Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    invoke-direct {p1}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    return-void
.end method

.method public static synthetic a(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/internal/store/Message;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->dispatch$lambda$0(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/internal/store/Message;)V

    return-void
.end method

.method private static final dispatch$lambda$0(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/internal/store/Message;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->dispatch(Lcom/adapty/ui/internal/store/Message;)V

    return-void
.end method

.method private final handleEffect(Lcom/adapty/ui/internal/store/Effect;)V
    .locals 4

    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;->getAction()Lcom/adapty/ui/AdaptyUI$Action;

    move-result-object v0

    instance-of v0, v0, Lcom/adapty/ui/AdaptyUI$Action$Close;

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget v2, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->closeNotificationDepth:I

    add-int/2addr v2, v1

    iput v2, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->closeNotificationDepth:I

    :cond_1
    :try_start_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getEffectHandlers$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/store/EffectHandler;

    new-instance v3, Lcom/adapty/ui/internal/ui/FlowViewModel$handleEffect$1$1;

    invoke-direct {v3, p0}, Lcom/adapty/ui/internal/ui/FlowViewModel$handleEffect$1$1;-><init>(Ljava/lang/Object;)V

    invoke-interface {v2, p1, v3}, Lcom/adapty/ui/internal/store/EffectHandler;->handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_2
    if-eqz v0, :cond_3

    iget p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->closeNotificationDepth:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->closeNotificationDepth:I

    :cond_3
    return-void

    :goto_2
    if-eqz v0, :cond_4

    iget v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->closeNotificationDepth:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->closeNotificationDepth:I

    :cond_4
    throw p1
.end method


# virtual methods
.method public final dispatch(Lcom/adapty/ui/internal/store/Message;)V
    .locals 8

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, LYN;

    const/16 v1, 0x8

    invoke-direct {v0, v1, p0, p1}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->runOnMain(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->_state:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/store/FlowState;

    if-nez v0, :cond_1

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/ui/FlowViewModel$dispatch$currentState$1$1;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/ui/FlowViewModel$dispatch$currentState$1$1;-><init>(Lcom/adapty/ui/internal/store/Message;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :cond_1
    invoke-static {v0, p1}, Lcom/adapty/ui/internal/store/FlowReducerKt;->reduce(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/Message;)Lkotlin/Pair;

    move-result-object p1

    iget-object v1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/internal/store/FlowState;

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->_state:LV31;

    invoke-interface {v2, v1}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v3

    if-ne v2, v3, :cond_2

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/UiState;->getTimerCommands()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/UiState;->getTimerCommands()Ljava/util/Map;

    move-result-object v0

    if-eq v2, v0, :cond_3

    :cond_2
    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getRuntimeState$adapty_ui_release()Lcom/adapty/ui/internal/store/FlowRuntimeState;

    move-result-object v0

    new-instance v2, Lcom/adapty/ui/internal/store/NavigationState;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v3

    const/4 v6, 0x6

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/adapty/ui/internal/store/NavigationState;-><init>(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/store/FlowRuntimeState;->setNavigation(Lcom/adapty/ui/internal/store/NavigationState;)V

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/UiState;->getTimerCommands()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/store/FlowRuntimeState;->setTimerCommands(Ljava/util/Map;)V

    :cond_3
    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/store/Effect;

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->handleEffect(Lcom/adapty/ui/internal/store/Effect;)V

    goto :goto_0

    :cond_4
    return-void
.end method

.method public final getActivityProvider()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->activityProvider:Lte0;

    return-object v0
.end method

.method public final getConfigChangeHandoffPending()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->configChangeHandoffPending:Z

    return v0
.end method

.method public final getContextAwareListener$adapty_ui_release()Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->contextAwareListener:Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    return-object v0
.end method

.method public final getDataState()LV31;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LV31;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->dataState:LV31;

    return-object v0
.end method

.method public final getEffectHandlers$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/EffectHandler;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->effectHandlers:Ljava/util/List;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "effectHandlers"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final getEventDispatcher()Lcom/adapty/ui/internal/ui/event/EventDispatcher;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->eventDispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    return-object v0
.end method

.method public final getFlowKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->flowKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getState()Lcom/adapty/ui/internal/store/FlowState;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->_state:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/store/FlowState;

    return-object v0
.end method

.method public final isNotifyingClose()Z
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->closeNotificationDepth:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public onCleared()V
    .locals 0

    invoke-super {p0}, Lno2;->onCleared()V

    return-void
.end method

.method public final resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;
    .locals 1

    check-cast p1, LfC;

    const p2, 0x6602be5e

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->stateHandler:Lcom/adapty/ui/internal/script/StateHandler;

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0}, Lcom/adapty/ui/internal/script/StateHandler;->observeState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object p2

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-object p2
.end method

.method public final resolveText(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;
    .locals 10

    const-string v0, "stringId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v8, p3

    check-cast v8, LfC;

    const p3, -0xb7c97d3

    invoke-virtual {v8, p3}, LfC;->Z(I)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getState()Lcom/adapty/ui/internal/store/FlowState;

    move-result-object p3

    const/4 v0, 0x0

    if-nez p3, :cond_0

    invoke-virtual {v8, v0}, LfC;->p(Z)V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->textResolver:Lcom/adapty/ui/internal/text/TextResolver;

    invoke-virtual {p3}, Lcom/adapty/ui/internal/store/FlowState;->getTexts()Lcom/adapty/ui/internal/store/TextsState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/TextsState;->getItems()Ljava/util/Map;

    move-result-object v4

    invoke-virtual {p3}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v5

    invoke-virtual {p3}, Lcom/adapty/ui/internal/store/FlowState;->getAssets()Lcom/adapty/ui/internal/store/AssetsState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/AssetsState;->getItems()Ljava/util/Map;

    move-result-object v6

    invoke-virtual {p3}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object p3

    invoke-virtual {p3}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object p3

    invoke-virtual {p3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getLocale$adapty_ui_release()Ljava/util/Locale;

    move-result-object v7

    and-int/lit8 p3, p4, 0xe

    const p4, 0x249240

    or-int v9, p3, p4

    move-object v2, p1

    move-object v3, p2

    invoke-virtual/range {v1 .. v9}, Lcom/adapty/ui/internal/text/TextResolver;->resolve(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Locale;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;

    move-result-object p1

    invoke-virtual {v8, v0}, LfC;->p(Z)V

    return-object p1
.end method

.method public final resolveTextWith$adapty_ui_release(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/text/StringId;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/internal/text/StringWrapper;"
        }
    .end annotation

    const-string v0, "stringId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "texts"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "products"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assets"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v8, p6

    check-cast v8, LfC;

    const v0, -0x27f6133d    # -6.0659991E14f

    invoke-virtual {v8, v0}, LfC;->Z(I)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getState()Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getLocale$adapty_ui_release()Ljava/util/Locale;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    :goto_0
    move-object v7, v0

    goto :goto_2

    :cond_1
    :goto_1
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->dataState:LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/UserArgs;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/UserArgs;->getViewConfig$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getLocale$adapty_ui_release()Ljava/util/Locale;

    move-result-object v0

    goto :goto_0

    :cond_2
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    goto :goto_0

    :goto_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->textResolver:Lcom/adapty/ui/internal/text/TextResolver;

    const-string v0, "locale"

    invoke-static {v7, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p7, 0xe

    const v2, 0x249240

    or-int v9, v0, v2

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v9}, Lcom/adapty/ui/internal/text/TextResolver;->resolve(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Locale;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {v8, p2}, LfC;->p(Z)V

    return-object p1
.end method

.method public final setActionHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->stateHandler:Lcom/adapty/ui/internal/script/StateHandler;

    invoke-interface {v0, p1}, Lcom/adapty/ui/internal/script/StateHandler;->setActionHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V

    return-void
.end method

.method public final setActivityProvider(Lte0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->activityProvider:Lte0;

    return-void
.end method

.method public final setConfigChangeHandoffPending(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->configChangeHandoffPending:Z

    return-void
.end method

.method public final setContextAwareListener(Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->contextAwareListener:Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    return-void
.end method

.method public final setEffectHandlers$adapty_ui_release(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/store/EffectHandler;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel;->effectHandlers:Ljava/util/List;

    return-void
.end method

.method public final setNewData(Lcom/adapty/ui/internal/ui/UserArgs;)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "newData"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/FlowViewModel;->_state:LV31;

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/store/FlowState;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getViewConfig$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v4

    if-eq v2, v4, :cond_2

    iget-boolean v2, v0, Lcom/adapty/ui/internal/ui/FlowViewModel;->isObserverMode:Z

    invoke-static {v1, v2, v3}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildInitialState(Lcom/adapty/ui/internal/ui/UserArgs;ZLcom/adapty/ui/internal/store/FlowState;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v4

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getViewConfig$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getRuntimeState$adapty_ui_release()Lcom/adapty/ui/internal/store/FlowRuntimeState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/FlowRuntimeState;->getRestorableNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v11

    if-eqz v11, :cond_1

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/FlowRuntimeState;->getTimerCommands()Ljava/util/Map;

    move-result-object v16

    const/16 v21, 0xf7

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    const/16 v13, 0x3f

    const/4 v14, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v4 .. v14}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v4

    :cond_1
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/FlowViewModel;->_state:LV31;

    invoke-interface {v2, v4}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_2
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/FlowViewModel;->dataState:LV31;

    invoke-interface {v2, v1}, LV31;->setValue(Ljava/lang/Object;)V

    new-instance v2, Lcom/adapty/ui/internal/store/Message$DataUpdated;

    invoke-direct {v2, v1}, Lcom/adapty/ui/internal/store/Message$DataUpdated;-><init>(Lcom/adapty/ui/internal/ui/UserArgs;)V

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->dispatch(Lcom/adapty/ui/internal/store/Message;)V

    return-void
.end method
