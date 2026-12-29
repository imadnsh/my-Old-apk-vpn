.class public abstract LFB1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGM;
.implements LkC;


# static fields
.field public static b:I = 0x1

.field public static final c:Ljava/lang/Object;

.field public static final d:LY92;

.field public static e:Ljava/lang/ref/WeakReference;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LFB1;->c:Ljava/lang/Object;

    new-instance v0, LY92;

    const/4 v1, 0x0

    new-array v2, v1, [J

    new-array v3, v1, [Ljava/lang/Object;

    invoke-direct {v0, v1, v2, v3}, LY92;-><init>(I[J[Ljava/lang/Object;)V

    sput-object v0, LFB1;->d:LY92;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LFB1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final A0(J)J
    .locals 6

    const/16 v0, 0x20

    shr-long v1, p0, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    int-to-long v4, v1

    shl-long v0, v4, v0

    int-to-long p0, p0

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final B0(JJLdY;)J
    .locals 33

    move-wide/from16 v0, p0

    move-wide/from16 v2, p2

    move-object/from16 v4, p4

    const-string v5, "unit"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static/range {p2 .. p4}, LZX;->k(JLdY;)J

    move-result-wide v5

    const-wide/16 v7, 0x1

    sub-long v9, v0, v7

    or-long/2addr v9, v7

    const-wide v11, 0x7fffffffffffffffL

    cmp-long v9, v9, v11

    const-wide/16 v13, 0x0

    if-nez v9, :cond_2

    invoke-static {v2, v3}, LZX;->h(J)Z

    move-result v2

    if-eqz v2, :cond_1

    xor-long v2, v0, v5

    cmp-long v2, v2, v13

    if-ltz v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Summing infinities of different signs"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    return-wide v0

    :cond_2
    sub-long v9, v5, v7

    or-long/2addr v9, v7

    cmp-long v9, v9, v11

    if-nez v9, :cond_12

    sget-wide v5, LZX;->d:J

    sget-wide v9, LZX;->c:J

    long-to-int v15, v2

    const/16 v16, 0x1

    and-int/lit8 v15, v15, 0x1

    move-wide/from16 v17, v7

    const/4 v7, 0x2

    if-nez v15, :cond_3

    shr-long v5, v2, v16

    int-to-long v7, v7

    div-long/2addr v5, v7

    invoke-static {v5, v6}, LY51;->t(J)J

    move-result-wide v13

    move-wide/from16 v19, v11

    goto/16 :goto_3

    :cond_3
    invoke-static {v2, v3}, LZX;->h(J)Z

    move-result v8

    move-wide/from16 v19, v11

    if-eqz v8, :cond_f

    invoke-static {v7}, Ljava/lang/Integer;->signum(I)I

    move-result v7

    invoke-static {v2, v3}, LZX;->h(J)Z

    move-result v8

    if-eqz v8, :cond_6

    if-eqz v7, :cond_5

    if-lez v7, :cond_4

    move-wide v13, v2

    goto/16 :goto_3

    :cond_4
    invoke-static {v2, v3}, LZX;->m(J)J

    move-result-wide v13

    goto/16 :goto_3

    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Multiplying infinite duration by zero yields an undefined result."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    if-nez v7, :cond_7

    goto/16 :goto_3

    :cond_7
    shr-long v21, v2, v16

    move-wide/from16 v23, v13

    int-to-long v13, v7

    mul-long v11, v21, v13

    move-wide/from16 v25, v9

    move-wide/from16 v27, v11

    const-wide v10, -0x3fffffffffffffffL    # -2.0000000000000004

    if-nez v15, :cond_c

    const-wide/32 v15, -0x7fffffff

    cmp-long v15, v15, v21

    if-gtz v15, :cond_8

    const-wide v15, 0x80000000L

    cmp-long v15, v21, v15

    if-gez v15, :cond_8

    invoke-static/range {v27 .. v28}, LY51;->t(J)J

    move-result-wide v13

    goto/16 :goto_3

    :cond_8
    div-long v15, v27, v13

    cmp-long v15, v15, v21

    if-nez v15, :cond_a

    const-wide v5, -0x3ffffffffffa14bfL    # -2.0000000001722644

    cmp-long v5, v5, v27

    if-gtz v5, :cond_9

    const-wide v5, 0x3ffffffffffa14c0L    # 1.999999999913868

    cmp-long v5, v27, v5

    if-gez v5, :cond_9

    invoke-static/range {v27 .. v28}, LY51;->t(J)J

    move-result-wide v5

    goto/16 :goto_2

    :cond_9
    const v12, 0xf4240

    int-to-long v5, v12

    div-long v11, v27, v5

    invoke-static {v11, v12}, LY51;->r(J)J

    move-result-wide v5

    goto :goto_2

    :cond_a
    const v12, 0xf4240

    int-to-long v8, v12

    div-long v27, v21, v8

    mul-long v29, v27, v8

    sub-long v29, v21, v29

    mul-long v31, v27, v13

    mul-long v29, v29, v13

    div-long v29, v29, v8

    add-long v8, v29, v31

    div-long v12, v31, v13

    cmp-long v12, v12, v27

    if-nez v12, :cond_b

    xor-long v12, v8, v31

    cmp-long v12, v12, v23

    if-ltz v12, :cond_b

    new-instance v5, LPT0;

    const-wide v6, 0x3fffffffffffffffL    # 1.9999999999999998

    invoke-direct {v5, v10, v11, v6, v7}, LPT0;-><init>(JJ)V

    invoke-static {v8, v9, v5}, Lfk0;->t(JLPT0;)J

    move-result-wide v5

    invoke-static {v5, v6}, LY51;->r(J)J

    move-result-wide v13

    goto :goto_3

    :cond_b
    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->signum(J)I

    move-result v8

    invoke-static {v7}, Ljava/lang/Integer;->signum(I)I

    move-result v7

    mul-int/2addr v7, v8

    if-lez v7, :cond_e

    goto :goto_1

    :cond_c
    div-long v8, v27, v13

    cmp-long v8, v8, v21

    if-nez v8, :cond_d

    new-instance v5, LPT0;

    const-wide v6, 0x3fffffffffffffffL    # 1.9999999999999998

    invoke-direct {v5, v10, v11, v6, v7}, LPT0;-><init>(JJ)V

    move-wide/from16 v6, v27

    invoke-static {v6, v7, v5}, Lfk0;->t(JLPT0;)J

    move-result-wide v5

    invoke-static {v5, v6}, LY51;->r(J)J

    move-result-wide v13

    goto :goto_3

    :cond_d
    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->signum(J)I

    move-result v8

    invoke-static {v7}, Ljava/lang/Integer;->signum(I)I

    move-result v7

    mul-int/2addr v7, v8

    if-lez v7, :cond_e

    :goto_1
    move-wide/from16 v13, v25

    goto :goto_3

    :cond_e
    :goto_2
    move-wide v13, v5

    goto :goto_3

    :cond_f
    shr-long v5, v2, v16

    int-to-long v9, v7

    div-long v11, v5, v9

    const-wide v13, -0x431bde82d7aL

    cmp-long v7, v13, v11

    if-gtz v7, :cond_10

    const-wide v13, 0x431bde82d7bL

    cmp-long v7, v11, v13

    if-gez v7, :cond_10

    mul-long v13, v11, v9

    sub-long/2addr v5, v13

    const v8, 0xf4240

    int-to-long v7, v8

    mul-long/2addr v5, v7

    div-long/2addr v5, v9

    mul-long/2addr v11, v7

    add-long/2addr v11, v5

    invoke-static {v11, v12}, LY51;->t(J)J

    move-result-wide v13

    goto :goto_3

    :cond_10
    invoke-static {v11, v12}, LY51;->r(J)J

    move-result-wide v13

    :goto_3
    invoke-static {v13, v14, v4}, LZX;->k(JLdY;)J

    move-result-wide v5

    sub-long v7, v5, v17

    or-long v7, v7, v17

    cmp-long v7, v7, v19

    if-nez v7, :cond_11

    return-wide v5

    :cond_11
    invoke-static {v0, v1, v13, v14, v4}, LFB1;->B0(JJLdY;)J

    move-result-wide v0

    invoke-static {v13, v14}, LZX;->m(J)J

    move-result-wide v5

    invoke-static {v2, v3, v5, v6}, LZX;->i(JJ)J

    move-result-wide v2

    invoke-static {v0, v1, v2, v3, v4}, LFB1;->B0(JJLdY;)J

    move-result-wide v0

    return-wide v0

    :cond_12
    move-wide/from16 v19, v11

    move-wide/from16 v23, v13

    add-long v2, v0, v5

    xor-long v7, v0, v2

    xor-long v4, v5, v2

    and-long/2addr v4, v7

    cmp-long v4, v4, v23

    if-gez v4, :cond_14

    cmp-long v0, v0, v23

    if-gez v0, :cond_13

    const-wide/high16 v0, -0x8000000000000000L

    return-wide v0

    :cond_13
    return-wide v19

    :cond_14
    return-wide v2
.end method

.method public static final C0(JJLdY;)J
    .locals 7

    sub-long v0, p0, p2

    xor-long v2, v0, p0

    xor-long v4, v0, p2

    not-long v4, v4

    and-long/2addr v2, v4

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-gez v2, :cond_1

    sget-object v2, LdY;->d:LdY;

    invoke-virtual {p4, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v3

    if-gez v3, :cond_0

    const-wide/16 v0, 0x1

    invoke-static {v0, v1, v2, p4}, La61;->A(JLdY;LdY;)J

    move-result-wide v0

    div-long v3, p0, v0

    div-long v5, p2, v0

    sub-long/2addr v3, v5

    rem-long/2addr p0, v0

    rem-long/2addr p2, v0

    sub-long/2addr p0, p2

    sget-object p2, LZX;->b:LYX;

    invoke-static {v3, v4, v2}, LY51;->U(JLdY;)J

    move-result-wide p2

    invoke-static {p0, p1, p4}, LY51;->U(JLdY;)J

    move-result-wide p0

    invoke-static {p2, p3, p0, p1}, LZX;->i(JJ)J

    move-result-wide p0

    return-wide p0

    :cond_0
    invoke-static {v0, v1}, LFB1;->l0(J)J

    move-result-wide p0

    invoke-static {p0, p1}, LZX;->m(J)J

    move-result-wide p0

    return-wide p0

    :cond_1
    invoke-static {v0, v1, p4}, LY51;->U(JLdY;)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final D0(Landroid/graphics/Matrix;[F)V
    .locals 21

    const/4 v0, 0x0

    aget v1, p1, v0

    const/4 v2, 0x1

    aget v3, p1, v2

    const/4 v4, 0x2

    aget v5, p1, v4

    const/4 v6, 0x3

    aget v7, p1, v6

    const/4 v8, 0x4

    aget v9, p1, v8

    const/4 v10, 0x5

    aget v11, p1, v10

    const/4 v12, 0x6

    aget v13, p1, v12

    const/4 v14, 0x7

    aget v15, p1, v14

    const/16 v16, 0x8

    aget v17, p1, v16

    const/16 v18, 0xc

    aget v18, p1, v18

    const/16 v19, 0xd

    aget v19, p1, v19

    const/16 v20, 0xf

    aget v20, p1, v20

    aput v1, p1, v0

    aput v9, p1, v2

    aput v18, p1, v4

    aput v3, p1, v6

    aput v11, p1, v8

    aput v19, p1, v10

    aput v7, p1, v12

    aput v15, p1, v14

    aput v20, p1, v16

    invoke-virtual/range {p0 .. p1}, Landroid/graphics/Matrix;->setValues([F)V

    aput v1, p1, v0

    aput v3, p1, v2

    aput v5, p1, v4

    aput v7, p1, v6

    aput v9, p1, v8

    aput v11, p1, v10

    aput v13, p1, v12

    aput v15, p1, v14

    aput v17, p1, v16

    return-void
.end method

.method public static final E0(Landroid/graphics/Matrix;[F)V
    .locals 18

    invoke-virtual/range {p0 .. p1}, Landroid/graphics/Matrix;->getValues([F)V

    const/4 v0, 0x0

    aget v1, p1, v0

    const/4 v2, 0x1

    aget v3, p1, v2

    const/4 v4, 0x2

    aget v5, p1, v4

    const/4 v6, 0x3

    aget v7, p1, v6

    const/4 v8, 0x4

    aget v9, p1, v8

    const/4 v10, 0x5

    aget v11, p1, v10

    const/4 v12, 0x6

    aget v13, p1, v12

    const/4 v14, 0x7

    aget v15, p1, v14

    const/16 v16, 0x8

    aget v17, p1, v16

    aput v1, p1, v0

    aput v7, p1, v2

    const/4 v0, 0x0

    aput v0, p1, v4

    aput v13, p1, v6

    aput v3, p1, v8

    aput v9, p1, v10

    aput v0, p1, v12

    aput v15, p1, v14

    aput v0, p1, v16

    const/16 v1, 0x9

    aput v0, p1, v1

    const/16 v1, 0xa

    const/high16 v2, 0x3f800000    # 1.0f

    aput v2, p1, v1

    const/16 v1, 0xb

    aput v0, p1, v1

    const/16 v1, 0xc

    aput v5, p1, v1

    const/16 v1, 0xd

    aput v11, p1, v1

    const/16 v1, 0xe

    aput v0, p1, v1

    const/16 v0, 0xf

    aput v17, p1, v0

    return-void
.end method

.method public static final F0(Ljava/lang/String;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final G(JJLjava/util/List;Ljava/util/List;)Landroid/graphics/LinearGradient;
    .locals 8

    invoke-static {p4, p5}, Lqh2;->v0(Ljava/util/List;Ljava/util/List;)V

    new-instance v0, Landroid/graphics/LinearGradient;

    const/16 v1, 0x20

    shr-long v2, p0, v1

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const-wide v3, 0xffffffffL

    and-long/2addr p0, v3

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    shr-long v5, p2, v1

    long-to-int p1, v5

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    and-long/2addr p2, v3

    long-to-int p2, p2

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    invoke-static {p4}, Lqh2;->Y(Ljava/util/List;)[I

    move-result-object v5

    invoke-static {p5, p4}, Lqh2;->Z(Ljava/util/List;Ljava/util/List;)[F

    move-result-object v6

    sget-object v7, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move v3, p1

    move v1, v2

    move v2, p0

    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v0
.end method

.method public static final G0(Ljava/lang/String;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final H(FLte0;Lte0;Lkotlin/jvm/functions/Function2;Lzz;LXB;I)V
    .locals 16

    move/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v13, p5

    check-cast v13, LfC;

    const v0, 0x1cfd3541

    invoke-virtual {v13, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v13, v1}, LfC;->c(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p6, v0

    invoke-virtual {v13, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    const/16 v7, 0x20

    if-eqz v6, :cond_1

    move v6, v7

    goto :goto_1

    :cond_1
    const/16 v6, 0x10

    :goto_1
    or-int/2addr v0, v6

    invoke-virtual {v13, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    const/16 v8, 0x100

    if-eqz v6, :cond_2

    move v6, v8

    goto :goto_2

    :cond_2
    const/16 v6, 0x80

    :goto_2
    or-int/2addr v0, v6

    invoke-virtual {v13, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    const/16 v9, 0x800

    if-eqz v6, :cond_3

    move v6, v9

    goto :goto_3

    :cond_3
    const/16 v6, 0x400

    :goto_3
    or-int/2addr v0, v6

    invoke-virtual {v13, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x4000

    goto :goto_4

    :cond_4
    const/16 v6, 0x2000

    :goto_4
    or-int/2addr v0, v6

    and-int/lit16 v6, v0, 0x2493

    const/16 v10, 0x2492

    const/4 v12, 0x0

    if-eq v6, v10, :cond_5

    const/4 v6, 0x1

    goto :goto_5

    :cond_5
    move v6, v12

    :goto_5
    and-int/lit8 v10, v0, 0x1

    invoke-virtual {v13, v10, v6}, LfC;->O(IZ)Z

    move-result v6

    if-eqz v6, :cond_12

    if-eqz v5, :cond_6

    const/16 v6, 0xa

    int-to-float v6, v6

    goto :goto_6

    :cond_6
    int-to-float v6, v12

    :goto_6
    if-eqz v5, :cond_7

    const/4 v10, 0x6

    int-to-float v10, v10

    goto :goto_7

    :cond_7
    int-to-float v10, v12

    :goto_7
    if-eqz v5, :cond_8

    iget-wide v14, v5, Lzz;->a:J

    goto :goto_8

    :cond_8
    sget-wide v14, Lzz;->f:J

    :goto_8
    int-to-float v11, v7

    invoke-static {v11}, LTJ1;->a(F)LSJ1;

    move-result-object v11

    sget-object v12, Le11;->a:Le11;

    invoke-static {v12, v14, v15, v11}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v11

    invoke-static {v11, v6, v10}, LH02;->I(Lh11;FF)Lh11;

    move-result-object v6

    and-int/lit16 v10, v0, 0x1c00

    if-ne v10, v9, :cond_9

    const/4 v9, 0x1

    goto :goto_9

    :cond_9
    const/4 v9, 0x0

    :goto_9
    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    sget-object v11, LWB;->a:LZ81;

    if-nez v9, :cond_a

    if-ne v10, v11, :cond_b

    :cond_a
    new-instance v10, Lti1;

    const/4 v9, 0x0

    invoke-direct {v10, v4, v9}, Lti1;-><init>(Lkotlin/jvm/functions/Function2;I)V

    invoke-virtual {v13, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    check-cast v10, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    sget-object v9, LTi2;->a:LTi2;

    invoke-static {v6, v9, v10}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object v6

    and-int/lit16 v10, v0, 0x380

    if-ne v10, v8, :cond_c

    const/4 v8, 0x1

    goto :goto_a

    :cond_c
    const/4 v8, 0x0

    :goto_a
    and-int/lit8 v0, v0, 0x70

    if-ne v0, v7, :cond_d

    const/4 v0, 0x1

    goto :goto_b

    :cond_d
    const/4 v0, 0x0

    :goto_b
    or-int/2addr v0, v8

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_e

    if-ne v7, v11, :cond_f

    :cond_e
    new-instance v7, LuG;

    const/4 v0, 0x1

    invoke-direct {v7, v0, v3, v2}, LuG;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v13, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    check-cast v7, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    invoke-static {v6, v9, v7}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object v0

    sget-object v6, LyV0;->b:LDn;

    const/4 v7, 0x0

    invoke-static {v7, v6}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v8

    iget-wide v9, v13, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v9

    invoke-static {v13, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    sget-object v10, LUB;->S8:LTB;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, LTB;->b:LQC;

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v11, v13, LfC;->S:Z

    if-eqz v11, :cond_10

    invoke-virtual {v13, v10}, LfC;->k(Lte0;)V

    goto :goto_c

    :cond_10
    invoke-virtual {v13}, LfC;->m0()V

    :goto_c
    sget-object v11, LTB;->f:LAb;

    invoke-static {v13, v8, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->e:LAb;

    invoke-static {v13, v9, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    sget-object v9, LTB;->g:LAb;

    invoke-static {v13, v7, v9}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->h:Li3;

    invoke-static {v13, v7}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v14, LTB;->d:LAb;

    invoke-static {v13, v0, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v1}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v0

    const/4 v15, 0x0

    invoke-static {v15, v6}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v6

    iget-wide v2, v13, LfC;->T:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v3

    invoke-static {v13, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v15, v13, LfC;->S:Z

    if-eqz v15, :cond_11

    invoke-virtual {v13, v10}, LfC;->k(Lte0;)V

    goto :goto_d

    :cond_11
    invoke-virtual {v13}, LfC;->m0()V

    :goto_d
    invoke-static {v13, v6, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v13, v3, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2, v13, v9, v13, v7}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v13, v0, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, 0x7f080196

    const/4 v15, 0x0

    invoke-static {v0, v13, v15}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v6

    invoke-static {v12, v1}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v8

    const/16 v14, 0x38

    const/16 v15, 0x78

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v0, 0x1

    invoke-static/range {v6 .. v15}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    invoke-virtual {v13, v0}, LfC;->p(Z)V

    invoke-virtual {v13, v0}, LfC;->p(Z)V

    goto :goto_e

    :cond_12
    invoke-virtual {v13}, LfC;->R()V

    :goto_e
    invoke-virtual {v13}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_13

    new-instance v0, Lqi1;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, Lqi1;-><init>(FLte0;Lte0;Lkotlin/jvm/functions/Function2;Lzz;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_13
    return-void
.end method

.method public static final H0(Ljava/lang/String;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0, p0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final I(Lh11;Ljj1;Ljava/util/ArrayList;ZZIFLjava/lang/String;FLte0;Lkotlin/jvm/functions/Function2;Lte0;LXB;II)V
    .locals 18

    move-object/from16 v2, p1

    move-object/from16 v13, p12

    check-cast v13, LfC;

    const v0, -0x1b7b516c

    invoke-virtual {v13, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p14, 0x1

    const/4 v1, 0x2

    const/4 v3, 0x4

    if-eqz v0, :cond_0

    or-int/lit8 v4, p13, 0x6

    move v5, v4

    move-object/from16 v4, p0

    goto :goto_1

    :cond_0
    move-object/from16 v4, p0

    invoke-virtual {v13, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    move v5, v3

    goto :goto_0

    :cond_1
    move v5, v1

    :goto_0
    or-int v5, p13, v5

    :goto_1
    invoke-virtual {v13, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    const/16 v7, 0x10

    const/16 v8, 0x20

    if-eqz v6, :cond_2

    move v6, v8

    goto :goto_2

    :cond_2
    move v6, v7

    :goto_2
    or-int/2addr v5, v6

    move-object/from16 v6, p2

    invoke-virtual {v13, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3

    const/16 v9, 0x100

    goto :goto_3

    :cond_3
    const/16 v9, 0x80

    :goto_3
    or-int/2addr v5, v9

    move/from16 v9, p4

    invoke-virtual {v13, v9}, LfC;->g(Z)Z

    move-result v10

    if-eqz v10, :cond_4

    const/16 v10, 0x4000

    goto :goto_4

    :cond_4
    const/16 v10, 0x2000

    :goto_4
    or-int/2addr v5, v10

    move/from16 v10, p5

    invoke-virtual {v13, v10}, LfC;->d(I)Z

    move-result v11

    if-eqz v11, :cond_5

    const/high16 v11, 0x20000

    goto :goto_5

    :cond_5
    const/high16 v11, 0x10000

    :goto_5
    or-int/2addr v5, v11

    move/from16 v11, p6

    invoke-virtual {v13, v11}, LfC;->c(F)Z

    move-result v12

    if-eqz v12, :cond_6

    const/high16 v12, 0x100000

    goto :goto_6

    :cond_6
    const/high16 v12, 0x80000

    :goto_6
    or-int/2addr v5, v12

    move-object/from16 v12, p7

    invoke-virtual {v13, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_7

    const/high16 v14, 0x800000

    goto :goto_7

    :cond_7
    const/high16 v14, 0x400000

    :goto_7
    or-int/2addr v5, v14

    move/from16 v14, p8

    invoke-virtual {v13, v14}, LfC;->c(F)Z

    move-result v15

    if-eqz v15, :cond_8

    const/high16 v15, 0x4000000

    goto :goto_8

    :cond_8
    const/high16 v15, 0x2000000

    :goto_8
    or-int/2addr v5, v15

    move-object/from16 v15, p9

    invoke-virtual {v13, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_9

    const/high16 v16, 0x20000000

    goto :goto_9

    :cond_9
    const/high16 v16, 0x10000000

    :goto_9
    or-int v16, v5, v16

    move-object/from16 v5, p10

    invoke-virtual {v13, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_a

    move v1, v3

    :cond_a
    move-object/from16 v12, p11

    invoke-virtual {v13, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    move v7, v8

    :cond_b
    or-int/2addr v1, v7

    const v3, 0x12492493

    and-int v3, v16, v3

    const v7, 0x12492492

    const/4 v8, 0x0

    const/4 v14, 0x1

    if-ne v3, v7, :cond_d

    and-int/lit8 v1, v1, 0x13

    const/16 v3, 0x12

    if-eq v1, v3, :cond_c

    goto :goto_a

    :cond_c
    move v1, v8

    goto :goto_b

    :cond_d
    :goto_a
    move v1, v14

    :goto_b
    and-int/lit8 v3, v16, 0x1

    invoke-virtual {v13, v3, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_11

    if-eqz v0, :cond_e

    sget-object v0, Le11;->a:Le11;

    goto :goto_c

    :cond_e
    move-object v0, v4

    :goto_c
    sget-object v1, LP8;->b:LD02;

    invoke-virtual {v13, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    iget-object v3, v2, Ljj1;->c:LuD1;

    invoke-static {v3, v13}, Lje0;->n(Le02;LXB;)LV31;

    move-result-object v7

    move-object v4, v0

    new-instance v0, Lri1;

    move v3, v9

    move-object v9, v1

    move v1, v3

    move-object v8, v2

    move v2, v10

    move v3, v11

    move-object v11, v15

    move-object v15, v4

    move-object v10, v5

    move-object/from16 v4, p7

    move/from16 v5, p8

    invoke-direct/range {v0 .. v12}, Lri1;-><init>(ZIFLjava/lang/String;FLjava/util/ArrayList;LV31;Ljj1;Landroid/content/Context;Lkotlin/jvm/functions/Function2;Lte0;Lte0;)V

    const v1, 0x12ead9f3

    invoke-static {v1, v0, v13}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/4 v1, 0x5

    if-eqz p3, :cond_10

    const v2, -0x137c1e93

    invoke-virtual {v13, v2}, LfC;->Y(I)V

    int-to-float v1, v1

    invoke-static {v1}, LLh;->g(F)LJh;

    move-result-object v1

    sget-object v2, LyV0;->n:LBn;

    const/4 v3, 0x6

    invoke-static {v1, v2, v13, v3}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v1

    iget-wide v4, v13, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {v13, v15}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->b:LQC;

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v7, v13, LfC;->S:Z

    if-eqz v7, :cond_f

    invoke-virtual {v13, v6}, LfC;->k(Lte0;)V

    goto :goto_d

    :cond_f
    invoke-virtual {v13}, LfC;->m0()V

    :goto_d
    sget-object v6, LTB;->f:LAb;

    invoke-static {v13, v1, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->e:LAb;

    invoke-static {v13, v4, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, LTB;->g:LAb;

    invoke-static {v13, v1, v2}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->h:Li3;

    invoke-static {v13, v1}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v1, LTB;->d:LAb;

    invoke-static {v13, v5, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v13, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v13, v14}, LfC;->p(Z)V

    const/4 v9, 0x0

    invoke-virtual {v13, v9}, LfC;->p(Z)V

    move-object v7, v13

    move-object v4, v15

    goto :goto_e

    :cond_10
    const/4 v9, 0x0

    const v2, -0x13798f94

    invoke-virtual {v13, v2}, LfC;->Y(I)V

    int-to-float v1, v1

    move v2, v1

    invoke-static {v2}, LLh;->g(F)LJh;

    move-result-object v1

    invoke-static {v2}, LLh;->g(F)LJh;

    move-result-object v2

    new-instance v3, LyG;

    const/4 v4, 0x3

    invoke-direct {v3, v0, v4}, LyG;-><init>(Ljava/lang/Object;I)V

    const v0, 0x7a07d0eb

    invoke-static {v0, v3, v13}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v6

    and-int/lit8 v0, v16, 0xe

    const v3, 0x1801b0

    or-int v8, v0, v3

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v7, v13

    move-object v0, v15

    invoke-static/range {v0 .. v8}, Lje0;->a(Lh11;LIh;LKh;Ln7;IILwB;LXB;I)V

    move-object v4, v0

    invoke-virtual {v7, v9}, LfC;->p(Z)V

    :goto_e
    move-object v1, v4

    goto :goto_f

    :cond_11
    move-object v7, v13

    invoke-virtual {v7}, LfC;->R()V

    goto :goto_e

    :goto_f
    invoke-virtual {v7}, LfC;->r()LND1;

    move-result-object v15

    if-eqz v15, :cond_12

    new-instance v0, Lsi1;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move/from16 v13, p13

    move/from16 v14, p14

    invoke-direct/range {v0 .. v14}, Lsi1;-><init>(Lh11;Ljj1;Ljava/util/ArrayList;ZZIFLjava/lang/String;FLte0;Lkotlin/jvm/functions/Function2;Lte0;II)V

    iput-object v0, v15, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_12
    return-void
.end method

.method public static final I0(J)J
    .locals 4

    sget-object v0, LZX;->b:LYX;

    const-wide/16 v0, 0x0

    cmp-long v2, p0, v0

    const/4 v3, 0x1

    if-lez v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-ne v2, v3, :cond_1

    const-wide/32 v0, 0xf423f

    sget-object v2, LdY;->b:LdY;

    invoke-static {v0, v1, v2}, LY51;->U(JLdY;)J

    move-result-wide v0

    invoke-static {p0, p1, v0, v1}, LZX;->i(JJ)J

    move-result-wide p0

    invoke-static {p0, p1}, LZX;->f(J)J

    move-result-wide p0

    return-wide p0

    :cond_1
    if-nez v2, :cond_2

    return-wide v0

    :cond_2
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static final J(Lh11;LXi1;Ljj1;IILkotlin/jvm/functions/Function2;Lte0;Lte0;Lte0;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lte0;Lte0;Lte0;Lte0;LXB;I)V
    .locals 44

    move-object/from16 v15, p1

    move-object/from16 v1, p2

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v11, p8

    move-object/from16 v12, p9

    move-object/from16 v14, p10

    move-object/from16 v0, p11

    move-object/from16 v9, p12

    move-object/from16 v2, p13

    move-object/from16 v3, p14

    move-object/from16 v4, p15

    move-object/from16 v5, p16

    move-object/from16 v13, p17

    const-string v10, "overlayState"

    invoke-static {v15, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v10, v15, LXi1;->n:Z

    move/from16 v16, v10

    iget-object v10, v15, LXi1;->b:LUq0;

    move-object/from16 v17, v10

    const-string v10, "overlayMetricsManager"

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onDrag"

    invoke-static {v6, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onLogoClick"

    invoke-static {v7, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onLogoLongPress"

    invoke-static {v8, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onOpenSizePanel"

    invoke-static {v11, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onOpenOpacityPanel"

    invoke-static {v12, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onToggleLock"

    invoke-static {v14, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onOpenExpanded"

    invoke-static {v0, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onSizeChanged"

    invoke-static {v9, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onOpacityChanged"

    invoke-static {v2, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onBackMainPanel"

    invoke-static {v3, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onPillLongClick"

    invoke-static {v4, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onPillClick"

    invoke-static {v5, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onOverlayLayoutChanged"

    invoke-static {v13, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v10, p18

    check-cast v10, LfC;

    const v13, 0x1008c812

    invoke-virtual {v10, v13}, LfC;->a0(I)LfC;

    or-int/lit8 v13, p19, 0x6

    invoke-virtual {v10, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v18

    const/16 v19, 0x10

    const/16 v20, 0x20

    if-eqz v18, :cond_0

    move/from16 v18, v20

    goto :goto_0

    :cond_0
    move/from16 v18, v19

    :goto_0
    or-int v13, v13, v18

    invoke-virtual {v10, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v18

    const/16 v21, 0x80

    const/16 v22, 0x100

    if-eqz v18, :cond_1

    move/from16 v18, v22

    goto :goto_1

    :cond_1
    move/from16 v18, v21

    :goto_1
    or-int v13, v13, v18

    move/from16 p18, v13

    move/from16 v13, p3

    invoke-virtual {v10, v13}, LfC;->d(I)Z

    move-result v18

    const/16 v23, 0x400

    const/16 v24, 0x800

    if-eqz v18, :cond_2

    move/from16 v18, v24

    goto :goto_2

    :cond_2
    move/from16 v18, v23

    :goto_2
    or-int v18, p18, v18

    move/from16 v1, p4

    invoke-virtual {v10, v1}, LfC;->d(I)Z

    move-result v25

    const/16 v26, 0x2000

    const/16 v27, 0x4000

    if-eqz v25, :cond_3

    move/from16 v25, v27

    goto :goto_3

    :cond_3
    move/from16 v25, v26

    :goto_3
    or-int v18, v18, v25

    invoke-virtual {v10, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v25

    const/high16 v28, 0x10000

    const/high16 v29, 0x20000

    if-eqz v25, :cond_4

    move/from16 v25, v29

    goto :goto_4

    :cond_4
    move/from16 v25, v28

    :goto_4
    or-int v18, v18, v25

    invoke-virtual {v10, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v25

    const/high16 v30, 0x80000

    const/high16 v31, 0x100000

    if-eqz v25, :cond_5

    move/from16 v25, v31

    goto :goto_5

    :cond_5
    move/from16 v25, v30

    :goto_5
    or-int v18, v18, v25

    invoke-virtual {v10, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v25

    const/high16 v32, 0x400000

    if-eqz v25, :cond_6

    const/high16 v25, 0x800000

    goto :goto_6

    :cond_6
    move/from16 v25, v32

    :goto_6
    or-int v18, v18, v25

    invoke-virtual {v10, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_7

    const/high16 v25, 0x4000000

    goto :goto_7

    :cond_7
    const/high16 v25, 0x2000000

    :goto_7
    or-int v18, v18, v25

    invoke-virtual {v10, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_8

    const/high16 v25, 0x20000000

    goto :goto_8

    :cond_8
    const/high16 v25, 0x10000000

    :goto_8
    or-int v18, v18, v25

    invoke-virtual {v10, v14}, LfC;->h(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_9

    const/16 v25, 0x4

    goto :goto_9

    :cond_9
    const/16 v25, 0x2

    :goto_9
    invoke-virtual {v10, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v33

    if-eqz v33, :cond_a

    move/from16 v19, v20

    :cond_a
    or-int v19, v25, v19

    invoke-virtual {v10, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_b

    move/from16 v21, v22

    :cond_b
    or-int v19, v19, v21

    invoke-virtual {v10, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_c

    move/from16 v23, v24

    :cond_c
    or-int v19, v19, v23

    invoke-virtual {v10, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_d

    move/from16 v26, v27

    :cond_d
    or-int v19, v19, v26

    invoke-virtual {v10, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_e

    move/from16 v28, v29

    :cond_e
    or-int v19, v19, v28

    invoke-virtual {v10, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_f

    move/from16 v30, v31

    :cond_f
    or-int v19, v19, v30

    move-object/from16 v6, p17

    invoke-virtual {v10, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_10

    const/high16 v32, 0x800000

    :cond_10
    or-int v19, v19, v32

    const v20, 0x12492493

    and-int v8, v18, v20

    const v0, 0x12492492

    const/4 v11, 0x1

    if-ne v8, v0, :cond_12

    const v0, 0x492493

    and-int v0, v19, v0

    const v8, 0x492492

    if-eq v0, v8, :cond_11

    goto :goto_a

    :cond_11
    const/4 v0, 0x0

    goto :goto_b

    :cond_12
    :goto_a
    move v0, v11

    :goto_b
    and-int/lit8 v8, v18, 0x1

    invoke-virtual {v10, v8, v0}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_29

    sget-object v0, LP8;->a:LYC;

    invoke-virtual {v10, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/res/Configuration;

    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    if-ne v0, v11, :cond_13

    move v0, v11

    goto :goto_c

    :cond_13
    const/4 v0, 0x0

    :goto_c
    sget-object v8, LTC;->h:LD02;

    invoke-virtual {v10, v8}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LcR;

    iget-object v11, v15, LXi1;->o:LJg1;

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    if-eqz v11, :cond_16

    const/4 v12, 0x1

    if-eq v11, v12, :cond_15

    const/4 v12, 0x2

    if-ne v11, v12, :cond_14

    move/from16 v29, v0

    goto :goto_d

    :cond_14
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_15
    const/16 v29, 0x0

    goto :goto_d

    :cond_16
    const/16 v29, 0x1

    :goto_d
    sget-object v11, LUq0;->a:LUq0;

    move-object/from16 v12, v17

    if-eq v12, v11, :cond_17

    const/16 v17, 0x1

    :goto_e
    move/from16 p0, v0

    goto :goto_f

    :cond_17
    const/16 v17, 0x0

    goto :goto_e

    :goto_f
    iget v0, v15, LXi1;->e:I

    int-to-float v0, v0

    const/high16 v18, 0x42c80000    # 100.0f

    div-float v0, v0, v18

    if-eqz v16, :cond_19

    move/from16 v30, v0

    sget-object v0, LUq0;->b:LUq0;

    if-eq v12, v0, :cond_18

    :goto_10
    const/16 v18, 0x1

    goto :goto_11

    :cond_18
    const/16 v18, 0x0

    goto :goto_11

    :cond_19
    move/from16 v30, v0

    sget-object v0, LUq0;->c:LUq0;

    if-ne v12, v0, :cond_18

    goto :goto_10

    :goto_11
    if-eqz v16, :cond_1b

    if-eq v12, v11, :cond_1a

    const/16 v31, 0x1

    goto :goto_12

    :cond_1a
    const/16 v31, 0x0

    goto :goto_12

    :cond_1b
    move/from16 v31, v17

    :goto_12
    invoke-virtual {v15}, LXi1;->b()Ljava/util/ArrayList;

    move-result-object v34

    if-eqz v16, :cond_1c

    if-ne v12, v11, :cond_1c

    const/16 v11, 0xff

    int-to-float v12, v11

    mul-float v12, v12, v30

    float-to-int v12, v12

    const/4 v0, 0x0

    invoke-static {v12, v0, v11}, Lfk0;->r(III)I

    move-result v11

    const/16 v0, 0x1e

    invoke-static {v11, v0, v0, v0}, Landroid/graphics/Color;->argb(IIII)I

    move-result v0

    invoke-static {v0}, LyB2;->e(I)J

    move-result-wide v11

    new-instance v0, Lzz;

    invoke-direct {v0, v11, v12}, Lzz;-><init>(J)V

    goto :goto_13

    :cond_1c
    const/4 v0, 0x0

    :goto_13
    int-to-float v11, v1

    const/high16 v12, 0x41300000    # 11.0f

    div-float/2addr v11, v12

    const/high16 v12, 0x3f000000    # 0.5f

    cmpg-float v20, v11, v12

    if-gez v20, :cond_1d

    move v11, v12

    :cond_1d
    const/high16 v12, 0x41b00000    # 22.0f

    mul-float/2addr v11, v12

    sget-object v12, LPY;->a:LRH;

    move-object/from16 v20, v0

    const/16 v0, 0x12c

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-static {v0, v2, v12, v1}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v0

    invoke-static {v0, v1}, Lj10;->d(Llf2;I)Lo10;

    move-result-object v0

    move-object/from16 v21, v0

    const/16 v0, 0xf0

    invoke-static {v0, v2, v12, v1}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v0

    invoke-static {v0, v1}, Lj10;->e(Llf2;I)LP30;

    move-result-object v0

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_1e

    new-instance v2, LGx0;

    const-wide/16 v3, 0x0

    invoke-direct {v2, v3, v4}, LGx0;-><init>(J)V

    invoke-static {v2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v2

    invoke-virtual {v10, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v2, LV31;

    invoke-interface {v8, v13}, LcR;->X(I)F

    move-result v3

    invoke-static/range {p0 .. p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v32

    iget-object v4, v15, LXi1;->o:LJg1;

    iget-boolean v8, v15, LXi1;->c:Z

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v35

    iget-object v8, v15, LXi1;->a:LYi1;

    move-object/from16 p0, v0

    iget-object v0, v15, LXi1;->b:LUq0;

    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v38

    invoke-static/range {v18 .. v18}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v39

    invoke-static/range {v31 .. v31}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v40

    move-object/from16 v37, v0

    move-object/from16 v33, v4

    move-object/from16 v36, v8

    filled-new-array/range {v32 .. v40}, [Ljava/lang/Object;

    move-result-object v0

    const/high16 v4, 0x1c00000

    and-int v4, v19, v4

    const/high16 v8, 0x800000

    if-ne v4, v8, :cond_1f

    const/4 v8, 0x1

    goto :goto_14

    :cond_1f
    const/4 v8, 0x0

    :goto_14
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v8, :cond_21

    if-ne v5, v1, :cond_20

    goto :goto_15

    :cond_20
    const/4 v8, 0x0

    goto :goto_16

    :cond_21
    :goto_15
    new-instance v5, Lvi1;

    const/4 v8, 0x0

    invoke-direct {v5, v6, v8}, Lvi1;-><init>(Lte0;LyF;)V

    invoke-virtual {v10, v5}, LfC;->j0(Ljava/lang/Object;)V

    :goto_16
    check-cast v5, Lkotlin/jvm/functions/Function2;

    invoke-static {v0, v5, v10}, LGz0;->j([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V

    const/high16 v0, 0x800000

    if-ne v4, v0, :cond_22

    const/4 v0, 0x1

    goto :goto_17

    :cond_22
    const/4 v0, 0x0

    :goto_17
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_23

    if-ne v4, v1, :cond_24

    :cond_23
    new-instance v4, Lki1;

    const/4 v0, 0x0

    invoke-direct {v4, v6, v2, v0}, Lki1;-><init>(Lte0;LV31;I)V

    invoke-virtual {v10, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_24
    check-cast v4, Lkotlin/jvm/functions/Function1;

    sget-object v0, Le11;->a:Le11;

    invoke-static {v0, v4}, LFB1;->o0(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    sget-object v2, LyV0;->f:LDn;

    const/4 v4, 0x0

    invoke-static {v4, v2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v2

    iget-wide v4, v10, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v10}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v10, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, LTB;->b:LQC;

    invoke-virtual {v10}, LfC;->c0()V

    move/from16 p18, v4

    iget-boolean v4, v10, LfC;->S:Z

    if-eqz v4, :cond_25

    invoke-virtual {v10, v8}, LfC;->k(Lte0;)V

    goto :goto_18

    :cond_25
    invoke-virtual {v10}, LfC;->m0()V

    :goto_18
    sget-object v4, LTB;->f:LAb;

    invoke-static {v10, v2, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->e:LAb;

    invoke-static {v10, v5, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static/range {p18 .. p18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    sget-object v6, LTB;->g:LAb;

    invoke-static {v10, v5, v6}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->h:Li3;

    invoke-static {v10, v5}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v7, LTB;->d:LAb;

    invoke-static {v10, v1, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/16 v1, 0xa

    int-to-float v1, v1

    invoke-static {v1}, LLh;->g(F)LJh;

    move-result-object v1

    move/from16 p18, v11

    sget-object v11, LyV0;->n:LBn;

    const/4 v13, 0x6

    invoke-static {v1, v11, v10, v13}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v1

    iget-wide v13, v10, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v13

    invoke-virtual {v10}, LfC;->l()Lsn1;

    move-result-object v14

    invoke-static {v10, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    invoke-virtual {v10}, LfC;->c0()V

    move-object/from16 v33, v0

    iget-boolean v0, v10, LfC;->S:Z

    if-eqz v0, :cond_26

    invoke-virtual {v10, v8}, LfC;->k(Lte0;)V

    goto :goto_19

    :cond_26
    invoke-virtual {v10}, LfC;->m0()V

    :goto_19
    invoke-static {v10, v1, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v10, v14, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v13, v10, v6, v10, v5}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v10, v9, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/16 v13, 0x64

    if-eqz v29, :cond_27

    const v0, -0x5d3e68d

    invoke-virtual {v10, v0}, LfC;->Y(I)V

    new-instance v2, Lli1;

    const/4 v8, 0x1

    move-object/from16 v6, p5

    move-object/from16 v4, p6

    move-object/from16 v5, p7

    move/from16 v3, p18

    move-object/from16 v7, v20

    const/4 v14, 0x2

    const/16 v16, 0x0

    invoke-direct/range {v2 .. v8}, Lli1;-><init>(FLte0;Lte0;Lkotlin/jvm/functions/Function2;Lzz;I)V

    const v0, 0x750e5303

    invoke-static {v0, v2, v10}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v23

    const/16 v26, 0x12

    const/16 v19, 0x0

    const/16 v22, 0x0

    const v7, 0x180006

    move/from16 v25, v7

    move-object/from16 v24, v10

    move-object/from16 v20, v21

    move-object/from16 v21, p0

    invoke-static/range {v18 .. v26}, Lsh0;->d(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    move-object/from16 v4, v20

    move-object/from16 v5, v21

    const/4 v0, 0x0

    invoke-static {v13, v0, v12, v14}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    const/16 v2, 0xc

    invoke-static {v1, v2}, Lj10;->c(Llf2;I)Lo10;

    move-result-object v1

    invoke-virtual {v4, v1}, Lo10;->a(Lo10;)Lo10;

    move-result-object v18

    invoke-static {v13, v0, v12, v14}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    invoke-static {v1, v2}, Lj10;->g(Llf2;I)LP30;

    move-result-object v1

    invoke-virtual {v5, v1}, LP30;->a(LP30;)LP30;

    move-result-object v12

    move/from16 v27, v0

    new-instance v0, Lni1;

    move-object/from16 v1, p2

    move/from16 v4, p4

    move-object/from16 v8, p5

    move-object/from16 v7, p15

    move-object/from16 v9, p16

    move-object v6, v15

    move/from16 v3, v17

    move/from16 v15, v27

    move/from16 v5, v30

    move-object/from16 v41, v33

    move-object/from16 v2, v34

    invoke-direct/range {v0 .. v9}, Lni1;-><init>(Ljj1;Ljava/util/ArrayList;ZIFLXi1;Lte0;Lkotlin/jvm/functions/Function2;Lte0;)V

    const v1, -0x5d7c54

    invoke-static {v1, v0, v10}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    const/16 v8, 0x12

    const/4 v1, 0x0

    const/4 v4, 0x0

    move-object v6, v10

    move-object v3, v12

    move-object/from16 v2, v18

    move/from16 v7, v25

    move/from16 v0, v31

    invoke-static/range {v0 .. v8}, Lsh0;->d(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    move-object v0, v6

    invoke-virtual {v0, v15}, LfC;->p(Z)V

    move-object v10, v0

    move-object/from16 v19, v11

    move v0, v15

    move-object/from16 v15, p1

    goto/16 :goto_1a

    :cond_27
    move-object/from16 v5, p0

    move/from16 v2, p18

    move-object v0, v10

    move/from16 v12, v17

    move/from16 v1, v18

    move-object/from16 v4, v21

    move/from16 v6, v31

    move-object/from16 v41, v33

    const/4 v14, 0x2

    const/4 v15, 0x0

    const/16 v16, 0x0

    const v7, -0x5b9ba12

    invoke-virtual {v0, v7}, LfC;->Y(I)V

    new-instance v7, LGV;

    invoke-direct {v7, v3}, LGV;-><init>(F)V

    const/16 v3, 0xa0

    int-to-float v3, v3

    invoke-static {v3, v7}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v3

    check-cast v3, LGV;

    iget v3, v3, LGV;->a:F

    const/high16 v7, 0x7fc00000    # Float.NaN

    move-object/from16 v8, v41

    invoke-static {v8, v7, v3}, Landroidx/compose/foundation/layout/b;->q(Lh11;FF)Lh11;

    move-result-object v18

    move-object v3, v0

    new-instance v0, Loi1;

    move-object/from16 v15, p1

    move-object/from16 v10, p2

    move/from16 v13, p4

    move-object/from16 v9, p5

    move-object/from16 v7, p6

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move-object/from16 v42, v3

    move-object/from16 v33, v8

    move-object/from16 v19, v11

    move-object/from16 v3, v20

    move/from16 v14, v30

    move-object/from16 v11, v34

    move-object/from16 v8, p7

    invoke-direct/range {v0 .. v17}, Loi1;-><init>(ZFLzz;Lo10;LP30;ZLte0;Lte0;Lkotlin/jvm/functions/Function2;Ljj1;Ljava/util/ArrayList;ZIFLXi1;Lte0;Lte0;)V

    const v1, 0x145ced5c

    move-object/from16 v3, v42

    invoke-static {v1, v0, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v4, 0xc00

    const/4 v5, 0x6

    const/4 v1, 0x0

    move-object/from16 v0, v18

    invoke-static/range {v0 .. v5}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    move-object v10, v3

    const/4 v0, 0x0

    invoke-virtual {v10, v0}, LfC;->p(Z)V

    :goto_1a
    iget-boolean v9, v15, LXi1;->c:Z

    const/16 v1, 0x64

    const/4 v2, 0x6

    const/4 v8, 0x0

    invoke-static {v1, v0, v8, v2}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v0

    const/4 v12, 0x2

    invoke-static {v0, v12}, Lj10;->d(Llf2;I)Lo10;

    move-result-object v0

    const/16 v1, 0xd

    invoke-static {v8, v1}, Lj10;->c(Llf2;I)Lo10;

    move-result-object v2

    invoke-virtual {v0, v2}, Lo10;->a(Lo10;)Lo10;

    move-result-object v11

    const/4 v0, 0x3

    invoke-static {v8, v0}, Lj10;->e(Llf2;I)LP30;

    move-result-object v0

    invoke-static {v8, v1}, Lj10;->g(Llf2;I)LP30;

    move-result-object v1

    invoke-virtual {v0, v1}, LP30;->a(LP30;)LP30;

    move-result-object v13

    if-eqz v29, :cond_28

    move-object/from16 v0, v19

    goto :goto_1b

    :cond_28
    sget-object v0, LyV0;->o:LBn;

    :goto_1b
    new-instance v1, LVk0;

    invoke-direct {v1, v0}, LVk0;-><init>(LBn;)V

    int-to-float v3, v12

    const/4 v5, 0x0

    const/16 v6, 0xd

    const/4 v2, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v12

    new-instance v0, Lo40;

    move-object/from16 v2, p8

    move-object/from16 v3, p9

    move-object/from16 v4, p10

    move-object/from16 v5, p11

    move-object/from16 v6, p12

    move-object/from16 v8, p13

    move-object/from16 v7, p14

    move-object v1, v15

    invoke-direct/range {v0 .. v8}, Lo40;-><init>(LXi1;Lte0;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;Lte0;Lkotlin/jvm/functions/Function1;)V

    const v1, 0x6e74dbbe

    invoke-static {v1, v0, v10}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    const v7, 0x186c06

    const/16 v8, 0x10

    const/4 v4, 0x0

    move v0, v9

    move-object v6, v10

    move-object v2, v11

    move-object v1, v12

    move-object v3, v13

    invoke-static/range {v0 .. v8}, Lsh0;->d(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    move-object v3, v6

    const/4 v12, 0x1

    invoke-virtual {v3, v12}, LfC;->p(Z)V

    invoke-virtual {v3, v12}, LfC;->p(Z)V

    move-object/from16 v1, v33

    goto :goto_1c

    :cond_29
    move-object v3, v10

    invoke-virtual {v3}, LfC;->R()V

    move-object/from16 v1, p0

    :goto_1c
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_2a

    move-object v2, v0

    new-instance v0, Lpi1;

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move-object/from16 v18, p17

    move/from16 v19, p19

    move-object/from16 v43, v2

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v19}, Lpi1;-><init>(Lh11;LXi1;Ljj1;IILkotlin/jvm/functions/Function2;Lte0;Lte0;Lte0;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lte0;Lte0;Lte0;Lte0;I)V

    move-object/from16 v2, v43

    iput-object v0, v2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_2a
    return-void
.end method

.method public static K(JFLjava/util/ArrayList;Ljava/util/ArrayList;)Landroid/graphics/RadialGradient;
    .locals 7

    invoke-static {p3, p4}, Lqh2;->v0(Ljava/util/List;Ljava/util/List;)V

    new-instance v0, Landroid/graphics/RadialGradient;

    const/16 v1, 0x20

    shr-long v1, p0, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-static {p3}, Lqh2;->Y(Ljava/util/List;)[I

    move-result-object v4

    invoke-static {p4, p3}, Lqh2;->Z(Ljava/util/List;Ljava/util/List;)[F

    move-result-object v5

    sget-object v6, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move v3, p2

    invoke-direct/range {v0 .. v6}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v0
.end method

.method public static final K0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    const-string v0, "output"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/io/FileInputStream;

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-static {v0, v1}, Lio/sentry/config/a;->g(Ljava/io/FileInputStream;Ljava/io/File;)Ljava/io/FileInputStream;

    move-result-object v0

    const/16 v1, 0x1000

    new-instance v2, Ljava/io/BufferedInputStream;

    invoke-direct {v2, v0, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    :try_start_0
    new-instance v0, Ljava/util/zip/ZipOutputStream;

    new-instance v3, Ljava/io/FileOutputStream;

    new-instance v4, Ljava/io/File;

    invoke-direct {v4, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-static {v3, v4}, Lio/sentry/config/a;->k(Ljava/io/FileOutputStream;Ljava/io/File;)Ljava/io/FileOutputStream;

    move-result-object p1

    new-instance v3, Ljava/io/BufferedOutputStream;

    const/16 v4, 0x2000

    invoke-direct {v3, p1, v4}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;I)V

    invoke-direct {v0, v3}, Ljava/util/zip/ZipOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance p1, Ljava/util/zip/ZipEntry;

    const/16 v3, 0x2f

    invoke-static {v3, p0, p0}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/util/zip/ZipEntry;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/util/zip/ZipOutputStream;->putNextEntry(Ljava/util/zip/ZipEntry;)V

    invoke-static {v2, v0, v1}, LFB1;->T(Ljava/io/InputStream;Ljava/io/OutputStream;I)J

    invoke-virtual {v0}, Ljava/util/zip/ZipOutputStream;->closeEntry()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v0}, Ljava/util/zip/ZipOutputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    return-void

    :catchall_0
    move-exception p0

    goto :goto_0

    :catchall_1
    move-exception p0

    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception p1

    :try_start_4
    invoke-static {v0, p0}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_0
    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :catchall_3
    move-exception p1

    invoke-static {v2, p0}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static final L(JLjava/util/ArrayList;Ljava/util/ArrayList;)Landroid/graphics/SweepGradient;
    .locals 4

    invoke-static {p2, p3}, Lqh2;->v0(Ljava/util/List;Ljava/util/List;)V

    new-instance v0, Landroid/graphics/SweepGradient;

    const/16 v1, 0x20

    shr-long v1, p0, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    invoke-static {p2}, Lqh2;->Y(Ljava/util/List;)[I

    move-result-object p1

    invoke-static {p3, p2}, Lqh2;->Z(Ljava/util/List;Ljava/util/List;)[F

    move-result-object p2

    invoke-direct {v0, v1, p0, p1, p2}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    return-object v0
.end method

.method public static final M(Landroid/graphics/Typeface;IILjava/lang/String;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;
    .locals 1

    const-string v0, "assetManager"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lwz1;

    invoke-direct {v0, p1, p2}, Lwz1;-><init>(II)V

    if-nez p3, :cond_5

    if-nez p0, :cond_0

    sget-object p0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1c

    iget p3, v0, Lwz1;->b:I

    iget-boolean p4, v0, Lwz1;->a:Z

    if-ge p1, p2, :cond_4

    const/16 p1, 0x2bc

    if-ge p3, p1, :cond_2

    if-eqz p4, :cond_1

    const/4 p1, 0x2

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    goto :goto_0

    :cond_2
    if-eqz p4, :cond_3

    const/4 p1, 0x3

    goto :goto_0

    :cond_3
    const/4 p1, 0x1

    :goto_0
    invoke-static {p0, p1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p0

    :cond_4
    invoke-static {p0, p3, p4}, LFo1;->d(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p0

    :cond_5
    sget-object p0, Lxz1;->e:Lxz1;

    invoke-virtual {p0, p3, v0, p4}, Lxz1;->a(Ljava/lang/String;Lwz1;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    move-result-object p0

    return-object p0
.end method

.method public static final O(LAF;)V
    .locals 4

    instance-of v0, p0, LDQ;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LDQ;

    iget v1, v0, LDQ;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LDQ;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, LDQ;

    invoke-direct {v0, p0}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p0, v0, LDQ;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LDQ;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v3, :cond_1

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p0}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, v0, LDQ;->g:I

    new-instance p0, Lnu;

    invoke-static {v0}, Lbv2;->y(LyF;)LyF;

    move-result-object v0

    invoke-direct {p0, v3, v0}, Lnu;-><init>(ILyF;)V

    invoke-virtual {p0}, Lnu;->t()V

    invoke-virtual {p0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_3

    return-void

    :cond_3
    :goto_1
    new-instance p0, Lkotlin/KotlinNothingValueException;

    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p0
.end method

.method public static final P(II)I
    .locals 0

    rem-int/lit8 p1, p1, 0xa

    mul-int/lit8 p1, p1, 0x3

    add-int/lit8 p1, p1, 0x1

    shl-int/2addr p0, p1

    return p0
.end method

.method public static final Q(Landroid/view/View;)V
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LNn2;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LNn2;-><init>(Landroid/view/View;LyF;)V

    invoke-static {v0}, Lbz0;->N(Lkotlin/jvm/functions/Function2;)LqQ1;

    move-result-object p0

    :cond_0
    invoke-virtual {p0}, LqQ1;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LqQ1;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-static {v0}, LFB1;->k0(Landroid/view/View;)Lsq1;

    move-result-object v0

    iget-object v0, v0, Lsq1;->a:Ljava/util/ArrayList;

    invoke-static {v0}, LUv2;->H(Ljava/util/List;)I

    move-result v1

    :goto_0
    const/4 v2, -0x1

    if-ge v2, v1, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lzn2;

    iget-object v2, v2, Lzn2;->a:Lo0;

    invoke-virtual {v2}, Lo0;->disposeComposition()V

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static R(LTs;Lpx;LnF1;I)LTs;
    .locals 3

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    const-string p3, "<this>"

    invoke-static {p0, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p3, LOM0;->c:LOM0;

    new-instance v0, Ln2;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p0, p1}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p3, v0}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p3

    iget-object v0, p0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    if-eqz p2, :cond_1

    new-instance v1, LCK0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p2, v2}, LCK0;-><init>(LTs;LnM;LQA0;I)V

    goto :goto_0

    :cond_1
    iget-object p0, p0, LTs;->c:Ljava/lang/Object;

    move-object v1, p0

    check-cast v1, LGg2;

    :goto_0
    new-instance p0, LTs;

    invoke-direct {p0, v0, v1, p3}, LTs;-><init>(LsA0;LGg2;Lkotlin/Lazy;)V

    return-object p0
.end method

.method public static final S(LXB;ILEI0;)LwB;
    .locals 3

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ljava/lang/Integer;->rotateLeft(II)I

    move-result v1

    check-cast p0, LfC;

    sget-object v2, LFB1;->c:Ljava/lang/Object;

    invoke-virtual {p0, v1, v2}, LfC;->V(ILjava/lang/Object;)V

    invoke-virtual {p0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LWB;->a:LZ81;

    if-ne v1, v2, :cond_0

    new-instance v1, LwB;

    invoke-direct {v1, p2, v0, p1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {p0, v1}, LfC;->j0(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const-string p1, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl"

    invoke-static {v1, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, LwB;

    invoke-virtual {v1, p2}, LwB;->i(LGe0;)V

    :goto_0
    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LfC;->p(Z)V

    return-object v1
.end method

.method public static final T(Ljava/io/InputStream;Ljava/io/OutputStream;I)J
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-array p2, p2, [B

    invoke-virtual {p0, p2}, Ljava/io/InputStream;->read([B)I

    move-result v0

    const-wide/16 v1, 0x0

    :goto_0
    if-ltz v0, :cond_0

    const/4 v3, 0x0

    invoke-virtual {p1, p2, v3, v0}, Ljava/io/OutputStream;->write([BII)V

    int-to-long v3, v0

    add-long/2addr v1, v3

    invoke-virtual {p0, p2}, Ljava/io/InputStream;->read([B)I

    move-result v0

    goto :goto_0

    :cond_0
    return-wide v1
.end method

.method public static final U(LTs;LUd;)LTs;
    .locals 6

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "additionalAnnotations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LUd;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LTs;

    iget-object v1, p0, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v2, p0, LTs;->c:Ljava/lang/Object;

    check-cast v2, LGg2;

    sget-object v3, LOM0;->c:LOM0;

    new-instance v4, Ln2;

    const/4 v5, 0x3

    invoke-direct {v4, v5, p0, p1}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v3, v4}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p0

    invoke-direct {v0, v1, v2, p0}, LTs;-><init>(LsA0;LGg2;Lkotlin/Lazy;)V

    return-object v0
.end method

.method public static final V(LKi0;Lim2;)V
    .locals 7

    iget-object v0, p1, Lim2;->j:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    iget-object v2, p1, Lim2;->j:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkm2;

    instance-of v3, v2, Llm2;

    const/4 v4, 0x1

    if-eqz v3, :cond_1

    new-instance v3, Lmm1;

    invoke-direct {v3}, Lmm1;-><init>()V

    check-cast v2, Llm2;

    iget-object v5, v2, Llm2;->b:Ljava/util/List;

    iput-object v5, v3, Lmm1;->d:Ljava/util/List;

    iput-boolean v4, v3, Lmm1;->n:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Llm2;->c:I

    iget-object v6, v3, Lmm1;->s:Lia;

    iget-object v6, v6, Lia;->a:Landroid/graphics/Path;

    if-ne v5, v4, :cond_0

    sget-object v5, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    goto :goto_1

    :cond_0
    sget-object v5, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    :goto_1
    invoke-virtual {v6, v5}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    invoke-virtual {v3}, Lsl2;->c()V

    invoke-virtual {v3}, Lsl2;->c()V

    iget-object v5, v2, Llm2;->d:LRq;

    iput-object v5, v3, Lmm1;->b:LRq;

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Llm2;->e:F

    iput v5, v3, Lmm1;->c:F

    invoke-virtual {v3}, Lsl2;->c()V

    iget-object v5, v2, Llm2;->f:LRq;

    iput-object v5, v3, Lmm1;->g:LRq;

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Llm2;->g:F

    iput v5, v3, Lmm1;->e:F

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Llm2;->h:F

    iput v5, v3, Lmm1;->f:F

    iput-boolean v4, v3, Lmm1;->o:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Llm2;->i:I

    iput v5, v3, Lmm1;->h:I

    iput-boolean v4, v3, Lmm1;->o:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Llm2;->j:I

    iput v5, v3, Lmm1;->i:I

    iput-boolean v4, v3, Lmm1;->o:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Llm2;->k:F

    iput v5, v3, Lmm1;->j:F

    iput-boolean v4, v3, Lmm1;->o:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Llm2;->l:F

    iput v5, v3, Lmm1;->k:F

    iput-boolean v4, v3, Lmm1;->p:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Llm2;->m:F

    iput v5, v3, Lmm1;->l:F

    iput-boolean v4, v3, Lmm1;->p:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v2, v2, Llm2;->n:F

    iput v2, v3, Lmm1;->m:F

    iput-boolean v4, v3, Lmm1;->p:Z

    invoke-virtual {v3}, Lsl2;->c()V

    invoke-virtual {p0, v1, v3}, LKi0;->e(ILsl2;)V

    goto :goto_2

    :cond_1
    instance-of v3, v2, Lim2;

    if-eqz v3, :cond_2

    new-instance v3, LKi0;

    invoke-direct {v3}, LKi0;-><init>()V

    check-cast v2, Lim2;

    iget-object v5, v2, Lim2;->a:Ljava/lang/String;

    iput-object v5, v3, LKi0;->k:Ljava/lang/String;

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Lim2;->b:F

    iput v5, v3, LKi0;->l:F

    iput-boolean v4, v3, LKi0;->s:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Lim2;->e:F

    iput v5, v3, LKi0;->o:F

    iput-boolean v4, v3, LKi0;->s:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Lim2;->f:F

    iput v5, v3, LKi0;->p:F

    iput-boolean v4, v3, LKi0;->s:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Lim2;->g:F

    iput v5, v3, LKi0;->q:F

    iput-boolean v4, v3, LKi0;->s:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Lim2;->h:F

    iput v5, v3, LKi0;->r:F

    iput-boolean v4, v3, LKi0;->s:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Lim2;->c:F

    iput v5, v3, LKi0;->m:F

    iput-boolean v4, v3, LKi0;->s:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget v5, v2, Lim2;->d:F

    iput v5, v3, LKi0;->n:F

    iput-boolean v4, v3, LKi0;->s:Z

    invoke-virtual {v3}, Lsl2;->c()V

    iget-object v5, v2, Lim2;->i:Ljava/util/List;

    iput-object v5, v3, LKi0;->f:Ljava/util/List;

    iput-boolean v4, v3, LKi0;->g:Z

    invoke-virtual {v3}, Lsl2;->c()V

    invoke-static {v3, v2}, LFB1;->V(LKi0;Lim2;)V

    invoke-virtual {p0, v1, v3}, LKi0;->e(ILsl2;)V

    :cond_2
    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    :cond_3
    return-void
.end method

.method public static final W(Lcom/facebook/react/bridge/ReactApplicationContext;)LU02;
    .locals 12

    new-instance v0, Landroid/os/StatFs;

    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/os/StatFs;->getBlockCountLong()J

    move-result-wide v1

    invoke-virtual {v0}, Landroid/os/StatFs;->getBlockSizeLong()J

    move-result-wide v3

    mul-long v6, v3, v1

    invoke-virtual {v0}, Landroid/os/StatFs;->getAvailableBlocksLong()J

    move-result-wide v1

    invoke-virtual {v0}, Landroid/os/StatFs;->getBlockSizeLong()J

    move-result-wide v3

    mul-long/2addr v3, v1

    :try_start_0
    const-string v0, "storage"

    invoke-virtual {p0, v0}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/os/storage/StorageManager;

    if-eqz p0, :cond_0

    sget-object v0, Landroid/os/storage/StorageManager;->UUID_DEFAULT:Ljava/util/UUID;

    invoke-virtual {p0, v0}, Landroid/os/storage/StorageManager;->getAllocatableBytes(Ljava/util/UUID;)J

    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    cmp-long p0, v0, v3

    if-lez p0, :cond_0

    move-wide v8, v0

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p0, v0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Error getting allocatable bytes: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "StorageMonitor"

    invoke-static {v0, p0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    move-wide v8, v3

    :goto_0
    new-instance v5, LU02;

    sub-long v10, v6, v8

    invoke-direct/range {v5 .. v11}, LU02;-><init>(JJJ)V

    return-object v5
.end method

.method public static final Y(JLyF;)Ljava/lang/Object;
    .locals 3

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    if-gtz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    const-wide v1, 0x7fffffffffffffffL

    cmp-long p2, p0, v1

    if-gez p2, :cond_1

    iget-object p2, v0, Lnu;->e:LHG;

    invoke-static {p2}, LFB1;->f0(LHG;)LCQ;

    move-result-object p2

    invoke-interface {p2, p0, p1, v0}, LCQ;->p(JLnu;)V

    :cond_1
    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_2

    return-object p0

    :cond_2
    :goto_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static Z(Lus;)Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lus;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0}, Lus;->size()I

    move-result v2

    if-ge v1, v2, :cond_4

    invoke-virtual {p0, v1}, Lus;->b(I)B

    move-result v2

    const/16 v3, 0x22

    if-eq v2, v3, :cond_3

    const/16 v3, 0x27

    if-eq v2, v3, :cond_2

    const/16 v3, 0x5c

    if-eq v2, v3, :cond_1

    packed-switch v2, :pswitch_data_0

    const/16 v4, 0x20

    if-lt v2, v4, :cond_0

    const/16 v4, 0x7e

    if-gt v2, v4, :cond_0

    int-to-char v2, v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    ushr-int/lit8 v3, v2, 0x6

    and-int/lit8 v3, v3, 0x3

    add-int/lit8 v3, v3, 0x30

    int-to-char v3, v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    ushr-int/lit8 v3, v2, 0x3

    and-int/lit8 v3, v3, 0x7

    add-int/lit8 v3, v3, 0x30

    int-to-char v3, v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    and-int/lit8 v2, v2, 0x7

    add-int/lit8 v2, v2, 0x30

    int-to-char v2, v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_0
    const-string v2, "\\r"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_1
    const-string v2, "\\f"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_2
    const-string v2, "\\v"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_3
    const-string v2, "\\n"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_4
    const-string v2, "\\t"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_5
    const-string v2, "\\b"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_6
    const-string v2, "\\a"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    const-string v2, "\\\\"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_2
    const-string v2, "\\\'"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_3
    const-string v2, "\\\""

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static a0(Landroid/view/ViewGroup;)Landroidx/fragment/app/x;
    .locals 3

    :goto_0
    instance-of v0, p0, LEB1;

    if-nez v0, :cond_0

    instance-of v1, p0, Lsd0;

    if-nez v1, :cond_0

    invoke-interface {p0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    const-string v0, "getParent(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    instance-of v1, p0, Lsd0;

    if-eqz v1, :cond_2

    move-object v0, p0

    check-cast v0, Lsd0;

    invoke-interface {v0}, Lsd0;->getAssociatedFragment()Landroidx/fragment/app/o;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/x;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[RNScreens] Parent fragment providing view "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " returned nullish fragment"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    if-eqz v0, :cond_6

    check-cast p0, LEB1;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    :goto_1
    instance-of v1, v0, Landroidx/fragment/app/FragmentActivity;

    if-nez v1, :cond_3

    instance-of v2, v0, Landroid/content/ContextWrapper;

    if-eqz v2, :cond_3

    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_1

    :cond_3
    if-eqz v1, :cond_5

    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    iget-object v1, v1, Landroidx/fragment/app/x;->c:Landroidx/fragment/app/B;

    invoke-virtual {v1}, Landroidx/fragment/app/B;->f()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {v0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object p0

    return-object p0

    :cond_4
    :try_start_0
    invoke-static {p0}, Landroidx/fragment/app/x;->C(Landroid/view/ViewGroup;)Landroidx/fragment/app/o;

    move-result-object p0

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/x;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object p0

    return-object p0

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] In order to use react-native-screens components your app\'s activity need to extend ReactActivity"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    const-string v0, "[RNScreens] Expected parent to be a ReactRootView, instead found: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final b0(Lh11;LZa0;)Lh11;
    .locals 1

    new-instance v0, Lab0;

    invoke-direct {v0, p1}, Lab0;-><init>(LZa0;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final c0(Lcom/facebook/react/bridge/ReactApplicationContext;)J
    .locals 4

    :try_start_0
    const-string v0, "storage"

    invoke-virtual {p0, v0}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/os/storage/StorageManager;

    if-eqz p0, :cond_0

    sget-object v0, Landroid/os/storage/StorageManager;->UUID_DEFAULT:Ljava/util/UUID;

    invoke-virtual {p0, v0}, Landroid/os/storage/StorageManager;->getAllocatableBytes(Ljava/util/UUID;)J

    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-wide v0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Error getting allocatable bytes: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "StorageMonitor"

    invoke-static {v0, p0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    new-instance p0, Landroid/os/StatFs;

    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/os/StatFs;->getAvailableBlocksLong()J

    move-result-wide v0

    invoke-virtual {p0}, Landroid/os/StatFs;->getBlockSizeLong()J

    move-result-wide v2

    mul-long/2addr v2, v0

    return-wide v2
.end method

.method public static synthetic d0(Lym0;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    check-cast p0, Ltl0;

    invoke-virtual {p0, p1, v0, p2}, Ltl0;->d(Ljava/lang/String;LAg1;LAF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final f0(LHG;)LCQ;
    .locals 1

    sget-object v0, LV81;->e:LV81;

    invoke-interface {p0, v0}, LHG;->get(LGG;)LFG;

    move-result-object p0

    instance-of v0, p0, LCQ;

    if-eqz v0, :cond_0

    check-cast p0, LCQ;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-nez p0, :cond_1

    sget-object p0, LhO;->a:LCQ;

    :cond_1
    return-object p0
.end method

.method public static final declared-synchronized i0()I
    .locals 3

    const-class v0, LFB1;

    monitor-enter v0

    :try_start_0
    sget v1, LFB1;->b:I

    add-int/lit8 v2, v1, 0xa

    sput v2, LFB1;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public static j0(Landroid/content/Context;Ljava/lang/String;)Lcy;
    .locals 2

    sget-object v0, Lexpo/modules/clipboard/ClipboardFileProvider;->d:Ljava/util/HashMap;

    monitor-enter v0

    :try_start_0
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcy;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_0

    :try_start_1
    invoke-static {p0, p1}, LFB1;->s0(Landroid/content/Context;Ljava/lang/String;)Lcy;

    move-result-object v1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :catch_0
    move-exception p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v1, "Failed to parse expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data"

    invoke-direct {p1, v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :catch_1
    move-exception p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v1, "Failed to parse expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data"

    invoke-direct {p1, v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_0
    :goto_0
    monitor-exit v0

    return-object v1

    :goto_1
    monitor-exit v0

    throw p0
.end method

.method public static final k0(Landroid/view/View;)Lsq1;
    .locals 2

    const v0, 0x7f0a028e

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lsq1;

    if-nez v1, :cond_0

    new-instance v1, Lsq1;

    invoke-direct {v1}, Lsq1;-><init>()V

    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_0
    return-object v1
.end method

.method public static final l0(J)J
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long p0, p0, v0

    if-gez p0, :cond_0

    sget-object p0, LZX;->b:LYX;

    sget-wide p0, LZX;->d:J

    return-wide p0

    :cond_0
    sget-object p0, LZX;->b:LYX;

    sget-wide p0, LZX;->c:J

    return-wide p0
.end method

.method public static m0(I)Z
    .locals 1

    const v0, 0x8000

    and-int/2addr p0, v0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static n0(I)Z
    .locals 3

    const/16 v0, 0xf

    const/4 v1, 0x1

    if-eq p0, v0, :cond_6

    const/16 v0, 0xff

    if-eq p0, v0, :cond_6

    const v0, 0x8000

    const/4 v2, 0x0

    if-eq p0, v0, :cond_4

    const v0, 0x800f

    if-eq p0, v0, :cond_1

    const v0, 0x80ff

    if-eq p0, v0, :cond_6

    if-nez p0, :cond_0

    return v1

    :cond_0
    return v2

    :cond_1
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1c

    if-lt p0, v0, :cond_3

    const/16 v0, 0x1d

    if-le p0, v0, :cond_2

    goto :goto_0

    :cond_2
    return v2

    :cond_3
    :goto_0
    return v1

    :cond_4
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1e

    if-lt p0, v0, :cond_5

    return v1

    :cond_5
    return v2

    :cond_6
    return v1
.end method

.method public static final o0(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 1

    new-instance v0, Lje1;

    invoke-direct {v0, p1}, Lje1;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final p0(Ljava/lang/String;)I
    .locals 1

    const-string v0, "italic"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p0, 0x2

    return p0

    :cond_0
    const-string v0, "normal"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    const/4 p0, -0x1

    return p0
.end method

.method public static final q0(Lcom/facebook/react/bridge/ReadableArray;)Ljava/lang/String;
    .locals 5

    if-eqz p0, :cond_24

    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_23

    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_22

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v4

    sparse-switch v4, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v4, "stylistic-seventeen"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    goto/16 :goto_1

    :cond_1
    const-string v3, "\'ss17\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_1
    const-string v4, "stylistic-fourteen"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    goto/16 :goto_1

    :cond_2
    const-string v3, "\'ss14\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_2
    const-string v4, "stylistic-nineteen"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto/16 :goto_1

    :cond_3
    const-string v3, "\'ss19\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_3
    const-string v4, "common-ligatures"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    goto/16 :goto_1

    :cond_4
    const-string v3, "\'liga\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-string v3, "\'clig\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_4
    const-string v4, "small-caps"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    goto/16 :goto_1

    :cond_5
    const-string v3, "\'smcp\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_5
    const-string v4, "no-discretionary-ligatures"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    goto/16 :goto_1

    :cond_6
    const-string v3, "\'dlig\' off"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_6
    const-string v4, "stylistic-twenty"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    goto/16 :goto_1

    :cond_7
    const-string v3, "\'ss20\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_7
    const-string v4, "stylistic-twelve"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    goto/16 :goto_1

    :cond_8
    const-string v3, "\'ss12\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_8
    const-string v4, "stylistic-sixteen"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    goto/16 :goto_1

    :cond_9
    const-string v3, "\'ss16\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_9
    const-string v4, "stylistic-two"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    goto/16 :goto_1

    :cond_a
    const-string v3, "\'ss02\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_a
    const-string v4, "stylistic-ten"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    goto/16 :goto_1

    :cond_b
    const-string v3, "\'ss10\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_b
    const-string v4, "stylistic-six"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    goto/16 :goto_1

    :cond_c
    const-string v3, "\'ss06\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_c
    const-string v4, "stylistic-one"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_d

    goto/16 :goto_1

    :cond_d
    const-string v3, "\'ss01\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_d
    const-string v4, "stylistic-nine"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_e

    goto/16 :goto_1

    :cond_e
    const-string v3, "\'ss09\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_e
    const-string v4, "stylistic-four"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    goto/16 :goto_1

    :cond_f
    const-string v3, "\'ss04\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_f
    const-string v4, "stylistic-five"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_10

    goto/16 :goto_1

    :cond_10
    const-string v3, "\'ss05\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_10
    const-string v4, "no-historical-ligatures"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_11

    goto/16 :goto_1

    :cond_11
    const-string v3, "\'hlig\' off"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_11
    const-string v4, "stylistic-eleven"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_12

    goto/16 :goto_1

    :cond_12
    const-string v3, "\'ss11\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_12
    const-string v4, "stylistic-three"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_13

    goto/16 :goto_1

    :cond_13
    const-string v3, "\'ss03\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_13
    const-string v4, "stylistic-seven"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_14

    goto/16 :goto_1

    :cond_14
    const-string v3, "\'ss07\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_14
    const-string v4, "stylistic-eight"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_15

    goto/16 :goto_1

    :cond_15
    const-string v3, "\'ss08\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_15
    const-string v4, "no-common-ligatures"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_16

    goto/16 :goto_1

    :cond_16
    const-string v3, "\'liga\' off"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-string v3, "\'clig\' off"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_16
    const-string v4, "contextual"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_17

    goto/16 :goto_1

    :cond_17
    const-string v3, "\'calt\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_17
    const-string v4, "no-contextual"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_18

    goto/16 :goto_1

    :cond_18
    const-string v3, "\'calt\' off"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_18
    const-string v4, "oldstyle-nums"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    goto/16 :goto_1

    :cond_19
    const-string v3, "\'onum\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_19
    const-string v4, "discretionary-ligatures"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1a

    goto/16 :goto_1

    :cond_1a
    const-string v3, "\'dlig\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :sswitch_1a
    const-string v4, "tabular-nums"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1b

    goto/16 :goto_1

    :cond_1b
    const-string v3, "\'tnum\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :sswitch_1b
    const-string v4, "historical-ligatures"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1c

    goto :goto_1

    :cond_1c
    const-string v3, "\'hlig\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :sswitch_1c
    const-string v4, "lining-nums"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1d

    goto :goto_1

    :cond_1d
    const-string v3, "\'lnum\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :sswitch_1d
    const-string v4, "proportional-nums"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1e

    goto :goto_1

    :cond_1e
    const-string v3, "\'pnum\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :sswitch_1e
    const-string v4, "stylistic-eighteen"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1f

    goto :goto_1

    :cond_1f
    const-string v3, "\'ss18\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :sswitch_1f
    const-string v4, "stylistic-fifteen"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_20

    goto :goto_1

    :cond_20
    const-string v3, "\'ss15\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :sswitch_20
    const-string v4, "stylistic-thirteen"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_21

    goto :goto_1

    :cond_21
    const-string v3, "\'ss13\'"

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_22
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_23
    const-string p0, ", "

    invoke-static {p0, v0}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_24
    :goto_2
    const/4 p0, 0x0

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7634064c -> :sswitch_20
        -0x733f3500 -> :sswitch_1f
        -0x5b760864 -> :sswitch_1e
        -0x473fc7cb -> :sswitch_1d
        -0x3f4391b7 -> :sswitch_1c
        -0x35963f7b -> :sswitch_1b
        -0x2e038ca3 -> :sswitch_1a
        -0x28122b79 -> :sswitch_19
        -0x2751e650 -> :sswitch_18
        0xed8e6dd -> :sswitch_17
        0x1051fb51 -> :sswitch_16
        0x1147aaf2 -> :sswitch_15
        0x11ac52f2 -> :sswitch_14
        0x12700270 -> :sswitch_13
        0x127f6801 -> :sswitch_12
        0x24079c3e -> :sswitch_11
        0x3698ad11 -> :sswitch_10
        0x3a60dbef -> :sswitch_f
        0x3a60f263 -> :sswitch_e
        0x3a647def -> :sswitch_d
        0x3bb0ad89 -> :sswitch_c
        0x3bb0bc05 -> :sswitch_b
        0x3bb0bf40 -> :sswitch_a
        0x3bb0c16f -> :sswitch_9
        0x3d6f745f -> :sswitch_8
        0x3e3b2c96 -> :sswitch_7
        0x3e3b33ee -> :sswitch_6
        0x40870c7b -> :sswitch_5
        0x468813e7 -> :sswitch_4
        0x48f49866 -> :sswitch_3
        0x573c3149 -> :sswitch_2
        0x62414bbd -> :sswitch_1
        0x7cff8d4a -> :sswitch_0
    .end sparse-switch
.end method

.method public static final r0(Ljava/lang/String;)I
    .locals 1

    if-eqz p0, :cond_9

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "bold"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto/16 :goto_0

    :sswitch_1
    const-string v0, "900"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 p0, 0x384

    return p0

    :sswitch_2
    const-string v0, "800"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    const/16 p0, 0x320

    return p0

    :sswitch_3
    const-string v0, "700"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    const/16 p0, 0x2bc

    return p0

    :sswitch_4
    const-string v0, "600"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    const/16 p0, 0x258

    return p0

    :sswitch_5
    const-string v0, "500"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_0

    :cond_4
    const/16 p0, 0x1f4

    return p0

    :sswitch_6
    const-string v0, "400"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8

    goto :goto_0

    :sswitch_7
    const-string v0, "300"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto :goto_0

    :cond_5
    const/16 p0, 0x12c

    return p0

    :sswitch_8
    const-string v0, "200"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto :goto_0

    :cond_6
    const/16 p0, 0xc8

    return p0

    :sswitch_9
    const-string v0, "100"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_7

    goto :goto_0

    :cond_7
    const/16 p0, 0x64

    return p0

    :sswitch_a
    const-string v0, "normal"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8

    goto :goto_0

    :cond_8
    const/16 p0, 0x190

    return p0

    :cond_9
    :goto_0
    const/4 p0, -0x1

    return p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x3df94319 -> :sswitch_a
        0xbdf1 -> :sswitch_9
        0xc1b2 -> :sswitch_8
        0xc573 -> :sswitch_7
        0xc934 -> :sswitch_6
        0xccf5 -> :sswitch_5
        0xd0b6 -> :sswitch_4
        0xd477 -> :sswitch_3
        0xd838 -> :sswitch_2
        0xdbf9 -> :sswitch_1
        0x2e3a85 -> :sswitch_0
    .end sparse-switch
.end method

.method public static s0(Landroid/content/Context;Ljava/lang/String;)Lcy;
    .locals 6

    new-instance v0, Lcy;

    invoke-direct {v0, p1}, Lcy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    const/16 v2, 0x80

    invoke-virtual {v1, p1, v2}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    move-result-object v2

    if-eqz v2, :cond_e

    const-string p1, "expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS"

    invoke-virtual {v2, v1, p1}, Landroid/content/pm/PackageItemInfo;->loadXmlMetaData(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/res/XmlResourceParser;

    move-result-object p1

    if-eqz p1, :cond_d

    :cond_0
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_c

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    sparse-switch v2, :sswitch_data_0

    goto/16 :goto_2

    :sswitch_0
    const-string v2, "external-files-path"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_2

    :cond_1
    invoke-virtual {p0, v4}, Landroid/content/Context;->getExternalFilesDirs(Ljava/lang/String;)[Ljava/io/File;

    move-result-object v1

    const-string v2, "getExternalFilesDirs(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v2, v1

    if-nez v2, :cond_2

    move-object v1, v4

    :cond_2
    if-eqz v1, :cond_3

    aget-object v1, v1, v3

    goto :goto_3

    :cond_3
    :goto_1
    move-object v1, v4

    goto :goto_3

    :sswitch_1
    const-string v2, "cache-path"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v1

    goto :goto_3

    :sswitch_2
    const-string v2, "external-path"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_2

    :cond_5
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v1

    goto :goto_3

    :sswitch_3
    const-string v2, "root-path"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_2

    :cond_6
    sget-object v1, Lexpo/modules/clipboard/ClipboardFileProvider;->c:Ljava/io/File;

    goto :goto_3

    :sswitch_4
    const-string v2, "external-cache-path"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto :goto_2

    :cond_7
    invoke-virtual {p0}, Landroid/content/Context;->getExternalCacheDirs()[Ljava/io/File;

    move-result-object v1

    const-string v2, "getExternalCacheDirs(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v2, v1

    if-nez v2, :cond_8

    move-object v1, v4

    :cond_8
    if-eqz v1, :cond_3

    aget-object v1, v1, v3

    goto :goto_3

    :sswitch_5
    const-string v2, "files-path"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    :goto_2
    goto :goto_1

    :cond_9
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    :goto_3
    if-eqz v1, :cond_0

    const-string v2, "name"

    invoke-interface {p1, v4, v2}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v5, "path"

    invoke-interface {p1, v4, v5}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    sget-object v5, Lexpo/modules/clipboard/ClipboardFileProvider;->c:Ljava/io/File;

    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v4

    aget-object v3, v4, v3

    if-eqz v3, :cond_a

    new-instance v4, Ljava/io/File;

    invoke-direct {v4, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v1, v4

    :cond_a
    if-eqz v2, :cond_b

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_b

    :try_start_0
    invoke-virtual {v1}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v3, v0, Lcy;->b:Ljava/util/HashMap;

    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    :catch_0
    move-exception p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Failed to resolve canonical path for "

    invoke-static {v1, v0}, LxM;->d(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Name must not be empty"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_c
    return-object v0

    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Missing expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Couldn\'t find meta-data for provider with authority "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :sswitch_data_0
    .sparse-switch
        -0x61eb4245 -> :sswitch_5
        -0x511a7d2e -> :sswitch_4
        -0x366fbdd0 -> :sswitch_3
        -0x2fd3719 -> :sswitch_2
        -0x106c870 -> :sswitch_1
        0x4e0108fd -> :sswitch_0
    .end sparse-switch
.end method

.method public static final t0(JJ)J
    .locals 6

    const/16 v0, 0x20

    shr-long v1, p0, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    shr-long v2, p2, v0

    long-to-int v2, v2

    int-to-float v2, v2

    add-float/2addr v1, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    and-long p1, p2, v2

    long-to-int p1, p1

    int-to-float p1, p1

    add-float/2addr p0, p1

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v4, p0

    shl-long p0, p1, v0

    and-long p2, v4, v2

    or-long/2addr p0, p2

    return-wide p0
.end method

.method public static synthetic u0(Lym0;Ljava/lang/String;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    check-cast p0, Ltl0;

    invoke-virtual {p0, p1, p2, v0, p3}, Ltl0;->g(Ljava/lang/String;Lorg/json/JSONObject;LAg1;LAF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static v0(Lym0;Ljava/lang/String;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;
    .locals 7

    move-object v0, p0

    check-cast v0, Ltl0;

    iget-object p0, v0, Ltl0;->c:LpD;

    invoke-virtual {p0}, LmV1;->a()LQ01;

    move-result-object p0

    check-cast p0, LoD;

    invoke-virtual {p0}, LoD;->getHttpTimeout()I

    move-result v4

    const-string v2, "PUT"

    const/4 v5, 0x0

    move-object v1, p1

    move-object v3, p2

    move-object v6, p3

    invoke-virtual/range {v0 .. v6}, Ltl0;->e(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LAF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final w0(Ljava/io/InputStream;)[B
    .locals 3

    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-virtual {p0}, Ljava/io/InputStream;->available()I

    move-result v1

    const/16 v2, 0x2000

    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    invoke-static {p0, v0, v2}, LFB1;->T(Ljava/io/InputStream;Ljava/io/OutputStream;I)J

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    const-string v0, "toByteArray(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final x0(ILGe0;LXB;)LwB;
    .locals 2

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-ne v0, v1, :cond_0

    new-instance v0, LwB;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1, p0}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {p2, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, LwB;

    invoke-virtual {v0, p1}, LwB;->i(LGe0;)V

    return-object v0
.end method

.method public static final y0(LTr0;LXB;)Landroidx/compose/ui/graphics/vector/VectorPainter;
    .locals 12

    sget-object v0, LTC;->h:LD02;

    check-cast p1, LfC;

    invoke-virtual {p1, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcR;

    iget v1, p0, LTr0;->j:I

    int-to-float v1, v1

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v3, v1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    const/16 v5, 0x20

    shl-long/2addr v3, v5

    const-wide v6, 0xffffffffL

    and-long/2addr v1, v6

    or-long/2addr v1, v3

    invoke-virtual {p1, v1, v2}, LfC;->e(J)Z

    move-result v1

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_0

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_4

    :cond_0
    new-instance v1, LKi0;

    invoke-direct {v1}, LKi0;-><init>()V

    iget-object v2, p0, LTr0;->f:Lim2;

    invoke-static {v1, v2}, LFB1;->V(LKi0;Lim2;)V

    iget v2, p0, LTr0;->b:F

    iget v3, p0, LTr0;->c:F

    invoke-interface {v0, v2}, LcR;->f0(F)F

    move-result v2

    invoke-interface {v0, v3}, LcR;->f0(F)F

    move-result v0

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v8, v0

    shl-long/2addr v2, v5

    and-long/2addr v8, v6

    or-long/2addr v2, v8

    iget v0, p0, LTr0;->d:F

    iget v4, p0, LTr0;->e:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v8

    if-eqz v8, :cond_1

    shr-long v8, v2, v5

    long-to-int v0, v8

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    :cond_1
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v8

    if-eqz v8, :cond_2

    and-long v8, v2, v6

    long-to-int v4, v8

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    :cond_2
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v8, v0

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v10, v0

    shl-long v4, v8, v5

    and-long/2addr v6, v10

    or-long/2addr v4, v6

    new-instance v0, Landroidx/compose/ui/graphics/vector/VectorPainter;

    invoke-direct {v0, v1}, Landroidx/compose/ui/graphics/vector/VectorPainter;-><init>(LKi0;)V

    iget-object v1, p0, LTr0;->a:Ljava/lang/String;

    iget-wide v6, p0, LTr0;->g:J

    iget v8, p0, LTr0;->h:I

    const-wide/16 v9, 0x10

    cmp-long v9, v6, v9

    if-eqz v9, :cond_3

    new-instance v9, LPo;

    invoke-direct {v9, v6, v7, v8}, LPo;-><init>(JI)V

    goto :goto_0

    :cond_3
    const/4 v9, 0x0

    :goto_0
    iget-boolean p0, p0, LTr0;->i:Z

    new-instance v6, LoV1;

    invoke-direct {v6, v2, v3}, LoV1;-><init>(J)V

    iget-object v2, v0, Landroidx/compose/ui/graphics/vector/VectorPainter;->e:LOl1;

    invoke-virtual {v2, v6}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v2, v0, Landroidx/compose/ui/graphics/vector/VectorPainter;->f:LOl1;

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    invoke-virtual {v2, p0}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object p0, v0, Landroidx/compose/ui/graphics/vector/VectorPainter;->g:LWl2;

    iget-object v2, p0, LWl2;->g:LOl1;

    invoke-virtual {v2, v9}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v2, p0, LWl2;->i:LOl1;

    new-instance v3, LoV1;

    invoke-direct {v3, v4, v5}, LoV1;-><init>(J)V

    invoke-virtual {v2, v3}, LOl1;->setValue(Ljava/lang/Object;)V

    iput-object v1, p0, LWl2;->c:Ljava/lang/String;

    invoke-virtual {p1, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v2, v0

    :cond_4
    check-cast v2, Landroidx/compose/ui/graphics/vector/VectorPainter;

    return-object v2
.end method

.method public static final z0(LND1;LND1;)Z
    .locals 1

    if-eqz p0, :cond_1

    instance-of v0, p0, LND1;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LND1;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, LND1;->c:LP7;

    iget-object p1, p1, LND1;->c:LP7;

    invoke-static {p0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method


# virtual methods
.method public A()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LFB1;->X()V

    const/4 v0, 0x0

    throw v0
.end method

.method public B(LAQ1;)I
    .locals 1

    const-string v0, "enumDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->X()V

    const/4 p1, 0x0

    throw p1
.end method

.method public C()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public D(LAQ1;I)Z
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->u()Z

    move-result p1

    return p1
.end method

.method public abstract E()B
.end method

.method public F(LAQ1;I)D
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->s()D

    move-result-wide p1

    return-wide p1
.end method

.method public abstract J0(Lgg2;LxI0;)LaJ1;
.end method

.method public abstract N()Ljava/lang/String;
.end method

.method public X()V
    .locals 4

    new-instance v0, Lkotlinx/serialization/SerializationException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " can\'t retrieve untyped values"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public b(LAQ1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public c(LAQ1;)LkC;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public e(LOr1;I)LGM;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LiP0;->h(I)LAQ1;

    move-result-object p1

    invoke-virtual {p0, p1}, LFB1;->k(LAQ1;)LGM;

    move-result-object p1

    return-object p1
.end method

.method public e0(I)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, LFB1;->g0()LH9;

    move-result-object v0

    invoke-virtual {v0, p1}, LH9;->h(I)LPy0;

    move-result-object v0

    iget v1, v0, LPy0;->a:I

    sub-int/2addr p1, v1

    iget-object v0, v0, LPy0;->c:LxL0;

    invoke-interface {v0}, LxL0;->getType()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public f(LOr1;I)C
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->v()C

    move-result p1

    return p1
.end method

.method public abstract g0()LH9;
.end method

.method public h(LOr1;I)B
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->E()B

    move-result p1

    return p1
.end method

.method public h0(I)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, LFB1;->g0()LH9;

    move-result-object v0

    invoke-virtual {v0, p1}, LH9;->h(I)LPy0;

    move-result-object v0

    iget v1, v0, LPy0;->a:I

    sub-int v1, p1, v1

    iget-object v0, v0, LPy0;->c:LxL0;

    invoke-interface {v0}, LxL0;->getKey()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    new-instance v0, LRO;

    invoke-direct {v0, p1}, LRO;-><init>(I)V

    return-object v0
.end method

.method public i(LAQ1;I)Ljava/lang/String;
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->A()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public abstract j()I
.end method

.method public k(LAQ1;)LGM;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public l(LAQ1;I)I
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->j()I

    move-result p1

    return p1
.end method

.method public abstract m()J
.end method

.method public o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "deserializer"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p3}, LyF0;->getDescriptor()LAQ1;

    move-result-object p1

    invoke-interface {p1}, LAQ1;->c()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-interface {p0}, LGM;->C()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return-object p1

    :cond_1
    :goto_0
    invoke-virtual {p0, p3}, LFB1;->t(LyF0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public abstract p()S
.end method

.method public q()F
    .locals 1

    invoke-virtual {p0}, LFB1;->X()V

    const/4 v0, 0x0

    throw v0
.end method

.method public r(LAQ1;I)J
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->m()J

    move-result-wide p1

    return-wide p1
.end method

.method public s()D
    .locals 1

    invoke-virtual {p0}, LFB1;->X()V

    const/4 v0, 0x0

    throw v0
.end method

.method public t(LyF0;)Ljava/lang/Object;
    .locals 1

    const-string v0, "deserializer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, p0}, LyF0;->deserialize(LGM;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LFB1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-virtual {p0}, LFB1;->N()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_0
    .end packed-switch
.end method

.method public u()Z
    .locals 1

    invoke-virtual {p0}, LFB1;->X()V

    const/4 v0, 0x0

    throw v0
.end method

.method public v()C
    .locals 1

    invoke-virtual {p0}, LFB1;->X()V

    const/4 v0, 0x0

    throw v0
.end method

.method public w(LAQ1;I)F
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->q()F

    move-result p1

    return p1
.end method

.method public y(LOr1;I)S
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LFB1;->p()S

    move-result p1

    return p1
.end method

.method public z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "deserializer"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p3}, LFB1;->t(LyF0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
