.class final synthetic Lcom/adapty/ui/internal/ui/FlowViewModel$handleEffect$1$1;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/FlowViewModel;->handleEffect(Lcom/adapty/ui/internal/store/Effect;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbf0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-string v6, "dispatch(Lcom/adapty/ui/internal/store/Message;)V"

    const/4 v2, 0x0

    const/4 v1, 0x1

    const-class v3, Lcom/adapty/ui/internal/ui/FlowViewModel;

    const-string v5, "dispatch"

    move-object v0, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v6}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/store/Message;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/FlowViewModel$handleEffect$1$1;->invoke(Lcom/adapty/ui/internal/store/Message;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Lcom/adapty/ui/internal/store/Message;)V
    .locals 1

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->dispatch(Lcom/adapty/ui/internal/store/Message;)V

    return-void
.end method
