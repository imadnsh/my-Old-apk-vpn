.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->invoke(Ljq;LXB;I)V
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

.field final synthetic $footerSizeProbe:Lh11;

.field final synthetic $this_BoxWithConstraints:Ljq;


# direct methods
.method public constructor <init>(Ljq;LHN1;Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljq;",
            "LHN1;",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$this_BoxWithConstraints:Ljq;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$footerScrollState:LHN1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$footer:Lcom/adapty/ui/internal/ui/element/UIElement;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$footerSizeProbe:Lh11;

    iput p6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$$dirty:I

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 11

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
    sget-object p2, LyV0;->c:LDn;

    .line 5
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$this_BoxWithConstraints:Ljq;

    sget-object v1, LyV0;->i:LDn;

    check-cast v0, Lkq;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LTA1;->b:LTA1;

    .line 7
    invoke-virtual {v0, v1}, LTA1;->e(Lp7;)Lh11;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    .line 8
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$footerScrollState:LHN1;

    const/16 v2, 0xe

    invoke-static {v0, v1, v2}, Luh0;->V(Lh11;LHN1;I)Lh11;

    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$footer:Lcom/adapty/ui/internal/ui/element/UIElement;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$footerSizeProbe:Lh11;

    iget v4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1;->$$dirty:I

    const/4 v5, 0x0

    .line 11
    invoke-static {v5, p2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p2

    .line 12
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v6

    .line 13
    move-object v7, p1

    check-cast v7, LfC;

    .line 14
    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v8

    .line 15
    invoke-static {p1, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    .line 16
    sget-object v9, LUB;->S8:LTB;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    sget-object v9, LTB;->b:LQC;

    .line 18
    invoke-virtual {v7}, LfC;->c0()V

    .line 19
    iget-boolean v10, v7, LfC;->S:Z

    if-eqz v10, :cond_2

    .line 20
    invoke-virtual {v7, v9}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 21
    :cond_2
    invoke-virtual {v7}, LfC;->m0()V

    .line 22
    :goto_1
    sget-object v9, LTB;->f:LAb;

    .line 23
    invoke-static {p1, p2, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 24
    sget-object p2, LTB;->e:LAb;

    .line 25
    invoke-static {p1, v8, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 26
    sget-object p2, LTB;->g:LAb;

    .line 27
    iget-boolean v8, v7, LfC;->S:Z

    if-nez v8, :cond_3

    .line 28
    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4

    .line 29
    :cond_3
    invoke-static {v6, v7, v6, p2}, LLz;->s(ILfC;ILAb;)V

    .line 30
    :cond_4
    sget-object p2, LTB;->d:LAb;

    .line 31
    invoke-static {p1, v0, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 32
    invoke-static {v3, v1, p1, v5}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillWithBaseParams(Lh11;Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lh11;

    move-result-object p2

    and-int/lit8 v0, v4, 0x70

    .line 33
    invoke-static {v1, v2, p2, p1, v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    const/4 p1, 0x1

    .line 34
    invoke-virtual {v7, p1}, LfC;->p(Z)V

    return-void
.end method
