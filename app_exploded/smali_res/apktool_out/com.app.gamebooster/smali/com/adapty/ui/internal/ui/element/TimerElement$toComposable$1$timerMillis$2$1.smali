.class final Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$timerMillis$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $timerCommand:Lcom/adapty/ui/internal/store/TimerSetCommand;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/TimerSetCommand;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$timerMillis$2$1;->$timerCommand:Lcom/adapty/ui/internal/store/TimerSetCommand;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$timerMillis$2$1;->invoke()Ly31;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ly31;
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$timerMillis$2$1;->$timerCommand:Lcom/adapty/ui/internal/store/TimerSetCommand;

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/TimerSetCommand;->getEndAtSeconds()J

    move-result-wide v3

    const-wide/16 v5, 0x3e8

    mul-long/2addr v3, v5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    sub-long/2addr v3, v5

    cmp-long v0, v3, v1

    if-gez v0, :cond_0

    goto :goto_0

    :cond_0
    move-wide v1, v3

    .line 4
    :cond_1
    :goto_0
    new-instance v0, LMl1;

    invoke-direct {v0, v1, v2}, LMl1;-><init>(J)V

    return-object v0
.end method
