.class final Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;->invoke(LXB;I)V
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

.field final synthetic $this_toComposableInColumn:LbA;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/GridItem;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/GridItem;LbA;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/GridItem;",
            "LbA;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/GridItem;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;->$this_toComposableInColumn:LbA;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;->invoke(LXB;I)V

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/GridItem;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;->$this_toComposableInColumn:LbA;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 5
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v3

    .line 6
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    const/4 v4, 0x6

    sget-object v5, Le11;->a:Le11;

    invoke-static {v5, v2, p1, v4}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v2

    const/4 v4, 0x0

    .line 7
    invoke-static {v0, v3, v2, p1, v4}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->fillModifierWithScopedParams(LbA;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;LXB;I)Lh11;

    move-result-object v2

    .line 8
    invoke-interface {p2, v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/UIElement;->toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object v0

    .line 9
    invoke-static {p2, v0, p1, v4}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method
