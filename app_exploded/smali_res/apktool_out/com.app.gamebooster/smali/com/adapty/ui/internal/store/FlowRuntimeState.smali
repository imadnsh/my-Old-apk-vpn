.class public final Lcom/adapty/ui/internal/store/FlowRuntimeState;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\u0008\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\u0003R2\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R.\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u000c\u001a\u0004\u0008\u001a\u0010\u000e\"\u0004\u0008\u001b\u0010\u0010R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00118F\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u0015\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/FlowRuntimeState;",
        "",
        "<init>",
        "()V",
        "other",
        "LTi2;",
        "adoptFrom",
        "(Lcom/adapty/ui/internal/store/FlowRuntimeState;)V",
        "clear",
        "",
        "",
        "jsSnapshot",
        "Ljava/util/Map;",
        "getJsSnapshot",
        "()Ljava/util/Map;",
        "setJsSnapshot",
        "(Ljava/util/Map;)V",
        "Lcom/adapty/ui/internal/store/NavigationState;",
        "navigation",
        "Lcom/adapty/ui/internal/store/NavigationState;",
        "getNavigation",
        "()Lcom/adapty/ui/internal/store/NavigationState;",
        "setNavigation",
        "(Lcom/adapty/ui/internal/store/NavigationState;)V",
        "Lcom/adapty/ui/internal/store/TimerSetCommand;",
        "timerCommands",
        "getTimerCommands",
        "setTimerCommands",
        "getRestorableNavigation",
        "restorableNavigation",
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
.field private volatile jsSnapshot:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private volatile navigation:Lcom/adapty/ui/internal/store/NavigationState;

.field private volatile timerCommands:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/store/TimerSetCommand;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lt00;->a:Lt00;

    iput-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->timerCommands:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final adoptFrom(Lcom/adapty/ui/internal/store/FlowRuntimeState;)V
    .locals 1

    const-string v0, "other"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, Lcom/adapty/ui/internal/store/FlowRuntimeState;->jsSnapshot:Ljava/util/Map;

    iput-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->jsSnapshot:Ljava/util/Map;

    iget-object v0, p1, Lcom/adapty/ui/internal/store/FlowRuntimeState;->navigation:Lcom/adapty/ui/internal/store/NavigationState;

    iput-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->navigation:Lcom/adapty/ui/internal/store/NavigationState;

    iget-object p1, p1, Lcom/adapty/ui/internal/store/FlowRuntimeState;->timerCommands:Ljava/util/Map;

    iput-object p1, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->timerCommands:Ljava/util/Map;

    return-void
.end method

.method public final clear()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->jsSnapshot:Ljava/util/Map;

    iput-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->navigation:Lcom/adapty/ui/internal/store/NavigationState;

    sget-object v0, Lt00;->a:Lt00;

    iput-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->timerCommands:Ljava/util/Map;

    return-void
.end method

.method public final getJsSnapshot()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->jsSnapshot:Ljava/util/Map;

    return-object v0
.end method

.method public final getNavigation()Lcom/adapty/ui/internal/store/NavigationState;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->navigation:Lcom/adapty/ui/internal/store/NavigationState;

    return-object v0
.end method

.method public final getRestorableNavigation()Lcom/adapty/ui/internal/store/NavigationState;
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->navigation:Lcom/adapty/ui/internal/store/NavigationState;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    return-object v0

    :cond_0
    return-object v1
.end method

.method public final getTimerCommands()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/store/TimerSetCommand;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->timerCommands:Ljava/util/Map;

    return-object v0
.end method

.method public final setJsSnapshot(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->jsSnapshot:Ljava/util/Map;

    return-void
.end method

.method public final setNavigation(Lcom/adapty/ui/internal/store/NavigationState;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->navigation:Lcom/adapty/ui/internal/store/NavigationState;

    return-void
.end method

.method public final setTimerCommands(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/store/TimerSetCommand;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/FlowRuntimeState;->timerCommands:Ljava/util/Map;

    return-void
.end method
