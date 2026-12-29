.class final Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ToggleElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/ToggleElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/ToggleElement;Lkotlin/jvm/functions/Function1;Lh11;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/ToggleElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ToggleElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1;->$modifier:Lh11;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    and-int/lit8 v2, p2, 0xb

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    .line 2
    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    return-void

    :cond_1
    :goto_0
    const/4 v2, 0x0

    .line 4
    invoke-static {v1, v2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v4

    .line 5
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ToggleElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/ToggleElement;->getColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v5

    move-object v11, v1

    check-cast v11, LfC;

    const v1, -0x71cadc25

    invoke-virtual {v11, v1}, LfC;->Z(I)V

    sget-object v1, LWB;->a:LZ81;

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-nez v5, :cond_2

    move-object v3, v7

    goto/16 :goto_9

    :cond_2
    const v8, 0x35dd10f2

    .line 6
    invoke-static {v11, v8, v5, v11, v2}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v8

    if-nez v8, :cond_3

    :goto_1
    move-object v3, v7

    goto/16 :goto_8

    .line 7
    :cond_3
    invoke-virtual {v5}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .line 8
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    .line 9
    invoke-virtual {v10}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v10

    invoke-interface {v10, v8}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-eqz v10, :cond_4

    goto :goto_2

    :cond_5
    move-object v9, v7

    :goto_2
    check-cast v9, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v9, :cond_6

    const/4 v5, -0x1

    goto :goto_3

    :cond_6
    sget-object v5, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    aget v5, v5, v9

    :goto_3
    if-eq v5, v6, :cond_e

    if-eq v5, v3, :cond_7

    const v3, -0x60dd23f5

    .line 10
    invoke-virtual {v11, v3}, LfC;->Z(I)V

    .line 11
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    goto :goto_1

    :cond_7
    const v5, 0x2e6c7a8f

    const v9, -0x4792b755

    .line 12
    invoke-static {v11, v5, v11, v2, v9}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v5

    const/16 v9, 0x188

    .line 13
    invoke-static {v5, v8, v6, v11, v9}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v10

    if-eqz v10, :cond_9

    instance-of v12, v10, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez v12, :cond_8

    move-object v10, v7

    :cond_8
    check-cast v10, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    goto :goto_4

    :cond_9
    move-object v10, v7

    .line 14
    :goto_4
    invoke-static {v5, v8, v2, v11, v9}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v5

    if-eqz v5, :cond_b

    instance-of v8, v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez v8, :cond_a

    move-object v5, v7

    :cond_a
    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    goto :goto_5

    :cond_b
    move-object v5, v7

    :goto_5
    if-eqz v10, :cond_c

    if-eqz v5, :cond_c

    .line 15
    new-instance v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v3, v10, v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_6

    :cond_c
    if-eqz v5, :cond_d

    .line 16
    new-instance v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v8, v5, v7, v3, v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v3, v8

    goto :goto_6

    :cond_d
    move-object v3, v7

    .line 17
    :goto_6
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    .line 18
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    goto :goto_8

    :cond_e
    const v5, 0x2e6c79e3

    .line 19
    invoke-virtual {v11, v5}, LfC;->Z(I)V

    .line 20
    invoke-virtual {v11, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    .line 21
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v5, :cond_f

    if-ne v9, v1, :cond_11

    .line 22
    :cond_f
    new-instance v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v8}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v8

    invoke-direct {v9, v8, v7, v3, v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v5, v9, v7, v3, v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 23
    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    instance-of v3, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v3, :cond_10

    move-object v9, v5

    goto :goto_7

    :cond_10
    move-object v9, v7

    .line 24
    :goto_7
    invoke-virtual {v11, v9}, LfC;->j0(Ljava/lang/Object;)V

    .line 25
    :cond_11
    move-object v3, v9

    check-cast v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    .line 26
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    .line 27
    :goto_8
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    .line 28
    :goto_9
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    if-eqz v3, :cond_12

    const v5, -0x71cadbe2

    .line 29
    invoke-virtual {v11, v5}, LfC;->Z(I)V

    .line 30
    invoke-static {v3}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;->getColor-0d7_KjU()J

    move-result-wide v8

    const v3, 0x3ecccccd    # 0.4f

    .line 31
    invoke-static {v3, v8, v9}, Lzz;->b(FJ)J

    move-result-wide v16

    const v19, 0xfdfd

    move v3, v6

    move-object v5, v7

    const-wide/16 v6, 0x0

    move-object/from16 v18, v11

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const-wide/16 v14, 0x0

    .line 32
    invoke-static/range {v6 .. v19}, LHP;->o(JJJJJJLXB;I)Lk42;

    move-result-object v6

    move-object/from16 v11, v18

    .line 33
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    :goto_a
    move-object v10, v6

    goto :goto_b

    :cond_12
    move v3, v6

    move-object v5, v7

    const v6, -0x71cadaef

    .line 34
    invoke-virtual {v11, v6}, LfC;->Z(I)V

    .line 35
    invoke-static {v11}, LHP;->m(LXB;)Lk42;

    move-result-object v6

    .line 36
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    goto :goto_a

    .line 37
    :goto_b
    sget-object v6, Le11;->a:Le11;

    const/high16 v7, 0x3f800000    # 1.0f

    .line 38
    invoke-static {v6, v7}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v6

    .line 39
    sget-object v7, LyV0;->g:LDn;

    .line 40
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ToggleElement;

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1;->$modifier:Lh11;

    .line 41
    invoke-static {v2, v7}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v7

    .line 42
    iget-wide v13, v11, LfC;->T:J

    .line 43
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v13

    .line 44
    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v14

    .line 45
    invoke-static {v11, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    .line 46
    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    sget-object v15, LTB;->b:LQC;

    .line 48
    invoke-virtual {v11}, LfC;->c0()V

    .line 49
    iget-boolean v2, v11, LfC;->S:Z

    if-eqz v2, :cond_13

    .line 50
    invoke-virtual {v11, v15}, LfC;->k(Lte0;)V

    goto :goto_c

    .line 51
    :cond_13
    invoke-virtual {v11}, LfC;->m0()V

    .line 52
    :goto_c
    sget-object v2, LTB;->f:LAb;

    .line 53
    invoke-static {v11, v7, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 54
    sget-object v2, LTB;->e:LAb;

    .line 55
    invoke-static {v11, v14, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 56
    sget-object v2, LTB;->g:LAb;

    .line 57
    iget-boolean v7, v11, LfC;->S:Z

    if-nez v7, :cond_14

    .line 58
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v7, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_15

    .line 59
    :cond_14
    invoke-static {v13, v11, v13, v2}, LLz;->s(ILfC;ILAb;)V

    .line 60
    :cond_15
    sget-object v2, LTB;->d:LAb;

    .line 61
    invoke-static {v11, v6, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 62
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v2

    .line 63
    invoke-virtual {v11, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    .line 64
    check-cast v2, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 65
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/ToggleElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v6

    const/16 v7, 0x40

    invoke-static {v4, v6, v11, v7}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v4

    instance-of v6, v4, Ljava/lang/Boolean;

    if-eqz v6, :cond_16

    move-object v7, v4

    check-cast v7, Ljava/lang/Boolean;

    goto :goto_d

    :cond_16
    move-object v7, v5

    :goto_d
    if-eqz v7, :cond_17

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    move v6, v4

    goto :goto_e

    :cond_17
    const/4 v6, 0x0

    .line 66
    :goto_e
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalUiEnabled()Ldv1;

    move-result-object v4

    .line 67
    invoke-virtual {v11, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    .line 68
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    .line 69
    invoke-virtual {v11, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    .line 70
    invoke-virtual {v11, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v5, v7

    .line 71
    invoke-virtual {v11, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v5, v7

    .line 72
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_18

    if-ne v7, v1, :cond_19

    .line 73
    :cond_18
    new-instance v7, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1$1$1$1;

    invoke-direct {v7, v9, v8, v2}, Lcom/adapty/ui/internal/ui/element/ToggleElement$toComposable$1$1$1$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/ToggleElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    .line 74
    invoke-virtual {v11, v7}, LfC;->j0(Ljava/lang/Object;)V

    .line 75
    :cond_19
    check-cast v7, Lkotlin/jvm/functions/Function1;

    move-object v8, v12

    const/4 v12, 0x0

    move v9, v4

    .line 76
    invoke-static/range {v6 .. v12}, Lp42;->a(ZLkotlin/jvm/functions/Function1;Lh11;ZLk42;LXB;I)V

    .line 77
    invoke-virtual {v11, v3}, LfC;->p(Z)V

    return-void
.end method
