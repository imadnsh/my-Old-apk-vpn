.class final Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$4;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyUI;->contributeDepsOnAdaptyReady(Landroid/content/Context;)V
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
        "Lcom/adapty/ui/internal/script/JSStateHandler;",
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
.field final synthetic $gson:LTi0;

.field final synthetic $jsEngine:Lcom/adapty/ui/internal/script/JSStateMachine;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/JSStateMachine;LTi0;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$4;->$jsEngine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$4;->$gson:LTi0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/ui/internal/script/JSStateHandler;
    .locals 3

    .line 2
    new-instance v0, Lcom/adapty/ui/internal/script/JSStateHandler;

    iget-object v1, p0, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$4;->$jsEngine:Lcom/adapty/ui/internal/script/JSStateMachine;

    iget-object v2, p0, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$4;->$gson:LTi0;

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/script/JSStateHandler;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LTi0;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$4;->invoke()Lcom/adapty/ui/internal/script/JSStateHandler;

    move-result-object v0

    return-object v0
.end method
