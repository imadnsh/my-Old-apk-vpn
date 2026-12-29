.class public final Ln82;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lq82;


# direct methods
.method public constructor <init>(Lq82;LyF;)V
    .locals 0

    iput-object p1, p0, Ln82;->g:Lq82;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, Ln82;

    iget-object v0, p0, Ln82;->g:Lq82;

    invoke-direct {p1, v0, p2}, Ln82;-><init>(Lq82;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Ln82;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Ln82;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Ln82;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 43

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Ln82;->f:I

    sget-object v3, LTi2;->a:LTi2;

    iget-object v5, v0, Ln82;->g:Lq82;

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v7, :cond_1

    if-ne v2, v6, :cond_0

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    move-object v7, v3

    goto/16 :goto_10

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v8, p1

    goto :goto_1

    :cond_2
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v5, Lq82;->h:Lay;

    if-eqz v2, :cond_26

    iput v7, v0, Ln82;->f:I

    check-cast v2, Lg8;

    iget-object v2, v2, Lg8;->a:Lh8;

    iget-object v2, v2, Lh8;->a:Landroid/content/ClipboardManager;

    invoke-virtual {v2}, Landroid/content/ClipboardManager;->getPrimaryClip()Landroid/content/ClipData;

    move-result-object v2

    if-eqz v2, :cond_3

    new-instance v8, LYx;

    invoke-direct {v8, v2}, LYx;-><init>(Landroid/content/ClipData;)V

    goto :goto_0

    :cond_3
    const/4 v8, 0x0

    :goto_0
    if-ne v8, v1, :cond_4

    goto/16 :goto_f

    :cond_4
    :goto_1
    check-cast v8, LYx;

    if-eqz v8, :cond_26

    iput v6, v0, Ln82;->f:I

    iget-object v2, v8, LYx;->a:Landroid/content/ClipData;

    const/4 v8, 0x0

    invoke-virtual {v2, v8}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    move-result-object v2

    if-eqz v2, :cond_22

    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    move-result-object v2

    if-eqz v2, :cond_22

    instance-of v9, v2, Landroid/text/Spanned;

    if-nez v9, :cond_5

    new-instance v4, Lwd;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v4, v2}, Lwd;-><init>(Ljava/lang/String;)V

    move-object v7, v3

    move-object v0, v4

    goto/16 :goto_e

    :cond_5
    move-object v9, v2

    check-cast v9, Landroid/text/Spanned;

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v10

    const-class v11, Landroid/text/Annotation;

    invoke-interface {v9, v8, v10, v11}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v10

    check-cast v10, [Landroid/text/Annotation;

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    const-string v12, "<this>"

    invoke-static {v10, v12}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v12, v10

    sub-int/2addr v12, v7

    if-ltz v12, :cond_20

    move v14, v8

    :goto_2
    aget-object v15, v10, v14

    invoke-virtual {v15}, Landroid/text/Annotation;->getKey()Ljava/lang/String;

    move-result-object v4

    move/from16 p1, v8

    const-string v8, "androidx.compose.text.SpanStyle"

    invoke-static {v4, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    move-object v15, v2

    move-object v7, v3

    goto/16 :goto_d

    :cond_6
    invoke-interface {v9, v15}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v4

    invoke-interface {v9, v15}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v8

    new-instance v13, LwM;

    invoke-virtual {v15}, Landroid/text/Annotation;->getValue()Ljava/lang/String;

    move-result-object v15

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v6

    iput-object v6, v13, LwM;->a:Landroid/os/Parcel;

    const/4 v7, 0x0

    invoke-static {v15, v7}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v15

    array-length v0, v15

    invoke-virtual {v6, v15, v7, v0}, Landroid/os/Parcel;->unmarshall([BII)V

    invoke-virtual {v6, v7}, Landroid/os/Parcel;->setDataPosition(I)V

    iget-object v0, v13, LwM;->a:Landroid/os/Parcel;

    sget-wide v6, Lzz;->g:J

    sget-wide v16, LM92;->c:J

    move-wide/from16 v19, v6

    move-wide/from16 v33, v19

    move-wide/from16 v21, v16

    move-wide/from16 v28, v21

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    :goto_3
    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    const/4 v7, 0x1

    if-le v6, v7, :cond_7

    invoke-virtual {v0}, Landroid/os/Parcel;->readByte()B

    move-result v6

    const/16 v15, 0x8

    if-ne v6, v7, :cond_8

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    if-lt v6, v15, :cond_7

    invoke-virtual {v13}, LwM;->a()J

    move-result-wide v19

    goto :goto_3

    :cond_7
    move-object v15, v2

    move-object v7, v3

    goto/16 :goto_c

    :cond_8
    const/4 v7, 0x5

    const/4 v15, 0x2

    if-ne v6, v15, :cond_9

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    if-lt v6, v7, :cond_7

    invoke-virtual {v13}, LwM;->b()J

    move-result-wide v21

    goto :goto_3

    :cond_9
    const/4 v15, 0x3

    if-ne v6, v15, :cond_a

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    const/4 v7, 0x4

    if-lt v6, v7, :cond_7

    new-instance v6, Loc0;

    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    move-result v15

    invoke-direct {v6, v15}, Loc0;-><init>(I)V

    move-object/from16 v23, v6

    goto :goto_3

    :cond_a
    const/4 v15, 0x4

    if-ne v6, v15, :cond_d

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    const/4 v15, 0x1

    if-lt v6, v15, :cond_7

    invoke-virtual {v0}, Landroid/os/Parcel;->readByte()B

    move-result v6

    if-nez v6, :cond_c

    :cond_b
    move/from16 v6, p1

    goto :goto_4

    :cond_c
    if-ne v6, v15, :cond_b

    move v6, v15

    :goto_4
    new-instance v7, Lhc0;

    invoke-direct {v7, v6}, Lhc0;-><init>(I)V

    move-object/from16 v24, v7

    goto :goto_3

    :cond_d
    const/4 v15, 0x1

    if-ne v6, v7, :cond_12

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    if-lt v6, v15, :cond_7

    invoke-virtual {v0}, Landroid/os/Parcel;->readByte()B

    move-result v6

    if-nez v6, :cond_e

    move/from16 v7, p1

    :goto_5
    const/4 v15, 0x2

    goto :goto_6

    :cond_e
    if-ne v6, v15, :cond_f

    const v7, 0xffff

    goto :goto_5

    :cond_f
    const/4 v7, 0x3

    if-ne v6, v7, :cond_10

    const/4 v7, 0x2

    goto :goto_5

    :cond_10
    const/4 v15, 0x2

    if-ne v6, v15, :cond_11

    const/4 v7, 0x1

    goto :goto_6

    :cond_11
    move/from16 v7, p1

    :goto_6
    new-instance v6, Lic0;

    invoke-direct {v6, v7}, Lic0;-><init>(I)V

    move-object/from16 v25, v6

    goto/16 :goto_3

    :cond_12
    const/4 v15, 0x6

    if-ne v6, v15, :cond_13

    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v27

    goto/16 :goto_3

    :cond_13
    const/4 v15, 0x7

    if-ne v6, v15, :cond_14

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    if-lt v6, v7, :cond_7

    invoke-virtual {v13}, LwM;->b()J

    move-result-wide v28

    goto/16 :goto_3

    :cond_14
    const/16 v7, 0x8

    if-ne v6, v7, :cond_15

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    const/4 v15, 0x4

    if-lt v6, v15, :cond_7

    invoke-virtual {v0}, Landroid/os/Parcel;->readFloat()F

    move-result v6

    new-instance v7, LUm;

    invoke-direct {v7, v6}, LUm;-><init>(F)V

    move-object/from16 v30, v7

    goto/16 :goto_3

    :cond_15
    const/16 v15, 0x9

    if-ne v6, v15, :cond_16

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    if-lt v6, v7, :cond_7

    new-instance v6, LE82;

    invoke-virtual {v0}, Landroid/os/Parcel;->readFloat()F

    move-result v7

    invoke-virtual {v0}, Landroid/os/Parcel;->readFloat()F

    move-result v15

    invoke-direct {v6, v7, v15}, LE82;-><init>(FF)V

    move-object/from16 v31, v6

    goto/16 :goto_3

    :cond_16
    const/16 v15, 0xa

    if-ne v6, v15, :cond_17

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    if-lt v6, v7, :cond_7

    invoke-virtual {v13}, LwM;->a()J

    move-result-wide v33

    goto/16 :goto_3

    :cond_17
    const/16 v7, 0xb

    if-ne v6, v7, :cond_1f

    invoke-virtual {v0}, Landroid/os/Parcel;->dataAvail()I

    move-result v6

    const/4 v15, 0x4

    if-lt v6, v15, :cond_7

    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    move-result v6

    and-int/lit8 v7, v6, 0x2

    if-eqz v7, :cond_18

    const/4 v7, 0x1

    goto :goto_7

    :cond_18
    move/from16 v7, p1

    :goto_7
    and-int/lit8 v6, v6, 0x1

    if-eqz v6, :cond_19

    const/4 v6, 0x1

    goto :goto_8

    :cond_19
    move/from16 v6, p1

    :goto_8
    sget-object v15, Lv72;->d:Lv72;

    move-object/from16 v16, v0

    sget-object v0, Lv72;->c:Lv72;

    if-eqz v7, :cond_1b

    if-eqz v6, :cond_1b

    filled-new-array {v15, v0}, [Lv72;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    move-object v7, v0

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v7

    move/from16 v15, p1

    :goto_9
    if-ge v15, v7, :cond_1a

    invoke-interface {v0, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v18, v0

    move-object/from16 v0, v17

    check-cast v0, Lv72;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    iget v0, v0, Lv72;->a:I

    or-int/2addr v0, v6

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v0, v18

    goto :goto_9

    :cond_1a
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v0

    new-instance v6, Lv72;

    invoke-direct {v6, v0}, Lv72;-><init>(I)V

    move-object/from16 v35, v6

    goto :goto_b

    :cond_1b
    if-eqz v7, :cond_1c

    move-object/from16 v35, v15

    goto :goto_b

    :cond_1c
    if-eqz v6, :cond_1d

    :goto_a
    move-object/from16 v35, v0

    goto :goto_b

    :cond_1d
    sget-object v0, Lv72;->b:Lv72;

    goto :goto_a

    :cond_1e
    :goto_b
    move-object/from16 v0, v16

    goto/16 :goto_3

    :cond_1f
    move-object/from16 v16, v0

    const/16 v0, 0xc

    if-ne v6, v0, :cond_1e

    invoke-virtual/range {v16 .. v16}, Landroid/os/Parcel;->dataAvail()I

    move-result v0

    const/16 v6, 0x14

    if-lt v0, v6, :cond_7

    new-instance v37, LsS1;

    invoke-virtual {v13}, LwM;->a()J

    move-result-wide v38

    invoke-virtual/range {v16 .. v16}, Landroid/os/Parcel;->readFloat()F

    move-result v0

    invoke-virtual/range {v16 .. v16}, Landroid/os/Parcel;->readFloat()F

    move-result v6

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    move-object v15, v2

    move-object v7, v3

    int-to-long v2, v0

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    move-wide/from16 v17, v2

    int-to-long v2, v0

    const/16 v0, 0x20

    shl-long v17, v17, v0

    const-wide v40, 0xffffffffL

    and-long v2, v2, v40

    or-long v40, v17, v2

    invoke-virtual/range {v16 .. v16}, Landroid/os/Parcel;->readFloat()F

    move-result v42

    invoke-direct/range {v37 .. v42}, LsS1;-><init>(JJF)V

    move-object v3, v7

    move-object v2, v15

    move-object/from16 v0, v16

    move-object/from16 v36, v37

    goto/16 :goto_3

    :goto_c
    new-instance v18, LPX1;

    const v37, 0xc000

    const/16 v26, 0x0

    const/16 v32, 0x0

    invoke-direct/range {v18 .. v37}, LPX1;-><init>(JJLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;I)V

    move-object/from16 v0, v18

    new-instance v2, Lvd;

    invoke-direct {v2, v0, v4, v8}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_d
    if-eq v14, v12, :cond_21

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v0, p0

    move/from16 v8, p1

    move-object v3, v7

    move-object v2, v15

    const/4 v6, 0x2

    const/4 v7, 0x1

    goto/16 :goto_2

    :cond_20
    move-object v15, v2

    move-object v7, v3

    :cond_21
    new-instance v0, Lwd;

    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v15, 0x4

    invoke-direct {v0, v15, v2, v11}, Lwd;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    goto :goto_e

    :cond_22
    move-object v7, v3

    const/4 v0, 0x0

    :goto_e
    if-ne v0, v1, :cond_23

    :goto_f
    return-object v1

    :cond_23
    :goto_10
    check-cast v0, Lwd;

    if-nez v0, :cond_24

    goto :goto_11

    :cond_24
    invoke-virtual {v5}, Lq82;->j()Z

    move-result v1

    if-nez v1, :cond_25

    goto :goto_11

    :cond_25
    invoke-virtual {v5}, Lq82;->n()LB82;

    move-result-object v1

    invoke-virtual {v5}, Lq82;->n()LB82;

    move-result-object v2

    iget-object v2, v2, LB82;->a:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    invoke-static {v1, v2}, Ls81;->Q(LB82;I)Lwd;

    move-result-object v1

    new-instance v2, Lud;

    invoke-direct {v2, v1}, Lud;-><init>(Lwd;)V

    invoke-virtual {v2, v0}, Lud;->a(Lwd;)V

    invoke-virtual {v2}, Lud;->e()Lwd;

    move-result-object v1

    invoke-virtual {v5}, Lq82;->n()LB82;

    move-result-object v2

    invoke-virtual {v5}, Lq82;->n()LB82;

    move-result-object v3

    iget-object v3, v3, LB82;->a:Lwd;

    iget-object v3, v3, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-static {v2, v3}, Ls81;->P(LB82;I)Lwd;

    move-result-object v2

    new-instance v3, Lud;

    invoke-direct {v3, v1}, Lud;-><init>(Lwd;)V

    invoke-virtual {v3, v2}, Lud;->a(Lwd;)V

    invoke-virtual {v3}, Lud;->e()Lwd;

    move-result-object v1

    invoke-virtual {v5}, Lq82;->n()LB82;

    move-result-object v2

    iget-wide v2, v2, LB82;->b:J

    invoke-static {v2, v3}, Lv92;->f(J)I

    move-result v2

    iget-object v0, v0, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    add-int/2addr v0, v2

    invoke-static {v0, v0}, Lbv2;->g(II)J

    move-result-wide v2

    invoke-static {v1, v2, v3}, Lq82;->e(Lwd;J)LB82;

    move-result-object v0

    iget-object v1, v5, Lq82;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Loj0;->a:Loj0;

    invoke-virtual {v5, v0}, Lq82;->q(Loj0;)V

    iget-object v0, v5, Lq82;->a:LNi2;

    const/4 v15, 0x1

    iput-boolean v15, v0, LNi2;->e:Z

    return-object v7

    :cond_26
    move-object v7, v3

    :goto_11
    return-object v7
.end method
