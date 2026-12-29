.class public final LWl2;
.super Lsl2;
.source "SourceFile"


# instance fields
.field public final b:LKi0;

.field public c:Ljava/lang/String;

.field public d:Z

.field public final e:LFW;

.field public f:LEI0;

.field public final g:LOl1;

.field public h:LPo;

.field public final i:LOl1;

.field public j:J

.field public k:F

.field public l:F

.field public final m:LVl2;


# direct methods
.method public constructor <init>(LKi0;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWl2;->b:LKi0;

    new-instance v0, LVl2;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LVl2;-><init>(LWl2;I)V

    iput-object v0, p1, LKi0;->i:Lkotlin/jvm/functions/Function1;

    const-string p1, ""

    iput-object p1, p0, LWl2;->c:Ljava/lang/String;

    const/4 p1, 0x1

    iput-boolean p1, p0, LWl2;->d:Z

    new-instance p1, LFW;

    invoke-direct {p1}, LFW;-><init>()V

    iput-object p1, p0, LWl2;->e:LFW;

    sget-object p1, Llm1;->s:Llm1;

    iput-object p1, p0, LWl2;->f:LEI0;

    const/4 p1, 0x0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LWl2;->g:LOl1;

    new-instance p1, LoV1;

    const-wide/16 v0, 0x0

    invoke-direct {p1, v0, v1}, LoV1;-><init>(J)V

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LWl2;->i:LOl1;

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, LWl2;->j:J

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, LWl2;->k:F

    iput p1, p0, LWl2;->l:F

    new-instance p1, LVl2;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LVl2;-><init>(LWl2;I)V

    iput-object p1, p0, LWl2;->m:LVl2;

    return-void
.end method


# virtual methods
.method public final a(LIW;)V
    .locals 2

    const/high16 v0, 0x3f800000    # 1.0f

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v0, v1}, LWl2;->e(LIW;FLDz;)V

    return-void
.end method

.method public final e(LIW;FLDz;)V
    .locals 30

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    iget-object v2, v0, LWl2;->b:LKi0;

    iget-boolean v3, v2, LKi0;->d:Z

    const/4 v4, 0x5

    iget-object v5, v0, LWl2;->g:LOl1;

    const/4 v6, 0x1

    if-eqz v3, :cond_4

    iget-wide v8, v2, LKi0;->e:J

    const-wide/16 v10, 0x10

    cmp-long v3, v8, v10

    if-eqz v3, :cond_4

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LDz;

    sget v8, Ljm2;->a:I

    instance-of v8, v3, LPo;

    const/4 v9, 0x3

    if-eqz v8, :cond_1

    check-cast v3, LPo;

    iget v3, v3, LPo;->c:I

    if-ne v3, v4, :cond_0

    goto :goto_0

    :cond_0
    if-ne v3, v9, :cond_4

    goto :goto_0

    :cond_1
    if-nez v3, :cond_4

    :goto_0
    instance-of v3, v1, LPo;

    if-eqz v3, :cond_3

    move-object v3, v1

    check-cast v3, LPo;

    iget v3, v3, LPo;->c:I

    if-ne v3, v4, :cond_2

    goto :goto_1

    :cond_2
    if-ne v3, v9, :cond_4

    goto :goto_1

    :cond_3
    if-nez v1, :cond_4

    :goto_1
    move v3, v6

    goto :goto_2

    :cond_4
    const/4 v3, 0x0

    :goto_2
    iget-boolean v8, v0, LWl2;->d:Z

    iget-object v9, v0, LWl2;->e:LFW;

    if-nez v8, :cond_6

    iget-wide v10, v0, LWl2;->j:J

    invoke-interface/range {p1 .. p1}, LIW;->b()J

    move-result-wide v12

    invoke-static {v10, v11, v12, v13}, LoV1;->a(JJ)Z

    move-result v8

    if-eqz v8, :cond_6

    iget-object v8, v9, LFW;->c:Ljava/lang/Object;

    check-cast v8, LG9;

    if-eqz v8, :cond_5

    invoke-virtual {v8}, LG9;->a()I

    move-result v8

    goto :goto_3

    :cond_5
    const/4 v8, 0x0

    :goto_3
    if-ne v3, v8, :cond_6

    goto/16 :goto_7

    :cond_6
    if-ne v3, v6, :cond_8

    iget-wide v10, v2, LKi0;->e:J

    sget v2, Ljm2;->a:I

    invoke-static {v10, v11}, Lzz;->d(J)F

    move-result v2

    const/high16 v6, 0x3f800000    # 1.0f

    cmpg-float v2, v2, v6

    if-nez v2, :cond_7

    goto :goto_4

    :cond_7
    invoke-static {v6, v10, v11}, Lzz;->b(FJ)J

    move-result-wide v10

    :goto_4
    new-instance v2, LPo;

    invoke-direct {v2, v10, v11, v4}, LPo;-><init>(JI)V

    goto :goto_5

    :cond_8
    const/4 v2, 0x0

    :goto_5
    iput-object v2, v0, LWl2;->h:LPo;

    invoke-interface/range {p1 .. p1}, LIW;->b()J

    move-result-wide v10

    const/16 v2, 0x20

    shr-long/2addr v10, v2

    long-to-int v4, v10

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    iget-object v6, v0, LWl2;->i:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LoV1;

    iget-wide v10, v8, LoV1;->a:J

    shr-long/2addr v10, v2

    long-to-int v8, v10

    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    div-float/2addr v4, v8

    iput v4, v0, LWl2;->k:F

    invoke-interface/range {p1 .. p1}, LIW;->b()J

    move-result-wide v10

    const-wide v12, 0xffffffffL

    and-long/2addr v10, v12

    long-to-int v4, v10

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LoV1;

    iget-wide v10, v6, LoV1;->a:J

    and-long/2addr v10, v12

    long-to-int v6, v10

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    div-float/2addr v4, v6

    iput v4, v0, LWl2;->l:F

    invoke-interface/range {p1 .. p1}, LIW;->b()J

    move-result-wide v10

    shr-long/2addr v10, v2

    long-to-int v4, v10

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    float-to-double v10, v4

    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v10

    double-to-float v4, v10

    float-to-int v4, v4

    invoke-interface/range {p1 .. p1}, LIW;->b()J

    move-result-wide v10

    and-long/2addr v10, v12

    long-to-int v6, v10

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    float-to-double v10, v6

    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v10

    double-to-float v6, v10

    float-to-int v6, v6

    int-to-long v10, v4

    shl-long/2addr v10, v2

    int-to-long v14, v6

    and-long/2addr v14, v12

    or-long/2addr v10, v14

    invoke-interface/range {p1 .. p1}, LIW;->getLayoutDirection()LbJ0;

    move-result-object v4

    iget-object v6, v9, LFW;->c:Ljava/lang/Object;

    check-cast v6, LG9;

    iget-object v8, v9, LFW;->d:Ljava/lang/Object;

    check-cast v8, Ld8;

    if-eqz v6, :cond_9

    if-eqz v8, :cond_9

    shr-long v14, v10, v2

    long-to-int v14, v14

    iget-object v15, v6, LG9;->a:Landroid/graphics/Bitmap;

    move/from16 v16, v2

    invoke-virtual {v15}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    move-wide/from16 v17, v12

    if-gt v14, v2, :cond_a

    and-long v12, v10, v17

    long-to-int v2, v12

    invoke-virtual {v15}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v12

    if-gt v2, v12, :cond_a

    iget v2, v9, LFW;->b:I

    if-ne v2, v3, :cond_a

    goto :goto_6

    :cond_9
    move/from16 v16, v2

    move-wide/from16 v17, v12

    :cond_a
    shr-long v12, v10, v16

    long-to-int v2, v12

    and-long v12, v10, v17

    long-to-int v6, v12

    invoke-static {v2, v6, v3}, LLV1;->g(III)LG9;

    move-result-object v6

    invoke-static {v6}, LLV1;->b(LG9;)Ld8;

    move-result-object v8

    iput-object v6, v9, LFW;->c:Ljava/lang/Object;

    iput-object v8, v9, LFW;->d:Ljava/lang/Object;

    iput v3, v9, LFW;->b:I

    :goto_6
    iput-wide v10, v9, LFW;->a:J

    iget-object v2, v9, LFW;->e:Ljava/lang/Object;

    move-object v12, v2

    check-cast v12, Lvu;

    invoke-static {v10, v11}, LH02;->c0(J)J

    move-result-wide v2

    iget-object v10, v12, Lvu;->a:Luu;

    iget-object v11, v10, Luu;->a:LcR;

    iget-object v13, v10, Luu;->b:LbJ0;

    iget-object v14, v10, Luu;->c:Ltu;

    move-object/from16 v19, v8

    iget-wide v7, v10, Luu;->d:J

    move-object/from16 v15, p1

    iput-object v15, v10, Luu;->a:LcR;

    iput-object v4, v10, Luu;->b:LbJ0;

    move-object/from16 v4, v19

    iput-object v4, v10, Luu;->c:Ltu;

    iput-wide v2, v10, Luu;->d:J

    invoke-virtual {v4}, Ld8;->n()V

    move-object v2, v13

    move-object v3, v14

    sget-wide v13, Lzz;->b:J

    const-wide/16 v15, 0x0

    const/16 v17, 0x3e

    invoke-static/range {v12 .. v17}, LIW;->l(LIW;JJI)V

    iget-object v10, v0, LWl2;->m:LVl2;

    invoke-virtual {v10, v12}, LVl2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v4}, Ld8;->h()V

    iget-object v4, v12, Lvu;->a:Luu;

    iput-object v11, v4, Luu;->a:LcR;

    iput-object v2, v4, Luu;->b:LbJ0;

    iput-object v3, v4, Luu;->c:Ltu;

    iput-wide v7, v4, Luu;->d:J

    iget-object v2, v6, LG9;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->prepareToDraw()V

    const/4 v2, 0x0

    iput-boolean v2, v0, LWl2;->d:Z

    invoke-interface/range {p1 .. p1}, LIW;->b()J

    move-result-wide v2

    iput-wide v2, v0, LWl2;->j:J

    :goto_7
    if-eqz v1, :cond_b

    :goto_8
    move-object/from16 v27, v1

    goto :goto_9

    :cond_b
    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDz;

    if-eqz v1, :cond_c

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDz;

    goto :goto_8

    :cond_c
    iget-object v1, v0, LWl2;->h:LPo;

    goto :goto_8

    :goto_9
    iget-object v1, v9, LFW;->c:Ljava/lang/Object;

    move-object/from16 v21, v1

    check-cast v21, LG9;

    if-eqz v21, :cond_d

    goto :goto_a

    :cond_d
    const-string v1, "drawCachedImage must be invoked first before attempting to draw the result into another destination"

    invoke-static {v1}, Lsw0;->b(Ljava/lang/String;)V

    :goto_a
    iget-wide v1, v9, LFW;->a:J

    const/16 v28, 0x0

    const/16 v29, 0x35a

    const-wide/16 v24, 0x0

    move-object/from16 v20, p1

    move/from16 v26, p2

    move-wide/from16 v22, v1

    invoke-static/range {v20 .. v29}, LIW;->d(LIW;LXq0;JJFLDz;II)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Params: \tname: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LWl2;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n\tviewportWidth: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LWl2;->i:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LoV1;

    iget-wide v2, v2, LoV1;->a:J

    const/16 v4, 0x20

    shr-long/2addr v2, v4

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, "\n\tviewportHeight: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LoV1;

    iget-wide v1, v1, LoV1;->a:J

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, "\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
