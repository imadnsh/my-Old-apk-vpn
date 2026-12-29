.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;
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

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$pagerState:LXk1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$modifier:Lh11;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$pages:Ljava/util/List;

    iput p6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$$dirty:I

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

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->invoke(Ljq;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljq;LXB;I)V
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const-string v2, "$this$BoxWithConstraints"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0xe

    if-nez v2, :cond_1

    move-object/from16 v2, p2

    check-cast v2, LfC;

    invoke-virtual {v2, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int v2, p3, v2

    goto :goto_1

    :cond_1
    move/from16 v2, p3

    :goto_1
    and-int/lit8 v2, v2, 0x5b

    const/16 v3, 0x12

    if-ne v2, v3, :cond_3

    .line 2
    move-object/from16 v2, p2

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    invoke-virtual {v2}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_2
    iget-object v4, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    .line 5
    check-cast v0, Lkq;

    invoke-virtual {v0}, Lkq;->b()F

    move-result v5

    .line 6
    invoke-virtual {v0}, Lkq;->a()F

    move-result v6

    .line 7
    iget-object v7, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$pagerState:LXk1;

    .line 8
    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getInteractionBehavior$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    move-result-object v8

    .line 9
    iget-object v9, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 10
    iget-object v10, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$modifier:Lh11;

    .line 11
    iget-object v11, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$pages:Ljava/util/List;

    iget v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$$dirty:I

    shl-int/lit8 v2, v0, 0xc

    const v3, 0xe000

    and-int/2addr v3, v2

    const/high16 v12, 0x200000

    or-int/2addr v3, v12

    const/high16 v12, 0x70000

    and-int/2addr v2, v12

    or-int/2addr v2, v3

    shl-int/lit8 v0, v0, 0xf

    const/high16 v3, 0x1c00000

    and-int/2addr v0, v3

    or-int v13, v2, v0

    move-object/from16 v12, p2

    .line 12
    invoke-static/range {v4 .. v13}, Lcom/adapty/ui/internal/ui/element/PagerElement;->access$renderHorizontalPager-X35cekY(Lcom/adapty/ui/internal/ui/element/PagerElement;FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;LXB;I)V

    .line 13
    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    :try_start_0
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getPagerIndicator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;->getVAlign()Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    move-result-object v0

    sget-object v2, Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;->CENTER:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->plus(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    .line 14
    :goto_3
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_4

    goto :goto_4

    .line 15
    :cond_4
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5$2$1;

    invoke-direct {v3, v2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5$2$1;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v0, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 v0, 0x0

    .line 16
    :goto_4
    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/Align;

    if-nez v0, :cond_5

    goto :goto_5

    .line 17
    :cond_5
    iget-object v14, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iget-object v15, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$pagerState:LXk1;

    iget v2, v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;->$$dirty:I

    .line 18
    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getPagerIndicator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    move-result-object v16

    .line 19
    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object v0

    .line 20
    sget-object v3, LTA1;->b:LTA1;

    invoke-virtual {v3, v0}, LTA1;->e(Lp7;)Lh11;

    move-result-object v17

    shl-int/lit8 v0, v2, 0x3

    and-int/lit16 v0, v0, 0x1c00

    or-int/lit8 v19, v0, 0x40

    const/16 v20, 0x0

    move-object/from16 v18, p2

    .line 21
    invoke-static/range {v14 .. v20}, Lcom/adapty/ui/internal/ui/element/PagerElement;->access$renderHorizontalPagerIndicator(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V

    :goto_5
    return-void
.end method
