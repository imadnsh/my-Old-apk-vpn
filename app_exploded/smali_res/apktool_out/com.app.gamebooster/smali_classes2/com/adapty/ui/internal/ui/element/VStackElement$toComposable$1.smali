.class final Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VStackElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/VStackElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/VStackElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 17

    move-object/from16 v0, p0

    and-int/lit8 v1, p2, 0xb

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 2
    move-object/from16 v1, p1

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/VStackElement;->getSpacing$adapty_ui_release()Ljava/lang/Float;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    .line 5
    new-instance v2, LGV;

    invoke-direct {v2, v1}, LGV;-><init>(F)V

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_3

    .line 6
    sget-object v1, LLh;->a:LV81;

    .line 7
    iget v1, v2, LGV;->a:F

    .line 8
    invoke-static {v1}, LLh;->g(F)LJh;

    move-result-object v1

    goto :goto_2

    .line 9
    :cond_3
    sget-object v1, LLh;->c:LW81;

    .line 10
    :goto_2
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/VStackElement;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)Ll7;

    move-result-object v2

    .line 11
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/VStackElement;->getContent()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 12
    instance-of v4, v3, Ljava/util/Collection;

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v4, :cond_4

    move-object v4, v3

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_4

    goto/16 :goto_4

    .line 13
    :cond_4
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/element/UIElement;

    .line 14
    sget-object v7, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$needsConstraintCheck$1$1;->INSTANCE:Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$needsConstraintCheck$1$1;

    invoke-interface {v4, v7}, Lcom/adapty/ui/internal/ui/element/UIElement;->anyLayoutVariant(Lkotlin/jvm/functions/Function1;)Z

    move-result v4

    if-eqz v4, :cond_5

    .line 15
    move-object/from16 v10, p1

    check-cast v10, LfC;

    const v3, -0x6da7c6f7

    invoke-virtual {v10, v3}, LfC;->Z(I)V

    const v3, -0x6da7c6d1

    invoke-virtual {v10, v3}, LfC;->Z(I)V

    .line 16
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/VStackElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v3

    if-nez v3, :cond_8

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/VStackElement;->getContent()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 17
    instance-of v4, v3, Ljava/util/Collection;

    if-eqz v4, :cond_6

    move-object v4, v3

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_3

    .line 18
    :cond_6
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/element/UIElement;

    .line 19
    invoke-interface {v4, v10, v6}, Lcom/adapty/ui/internal/ui/element/UIElement;->layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v7

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v7

    if-nez v7, :cond_8

    invoke-static {v4, v10, v6}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->fillsColumnMainAxisResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Z

    move-result v4

    if-eqz v4, :cond_7

    :cond_8
    move v5, v6

    .line 20
    :cond_9
    :goto_3
    invoke-virtual {v10, v6}, LfC;->p(Z)V

    const v3, -0x6da7c610

    .line 21
    invoke-virtual {v10, v3}, LfC;->Z(I)V

    .line 22
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->$modifier:Lh11;

    if-eqz v5, :cond_a

    invoke-static {v3, v10, v6}, Lcom/adapty/ui/internal/ui/ModifierKt;->allowVerticalOverflow(Lh11;LXB;I)Lh11;

    move-result-object v3

    .line 23
    :cond_a
    invoke-virtual {v10, v6}, LfC;->p(Z)V

    .line 24
    sget-object v4, Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;->INSTANCE:Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;

    invoke-interface {v3, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v7

    new-instance v3, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    invoke-direct {v3, v1, v2, v4, v5}, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;-><init>(LKh;Ll7;Lcom/adapty/ui/internal/ui/element/VStackElement;Lkotlin/jvm/functions/Function1;)V

    const v1, -0x36f639

    invoke-static {v10, v1, v3}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v9

    const/16 v11, 0xc00

    const/4 v12, 0x6

    const/4 v8, 0x0

    invoke-static/range {v7 .. v12}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    .line 25
    invoke-virtual {v10, v6}, LfC;->p(Z)V

    return-void

    .line 26
    :cond_b
    :goto_4
    move-object/from16 v15, p1

    check-cast v15, LfC;

    const v3, -0x6da7c40c

    invoke-virtual {v15, v3}, LfC;->Z(I)V

    .line 27
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/VStackElement;->getContent()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 28
    instance-of v4, v3, Ljava/util/Collection;

    if-eqz v4, :cond_d

    move-object v4, v3

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_d

    :cond_c
    move v3, v6

    goto :goto_5

    .line 29
    :cond_d
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/element/UIElement;

    .line 30
    invoke-interface {v4}, Lcom/adapty/ui/internal/ui/element/UIElement;->getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v7

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v7

    if-nez v7, :cond_f

    invoke-interface {v4}, Lcom/adapty/ui/internal/ui/element/UIElement;->getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v4

    instance-of v4, v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$FillMax;

    if-eqz v4, :cond_e

    :cond_f
    move v3, v5

    :goto_5
    const v4, -0x6da7c339

    .line 31
    invoke-virtual {v15, v4}, LfC;->Z(I)V

    .line 32
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/VStackElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v4

    if-nez v4, :cond_10

    if-nez v3, :cond_10

    .line 33
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->$modifier:Lh11;

    invoke-static {v3, v15, v6}, Lcom/adapty/ui/internal/ui/ModifierKt;->allowVerticalOverflow(Lh11;LXB;I)Lh11;

    move-result-object v3

    goto :goto_6

    :cond_10
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->$modifier:Lh11;

    .line 34
    :goto_6
    invoke-virtual {v15, v6}, LfC;->p(Z)V

    .line 35
    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    iget-object v13, v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 36
    sget-object v4, LyV0;->b:LDn;

    .line 37
    invoke-static {v6, v4}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v4

    .line 38
    iget-wide v7, v15, LfC;->T:J

    .line 39
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    .line 40
    invoke-virtual {v15}, LfC;->l()Lsn1;

    move-result-object v8

    .line 41
    invoke-static {v15, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    .line 42
    sget-object v9, LUB;->S8:LTB;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    sget-object v9, LTB;->b:LQC;

    .line 44
    invoke-virtual {v15}, LfC;->c0()V

    .line 45
    iget-boolean v10, v15, LfC;->S:Z

    if-eqz v10, :cond_11

    .line 46
    invoke-virtual {v15, v9}, LfC;->k(Lte0;)V

    goto :goto_7

    .line 47
    :cond_11
    invoke-virtual {v15}, LfC;->m0()V

    .line 48
    :goto_7
    sget-object v10, LTB;->f:LAb;

    .line 49
    invoke-static {v15, v4, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 50
    sget-object v4, LTB;->e:LAb;

    .line 51
    invoke-static {v15, v8, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 52
    sget-object v8, LTB;->g:LAb;

    .line 53
    iget-boolean v12, v15, LfC;->S:Z

    if-nez v12, :cond_12

    .line 54
    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v12, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_13

    .line 55
    :cond_12
    invoke-static {v7, v15, v7, v8}, LLz;->s(ILfC;ILAb;)V

    .line 56
    :cond_13
    sget-object v7, LTB;->d:LAb;

    .line 57
    invoke-static {v15, v3, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 58
    invoke-static {v1, v2, v15, v6}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v1

    .line 59
    iget-wide v2, v15, LfC;->T:J

    .line 60
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    .line 61
    invoke-virtual {v15}, LfC;->l()Lsn1;

    move-result-object v3

    .line 62
    sget-object v12, Le11;->a:Le11;

    invoke-static {v15, v12}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v12

    .line 63
    invoke-virtual {v15}, LfC;->c0()V

    .line 64
    iget-boolean v14, v15, LfC;->S:Z

    if-eqz v14, :cond_14

    .line 65
    invoke-virtual {v15, v9}, LfC;->k(Lte0;)V

    goto :goto_8

    .line 66
    :cond_14
    invoke-virtual {v15}, LfC;->m0()V

    .line 67
    :goto_8
    invoke-static {v15, v1, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 68
    invoke-static {v15, v3, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 69
    iget-boolean v1, v15, LfC;->S:Z

    if-nez v1, :cond_15

    .line 70
    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    .line 71
    :cond_15
    invoke-static {v2, v15, v2, v8}, LLz;->s(ILfC;ILAb;)V

    .line 72
    :cond_16
    invoke-static {v15, v12, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v14, 0x0

    const/16 v16, 0x186

    .line 73
    sget-object v12, LdA;->a:LdA;

    invoke-static/range {v11 .. v16}, Lcom/adapty/ui/internal/ui/element/VStackElement;->access$renderContent(Lcom/adapty/ui/internal/ui/element/VStackElement;LbA;Lkotlin/jvm/functions/Function1;ZLXB;I)V

    .line 74
    invoke-virtual {v15, v5}, LfC;->p(Z)V

    .line 75
    invoke-virtual {v15, v5}, LfC;->p(Z)V

    .line 76
    invoke-virtual {v15, v6}, LfC;->p(Z)V

    return-void
.end method
