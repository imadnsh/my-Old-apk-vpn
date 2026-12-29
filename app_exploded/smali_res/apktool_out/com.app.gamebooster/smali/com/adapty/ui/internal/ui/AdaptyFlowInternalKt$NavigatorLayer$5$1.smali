.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->NavigatorLayer(Lcom/adapty/ui/internal/ui/VisibleNavigator;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LXB;I)V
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

.field final synthetic $config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

.field final synthetic $contentAnimModifier:Lh11;

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lh11;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lkotlin/jvm/functions/Function1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh11;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            "Lkotlin/jvm/functions/Function1;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$contentAnimModifier:Lh11;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$$dirty:I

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 12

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$contentAnimModifier:Lh11;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$$dirty:I

    .line 5
    sget-object v3, LyV0;->b:LDn;

    const/4 v4, 0x0

    .line 6
    invoke-static {v4, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    .line 7
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v5

    .line 8
    move-object v6, p1

    check-cast v6, LfC;

    .line 9
    invoke-virtual {v6}, LfC;->l()Lsn1;

    move-result-object v7

    .line 10
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 11
    sget-object v8, LUB;->S8:LTB;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    sget-object v8, LTB;->b:LQC;

    .line 13
    invoke-virtual {v6}, LfC;->c0()V

    .line 14
    iget-boolean v9, v6, LfC;->S:Z

    if-eqz v9, :cond_2

    .line 15
    invoke-virtual {v6, v8}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 16
    :cond_2
    invoke-virtual {v6}, LfC;->m0()V

    .line 17
    :goto_1
    sget-object v8, LTB;->f:LAb;

    .line 18
    invoke-static {p1, v3, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 19
    sget-object v3, LTB;->e:LAb;

    .line 20
    invoke-static {p1, v7, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 21
    sget-object v3, LTB;->g:LAb;

    .line 22
    iget-boolean v7, v6, LfC;->S:Z

    if-nez v7, :cond_3

    .line 23
    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4

    .line 24
    :cond_3
    invoke-static {v5, v6, v5, v3}, LLz;->s(ILfC;ILAb;)V

    .line 25
    :cond_4
    sget-object v3, LTB;->d:LAb;

    .line 26
    invoke-static {p1, p2, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 27
    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p2

    and-int/lit8 v0, v2, 0x70

    invoke-static {p2, v1, p1, v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    const/4 p2, 0x1

    .line 28
    invoke-virtual {v6, p2}, LfC;->p(Z)V

    .line 29
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;->getOverlays()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$NavigatorLayer$5$1;->$$dirty:I

    .line 30
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/ui/element/OverlayItem;

    .line 31
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/OverlayItem;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v5

    invoke-static {v5}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object v5

    .line 32
    sget-object v7, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    .line 33
    invoke-static {v4, v5}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v5

    .line 34
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v8

    .line 35
    invoke-virtual {v6}, LfC;->l()Lsn1;

    move-result-object v9

    .line 36
    invoke-static {p1, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    .line 37
    sget-object v10, LUB;->S8:LTB;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    sget-object v10, LTB;->b:LQC;

    .line 39
    invoke-virtual {v6}, LfC;->c0()V

    .line 40
    iget-boolean v11, v6, LfC;->S:Z

    if-eqz v11, :cond_5

    .line 41
    invoke-virtual {v6, v10}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 42
    :cond_5
    invoke-virtual {v6}, LfC;->m0()V

    .line 43
    :goto_3
    sget-object v10, LTB;->f:LAb;

    .line 44
    invoke-static {p1, v5, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 45
    sget-object v5, LTB;->e:LAb;

    .line 46
    invoke-static {p1, v9, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 47
    sget-object v5, LTB;->g:LAb;

    .line 48
    iget-boolean v9, v6, LfC;->S:Z

    if-nez v9, :cond_6

    .line 49
    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7

    .line 50
    :cond_6
    invoke-static {v8, v6, v8, v5}, LLz;->s(ILfC;ILAb;)V

    .line 51
    :cond_7
    sget-object v5, LTB;->d:LAb;

    .line 52
    invoke-static {p1, v7, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 53
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/OverlayItem;->getContent$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v3

    and-int/lit8 v5, v2, 0x70

    invoke-static {v3, v1, p1, v5}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    .line 54
    invoke-virtual {v6, p2}, LfC;->p(Z)V

    goto :goto_2

    :cond_8
    return-void
.end method
