.class public final LDC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/VideoGraph$Listener;


# static fields
.field public static final o:LEh;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LCC;

.field public final c:LVm2;

.field public final d:Lan2;

.field public final e:Landroidx/media3/common/PreviewingVideoGraph$Factory;

.field public final f:Landroidx/media3/common/util/Clock;

.field public final g:Ljava/util/concurrent/CopyOnWriteArraySet;

.field public h:Landroidx/media3/common/Format;

.field public i:LUm2;

.field public j:Landroidx/media3/common/util/HandlerWrapper;

.field public k:Landroidx/media3/common/PreviewingVideoGraph;

.field public l:Landroid/util/Pair;

.field public m:I

.field public n:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LEh;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LEh;-><init>(I)V

    sput-object v0, LDC;->o:LEh;

    return-void
.end method

.method public constructor <init>(LvC;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, LvC;->a:Landroid/content/Context;

    iput-object v0, p0, LDC;->a:Landroid/content/Context;

    new-instance v1, LCC;

    invoke-direct {v1, p0, v0}, LCC;-><init>(LDC;Landroid/content/Context;)V

    iput-object v1, p0, LDC;->b:LCC;

    iget-object v0, p1, LvC;->e:Landroidx/media3/common/util/Clock;

    iput-object v0, p0, LDC;->f:Landroidx/media3/common/util/Clock;

    iget-object v2, p1, LvC;->b:LVm2;

    iput-object v2, p0, LDC;->c:LVm2;

    iput-object v0, v2, LVm2;->k:Landroidx/media3/common/util/Clock;

    new-instance v0, Lan2;

    new-instance v3, LwC;

    invoke-direct {v3, p0}, LwC;-><init>(LDC;)V

    invoke-direct {v0, v3, v2}, Lan2;-><init>(LwC;LVm2;)V

    iput-object v0, p0, LDC;->d:Lan2;

    iget-object p1, p1, LvC;->d:LAC;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/PreviewingVideoGraph$Factory;

    iput-object p1, p0, LDC;->e:Landroidx/media3/common/PreviewingVideoGraph$Factory;

    new-instance p1, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object p1, p0, LDC;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    const/4 v0, 0x0

    iput v0, p0, LDC;->n:I

    invoke-virtual {p1, v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/Surface;II)V
    .locals 1

    iget-object v0, p0, LDC;->k:Landroidx/media3/common/PreviewingVideoGraph;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    new-instance v0, Landroidx/media3/common/SurfaceInfo;

    invoke-direct {v0, p1, p2, p3}, Landroidx/media3/common/SurfaceInfo;-><init>(Landroid/view/Surface;II)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object p2, p0, LDC;->k:Landroidx/media3/common/PreviewingVideoGraph;

    invoke-interface {p2, v0}, Landroidx/media3/common/VideoGraph;->setOutputSurfaceInfo(Landroidx/media3/common/SurfaceInfo;)V

    iget-object p2, p0, LDC;->c:LVm2;

    invoke-virtual {p2, p1}, LVm2;->g(Landroid/view/Surface;)V

    :cond_1
    return-void
.end method

.method public final b(JJ)V
    .locals 23

    move-object/from16 v0, p0

    iget v1, v0, LDC;->m:I

    if-nez v1, :cond_d

    iget-object v1, v0, LDC;->d:Lan2;

    iget-object v2, v1, Lan2;->a:LwC;

    iget-object v13, v1, Lan2;->c:LBU;

    iget-object v2, v2, LwC;->a:LDC;

    iget-object v14, v1, Lan2;->b:LVm2;

    iget-object v15, v1, Lan2;->f:Landroidx/media3/common/util/LongArrayQueue;

    :goto_0
    invoke-virtual {v15}, Landroidx/media3/common/util/LongArrayQueue;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_d

    invoke-virtual {v15}, Landroidx/media3/common/util/LongArrayQueue;->element()J

    move-result-wide v4

    iget-object v3, v1, Lan2;->e:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {v3, v4, v5}, Landroidx/media3/common/util/TimedValueQueue;->pollFloor(J)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    const/4 v6, 0x2

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    iget-wide v9, v1, Lan2;->i:J

    cmp-long v7, v7, v9

    if-eqz v7, :cond_0

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    iput-wide v7, v1, Lan2;->i:J

    invoke-virtual {v14, v6}, LVm2;->c(I)V

    :cond_0
    iget-object v3, v1, Lan2;->b:LVm2;

    iget-wide v10, v1, Lan2;->i:J

    const/4 v12, 0x0

    move-wide/from16 v8, p3

    move v0, v6

    move-wide/from16 v6, p1

    invoke-virtual/range {v3 .. v13}, LVm2;->a(JJJJZLBU;)I

    move-result v3

    const/4 v6, 0x3

    const/4 v7, 0x1

    if-eqz v3, :cond_4

    if-eq v3, v7, :cond_4

    if-eq v3, v0, :cond_2

    if-eq v3, v6, :cond_2

    const/4 v0, 0x4

    if-eq v3, v0, :cond_2

    const/4 v0, 0x5

    if-ne v3, v0, :cond_1

    goto/16 :goto_9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iput-wide v4, v1, Lan2;->j:J

    invoke-virtual {v15}, Landroidx/media3/common/util/LongArrayQueue;->remove()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v2, LDC;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LxC;

    check-cast v3, LCC;

    iget-object v4, v3, LCC;->n:Lfn2;

    iget-object v5, v3, LCC;->o:Ljava/util/concurrent/Executor;

    new-instance v6, Ll;

    const/16 v7, 0x17

    invoke-direct {v6, v7, v3, v4}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v5, v6}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_3
    iget-object v0, v2, LDC;->k:Landroidx/media3/common/PreviewingVideoGraph;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/PreviewingVideoGraph;

    const-wide/16 v3, -0x2

    invoke-interface {v0, v3, v4}, Landroidx/media3/common/PreviewingVideoGraph;->renderOutputFrame(J)V

    goto/16 :goto_8

    :cond_4
    iput-wide v4, v1, Lan2;->j:J

    if-nez v3, :cond_5

    move v3, v7

    goto :goto_2

    :cond_5
    const/4 v3, 0x0

    :goto_2
    invoke-virtual {v15}, Landroidx/media3/common/util/LongArrayQueue;->remove()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    iget-object v8, v1, Lan2;->d:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {v8, v4, v5}, Landroidx/media3/common/util/TimedValueQueue;->pollFloor(J)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/media3/common/VideoSize;

    if-nez v8, :cond_6

    goto :goto_4

    :cond_6
    sget-object v9, Landroidx/media3/common/VideoSize;->UNKNOWN:Landroidx/media3/common/VideoSize;

    invoke-virtual {v8, v9}, Landroidx/media3/common/VideoSize;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7

    iget-object v9, v1, Lan2;->h:Landroidx/media3/common/VideoSize;

    invoke-virtual {v8, v9}, Landroidx/media3/common/VideoSize;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7

    iput-object v8, v1, Lan2;->h:Landroidx/media3/common/VideoSize;

    new-instance v9, Landroidx/media3/common/Format$Builder;

    invoke-direct {v9}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget v10, v8, Landroidx/media3/common/VideoSize;->width:I

    invoke-virtual {v9, v10}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v9

    iget v10, v8, Landroidx/media3/common/VideoSize;->height:I

    invoke-virtual {v9, v10}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v9

    const-string v10, "video/raw"

    invoke-virtual {v9, v10}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v9

    invoke-virtual {v9}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v9

    iput-object v9, v2, LDC;->h:Landroidx/media3/common/Format;

    iget-object v9, v2, LDC;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v9}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_3
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_7

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LxC;

    check-cast v10, LCC;

    iget-object v11, v10, LCC;->n:Lfn2;

    iget-object v12, v10, LCC;->o:Ljava/util/concurrent/Executor;

    new-instance v0, LBC;

    invoke-direct {v0, v10, v11, v8}, LBC;-><init>(LCC;Lfn2;Landroidx/media3/common/VideoSize;)V

    invoke-interface {v12, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_3

    :cond_7
    :goto_4
    if-eqz v3, :cond_8

    const-wide/16 v8, -0x1

    goto :goto_5

    :cond_8
    iget-wide v8, v13, LBU;->b:J

    :goto_5
    iget v0, v14, LVm2;->d:I

    if-eq v0, v6, :cond_9

    goto :goto_6

    :cond_9
    const/4 v7, 0x0

    :goto_6
    iput v6, v14, LVm2;->d:I

    iget-object v0, v14, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {v0}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v10

    invoke-static {v10, v11}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v10

    iput-wide v10, v14, LVm2;->f:J

    if-eqz v7, :cond_a

    iget-object v0, v2, LDC;->l:Landroid/util/Pair;

    if-eqz v0, :cond_a

    iget-object v0, v2, LDC;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LxC;

    check-cast v3, LCC;

    iget-object v6, v3, LCC;->n:Lfn2;

    iget-object v7, v3, LCC;->o:Ljava/util/concurrent/Executor;

    new-instance v10, LBC;

    invoke-direct {v10, v3, v6}, LBC;-><init>(LCC;Lfn2;)V

    invoke-interface {v7, v10}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_7

    :cond_a
    iget-object v0, v2, LDC;->i:LUm2;

    if-eqz v0, :cond_c

    iget-object v0, v2, LDC;->h:Landroidx/media3/common/Format;

    if-nez v0, :cond_b

    new-instance v0, Landroidx/media3/common/Format$Builder;

    invoke-direct {v0}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v0}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v0

    :cond_b
    move-object/from16 v21, v0

    iget-object v0, v2, LDC;->i:LUm2;

    iget-object v3, v2, LDC;->f:Landroidx/media3/common/util/Clock;

    invoke-interface {v3}, Landroidx/media3/common/util/Clock;->nanoTime()J

    move-result-wide v19

    const/16 v22, 0x0

    move-object/from16 v16, v0

    move-wide/from16 v17, v4

    invoke-interface/range {v16 .. v22}, LUm2;->onVideoFrameAboutToBeRendered(JJLandroidx/media3/common/Format;Landroid/media/MediaFormat;)V

    :cond_c
    iget-object v0, v2, LDC;->k:Landroidx/media3/common/PreviewingVideoGraph;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/PreviewingVideoGraph;

    invoke-interface {v0, v8, v9}, Landroidx/media3/common/PreviewingVideoGraph;->renderOutputFrame(J)V

    :goto_8
    move-object/from16 v0, p0

    goto/16 :goto_0

    :cond_d
    :goto_9
    return-void
.end method

.method public final onEnded(J)V
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final onError(Landroidx/media3/common/VideoFrameProcessingException;)V
    .locals 6

    iget-object v0, p0, LDC;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LxC;

    check-cast v1, LCC;

    iget-object v2, v1, LCC;->n:Lfn2;

    iget-object v3, v1, LCC;->o:Ljava/util/concurrent/Executor;

    new-instance v4, LG7;

    const/16 v5, 0x8

    invoke-direct {v4, v1, v2, p1, v5}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final onOutputFrameAvailableForRendering(J)V
    .locals 3

    iget v0, p0, LDC;->m:I

    if-lez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LDC;->d:Lan2;

    iget-object v1, v0, Lan2;->g:Landroidx/media3/common/VideoSize;

    if-eqz v1, :cond_1

    iget-object v2, v0, Lan2;->d:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {v2, p1, p2, v1}, Landroidx/media3/common/util/TimedValueQueue;->add(JLjava/lang/Object;)V

    const/4 v1, 0x0

    iput-object v1, v0, Lan2;->g:Landroidx/media3/common/VideoSize;

    :cond_1
    iget-object v0, v0, Lan2;->f:Landroidx/media3/common/util/LongArrayQueue;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/util/LongArrayQueue;->add(J)V

    return-void
.end method

.method public final onOutputSizeChanged(II)V
    .locals 2

    iget-object v0, p0, LDC;->d:Lan2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Landroidx/media3/common/VideoSize;

    invoke-direct {v1, p1, p2}, Landroidx/media3/common/VideoSize;-><init>(II)V

    iget-object p1, v0, Lan2;->g:Landroidx/media3/common/VideoSize;

    invoke-static {p1, v1}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    iput-object v1, v0, Lan2;->g:Landroidx/media3/common/VideoSize;

    :cond_0
    return-void
.end method
