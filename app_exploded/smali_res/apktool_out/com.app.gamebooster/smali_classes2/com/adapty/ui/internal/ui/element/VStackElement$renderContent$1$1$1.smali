.class final Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->invoke(LXB;I)V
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

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $heightBounded:Z

.field final synthetic $item:Lcom/adapty/ui/internal/ui/element/UIElement;

.field final synthetic $this_renderContent:LbA;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/UIElement;LbA;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/VStackElement;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            "LbA;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/VStackElement;",
            "ZI)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/UIElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$this_renderContent:LbA;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    iput-boolean p5, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$heightBounded:Z

    iput p6, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$$dirty:I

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->invoke(LXB;I)V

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
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$item:Lcom/adapty/ui/internal/ui/element/UIElement;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$this_renderContent:LbA;

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    iget-boolean v5, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$heightBounded:Z

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;->$$dirty:I

    .line 5
    sget-object v4, Le11;->a:Le11;

    const/4 v6, 0x6

    invoke-static {v4, v3, p1, v6}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object v4

    and-int/lit8 v6, v0, 0xe

    shl-int/lit8 v0, v0, 0x3

    and-int/lit16 v7, v0, 0x1c00

    or-int/2addr v6, v7

    const v7, 0xe000

    and-int/2addr v0, v7

    or-int v7, v6, v0

    move-object v6, p1

    .line 6
    invoke-static/range {v1 .. v7}, Lcom/adapty/ui/internal/ui/element/VStackElement;->access$fillModifierForFlexibleColumn(Lcom/adapty/ui/internal/ui/element/VStackElement;LbA;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;ZLXB;I)Lh11;

    move-result-object p1

    .line 7
    invoke-interface {v3, v2, p2, p1}, Lcom/adapty/ui/internal/ui/element/UIElement;->toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    const/4 p2, 0x0

    .line 8
    invoke-static {v3, p1, v6, p2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method
