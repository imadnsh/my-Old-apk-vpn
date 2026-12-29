.class final Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/FlowViewModelKt;->buildEffectHandlers(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)Ljava/util/List;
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
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "Landroid/app/Activity;",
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
.field final synthetic $vm:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$1;->$vm:Lcom/adapty/ui/internal/ui/FlowViewModel;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Landroid/app/Activity;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$1;->$vm:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getActivityProvider()Lte0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$1;->invoke()Landroid/app/Activity;

    move-result-object v0

    return-object v0
.end method
