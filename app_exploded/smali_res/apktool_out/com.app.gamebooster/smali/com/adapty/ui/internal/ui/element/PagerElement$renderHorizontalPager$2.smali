.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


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

.field final synthetic $interactionBehavior:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

.field final synthetic $maxAvailableHeight:F

.field final synthetic $maxAvailableWidth:F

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

.field final synthetic $tmp6_rcvr:Lcom/adapty/ui/internal/ui/element/PagerElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/PagerElement;FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/PagerElement;",
            "FF",
            "LXk1;",
            "Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$tmp6_rcvr:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$maxAvailableWidth:F

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$maxAvailableHeight:F

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$pagerState:LXk1;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$interactionBehavior:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$modifier:Lh11;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$pages:Ljava/util/List;

    iput p9, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$$changed:I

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$tmp6_rcvr:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$maxAvailableWidth:F

    iget v2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$maxAvailableHeight:F

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$pagerState:LXk1;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$interactionBehavior:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$modifier:Lh11;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$pages:Ljava/util/List;

    iget p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result v9

    move-object v8, p1

    invoke-static/range {v0 .. v9}, Lcom/adapty/ui/internal/ui/element/PagerElement;->access$renderHorizontalPager-X35cekY(Lcom/adapty/ui/internal/ui/element/PagerElement;FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;LXB;I)V

    return-void
.end method
