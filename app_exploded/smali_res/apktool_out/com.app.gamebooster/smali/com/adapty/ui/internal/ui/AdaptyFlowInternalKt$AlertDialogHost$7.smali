.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->AlertDialogHost(Lcom/adapty/ui/internal/store/AlertDialogState;Lkotlin/jvm/functions/Function1;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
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


# instance fields
.field final synthetic $$dirty:I

.field final synthetic $alert:Lcom/adapty/ui/internal/store/AlertDialogState;

.field final synthetic $nonCancelActions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $onResolved:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/AlertDialogState;Lkotlin/jvm/functions/Function1;ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/AlertDialogState;",
            "Lkotlin/jvm/functions/Function1;",
            "I",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->$alert:Lcom/adapty/ui/internal/store/AlertDialogState;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->$onResolved:Lkotlin/jvm/functions/Function1;

    iput p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->$$dirty:I

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->$nonCancelActions:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 11

    and-int/lit8 p2, p2, 0xb

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    .line 2
    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->$alert:Lcom/adapty/ui/internal/store/AlertDialogState;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/store/AlertDialogState;->getActions()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p2

    const/4 v0, 0x0

    if-eqz p2, :cond_4

    move-object v8, p1

    check-cast v8, LfC;

    const p1, 0x77693ca9

    invoke-virtual {v8, p1}, LfC;->Z(I)V

    .line 5
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->$onResolved:Lkotlin/jvm/functions/Function1;

    .line 6
    invoke-virtual {v8, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p2

    .line 7
    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez p2, :cond_2

    .line 8
    sget-object p2, LWB;->a:LZ81;

    if-ne v1, p2, :cond_3

    .line 9
    :cond_2
    new-instance v1, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7$1$1;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7$1$1;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 10
    invoke-virtual {v8, v1}, LfC;->j0(Ljava/lang/Object;)V

    .line 11
    :cond_3
    check-cast v1, Lte0;

    sget-object p1, Lcom/adapty/ui/internal/ui/ComposableSingletons$AdaptyFlowInternalKt;->INSTANCE:Lcom/adapty/ui/internal/ui/ComposableSingletons$AdaptyFlowInternalKt;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/ComposableSingletons$AdaptyFlowInternalKt;->getLambda-1$adapty_ui_release()LHe0;

    move-result-object v7

    const/high16 v9, 0x30000000

    const/16 v10, 0x1fe

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    .line 12
    invoke-static/range {v1 .. v10}, LU51;->f(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;LXB;II)V

    .line 13
    invoke-virtual {v8, v0}, LfC;->p(Z)V

    return-void

    .line 14
    :cond_4
    check-cast p1, LfC;

    const p2, 0x77693d62

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 15
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->$nonCancelActions:Ljava/util/List;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->$onResolved:Lkotlin/jvm/functions/Function1;

    iget v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AlertDialogHost$7;->$$dirty:I

    .line 16
    sget-object v3, LLh;->a:LV81;

    .line 17
    sget-object v4, LyV0;->k:LCn;

    .line 18
    invoke-static {v3, v4, p1, v0}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v3

    .line 19
    iget-wide v4, p1, LfC;->T:J

    .line 20
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 21
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v5

    .line 22
    sget-object v6, Le11;->a:Le11;

    invoke-static {p1, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    .line 23
    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    sget-object v7, LTB;->b:LQC;

    .line 25
    invoke-virtual {p1}, LfC;->c0()V

    .line 26
    iget-boolean v8, p1, LfC;->S:Z

    if-eqz v8, :cond_5

    .line 27
    invoke-virtual {p1, v7}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 28
    :cond_5
    invoke-virtual {p1}, LfC;->m0()V

    .line 29
    :goto_1
    sget-object v7, LTB;->f:LAb;

    .line 30
    invoke-static {p1, v3, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 31
    sget-object v3, LTB;->e:LAb;

    .line 32
    invoke-static {p1, v5, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 33
    sget-object v3, LTB;->g:LAb;

    .line 34
    iget-boolean v5, p1, LfC;->S:Z

    if-nez v5, :cond_6

    .line 35
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    .line 36
    :cond_6
    invoke-static {v4, p1, v4, v3}, LLz;->s(ILfC;ILAb;)V

    .line 37
    :cond_7
    sget-object v3, LTB;->d:LAb;

    .line 38
    invoke-static {p1, v6, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 39
    check-cast p2, Ljava/lang/Iterable;

    .line 40
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;

    and-int/lit8 v4, v2, 0x70

    .line 41
    invoke-static {v3, v1, p1, v4}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->access$AlertActionButton(Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;Lkotlin/jvm/functions/Function1;LXB;I)V

    goto :goto_2

    :cond_8
    const/4 p2, 0x1

    .line 42
    invoke-virtual {p1, p2}, LfC;->p(Z)V

    .line 43
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-void
.end method
