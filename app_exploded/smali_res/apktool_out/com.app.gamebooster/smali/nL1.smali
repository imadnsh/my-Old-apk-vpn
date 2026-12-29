.class public LnL1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYc2;


# instance fields
.field public A:Landroidx/media3/common/Format;

.field public B:Landroidx/media3/common/Format;

.field public C:J

.field public D:Z

.field public E:Z

.field public F:J

.field public G:Z

.field public final a:LkL1;

.field public final b:LQu;

.field public final c:LH9;

.field public final d:LvX;

.field public final e:LrX;

.field public f:Ljava/lang/Object;

.field public g:Landroidx/media3/common/Format;

.field public h:LoX;

.field public i:I

.field public j:[J

.field public k:[J

.field public l:[I

.field public m:[I

.field public n:[J

.field public o:[LXc2;

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:J

.field public u:J

.field public v:J

.field public w:Z

.field public x:Z

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>(LQM;LvX;LrX;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LnL1;->d:LvX;

    iput-object p3, p0, LnL1;->e:LrX;

    new-instance p2, LkL1;

    invoke-direct {p2, p1}, LkL1;-><init>(LQM;)V

    iput-object p2, p0, LnL1;->a:LkL1;

    new-instance p1, LQu;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LnL1;->b:LQu;

    const/16 p1, 0x3e8

    iput p1, p0, LnL1;->i:I

    new-array p2, p1, [J

    iput-object p2, p0, LnL1;->j:[J

    new-array p2, p1, [J

    iput-object p2, p0, LnL1;->k:[J

    new-array p2, p1, [J

    iput-object p2, p0, LnL1;->n:[J

    new-array p2, p1, [I

    iput-object p2, p0, LnL1;->m:[I

    new-array p2, p1, [I

    iput-object p2, p0, LnL1;->l:[I

    new-array p1, p1, [LXc2;

    iput-object p1, p0, LnL1;->o:[LXc2;

    new-instance p1, LH9;

    new-instance p2, LmV0;

    const/16 p3, 0x1d

    invoke-direct {p2, p3}, LmV0;-><init>(I)V

    invoke-direct {p1, p2}, LH9;-><init>(LmV0;)V

    iput-object p1, p0, LnL1;->c:LH9;

    const-wide/high16 p1, -0x8000000000000000L

    iput-wide p1, p0, LnL1;->t:J

    iput-wide p1, p0, LnL1;->u:J

    iput-wide p1, p0, LnL1;->v:J

    const/4 p1, 0x1

    iput-boolean p1, p0, LnL1;->y:Z

    iput-boolean p1, p0, LnL1;->x:Z

    iput-boolean p1, p0, LnL1;->D:Z

    return-void
.end method


# virtual methods
.method public a(JIIILXc2;)V
    .locals 16

    move-object/from16 v1, p0

    move/from16 v0, p4

    iget-boolean v2, v1, LnL1;->z:Z

    if-eqz v2, :cond_0

    iget-object v2, v1, LnL1;->A:Landroidx/media3/common/Format;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/common/Format;

    invoke-virtual {v1, v2}, LnL1;->c(Landroidx/media3/common/Format;)V

    :cond_0
    and-int/lit8 v2, p3, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_1

    move v5, v4

    goto :goto_0

    :cond_1
    move v5, v3

    :goto_0
    iget-boolean v6, v1, LnL1;->x:Z

    if-eqz v6, :cond_3

    if-nez v5, :cond_2

    goto/16 :goto_6

    :cond_2
    iput-boolean v3, v1, LnL1;->x:Z

    :cond_3
    iget-wide v6, v1, LnL1;->F:J

    add-long v6, p1, v6

    iget-boolean v8, v1, LnL1;->D:Z

    if-eqz v8, :cond_6

    iget-wide v8, v1, LnL1;->t:J

    cmp-long v8, v6, v8

    if-gez v8, :cond_4

    goto/16 :goto_6

    :cond_4
    if-nez v2, :cond_6

    iget-boolean v2, v1, LnL1;->E:Z

    if-nez v2, :cond_5

    const-string v2, "SampleQueue"

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "Overriding unexpected non-sync sample for format: "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v9, v1, LnL1;->B:Landroidx/media3/common/Format;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v2, v8}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    iput-boolean v4, v1, LnL1;->E:Z

    :cond_5
    or-int/lit8 v2, p3, 0x1

    goto :goto_1

    :cond_6
    move/from16 v2, p3

    :goto_1
    iget-boolean v8, v1, LnL1;->G:Z

    const/4 v9, -0x1

    if-eqz v8, :cond_e

    if-eqz v5, :cond_d

    monitor-enter p0

    :try_start_0
    iget v5, v1, LnL1;->p:I

    if-nez v5, :cond_8

    iget-wide v10, v1, LnL1;->u:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    cmp-long v5, v6, v10

    if-lez v5, :cond_7

    move v5, v4

    goto :goto_2

    :cond_7
    move v5, v3

    :goto_2
    monitor-exit p0

    goto :goto_4

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_8
    :try_start_1
    monitor-enter p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-wide v10, v1, LnL1;->u:J

    iget v5, v1, LnL1;->s:I

    invoke-virtual {v1, v5}, LnL1;->k(I)J

    move-result-wide v12

    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    cmp-long v5, v10, v6

    if-ltz v5, :cond_9

    monitor-exit p0

    move v5, v3

    goto :goto_4

    :cond_9
    :try_start_4
    iget v5, v1, LnL1;->p:I

    add-int/lit8 v8, v5, -0x1

    invoke-virtual {v1, v8}, LnL1;->m(I)I

    move-result v8

    :cond_a
    :goto_3
    iget v10, v1, LnL1;->s:I

    if-le v5, v10, :cond_b

    iget-object v10, v1, LnL1;->n:[J

    aget-wide v11, v10, v8

    cmp-long v10, v11, v6

    if-ltz v10, :cond_b

    add-int/lit8 v5, v5, -0x1

    add-int/lit8 v8, v8, -0x1

    if-ne v8, v9, :cond_a

    iget v8, v1, LnL1;->i:I

    sub-int/2addr v8, v4

    goto :goto_3

    :cond_b
    iget v8, v1, LnL1;->q:I

    add-int/2addr v8, v5

    invoke-virtual {v1, v8}, LnL1;->h(I)J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit p0

    move v5, v4

    :goto_4
    if-nez v5, :cond_c

    goto :goto_6

    :cond_c
    iput-boolean v3, v1, LnL1;->G:Z

    goto :goto_7

    :catchall_1
    move-exception v0

    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    throw v0

    :goto_5
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    throw v0

    :cond_d
    :goto_6
    return-void

    :cond_e
    :goto_7
    iget-object v5, v1, LnL1;->a:LkL1;

    iget-wide v10, v5, LkL1;->g:J

    int-to-long v12, v0

    sub-long/2addr v10, v12

    move/from16 v5, p5

    int-to-long v12, v5

    sub-long/2addr v10, v12

    monitor-enter p0

    :try_start_7
    iget v5, v1, LnL1;->p:I

    if-lez v5, :cond_10

    sub-int/2addr v5, v4

    invoke-virtual {v1, v5}, LnL1;->m(I)I

    move-result v5

    iget-object v8, v1, LnL1;->k:[J

    aget-wide v12, v8, v5

    iget-object v8, v1, LnL1;->l:[I

    aget v5, v8, v5

    int-to-long v14, v5

    add-long/2addr v12, v14

    cmp-long v5, v12, v10

    if-gtz v5, :cond_f

    move v5, v4

    goto :goto_8

    :cond_f
    move v5, v3

    :goto_8
    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    goto :goto_9

    :catchall_2
    move-exception v0

    goto/16 :goto_f

    :cond_10
    :goto_9
    const/high16 v5, 0x20000000

    and-int/2addr v5, v2

    if-eqz v5, :cond_11

    move v5, v4

    goto :goto_a

    :cond_11
    move v5, v3

    :goto_a
    iput-boolean v5, v1, LnL1;->w:Z

    iget-wide v12, v1, LnL1;->v:J

    invoke-static {v12, v13, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v12

    iput-wide v12, v1, LnL1;->v:J

    iget v5, v1, LnL1;->p:I

    invoke-virtual {v1, v5}, LnL1;->m(I)I

    move-result v5

    iget-object v8, v1, LnL1;->n:[J

    aput-wide v6, v8, v5

    iget-object v6, v1, LnL1;->k:[J

    aput-wide v10, v6, v5

    iget-object v6, v1, LnL1;->l:[I

    aput v0, v6, v5

    iget-object v0, v1, LnL1;->m:[I

    aput v2, v0, v5

    iget-object v0, v1, LnL1;->o:[LXc2;

    aput-object p6, v0, v5

    iget-object v0, v1, LnL1;->j:[J

    iget-wide v6, v1, LnL1;->C:J

    aput-wide v6, v0, v5

    iget-object v0, v1, LnL1;->c:LH9;

    iget-object v0, v0, LH9;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    if-nez v0, :cond_12

    move v0, v4

    goto :goto_b

    :cond_12
    move v0, v3

    :goto_b
    if-nez v0, :cond_13

    iget-object v0, v1, LnL1;->c:LH9;

    iget-object v0, v0, LH9;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v2

    sub-int/2addr v2, v4

    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LlL1;

    iget-object v0, v0, LlL1;->a:Landroidx/media3/common/Format;

    iget-object v2, v1, LnL1;->B:Landroidx/media3/common/Format;

    invoke-virtual {v0, v2}, Landroidx/media3/common/Format;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    :cond_13
    iget-object v0, v1, LnL1;->B:Landroidx/media3/common/Format;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Format;

    iget-object v2, v1, LnL1;->d:LvX;

    if-eqz v2, :cond_14

    iget-object v5, v1, LnL1;->e:LrX;

    invoke-interface {v2, v5, v0}, LvX;->a(LrX;Landroidx/media3/common/Format;)LuX;

    move-result-object v2

    goto :goto_c

    :cond_14
    sget-object v2, LuX;->U8:LHT;

    :goto_c
    iget-object v5, v1, LnL1;->c:LH9;

    iget v6, v1, LnL1;->q:I

    iget v7, v1, LnL1;->p:I

    add-int/2addr v6, v7

    new-instance v7, LlL1;

    invoke-direct {v7, v0, v2}, LlL1;-><init>(Landroidx/media3/common/Format;LuX;)V

    iget-object v0, v5, LH9;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    iget v2, v5, LH9;->b:I

    if-ne v2, v9, :cond_16

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-nez v2, :cond_15

    move v2, v4

    goto :goto_d

    :cond_15
    move v2, v3

    :goto_d
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput v3, v5, LH9;->b:I

    :cond_16
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-lez v2, :cond_18

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v2

    sub-int/2addr v2, v4

    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v2

    if-lt v6, v2, :cond_17

    move v8, v4

    goto :goto_e

    :cond_17
    move v8, v3

    :goto_e
    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    if-ne v2, v6, :cond_18

    iget-object v2, v5, LH9;->d:Ljava/lang/Object;

    check-cast v2, LmV0;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v5

    sub-int/2addr v5, v4

    invoke-virtual {v0, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v2, v5}, LmV0;->accept(Ljava/lang/Object;)V

    :cond_18
    invoke-virtual {v0, v6, v7}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    :cond_19
    iget v0, v1, LnL1;->p:I

    add-int/2addr v0, v4

    iput v0, v1, LnL1;->p:I

    iget v2, v1, LnL1;->i:I

    if-ne v0, v2, :cond_1a

    add-int/lit16 v0, v2, 0x3e8

    new-array v4, v0, [J

    new-array v5, v0, [J

    new-array v6, v0, [J

    new-array v7, v0, [I

    new-array v8, v0, [I

    new-array v9, v0, [LXc2;

    iget v10, v1, LnL1;->r:I

    sub-int/2addr v2, v10

    iget-object v11, v1, LnL1;->k:[J

    invoke-static {v11, v10, v5, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v10, v1, LnL1;->n:[J

    iget v11, v1, LnL1;->r:I

    invoke-static {v10, v11, v6, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v10, v1, LnL1;->m:[I

    iget v11, v1, LnL1;->r:I

    invoke-static {v10, v11, v7, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v10, v1, LnL1;->l:[I

    iget v11, v1, LnL1;->r:I

    invoke-static {v10, v11, v8, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v10, v1, LnL1;->o:[LXc2;

    iget v11, v1, LnL1;->r:I

    invoke-static {v10, v11, v9, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v10, v1, LnL1;->j:[J

    iget v11, v1, LnL1;->r:I

    invoke-static {v10, v11, v4, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v10, v1, LnL1;->r:I

    iget-object v11, v1, LnL1;->k:[J

    invoke-static {v11, v3, v5, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v11, v1, LnL1;->n:[J

    invoke-static {v11, v3, v6, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v11, v1, LnL1;->m:[I

    invoke-static {v11, v3, v7, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v11, v1, LnL1;->l:[I

    invoke-static {v11, v3, v8, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v11, v1, LnL1;->o:[LXc2;

    invoke-static {v11, v3, v9, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v11, v1, LnL1;->j:[J

    invoke-static {v11, v3, v4, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v5, v1, LnL1;->k:[J

    iput-object v6, v1, LnL1;->n:[J

    iput-object v7, v1, LnL1;->m:[I

    iput-object v8, v1, LnL1;->l:[I

    iput-object v9, v1, LnL1;->o:[LXc2;

    iput-object v4, v1, LnL1;->j:[J

    iput v3, v1, LnL1;->r:I

    iput v0, v1, LnL1;->i:I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :cond_1a
    monitor-exit p0

    return-void

    :goto_f
    :try_start_8
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    throw v0
.end method

.method public final b(Landroidx/media3/common/util/ParsableByteArray;II)V
    .locals 8

    :cond_0
    :goto_0
    iget-object p3, p0, LnL1;->a:LkL1;

    if-lez p2, :cond_1

    invoke-virtual {p3, p2}, LkL1;->c(I)I

    move-result v0

    iget-object v1, p3, LkL1;->f:LjL1;

    iget-object v2, v1, LjL1;->c:Lx7;

    iget-object v3, v2, Lx7;->a:[B

    iget-wide v4, p3, LkL1;->g:J

    iget-wide v6, v1, LjL1;->a:J

    sub-long/2addr v4, v6

    long-to-int v1, v4

    iget v2, v2, Lx7;->b:I

    add-int/2addr v1, v2

    invoke-virtual {p1, v3, v1, v0}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    sub-int/2addr p2, v0

    iget-wide v1, p3, LkL1;->g:J

    int-to-long v3, v0

    add-long/2addr v1, v3

    iput-wide v1, p3, LkL1;->g:J

    iget-object v0, p3, LkL1;->f:LjL1;

    iget-wide v3, v0, LjL1;->b:J

    cmp-long v1, v1, v3

    if-nez v1, :cond_0

    iget-object v0, v0, LjL1;->d:LjL1;

    iput-object v0, p3, LkL1;->f:LjL1;

    goto :goto_0

    :cond_1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final c(Landroidx/media3/common/Format;)V
    .locals 4

    invoke-virtual {p0, p1}, LnL1;->j(Landroidx/media3/common/Format;)Landroidx/media3/common/Format;

    move-result-object v0

    const/4 v1, 0x0

    iput-boolean v1, p0, LnL1;->z:Z

    iput-object p1, p0, LnL1;->A:Landroidx/media3/common/Format;

    monitor-enter p0

    :try_start_0
    iput-boolean v1, p0, LnL1;->y:Z

    iget-object p1, p0, LnL1;->B:Landroidx/media3/common/Format;

    invoke-static {v0, p1}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    monitor-exit p0

    goto :goto_2

    :cond_0
    :try_start_1
    iget-object p1, p0, LnL1;->c:LH9;

    iget-object p1, p1, LH9;->c:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result p1

    const/4 v2, 0x1

    if-nez p1, :cond_1

    move p1, v2

    goto :goto_0

    :cond_1
    move p1, v1

    :goto_0
    if-nez p1, :cond_2

    iget-object p1, p0, LnL1;->c:LH9;

    iget-object p1, p1, LH9;->c:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v3

    sub-int/2addr v3, v2

    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlL1;

    iget-object p1, p1, LlL1;->a:Landroidx/media3/common/Format;

    invoke-virtual {p1, v0}, Landroidx/media3/common/Format;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LnL1;->c:LH9;

    iget-object p1, p1, LH9;->c:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v0

    sub-int/2addr v0, v2

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlL1;

    iget-object p1, p1, LlL1;->a:Landroidx/media3/common/Format;

    iput-object p1, p0, LnL1;->B:Landroidx/media3/common/Format;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    iput-object v0, p0, LnL1;->B:Landroidx/media3/common/Format;

    :goto_1
    iget-boolean p1, p0, LnL1;->D:Z

    iget-object v0, p0, LnL1;->B:Landroidx/media3/common/Format;

    iget-object v3, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    iget-object v0, v0, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    invoke-static {v3, v0}, Landroidx/media3/common/MimeTypes;->allSamplesAreSyncSamples(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    and-int/2addr p1, v0

    iput-boolean p1, p0, LnL1;->D:Z

    iput-boolean v1, p0, LnL1;->E:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    move v1, v2

    :goto_2
    iget-object p1, p0, LnL1;->f:Ljava/lang/Object;

    if-eqz p1, :cond_3

    if-eqz v1, :cond_3

    invoke-interface {p1}, LmL1;->q()V

    :cond_3
    return-void

    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final d(Landroidx/media3/common/DataReader;IZ)I
    .locals 8

    iget-object v0, p0, LnL1;->a:LkL1;

    invoke-virtual {v0, p2}, LkL1;->c(I)I

    move-result p2

    iget-object v1, v0, LkL1;->f:LjL1;

    iget-object v2, v1, LjL1;->c:Lx7;

    iget-object v3, v2, Lx7;->a:[B

    iget-wide v4, v0, LkL1;->g:J

    iget-wide v6, v1, LjL1;->a:J

    sub-long/2addr v4, v6

    long-to-int v1, v4

    iget v2, v2, Lx7;->b:I

    add-int/2addr v1, v2

    invoke-interface {p1, v3, v1, p2}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result p1

    const/4 p2, -0x1

    if-ne p1, p2, :cond_1

    if-eqz p3, :cond_0

    return p2

    :cond_0
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_1
    iget-wide p2, v0, LkL1;->g:J

    int-to-long v1, p1

    add-long/2addr p2, v1

    iput-wide p2, v0, LkL1;->g:J

    iget-object v1, v0, LkL1;->f:LjL1;

    iget-wide v2, v1, LjL1;->b:J

    cmp-long p2, p2, v2

    if-nez p2, :cond_2

    iget-object p2, v1, LjL1;->d:LjL1;

    iput-object p2, v0, LkL1;->f:LjL1;

    :cond_2
    return p1
.end method

.method public final e(I)J
    .locals 6

    iget-wide v0, p0, LnL1;->u:J

    invoke-virtual {p0, p1}, LnL1;->k(I)J

    move-result-wide v2

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    iput-wide v0, p0, LnL1;->u:J

    iget v0, p0, LnL1;->p:I

    sub-int/2addr v0, p1

    iput v0, p0, LnL1;->p:I

    iget v0, p0, LnL1;->q:I

    add-int/2addr v0, p1

    iput v0, p0, LnL1;->q:I

    iget v1, p0, LnL1;->r:I

    add-int/2addr v1, p1

    iput v1, p0, LnL1;->r:I

    iget v2, p0, LnL1;->i:I

    if-lt v1, v2, :cond_0

    sub-int/2addr v1, v2

    iput v1, p0, LnL1;->r:I

    :cond_0
    iget v1, p0, LnL1;->s:I

    sub-int/2addr v1, p1

    iput v1, p0, LnL1;->s:I

    const/4 p1, 0x0

    if-gez v1, :cond_1

    iput p1, p0, LnL1;->s:I

    :cond_1
    iget-object v1, p0, LnL1;->c:LH9;

    iget-object v2, v1, LH9;->c:Ljava/lang/Object;

    check-cast v2, Landroid/util/SparseArray;

    :goto_0
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    if-ge p1, v3, :cond_3

    add-int/lit8 v3, p1, 0x1

    invoke-virtual {v2, v3}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    if-lt v0, v4, :cond_3

    iget-object v4, v1, LH9;->d:Ljava/lang/Object;

    check-cast v4, LmV0;

    invoke-virtual {v2, p1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, LmV0;->accept(Ljava/lang/Object;)V

    invoke-virtual {v2, p1}, Landroid/util/SparseArray;->removeAt(I)V

    iget p1, v1, LH9;->b:I

    if-lez p1, :cond_2

    add-int/lit8 p1, p1, -0x1

    iput p1, v1, LH9;->b:I

    :cond_2
    move p1, v3

    goto :goto_0

    :cond_3
    iget p1, p0, LnL1;->p:I

    if-nez p1, :cond_5

    iget p1, p0, LnL1;->r:I

    if-nez p1, :cond_4

    iget p1, p0, LnL1;->i:I

    :cond_4
    add-int/lit8 p1, p1, -0x1

    iget-object v0, p0, LnL1;->k:[J

    aget-wide v1, v0, p1

    iget-object v0, p0, LnL1;->l:[I

    aget p1, v0, p1

    int-to-long v3, p1

    add-long/2addr v1, v3

    return-wide v1

    :cond_5
    iget-object p1, p0, LnL1;->k:[J

    iget v0, p0, LnL1;->r:I

    aget-wide v0, p1, v0

    return-wide v0
.end method

.method public final f(JZZ)V
    .locals 11

    iget-object v0, p0, LnL1;->a:LkL1;

    monitor-enter p0

    :try_start_0
    iget v1, p0, LnL1;->p:I

    const-wide/16 v2, -0x1

    if-eqz v1, :cond_0

    iget-object v4, p0, LnL1;->n:[J

    iget v6, p0, LnL1;->r:I

    aget-wide v7, v4, v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    cmp-long v4, p1, v7

    if-gez v4, :cond_1

    :cond_0
    move-object v5, p0

    goto :goto_2

    :cond_1
    if-eqz p4, :cond_2

    :try_start_1
    iget p4, p0, LnL1;->s:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eq p4, v1, :cond_2

    add-int/lit8 v1, p4, 0x1

    :cond_2
    move-object v5, p0

    move-wide v8, p1

    move v10, p3

    move v7, v1

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    move-object v5, p0

    goto :goto_4

    :goto_0
    :try_start_2
    invoke-virtual/range {v5 .. v10}, LnL1;->i(IIJZ)I

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    const/4 p2, -0x1

    if-ne p1, p2, :cond_3

    monitor-exit p0

    goto :goto_3

    :cond_3
    :try_start_3
    invoke-virtual {p0, p1}, LnL1;->e(I)J

    move-result-wide v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    monitor-exit p0

    goto :goto_3

    :catchall_1
    move-exception v0

    :goto_1
    move-object p1, v0

    goto :goto_4

    :catchall_2
    move-exception v0

    move-object v5, p0

    goto :goto_1

    :goto_2
    monitor-exit p0

    :goto_3
    invoke-virtual {v0, v2, v3}, LkL1;->b(J)V

    return-void

    :goto_4
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1
.end method

.method public final g()V
    .locals 3

    iget-object v0, p0, LnL1;->a:LkL1;

    monitor-enter p0

    :try_start_0
    iget v1, p0, LnL1;->p:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_0

    monitor-exit p0

    const-wide/16 v1, -0x1

    goto :goto_0

    :cond_0
    :try_start_1
    invoke-virtual {p0, v1}, LnL1;->e(I)J

    move-result-wide v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    :goto_0
    invoke-virtual {v0, v1, v2}, LkL1;->b(J)V

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final h(I)J
    .locals 8

    iget v0, p0, LnL1;->q:I

    iget v1, p0, LnL1;->p:I

    add-int/2addr v0, v1

    sub-int/2addr v0, p1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ltz v0, :cond_0

    iget v4, p0, LnL1;->s:I

    sub-int/2addr v1, v4

    if-gt v0, v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget v1, p0, LnL1;->p:I

    sub-int/2addr v1, v0

    iput v1, p0, LnL1;->p:I

    iget-wide v4, p0, LnL1;->u:J

    invoke-virtual {p0, v1}, LnL1;->k(I)J

    move-result-wide v6

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    iput-wide v4, p0, LnL1;->v:J

    if-nez v0, :cond_1

    iget-boolean v0, p0, LnL1;->w:Z

    if-eqz v0, :cond_1

    move v2, v3

    :cond_1
    iput-boolean v2, p0, LnL1;->w:Z

    iget-object v0, p0, LnL1;->c:LH9;

    iget-object v1, v0, LH9;->c:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v2

    sub-int/2addr v2, v3

    :goto_1
    if-ltz v2, :cond_2

    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    if-ge p1, v4, :cond_2

    iget-object v4, v0, LH9;->d:Ljava/lang/Object;

    check-cast v4, LmV0;

    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, LmV0;->accept(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->removeAt(I)V

    add-int/lit8 v2, v2, -0x1

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result p1

    if-lez p1, :cond_3

    iget p1, v0, LH9;->b:I

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    sub-int/2addr v1, v3

    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    move-result p1

    goto :goto_2

    :cond_3
    const/4 p1, -0x1

    :goto_2
    iput p1, v0, LH9;->b:I

    iget p1, p0, LnL1;->p:I

    if-eqz p1, :cond_4

    sub-int/2addr p1, v3

    invoke-virtual {p0, p1}, LnL1;->m(I)I

    move-result p1

    iget-object v0, p0, LnL1;->k:[J

    aget-wide v1, v0, p1

    iget-object v0, p0, LnL1;->l:[I

    aget p1, v0, p1

    int-to-long v3, p1

    add-long/2addr v1, v3

    return-wide v1

    :cond_4
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public final i(IIJZ)I
    .locals 6

    const/4 v0, -0x1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, p2, :cond_4

    iget-object v3, p0, LnL1;->n:[J

    aget-wide v4, v3, p1

    cmp-long v3, v4, p3

    if-gtz v3, :cond_4

    if-eqz p5, :cond_0

    iget-object v3, p0, LnL1;->m:[I

    aget v3, v3, p1

    and-int/lit8 v3, v3, 0x1

    if-eqz v3, :cond_2

    :cond_0
    cmp-long v0, v4, p3

    if-nez v0, :cond_1

    return v2

    :cond_1
    move v0, v2

    :cond_2
    add-int/lit8 p1, p1, 0x1

    iget v3, p0, LnL1;->i:I

    if-ne p1, v3, :cond_3

    move p1, v1

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    return v0
.end method

.method public j(Landroidx/media3/common/Format;)Landroidx/media3/common/Format;
    .locals 5

    iget-wide v0, p0, LnL1;->F:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    iget-wide v0, p1, Landroidx/media3/common/Format;->subsampleOffsetUs:J

    const-wide v2, 0x7fffffffffffffffL

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-wide v1, p1, Landroidx/media3/common/Format;->subsampleOffsetUs:J

    iget-wide v3, p0, LnL1;->F:J

    add-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/Format$Builder;->setSubsampleOffsetUs(J)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p1

    :cond_0
    return-object p1
.end method

.method public final k(I)J
    .locals 7

    const-wide/high16 v0, -0x8000000000000000L

    if-nez p1, :cond_0

    return-wide v0

    :cond_0
    add-int/lit8 v2, p1, -0x1

    invoke-virtual {p0, v2}, LnL1;->m(I)I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, p1, :cond_3

    iget-object v4, p0, LnL1;->n:[J

    aget-wide v5, v4, v2

    invoke-static {v0, v1, v5, v6}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    iget-object v4, p0, LnL1;->m:[I

    aget v4, v4, v2

    and-int/lit8 v4, v4, 0x1

    if-eqz v4, :cond_1

    return-wide v0

    :cond_1
    add-int/lit8 v2, v2, -0x1

    const/4 v4, -0x1

    if-ne v2, v4, :cond_2

    iget v2, p0, LnL1;->i:I

    add-int/lit8 v2, v2, -0x1

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    return-wide v0
.end method

.method public final l()I
    .locals 2

    iget v0, p0, LnL1;->q:I

    iget v1, p0, LnL1;->s:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final m(I)I
    .locals 1

    iget v0, p0, LnL1;->r:I

    add-int/2addr v0, p1

    iget p1, p0, LnL1;->i:I

    if-ge v0, p1, :cond_0

    return v0

    :cond_0
    sub-int/2addr v0, p1

    return v0
.end method

.method public final declared-synchronized n(JZ)I
    .locals 8

    monitor-enter p0

    :try_start_0
    iget v0, p0, LnL1;->s:I

    invoke-virtual {p0, v0}, LnL1;->m(I)I

    move-result v2

    iget v0, p0, LnL1;->s:I

    iget v1, p0, LnL1;->p:I

    const/4 v7, 0x0

    if-eq v0, v1, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    move v3, v7

    :goto_0
    if-eqz v3, :cond_1

    iget-object v3, p0, LnL1;->n:[J

    aget-wide v4, v3, v2

    cmp-long v3, p1, v4

    if-gez v3, :cond_2

    :cond_1
    move-object v1, p0

    goto :goto_2

    :cond_2
    iget-wide v3, p0, LnL1;->v:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    cmp-long v3, p1, v3

    if-lez v3, :cond_3

    if-eqz p3, :cond_3

    sub-int/2addr v1, v0

    monitor-exit p0

    return v1

    :cond_3
    sub-int v3, v1, v0

    const/4 v6, 0x1

    move-object v1, p0

    move-wide v4, p1

    :try_start_1
    invoke-virtual/range {v1 .. v6}, LnL1;->i(IIJZ)I

    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 p2, -0x1

    if-ne p1, p2, :cond_4

    monitor-exit p0

    return v7

    :cond_4
    monitor-exit p0

    return p1

    :catchall_0
    move-exception v0

    :goto_1
    move-object p1, v0

    goto :goto_3

    :catchall_1
    move-exception v0

    move-object v1, p0

    goto :goto_1

    :goto_2
    monitor-exit p0

    return v7

    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final declared-synchronized o()Landroidx/media3/common/Format;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LnL1;->y:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LnL1;->B:Landroidx/media3/common/Format;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final declared-synchronized p(Z)Z
    .locals 4

    monitor-enter p0

    :try_start_0
    iget v0, p0, LnL1;->s:I

    iget v1, p0, LnL1;->p:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    if-nez v0, :cond_3

    if-nez p1, :cond_1

    iget-boolean p1, p0, LnL1;->w:Z

    if-nez p1, :cond_1

    iget-object p1, p0, LnL1;->B:Landroidx/media3/common/Format;

    if-eqz p1, :cond_2

    iget-object v0, p0, LnL1;->g:Landroidx/media3/common/Format;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eq p1, v0, :cond_2

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    move v2, v3

    :cond_2
    monitor-exit p0

    return v2

    :cond_3
    :try_start_1
    iget-object p1, p0, LnL1;->c:LH9;

    invoke-virtual {p0}, LnL1;->l()I

    move-result v0

    invoke-virtual {p1, v0}, LH9;->i(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlL1;

    iget-object p1, p1, LlL1;->a:Landroidx/media3/common/Format;

    iget-object v0, p0, LnL1;->g:Landroidx/media3/common/Format;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eq p1, v0, :cond_4

    monitor-exit p0

    return v3

    :cond_4
    :try_start_2
    iget p1, p0, LnL1;->s:I

    invoke-virtual {p0, p1}, LnL1;->m(I)I

    move-result p1

    invoke-virtual {p0, p1}, LnL1;->q(I)Z

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return p1

    :goto_2
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method

.method public final q(I)Z
    .locals 2

    iget-object v0, p0, LnL1;->h:LoX;

    if-eqz v0, :cond_1

    invoke-interface {v0}, LoX;->getState()I

    move-result v0

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    iget-object v0, p0, LnL1;->m:[I

    aget p1, v0, p1

    const/high16 v0, 0x40000000    # 2.0f

    and-int/2addr p1, v0

    if-nez p1, :cond_0

    iget-object p1, p0, LnL1;->h:LoX;

    invoke-interface {p1}, LoX;->b()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final r(Landroidx/media3/common/Format;Lgz2;)V
    .locals 5

    iget-object v0, p0, LnL1;->g:Landroidx/media3/common/Format;

    if-nez v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    iget-object v0, v0, Landroidx/media3/common/Format;->drmInitData:Landroidx/media3/common/DrmInitData;

    :goto_1
    iput-object p1, p0, LnL1;->g:Landroidx/media3/common/Format;

    iget-object v2, p1, Landroidx/media3/common/Format;->drmInitData:Landroidx/media3/common/DrmInitData;

    iget-object v3, p0, LnL1;->d:LvX;

    if-eqz v3, :cond_2

    invoke-interface {v3, p1}, LvX;->d(Landroidx/media3/common/Format;)I

    move-result v4

    invoke-virtual {p1, v4}, Landroidx/media3/common/Format;->copyWithCryptoType(I)Landroidx/media3/common/Format;

    move-result-object v4

    goto :goto_2

    :cond_2
    move-object v4, p1

    :goto_2
    iput-object v4, p2, Lgz2;->c:Ljava/lang/Object;

    iget-object v4, p0, LnL1;->h:LoX;

    iput-object v4, p2, Lgz2;->b:Ljava/lang/Object;

    if-nez v3, :cond_3

    goto :goto_3

    :cond_3
    if-nez v1, :cond_4

    invoke-static {v0, v2}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_3

    :cond_4
    iget-object v0, p0, LnL1;->h:LoX;

    iget-object v1, p0, LnL1;->e:LrX;

    invoke-interface {v3, v1, p1}, LvX;->c(LrX;Landroidx/media3/common/Format;)LoX;

    move-result-object p1

    iput-object p1, p0, LnL1;->h:LoX;

    iput-object p1, p2, Lgz2;->b:Ljava/lang/Object;

    if-eqz v0, :cond_5

    invoke-interface {v0, v1}, LoX;->d(LrX;)V

    :cond_5
    :goto_3
    return-void
.end method

.method public final declared-synchronized s()J
    .locals 3

    monitor-enter p0

    :try_start_0
    iget v0, p0, LnL1;->s:I

    invoke-virtual {p0, v0}, LnL1;->m(I)I

    move-result v0

    iget v1, p0, LnL1;->s:I

    iget v2, p0, LnL1;->p:I

    if-eq v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    iget-object v1, p0, LnL1;->j:[J

    aget-wide v0, v1, v0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    iget-wide v0, p0, LnL1;->C:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit p0

    return-wide v0

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final t(Lgz2;LJM;IZ)I
    .locals 10

    and-int/lit8 v0, p3, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iget-object v3, p0, LnL1;->b:LQu;

    monitor-enter p0

    :try_start_0
    iput-boolean v1, p2, LJM;->f:Z

    iget v4, p0, LnL1;->s:I

    iget v5, p0, LnL1;->p:I

    if-eq v4, v5, :cond_1

    move v4, v2

    goto :goto_1

    :cond_1
    move v4, v1

    :goto_1
    const/4 v5, -0x4

    const/4 v6, 0x4

    const/4 v7, -0x3

    const/4 v8, -0x5

    if-nez v4, :cond_6

    if-nez p4, :cond_5

    iget-boolean p4, p0, LnL1;->w:Z

    if-eqz p4, :cond_2

    goto :goto_4

    :cond_2
    iget-object p4, p0, LnL1;->B:Landroidx/media3/common/Format;

    if-eqz p4, :cond_4

    if-nez v0, :cond_3

    iget-object v0, p0, LnL1;->g:Landroidx/media3/common/Format;

    if-eq p4, v0, :cond_4

    goto :goto_2

    :catchall_0
    move-exception p1

    goto/16 :goto_9

    :cond_3
    :goto_2
    invoke-static {p4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Landroidx/media3/common/Format;

    invoke-virtual {p0, p4, p1}, LnL1;->r(Landroidx/media3/common/Format;Lgz2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    :goto_3
    move v7, v8

    goto :goto_7

    :cond_4
    monitor-exit p0

    goto :goto_7

    :cond_5
    :goto_4
    :try_start_1
    iput v6, p2, LWi;->b:I

    const-wide/high16 v3, -0x8000000000000000L

    iput-wide v3, p2, LJM;->g:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    :goto_5
    move v7, v5

    goto :goto_7

    :cond_6
    :try_start_2
    iget-object v4, p0, LnL1;->c:LH9;

    invoke-virtual {p0}, LnL1;->l()I

    move-result v9

    invoke-virtual {v4, v9}, LH9;->i(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LlL1;

    iget-object v4, v4, LlL1;->a:Landroidx/media3/common/Format;

    if-nez v0, :cond_b

    iget-object v0, p0, LnL1;->g:Landroidx/media3/common/Format;

    if-eq v4, v0, :cond_7

    goto :goto_6

    :cond_7
    iget p1, p0, LnL1;->s:I

    invoke-virtual {p0, p1}, LnL1;->m(I)I

    move-result p1

    invoke-virtual {p0, p1}, LnL1;->q(I)Z

    move-result v0

    if-nez v0, :cond_8

    iput-boolean v2, p2, LJM;->f:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    goto :goto_7

    :cond_8
    :try_start_3
    iget-object v0, p0, LnL1;->m:[I

    aget v0, v0, p1

    iput v0, p2, LWi;->b:I

    iget v0, p0, LnL1;->s:I

    iget v4, p0, LnL1;->p:I

    sub-int/2addr v4, v2

    if-ne v0, v4, :cond_a

    if-nez p4, :cond_9

    iget-boolean p4, p0, LnL1;->w:Z

    if-eqz p4, :cond_a

    :cond_9
    const/high16 p4, 0x20000000

    invoke-virtual {p2, p4}, LWi;->e(I)V

    :cond_a
    iget-object p4, p0, LnL1;->n:[J

    aget-wide v7, p4, p1

    iput-wide v7, p2, LJM;->g:J

    iget-object p4, p0, LnL1;->l:[I

    aget p4, p4, p1

    iput p4, v3, LQu;->b:I

    iget-object p4, p0, LnL1;->k:[J

    aget-wide v7, p4, p1

    iput-wide v7, v3, LQu;->a:J

    iget-object p4, p0, LnL1;->o:[LXc2;

    aget-object p1, p4, p1

    iput-object p1, v3, LQu;->c:Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    goto :goto_5

    :cond_b
    :goto_6
    :try_start_4
    invoke-virtual {p0, v4, p1}, LnL1;->r(Landroidx/media3/common/Format;Lgz2;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit p0

    goto :goto_3

    :goto_7
    if-ne v7, v5, :cond_f

    invoke-virtual {p2, v6}, LWi;->i(I)Z

    move-result p1

    if-nez p1, :cond_f

    and-int/lit8 p1, p3, 0x1

    if-eqz p1, :cond_c

    move v1, v2

    :cond_c
    and-int/lit8 p1, p3, 0x4

    if-nez p1, :cond_e

    if-eqz v1, :cond_d

    iget-object p1, p0, LnL1;->a:LkL1;

    iget-object p3, p0, LnL1;->b:LQu;

    iget-object p4, p1, LkL1;->e:LjL1;

    iget-object p1, p1, LkL1;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-static {p4, p2, p3, p1}, LkL1;->f(LjL1;LJM;LQu;Landroidx/media3/common/util/ParsableByteArray;)LjL1;

    goto :goto_8

    :cond_d
    iget-object p1, p0, LnL1;->a:LkL1;

    iget-object p3, p0, LnL1;->b:LQu;

    iget-object p4, p1, LkL1;->e:LjL1;

    iget-object v0, p1, LkL1;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-static {p4, p2, p3, v0}, LkL1;->f(LjL1;LJM;LQu;Landroidx/media3/common/util/ParsableByteArray;)LjL1;

    move-result-object p2

    iput-object p2, p1, LkL1;->e:LjL1;

    :cond_e
    :goto_8
    if-nez v1, :cond_f

    iget p1, p0, LnL1;->s:I

    add-int/2addr p1, v2

    iput p1, p0, LnL1;->s:I

    :cond_f
    return v7

    :goto_9
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public final u(Z)V
    .locals 8

    iget-object v0, p0, LnL1;->a:LkL1;

    iget-object v1, v0, LkL1;->d:LjL1;

    invoke-virtual {v0, v1}, LkL1;->a(LjL1;)V

    iget-object v1, v0, LkL1;->d:LjL1;

    iget v2, v0, LkL1;->b:I

    iget-object v3, v1, LjL1;->c:Lx7;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-nez v3, :cond_0

    move v3, v5

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    const-wide/16 v6, 0x0

    iput-wide v6, v1, LjL1;->a:J

    int-to-long v2, v2

    iput-wide v2, v1, LjL1;->b:J

    iget-object v1, v0, LkL1;->d:LjL1;

    iput-object v1, v0, LkL1;->e:LjL1;

    iput-object v1, v0, LkL1;->f:LjL1;

    iput-wide v6, v0, LkL1;->g:J

    iget-object v0, v0, LkL1;->a:LQM;

    invoke-virtual {v0}, LQM;->b()V

    iput v4, p0, LnL1;->p:I

    iput v4, p0, LnL1;->q:I

    iput v4, p0, LnL1;->r:I

    iput v4, p0, LnL1;->s:I

    iput-boolean v5, p0, LnL1;->x:Z

    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, p0, LnL1;->t:J

    iput-wide v0, p0, LnL1;->u:J

    iput-wide v0, p0, LnL1;->v:J

    iput-boolean v4, p0, LnL1;->w:Z

    iget-object v0, p0, LnL1;->c:LH9;

    iget-object v1, v0, LH9;->c:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    :goto_1
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-ge v4, v2, :cond_1

    iget-object v2, v0, LH9;->d:Ljava/lang/Object;

    check-cast v2, LmV0;

    invoke-virtual {v1, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, LmV0;->accept(Ljava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_1
    const/4 v2, -0x1

    iput v2, v0, LH9;->b:I

    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    if-eqz p1, :cond_2

    const/4 p1, 0x0

    iput-object p1, p0, LnL1;->A:Landroidx/media3/common/Format;

    iput-object p1, p0, LnL1;->B:Landroidx/media3/common/Format;

    iput-boolean v5, p0, LnL1;->y:Z

    iput-boolean v5, p0, LnL1;->D:Z

    :cond_2
    return-void
.end method

.method public final declared-synchronized v(I)Z
    .locals 4

    monitor-enter p0

    :try_start_0
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    :try_start_1
    iput v0, p0, LnL1;->s:I

    iget-object v1, p0, LnL1;->a:LkL1;

    iget-object v2, v1, LkL1;->d:LjL1;

    iput-object v2, v1, LkL1;->e:LjL1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit p0

    iget v1, p0, LnL1;->q:I

    if-lt p1, v1, :cond_1

    iget v2, p0, LnL1;->p:I

    add-int/2addr v2, v1

    if-le p1, v2, :cond_0

    goto :goto_0

    :cond_0
    const-wide/high16 v2, -0x8000000000000000L

    iput-wide v2, p0, LnL1;->t:J

    sub-int/2addr p1, v1

    iput p1, p0, LnL1;->s:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit p0

    return v0

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw p1

    :goto_1
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public final declared-synchronized w(JZ)Z
    .locals 11

    monitor-enter p0

    :try_start_0
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    const/4 v0, 0x0

    :try_start_1
    iput v0, p0, LnL1;->s:I

    iget-object v1, p0, LnL1;->a:LkL1;

    iget-object v2, v1, LkL1;->d:LjL1;

    iput-object v2, v1, LkL1;->e:LjL1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :try_start_2
    monitor-exit p0

    invoke-virtual {p0, v0}, LnL1;->m(I)I

    move-result v4

    iget v1, p0, LnL1;->s:I

    iget v2, p0, LnL1;->p:I

    const/4 v9, 0x1

    if-eq v1, v2, :cond_0

    move v3, v9

    goto :goto_0

    :cond_0
    move v3, v0

    :goto_0
    if-eqz v3, :cond_1

    iget-object v3, p0, LnL1;->n:[J

    aget-wide v5, v3, v4

    cmp-long v3, p1, v5

    if-ltz v3, :cond_1

    iget-wide v5, p0, LnL1;->v:J

    cmp-long v3, p1, v5

    if-lez v3, :cond_2

    if-nez p3, :cond_2

    :cond_1
    move-object v3, p0

    goto :goto_5

    :cond_2
    iget-boolean v3, p0, LnL1;->D:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    const/4 v10, -0x1

    if-eqz v3, :cond_7

    sub-int/2addr v2, v1

    move v1, v0

    :goto_1
    if-ge v1, v2, :cond_5

    :try_start_3
    iget-object v3, p0, LnL1;->n:[J

    aget-wide v5, v3, v4

    cmp-long v3, v5, p1

    if-ltz v3, :cond_3

    move v2, v1

    goto :goto_2

    :cond_3
    add-int/lit8 v4, v4, 0x1

    iget v3, p0, LnL1;->i:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-ne v4, v3, :cond_4

    move v4, v0

    :cond_4
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object p1, v0

    move-object v3, p0

    goto :goto_7

    :cond_5
    if-eqz p3, :cond_6

    goto :goto_2

    :cond_6
    move v2, v10

    :goto_2
    move-object v3, p0

    move-wide v6, p1

    goto :goto_3

    :cond_7
    sub-int v5, v2, v1

    const/4 v8, 0x1

    move-object v3, p0

    move-wide v6, p1

    :try_start_4
    invoke-virtual/range {v3 .. v8}, LnL1;->i(IIJZ)I

    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_3
    if-ne v2, v10, :cond_8

    monitor-exit p0

    return v0

    :cond_8
    :try_start_5
    iput-wide v6, v3, LnL1;->t:J

    iget p1, v3, LnL1;->s:I

    add-int/2addr p1, v2

    iput p1, v3, LnL1;->s:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    monitor-exit p0

    return v9

    :catchall_1
    move-exception v0

    :goto_4
    move-object p1, v0

    goto :goto_7

    :catchall_2
    move-exception v0

    move-object v3, p0

    goto :goto_4

    :goto_5
    monitor-exit p0

    return v0

    :catchall_3
    move-exception v0

    move-object v3, p0

    :goto_6
    move-object p1, v0

    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    :try_start_7
    throw p1

    :catchall_4
    move-exception v0

    goto :goto_6

    :goto_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    throw p1
.end method

.method public final declared-synchronized x(I)V
    .locals 2

    monitor-enter p0

    if-ltz p1, :cond_0

    :try_start_0
    iget v0, p0, LnL1;->s:I

    add-int/2addr v0, p1

    iget v1, p0, LnL1;->p:I

    if-gt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget v0, p0, LnL1;->s:I

    add-int/2addr v0, p1

    iput v0, p0, LnL1;->s:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
