.class final Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2$WhenMappings;
    }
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
.field final synthetic $animatedValue$delegate:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $context:Landroid/content/Context;

.field final synthetic $fillBrush:LRq;

.field final synthetic $fillColor:Lzz;

.field final synthetic $fillImage:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $imageAlignment:Lp7;

.field final synthetic $imageContentScale:LcF;

.field final synthetic $isSystemInDarkTheme:Z

.field final synthetic $shape:LSJ1;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;ZLcom/adapty/ui/internal/ui/element/LinearProgressElement;Landroid/content/Context;Ld02;Lp7;LcF;LRq;Lzz;LSJ1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;",
            ">;Z",
            "Lcom/adapty/ui/internal/ui/element/LinearProgressElement;",
            "Landroid/content/Context;",
            "Ld02;",
            "Lp7;",
            "LcF;",
            "LRq;",
            "Lzz;",
            "LSJ1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillImage:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    iput-boolean p2, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$isSystemInDarkTheme:Z

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$context:Landroid/content/Context;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$animatedValue$delegate:Ld02;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$imageAlignment:Lp7;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$imageContentScale:LcF;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillBrush:LRq;

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillColor:Lzz;

    iput-object p10, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$shape:LSJ1;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method private static final invoke$assetContent(LXq0;Lp7;LcF;LRq;Lzz;LXB;I)V
    .locals 8

    move-object v5, p5

    check-cast v5, LfC;

    const p5, 0x768d54f9

    invoke-virtual {v5, p5}, LfC;->Z(I)V

    const/4 p5, 0x0

    if-eqz p0, :cond_0

    const p3, -0x5363c79d

    invoke-virtual {v5, p3}, LfC;->Z(I)V

    sget-object v1, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    const/16 v6, 0x1b8

    const/16 v7, 0xe0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    invoke-static/range {v0 .. v7}, LC90;->e(LXq0;Lh11;Lp7;LcF;LDz;LXB;II)V

    invoke-virtual {v5, p5}, LfC;->p(Z)V

    goto :goto_0

    :cond_0
    if-eqz p3, :cond_1

    const p0, -0x5363c64d

    invoke-virtual {v5, p0}, LfC;->Z(I)V

    sget-object p0, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    const/4 p1, 0x0

    const/4 p2, 0x6

    invoke-static {p0, p3, p1, p2}, LGz0;->y(Lh11;LRq;LAS1;I)Lh11;

    move-result-object p0

    invoke-static {p0, v5, p5}, Lbq;->a(Lh11;LXB;I)V

    invoke-virtual {v5, p5}, LfC;->p(Z)V

    goto :goto_0

    :cond_1
    if-eqz p4, :cond_2

    const p0, -0x5363c5df

    invoke-virtual {v5, p0}, LfC;->Z(I)V

    sget-object p0, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    iget-wide p1, p4, Lzz;->a:J

    sget-object p3, LeM;->d:Lcl0;

    invoke-static {p0, p1, p2, p3}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object p0

    invoke-static {p0, v5, p5}, Lbq;->a(Lh11;LXB;I)V

    invoke-virtual {v5, p5}, LfC;->p(Z)V

    goto :goto_0

    :cond_2
    const p0, -0x5363c589

    invoke-virtual {v5, p0}, LfC;->Z(I)V

    invoke-virtual {v5, p5}, LfC;->p(Z)V

    :goto_0
    invoke-virtual {v5, p5}, LfC;->p(Z)V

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

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->invoke(Ljq;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljq;LXB;I)V
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    sget-object v2, LyV0;->b:LDn;

    sget-object v3, LyV0;->f:LDn;

    const-string v4, "$this$BoxWithConstraints"

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v4, p3, 0xe

    const/4 v5, 0x2

    const/4 v6, 0x4

    if-nez v4, :cond_1

    move-object/from16 v4, p2

    check-cast v4, LfC;

    invoke-virtual {v4, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    move v4, v6

    goto :goto_0

    :cond_0
    move v4, v5

    :goto_0
    or-int v4, p3, v4

    goto :goto_1

    :cond_1
    move/from16 v4, p3

    :goto_1
    and-int/lit8 v4, v4, 0x5b

    const/16 v7, 0x12

    if-ne v4, v7, :cond_3

    .line 2
    move-object/from16 v4, p2

    check-cast v4, LfC;

    invoke-virtual {v4}, LfC;->A()Z

    move-result v7

    if-nez v7, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    invoke-virtual {v4}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_2
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillImage:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;->getSource$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;

    move-result-object v4

    goto :goto_3

    :cond_4
    const/4 v4, 0x0

    :goto_3
    iget-boolean v8, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$isSystemInDarkTheme:Z

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    check-cast v1, Lkq;

    iget-wide v9, v1, Lkq;->b:J

    invoke-static {v9, v10}, LqE;->h(J)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v9, v10}, LqE;->g(J)I

    move-result v11

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    filled-new-array {v4, v8, v1, v11}, [Ljava/lang/Object;

    move-result-object v1

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillImage:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$context:Landroid/content/Context;

    const/4 v11, 0x0

    move v12, v11

    move v13, v12

    :goto_4
    if-ge v12, v6, :cond_5

    .line 5
    aget-object v14, v1, v12

    move-object/from16 v15, p2

    check-cast v15, LfC;

    invoke-virtual {v15, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v13, v14

    add-int/lit8 v12, v12, 0x1

    goto :goto_4

    .line 6
    :cond_5
    move-object/from16 v1, p2

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v13, :cond_6

    .line 7
    sget-object v13, LWB;->a:LZ81;

    if-ne v12, v13, :cond_9

    :cond_6
    if-eqz v4, :cond_8

    .line 8
    invoke-static {v9, v10}, LqE;->h(J)I

    move-result v12

    invoke-static {v9, v10}, LqE;->g(J)I

    move-result v13

    sget-object v14, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;->FIT_MAX:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;

    invoke-static {v8, v4, v12, v13, v14}, Lcom/adapty/ui/internal/utils/BitmapKt;->getBitmap(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;IILcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;)Landroid/graphics/Bitmap;

    move-result-object v4

    if-eqz v4, :cond_7

    .line 9
    new-instance v8, LG9;

    invoke-direct {v8, v4}, LG9;-><init>(Landroid/graphics/Bitmap;)V

    goto :goto_5

    :cond_7
    const/4 v8, 0x0

    :goto_5
    move-object v12, v8

    goto :goto_6

    :cond_8
    const/4 v12, 0x0

    .line 10
    :goto_6
    invoke-virtual {v1, v12}, LfC;->j0(Ljava/lang/Object;)V

    .line 11
    :cond_9
    move-object v14, v12

    check-cast v14, LXq0;

    .line 12
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getOrientation$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;

    move-result-object v4

    instance-of v4, v4, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;

    .line 13
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getClip$adapty_ui_release()Z

    move-result v8

    sget-object v12, Le11;->a:Le11;

    const-string v13, "null cannot be cast to non-null type com.adapty.ui.internal.ui.element.LinearProgressElement.Orientation.Vertical"

    const-string v15, "null cannot be cast to non-null type com.adapty.ui.internal.ui.element.LinearProgressElement.Orientation.Horizontal"

    const/4 v7, 0x1

    if-eqz v8, :cond_13

    const v5, -0x44455136

    invoke-virtual {v1, v5}, LfC;->Z(I)V

    if-eqz v4, :cond_a

    .line 14
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getOrientation$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;

    move-result-object v4

    invoke-static {v4, v15}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;->getAlign()Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    move-result-object v4

    .line 15
    new-instance v5, Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$animatedValue$delegate:Ld02;

    invoke-static {v6}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->access$invoke$lambda$3(Ld02;)F

    move-result v6

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getCornerRadius$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    move-result-object v8

    invoke-direct {v5, v6, v4, v8}, Lcom/adapty/ui/internal/ui/element/HorizontalProgressMaskShape;-><init>(FLcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;)V

    goto :goto_7

    .line 16
    :cond_a
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getOrientation$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;

    move-result-object v4

    invoke-static {v4, v13}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Vertical;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Vertical;->getAlign()Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    move-result-object v4

    .line 17
    new-instance v5, Lcom/adapty/ui/internal/ui/element/VerticalProgressMaskShape;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$animatedValue$delegate:Ld02;

    invoke-static {v6}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->access$invoke$lambda$3(Ld02;)F

    move-result v6

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getCornerRadius$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    move-result-object v8

    invoke-direct {v5, v6, v4, v8}, Lcom/adapty/ui/internal/ui/element/VerticalProgressMaskShape;-><init>(FLcom/adapty/ui/internal/ui/attributes/VerticalAlign;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;)V

    :goto_7
    if-eqz v14, :cond_b

    .line 18
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getImageAspect$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v4

    sget-object v6, Lcom/adapty/ui/internal/ui/attributes/AspectRatio;->FIT:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    if-ne v4, v6, :cond_b

    move-object v4, v14

    goto :goto_8

    :cond_b
    const/4 v4, 0x0

    :goto_8
    if-eqz v4, :cond_f

    const v2, -0x44454f13

    .line 19
    invoke-virtual {v1, v2}, LfC;->Z(I)V

    .line 20
    move-object v2, v4

    check-cast v2, LG9;

    iget-object v2, v2, LG9;->a:Landroid/graphics/Bitmap;

    .line 21
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v6

    int-to-float v6, v6

    .line 22
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v6, v2

    .line 23
    invoke-static {v12, v6, v9, v10}, Lcom/adapty/ui/internal/ui/ModifierKt;->fitImageWithinBounds-3p2s80s(Lh11;FJ)Lh11;

    move-result-object v2

    invoke-static {v2, v5}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v15

    .line 24
    sget-object v2, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    .line 25
    invoke-static {v11, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    .line 26
    iget-wide v5, v1, LfC;->T:J

    .line 27
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 28
    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v6

    .line 29
    invoke-static {v1, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    .line 30
    sget-object v8, LUB;->S8:LTB;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    sget-object v8, LTB;->b:LQC;

    .line 32
    invoke-virtual {v1}, LfC;->c0()V

    .line 33
    iget-boolean v9, v1, LfC;->S:Z

    if-eqz v9, :cond_c

    .line 34
    invoke-virtual {v1, v8}, LfC;->k(Lte0;)V

    goto :goto_9

    .line 35
    :cond_c
    invoke-virtual {v1}, LfC;->m0()V

    .line 36
    :goto_9
    sget-object v8, LTB;->f:LAb;

    .line 37
    invoke-static {v1, v3, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 38
    sget-object v3, LTB;->e:LAb;

    .line 39
    invoke-static {v1, v6, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 40
    sget-object v3, LTB;->g:LAb;

    .line 41
    iget-boolean v6, v1, LfC;->S:Z

    if-nez v6, :cond_d

    .line 42
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_e

    .line 43
    :cond_d
    invoke-static {v5, v1, v5, v3}, LLz;->s(ILfC;ILAb;)V

    .line 44
    :cond_e
    sget-object v3, LTB;->d:LAb;

    .line 45
    invoke-static {v1, v2, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/16 v20, 0x38

    const/16 v21, 0xf8

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v19, v1

    move-object v14, v4

    .line 46
    invoke-static/range {v14 .. v21}, LC90;->e(LXq0;Lh11;Lp7;LcF;LDz;LXB;II)V

    .line 47
    invoke-virtual {v1, v7}, LfC;->p(Z)V

    .line 48
    invoke-virtual {v1, v11}, LfC;->p(Z)V

    goto/16 :goto_b

    :cond_f
    const v3, -0x44454cef

    .line 49
    invoke-virtual {v1, v3}, LfC;->Z(I)V

    .line 50
    sget-object v3, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    .line 51
    invoke-static {v3, v5}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v3

    iget-object v15, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$imageAlignment:Lp7;

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$imageContentScale:LcF;

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillBrush:LRq;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillColor:Lzz;

    .line 52
    invoke-static {v11, v2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v2

    .line 53
    iget-wide v8, v1, LfC;->T:J

    .line 54
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    .line 55
    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v9

    .line 56
    invoke-static {v1, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    .line 57
    sget-object v10, LUB;->S8:LTB;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    sget-object v10, LTB;->b:LQC;

    .line 59
    invoke-virtual {v1}, LfC;->c0()V

    .line 60
    iget-boolean v12, v1, LfC;->S:Z

    if-eqz v12, :cond_10

    .line 61
    invoke-virtual {v1, v10}, LfC;->k(Lte0;)V

    goto :goto_a

    .line 62
    :cond_10
    invoke-virtual {v1}, LfC;->m0()V

    .line 63
    :goto_a
    sget-object v10, LTB;->f:LAb;

    .line 64
    invoke-static {v1, v2, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 65
    sget-object v2, LTB;->e:LAb;

    .line 66
    invoke-static {v1, v9, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 67
    sget-object v2, LTB;->g:LAb;

    .line 68
    iget-boolean v9, v1, LfC;->S:Z

    if-nez v9, :cond_11

    .line 69
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_12

    .line 70
    :cond_11
    invoke-static {v8, v1, v8, v2}, LLz;->s(ILfC;ILAb;)V

    .line 71
    :cond_12
    sget-object v2, LTB;->d:LAb;

    .line 72
    invoke-static {v1, v3, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/16 v20, 0x0

    move-object/from16 v19, v1

    move-object/from16 v16, v4

    move-object/from16 v17, v5

    move-object/from16 v18, v6

    .line 73
    invoke-static/range {v14 .. v20}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->invoke$assetContent(LXq0;Lp7;LcF;LRq;Lzz;LXB;I)V

    .line 74
    invoke-virtual {v1, v7}, LfC;->p(Z)V

    .line 75
    invoke-virtual {v1, v11}, LfC;->p(Z)V

    .line 76
    :goto_b
    invoke-virtual {v1, v11}, LfC;->p(Z)V

    return-void

    :cond_13
    const/4 v9, 0x3

    if-eqz v4, :cond_20

    const v4, -0x44454c2c

    .line 77
    invoke-virtual {v1, v4}, LfC;->Z(I)V

    .line 78
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getOrientation$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;

    move-result-object v4

    invoke-static {v4, v15}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;->getAlign()Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    move-result-object v4

    .line 79
    sget-object v10, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v4, v10, v4

    if-eq v4, v7, :cond_18

    if-eq v4, v5, :cond_17

    if-eq v4, v9, :cond_16

    if-eq v4, v6, :cond_15

    const/4 v5, 0x5

    if-ne v4, v5, :cond_14

    goto :goto_c

    .line 80
    :cond_14
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    .line 81
    :cond_15
    sget-object v3, LYI;->d:LAn;

    goto :goto_c

    .line 82
    :cond_16
    sget-object v3, LYI;->c:LAn;

    goto :goto_c

    .line 83
    :cond_17
    sget-object v3, LyV0;->g:LDn;

    goto :goto_c

    .line 84
    :cond_18
    sget-object v3, LyV0;->e:LDn;

    .line 85
    :goto_c
    sget-object v4, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    .line 86
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$shape:LSJ1;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$animatedValue$delegate:Ld02;

    iget-object v15, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$imageAlignment:Lp7;

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$imageContentScale:LcF;

    iget-object v10, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillBrush:LRq;

    iget-object v13, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillColor:Lzz;

    .line 87
    invoke-static {v11, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    .line 88
    iget-wide v7, v1, LfC;->T:J

    .line 89
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    .line 90
    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v8

    .line 91
    invoke-static {v1, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    .line 92
    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    sget-object v11, LTB;->b:LQC;

    .line 94
    invoke-virtual {v1}, LfC;->c0()V

    move-object/from16 v16, v6

    .line 95
    iget-boolean v6, v1, LfC;->S:Z

    if-eqz v6, :cond_19

    .line 96
    invoke-virtual {v1, v11}, LfC;->k(Lte0;)V

    goto :goto_d

    .line 97
    :cond_19
    invoke-virtual {v1}, LfC;->m0()V

    .line 98
    :goto_d
    sget-object v6, LTB;->f:LAb;

    .line 99
    invoke-static {v1, v3, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 100
    sget-object v3, LTB;->e:LAb;

    .line 101
    invoke-static {v1, v8, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 102
    sget-object v8, LTB;->g:LAb;

    move-object/from16 v17, v9

    .line 103
    iget-boolean v9, v1, LfC;->S:Z

    if-nez v9, :cond_1a

    .line 104
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    move-object/from16 v18, v10

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_1b

    goto :goto_e

    :cond_1a
    move-object/from16 v18, v10

    .line 105
    :goto_e
    invoke-static {v7, v1, v7, v8}, LLz;->s(ILfC;ILAb;)V

    .line 106
    :cond_1b
    sget-object v7, LTB;->d:LAb;

    .line 107
    invoke-static {v1, v4, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 108
    invoke-static/range {v16 .. v16}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->access$invoke$lambda$3(Ld02;)F

    move-result v4

    invoke-static {v12, v4}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v4

    const/high16 v9, 0x3f800000    # 1.0f

    .line 109
    invoke-static {v4, v9}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v4

    if-eqz v5, :cond_1c

    .line 110
    invoke-static {v4, v5}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v4

    :cond_1c
    const/4 v5, 0x0

    .line 111
    invoke-static {v5, v2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v2

    .line 112
    iget-wide v9, v1, LfC;->T:J

    .line 113
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 114
    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v9

    .line 115
    invoke-static {v1, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    .line 116
    invoke-virtual {v1}, LfC;->c0()V

    .line 117
    iget-boolean v10, v1, LfC;->S:Z

    if-eqz v10, :cond_1d

    .line 118
    invoke-virtual {v1, v11}, LfC;->k(Lte0;)V

    goto :goto_f

    .line 119
    :cond_1d
    invoke-virtual {v1}, LfC;->m0()V

    .line 120
    :goto_f
    invoke-static {v1, v2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 121
    invoke-static {v1, v9, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 122
    iget-boolean v2, v1, LfC;->S:Z

    if-nez v2, :cond_1e

    .line 123
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1f

    .line 124
    :cond_1e
    invoke-static {v5, v1, v5, v8}, LLz;->s(ILfC;ILAb;)V

    .line 125
    :cond_1f
    invoke-static {v1, v4, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/16 v20, 0x0

    move-object/from16 v19, v1

    move-object/from16 v16, v17

    move-object/from16 v17, v18

    move-object/from16 v18, v13

    .line 126
    invoke-static/range {v14 .. v20}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->invoke$assetContent(LXq0;Lp7;LcF;LRq;Lzz;LXB;I)V

    const/4 v2, 0x1

    .line 127
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    .line 128
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    const/4 v5, 0x0

    .line 129
    invoke-virtual {v1, v5}, LfC;->p(Z)V

    return-void

    :cond_20
    const v4, -0x4445488a

    .line 130
    invoke-virtual {v1, v4}, LfC;->Z(I)V

    .line 131
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getOrientation$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;

    move-result-object v4

    invoke-static {v4, v13}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Vertical;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Vertical;->getAlign()Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    move-result-object v4

    .line 132
    sget-object v6, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2$WhenMappings;->$EnumSwitchMapping$1:[I

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v4, v6, v4

    const/4 v6, 0x1

    if-eq v4, v6, :cond_22

    if-eq v4, v5, :cond_23

    if-ne v4, v9, :cond_21

    .line 133
    sget-object v3, LyV0;->i:LDn;

    goto :goto_10

    :cond_21
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    .line 134
    :cond_22
    sget-object v3, LyV0;->c:LDn;

    .line 135
    :cond_23
    :goto_10
    sget-object v4, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    .line 136
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$shape:LSJ1;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$animatedValue$delegate:Ld02;

    iget-object v15, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$imageAlignment:Lp7;

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$imageContentScale:LcF;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillBrush:LRq;

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->$fillColor:Lzz;

    const/4 v10, 0x0

    .line 137
    invoke-static {v10, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    .line 138
    iget-wide v10, v1, LfC;->T:J

    .line 139
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    .line 140
    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v11

    .line 141
    invoke-static {v1, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    .line 142
    sget-object v13, LUB;->S8:LTB;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    sget-object v13, LTB;->b:LQC;

    .line 144
    invoke-virtual {v1}, LfC;->c0()V

    .line 145
    iget-boolean v0, v1, LfC;->S:Z

    if-eqz v0, :cond_24

    .line 146
    invoke-virtual {v1, v13}, LfC;->k(Lte0;)V

    goto :goto_11

    .line 147
    :cond_24
    invoke-virtual {v1}, LfC;->m0()V

    .line 148
    :goto_11
    sget-object v0, LTB;->f:LAb;

    .line 149
    invoke-static {v1, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 150
    sget-object v3, LTB;->e:LAb;

    .line 151
    invoke-static {v1, v11, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 152
    sget-object v11, LTB;->g:LAb;

    move-object/from16 v16, v6

    .line 153
    iget-boolean v6, v1, LfC;->S:Z

    if-nez v6, :cond_25

    .line 154
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v17, v7

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_26

    goto :goto_12

    :cond_25
    move-object/from16 v17, v7

    .line 155
    :goto_12
    invoke-static {v10, v1, v10, v11}, LLz;->s(ILfC;ILAb;)V

    .line 156
    :cond_26
    sget-object v6, LTB;->d:LAb;

    .line 157
    invoke-static {v1, v4, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/high16 v4, 0x3f800000    # 1.0f

    .line 158
    invoke-static {v12, v4}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v4

    .line 159
    invoke-static/range {v16 .. v16}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->access$invoke$lambda$3(Ld02;)F

    move-result v7

    invoke-static {v4, v7}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v4

    if-eqz v5, :cond_27

    .line 160
    invoke-static {v4, v5}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v4

    :cond_27
    const/4 v5, 0x0

    .line 161
    invoke-static {v5, v2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v2

    move-object v5, v8

    .line 162
    iget-wide v7, v1, LfC;->T:J

    .line 163
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    .line 164
    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v8

    .line 165
    invoke-static {v1, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    .line 166
    invoke-virtual {v1}, LfC;->c0()V

    .line 167
    iget-boolean v10, v1, LfC;->S:Z

    if-eqz v10, :cond_28

    .line 168
    invoke-virtual {v1, v13}, LfC;->k(Lte0;)V

    goto :goto_13

    .line 169
    :cond_28
    invoke-virtual {v1}, LfC;->m0()V

    .line 170
    :goto_13
    invoke-static {v1, v2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 171
    invoke-static {v1, v8, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 172
    iget-boolean v0, v1, LfC;->S:Z

    if-nez v0, :cond_29

    .line 173
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2a

    .line 174
    :cond_29
    invoke-static {v7, v1, v7, v11}, LLz;->s(ILfC;ILAb;)V

    .line 175
    :cond_2a
    invoke-static {v1, v4, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/16 v20, 0x0

    move-object/from16 v19, v1

    move-object/from16 v18, v9

    move-object/from16 v16, v17

    move-object/from16 v17, v5

    .line 176
    invoke-static/range {v14 .. v20}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$2;->invoke$assetContent(LXq0;Lp7;LcF;LRq;Lzz;LXB;I)V

    const/4 v2, 0x1

    .line 177
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    .line 178
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    const/4 v5, 0x0

    .line 179
    invoke-virtual {v1, v5}, LfC;->p(Z)V

    return-void
.end method
