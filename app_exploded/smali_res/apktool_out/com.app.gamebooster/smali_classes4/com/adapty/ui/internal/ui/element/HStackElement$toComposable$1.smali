.class final Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/HStackElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "invoke",
        "(LXB;I)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $modifier:Lh11;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/HStackElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/HStackElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/HStackElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/HStackElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->invoke(LXB;I)V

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/HStackElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/HStackElement;->getSpacing$adapty_ui_release()Ljava/lang/Float;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    .line 5
    new-instance v0, LGV;

    invoke-direct {v0, p2}, LGV;-><init>(F)V

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    .line 6
    :goto_1
    check-cast p1, LfC;

    const p2, -0x6bb54e53

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 7
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/HStackElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/HStackElement;->getContent()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    .line 8
    instance-of v1, p2, Ljava/util/Collection;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    move-object v1, p2

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_2

    .line 9
    :cond_3
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/element/UIElement;

    .line 10
    invoke-interface {v1, p1, v2}, Lcom/adapty/ui/internal/ui/element/UIElement;->layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v3

    .line 11
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v4

    instance-of v4, v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$FillMax;

    if-nez v4, :cond_5

    .line 12
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v4

    if-eqz v4, :cond_5

    .line 13
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v3

    if-nez v3, :cond_5

    .line 14
    instance-of v1, v1, Lcom/adapty/ui/internal/ui/element/SizeDrivenElement;

    if-eqz v1, :cond_4

    .line 15
    :cond_5
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->$modifier:Lh11;

    goto :goto_3

    .line 16
    :cond_6
    :goto_2
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->$modifier:Lh11;

    invoke-static {p2, p1, v2}, Lcom/adapty/ui/internal/ui/ModifierKt;->allowHorizontalOverflow(Lh11;LXB;I)Lh11;

    move-result-object p2

    .line 17
    :goto_3
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    .line 18
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/HStackElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/HStackElement;->getContent()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 19
    instance-of v3, v1, Ljava/util/Collection;

    const/4 v4, 0x1

    if-eqz v3, :cond_8

    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_8

    :cond_7
    move v10, v2

    goto :goto_4

    .line 20
    :cond_8
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/ui/element/UIElement;

    .line 21
    invoke-static {v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->isVerticallyFlexible(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v3

    if-eqz v3, :cond_9

    move v10, v4

    :goto_4
    const v1, -0x6bb54c69

    invoke-virtual {p1, v1}, LfC;->Z(I)V

    .line 22
    sget-object v1, Le11;->a:Le11;

    if-nez v10, :cond_a

    goto :goto_5

    :cond_a
    const v3, -0x6bb54c13

    .line 23
    invoke-virtual {p1, v3}, LfC;->Z(I)V

    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/DimSpecKt;->getLocalParentImposesHeight()Ldv1;

    move-result-object v3

    .line 24
    invoke-virtual {p1, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    .line 25
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    .line 26
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    if-eqz v3, :cond_b

    .line 27
    invoke-static {v1}, Lcom/adapty/ui/internal/ui/ModifierKt;->fillBoundedHeightOrIntrinsic(Lh11;)Lh11;

    move-result-object v1

    goto :goto_5

    .line 28
    :cond_b
    invoke-static {v1}, Lcom/adapty/ui/internal/ui/ModifierKt;->intrinsicHeightOrHug(Lh11;)Lh11;

    move-result-object v1

    .line 29
    :goto_5
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    if-eqz v0, :cond_c

    .line 30
    sget-object v3, LLh;->a:LV81;

    .line 31
    iget v0, v0, LGV;->a:F

    .line 32
    invoke-static {v0}, LLh;->g(F)LJh;

    move-result-object v0

    goto :goto_6

    .line 33
    :cond_c
    sget-object v0, LLh;->a:LV81;

    .line 34
    :goto_6
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/HStackElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/HStackElement;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    move-result-object v3

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)Ln7;

    move-result-object v3

    .line 35
    invoke-interface {v1, p2}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    .line 36
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/HStackElement;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 37
    invoke-static {v0, v3, p1, v2}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v0

    .line 38
    iget-wide v2, p1, LfC;->T:J

    .line 39
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    .line 40
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v3

    .line 41
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 42
    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    sget-object v5, LTB;->b:LQC;

    .line 44
    invoke-virtual {p1}, LfC;->c0()V

    .line 45
    iget-boolean v6, p1, LfC;->S:Z

    if-eqz v6, :cond_d

    .line 46
    invoke-virtual {p1, v5}, LfC;->k(Lte0;)V

    goto :goto_7

    .line 47
    :cond_d
    invoke-virtual {p1}, LfC;->m0()V

    .line 48
    :goto_7
    sget-object v5, LTB;->f:LAb;

    .line 49
    invoke-static {p1, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 50
    sget-object v0, LTB;->e:LAb;

    .line 51
    invoke-static {p1, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 52
    sget-object v0, LTB;->g:LAb;

    .line 53
    iget-boolean v3, p1, LfC;->S:Z

    if-nez v3, :cond_e

    .line 54
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    .line 55
    :cond_e
    invoke-static {v2, p1, v2, v0}, LLz;->s(ILfC;ILAb;)V

    .line 56
    :cond_f
    sget-object v0, LTB;->d:LAb;

    .line 57
    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 58
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/HStackElement;->getContent()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    .line 59
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_8
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_10

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lcom/adapty/ui/internal/ui/element/UIElement;

    .line 60
    new-instance v5, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;

    sget-object v7, LmK1;->a:LmK1;

    const/4 v9, 0x6

    invoke-direct/range {v5 .. v10}, Lcom/adapty/ui/internal/ui/element/HStackElement$toComposable$1$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/UIElement;LkK1;Lkotlin/jvm/functions/Function1;IZ)V

    const v0, -0x412424cc

    invoke-static {p1, v0, v5}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    const/16 v1, 0x180

    invoke-static {v6, v8, v0, p1, v1}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_8

    .line 61
    :cond_10
    invoke-virtual {p1, v4}, LfC;->p(Z)V

    return-void
.end method
