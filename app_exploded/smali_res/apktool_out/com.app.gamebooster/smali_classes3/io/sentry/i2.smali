.class public final Lio/sentry/i2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Ljava/nio/charset/Charset;


# instance fields
.field public final a:Lio/sentry/j2;

.field public final b:Ljava/util/concurrent/Callable;

.field public c:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "UTF-8"

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    sput-object v0, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    return-void
.end method

.method public constructor <init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lio/sentry/i2;->a:Lio/sentry/j2;

    .line 7
    iput-object p2, p0, Lio/sentry/i2;->b:Ljava/util/concurrent/Callable;

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lio/sentry/i2;->c:[B

    return-void
.end method

.method public constructor <init>(Lio/sentry/j2;[B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lio/sentry/i2;->a:Lio/sentry/j2;

    .line 3
    iput-object p2, p0, Lio/sentry/i2;->c:[B

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lio/sentry/i2;->b:Ljava/util/concurrent/Callable;

    return-void
.end method

.method public static a(JJLjava/lang/String;)V
    .locals 1

    cmp-long v0, p0, p2

    if-gtz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Lio/sentry/exception/SentryEnvelopeException;

    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    filled-new-array {p4, p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "Dropping attachment with filename \'%s\', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes."

    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static b(Lio/sentry/n0;Lio/sentry/clientreport/b;)Lio/sentry/i2;
    .locals 9

    const-string v0, "ISerializer is required."

    invoke-static {p0, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lio/sentry/internal/debugmeta/c;

    new-instance v1, Ld9;

    const/16 v2, 0x11

    invoke-direct {v1, v2, p0, p1}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v3, Lio/sentry/j2;

    invoke-static {p1}, Lio/sentry/s2;->resolve(Ljava/lang/Object;)Lio/sentry/s2;

    move-result-object v4

    new-instance v5, Lio/sentry/e2;

    const/16 p0, 0xb

    invoke-direct {v5, v0, p0}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-string v6, "application/json"

    invoke-direct/range {v3 .. v8}, Lio/sentry/j2;-><init>(Lio/sentry/s2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance p0, Lio/sentry/i2;

    new-instance p1, Lio/sentry/e2;

    const/16 v1, 0xc

    invoke-direct {p1, v0, v1}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {p0, v3, p1}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    return-object p0
.end method

.method public static c(Lio/sentry/u1;Lio/sentry/n0;)Lio/sentry/i2;
    .locals 14

    iget-object v0, p0, Lio/sentry/u1;->l:Ljava/io/File;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    new-instance v2, Lio/sentry/internal/debugmeta/c;

    new-instance v3, Lio/sentry/h2;

    invoke-direct {v3, p1, p0, v1, v0}, Lio/sentry/h2;-><init>(Lio/sentry/n0;Lio/sentry/u1;Ljava/util/concurrent/atomic/AtomicReference;Ljava/io/File;)V

    invoke-direct {v2, v3}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v4, Lio/sentry/j2;

    sget-object v5, Lio/sentry/s2;->ProfileChunk:Lio/sentry/s2;

    new-instance v7, Lio/sentry/e2;

    const/4 p1, 0x0

    invoke-direct {v7, v2, p1}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    iget-object v8, p0, Lio/sentry/u1;->k:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v9

    iget-object v11, p0, Lio/sentry/u1;->f:Ljava/lang/String;

    new-instance v13, Lnr;

    const/16 p0, 0xb

    invoke-direct {v13, v1, p0}, Lnr;-><init>(Ljava/lang/Object;I)V

    const/4 v6, -0x1

    const/4 v10, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v4 .. v13}, Lio/sentry/j2;-><init>(Lio/sentry/s2;ILjava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/concurrent/Callable;)V

    new-instance p0, Lio/sentry/i2;

    new-instance p1, Lio/sentry/e2;

    const/4 v0, 0x1

    invoke-direct {p1, v2, v0}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {p0, v4, p1}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    return-object p0

    :cond_1
    :goto_0
    new-instance p0, Lio/sentry/exception/SentryEnvelopeException;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_2
    const-string p1, "null"

    :goto_1
    const-string v0, "Dropping perfetto profile chunk, because the trace file \'"

    const-string v1, "\' doesn\'t exist"

    invoke-static {v0, p1, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static d(Lio/sentry/u1;Lio/sentry/n0;Lio/sentry/e0;)Lio/sentry/i2;
    .locals 11

    iget-object v0, p0, Lio/sentry/u1;->l:Ljava/io/File;

    new-instance v1, Lio/sentry/internal/debugmeta/c;

    new-instance v2, Lio/sentry/h2;

    invoke-direct {v2, v0, p0, p2, p1}, Lio/sentry/h2;-><init>(Ljava/io/File;Lio/sentry/u1;Lio/sentry/e0;Lio/sentry/n0;)V

    invoke-direct {v1, v2}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v3, Lio/sentry/j2;

    sget-object v4, Lio/sentry/s2;->ProfileChunk:Lio/sentry/s2;

    new-instance v5, Lio/sentry/e2;

    const/16 p1, 0x12

    invoke-direct {v5, v1, p1}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p1

    :goto_0
    move-object v7, p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    goto :goto_0

    :goto_1
    iget-object v9, p0, Lio/sentry/u1;->f:Ljava/lang/String;

    const/4 v10, 0x0

    const-string v6, "application-json"

    const/4 v8, 0x0

    invoke-direct/range {v3 .. v10}, Lio/sentry/j2;-><init>(Lio/sentry/s2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    new-instance p0, Lio/sentry/i2;

    new-instance p1, Lio/sentry/e2;

    const/16 p2, 0x13

    invoke-direct {p1, v1, p2}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {p0, v3, p1}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    return-object p0
.end method

.method public static e(Lio/sentry/n0;Lio/sentry/f3;)Lio/sentry/i2;
    .locals 9

    const-string v0, "ISerializer is required."

    invoke-static {p0, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "Session is required."

    invoke-static {p1, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lio/sentry/internal/debugmeta/c;

    new-instance v1, Ld9;

    const/16 v2, 0xe

    invoke-direct {v1, v2, p0, p1}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v3, Lio/sentry/j2;

    sget-object v4, Lio/sentry/s2;->Session:Lio/sentry/s2;

    new-instance v5, Lio/sentry/e2;

    const/4 p0, 0x6

    invoke-direct {v5, v0, p0}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-string v6, "application/json"

    invoke-direct/range {v3 .. v8}, Lio/sentry/j2;-><init>(Lio/sentry/s2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance p0, Lio/sentry/i2;

    new-instance p1, Lio/sentry/e2;

    const/16 v1, 0xe

    invoke-direct {p1, v0, v1}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {p0, v3, p1}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    return-object p0
.end method

.method public static i(Ljava/util/LinkedHashMap;)[B
    .locals 5

    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    :try_start_0
    invoke-interface {p0}, Ljava/util/Map;->size()I

    move-result v1

    or-int/lit16 v1, v1, 0x80

    int-to-byte v1, v1

    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    sget-object v3, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    array-length v3, v2

    const/16 v4, -0x27

    invoke-virtual {v0, v4}, Ljava/io/ByteArrayOutputStream;->write(I)V

    int-to-byte v3, v3

    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    invoke-virtual {v0, v2}, Ljava/io/OutputStream;->write([B)V

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    array-length v2, v1

    const/16 v3, -0x3a

    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    const/4 v3, 0x4

    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    sget-object v4, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/io/OutputStream;->write([B)V

    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V

    return-object p0

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p0
.end method


# virtual methods
.method public final f(Lio/sentry/n0;)Lio/sentry/clientreport/b;
    .locals 4

    iget-object v0, p0, Lio/sentry/i2;->a:Lio/sentry/j2;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lio/sentry/j2;->e:Lio/sentry/s2;

    sget-object v1, Lio/sentry/s2;->ClientReport:Lio/sentry/s2;

    if-eq v0, v1, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/io/BufferedReader;

    new-instance v1, Ljava/io/InputStreamReader;

    new-instance v2, Ljava/io/ByteArrayInputStream;

    invoke-virtual {p0}, Lio/sentry/i2;->g()[B

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    sget-object v3, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-direct {v1, v2, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    :try_start_0
    const-class v1, Lio/sentry/clientreport/b;

    invoke-interface {p1, v0, v1}, Lio/sentry/n0;->d(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/clientreport/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Ljava/io/Reader;->close()V

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    invoke-virtual {v0}, Ljava/io/Reader;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p1

    :cond_1
    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final g()[B
    .locals 1

    iget-object v0, p0, Lio/sentry/i2;->c:[B

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/sentry/i2;->b:Ljava/util/concurrent/Callable;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    iput-object v0, p0, Lio/sentry/i2;->c:[B

    :cond_0
    iget-object v0, p0, Lio/sentry/i2;->c:[B

    return-object v0
.end method

.method public final h(Lio/sentry/n0;)Lio/sentry/protocol/F;
    .locals 4

    iget-object v0, p0, Lio/sentry/i2;->a:Lio/sentry/j2;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lio/sentry/j2;->e:Lio/sentry/s2;

    sget-object v1, Lio/sentry/s2;->Transaction:Lio/sentry/s2;

    if-eq v0, v1, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/io/BufferedReader;

    new-instance v1, Ljava/io/InputStreamReader;

    new-instance v2, Ljava/io/ByteArrayInputStream;

    invoke-virtual {p0}, Lio/sentry/i2;->g()[B

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    sget-object v3, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-direct {v1, v2, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    :try_start_0
    const-class v1, Lio/sentry/protocol/F;

    invoke-interface {p1, v0, v1}, Lio/sentry/n0;->d(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/protocol/F;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Ljava/io/Reader;->close()V

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    invoke-virtual {v0}, Ljava/io/Reader;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p1

    :cond_1
    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method
