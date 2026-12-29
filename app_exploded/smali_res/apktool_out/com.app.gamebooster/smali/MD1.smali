.class public final synthetic LMD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJm2;Leo1;I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LMD1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMD1;->c:Ljava/lang/Object;

    iput-object p2, p0, LMD1;->d:Ljava/lang/Object;

    iput p3, p0, LMD1;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LMD1;->a:I

    iput-object p1, p0, LMD1;->c:Ljava/lang/Object;

    iput p2, p0, LMD1;->b:I

    iput-object p3, p0, LMD1;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    iget v1, v0, LMD1;->a:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, LMD1;->c:Ljava/lang/Object;

    check-cast v1, LJm2;

    iget-object v2, v0, LMD1;->d:Ljava/lang/Object;

    check-cast v2, Leo1;

    move-object/from16 v3, p1

    check-cast v3, Ldo1;

    iget v4, v1, LJm2;->b:I

    iget-object v9, v1, LJm2;->a:Le82;

    iget-object v5, v1, LJm2;->c:LMd2;

    iget-object v1, v1, LJm2;->d:Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf92;

    if-eqz v1, :cond_0

    iget-object v1, v1, Lf92;->a:Le92;

    :goto_0
    move-object v6, v1

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    goto :goto_0

    :goto_1
    const/4 v7, 0x0

    iget v8, v2, Leo1;->a:I

    invoke-static/range {v3 .. v8}, LU51;->i(Ldo1;ILMd2;Le92;ZI)LiE1;

    move-result-object v1

    sget-object v4, LFg1;->a:LFg1;

    iget v5, v2, Leo1;->b:I

    iget v6, v0, LMD1;->b:I

    invoke-virtual {v9, v4, v1, v6, v5}, Le82;->a(LFg1;LiE1;II)V

    iget-object v1, v9, Le82;->a:LKl1;

    invoke-virtual {v1}, LKl1;->h()F

    move-result v1

    neg-float v1, v1

    const/4 v4, 0x0

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v3, v2, v4, v1}, Ldo1;->q(Ldo1;Leo1;II)V

    :goto_2
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_0
    iget-object v1, v0, LMD1;->c:Ljava/lang/Object;

    check-cast v1, LDN1;

    iget-object v2, v0, LMD1;->d:Ljava/lang/Object;

    check-cast v2, Leo1;

    move-object/from16 v3, p1

    check-cast v3, Ldo1;

    iget-object v4, v1, LDN1;->a:LHN1;

    iget-object v4, v4, LHN1;->a:LLl1;

    invoke-virtual {v4}, LLl1;->h()I

    move-result v4

    const/4 v5, 0x0

    if-gez v4, :cond_1

    move v4, v5

    :cond_1
    iget v6, v0, LMD1;->b:I

    if-le v4, v6, :cond_2

    move v4, v6

    :cond_2
    iget-boolean v7, v1, LDN1;->b:Z

    if-eqz v7, :cond_3

    sub-int/2addr v4, v6

    goto :goto_3

    :cond_3
    neg-int v4, v4

    :goto_3
    iget-boolean v1, v1, LDN1;->c:Z

    if-eqz v1, :cond_4

    move v6, v5

    goto :goto_4

    :cond_4
    move v6, v4

    :goto_4
    if-eqz v1, :cond_5

    goto :goto_5

    :cond_5
    move v4, v5

    :goto_5
    const/4 v1, 0x1

    iput-boolean v1, v3, Ldo1;->a:Z

    invoke-static {v3, v2, v6, v4}, Ldo1;->t(Ldo1;Leo1;II)V

    iput-boolean v5, v3, Ldo1;->a:Z

    goto :goto_2

    :pswitch_1
    iget-object v1, v0, LMD1;->c:Ljava/lang/Object;

    check-cast v1, LND1;

    iget-object v2, v0, LMD1;->d:Ljava/lang/Object;

    check-cast v2, LA31;

    move-object/from16 v3, p1

    check-cast v3, LEC;

    iget v4, v1, LND1;->e:I

    iget v5, v0, LMD1;->b:I

    if-ne v4, v5, :cond_f

    iget-object v4, v1, LND1;->f:LA31;

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    instance-of v4, v3, LLC;

    if-eqz v4, :cond_f

    iget-object v4, v2, LA31;->a:[J

    array-length v6, v4

    add-int/lit8 v6, v6, -0x2

    if-ltz v6, :cond_f

    const/4 v8, 0x0

    :goto_6
    aget-wide v9, v4, v8

    not-long v11, v9

    const/4 v13, 0x7

    shl-long/2addr v11, v13

    and-long/2addr v11, v9

    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v11, v13

    cmp-long v11, v11, v13

    if-eqz v11, :cond_e

    sub-int v11, v8, v6

    not-int v11, v11

    ushr-int/lit8 v11, v11, 0x1f

    const/16 v12, 0x8

    rsub-int/lit8 v11, v11, 0x8

    const/4 v13, 0x0

    :goto_7
    if-ge v13, v11, :cond_d

    const-wide/16 v14, 0xff

    and-long/2addr v14, v9

    const-wide/16 v16, 0x80

    cmp-long v14, v14, v16

    if-gez v14, :cond_b

    shl-int/lit8 v14, v8, 0x3

    add-int/2addr v14, v13

    iget-object v15, v2, LA31;->b:[Ljava/lang/Object;

    aget-object v15, v15, v14

    iget-object v7, v2, LA31;->c:[I

    aget v7, v7, v14

    if-eq v7, v5, :cond_6

    const/4 v7, 0x1

    goto :goto_8

    :cond_6
    const/4 v7, 0x0

    :goto_8
    if-eqz v7, :cond_9

    move/from16 v16, v12

    move-object v12, v3

    check-cast v12, LLC;

    iget-object v0, v12, LLC;->g:LO31;

    invoke-static {v0, v15, v1}, Lgw2;->P(LO31;Ljava/lang/Object;Ljava/lang/Object;)Z

    instance-of v0, v15, LrR;

    if-eqz v0, :cond_8

    move-object v0, v15

    check-cast v0, LrR;

    move-object/from16 v17, v3

    iget-object v3, v12, LLC;->g:LO31;

    invoke-virtual {v3, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    iget-object v3, v12, LLC;->j:LO31;

    invoke-static {v3, v0}, Lgw2;->R(LO31;Ljava/lang/Object;)V

    :cond_7
    iget-object v0, v1, LND1;->g:LO31;

    if-eqz v0, :cond_a

    invoke-virtual {v0, v15}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    :cond_8
    move-object/from16 v17, v3

    goto :goto_9

    :cond_9
    move-object/from16 v17, v3

    move/from16 v16, v12

    :cond_a
    :goto_9
    if-eqz v7, :cond_c

    invoke-virtual {v2, v14}, LA31;->f(I)V

    goto :goto_a

    :cond_b
    move-object/from16 v17, v3

    move/from16 v16, v12

    :cond_c
    :goto_a
    shr-long v9, v9, v16

    add-int/lit8 v13, v13, 0x1

    move-object/from16 v0, p0

    move/from16 v12, v16

    move-object/from16 v3, v17

    goto :goto_7

    :cond_d
    move-object/from16 v17, v3

    move v0, v12

    if-ne v11, v0, :cond_f

    goto :goto_b

    :cond_e
    move-object/from16 v17, v3

    :goto_b
    if-eq v8, v6, :cond_f

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v0, p0

    move-object/from16 v3, v17

    goto/16 :goto_6

    :cond_f
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
