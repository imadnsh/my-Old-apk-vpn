.class public final LnY0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:[LoL1;

.field public d:Z

.field public e:Z

.field public f:LoY0;

.field public g:Z

.field public final h:[Z

.field public final i:[LUG1;

.field public final j:Lfd2;

.field public final k:LGY0;

.field public l:LnY0;

.field public m:LVc2;

.field public n:Lgd2;

.field public o:J


# direct methods
.method public constructor <init>([LUG1;JLfd2;LQM;LGY0;LoY0;Lgd2;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LnY0;->i:[LUG1;

    iput-wide p2, p0, LnY0;->o:J

    iput-object p4, p0, LnY0;->j:Lfd2;

    iput-object p6, p0, LnY0;->k:LGY0;

    iget-object p2, p7, LoY0;->a:LrY0;

    iget-object p3, p2, LrY0;->a:Ljava/lang/Object;

    iput-object p3, p0, LnY0;->b:Ljava/lang/Object;

    iput-object p7, p0, LnY0;->f:LoY0;

    sget-object p3, LVc2;->d:LVc2;

    iput-object p3, p0, LnY0;->m:LVc2;

    iput-object p8, p0, LnY0;->n:Lgd2;

    array-length p3, p1

    new-array p3, p3, [LoL1;

    iput-object p3, p0, LnY0;->c:[LoL1;

    array-length p1, p1

    new-array p1, p1, [Z

    iput-object p1, p0, LnY0;->h:[Z

    iget-wide p3, p7, LoY0;->b:J

    iget-wide v5, p7, LoY0;->d:J

    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p2, LrY0;->a:Ljava/lang/Object;

    sget p7, Lp0;->c:I

    check-cast p1, Landroid/util/Pair;

    iget-object p7, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    invoke-virtual {p2, p1}, LrY0;->a(Ljava/lang/Object;)LrY0;

    move-result-object p1

    iget-object p2, p6, LGY0;->d:Ljava/util/HashMap;

    invoke-virtual {p2, p7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LEY0;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LEY0;

    iget-object p7, p6, LGY0;->g:Ljava/util/HashSet;

    invoke-virtual {p7, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object p7, p6, LGY0;->f:Ljava/util/HashMap;

    invoke-virtual {p7, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p7

    check-cast p7, LDY0;

    if-eqz p7, :cond_0

    iget-object p8, p7, LDY0;->a:LtY0;

    iget-object p7, p7, LDY0;->b:LzY0;

    check-cast p8, LAm;

    invoke-virtual {p8, p7}, LAm;->m(LsY0;)V

    :cond_0
    iget-object p7, p2, LEY0;->c:Ljava/util/ArrayList;

    invoke-virtual {p7, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p7, p2, LEY0;->a:LnW0;

    invoke-virtual {p7, p1, p5, p3, p4}, LnW0;->E(LrY0;LQM;J)LkW0;

    move-result-object v1

    iget-object p1, p6, LGY0;->c:Ljava/util/IdentityHashMap;

    invoke-virtual {p1, v1, p2}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p6}, LGY0;->c()V

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, v5, p1

    if-eqz p1, :cond_1

    new-instance v0, Luy;

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    invoke-direct/range {v0 .. v6}, Luy;-><init>(LmY0;ZJJ)V

    move-object v1, v0

    :cond_1
    iput-object v1, p0, LnY0;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Lgd2;JZ[Z)J
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    iget v4, v1, Lgd2;->a:I

    const/4 v5, 0x1

    if-ge v3, v4, :cond_1

    if-nez p4, :cond_0

    iget-object v4, v0, LnY0;->n:Lgd2;

    invoke-virtual {v1, v4, v3}, Lgd2;->a(Lgd2;I)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    move v5, v2

    :goto_1
    iget-object v4, v0, LnY0;->h:[Z

    aput-boolean v5, v4, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    move v3, v2

    :goto_2
    iget-object v4, v0, LnY0;->i:[LUG1;

    array-length v6, v4

    const/4 v7, -0x2

    iget-object v8, v0, LnY0;->c:[LoL1;

    if-ge v3, v6, :cond_3

    aget-object v4, v4, v3

    check-cast v4, LIm;

    iget v4, v4, LIm;->b:I

    if-ne v4, v7, :cond_2

    const/4 v4, 0x0

    aput-object v4, v8, v3

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, LnY0;->b()V

    iput-object v1, v0, LnY0;->n:Lgd2;

    invoke-virtual {v0}, LnY0;->c()V

    iget-object v10, v1, Lgd2;->c:[Ld40;

    iget-object v11, v0, LnY0;->h:[Z

    iget-object v12, v0, LnY0;->c:[LoL1;

    iget-object v9, v0, LnY0;->a:Ljava/lang/Object;

    move-wide/from16 v14, p2

    move-object/from16 v13, p5

    invoke-interface/range {v9 .. v15}, LmY0;->b([Ld40;[Z[LoL1;[ZJ)J

    move-result-wide v9

    move v3, v2

    :goto_3
    array-length v6, v4

    if-ge v3, v6, :cond_5

    aget-object v6, v4, v3

    check-cast v6, LIm;

    iget v6, v6, LIm;->b:I

    if-ne v6, v7, :cond_4

    iget-object v6, v0, LnY0;->n:Lgd2;

    invoke-virtual {v6, v3}, Lgd2;->b(I)Z

    move-result v6

    if-eqz v6, :cond_4

    new-instance v6, Lv00;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    aput-object v6, v8, v3

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_5
    iput-boolean v2, v0, LnY0;->e:Z

    move v3, v2

    :goto_4
    array-length v6, v8

    if-ge v3, v6, :cond_9

    aget-object v6, v8, v3

    if-eqz v6, :cond_6

    invoke-virtual {v1, v3}, Lgd2;->b(I)Z

    move-result v6

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    aget-object v6, v4, v3

    check-cast v6, LIm;

    iget v6, v6, LIm;->b:I

    if-eq v6, v7, :cond_8

    iput-boolean v5, v0, LnY0;->e:Z

    goto :goto_6

    :cond_6
    iget-object v6, v1, Lgd2;->c:[Ld40;

    aget-object v6, v6, v3

    if-nez v6, :cond_7

    move v6, v5

    goto :goto_5

    :cond_7
    move v6, v2

    :goto_5
    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    :cond_8
    :goto_6
    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_9
    return-wide v9
.end method

.method public final b()V
    .locals 3

    iget-object v0, p0, LnY0;->l:LnY0;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, LnY0;->n:Lgd2;

    iget v2, v1, Lgd2;->a:I

    if-ge v0, v2, :cond_1

    invoke-virtual {v1, v0}, Lgd2;->b(I)Z

    move-result v1

    iget-object v2, p0, LnY0;->n:Lgd2;

    iget-object v2, v2, Lgd2;->c:[Ld40;

    aget-object v2, v2, v0

    if-eqz v1, :cond_0

    if-eqz v2, :cond_0

    invoke-interface {v2}, Ld40;->disable()V

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final c()V
    .locals 3

    iget-object v0, p0, LnY0;->l:LnY0;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, LnY0;->n:Lgd2;

    iget v2, v1, Lgd2;->a:I

    if-ge v0, v2, :cond_1

    invoke-virtual {v1, v0}, Lgd2;->b(I)Z

    move-result v1

    iget-object v2, p0, LnY0;->n:Lgd2;

    iget-object v2, v2, Lgd2;->c:[Ld40;

    aget-object v2, v2, v0

    if-eqz v1, :cond_0

    if-eqz v2, :cond_0

    invoke-interface {v2}, Ld40;->enable()V

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final d()J
    .locals 5

    iget-boolean v0, p0, LnY0;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LnY0;->f:LoY0;

    iget-wide v0, v0, LoY0;->b:J

    return-wide v0

    :cond_0
    iget-boolean v0, p0, LnY0;->e:Z

    const-wide/high16 v1, -0x8000000000000000L

    if-eqz v0, :cond_1

    iget-object v0, p0, LnY0;->a:Ljava/lang/Object;

    invoke-interface {v0}, LtQ1;->p()J

    move-result-wide v3

    goto :goto_0

    :cond_1
    move-wide v3, v1

    :goto_0
    cmp-long v0, v3, v1

    if-nez v0, :cond_2

    iget-object v0, p0, LnY0;->f:LoY0;

    iget-wide v0, v0, LoY0;->e:J

    return-wide v0

    :cond_2
    return-wide v3
.end method

.method public final e()J
    .locals 4

    iget-object v0, p0, LnY0;->f:LoY0;

    iget-wide v0, v0, LoY0;->b:J

    iget-wide v2, p0, LnY0;->o:J

    add-long/2addr v0, v2

    return-wide v0
.end method

.method public final f()Z
    .locals 4

    iget-boolean v0, p0, LnY0;->d:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, LnY0;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LnY0;->a:Ljava/lang/Object;

    invoke-interface {v0}, LtQ1;->p()J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final g()V
    .locals 3

    invoke-virtual {p0}, LnY0;->b()V

    iget-object v0, p0, LnY0;->a:Ljava/lang/Object;

    :try_start_0
    instance-of v1, v0, Luy;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v2, p0, LnY0;->k:LGY0;

    if-eqz v1, :cond_0

    :try_start_1
    check-cast v0, Luy;

    iget-object v0, v0, Luy;->a:LmY0;

    invoke-virtual {v2, v0}, LGY0;->f(LmY0;)V

    return-void

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_0
    invoke-virtual {v2, v0}, LGY0;->f(LmY0;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :goto_0
    const-string v1, "MediaPeriodHolder"

    const-string v2, "Period release failed."

    invoke-static {v1, v2, v0}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final h(FLandroidx/media3/common/Timeline;)Lgd2;
    .locals 40

    move-object/from16 v1, p0

    iget-object v0, v1, LnY0;->j:Lfd2;

    iget-object v2, v1, LnY0;->i:[LUG1;

    iget-object v3, v1, LnY0;->m:LVc2;

    iget-object v4, v1, LnY0;->f:LoY0;

    iget-object v4, v4, LoY0;->a:LrY0;

    check-cast v0, LdW0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    array-length v4, v2

    const/4 v5, 0x1

    add-int/2addr v4, v5

    new-array v4, v4, [I

    array-length v6, v2

    add-int/2addr v6, v5

    new-array v7, v6, [[Landroidx/media3/common/TrackGroup;

    array-length v8, v2

    add-int/2addr v8, v5

    new-array v13, v8, [[[I

    const/4 v9, 0x0

    :goto_0
    if-ge v9, v6, :cond_0

    iget v10, v3, LVc2;->a:I

    new-array v11, v10, [Landroidx/media3/common/TrackGroup;

    aput-object v11, v7, v9

    new-array v10, v10, [[I

    aput-object v10, v13, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_0

    :cond_0
    array-length v6, v2

    new-array v12, v6, [I

    const/4 v9, 0x0

    :goto_1
    if-ge v9, v6, :cond_1

    aget-object v10, v2, v9

    invoke-interface {v10}, LUG1;->i()I

    move-result v10

    aput v10, v12, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_1
    const/4 v6, 0x0

    :goto_2
    iget v9, v3, LVc2;->a:I

    if-ge v6, v9, :cond_a

    invoke-virtual {v3, v6}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v9

    iget v10, v9, Landroidx/media3/common/TrackGroup;->type:I

    const/4 v11, 0x5

    if-ne v10, v11, :cond_2

    move v10, v5

    goto :goto_3

    :cond_2
    const/4 v10, 0x0

    :goto_3
    array-length v11, v2

    move/from16 v16, v5

    const/16 p2, 0x0

    const/4 v8, 0x0

    const/4 v14, 0x0

    const/16 v17, 0x7

    :goto_4
    array-length v15, v2

    if-ge v14, v15, :cond_7

    aget-object v15, v2, v14

    move-object/from16 v19, v0

    move-object/from16 v20, v3

    move/from16 v18, v5

    move/from16 v0, p2

    move v5, v0

    :goto_5
    iget v3, v9, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v5, v3, :cond_3

    invoke-virtual {v9, v5}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v3

    invoke-interface {v15, v3}, LUG1;->e(Landroidx/media3/common/Format;)I

    move-result v3

    and-int/lit8 v3, v3, 0x7

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v0

    add-int/lit8 v5, v5, 0x1

    goto :goto_5

    :cond_3
    aget v3, v4, v14

    if-nez v3, :cond_4

    move/from16 v3, v18

    goto :goto_6

    :cond_4
    move/from16 v3, p2

    :goto_6
    if-gt v0, v8, :cond_5

    if-ne v0, v8, :cond_6

    if-eqz v10, :cond_6

    if-nez v16, :cond_6

    if-eqz v3, :cond_6

    :cond_5
    move v8, v0

    move/from16 v16, v3

    move v11, v14

    :cond_6
    add-int/lit8 v14, v14, 0x1

    move/from16 v5, v18

    move-object/from16 v0, v19

    move-object/from16 v3, v20

    goto :goto_4

    :cond_7
    move-object/from16 v19, v0

    move-object/from16 v20, v3

    move/from16 v18, v5

    array-length v0, v2

    if-ne v11, v0, :cond_8

    iget v0, v9, Landroidx/media3/common/TrackGroup;->length:I

    new-array v0, v0, [I

    goto :goto_8

    :cond_8
    aget-object v0, v2, v11

    iget v3, v9, Landroidx/media3/common/TrackGroup;->length:I

    new-array v3, v3, [I

    move/from16 v5, p2

    :goto_7
    iget v8, v9, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v5, v8, :cond_9

    invoke-virtual {v9, v5}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v8

    invoke-interface {v0, v8}, LUG1;->e(Landroidx/media3/common/Format;)I

    move-result v8

    aput v8, v3, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_7

    :cond_9
    move-object v0, v3

    :goto_8
    aget v3, v4, v11

    aget-object v5, v7, v11

    aput-object v9, v5, v3

    aget-object v5, v13, v11

    aput-object v0, v5, v3

    add-int/lit8 v3, v3, 0x1

    aput v3, v4, v11

    add-int/lit8 v6, v6, 0x1

    move/from16 v5, v18

    move-object/from16 v0, v19

    move-object/from16 v3, v20

    goto/16 :goto_2

    :cond_a
    move-object/from16 v19, v0

    move/from16 v18, v5

    const/16 p2, 0x0

    const/16 v17, 0x7

    array-length v0, v2

    new-array v11, v0, [LVc2;

    array-length v0, v2

    new-array v0, v0, [Ljava/lang/String;

    array-length v3, v2

    new-array v10, v3, [I

    move/from16 v3, p2

    :goto_9
    array-length v5, v2

    if-ge v3, v5, :cond_b

    aget v5, v4, v3

    new-instance v6, LVc2;

    aget-object v8, v7, v3

    invoke-static {v8, v5}, Landroidx/media3/common/util/Util;->nullSafeArrayCopy([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [Landroidx/media3/common/TrackGroup;

    invoke-direct {v6, v8}, LVc2;-><init>([Landroidx/media3/common/TrackGroup;)V

    aput-object v6, v11, v3

    aget-object v6, v13, v3

    invoke-static {v6, v5}, Landroidx/media3/common/util/Util;->nullSafeArrayCopy([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [[I

    aput-object v5, v13, v3

    aget-object v5, v2, v3

    invoke-interface {v5}, LUG1;->getName()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v0, v3

    aget-object v5, v2, v3

    check-cast v5, LIm;

    iget v5, v5, LIm;->b:I

    aput v5, v10, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_b
    array-length v0, v2

    aget v0, v4, v0

    new-instance v14, LVc2;

    array-length v2, v2

    aget-object v2, v7, v2

    invoke-static {v2, v0}, Landroidx/media3/common/util/Util;->nullSafeArrayCopy([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroidx/media3/common/TrackGroup;

    invoke-direct {v14, v0}, LVc2;-><init>([Landroidx/media3/common/TrackGroup;)V

    new-instance v9, LcW0;

    invoke-direct/range {v9 .. v14}, LcW0;-><init>([I[LVc2;[I[[[ILVc2;)V

    move-object/from16 v0, v19

    check-cast v0, LoQ;

    iget-object v2, v0, LoQ;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, v0, LoQ;->g:LhQ;

    iget-boolean v4, v3, LhQ;->e:Z

    if-eqz v4, :cond_d

    sget v4, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v5, 0x20

    if-lt v4, v5, :cond_d

    iget-object v4, v0, LoQ;->h:LjQ;

    if-eqz v4, :cond_d

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v5

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/os/Looper;

    iget-object v6, v4, LjQ;->d:LiQ;

    if-nez v6, :cond_d

    iget-object v6, v4, LjQ;->c:Landroid/os/Handler;

    if-eqz v6, :cond_c

    goto :goto_a

    :cond_c
    new-instance v6, LiQ;

    invoke-direct {v6, v0}, LiQ;-><init>(LoQ;)V

    iput-object v6, v4, LjQ;->d:LiQ;

    new-instance v6, Landroid/os/Handler;

    invoke-direct {v6, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v6, v4, LjQ;->c:Landroid/os/Handler;

    iget-object v5, v4, LjQ;->a:Landroid/media/Spatializer;

    new-instance v7, LuC;

    move/from16 v8, v18

    invoke-direct {v7, v6, v8}, LuC;-><init>(Ljava/lang/Object;I)V

    iget-object v4, v4, LjQ;->d:LiQ;

    invoke-static {v5, v7, v4}, LQ2;->g(Landroid/media/Spatializer;LuC;LiQ;)V

    goto :goto_a

    :catchall_0
    move-exception v0

    goto/16 :goto_53

    :cond_d
    :goto_a
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget v2, v9, LcW0;->a:I

    new-array v4, v2, [Lc40;

    iget-object v5, v3, Landroidx/media3/common/TrackSelectionParameters;->audioOffloadPreferences:Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;

    iget v5, v5, Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;->audioOffloadMode:I

    const/4 v8, 0x2

    if-ne v5, v8, :cond_e

    const/4 v5, 0x0

    goto :goto_b

    :cond_e
    new-instance v5, Lzg;

    const/16 v7, 0x8

    invoke-direct {v5, v7, v3, v12}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, Lza;

    invoke-direct {v14, v7}, Lza;-><init>(I)V

    invoke-static {v8, v9, v13, v5, v14}, LoQ;->h(ILcW0;[[[ILlQ;Ljava/util/Comparator;)Landroid/util/Pair;

    move-result-object v5

    :goto_b
    iget-boolean v7, v3, Landroidx/media3/common/TrackSelectionParameters;->isPrioritizeImageOverVideoEnabled:Z

    const/4 v14, 0x4

    if-nez v7, :cond_10

    if-nez v5, :cond_f

    goto :goto_d

    :cond_f
    :goto_c
    const/4 v6, 0x0

    const/16 v16, 0x0

    goto :goto_e

    :cond_10
    :goto_d
    iget-object v7, v3, Landroidx/media3/common/TrackSelectionParameters;->audioOffloadPreferences:Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;

    iget v7, v7, Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;->audioOffloadMode:I

    if-ne v7, v8, :cond_11

    goto :goto_c

    :cond_11
    new-instance v7, Lm;

    const/16 v15, 0x14

    invoke-direct {v7, v3, v15}, Lm;-><init>(Ljava/lang/Object;I)V

    new-instance v15, Lza;

    const/16 v16, 0x0

    const/4 v6, 0x6

    invoke-direct {v15, v6}, Lza;-><init>(I)V

    invoke-static {v14, v9, v13, v7, v15}, LoQ;->h(ILcW0;[[[ILlQ;Ljava/util/Comparator;)Landroid/util/Pair;

    move-result-object v6

    :goto_e
    if-eqz v6, :cond_12

    iget-object v5, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    iget-object v6, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v6, Lc40;

    aput-object v6, v4, v5

    goto :goto_f

    :cond_12
    if-eqz v5, :cond_13

    iget-object v6, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v5, Lc40;

    aput-object v5, v4, v6

    :cond_13
    :goto_f
    move/from16 v5, p2

    :goto_10
    iget v6, v9, LcW0;->a:I

    if-ge v5, v6, :cond_15

    aget v6, v10, v5

    if-ne v8, v6, :cond_14

    aget-object v6, v11, v5

    iget v6, v6, LVc2;->a:I

    if-lez v6, :cond_14

    const/4 v5, 0x1

    goto :goto_11

    :cond_14
    add-int/lit8 v5, v5, 0x1

    goto :goto_10

    :cond_15
    move/from16 v5, p2

    :goto_11
    new-instance v6, LbQ;

    invoke-direct {v6, v0, v3, v5, v12}, LbQ;-><init>(LoQ;LhQ;Z[I)V

    new-instance v5, Lza;

    move/from16 v7, v17

    invoke-direct {v5, v7}, Lza;-><init>(I)V

    const/4 v7, 0x1

    invoke-static {v7, v9, v13, v6, v5}, LoQ;->h(ILcW0;[[[ILlQ;Ljava/util/Comparator;)Landroid/util/Pair;

    move-result-object v5

    if-eqz v5, :cond_16

    iget-object v6, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    iget-object v7, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v7, Lc40;

    aput-object v7, v4, v6

    :cond_16
    if-nez v5, :cond_17

    move-object/from16 v5, v16

    goto :goto_12

    :cond_17
    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v5, Lc40;

    iget-object v6, v5, Lc40;->a:Landroidx/media3/common/TrackGroup;

    iget-object v5, v5, Lc40;->b:[I

    aget v5, v5, p2

    invoke-virtual {v6, v5}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v5

    iget-object v5, v5, Landroidx/media3/common/Format;->language:Ljava/lang/String;

    :goto_12
    iget-object v6, v3, Landroidx/media3/common/TrackSelectionParameters;->audioOffloadPreferences:Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;

    iget v6, v6, Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;->audioOffloadMode:I

    const/4 v7, 0x3

    if-ne v6, v8, :cond_18

    move-object/from16 v5, v16

    goto :goto_13

    :cond_18
    new-instance v6, Lzg;

    const/16 v12, 0x9

    invoke-direct {v6, v12, v3, v5}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lza;

    invoke-direct {v5, v12}, Lza;-><init>(I)V

    invoke-static {v7, v9, v13, v6, v5}, LoQ;->h(ILcW0;[[[ILlQ;Ljava/util/Comparator;)Landroid/util/Pair;

    move-result-object v5

    :goto_13
    if-eqz v5, :cond_19

    iget-object v6, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v5, Lc40;

    aput-object v5, v4, v6

    :cond_19
    move/from16 v5, p2

    :goto_14
    if-ge v5, v2, :cond_22

    aget v6, v10, v5

    if-eq v6, v8, :cond_21

    const/4 v12, 0x1

    if-eq v6, v12, :cond_21

    if-eq v6, v7, :cond_21

    if-eq v6, v14, :cond_21

    aget-object v6, v11, v5

    aget-object v12, v13, v5

    iget-object v15, v3, Landroidx/media3/common/TrackSelectionParameters;->audioOffloadPreferences:Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;

    iget v15, v15, Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;->audioOffloadMode:I

    if-ne v15, v8, :cond_1a

    move/from16 v24, v5

    move-object/from16 v27, v10

    :goto_15
    move-object/from16 v5, v16

    goto/16 :goto_1a

    :cond_1a
    move/from16 v15, p2

    move/from16 v19, v15

    move-object/from16 v7, v16

    move-object/from16 v21, v7

    :goto_16
    iget v14, v6, LVc2;->a:I

    if-ge v15, v14, :cond_1f

    invoke-virtual {v6, v15}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v14

    aget-object v22, v12, v15

    move/from16 v24, v5

    move-object/from16 v8, v21

    move/from16 v21, v19

    move-object/from16 v19, v7

    move/from16 v7, p2

    :goto_17
    iget v5, v14, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v7, v5, :cond_1e

    aget v5, v22, v7

    move-object/from16 v25, v6

    iget-boolean v6, v3, LhQ;->f:Z

    invoke-static {v5, v6}, LUG1;->a(IZ)Z

    move-result v5

    if-eqz v5, :cond_1c

    invoke-virtual {v14, v7}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v5

    new-instance v6, LfQ;

    move/from16 v26, v7

    aget v7, v22, v26

    invoke-direct {v6, v5, v7}, LfQ;-><init>(Landroidx/media3/common/Format;I)V

    if-eqz v8, :cond_1b

    sget-object v5, LMA;->a:LKA;

    iget-boolean v7, v6, LfQ;->b:Z

    move-object/from16 v27, v10

    iget-boolean v10, v8, LfQ;->b:Z

    invoke-virtual {v5, v7, v10}, LKA;->c(ZZ)LMA;

    move-result-object v5

    iget-boolean v7, v6, LfQ;->a:Z

    iget-boolean v10, v8, LfQ;->a:Z

    invoke-virtual {v5, v7, v10}, LMA;->c(ZZ)LMA;

    move-result-object v5

    invoke-virtual {v5}, LMA;->e()I

    move-result v5

    if-lez v5, :cond_1d

    goto :goto_18

    :cond_1b
    move-object/from16 v27, v10

    :goto_18
    move-object v8, v6

    move-object/from16 v19, v14

    move/from16 v21, v26

    goto :goto_19

    :cond_1c
    move/from16 v26, v7

    move-object/from16 v27, v10

    :cond_1d
    :goto_19
    add-int/lit8 v7, v26, 0x1

    move-object/from16 v6, v25

    move-object/from16 v10, v27

    goto :goto_17

    :cond_1e
    move-object/from16 v25, v6

    move-object/from16 v27, v10

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v7, v19

    move/from16 v19, v21

    move/from16 v5, v24

    move-object/from16 v21, v8

    const/4 v8, 0x2

    goto :goto_16

    :cond_1f
    move/from16 v24, v5

    move-object/from16 v27, v10

    if-nez v7, :cond_20

    goto/16 :goto_15

    :cond_20
    new-instance v5, Lc40;

    filled-new-array/range {v19 .. v19}, [I

    move-result-object v6

    move/from16 v8, p2

    invoke-direct {v5, v8, v7, v6}, Lc40;-><init>(ILandroidx/media3/common/TrackGroup;[I)V

    :goto_1a
    aput-object v5, v4, v24

    goto :goto_1b

    :cond_21
    move/from16 v24, v5

    move-object/from16 v27, v10

    :goto_1b
    add-int/lit8 v5, v24, 0x1

    move-object/from16 v10, v27

    const/16 p2, 0x0

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v14, 0x4

    goto/16 :goto_14

    :cond_22
    iget v5, v9, LcW0;->a:I

    iget-object v6, v9, LcW0;->c:[LVc2;

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    const/4 v8, 0x0

    :goto_1c
    if-ge v8, v5, :cond_23

    aget-object v10, v6, v8

    invoke-static {v10, v3, v7}, LoQ;->b(LVc2;LhQ;Ljava/util/HashMap;)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_1c

    :cond_23
    iget-object v8, v9, LcW0;->f:LVc2;

    invoke-static {v8, v3, v7}, LoQ;->b(LVc2;LhQ;Ljava/util/HashMap;)V

    const/4 v8, 0x0

    :goto_1d
    const/4 v10, -0x1

    if-ge v8, v5, :cond_26

    iget-object v11, v9, LcW0;->b:[I

    aget v11, v11, v8

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v7, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroidx/media3/common/TrackSelectionOverride;

    if-nez v11, :cond_24

    goto :goto_1f

    :cond_24
    iget-object v12, v11, Landroidx/media3/common/TrackSelectionOverride;->trackIndices:Lns0;

    invoke-virtual {v12}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v12

    if-nez v12, :cond_25

    aget-object v12, v6, v8

    iget-object v14, v11, Landroidx/media3/common/TrackSelectionOverride;->mediaTrackGroup:Landroidx/media3/common/TrackGroup;

    invoke-virtual {v12, v14}, LVc2;->b(Landroidx/media3/common/TrackGroup;)I

    move-result v12

    if-eq v12, v10, :cond_25

    new-instance v10, Lc40;

    iget-object v12, v11, Landroidx/media3/common/TrackSelectionOverride;->mediaTrackGroup:Landroidx/media3/common/TrackGroup;

    iget-object v11, v11, Landroidx/media3/common/TrackSelectionOverride;->trackIndices:Lns0;

    invoke-static {v11}, LUv2;->r0(Ljava/util/Collection;)[I

    move-result-object v11

    const/4 v14, 0x0

    invoke-direct {v10, v14, v12, v11}, Lc40;-><init>(ILandroidx/media3/common/TrackGroup;[I)V

    goto :goto_1e

    :cond_25
    move-object/from16 v10, v16

    :goto_1e
    aput-object v10, v4, v8

    :goto_1f
    add-int/lit8 v8, v8, 0x1

    goto :goto_1d

    :cond_26
    iget v5, v9, LcW0;->a:I

    const/4 v6, 0x0

    :goto_20
    if-ge v6, v5, :cond_2a

    iget-object v7, v9, LcW0;->c:[LVc2;

    aget-object v7, v7, v6

    iget-object v8, v3, LhQ;->h:Landroid/util/SparseArray;

    invoke-virtual {v8, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map;

    if-eqz v8, :cond_29

    invoke-interface {v8, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_29

    iget-object v8, v3, LhQ;->h:Landroid/util/SparseArray;

    invoke-virtual {v8, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map;

    if-eqz v8, :cond_28

    invoke-interface {v8, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-nez v7, :cond_27

    goto :goto_21

    :cond_27
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_28
    :goto_21
    aput-object v16, v4, v6

    :cond_29
    add-int/lit8 v6, v6, 0x1

    goto :goto_20

    :cond_2a
    const/4 v5, 0x0

    :goto_22
    if-ge v5, v2, :cond_2d

    iget-object v6, v9, LcW0;->b:[I

    aget v6, v6, v5

    iget-object v7, v3, LhQ;->i:Landroid/util/SparseBooleanArray;

    invoke-virtual {v7, v5}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v7

    if-nez v7, :cond_2b

    iget-object v7, v3, Landroidx/media3/common/TrackSelectionParameters;->disabledTrackTypes:Lvs0;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v7, v6}, Lfs0;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2c

    :cond_2b
    aput-object v16, v4, v5

    :cond_2c
    add-int/lit8 v5, v5, 0x1

    goto :goto_22

    :cond_2d
    iget-object v5, v0, LoQ;->e:LS5;

    iget-object v0, v0, Lfd2;->b:LUl;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v27, v0

    check-cast v27, LUl;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v6, 0x0

    :goto_23
    array-length v7, v4

    const-wide/16 v11, 0x0

    if-ge v6, v7, :cond_2f

    aget-object v7, v4, v6

    if-eqz v7, :cond_2e

    iget-object v7, v7, Lc40;->b:[I

    array-length v7, v7

    const/4 v8, 0x1

    if-le v7, v8, :cond_2e

    invoke-static {}, Lns0;->n()Lis0;

    move-result-object v7

    new-instance v8, LR5;

    invoke-direct {v8, v11, v12, v11, v12}, LR5;-><init>(JJ)V

    invoke-virtual {v7, v8}, Les0;->a(Ljava/lang/Object;)V

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v7, v16

    goto :goto_24

    :cond_2e
    move-object/from16 v7, v16

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_24
    add-int/lit8 v6, v6, 0x1

    move-object/from16 v16, v7

    goto :goto_23

    :cond_2f
    move-object/from16 v7, v16

    array-length v6, v4

    new-array v8, v6, [[J

    const/4 v14, 0x0

    :goto_25
    array-length v15, v4

    const-wide/16 v19, -0x1

    if-ge v14, v15, :cond_33

    aget-object v15, v4, v14

    if-nez v15, :cond_30

    const/4 v7, 0x0

    new-array v15, v7, [J

    aput-object v15, v8, v14

    move-object v12, v8

    goto :goto_27

    :cond_30
    iget-object v7, v15, Lc40;->b:[I

    array-length v11, v7

    new-array v11, v11, [J

    aput-object v11, v8, v14

    const/4 v11, 0x0

    :goto_26
    array-length v12, v7

    if-ge v11, v12, :cond_32

    iget-object v12, v15, Lc40;->a:Landroidx/media3/common/TrackGroup;

    aget v10, v7, v11

    invoke-virtual {v12, v10}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v10

    iget v10, v10, Landroidx/media3/common/Format;->bitrate:I

    move-object/from16 v22, v7

    move-object v12, v8

    int-to-long v7, v10

    aget-object v10, v12, v14

    cmp-long v26, v7, v19

    if-nez v26, :cond_31

    const-wide/16 v7, 0x0

    :cond_31
    aput-wide v7, v10, v11

    add-int/lit8 v11, v11, 0x1

    move-object v8, v12

    move-object/from16 v7, v22

    const/4 v10, -0x1

    goto :goto_26

    :cond_32
    move-object v12, v8

    aget-object v7, v12, v14

    invoke-static {v7}, Ljava/util/Arrays;->sort([J)V

    :goto_27
    add-int/lit8 v14, v14, 0x1

    move-object v8, v12

    const/4 v7, 0x0

    const/4 v10, -0x1

    const-wide/16 v11, 0x0

    goto :goto_25

    :cond_33
    move-object v12, v8

    new-array v7, v6, [I

    new-array v8, v6, [J

    const/4 v10, 0x0

    :goto_28
    if-ge v10, v6, :cond_35

    aget-object v11, v12, v10

    array-length v14, v11

    if-nez v14, :cond_34

    const-wide/16 v28, 0x0

    goto :goto_29

    :cond_34
    const/4 v14, 0x0

    aget-wide v28, v11, v14

    :goto_29
    aput-wide v28, v8, v10

    add-int/lit8 v10, v10, 0x1

    goto :goto_28

    :cond_35
    invoke-static {v0, v8}, LT5;->s(Ljava/util/ArrayList;[J)V

    const-string v10, "expectedValuesPerKey"

    const/4 v11, 0x2

    invoke-static {v11, v10}, LCg2;->y(ILjava/lang/String;)V

    new-instance v10, Ljava/util/TreeMap;

    sget-object v14, LX61;->b:LX61;

    invoke-direct {v10, v14}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    new-instance v14, La31;

    invoke-direct {v14}, La31;-><init>()V

    new-instance v15, Lb31;

    invoke-direct {v15, v10}, Lb31;-><init>(Ljava/util/Map;)V

    iput-object v14, v15, Lb31;->f:La31;

    const/4 v10, 0x0

    :goto_2a
    if-ge v10, v6, :cond_3e

    aget-object v14, v12, v10

    array-length v11, v14

    move/from16 v22, v6

    const/4 v6, 0x1

    if-gt v11, v6, :cond_36

    move-object/from16 v25, v7

    move/from16 v30, v10

    goto/16 :goto_31

    :cond_36
    array-length v6, v14

    new-array v11, v6, [D

    move/from16 v24, v6

    const/4 v14, 0x0

    :goto_2b
    aget-object v6, v12, v10

    move-object/from16 v25, v7

    array-length v7, v6

    const-wide/16 v28, 0x0

    if-ge v14, v7, :cond_38

    move v7, v10

    move-object/from16 v26, v11

    aget-wide v10, v6, v14

    cmp-long v6, v10, v19

    if-nez v6, :cond_37

    goto :goto_2c

    :cond_37
    long-to-double v10, v10

    invoke-static {v10, v11}, Ljava/lang/Math;->log(D)D

    move-result-wide v28

    :goto_2c
    aput-wide v28, v26, v14

    add-int/lit8 v14, v14, 0x1

    move v10, v7

    move-object/from16 v7, v25

    move-object/from16 v11, v26

    goto :goto_2b

    :cond_38
    move v7, v10

    move-object/from16 v26, v11

    add-int/lit8 v6, v24, -0x1

    aget-wide v10, v26, v6

    const/4 v14, 0x0

    aget-wide v30, v26, v14

    sub-double v10, v10, v30

    const/4 v14, 0x0

    :goto_2d
    if-ge v14, v6, :cond_3d

    aget-wide v30, v26, v14

    add-int/lit8 v14, v14, 0x1

    aget-wide v32, v26, v14

    add-double v30, v30, v32

    const-wide/high16 v32, 0x3fe0000000000000L    # 0.5

    mul-double v30, v30, v32

    cmpl-double v24, v10, v28

    if-nez v24, :cond_39

    const-wide/high16 v30, 0x3ff0000000000000L    # 1.0

    :goto_2e
    move/from16 v24, v6

    goto :goto_2f

    :cond_39
    const/16 v24, 0x0

    aget-wide v32, v26, v24

    sub-double v30, v30, v32

    div-double v30, v30, v10

    goto :goto_2e

    :goto_2f
    invoke-static/range {v30 .. v31}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v6

    move/from16 v30, v7

    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    move-wide/from16 v31, v10

    iget-object v10, v15, Lb31;->d:Ljava/util/Map;

    invoke-interface {v10, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Collection;

    if-nez v11, :cond_3b

    invoke-virtual {v15}, Lb31;->c()Ljava/util/Collection;

    move-result-object v11

    invoke-interface {v11, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3a

    iget v7, v15, Lb31;->e:I

    const/16 v18, 0x1

    add-int/lit8 v7, v7, 0x1

    iput v7, v15, Lb31;->e:I

    invoke-interface {v10, v6, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_30

    :cond_3a
    new-instance v0, Ljava/lang/AssertionError;

    const-string v2, "New Collection violated the Collection spec"

    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_3b
    const/16 v18, 0x1

    invoke-interface {v11, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3c

    iget v6, v15, Lb31;->e:I

    add-int/lit8 v6, v6, 0x1

    iput v6, v15, Lb31;->e:I

    :cond_3c
    :goto_30
    move/from16 v6, v24

    move/from16 v7, v30

    move-wide/from16 v10, v31

    goto :goto_2d

    :cond_3d
    move/from16 v30, v7

    :goto_31
    add-int/lit8 v10, v30, 0x1

    move/from16 v6, v22

    move-object/from16 v7, v25

    const/4 v11, 0x2

    goto/16 :goto_2a

    :cond_3e
    move-object/from16 v25, v7

    iget-object v6, v15, LG1;->b:LF1;

    if-nez v6, :cond_3f

    new-instance v6, LF1;

    const/4 v14, 0x0

    invoke-direct {v6, v14, v15}, LF1;-><init>(ILjava/io/Serializable;)V

    iput-object v6, v15, LG1;->b:LF1;

    :cond_3f
    invoke-static {v6}, Lns0;->q(Ljava/util/Collection;)Lns0;

    move-result-object v6

    const/4 v7, 0x0

    :goto_32
    invoke-virtual {v6}, Ljava/util/AbstractCollection;->size()I

    move-result v10

    if-ge v7, v10, :cond_40

    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    aget v11, v25, v10

    const/16 v18, 0x1

    add-int/lit8 v11, v11, 0x1

    aput v11, v25, v10

    aget-object v14, v12, v10

    aget-wide v19, v14, v11

    aput-wide v19, v8, v10

    invoke-static {v0, v8}, LT5;->s(Ljava/util/ArrayList;[J)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_32

    :cond_40
    const/4 v6, 0x0

    :goto_33
    array-length v7, v4

    if-ge v6, v7, :cond_42

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_41

    aget-wide v10, v8, v6

    const-wide/16 v14, 0x2

    mul-long/2addr v10, v14

    aput-wide v10, v8, v6

    :cond_41
    add-int/lit8 v6, v6, 0x1

    goto :goto_33

    :cond_42
    invoke-static {v0, v8}, LT5;->s(Ljava/util/ArrayList;[J)V

    invoke-static {}, Lns0;->n()Lis0;

    move-result-object v6

    const/4 v7, 0x0

    :goto_34
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-ge v7, v8, :cond_44

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lis0;

    if-nez v8, :cond_43

    sget-object v8, LgG1;->e:LgG1;

    goto :goto_35

    :cond_43
    invoke-virtual {v8}, Lis0;->g()LgG1;

    move-result-object v8

    :goto_35
    invoke-virtual {v6, v8}, Les0;->a(Ljava/lang/Object;)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_34

    :cond_44
    invoke-virtual {v6}, Lis0;->g()LgG1;

    move-result-object v0

    array-length v6, v4

    new-array v6, v6, [Ld40;

    const/4 v7, 0x0

    :goto_36
    array-length v8, v4

    if-ge v7, v8, :cond_48

    aget-object v8, v4, v7

    if-eqz v8, :cond_45

    iget-object v10, v8, Lc40;->b:[I

    array-length v11, v10

    if-nez v11, :cond_46

    :cond_45
    move-object/from16 v19, v0

    move/from16 v20, v7

    goto :goto_38

    :cond_46
    array-length v11, v10

    const/4 v12, 0x1

    if-ne v11, v12, :cond_47

    new-instance v11, LA80;

    iget-object v8, v8, Lc40;->a:Landroidx/media3/common/TrackGroup;

    const/4 v14, 0x0

    aget v10, v10, v14

    filled-new-array {v10}, [I

    move-result-object v10

    invoke-direct {v11, v8, v10}, LMm;-><init>(Landroidx/media3/common/TrackGroup;[I)V

    move-object/from16 v19, v0

    move/from16 v20, v7

    goto :goto_37

    :cond_47
    iget-object v8, v8, Lc40;->a:Landroidx/media3/common/TrackGroup;

    invoke-virtual {v0, v7}, LgG1;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object/from16 v38, v11

    check-cast v38, Lns0;

    new-instance v24, LT5;

    iget v11, v5, LS5;->a:I

    int-to-long v11, v11

    iget v14, v5, LS5;->b:I

    int-to-long v14, v14

    move-object/from16 v19, v0

    iget v0, v5, LS5;->c:I

    move/from16 v20, v7

    move-object/from16 v25, v8

    int-to-long v7, v0

    iget v0, v5, LS5;->d:I

    move/from16 v34, v0

    iget v0, v5, LS5;->e:I

    move/from16 v35, v0

    iget v0, v5, LS5;->f:F

    move/from16 v36, v0

    iget v0, v5, LS5;->g:F

    move/from16 v37, v0

    iget-object v0, v5, LS5;->h:Landroidx/media3/common/util/Clock;

    move-object/from16 v39, v0

    move-wide/from16 v32, v7

    move-object/from16 v26, v10

    move-wide/from16 v28, v11

    move-wide/from16 v30, v14

    invoke-direct/range {v24 .. v39}, LT5;-><init>(Landroidx/media3/common/TrackGroup;[ILUl;JJJIIFFLns0;Landroidx/media3/common/util/Clock;)V

    move-object/from16 v11, v24

    :goto_37
    aput-object v11, v6, v20

    :goto_38
    add-int/lit8 v7, v20, 0x1

    move-object/from16 v0, v19

    goto :goto_36

    :cond_48
    new-array v0, v2, [LVG1;

    const/4 v4, 0x0

    :goto_39
    const/4 v5, -0x2

    if-ge v4, v2, :cond_4c

    iget-object v7, v9, LcW0;->b:[I

    aget v7, v7, v4

    iget-object v8, v3, LhQ;->i:Landroid/util/SparseBooleanArray;

    invoke-virtual {v8, v4}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v8

    if-nez v8, :cond_4b

    iget-object v8, v3, Landroidx/media3/common/TrackSelectionParameters;->disabledTrackTypes:Lvs0;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v8, v7}, Lfs0;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_49

    goto :goto_3a

    :cond_49
    iget-object v7, v9, LcW0;->b:[I

    aget v7, v7, v4

    if-eq v7, v5, :cond_4a

    aget-object v5, v6, v4

    if-eqz v5, :cond_4b

    :cond_4a
    sget-object v5, LVG1;->c:LVG1;

    goto :goto_3b

    :cond_4b
    :goto_3a
    const/4 v5, 0x0

    :goto_3b
    aput-object v5, v0, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_39

    :cond_4c
    iget-object v2, v3, Landroidx/media3/common/TrackSelectionParameters;->audioOffloadPreferences:Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;

    iget v2, v2, Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;->audioOffloadMode:I

    if-eqz v2, :cond_52

    const/4 v2, 0x0

    const/4 v4, -0x1

    const/4 v8, 0x0

    :goto_3c
    iget v7, v9, LcW0;->a:I

    if-ge v8, v7, :cond_4f

    iget-object v7, v9, LcW0;->b:[I

    aget v7, v7, v8

    aget-object v10, v6, v8

    const/4 v12, 0x1

    if-eq v7, v12, :cond_4d

    if-eqz v10, :cond_4d

    goto :goto_3f

    :cond_4d
    if-ne v7, v12, :cond_4e

    if-eqz v10, :cond_4e

    invoke-interface {v10}, Ld40;->length()I

    move-result v7

    if-ne v7, v12, :cond_4e

    iget-object v7, v9, LcW0;->c:[LVc2;

    aget-object v7, v7, v8

    invoke-interface {v10}, Ld40;->l()Landroidx/media3/common/TrackGroup;

    move-result-object v11

    invoke-virtual {v7, v11}, LVc2;->b(Landroidx/media3/common/TrackGroup;)I

    move-result v7

    aget-object v11, v13, v8

    aget-object v7, v11, v7

    const/4 v14, 0x0

    invoke-interface {v10, v14}, Ld40;->e(I)I

    move-result v11

    aget v7, v7, v11

    invoke-interface {v10}, Ld40;->p()Landroidx/media3/common/Format;

    move-result-object v10

    invoke-static {v3, v7, v10}, LoQ;->g(LhQ;ILandroidx/media3/common/Format;)Z

    move-result v7

    if-eqz v7, :cond_4e

    add-int/lit8 v2, v2, 0x1

    move v4, v8

    :cond_4e
    add-int/lit8 v8, v8, 0x1

    goto :goto_3c

    :cond_4f
    const/4 v12, 0x1

    if-ne v2, v12, :cond_52

    new-instance v2, LVG1;

    iget-object v3, v3, Landroidx/media3/common/TrackSelectionParameters;->audioOffloadPreferences:Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;

    iget-boolean v3, v3, Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;->isGaplessSupportRequired:Z

    if-eqz v3, :cond_50

    const/4 v8, 0x1

    goto :goto_3d

    :cond_50
    const/4 v8, 0x2

    :goto_3d
    aget-object v3, v0, v4

    if-eqz v3, :cond_51

    iget-boolean v3, v3, LVG1;->b:Z

    if-eqz v3, :cond_51

    const/4 v3, 0x1

    goto :goto_3e

    :cond_51
    const/4 v3, 0x0

    :goto_3e
    invoke-direct {v2, v8, v3}, LVG1;-><init>(IZ)V

    aput-object v2, v0, v4

    :cond_52
    :goto_3f
    invoke-static {v0, v6}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v0

    iget-object v2, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, [Ld40;

    array-length v3, v2

    new-array v3, v3, [Ljava/util/List;

    const/4 v8, 0x0

    :goto_40
    array-length v4, v2

    if-ge v8, v4, :cond_54

    aget-object v4, v2, v8

    if-eqz v4, :cond_53

    invoke-static {v4}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v4

    goto :goto_41

    :cond_53
    sget-object v4, Lns0;->b:Ljs0;

    sget-object v4, LgG1;->e:LgG1;

    :goto_41
    aput-object v4, v3, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_40

    :cond_54
    new-instance v2, Lis0;

    const/4 v4, 0x4

    invoke-direct {v2, v4}, Les0;-><init>(I)V

    const/4 v8, 0x0

    :goto_42
    iget v4, v9, LcW0;->a:I

    iget-object v6, v9, LcW0;->c:[LVc2;

    if-ge v8, v4, :cond_60

    aget-object v4, v6, v8

    aget-object v7, v3, v8

    const/4 v10, 0x0

    :goto_43
    iget v11, v4, LVc2;->a:I

    if-ge v10, v11, :cond_5f

    invoke-virtual {v4, v10}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v11

    aget-object v12, v6, v8

    invoke-virtual {v12, v10}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v12

    iget v12, v12, Landroidx/media3/common/TrackGroup;->length:I

    new-array v13, v12, [I

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_44
    if-ge v14, v12, :cond_56

    iget-object v5, v9, LcW0;->e:[[[I

    aget-object v5, v5, v8

    aget-object v5, v5, v10

    aget v5, v5, v14

    const/16 v17, 0x7

    and-int/lit8 v5, v5, 0x7

    move-object/from16 v20, v3

    const/4 v3, 0x4

    if-eq v5, v3, :cond_55

    goto :goto_45

    :cond_55
    add-int/lit8 v5, v15, 0x1

    aput v14, v13, v15

    move v15, v5

    :goto_45
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v3, v20

    const/4 v5, -0x2

    goto :goto_44

    :cond_56
    move-object/from16 v20, v3

    const/4 v3, 0x4

    invoke-static {v13, v15}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v5

    const/16 v12, 0x10

    move-object/from16 v22, v4

    move v15, v12

    const/4 v3, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_46
    array-length v4, v5

    if-ge v12, v4, :cond_58

    aget v4, v5, v12

    move-object/from16 v23, v5

    aget-object v5, v6, v8

    invoke-virtual {v5, v10}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v5

    invoke-virtual {v5, v4}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v4

    iget-object v4, v4, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    add-int/lit8 v5, v14, 0x1

    if-nez v14, :cond_57

    move-object v3, v4

    const/16 v18, 0x1

    goto :goto_47

    :cond_57
    invoke-static {v3, v4}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    const/16 v18, 0x1

    xor-int/lit8 v4, v4, 0x1

    or-int/2addr v4, v13

    move v13, v4

    :goto_47
    iget-object v4, v9, LcW0;->e:[[[I

    aget-object v4, v4, v8

    aget-object v4, v4, v10

    aget v4, v4, v12

    and-int/lit8 v4, v4, 0x18

    invoke-static {v15, v4}, Ljava/lang/Math;->min(II)I

    move-result v15

    add-int/lit8 v12, v12, 0x1

    move v14, v5

    move-object/from16 v5, v23

    goto :goto_46

    :cond_58
    const/16 v18, 0x1

    if-eqz v13, :cond_59

    iget-object v3, v9, LcW0;->d:[I

    aget v3, v3, v8

    invoke-static {v15, v3}, Ljava/lang/Math;->min(II)I

    move-result v15

    :cond_59
    if-eqz v15, :cond_5a

    move/from16 v3, v18

    goto :goto_48

    :cond_5a
    const/4 v3, 0x0

    :goto_48
    iget v4, v11, Landroidx/media3/common/TrackGroup;->length:I

    new-array v5, v4, [I

    new-array v4, v4, [Z

    const/4 v12, 0x0

    :goto_49
    iget v13, v11, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v12, v13, :cond_5e

    iget-object v13, v9, LcW0;->e:[[[I

    aget-object v13, v13, v8

    aget-object v13, v13, v10

    aget v13, v13, v12

    const/16 v17, 0x7

    and-int/lit8 v13, v13, 0x7

    aput v13, v5, v12

    const/4 v13, 0x0

    :goto_4a
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v14

    if-ge v13, v14, :cond_5d

    invoke-interface {v7, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ld40;

    invoke-interface {v14}, Ld40;->l()Landroidx/media3/common/TrackGroup;

    move-result-object v15

    invoke-virtual {v15, v11}, Landroidx/media3/common/TrackGroup;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_5b

    invoke-interface {v14, v12}, Ld40;->j(I)I

    move-result v14

    const/4 v15, -0x1

    if-eq v14, v15, :cond_5c

    move/from16 v13, v18

    goto :goto_4b

    :cond_5b
    const/4 v15, -0x1

    :cond_5c
    add-int/lit8 v13, v13, 0x1

    goto :goto_4a

    :cond_5d
    const/4 v15, -0x1

    const/4 v13, 0x0

    :goto_4b
    aput-boolean v13, v4, v12

    add-int/lit8 v12, v12, 0x1

    goto :goto_49

    :cond_5e
    const/4 v15, -0x1

    const/16 v17, 0x7

    new-instance v12, Landroidx/media3/common/Tracks$Group;

    invoke-direct {v12, v11, v3, v5, v4}, Landroidx/media3/common/Tracks$Group;-><init>(Landroidx/media3/common/TrackGroup;Z[I[Z)V

    invoke-virtual {v2, v12}, Les0;->a(Ljava/lang/Object;)V

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v3, v20

    move-object/from16 v4, v22

    const/4 v5, -0x2

    goto/16 :goto_43

    :cond_5f
    move-object/from16 v20, v3

    const/4 v15, -0x1

    const/16 v17, 0x7

    const/16 v18, 0x1

    add-int/lit8 v8, v8, 0x1

    const/4 v5, -0x2

    goto/16 :goto_42

    :cond_60
    const/16 v18, 0x1

    iget-object v3, v9, LcW0;->f:LVc2;

    const/4 v8, 0x0

    :goto_4c
    iget v4, v3, LVc2;->a:I

    if-ge v8, v4, :cond_61

    invoke-virtual {v3, v8}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object v4

    iget v5, v4, Landroidx/media3/common/TrackGroup;->length:I

    new-array v5, v5, [I

    const/4 v14, 0x0

    invoke-static {v5, v14}, Ljava/util/Arrays;->fill([II)V

    iget v6, v4, Landroidx/media3/common/TrackGroup;->length:I

    new-array v6, v6, [Z

    new-instance v7, Landroidx/media3/common/Tracks$Group;

    invoke-direct {v7, v4, v14, v5, v6}, Landroidx/media3/common/Tracks$Group;-><init>(Landroidx/media3/common/TrackGroup;Z[I[Z)V

    invoke-virtual {v2, v7}, Les0;->a(Ljava/lang/Object;)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_4c

    :cond_61
    const/4 v14, 0x0

    new-instance v3, Landroidx/media3/common/Tracks;

    invoke-virtual {v2}, Lis0;->g()LgG1;

    move-result-object v2

    invoke-direct {v3, v2}, Landroidx/media3/common/Tracks;-><init>(Ljava/util/List;)V

    new-instance v2, Lgd2;

    iget-object v4, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v4, [LVG1;

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, [Ld40;

    invoke-direct {v2, v4, v0, v3, v9}, Lgd2;-><init>([LVG1;[Ld40;Landroidx/media3/common/Tracks;LcW0;)V

    move v8, v14

    :goto_4d
    iget v0, v2, Lgd2;->a:I

    if-ge v8, v0, :cond_66

    invoke-virtual {v2, v8}, Lgd2;->b(I)Z

    move-result v0

    if-eqz v0, :cond_64

    iget-object v0, v2, Lgd2;->c:[Ld40;

    aget-object v0, v0, v8

    if-nez v0, :cond_63

    iget-object v0, v1, LnY0;->i:[LUG1;

    aget-object v0, v0, v8

    check-cast v0, LIm;

    iget v0, v0, LIm;->b:I

    const/4 v3, -0x2

    if-ne v0, v3, :cond_62

    goto :goto_4e

    :cond_62
    move v0, v14

    goto :goto_4f

    :cond_63
    const/4 v3, -0x2

    :goto_4e
    move/from16 v0, v18

    :goto_4f
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    goto :goto_51

    :cond_64
    const/4 v3, -0x2

    iget-object v0, v2, Lgd2;->c:[Ld40;

    aget-object v0, v0, v8

    if-nez v0, :cond_65

    move/from16 v0, v18

    goto :goto_50

    :cond_65
    move v0, v14

    :goto_50
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    :goto_51
    add-int/lit8 v8, v8, 0x1

    goto :goto_4d

    :cond_66
    iget-object v0, v2, Lgd2;->c:[Ld40;

    array-length v3, v0

    move v8, v14

    :goto_52
    if-ge v8, v3, :cond_68

    aget-object v4, v0, v8

    move/from16 v5, p1

    if-eqz v4, :cond_67

    invoke-interface {v4, v5}, Ld40;->g(F)V

    :cond_67
    add-int/lit8 v8, v8, 0x1

    goto :goto_52

    :cond_68
    return-object v2

    :goto_53
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final i()V
    .locals 5

    iget-object v0, p0, LnY0;->a:Ljava/lang/Object;

    instance-of v1, v0, Luy;

    if-eqz v1, :cond_1

    iget-object v1, p0, LnY0;->f:LoY0;

    iget-wide v1, v1, LoY0;->d:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v3, v1, v3

    if-nez v3, :cond_0

    const-wide/high16 v1, -0x8000000000000000L

    :cond_0
    check-cast v0, Luy;

    const-wide/16 v3, 0x0

    iput-wide v3, v0, Luy;->e:J

    iput-wide v1, v0, Luy;->f:J

    :cond_1
    return-void
.end method
