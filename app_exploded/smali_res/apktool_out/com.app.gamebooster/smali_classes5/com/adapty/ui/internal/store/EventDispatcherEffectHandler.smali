.class public final Lcom/adapty/ui/internal/store/EventDispatcherEffectHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/EffectHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J+\u0010\u000c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/EventDispatcherEffectHandler;",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
        "dispatcher",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/event/EventDispatcher;)V",
        "Lcom/adapty/ui/internal/store/Effect;",
        "effect",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "handle",
        "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V",
        "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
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
.field private final dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;)V
    .locals 1

    const-string v0, "dispatcher"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/EventDispatcherEffectHandler;->dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    return-void
.end method


# virtual methods
.method public handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/Effect;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "effect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatch"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;

    if-eqz p2, :cond_0

    check-cast p1, Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;->getEventIds()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/EventDispatcherEffectHandler;->dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;->getInstanceId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;->getEpoch()Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v1, v0, v2, v3}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->publishCustom(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    goto :goto_0

    :cond_0
    return-void
.end method
