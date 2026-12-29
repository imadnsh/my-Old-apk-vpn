.class public abstract Lbv2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LwB;

.field public static final b:LwB;

.field public static final c:LGs2;

.field public static final d:LGs2;

.field public static final e:LGs2;

.field public static final f:LGs2;

.field public static final g:[F

.field public static final h:[Ljava/lang/StackTraceElement;

.field public static final i:LTk1;

.field public static final j:Ljava/lang/Object;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LEg;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, LEg;-><init>(I)V

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, -0x147c695f

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, Lbv2;->a:LwB;

    new-instance v0, LEg;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, LEg;-><init>(I)V

    new-instance v1, LwB;

    const v3, 0x60a606c2

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, Lbv2;->b:LwB;

    new-instance v0, LGs2;

    const v1, 0x3e9ec02f    # 0.31006f

    const v3, 0x3ea1dfb9    # 0.31616f

    invoke-direct {v0, v1, v3}, LGs2;-><init>(FF)V

    sput-object v0, Lbv2;->c:LGs2;

    new-instance v0, LGs2;

    const v1, 0x3eb0fba9

    const v3, 0x3eb78d50    # 0.3585f

    invoke-direct {v0, v1, v3}, LGs2;-><init>(FF)V

    sput-object v0, Lbv2;->d:LGs2;

    new-instance v0, LGs2;

    const v1, 0x3ea4b33e    # 0.32168f

    const v3, 0x3eace315    # 0.33767f

    invoke-direct {v0, v1, v3}, LGs2;-><init>(FF)V

    sput-object v0, Lbv2;->e:LGs2;

    new-instance v0, LGs2;

    const v1, 0x3ea01b86

    const v3, 0x3ea8754f    # 0.32902f

    invoke-direct {v0, v1, v3}, LGs2;-><init>(FF)V

    sput-object v0, Lbv2;->f:LGs2;

    const/4 v0, 0x3

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, Lbv2;->g:[F

    new-array v0, v2, [Ljava/lang/StackTraceElement;

    sput-object v0, Lbv2;->h:[Ljava/lang/StackTraceElement;

    new-instance v0, LTk1;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LTk1;-><init>(I)V

    sput-object v0, Lbv2;->i:LTk1;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lbv2;->j:Ljava/lang/Object;

    return-void

    nop

    :array_0
    .array-data 4
        0x3f76d699    # 0.964212f
        0x3f800000    # 1.0f
        0x3f533f85
    .end array-data
.end method

.method public static A(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    sub-int/2addr v0, v1

    if-ltz v0, :cond_2

    const/4 v1, 0x1

    if-gt v0, v1, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    add-int/2addr v2, v1

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_1

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-le v2, v1, :cond_0

    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Invalid input received"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;
    .locals 1

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lkotlin/Pair;

    move-result-object p0

    invoke-static {p0}, LfW0;->i0([Lkotlin/Pair;)Ljava/util/HashMap;

    move-result-object p0

    return-object p0
.end method

.method public static final C(Ljava/lang/String;Ljava/io/Serializable;Ljava/lang/String;Ljava/io/Serializable;Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;
    .locals 1

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p0, Lkotlin/Pair;

    invoke-direct {p0, p2, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lkotlin/Pair;

    invoke-direct {p1, p4, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, p0, p1}, [Lkotlin/Pair;

    move-result-object p0

    invoke-static {p0}, LfW0;->i0([Lkotlin/Pair;)Ljava/util/HashMap;

    move-result-object p0

    return-object p0
.end method

.method public static final D(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;
    .locals 2

    new-instance v0, Lkotlin/Pair;

    const-string v1, "bubbled"

    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p0, Lkotlin/Pair;

    const-string v1, "captured"

    invoke-direct {p0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, p0}, [Lkotlin/Pair;

    move-result-object p0

    invoke-static {p0}, LfW0;->i0([Lkotlin/Pair;)Ljava/util/HashMap;

    move-result-object p0

    return-object p0
.end method

.method public static final G(Lte0;LXB;I)LYa;
    .locals 3

    sget-object p2, LP8;->f:LD02;

    check-cast p1, LfC;

    invoke-virtual {p1, p2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/view/View;

    invoke-virtual {p1, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LWB;->a:LZ81;

    if-nez v0, :cond_0

    if-ne v1, v2, :cond_1

    :cond_0
    new-instance v1, LYa;

    const/4 v0, 0x0

    invoke-direct {v1, p2, v0, p0}, LYa;-><init>(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lte0;)V

    invoke-virtual {p1, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast v1, LYa;

    invoke-virtual {p1, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p0, :cond_2

    if-ne p2, v2, :cond_3

    :cond_2
    new-instance p2, LTa;

    const/4 p0, 0x3

    invoke-direct {p2, v1, p0}, LTa;-><init>(LYa;I)V

    invoke-virtual {p1, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast p2, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, p2, p1}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    return-object v1
.end method

.method public static H(Ljava/lang/String;LT41;Lkotlin/jvm/functions/Function1;LuF;I)LXq1;
    .locals 1

    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_1

    sget-object p2, LLj1;->s:LLj1;

    :cond_1
    and-int/lit8 p4, p4, 0x8

    if-eqz p4, :cond_2

    sget-object p3, LJU;->a:LAP;

    sget-object p3, LIO;->b:LIO;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p4

    invoke-virtual {p3, p4}, Lr0;->plus(LHG;)LHG;

    move-result-object p3

    invoke-static {p3}, LZI;->b(LHG;)LuF;

    move-result-object p3

    :cond_2
    new-instance p4, LXq1;

    invoke-direct {p4, p0, p1, p2, p3}, LXq1;-><init>(Ljava/lang/String;LT41;Lkotlin/jvm/functions/Function1;LSG;)V

    return-object p4
.end method

.method public static I(ILandroidx/media3/common/util/ParsableByteArray;)I
    .locals 0

    packed-switch p0, :pswitch_data_0

    const/4 p0, -0x1

    return p0

    :pswitch_0
    add-int/lit8 p0, p0, -0x8

    const/16 p1, 0x100

    shl-int p0, p1, p0

    return p0

    :pswitch_1
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result p0

    add-int/lit8 p0, p0, 0x1

    return p0

    :pswitch_2
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result p0

    add-int/lit8 p0, p0, 0x1

    return p0

    :pswitch_3
    add-int/lit8 p0, p0, -0x2

    const/16 p1, 0x240

    shl-int p0, p1, p0

    return p0

    :pswitch_4
    const/16 p0, 0xc0

    return p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final J(Landroid/view/View;)V
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/View;->setTranslationY(F)V

    return-void
.end method

.method public static final K(JJ)J
    .locals 5

    const/16 v0, 0x20

    shr-long v1, p0, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    shr-long v2, p2, v0

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    mul-float/2addr v2, v1

    const-wide v3, 0xffffffffL

    and-long/2addr p0, v3

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    and-long p1, p2, v3

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    mul-float/2addr p1, p0

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p2, p0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    shl-long/2addr p2, v0

    and-long/2addr p0, v3

    or-long/2addr p0, p2

    return-wide p0
.end method

.method public static final L(LCx0;)Landroid/graphics/Rect;
    .locals 4

    new-instance v0, Landroid/graphics/Rect;

    iget v1, p0, LCx0;->a:I

    iget v2, p0, LCx0;->b:I

    iget v3, p0, LCx0;->c:I

    iget p0, p0, LCx0;->d:I

    invoke-direct {v0, v1, v2, v3, p0}, Landroid/graphics/Rect;-><init>(IIII)V

    return-object v0
.end method

.method public static final M(LiE1;)Landroid/graphics/RectF;
    .locals 4

    new-instance v0, Landroid/graphics/RectF;

    iget v1, p0, LiE1;->a:F

    iget v2, p0, LiE1;->b:F

    iget v3, p0, LiE1;->c:F

    iget p0, p0, LiE1;->d:F

    invoke-direct {v0, v1, v2, v3, p0}, Landroid/graphics/RectF;-><init>(FFFF)V

    return-object v0
.end method

.method public static final N(Landroid/graphics/Rect;)LiE1;
    .locals 4

    new-instance v0, LiE1;

    iget v1, p0, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    iget v2, p0, Landroid/graphics/Rect;->top:I

    int-to-float v2, v2

    iget v3, p0, Landroid/graphics/Rect;->right:I

    int-to-float v3, v3

    iget p0, p0, Landroid/graphics/Rect;->bottom:I

    int-to-float p0, p0

    invoke-direct {v0, v1, v2, v3, p0}, LiE1;-><init>(FFFF)V

    return-object v0
.end method

.method public static final O(Landroid/graphics/RectF;)LiE1;
    .locals 4

    new-instance v0, LiE1;

    iget v1, p0, Landroid/graphics/RectF;->left:F

    iget v2, p0, Landroid/graphics/RectF;->top:F

    iget v3, p0, Landroid/graphics/RectF;->right:F

    iget p0, p0, Landroid/graphics/RectF;->bottom:F

    invoke-direct {v0, v1, v2, v3, p0}, LiE1;-><init>(FFFF)V

    return-object v0
.end method

.method public static P(Lkotlin/jvm/functions/Function1;)LBR;
    .locals 1

    const-string v0, "changeOptions"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LER;

    invoke-direct {v0}, LER;-><init>()V

    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p0, 0x1

    iput-boolean p0, v0, LER;->a:Z

    new-instance p0, LBR;

    invoke-direct {p0, v0}, LBR;-><init>(LER;)V

    return-object p0
.end method

.method public static Q(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "completion"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, LyF;->getContext()LHG;

    move-result-object v0

    sget-object v1, Lp00;->a:Lp00;

    if-ne v0, v1, :cond_0

    new-instance v0, Lez0;

    invoke-direct {v0, p2}, LgI1;-><init>(LyF;)V

    goto :goto_0

    :cond_0
    new-instance v1, Lfz0;

    invoke-direct {v1, p2, v0}, LAF;-><init>(LyF;LHG;)V

    move-object v0, v1

    :goto_0
    const/4 p2, 0x2

    invoke-static {p2, p0}, LCg2;->p(ILjava/lang/Object;)V

    invoke-interface {p0, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final a(LXk1;Lh11;Ltk1;Lwk1;IFLCn;LGW1;ZLs71;LMW1;Ls9;LwB;LXB;I)V
    .locals 20

    move-object/from16 v1, p0

    move/from16 v0, p14

    move-object/from16 v13, p13

    check-cast v13, LfC;

    const v2, 0x6eeaae29

    invoke-virtual {v13, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v0, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v13, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v0

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    and-int/lit8 v4, v0, 0x30

    if-nez v4, :cond_3

    move-object/from16 v4, p1

    invoke-virtual {v13, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v2, v5

    goto :goto_3

    :cond_3
    move-object/from16 v4, p1

    :goto_3
    and-int/lit16 v5, v0, 0x180

    if-nez v5, :cond_5

    move-object/from16 v5, p2

    invoke-virtual {v13, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_4

    :cond_4
    const/16 v6, 0x80

    :goto_4
    or-int/2addr v2, v6

    goto :goto_5

    :cond_5
    move-object/from16 v5, p2

    :goto_5
    and-int/lit16 v6, v0, 0xc00

    move-object/from16 v8, p3

    if-nez v6, :cond_7

    invoke-virtual {v13, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    const/16 v6, 0x800

    goto :goto_6

    :cond_6
    const/16 v6, 0x400

    :goto_6
    or-int/2addr v2, v6

    :cond_7
    and-int/lit16 v6, v0, 0x6000

    if-nez v6, :cond_9

    move/from16 v6, p4

    invoke-virtual {v13, v6}, LfC;->d(I)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v7, 0x4000

    goto :goto_7

    :cond_8
    const/16 v7, 0x2000

    :goto_7
    or-int/2addr v2, v7

    goto :goto_8

    :cond_9
    move/from16 v6, p4

    :goto_8
    const/high16 v7, 0x30000

    and-int v9, v0, v7

    if-nez v9, :cond_b

    move/from16 v9, p5

    invoke-virtual {v13, v9}, LfC;->c(F)Z

    move-result v10

    if-eqz v10, :cond_a

    const/high16 v10, 0x20000

    goto :goto_9

    :cond_a
    const/high16 v10, 0x10000

    :goto_9
    or-int/2addr v2, v10

    goto :goto_a

    :cond_b
    move/from16 v9, p5

    :goto_a
    const/high16 v10, 0x180000

    and-int/2addr v10, v0

    if-nez v10, :cond_d

    move-object/from16 v10, p6

    invoke-virtual {v13, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_c

    const/high16 v11, 0x100000

    goto :goto_b

    :cond_c
    const/high16 v11, 0x80000

    :goto_b
    or-int/2addr v2, v11

    goto :goto_c

    :cond_d
    move-object/from16 v10, p6

    :goto_c
    const/high16 v11, 0xc00000

    and-int/2addr v11, v0

    if-nez v11, :cond_e

    const/high16 v11, 0x400000

    or-int/2addr v2, v11

    :cond_e
    const/high16 v11, 0x6000000

    and-int/2addr v11, v0

    if-nez v11, :cond_10

    move/from16 v11, p8

    invoke-virtual {v13, v11}, LfC;->g(Z)Z

    move-result v12

    if-eqz v12, :cond_f

    const/high16 v12, 0x4000000

    goto :goto_d

    :cond_f
    const/high16 v12, 0x2000000

    :goto_d
    or-int/2addr v2, v12

    goto :goto_e

    :cond_10
    move/from16 v11, p8

    :goto_e
    const/high16 v12, 0x30000000

    or-int/2addr v2, v12

    const v12, 0x12492493

    and-int/2addr v12, v2

    const v14, 0x12492492

    const/4 v15, 0x1

    const/16 v16, 0x0

    if-ne v12, v14, :cond_11

    move/from16 v12, v16

    goto :goto_f

    :cond_11
    move v12, v15

    :goto_f
    and-int/lit8 v14, v2, 0x1

    invoke-virtual {v13, v14, v12}, LfC;->O(IZ)Z

    move-result v12

    if-eqz v12, :cond_1e

    invoke-virtual {v13}, LfC;->T()V

    and-int/lit8 v12, v0, 0x1

    const v14, -0x1c00001

    if-eqz v12, :cond_13

    invoke-virtual {v13}, LfC;->y()Z

    move-result v12

    if-eqz v12, :cond_12

    goto :goto_10

    :cond_12
    invoke-virtual {v13}, LfC;->R()V

    and-int/2addr v2, v14

    move-object/from16 v3, p7

    move-object/from16 v9, p9

    move-object/from16 v11, p10

    move-object/from16 v5, p11

    goto/16 :goto_13

    :cond_13
    :goto_10
    and-int/lit8 v12, v2, 0xe

    or-int/2addr v7, v12

    new-instance v12, LNk1;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    move/from16 p13, v14

    invoke-static {v13}, LDY1;->a(LXB;)LkM;

    move-result-object v14

    sget-object v17, LOp2;->a:Ljava/lang/Object;

    int-to-float v3, v15

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    const/high16 v0, 0x43c80000    # 400.0f

    invoke-static {v0, v15, v3}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v0

    sget-object v3, LTC;->h:LD02;

    invoke-virtual {v13, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LcR;

    sget-object v15, LTC;->n:LD02;

    invoke-virtual {v13, v15}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LbJ0;

    and-int/lit8 v18, v7, 0xe

    move/from16 v19, v2

    xor-int/lit8 v2, v18, 0x6

    const/4 v4, 0x4

    if-le v2, v4, :cond_14

    invoke-virtual {v13, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_15

    :cond_14
    and-int/lit8 v2, v7, 0x6

    if-ne v2, v4, :cond_16

    :cond_15
    const/4 v2, 0x1

    goto :goto_11

    :cond_16
    move/from16 v2, v16

    :goto_11
    invoke-virtual {v13, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    invoke-virtual {v13, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    invoke-virtual {v13, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    invoke-virtual {v13, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    invoke-virtual {v13, v3}, LfC;->d(I)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LWB;->a:LZ81;

    if-nez v2, :cond_17

    if-ne v3, v4, :cond_18

    :cond_17
    new-instance v2, LqF;

    const/4 v3, 0x4

    invoke-direct {v2, v3, v1, v15}, LqF;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LsM0;

    invoke-direct {v3, v1, v2, v12}, LsM0;-><init>(LXk1;LqF;LNk1;)V

    sget v2, LKW1;->a:F

    new-instance v2, LGW1;

    invoke-direct {v2, v3, v14, v0}, LGW1;-><init>(LLW1;LkM;LMY1;)V

    invoke-virtual {v13, v2}, LfC;->j0(Ljava/lang/Object;)V

    move-object v3, v2

    :cond_18
    move-object v0, v3

    check-cast v0, LGW1;

    and-int v2, v19, p13

    sget-object v3, LFg1;->a:LFg1;

    and-int/lit8 v3, v19, 0xe

    or-int/lit16 v3, v3, 0x1b0

    and-int/lit8 v7, v3, 0xe

    xor-int/lit8 v7, v7, 0x6

    const/4 v12, 0x4

    if-le v7, v12, :cond_19

    invoke-virtual {v13, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1a

    :cond_19
    and-int/lit8 v3, v3, 0x6

    if-ne v3, v12, :cond_1b

    :cond_1a
    const/4 v15, 0x1

    goto :goto_12

    :cond_1b
    move/from16 v15, v16

    :goto_12
    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v15, :cond_1c

    if-ne v3, v4, :cond_1d

    :cond_1c
    new-instance v3, LnP;

    invoke-direct {v3, v1}, LnP;-><init>(LXk1;)V

    invoke-virtual {v13, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1d
    check-cast v3, LnP;

    sget-object v4, LeZ;->i:LeZ;

    invoke-static {v13}, LEj1;->a(LXB;)Ls9;

    move-result-object v7

    move-object v9, v3

    move-object v11, v4

    move-object v5, v7

    move-object v3, v0

    :goto_13
    invoke-virtual {v13}, LfC;->q()V

    sget-object v0, LFg1;->a:LFg1;

    shr-int/lit8 v0, v2, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0x6000

    shl-int/lit8 v4, v2, 0x3

    and-int/lit8 v4, v4, 0x70

    or-int/2addr v0, v4

    and-int/lit16 v4, v2, 0x380

    or-int/2addr v0, v4

    shr-int/lit8 v4, v2, 0x12

    and-int/lit16 v4, v4, 0x1c00

    or-int/2addr v0, v4

    shr-int/lit8 v4, v2, 0x6

    const/high16 v7, 0x380000

    and-int/2addr v7, v4

    or-int/2addr v0, v7

    shl-int/lit8 v7, v2, 0xc

    const/high16 v12, 0xe000000

    and-int/2addr v12, v7

    or-int/2addr v0, v12

    const/high16 v12, 0x70000000

    and-int/2addr v7, v12

    or-int v14, v0, v7

    shr-int/lit8 v0, v2, 0x9

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0xd80

    const v2, 0xe000

    and-int/2addr v2, v4

    or-int/2addr v0, v2

    const/high16 v2, 0x1b0000

    or-int v15, v0, v2

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move/from16 v7, p5

    move/from16 v4, p8

    move-object/from16 v12, p12

    invoke-static/range {v0 .. v15}, LCg2;->d(Lh11;LXk1;Ltk1;LGW1;ZLs9;IFLwk1;Ls71;LCn;LMW1;LwB;LXB;II)V

    move-object v8, v3

    move-object v12, v5

    move-object v10, v9

    goto :goto_14

    :cond_1e
    invoke-virtual {v13}, LfC;->R()V

    move-object/from16 v8, p7

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    :goto_14
    invoke-virtual {v13}, LfC;->r()LND1;

    move-result-object v15

    if-eqz v15, :cond_1f

    new-instance v0, LCk1;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v9, p8

    move-object/from16 v13, p12

    move/from16 v14, p14

    invoke-direct/range {v0 .. v14}, LCk1;-><init>(LXk1;Lh11;Ltk1;Lwk1;IFLCn;LGW1;ZLs71;LMW1;Ls9;LwB;I)V

    iput-object v0, v15, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1f
    return-void
.end method

.method public static final b(Lh11;Ldv1;LwB;LXB;I)V
    .locals 11

    sget-object v0, LCg2;->a:LwB;

    move-object v1, p3

    check-cast v1, LfC;

    const v3, -0x2a95dc91

    invoke-virtual {v1, v3}, LfC;->a0(I)LfC;

    and-int/lit8 v3, p4, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v1, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, p4

    goto :goto_1

    :cond_1
    move v3, p4

    :goto_1
    and-int/lit8 v5, p4, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v1, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v3, v5

    :cond_3
    and-int/lit16 v5, p4, 0x180

    if-nez v5, :cond_5

    invoke-virtual {v1, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v3, v5

    :cond_5
    and-int/lit16 v5, p4, 0xc00

    if-nez v5, :cond_7

    invoke-virtual {v1, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v5, 0x800

    goto :goto_4

    :cond_6
    const/16 v5, 0x400

    :goto_4
    or-int/2addr v3, v5

    :cond_7
    and-int/lit16 v5, v3, 0x493

    const/16 v7, 0x492

    if-eq v5, v7, :cond_8

    const/4 v5, 0x1

    goto :goto_5

    :cond_8
    const/4 v5, 0x0

    :goto_5
    and-int/lit8 v7, v3, 0x1

    invoke-virtual {v1, v7, v5}, LfC;->O(IZ)Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v7, LWB;->a:LZ81;

    if-ne v5, v7, :cond_9

    sget-object v5, LY81;->g:LY81;

    new-instance v7, LOl1;

    const/4 v9, 0x0

    invoke-direct {v7, v9, v5}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    invoke-virtual {v1, v7}, LfC;->j0(Ljava/lang/Object;)V

    move-object v5, v7

    :cond_9
    move-object v7, v5

    check-cast v7, LV31;

    shr-int/lit8 v3, v3, 0x6

    and-int/lit8 v3, v3, 0xe

    invoke-static {v0, v1, v3}, Lbv2;->j(LwB;LXB;I)Lbn;

    move-result-object v9

    invoke-virtual {p1, v9}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v0

    new-instance v5, Lcn;

    const/4 v10, 0x0

    move-object v6, p0

    move-object v8, p2

    invoke-direct/range {v5 .. v10}, Lcn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v3, 0x1059082f

    invoke-static {v3, v5, v1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0x38

    invoke-static {v0, v3, v1, v5}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_6

    :cond_a
    invoke-virtual {v1}, LfC;->R()V

    :goto_6
    invoke-virtual {v1}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_b

    new-instance v0, LKa;

    const/4 v5, 0x1

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LKa;-><init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_b
    return-void
.end method

.method public static final c(Lh11;LwB;LXB;I)V
    .locals 3

    check-cast p2, LfC;

    const v0, 0x7b14daa1

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    if-eq v1, v2, :cond_4

    const/4 v1, 0x1

    goto :goto_3

    :cond_4
    const/4 v1, 0x0

    :goto_3
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p2, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_5

    and-int/lit8 v1, v0, 0xe

    or-int/lit8 v1, v1, 0x30

    shl-int/lit8 v0, v0, 0x3

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v0, v1

    invoke-static {p0, p1, p2, v0}, Lbv2;->d(Lh11;LwB;LXB;I)V

    goto :goto_4

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    :goto_4
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_6

    new-instance v0, LZa;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p3, v1}, LZa;-><init>(Lh11;LwB;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final d(Lh11;LwB;LXB;I)V
    .locals 6

    check-cast p2, LfC;

    const v0, 0x2e032b74

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    const/4 v2, 0x0

    if-nez v1, :cond_3

    invoke-virtual {p2, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p3, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v3, 0x92

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v1, v3, :cond_6

    move v1, v5

    goto :goto_4

    :cond_6
    move v1, v4

    :goto_4
    and-int/2addr v0, v5

    invoke-virtual {p2, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-ne v0, v1, :cond_7

    sget-object v0, LY81;->g:LY81;

    new-instance v3, LOl1;

    invoke-direct {v3, v2, v0}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    invoke-virtual {p2, v3}, LfC;->j0(Ljava/lang/Object;)V

    move-object v0, v3

    :cond_7
    check-cast v0, LV31;

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_8

    new-instance v2, Lab;

    const/4 v1, 0x0

    invoke-direct {v2, v0, v1}, Lab;-><init>(LV31;I)V

    invoke-virtual {p2, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast v2, Lte0;

    invoke-static {v2, p2, v4}, Lbv2;->G(Lte0;LXB;I)LYa;

    move-result-object v1

    sget-object v2, Lo72;->b:LYC;

    invoke-virtual {v2, v1}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    new-instance v2, Lbb;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v0, p1, v3}, Lbb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v0, -0x115affcc

    invoke-static {v0, v2, p2}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v2, 0x38

    invoke-static {v1, v0, p2, v2}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_5

    :cond_9
    invoke-virtual {p2}, LfC;->R()V

    :goto_5
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_a

    new-instance v0, LZa;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p3, v1}, LZa;-><init>(Lh11;LwB;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public static final e(Lh11;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 3

    check-cast p2, LfC;

    const v0, -0x4d634bd0    # -1.824273E-8f

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    if-eq v1, v2, :cond_3

    const/4 v1, 0x1

    goto :goto_3

    :cond_3
    const/4 v1, 0x0

    :goto_3
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p2, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LWB;->a:LZ81;

    if-ne v1, v2, :cond_4

    new-instance v1, LY12;

    sget-object v2, LwN;->j:LwN;

    invoke-direct {v1, v2}, LY12;-><init>(Lb22;)V

    invoke-virtual {p2, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v1, LY12;

    shl-int/lit8 v0, v0, 0x3

    and-int/lit16 v0, v0, 0x3f0

    invoke-static {v1, p0, p1, p2, v0}, Lbv2;->f(LY12;Lh11;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_4

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    :goto_4
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_6

    new-instance v0, Lj9;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p3, v1}, Lj9;-><init>(Lh11;Lkotlin/jvm/functions/Function2;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final f(LY12;Lh11;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 8

    check-cast p3, LfC;

    const v0, -0x1e845847

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eq v1, v2, :cond_6

    move v1, v3

    goto :goto_4

    :cond_6
    move v1, v4

    :goto_4
    and-int/2addr v0, v3

    invoke-virtual {p3, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_b

    iget-wide v0, p3, LfC;->T:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    invoke-static {p3}, Lrh0;->L(LXB;)LdC;

    move-result-object v1

    invoke-static {p3, p1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    invoke-virtual {p3}, LfC;->l()Lsn1;

    move-result-object v5

    sget-object v6, LQC;->K:LQC;

    invoke-virtual {p3}, LfC;->c0()V

    iget-boolean v7, p3, LfC;->S:Z

    if-eqz v7, :cond_7

    invoke-virtual {p3, v6}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_7
    invoke-virtual {p3}, LfC;->m0()V

    :goto_5
    iget-object v6, p0, LY12;->c:LX12;

    invoke-static {p3, p0, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-object v6, p0, LY12;->d:LX12;

    invoke-static {p3, v1, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-object v1, p0, LY12;->e:LX12;

    invoke-static {p3, p2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LUB;->S8:LTB;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LTB;->e:LAb;

    invoke-static {p3, v5, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->h:Li3;

    invoke-static {p3, v1}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v1, LTB;->d:LAb;

    invoke-static {p3, v2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LTB;->g:LAb;

    invoke-static {p3, v0, v1}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p3, v3}, LfC;->p(Z)V

    invoke-virtual {p3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_a

    const v0, -0x4b0e8d74

    invoke-virtual {p3, v0}, LfC;->Y(I)V

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_8

    sget-object v0, LWB;->a:LZ81;

    if-ne v1, v0, :cond_9

    :cond_8
    new-instance v1, Lma;

    const/16 v0, 0x1b

    invoke-direct {v1, p0, v0}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p3, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v1, Lte0;

    invoke-static {v1, p3}, LGz0;->p(Lte0;LXB;)V

    :goto_6
    invoke-virtual {p3, v4}, LfC;->p(Z)V

    goto :goto_7

    :cond_a
    const v0, -0x4b78b857

    invoke-virtual {p3, v0}, LfC;->Y(I)V

    goto :goto_6

    :cond_b
    invoke-virtual {p3}, LfC;->R()V

    :goto_7
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_c

    new-instance v0, LBb;

    const/4 v5, 0x2

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LBb;-><init>(Ljava/lang/Object;Lh11;LGe0;II)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_c
    return-void
.end method

.method public static final g(II)J
    .locals 4

    if-ltz p0, :cond_0

    if-ltz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "start and end cannot be negative. [start: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", end: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    :goto_0
    int-to-long v0, p0

    const/16 p0, 0x20

    shl-long/2addr v0, p0

    int-to-long p0, p1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    sget v0, Lv92;->c:I

    return-wide p0
.end method

.method public static final h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V
    .locals 0

    if-eqz p1, :cond_0

    invoke-interface {p0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public static final i(Lxh1;IILjava/util/ArrayList;Lo31;IIILkotlin/jvm/functions/Function1;)Ljava/util/List;
    .locals 19

    move/from16 v0, p1

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    move/from16 v3, p5

    if-eqz p0, :cond_13

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_13

    iget v4, v2, Lo31;->b:I

    if-eqz v4, :cond_13

    sub-int v5, p2, v0

    const/4 v6, -0x1

    const/4 v7, 0x0

    if-ltz v5, :cond_3

    if-nez v4, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {v7, v4}, Lfk0;->w0(II)LBx0;

    move-result-object v4

    iget v5, v4, Lzx0;->a:I

    iget v4, v4, Lzx0;->b:I

    move v8, v6

    if-gt v5, v4, :cond_1

    :goto_0
    invoke-virtual {v2, v5}, Lo31;->c(I)I

    move-result v9

    if-gt v9, v0, :cond_1

    invoke-virtual {v2, v5}, Lo31;->c(I)I

    move-result v8

    if-eq v5, v4, :cond_1

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    if-ne v8, v6, :cond_2

    sget-object v0, Lux0;->a:Lo31;

    goto :goto_2

    :cond_2
    sget-object v0, Lux0;->a:Lo31;

    new-instance v0, Lo31;

    const/4 v4, 0x1

    invoke-direct {v0, v4}, Lo31;-><init>(I)V

    invoke-virtual {v0, v8}, Lo31;->a(I)V

    goto :goto_2

    :cond_3
    :goto_1
    sget-object v0, Lux0;->a:Lo31;

    :goto_2
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    new-instance v5, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v8

    invoke-direct {v5, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v8

    move v9, v7

    :goto_3
    if-ge v9, v8, :cond_6

    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, LIL0;

    invoke-interface {v11}, LIL0;->getIndex()I

    move-result v11

    iget-object v12, v2, Lo31;->a:[I

    iget v13, v2, Lo31;->b:I

    move v14, v7

    :goto_4
    if-ge v14, v13, :cond_5

    aget v15, v12, v14

    if-ne v15, v11, :cond_4

    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_4
    add-int/lit8 v14, v14, 0x1

    goto :goto_4

    :cond_5
    :goto_5
    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_6
    iget-object v2, v0, Lo31;->a:[I

    iget v0, v0, Lo31;->b:I

    move v8, v7

    :goto_6
    if-ge v8, v0, :cond_12

    aget v9, v2, v8

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v10

    move v11, v7

    :goto_7
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_8

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LIL0;

    invoke-interface {v12}, LIL0;->getIndex()I

    move-result v12

    if-ne v12, v9, :cond_7

    goto :goto_8

    :cond_7
    add-int/lit8 v11, v11, 0x1

    goto :goto_7

    :cond_8
    move v11, v6

    :goto_8
    if-ne v11, v6, :cond_9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    move-object/from16 v12, p8

    invoke-interface {v12, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LIL0;

    goto :goto_9

    :cond_9
    move-object/from16 v12, p8

    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LIL0;

    :goto_9
    invoke-interface {v10}, LIL0;->g()I

    move-result v13

    const/16 p0, 0x20

    if-ne v11, v6, :cond_a

    const-wide p1, 0xffffffffL

    const/high16 v11, -0x80000000

    goto :goto_b

    :cond_a
    invoke-interface {v10, v7}, LIL0;->k(I)J

    move-result-wide v17

    invoke-interface {v10}, LIL0;->f()Z

    move-result v11

    if-eqz v11, :cond_b

    const-wide p1, 0xffffffffL

    and-long v14, v17, p1

    :goto_a
    long-to-int v11, v14

    goto :goto_b

    :cond_b
    const-wide p1, 0xffffffffL

    shr-long v14, v17, p0

    goto :goto_a

    :goto_b
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v14

    move v15, v7

    :goto_c
    if-ge v15, v14, :cond_d

    invoke-virtual {v5, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v17, v16

    check-cast v17, LIL0;

    invoke-interface/range {v17 .. v17}, LIL0;->getIndex()I

    move-result v6

    if-eq v6, v9, :cond_c

    goto :goto_d

    :cond_c
    add-int/lit8 v15, v15, 0x1

    const/4 v6, -0x1

    goto :goto_c

    :cond_d
    const/16 v16, 0x0

    :goto_d
    move-object/from16 v6, v16

    check-cast v6, LIL0;

    if-eqz v6, :cond_f

    invoke-interface {v6, v7}, LIL0;->k(I)J

    move-result-wide v14

    invoke-interface {v6}, LIL0;->f()Z

    move-result v6

    if-eqz v6, :cond_e

    and-long v14, v14, p1

    :goto_e
    long-to-int v6, v14

    goto :goto_f

    :cond_e
    shr-long v14, v14, p0

    goto :goto_e

    :goto_f
    const/high16 v9, -0x80000000

    goto :goto_10

    :cond_f
    const/high16 v6, -0x80000000

    goto :goto_f

    :goto_10
    if-ne v11, v9, :cond_10

    neg-int v11, v3

    goto :goto_11

    :cond_10
    neg-int v14, v3

    invoke-static {v14, v11}, Ljava/lang/Math;->max(II)I

    move-result v11

    :goto_11
    if-eq v6, v9, :cond_11

    sub-int/2addr v6, v13

    invoke-static {v11, v6}, Ljava/lang/Math;->min(II)I

    move-result v11

    :cond_11
    invoke-interface {v10}, LIL0;->i()V

    move/from16 v6, p6

    move/from16 v9, p7

    invoke-interface {v10, v11, v6, v9}, LIL0;->j(III)V

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    const/4 v6, -0x1

    goto/16 :goto_6

    :cond_12
    return-object v4

    :cond_13
    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public static final j(LwB;LXB;I)Lbn;
    .locals 2

    and-int/lit8 v0, p2, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x4

    if-le v0, v1, :cond_0

    move-object v0, p1

    check-cast v0, LfC;

    invoke-virtual {v0, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 p2, p2, 0x6

    if-ne p2, v1, :cond_2

    :cond_1
    const/4 p2, 0x1

    goto :goto_0

    :cond_2
    const/4 p2, 0x0

    :goto_0
    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-nez p2, :cond_3

    if-ne v0, v1, :cond_4

    :cond_3
    new-instance v0, Lbn;

    invoke-direct {v0, p0}, Lbn;-><init>(LwB;)V

    invoke-virtual {p1, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v0, Lbn;

    invoke-virtual {p1, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p0, :cond_5

    if-ne p2, v1, :cond_6

    :cond_5
    new-instance p2, Lk0;

    const/16 p0, 0xa

    invoke-direct {p2, v0, p0}, Lk0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    check-cast p2, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, p2, p1}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    return-object v0
.end method

.method public static k(Ly32;[Ljava/lang/Object;)V
    .locals 4

    if-nez p1, :cond_0

    goto/16 :goto_2

    :cond_0
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_c

    aget-object v2, p1, v1

    add-int/lit8 v1, v1, 0x1

    if-nez v2, :cond_1

    invoke-interface {p0, v1}, Ly32;->a0(I)V

    goto :goto_0

    :cond_1
    instance-of v3, v2, [B

    if-eqz v3, :cond_2

    check-cast v2, [B

    invoke-interface {p0, v1, v2}, Ly32;->T(I[B)V

    goto :goto_0

    :cond_2
    instance-of v3, v2, Ljava/lang/Float;

    if-eqz v3, :cond_3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    float-to-double v2, v2

    invoke-interface {p0, v1, v2, v3}, Ly32;->q(ID)V

    goto :goto_0

    :cond_3
    instance-of v3, v2, Ljava/lang/Double;

    if-eqz v3, :cond_4

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    invoke-interface {p0, v1, v2, v3}, Ly32;->q(ID)V

    goto :goto_0

    :cond_4
    instance-of v3, v2, Ljava/lang/Long;

    if-eqz v3, :cond_5

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    invoke-interface {p0, v1, v2, v3}, Ly32;->R(IJ)V

    goto :goto_0

    :cond_5
    instance-of v3, v2, Ljava/lang/Integer;

    if-eqz v3, :cond_6

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    int-to-long v2, v2

    invoke-interface {p0, v1, v2, v3}, Ly32;->R(IJ)V

    goto :goto_0

    :cond_6
    instance-of v3, v2, Ljava/lang/Short;

    if-eqz v3, :cond_7

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->shortValue()S

    move-result v2

    int-to-long v2, v2

    invoke-interface {p0, v1, v2, v3}, Ly32;->R(IJ)V

    goto :goto_0

    :cond_7
    instance-of v3, v2, Ljava/lang/Byte;

    if-eqz v3, :cond_8

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->byteValue()B

    move-result v2

    int-to-long v2, v2

    invoke-interface {p0, v1, v2, v3}, Ly32;->R(IJ)V

    goto :goto_0

    :cond_8
    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_9

    check-cast v2, Ljava/lang/String;

    invoke-interface {p0, v1, v2}, Ly32;->J(ILjava/lang/String;)V

    goto :goto_0

    :cond_9
    instance-of v3, v2, Ljava/lang/Boolean;

    if-eqz v3, :cond_b

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_a

    const-wide/16 v2, 0x1

    goto :goto_1

    :cond_a
    const-wide/16 v2, 0x0

    :goto_1
    invoke-interface {p0, v1, v2, v3}, Ly32;->R(IJ)V

    goto/16 :goto_0

    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Cannot bind "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " at index "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_c
    :goto_2
    return-void
.end method

.method public static l(Landroidx/media3/common/util/ParsableByteArray;LH80;ILE80;)Z
    .locals 17

    move-object/from16 v0, p1

    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v2

    const/16 v4, 0x10

    ushr-long v4, v2, v4

    move/from16 v6, p2

    int-to-long v6, v6

    cmp-long v6, v4, v6

    const/4 v7, 0x0

    if-eqz v6, :cond_0

    goto/16 :goto_7

    :cond_0
    const-wide/16 v8, 0x1

    and-long/2addr v4, v8

    cmp-long v4, v4, v8

    const/4 v5, 0x1

    if-nez v4, :cond_1

    move v4, v5

    goto :goto_0

    :cond_1
    move v4, v7

    :goto_0
    const/16 v6, 0xc

    shr-long v10, v2, v6

    const-wide/16 v12, 0xf

    and-long/2addr v10, v12

    long-to-int v10, v10

    const/16 v11, 0x8

    shr-long v14, v2, v11

    and-long/2addr v14, v12

    long-to-int v11, v14

    const/4 v14, 0x4

    shr-long v14, v2, v14

    and-long/2addr v12, v14

    long-to-int v12, v12

    shr-long v13, v2, v5

    const-wide/16 v15, 0x7

    and-long/2addr v13, v15

    long-to-int v13, v13

    and-long/2addr v2, v8

    cmp-long v2, v2, v8

    if-nez v2, :cond_2

    move v2, v5

    goto :goto_1

    :cond_2
    move v2, v7

    :goto_1
    const/4 v3, 0x7

    if-gt v12, v3, :cond_3

    iget v3, v0, LH80;->g:I

    sub-int/2addr v3, v5

    if-ne v12, v3, :cond_a

    goto :goto_2

    :cond_3
    const/16 v3, 0xa

    if-gt v12, v3, :cond_a

    iget v3, v0, LH80;->g:I

    const/4 v8, 0x2

    if-ne v3, v8, :cond_a

    :goto_2
    if-nez v13, :cond_4

    goto :goto_3

    :cond_4
    iget v3, v0, LH80;->i:I

    if-ne v13, v3, :cond_a

    :goto_3
    if-nez v2, :cond_a

    :try_start_0
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/ParsableByteArray;->readUtf8EncodedLong()J

    move-result-wide v2
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v4, :cond_5

    :goto_4
    move-object/from16 v4, p3

    goto :goto_5

    :cond_5
    iget v4, v0, LH80;->b:I

    int-to-long v8, v4

    mul-long/2addr v2, v8

    goto :goto_4

    :goto_5
    iput-wide v2, v4, LE80;->a:J

    move-object/from16 v2, p0

    invoke-static {v10, v2}, Lbv2;->I(ILandroidx/media3/common/util/ParsableByteArray;)I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_a

    iget v4, v0, LH80;->b:I

    if-gt v3, v4, :cond_a

    iget v3, v0, LH80;->e:I

    if-nez v11, :cond_6

    goto :goto_6

    :cond_6
    const/16 v4, 0xb

    if-gt v11, v4, :cond_7

    iget v0, v0, LH80;->f:I

    if-ne v11, v0, :cond_a

    goto :goto_6

    :cond_7
    if-ne v11, v6, :cond_8

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v0

    mul-int/lit16 v0, v0, 0x3e8

    if-ne v0, v3, :cond_a

    goto :goto_6

    :cond_8
    const/16 v0, 0xe

    if-gt v11, v0, :cond_a

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v4

    if-ne v11, v0, :cond_9

    mul-int/lit8 v4, v4, 0xa

    :cond_9
    if-ne v4, v3, :cond_a

    :goto_6
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v0

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v3

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    sub-int/2addr v3, v5

    invoke-static {v2, v1, v3, v7}, Landroidx/media3/common/util/Util;->crc8([BIII)I

    move-result v1

    if-ne v0, v1, :cond_a

    return v5

    :catch_0
    :cond_a
    :goto_7
    return v7
.end method

.method public static final m(IJ)J
    .locals 5

    sget v0, Lv92;->c:I

    const/16 v0, 0x20

    shr-long v0, p1, v0

    long-to-int v0, v0

    const/4 v1, 0x0

    if-gez v0, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    if-le v2, p0, :cond_1

    move v2, p0

    :cond_1
    const-wide v3, 0xffffffffL

    and-long/2addr v3, p1

    long-to-int v3, v3

    if-gez v3, :cond_2

    goto :goto_1

    :cond_2
    move v1, v3

    :goto_1
    if-le v1, p0, :cond_3

    goto :goto_2

    :cond_3
    move p0, v1

    :goto_2
    if-ne v2, v0, :cond_5

    if-eq p0, v3, :cond_4

    goto :goto_3

    :cond_4
    return-wide p1

    :cond_5
    :goto_3
    invoke-static {v2, p0}, Lbv2;->g(II)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final n(Ljava/util/ArrayList;)Ljava/util/List;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Ljava/util/ArrayList;->trimToSize()V

    return-object p0

    :cond_0
    invoke-static {p0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_1
    sget-object p0, Ls00;->a:Ls00;

    return-object p0
.end method

.method public static final o(LRl2;)LWg2;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x2

    if-ne p0, v0, :cond_0

    sget-object p0, LWg2;->c:LWg2;

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    sget-object p0, LWg2;->b:LWg2;

    return-object p0

    :cond_2
    sget-object p0, LWg2;->d:LWg2;

    return-object p0
.end method

.method public static final p(Lfh0;F)Lfh0;
    .locals 2

    new-instance v0, LBG;

    new-instance v1, LJT;

    invoke-direct {v1, p1}, LJT;-><init>(F)V

    invoke-direct {v0, v1}, LBG;-><init>(LJT;)V

    invoke-interface {p0, v0}, Lfh0;->b(Lfh0;)Lfh0;

    move-result-object p0

    return-object p0
.end method

.method public static q(LyF;LyF;Lkotlin/jvm/functions/Function2;)LyF;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p2, Lkm;

    if-eqz v0, :cond_0

    check-cast p2, Lkm;

    invoke-virtual {p2, p0, p1}, Lkm;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-interface {p1}, LyF;->getContext()LHG;

    move-result-object v0

    sget-object v1, Lp00;->a:Lp00;

    if-ne v0, v1, :cond_1

    new-instance v0, Lcz0;

    invoke-direct {v0, p1, p0, p2}, Lcz0;-><init>(LyF;LyF;Lkotlin/jvm/functions/Function2;)V

    return-object v0

    :cond_1
    new-instance v1, Ldz0;

    invoke-direct {v1, p1, v0, p2, p0}, Ldz0;-><init>(LyF;LHG;Lkotlin/jvm/functions/Function2;LyF;)V

    return-object v1
.end method

.method public static final r(LkE0;Ljava/util/List;ZLjava/util/List;)LBF0;
    .locals 10

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotations"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LlE0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LlE0;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_b

    invoke-interface {v0}, LlE0;->getDescriptor()Lzx;

    move-result-object v0

    if-eqz v0, :cond_b

    invoke-interface {v0}, Lzx;->o()Lig2;

    move-result-object p0

    const-string v0, "getTypeConstructor(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v0

    const-string v2, "getParameters(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    if-ne v3, v4, :cond_a

    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result p3

    if-eqz p3, :cond_1

    sget-object p3, Ldg2;->b:LhJ1;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p3, Ldg2;->c:Ldg2;

    goto :goto_1

    :cond_1
    sget-object p3, Ldg2;->b:LhJ1;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p3, Ldg2;->c:Ldg2;

    :goto_1
    new-instance v0, LBF0;

    invoke-interface {p0}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v3

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {p1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v4, 0x0

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v6, v4, 0x1

    if-ltz v4, :cond_8

    check-cast v5, LGF0;

    iget-object v7, v5, LGF0;->b:LzF0;

    check-cast v7, LBF0;

    if-eqz v7, :cond_2

    iget-object v7, v7, LBF0;->a:LtI0;

    goto :goto_3

    :cond_2
    move-object v7, v1

    :goto_3
    iget-object v5, v5, LGF0;->a:LIF0;

    const/4 v8, -0x1

    if-nez v5, :cond_3

    move v5, v8

    goto :goto_4

    :cond_3
    sget-object v9, LmE0;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v9, v5

    :goto_4
    if-eq v5, v8, :cond_7

    const/4 v4, 0x1

    if-eq v5, v4, :cond_6

    const/4 v4, 0x2

    if-eq v5, v4, :cond_5

    const/4 v4, 0x3

    if-ne v5, v4, :cond_4

    new-instance v4, LIZ1;

    sget-object v5, LRl2;->e:LRl2;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v4, v7, v5}, LIZ1;-><init>(LtI0;LRl2;)V

    goto :goto_5

    :cond_4
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_5
    new-instance v4, LIZ1;

    sget-object v5, LRl2;->d:LRl2;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v4, v7, v5}, LIZ1;-><init>(LtI0;LRl2;)V

    goto :goto_5

    :cond_6
    new-instance v4, LIZ1;

    sget-object v5, LRl2;->c:LRl2;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v4, v7, v5}, LIZ1;-><init>(LtI0;LRl2;)V

    goto :goto_5

    :cond_7
    new-instance v5, LIZ1;

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    const-string v7, "get(...)"

    invoke-static {v4, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, LEg2;

    invoke-direct {v5, v4}, LIZ1;-><init>(LEg2;)V

    move-object v4, v5

    :goto_5
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v4, v6

    goto :goto_2

    :cond_8
    invoke-static {}, LUv2;->p0()V

    throw v1

    :cond_9
    invoke-static {p3, p0, v2, p2}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object p0

    invoke-direct {v0, p0, v1}, LBF0;-><init>(LtI0;Lte0;)V

    return-object v0

    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Class declares "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " type parameters, but "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " were provided."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_b
    new-instance p1, LpI0;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Cannot create type for an unsupported classifier: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, " ("

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final s(Landroid/content/Context;LsD;)LZu2;
    .locals 9

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lev2;

    iget-object v0, p1, LsD;->b:Ljava/util/concurrent/ExecutorService;

    invoke-direct {v4, v0}, Lev2;-><init>(Ljava/util/concurrent/ExecutorService;)V

    sget-object v0, Landroidx/work/impl/WorkDatabase;->Companion:LMu2;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "context.applicationContext"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "workTaskExecutor.serialTaskExecutor"

    iget-object v5, v4, Lev2;->a:LDQ1;

    invoke-static {v5, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p1, LsD;->c:Ltd1;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f050009

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v6

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v5, v3, v6}, LMu2;->a(Landroid/content/Context;Ljava/util/concurrent/Executor;LCy;Z)Landroidx/work/impl/WorkDatabase;

    move-result-object v5

    new-instance v6, Ljd2;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v6, v0, v4}, Ljd2;-><init>(Landroid/content/Context;Lev2;)V

    new-instance v7, Lrs1;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {v7, v0, p1, v4, v5}, Lrs1;-><init>(Landroid/content/Context;LsD;Lev2;Landroidx/work/impl/WorkDatabase;)V

    sget-object v1, Lav2;->b:Lav2;

    move-object v2, p0

    move-object v3, p1

    invoke-virtual/range {v1 .. v7}, Lav2;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;

    new-instance v1, LZu2;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    move-object v8, v6

    move-object v6, p0

    invoke-direct/range {v1 .. v8}, LZu2;-><init>(Landroid/content/Context;LsD;Lv62;Landroidx/work/impl/WorkDatabase;Ljava/util/List;Lrs1;Ljd2;)V

    return-object v1
.end method

.method public static final t(LXB;)Ljava/util/Locale;
    .locals 2

    check-cast p0, LfC;

    const v0, -0x46fa833e

    invoke-virtual {p0, v0}, LfC;->Y(I)V

    sget-object v0, LP8;->a:LYC;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/res/Configuration;

    invoke-virtual {v0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object v0

    invoke-virtual {p0, v1}, LfC;->p(Z)V

    return-object v0
.end method

.method public static final u(Lq41;I)Lkx;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Lq41;->r(I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1}, Lq41;->o(I)Z

    move-result p0

    invoke-static {v0, p0}, Lfk0;->J(Ljava/lang/String;Z)Lkx;

    move-result-object p0

    return-object p0
.end method

.method public static v(Landroid/content/ContextWrapper;)Ljava/lang/String;
    .locals 4

    const-string v0, "GatewayDetector"

    const/4 v1, 0x0

    :try_start_0
    const-string v2, "connectivity"

    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    const-string v2, "null cannot be cast to non-null type android.net.ConnectivityManager"

    invoke-static {p0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Landroid/net/ConnectivityManager;

    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v2

    if-nez v2, :cond_0

    const-string p0, "No active network"

    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-object v1

    :catch_0
    move-exception p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v2}, Landroid/net/ConnectivityManager;->getLinkProperties(Landroid/net/Network;)Landroid/net/LinkProperties;

    move-result-object p0

    if-nez p0, :cond_1

    const-string p0, "No link properties for active network"

    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-object v1

    :cond_1
    invoke-virtual {p0}, Landroid/net/LinkProperties;->getRoutes()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/net/RouteInfo;

    invoke-virtual {v2}, Landroid/net/RouteInfo;->isDefaultRoute()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Landroid/net/RouteInfo;->getGateway()Ljava/net/InetAddress;

    move-result-object v2

    instance-of v3, v2, Ljava/net/Inet4Address;

    if-eqz v3, :cond_2

    move-object v3, v2

    check-cast v3, Ljava/net/Inet4Address;

    invoke-virtual {v3}, Ljava/net/Inet4Address;->isAnyLocalAddress()Z

    move-result v3

    if-nez v3, :cond_2

    check-cast v2, Ljava/net/Inet4Address;

    invoke-virtual {v2}, Ljava/net/Inet4Address;->getHostAddress()Ljava/lang/String;

    move-result-object p0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Default gateway detected: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-object p0

    :cond_3
    const-string p0, "No default IPv4 gateway found in route table"

    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :goto_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Failed to detect gateway: "

    invoke-static {v3, v2, v0, p0}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-object v1
.end method

.method public static final w(Lq41;I)Lo41;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lo41;->d(Ljava/lang/String;)Lo41;

    move-result-object p0

    return-object p0
.end method

.method public static x(Lgg2;LaJ1;LFB1;)Z
    .locals 8

    sget-object v0, Lfg2;->h:Lfg2;

    const-string v1, "<this>"

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "type"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lgg2;->c:Lyx;

    invoke-interface {v1, p1}, Lyx;->h(LaJ1;)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    invoke-interface {v1, p1}, Lyx;->m0(LxI0;)Z

    move-result v2

    if-eqz v2, :cond_1

    :cond_0
    invoke-interface {v1, p1}, Lyx;->q(LaJ1;)Z

    move-result v2

    if-eqz v2, :cond_2

    :cond_1
    return v3

    :cond_2
    invoke-virtual {p0}, Lgg2;->c()V

    iget-object v2, p0, Lgg2;->g:Ljava/util/ArrayDeque;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v4, p0, Lgg2;->h:LyW1;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    :cond_3
    :goto_0
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_a

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LaJ1;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4, p1}, LyW1;->add(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v1, p1}, Lyx;->m0(LxI0;)Z

    move-result v5

    if-eqz v5, :cond_4

    move-object v5, v0

    goto :goto_1

    :cond_4
    move-object v5, p2

    :goto_1
    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_5

    goto :goto_2

    :cond_5
    const/4 v5, 0x0

    :goto_2
    if-nez v5, :cond_6

    goto :goto_0

    :cond_6
    invoke-interface {v1, p1}, Lyx;->S(LaJ1;)Lig2;

    move-result-object p1

    invoke-interface {v1, p1}, Lyx;->Q(Ljg2;)Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LxI0;

    invoke-virtual {v5, p0, v6}, LFB1;->J0(Lgg2;LxI0;)LaJ1;

    move-result-object v6

    invoke-interface {v1, v6}, Lyx;->h(LaJ1;)Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v1, v6}, Lyx;->m0(LxI0;)Z

    move-result v7

    if-eqz v7, :cond_8

    :cond_7
    invoke-interface {v1, v6}, Lyx;->q(LaJ1;)Z

    move-result v7

    if-eqz v7, :cond_9

    :cond_8
    invoke-virtual {p0}, Lgg2;->a()V

    return v3

    :cond_9
    invoke-virtual {v2, v6}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_a
    invoke-virtual {p0}, Lgg2;->a()V

    const/4 p0, 0x0

    return p0
.end method

.method public static y(LyF;)LyF;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LAF;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LAF;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, LAF;->intercepted()LyF;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    return-object v0

    :cond_2
    :goto_1
    return-object p0
.end method

.method public static z(Lgg2;LaJ1;Ljg2;)Z
    .locals 2

    iget-object v0, p0, Lgg2;->c:Lyx;

    invoke-interface {v0, p1}, Lyx;->g(LaJ1;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    invoke-interface {v0, p1}, Lyx;->m0(LxI0;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    iget-boolean p0, p0, Lgg2;->b:Z

    if-eqz p0, :cond_2

    invoke-interface {v0, p1}, Lyx;->s(LaJ1;)V

    :cond_2
    invoke-interface {v0, p1}, Lyx;->S(LaJ1;)Lig2;

    move-result-object p0

    invoke-interface {v0, p0, p2}, Lyx;->b0(Ljg2;Ljg2;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public abstract E(Ljava/lang/Throwable;)V
.end method

.method public abstract F(LTs;)V
.end method
