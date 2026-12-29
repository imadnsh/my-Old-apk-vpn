.class final Lcom/adapty/internal/crossplatform/ui/Dependencies$init$2;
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
        "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;",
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


# static fields
.field public static final INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies$init$2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$2;

    invoke-direct {v0}, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$2;-><init>()V

    sput-object v0, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$2;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies$init$2;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;
    .locals 3

    .line 2
    new-instance v0, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    sget-object v1, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    .line 3
    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/Dependencies;->getMap$crossplatform_release()Ljava/util/HashMap;

    move-result-object v1

    const-class v2, Lcom/adapty/internal/crossplatform/SerializationHelper;

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v1, Ljava/util/Map;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/DIObject;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/DIObject;->provide()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/crossplatform/SerializationHelper;

    .line 4
    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;-><init>(Lcom/adapty/internal/crossplatform/SerializationHelper;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/ui/Dependencies$init$2;->invoke()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;

    move-result-object v0

    return-object v0
.end method
