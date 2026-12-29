.class final Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->invoke(LXB;I)V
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
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/GridItem;Lkotlin/jvm/functions/Function1;LbA;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/GridItem;",
            "Lkotlin/jvm/functions/Function1;",
            "LbA;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/GridItem;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;->$this_toComposableInColumn:LbA;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 4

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/GridItem;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/GridItem;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;->$this_toComposableInColumn:LbA;

    invoke-direct {v1, v2, v3, v0}, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;LbA;Lkotlin/jvm/functions/Function1;)V

    const v2, -0xee8af8

    invoke-static {p1, v2, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v1

    const/16 v2, 0x180

    invoke-static {p2, v0, v1, p1, v2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method
