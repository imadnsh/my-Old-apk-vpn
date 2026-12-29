.class public final LWd2;
.super Lge2;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:Z

.field public c:Z

.field public d:I

.field public e:LJY1;

.field public final f:LH9;

.field public g:Ljava/lang/Runnable;

.field public final synthetic h:Lle2;


# direct methods
.method public constructor <init>(Lle2;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWd2;->h:Lle2;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LWd2;->a:J

    const/4 p1, 0x0

    iput p1, p0, LWd2;->d:I

    new-instance v0, LH9;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, LH9;-><init>(I)V

    const/16 v1, 0x14

    new-array v2, v1, [J

    iput-object v2, v0, LH9;->c:Ljava/lang/Object;

    new-array v1, v1, [F

    iput-object v1, v0, LH9;->d:Ljava/lang/Object;

    iput p1, v0, LH9;->b:I

    const-wide/high16 v3, -0x8000000000000000L

    invoke-static {v2, v3, v4}, Ljava/util/Arrays;->fill([JJ)V

    iput-object v0, p0, LWd2;->f:LH9;

    return-void
.end method


# virtual methods
.method public final d(Lce2;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, LWd2;->c:Z

    return-void
.end method

.method public final h()V
    .locals 5

    iget-boolean v0, p0, LWd2;->b:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput v0, p0, LWd2;->d:I

    const/4 v0, 0x0

    iput-object v0, p0, LWd2;->g:Ljava/lang/Runnable;

    return-void

    :cond_0
    invoke-virtual {p0}, LWd2;->i()V

    iget-object v0, p0, LWd2;->e:LJY1;

    iget-object v1, p0, LWd2;->h:Lle2;

    iget-wide v1, v1, Lce2;->z:J

    const-wide/16 v3, 0x1

    add-long/2addr v1, v3

    long-to-float v1, v1

    invoke-virtual {v0, v1}, LJY1;->a(F)V

    return-void
.end method

.method public final i()V
    .locals 22

    move-object/from16 v0, p0

    iget-object v1, v0, LWd2;->e:LJY1;

    if-eqz v1, :cond_0

    goto/16 :goto_6

    :cond_0
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v1

    iget-wide v3, v0, LWd2;->a:J

    long-to-float v3, v3

    iget-object v4, v0, LWd2;->f:LH9;

    iget v5, v4, LH9;->b:I

    const/4 v6, 0x1

    add-int/2addr v5, v6

    const/16 v7, 0x14

    rem-int/2addr v5, v7

    iput v5, v4, LH9;->b:I

    iget-object v8, v4, LH9;->c:Ljava/lang/Object;

    check-cast v8, [J

    aput-wide v1, v8, v5

    iget-object v1, v4, LH9;->d:Ljava/lang/Object;

    check-cast v1, [F

    aput v3, v1, v5

    new-instance v1, LJY1;

    new-instance v2, LHh;

    const/4 v3, 0x4

    invoke-direct {v2, v3}, LHh;-><init>(I)V

    invoke-direct {v1, v2}, LJY1;-><init>(LHh;)V

    iput-object v1, v0, LWd2;->e:LJY1;

    new-instance v1, LKY1;

    invoke-direct {v1}, LKY1;-><init>()V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-virtual {v1, v2}, LKY1;->a(F)V

    const/high16 v2, 0x43480000    # 200.0f

    invoke-virtual {v1, v2}, LKY1;->b(F)V

    iget-object v2, v0, LWd2;->e:LJY1;

    iput-object v1, v2, LJY1;->m:LKY1;

    iget-wide v8, v0, LWd2;->a:J

    long-to-float v1, v8

    iput v1, v2, LJY1;->b:F

    iput-boolean v6, v2, LJY1;->c:Z

    iget-object v1, v2, LJY1;->l:Ljava/util/ArrayList;

    iget-boolean v2, v2, LJY1;->f:Z

    if-nez v2, :cond_10

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-object v1, v0, LWd2;->e:LJY1;

    iget-object v2, v4, LH9;->d:Ljava/lang/Object;

    check-cast v2, [F

    iget-object v3, v4, LH9;->c:Ljava/lang/Object;

    check-cast v3, [J

    iget v5, v4, LH9;->b:I

    const-wide/high16 v8, -0x8000000000000000L

    const/4 v10, 0x0

    if-nez v5, :cond_2

    aget-wide v11, v3, v5

    cmp-long v11, v11, v8

    if-nez v11, :cond_2

    goto/16 :goto_5

    :cond_2
    aget-wide v11, v3, v5

    const/4 v13, 0x0

    move-wide v14, v11

    :goto_0
    aget-wide v16, v3, v5

    cmp-long v18, v16, v8

    if-nez v18, :cond_3

    goto :goto_1

    :cond_3
    sub-long v8, v11, v16

    long-to-float v8, v8

    sub-long v14, v16, v14

    invoke-static {v14, v15}, Ljava/lang/Math;->abs(J)J

    move-result-wide v14

    long-to-float v9, v14

    const/high16 v14, 0x42c80000    # 100.0f

    cmpl-float v8, v8, v14

    if-gtz v8, :cond_7

    const/high16 v8, 0x42200000    # 40.0f

    cmpl-float v8, v9, v8

    if-lez v8, :cond_4

    goto :goto_1

    :cond_4
    if-nez v5, :cond_5

    move v5, v7

    :cond_5
    sub-int/2addr v5, v6

    add-int/lit8 v13, v13, 0x1

    if-lt v13, v7, :cond_6

    goto :goto_1

    :cond_6
    move-wide/from16 v14, v16

    const-wide/high16 v8, -0x8000000000000000L

    goto :goto_0

    :cond_7
    :goto_1
    const/4 v5, 0x2

    if-ge v13, v5, :cond_8

    goto/16 :goto_5

    :cond_8
    const/high16 v8, 0x447a0000    # 1000.0f

    if-ne v13, v5, :cond_b

    iget v4, v4, LH9;->b:I

    if-nez v4, :cond_9

    const/16 v5, 0x13

    goto :goto_2

    :cond_9
    add-int/lit8 v5, v4, -0x1

    :goto_2
    aget-wide v6, v3, v4

    aget-wide v11, v3, v5

    sub-long/2addr v6, v11

    long-to-float v3, v6

    cmpl-float v6, v3, v10

    if-nez v6, :cond_a

    goto/16 :goto_5

    :cond_a
    aget v4, v2, v4

    aget v2, v2, v5

    sub-float/2addr v4, v2

    div-float/2addr v4, v3

    mul-float v10, v4, v8

    goto/16 :goto_5

    :cond_b
    iget v4, v4, LH9;->b:I

    sub-int v5, v4, v13

    add-int/lit8 v5, v5, 0x15

    rem-int/2addr v5, v7

    add-int/lit8 v4, v4, 0x15

    rem-int/2addr v4, v7

    aget-wide v11, v3, v5

    aget v9, v2, v5

    add-int/2addr v5, v6

    rem-int/lit8 v6, v5, 0x14

    move v13, v10

    :goto_3
    const/high16 v14, 0x40000000    # 2.0f

    if-eq v6, v4, :cond_e

    aget-wide v15, v3, v6

    move/from16 v17, v7

    move/from16 v18, v8

    sub-long v7, v15, v11

    long-to-float v7, v7

    cmpl-float v8, v7, v10

    if-nez v8, :cond_c

    goto :goto_4

    :cond_c
    aget v8, v2, v6

    invoke-static {v13}, Ljava/lang/Math;->signum(F)F

    move-result v11

    float-to-double v11, v11

    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    move-result v19

    mul-float v14, v14, v19

    move-wide/from16 v20, v11

    float-to-double v10, v14

    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v10

    mul-double v10, v10, v20

    double-to-float v10, v10

    sub-float v9, v8, v9

    div-float/2addr v9, v7

    sub-float v7, v9, v10

    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    move-result v9

    mul-float/2addr v9, v7

    add-float/2addr v9, v13

    if-ne v6, v5, :cond_d

    const/high16 v7, 0x3f000000    # 0.5f

    mul-float/2addr v9, v7

    :cond_d
    move v13, v9

    move v9, v8

    move-wide v11, v15

    :goto_4
    add-int/lit8 v6, v6, 0x1

    rem-int/lit8 v6, v6, 0x14

    move/from16 v7, v17

    move/from16 v8, v18

    const/4 v10, 0x0

    goto :goto_3

    :cond_e
    move/from16 v18, v8

    invoke-static {v13}, Ljava/lang/Math;->signum(F)F

    move-result v2

    float-to-double v2, v2

    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    move-result v4

    mul-float/2addr v4, v14

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v4

    mul-double/2addr v4, v2

    double-to-float v2, v4

    mul-float v10, v2, v18

    :goto_5
    iput v10, v1, LJY1;->a:F

    iget-object v1, v0, LWd2;->e:LJY1;

    iget-object v2, v0, LWd2;->h:Lle2;

    iget-wide v2, v2, Lce2;->z:J

    const-wide/16 v4, 0x1

    add-long/2addr v2, v4

    long-to-float v2, v2

    iput v2, v1, LJY1;->g:F

    const/high16 v2, -0x40800000    # -1.0f

    iput v2, v1, LJY1;->h:F

    const/high16 v2, 0x40800000    # 4.0f

    iput v2, v1, LJY1;->j:F

    new-instance v2, LhG0;

    const/4 v3, 0x1

    invoke-direct {v2, v0, v3}, LhG0;-><init>(Ljava/lang/Object;I)V

    iget-object v1, v1, LJY1;->k:Ljava/util/ArrayList;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_f
    :goto_6
    return-void

    :cond_10
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    const-string v2, "Error: Update listeners must be added beforethe animation."

    invoke-direct {v1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v1
.end method
