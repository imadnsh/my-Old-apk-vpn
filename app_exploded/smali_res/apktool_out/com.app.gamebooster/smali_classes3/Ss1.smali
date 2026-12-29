.class public final LSs1;
.super Lokhttp3/ResponseBody;
.source "SourceFile"


# instance fields
.field public final d:Lokhttp3/ResponseBody;

.field public final e:Lz81;

.field public f:Lokio/BufferedSource;

.field public g:J


# direct methods
.method public constructor <init>(Lokhttp3/ResponseBody;Lz81;)V
    .locals 0

    invoke-direct {p0}, Lokhttp3/ResponseBody;-><init>()V

    iput-object p1, p0, LSs1;->d:Lokhttp3/ResponseBody;

    iput-object p2, p0, LSs1;->e:Lz81;

    return-void
.end method


# virtual methods
.method public final contentLength()J
    .locals 2

    iget-object v0, p0, LSs1;->d:Lokhttp3/ResponseBody;

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentLength()J

    move-result-wide v0

    return-wide v0
.end method

.method public final contentType()Lokhttp3/MediaType;
    .locals 1

    iget-object v0, p0, LSs1;->d:Lokhttp3/ResponseBody;

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;

    move-result-object v0

    return-object v0
.end method

.method public final source()Lokio/BufferedSource;
    .locals 3

    iget-object v0, p0, LSs1;->f:Lokio/BufferedSource;

    if-nez v0, :cond_0

    invoke-static {}, Lokio/-DeprecatedUpgrade;->getOkio()Lokio/-DeprecatedOkio;

    move-result-object v0

    iget-object v1, p0, LSs1;->d:Lokhttp3/ResponseBody;

    invoke-static {v1}, Lcom/safedk/android/internal/partials/OkHttpNetworkBridge;->retrofitExceptionCatchingRequestBody_source(Lokhttp3/ResponseBody;)Lokio/BufferedSource;

    move-result-object v1

    new-instance v2, LRs1;

    invoke-direct {v2, v1, p0}, LRs1;-><init>(Lokio/BufferedSource;LSs1;)V

    invoke-virtual {v0, v2}, Lokio/-DeprecatedOkio;->buffer(Lokio/Source;)Lokio/BufferedSource;

    move-result-object v0

    iput-object v0, p0, LSs1;->f:Lokio/BufferedSource;

    :cond_0
    iget-object v0, p0, LSs1;->f:Lokio/BufferedSource;

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    const-string v0, "bufferedSource"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method
