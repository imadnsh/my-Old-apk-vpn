.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LIe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/PagerElement;->renderHorizontalPager-X35cekY(FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LIe0;"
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

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $pageHeight:LGV;

.field final synthetic $pageWidth:F

.field final synthetic $pages:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LGV;FLjava/util/List;Lkotlin/jvm/functions/Function1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LGV;",
            "F",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;",
            "Lkotlin/jvm/functions/Function1;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$pageHeight:LGV;

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$pageWidth:F

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$pages:Ljava/util/List;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$$dirty:I

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LLk1;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, LXB;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->invoke(LLk1;ILXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LLk1;ILXB;I)V
    .locals 8

    const-string p4, "$this$HorizontalPager"

    invoke-static {p1, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$pageHeight:LGV;

    sget-object p4, Le11;->a:Le11;

    if-eqz p1, :cond_0

    iget p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$pageWidth:F

    invoke-static {p4, p1}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object p1

    iget-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$pageHeight:LGV;

    .line 3
    iget p4, p4, LGV;->a:F

    .line 4
    invoke-static {p1, p4}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_0
    iget p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$pageWidth:F

    invoke-static {p4, p1}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object p1

    .line 6
    :goto_0
    sget-object p4, LyV0;->f:LDn;

    .line 7
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$pages:Ljava/util/List;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;->$$dirty:I

    const/4 v3, 0x0

    .line 8
    invoke-static {v3, p4}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p4

    .line 9
    invoke-static {p3}, Lrh0;->y(LXB;)I

    move-result v3

    .line 10
    move-object v4, p3

    check-cast v4, LfC;

    .line 11
    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v5

    .line 12
    invoke-static {p3, p1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p1

    .line 13
    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v6, LTB;->b:LQC;

    .line 15
    invoke-virtual {v4}, LfC;->c0()V

    .line 16
    iget-boolean v7, v4, LfC;->S:Z

    if-eqz v7, :cond_1

    .line 17
    invoke-virtual {v4, v6}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 18
    :cond_1
    invoke-virtual {v4}, LfC;->m0()V

    .line 19
    :goto_1
    sget-object v6, LTB;->f:LAb;

    .line 20
    invoke-static {p3, p4, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 21
    sget-object p4, LTB;->e:LAb;

    .line 22
    invoke-static {p3, v5, p4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 23
    sget-object p4, LTB;->g:LAb;

    .line 24
    iget-boolean v5, v4, LfC;->S:Z

    if-nez v5, :cond_2

    .line 25
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    .line 26
    :cond_2
    invoke-static {v3, v4, v3, p4}, LLz;->s(ILfC;ILAb;)V

    .line 27
    :cond_3
    sget-object p4, LTB;->d:LAb;

    .line 28
    invoke-static {p3, p1, p4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 29
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/UIElement;

    shr-int/lit8 p2, v2, 0x9

    and-int/lit8 p2, p2, 0x70

    invoke-static {p1, v1, p3, p2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    const/4 p1, 0x1

    .line 30
    invoke-virtual {v4, p1}, LfC;->p(Z)V

    return-void
.end method
