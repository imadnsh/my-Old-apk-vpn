.class public final Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJU\u0010$\u001a\u00020\u000c2\u0006\u0010\u001d\u001a\u00020\u00152\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0008\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010!\u001a\u00020\u00062\"\u0008\u0002\u0010#\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000c\u0018\u00010\"\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010&\u001a\u00020\u000c2\u0006\u0010\u001d\u001a\u00020\u0015\u00a2\u0006\u0004\u0008&\u0010\u001aJE\u0010*\u001a\u00020)2\u0006\u0010\u0018\u001a\u00020\'2.\u0008\u0002\u0010#\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000c0\"\u0018\u00010(\u00a2\u0006\u0004\u0008*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010,R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00080-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\"\u00100\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00080\u00101\u001a\u0004\u00080\u00102\"\u0004\u00083\u00104R0\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000c\u0018\u0001058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00087\u00108\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010>\u00a8\u0006?"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;",
        "",
        "Lcom/adapty/internal/crossplatform/SerializationHelper;",
        "serializationHelper",
        "<init>",
        "(Lcom/adapty/internal/crossplatform/SerializationHelper;)V",
        "",
        "key",
        "Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;",
        "getData",
        "(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;",
        "data",
        "LTi2;",
        "putData",
        "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;)V",
        "removeData",
        "(Ljava/lang/String;)V",
        "",
        "hasData",
        "(Ljava/lang/String;)Z",
        "handleSystemBack",
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        "getCurrentView",
        "()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        "view",
        "setCurrentView",
        "(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V",
        "clearCurrentView",
        "()V",
        "onboardingView",
        "Luo2;",
        "viewModelStoreOwner",
        "args",
        "id",
        "Lkotlin/Function3;",
        "platformViewOnEvent",
        "setupOnboardingView",
        "(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V",
        "clearOnboardingView",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;",
        "Lkotlin/Pair;",
        "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;",
        "newOnboardingEventListener",
        "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;Lkotlin/Pair;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;",
        "Lcom/adapty/internal/crossplatform/SerializationHelper;",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "cachedOnboardingUiData",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "isShown",
        "Z",
        "()Z",
        "setShown",
        "(Z)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;",
        "uiEventsObserver",
        "Lkotlin/jvm/functions/Function1;",
        "getUiEventsObserver",
        "()Lkotlin/jvm/functions/Function1;",
        "setUiEventsObserver",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Ljava/lang/ref/WeakReference;",
        "Ljava/lang/ref/WeakReference;",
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
.field private final cachedOnboardingUiData:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;",
            ">;"
        }
    .end annotation
.end field

.field private isShown:Z

.field private onboardingView:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
            ">;"
        }
    .end annotation
.end field

.field private final serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

.field private uiEventsObserver:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/SerializationHelper;)V
    .locals 1

    const-string v0, "serializationHelper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->cachedOnboardingUiData:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static final synthetic access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;)Lcom/adapty/internal/crossplatform/SerializationHelper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    return-object p0
.end method

.method public static synthetic newOnboardingEventListener$default(Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;Lkotlin/Pair;ILjava/lang/Object;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->newOnboardingEventListener(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;Lkotlin/Pair;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic setupOnboardingView$default(Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;ILjava/lang/Object;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->setupOnboardingView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V

    return-void
.end method


# virtual methods
.method public final clearCurrentView()V
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->onboardingView:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->clear()V

    :cond_0
    return-void
.end method

.method public final clearOnboardingView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 1

    const-string v0, "onboardingView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lap2;->b(Landroid/view/View;Luo2;)V

    return-void
.end method

.method public final getCurrentView()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->onboardingView:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getData(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->cachedOnboardingUiData:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;

    return-object p1
.end method

.method public final getUiEventsObserver()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->uiEventsObserver:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final handleSystemBack(Ljava/lang/String;)Z
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->getData(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public final hasData(Ljava/lang/String;)Z
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->cachedOnboardingUiData:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final isShown()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->isShown:Z

    return v0
.end method

.method public final newOnboardingEventListener(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;Lkotlin/Pair;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "+",
            "LHe0;",
            ">;)",
            "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;"
        }
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$newOnboardingEventListener$1;

    invoke-direct {v0, p2, p0, p1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$newOnboardingEventListener$1;-><init>(Lkotlin/Pair;Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)V

    return-object v0
.end method

.method public final putData(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "data"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->cachedOnboardingUiData:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final removeData(Ljava/lang/String;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->cachedOnboardingUiData:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final setCurrentView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->onboardingView:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public final setShown(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->isShown:Z

    return-void
.end method

.method public final setUiEventsObserver(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->uiEventsObserver:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public final setupOnboardingView(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
            "Luo2;",
            "Ljava/lang/Object;",
            "Ljava/lang/String;",
            "LHe0;",
            ")V"
        }
    .end annotation

    const-string v0, "onboardingView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "id"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, p2}, Lap2;->b(Landroid/view/View;Luo2;)V

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p2

    if-eqz p2, :cond_7

    instance-of p2, p3, Ljava/lang/String;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    move-object p2, p3

    check-cast p2, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p2, v0

    :goto_0
    if-eqz p2, :cond_6

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v1

    :try_start_0
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p2, v0

    :goto_1
    if-eqz p2, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;

    invoke-virtual {v1, p2, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p2, v0

    :goto_2
    check-cast p2, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;

    if-nez p2, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;->getOnboarding()Lcom/adapty/models/AdaptyOnboarding;

    move-result-object p3

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;->getExternalUrlsPresentation()Lcom/adapty/models/AdaptyWebPresentation;

    move-result-object v1

    if-nez v1, :cond_4

    sget-object v1, Lcom/adapty/models/AdaptyWebPresentation;->InAppBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    :cond_4
    invoke-static {p3, v1}, Lcom/adapty/ui/AdaptyUI;->getOnboardingConfiguration(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    move-result-object p3

    new-instance v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;->getOnboarding()Lcom/adapty/models/AdaptyOnboarding;

    move-result-object p2

    invoke-direct {v1, p2, p4}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;-><init>(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;)V

    if-eqz p5, :cond_5

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p4, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_5
    invoke-virtual {p0, v1, v0}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;->newOnboardingEventListener(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;Lkotlin/Pair;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;

    move-result-object p2

    invoke-virtual {p1, p3, p2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->show(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;)V

    goto :goto_4

    :cond_6
    :goto_3
    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$1$onboardingArgs$2$1;

    invoke-direct {p2, p3}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$1$onboardingArgs$2$1;-><init>(Ljava/lang/Object;)V

    invoke-static {p1, p2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_4
    return-void

    :cond_7
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;

    move-object v6, p1

    move-object v3, p0

    move-object v1, p1

    move-object v2, p3

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1;-><init>(Landroid/view/View;Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Ljava/lang/String;LHe0;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V

    invoke-virtual {v1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method
