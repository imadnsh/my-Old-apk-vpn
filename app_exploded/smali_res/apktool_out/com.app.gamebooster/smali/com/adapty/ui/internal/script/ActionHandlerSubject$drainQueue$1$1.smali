.class final Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/script/ActionHandlerSubject;->drainQueue(Lcom/adapty/ui/internal/script/ActionHandler;)V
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
.field final synthetic $action:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $handler:Lcom/adapty/ui/internal/script/ActionHandler;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/script/ActionHandler;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/script/ActionHandler;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$1;->$action:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$1;->$handler:Lcom/adapty/ui/internal/script/ActionHandler;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$1;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$1;->$action:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lcom/adapty/ui/internal/script/ActionHandlerSubject$drainQueue$1$1;->$handler:Lcom/adapty/ui/internal/script/ActionHandler;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
