.class public final Lan2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LwC;

.field public final b:LVm2;

.field public final c:LBU;

.field public final d:Landroidx/media3/common/util/TimedValueQueue;

.field public final e:Landroidx/media3/common/util/TimedValueQueue;

.field public final f:Landroidx/media3/common/util/LongArrayQueue;

.field public g:Landroidx/media3/common/VideoSize;

.field public h:Landroidx/media3/common/VideoSize;

.field public i:J

.field public j:J


# direct methods
.method public constructor <init>(LwC;LVm2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lan2;->a:LwC;

    iput-object p2, p0, Lan2;->b:LVm2;

    new-instance p1, LBU;

    invoke-direct {p1}, LBU;-><init>()V

    iput-object p1, p0, Lan2;->c:LBU;

    new-instance p1, Landroidx/media3/common/util/TimedValueQueue;

    invoke-direct {p1}, Landroidx/media3/common/util/TimedValueQueue;-><init>()V

    iput-object p1, p0, Lan2;->d:Landroidx/media3/common/util/TimedValueQueue;

    new-instance p1, Landroidx/media3/common/util/TimedValueQueue;

    invoke-direct {p1}, Landroidx/media3/common/util/TimedValueQueue;-><init>()V

    iput-object p1, p0, Lan2;->e:Landroidx/media3/common/util/TimedValueQueue;

    new-instance p1, Landroidx/media3/common/util/LongArrayQueue;

    invoke-direct {p1}, Landroidx/media3/common/util/LongArrayQueue;-><init>()V

    iput-object p1, p0, Lan2;->f:Landroidx/media3/common/util/LongArrayQueue;

    sget-object p1, Landroidx/media3/common/VideoSize;->UNKNOWN:Landroidx/media3/common/VideoSize;

    iput-object p1, p0, Lan2;->h:Landroidx/media3/common/VideoSize;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Lan2;->j:J

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    iget-object v0, p0, Lan2;->f:Landroidx/media3/common/util/LongArrayQueue;

    invoke-virtual {v0}, Landroidx/media3/common/util/LongArrayQueue;->clear()V

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lan2;->j:J

    iget-object v0, p0, Lan2;->e:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {v0}, Landroidx/media3/common/util/TimedValueQueue;->size()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-lez v1, :cond_2

    invoke-virtual {v0}, Landroidx/media3/common/util/TimedValueQueue;->size()I

    move-result v1

    if-lez v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    :goto_1
    invoke-virtual {v0}, Landroidx/media3/common/util/TimedValueQueue;->size()I

    move-result v1

    if-le v1, v3, :cond_1

    invoke-virtual {v0}, Landroidx/media3/common/util/TimedValueQueue;->pollFirst()Ljava/lang/Object;

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroidx/media3/common/util/TimedValueQueue;->pollFirst()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v4, 0x0

    invoke-virtual {v0, v4, v5, v1}, Landroidx/media3/common/util/TimedValueQueue;->add(JLjava/lang/Object;)V

    :cond_2
    iget-object v0, p0, Lan2;->g:Landroidx/media3/common/VideoSize;

    iget-object v1, p0, Lan2;->d:Landroidx/media3/common/util/TimedValueQueue;

    if-nez v0, :cond_6

    invoke-virtual {v1}, Landroidx/media3/common/util/TimedValueQueue;->size()I

    move-result v0

    if-lez v0, :cond_5

    invoke-virtual {v1}, Landroidx/media3/common/util/TimedValueQueue;->size()I

    move-result v0

    if-lez v0, :cond_3

    move v2, v3

    :cond_3
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    :goto_2
    invoke-virtual {v1}, Landroidx/media3/common/util/TimedValueQueue;->size()I

    move-result v0

    if-le v0, v3, :cond_4

    invoke-virtual {v1}, Landroidx/media3/common/util/TimedValueQueue;->pollFirst()Ljava/lang/Object;

    goto :goto_2

    :cond_4
    invoke-virtual {v1}, Landroidx/media3/common/util/TimedValueQueue;->pollFirst()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/VideoSize;

    iput-object v0, p0, Lan2;->g:Landroidx/media3/common/VideoSize;

    :cond_5
    return-void

    :cond_6
    invoke-virtual {v1}, Landroidx/media3/common/util/TimedValueQueue;->clear()V

    return-void
.end method
