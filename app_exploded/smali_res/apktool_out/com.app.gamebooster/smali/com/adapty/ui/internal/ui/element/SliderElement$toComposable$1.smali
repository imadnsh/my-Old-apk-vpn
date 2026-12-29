.class final Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/SliderElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/SliderElement;Lkotlin/jvm/functions/Function1;Lh11;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/SliderElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->$modifier:Lh11;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    and-int/lit8 v2, p2, 0xb

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    .line 2
    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_0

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

    move-result-object v2

    .line 5
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v3

    .line 6
    move-object v14, v1

    check-cast v14, LfC;

    invoke-virtual {v14, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 7
    check-cast v1, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 8
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalUiEnabled()Ldv1;

    move-result-object v3

    .line 9
    invoke-virtual {v14, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    .line 10
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    .line 11
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v3

    const/16 v4, 0x40

    invoke-static {v2, v3, v14, v4}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/ui/internal/script/StateHandlerKt;->toJsFloat(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_1

    :cond_2
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMin$adapty_ui_release()F

    move-result v2

    :goto_1
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMin$adapty_ui_release()F

    move-result v3

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMax$adapty_ui_release()F

    move-result v4

    invoke-static {v2, v3, v4}, Lfk0;->q(FFF)F

    move-result v4

    .line 12
    sget-object v2, LMz;->a:LD02;

    .line 13
    invoke-virtual {v14, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    .line 14
    check-cast v2, LKz;

    .line 15
    iget-wide v2, v2, LKz;->a:J

    const v5, 0x3ecccccd    # 0.4f

    if-eqz v7, :cond_3

    goto :goto_2

    .line 16
    :cond_3
    invoke-static {v5, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v2

    :goto_2
    if-eqz v7, :cond_4

    .line 17
    sget-wide v5, Lzz;->c:J

    goto :goto_3

    :cond_4
    sget-wide v8, Lzz;->c:J

    .line 18
    invoke-static {v5, v8, v9}, Lzz;->b(FJ)J

    move-result-wide v5

    .line 19
    :goto_3
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMax$adapty_ui_release()F

    move-result v8

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMin$adapty_ui_release()F

    move-result v9

    cmpl-float v8, v8, v9

    const/4 v9, 0x0

    if-lez v8, :cond_5

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMin$adapty_ui_release()F

    move-result v8

    sub-float v8, v4, v8

    iget-object v10, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v10}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMax$adapty_ui_release()F

    move-result v10

    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMin$adapty_ui_release()F

    move-result v11

    sub-float/2addr v10, v11

    div-float/2addr v8, v10

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v8, v9, v10}, Lfk0;->q(FFF)F

    move-result v9

    .line 20
    :cond_5
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMin$adapty_ui_release()F

    move-result v8

    iget-object v10, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v10}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getMax$adapty_ui_release()F

    move-result v10

    .line 21
    new-instance v13, Lbz;

    invoke-direct {v13, v8, v10}, Lbz;-><init>(FF)V

    .line 22
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/SliderElement;->getSteps$adapty_ui_release()I

    move-result v10

    .line 23
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SliderElement;

    .line 24
    invoke-virtual {v14, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    .line 25
    invoke-virtual {v14, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v12, v15

    .line 26
    invoke-virtual {v14, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v12, v15

    .line 27
    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v12, :cond_6

    .line 28
    sget-object v12, LWB;->a:LZ81;

    if-ne v15, v12, :cond_7

    .line 29
    :cond_6
    new-instance v15, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$1$1;

    invoke-direct {v15, v8, v11, v1}, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$1$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/SliderElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    .line 30
    invoke-virtual {v14, v15}, LfC;->j0(Ljava/lang/Object;)V

    .line 31
    :cond_7
    check-cast v15, Lkotlin/jvm/functions/Function1;

    .line 32
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->$modifier:Lh11;

    .line 33
    new-instance v8, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$2;

    invoke-direct {v8, v5, v6}, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$2;-><init>(J)V

    const v5, 0x976572

    invoke-static {v14, v5, v8}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v11

    .line 34
    new-instance v5, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$3;

    invoke-direct {v5, v9, v2, v3}, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$3;-><init>(FJ)V

    const v2, 0x2a6e1173

    invoke-static {v14, v2, v5}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v12

    move-object v5, v15

    const/high16 v15, 0x36000000

    const/16 v16, 0x70

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v6, v1

    .line 35
    invoke-static/range {v4 .. v16}, LYV1;->a(FLkotlin/jvm/functions/Function1;Lh11;ZLPV1;Ls31;ILwB;LwB;Lbz;LXB;II)V

    return-void
.end method
