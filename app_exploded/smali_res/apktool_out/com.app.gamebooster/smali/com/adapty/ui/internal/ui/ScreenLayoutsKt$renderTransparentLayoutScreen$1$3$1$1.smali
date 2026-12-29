.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->renderTransparentLayoutScreen(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Transparent;Lkotlin/jvm/functions/Function1;LXB;I)V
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

.field final synthetic $footer:Lcom/adapty/ui/internal/ui/element/UIElement;

.field final synthetic $footerScrollState:LHN1;


# direct methods
.method public constructor <init>(LHN1;Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHN1;",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            "Lkotlin/jvm/functions/Function1;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;->$footerScrollState:LHN1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;->$footer:Lcom/adapty/ui/internal/ui/element/UIElement;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;->$$dirty:I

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 10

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
    sget-object p2, LyV0;->i:LDn;

    .line 5
    sget-object v0, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    .line 6
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;->$footerScrollState:LHN1;

    const/4 v2, 0x6

    invoke-static {v0, v1, v2}, Luh0;->V(Lh11;LHN1;I)Lh11;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;->$footer:Lcom/adapty/ui/internal/ui/element/UIElement;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderTransparentLayoutScreen$1$3$1$1;->$$dirty:I

    const/4 v5, 0x0

    .line 8
    invoke-static {v5, p2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p2

    .line 9
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v5

    .line 10
    move-object v6, p1

    check-cast v6, LfC;

    .line 11
    invoke-virtual {v6}, LfC;->l()Lsn1;

    move-result-object v7

    .line 12
    invoke-static {p1, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    .line 13
    sget-object v8, LUB;->S8:LTB;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v8, LTB;->b:LQC;

    .line 15
    invoke-virtual {v6}, LfC;->c0()V

    .line 16
    iget-boolean v9, v6, LfC;->S:Z

    if-eqz v9, :cond_2

    .line 17
    invoke-virtual {v6, v8}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 18
    :cond_2
    invoke-virtual {v6}, LfC;->m0()V

    .line 19
    :goto_1
    sget-object v8, LTB;->f:LAb;

    .line 20
    invoke-static {p1, p2, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 21
    sget-object p2, LTB;->e:LAb;

    .line 22
    invoke-static {p1, v7, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 23
    sget-object p2, LTB;->g:LAb;

    .line 24
    iget-boolean v7, v6, LfC;->S:Z

    if-nez v7, :cond_3

    .line 25
    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4

    .line 26
    :cond_3
    invoke-static {v5, v6, v5, p2}, LLz;->s(ILfC;ILAb;)V

    .line 27
    :cond_4
    sget-object p2, LTB;->d:LAb;

    .line 28
    invoke-static {p1, v0, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 29
    sget-object p2, Le11;->a:Le11;

    invoke-static {p2, v1, p1, v2}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object p2

    and-int/lit8 v0, v4, 0x70

    invoke-static {v1, v3, p2, p1, v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    const/4 p1, 0x1

    .line 30
    invoke-virtual {v6, p1}, LfC;->p(Z)V

    return-void
.end method
