.class public final LCC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lgn2;
.implements LxC;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:I

.field public final c:Ljava/util/ArrayList;

.field public d:Landroidx/media3/common/Effect;

.field public e:Landroidx/media3/common/VideoFrameProcessor;

.field public f:Landroidx/media3/common/Format;

.field public g:I

.field public h:J

.field public i:Z

.field public j:J

.field public k:J

.field public l:Z

.field public m:J

.field public n:Lfn2;

.field public o:Ljava/util/concurrent/Executor;

.field public final synthetic p:LDC;


# direct methods
.method public constructor <init>(LDC;Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCC;->p:LDC;

    iput-object p2, p0, LCC;->a:Landroid/content/Context;

    invoke-static {p2}, Landroidx/media3/common/util/Util;->getMaxPendingFramesCountForMediaCodecDecoders(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, LCC;->b:I

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LCC;->c:Ljava/util/ArrayList;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, LCC;->j:J

    iput-wide p1, p0, LCC;->k:J

    sget-object p1, Lfn2;->l9:Lf91;

    iput-object p1, p0, LCC;->n:Lfn2;

    sget-object p1, LDC;->o:LEh;

    iput-object p1, p0, LCC;->o:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 7

    invoke-virtual {p0}, LCC;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LCC;->e:Landroidx/media3/common/VideoFrameProcessor;

    invoke-interface {v0}, Landroidx/media3/common/VideoFrameProcessor;->flush()V

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LCC;->l:Z

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LCC;->j:J

    iput-wide v0, p0, LCC;->k:J

    iget-object v2, p0, LCC;->p:LDC;

    iget v3, v2, LDC;->n:I

    const/4 v4, 0x1

    if-ne v3, v4, :cond_1

    iget v3, v2, LDC;->m:I

    add-int/2addr v3, v4

    iput v3, v2, LDC;->m:I

    iget-object v3, v2, LDC;->d:Lan2;

    invoke-virtual {v3}, Lan2;->a()V

    iget-object v3, v2, LDC;->j:Landroidx/media3/common/util/HandlerWrapper;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/common/util/HandlerWrapper;

    new-instance v5, Lk5;

    const/16 v6, 0x12

    invoke-direct {v5, v2, v6}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v3, v5}, Landroidx/media3/common/util/HandlerWrapper;->post(Ljava/lang/Runnable;)Z

    :cond_1
    if-eqz p1, :cond_2

    iget-object p1, v2, LDC;->c:LVm2;

    iget-object v2, p1, LVm2;->b:LZm2;

    const-wide/16 v5, 0x0

    iput-wide v5, v2, LZm2;->m:J

    const-wide/16 v5, -0x1

    iput-wide v5, v2, LZm2;->p:J

    iput-wide v5, v2, LZm2;->n:J

    iput-wide v0, p1, LVm2;->g:J

    iput-wide v0, p1, LVm2;->e:J

    invoke-virtual {p1, v4}, LVm2;->c(I)V

    iput-wide v0, p1, LVm2;->h:J

    :cond_2
    return-void
.end method

.method public final b(Landroidx/media3/common/Format;)V
    .locals 12

    invoke-virtual {p0}, LCC;->c()Z

    move-result v0

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v6, p0, LCC;->p:LDC;

    iget v0, v6, LDC;->n:I

    const/4 v11, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v11

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v0, p1, Landroidx/media3/common/Format;->colorInfo:Landroidx/media3/common/ColorInfo;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/media3/common/ColorInfo;->isDataSpaceValid()Z

    move-result v2

    if-nez v2, :cond_2

    :cond_1
    sget-object v0, Landroidx/media3/common/ColorInfo;->SDR_BT709_LIMITED:Landroidx/media3/common/ColorInfo;

    :cond_2
    iget v2, v0, Landroidx/media3/common/ColorInfo;->colorTransfer:I

    const/4 v3, 0x7

    if-ne v2, v3, :cond_3

    sget v2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v3, 0x22

    if-ge v2, v3, :cond_3

    invoke-virtual {v0}, Landroidx/media3/common/ColorInfo;->buildUpon()Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v0

    const/4 v2, 0x6

    invoke-virtual {v0, v2}, Landroidx/media3/common/ColorInfo$Builder;->setColorTransfer(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v0

    :cond_3
    move-object v4, v0

    iget-object v0, v6, LDC;->f:Landroidx/media3/common/util/Clock;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Looper;

    const/4 v3, 0x0

    invoke-interface {v0, v2, v3}, Landroidx/media3/common/util/Clock;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/HandlerWrapper;

    move-result-object v0

    iput-object v0, v6, LDC;->j:Landroidx/media3/common/util/HandlerWrapper;

    :try_start_0
    iget-object v2, v6, LDC;->e:Landroidx/media3/common/PreviewingVideoGraph$Factory;

    iget-object v3, v6, LDC;->a:Landroid/content/Context;

    sget-object v5, Landroidx/media3/common/DebugViewProvider;->NONE:Landroidx/media3/common/DebugViewProvider;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, LuC;

    invoke-direct {v7, v0, v11}, LuC;-><init>(Ljava/lang/Object;I)V

    sget-object v0, Lns0;->b:Ljs0;

    sget-object v8, LgG1;->e:LgG1;

    const-wide/16 v9, 0x0

    invoke-interface/range {v2 .. v10}, Landroidx/media3/common/PreviewingVideoGraph$Factory;->create(Landroid/content/Context;Landroidx/media3/common/ColorInfo;Landroidx/media3/common/DebugViewProvider;Landroidx/media3/common/VideoGraph$Listener;Ljava/util/concurrent/Executor;Ljava/util/List;J)Landroidx/media3/common/PreviewingVideoGraph;

    move-result-object v0

    iput-object v0, v6, LDC;->k:Landroidx/media3/common/PreviewingVideoGraph;

    iget-object v0, v6, LDC;->l:Landroid/util/Pair;

    if-eqz v0, :cond_4

    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Landroid/view/Surface;

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/Size;

    invoke-virtual {v0}, Landroidx/media3/common/util/Size;->getWidth()I

    move-result v3

    invoke-virtual {v0}, Landroidx/media3/common/util/Size;->getHeight()I

    move-result v0

    invoke-virtual {v6, v2, v3, v0}, LDC;->a(Landroid/view/Surface;II)V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_4
    :goto_1
    iget-object v0, v6, LDC;->k:Landroidx/media3/common/PreviewingVideoGraph;

    invoke-interface {v0, v11}, Landroidx/media3/common/VideoGraph;->registerInput(I)V
    :try_end_0
    .catch Landroidx/media3/common/VideoFrameProcessingException; {:try_start_0 .. :try_end_0} :catch_0

    iput v1, v6, LDC;->n:I

    iget-object p1, v6, LDC;->k:Landroidx/media3/common/PreviewingVideoGraph;

    invoke-interface {p1, v11}, Landroidx/media3/common/VideoGraph;->getProcessor(I)Landroidx/media3/common/VideoFrameProcessor;

    move-result-object p1

    iput-object p1, p0, LCC;->e:Landroidx/media3/common/VideoFrameProcessor;

    return-void

    :goto_2
    new-instance v1, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;

    invoke-direct {v1, v0, p1}, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/Format;)V

    throw v1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LCC;->e:Landroidx/media3/common/VideoFrameProcessor;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final d()V
    .locals 8

    iget-object v0, p0, LCC;->f:Landroidx/media3/common/Format;

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LCC;->d:Landroidx/media3/common/Effect;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-object v1, p0, LCC;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object v1, p0, LCC;->f:Landroidx/media3/common/Format;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/Format;

    iget-object v2, p0, LCC;->e:Landroidx/media3/common/VideoFrameProcessor;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/common/VideoFrameProcessor;

    iget v3, p0, LCC;->g:I

    new-instance v4, Landroidx/media3/common/FrameInfo$Builder;

    iget-object v5, v1, Landroidx/media3/common/Format;->colorInfo:Landroidx/media3/common/ColorInfo;

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Landroidx/media3/common/ColorInfo;->isDataSpaceValid()Z

    move-result v6

    if-nez v6, :cond_3

    :cond_2
    sget-object v5, Landroidx/media3/common/ColorInfo;->SDR_BT709_LIMITED:Landroidx/media3/common/ColorInfo;

    :cond_3
    iget v6, v1, Landroidx/media3/common/Format;->width:I

    iget v7, v1, Landroidx/media3/common/Format;->height:I

    invoke-direct {v4, v5, v6, v7}, Landroidx/media3/common/FrameInfo$Builder;-><init>(Landroidx/media3/common/ColorInfo;II)V

    iget v1, v1, Landroidx/media3/common/Format;->pixelWidthHeightRatio:F

    invoke-virtual {v4, v1}, Landroidx/media3/common/FrameInfo$Builder;->setPixelWidthHeightRatio(F)Landroidx/media3/common/FrameInfo$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/FrameInfo$Builder;->build()Landroidx/media3/common/FrameInfo;

    move-result-object v1

    invoke-interface {v2, v3, v0, v1}, Landroidx/media3/common/VideoFrameProcessor;->registerInputStream(ILjava/util/List;Landroidx/media3/common/FrameInfo;)V

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LCC;->j:J

    return-void
.end method

.method public final e(JJ)V
    .locals 1

    :try_start_0
    iget-object v0, p0, LCC;->p:LDC;

    invoke-virtual {v0, p1, p2, p3, p4}, LDC;->b(JJ)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    new-instance p2, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;

    iget-object p3, p0, LCC;->f:Landroidx/media3/common/Format;

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p3, Landroidx/media3/common/Format$Builder;

    invoke-direct {p3}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {p3}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p3

    :goto_0
    invoke-direct {p2, p1, p3}, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/Format;)V

    throw p2
.end method

.method public final f(Landroid/view/Surface;Landroidx/media3/common/util/Size;)V
    .locals 2

    iget-object v0, p0, LCC;->p:LDC;

    iget-object v1, v0, LDC;->l:Landroid/util/Pair;

    if-eqz v1, :cond_0

    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Landroid/view/Surface;

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, LDC;->l:Landroid/util/Pair;

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/util/Size;

    invoke-virtual {v1, p2}, Landroidx/media3/common/util/Size;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v1

    iput-object v1, v0, LDC;->l:Landroid/util/Pair;

    invoke-virtual {p2}, Landroidx/media3/common/util/Size;->getWidth()I

    move-result v1

    invoke-virtual {p2}, Landroidx/media3/common/util/Size;->getHeight()I

    move-result p2

    invoke-virtual {v0, p1, v1, p2}, LDC;->a(Landroid/view/Surface;II)V

    return-void
.end method
