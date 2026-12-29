.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$backActionToMessage$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->backActionToMessage(Lcom/adapty/ui/internal/ui/element/Action;Ljava/lang/String;)Lcom/adapty/ui/internal/store/Message;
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
        "\u0000\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "",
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
.field final synthetic $action:Lcom/adapty/ui/internal/ui/element/Action;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/Action;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$backActionToMessage$1;->$action:Lcom/adapty/ui/internal/ui/element/Action;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$backActionToMessage$1;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$backActionToMessage$1;->$action:Lcom/adapty/ui/internal/ui/element/Action;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/Action;->getFunc$adapty_ui_release()Ljava/lang/String;

    move-result-object v0

    const-string v1, "UI v4.0.2: Unknown on_system_back func: "

    const-string v2, ", falling back to closeAll"

    .line 3
    invoke-static {v1, v0, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
