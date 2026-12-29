.class final Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->invoke(LXB;I)V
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

.field final synthetic $hasFlexibleChild:Z

.field final synthetic $item:Lcom/adapty/ui/internal/ui/element/UIElement;

.field final synthetic $this_Row:LkK1;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/UIElement;LkK1;Lkotlin/jvm/functions/Function1;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            "LkK1;",
            "Lkotlin/jvm/functions/Function1;",
            "IZ)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/UIElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$this_Row:LkK1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$$changed:I

    iput-boolean p5, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$hasFlexibleChild:Z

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 6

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/UIElement;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$this_Row:LkK1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v2, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$$changed:I

    iget-boolean v3, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;->$hasFlexibleChild:Z

    .line 5
    sget-object v4, Le11;->a:Le11;

    const/4 v5, 0x6

    invoke-static {v4, p2, p1, v5}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v4

    if-eqz v3, :cond_2

    .line 6
    invoke-static {p2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->isVerticallyFlexible(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/high16 v3, 0x3f800000    # 1.0f

    .line 7
    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v4

    :cond_2
    and-int/lit8 v2, v2, 0xe

    .line 8
    invoke-static {v0, p2, v4, p1, v2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->fillModifierWithScopedParams(LkK1;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;LXB;I)Lh11;

    move-result-object v2

    .line 9
    invoke-interface {p2, v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/UIElement;->toComposableInRow(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object v0

    const/4 v1, 0x0

    .line 10
    invoke-static {p2, v0, p1, v1}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method
