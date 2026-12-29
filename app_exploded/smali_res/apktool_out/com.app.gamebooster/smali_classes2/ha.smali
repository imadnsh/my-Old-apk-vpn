.class public final Lha;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lol1;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LF92;

.field public final c:Ljava/util/List;

.field public final d:Ljava/util/List;

.field public final e:LHb0;

.field public final f:LcR;

.field public final g:Leb;

.field public final h:Ljava/lang/CharSequence;

.field public final i:LkJ0;

.field public j:LpI1;

.field public final k:Z

.field public final l:I


# direct methods
.method public constructor <init>(Ljava/lang/String;LF92;Ljava/util/List;Ljava/util/List;LHb0;LcR;)V
    .locals 40

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p6

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, p1

    iput-object v4, v0, Lha;->a:Ljava/lang/String;

    iput-object v1, v0, Lha;->b:LF92;

    iput-object v2, v0, Lha;->c:Ljava/util/List;

    move-object/from16 v4, p4

    iput-object v4, v0, Lha;->d:Ljava/util/List;

    move-object/from16 v4, p5

    iput-object v4, v0, Lha;->e:LHb0;

    iput-object v3, v0, Lha;->f:LcR;

    new-instance v4, Leb;

    invoke-interface {v3}, LcR;->getDensity()F

    move-result v5

    const/4 v6, 0x1

    invoke-direct {v4, v6}, Landroid/text/TextPaint;-><init>(I)V

    iput v5, v4, Landroid/text/TextPaint;->density:F

    sget-object v5, Lv72;->b:Lv72;

    iput-object v5, v4, Leb;->b:Lv72;

    const/4 v5, 0x3

    iput v5, v4, Leb;->c:I

    sget-object v7, LsS1;->d:LsS1;

    iput-object v7, v4, Leb;->d:LsS1;

    iput-object v4, v0, Lha;->g:Leb;

    invoke-static {v1}, LGa2;->f(LF92;)Z

    move-result v7

    iget-object v8, v1, LF92;->a:LPX1;

    iget-object v1, v1, LF92;->b:Lql1;

    const/4 v9, 0x0

    if-nez v7, :cond_0

    move v7, v9

    goto :goto_1

    :cond_0
    sget-object v7, LSZ;->a:LOw2;

    sget-object v7, LSZ;->a:LOw2;

    iget-object v10, v7, LOw2;->a:Ljava/lang/Object;

    check-cast v10, Ld02;

    if-eqz v10, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {}, LOZ;->d()Z

    move-result v10

    if-eqz v10, :cond_2

    invoke-virtual {v7}, LOw2;->p()Ld02;

    move-result-object v10

    iput-object v10, v7, LOw2;->a:Ljava/lang/Object;

    goto :goto_0

    :cond_2
    sget-object v10, LQF0;->b:Lds0;

    :goto_0
    invoke-interface {v10}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    :goto_1
    iput-boolean v7, v0, Lha;->k:Z

    iget v7, v1, Lql1;->b:I

    iget-object v10, v8, LPX1;->k:LJQ0;

    const/4 v11, 0x4

    const/4 v12, 0x2

    if-ne v7, v11, :cond_4

    :cond_3
    :goto_2
    move v7, v12

    goto :goto_4

    :cond_4
    const/4 v11, 0x5

    if-ne v7, v11, :cond_6

    :cond_5
    move v7, v5

    goto :goto_4

    :cond_6
    if-ne v7, v6, :cond_7

    move v7, v9

    goto :goto_4

    :cond_7
    if-ne v7, v12, :cond_8

    move v7, v6

    goto :goto_4

    :cond_8
    if-ne v7, v5, :cond_9

    goto :goto_3

    :cond_9
    if-nez v7, :cond_7d

    :goto_3
    if-eqz v10, :cond_a

    iget-object v7, v10, LJQ0;->a:Ljava/util/List;

    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LIQ0;

    iget-object v7, v7, LIQ0;->a:Ljava/util/Locale;

    if-nez v7, :cond_b

    :cond_a
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v7

    :cond_b
    invoke-static {v7}, Landroid/text/TextUtils;->getLayoutDirectionFromLocale(Ljava/util/Locale;)I

    move-result v7

    if-eqz v7, :cond_3

    if-eq v7, v6, :cond_5

    goto :goto_2

    :goto_4
    iput v7, v0, Lha;->l:I

    new-instance v7, Lga;

    invoke-direct {v7, v0}, Lga;-><init>(Lha;)V

    iget-object v1, v1, Lql1;->i:Ln92;

    if-nez v1, :cond_c

    sget-object v1, Ln92;->c:Ln92;

    :cond_c
    iget-boolean v10, v1, Ln92;->b:Z

    if-eqz v10, :cond_d

    invoke-virtual {v4}, Landroid/graphics/Paint;->getFlags()I

    move-result v10

    or-int/lit16 v10, v10, 0x80

    goto :goto_5

    :cond_d
    invoke-virtual {v4}, Landroid/graphics/Paint;->getFlags()I

    move-result v10

    and-int/lit16 v10, v10, -0x81

    :goto_5
    invoke-virtual {v4, v10}, Landroid/graphics/Paint;->setFlags(I)V

    iget v1, v1, Ln92;->a:I

    if-ne v1, v6, :cond_e

    invoke-virtual {v4}, Landroid/graphics/Paint;->getFlags()I

    move-result v1

    or-int/lit8 v1, v1, 0x40

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setFlags(I)V

    invoke-virtual {v4, v9}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_6

    :cond_e
    if-ne v1, v12, :cond_f

    invoke-virtual {v4}, Landroid/graphics/Paint;->getFlags()I

    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_6

    :cond_f
    if-ne v1, v5, :cond_10

    invoke-virtual {v4}, Landroid/graphics/Paint;->getFlags()I

    invoke-virtual {v4, v9}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_6

    :cond_10
    invoke-virtual {v4}, Landroid/graphics/Paint;->getFlags()I

    :goto_6
    move-object v1, v2

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move v5, v9

    :goto_7
    if-ge v5, v1, :cond_12

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v13, v11

    check-cast v13, Lvd;

    iget-object v13, v13, Lvd;->a:Ljava/lang/Object;

    instance-of v13, v13, LPX1;

    if-eqz v13, :cond_11

    goto :goto_8

    :cond_11
    add-int/lit8 v5, v5, 0x1

    goto :goto_7

    :cond_12
    const/4 v11, 0x0

    :goto_8
    if-eqz v11, :cond_13

    move v1, v6

    goto :goto_9

    :cond_13
    move v1, v9

    :goto_9
    iget-wide v13, v8, LPX1;->b:J

    iget-object v2, v8, LPX1;->c:Loc0;

    iget-object v5, v8, LPX1;->d:Lhc0;

    iget-object v11, v8, LPX1;->g:Ljava/lang/String;

    iget-object v15, v8, LPX1;->k:LJQ0;

    iget-object v10, v8, LPX1;->a:LD82;

    move/from16 p4, v6

    iget-object v6, v8, LPX1;->j:LE82;

    move-object/from16 p3, v10

    iget-wide v9, v8, LPX1;->h:J

    move-wide/from16 v16, v13

    invoke-static/range {v16 .. v17}, LM92;->b(J)J

    move-result-wide v12

    move v14, v1

    move-object/from16 v18, v2

    const-wide v1, 0x100000000L

    invoke-static {v12, v13, v1, v2}, LN92;->a(JJ)Z

    move-result v19

    if-eqz v19, :cond_14

    move-wide/from16 v1, v16

    invoke-interface {v3, v1, v2}, LcR;->I(J)F

    move-result v1

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    goto :goto_a

    :cond_14
    const-wide v1, 0x200000000L

    invoke-static {v12, v13, v1, v2}, LN92;->a(JJ)Z

    move-result v12

    if-eqz v12, :cond_15

    invoke-virtual {v4}, Landroid/graphics/Paint;->getTextSize()F

    move-result v1

    invoke-static/range {v16 .. v17}, LM92;->c(J)F

    move-result v2

    mul-float/2addr v2, v1

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    :cond_15
    :goto_a
    iget-object v1, v8, LPX1;->f:LIb0;

    if-nez v1, :cond_17

    if-nez v5, :cond_17

    if-eqz v18, :cond_16

    goto :goto_b

    :cond_16
    move/from16 v16, v14

    goto :goto_10

    :cond_17
    :goto_b
    if-nez v18, :cond_18

    sget-object v2, Loc0;->e:Loc0;

    goto :goto_c

    :cond_18
    move-object/from16 v2, v18

    :goto_c
    if-eqz v5, :cond_19

    iget v5, v5, Lhc0;->a:I

    goto :goto_d

    :cond_19
    const/4 v5, 0x0

    :goto_d
    iget-object v12, v8, LPX1;->e:Lic0;

    if-eqz v12, :cond_1a

    iget v12, v12, Lic0;->a:I

    goto :goto_e

    :cond_1a
    const v12, 0xffff

    :goto_e
    iget-object v13, v7, Lga;->a:Lha;

    move/from16 v16, v14

    iget-object v14, v13, Lha;->e:LHb0;

    check-cast v14, LJb0;

    invoke-virtual {v14, v1, v2, v5, v12}, LJb0;->b(LIb0;Loc0;II)Lmh2;

    move-result-object v1

    instance-of v2, v1, Llh2;

    const-string v5, "null cannot be cast to non-null type android.graphics.Typeface"

    if-nez v2, :cond_1b

    new-instance v2, LpI1;

    iget-object v12, v13, Lha;->j:LpI1;

    invoke-direct {v2, v1, v12}, LpI1;-><init>(Lmh2;LpI1;)V

    iput-object v2, v13, Lha;->j:LpI1;

    iget-object v1, v2, LpI1;->d:Ljava/lang/Object;

    invoke-static {v1, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/graphics/Typeface;

    goto :goto_f

    :cond_1b
    check-cast v1, Llh2;

    iget-object v1, v1, Llh2;->a:Ljava/lang/Object;

    invoke-static {v1, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/graphics/Typeface;

    :goto_f
    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    :goto_10
    const/16 v1, 0xa

    if-eqz v15, :cond_1d

    sget-object v2, LJQ0;->c:LJQ0;

    sget-object v2, Luo1;->a:LHS;

    invoke-virtual {v2}, LHS;->C()LJQ0;

    move-result-object v2

    invoke-virtual {v15, v2}, LJQ0;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1d

    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v15, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v5, v15, LJQ0;->a:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_11
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_1c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LIQ0;

    iget-object v12, v12, LIQ0;->a:Ljava/util/Locale;

    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_1c
    const/4 v12, 0x0

    new-array v5, v12, [Ljava/util/Locale;

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/util/Locale;

    array-length v5, v2

    invoke-static {v2, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/util/Locale;

    new-instance v5, Landroid/os/LocaleList;

    invoke-direct {v5, v2}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setTextLocales(Landroid/os/LocaleList;)V

    :cond_1d
    if-eqz v11, :cond_1e

    const-string v2, ""

    invoke-virtual {v11, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1e

    invoke-virtual {v4, v11}, Landroid/graphics/Paint;->setFontFeatureSettings(Ljava/lang/String;)V

    :cond_1e
    if-eqz v6, :cond_1f

    sget-object v2, LE82;->c:LE82;

    invoke-virtual {v6, v2}, LE82;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1f

    invoke-virtual {v4}, Landroid/graphics/Paint;->getTextScaleX()F

    move-result v2

    iget v5, v6, LE82;->a:F

    mul-float/2addr v2, v5

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setTextScaleX(F)V

    invoke-virtual {v4}, Landroid/graphics/Paint;->getTextSkewX()F

    move-result v2

    iget v5, v6, LE82;->b:F

    add-float/2addr v2, v5

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setTextSkewX(F)V

    :cond_1f
    invoke-interface/range {p3 .. p3}, LD82;->b()J

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, Leb;->d(J)V

    invoke-interface/range {p3 .. p3}, LD82;->c()LRq;

    move-result-object v2

    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-interface/range {p3 .. p3}, LD82;->a()F

    move-result v11

    invoke-virtual {v4, v2, v5, v6, v11}, Leb;->c(LRq;JF)V

    iget-object v2, v8, LPX1;->n:LsS1;

    invoke-virtual {v4, v2}, Leb;->f(LsS1;)V

    iget-object v2, v8, LPX1;->m:Lv72;

    invoke-virtual {v4, v2}, Leb;->g(Lv72;)V

    iget-object v2, v8, LPX1;->p:LJW;

    invoke-virtual {v4, v2}, Leb;->e(LJW;)V

    invoke-static {v9, v10}, LM92;->b(J)J

    move-result-wide v5

    const-wide v11, 0x100000000L

    invoke-static {v5, v6, v11, v12}, LN92;->a(JJ)Z

    move-result v2

    const/4 v5, 0x0

    if-eqz v2, :cond_22

    invoke-static {v9, v10}, LM92;->c(J)F

    move-result v2

    cmpg-float v2, v2, v5

    if-nez v2, :cond_20

    goto :goto_12

    :cond_20
    invoke-virtual {v4}, Landroid/graphics/Paint;->getTextSize()F

    move-result v2

    invoke-virtual {v4}, Landroid/graphics/Paint;->getTextScaleX()F

    move-result v6

    mul-float/2addr v6, v2

    invoke-interface {v3, v9, v10}, LcR;->I(J)F

    move-result v2

    cmpg-float v3, v6, v5

    if-nez v3, :cond_21

    goto :goto_13

    :cond_21
    div-float/2addr v2, v6

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    goto :goto_13

    :cond_22
    :goto_12
    invoke-static {v9, v10}, LM92;->b(J)J

    move-result-wide v2

    const-wide v11, 0x200000000L

    invoke-static {v2, v3, v11, v12}, LN92;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_23

    invoke-static {v9, v10}, LM92;->c(J)F

    move-result v2

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    :cond_23
    :goto_13
    iget-wide v2, v8, LPX1;->l:J

    iget-object v4, v8, LPX1;->i:LUm;

    if-eqz v16, :cond_25

    invoke-static {v9, v10}, LM92;->b(J)J

    move-result-wide v11

    const-wide v13, 0x100000000L

    invoke-static {v11, v12, v13, v14}, LN92;->a(JJ)Z

    move-result v6

    if-eqz v6, :cond_25

    invoke-static {v9, v10}, LM92;->c(J)F

    move-result v6

    cmpg-float v6, v6, v5

    if-nez v6, :cond_24

    goto :goto_14

    :cond_24
    move/from16 v6, p4

    goto :goto_15

    :cond_25
    :goto_14
    const/4 v6, 0x0

    :goto_15
    sget-wide v11, Lzz;->g:J

    invoke-static {v2, v3, v11, v12}, Lzz;->c(JJ)Z

    move-result v8

    if-nez v8, :cond_26

    sget-wide v13, Lzz;->f:J

    invoke-static {v2, v3, v13, v14}, Lzz;->c(JJ)Z

    move-result v8

    if-nez v8, :cond_26

    move/from16 v8, p4

    goto :goto_16

    :cond_26
    const/4 v8, 0x0

    :goto_16
    if-eqz v4, :cond_28

    iget v13, v4, LUm;->a:F

    invoke-static {v13, v5}, Ljava/lang/Float;->compare(FF)I

    move-result v13

    if-nez v13, :cond_27

    goto :goto_17

    :cond_27
    move/from16 v13, p4

    goto :goto_18

    :cond_28
    :goto_17
    const/4 v13, 0x0

    :goto_18
    if-nez v6, :cond_29

    if-nez v8, :cond_29

    if-nez v13, :cond_29

    const/4 v2, 0x0

    goto :goto_1d

    :cond_29
    if-eqz v6, :cond_2a

    :goto_19
    move-wide/from16 v30, v9

    goto :goto_1a

    :cond_2a
    sget-wide v9, LM92;->c:J

    goto :goto_19

    :goto_1a
    if-eqz v8, :cond_2b

    move-wide/from16 v35, v2

    goto :goto_1b

    :cond_2b
    move-wide/from16 v35, v11

    :goto_1b
    if-eqz v13, :cond_2c

    move-object/from16 v32, v4

    goto :goto_1c

    :cond_2c
    const/16 v32, 0x0

    :goto_1c
    new-instance v20, LPX1;

    const/16 v38, 0x0

    const v39, 0xf67f

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v37, 0x0

    invoke-direct/range {v20 .. v39}, LPX1;-><init>(JJLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;I)V

    move-object/from16 v2, v20

    :goto_1d
    if-eqz v2, :cond_2e

    iget-object v3, v0, Lha;->c:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, 0x1

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v6, 0x0

    :goto_1e
    if-ge v6, v3, :cond_2f

    if-nez v6, :cond_2d

    new-instance v8, Lvd;

    iget-object v9, v0, Lha;->a:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    const/4 v12, 0x0

    invoke-direct {v8, v2, v12, v9}, Lvd;-><init>(Ljava/lang/Object;II)V

    goto :goto_1f

    :cond_2d
    iget-object v8, v0, Lha;->c:Ljava/util/List;

    add-int/lit8 v9, v6, -0x1

    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lvd;

    :goto_1f
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_1e

    :cond_2e
    iget-object v4, v0, Lha;->c:Ljava/util/List;

    :cond_2f
    iget-object v2, v0, Lha;->a:Ljava/lang/String;

    iget-object v3, v0, Lha;->g:Leb;

    invoke-virtual {v3}, Landroid/graphics/Paint;->getTextSize()F

    move-result v3

    iget-object v6, v0, Lha;->b:LF92;

    iget-object v8, v0, Lha;->d:Ljava/util/List;

    iget-object v12, v0, Lha;->f:LcR;

    iget-boolean v9, v0, Lha;->k:Z

    sget-object v10, Lfa;->a:Lea;

    if-eqz v9, :cond_33

    invoke-static {}, LOZ;->d()Z

    move-result v9

    if-eqz v9, :cond_33

    iget-object v9, v6, LF92;->c:LVo1;

    if-eqz v9, :cond_30

    iget-object v9, v9, LVo1;->b:LBo1;

    if-eqz v9, :cond_30

    iget v9, v9, LBo1;->b:I

    new-instance v10, Lc00;

    invoke-direct {v10, v9}, Lc00;-><init>(I)V

    goto :goto_20

    :cond_30
    const/4 v10, 0x0

    :goto_20
    if-nez v10, :cond_31

    const/4 v9, 0x0

    const/4 v15, 0x2

    goto :goto_21

    :cond_31
    iget v9, v10, Lc00;->a:I

    const/4 v15, 0x2

    if-ne v9, v15, :cond_32

    move/from16 v9, p4

    goto :goto_21

    :cond_32
    const/4 v9, 0x0

    :goto_21
    invoke-static {}, LOZ;->a()LOZ;

    move-result-object v10

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v11

    const/4 v13, 0x0

    invoke-virtual {v10, v13, v11, v9, v2}, LOZ;->g(IIILjava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_22

    :cond_33
    const/4 v15, 0x2

    move-object v9, v2

    :goto_22
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v10

    const-wide/16 v13, 0x0

    const-wide v16, 0xff00000000L

    if-eqz v10, :cond_34

    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_34

    iget-object v10, v6, LF92;->b:Lql1;

    iget-object v10, v10, Lql1;->d:LF82;

    sget-object v11, LF82;->c:LF82;

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_34

    iget-object v10, v6, LF92;->b:Lql1;

    iget-wide v10, v10, Lql1;->c:J

    and-long v10, v10, v16

    cmp-long v10, v10, v13

    if-nez v10, :cond_34

    goto/16 :goto_55

    :cond_34
    instance-of v10, v9, Landroid/text/Spannable;

    if-eqz v10, :cond_35

    check-cast v9, Landroid/text/Spannable;

    goto :goto_23

    :cond_35
    new-instance v10, Landroid/text/SpannableString;

    invoke-direct {v10, v9}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object v9, v10

    :goto_23
    iget-object v10, v6, LF92;->a:LPX1;

    iget-object v11, v6, LF92;->b:Lql1;

    iget-object v10, v10, LPX1;->m:Lv72;

    move/from16 p3, v5

    sget-object v5, Lv72;->c:Lv72;

    invoke-static {v10, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_36

    sget-object v5, Lfa;->a:Lea;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v10, 0x0

    invoke-static {v9, v5, v10, v2}, LQF0;->U(Landroid/text/Spannable;Ljava/lang/Object;II)V

    :cond_36
    iget-object v2, v6, LF92;->c:LVo1;

    if-eqz v2, :cond_37

    iget-object v2, v2, LVo1;->b:LBo1;

    if-eqz v2, :cond_37

    iget-boolean v2, v2, LBo1;->a:Z

    goto :goto_24

    :cond_37
    const/4 v2, 0x0

    :goto_24
    const/16 v5, 0x21

    if-eqz v2, :cond_3a

    iget-object v2, v11, Lql1;->f:LrO0;

    if-nez v2, :cond_3a

    iget-wide v1, v11, Lql1;->c:J

    invoke-static {v1, v2, v3, v12}, LQF0;->P(JFLcR;)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-nez v2, :cond_38

    new-instance v2, LnO0;

    invoke-direct {v2, v1}, LnO0;-><init>(F)V

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/4 v10, 0x0

    invoke-interface {v9, v2, v10, v1, v5}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_38
    move-wide/from16 p5, v13

    :cond_39
    const/4 v10, 0x0

    goto :goto_2a

    :cond_3a
    iget-object v2, v11, Lql1;->f:LrO0;

    if-nez v2, :cond_3b

    sget-object v2, LrO0;->d:LrO0;

    :cond_3b
    move-wide/from16 p5, v13

    iget-wide v13, v11, Lql1;->c:J

    invoke-static {v13, v14, v3, v12}, LQF0;->P(JFLcR;)F

    move-result v21

    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->isNaN(F)Z

    move-result v10

    if-nez v10, :cond_39

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v10

    if-nez v10, :cond_3c

    goto :goto_25

    :cond_3c
    invoke-static {v9}, Lx12;->L0(Ljava/lang/CharSequence;)C

    move-result v10

    if-ne v10, v1, :cond_3d

    :goto_25
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    :goto_26
    move/from16 v22, v1

    goto :goto_27

    :cond_3d
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v1

    goto :goto_26

    :goto_27
    new-instance v20, LsO0;

    iget v1, v2, LrO0;->b:I

    and-int/lit8 v10, v1, 0x1

    if-lez v10, :cond_3e

    move/from16 v23, p4

    goto :goto_28

    :cond_3e
    const/16 v23, 0x0

    :goto_28
    and-int/lit8 v1, v1, 0x10

    if-lez v1, :cond_3f

    move/from16 v24, p4

    goto :goto_29

    :cond_3f
    const/16 v24, 0x0

    :goto_29
    iget v1, v2, LrO0;->a:F

    iget v2, v2, LrO0;->c:I

    move/from16 v25, v1

    move/from16 v26, v2

    invoke-direct/range {v20 .. v26}, LsO0;-><init>(FIZZFI)V

    move-object/from16 v1, v20

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v2

    const/4 v10, 0x0

    invoke-interface {v9, v1, v10, v2, v5}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :goto_2a
    iget-object v1, v11, Lql1;->d:LF82;

    if-eqz v1, :cond_48

    iget-wide v13, v1, LF82;->a:J

    iget-wide v1, v1, LF82;->b:J

    move/from16 p2, v10

    move-object/from16 v18, v11

    invoke-static/range {p2 .. p2}, LyB2;->E(I)J

    move-result-wide v10

    invoke-static {v13, v14, v10, v11}, LM92;->a(JJ)Z

    move-result v10

    if-eqz v10, :cond_40

    invoke-static/range {p2 .. p2}, LyB2;->E(I)J

    move-result-wide v10

    invoke-static {v1, v2, v10, v11}, LM92;->a(JJ)Z

    move-result v10

    if-nez v10, :cond_41

    :cond_40
    and-long v10, v13, v16

    cmp-long v10, v10, p5

    if-nez v10, :cond_42

    :cond_41
    :goto_2b
    move-object/from16 v16, v6

    goto/16 :goto_2e

    :cond_42
    and-long v10, v1, v16

    cmp-long v10, v10, p5

    if-nez v10, :cond_43

    goto :goto_2b

    :cond_43
    invoke-static {v13, v14}, LM92;->b(J)J

    move-result-wide v10

    move-object/from16 v16, v6

    const-wide v5, 0x100000000L

    invoke-static {v10, v11, v5, v6}, LN92;->a(JJ)Z

    move-result v17

    if-eqz v17, :cond_44

    invoke-interface {v12, v13, v14}, LcR;->I(J)F

    move-result v10

    const-wide v5, 0x200000000L

    goto :goto_2c

    :cond_44
    const-wide v5, 0x200000000L

    invoke-static {v10, v11, v5, v6}, LN92;->a(JJ)Z

    move-result v10

    if-eqz v10, :cond_45

    invoke-static {v13, v14}, LM92;->c(J)F

    move-result v10

    mul-float/2addr v10, v3

    goto :goto_2c

    :cond_45
    move/from16 v10, p3

    :goto_2c
    invoke-static {v1, v2}, LM92;->b(J)J

    move-result-wide v13

    const-wide v5, 0x100000000L

    invoke-static {v13, v14, v5, v6}, LN92;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_46

    invoke-interface {v12, v1, v2}, LcR;->I(J)F

    move-result v1

    goto :goto_2d

    :cond_46
    const-wide v5, 0x200000000L

    invoke-static {v13, v14, v5, v6}, LN92;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_47

    invoke-static {v1, v2}, LM92;->c(J)F

    move-result v1

    mul-float/2addr v1, v3

    goto :goto_2d

    :cond_47
    move/from16 v1, p3

    :goto_2d
    new-instance v2, Landroid/text/style/LeadingMarginSpan$Standard;

    float-to-double v5, v10

    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v5

    double-to-float v3, v5

    float-to-int v3, v3

    float-to-double v5, v1

    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v5

    double-to-float v1, v5

    float-to-int v1, v1

    invoke-direct {v2, v3, v1}, Landroid/text/style/LeadingMarginSpan$Standard;-><init>(II)V

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/16 v3, 0x21

    const/4 v10, 0x0

    invoke-interface {v9, v2, v10, v1, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_2e

    :cond_48
    move-object/from16 v18, v11

    goto/16 :goto_2b

    :goto_2e
    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    move-object v2, v4

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v5, 0x0

    :goto_2f
    if-ge v5, v3, :cond_4d

    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lvd;

    iget-object v10, v6, Lvd;->a:Ljava/lang/Object;

    instance-of v11, v10, LPX1;

    if-eqz v11, :cond_4c

    move-object v11, v10

    check-cast v11, LPX1;

    iget-object v13, v11, LPX1;->f:LIb0;

    if-nez v13, :cond_4a

    iget-object v13, v11, LPX1;->d:Lhc0;

    if-nez v13, :cond_4a

    iget-object v11, v11, LPX1;->c:Loc0;

    if-eqz v11, :cond_49

    goto :goto_30

    :cond_49
    const/4 v11, 0x0

    goto :goto_31

    :cond_4a
    :goto_30
    move/from16 v11, p4

    :goto_31
    if-nez v11, :cond_4b

    check-cast v10, LPX1;

    iget-object v10, v10, LPX1;->e:Lic0;

    if-eqz v10, :cond_4c

    :cond_4b
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4c
    add-int/lit8 v5, v5, 0x1

    goto :goto_2f

    :cond_4d
    move-object/from16 v5, v16

    iget-object v3, v5, LF92;->a:LPX1;

    iget-object v5, v3, LPX1;->f:LIb0;

    if-nez v5, :cond_4f

    iget-object v6, v3, LPX1;->d:Lhc0;

    if-nez v6, :cond_4f

    iget-object v6, v3, LPX1;->c:Loc0;

    if-eqz v6, :cond_4e

    goto :goto_32

    :cond_4e
    const/4 v6, 0x0

    goto :goto_33

    :cond_4f
    :goto_32
    move/from16 v6, p4

    :goto_33
    if-nez v6, :cond_51

    iget-object v6, v3, LPX1;->e:Lic0;

    if-eqz v6, :cond_50

    goto :goto_34

    :cond_50
    const/4 v3, 0x0

    goto :goto_35

    :cond_51
    :goto_34
    iget-object v6, v3, LPX1;->c:Loc0;

    iget-object v10, v3, LPX1;->d:Lhc0;

    iget-object v3, v3, LPX1;->e:Lic0;

    new-instance v20, LPX1;

    const/16 v38, 0x0

    const v39, 0xffc3

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    move-object/from16 v27, v3

    move-object/from16 v28, v5

    move-object/from16 v25, v6

    move-object/from16 v26, v10

    invoke-direct/range {v20 .. v39}, LPX1;-><init>(JJLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;I)V

    move-object/from16 v3, v20

    :goto_35
    new-instance v5, LqF;

    const/4 v6, 0x7

    invoke-direct {v5, v6, v9, v7}, LqF;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v6

    move/from16 v7, p4

    if-gt v6, v7, :cond_54

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_53

    const/4 v10, 0x0

    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lvd;

    iget-object v6, v6, Lvd;->a:Ljava/lang/Object;

    check-cast v6, LPX1;

    if-nez v3, :cond_52

    goto :goto_36

    :cond_52
    invoke-virtual {v3, v6}, LPX1;->c(LPX1;)LPX1;

    move-result-object v6

    :goto_36
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lvd;

    iget v3, v3, Lvd;->b:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvd;

    iget v1, v1, Lvd;->c:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v5, v6, v3, v1}, LqF;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_53
    move-object/from16 p6, v2

    goto/16 :goto_3d

    :cond_54
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v6

    mul-int/lit8 v7, v6, 0x2

    new-array v10, v7, [I

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v11

    const/4 v13, 0x0

    :goto_37
    if-ge v13, v11, :cond_55

    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lvd;

    iget v15, v14, Lvd;->b:I

    aput v15, v10, v13

    add-int v15, v13, v6

    iget v14, v14, Lvd;->c:I

    aput v14, v10, v15

    add-int/lit8 v13, v13, 0x1

    const/4 v15, 0x2

    goto :goto_37

    :cond_55
    const/4 v13, 0x1

    if-le v7, v13, :cond_56

    invoke-static {v10}, Ljava/util/Arrays;->sort([I)V

    :cond_56
    if-eqz v7, :cond_7c

    const/4 v13, 0x0

    aget v6, v10, v13

    move v11, v6

    const/4 v6, 0x0

    :goto_38
    if-ge v6, v7, :cond_53

    aget v13, v10, v6

    if-ne v13, v11, :cond_57

    move-object/from16 v19, v1

    move-object/from16 p6, v2

    move-object/from16 v17, v3

    move/from16 v20, v6

    goto :goto_3c

    :cond_57
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v14

    move-object/from16 p6, v2

    move-object v2, v3

    const/4 v15, 0x0

    :goto_39
    if-ge v15, v14, :cond_5a

    invoke-virtual {v1, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v19, v1

    move-object/from16 v1, v17

    check-cast v1, Lvd;

    move-object/from16 v17, v3

    iget v3, v1, Lvd;->b:I

    move/from16 v20, v6

    iget v6, v1, Lvd;->c:I

    if-eq v3, v6, :cond_59

    invoke-static {v11, v13, v3, v6}, Lxd;->b(IIII)Z

    move-result v3

    if-eqz v3, :cond_59

    iget-object v1, v1, Lvd;->a:Ljava/lang/Object;

    check-cast v1, LPX1;

    if-nez v2, :cond_58

    :goto_3a
    move-object v2, v1

    goto :goto_3b

    :cond_58
    invoke-virtual {v2, v1}, LPX1;->c(LPX1;)LPX1;

    move-result-object v1

    goto :goto_3a

    :cond_59
    :goto_3b
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v3, v17

    move-object/from16 v1, v19

    move/from16 v6, v20

    goto :goto_39

    :cond_5a
    move-object/from16 v19, v1

    move-object/from16 v17, v3

    move/from16 v20, v6

    if-eqz v2, :cond_5b

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v5, v2, v1, v3}, LqF;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5b
    move v11, v13

    :goto_3c
    add-int/lit8 v6, v20, 0x1

    move-object/from16 v2, p6

    move-object/from16 v3, v17

    move-object/from16 v1, v19

    goto :goto_38

    :goto_3d
    invoke-interface/range {p6 .. p6}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_3e
    if-ge v2, v1, :cond_6c

    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lvd;

    iget-object v6, v5, Lvd;->a:Ljava/lang/Object;

    instance-of v7, v6, LPX1;

    if-eqz v7, :cond_5c

    iget v13, v5, Lvd;->b:I

    iget v14, v5, Lvd;->c:I

    if-ltz v13, :cond_5c

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v5

    if-ge v13, v5, :cond_5c

    if-le v14, v13, :cond_5c

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v5

    if-le v14, v5, :cond_5d

    :cond_5c
    move/from16 v17, v1

    move v5, v2

    move/from16 p4, v3

    move-object v10, v4

    move-object v7, v9

    move-object/from16 v22, v18

    const/4 v15, 0x1

    goto/16 :goto_49

    :cond_5d
    check-cast v6, LPX1;

    iget-object v5, v6, LPX1;->i:LUm;

    iget-wide v10, v6, LPX1;->h:J

    iget-object v7, v6, LPX1;->a:LD82;

    if-eqz v5, :cond_5e

    iget v5, v5, LUm;->a:F

    new-instance v15, LVm;

    move/from16 v17, v1

    const/4 v1, 0x0

    invoke-direct {v15, v5, v1}, LVm;-><init>(FI)V

    const/16 v1, 0x21

    invoke-interface {v9, v15, v13, v14, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :goto_3f
    move v5, v2

    goto :goto_40

    :cond_5e
    move/from16 v17, v1

    goto :goto_3f

    :goto_40
    invoke-interface {v7}, LD82;->b()J

    move-result-wide v1

    invoke-static {v9, v1, v2, v13, v14}, LQF0;->R(Landroid/text/Spannable;JII)V

    invoke-interface {v7}, LD82;->c()LRq;

    move-result-object v1

    invoke-interface {v7}, LD82;->a()F

    move-result v2

    if-eqz v1, :cond_60

    instance-of v7, v1, LAX1;

    if-eqz v7, :cond_5f

    check-cast v1, LAX1;

    iget-wide v1, v1, LAX1;->a:J

    invoke-static {v9, v1, v2, v13, v14}, LQF0;->R(Landroid/text/Spannable;JII)V

    goto :goto_41

    :cond_5f
    new-instance v7, LrS1;

    check-cast v1, LqS1;

    invoke-direct {v7, v1, v2}, LrS1;-><init>(LqS1;F)V

    const/16 v1, 0x21

    invoke-interface {v9, v7, v13, v14, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_60
    :goto_41
    iget-object v1, v6, LPX1;->m:Lv72;

    if-eqz v1, :cond_63

    iget v1, v1, Lv72;->a:I

    new-instance v2, Lw72;

    or-int/lit8 v7, v1, 0x1

    if-ne v7, v1, :cond_61

    const/4 v7, 0x1

    goto :goto_42

    :cond_61
    const/4 v7, 0x0

    :goto_42
    or-int/lit8 v15, v1, 0x2

    if-ne v15, v1, :cond_62

    const/4 v1, 0x1

    goto :goto_43

    :cond_62
    const/4 v1, 0x0

    :goto_43
    invoke-direct {v2, v7, v1}, Lw72;-><init>(ZZ)V

    const/16 v1, 0x21

    invoke-interface {v9, v2, v13, v14, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :goto_44
    move-wide/from16 v20, v10

    goto :goto_45

    :cond_63
    const/16 v1, 0x21

    goto :goto_44

    :goto_45
    iget-wide v10, v6, LPX1;->b:J

    move-object/from16 v2, v18

    invoke-static/range {v9 .. v14}, LQF0;->S(Landroid/text/Spannable;JLcR;II)V

    move-object v7, v9

    iget-object v9, v6, LPX1;->g:Ljava/lang/String;

    if-eqz v9, :cond_64

    new-instance v10, LLb0;

    const/4 v11, 0x0

    invoke-direct {v10, v9, v11}, LLb0;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v7, v10, v13, v14, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_46

    :cond_64
    const/4 v11, 0x0

    :goto_46
    iget-object v9, v6, LPX1;->j:LE82;

    if-eqz v9, :cond_65

    new-instance v10, Landroid/text/style/ScaleXSpan;

    iget v15, v9, LE82;->a:F

    invoke-direct {v10, v15}, Landroid/text/style/ScaleXSpan;-><init>(F)V

    invoke-interface {v7, v10, v13, v14, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    new-instance v10, LVm;

    iget v9, v9, LE82;->b:F

    const/4 v15, 0x1

    invoke-direct {v10, v9, v15}, LVm;-><init>(FI)V

    invoke-interface {v7, v10, v13, v14, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_47

    :cond_65
    const/4 v15, 0x1

    :goto_47
    iget-object v1, v6, LPX1;->k:LJQ0;

    invoke-static {v7, v1, v13, v14}, LQF0;->T(Landroid/text/Spannable;LJQ0;II)V

    iget-wide v9, v6, LPX1;->l:J

    const-wide/16 v18, 0x10

    cmp-long v1, v9, v18

    if-eqz v1, :cond_66

    new-instance v1, Landroid/text/style/BackgroundColorSpan;

    invoke-static {v9, v10}, LyB2;->a0(J)I

    move-result v9

    invoke-direct {v1, v9}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    const/16 v9, 0x21

    invoke-interface {v7, v1, v13, v14, v9}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_66
    iget-object v1, v6, LPX1;->n:LsS1;

    if-eqz v1, :cond_68

    iget-wide v9, v1, LsS1;->b:J

    new-instance v11, LwS1;

    move-wide/from16 v18, v9

    iget-wide v9, v1, LsS1;->a:J

    invoke-static {v9, v10}, LyB2;->a0(J)I

    move-result v9

    const/16 v10, 0x20

    move-object/from16 v22, v2

    move/from16 p4, v3

    shr-long v2, v18, v10

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const-wide v23, 0xffffffffL

    move-object v10, v4

    and-long v3, v18, v23

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    iget v1, v1, LsS1;->c:F

    cmpg-float v4, v1, p3

    if-nez v4, :cond_67

    const/4 v1, 0x1

    :cond_67
    invoke-direct {v11, v2, v3, v1, v9}, LwS1;-><init>(FFFI)V

    const/16 v1, 0x21

    invoke-interface {v7, v11, v13, v14, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_48

    :cond_68
    move-object/from16 v22, v2

    move/from16 p4, v3

    move-object v10, v4

    const/16 v1, 0x21

    :goto_48
    iget-object v2, v6, LPX1;->p:LJW;

    if-eqz v2, :cond_69

    new-instance v3, LKW;

    invoke-direct {v3, v2}, LKW;-><init>(LJW;)V

    invoke-interface {v7, v3, v13, v14, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_69
    invoke-static/range {v20 .. v21}, LM92;->b(J)J

    move-result-wide v1

    const-wide v13, 0x100000000L

    invoke-static {v1, v2, v13, v14}, LN92;->a(JJ)Z

    move-result v1

    if-nez v1, :cond_6a

    invoke-static/range {v20 .. v21}, LM92;->b(J)J

    move-result-wide v1

    const-wide v3, 0x200000000L

    invoke-static {v1, v2, v3, v4}, LN92;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_6b

    :cond_6a
    move v3, v15

    goto :goto_4a

    :cond_6b
    :goto_49
    move/from16 v3, p4

    :goto_4a
    add-int/lit8 v2, v5, 0x1

    move-object v9, v7

    move-object v4, v10

    move/from16 v1, v17

    move-object/from16 v18, v22

    goto/16 :goto_3e

    :cond_6c
    move/from16 p4, v3

    move-object v10, v4

    move-object v7, v9

    move-object/from16 v22, v18

    const/4 v15, 0x1

    if-eqz p4, :cond_72

    invoke-interface/range {p6 .. p6}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_4b
    if-ge v2, v1, :cond_72

    invoke-interface {v10, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lvd;

    iget-object v4, v3, Lvd;->a:Ljava/lang/Object;

    check-cast v4, Lsd;

    instance-of v5, v4, LPX1;

    if-eqz v5, :cond_6d

    iget v5, v3, Lvd;->b:I

    iget v3, v3, Lvd;->c:I

    if-ltz v5, :cond_6d

    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-ge v5, v6, :cond_6d

    if-le v3, v5, :cond_6d

    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-le v3, v6, :cond_6e

    :cond_6d
    move/from16 p3, v1

    move v4, v2

    move-object v6, v8

    goto :goto_4d

    :cond_6e
    check-cast v4, LPX1;

    iget-wide v13, v4, LPX1;->h:J

    move/from16 p3, v1

    move v4, v2

    invoke-static {v13, v14}, LM92;->b(J)J

    move-result-wide v1

    move-object v6, v8

    const-wide v8, 0x100000000L

    invoke-static {v1, v2, v8, v9}, LN92;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_6f

    new-instance v1, LkN0;

    invoke-interface {v12, v13, v14}, LcR;->I(J)F

    move-result v2

    invoke-direct {v1, v2}, LkN0;-><init>(F)V

    goto :goto_4c

    :cond_6f
    const-wide v8, 0x200000000L

    invoke-static {v1, v2, v8, v9}, LN92;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_70

    new-instance v1, LjN0;

    invoke-static {v13, v14}, LM92;->c(J)F

    move-result v2

    invoke-direct {v1, v2}, LjN0;-><init>(F)V

    goto :goto_4c

    :cond_70
    const/4 v1, 0x0

    :goto_4c
    if-eqz v1, :cond_71

    const/16 v9, 0x21

    invoke-interface {v7, v1, v5, v3, v9}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_71
    :goto_4d
    add-int/lit8 v2, v4, 0x1

    move/from16 v1, p3

    move-object v8, v6

    goto :goto_4b

    :cond_72
    move-object v6, v8

    move-object/from16 v2, v22

    iget-object v1, v2, Lql1;->d:LF82;

    if-eqz v1, :cond_74

    iget-wide v1, v1, LF82;->a:J

    invoke-static {v1, v2}, LM92;->b(J)J

    move-result-wide v3

    const-wide v13, 0x100000000L

    invoke-static {v3, v4, v13, v14}, LN92;->a(JJ)Z

    move-result v5

    if-eqz v5, :cond_73

    invoke-interface {v12, v1, v2}, LcR;->I(J)F

    goto :goto_4e

    :cond_73
    const-wide v8, 0x200000000L

    invoke-static {v3, v4, v8, v9}, LN92;->a(JJ)Z

    move-result v3

    if-eqz v3, :cond_74

    invoke-static {v1, v2}, LM92;->c(J)F

    :cond_74
    :goto_4e
    invoke-interface/range {p6 .. p6}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_4f
    if-ge v2, v1, :cond_75

    invoke-interface {v10, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lvd;

    iget-object v3, v3, Lvd;->a:Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_4f

    :cond_75
    move-object v8, v6

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_50
    if-ge v2, v1, :cond_7b

    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lvd;

    iget-object v4, v3, Lvd;->a:Ljava/lang/Object;

    check-cast v4, Lho1;

    iget v5, v3, Lvd;->b:I

    iget v3, v3, Lvd;->c:I

    const-class v8, Lih2;

    invoke-interface {v7, v5, v3, v8}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v8

    array-length v9, v8

    const/4 v10, 0x0

    :goto_51
    if-ge v10, v9, :cond_76

    aget-object v11, v8, v10

    check-cast v11, Lih2;

    invoke-interface {v7, v11}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    add-int/lit8 v10, v10, 0x1

    goto :goto_51

    :cond_76
    new-instance v9, Ljo1;

    iget-wide v10, v4, Lho1;->a:J

    iget-wide v13, v4, Lho1;->b:J

    invoke-static {v10, v11}, LM92;->c(J)F

    move-result v10

    move/from16 p1, v1

    move v8, v2

    iget-wide v1, v4, Lho1;->a:J

    invoke-static {v1, v2}, LM92;->b(J)J

    move-result-wide v1

    move/from16 v17, v3

    const-wide v3, 0x100000000L

    invoke-static {v1, v2, v3, v4}, LN92;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_77

    move-wide v1, v13

    const-wide v3, 0x200000000L

    const/4 v11, 0x0

    :goto_52
    move-object v14, v12

    goto :goto_53

    :cond_77
    const-wide v3, 0x200000000L

    invoke-static {v1, v2, v3, v4}, LN92;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_78

    move-wide v1, v13

    move v11, v15

    goto :goto_52

    :cond_78
    move-wide v1, v13

    const/4 v11, 0x2

    goto :goto_52

    :goto_53
    invoke-static {v1, v2}, LM92;->c(J)F

    move-result v12

    invoke-static {v1, v2}, LM92;->b(J)J

    move-result-wide v1

    const-wide v3, 0x100000000L

    invoke-static {v1, v2, v3, v4}, LN92;->a(JJ)Z

    move-result v13

    if-eqz v13, :cond_79

    move v1, v15

    const-wide v3, 0x200000000L

    const/4 v13, 0x0

    goto :goto_54

    :cond_79
    const-wide v3, 0x200000000L

    invoke-static {v1, v2, v3, v4}, LN92;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_7a

    move v1, v15

    move v13, v1

    goto :goto_54

    :cond_7a
    move v1, v15

    const/4 v13, 0x2

    :goto_54
    const/4 v15, 0x0

    move v2, v1

    const/4 v1, 0x0

    const/16 v16, 0x2

    invoke-direct/range {v9 .. v15}, Ljo1;-><init>(FIFILcR;I)V

    move-object v10, v9

    move-object v12, v14

    move/from16 v9, v17

    const/16 v11, 0x21

    invoke-interface {v7, v10, v5, v9, v11}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    add-int/lit8 v5, v8, 0x1

    move/from16 v1, p1

    move v15, v2

    move v2, v5

    goto/16 :goto_50

    :cond_7b
    move-object v9, v7

    :goto_55
    iput-object v9, v0, Lha;->h:Ljava/lang/CharSequence;

    new-instance v1, LkJ0;

    iget-object v2, v0, Lha;->g:Leb;

    iget v3, v0, Lha;->l:I

    invoke-direct {v1, v9, v2, v3}, LkJ0;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V

    iput-object v1, v0, Lha;->i:LkJ0;

    return-void

    :cond_7c
    new-instance v1, Ljava/util/NoSuchElementException;

    const-string v2, "Array is empty."

    invoke-direct {v1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_7d
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Invalid TextDirection."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method


# virtual methods
.method public final a()Z
    .locals 3

    iget-object v0, p0, Lha;->j:LpI1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LpI1;->m()Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-nez v0, :cond_4

    iget-boolean v0, p0, Lha;->k:Z

    if-nez v0, :cond_3

    iget-object v0, p0, Lha;->b:LF92;

    invoke-static {v0}, LGa2;->f(LF92;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, LSZ;->a:LOw2;

    sget-object v0, LSZ;->a:LOw2;

    iget-object v2, v0, LOw2;->a:Ljava/lang/Object;

    check-cast v2, Ld02;

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {}, LOZ;->d()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v0}, LOw2;->p()Ld02;

    move-result-object v2

    iput-object v2, v0, LOw2;->a:Ljava/lang/Object;

    goto :goto_1

    :cond_2
    sget-object v2, LQF0;->b:Lds0;

    :goto_1
    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    return v1

    :cond_4
    :goto_2
    const/4 v0, 0x1

    return v0
.end method

.method public final b()F
    .locals 1

    iget-object v0, p0, Lha;->i:LkJ0;

    invoke-virtual {v0}, LkJ0;->c()F

    move-result v0

    return v0
.end method

.method public final c()F
    .locals 10

    iget-object v0, p0, Lha;->i:LkJ0;

    iget v1, v0, LkJ0;->e:F

    iget-object v2, v0, LkJ0;->b:Landroid/text/TextPaint;

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v0, v0, LkJ0;->e:F

    return v0

    :cond_0
    invoke-virtual {v2}, Landroid/graphics/Paint;->getTextLocale()Ljava/util/Locale;

    move-result-object v1

    invoke-static {v1}, Ljava/text/BreakIterator;->getLineInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    move-result-object v1

    new-instance v3, Lbw;

    iget-object v4, v0, LkJ0;->a:Ljava/lang/CharSequence;

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v5

    invoke-direct {v3, v5, v4}, Lbw;-><init>(ILjava/lang/CharSequence;)V

    invoke-virtual {v1, v3}, Ljava/text/BreakIterator;->setText(Ljava/text/CharacterIterator;)V

    new-instance v3, Ljava/util/PriorityQueue;

    new-instance v4, Lza;

    const/16 v5, 0xf

    invoke-direct {v4, v5}, Lza;-><init>(I)V

    const/16 v5, 0xa

    invoke-direct {v3, v5, v4}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    invoke-virtual {v1}, Ljava/text/BreakIterator;->next()I

    move-result v4

    const/4 v6, 0x0

    :goto_0
    const/4 v7, -0x1

    if-eq v4, v7, :cond_3

    invoke-virtual {v3}, Ljava/util/PriorityQueue;->size()I

    move-result v7

    if-ge v7, v5, :cond_1

    new-instance v7, Lkotlin/Pair;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-direct {v7, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v7}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lkotlin/Pair;

    if-eqz v7, :cond_2

    iget-object v8, v7, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    iget-object v7, v7, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    sub-int/2addr v8, v7

    sub-int v7, v4, v6

    if-ge v8, v7, :cond_2

    invoke-virtual {v3}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    new-instance v7, Lkotlin/Pair;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-direct {v7, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v7}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_1
    invoke-virtual {v1}, Ljava/text/BreakIterator;->next()I

    move-result v6

    move v9, v6

    move v6, v4

    move v4, v9

    goto :goto_0

    :cond_3
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    const/4 v1, 0x0

    goto :goto_3

    :cond_4
    invoke-virtual {v3}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/Pair;

    iget-object v4, v3, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    iget-object v3, v3, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-virtual {v0}, LkJ0;->b()Ljava/lang/CharSequence;

    move-result-object v5

    invoke-static {v5, v4, v3, v2}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;IILandroid/text/TextPaint;)F

    move-result v3

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lkotlin/Pair;

    iget-object v5, v4, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    iget-object v4, v4, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    invoke-virtual {v0}, LkJ0;->b()Ljava/lang/CharSequence;

    move-result-object v6

    invoke-static {v6, v5, v4, v2}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;IILandroid/text/TextPaint;)F

    move-result v4

    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    move-result v3

    goto :goto_2

    :cond_5
    move v1, v3

    :goto_3
    iput v1, v0, LkJ0;->e:F

    return v1

    :cond_6
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method
