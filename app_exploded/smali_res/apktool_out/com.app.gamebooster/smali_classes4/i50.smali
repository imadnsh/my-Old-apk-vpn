.class public final Li50;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoL1;


# instance fields
.field public a:I

.field public final synthetic b:Lj50;


# direct methods
.method public constructor <init>(Lj50;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li50;->b:Lj50;

    const/4 p1, 0x0

    iput p1, p0, Li50;->a:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Li50;->b:Lj50;

    iget-object v0, v0, Lj50;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v1, Ljava/io/IOException;

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public final b(Lgz2;LJM;I)I
    .locals 10

    iget-object v0, p0, Li50;->b:Lj50;

    iget-object v1, v0, Lj50;->b:[B

    iget v2, p0, Li50;->a:I

    const/4 v3, -0x4

    const/4 v4, 0x2

    if-ne v2, v4, :cond_0

    const/4 p1, 0x4

    invoke-virtual {p2, p1}, LWi;->e(I)V

    return v3

    :cond_0
    and-int/lit8 v5, p3, 0x2

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-nez v5, :cond_5

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object p1, v0, Lj50;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, -0x3

    return p1

    :cond_2
    array-length p1, v1

    invoke-virtual {p2, v7}, LWi;->e(I)V

    const-wide/16 v8, 0x0

    iput-wide v8, p2, LJM;->g:J

    and-int/lit8 v0, p3, 0x4

    if-nez v0, :cond_3

    invoke-virtual {p2, p1}, LJM;->v(I)V

    iget-object p2, p2, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-virtual {p2, v1, v6, p1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    :cond_3
    and-int/lit8 p1, p3, 0x1

    if-nez p1, :cond_4

    iput v4, p0, Li50;->a:I

    :cond_4
    return v3

    :cond_5
    :goto_0
    iget-object p2, v0, Lj50;->a:LVc2;

    invoke-virtual {p2, v6}, LVc2;->a(I)Landroidx/media3/common/TrackGroup;

    move-result-object p2

    invoke-virtual {p2, v6}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object p2

    iput-object p2, p1, Lgz2;->c:Ljava/lang/Object;

    iput v7, p0, Li50;->a:I

    const/4 p1, -0x5

    return p1
.end method

.method public final c(J)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final isReady()Z
    .locals 1

    iget-object v0, p0, Li50;->b:Lj50;

    iget-object v0, v0, Lj50;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    return v0
.end method
