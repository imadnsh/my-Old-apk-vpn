.class final Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;->invoke(Ljq;LXB;I)V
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
.field final synthetic $$changed:I

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $heightBounded:Z

.field final synthetic $item:Lcom/adapty/ui/internal/ui/element/GridItem;

.field final synthetic $this_Column:LbA;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/GridItem;ZLbA;ILkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/GridItem;",
            "Z",
            "LbA;",
            "I",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    iput-boolean p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$heightBounded:Z

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$this_Column:LbA;

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$$changed:I

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 8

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    const/4 v0, 0x6

    sget-object v1, Le11;->a:Le11;

    invoke-static {v1, p2, p1, v0}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object p2

    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p2

    .line 6
    check-cast p1, LfC;

    const v0, 0x69678449

    invoke-virtual {p1, v0}, LfC;->Z(I)V

    .line 7
    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$heightBounded:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 8
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$this_Column:LbA;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    iget v3, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$$changed:I

    and-int/lit8 v3, v3, 0xe

    invoke-static {v0, v2, p2, p1, v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->fillModifierWithScopedParams(LbA;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;LXB;I)Lh11;

    move-result-object p2

    goto :goto_1

    .line 9
    :cond_2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/GridItem;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v0

    if-eqz v0, :cond_3

    int-to-float v0, v1

    .line 10
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object p2

    .line 11
    :cond_3
    :goto_1
    invoke-virtual {p1, v1}, LfC;->p(Z)V

    .line 12
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/GridItem;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object v0

    .line 13
    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/GridItem;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 14
    invoke-static {v1, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    .line 15
    iget-wide v4, p1, LfC;->T:J

    .line 16
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 17
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v5

    .line 18
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 19
    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    sget-object v6, LTB;->b:LQC;

    .line 21
    invoke-virtual {p1}, LfC;->c0()V

    .line 22
    iget-boolean v7, p1, LfC;->S:Z

    if-eqz v7, :cond_4

    .line 23
    invoke-virtual {p1, v6}, LfC;->k(Lte0;)V

    goto :goto_2

    .line 24
    :cond_4
    invoke-virtual {p1}, LfC;->m0()V

    .line 25
    :goto_2
    sget-object v6, LTB;->f:LAb;

    .line 26
    invoke-static {p1, v0, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 27
    sget-object v0, LTB;->e:LAb;

    .line 28
    invoke-static {p1, v5, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 29
    sget-object v0, LTB;->g:LAb;

    .line 30
    iget-boolean v5, p1, LfC;->S:Z

    if-nez v5, :cond_5

    .line 31
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6

    .line 32
    :cond_5
    invoke-static {v4, p1, v4, v0}, LLz;->s(ILfC;ILAb;)V

    .line 33
    :cond_6
    sget-object v0, LTB;->d:LAb;

    .line 34
    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 35
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p2

    invoke-static {p2, v3, p1, v1}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    const/4 p2, 0x1

    .line 36
    invoke-virtual {p1, p2}, LfC;->p(Z)V

    return-void
.end method
