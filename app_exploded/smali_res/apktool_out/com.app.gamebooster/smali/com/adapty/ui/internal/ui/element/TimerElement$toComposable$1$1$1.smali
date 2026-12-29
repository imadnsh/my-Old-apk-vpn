.class final Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.TimerElement$toComposable$1$1$1"
    f = "TimerElement.kt"
    l = {
        0x51
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic $tickIntervalMs$delegate:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $timerCommand:Lcom/adapty/ui/internal/store/TimerSetCommand;

.field final synthetic $timerMillis$delegate:Ly31;

.field J$0:J

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/TimerSetCommand;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/TimerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;Ly31;Ld02;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/TimerSetCommand;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/TimerElement;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "Ly31;",
            "Ld02;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$timerCommand:Lcom/adapty/ui/internal/store/TimerSetCommand;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$timerMillis$delegate:Ly31;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$tickIntervalMs$delegate:Ld02;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$timerCommand:Lcom/adapty/ui/internal/store/TimerSetCommand;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$timerMillis$delegate:Ly31;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$tickIntervalMs$delegate:Ld02;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;-><init>(Lcom/adapty/ui/internal/store/TimerSetCommand;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/TimerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;Ly31;Ld02;LyF;)V

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->label:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-wide v4, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->J$0:J

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$timerCommand:Lcom/adapty/ui/internal/store/TimerSetCommand;

    if-nez p1, :cond_2

    return-object v2

    :cond_2
    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/TimerSetCommand;->getEndAtSeconds()J

    move-result-wide v4

    const-wide/16 v6, 0x3e8

    mul-long/2addr v4, v6

    :cond_3
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sub-long v6, v4, v6

    const-wide/16 v8, 0x0

    cmp-long p1, v6, v8

    if-gez p1, :cond_4

    move-wide v6, v8

    :cond_4
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$timerMillis$delegate:Ly31;

    invoke-static {p1, v6, v7}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->access$invoke$lambda$6(Ly31;J)V

    cmp-long p1, v6, v8

    if-eqz p1, :cond_5

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$tickIntervalMs$delegate:Ld02;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->access$invoke$lambda$3(Ld02;)J

    move-result-wide v8

    rem-long/2addr v6, v8

    const-wide/16 v8, 0x1

    add-long/2addr v6, v8

    iput-wide v4, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->J$0:J

    iput v3, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->label:I

    invoke-static {v6, v7, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_5
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TimerElement;->getId$adapty_ui_release()Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TimerElement;->getActions$adapty_ui_release()Ljava/util/List;

    move-result-object v3

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v0, v1, v3, v4}, Lcom/adapty/ui/internal/store/Message$TimerCompleted;-><init>(Ljava/lang/String;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v2
.end method
