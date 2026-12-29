.class final Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/script/JSActionBridge;->handleRpc(Ljava/lang/String;LHe0;)V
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
        "Lcom/adapty/ui/internal/script/ActionHandler;",
        "it",
        "LTi2;",
        "invoke",
        "(Lcom/adapty/ui/internal/script/ActionHandler;)V",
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
.field final synthetic $actions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $callbackId:Ljava/lang/String;

.field final synthetic $message:Ljava/lang/String;

.field final synthetic $title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;->$title:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;->$message:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;->$actions:Ljava/util/List;

    iput-object p4, p0, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;->$callbackId:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/script/ActionHandler;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;->invoke(Lcom/adapty/ui/internal/script/ActionHandler;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Lcom/adapty/ui/internal/script/ActionHandler;)V
    .locals 4

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;->$title:Ljava/lang/String;

    iget-object v1, p0, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;->$message:Ljava/lang/String;

    iget-object v2, p0, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;->$actions:Ljava/util/List;

    iget-object v3, p0, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;->$callbackId:Ljava/lang/String;

    invoke-interface {p1, v0, v1, v2, v3}, Lcom/adapty/ui/internal/script/ActionHandler;->onShowAlertDialog(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    return-void
.end method
