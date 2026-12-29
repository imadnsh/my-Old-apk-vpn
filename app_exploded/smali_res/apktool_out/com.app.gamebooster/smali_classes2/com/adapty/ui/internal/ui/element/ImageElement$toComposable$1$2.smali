.class final Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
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
.field final synthetic $colorFilter:LDz;

.field final synthetic $context:Landroid/content/Context;

.field final synthetic $image:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $isSystemInDarkTheme:Z

.field final synthetic $modifier:Lh11;

.field final synthetic $naturalSize$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/internal/ui/element/ImageElement;ZLh11;LDz;Landroid/content/Context;LV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;",
            ">;",
            "Lcom/adapty/ui/internal/ui/element/ImageElement;",
            "Z",
            "Lh11;",
            "LDz;",
            "Landroid/content/Context;",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$image:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    iput-boolean p3, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$isSystemInDarkTheme:Z

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$modifier:Lh11;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$colorFilter:LDz;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$context:Landroid/content/Context;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$naturalSize$delegate:LV31;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljq;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->invoke(Ljq;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljq;LXB;I)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "$this$BoxWithConstraints"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0xe

    const/4 v3, 0x4

    if-nez v2, :cond_1

    move-object/from16 v2, p2

    check-cast v2, LfC;

    invoke-virtual {v2, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int v2, p3, v2

    goto :goto_1

    :cond_1
    move/from16 v2, p3

    :goto_1
    and-int/lit8 v2, v2, 0x5b

    const/16 v4, 0x12

    if-ne v2, v4, :cond_3

    .line 2
    move-object/from16 v2, p2

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    invoke-virtual {v2}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_2
    check-cast v1, Lkq;

    iget-wide v1, v1, Lkq;->b:J

    invoke-static {v1, v2}, LqE;->h(J)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v1, v2}, LqE;->g(J)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$image:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    const/4 v7, 0x0

    if-eqz v6, :cond_4

    invoke-virtual {v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v6

    check-cast v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-eqz v6, :cond_4

    invoke-virtual {v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;->getSource$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;

    move-result-object v6

    if-eqz v6, :cond_4

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-static {v8, v6}, Lcom/adapty/ui/internal/ui/element/ImageElement;->access$getKey(Lcom/adapty/ui/internal/ui/element/ImageElement;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;)Ljava/lang/String;

    move-result-object v6

    goto :goto_3

    :cond_4
    move-object v6, v7

    :goto_3
    iget-boolean v8, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$isSystemInDarkTheme:Z

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    filled-new-array {v4, v5, v6, v8}, [Ljava/lang/Object;

    move-result-object v4

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$image:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$context:Landroid/content/Context;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    const/4 v9, 0x0

    move v10, v9

    :goto_4
    if-ge v9, v3, :cond_5

    .line 5
    aget-object v11, v4, v9

    move-object/from16 v12, p2

    check-cast v12, LfC;

    invoke-virtual {v12, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v10, v11

    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    .line 6
    :cond_5
    move-object/from16 v3, p2

    check-cast v3, LfC;

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v10, :cond_6

    .line 7
    sget-object v9, LWB;->a:LZ81;

    if-ne v4, v9, :cond_9

    :cond_6
    if-eqz v5, :cond_8

    .line 8
    invoke-static {v1, v2}, LqE;->h(J)I

    move-result v4

    invoke-static {v1, v2}, LqE;->g(J)I

    move-result v9

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAspectRatio$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v8

    sget-object v10, Lcom/adapty/ui/internal/ui/attributes/AspectRatio;->FIT:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    if-ne v8, v10, :cond_7

    sget-object v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;->FIT_MIN:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;

    goto :goto_5

    :cond_7
    sget-object v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;->FIT_MAX:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;

    :goto_5
    invoke-static {v6, v5, v4, v9, v8}, Lcom/adapty/ui/internal/utils/BitmapKt;->getBitmap(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;IILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;)Landroid/graphics/Bitmap;

    move-result-object v4

    if-eqz v4, :cond_8

    .line 9
    new-instance v7, LG9;

    invoke-direct {v7, v4}, LG9;-><init>(Landroid/graphics/Bitmap;)V

    .line 10
    :cond_8
    invoke-virtual {v3, v7}, LfC;->j0(Ljava/lang/Object;)V

    move-object v4, v7

    .line 11
    :cond_9
    move-object v11, v4

    check-cast v11, LXq0;

    if-nez v11, :cond_a

    return-void

    .line 12
    :cond_a
    new-instance v4, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$naturalSize$delegate:LV31;

    invoke-direct {v4, v11, v5}, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2$1;-><init>(LXq0;LV31;)V

    invoke-static {v4, v3}, LGz0;->p(Lte0;LXB;)V

    .line 13
    move-object v4, v11

    check-cast v4, LG9;

    iget-object v4, v4, LG9;->a:Landroid/graphics/Bitmap;

    .line 14
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    int-to-float v5, v5

    .line 15
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v5, v4

    .line 16
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAspectRatio$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v4

    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalContentAlignment()Ldv1;

    move-result-object v6

    .line 17
    invoke-virtual {v3, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp7;

    .line 18
    invoke-static {v4, v6}, Lcom/adapty/ui/internal/ui/attributes/AspectRatioKt;->evaluateComposeImageAlignment(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;Lp7;)Lp7;

    move-result-object v13

    .line 19
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAspectRatio$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v4

    invoke-static {v4}, Lcom/adapty/ui/internal/ui/attributes/AspectRatioKt;->toComposeContentScale(Lcom/adapty/ui/internal/ui/attributes/AspectRatio;)LcF;

    move-result-object v14

    .line 20
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$modifier:Lh11;

    .line 21
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAspectRatio$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v6

    sget-object v7, Lcom/adapty/ui/internal/ui/attributes/AspectRatio;->FIT:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    sget-object v8, Le11;->a:Le11;

    const/4 v9, 0x0

    if-ne v6, v7, :cond_b

    cmpl-float v6, v5, v9

    if-lez v6, :cond_b

    .line 22
    invoke-static {v8, v5, v1, v2}, Lcom/adapty/ui/internal/ui/ModifierKt;->fitImageWithinBounds-3p2s80s(Lh11;FJ)Lh11;

    move-result-object v1

    goto :goto_7

    .line 23
    :cond_b
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAspectRatio$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v6

    sget-object v7, Lcom/adapty/ui/internal/ui/attributes/AspectRatio;->FILL:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    const/high16 v10, 0x3f800000    # 1.0f

    if-ne v6, v7, :cond_e

    cmpl-float v6, v5, v9

    if-lez v6, :cond_e

    .line 24
    invoke-static {v1, v2}, LqE;->c(J)Z

    move-result v6

    const/4 v7, 0x1

    if-eqz v6, :cond_d

    .line 25
    invoke-static {v1, v2}, LqE;->h(J)I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v6, v5

    invoke-static {v1, v2}, LqE;->g(J)I

    move-result v1

    int-to-float v1, v1

    cmpl-float v1, v6, v1

    if-ltz v1, :cond_c

    goto :goto_6

    .line 26
    :cond_c
    sget-object v1, LyV0;->o:LBn;

    invoke-static {v8, v1, v7}, Landroidx/compose/foundation/layout/b;->u(Lh11;Ll7;Z)Lh11;

    move-result-object v1

    .line 27
    invoke-static {v1, v10}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v1

    .line 28
    invoke-static {v1, v5}, Lbz0;->l(Lh11;F)Lh11;

    move-result-object v1

    goto :goto_7

    .line 29
    :cond_d
    :goto_6
    sget-object v1, LyV0;->k:LCn;

    invoke-static {v8, v1, v7}, Landroidx/compose/foundation/layout/b;->r(Lh11;Ln7;Z)Lh11;

    move-result-object v1

    .line 30
    invoke-static {v1, v10}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v1

    .line 31
    invoke-static {v1, v5}, Lbz0;->l(Lh11;F)Lh11;

    move-result-object v1

    goto :goto_7

    .line 32
    :cond_e
    invoke-static {v8, v10}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v1

    .line 33
    invoke-static {v1, v10}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v1

    .line 34
    :goto_7
    invoke-interface {v4, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object v12

    .line 35
    iget-object v15, v0, Lcom/adapty/ui/internal/ui/element/ImageElement$toComposable$1$2;->$colorFilter:LDz;

    const/16 v17, 0x38

    const/16 v18, 0xa0

    move-object/from16 v16, v3

    .line 36
    invoke-static/range {v11 .. v18}, LC90;->e(LXq0;Lh11;Lp7;LcF;LDz;LXB;II)V

    return-void
.end method
