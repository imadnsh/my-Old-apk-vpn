.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/PagerElement;->renderPagerInternal(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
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

.field final synthetic $modifier:Lh11;

.field final synthetic $pagerState:LXk1;

.field final synthetic $pages:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/PagerElement;",
            "LXk1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$pagerState:LXk1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$modifier:Lh11;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$pages:Ljava/util/List;

    iput p6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$$dirty:I

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljq;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->invoke(Ljq;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljq;LXB;I)V
    .locals 11

    const-string v0, "$this$BoxWithConstraints"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0xe

    if-nez v0, :cond_1

    move-object v0, p2

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr p3, v0

    :cond_1
    and-int/lit8 p3, p3, 0x5b

    const/16 v0, 0x12

    if-ne p3, v0, :cond_3

    .line 2
    move-object p3, p2

    check-cast p3, LfC;

    invoke-virtual {p3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    .line 3
    :cond_2
    invoke-virtual {p3}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    .line 5
    check-cast p1, Lkq;

    invoke-virtual {p1}, Lkq;->b()F

    move-result v2

    .line 6
    invoke-virtual {p1}, Lkq;->a()F

    move-result v3

    .line 7
    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$pagerState:LXk1;

    .line 8
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getInteractionBehavior$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    move-result-object v5

    .line 9
    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 10
    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$modifier:Lh11;

    .line 11
    iget-object v8, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$pages:Ljava/util/List;

    iget p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;->$$dirty:I

    shl-int/lit8 p3, p1, 0xc

    const v0, 0xe000

    and-int/2addr p3, v0

    const/high16 v0, 0x200000

    or-int/2addr p3, v0

    const/high16 v0, 0x70000

    shl-int/lit8 v9, p1, 0xc

    and-int/2addr v0, v9

    or-int/2addr p3, v0

    shl-int/lit8 p1, p1, 0xf

    const/high16 v0, 0x1c00000

    and-int/2addr p1, v0

    or-int v10, p3, p1

    move-object v9, p2

    .line 12
    invoke-static/range {v1 .. v10}, Lcom/adapty/ui/internal/ui/element/PagerElement;->access$renderHorizontalPager-X35cekY(Lcom/adapty/ui/internal/ui/element/PagerElement;FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;LXB;I)V

    return-void
.end method
