.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/PagerElement;->renderHorizontalPagerIndicator(LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V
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

.field final synthetic $$default:I

.field final synthetic $data:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

.field final synthetic $modifier:Lh11;

.field final synthetic $pagerState:LXk1;

.field final synthetic $tmp0_rcvr:Lcom/adapty/ui/internal/ui/element/PagerElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;II)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$tmp0_rcvr:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$pagerState:LXk1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$data:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$modifier:Lh11;

    iput p5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$$changed:I

    iput p6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$$default:I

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$tmp0_rcvr:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$pagerState:LXk1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$data:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$modifier:Lh11;

    iget p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result v5

    iget v6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;->$$default:I

    move-object v4, p1

    invoke-static/range {v0 .. v6}, Lcom/adapty/ui/internal/ui/element/PagerElement;->access$renderHorizontalPagerIndicator(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V

    return-void
.end method
