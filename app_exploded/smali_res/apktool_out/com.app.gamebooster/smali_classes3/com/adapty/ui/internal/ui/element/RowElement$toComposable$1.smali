.class final Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/RowElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$WhenMappings;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/RowElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/RowElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/RowElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RowElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 11

    .line 2
    sget-object v0, LyV0;->k:LCn;

    and-int/lit8 p2, p2, 0xb

    const/4 v1, 0x2

    if-ne p2, v1, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RowElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/RowElement;->getSpacing$adapty_ui_release()Ljava/lang/Float;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    .line 5
    new-instance v2, LGV;

    invoke-direct {v2, p2}, LGV;-><init>(F)V

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    .line 6
    :goto_1
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RowElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/RowElement;->getWidth$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;

    move-result-object p2

    if-nez p2, :cond_3

    sget-object p2, Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;->FILL:Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;

    :cond_3
    if-eqz v2, :cond_4

    .line 7
    iget v2, v2, LGV;->a:F

    .line 8
    invoke-static {v2}, LLh;->g(F)LJh;

    move-result-object v2

    goto :goto_2

    :cond_4
    sget-object v2, LLh;->a:LV81;

    .line 9
    :goto_2
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/DimSpecKt;->getLocalParentImposesHeight()Ldv1;

    move-result-object v3

    .line 10
    check-cast p1, LfC;

    invoke-virtual {p1, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    .line 11
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    .line 12
    sget-object v4, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v4, p2

    const/16 v4, 0x180

    sget-object v5, LmK1;->a:LmK1;

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eq p2, v6, :cond_14

    if-eq p2, v1, :cond_5

    const p2, -0x57a7d186    # -1.2000487E-14f

    .line 13
    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 14
    invoke-virtual {p1, v7}, LfC;->p(Z)V

    return-void

    :cond_5
    const p2, -0x57a7d874

    .line 15
    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 16
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RowElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/RowElement;->getItems$adapty_ui_release()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    .line 17
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_6
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 19
    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/GridItem;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v9

    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v9

    if-nez v9, :cond_6

    .line 20
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 21
    :cond_7
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RowElement;

    .line 22
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_9

    :cond_8
    move v8, v7

    goto :goto_4

    .line 23
    :cond_9
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_a
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_8

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 24
    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v9

    invoke-static {v9}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->explicitlyFillsRowHeight(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v9

    if-eqz v9, :cond_a

    move v8, v6

    .line 25
    :goto_4
    invoke-static {p2, v8, v3}, Lcom/adapty/ui/internal/ui/element/RowElement;->access$rowCrossAxisModifier(Lcom/adapty/ui/internal/ui/element/RowElement;ZZ)Lh11;

    move-result-object p2

    .line 26
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RowElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/RowElement;->getItems$adapty_ui_release()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-ne v3, v8, :cond_e

    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_b

    goto :goto_5

    .line 28
    :cond_b
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 29
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/GridItem;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v9

    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v9

    instance-of v9, v9, Lcom/adapty/ui/internal/ui/attributes/DimSpec$FillMax;

    if-nez v9, :cond_e

    .line 30
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/GridItem;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v9

    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v9

    if-eqz v9, :cond_e

    .line 31
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v8

    instance-of v8, v8, Lcom/adapty/ui/internal/ui/element/SizeDrivenElement;

    if-eqz v8, :cond_c

    goto :goto_6

    :cond_d
    :goto_5
    move v3, v6

    goto :goto_7

    :cond_e
    :goto_6
    move v3, v7

    :goto_7
    const v8, -0x57a7d598    # -1.1999604E-14f

    .line 32
    invoke-virtual {p1, v8}, LfC;->Z(I)V

    if-eqz v3, :cond_f

    .line 33
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->$modifier:Lh11;

    invoke-interface {p2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    invoke-static {p2, p1, v7}, Lcom/adapty/ui/internal/ui/ModifierKt;->allowHorizontalOverflow(Lh11;LXB;I)Lh11;

    move-result-object p2

    goto :goto_8

    .line 34
    :cond_f
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->$modifier:Lh11;

    invoke-interface {p2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    .line 35
    :goto_8
    invoke-virtual {p1, v7}, LfC;->p(Z)V

    .line 36
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 37
    invoke-static {v2, v0, p1, v7}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v0

    .line 38
    iget-wide v8, p1, LfC;->T:J

    .line 39
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    .line 40
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v8

    .line 41
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 42
    sget-object v9, LUB;->S8:LTB;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    sget-object v9, LTB;->b:LQC;

    .line 44
    invoke-virtual {p1}, LfC;->c0()V

    .line 45
    iget-boolean v10, p1, LfC;->S:Z

    if-eqz v10, :cond_10

    .line 46
    invoke-virtual {p1, v9}, LfC;->k(Lte0;)V

    goto :goto_9

    .line 47
    :cond_10
    invoke-virtual {p1}, LfC;->m0()V

    .line 48
    :goto_9
    sget-object v9, LTB;->f:LAb;

    .line 49
    invoke-static {p1, v0, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 50
    sget-object v0, LTB;->e:LAb;

    .line 51
    invoke-static {p1, v8, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 52
    sget-object v0, LTB;->g:LAb;

    .line 53
    iget-boolean v8, p1, LfC;->S:Z

    if-nez v8, :cond_11

    .line 54
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_12

    .line 55
    :cond_11
    invoke-static {v2, p1, v2, v0}, LLz;->s(ILfC;ILAb;)V

    .line 56
    :cond_12
    sget-object v0, LTB;->d:LAb;

    .line 57
    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 58
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_a
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_13

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 59
    new-instance v1, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;

    invoke-direct {v1, v0, v5, v3}, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$2$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;LkK1;Lkotlin/jvm/functions/Function1;)V

    const v2, -0x6f161004

    invoke-static {p1, v2, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v1

    invoke-static {v0, v3, v1, p1, v4}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_a

    .line 60
    :cond_13
    invoke-virtual {p1, v6}, LfC;->p(Z)V

    .line 61
    invoke-virtual {p1, v7}, LfC;->p(Z)V

    return-void

    :cond_14
    const p2, -0x57a7dd11

    .line 62
    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 63
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RowElement;

    .line 64
    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/RowElement;->getItems$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 65
    instance-of v8, v1, Ljava/util/Collection;

    if-eqz v8, :cond_16

    move-object v8, v1

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_16

    :cond_15
    move v1, v7

    goto :goto_b

    .line 66
    :cond_16
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_17
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_15

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 67
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v8

    invoke-static {v8}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->explicitlyFillsRowHeight(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v8

    if-eqz v8, :cond_17

    move v1, v6

    .line 68
    :goto_b
    invoke-static {p2, v1, v3}, Lcom/adapty/ui/internal/ui/element/RowElement;->access$rowCrossAxisModifier(Lcom/adapty/ui/internal/ui/element/RowElement;ZZ)Lh11;

    move-result-object p2

    const/high16 v1, 0x3f800000    # 1.0f

    .line 69
    invoke-static {p2, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p2

    .line 70
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->$modifier:Lh11;

    invoke-interface {p2, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    .line 71
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/RowElement;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 72
    invoke-static {v2, v0, p1, v7}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v0

    .line 73
    iget-wide v8, p1, LfC;->T:J

    .line 74
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    .line 75
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v8

    .line 76
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 77
    sget-object v9, LUB;->S8:LTB;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    sget-object v9, LTB;->b:LQC;

    .line 79
    invoke-virtual {p1}, LfC;->c0()V

    .line 80
    iget-boolean v10, p1, LfC;->S:Z

    if-eqz v10, :cond_18

    .line 81
    invoke-virtual {p1, v9}, LfC;->k(Lte0;)V

    goto :goto_c

    .line 82
    :cond_18
    invoke-virtual {p1}, LfC;->m0()V

    .line 83
    :goto_c
    sget-object v9, LTB;->f:LAb;

    .line 84
    invoke-static {p1, v0, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 85
    sget-object v0, LTB;->e:LAb;

    .line 86
    invoke-static {p1, v8, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 87
    sget-object v0, LTB;->g:LAb;

    .line 88
    iget-boolean v8, p1, LfC;->S:Z

    if-nez v8, :cond_19

    .line 89
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1a

    .line 90
    :cond_19
    invoke-static {v2, p1, v2, v0}, LLz;->s(ILfC;ILAb;)V

    .line 91
    :cond_1a
    sget-object v0, LTB;->d:LAb;

    .line 92
    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 93
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/RowElement;->getItems$adapty_ui_release()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    .line 94
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_d
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1b

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 95
    new-instance v1, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$1$1$1;

    const/4 v2, 0x6

    invoke-direct {v1, v0, v5, v3, v2}, Lcom/adapty/ui/internal/ui/element/RowElement$toComposable$1$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;LkK1;Lkotlin/jvm/functions/Function1;I)V

    const v2, -0x76a7cf2d

    invoke-static {p1, v2, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v1

    invoke-static {v0, v3, v1, p1, v4}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_d

    .line 96
    :cond_1b
    invoke-virtual {p1, v6}, LfC;->p(Z)V

    .line 97
    invoke-virtual {p1, v7}, LfC;->p(Z)V

    return-void
.end method
