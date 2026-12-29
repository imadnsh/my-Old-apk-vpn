.class public final Lda;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lha;

.field public final b:I

.field public final c:J

.field public final d:LY82;

.field public final e:Ljava/lang/CharSequence;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lha;IIJ)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v10, p1

    move/from16 v4, p2

    move/from16 v11, p3

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v10, v0, Lda;->a:Lha;

    iput v4, v0, Lda;->b:I

    move-wide/from16 v12, p4

    iput-wide v12, v0, Lda;->c:J

    invoke-static {v12, v13}, LqE;->i(J)I

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v12, v13}, LqE;->j(J)I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."

    invoke-static {v1}, Ltw0;->a(Ljava/lang/String;)V

    :goto_0
    const/4 v14, 0x1

    if-lt v4, v14, :cond_1

    goto :goto_1

    :cond_1
    const-string v1, "maxLines should be greater than 0"

    invoke-static {v1}, Ltw0;->a(Ljava/lang/String;)V

    :goto_1
    iget-object v1, v10, Lha;->b:LF92;

    iget-object v2, v10, Lha;->h:Ljava/lang/CharSequence;

    const/4 v3, 0x5

    const/4 v5, 0x4

    const/4 v6, 0x2

    if-ne v11, v6, :cond_9

    iget-object v8, v1, LF92;->a:LPX1;

    iget-wide v8, v8, LPX1;->h:J

    const/16 v17, 0x0

    invoke-static/range {v17 .. v17}, LyB2;->E(I)J

    move-result-wide v6

    invoke-static {v8, v9, v6, v7}, LM92;->a(JJ)Z

    move-result v6

    if-nez v6, :cond_8

    iget-object v6, v1, LF92;->a:LPX1;

    iget-wide v6, v6, LPX1;->h:J

    sget-wide v8, LM92;->c:J

    invoke-static {v6, v7, v8, v9}, LM92;->a(JJ)Z

    move-result v6

    if-nez v6, :cond_8

    iget-object v6, v1, LF92;->b:Lql1;

    iget v6, v6, Lql1;->a:I

    if-nez v6, :cond_2

    goto :goto_3

    :cond_2
    if-ne v6, v3, :cond_3

    goto :goto_3

    :cond_3
    if-ne v6, v5, :cond_4

    goto :goto_3

    :cond_4
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-nez v6, :cond_5

    goto :goto_3

    :cond_5
    instance-of v6, v2, Landroid/text/Spannable;

    if-eqz v6, :cond_6

    move-object v6, v2

    check-cast v6, Landroid/text/Spannable;

    goto :goto_2

    :cond_6
    const/4 v6, 0x0

    :goto_2
    if-nez v6, :cond_7

    new-instance v6, Landroid/text/SpannableString;

    invoke-direct {v6, v2}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    :cond_7
    move-object v2, v6

    const-class v6, LBu0;

    invoke-static {v2, v6}, Lfk0;->O(Landroid/text/Spanned;Ljava/lang/Class;)Z

    move-result v6

    if-nez v6, :cond_8

    new-instance v6, LBu0;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v7

    sub-int/2addr v7, v14

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v8

    sub-int/2addr v8, v14

    const/16 v9, 0x21

    invoke-interface {v2, v6, v7, v8, v9}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_8
    :goto_3
    move-object v9, v2

    goto :goto_4

    :cond_9
    const/16 v17, 0x0

    goto :goto_3

    :goto_4
    iput-object v9, v0, Lda;->e:Ljava/lang/CharSequence;

    iget-object v2, v1, LF92;->b:Lql1;

    iget-object v1, v1, LF92;->a:LPX1;

    iget v6, v2, Lql1;->a:I

    const/4 v7, 0x3

    if-ne v6, v14, :cond_a

    move v8, v7

    goto :goto_6

    :cond_a
    const/4 v8, 0x2

    if-ne v6, v8, :cond_b

    move v8, v5

    goto :goto_6

    :cond_b
    if-ne v6, v7, :cond_c

    const/4 v8, 0x2

    goto :goto_6

    :cond_c
    if-ne v6, v3, :cond_d

    goto :goto_5

    :cond_d
    const/4 v8, 0x6

    if-ne v6, v8, :cond_e

    move v8, v14

    goto :goto_6

    :cond_e
    :goto_5
    move/from16 v8, v17

    :goto_6
    if-ne v6, v5, :cond_f

    move v6, v14

    goto :goto_7

    :cond_f
    move/from16 v6, v17

    :goto_7
    iget v15, v2, Lql1;->h:I

    const/16 v3, 0x20

    const/4 v5, 0x2

    if-ne v15, v5, :cond_11

    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    if-gt v15, v3, :cond_10

    move v15, v5

    goto :goto_8

    :cond_10
    const/4 v15, 0x4

    goto :goto_8

    :cond_11
    move/from16 v15, v17

    :goto_8
    iget v2, v2, Lql1;->g:I

    and-int/lit16 v3, v2, 0xff

    if-ne v3, v14, :cond_12

    goto :goto_9

    :cond_12
    if-ne v3, v5, :cond_13

    move v3, v2

    move v2, v6

    move v6, v14

    goto :goto_a

    :cond_13
    if-ne v3, v7, :cond_14

    move v3, v2

    move v2, v6

    const/4 v6, 0x2

    goto :goto_a

    :cond_14
    :goto_9
    move v3, v2

    move v2, v6

    move/from16 v6, v17

    :goto_a
    shr-int/lit8 v5, v3, 0x8

    and-int/lit16 v5, v5, 0xff

    if-ne v5, v14, :cond_15

    goto :goto_b

    :cond_15
    const/4 v14, 0x2

    if-ne v5, v14, :cond_16

    move v5, v7

    const/4 v7, 0x1

    goto :goto_c

    :cond_16
    if-ne v5, v7, :cond_17

    move v5, v7

    const/4 v7, 0x2

    goto :goto_c

    :cond_17
    const/4 v14, 0x4

    if-ne v5, v14, :cond_18

    move v5, v7

    goto :goto_c

    :cond_18
    :goto_b
    move v5, v7

    move/from16 v7, v17

    :goto_c
    shr-int/lit8 v3, v3, 0x10

    and-int/lit16 v3, v3, 0xff

    const/4 v14, 0x1

    if-ne v3, v14, :cond_19

    const/4 v14, 0x2

    goto :goto_d

    :cond_19
    const/4 v14, 0x2

    if-ne v3, v14, :cond_1a

    move-object v3, v1

    move v1, v8

    const/4 v8, 0x1

    goto :goto_e

    :cond_1a
    :goto_d
    move-object v3, v1

    move v1, v8

    move/from16 v8, v17

    :goto_e
    if-ne v11, v14, :cond_1b

    sget-object v16, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    :goto_f
    move v5, v15

    const/16 v18, 0x20

    move-object v15, v3

    move-object/from16 v3, v16

    goto :goto_10

    :cond_1b
    const/4 v5, 0x5

    if-ne v11, v5, :cond_1c

    sget-object v16, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    goto :goto_f

    :cond_1c
    const/4 v5, 0x4

    if-ne v11, v5, :cond_1d

    sget-object v16, Landroid/text/TextUtils$TruncateAt;->START:Landroid/text/TextUtils$TruncateAt;

    goto :goto_f

    :cond_1d
    move v5, v15

    const/16 v18, 0x20

    move-object v15, v3

    const/4 v3, 0x0

    :goto_10
    invoke-virtual/range {v0 .. v9}, Lda;->a(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)LY82;

    move-result-object v14

    iget-object v0, v14, LY82;->f:Landroid/text/Layout;

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    move/from16 v16, v1

    const/16 v1, 0x23

    if-ge v4, v1, :cond_1e

    iget-object v1, v10, Lha;->g:Leb;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getLetterSpacing()F

    move-result v1

    const/4 v4, 0x0

    cmpg-float v1, v1, v4

    if-nez v1, :cond_1f

    :cond_1e
    const/4 v10, 0x2

    move-object/from16 v0, p0

    move/from16 v4, p2

    move/from16 v1, v16

    goto :goto_13

    :cond_1f
    const/4 v1, 0x4

    if-ne v11, v1, :cond_20

    :goto_11
    const/4 v1, 0x0

    goto :goto_12

    :cond_20
    const/4 v1, 0x5

    if-ne v11, v1, :cond_1e

    goto :goto_11

    :goto_12
    invoke-virtual {v0, v1}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v4

    if-lez v4, :cond_1e

    invoke-virtual {v0, v1}, Landroid/text/Layout;->getEllipsisStart(I)I

    move-result v4

    invoke-virtual {v0, v1}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v0

    add-int/2addr v0, v4

    invoke-interface {v9, v1, v4}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v10

    invoke-interface {v9, v0, v10}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    const/4 v9, 0x3

    new-array v9, v9, [Ljava/lang/CharSequence;

    aput-object v4, v9, v1

    const-string/jumbo v1, "\u2026"

    const/16 v19, 0x1

    aput-object v1, v9, v19

    const/4 v10, 0x2

    aput-object v0, v9, v10

    invoke-static {v9}, Landroid/text/TextUtils;->concat([Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    move-object/from16 v0, p0

    move/from16 v4, p2

    move/from16 v1, v16

    invoke-virtual/range {v0 .. v9}, Lda;->a(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)LY82;

    move-result-object v14

    :goto_13
    iget v9, v14, LY82;->g:I

    if-ne v11, v10, :cond_25

    invoke-virtual {v14}, LY82;->a()I

    move-result v11

    move/from16 v16, v10

    invoke-static {v12, v13}, LqE;->g(J)I

    move-result v10

    if-le v11, v10, :cond_26

    const/4 v10, 0x1

    if-le v4, v10, :cond_26

    invoke-static {v12, v13}, LqE;->g(J)I

    move-result v4

    const/4 v10, 0x0

    :goto_14
    if-ge v10, v9, :cond_22

    invoke-virtual {v14, v10}, LY82;->e(I)F

    move-result v11

    int-to-float v12, v4

    cmpl-float v11, v11, v12

    if-lez v11, :cond_21

    goto :goto_15

    :cond_21
    add-int/lit8 v10, v10, 0x1

    goto :goto_14

    :cond_22
    move v10, v9

    :goto_15
    if-ltz v10, :cond_24

    iget v4, v0, Lda;->b:I

    if-eq v10, v4, :cond_24

    const/4 v4, 0x1

    if-ge v10, v4, :cond_23

    const/4 v4, 0x1

    goto :goto_16

    :cond_23
    move v4, v10

    :goto_16
    iget-object v9, v0, Lda;->e:Ljava/lang/CharSequence;

    invoke-virtual/range {v0 .. v9}, Lda;->a(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)LY82;

    move-result-object v14

    :cond_24
    iput-object v14, v0, Lda;->d:LY82;

    goto :goto_17

    :cond_25
    move/from16 v16, v10

    :cond_26
    iput-object v14, v0, Lda;->d:LY82;

    :goto_17
    iget-object v1, v0, Lda;->a:Lha;

    iget-object v1, v1, Lha;->g:Leb;

    iget-object v2, v15, LPX1;->a:LD82;

    invoke-interface {v2}, LD82;->c()LRq;

    move-result-object v2

    invoke-virtual {v0}, Lda;->d()F

    move-result v3

    invoke-virtual {v0}, Lda;->b()F

    move-result v4

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v5, v3

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v3, v3

    shl-long v5, v5, v18

    const-wide v7, 0xffffffffL

    and-long/2addr v3, v7

    or-long/2addr v3, v5

    iget-object v5, v15, LPX1;->a:LD82;

    invoke-interface {v5}, LD82;->a()F

    move-result v5

    invoke-virtual {v1, v2, v3, v4, v5}, Leb;->c(LRq;JF)V

    iget-object v1, v0, Lda;->d:LY82;

    iget-object v1, v1, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v2

    instance-of v2, v2, Landroid/text/Spanned;

    if-nez v2, :cond_28

    :cond_27
    const/4 v1, 0x0

    goto :goto_18

    :cond_28
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type android.text.Spanned"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroid/text/Spanned;

    const/4 v4, -0x1

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v5

    const-class v6, LrS1;

    invoke-interface {v2, v4, v5, v6}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    move-result v4

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-eq v4, v2, :cond_27

    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroid/text/Spanned;

    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/4 v3, 0x0

    invoke-interface {v2, v3, v1, v6}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [LrS1;

    :goto_18
    if-eqz v1, :cond_29

    array-length v2, v1

    const/4 v3, 0x0

    :goto_19
    if-ge v3, v2, :cond_29

    aget-object v4, v1, v3

    invoke-virtual {v0}, Lda;->d()F

    move-result v5

    invoke-virtual {v0}, Lda;->b()F

    move-result v6

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v9, v5

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v5, v5

    shl-long v9, v9, v18

    and-long/2addr v5, v7

    or-long/2addr v5, v9

    iget-object v4, v4, LrS1;->c:LOl1;

    new-instance v9, LoV1;

    invoke-direct {v9, v5, v6}, LoV1;-><init>(J)V

    invoke-virtual {v4, v9}, LOl1;->setValue(Ljava/lang/Object;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_19

    :cond_29
    iget-object v1, v0, Lda;->e:Ljava/lang/CharSequence;

    instance-of v2, v1, Landroid/text/Spanned;

    if-nez v2, :cond_2a

    sget-object v1, Ls00;->a:Ls00;

    goto/16 :goto_26

    :cond_2a
    move-object v2, v1

    check-cast v2, Landroid/text/Spanned;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v3, Ljo1;

    const/4 v4, 0x0

    invoke-interface {v2, v4, v1, v3}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v1

    new-instance v3, Ljava/util/ArrayList;

    array-length v4, v1

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    array-length v4, v1

    const/4 v7, 0x0

    :goto_1a
    if-ge v7, v4, :cond_35

    aget-object v5, v1, v7

    check-cast v5, Ljo1;

    invoke-interface {v2, v5}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v6

    invoke-interface {v2, v5}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v8

    iget-object v9, v0, Lda;->d:LY82;

    iget-object v9, v9, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v9, v6}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v9

    iget v10, v0, Lda;->b:I

    if-lt v9, v10, :cond_2b

    const/4 v10, 0x1

    goto :goto_1b

    :cond_2b
    const/4 v10, 0x0

    :goto_1b
    iget-object v11, v0, Lda;->d:LY82;

    iget-object v11, v11, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v11, v9}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v11

    if-lez v11, :cond_2c

    iget-object v11, v0, Lda;->d:LY82;

    iget-object v11, v11, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v11, v9}, Landroid/text/Layout;->getLineStart(I)I

    move-result v11

    iget-object v12, v0, Lda;->d:LY82;

    iget-object v12, v12, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v12, v9}, Landroid/text/Layout;->getEllipsisStart(I)I

    move-result v12

    add-int/2addr v12, v11

    if-le v8, v12, :cond_2c

    const/4 v11, 0x1

    goto :goto_1c

    :cond_2c
    const/4 v11, 0x0

    :goto_1c
    iget-object v12, v0, Lda;->d:LY82;

    invoke-virtual {v12, v9}, LY82;->f(I)I

    move-result v12

    if-le v8, v12, :cond_2d

    const/4 v8, 0x1

    goto :goto_1d

    :cond_2d
    const/4 v8, 0x0

    :goto_1d
    if-nez v11, :cond_2e

    if-nez v8, :cond_2e

    if-eqz v10, :cond_2f

    :cond_2e
    move/from16 v12, v16

    const/4 v11, 0x0

    const/4 v14, 0x1

    goto/16 :goto_24

    :cond_2f
    iget-object v8, v0, Lda;->d:LY82;

    iget-object v8, v8, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v8, v6}, Landroid/text/Layout;->isRtlCharAt(I)Z

    move-result v8

    if-eqz v8, :cond_30

    sget-object v8, LIH1;->b:LIH1;

    goto :goto_1e

    :cond_30
    sget-object v8, LIH1;->a:LIH1;

    :goto_1e
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    const-string v10, "PlaceholderSpan is not laid out yet."

    if-eqz v8, :cond_33

    const/4 v14, 0x1

    if-ne v8, v14, :cond_32

    iget-object v8, v0, Lda;->d:LY82;

    const/4 v11, 0x0

    invoke-virtual {v8, v6, v11}, LY82;->h(IZ)F

    move-result v6

    iget-boolean v8, v5, Ljo1;->k:Z

    if-nez v8, :cond_31

    invoke-static {v10}, Ltw0;->c(Ljava/lang/String;)V

    :cond_31
    iget v8, v5, Ljo1;->i:I

    int-to-float v8, v8

    sub-float/2addr v6, v8

    const/4 v11, 0x0

    goto :goto_1f

    :cond_32
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_33
    const/4 v14, 0x1

    iget-object v8, v0, Lda;->d:LY82;

    const/4 v11, 0x0

    invoke-virtual {v8, v6, v11}, LY82;->h(IZ)F

    move-result v6

    :goto_1f
    iget-boolean v8, v5, Ljo1;->k:Z

    if-nez v8, :cond_34

    invoke-static {v10}, Ltw0;->c(Ljava/lang/String;)V

    :cond_34
    iget v8, v5, Ljo1;->i:I

    int-to-float v8, v8

    add-float/2addr v8, v6

    iget-object v10, v0, Lda;->d:LY82;

    iget v12, v5, Ljo1;->g:I

    packed-switch v12, :pswitch_data_0

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "unexpected verticalAlignment"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    invoke-virtual {v5}, Ljo1;->a()Landroid/graphics/Paint$FontMetricsInt;

    move-result-object v12

    iget v13, v12, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    iget v12, v12, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    add-int/2addr v13, v12

    invoke-virtual {v5}, Ljo1;->b()I

    move-result v12

    sub-int/2addr v13, v12

    div-int/lit8 v13, v13, 0x2

    int-to-float v12, v13

    invoke-virtual {v10, v9}, LY82;->d(I)F

    move-result v9

    :goto_20
    add-float/2addr v9, v12

    :goto_21
    move/from16 v12, v16

    goto :goto_23

    :pswitch_1
    invoke-virtual {v5}, Ljo1;->a()Landroid/graphics/Paint$FontMetricsInt;

    move-result-object v12

    iget v12, v12, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    int-to-float v12, v12

    invoke-virtual {v10, v9}, LY82;->d(I)F

    move-result v9

    add-float/2addr v9, v12

    invoke-virtual {v5}, Ljo1;->b()I

    move-result v10

    int-to-float v10, v10

    sub-float/2addr v9, v10

    goto :goto_21

    :pswitch_2
    invoke-virtual {v5}, Ljo1;->a()Landroid/graphics/Paint$FontMetricsInt;

    move-result-object v12

    iget v12, v12, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    int-to-float v12, v12

    invoke-virtual {v10, v9}, LY82;->d(I)F

    move-result v9

    goto :goto_20

    :pswitch_3
    invoke-virtual {v10, v9}, LY82;->g(I)F

    move-result v12

    invoke-virtual {v10, v9}, LY82;->e(I)F

    move-result v9

    add-float/2addr v9, v12

    invoke-virtual {v5}, Ljo1;->b()I

    move-result v10

    int-to-float v10, v10

    sub-float/2addr v9, v10

    move/from16 v12, v16

    int-to-float v10, v12

    div-float/2addr v9, v10

    goto :goto_23

    :pswitch_4
    move/from16 v12, v16

    invoke-virtual {v10, v9}, LY82;->e(I)F

    move-result v9

    invoke-virtual {v5}, Ljo1;->b()I

    move-result v10

    :goto_22
    int-to-float v10, v10

    sub-float/2addr v9, v10

    goto :goto_23

    :pswitch_5
    move/from16 v12, v16

    invoke-virtual {v10, v9}, LY82;->g(I)F

    move-result v9

    goto :goto_23

    :pswitch_6
    move/from16 v12, v16

    invoke-virtual {v10, v9}, LY82;->d(I)F

    move-result v9

    invoke-virtual {v5}, Ljo1;->b()I

    move-result v10

    goto :goto_22

    :goto_23
    invoke-virtual {v5}, Ljo1;->b()I

    move-result v5

    int-to-float v5, v5

    add-float/2addr v5, v9

    new-instance v10, LiE1;

    invoke-direct {v10, v6, v9, v8, v5}, LiE1;-><init>(FFFF)V

    goto :goto_25

    :goto_24
    const/4 v10, 0x0

    :goto_25
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v7, v7, 0x1

    move/from16 v16, v12

    goto/16 :goto_1a

    :cond_35
    move-object v1, v3

    :goto_26
    iput-object v1, v0, Lda;->f:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)LY82;
    .locals 16

    invoke-virtual/range {p0 .. p0}, Lda;->d()F

    move-result v2

    move-object/from16 v15, p0

    iget-object v0, v15, Lda;->a:Lha;

    iget-object v3, v0, Lha;->g:Leb;

    iget v6, v0, Lha;->l:I

    iget-object v14, v0, Lha;->i:LkJ0;

    iget-object v0, v0, Lha;->b:LF92;

    sget-object v1, Lfa;->a:Lea;

    iget-object v0, v0, LF92;->c:LVo1;

    if-eqz v0, :cond_0

    iget-object v0, v0, LVo1;->b:LBo1;

    if-eqz v0, :cond_0

    iget-boolean v0, v0, LBo1;->a:Z

    :goto_0
    move v7, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    new-instance v0, LY82;

    move/from16 v4, p1

    move/from16 v13, p2

    move-object/from16 v5, p3

    move/from16 v8, p4

    move/from16 v12, p5

    move/from16 v9, p6

    move/from16 v10, p7

    move/from16 v11, p8

    move-object/from16 v1, p9

    invoke-direct/range {v0 .. v14}, LY82;-><init>(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IZIIIIIILkJ0;)V

    return-object v0
.end method

.method public final b()F
    .locals 1

    iget-object v0, p0, Lda;->d:LY82;

    invoke-virtual {v0}, LY82;->a()I

    move-result v0

    int-to-float v0, v0

    return v0
.end method

.method public final c(LiE1;ILqP1;)J
    .locals 11

    invoke-static {p1}, Lbv2;->M(LiE1;)Landroid/graphics/RectF;

    move-result-object v4

    const/4 p1, 0x1

    const/4 v8, 0x0

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    if-ne p2, p1, :cond_1

    move p2, p1

    goto :goto_1

    :cond_1
    :goto_0
    move p2, v8

    :goto_1
    new-instance v6, Lca;

    const/4 v0, 0x0

    invoke-direct {v6, p3, v0}, Lca;-><init>(Ljava/lang/Object;I)V

    iget-object v0, p0, Lda;->d:LY82;

    iget-object p3, v0, LY82;->a:Landroid/text/TextPaint;

    iget-object v1, v0, LY82;->f:Landroid/text/Layout;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x22

    if-lt v2, v3, :cond_3

    if-ne p2, p1, :cond_2

    new-instance p2, LHU1;

    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object p3

    invoke-virtual {v0}, LY82;->j()Laj;

    move-result-object v0

    invoke-direct {p2, p3, v0}, LHU1;-><init>(Ljava/lang/CharSequence;Laj;)V

    new-instance p3, LBe;

    invoke-direct {p3, p2}, LBe;-><init>(LHU1;)V

    goto :goto_2

    :cond_2
    invoke-static {}, Lc6;->j()V

    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object p2

    invoke-static {p2, p3}, Lc6;->f(Ljava/lang/CharSequence;Landroid/text/TextPaint;)Landroid/text/GraphemeClusterSegmentFinder;

    move-result-object p2

    invoke-static {p2}, Lc6;->g(Ljava/lang/Object;)Landroid/text/SegmentFinder;

    move-result-object p3

    :goto_2
    new-instance p2, LJ9;

    invoke-direct {p2, v6}, LJ9;-><init>(Lca;)V

    invoke-static {v1, v4, p3, p2}, Lc6;->v(Landroid/text/Layout;Landroid/graphics/RectF;Landroid/text/SegmentFinder;LJ9;)[I

    move-result-object p2

    goto/16 :goto_8

    :cond_3
    move v3, v2

    invoke-virtual {v0}, LY82;->c()LO02;

    move-result-object v2

    if-ne p2, p1, :cond_4

    new-instance p2, LHU1;

    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object p3

    invoke-virtual {v0}, LY82;->j()Laj;

    move-result-object v3

    invoke-direct {p2, p3, v3}, LHU1;-><init>(Ljava/lang/CharSequence;Laj;)V

    :goto_3
    move-object v5, p2

    goto :goto_4

    :cond_4
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object p2

    const/16 v5, 0x1d

    if-lt v3, v5, :cond_5

    new-instance v3, Loi0;

    invoke-direct {v3, p2, p3}, Loi0;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;)V

    move-object p2, v3

    goto :goto_3

    :cond_5
    new-instance p3, Lpi0;

    invoke-direct {p3, p2}, Lpi0;-><init>(Ljava/lang/CharSequence;)V

    move-object p2, p3

    goto :goto_3

    :goto_4
    iget p2, v4, Landroid/graphics/RectF;->top:F

    float-to-int p2, p2

    invoke-virtual {v1, p2}, Landroid/text/Layout;->getLineForVertical(I)I

    move-result p2

    iget p3, v4, Landroid/graphics/RectF;->top:F

    invoke-virtual {v0, p2}, LY82;->e(I)F

    move-result v3

    cmpl-float p3, p3, v3

    if-lez p3, :cond_6

    add-int/lit8 p2, p2, 0x1

    iget p3, v0, LY82;->g:I

    if-lt p2, p3, :cond_6

    goto :goto_7

    :cond_6
    move v3, p2

    iget p2, v4, Landroid/graphics/RectF;->bottom:F

    float-to-int p2, p2

    invoke-virtual {v1, p2}, Landroid/text/Layout;->getLineForVertical(I)I

    move-result p2

    if-nez p2, :cond_7

    iget p3, v4, Landroid/graphics/RectF;->bottom:F

    invoke-virtual {v0, v8}, LY82;->g(I)F

    move-result v7

    cmpg-float p3, p3, v7

    if-gez p3, :cond_7

    goto :goto_7

    :cond_7
    const/4 v7, 0x1

    invoke-static/range {v0 .. v7}, LCg2;->U(LY82;Landroid/text/Layout;LO02;ILandroid/graphics/RectF;LdP1;Lca;Z)I

    move-result p3

    :goto_5
    move v9, v3

    const/4 v10, -0x1

    if-ne p3, v10, :cond_8

    if-ge v9, p2, :cond_8

    add-int/lit8 v3, v9, 0x1

    const/4 v7, 0x1

    invoke-static/range {v0 .. v7}, LCg2;->U(LY82;Landroid/text/Layout;LO02;ILandroid/graphics/RectF;LdP1;Lca;Z)I

    move-result p3

    goto :goto_5

    :cond_8
    if-ne p3, v10, :cond_9

    goto :goto_7

    :cond_9
    const/4 v7, 0x0

    move v3, p2

    invoke-static/range {v0 .. v7}, LCg2;->U(LY82;Landroid/text/Layout;LO02;ILandroid/graphics/RectF;LdP1;Lca;Z)I

    move-result p2

    :goto_6
    if-ne p2, v10, :cond_a

    if-ge v9, v3, :cond_a

    add-int/lit8 v3, v3, -0x1

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, LCg2;->U(LY82;Landroid/text/Layout;LO02;ILandroid/graphics/RectF;LdP1;Lca;Z)I

    move-result p2

    goto :goto_6

    :cond_a
    if-ne p2, v10, :cond_b

    :goto_7
    const/4 p2, 0x0

    goto :goto_8

    :cond_b
    add-int/2addr p3, p1

    invoke-interface {v5, p3}, LdP1;->b(I)I

    move-result p3

    sub-int/2addr p2, p1

    invoke-interface {v5, p2}, LdP1;->e(I)I

    move-result p2

    filled-new-array {p3, p2}, [I

    move-result-object p2

    :goto_8
    if-nez p2, :cond_c

    sget-wide p1, Lv92;->b:J

    return-wide p1

    :cond_c
    aget p3, p2, v8

    aget p1, p2, p1

    invoke-static {p3, p1}, Lbv2;->g(II)J

    move-result-wide p1

    return-wide p1
.end method

.method public final d()F
    .locals 2

    iget-wide v0, p0, Lda;->c:J

    invoke-static {v0, v1}, LqE;->h(J)I

    move-result v0

    int-to-float v0, v0

    return v0
.end method

.method public final e(Ltu;)V
    .locals 6

    invoke-static {p1}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object p1

    iget-object v0, p0, Lda;->d:LY82;

    iget-boolean v1, v0, LY82;->d:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    invoke-virtual {p0}, Lda;->d()F

    move-result v1

    invoke-virtual {p0}, Lda;->b()F

    move-result v3

    invoke-virtual {p1, v2, v2, v1, v3}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    :cond_0
    iget v1, v0, LY82;->h:I

    iget-object v3, v0, LY82;->p:Landroid/graphics/Rect;

    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    if-eqz v1, :cond_2

    int-to-float v3, v1

    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    :cond_2
    sget-object v3, Lg92;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_3

    new-instance v4, LL62;

    invoke-direct {v4}, Landroid/graphics/Canvas;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :cond_3
    check-cast v4, LL62;

    iput-object p1, v4, LL62;->a:Landroid/graphics/Canvas;

    const/4 v3, 0x0

    :try_start_0
    iget-object v5, v0, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v5, v4}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-object v3, v4, LL62;->a:Landroid/graphics/Canvas;

    if-eqz v1, :cond_4

    const/4 v3, -0x1

    int-to-float v3, v3

    int-to-float v1, v1

    mul-float/2addr v3, v1

    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    :cond_4
    :goto_0
    iget-boolean v0, v0, LY82;->d:Z

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    :cond_5
    return-void

    :catchall_0
    move-exception p1

    iput-object v3, v4, LL62;->a:Landroid/graphics/Canvas;

    throw p1
.end method

.method public final f(Ltu;JLsS1;Lv72;LJW;)V
    .locals 2

    iget-object v0, p0, Lda;->a:Lha;

    iget-object v0, v0, Lha;->g:Leb;

    iget v1, v0, Leb;->c:I

    invoke-virtual {v0, p2, p3}, Leb;->d(J)V

    invoke-virtual {v0, p4}, Leb;->f(LsS1;)V

    invoke-virtual {v0, p5}, Leb;->g(Lv72;)V

    invoke-virtual {v0, p6}, Leb;->e(LJW;)V

    const/4 p2, 0x3

    invoke-virtual {v0, p2}, Leb;->b(I)V

    invoke-virtual {p0, p1}, Lda;->e(Ltu;)V

    invoke-virtual {v0, v1}, Leb;->b(I)V

    return-void
.end method

.method public final g(Ltu;LRq;FLsS1;Lv72;LJW;)V
    .locals 8

    iget-object v0, p0, Lda;->a:Lha;

    iget-object v0, v0, Lha;->g:Leb;

    iget v1, v0, Leb;->c:I

    invoke-virtual {p0}, Lda;->d()F

    move-result v2

    invoke-virtual {p0}, Lda;->b()F

    move-result v3

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v4, v2

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    const/16 v6, 0x20

    shl-long/2addr v4, v6

    const-wide v6, 0xffffffffL

    and-long/2addr v2, v6

    or-long/2addr v2, v4

    invoke-virtual {v0, p2, v2, v3, p3}, Leb;->c(LRq;JF)V

    invoke-virtual {v0, p4}, Leb;->f(LsS1;)V

    invoke-virtual {v0, p5}, Leb;->g(Lv72;)V

    invoke-virtual {v0, p6}, Leb;->e(LJW;)V

    const/4 p2, 0x3

    invoke-virtual {v0, p2}, Leb;->b(I)V

    invoke-virtual {p0, p1}, Lda;->e(Ltu;)V

    invoke-virtual {v0, v1}, Leb;->b(I)V

    return-void
.end method
