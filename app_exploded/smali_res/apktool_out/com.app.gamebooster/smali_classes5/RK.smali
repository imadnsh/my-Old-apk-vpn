.class public abstract LRK;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ltk1;

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/16 v0, 0x18

    int-to-float v0, v0

    const/16 v1, 0xa

    int-to-float v1, v1

    const/4 v2, 0x0

    const/16 v3, 0x8

    invoke-static {v0, v1, v0, v2, v3}, LH02;->d(FFFFI)Ltk1;

    move-result-object v0

    sput-object v0, LRK;->a:Ltk1;

    const/16 v0, 0x10

    int-to-float v0, v0

    sput v0, LRK;->b:F

    return-void
.end method

.method public static final a(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V
    .locals 19

    move-object/from16 v3, p2

    move-object/from16 v10, p7

    check-cast v10, LfC;

    const v0, 0x26585ea9

    invoke-virtual {v10, v0}, LfC;->a0(I)LfC;

    move-object/from16 v1, p0

    invoke-virtual {v10, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p8, v0

    move-object/from16 v2, p1

    invoke-virtual {v10, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    const/16 v4, 0x20

    goto :goto_1

    :cond_1
    const/16 v4, 0x10

    :goto_1
    or-int/2addr v0, v4

    invoke-virtual {v10, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x100

    goto :goto_2

    :cond_2
    const/16 v4, 0x80

    :goto_2
    or-int/2addr v0, v4

    move-object/from16 v12, p3

    invoke-virtual {v10, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    const/16 v4, 0x800

    goto :goto_3

    :cond_3
    const/16 v4, 0x400

    :goto_3
    or-int/2addr v0, v4

    move-object/from16 v15, p4

    invoke-virtual {v10, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x4000

    goto :goto_4

    :cond_4
    const/16 v4, 0x2000

    :goto_4
    or-int/2addr v0, v4

    move-object/from16 v13, p5

    invoke-virtual {v10, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    const/high16 v4, 0x20000

    goto :goto_5

    :cond_5
    const/high16 v4, 0x10000

    :goto_5
    or-int/2addr v0, v4

    move-object/from16 v7, p6

    invoke-virtual {v10, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    const/high16 v4, 0x100000

    goto :goto_6

    :cond_6
    const/high16 v4, 0x80000

    :goto_6
    or-int/2addr v0, v4

    const v4, 0x92493

    and-int/2addr v4, v0

    const v6, 0x92492

    if-ne v4, v6, :cond_8

    invoke-virtual {v10}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_7

    goto :goto_7

    :cond_7
    invoke-virtual {v10}, LfC;->R()V

    goto/16 :goto_c

    :cond_8
    :goto_7
    invoke-static {v10}, Lbv2;->t(LXB;)Ljava/util/Locale;

    move-result-object v8

    invoke-virtual {v10, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v9, LWB;->a:LZ81;

    if-nez v4, :cond_a

    if-ne v6, v9, :cond_9

    goto :goto_8

    :cond_9
    move-object v11, v6

    const/4 v6, 0x0

    goto/16 :goto_a

    :cond_a
    :goto_8
    move-object v4, v3

    check-cast v4, Lht;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Ljava/time/format/FormatStyle;->SHORT:Ljava/time/format/FormatStyle;

    invoke-static {v8}, Ljava/time/chrono/Chronology;->ofLocale(Ljava/util/Locale;)Ljava/time/chrono/Chronology;

    move-result-object v6

    const/4 v14, 0x0

    invoke-static {v4, v14, v6, v8}, Ljava/time/format/DateTimeFormatterBuilder;->getLocalizedDateTimePattern(Ljava/time/format/FormatStyle;Ljava/time/format/FormatStyle;Ljava/time/chrono/Chronology;Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    const-string v6, "[^dMy/\\-.]"

    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v6

    const-string v14, "compile(...)"

    invoke-static {v6, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "input"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v4

    const-string v5, ""

    invoke-virtual {v4, v5}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "replaceAll(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "d{1,2}"

    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v6

    invoke-static {v6, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "dd"

    invoke-virtual {v6, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v4

    invoke-virtual {v4, v11}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "M{1,2}"

    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v6

    invoke-static {v6, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "MM"

    invoke-virtual {v6, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v4

    invoke-virtual {v4, v11}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "y{1,4}"

    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v6

    invoke-static {v6, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "yyyy"

    invoke-virtual {v6, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v4

    invoke-virtual {v4, v11}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "My"

    const-string v6, "M/y"

    invoke-static {v4, v5, v6}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "."

    invoke-static {v4, v5}, Lx12;->S0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "[/\\-.]"

    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v5

    invoke-static {v5, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    const-string v6, "matcher(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x0

    invoke-virtual {v5, v6}, Ljava/util/regex/Matcher;->find(I)Z

    move-result v11

    if-nez v11, :cond_b

    const/4 v14, 0x0

    goto :goto_9

    :cond_b
    new-instance v14, LsW0;

    invoke-direct {v14, v5, v4}, LsW0;-><init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V

    :goto_9
    invoke-static {v14}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v5, v14, LsW0;->c:LrW0;

    invoke-virtual {v5, v6}, LrW0;->a(I)LoW0;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v5, v5, LoW0;->b:LBx0;

    iget v5, v5, Lzx0;->a:I

    add-int/lit8 v11, v5, 0x1

    invoke-virtual {v4, v5, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    const-string v11, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    invoke-static {v5, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v11, LMK;

    invoke-virtual {v5, v6}, Ljava/lang/String;->charAt(I)C

    move-result v5

    invoke-direct {v11, v4, v5}, LMK;-><init>(Ljava/lang/String;C)V

    invoke-virtual {v10, v11}, LfC;->j0(Ljava/lang/Object;)V

    :goto_a
    move-object v14, v11

    check-cast v14, LMK;

    const v4, 0x7f130157

    invoke-static {v10, v4}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v4

    const v5, 0x7f130159

    invoke-static {v10, v5}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v17

    const v5, 0x7f130158

    invoke-static {v10, v5}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v18

    invoke-virtual {v10, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    const v11, 0xe000

    and-int/2addr v11, v0

    const/16 v6, 0x4000

    if-eq v11, v6, :cond_c

    const/4 v11, 0x0

    goto :goto_b

    :cond_c
    const/4 v11, 0x1

    :goto_b
    or-int/2addr v5, v11

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_d

    if-ne v6, v9, :cond_e

    :cond_d
    new-instance v11, LSK;

    move-object/from16 v16, v4

    invoke-direct/range {v11 .. v18}, LSK;-><init>(LBx0;LjP1;LMK;LbL;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v10, v11}, LfC;->j0(Ljava/lang/Object;)V

    move-object v6, v11

    :cond_e
    check-cast v6, LSK;

    iget-object v4, v14, LMK;->a:Ljava/lang/String;

    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v4, v5}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "this as java.lang.String).toUpperCase(Locale.ROOT)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const v5, 0x7f13015a

    invoke-static {v10, v5}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v5

    sget-object v9, Le11;->a:Le11;

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v9, v11}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v9

    sget-object v11, LRK;->a:Ltk1;

    invoke-static {v9, v11}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object v9

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, Lb7;

    const/4 v12, 0x4

    invoke-direct {v11, v12, v5, v4}, Lb7;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const v5, -0x6c6bf7d5

    invoke-static {v5, v11, v10}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    new-instance v11, LNK;

    const/4 v12, 0x0

    invoke-direct {v11, v4, v12}, LNK;-><init>(Ljava/lang/String;I)V

    const v4, -0x21a18394

    invoke-static {v4, v11, v10}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v4

    shl-int/lit8 v11, v0, 0x3

    and-int/lit8 v12, v11, 0x70

    const v13, 0x1b6006

    or-int/2addr v12, v13

    and-int/lit16 v13, v11, 0x380

    or-int/2addr v12, v13

    and-int/lit16 v11, v11, 0x1c00

    or-int/2addr v11, v12

    shr-int/lit8 v0, v0, 0x12

    and-int/lit8 v12, v0, 0xe

    move-object v0, v5

    move-object v5, v4

    move-object v4, v0

    move-object v0, v9

    move-object v9, v7

    move-object v7, v14

    invoke-static/range {v0 .. v12}, LRK;->b(Lh11;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LwB;LwB;LSK;LMK;Ljava/util/Locale;LTK;LXB;II)V

    :goto_c
    invoke-virtual {v10}, LfC;->r()LND1;

    move-result-object v9

    if-eqz v9, :cond_f

    new-instance v0, LOK;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LOK;-><init>(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;I)V

    iput-object v0, v9, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_f
    return-void
.end method

.method public static final b(Lh11;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LwB;LwB;LSK;LMK;Ljava/util/Locale;LTK;LXB;II)V
    .locals 31

    move-object/from16 v4, p3

    move-object/from16 v3, p7

    move-object/from16 v6, p8

    move-object/from16 v10, p9

    move/from16 v11, p11

    move-object/from16 v15, p10

    check-cast v15, LfC;

    const v0, -0x3314e9cd

    invoke-virtual {v15, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v11, 0x6

    const/4 v1, 0x4

    const/4 v2, 0x2

    move-object/from16 v8, p0

    if-nez v0, :cond_1

    invoke-virtual {v15, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    or-int/2addr v0, v11

    goto :goto_1

    :cond_1
    move v0, v11

    :goto_1
    and-int/lit8 v5, v11, 0x30

    if-nez v5, :cond_3

    move-object/from16 v5, p1

    invoke-virtual {v15, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2

    const/16 v9, 0x20

    goto :goto_2

    :cond_2
    const/16 v9, 0x10

    :goto_2
    or-int/2addr v0, v9

    goto :goto_3

    :cond_3
    move-object/from16 v5, p1

    :goto_3
    and-int/lit16 v9, v11, 0x180

    if-nez v9, :cond_5

    move-object/from16 v9, p2

    invoke-virtual {v15, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_4

    const/16 v13, 0x100

    goto :goto_4

    :cond_4
    const/16 v13, 0x80

    :goto_4
    or-int/2addr v0, v13

    goto :goto_5

    :cond_5
    move-object/from16 v9, p2

    :goto_5
    and-int/lit16 v13, v11, 0xc00

    if-nez v13, :cond_7

    invoke-virtual {v15, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_6

    const/16 v13, 0x800

    goto :goto_6

    :cond_6
    const/16 v13, 0x400

    :goto_6
    or-int/2addr v0, v13

    :cond_7
    and-int/lit16 v13, v11, 0x6000

    if-nez v13, :cond_9

    move-object/from16 v13, p4

    invoke-virtual {v15, v13}, LfC;->h(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_8

    const/16 v14, 0x4000

    goto :goto_7

    :cond_8
    const/16 v14, 0x2000

    :goto_7
    or-int/2addr v0, v14

    goto :goto_8

    :cond_9
    move-object/from16 v13, p4

    :goto_8
    const/high16 v14, 0x30000

    and-int/2addr v14, v11

    if-nez v14, :cond_b

    move-object/from16 v14, p5

    invoke-virtual {v15, v14}, LfC;->h(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_a

    const/high16 v16, 0x20000

    goto :goto_9

    :cond_a
    const/high16 v16, 0x10000

    :goto_9
    or-int v0, v0, v16

    goto :goto_a

    :cond_b
    move-object/from16 v14, p5

    :goto_a
    const/high16 v16, 0x180000

    and-int v16, v11, v16

    const/4 v8, 0x0

    if-nez v16, :cond_d

    invoke-virtual {v15, v8}, LfC;->d(I)Z

    move-result v16

    if-eqz v16, :cond_c

    const/high16 v16, 0x100000

    goto :goto_b

    :cond_c
    const/high16 v16, 0x80000

    :goto_b
    or-int v0, v0, v16

    :cond_d
    const/high16 v16, 0xc00000

    and-int v16, v11, v16

    move-object/from16 v5, p6

    if-nez v16, :cond_f

    invoke-virtual {v15, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_e

    const/high16 v16, 0x800000

    goto :goto_c

    :cond_e
    const/high16 v16, 0x400000

    :goto_c
    or-int v0, v0, v16

    :cond_f
    const/high16 v16, 0x6000000

    and-int v16, v11, v16

    if-nez v16, :cond_11

    invoke-virtual {v15, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_10

    const/high16 v16, 0x4000000

    goto :goto_d

    :cond_10
    const/high16 v16, 0x2000000

    :goto_d
    or-int v0, v0, v16

    :cond_11
    const/high16 v16, 0x30000000

    and-int v16, v11, v16

    if-nez v16, :cond_13

    invoke-virtual {v15, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_12

    const/high16 v16, 0x20000000

    goto :goto_e

    :cond_12
    const/high16 v16, 0x10000000

    :goto_e
    or-int v0, v0, v16

    :cond_13
    and-int/lit8 v16, p12, 0x6

    if-nez v16, :cond_15

    invoke-virtual {v15, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_14

    goto :goto_f

    :cond_14
    move v1, v2

    :goto_f
    or-int v1, p12, v1

    goto :goto_10

    :cond_15
    move/from16 v1, p12

    :goto_10
    const v16, 0x12492493

    and-int v12, v0, v16

    const v5, 0x12492492

    const/4 v7, 0x3

    if-ne v12, v5, :cond_17

    and-int/2addr v1, v7

    if-ne v1, v2, :cond_17

    invoke-virtual {v15}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_16

    goto :goto_11

    :cond_16
    invoke-virtual {v15}, LfC;->R()V

    move-object v1, v3

    goto/16 :goto_1e

    :cond_17
    :goto_11
    new-array v12, v8, [Ljava/lang/Object;

    sget-object v14, LQC;->A:LQC;

    const/16 v16, 0xc00

    const/16 v1, 0x100

    const/16 v17, 0x6

    const/4 v13, 0x0

    invoke-static/range {v12 .. v17}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, LV31;

    new-array v13, v8, [Ljava/lang/Object;

    and-int/lit8 v2, v0, 0x70

    const/16 v5, 0x20

    if-ne v2, v5, :cond_18

    const/4 v2, 0x1

    goto :goto_12

    :cond_18
    move v2, v8

    :goto_12
    invoke-virtual {v15, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v2, v5

    const/high16 v5, 0xe000000

    and-int/2addr v5, v0

    const/high16 v1, 0x4000000

    if-ne v5, v1, :cond_19

    const/16 v16, 0x1

    goto :goto_13

    :cond_19
    move/from16 v16, v8

    :goto_13
    or-int v2, v2, v16

    invoke-virtual {v15, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v16

    or-int v2, v2, v16

    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    const/16 v16, 0x1

    sget-object v14, LWB;->a:LZ81;

    if-nez v2, :cond_1a

    if-ne v1, v14, :cond_1b

    :cond_1a
    move v1, v0

    goto :goto_14

    :cond_1b
    move v6, v0

    move v7, v5

    goto :goto_15

    :goto_14
    new-instance v0, LS3;

    move v2, v5

    const/4 v5, 0x2

    move v7, v2

    move-object v2, v4

    move-object v4, v6

    move v6, v1

    move-object/from16 v1, p1

    invoke-direct/range {v0 .. v5}, LS3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v15, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v1, v0

    :goto_15
    move-object v2, v1

    check-cast v2, Lte0;

    invoke-static {v13, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    new-instance v1, LIG;

    const/16 v3, 0x12

    const/4 v4, 0x0

    invoke-direct {v1, v3, v4}, LIG;-><init>(IB)V

    new-instance v3, LxG1;

    invoke-direct {v3, v4}, LxG1;-><init>(I)V

    new-instance v4, LPH1;

    invoke-direct {v4, v1, v3}, LPH1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v1, v4

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object/from16 v13, p3

    move-object v3, v15

    move-object/from16 v15, p8

    invoke-static/range {v0 .. v5}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v3

    check-cast v0, LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, LB82;

    const/high16 v2, 0x4000000

    if-ne v7, v2, :cond_1c

    move/from16 v2, v16

    goto :goto_16

    :cond_1c
    move v2, v8

    :goto_16
    invoke-virtual {v1, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v1, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    and-int/lit16 v3, v6, 0x380

    const/16 v4, 0x100

    if-ne v3, v4, :cond_1d

    move/from16 v3, v16

    goto :goto_17

    :cond_1d
    move v3, v8

    :goto_17
    or-int/2addr v2, v3

    invoke-virtual {v1, v13}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    const/high16 v3, 0x1c00000

    and-int/2addr v3, v6

    const/high16 v4, 0x800000

    if-ne v3, v4, :cond_1e

    move/from16 v3, v16

    goto :goto_18

    :cond_1e
    move v3, v8

    :goto_18
    or-int/2addr v2, v3

    const/high16 v3, 0x380000

    and-int/2addr v3, v6

    const/high16 v4, 0x100000

    if-ne v3, v4, :cond_1f

    move/from16 v3, v16

    goto :goto_19

    :cond_1f
    move v3, v8

    :goto_19
    or-int/2addr v2, v3

    invoke-virtual {v1, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_20

    if-ne v3, v14, :cond_21

    :cond_20
    move-object v7, v0

    goto :goto_1a

    :cond_21
    move-object v15, v1

    move v9, v6

    move-object v2, v12

    const/4 v12, 0x3

    move-object/from16 v1, p7

    goto :goto_1b

    :goto_1a
    new-instance v0, LPK;

    move-object/from16 v5, p6

    move-object v3, v9

    move-object v2, v12

    move-object v4, v13

    const/4 v12, 0x3

    move v9, v6

    move-object v6, v15

    move-object v15, v1

    move-object/from16 v1, p7

    invoke-direct/range {v0 .. v7}, LPK;-><init>(LMK;LV31;Lkotlin/jvm/functions/Function1;Lgt;LSK;Ljava/util/Locale;LV31;)V

    invoke-virtual {v15, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v3, v0

    :goto_1b
    move-object v13, v3

    check-cast v13, Lkotlin/jvm/functions/Function1;

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_22

    int-to-float v0, v8

    :goto_1c
    move v7, v0

    move v0, v8

    goto :goto_1d

    :cond_22
    sget v0, LRK;->b:F

    goto :goto_1c

    :goto_1d
    const/4 v8, 0x7

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 v3, p0

    invoke-static/range {v3 .. v8}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v4

    invoke-virtual {v15, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_23

    if-ne v5, v14, :cond_24

    :cond_23
    new-instance v5, Lt7;

    const/16 v3, 0x10

    invoke-direct {v5, v2, v3}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v15, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_24
    check-cast v5, Lkotlin/jvm/functions/Function1;

    invoke-static {v4, v0, v5}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v14

    new-instance v3, Lg9;

    const/4 v4, 0x1

    invoke-direct {v3, v2, v4}, Lg9;-><init>(LV31;I)V

    const v4, -0x234914a6

    invoke-static {v4, v3, v15}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v19

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v2

    xor-int/lit8 v20, v2, 0x1

    new-instance v2, LUL;

    invoke-direct {v2, v1}, LUL;-><init>(LMK;)V

    new-instance v3, LDG0;

    const/4 v4, 0x7

    const/16 v5, 0x71

    invoke-direct {v3, v0, v12, v4, v5}, LDG0;-><init>(IIII)V

    iget-object v0, v10, LTK;->y:LF72;

    shl-int/lit8 v4, v9, 0x6

    const/high16 v5, 0x1f80000

    and-int v30, v4, v5

    move-object/from16 v29, v15

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-object/from16 v18, p5

    move-object/from16 v28, v0

    move-object/from16 v21, v2

    move-object/from16 v22, v3

    move-object/from16 v12, v17

    move-object/from16 v17, p4

    invoke-static/range {v12 .. v30}, LIh1;->a(LB82;Lkotlin/jvm/functions/Function1;Lh11;ZLF92;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLPp2;LDG0;LdG0;ZIILAS1;LF72;LXB;I)V

    move-object/from16 v15, v29

    :goto_1e
    invoke-virtual {v15}, LfC;->r()LND1;

    move-result-object v13

    if-eqz v13, :cond_25

    new-instance v0, LQK;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v9, p8

    move/from16 v12, p12

    move-object v8, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v12}, LQK;-><init>(Lh11;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LwB;LwB;LSK;LMK;Ljava/util/Locale;LTK;II)V

    iput-object v0, v13, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_25
    return-void
.end method
