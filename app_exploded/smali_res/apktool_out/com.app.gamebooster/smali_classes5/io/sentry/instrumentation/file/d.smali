.class public final Lio/sentry/instrumentation/file/d;
.super Ljava/io/FileInputStream;
.source "SourceFile"


# instance fields
.field public final a:Ljava/io/FileInputStream;

.field public final b:LZU0;


# direct methods
.method public constructor <init>(Lio/sentry/instrumentation/file/b;)V
    .locals 4

    .line 5
    iget-object v0, p1, Lio/sentry/instrumentation/file/b;->d:Ljava/io/Closeable;

    check-cast v0, Ljava/io/FileInputStream;

    .line 6
    :try_start_0
    invoke-virtual {v0}, Ljava/io/FileInputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    invoke-direct {p0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 8
    new-instance v1, LZU0;

    iget-object v2, p1, Lio/sentry/instrumentation/file/b;->b:Lio/sentry/p0;

    iget-object v3, p1, Lio/sentry/instrumentation/file/b;->a:Ljava/io/File;

    iget-object p1, p1, Lio/sentry/instrumentation/file/b;->c:Lio/sentry/U2;

    invoke-direct {v1, v2, v3, p1}, LZU0;-><init>(Lio/sentry/p0;Ljava/io/File;Lio/sentry/U2;)V

    iput-object v1, p0, Lio/sentry/instrumentation/file/d;->b:LZU0;

    .line 9
    iput-object v0, p0, Lio/sentry/instrumentation/file/d;->a:Ljava/io/FileInputStream;

    return-void

    .line 10
    :catch_0
    new-instance p1, Ljava/io/FileNotFoundException;

    const-string v0, "No file descriptor"

    invoke-direct {p1, v0}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lio/sentry/instrumentation/file/b;Ljava/io/FileDescriptor;)V
    .locals 3

    .line 2
    invoke-direct {p0, p2}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 3
    new-instance p2, LZU0;

    iget-object v0, p1, Lio/sentry/instrumentation/file/b;->b:Lio/sentry/p0;

    iget-object v1, p1, Lio/sentry/instrumentation/file/b;->a:Ljava/io/File;

    iget-object v2, p1, Lio/sentry/instrumentation/file/b;->c:Lio/sentry/U2;

    invoke-direct {p2, v0, v1, v2}, LZU0;-><init>(Lio/sentry/p0;Ljava/io/File;Lio/sentry/U2;)V

    iput-object p2, p0, Lio/sentry/instrumentation/file/d;->b:LZU0;

    .line 4
    iget-object p1, p1, Lio/sentry/instrumentation/file/b;->d:Ljava/io/Closeable;

    check-cast p1, Ljava/io/FileInputStream;

    iput-object p1, p0, Lio/sentry/instrumentation/file/d;->a:Ljava/io/FileInputStream;

    return-void
.end method

.method public constructor <init>(Ljava/io/File;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {v0, p1}, Lio/sentry/instrumentation/file/d;->c(Ljava/io/FileInputStream;Ljava/io/File;)Lio/sentry/instrumentation/file/b;

    move-result-object p1

    invoke-direct {p0, p1}, Lio/sentry/instrumentation/file/d;-><init>(Lio/sentry/instrumentation/file/b;)V

    return-void
.end method

.method public static c(Ljava/io/FileInputStream;Ljava/io/File;)Lio/sentry/instrumentation/file/b;
    .locals 3

    sget-boolean v0, Lio/sentry/util/k;->a:Z

    if-eqz v0, :cond_0

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->l()Lio/sentry/r0;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->c()Lio/sentry/p0;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    const-string v1, "file.read"

    invoke-interface {v0, v1}, Lio/sentry/p0;->i(Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-nez p0, :cond_2

    new-instance p0, Ljava/io/FileInputStream;

    invoke-direct {p0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    :cond_2
    new-instance v1, Lio/sentry/instrumentation/file/b;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v2

    invoke-interface {v2}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v2

    invoke-direct {v1, p1, v0, p0, v2}, Lio/sentry/instrumentation/file/b;-><init>(Ljava/io/File;Lio/sentry/p0;Ljava/io/Closeable;Lio/sentry/U2;)V

    return-object v1
.end method


# virtual methods
.method public final close()V
    .locals 2

    iget-object v0, p0, Lio/sentry/instrumentation/file/d;->b:LZU0;

    iget-object v1, p0, Lio/sentry/instrumentation/file/d;->a:Ljava/io/FileInputStream;

    invoke-virtual {v0, v1}, LZU0;->d(Ljava/io/Closeable;)V

    invoke-super {p0}, Ljava/io/FileInputStream;->close()V

    return-void
.end method

.method public final read()I
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 2
    new-instance v1, Lio/sentry/android/core/g;

    const/4 v2, 0x6

    invoke-direct {v1, v2, p0, v0}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v2, p0, Lio/sentry/instrumentation/file/d;->b:LZU0;

    invoke-virtual {v2, v1}, LZU0;->l(Lio/sentry/instrumentation/file/a;)Ljava/lang/Object;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    return v0
.end method

.method public final read([B)I
    .locals 2

    .line 4
    new-instance v0, Lio/sentry/android/core/g;

    const/4 v1, 0x5

    invoke-direct {v0, v1, p0, p1}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, Lio/sentry/instrumentation/file/d;->b:LZU0;

    invoke-virtual {p1, v0}, LZU0;->l(Lio/sentry/instrumentation/file/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1
.end method

.method public final read([BII)I
    .locals 6

    .line 5
    new-instance v0, Lio/sentry/instrumentation/file/c;

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move v4, p3

    invoke-direct/range {v0 .. v5}, Lio/sentry/instrumentation/file/c;-><init>(Ljava/io/Closeable;[BIII)V

    iget-object p1, v1, Lio/sentry/instrumentation/file/d;->b:LZU0;

    invoke-virtual {p1, v0}, LZU0;->l(Lio/sentry/instrumentation/file/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1
.end method

.method public final skip(J)J
    .locals 1

    new-instance v0, LIN0;

    invoke-direct {v0, p0, p1, p2}, LIN0;-><init>(Ljava/lang/Object;J)V

    iget-object p1, p0, Lio/sentry/instrumentation/file/d;->b:LZU0;

    invoke-virtual {p1, v0}, LZU0;->l(Lio/sentry/instrumentation/file/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide p1

    return-wide p1
.end method
