.class public final LQs1;
.super Lokhttp3/RequestBody;
.source "SourceFile"


# instance fields
.field public final c:Lokhttp3/RequestBody;

.field public final d:LQu;

.field public e:J


# direct methods
.method public constructor <init>(Lokhttp3/RequestBody;LQu;)V
    .locals 0

    invoke-direct {p0}, Lokhttp3/RequestBody;-><init>()V

    iput-object p1, p0, LQs1;->c:Lokhttp3/RequestBody;

    iput-object p2, p0, LQs1;->d:LQu;

    return-void
.end method


# virtual methods
.method public final contentLength()J
    .locals 4

    iget-wide v0, p0, LQs1;->e:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object v0, p0, LQs1;->c:Lokhttp3/RequestBody;

    invoke-virtual {v0}, Lokhttp3/RequestBody;->contentLength()J

    move-result-wide v0

    iput-wide v0, p0, LQs1;->e:J

    :cond_0
    iget-wide v0, p0, LQs1;->e:J

    return-wide v0
.end method

.method public final contentType()Lokhttp3/MediaType;
    .locals 1

    iget-object v0, p0, LQs1;->c:Lokhttp3/RequestBody;

    invoke-virtual {v0}, Lokhttp3/RequestBody;->contentType()Lokhttp3/MediaType;

    move-result-object v0

    return-object v0
.end method

.method public final writeTo(Lokio/BufferedSink;)V
    .locals 3

    const-string v0, "sink"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lokio/-DeprecatedUpgrade;->getOkio()Lokio/-DeprecatedOkio;

    move-result-object v0

    invoke-static {}, Lokio/-DeprecatedUpgrade;->getOkio()Lokio/-DeprecatedOkio;

    move-result-object v1

    invoke-interface {p1}, Lokio/BufferedSink;->outputStream()Ljava/io/OutputStream;

    move-result-object p1

    new-instance v2, LPs1;

    invoke-direct {v2, p0, p1}, LPs1;-><init>(LQs1;Ljava/io/OutputStream;)V

    invoke-virtual {v1, v2}, Lokio/-DeprecatedOkio;->sink(Ljava/io/OutputStream;)Lokio/Sink;

    move-result-object p1

    invoke-virtual {v0, p1}, Lokio/-DeprecatedOkio;->buffer(Lokio/Sink;)Lokio/BufferedSink;

    move-result-object p1

    invoke-virtual {p0}, LQs1;->contentLength()J

    iget-object v0, p0, LQs1;->c:Lokhttp3/RequestBody;

    invoke-virtual {v0, p1}, Lokhttp3/RequestBody;->writeTo(Lokio/BufferedSink;)V

    invoke-interface {p1}, Lokio/BufferedSink;->flush()V

    return-void
.end method
