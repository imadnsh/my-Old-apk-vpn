.class public final LAs2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# static fields
.field public static final i:Ljava/util/regex/Pattern;

.field public static final j:Ljava/util/regex/Pattern;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Landroidx/media3/common/util/TimestampAdjuster;

.field public final c:Landroidx/media3/common/util/ParsableByteArray;

.field public final d:LRP;

.field public final e:Z

.field public f:Lr50;

.field public g:[B

.field public h:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "LOCAL:([^,]+)"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, LAs2;->i:Ljava/util/regex/Pattern;

    const-string v0, "MPEGTS:(-?\\d+)"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, LAs2;->j:Ljava/util/regex/Pattern;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroidx/media3/common/util/TimestampAdjuster;LRP;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAs2;->a:Ljava/lang/String;

    iput-object p2, p0, LAs2;->b:Landroidx/media3/common/util/TimestampAdjuster;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LAs2;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 p1, 0x400

    new-array p1, p1, [B

    iput-object p1, p0, LAs2;->g:[B

    iput-object p3, p0, LAs2;->d:LRP;

    iput-boolean p4, p0, LAs2;->e:Z

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 12

    iget-object p2, p0, LAs2;->f:Lr50;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1}, Lp50;->getLength()J

    move-result-wide v0

    long-to-int p2, v0

    iget v0, p0, LAs2;->h:I

    iget-object v1, p0, LAs2;->g:[B

    array-length v2, v1

    const/4 v3, -0x1

    if-ne v0, v2, :cond_1

    if-eq p2, v3, :cond_0

    move v0, p2

    goto :goto_0

    :cond_0
    array-length v0, v1

    :goto_0
    mul-int/lit8 v0, v0, 0x3

    div-int/lit8 v0, v0, 0x2

    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v0

    iput-object v0, p0, LAs2;->g:[B

    :cond_1
    iget-object v0, p0, LAs2;->g:[B

    iget v1, p0, LAs2;->h:I

    array-length v2, v0

    sub-int/2addr v2, v1

    invoke-interface {p1, v0, v1, v2}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result p1

    const/4 v0, 0x0

    if-eq p1, v3, :cond_3

    iget v1, p0, LAs2;->h:I

    add-int/2addr v1, p1

    iput v1, p0, LAs2;->h:I

    if-eq p2, v3, :cond_2

    if-eq v1, p2, :cond_3

    :cond_2
    return v0

    :cond_3
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    iget-object p2, p0, LAs2;->g:[B

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    invoke-static {p1}, LBs2;->c(Landroidx/media3/common/util/ParsableByteArray;)V

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readLine()Ljava/lang/String;

    move-result-object p2

    const-wide/16 v1, 0x0

    move-wide v4, v1

    move-wide v6, v4

    :goto_1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-nez v8, :cond_7

    const-string v8, "X-TIMESTAMP-MAP"

    invoke-virtual {p2, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_6

    sget-object v4, LAs2;->i:Ljava/util/regex/Pattern;

    invoke-virtual {v4, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/regex/Matcher;->find()Z

    move-result v5

    if-eqz v5, :cond_5

    sget-object v5, LAs2;->j:Ljava/util/regex/Pattern;

    invoke-virtual {v5, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-virtual {v4, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p2}, LBs2;->b(Ljava/lang/String;)J

    move-result-wide v6

    invoke-virtual {v5, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v4

    invoke-static {v4, v5}, Landroidx/media3/common/util/TimestampAdjuster;->ptsToUs(J)J

    move-result-wide v4

    goto :goto_2

    :cond_4
    const-string p1, "X-TIMESTAMP-MAP doesn\'t contain media timestamp: "

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v10}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1

    :cond_5
    const-string p1, "X-TIMESTAMP-MAP doesn\'t contain local timestamp: "

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v10}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1

    :cond_6
    :goto_2
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readLine()Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :cond_7
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readLine()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_9

    sget-object v8, LBs2;->a:Ljava/util/regex/Pattern;

    invoke-virtual {v8, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v8

    invoke-virtual {v8}, Ljava/util/regex/Matcher;->matches()Z

    move-result v8

    if-eqz v8, :cond_8

    :goto_3
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readLine()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_7

    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_7

    goto :goto_3

    :cond_8
    sget-object v8, Lzs2;->a:Ljava/util/regex/Pattern;

    invoke-virtual {v8, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/regex/Matcher;->matches()Z

    move-result v8

    if-eqz v8, :cond_7

    move-object v10, p2

    :cond_9
    if-nez v10, :cond_a

    invoke-virtual {p0, v1, v2}, LAs2;->d(J)LYc2;

    return v3

    :cond_a
    invoke-virtual {v10, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, LBs2;->b(Ljava/lang/String;)J

    move-result-wide p1

    add-long/2addr v4, p1

    sub-long/2addr v4, v6

    invoke-static {v4, v5}, Landroidx/media3/common/util/TimestampAdjuster;->usToWrappedPts(J)J

    move-result-wide v1

    iget-object v4, p0, LAs2;->b:Landroidx/media3/common/util/TimestampAdjuster;

    invoke-virtual {v4, v1, v2}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    move-result-wide v6

    sub-long p1, v6, p1

    invoke-virtual {p0, p1, p2}, LAs2;->d(J)LYc2;

    move-result-object v5

    iget-object p1, p0, LAs2;->g:[B

    iget p2, p0, LAs2;->h:I

    iget-object v1, p0, LAs2;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v1, p1, p2}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    iget p1, p0, LAs2;->h:I

    invoke-interface {v5, v1, p1, v0}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v9, p0, LAs2;->h:I

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v8, 0x1

    invoke-interface/range {v5 .. v11}, LYc2;->a(JIIILXc2;)V

    return v3
.end method

.method public final b(Lp50;)Z
    .locals 7

    iget-object v0, p0, LAs2;->g:[B

    check-cast p1, LiO;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-virtual {p1, v0, v1, v2, v1}, LiO;->a([BIIZ)Z

    iget-object v0, p0, LAs2;->g:[B

    iget-object v3, p0, LAs2;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v3, v0, v2}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    sget-object v0, LBs2;->a:Ljava/util/regex/Pattern;

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readLine()Ljava/lang/String;

    move-result-object v0

    const/4 v4, 0x1

    const-string v5, "WEBVTT"

    if-eqz v0, :cond_0

    invoke-virtual {v0, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    return v4

    :cond_0
    iget-object v0, p0, LAs2;->g:[B

    const/4 v6, 0x3

    invoke-virtual {p1, v0, v2, v6, v1}, LiO;->a([BIIZ)Z

    iget-object p1, p0, LAs2;->g:[B

    const/16 v0, 0x9

    invoke-virtual {v3, p1, v0}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readLine()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    return v4

    :cond_1
    return v1
.end method

.method public final c(JJ)V
    .locals 0

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method public final d(J)LYc2;
    .locals 3

    iget-object v0, p0, LAs2;->f:Lr50;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-interface {v0, v1, v2}, Lr50;->n(II)LYc2;

    move-result-object v0

    new-instance v1, Landroidx/media3/common/Format$Builder;

    invoke-direct {v1}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v2, "text/vtt"

    invoke-virtual {v1, v2}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    iget-object v2, p0, LAs2;->a:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1, p1, p2}, Landroidx/media3/common/Format$Builder;->setSubsampleOffsetUs(J)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p1

    invoke-interface {v0, p1}, LYc2;->c(Landroidx/media3/common/Format;)V

    iget-object p1, p0, LAs2;->f:Lr50;

    invoke-interface {p1}, Lr50;->k()V

    return-object v0
.end method

.method public final l(Lr50;)V
    .locals 3

    iget-boolean v0, p0, LAs2;->e:Z

    if-eqz v0, :cond_0

    new-instance v0, LZ22;

    iget-object v1, p0, LAs2;->d:LRP;

    invoke-direct {v0, p1, v1}, LZ22;-><init>(Lr50;LRP;)V

    goto :goto_0

    :cond_0
    move-object v0, p1

    :goto_0
    iput-object v0, p0, LAs2;->f:Lr50;

    new-instance v0, Lgl;

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct {v0, v1, v2}, Lgl;-><init>(J)V

    invoke-interface {p1, v0}, Lr50;->h(LVO1;)V

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
