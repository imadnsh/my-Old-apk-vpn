.class final Lcom/adapty/internal/crossplatform/ui/Dependencies$init$5;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/ui/Dependencies;->init$crossplatform_release(Landroid/content/Context;Ljava/util/Map;Lcom/adapty/internal/crossplatform/FileLocationTransformer;Z)V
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
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "Lcom/adapty/internal/crossplatform/AdaptyCallHandler;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $appContext:Landroid/content/Context;

.field final synthetic $onNewEvent:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/EventCallback<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/Map;Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/EventCallback<",
            "Ljava/lang/String;",
            ">;>;",
            "Lcom/adapty/internal/crossplatform/FileLocationTransformer;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$5;->$appContext:Landroid/content/Context;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$5;->$onNewEvent:Ljava/util/Map;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$5;->$transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/crossplatform/AdaptyCallHandler;
    .locals 8

    .line 2
    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    .line 3
    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$5;->$appContext:Landroid/content/Context;

    .line 4
    sget-object v2, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    .line 5
    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/Dependencies;->getMap$crossplatform_release()Ljava/util/HashMap;

    move-result-object v3

    const-class v4, Lcom/adapty/internal/crossplatform/SerializationHelper;

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v3, Ljava/util/Map;

    const/4 v4, 0x0

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v5, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>"

    invoke-static {v3, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Lcom/adapty/internal/crossplatform/ui/DIObject;

    invoke-virtual {v3}, Lcom/adapty/internal/crossplatform/ui/DIObject;->provide()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/crossplatform/SerializationHelper;

    .line 6
    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/Dependencies;->getMap$crossplatform_release()Ljava/util/HashMap;

    move-result-object v6

    const-class v7, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v6, Ljava/util/Map;

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lcom/adapty/internal/crossplatform/ui/DIObject;

    invoke-virtual {v6}, Lcom/adapty/internal/crossplatform/ui/DIObject;->provide()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    .line 7
    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/Dependencies;->getMap$crossplatform_release()Ljava/util/HashMap;

    move-result-object v2

    const-class v7, Lcom/adapty/internal/crossplatform/UrlHandler;

    invoke-virtual {v2, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, Ljava/util/Map;

    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lcom/adapty/internal/crossplatform/ui/DIObject;

    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/DIObject;->provide()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Lcom/adapty/internal/crossplatform/UrlHandler;

    .line 8
    iget-object v5, p0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$5;->$onNewEvent:Ljava/util/Map;

    move-object v2, v3

    move-object v3, v6

    .line 9
    iget-object v6, p0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$5;->$transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    .line 10
    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;-><init>(Landroid/content/Context;Lcom/adapty/internal/crossplatform/SerializationHelper;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/UrlHandler;Ljava/util/Map;Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$5;->invoke()Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    move-result-object v0

    return-object v0
.end method
