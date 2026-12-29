.class final Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->invoke(LXB;I)V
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $item:Lcom/adapty/ui/internal/ui/element/GridItem;

.field final synthetic $this_Row:LkK1;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/GridItem;LkK1;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/GridItem;",
            "LkK1;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$this_Row:LkK1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->invoke(LXB;I)V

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/GridItem;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object p2

    invoke-static {p2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    const/4 v1, 0x6

    sget-object v2, Le11;->a:Le11;

    invoke-static {v2, v0, p1, v1}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->explicitlyFillsRowHeight(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/high16 v1, 0x3f800000    # 1.0f

    .line 7
    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v1

    goto :goto_1

    .line 8
    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$this_Row:LkK1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/GridItem;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeVerticalAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Ln7;

    move-result-object v2

    invoke-interface {v1, v2}, LkK1;->b(Ln7;)Lh11;

    move-result-object v1

    .line 9
    :goto_1
    invoke-interface {v0, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/4 v3, 0x0

    .line 11
    invoke-static {v3, p2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p2

    .line 12
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v4

    .line 13
    move-object v5, p1

    check-cast v5, LfC;

    .line 14
    invoke-virtual {v5}, LfC;->l()Lsn1;

    move-result-object v6

    .line 15
    invoke-static {p1, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    .line 16
    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    sget-object v7, LTB;->b:LQC;

    .line 18
    invoke-virtual {v5}, LfC;->c0()V

    .line 19
    iget-boolean v8, v5, LfC;->S:Z

    if-eqz v8, :cond_3

    .line 20
    invoke-virtual {v5, v7}, LfC;->k(Lte0;)V

    goto :goto_2

    .line 21
    :cond_3
    invoke-virtual {v5}, LfC;->m0()V

    .line 22
    :goto_2
    sget-object v7, LTB;->f:LAb;

    .line 23
    invoke-static {p1, p2, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 24
    sget-object p2, LTB;->e:LAb;

    .line 25
    invoke-static {p1, v6, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 26
    sget-object p2, LTB;->g:LAb;

    .line 27
    iget-boolean v6, v5, LfC;->S:Z

    if-nez v6, :cond_4

    .line 28
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_5

    .line 29
    :cond_4
    invoke-static {v4, v5, v4, p2}, LLz;->s(ILfC;ILAb;)V

    .line 30
    :cond_5
    sget-object p2, LTB;->d:LAb;

    .line 31
    invoke-static {p1, v0, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 32
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p2

    invoke-static {p2, v2, p1, v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    const/4 p1, 0x1

    .line 33
    invoke-virtual {v5, p1}, LfC;->p(Z)V

    return-void
.end method
