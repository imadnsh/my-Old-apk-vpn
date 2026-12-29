.class public final Lam1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LeQ0;


# instance fields
.field public final a:J

.field public final b:LSJ;

.field public final c:I

.field public final d:LI02;

.field public final e:LZl1;

.field public volatile f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LOJ;Landroid/net/Uri;LZl1;)V
    .locals 13

    sget-object v6, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    const-string v0, "The uri must be set."

    invoke-static {p2, v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LSJ;

    const-wide/16 v2, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    const-wide/16 v7, 0x0

    const-wide/16 v9, -0x1

    const/4 v11, 0x0

    const/4 v12, 0x1

    move-object v1, p2

    invoke-direct/range {v0 .. v12}, LSJ;-><init>(Landroid/net/Uri;JI[BLjava/util/Map;JJLjava/lang/String;I)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p2, LI02;

    invoke-direct {p2, p1}, LI02;-><init>(LOJ;)V

    iput-object p2, p0, Lam1;->d:LI02;

    iput-object v0, p0, Lam1;->b:LSJ;

    const/4 p1, 0x4

    iput p1, p0, Lam1;->c:I

    move-object/from16 p1, p3

    iput-object p1, p0, Lam1;->e:LZl1;

    sget-object p1, LYP0;->b:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide p1

    iput-wide p1, p0, Lam1;->a:J

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public final load()V
    .locals 3

    iget-object v0, p0, Lam1;->d:LI02;

    const-wide/16 v1, 0x0

    iput-wide v1, v0, LI02;->b:J

    new-instance v0, LPJ;

    iget-object v1, p0, Lam1;->d:LI02;

    iget-object v2, p0, Lam1;->b:LSJ;

    invoke-direct {v0, v1, v2}, LPJ;-><init>(LOJ;LSJ;)V

    :try_start_0
    invoke-virtual {v0}, LPJ;->c()V

    iget-object v1, p0, Lam1;->d:LI02;

    iget-object v1, v1, LI02;->a:LOJ;

    invoke-interface {v1}, LOJ;->getUri()Landroid/net/Uri;

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/Uri;

    iget-object v2, p0, Lam1;->e:LZl1;

    invoke-interface {v2, v1, v0}, LZl1;->a(Landroid/net/Uri;LPJ;)LDk0;

    move-result-object v1

    iput-object v1, p0, Lam1;->f:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    return-void

    :catchall_0
    move-exception v1

    invoke-static {v0}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    throw v1
.end method
