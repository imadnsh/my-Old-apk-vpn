.class final Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;


# direct methods
.method public constructor <init>(Lh11;Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh11;",
            "Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;->$modifier:Lh11;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v5, p1

    .line 2
    sget-object v7, LyV0;->b:LDn;

    and-int/lit8 v1, p2, 0xb

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    move-object v1, v5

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
    new-instance v1, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;)V

    .line 5
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 6
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;->$modifier:Lh11;

    .line 7
    invoke-static {v5}, Lrh0;->y(LXB;)I

    move-result v3

    .line 8
    move-object v10, v5

    check-cast v10, LfC;

    .line 9
    invoke-virtual {v10}, LfC;->l()Lsn1;

    move-result-object v4

    .line 10
    invoke-static {v5, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    .line 11
    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    sget-object v6, LTB;->b:LQC;

    .line 13
    invoke-virtual {v10}, LfC;->c0()V

    .line 14
    iget-boolean v11, v10, LfC;->S:Z

    if-eqz v11, :cond_2

    .line 15
    invoke-virtual {v10, v6}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 16
    :cond_2
    invoke-virtual {v10}, LfC;->m0()V

    .line 17
    :goto_1
    sget-object v6, LTB;->f:LAb;

    .line 18
    invoke-static {v5, v1, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 19
    sget-object v1, LTB;->e:LAb;

    .line 20
    invoke-static {v5, v4, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 21
    sget-object v1, LTB;->g:LAb;

    .line 22
    iget-boolean v4, v10, LfC;->S:Z

    if-nez v4, :cond_3

    .line 23
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    .line 24
    :cond_3
    invoke-static {v3, v10, v3, v1}, LLz;->s(ILfC;ILAb;)V

    .line 25
    :cond_4
    sget-object v1, LTB;->d:LAb;

    .line 26
    invoke-static {v5, v2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v1, -0x6ac00a28

    .line 27
    invoke-virtual {v10, v1}, LfC;->Z(I)V

    .line 28
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getBackgrounds$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 29
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    sget-object v11, Le11;->a:Le11;

    sget-object v12, LWB;->a:LZ81;

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/element/OverlayItem;

    .line 30
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v12, :cond_5

    .line 31
    invoke-static {v10}, Lvk;->d(LfC;)Lt31;

    move-result-object v6

    .line 32
    :cond_5
    move-object v12, v6

    check-cast v12, Ls31;

    .line 33
    sget-object v16, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$2$1$2;->INSTANCE:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$2$1$2;

    const/16 v17, 0x1c

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-static/range {v11 .. v17}, Ls81;->p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;

    move-result-object v6

    .line 34
    invoke-static {v4, v7}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v11

    .line 35
    invoke-static {v5}, Lrh0;->y(LXB;)I

    move-result v12

    .line 36
    invoke-virtual {v10}, LfC;->l()Lsn1;

    move-result-object v13

    .line 37
    invoke-static {v5, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    .line 38
    sget-object v14, LUB;->S8:LTB;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    sget-object v14, LTB;->b:LQC;

    .line 40
    invoke-virtual {v10}, LfC;->c0()V

    .line 41
    iget-boolean v15, v10, LfC;->S:Z

    if-eqz v15, :cond_6

    .line 42
    invoke-virtual {v10, v14}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 43
    :cond_6
    invoke-virtual {v10}, LfC;->m0()V

    .line 44
    :goto_3
    sget-object v14, LTB;->f:LAb;

    .line 45
    invoke-static {v5, v11, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 46
    sget-object v11, LTB;->e:LAb;

    .line 47
    invoke-static {v5, v13, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 48
    sget-object v11, LTB;->g:LAb;

    .line 49
    iget-boolean v13, v10, LfC;->S:Z

    if-nez v13, :cond_7

    .line 50
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v13, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_8

    .line 51
    :cond_7
    invoke-static {v12, v10, v12, v11}, LLz;->s(ILfC;ILAb;)V

    .line 52
    :cond_8
    sget-object v11, LTB;->d:LAb;

    .line 53
    invoke-static {v5, v6, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 54
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/OverlayItem;->getContent$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    invoke-static {v2, v9, v5, v4}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    .line 55
    invoke-virtual {v10, v3}, LfC;->p(Z)V

    goto :goto_2

    .line 56
    :cond_9
    invoke-virtual {v10, v4}, LfC;->p(Z)V

    .line 57
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    invoke-interface {v1}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    const/16 v2, 0x8

    invoke-static {v1, v5, v2}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberShadowProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/ShadowProvider;

    move-result-object v14

    .line 58
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    invoke-interface {v1}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    invoke-static {v1, v5, v2}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberRotationProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/RotationProvider;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/RotationProvider;->getRotation()Ld02;

    move-result-object v1

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v17, v1

    check-cast v17, Lcom/adapty/ui/internal/ui/attributes/Rotation;

    .line 59
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    invoke-interface {v1}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    invoke-static {v1, v5, v2}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberScaleProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/ScaleProvider;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/ScaleProvider;->getScale()Ld02;

    move-result-object v1

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v18, v1

    check-cast v18, Lcom/adapty/ui/internal/ui/attributes/Scale;

    .line 60
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    invoke-interface {v1}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getShape$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape;

    move-result-object v1

    const/4 v6, 0x0

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Shape;->getType$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$Type;

    move-result-object v1

    goto :goto_4

    :cond_a
    move-object v1, v6

    :goto_4
    const v13, -0x6ac007a1

    invoke-virtual {v10, v13}, LfC;->Z(I)V

    if-nez v1, :cond_b

    goto :goto_5

    :cond_b
    invoke-static {v1, v5, v4}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeShape(Lcom/adapty/ui/internal/ui/attributes/Shape$Type;LXB;I)LAS1;

    move-result-object v6

    .line 61
    :goto_5
    invoke-virtual {v10, v4}, LfC;->p(Z)V

    if-nez v6, :cond_c

    .line 62
    sget-object v6, LeM;->d:Lcl0;

    :cond_c
    move-object v15, v6

    .line 63
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    invoke-interface {v1}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    invoke-static {v1, v5, v2}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberBoxProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/BoxProvider;

    move-result-object v1

    .line 64
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v6

    invoke-interface {v6}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v6

    invoke-static {v6, v5, v2}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberBlurProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/BlurProvider;

    move-result-object v13

    .line 65
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    .line 66
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v6

    invoke-interface {v6}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v6

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v6

    move/from16 v16, v3

    const/4 v3, 0x0

    move-object/from16 v19, v2

    move-object v2, v6

    const/16 v6, 0x186

    move/from16 p2, v4

    move/from16 v0, v16

    move-object v4, v1

    move-object v1, v11

    move-object/from16 v11, v19

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/ModifierKt;->sideDimensionOrSkip(Lh11;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/element/BoxProvider;LXB;I)Lh11;

    move-result-object v2

    move-object/from16 v21, v1

    .line 67
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    invoke-interface {v1}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v1

    const/16 v6, 0x180

    move-object v5, v2

    move-object v2, v1

    move-object v1, v5

    move-object/from16 v5, p1

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/ModifierKt;->sideDimensionOrSkip(Lh11;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/element/BoxProvider;LXB;I)Lh11;

    move-result-object v1

    .line 68
    invoke-static {v14}, Lcom/adapty/ui/internal/ui/ModifierKt;->getCaptureExpand(Lcom/adapty/ui/internal/ui/element/ShadowProvider;)F

    move-result v2

    invoke-static {v1, v13, v2}, Lcom/adapty/ui/internal/ui/ModifierKt;->blurOrSkip-wH6b6FI(Lh11;Lcom/adapty/ui/internal/ui/element/BlurProvider;F)Lh11;

    move-result-object v13

    const/16 v19, 0x4

    const/16 v20, 0x0

    const/16 v16, 0x0

    .line 69
    invoke-static/range {v13 .. v20}, Lcom/adapty/ui/internal/ui/ModifierKt;->shadowOrSkip$default(Lh11;Lcom/adapty/ui/internal/ui/element/ShadowProvider;LAS1;FLcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;ILjava/lang/Object;)Lh11;

    move-result-object v1

    .line 70
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getMain$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    invoke-interface {v2}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v2

    const/16 v5, 0x40

    const/4 v6, 0x2

    move-object/from16 v4, p1

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/ModifierKt;->backgroundOrSkip(Lh11;Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;LXB;II)Lh11;

    move-result-object v1

    move-object v5, v4

    .line 71
    invoke-interface {v11, v9, v1}, Lcom/adapty/ui/internal/ui/element/UIElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object v1

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 72
    invoke-interface {v1, v5, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getOverlays$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 74
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_11

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/element/OverlayItem;

    .line 75
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v12, :cond_d

    .line 76
    invoke-static {v10}, Lvk;->d(LfC;)Lt31;

    move-result-object v3

    .line 77
    :cond_d
    check-cast v3, Ls31;

    .line 78
    sget-object v16, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$2$2$2;->INSTANCE:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$2$2$2;

    const/16 v17, 0x1c

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object v11, v12

    move-object v12, v3

    move-object v3, v11

    move-object/from16 v11, v21

    invoke-static/range {v11 .. v17}, Ls81;->p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;

    move-result-object v4

    move/from16 v6, p2

    .line 79
    invoke-static {v6, v7}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v8

    .line 80
    invoke-static {v5}, Lrh0;->y(LXB;)I

    move-result v12

    .line 81
    invoke-virtual {v10}, LfC;->l()Lsn1;

    move-result-object v13

    .line 82
    invoke-static {v5, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    .line 83
    sget-object v14, LUB;->S8:LTB;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    sget-object v14, LTB;->b:LQC;

    .line 85
    invoke-virtual {v10}, LfC;->c0()V

    .line 86
    iget-boolean v15, v10, LfC;->S:Z

    if-eqz v15, :cond_e

    .line 87
    invoke-virtual {v10, v14}, LfC;->k(Lte0;)V

    goto :goto_7

    .line 88
    :cond_e
    invoke-virtual {v10}, LfC;->m0()V

    .line 89
    :goto_7
    sget-object v14, LTB;->f:LAb;

    .line 90
    invoke-static {v5, v8, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 91
    sget-object v8, LTB;->e:LAb;

    .line 92
    invoke-static {v5, v13, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 93
    sget-object v8, LTB;->g:LAb;

    .line 94
    iget-boolean v13, v10, LfC;->S:Z

    if-nez v13, :cond_f

    .line 95
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v13, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_10

    .line 96
    :cond_f
    invoke-static {v12, v10, v12, v8}, LLz;->s(ILfC;ILAb;)V

    .line 97
    :cond_10
    sget-object v8, LTB;->d:LAb;

    .line 98
    invoke-static {v5, v4, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 99
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/OverlayItem;->getContent$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v2

    invoke-static {v2, v9, v5, v6}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    .line 100
    invoke-virtual {v10, v0}, LfC;->p(Z)V

    move-object v12, v3

    move/from16 p2, v6

    move-object/from16 v21, v11

    goto/16 :goto_6

    .line 101
    :cond_11
    invoke-virtual {v10, v0}, LfC;->p(Z)V

    return-void
.end method
