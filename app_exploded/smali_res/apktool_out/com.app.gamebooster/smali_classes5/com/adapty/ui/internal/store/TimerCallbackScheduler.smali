.class public final Lcom/adapty/ui/internal/store/TimerCallbackScheduler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/EffectHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J+\u0010\u000c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/TimerCallbackScheduler;",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "LSG;",
        "scope",
        "<init>",
        "(LSG;)V",
        "Lcom/adapty/ui/internal/store/Effect;",
        "effect",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "handle",
        "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V",
        "LSG;",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "",
        "LZA0;",
        "activeJobs",
        "Ljava/util/concurrent/ConcurrentHashMap;",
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
.field private final activeJobs:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "LZA0;",
            ">;"
        }
    .end annotation
.end field

.field private final scope:LSG;


# direct methods
.method public constructor <init>(LSG;)V
    .locals 1

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/TimerCallbackScheduler;->scope:LSG;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/TimerCallbackScheduler;->activeJobs:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static final synthetic access$getActiveJobs$p(Lcom/adapty/ui/internal/store/TimerCallbackScheduler;)Ljava/util/concurrent/ConcurrentHashMap;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/store/TimerCallbackScheduler;->activeJobs:Ljava/util/concurrent/ConcurrentHashMap;

    return-object p0
.end method


# virtual methods
.method public handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
    .locals 5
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

    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/store/TimerCallbackScheduler;->activeJobs:Ljava/util/concurrent/ConcurrentHashMap;

    move-object v1, p1

    check-cast v1, Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;->getTimerId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LZA0;

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v0, v2}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    iget-object v0, p0, Lcom/adapty/ui/internal/store/TimerCallbackScheduler;->activeJobs:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;->getTimerId()Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, Lcom/adapty/ui/internal/store/TimerCallbackScheduler;->scope:LSG;

    new-instance v4, Lcom/adapty/ui/internal/store/TimerCallbackScheduler$handle$1;

    invoke-direct {v4, p1, p0, p2, v2}, Lcom/adapty/ui/internal/store/TimerCallbackScheduler$handle$1;-><init>(Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/TimerCallbackScheduler;Lkotlin/jvm/functions/Function1;LyF;)V

    const/4 p1, 0x3

    invoke-static {v3, v2, v2, v4, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
