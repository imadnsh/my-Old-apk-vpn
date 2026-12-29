.class public final LIY1;
.super LWc;
.source "SourceFile"


# instance fields
.field public e:J

.field public f:Z

.field public g:D

.field public h:D

.field public i:D

.field public j:D

.field public k:Z

.field public final l:LHY1;

.field public m:D

.field public n:D

.field public o:D

.field public p:D

.field public q:D

.field public r:I

.field public s:I

.field public t:D


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 3

    const-string v0, "config"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LHY1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v1, 0x0

    iput-wide v1, v0, LHY1;->a:D

    iput-wide v1, v0, LHY1;->b:D

    iput-object v0, p0, LIY1;->l:LHY1;

    const-string v1, "initialVelocity"

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    iput-wide v1, v0, LHY1;->b:D

    invoke-virtual {p0, p1}, LIY1;->a(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 3

    const-string v0, "config"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "stiffness"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    iput-wide v0, p0, LIY1;->g:D

    const-string v0, "damping"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    iput-wide v0, p0, LIY1;->h:D

    const-string v0, "mass"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    iput-wide v0, p0, LIY1;->i:D

    iget-object v0, p0, LIY1;->l:LHY1;

    iget-wide v0, v0, LHY1;->b:D

    iput-wide v0, p0, LIY1;->j:D

    const-string v0, "toValue"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    iput-wide v0, p0, LIY1;->n:D

    const-string v0, "restSpeedThreshold"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    iput-wide v0, p0, LIY1;->o:D

    const-string v0, "restDisplacementThreshold"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    iput-wide v0, p0, LIY1;->p:D

    const-string v0, "overshootClamping"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, LIY1;->k:Z

    const-string v0, "iterations"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p1

    goto :goto_0

    :cond_0
    move p1, v2

    :goto_0
    iput p1, p0, LIY1;->r:I

    const/4 v0, 0x0

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    iput-boolean v2, p0, LWc;->a:Z

    iput v0, p0, LIY1;->s:I

    const-wide/16 v1, 0x0

    iput-wide v1, p0, LIY1;->q:D

    iput-boolean v0, p0, LIY1;->f:Z

    return-void
.end method

.method public final b(J)V
    .locals 26

    move-object/from16 v0, p0

    iget-object v1, v0, LWc;->b:Lwl2;

    if-eqz v1, :cond_c

    const v2, 0xf4240

    int-to-long v2, v2

    div-long v2, p1, v2

    iget-boolean v4, v0, LIY1;->f:Z

    const-wide/16 v5, 0x0

    iget-object v7, v0, LIY1;->l:LHY1;

    const/4 v8, 0x1

    if-nez v4, :cond_1

    iget v4, v0, LIY1;->s:I

    if-nez v4, :cond_0

    iget-wide v9, v1, Lwl2;->e:D

    iput-wide v9, v0, LIY1;->t:D

    iput v8, v0, LIY1;->s:I

    :cond_0
    iget-wide v9, v1, Lwl2;->e:D

    iput-wide v9, v7, LHY1;->a:D

    iput-wide v9, v0, LIY1;->m:D

    iput-wide v2, v0, LIY1;->e:J

    iput-wide v5, v0, LIY1;->q:D

    iput-boolean v8, v0, LIY1;->f:Z

    :cond_1
    iget-wide v9, v0, LIY1;->e:J

    sub-long v9, v2, v9

    long-to-double v9, v9

    const-wide v11, 0x408f400000000000L    # 1000.0

    div-double/2addr v9, v11

    invoke-virtual {v0}, LIY1;->c()Z

    move-result v4

    if-eqz v4, :cond_2

    goto/16 :goto_4

    :cond_2
    const-wide v11, 0x3fb0624dd2f1a9fcL    # 0.064

    cmpl-double v4, v9, v11

    if-lez v4, :cond_3

    move-wide v9, v11

    :cond_3
    iget-wide v11, v0, LIY1;->q:D

    add-double/2addr v11, v9

    iput-wide v11, v0, LIY1;->q:D

    iget-wide v9, v0, LIY1;->h:D

    iget-wide v11, v0, LIY1;->i:D

    iget-wide v13, v0, LIY1;->g:D

    move-wide/from16 p1, v5

    iget-wide v5, v0, LIY1;->j:D

    neg-double v4, v5

    const/4 v6, 0x2

    move-wide/from16 v16, v9

    int-to-double v8, v6

    mul-double v18, v13, v11

    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v18

    mul-double v18, v18, v8

    div-double v9, v16, v18

    div-double/2addr v13, v11

    invoke-static {v13, v14}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v11

    mul-double v13, v9, v9

    const-wide/high16 v16, 0x3ff0000000000000L    # 1.0

    sub-double v13, v16, v13

    invoke-static {v13, v14}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v13

    mul-double/2addr v13, v11

    move-wide/from16 v18, v4

    iget-wide v4, v0, LIY1;->n:D

    move-wide/from16 v20, v4

    iget-wide v4, v0, LIY1;->m:D

    sub-double v4, v20, v4

    move-wide/from16 v20, v4

    iget-wide v4, v0, LIY1;->q:D

    cmpg-double v6, v9, v16

    if-gez v6, :cond_4

    move-wide/from16 v16, v4

    neg-double v4, v9

    mul-double/2addr v4, v11

    mul-double v4, v4, v16

    invoke-static {v4, v5}, Ljava/lang/Math;->exp(D)D

    move-result-wide v4

    move-wide/from16 v22, v4

    iget-wide v4, v0, LIY1;->n:D

    mul-double/2addr v9, v11

    mul-double v11, v9, v20

    add-double v11, v11, v18

    div-double v18, v11, v13

    mul-double v16, v16, v13

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->sin(D)D

    move-result-wide v24

    mul-double v24, v24, v18

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->cos(D)D

    move-result-wide v18

    mul-double v18, v18, v20

    add-double v18, v18, v24

    mul-double v18, v18, v22

    sub-double v4, v4, v18

    mul-double v9, v9, v22

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->sin(D)D

    move-result-wide v18

    mul-double v18, v18, v11

    div-double v18, v18, v13

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->cos(D)D

    move-result-wide v24

    mul-double v24, v24, v20

    add-double v24, v24, v18

    mul-double v24, v24, v9

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->cos(D)D

    move-result-wide v8

    mul-double/2addr v8, v11

    mul-double v13, v13, v20

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->sin(D)D

    move-result-wide v10

    mul-double/2addr v10, v13

    sub-double/2addr v8, v10

    mul-double v8, v8, v22

    sub-double v24, v24, v8

    :goto_0
    move-wide/from16 v8, v24

    goto :goto_1

    :cond_4
    move-wide/from16 v16, v4

    neg-double v4, v11

    mul-double v4, v4, v16

    invoke-static {v4, v5}, Ljava/lang/Math;->exp(D)D

    move-result-wide v4

    iget-wide v8, v0, LIY1;->n:D

    mul-double v13, v11, v20

    add-double v13, v13, v18

    mul-double v13, v13, v16

    add-double v13, v13, v20

    mul-double/2addr v13, v4

    sub-double/2addr v8, v13

    mul-double v13, v16, v11

    move-wide/from16 v22, v4

    const/4 v15, 0x1

    int-to-double v4, v15

    sub-double/2addr v13, v4

    mul-double v13, v13, v18

    mul-double v4, v16, v20

    mul-double/2addr v11, v11

    mul-double/2addr v11, v4

    add-double/2addr v11, v13

    mul-double v24, v11, v22

    move-wide v4, v8

    goto :goto_0

    :goto_1
    iput-wide v4, v7, LHY1;->a:D

    iput-wide v8, v7, LHY1;->b:D

    invoke-virtual {v0}, LIY1;->c()Z

    move-result v4

    if-nez v4, :cond_6

    iget-boolean v4, v0, LIY1;->k:Z

    if-eqz v4, :cond_8

    iget-wide v4, v0, LIY1;->g:D

    cmpl-double v4, v4, p1

    if-lez v4, :cond_8

    iget-wide v4, v0, LIY1;->m:D

    iget-wide v8, v0, LIY1;->n:D

    cmpg-double v6, v4, v8

    if-gez v6, :cond_5

    iget-wide v10, v7, LHY1;->a:D

    cmpl-double v6, v10, v8

    if-gtz v6, :cond_6

    :cond_5
    cmpl-double v4, v4, v8

    if-lez v4, :cond_8

    iget-wide v4, v7, LHY1;->a:D

    cmpg-double v4, v4, v8

    if-gez v4, :cond_8

    :cond_6
    iget-wide v4, v0, LIY1;->g:D

    cmpl-double v4, v4, p1

    if-lez v4, :cond_7

    iget-wide v4, v0, LIY1;->n:D

    iput-wide v4, v0, LIY1;->m:D

    iput-wide v4, v7, LHY1;->a:D

    :goto_2
    move-wide/from16 v4, p1

    goto :goto_3

    :cond_7
    iget-wide v4, v7, LHY1;->a:D

    iput-wide v4, v0, LIY1;->n:D

    iput-wide v4, v0, LIY1;->m:D

    goto :goto_2

    :goto_3
    iput-wide v4, v7, LHY1;->b:D

    :cond_8
    :goto_4
    iput-wide v2, v0, LIY1;->e:J

    iget-wide v2, v7, LHY1;->a:D

    iput-wide v2, v1, Lwl2;->e:D

    invoke-virtual {v0}, LIY1;->c()Z

    move-result v2

    if-eqz v2, :cond_b

    iget v2, v0, LIY1;->r:I

    const/4 v3, -0x1

    if-eq v2, v3, :cond_9

    iget v3, v0, LIY1;->s:I

    if-ge v3, v2, :cond_a

    :cond_9
    const/4 v15, 0x1

    goto :goto_5

    :cond_a
    const/4 v15, 0x1

    iput-boolean v15, v0, LWc;->a:Z

    return-void

    :goto_5
    const/4 v2, 0x0

    iput-boolean v2, v0, LIY1;->f:Z

    iget-wide v2, v0, LIY1;->t:D

    iput-wide v2, v1, Lwl2;->e:D

    iget v1, v0, LIY1;->s:I

    add-int/2addr v1, v15

    iput v1, v0, LIY1;->s:I

    :cond_b
    return-void

    :cond_c
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Animated value should not be null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final c()Z
    .locals 5

    iget-object v0, p0, LIY1;->l:LHY1;

    iget-wide v1, v0, LHY1;->b:D

    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    move-result-wide v1

    iget-wide v3, p0, LIY1;->o:D

    cmpg-double v1, v1, v3

    if-gtz v1, :cond_1

    iget-wide v1, p0, LIY1;->n:D

    iget-wide v3, v0, LHY1;->a:D

    sub-double/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    move-result-wide v0

    iget-wide v2, p0, LIY1;->p:D

    cmpg-double v0, v0, v2

    if-lez v0, :cond_0

    iget-wide v0, p0, LIY1;->g:D

    const-wide/16 v2, 0x0

    cmpg-double v0, v0, v2

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method
