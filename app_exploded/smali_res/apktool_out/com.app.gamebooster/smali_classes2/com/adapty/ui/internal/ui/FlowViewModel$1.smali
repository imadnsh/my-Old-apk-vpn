.class final Lcom/adapty/ui/internal/ui/FlowViewModel$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/FlowViewModel;-><init>(Ljava/lang/String;ZLcom/adapty/ui/internal/text/TextResolver;Lcom/adapty/ui/internal/script/StateHandler;)V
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
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "invoke",
        "()V",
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
.field final synthetic this$0:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/FlowViewModel$1;->this$0:Lcom/adapty/ui/internal/ui/FlowViewModel;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/FlowViewModel$1;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/FlowViewModel$1;->this$0:Lcom/adapty/ui/internal/ui/FlowViewModel;

    sget-object v1, Lcom/adapty/ui/internal/store/Message$FlushPendingNavigation;->INSTANCE:Lcom/adapty/ui/internal/store/Message$FlushPendingNavigation;

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->dispatch(Lcom/adapty/ui/internal/store/Message;)V

    return-void
.end method
