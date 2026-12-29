.class public final Lx92;
.super LIm;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public A:Lav;

.field public B:I

.field public final C:Landroid/os/Handler;

.field public final D:Lo92;

.field public final E:Lgz2;

.field public F:Z

.field public G:Z

.field public H:Landroidx/media3/common/Format;

.field public I:J

.field public J:J

.field public K:J

.field public final r:LY81;

.field public final s:LJM;

.field public t:LTH;

.field public final u:LR22;

.field public v:Z

.field public w:I

.field public x:LP22;

.field public y:LU22;

.field public z:Lav;


# direct methods
.method public constructor <init>(Lo92;Landroid/os/Looper;)V
    .locals 2

    sget-object v0, LR22;->k9:LQ22;

    const/4 v1, 0x3

    invoke-direct {p0, v1}, LIm;-><init>(I)V

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo92;

    iput-object p1, p0, Lx92;->D:Lo92;

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p2, p0}, Landroidx/media3/common/util/Util;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroid/os/Handler;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lx92;->C:Landroid/os/Handler;

    iput-object v0, p0, Lx92;->u:LR22;

    new-instance p1, LY81;

    const/16 p2, 0x11

    invoke-direct {p1, p2}, LY81;-><init>(I)V

    iput-object p1, p0, Lx92;->r:LY81;

    new-instance p1, LJM;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, LJM;-><init>(I)V

    iput-object p1, p0, Lx92;->s:LJM;

    new-instance p1, Lgz2;

    const/16 p2, 0xe

    const/4 v0, 0x0

    invoke-direct {p1, p2, v0}, Lgz2;-><init>(IC)V

    iput-object p1, p0, Lx92;->E:Lgz2;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Lx92;->K:J

    iput-wide p1, p0, Lx92;->I:J

    iput-wide p1, p0, Lx92;->J:J

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    iget-object v0, p0, Lx92;->H:Landroidx/media3/common/Format;

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v1, "application/cea-608"

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lx92;->H:Landroidx/media3/common/Format;

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v1, "application/x-mp4-cea-608"

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lx92;->H:Landroidx/media3/common/Format;

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v1, "application/cea-708"

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Legacy decoding is disabled, can\'t handle "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lx92;->H:Landroidx/media3/common/Format;

    iget-object v2, v2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " samples (expected application/x-media3-cues)."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroidx/media3/common/util/Assertions;->checkState(ZLjava/lang/Object;)V

    return-void
.end method

.method public final B()J
    .locals 4

    iget v0, p0, Lx92;->B:I

    const/4 v1, -0x1

    const-wide v2, 0x7fffffffffffffffL

    if-ne v0, v1, :cond_0

    return-wide v2

    :cond_0
    iget-object v0, p0, Lx92;->z:Lav;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget v0, p0, Lx92;->B:I

    iget-object v1, p0, Lx92;->z:Lav;

    invoke-virtual {v1}, Lav;->d()I

    move-result v1

    if-lt v0, v1, :cond_1

    return-wide v2

    :cond_1
    iget-object v0, p0, Lx92;->z:Lav;

    iget v1, p0, Lx92;->B:I

    invoke-virtual {v0, v1}, Lav;->c(I)J

    move-result-wide v0

    return-wide v0
.end method

.method public final C(J)J
    .locals 7

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, p1, v0

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_0

    move v2, v4

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-wide v5, p0, Lx92;->I:J

    cmp-long v0, v5, v0

    if-eqz v0, :cond_1

    move v3, v4

    :cond_1
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-wide v0, p0, Lx92;->I:J

    sub-long/2addr p1, v0

    return-wide p1
.end method

.method public final D()V
    .locals 6

    const/4 v0, 0x1

    iput-boolean v0, p0, Lx92;->v:Z

    iget-object v1, p0, Lx92;->H:Landroidx/media3/common/Format;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/Format;

    iget-object v2, p0, Lx92;->u:LR22;

    check-cast v2, LQ22;

    iget-object v2, v2, LQ22;->a:Ljava/lang/Object;

    check-cast v2, LRP;

    iget-object v3, v1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v4

    const/4 v5, -0x1

    sparse-switch v4, :sswitch_data_0

    :goto_0
    move v0, v5

    goto :goto_1

    :sswitch_0
    const-string v0, "application/cea-708"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    goto :goto_1

    :sswitch_1
    const-string v4, "application/cea-608"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_0

    :sswitch_2
    const-string v0, "application/x-mp4-cea-608"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :cond_2
    :goto_1
    packed-switch v0, :pswitch_data_0

    goto :goto_2

    :pswitch_0
    new-instance v0, LYu;

    iget v2, v1, Landroidx/media3/common/Format;->accessibilityChannel:I

    iget-object v1, v1, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-direct {v0, v2, v1}, LYu;-><init>(ILjava/util/List;)V

    goto :goto_3

    :pswitch_1
    new-instance v0, LUu;

    iget v1, v1, Landroidx/media3/common/Format;->accessibilityChannel:I

    invoke-direct {v0, v3, v1}, LUu;-><init>(Ljava/lang/String;I)V

    goto :goto_3

    :cond_3
    :goto_2
    invoke-virtual {v2, v1}, LRP;->c(Landroidx/media3/common/Format;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {v2, v1}, LRP;->a(Landroidx/media3/common/Format;)LX22;

    move-result-object v0

    new-instance v1, LQQ;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Decoder"

    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    invoke-direct {v1, v0}, LQQ;-><init>(LX22;)V

    move-object v0, v1

    :goto_3
    iput-object v0, p0, Lx92;->x:LP22;

    iget-wide v1, p0, LIm;->l:J

    invoke-interface {v0, v1, v2}, LHM;->d(J)V

    return-void

    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Attempted to create decoder for unsupported MIME type: "

    invoke-static {v1, v3}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :sswitch_data_0
    .sparse-switch
        0x37713300 -> :sswitch_2
        0x5d578071 -> :sswitch_1
        0x5d578432 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final E()V
    .locals 2

    const/4 v0, 0x0

    iput-object v0, p0, Lx92;->y:LU22;

    const/4 v1, -0x1

    iput v1, p0, Lx92;->B:I

    iget-object v1, p0, Lx92;->z:Lav;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LKM;->u()V

    iput-object v0, p0, Lx92;->z:Lav;

    :cond_0
    iget-object v1, p0, Lx92;->A:Lav;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LKM;->u()V

    iput-object v0, p0, Lx92;->A:Lav;

    :cond_1
    return-void
.end method

.method public final e(Landroidx/media3/common/Format;)I
    .locals 3

    iget-object v0, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v1, "application/x-media3-cues"

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-object v0, p0, Lx92;->u:LR22;

    check-cast v0, LQ22;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    iget-object v0, v0, LQ22;->a:Ljava/lang/Object;

    check-cast v0, LRP;

    invoke-virtual {v0, p1}, LRP;->c(Landroidx/media3/common/Format;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "application/cea-608"

    invoke-static {v2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "application/x-mp4-cea-608"

    invoke-static {v2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "application/cea-708"

    invoke-static {v2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {p1}, Landroidx/media3/common/MimeTypes;->isText(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    invoke-static {p1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_1
    invoke-static {v1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_2
    :goto_0
    iget p1, p1, Landroidx/media3/common/Format;->cryptoType:I

    if-nez p1, :cond_3

    const/4 p1, 0x4

    goto :goto_1

    :cond_3
    const/4 p1, 0x2

    :goto_1
    invoke-static {p1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    const-string v0, "TextRenderer"

    return-object v0
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 3

    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/common/text/CueGroup;

    iget-object v0, p1, Landroidx/media3/common/text/CueGroup;->cues:Lns0;

    iget-object v2, p0, Lx92;->D:Lo92;

    invoke-interface {v2, v0}, Lo92;->onCues(Ljava/util/List;)V

    invoke-interface {v2, p1}, Lo92;->onCues(Landroidx/media3/common/text/CueGroup;)V

    return v1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method public final isEnded()Z
    .locals 1

    iget-boolean v0, p0, Lx92;->G:Z

    return v0
.end method

.method public final isReady()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final j(JJ)V
    .locals 19

    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    iget-boolean v0, v1, LIm;->n:Z

    const/4 v4, 0x1

    if-eqz v0, :cond_0

    iget-wide v5, v1, Lx92;->K:J

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v5, v7

    if-eqz v0, :cond_0

    cmp-long v0, v2, v5

    if-ltz v0, :cond_0

    invoke-virtual {v1}, Lx92;->E()V

    iput-boolean v4, v1, Lx92;->G:Z

    :cond_0
    iget-boolean v0, v1, Lx92;->G:Z

    if-eqz v0, :cond_1

    goto/16 :goto_10

    :cond_1
    iget-object v0, v1, Lx92;->H:Landroidx/media3/common/Format;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Format;

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v5, "application/x-media3-cues"

    invoke-static {v0, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    iget-object v5, v1, Lx92;->D:Lo92;

    iget-object v6, v1, Lx92;->C:Landroid/os/Handler;

    const/4 v7, 0x4

    const/4 v8, -0x4

    iget-object v9, v1, Lx92;->E:Lgz2;

    const/4 v10, 0x0

    if-eqz v0, :cond_9

    iget-object v0, v1, Lx92;->t:LTH;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v0, v1, Lx92;->F:Z

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, v1, Lx92;->s:LJM;

    invoke-virtual {v1, v9, v0, v10}, LIm;->x(Lgz2;LJM;I)I

    move-result v9

    if-eq v9, v8, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v0, v7}, LWi;->i(I)Z

    move-result v7

    if-eqz v7, :cond_4

    iput-boolean v4, v1, Lx92;->F:Z

    goto :goto_0

    :cond_4
    invoke-virtual {v0}, LJM;->w()V

    iget-object v7, v0, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/nio/ByteBuffer;

    iget-wide v13, v0, LJM;->g:J

    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v8

    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result v9

    invoke-virtual {v7}, Ljava/nio/Buffer;->limit()I

    move-result v7

    iget-object v11, v1, Lx92;->r:LY81;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v11

    invoke-virtual {v11, v8, v9, v7}, Landroid/os/Parcel;->unmarshall([BII)V

    invoke-virtual {v11, v10}, Landroid/os/Parcel;->setDataPosition(I)V

    const-class v7, Landroid/os/Bundle;

    invoke-virtual {v7}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v7

    invoke-virtual {v11, v7}, Landroid/os/Parcel;->readBundle(Ljava/lang/ClassLoader;)Landroid/os/Bundle;

    move-result-object v7

    invoke-virtual {v11}, Landroid/os/Parcel;->recycle()V

    const-string v8, "c"

    invoke-virtual {v7, v8}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v8

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/ArrayList;

    new-instance v11, LUH;

    new-instance v9, LJr;

    const/4 v10, 0x2

    invoke-direct {v9, v10}, LJr;-><init>(I)V

    invoke-static {v9, v8}, Landroidx/media3/common/util/BundleCollectionUtil;->fromBundleList(LDe0;Ljava/util/List;)Lns0;

    move-result-object v12

    const-string v8, "d"

    invoke-virtual {v7, v8}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v15

    invoke-direct/range {v11 .. v16}, LUH;-><init>(Ljava/util/List;JJ)V

    invoke-virtual {v0}, LJM;->t()V

    iget-object v0, v1, Lx92;->t:LTH;

    invoke-interface {v0, v11, v2, v3}, LTH;->c(LUH;J)Z

    move-result v10

    :goto_0
    iget-object v0, v1, Lx92;->t:LTH;

    iget-wide v7, v1, Lx92;->J:J

    invoke-interface {v0, v7, v8}, LTH;->j(J)J

    move-result-wide v7

    const-wide/high16 v11, -0x8000000000000000L

    cmp-long v0, v7, v11

    if-nez v0, :cond_5

    iget-boolean v9, v1, Lx92;->F:Z

    if-eqz v9, :cond_5

    if-nez v10, :cond_5

    iput-boolean v4, v1, Lx92;->G:Z

    :cond_5
    if-eqz v0, :cond_6

    cmp-long v0, v7, v2

    if-gtz v0, :cond_6

    move v10, v4

    :cond_6
    if-eqz v10, :cond_8

    iget-object v0, v1, Lx92;->t:LTH;

    invoke-interface {v0, v2, v3}, LTH;->e(J)Lns0;

    move-result-object v0

    iget-object v7, v1, Lx92;->t:LTH;

    invoke-interface {v7, v2, v3}, LTH;->g(J)J

    move-result-wide v7

    new-instance v9, Landroidx/media3/common/text/CueGroup;

    invoke-virtual {v1, v7, v8}, Lx92;->C(J)J

    move-result-wide v10

    invoke-direct {v9, v0, v10, v11}, Landroidx/media3/common/text/CueGroup;-><init>(Ljava/util/List;J)V

    if-eqz v6, :cond_7

    invoke-virtual {v6, v4, v9}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    goto :goto_1

    :cond_7
    iget-object v0, v9, Landroidx/media3/common/text/CueGroup;->cues:Lns0;

    invoke-interface {v5, v0}, Lo92;->onCues(Ljava/util/List;)V

    invoke-interface {v5, v9}, Lo92;->onCues(Landroidx/media3/common/text/CueGroup;)V

    :goto_1
    iget-object v0, v1, Lx92;->t:LTH;

    invoke-interface {v0, v7, v8}, LTH;->m(J)V

    :cond_8
    iput-wide v2, v1, Lx92;->J:J

    return-void

    :cond_9
    invoke-virtual {v1}, Lx92;->A()V

    iput-wide v2, v1, Lx92;->J:J

    iget-object v0, v1, Lx92;->A:Lav;

    const-string v11, "Subtitle decoding failed. streamFormat="

    const-string v12, "TextRenderer"

    const/4 v13, 0x0

    if-nez v0, :cond_b

    iget-object v0, v1, Lx92;->x:LP22;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP22;

    invoke-interface {v0, v2, v3}, LP22;->a(J)V

    :try_start_0
    iget-object v0, v1, Lx92;->x:LP22;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP22;

    invoke-interface {v0}, LHM;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lav;

    iput-object v0, v1, Lx92;->A:Lav;
    :try_end_0
    .catch Landroidx/media3/extractor/text/SubtitleDecoderException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v1, Lx92;->H:Landroidx/media3/common/Format;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v12, v2, v0}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Landroidx/media3/common/text/CueGroup;

    sget-object v2, LgG1;->e:LgG1;

    iget-wide v7, v1, Lx92;->J:J

    invoke-virtual {v1, v7, v8}, Lx92;->C(J)J

    move-result-wide v7

    invoke-direct {v0, v2, v7, v8}, Landroidx/media3/common/text/CueGroup;-><init>(Ljava/util/List;J)V

    if-eqz v6, :cond_a

    invoke-virtual {v6, v4, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    goto :goto_2

    :cond_a
    iget-object v2, v0, Landroidx/media3/common/text/CueGroup;->cues:Lns0;

    invoke-interface {v5, v2}, Lo92;->onCues(Ljava/util/List;)V

    invoke-interface {v5, v0}, Lo92;->onCues(Landroidx/media3/common/text/CueGroup;)V

    :goto_2
    invoke-virtual {v1}, Lx92;->E()V

    iget-object v0, v1, Lx92;->x:LP22;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP22;

    invoke-interface {v0}, LHM;->release()V

    iput-object v13, v1, Lx92;->x:LP22;

    iput v10, v1, Lx92;->w:I

    invoke-virtual {v1}, Lx92;->D()V

    goto/16 :goto_10

    :cond_b
    :goto_3
    iget v0, v1, LIm;->h:I

    const/4 v14, 0x2

    if-eq v0, v14, :cond_c

    goto/16 :goto_10

    :cond_c
    iget-object v0, v1, Lx92;->z:Lav;

    if-eqz v0, :cond_d

    invoke-virtual {v1}, Lx92;->B()J

    move-result-wide v15

    move v0, v10

    :goto_4
    cmp-long v15, v15, v2

    if-gtz v15, :cond_e

    iget v0, v1, Lx92;->B:I

    add-int/2addr v0, v4

    iput v0, v1, Lx92;->B:I

    invoke-virtual {v1}, Lx92;->B()J

    move-result-wide v15

    move v0, v4

    goto :goto_4

    :cond_d
    move v0, v10

    :cond_e
    iget-object v15, v1, Lx92;->A:Lav;

    if-eqz v15, :cond_f

    invoke-virtual {v15, v7}, LWi;->i(I)Z

    move-result v16

    if-eqz v16, :cond_11

    if-nez v0, :cond_f

    invoke-virtual {v1}, Lx92;->B()J

    move-result-wide v15

    const-wide v17, 0x7fffffffffffffffL

    cmp-long v15, v15, v17

    if-nez v15, :cond_f

    iget v15, v1, Lx92;->w:I

    if-ne v15, v14, :cond_10

    invoke-virtual {v1}, Lx92;->E()V

    iget-object v15, v1, Lx92;->x:LP22;

    invoke-static {v15}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LP22;

    invoke-interface {v15}, LHM;->release()V

    iput-object v13, v1, Lx92;->x:LP22;

    iput v10, v1, Lx92;->w:I

    invoke-virtual {v1}, Lx92;->D()V

    :cond_f
    :goto_5
    move-object/from16 v16, v9

    goto :goto_6

    :cond_10
    invoke-virtual {v1}, Lx92;->E()V

    iput-boolean v4, v1, Lx92;->G:Z

    goto :goto_5

    :cond_11
    move-object/from16 v16, v9

    iget-wide v8, v15, LKM;->c:J

    cmp-long v8, v8, v2

    if-gtz v8, :cond_13

    iget-object v0, v1, Lx92;->z:Lav;

    if-eqz v0, :cond_12

    invoke-virtual {v0}, LKM;->u()V

    :cond_12
    invoke-virtual {v15, v2, v3}, Lav;->a(J)I

    move-result v0

    iput v0, v1, Lx92;->B:I

    iput-object v15, v1, Lx92;->z:Lav;

    iput-object v13, v1, Lx92;->A:Lav;

    move v0, v4

    :cond_13
    :goto_6
    if-eqz v0, :cond_18

    iget-object v0, v1, Lx92;->z:Lav;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v1, Lx92;->z:Lav;

    invoke-virtual {v0, v2, v3}, Lav;->a(J)I

    move-result v0

    if-eqz v0, :cond_16

    iget-object v8, v1, Lx92;->z:Lav;

    invoke-virtual {v8}, Lav;->d()I

    move-result v8

    if-nez v8, :cond_14

    goto :goto_7

    :cond_14
    const/4 v8, -0x1

    if-ne v0, v8, :cond_15

    iget-object v0, v1, Lx92;->z:Lav;

    invoke-virtual {v0}, Lav;->d()I

    move-result v8

    sub-int/2addr v8, v4

    invoke-virtual {v0, v8}, Lav;->c(I)J

    move-result-wide v8

    goto :goto_8

    :cond_15
    iget-object v8, v1, Lx92;->z:Lav;

    sub-int/2addr v0, v4

    invoke-virtual {v8, v0}, Lav;->c(I)J

    move-result-wide v8

    goto :goto_8

    :cond_16
    :goto_7
    iget-object v0, v1, Lx92;->z:Lav;

    iget-wide v8, v0, LKM;->c:J

    :goto_8
    invoke-virtual {v1, v8, v9}, Lx92;->C(J)J

    move-result-wide v8

    new-instance v0, Landroidx/media3/common/text/CueGroup;

    iget-object v15, v1, Lx92;->z:Lav;

    invoke-virtual {v15, v2, v3}, Lav;->b(J)Ljava/util/List;

    move-result-object v2

    invoke-direct {v0, v2, v8, v9}, Landroidx/media3/common/text/CueGroup;-><init>(Ljava/util/List;J)V

    if-eqz v6, :cond_17

    invoke-virtual {v6, v4, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    goto :goto_9

    :cond_17
    iget-object v2, v0, Landroidx/media3/common/text/CueGroup;->cues:Lns0;

    invoke-interface {v5, v2}, Lo92;->onCues(Ljava/util/List;)V

    invoke-interface {v5, v0}, Lo92;->onCues(Landroidx/media3/common/text/CueGroup;)V

    :cond_18
    :goto_9
    iget v0, v1, Lx92;->w:I

    if-ne v0, v14, :cond_19

    goto/16 :goto_10

    :cond_19
    :goto_a
    :try_start_1
    iget-boolean v0, v1, Lx92;->F:Z

    if-nez v0, :cond_22

    iget-object v0, v1, Lx92;->y:LU22;

    if-nez v0, :cond_1b

    iget-object v0, v1, Lx92;->x:LP22;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP22;

    invoke-interface {v0}, LHM;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LU22;

    if-nez v0, :cond_1a

    goto/16 :goto_10

    :cond_1a
    iput-object v0, v1, Lx92;->y:LU22;

    goto :goto_b

    :catch_1
    move-exception v0

    goto :goto_e

    :cond_1b
    :goto_b
    iget v2, v1, Lx92;->w:I

    if-ne v2, v4, :cond_1c

    iput v7, v0, LWi;->b:I

    iget-object v2, v1, Lx92;->x:LP22;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LP22;

    invoke-interface {v2, v0}, LHM;->c(LU22;)V

    iput-object v13, v1, Lx92;->y:LU22;

    iput v14, v1, Lx92;->w:I

    return-void

    :cond_1c
    move-object/from16 v2, v16

    invoke-virtual {v1, v2, v0, v10}, LIm;->x(Lgz2;LJM;I)I

    move-result v3

    const/4 v8, -0x4

    if-ne v3, v8, :cond_1f

    invoke-virtual {v0, v7}, LWi;->i(I)Z

    move-result v3

    if-eqz v3, :cond_1d

    iput-boolean v4, v1, Lx92;->F:Z

    iput-boolean v10, v1, Lx92;->v:Z

    goto :goto_c

    :cond_1d
    iget-object v3, v2, Lgz2;->c:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/common/Format;

    if-nez v3, :cond_1e

    goto :goto_10

    :cond_1e
    iget-wide v7, v3, Landroidx/media3/common/Format;->subsampleOffsetUs:J

    iput-wide v7, v0, LU22;->j:J

    invoke-virtual {v0}, LJM;->w()V

    iget-boolean v3, v1, Lx92;->v:Z

    invoke-virtual {v0, v4}, LWi;->i(I)Z

    move-result v7

    xor-int/2addr v7, v4

    and-int/2addr v3, v7

    iput-boolean v3, v1, Lx92;->v:Z

    :goto_c
    iget-boolean v3, v1, Lx92;->v:Z

    if-nez v3, :cond_20

    iget-object v3, v1, Lx92;->x:LP22;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LP22;

    invoke-interface {v3, v0}, LHM;->c(LU22;)V

    iput-object v13, v1, Lx92;->y:LU22;
    :try_end_1
    .catch Landroidx/media3/extractor/text/SubtitleDecoderException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_d

    :cond_1f
    const/4 v0, -0x3

    if-ne v3, v0, :cond_20

    goto :goto_10

    :cond_20
    :goto_d
    move-object/from16 v16, v2

    const/4 v7, 0x4

    goto :goto_a

    :goto_e
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v1, Lx92;->H:Landroidx/media3/common/Format;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v12, v2, v0}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Landroidx/media3/common/text/CueGroup;

    sget-object v2, LgG1;->e:LgG1;

    iget-wide v7, v1, Lx92;->J:J

    invoke-virtual {v1, v7, v8}, Lx92;->C(J)J

    move-result-wide v7

    invoke-direct {v0, v2, v7, v8}, Landroidx/media3/common/text/CueGroup;-><init>(Ljava/util/List;J)V

    if-eqz v6, :cond_21

    invoke-virtual {v6, v4, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    goto :goto_f

    :cond_21
    iget-object v2, v0, Landroidx/media3/common/text/CueGroup;->cues:Lns0;

    invoke-interface {v5, v2}, Lo92;->onCues(Ljava/util/List;)V

    invoke-interface {v5, v0}, Lo92;->onCues(Landroidx/media3/common/text/CueGroup;)V

    :goto_f
    invoke-virtual {v1}, Lx92;->E()V

    iget-object v0, v1, Lx92;->x:LP22;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP22;

    invoke-interface {v0}, LHM;->release()V

    iput-object v13, v1, Lx92;->x:LP22;

    iput v10, v1, Lx92;->w:I

    invoke-virtual {v1}, Lx92;->D()V

    :cond_22
    :goto_10
    return-void
.end method

.method public final p()V
    .locals 7

    const/4 v0, 0x0

    iput-object v0, p0, Lx92;->H:Landroidx/media3/common/Format;

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, Lx92;->K:J

    new-instance v3, Landroidx/media3/common/text/CueGroup;

    sget-object v4, LgG1;->e:LgG1;

    iget-wide v5, p0, Lx92;->J:J

    invoke-virtual {p0, v5, v6}, Lx92;->C(J)J

    move-result-wide v5

    invoke-direct {v3, v4, v5, v6}, Landroidx/media3/common/text/CueGroup;-><init>(Ljava/util/List;J)V

    iget-object v4, p0, Lx92;->C:Landroid/os/Handler;

    if-eqz v4, :cond_0

    const/4 v5, 0x1

    invoke-virtual {v4, v5, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v3

    invoke-virtual {v3}, Landroid/os/Message;->sendToTarget()V

    goto :goto_0

    :cond_0
    iget-object v4, v3, Landroidx/media3/common/text/CueGroup;->cues:Lns0;

    iget-object v5, p0, Lx92;->D:Lo92;

    invoke-interface {v5, v4}, Lo92;->onCues(Ljava/util/List;)V

    invoke-interface {v5, v3}, Lo92;->onCues(Landroidx/media3/common/text/CueGroup;)V

    :goto_0
    iput-wide v1, p0, Lx92;->I:J

    iput-wide v1, p0, Lx92;->J:J

    iget-object v1, p0, Lx92;->x:LP22;

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Lx92;->E()V

    iget-object v1, p0, Lx92;->x:LP22;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LP22;

    invoke-interface {v1}, LHM;->release()V

    iput-object v0, p0, Lx92;->x:LP22;

    const/4 v0, 0x0

    iput v0, p0, Lx92;->w:I

    :cond_1
    return-void
.end method

.method public final r(JZ)V
    .locals 2

    iput-wide p1, p0, Lx92;->J:J

    iget-object p1, p0, Lx92;->t:LTH;

    if-eqz p1, :cond_0

    invoke-interface {p1}, LTH;->clear()V

    :cond_0
    new-instance p1, Landroidx/media3/common/text/CueGroup;

    sget-object p2, LgG1;->e:LgG1;

    iget-wide v0, p0, Lx92;->J:J

    invoke-virtual {p0, v0, v1}, Lx92;->C(J)J

    move-result-wide v0

    invoke-direct {p1, p2, v0, v1}, Landroidx/media3/common/text/CueGroup;-><init>(Ljava/util/List;J)V

    iget-object p2, p0, Lx92;->C:Landroid/os/Handler;

    if-eqz p2, :cond_1

    const/4 p3, 0x1

    invoke-virtual {p2, p3, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    goto :goto_0

    :cond_1
    iget-object p2, p1, Landroidx/media3/common/text/CueGroup;->cues:Lns0;

    iget-object p3, p0, Lx92;->D:Lo92;

    invoke-interface {p3, p2}, Lo92;->onCues(Ljava/util/List;)V

    invoke-interface {p3, p1}, Lo92;->onCues(Landroidx/media3/common/text/CueGroup;)V

    :goto_0
    const/4 p1, 0x0

    iput-boolean p1, p0, Lx92;->F:Z

    iput-boolean p1, p0, Lx92;->G:Z

    const-wide p2, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p2, p0, Lx92;->K:J

    iget-object p2, p0, Lx92;->H:Landroidx/media3/common/Format;

    if-eqz p2, :cond_3

    iget-object p2, p2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string p3, "application/x-media3-cues"

    invoke-static {p2, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    iget p2, p0, Lx92;->w:I

    if-eqz p2, :cond_2

    invoke-virtual {p0}, Lx92;->E()V

    iget-object p2, p0, Lx92;->x:LP22;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LP22;

    invoke-interface {p2}, LHM;->release()V

    const/4 p2, 0x0

    iput-object p2, p0, Lx92;->x:LP22;

    iput p1, p0, Lx92;->w:I

    invoke-virtual {p0}, Lx92;->D()V

    return-void

    :cond_2
    invoke-virtual {p0}, Lx92;->E()V

    iget-object p1, p0, Lx92;->x:LP22;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LP22;

    invoke-interface {p1}, LHM;->flush()V

    iget-wide p2, p0, LIm;->l:J

    invoke-interface {p1, p2, p3}, LHM;->d(J)V

    :cond_3
    return-void
.end method

.method public final w([Landroidx/media3/common/Format;JJ)V
    .locals 0

    iput-wide p4, p0, Lx92;->I:J

    const/4 p2, 0x0

    aget-object p1, p1, p2

    iput-object p1, p0, Lx92;->H:Landroidx/media3/common/Format;

    iget-object p1, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string p2, "application/x-media3-cues"

    invoke-static {p1, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    const/4 p2, 0x1

    if-nez p1, :cond_1

    invoke-virtual {p0}, Lx92;->A()V

    iget-object p1, p0, Lx92;->x:LP22;

    if-eqz p1, :cond_0

    iput p2, p0, Lx92;->w:I

    return-void

    :cond_0
    invoke-virtual {p0}, Lx92;->D()V

    return-void

    :cond_1
    iget-object p1, p0, Lx92;->H:Landroidx/media3/common/Format;

    iget p1, p1, Landroidx/media3/common/Format;->cueReplacementBehavior:I

    if-ne p1, p2, :cond_2

    new-instance p1, LQZ0;

    invoke-direct {p1}, LQZ0;-><init>()V

    goto :goto_0

    :cond_2
    new-instance p1, LK71;

    const/16 p2, 0x1b

    invoke-direct {p1, p2}, LK71;-><init>(I)V

    :goto_0
    iput-object p1, p0, Lx92;->t:LTH;

    return-void
.end method
