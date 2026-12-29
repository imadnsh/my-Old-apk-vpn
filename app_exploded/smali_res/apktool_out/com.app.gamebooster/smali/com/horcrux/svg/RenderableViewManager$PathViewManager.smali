.class Lcom/horcrux/svg/RenderableViewManager$PathViewManager;
.super Lcom/horcrux/svg/RenderableViewManager;
.source "SourceFile"

# interfaces
.implements LCx1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/horcrux/svg/RenderableViewManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "PathViewManager"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/horcrux/svg/RenderableViewManager<",
        "LNm1;",
        ">;",
        "LCx1;"
    }
.end annotation


# static fields
.field public static final REACT_CLASS:Ljava/lang/String; = "RNSVGPath"


# direct methods
.method public constructor <init>()V
    .locals 2

    sget-object v0, Lcom/horcrux/svg/VirtualViewManager$SVGClass;->RNSVGPath:Lcom/horcrux/svg/VirtualViewManager$SVGClass;

    invoke-direct {p0, v0}, Lcom/horcrux/svg/RenderableViewManager;-><init>(Lcom/horcrux/svg/VirtualViewManager$SVGClass;)V

    new-instance v0, Lkx1;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, Lkx1;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/horcrux/svg/VirtualViewManager;->mDelegate:LUn2;

    return-void
.end method


# virtual methods
.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public bridge synthetic setClipPath(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "clipPath"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setClipPath(Lcom/horcrux/svg/VirtualView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setClipRule(Landroid/view/View;I)V
    .locals 0
    .annotation runtime LwB1;
        name = "clipRule"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setClipRule(Lcom/horcrux/svg/VirtualView;I)V

    return-void
.end method

.method public bridge synthetic setColor(Landroid/view/View;Ljava/lang/Integer;)V
    .locals 0
    .annotation runtime LwB1;
        customType = "Color"
        name = "color"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setColor(Lcom/horcrux/svg/RenderableView;Ljava/lang/Integer;)V

    return-void
.end method

.method public setD(LNm1;Ljava/lang/String;)V
    .locals 29
    .annotation runtime LwB1;
        name = "d"
    .end annotation

    move-object/from16 v0, p1

    .line 2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    sput-object v1, LHP;->s:Ljava/util/ArrayList;

    .line 4
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    sput-object v1, LHP;->r:Landroid/graphics/Path;

    const/4 v2, 0x0

    if-nez p2, :cond_0

    goto/16 :goto_7

    .line 5
    :cond_0
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    move-result v1

    sput v1, LHP;->p:I

    .line 6
    sput-object p2, LHP;->q:Ljava/lang/String;

    .line 7
    sput v2, LHP;->o:I

    const/4 v1, 0x0

    .line 8
    sput v1, LHP;->t:F

    .line 9
    sput v1, LHP;->u:F

    .line 10
    sput v1, LHP;->v:F

    .line 11
    sput v1, LHP;->w:F

    .line 12
    sput v1, LHP;->x:F

    .line 13
    sput v1, LHP;->y:F

    .line 14
    sput-boolean v2, LHP;->z:Z

    const/16 v3, 0x20

    move v4, v3

    .line 15
    :cond_1
    :goto_0
    sget v5, LHP;->o:I

    sget v6, LHP;->p:I

    if-ge v5, v6, :cond_f

    .line 16
    invoke-static {}, LHP;->R()V

    .line 17
    sget v5, LHP;->o:I

    sget v6, LHP;->p:I

    if-lt v5, v6, :cond_2

    goto/16 :goto_6

    :cond_2
    const/4 v6, 0x1

    if-eq v4, v3, :cond_3

    move v7, v6

    goto :goto_1

    :cond_3
    move v7, v2

    .line 18
    :goto_1
    sget-object v8, LHP;->q:Ljava/lang/String;

    invoke-virtual {v8, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    .line 19
    const-string v8, "Unexpected character \'%c\' (i=%d, s=%s)"

    const/16 v9, 0x6d

    const/16 v10, 0x4d

    if-nez v7, :cond_5

    if-eq v5, v10, :cond_5

    if-ne v5, v9, :cond_4

    goto :goto_2

    .line 20
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 21
    invoke-static {v5}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v1

    sget v2, LHP;->o:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v3, LHP;->q:Ljava/lang/String;

    filled-new-array {v1, v2, v3}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v8, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    :goto_2
    sparse-switch v5, :sswitch_data_0

    const/16 v11, 0x30

    if-lt v5, v11, :cond_6

    const/16 v11, 0x39

    if-le v5, v11, :cond_7

    :cond_6
    const/16 v11, 0x2e

    if-eq v5, v11, :cond_7

    const/16 v11, 0x2d

    if-eq v5, v11, :cond_7

    const/16 v11, 0x2b

    if-ne v5, v11, :cond_c

    :cond_7
    if-eqz v7, :cond_c

    const/16 v5, 0x5a

    if-eq v4, v5, :cond_b

    const/16 v5, 0x7a

    if-eq v4, v5, :cond_b

    if-eq v4, v10, :cond_9

    if-ne v4, v9, :cond_8

    goto :goto_3

    :cond_8
    move v6, v2

    goto :goto_4

    .line 22
    :cond_9
    :goto_3
    invoke-static {v4}, Ljava/lang/Character;->isUpperCase(C)Z

    move-result v4

    if-eqz v4, :cond_a

    const/16 v4, 0x4c

    goto :goto_4

    :cond_a
    const/16 v4, 0x6c

    goto :goto_4

    .line 23
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    sget-object v1, LHP;->q:Ljava/lang/String;

    .line 24
    const-string v2, "Unexpected number after \'z\' (s="

    .line 25
    const-string v3, ")"

    .line 26
    invoke-static {v2, v1, v3}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 28
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 29
    invoke-static {v5}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v1

    sget v2, LHP;->o:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v3, LHP;->q:Ljava/lang/String;

    filled-new-array {v1, v2, v3}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v8, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 30
    :sswitch_0
    sget v4, LHP;->o:I

    add-int/2addr v4, v6

    sput v4, LHP;->o:I

    move v6, v2

    move v4, v5

    .line 31
    :goto_4
    invoke-static {v4}, Ljava/lang/Character;->isUpperCase(C)Z

    move-result v5

    const/high16 v7, 0x40000000    # 2.0f

    sparse-switch v4, :sswitch_data_1

    .line 32
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 33
    invoke-static {v4}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v1

    sget-object v2, LHP;->q:Ljava/lang/String;

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "Unexpected comand \'%c\' (s=%s)"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 34
    :sswitch_1
    invoke-static {}, LHP;->L()F

    move-result v7

    .line 35
    sget v8, LHP;->t:F

    add-float/2addr v8, v1

    sget v11, LHP;->u:F

    add-float/2addr v7, v11

    invoke-static {v8, v7}, LHP;->F(FF)V

    goto/16 :goto_5

    .line 36
    :sswitch_2
    invoke-static {}, LHP;->L()F

    move-result v8

    invoke-static {}, LHP;->L()F

    move-result v11

    .line 37
    sget v12, LHP;->t:F

    add-float/2addr v8, v12

    sget v13, LHP;->u:F

    add-float/2addr v11, v13

    mul-float/2addr v12, v7

    .line 38
    sget v14, LHP;->v:F

    sub-float/2addr v12, v14

    mul-float/2addr v13, v7

    .line 39
    sget v7, LHP;->w:F

    sub-float/2addr v13, v7

    .line 40
    invoke-static {v12, v13, v8, v11}, LHP;->N(FFFF)V

    goto/16 :goto_5

    .line 41
    :sswitch_3
    invoke-static {}, LHP;->L()F

    move-result v8

    invoke-static {}, LHP;->L()F

    move-result v11

    invoke-static {}, LHP;->L()F

    move-result v12

    invoke-static {}, LHP;->L()F

    move-result v13

    .line 42
    sget v14, LHP;->t:F

    add-float v17, v8, v14

    sget v8, LHP;->u:F

    add-float v18, v11, v8

    add-float v19, v12, v14

    add-float v20, v13, v8

    mul-float/2addr v14, v7

    .line 43
    sget v11, LHP;->v:F

    sub-float v15, v14, v11

    mul-float/2addr v8, v7

    .line 44
    sget v7, LHP;->w:F

    sub-float v16, v8, v7

    .line 45
    sput v17, LHP;->v:F

    .line 46
    sput v18, LHP;->w:F

    .line 47
    invoke-static/range {v15 .. v20}, LHP;->u(FFFFFF)V

    goto/16 :goto_5

    .line 48
    :sswitch_4
    invoke-static {}, LHP;->L()F

    move-result v7

    invoke-static {}, LHP;->L()F

    move-result v8

    invoke-static {}, LHP;->L()F

    move-result v11

    invoke-static {}, LHP;->L()F

    move-result v12

    .line 49
    sget v13, LHP;->t:F

    add-float/2addr v7, v13

    sget v14, LHP;->u:F

    add-float/2addr v8, v14

    add-float/2addr v11, v13

    add-float/2addr v12, v14

    invoke-static {v7, v8, v11, v12}, LHP;->N(FFFF)V

    goto/16 :goto_5

    .line 50
    :sswitch_5
    invoke-static {}, LHP;->L()F

    move-result v7

    invoke-static {}, LHP;->L()F

    move-result v8

    .line 51
    sget v11, LHP;->t:F

    add-float/2addr v7, v11

    sget v11, LHP;->u:F

    add-float/2addr v8, v11

    invoke-static {v7, v8}, LHP;->J(FF)V

    goto/16 :goto_5

    .line 52
    :sswitch_6
    invoke-static {}, LHP;->L()F

    move-result v7

    invoke-static {}, LHP;->L()F

    move-result v8

    .line 53
    sget v11, LHP;->t:F

    add-float/2addr v7, v11

    sget v11, LHP;->u:F

    add-float/2addr v8, v11

    invoke-static {v7, v8}, LHP;->F(FF)V

    goto/16 :goto_5

    .line 54
    :sswitch_7
    invoke-static {}, LHP;->L()F

    move-result v7

    .line 55
    sget v8, LHP;->t:F

    add-float/2addr v7, v8

    sget v8, LHP;->u:F

    add-float/2addr v8, v1

    invoke-static {v7, v8}, LHP;->F(FF)V

    goto/16 :goto_5

    .line 56
    :sswitch_8
    invoke-static {}, LHP;->L()F

    move-result v7

    .line 57
    invoke-static {}, LHP;->L()F

    move-result v8

    .line 58
    invoke-static {}, LHP;->L()F

    move-result v11

    .line 59
    invoke-static {}, LHP;->L()F

    move-result v12

    .line 60
    invoke-static {}, LHP;->L()F

    move-result v13

    .line 61
    invoke-static {}, LHP;->L()F

    move-result v14

    .line 62
    sget v15, LHP;->t:F

    add-float v16, v7, v15

    sget v7, LHP;->u:F

    add-float v17, v8, v7

    add-float v18, v11, v15

    add-float v19, v12, v7

    add-float v20, v13, v15

    add-float v21, v14, v7

    .line 63
    sput v18, LHP;->v:F

    .line 64
    sput v19, LHP;->w:F

    .line 65
    invoke-static/range {v16 .. v21}, LHP;->u(FFFFFF)V

    goto/16 :goto_5

    .line 66
    :sswitch_9
    invoke-static {}, LHP;->L()F

    move-result v22

    .line 67
    invoke-static {}, LHP;->L()F

    move-result v23

    .line 68
    invoke-static {}, LHP;->L()F

    move-result v24

    .line 69
    invoke-static {}, LHP;->K()Z

    move-result v25

    .line 70
    invoke-static {}, LHP;->K()Z

    move-result v26

    .line 71
    invoke-static {}, LHP;->L()F

    move-result v7

    .line 72
    invoke-static {}, LHP;->L()F

    move-result v8

    .line 73
    sget v11, LHP;->t:F

    add-float v27, v7, v11

    sget v7, LHP;->u:F

    add-float v28, v8, v7

    invoke-static/range {v22 .. v28}, LHP;->i(FFFZZFF)V

    goto/16 :goto_5

    .line 74
    :sswitch_a
    sget-boolean v7, LHP;->z:Z

    if-eqz v7, :cond_d

    .line 75
    sget v7, LHP;->x:F

    sput v7, LHP;->t:F

    .line 76
    sget v7, LHP;->y:F

    sput v7, LHP;->u:F

    .line 77
    sput-boolean v2, LHP;->z:Z

    .line 78
    sget-object v7, LHP;->r:Landroid/graphics/Path;

    invoke-virtual {v7}, Landroid/graphics/Path;->close()V

    .line 79
    sget-object v7, LHP;->s:Ljava/util/ArrayList;

    new-instance v8, Lom1;

    new-instance v11, LHp1;

    sget v12, LHP;->t:F

    float-to-double v12, v12

    sget v14, LHP;->u:F

    float-to-double v14, v14

    invoke-direct {v11, v12, v13, v14, v15}, LHp1;-><init>(DD)V

    filled-new-array {v11}, [LHp1;

    move-result-object v11

    const/4 v12, 0x5

    invoke-direct {v8, v12, v11}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_5

    .line 80
    :sswitch_b
    sget v7, LHP;->t:F

    invoke-static {}, LHP;->L()F

    move-result v8

    invoke-static {v7, v8}, LHP;->F(FF)V

    goto/16 :goto_5

    .line 81
    :sswitch_c
    invoke-static {}, LHP;->L()F

    move-result v8

    invoke-static {}, LHP;->L()F

    move-result v11

    .line 82
    sget v12, LHP;->t:F

    mul-float/2addr v12, v7

    sget v13, LHP;->v:F

    sub-float/2addr v12, v13

    .line 83
    sget v13, LHP;->u:F

    mul-float/2addr v13, v7

    sget v7, LHP;->w:F

    sub-float/2addr v13, v7

    .line 84
    invoke-static {v12, v13, v8, v11}, LHP;->N(FFFF)V

    goto/16 :goto_5

    .line 85
    :sswitch_d
    invoke-static {}, LHP;->L()F

    move-result v16

    invoke-static {}, LHP;->L()F

    move-result v17

    invoke-static {}, LHP;->L()F

    move-result v18

    invoke-static {}, LHP;->L()F

    move-result v19

    .line 86
    sget v8, LHP;->t:F

    mul-float/2addr v8, v7

    sget v11, LHP;->v:F

    sub-float v14, v8, v11

    .line 87
    sget v8, LHP;->u:F

    mul-float/2addr v8, v7

    sget v7, LHP;->w:F

    sub-float v15, v8, v7

    .line 88
    sput v16, LHP;->v:F

    .line 89
    sput v17, LHP;->w:F

    .line 90
    invoke-static/range {v14 .. v19}, LHP;->u(FFFFFF)V

    goto/16 :goto_5

    .line 91
    :sswitch_e
    invoke-static {}, LHP;->L()F

    move-result v7

    invoke-static {}, LHP;->L()F

    move-result v8

    invoke-static {}, LHP;->L()F

    move-result v11

    invoke-static {}, LHP;->L()F

    move-result v12

    .line 92
    invoke-static {v7, v8, v11, v12}, LHP;->N(FFFF)V

    goto :goto_5

    .line 93
    :sswitch_f
    invoke-static {}, LHP;->L()F

    move-result v7

    invoke-static {}, LHP;->L()F

    move-result v8

    invoke-static {v7, v8}, LHP;->J(FF)V

    goto :goto_5

    .line 94
    :sswitch_10
    invoke-static {}, LHP;->L()F

    move-result v7

    invoke-static {}, LHP;->L()F

    move-result v8

    invoke-static {v7, v8}, LHP;->F(FF)V

    goto :goto_5

    .line 95
    :sswitch_11
    invoke-static {}, LHP;->L()F

    move-result v7

    sget v8, LHP;->u:F

    invoke-static {v7, v8}, LHP;->F(FF)V

    goto :goto_5

    .line 96
    :sswitch_12
    invoke-static {}, LHP;->L()F

    move-result v11

    .line 97
    invoke-static {}, LHP;->L()F

    move-result v12

    .line 98
    invoke-static {}, LHP;->L()F

    move-result v13

    .line 99
    invoke-static {}, LHP;->L()F

    move-result v14

    .line 100
    invoke-static {}, LHP;->L()F

    move-result v15

    .line 101
    invoke-static {}, LHP;->L()F

    move-result v16

    .line 102
    sput v13, LHP;->v:F

    .line 103
    sput v14, LHP;->w:F

    .line 104
    invoke-static/range {v11 .. v16}, LHP;->u(FFFFFF)V

    goto :goto_5

    .line 105
    :sswitch_13
    invoke-static {}, LHP;->L()F

    move-result v17

    .line 106
    invoke-static {}, LHP;->L()F

    move-result v18

    .line 107
    invoke-static {}, LHP;->L()F

    move-result v19

    .line 108
    invoke-static {}, LHP;->K()Z

    move-result v20

    .line 109
    invoke-static {}, LHP;->K()Z

    move-result v21

    .line 110
    invoke-static {}, LHP;->L()F

    move-result v22

    .line 111
    invoke-static {}, LHP;->L()F

    move-result v23

    .line 112
    invoke-static/range {v17 .. v23}, LHP;->i(FFFZZFF)V

    :cond_d
    :goto_5
    if-eqz v6, :cond_1

    if-eqz v5, :cond_e

    move v4, v10

    goto/16 :goto_0

    :cond_e
    move v4, v9

    goto/16 :goto_0

    .line 113
    :cond_f
    :goto_6
    sget-object v1, LHP;->r:Landroid/graphics/Path;

    .line 114
    :goto_7
    iput-object v1, v0, LNm1;->a:Landroid/graphics/Path;

    .line 115
    sget-object v1, LHP;->s:Ljava/util/ArrayList;

    iput-object v1, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    .line 116
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_10
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_11

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lom1;

    .line 117
    iget-object v3, v3, Lom1;->b:[LHp1;

    array-length v4, v3

    move v5, v2

    :goto_8
    if-ge v5, v4, :cond_10

    aget-object v6, v3, v5

    .line 118
    iget-wide v7, v6, LHp1;->a:D

    iget v9, v0, Lcom/horcrux/svg/VirtualView;->mScale:F

    float-to-double v9, v9

    mul-double/2addr v7, v9

    iput-wide v7, v6, LHp1;->a:D

    .line 119
    iget-wide v7, v6, LHp1;->b:D

    mul-double/2addr v7, v9

    iput-wide v7, v6, LHp1;->b:D

    add-int/lit8 v5, v5, 0x1

    goto :goto_8

    .line 120
    :cond_11
    invoke-virtual {v0}, Lcom/horcrux/svg/VirtualView;->invalidate()V

    return-void

    :sswitch_data_0
    .sparse-switch
        0x41 -> :sswitch_0
        0x43 -> :sswitch_0
        0x48 -> :sswitch_0
        0x4c -> :sswitch_0
        0x4d -> :sswitch_0
        0x51 -> :sswitch_0
        0x53 -> :sswitch_0
        0x54 -> :sswitch_0
        0x56 -> :sswitch_0
        0x5a -> :sswitch_0
        0x61 -> :sswitch_0
        0x63 -> :sswitch_0
        0x68 -> :sswitch_0
        0x6c -> :sswitch_0
        0x6d -> :sswitch_0
        0x71 -> :sswitch_0
        0x73 -> :sswitch_0
        0x74 -> :sswitch_0
        0x76 -> :sswitch_0
        0x7a -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        0x41 -> :sswitch_13
        0x43 -> :sswitch_12
        0x48 -> :sswitch_11
        0x4c -> :sswitch_10
        0x4d -> :sswitch_f
        0x51 -> :sswitch_e
        0x53 -> :sswitch_d
        0x54 -> :sswitch_c
        0x56 -> :sswitch_b
        0x5a -> :sswitch_a
        0x61 -> :sswitch_9
        0x63 -> :sswitch_8
        0x68 -> :sswitch_7
        0x6c -> :sswitch_6
        0x6d -> :sswitch_5
        0x71 -> :sswitch_4
        0x73 -> :sswitch_3
        0x74 -> :sswitch_2
        0x76 -> :sswitch_1
        0x7a -> :sswitch_a
    .end sparse-switch
.end method

.method public bridge synthetic setD(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "d"
    .end annotation

    .line 1
    check-cast p1, LNm1;

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager$PathViewManager;->setD(LNm1;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setDisplay(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "display"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setDisplay(Lcom/horcrux/svg/VirtualView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setFill(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LwB1;
        name = "fill"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setFill(Lcom/horcrux/svg/RenderableView;Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public bridge synthetic setFillOpacity(Landroid/view/View;F)V
    .locals 0
    .annotation runtime LwB1;
        defaultFloat = 1.0f
        name = "fillOpacity"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setFillOpacity(Lcom/horcrux/svg/RenderableView;F)V

    return-void
.end method

.method public bridge synthetic setFillRule(Landroid/view/View;I)V
    .locals 0
    .annotation runtime LwB1;
        defaultInt = 0x1
        name = "fillRule"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setFillRule(Lcom/horcrux/svg/RenderableView;I)V

    return-void
.end method

.method public bridge synthetic setFilter(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "filter"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setFilter(Lcom/horcrux/svg/RenderableView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setMarkerEnd(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "markerEnd"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setMarkerEnd(Lcom/horcrux/svg/VirtualView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setMarkerMid(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "markerMid"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setMarkerMid(Lcom/horcrux/svg/VirtualView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setMarkerStart(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "markerStart"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setMarkerStart(Lcom/horcrux/svg/VirtualView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setMask(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "mask"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setMask(Lcom/horcrux/svg/VirtualView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setMatrix(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setMatrix(Lcom/horcrux/svg/VirtualView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic setName(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "name"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setName(Lcom/horcrux/svg/VirtualView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setOpacity(Landroid/view/View;F)V
    .locals 0
    .annotation runtime LwB1;
        defaultFloat = 1.0f
        name = "opacity"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setOpacity(Lcom/horcrux/svg/VirtualView;F)V

    return-void
.end method

.method public bridge synthetic setPointerEvents(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "pointerEvents"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setPointerEvents(Lcom/horcrux/svg/VirtualView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setPropList(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0
    .annotation runtime LwB1;
        name = "propList"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setPropList(Lcom/horcrux/svg/RenderableView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic setResponsible(Landroid/view/View;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "responsible"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/VirtualView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/VirtualViewManager;->setResponsible(Lcom/horcrux/svg/VirtualView;Z)V

    return-void
.end method

.method public bridge synthetic setStroke(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LwB1;
        name = "stroke"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setStroke(Lcom/horcrux/svg/RenderableView;Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public bridge synthetic setStrokeDasharray(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LwB1;
        name = "strokeDasharray"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setStrokeDasharray(Lcom/horcrux/svg/RenderableView;Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public bridge synthetic setStrokeDashoffset(Landroid/view/View;F)V
    .locals 0
    .annotation runtime LwB1;
        name = "strokeDashoffset"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setStrokeDashoffset(Lcom/horcrux/svg/RenderableView;F)V

    return-void
.end method

.method public bridge synthetic setStrokeLinecap(Landroid/view/View;I)V
    .locals 0
    .annotation runtime LwB1;
        defaultInt = 0x1
        name = "strokeLinecap"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setStrokeLinecap(Lcom/horcrux/svg/RenderableView;I)V

    return-void
.end method

.method public bridge synthetic setStrokeLinejoin(Landroid/view/View;I)V
    .locals 0
    .annotation runtime LwB1;
        defaultInt = 0x1
        name = "strokeLinejoin"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setStrokeLinejoin(Lcom/horcrux/svg/RenderableView;I)V

    return-void
.end method

.method public bridge synthetic setStrokeMiterlimit(Landroid/view/View;F)V
    .locals 0
    .annotation runtime LwB1;
        defaultFloat = 4.0f
        name = "strokeMiterlimit"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setStrokeMiterlimit(Lcom/horcrux/svg/RenderableView;F)V

    return-void
.end method

.method public bridge synthetic setStrokeOpacity(Landroid/view/View;F)V
    .locals 0
    .annotation runtime LwB1;
        defaultFloat = 1.0f
        name = "strokeOpacity"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setStrokeOpacity(Lcom/horcrux/svg/RenderableView;F)V

    return-void
.end method

.method public bridge synthetic setStrokeWidth(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LwB1;
        name = "strokeWidth"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setStrokeWidth(Lcom/horcrux/svg/RenderableView;Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public bridge synthetic setVectorEffect(Landroid/view/View;I)V
    .locals 0
    .annotation runtime LwB1;
        name = "vectorEffect"
    .end annotation

    check-cast p1, Lcom/horcrux/svg/RenderableView;

    invoke-super {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager;->setVectorEffect(Lcom/horcrux/svg/RenderableView;I)V

    return-void
.end method
