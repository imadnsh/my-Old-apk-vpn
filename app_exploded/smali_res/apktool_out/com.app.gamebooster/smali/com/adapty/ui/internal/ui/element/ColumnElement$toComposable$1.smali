.class final Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ColumnElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$WhenMappings;
    }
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/ColumnElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/ColumnElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/ColumnElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ColumnElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->invoke(LXB;I)V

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

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ColumnElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/ColumnElement;->getSpacing$adapty_ui_release()Ljava/lang/Float;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    .line 5
    new-instance v1, LGV;

    invoke-direct {v1, p2}, LGV;-><init>(F)V

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    .line 6
    :goto_1
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ColumnElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/ColumnElement;->getHeight$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;

    move-result-object p2

    if-nez p2, :cond_3

    sget-object p2, Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;->FILL:Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;

    :cond_3
    if-eqz v1, :cond_4

    .line 7
    iget v1, v1, LGV;->a:F

    .line 8
    invoke-static {v1}, LLh;->g(F)LJh;

    move-result-object v1

    goto :goto_2

    :cond_4
    sget-object v1, LLh;->c:LW81;

    .line 9
    :goto_2
    sget-object v2, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v2, p2

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq p2, v2, :cond_f

    if-eq p2, v0, :cond_5

    .line 10
    check-cast p1, LfC;

    const p2, 0x7fd79fdd

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 11
    invoke-virtual {p1, v3}, LfC;->p(Z)V

    return-void

    .line 12
    :cond_5
    check-cast p1, LfC;

    const p2, 0x7fd79c1d

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 13
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ColumnElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/ColumnElement;->getItems$adapty_ui_release()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_6
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 16
    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/GridItem;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v5

    if-nez v5, :cond_6

    .line 17
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    const p2, 0x7fd79ca6

    .line 18
    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_8

    goto :goto_4

    .line 20
    :cond_8
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_9
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 21
    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/GridItem;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v4

    instance-of v4, v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$FillMax;

    if-eqz v4, :cond_9

    .line 22
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->$modifier:Lh11;

    goto :goto_5

    .line 23
    :cond_a
    :goto_4
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->$modifier:Lh11;

    invoke-static {p2, p1, v3}, Lcom/adapty/ui/internal/ui/ModifierKt;->allowVerticalOverflow(Lh11;LXB;I)Lh11;

    move-result-object p2

    .line 24
    :goto_5
    invoke-virtual {p1, v3}, LfC;->p(Z)V

    .line 25
    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 26
    sget-object v5, LyV0;->n:LBn;

    .line 27
    invoke-static {v1, v5, p1, v3}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v1

    .line 28
    iget-wide v5, p1, LfC;->T:J

    .line 29
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 30
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v6

    .line 31
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 32
    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    sget-object v7, LTB;->b:LQC;

    .line 34
    invoke-virtual {p1}, LfC;->c0()V

    .line 35
    iget-boolean v8, p1, LfC;->S:Z

    if-eqz v8, :cond_b

    .line 36
    invoke-virtual {p1, v7}, LfC;->k(Lte0;)V

    goto :goto_6

    .line 37
    :cond_b
    invoke-virtual {p1}, LfC;->m0()V

    .line 38
    :goto_6
    sget-object v7, LTB;->f:LAb;

    .line 39
    invoke-static {p1, v1, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 40
    sget-object v1, LTB;->e:LAb;

    .line 41
    invoke-static {p1, v6, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 42
    sget-object v1, LTB;->g:LAb;

    .line 43
    iget-boolean v6, p1, LfC;->S:Z

    if-nez v6, :cond_c

    .line 44
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_d

    .line 45
    :cond_c
    invoke-static {v5, p1, v5, v1}, LLz;->s(ILfC;ILAb;)V

    .line 46
    :cond_d
    sget-object v1, LTB;->d:LAb;

    .line 47
    invoke-static {p1, p2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 48
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 49
    new-instance v1, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$2$1$1;

    invoke-direct {v1, v0, v4}, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$2$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;Lkotlin/jvm/functions/Function1;)V

    const v5, -0x3f6c5464

    invoke-static {p1, v5, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v1

    const/16 v5, 0x180

    invoke-static {v0, v4, v1, p1, v5}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_7

    .line 50
    :cond_e
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    .line 51
    invoke-virtual {p1, v3}, LfC;->p(Z)V

    return-void

    .line 52
    :cond_f
    move-object v9, p1

    check-cast v9, LfC;

    const p1, 0x7fd7958e

    invoke-virtual {v9, p1}, LfC;->Z(I)V

    .line 53
    sget-object p1, Le11;->a:Le11;

    const/high16 p2, 0x3f800000    # 1.0f

    .line 54
    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p1

    .line 55
    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object p1

    .line 56
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->$modifier:Lh11;

    invoke-interface {p1, p2}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    .line 57
    sget-object p2, Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;->INSTANCE:Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;

    invoke-interface {p1, p2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v6

    .line 58
    new-instance p1, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ColumnElement;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    invoke-direct {p1, v1, p2, v0}, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;-><init>(LKh;Lcom/adapty/ui/internal/ui/element/ColumnElement;Lkotlin/jvm/functions/Function1;)V

    const p2, -0x20e894dc

    invoke-static {v9, p2, p1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v8

    const/16 v10, 0xc00

    const/4 v11, 0x6

    const/4 v7, 0x0

    .line 59
    invoke-static/range {v6 .. v11}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    .line 60
    invoke-virtual {v9, v3}, LfC;->p(Z)V

    return-void
.end method
