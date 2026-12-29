.class final Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.data.cloud.AnalyticsEventRecorder$trackEvent$1$1"
    f = "AnalyticsEventRecorder.kt"
    l = {
        0x2d,
        0x2e,
        0x30
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LA90;",
        "LTi2;",
        "<anonymous>",
        "(LA90;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $eventName:Ljava/lang/String;

.field final synthetic $onEventRegistered:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field

.field final synthetic $subMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->this$0:Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$eventName:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$subMap:Ljava/util/Map;

    iput-object p4, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$onEventRegistered:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->this$0:Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;

    iget-object v2, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$eventName:Ljava/lang/String;

    iget-object v3, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$subMap:Ljava/util/Map;

    iget-object v4, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$onEventRegistered:Lkotlin/jvm/functions/Function2;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;-><init>(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(LA90;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA90;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->invoke(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->label:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v6, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$0:Ljava/lang/Object;

    check-cast v1, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$1:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/internal/data/models/AnalyticsEvent;

    iget-object v6, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$0:Ljava/lang/Object;

    check-cast v6, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v6

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$0:Ljava/lang/Object;

    check-cast p1, LA90;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->this$0:Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;

    invoke-static {v1}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->access$getCacheRepository$p(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;)Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheRepository;->getNetConfig()Lcom/adapty/internal/data/models/NetConfig;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/NetConfig;->getEventsExcludedFromRecording()Ljava/util/List;

    move-result-object v1

    iget-object v7, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$eventName:Ljava/lang/String;

    invoke-interface {v1, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->this$0:Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;

    iget-object v7, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$eventName:Ljava/lang/String;

    iget-object v8, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$subMap:Ljava/util/Map;

    invoke-static {v1, v7, v8}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->access$createEvent(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/internal/data/models/AnalyticsEvent;

    move-result-object v1

    iget-object v7, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->this$0:Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$0:Ljava/lang/Object;

    iput-object v1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$1:Ljava/lang/Object;

    iput v6, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->label:I

    invoke-static {v7, v1, p0}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->access$retainEvent(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;Lcom/adapty/internal/data/models/AnalyticsEvent;LyF;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_0
    iget-object v6, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->$onEventRegistered:Lkotlin/jvm/functions/Function2;

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$0:Ljava/lang/Object;

    iput-object v3, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$1:Ljava/lang/Object;

    iput v5, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->label:I

    invoke-interface {v6, v1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_5

    goto :goto_2

    :cond_5
    move-object v1, p1

    :goto_1
    move-object p1, v1

    :cond_6
    iput-object v3, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->L$0:Ljava/lang/Object;

    iput v4, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1$1;->label:I

    invoke-interface {p1, v2, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    :goto_2
    return-object v0

    :cond_7
    :goto_3
    return-object v2
.end method
