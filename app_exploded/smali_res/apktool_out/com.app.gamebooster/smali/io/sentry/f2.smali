.class public final synthetic Lio/sentry/f2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Lio/sentry/n0;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/a;JLio/sentry/n0;Lio/sentry/ILogger;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lio/sentry/f2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/f2;->d:Ljava/lang/Object;

    iput-wide p2, p0, Lio/sentry/f2;->b:J

    iput-object p4, p0, Lio/sentry/f2;->c:Lio/sentry/n0;

    iput-object p5, p0, Lio/sentry/f2;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/io/File;JLio/sentry/x1;Lio/sentry/n0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lio/sentry/f2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/f2;->d:Ljava/lang/Object;

    iput-wide p2, p0, Lio/sentry/f2;->b:J

    iput-object p4, p0, Lio/sentry/f2;->e:Ljava/lang/Object;

    iput-object p5, p0, Lio/sentry/f2;->c:Lio/sentry/n0;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lio/sentry/f2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/f2;->d:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v1, p0, Lio/sentry/f2;->e:Ljava/lang/Object;

    check-cast v1, Lio/sentry/x1;

    iget-object v2, p0, Lio/sentry/f2;->c:Lio/sentry/n0;

    const-string v3, "Failed to serialize profiling trace data\n"

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v4

    iget-wide v5, p0, Lio/sentry/f2;->b:J

    invoke-static {v4, v5, v6}, Lio/sentry/util/b;->r(Ljava/lang/String;J)[B

    move-result-object v4

    invoke-static {v4}, Lio/sentry/config/a;->p([B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_0

    iput-object v4, v1, Lio/sentry/x1;->B:Ljava/lang/String;

    :try_start_0
    iget-object v4, v1, Lio/sentry/x1;->b:Ljava/util/concurrent/Callable;

    invoke-interface {v4}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    iput-object v4, v1, Lio/sentry/x1;->l:Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :try_start_1
    new-instance v4, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v4}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    new-instance v5, Ljava/io/BufferedWriter;

    new-instance v6, Ljava/io/OutputStreamWriter;

    sget-object v7, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-direct {v6, v4, v7}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    const/16 v7, 0x200

    invoke-direct {v5, v6, v7}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-interface {v2, v1, v5}, Lio/sentry/n0;->c(Ljava/lang/Object;Ljava/io/Writer;)V

    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :try_start_4
    invoke-virtual {v5}, Ljava/io/Writer;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    return-object v1

    :catchall_1
    move-exception v1

    goto :goto_4

    :catch_0
    move-exception v1

    goto :goto_3

    :catchall_2
    move-exception v1

    goto :goto_1

    :catchall_3
    move-exception v1

    :try_start_6
    invoke-virtual {v5}, Ljava/io/Writer;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    goto :goto_0

    :catchall_4
    move-exception v2

    :try_start_7
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :goto_1
    :try_start_8
    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    goto :goto_2

    :catchall_5
    move-exception v2

    :try_start_9
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v1
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :goto_3
    :try_start_a
    new-instance v2, Lio/sentry/exception/SentryEnvelopeException;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :goto_4
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    throw v1

    :cond_0
    new-instance v0, Lio/sentry/exception/SentryEnvelopeException;

    const-string v1, "Profiling trace file is empty"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v1, Lio/sentry/exception/SentryEnvelopeException;

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Dropping profiling trace data, because the file \'"

    const-string v3, "\' doesn\'t exists"

    invoke-static {v2, v0, v3}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    iget-object v0, p0, Lio/sentry/f2;->d:Ljava/lang/Object;

    check-cast v0, Lio/sentry/a;

    iget-object v1, p0, Lio/sentry/f2;->e:Ljava/lang/Object;

    check-cast v1, Lio/sentry/ILogger;

    iget-object v2, v0, Lio/sentry/a;->a:[B

    iget-object v3, v0, Lio/sentry/a;->d:Ljava/lang/String;

    iget-wide v4, p0, Lio/sentry/f2;->b:J

    if-eqz v2, :cond_2

    array-length v0, v2

    int-to-long v0, v0

    invoke-static {v0, v1, v4, v5, v3}, Lio/sentry/i2;->a(JJLjava/lang/String;)V

    goto :goto_5

    :cond_2
    iget-object v2, v0, Lio/sentry/a;->b:Lio/sentry/protocol/J;

    if-eqz v2, :cond_3

    iget-object v0, p0, Lio/sentry/f2;->c:Lio/sentry/n0;

    invoke-static {v0, v1, v2}, Lio/sentry/util/d;->c(Lio/sentry/n0;Lio/sentry/ILogger;Lio/sentry/protocol/J;)[B

    move-result-object v2

    if-eqz v2, :cond_4

    array-length v0, v2

    int-to-long v0, v0

    invoke-static {v0, v1, v4, v5, v3}, Lio/sentry/i2;->a(JJLjava/lang/String;)V

    goto :goto_5

    :cond_3
    iget-object v0, v0, Lio/sentry/a;->c:Ljava/util/concurrent/Callable;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, [B

    if-eqz v2, :cond_4

    array-length v0, v2

    int-to-long v0, v0

    invoke-static {v0, v1, v4, v5, v3}, Lio/sentry/i2;->a(JJLjava/lang/String;)V

    :goto_5
    return-object v2

    :cond_4
    new-instance v0, Lio/sentry/exception/SentryEnvelopeException;

    const-string v1, "Couldn\'t attach the attachment "

    const-string v2, ".\nPlease check that either bytes, serializable, path or provider is set."

    invoke-static {v1, v3, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
