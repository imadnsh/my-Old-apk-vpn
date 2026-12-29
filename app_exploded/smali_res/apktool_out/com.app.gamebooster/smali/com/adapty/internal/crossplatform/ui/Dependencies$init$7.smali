.class final Lcom/adapty/internal/crossplatform/ui/Dependencies$init$7;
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
        "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;",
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
.field final synthetic $isPresentationEmbedded:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$7;->$isPresentationEmbedded:Z

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;
    .locals 6

    .line 2
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    .line 3
    sget-object v1, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    .line 4
    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/Dependencies;->getMap$crossplatform_release()Ljava/util/HashMap;

    move-result-object v2

    const-class v3, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, Ljava/util/Map;

    const/4 v3, 0x0

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v4, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>"

    invoke-static {v2, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lcom/adapty/internal/crossplatform/ui/DIObject;

    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/DIObject;->provide()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    .line 5
    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/Dependencies;->getMap$crossplatform_release()Ljava/util/HashMap;

    move-result-object v1

    const-class v5, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/DIObject;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/DIObject;->provide()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    .line 6
    iget-boolean v3, p0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$7;->$isPresentationEmbedded:Z

    .line 7
    invoke-direct {v0, v2, v1, v3}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;-><init>(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Z)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$7;->invoke()Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    move-result-object v0

    return-object v0
.end method
