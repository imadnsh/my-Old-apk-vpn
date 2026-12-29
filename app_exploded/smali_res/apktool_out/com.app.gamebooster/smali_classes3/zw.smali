.class public abstract Lzw;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LeQ0;


# instance fields
.field public final a:J

.field public final b:LSJ;

.field public final c:I

.field public final d:Landroidx/media3/common/Format;

.field public final e:I

.field public final f:Ljava/lang/Object;

.field public final g:J

.field public final h:J

.field public final i:LI02;


# direct methods
.method public constructor <init>(LOJ;LSJ;ILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LI02;

    invoke-direct {v0, p1}, LI02;-><init>(LOJ;)V

    iput-object v0, p0, Lzw;->i:LI02;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSJ;

    iput-object p1, p0, Lzw;->b:LSJ;

    iput p3, p0, Lzw;->c:I

    iput-object p4, p0, Lzw;->d:Landroidx/media3/common/Format;

    iput p5, p0, Lzw;->e:I

    iput-object p6, p0, Lzw;->f:Ljava/lang/Object;

    iput-wide p7, p0, Lzw;->g:J

    iput-wide p9, p0, Lzw;->h:J

    sget-object p1, LYP0;->b:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide p1

    iput-wide p1, p0, Lzw;->a:J

    return-void
.end method
