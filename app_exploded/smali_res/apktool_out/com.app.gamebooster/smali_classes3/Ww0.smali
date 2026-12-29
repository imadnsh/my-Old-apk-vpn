.class public final LWw0;
.super Lnt2;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements LLd1;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public a:Z

.field public b:I

.field public c:LQt2;

.field public final d:LO31;

.field public final e:LLl1;

.field public final f:LE31;

.field public final g:LlX1;


# direct methods
.method public constructor <init>()V
    .locals 4

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lnt2;-><init>(I)V

    new-instance v0, LO31;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LO31;-><init>(I)V

    sget-object v1, Lau2;->a:LZt2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LZt2;->b:Lbu2;

    new-instance v2, Lnu2;

    const-string v3, "caption bar"

    invoke-direct {v2, v3}, Lnu2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LZt2;->c:Lbu2;

    new-instance v2, Lnu2;

    const-string v3, "display cutout"

    invoke-direct {v2, v3}, Lnu2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LZt2;->d:Lbu2;

    new-instance v2, Lnu2;

    const-string v3, "ime"

    invoke-direct {v2, v3}, Lnu2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LZt2;->e:Lbu2;

    new-instance v2, Lnu2;

    const-string v3, "mandatory system gestures"

    invoke-direct {v2, v3}, Lnu2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LZt2;->f:Lbu2;

    new-instance v2, Lnu2;

    const-string v3, "navigation bars"

    invoke-direct {v2, v3}, Lnu2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LZt2;->g:Lbu2;

    new-instance v2, Lnu2;

    const-string v3, "status bars"

    invoke-direct {v2, v3}, Lnu2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LZt2;->h:Lbu2;

    new-instance v2, Lnu2;

    const-string v3, "system gestures"

    invoke-direct {v2, v3}, Lnu2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LZt2;->i:Lbu2;

    new-instance v2, Lnu2;

    const-string v3, "tappable element"

    invoke-direct {v2, v3}, Lnu2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, LZt2;->j:Lbu2;

    new-instance v2, Lnu2;

    const-string v3, "waterfall"

    invoke-direct {v2, v3}, Lnu2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, LWw0;->d:LO31;

    new-instance v0, LLl1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LLl1;-><init>(I)V

    iput-object v0, p0, LWw0;->e:LLl1;

    new-instance v0, LE31;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LE31;-><init>(I)V

    iput-object v0, p0, LWw0;->f:LE31;

    new-instance v0, LlX1;

    invoke-direct {v0}, LlX1;-><init>()V

    iput-object v0, p0, LWw0;->g:LlX1;

    return-void
.end method


# virtual methods
.method public final a(LQt2;)V
    .locals 27

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    sget-object v2, Lcu2;->a:Lp31;

    iget-object v3, v2, Lwx0;->b:[I

    iget-object v4, v2, Lwx0;->c:[Ljava/lang/Object;

    iget-object v2, v2, Lwx0;->a:[J

    array-length v5, v2

    add-int/lit8 v5, v5, -0x2

    if-ltz v5, :cond_6

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x10

    const/16 v17, 0x20

    :goto_0
    aget-wide v6, v2, v13

    const/16 v18, 0x1

    not-long v11, v6

    const/16 v19, 0x7

    shl-long v11, v11, v19

    and-long/2addr v11, v6

    const-wide v19, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long v11, v11, v19

    cmp-long v11, v11, v19

    if-eqz v11, :cond_5

    sub-int v11, v13, v5

    not-int v11, v11

    ushr-int/lit8 v11, v11, 0x1f

    const/16 v12, 0x8

    rsub-int/lit8 v11, v11, 0x8

    const/4 v8, 0x0

    const/16 v19, 0x30

    :goto_1
    if-ge v8, v11, :cond_4

    const-wide/16 v20, 0xff

    and-long v20, v6, v20

    const-wide/16 v22, 0x80

    cmp-long v20, v20, v22

    if-gez v20, :cond_3

    shl-int/lit8 v20, v13, 0x3

    add-int v20, v20, v8

    aget v12, v3, v20

    aget-object v20, v4, v20

    move-object/from16 v9, v20

    check-cast v9, Lau2;

    iget-object v10, v0, LQt2;->a:LMt2;

    invoke-virtual {v10, v12}, LMt2;->g(I)LSw0;

    move-result-object v10

    move-object/from16 v20, v2

    iget v2, v10, LSw0;->a:I

    move-object/from16 v24, v3

    int-to-long v2, v2

    shl-long v2, v2, v19

    move-wide/from16 v25, v2

    iget v2, v10, LSw0;->b:I

    int-to-long v2, v2

    shl-long v2, v2, v17

    or-long v2, v25, v2

    move-wide/from16 v25, v2

    iget v2, v10, LSw0;->c:I

    int-to-long v2, v2

    shl-long v2, v2, v16

    or-long v2, v25, v2

    iget v10, v10, LSw0;->d:I

    move-wide/from16 v25, v2

    int-to-long v2, v10

    or-long v2, v25, v2

    iget-object v10, v1, LWw0;->d:LO31;

    invoke-virtual {v10, v9}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v9, Lnu2;

    move-wide/from16 v25, v6

    iget-wide v6, v9, Lnu2;->h:J

    invoke-static {v2, v3, v6, v7}, LR81;->w(JJ)Z

    move-result v6

    if-nez v6, :cond_0

    iput-wide v2, v9, Lnu2;->h:J

    const-wide/16 v6, 0x0

    invoke-static {v2, v3, v6, v7}, LR81;->w(JJ)Z

    move-result v2

    move/from16 v14, v18

    if-nez v2, :cond_0

    move v15, v14

    :cond_0
    const/16 v2, 0x8

    if-eq v12, v2, :cond_1

    iget-object v2, v0, LQt2;->a:LMt2;

    invoke-virtual {v2, v12}, LMt2;->h(I)LSw0;

    move-result-object v2

    iget v3, v2, LSw0;->a:I

    int-to-long v6, v3

    shl-long v6, v6, v19

    iget v3, v2, LSw0;->b:I

    move-object v10, v4

    int-to-long v3, v3

    shl-long v3, v3, v17

    or-long/2addr v3, v6

    iget v6, v2, LSw0;->c:I

    int-to-long v6, v6

    shl-long v6, v6, v16

    or-long/2addr v3, v6

    iget v2, v2, LSw0;->d:I

    int-to-long v6, v2

    or-long v2, v3, v6

    iget-wide v6, v9, Lnu2;->i:J

    invoke-static {v6, v7, v2, v3}, LR81;->w(JJ)Z

    move-result v4

    if-nez v4, :cond_2

    iput-wide v2, v9, Lnu2;->i:J

    const-wide/16 v6, 0x0

    invoke-static {v2, v3, v6, v7}, LR81;->w(JJ)Z

    move-result v2

    move/from16 v14, v18

    if-nez v2, :cond_2

    move v15, v14

    goto :goto_2

    :cond_1
    move-object v10, v4

    :cond_2
    :goto_2
    iget-object v2, v0, LQt2;->a:LMt2;

    invoke-virtual {v2, v12}, LMt2;->q(I)Z

    move-result v2

    iget-object v3, v9, Lnu2;->a:LOl1;

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v3, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    const/16 v2, 0x8

    goto :goto_3

    :cond_3
    move-object/from16 v20, v2

    move-object/from16 v24, v3

    move-object v10, v4

    move-wide/from16 v25, v6

    move v2, v12

    :goto_3
    shr-long v6, v25, v2

    add-int/lit8 v8, v8, 0x1

    move v12, v2

    move-object v4, v10

    move-object/from16 v2, v20

    move-object/from16 v3, v24

    goto/16 :goto_1

    :cond_4
    move-object/from16 v20, v2

    move-object/from16 v24, v3

    move-object v10, v4

    move v2, v12

    if-ne v11, v2, :cond_7

    goto :goto_4

    :cond_5
    move-object/from16 v20, v2

    move-object/from16 v24, v3

    move-object v10, v4

    const/16 v19, 0x30

    :goto_4
    if-eq v13, v5, :cond_7

    add-int/lit8 v13, v13, 0x1

    move-object v4, v10

    move-object/from16 v2, v20

    move-object/from16 v3, v24

    goto/16 :goto_0

    :cond_6
    const/16 v16, 0x10

    const/16 v17, 0x20

    const/16 v18, 0x1

    const/16 v19, 0x30

    const/4 v14, 0x0

    const/4 v15, 0x0

    :cond_7
    iget-object v0, v0, LQt2;->a:LMt2;

    invoke-virtual {v0}, LMt2;->f()LKU;

    move-result-object v0

    if-nez v0, :cond_8

    const-wide/16 v6, 0x0

    goto :goto_5

    :cond_8
    invoke-virtual {v0}, LKU;->a()LSw0;

    move-result-object v2

    iget v3, v2, LSw0;->a:I

    int-to-long v3, v3

    shl-long v3, v3, v19

    iget v5, v2, LSw0;->b:I

    int-to-long v5, v5

    shl-long v5, v5, v17

    or-long/2addr v3, v5

    iget v5, v2, LSw0;->c:I

    int-to-long v5, v5

    shl-long v5, v5, v16

    or-long/2addr v3, v5

    iget v2, v2, LSw0;->d:I

    int-to-long v5, v2

    or-long v6, v3, v5

    :goto_5
    iget-object v2, v1, LWw0;->d:LO31;

    sget-object v3, Lau2;->a:LZt2;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LZt2;->j:Lbu2;

    invoke-virtual {v2, v3}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, Lnu2;

    const-wide/16 v3, 0x0

    invoke-static {v6, v7, v3, v4}, LR81;->w(JJ)Z

    move-result v5

    xor-int/lit8 v5, v5, 0x1

    iget-object v8, v2, Lnu2;->a:LOl1;

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v8, v5}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-wide v8, v2, Lnu2;->h:J

    invoke-static {v8, v9, v6, v7}, LR81;->w(JJ)Z

    move-result v5

    if-nez v5, :cond_9

    iput-wide v6, v2, Lnu2;->h:J

    iput-wide v6, v2, Lnu2;->i:J

    invoke-static {v6, v7, v3, v4}, LR81;->w(JJ)Z

    move-result v2

    move/from16 v14, v18

    if-nez v2, :cond_9

    move v15, v14

    :cond_9
    if-nez v0, :cond_a

    iget-object v0, v1, LWw0;->f:LE31;

    iget v2, v0, LE31;->b:I

    if-lez v2, :cond_10

    invoke-virtual {v0}, LE31;->d()V

    iget-object v0, v1, LWw0;->g:LlX1;

    invoke-virtual {v0}, LlX1;->clear()V

    move/from16 v14, v18

    goto/16 :goto_a

    :cond_a
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-lt v2, v3, :cond_b

    iget-object v0, v0, LKU;->a:Landroid/view/DisplayCutout;

    invoke-static {v0}, LlF;->d(Landroid/view/DisplayCutout;)Ljava/util/List;

    move-result-object v0

    goto :goto_6

    :cond_b
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    :goto_6
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    iget-object v3, v1, LWw0;->f:LE31;

    iget v4, v3, LE31;->b:I

    if-ge v2, v4, :cond_c

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    iget-object v4, v1, LWw0;->f:LE31;

    iget v4, v4, LE31;->b:I

    invoke-virtual {v3, v2, v4}, LE31;->l(II)V

    iget-object v2, v1, LWw0;->g:LlX1;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    iget-object v4, v1, LWw0;->g:LlX1;

    invoke-virtual {v4}, LlX1;->size()I

    move-result v4

    invoke-virtual {v2, v3, v4}, LlX1;->a(II)V

    move/from16 v14, v18

    goto :goto_8

    :cond_c
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    iget-object v3, v1, LWw0;->f:LE31;

    iget v3, v3, LE31;->b:I

    sub-int/2addr v2, v3

    const/4 v3, 0x0

    :goto_7
    if-ge v3, v2, :cond_d

    iget-object v4, v1, LWw0;->f:LE31;

    iget v5, v4, LE31;->b:I

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v5

    invoke-virtual {v4, v5}, LE31;->a(Ljava/lang/Object;)V

    iget-object v4, v1, LWw0;->g:LlX1;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "display cutout rect "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v6, v1, LWw0;->f:LE31;

    iget v6, v6, LE31;->b:I

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-instance v6, LDw0;

    invoke-direct {v6, v5}, LDw0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v6}, LlX1;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    move/from16 v14, v18

    goto :goto_7

    :cond_d
    :goto_8
    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_9
    if-ge v4, v3, :cond_f

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/Rect;

    iget-object v6, v1, LWw0;->f:LE31;

    invoke-virtual {v6, v4}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LV31;

    invoke-interface {v6}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_e

    invoke-interface {v6, v5}, LV31;->setValue(Ljava/lang/Object;)V

    move/from16 v14, v18

    :cond_e
    add-int/lit8 v4, v4, 0x1

    goto :goto_9

    :cond_f
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_10

    move/from16 v15, v18

    :cond_10
    :goto_a
    if-nez v15, :cond_11

    iget-object v0, v1, LWw0;->e:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    if-eqz v0, :cond_13

    :cond_11
    if-eqz v14, :cond_13

    iget-object v0, v1, LWw0;->e:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v2

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v0, v2}, LLl1;->i(I)V

    sget-object v2, LVW1;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    sget-object v0, LVW1;->j:LJh0;

    iget-object v0, v0, LT31;->h:LP31;

    if-eqz v0, :cond_12

    invoke-virtual {v0}, LP31;->h()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move/from16 v3, v18

    if-ne v0, v3, :cond_12

    move v11, v3

    goto :goto_b

    :cond_12
    const/4 v11, 0x0

    :goto_b
    monitor-exit v2

    if-eqz v11, :cond_13

    invoke-static {}, LVW1;->a()V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v2

    throw v0

    :cond_13
    return-void
.end method

.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 2

    iget-boolean v0, p0, LWw0;->a:Z

    if-eqz v0, :cond_0

    iput-object p2, p0, LWw0;->c:LQt2;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-ne v0, v1, :cond_1

    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-object p2

    :cond_0
    iget p1, p0, LWw0;->b:I

    if-nez p1, :cond_1

    invoke-virtual {p0, p2}, LWw0;->a(LQt2;)V

    :cond_1
    return-object p2
.end method

.method public final onEnd(Lut2;)V
    .locals 5

    const/4 v0, 0x0

    iput-boolean v0, p0, LWw0;->a:Z

    iget-object p1, p1, Lut2;->a:Ltt2;

    invoke-virtual {p1}, Ltt2;->d()I

    move-result p1

    iget v1, p0, LWw0;->b:I

    not-int v2, p1

    and-int/2addr v1, v2

    iput v1, p0, LWw0;->b:I

    const/4 v1, 0x0

    iput-object v1, p0, LWw0;->c:LQt2;

    sget-object v1, Lcu2;->a:Lp31;

    invoke-virtual {v1, p1}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lau2;

    if-eqz p1, :cond_1

    iget-object v1, p0, LWw0;->d:LO31;

    invoke-virtual {v1, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, Lnu2;

    iget-object v1, p1, Lnu2;->c:LKl1;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LKl1;->i(F)V

    const/high16 v1, 0x3f800000    # 1.0f

    iget-object v3, p1, Lnu2;->e:LKl1;

    invoke-virtual {v3, v1}, LKl1;->i(F)V

    const-wide/16 v3, 0x0

    iget-object v1, p1, Lnu2;->d:LMl1;

    invoke-virtual {v1, v3, v4}, LMl1;->i(J)V

    iget-object v1, p1, Lnu2;->c:LKl1;

    invoke-virtual {v1, v2}, LKl1;->i(F)V

    iget-object v1, p1, Lnu2;->b:LOl1;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    const-wide/16 v1, -0x1

    iput-wide v1, p1, Lnu2;->j:J

    iput-wide v1, p1, Lnu2;->k:J

    iget-object p1, p0, LWw0;->e:LLl1;

    invoke-virtual {p1}, LLl1;->h()I

    move-result v1

    const/4 v2, 0x1

    add-int/2addr v1, v2

    invoke-virtual {p1, v1}, LLl1;->i(I)V

    sget-object p1, LVW1;->c:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    sget-object v1, LVW1;->j:LJh0;

    iget-object v1, v1, LT31;->h:LP31;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LP31;->h()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v1, v2, :cond_0

    move v0, v2

    :cond_0
    monitor-exit p1

    if-eqz v0, :cond_1

    invoke-static {}, LVW1;->a()V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0

    :cond_1
    return-void
.end method

.method public final onPrepare(Lut2;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LWw0;->a:Z

    invoke-super {p0, p1}, Lnt2;->onPrepare(Lut2;)V

    return-void
.end method

.method public final onProgress(LQt2;Ljava/util/List;)LQt2;
    .locals 6

    move-object v0, p2

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lut2;

    iget-object v3, v2, Lut2;->a:Ltt2;

    invoke-virtual {v3}, Ltt2;->d()I

    move-result v3

    sget-object v4, Lcu2;->a:Lp31;

    invoke-virtual {v4, v3}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lau2;

    if-eqz v3, :cond_0

    iget-object v4, p0, LWw0;->d:LO31;

    invoke-virtual {v4, v3}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v3, Lnu2;

    iget-object v4, v3, Lnu2;->b:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_0

    iget-object v4, v2, Lut2;->a:Ltt2;

    invoke-virtual {v4}, Ltt2;->c()F

    move-result v4

    iget-object v5, v3, Lnu2;->c:LKl1;

    invoke-virtual {v5, v4}, LKl1;->i(F)V

    iget-object v2, v2, Lut2;->a:Ltt2;

    invoke-virtual {v2}, Ltt2;->a()F

    move-result v4

    iget-object v5, v3, Lnu2;->e:LKl1;

    invoke-virtual {v5, v4}, LKl1;->i(F)V

    invoke-virtual {v2}, Ltt2;->b()J

    move-result-wide v4

    iget-object v2, v3, Lnu2;->d:LMl1;

    invoke-virtual {v2, v4, v5}, LMl1;->i(J)V

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1}, LWw0;->a(LQt2;)V

    return-object p1
.end method

.method public final onStart(Lut2;Lmt2;)Lmt2;
    .locals 8

    iget-object v0, p0, LWw0;->c:LQt2;

    const/4 v1, 0x0

    iput-boolean v1, p0, LWw0;->a:Z

    const/4 v2, 0x0

    iput-object v2, p0, LWw0;->c:LQt2;

    iget-object v2, p1, Lut2;->a:Ltt2;

    invoke-virtual {v2}, Ltt2;->b()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-lez v2, :cond_1

    if-eqz v0, :cond_1

    iget-object v2, p1, Lut2;->a:Ltt2;

    invoke-virtual {v2}, Ltt2;->d()I

    move-result v2

    iget v3, p0, LWw0;->b:I

    or-int/2addr v3, v2

    iput v3, p0, LWw0;->b:I

    sget-object v3, Lcu2;->a:Lp31;

    invoke-virtual {v3, v2}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lau2;

    if-eqz v3, :cond_1

    iget-object v4, p0, LWw0;->d:LO31;

    invoke-virtual {v4, v3}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v3, Lnu2;

    iget-object v0, v0, LQt2;->a:LMt2;

    invoke-virtual {v0, v2}, LMt2;->g(I)LSw0;

    move-result-object v0

    iget v2, v0, LSw0;->a:I

    int-to-long v4, v2

    const/16 v2, 0x30

    shl-long/2addr v4, v2

    iget v2, v0, LSw0;->b:I

    int-to-long v6, v2

    const/16 v2, 0x20

    shl-long/2addr v6, v2

    or-long/2addr v4, v6

    iget v2, v0, LSw0;->c:I

    int-to-long v6, v2

    const/16 v2, 0x10

    shl-long/2addr v6, v2

    or-long/2addr v4, v6

    iget v0, v0, LSw0;->d:I

    int-to-long v6, v0

    or-long/2addr v4, v6

    iget-wide v6, v3, Lnu2;->h:J

    invoke-static {v4, v5, v6, v7}, LR81;->w(JJ)Z

    move-result v0

    if-nez v0, :cond_1

    iput-wide v6, v3, Lnu2;->j:J

    iput-wide v4, v3, Lnu2;->k:J

    iget-object v0, v3, Lnu2;->b:LOl1;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, p1, Lut2;->a:Ltt2;

    invoke-virtual {v0}, Ltt2;->c()F

    move-result v0

    iget-object v2, v3, Lnu2;->c:LKl1;

    invoke-virtual {v2, v0}, LKl1;->i(F)V

    iget-object p1, p1, Lut2;->a:Ltt2;

    invoke-virtual {p1}, Ltt2;->a()F

    move-result v0

    iget-object v2, v3, Lnu2;->e:LKl1;

    invoke-virtual {v2, v0}, LKl1;->i(F)V

    invoke-virtual {p1}, Ltt2;->b()J

    move-result-wide v4

    iget-object p1, v3, Lnu2;->d:LMl1;

    invoke-virtual {p1, v4, v5}, LMl1;->i(J)V

    iget-object p1, p0, LWw0;->e:LLl1;

    invoke-virtual {p1}, LLl1;->h()I

    move-result v0

    const/4 v2, 0x1

    add-int/2addr v0, v2

    invoke-virtual {p1, v0}, LLl1;->i(I)V

    sget-object p1, LVW1;->c:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    sget-object v0, LVW1;->j:LJh0;

    iget-object v0, v0, LT31;->h:LP31;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LP31;->h()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v0, v2, :cond_0

    move v1, v2

    :cond_0
    monitor-exit p1

    if-eqz v1, :cond_1

    invoke-static {}, LVW1;->a()V

    return-object p2

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2

    :cond_1
    return-object p2
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 2

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/View;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v0

    :goto_1
    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1, p0}, Lpn2;->m(Landroid/view/View;LLd1;)V

    invoke-static {p1, p0}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 3

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/View;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/View;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v0

    :goto_1
    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1, v2}, Lpn2;->m(Landroid/view/View;LLd1;)V

    invoke-static {p1, v2}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    return-void
.end method

.method public final run()V
    .locals 1

    iget-boolean v0, p0, LWw0;->a:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput v0, p0, LWw0;->b:I

    iput-boolean v0, p0, LWw0;->a:Z

    iget-object v0, p0, LWw0;->c:LQt2;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, LWw0;->a(LQt2;)V

    const/4 v0, 0x0

    iput-object v0, p0, LWw0;->c:LQt2;

    :cond_0
    return-void
.end method
