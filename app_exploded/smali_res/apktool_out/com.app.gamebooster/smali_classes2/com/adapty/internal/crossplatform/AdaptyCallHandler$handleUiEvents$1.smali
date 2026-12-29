.class final Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleUiEvents$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleUiEvents()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;",
        "event",
        "LTi2;",
        "invoke",
        "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleUiEvents$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleUiEvents$1;->invoke(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V
    .locals 6

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleUiEvents$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->getOnNewEvent()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleUiEvents$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 4
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/internal/crossplatform/EventCallback;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v4

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;->getData()Ljava/util/Map;

    move-result-object v5

    invoke-virtual {v4, v5}, Lcom/adapty/internal/crossplatform/SerializationHelper;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "serializationHelper.toJson(event.data)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2, v3, v4}, Lcom/adapty/internal/crossplatform/EventCallback;->invoke(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void
.end method
