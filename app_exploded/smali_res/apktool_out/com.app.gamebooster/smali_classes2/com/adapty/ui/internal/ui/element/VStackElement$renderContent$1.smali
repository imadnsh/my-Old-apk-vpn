.class final Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VStackElement;->renderContent(LbA;Lkotlin/jvm/functions/Function1;ZLXB;I)V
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

.field final synthetic $this_renderContent:LbA;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/VStackElement;Lkotlin/jvm/functions/Function1;ILbA;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/VStackElement;",
            "Lkotlin/jvm/functions/Function1;",
            "I",
            "LbA;",
            "Z)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->$$dirty:I

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->$this_renderContent:LbA;

    iput-boolean p5, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->$heightBounded:Z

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->invoke(LXB;I)V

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/VStackElement;->getContent()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v6, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->$$dirty:I

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->$this_renderContent:LbA;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    iget-boolean v5, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;->$heightBounded:Z

    .line 5
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lcom/adapty/ui/internal/ui/element/UIElement;

    .line 6
    new-instance v0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;

    invoke-direct/range {v0 .. v6}, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/UIElement;LbA;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/VStackElement;ZI)V

    const v7, 0x54c9f549

    invoke-static {p1, v7, v0}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    and-int/lit8 v7, v6, 0x70

    or-int/lit16 v7, v7, 0x180

    invoke-static {v1, v3, v0, p1, v7}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_1

    :cond_2
    return-void
.end method
