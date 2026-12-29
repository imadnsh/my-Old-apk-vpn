.class final Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->invoke(LXB;I)V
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
.field final synthetic $contentAlignment:Lp7;

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $escapeContentHeight:Z

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;


# direct methods
.method public constructor <init>(ZLp7;Lcom/adapty/ui/internal/ui/element/BoxElement;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lp7;",
            "Lcom/adapty/ui/internal/ui/element/BoxElement;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->$escapeContentHeight:Z

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->$contentAlignment:Lp7;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 9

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
    iget-boolean p2, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->$escapeContentHeight:Z

    const/4 v0, 0x0

    if-eqz p2, :cond_5

    check-cast p1, LfC;

    const p2, 0x5e341b9c

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 5
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->$contentAlignment:Lp7;

    invoke-static {p2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toVerticalAlignmentOrCenter(Lp7;)Ln7;

    move-result-object p2

    .line 6
    sget-object v1, Le11;->a:Le11;

    const/4 v2, 0x1

    invoke-static {v1, p2, v2}, Landroidx/compose/foundation/layout/b;->r(Lh11;Ln7;Z)Lh11;

    move-result-object p2

    .line 7
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->$contentAlignment:Lp7;

    .line 8
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 9
    invoke-static {v0, v1}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v1

    .line 10
    iget-wide v5, p1, LfC;->T:J

    .line 11
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 12
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v6

    .line 13
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 14
    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    sget-object v7, LTB;->b:LQC;

    .line 16
    invoke-virtual {p1}, LfC;->c0()V

    .line 17
    iget-boolean v8, p1, LfC;->S:Z

    if-eqz v8, :cond_2

    .line 18
    invoke-virtual {p1, v7}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 19
    :cond_2
    invoke-virtual {p1}, LfC;->m0()V

    .line 20
    :goto_1
    sget-object v7, LTB;->f:LAb;

    .line 21
    invoke-static {p1, v1, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 22
    sget-object v1, LTB;->e:LAb;

    .line 23
    invoke-static {p1, v6, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 24
    sget-object v1, LTB;->g:LAb;

    .line 25
    iget-boolean v6, p1, LfC;->S:Z

    if-nez v6, :cond_3

    .line 26
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    .line 27
    :cond_3
    invoke-static {v5, p1, v5, v1}, LLz;->s(ILfC;ILAb;)V

    .line 28
    :cond_4
    sget-object v1, LTB;->d:LAb;

    .line 29
    invoke-static {p1, p2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 30
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p2

    invoke-static {p2, v4, p1, v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    .line 31
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    .line 32
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-void

    .line 33
    :cond_5
    check-cast p1, LfC;

    const p2, 0x5e341d22

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 34
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p2

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    invoke-static {p2, v1, p1, v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    .line 35
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-void
.end method
