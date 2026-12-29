.class public final Lio/sentry/instrumentation/file/e;
.super Ljava/io/FileOutputStream;
.source "SourceFile"


# instance fields
.field public final a:Ljava/io/FileOutputStream;

.field public final b:LZU0;


# direct methods
.method public constructor <init>(Lio/sentry/instrumentation/file/b;)V
    .locals 4

    iget-object v0, p1, Lio/sentry/instrumentation/file/b;->d:Ljava/io/Closeable;

    check-cast v0, Ljava/io/FileOutputStream;

    :try_start_0
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-direct {p0, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V

    new-instance v1, LZU0;

    iget-object v2, p1, Lio/sentry/instrumentation/file/b;->b:Lio/sentry/p0;

    iget-object v3, p1, Lio/sentry/instrumentation/file/b;->a:Ljava/io/File;

    iget-object p1, p1, Lio/sentry/instrumentation/file/b;->c:Lio/sentry/U2;

    invoke-direct {v1, v2, v3, p1}, LZU0;-><init>(Lio/sentry/p0;Ljava/io/File;Lio/sentry/U2;)V

    iput-object v1, p0, Lio/sentry/instrumentation/file/e;->b:LZU0;

    iput-object v0, p0, Lio/sentry/instrumentation/file/e;->a:Ljava/io/FileOutputStream;

    return-void

    :catch_0
    new-instance p1, Ljava/io/FileNotFoundException;

    const-string v0, "No file descriptor"

    invoke-direct {p1, v0}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static c(Ljava/io/File;Ljava/io/FileOutputStream;Z)Lio/sentry/instrumentation/file/b;
    .locals 2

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

    const-string v1, "file.write"

    invoke-interface {v0, v1}, Lio/sentry/p0;->i(Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-nez p1, :cond_2

    new-instance p1, Ljava/io/FileOutputStream;

    invoke-direct {p1, p0, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    :cond_2
    new-instance p2, Lio/sentry/instrumentation/file/b;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-direct {p2, p0, v0, p1, v1}, Lio/sentry/instrumentation/file/b;-><init>(Ljava/io/File;Lio/sentry/p0;Ljava/io/Closeable;Lio/sentry/U2;)V

    return-object p2
.end method


# virtual methods
.method public final close()V
    .locals 2

    iget-object v0, p0, Lio/sentry/instrumentation/file/e;->b:LZU0;

    iget-object v1, p0, Lio/sentry/instrumentation/file/e;->a:Ljava/io/FileOutputStream;

    invoke-virtual {v0, v1}, LZU0;->d(Ljava/io/Closeable;)V

    invoke-super {p0}, Ljava/io/FileOutputStream;->close()V

    return-void
.end method

.method public final write(I)V
    .locals 2

    .line 1
    new-instance v0, Lbl1;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p1, v1}, Lbl1;-><init>(Ljava/lang/Object;II)V

    iget-object p1, p0, Lio/sentry/instrumentation/file/e;->b:LZU0;

    invoke-virtual {p1, v0}, LZU0;->l(Lio/sentry/instrumentation/file/a;)Ljava/lang/Object;

    return-void
.end method

.method public final write([B)V
    .locals 2

    .line 2
    new-instance v0, Lio/sentry/android/core/g;

    const/4 v1, 0x7

    invoke-direct {v0, v1, p0, p1}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, Lio/sentry/instrumentation/file/e;->b:LZU0;

    invoke-virtual {p1, v0}, LZU0;->l(Lio/sentry/instrumentation/file/a;)Ljava/lang/Object;

    return-void
.end method

.method public final write([BII)V
    .locals 6

    .line 3
    new-instance v0, Lio/sentry/instrumentation/file/c;

    const/4 v5, 0x1

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move v4, p3

    invoke-direct/range {v0 .. v5}, Lio/sentry/instrumentation/file/c;-><init>(Ljava/io/Closeable;[BIII)V

    iget-object p1, v1, Lio/sentry/instrumentation/file/e;->b:LZU0;

    invoke-virtual {p1, v0}, LZU0;->l(Lio/sentry/instrumentation/file/a;)Ljava/lang/Object;

    return-void
.end method
