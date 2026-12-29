.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1;->invoke(LXB;I)V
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

.field final synthetic $contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

.field final synthetic $density:LcR;

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $measuredContentHeightPx:I

.field final synthetic $measuredContentHeightPxState:Lr31;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/ContentWrapper;Lkotlin/jvm/functions/Function1;Lr31;ILcR;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/ContentWrapper;",
            "Lkotlin/jvm/functions/Function1;",
            "Lr31;",
            "I",
            "LcR;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$measuredContentHeightPxState:Lr31;

    iput p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$measuredContentHeightPx:I

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$density:LcR;

    iput p6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$$dirty:I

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 5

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 6
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$measuredContentHeightPxState:Lr31;

    .line 7
    check-cast p1, LfC;

    invoke-virtual {p1, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    .line 8
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_2

    .line 9
    sget-object v2, LWB;->a:LZ81;

    if-ne v3, v2, :cond_3

    .line 10
    :cond_2
    new-instance v3, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1$1$1;

    invoke-direct {v3, v1}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1$1$1;-><init>(Lr31;)V

    .line 11
    invoke-virtual {p1, v3}, LfC;->j0(Ljava/lang/Object;)V

    .line 12
    :cond_3
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 13
    sget-object v1, Le11;->a:Le11;

    invoke-static {v1, v3}, LFB1;->o0(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    .line 14
    iget v3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$measuredContentHeightPx:I

    if-lez v3, :cond_4

    .line 15
    iget-object v4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$density:LcR;

    invoke-interface {v4, v3}, LcR;->X(I)F

    move-result v3

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v1

    goto :goto_1

    :cond_4
    const/4 v3, 0x0

    .line 16
    invoke-static {v1, v3}, Lsh0;->n(Lh11;F)Lh11;

    move-result-object v1

    .line 17
    :goto_1
    invoke-interface {v2, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    .line 18
    iget-object v2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/utils/ContentWrapper;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v1, v2, p1, v3}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v1

    iget v2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderFlatLayoutScreen$3$1$1$1;->$$dirty:I

    and-int/lit8 v2, v2, 0x70

    .line 19
    invoke-static {p2, v0, v1, p1, v2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    return-void
.end method
