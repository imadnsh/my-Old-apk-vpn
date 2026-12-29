.class public final Lcom/adapty/ui/internal/store/TimerEffectHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/EffectHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J/\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/TimerEffectHandler;",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "<init>",
        "(Lcom/adapty/internal/data/cache/CacheRepository;)V",
        "",
        "key",
        "",
        "isPersisted",
        "",
        "now",
        "durationSeconds",
        "resolveReusable",
        "(Ljava/lang/String;ZJJ)J",
        "Lcom/adapty/ui/internal/store/Effect;",
        "effect",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "handle",
        "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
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
.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cache/CacheRepository;)V
    .locals 1

    const-string v0, "cacheRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/TimerEffectHandler;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-void
.end method

.method private final resolveReusable(Ljava/lang/String;ZJJ)J
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/store/TimerEffectHandler;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->getLongValue(Ljava/lang/String;Z)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v1, v1, p3

    if-lez v1, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide p1

    return-wide p1

    :cond_0
    add-long/2addr p3, p5

    iget-object p5, p0, Lcom/adapty/ui/internal/store/TimerEffectHandler;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p5, p1, p3, p4, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->setLongValue(Ljava/lang/String;JZ)V

    return-wide p3
.end method


# virtual methods
.method public handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
    .locals 11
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

    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long v7, v0, v2

    check-cast p1, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getPlacementId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getTimerId()Ljava/lang/String;

    move-result-object v1

    const-string v4, "_timer_"

    const-string v5, "_end"

    invoke-static {v0, v4, v1, v5}, Lt92;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getBehavior()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v1, "restart"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getDurationSeconds()J

    move-result-wide v0

    :goto_0
    add-long/2addr v0, v7

    goto :goto_2

    :sswitch_1
    const-string v1, "persisted"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    const/4 v6, 0x1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getDurationSeconds()J

    move-result-wide v9

    move-object v4, p0

    invoke-direct/range {v4 .. v10}, Lcom/adapty/ui/internal/store/TimerEffectHandler;->resolveReusable(Ljava/lang/String;ZJJ)J

    move-result-wide v0

    goto :goto_2

    :sswitch_2
    const-string v1, "continue"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    const/4 v6, 0x0

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getDurationSeconds()J

    move-result-wide v9

    move-object v4, p0

    invoke-direct/range {v4 .. v10}, Lcom/adapty/ui/internal/store/TimerEffectHandler;->resolveReusable(Ljava/lang/String;ZJJ)J

    move-result-wide v0

    goto :goto_2

    :sswitch_3
    const-string v1, "custom"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :goto_1
    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getDurationSeconds()J

    move-result-wide v0

    goto :goto_0

    :cond_4
    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getTimerResolver()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getTimerId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;->timerEndAtDate(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    div-long/2addr v0, v2

    :goto_2
    new-instance v2, Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;->getTimerId()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1, v0, v1}, Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;-><init>(Ljava/lang/String;J)V

    invoke-interface {p2, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x5069748f -> :sswitch_3
        -0x21ced359 -> :sswitch_2
        0x3288a173 -> :sswitch_1
        0x416a9e0f -> :sswitch_0
    .end sparse-switch
.end method
