.class public final LyN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/LongUnaryOperator;


# static fields
.field public static final c:LO5;


# instance fields
.field public a:Ljava/util/concurrent/atomic/AtomicInteger;

.field public b:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LO5;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, LO5;-><init>(I)V

    sput-object v0, LyN;->c:LO5;

    return-void
.end method


# virtual methods
.method public final applyAsLong(J)J
    .locals 3

    iget-object v0, p0, LyN;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-wide v1, p0, LyN;->b:J

    cmp-long v1, p1, v1

    if-lez v1, :cond_0

    iput-wide p1, p0, LyN;->b:J

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p1

    :goto_0
    int-to-long p1, p1

    return-wide p1

    :cond_0
    iput-wide p1, p0, LyN;->b:J

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result p1

    const/16 p2, 0x3fff

    if-le p1, p2, :cond_1

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    :cond_1
    new-instance p1, LxN;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LxN;-><init>(I)V

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->updateAndGet(Ljava/util/function/IntUnaryOperator;)I

    move-result p1

    goto :goto_0
.end method
