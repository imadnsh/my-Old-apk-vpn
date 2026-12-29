.class public abstract LU51;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LPs;

.field public static final b:LPs;

.field public static final c:Lv9;

.field public static final d:Lv9;

.field public static final e:LpV;

.field public static final f:[Ljava/lang/String;

.field public static final g:[Ljava/lang/String;

.field public static final h:[Ljava/lang/String;

.field public static i:LTr0;

.field public static j:Lcom/facebook/react/runtime/ReactHostImpl;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LPs;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LPs;-><init>(I)V

    sput-object v0, LU51;->a:LPs;

    new-instance v0, LPs;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LPs;-><init>(I)V

    sput-object v0, LU51;->b:LPs;

    new-instance v0, Lv9;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Lv9;-><init>(I)V

    sput-object v0, LU51;->c:Lv9;

    new-instance v0, Lv9;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lv9;-><init>(I)V

    sput-object v0, LU51;->d:Lv9;

    new-instance v0, LpV;

    const-string v1, "NO_VALUE"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LU51;->e:LpV;

    const-string v0, "Camera:MicroVideo"

    const-string v1, "GCamera:MicroVideo"

    const-string v2, "Camera:MotionPhoto"

    const-string v3, "GCamera:MotionPhoto"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, LU51;->f:[Ljava/lang/String;

    const-string v0, "Camera:MicroVideoPresentationTimestampUs"

    const-string v1, "GCamera:MicroVideoPresentationTimestampUs"

    const-string v2, "Camera:MotionPhotoPresentationTimestampUs"

    const-string v3, "GCamera:MotionPhotoPresentationTimestampUs"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, LU51;->g:[Ljava/lang/String;

    const-string v0, "Camera:MicroVideoOffset"

    const-string v1, "GCamera:MicroVideoOffset"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, LU51;->h:[Ljava/lang/String;

    return-void
.end method

.method public static A(Landroid/content/Context;)I
    .locals 4

    if-eqz p0, :cond_0

    const-string v0, "connectivity"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    check-cast v0, Landroid/net/ConnectivityManager;

    const/4 v1, -0x1

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p0}, LU51;->M(Landroid/content/Context;)Landroid/net/Network;

    move-result-object p0

    if-nez p0, :cond_2

    goto :goto_1

    :cond_2
    :try_start_0
    invoke-virtual {v0, p0}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    if-nez p0, :cond_3

    goto :goto_1

    :cond_3
    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 p0, 0x2

    return p0

    :cond_4
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_5

    return v3

    :cond_5
    invoke-virtual {p0, v3}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result p0

    if-eqz p0, :cond_6

    return v0

    :catch_0
    :cond_6
    :goto_1
    return v1
.end method

.method public static final B(LxK0;LFg1;)I
    .locals 2

    sget-object v0, LFg1;->a:LFg1;

    if-ne p1, v0, :cond_0

    iget-wide p0, p0, LxK0;->o:J

    const-wide v0, 0xffffffffL

    and-long/2addr p0, v0

    :goto_0
    long-to-int p0, p0

    return p0

    :cond_0
    iget-wide p0, p0, LxK0;->o:J

    const/16 v0, 0x20

    shr-long/2addr p0, v0

    goto :goto_0
.end method

.method public static C(Ljava/lang/String;)Lrw;
    .locals 19

    invoke-static {}, Lorg/xmlpull/v1/XmlPullParserFactory;->newInstance()Lorg/xmlpull/v1/XmlPullParserFactory;

    move-result-object v0

    invoke-virtual {v0}, Lorg/xmlpull/v1/XmlPullParserFactory;->newPullParser()Lorg/xmlpull/v1/XmlPullParser;

    move-result-object v0

    new-instance v1, Ljava/io/StringReader;

    move-object/from16 v2, p0

    invoke-direct {v1, v2}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lorg/xmlpull/v1/XmlPullParser;->setInput(Ljava/io/Reader;)V

    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    const-string v1, "x:xmpmeta"

    invoke-static {v0, v1}, Landroidx/media3/common/util/XmlPullParserUtil;->isStartTag(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_c

    sget-object v2, Lns0;->b:Ljs0;

    sget-object v2, LgG1;->e:LgG1;

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    move-wide v6, v4

    :cond_0
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    const-string v8, "rdf:Description"

    invoke-static {v0, v8}, Landroidx/media3/common/util/XmlPullParserUtil;->isStartTag(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_7

    const/4 v2, 0x0

    move v6, v2

    :goto_0
    const/4 v7, 0x4

    if-ge v6, v7, :cond_a

    sget-object v8, LU51;->f:[Ljava/lang/String;

    aget-object v8, v8, v6

    invoke-static {v0, v8}, Landroidx/media3/common/util/XmlPullParserUtil;->getAttributeValue(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_6

    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v6

    const/4 v8, 0x1

    if-ne v6, v8, :cond_a

    move v6, v2

    :goto_1
    if-ge v6, v7, :cond_1

    sget-object v8, LU51;->g:[Ljava/lang/String;

    aget-object v8, v8, v6

    invoke-static {v0, v8}, Landroidx/media3/common/util/XmlPullParserUtil;->getAttributeValue(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_2

    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v6

    const-wide/16 v8, -0x1

    cmp-long v8, v6, v8

    if-nez v8, :cond_3

    :cond_1
    move-wide v6, v4

    goto :goto_2

    :cond_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_3
    :goto_2
    const/4 v8, 0x2

    if-ge v2, v8, :cond_5

    sget-object v8, LU51;->h:[Ljava/lang/String;

    aget-object v8, v8, v2

    invoke-static {v0, v8}, Landroidx/media3/common/util/XmlPullParserUtil;->getAttributeValue(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_4

    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v11

    new-instance v13, Lb21;

    const-wide/16 v15, 0x0

    const-wide/16 v17, 0x0

    const-string v14, "image/jpeg"

    invoke-direct/range {v13 .. v18}, Lb21;-><init>(Ljava/lang/String;JJ)V

    move-object v2, v13

    new-instance v9, Lb21;

    const-string v10, "video/mp4"

    const-wide/16 v13, 0x0

    invoke-direct/range {v9 .. v14}, Lb21;-><init>(Ljava/lang/String;JJ)V

    invoke-static {v2, v9}, Lns0;->v(Ljava/lang/Object;Ljava/lang/Object;)LgG1;

    move-result-object v2

    goto :goto_3

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_5
    sget-object v2, Lns0;->b:Ljs0;

    sget-object v2, LgG1;->e:LgG1;

    goto :goto_3

    :cond_6
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_7
    const-string v8, "Container:Directory"

    invoke-static {v0, v8}, Landroidx/media3/common/util/XmlPullParserUtil;->isStartTag(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_8

    const-string v2, "Container"

    const-string v8, "Item"

    invoke-static {v0, v2, v8}, LU51;->D(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)LgG1;

    move-result-object v2

    goto :goto_3

    :cond_8
    const-string v8, "GContainer:Directory"

    invoke-static {v0, v8}, Landroidx/media3/common/util/XmlPullParserUtil;->isStartTag(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_9

    const-string v2, "GContainer"

    const-string v8, "GContainerItem"

    invoke-static {v0, v2, v8}, LU51;->D(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)LgG1;

    move-result-object v2

    :cond_9
    :goto_3
    invoke-static {v0, v1}, Landroidx/media3/common/util/XmlPullParserUtil;->isEndTag(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_b

    :cond_a
    return-object v3

    :cond_b
    new-instance v0, Lrw;

    invoke-direct {v0, v6, v7, v2}, Lrw;-><init>(JLgG1;)V

    return-object v0

    :cond_c
    const-string v0, "Couldn\'t find xmp metadata"

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0
.end method

.method public static D(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)LgG1;
    .locals 12

    invoke-static {}, Lns0;->n()Lis0;

    move-result-object v0

    const-string v1, ":Item"

    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, ":Directory"

    invoke-virtual {p1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_0
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    invoke-static {p0, v1}, Landroidx/media3/common/util/XmlPullParserUtil;->isStartTag(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_5

    const-string v2, ":Mime"

    invoke-virtual {p2, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, ":Semantic"

    invoke-virtual {p2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, ":Length"

    invoke-virtual {p2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, ":Padding"

    invoke-virtual {p2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {p0, v2}, Landroidx/media3/common/util/XmlPullParserUtil;->getAttributeValue(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {p0, v3}, Landroidx/media3/common/util/XmlPullParserUtil;->getAttributeValue(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p0, v4}, Landroidx/media3/common/util/XmlPullParserUtil;->getAttributeValue(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {p0, v5}, Landroidx/media3/common/util/XmlPullParserUtil;->getAttributeValue(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v7, :cond_4

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance v6, Lb21;

    const-wide/16 v8, 0x0

    if-eqz v3, :cond_2

    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v2

    goto :goto_0

    :cond_2
    move-wide v2, v8

    :goto_0
    if-eqz v4, :cond_3

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v8

    :cond_3
    move-wide v10, v8

    move-wide v8, v2

    invoke-direct/range {v6 .. v11}, Lb21;-><init>(Ljava/lang/String;JJ)V

    invoke-virtual {v0, v6}, Les0;->a(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    :goto_1
    sget-object p0, LgG1;->e:LgG1;

    return-object p0

    :cond_5
    :goto_2
    invoke-static {p0, p1}, Landroidx/media3/common/util/XmlPullParserUtil;->isEndTag(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lis0;->g()LgG1;

    move-result-object p0

    return-object p0
.end method

.method public static E(LpC0;)LPB0;
    .locals 6

    const-string v0, " to Json"

    const-string v1, "Failed parsing JSON source: "

    invoke-virtual {p0}, LpC0;->getStrictness()Lp12;

    move-result-object v2

    sget-object v3, Lp12;->b:Lp12;

    if-ne v2, v3, :cond_0

    sget-object v3, Lp12;->a:Lp12;

    invoke-virtual {p0, v3}, LpC0;->setStrictness(Lp12;)V

    :cond_0
    :try_start_0
    invoke-static {p0}, LGa2;->b0(LpC0;)LPB0;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v2}, LpC0;->setStrictness(Lp12;)V

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_0

    :catch_0
    move-exception v3

    :try_start_1
    new-instance v4, Lcom/google/gson/JsonParseException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v4

    :catch_1
    move-exception v3

    new-instance v4, Lcom/google/gson/JsonParseException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    invoke-virtual {p0, v2}, LpC0;->setStrictness(Lp12;)V

    throw v0
.end method

.method public static F(Ljava/lang/String;)LPB0;
    .locals 2

    new-instance v0, Ljava/io/StringReader;

    invoke-direct {v0, p0}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    :try_start_0
    new-instance p0, LpC0;

    invoke-direct {p0, v0}, LpC0;-><init>(Ljava/io/Reader;)V

    invoke-static {p0}, LU51;->E(LpC0;)LPB0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, v0, LcC0;

    if-nez v1, :cond_1

    invoke-virtual {p0}, LpC0;->peek()LtC0;

    move-result-object p0

    sget-object v1, LtC0;->j:LtC0;

    if-ne p0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Lcom/google/gson/JsonSyntaxException;

    const-string v0, "Did not consume the entire document."

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
    :try_end_0
    .catch Lcom/google/gson/stream/MalformedJsonException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    :goto_0
    return-object v0

    :catch_0
    move-exception p0

    new-instance v0, Lcom/google/gson/JsonSyntaxException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_1
    move-exception p0

    new-instance v0, Lcom/google/gson/JsonIOException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_2
    move-exception p0

    new-instance v0, Lcom/google/gson/JsonSyntaxException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static G(Lh11;Lpa;)Lh11;
    .locals 1

    new-instance v0, LQp1;

    invoke-direct {v0, p1}, LQp1;-><init>(Lpa;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final H(Lyj1;LzF0;Z)LyF0;
    .locals 5

    invoke-static {p1}, LUv2;->P(LzF0;)LXD0;

    move-result-object v0

    invoke-interface {p1}, LzF0;->c()Z

    move-result v1

    invoke-interface {p1}, LzF0;->j()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {p1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LGF0;

    const-string v4, "<this>"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v3, LGF0;->b:LzF0;

    if-eqz v3, :cond_0

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Star projections in type arguments are not allowed, but had "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    const/4 v3, 0x0

    if-eqz p1, :cond_5

    invoke-static {v0}, Lbz0;->J(LXD0;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-static {p0, v0}, Lyj1;->k(Lyj1;LXD0;)V

    :cond_2
    sget-object p1, LOQ1;->a:LLQ1;

    if-nez v1, :cond_4

    sget-object p1, LOQ1;->a:LLQ1;

    invoke-interface {p1, v0}, LLQ1;->g(LXD0;)LyF0;

    move-result-object p1

    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    move-object p1, v3

    goto :goto_2

    :cond_4
    sget-object p1, LOQ1;->b:LLQ1;

    invoke-interface {p1, v0}, LLQ1;->g(LXD0;)LyF0;

    move-result-object p1

    goto :goto_2

    :cond_5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LOQ1;->a:LLQ1;

    const-string p1, "clazz"

    invoke-static {v0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v1, :cond_6

    sget-object p1, LOQ1;->c:Lyl1;

    invoke-interface {p1, v0, v2}, Lyl1;->c(LXD0;Ljava/util/ArrayList;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_1

    :cond_6
    sget-object p1, LOQ1;->d:Lyl1;

    invoke-interface {p1, v0, v2}, Lyl1;->c(LXD0;Ljava/util/ArrayList;)Ljava/lang/Object;

    move-result-object p1

    :goto_1
    instance-of v4, p1, LiI1;

    if-eqz v4, :cond_7

    move-object p1, v3

    :cond_7
    check-cast p1, LyF0;

    :goto_2
    if-eqz p1, :cond_8

    return-object p1

    :cond_8
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_a

    invoke-static {v0}, LpY0;->G(LXD0;)LyF0;

    move-result-object p1

    if-nez p1, :cond_d

    invoke-static {p0, v0}, Lyj1;->k(Lyj1;LXD0;)V

    invoke-static {v0}, Lbz0;->J(LXD0;)Z

    move-result p0

    if-eqz p0, :cond_9

    new-instance p0, Lhq1;

    invoke-direct {p0, v0}, Lhq1;-><init>(LXD0;)V

    :goto_3
    move-object p1, p0

    goto :goto_4

    :cond_9
    move-object p1, v3

    goto :goto_4

    :cond_a
    invoke-static {p0, v2, p2}, LpY0;->H(Lyj1;Ljava/util/List;Z)Ljava/util/ArrayList;

    move-result-object p1

    if-nez p1, :cond_b

    goto :goto_5

    :cond_b
    new-instance p2, LPQ1;

    const/4 v4, 0x0

    invoke-direct {p2, v4, v2}, LPQ1;-><init>(ILjava/util/ArrayList;)V

    invoke-static {v0, p1, p2}, LpY0;->z(LXD0;Ljava/util/ArrayList;Lte0;)LyF0;

    move-result-object p2

    if-nez p2, :cond_c

    invoke-virtual {p0, v0, p1}, Lyj1;->j(LXD0;Ljava/util/List;)V

    invoke-static {v0}, Lbz0;->J(LXD0;)Z

    move-result p0

    if-eqz p0, :cond_9

    new-instance p0, Lhq1;

    invoke-direct {p0, v0}, Lhq1;-><init>(LXD0;)V

    goto :goto_3

    :cond_c
    move-object p1, p2

    :cond_d
    :goto_4
    if-eqz p1, :cond_f

    if-eqz v1, :cond_e

    invoke-static {p1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object p0

    return-object p0

    :cond_e
    return-object p1

    :cond_f
    :goto_5
    return-object v3
.end method

.method public static final I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
    .locals 1

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final J(J)J
    .locals 3

    sget-object v0, LIJ0;->a:LIJ0;

    invoke-static {p0, p1}, LqE;->j(J)I

    move-result v0

    invoke-static {p0, p1}, LqE;->h(J)I

    move-result v1

    invoke-static {p0, p1}, LqE;->i(J)I

    move-result v2

    invoke-static {p0, p1}, LqE;->g(J)I

    move-result p0

    invoke-static {v0, v1, v2, p0}, LtE;->a(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final K(Ljava/lang/String;)Lkx;
    .locals 6

    const-string v0, "."

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const-string v1, "substring(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    new-instance v1, Lkx;

    new-instance v2, LRc0;

    const-string v3, ""

    const/16 v4, 0x2f

    invoke-static {v4, p0, v3}, Lx12;->h1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/16 v5, 0x2e

    invoke-static {v3, v4, v5}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v3, LRc0;

    invoke-static {v4, p0, p0}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v3, p0}, LRc0;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, v2, v3, v0}, Lkx;-><init>(LRc0;LRc0;Z)V

    return-object v1
.end method

.method public static L(I)Ljava/lang/String;
    .locals 7

    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    move-result p0

    int-to-double v3, p0

    const-wide v5, 0x406fe00000000000L    # 255.0

    div-double/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    filled-new-array {v0, v1, v2, p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string v0, "rgba(%d,%d,%d,%.3f)"

    invoke-static {v0, p0}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static M(Landroid/content/Context;)Landroid/net/Network;
    .locals 10

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    const-string v1, "connectivity"

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    goto :goto_0

    :cond_0
    move-object p0, v0

    :goto_0
    check-cast p0, Landroid/net/ConnectivityManager;

    if-nez p0, :cond_1

    return-object v0

    :cond_1
    :try_start_0
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getAllNetworks()[Landroid/net/Network;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    array-length v2, v1

    const/4 v3, 0x0

    move-object v4, v0

    move-object v5, v4

    move v6, v3

    :goto_1
    if-ge v6, v2, :cond_6

    aget-object v7, v1, v6

    :try_start_1
    invoke-virtual {p0, v7}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v8
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0

    if-nez v8, :cond_2

    goto :goto_2

    :cond_2
    const/4 v9, 0x4

    invoke-virtual {v8, v9}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v9

    if-nez v9, :cond_5

    const/4 v9, 0x3

    invoke-virtual {v8, v9}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v9

    if-eqz v9, :cond_3

    if-nez v0, :cond_3

    move-object v0, v7

    :cond_3
    const/4 v9, 0x1

    invoke-virtual {v8, v9}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v9

    if-eqz v9, :cond_4

    if-nez v4, :cond_4

    move-object v4, v7

    :cond_4
    invoke-virtual {v8, v3}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v8

    if-eqz v8, :cond_5

    if-nez v5, :cond_5

    move-object v5, v7

    :catch_0
    :cond_5
    :goto_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_6
    if-nez v0, :cond_8

    if-nez v4, :cond_7

    move-object v0, v5

    goto :goto_3

    :cond_7
    move-object v0, v4

    :catch_1
    :cond_8
    :goto_3
    return-object v0
.end method

.method public static final N(LKU1;LKU1;)LKU1;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "abbreviatedType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lpe0;->C(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, Lr;

    invoke-direct {v0, p0, p1}, Lr;-><init>(LKU1;LKU1;)V

    return-object v0
.end method

.method public static final a(Lte0;Lh11;ZLAS1;LKr;LpY0;Lrk1;LHe0;LXB;I)V
    .locals 22

    move-object/from16 v2, p1

    move/from16 v10, p2

    move-object/from16 v0, p4

    move/from16 v1, p9

    move-object/from16 v14, p8

    check-cast v14, LfC;

    const v3, 0x26c01063

    invoke-virtual {v14, v3}, LfC;->a0(I)LfC;

    and-int/lit8 v3, v1, 0x6

    const/4 v4, 0x4

    move-object/from16 v11, p0

    if-nez v3, :cond_1

    invoke-virtual {v14, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int v3, v1, v4

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    and-int/lit8 v4, v1, 0x30

    if-nez v4, :cond_3

    invoke-virtual {v14, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v3, v4

    :cond_3
    and-int/lit16 v4, v1, 0x180

    const/16 v5, 0x100

    if-nez v4, :cond_5

    invoke-virtual {v14, v10}, LfC;->g(Z)Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v3, v5

    :cond_5
    and-int/lit16 v4, v1, 0xc00

    if-nez v4, :cond_7

    move-object/from16 v4, p3

    invoke-virtual {v14, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v5, 0x800

    goto :goto_4

    :cond_6
    const/16 v5, 0x400

    :goto_4
    or-int/2addr v3, v5

    goto :goto_5

    :cond_7
    move-object/from16 v4, p3

    :goto_5
    and-int/lit16 v5, v1, 0x6000

    if-nez v5, :cond_9

    invoke-virtual {v14, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/16 v5, 0x4000

    goto :goto_6

    :cond_8
    const/16 v5, 0x2000

    :goto_6
    or-int/2addr v3, v5

    :cond_9
    const/high16 v5, 0x30000

    and-int/2addr v5, v1

    move-object/from16 v15, p5

    if-nez v5, :cond_b

    invoke-virtual {v14, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_a

    const/high16 v5, 0x20000

    goto :goto_7

    :cond_a
    const/high16 v5, 0x10000

    :goto_7
    or-int/2addr v3, v5

    :cond_b
    const/high16 v5, 0x180000

    and-int/2addr v5, v1

    const/4 v6, 0x0

    if-nez v5, :cond_d

    invoke-virtual {v14, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_c

    const/high16 v5, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v5, 0x80000

    :goto_8
    or-int/2addr v3, v5

    :cond_d
    const/high16 v5, 0xc00000

    and-int/2addr v5, v1

    move-object/from16 v7, p6

    if-nez v5, :cond_f

    invoke-virtual {v14, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_e

    const/high16 v5, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v5, 0x400000

    :goto_9
    or-int/2addr v3, v5

    :cond_f
    const/high16 v5, 0x6000000

    and-int/2addr v5, v1

    if-nez v5, :cond_11

    invoke-virtual {v14, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_10

    const/high16 v5, 0x4000000

    goto :goto_a

    :cond_10
    const/high16 v5, 0x2000000

    :goto_a
    or-int/2addr v3, v5

    :cond_11
    const/high16 v5, 0x30000000

    and-int/2addr v5, v1

    move-object/from16 v8, p7

    if-nez v5, :cond_13

    invoke-virtual {v14, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/high16 v5, 0x20000000

    goto :goto_b

    :cond_12
    const/high16 v5, 0x10000000

    :goto_b
    or-int/2addr v3, v5

    :cond_13
    const v5, 0x12492493

    and-int/2addr v3, v5

    const v5, 0x12492492

    if-ne v3, v5, :cond_15

    invoke-virtual {v14}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_14

    goto :goto_c

    :cond_14
    invoke-virtual {v14}, LfC;->R()V

    goto/16 :goto_11

    :cond_15
    :goto_c
    invoke-virtual {v14}, LfC;->T()V

    and-int/lit8 v3, v1, 0x1

    if-eqz v3, :cond_17

    invoke-virtual {v14}, LfC;->y()Z

    move-result v3

    if-eqz v3, :cond_16

    goto :goto_d

    :cond_16
    invoke-virtual {v14}, LfC;->R()V

    :cond_17
    :goto_d
    invoke-virtual {v14}, LfC;->q()V

    const v3, -0xe413d8f

    invoke-virtual {v14, v3}, LfC;->Y(I)V

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v5, LWB;->a:LZ81;

    if-ne v3, v5, :cond_18

    invoke-static {v14}, Lvk;->d(LfC;)Lt31;

    move-result-object v3

    :cond_18
    move-object v9, v3

    check-cast v9, Ls31;

    const/4 v3, 0x0

    invoke-virtual {v14, v3}, LfC;->p(Z)V

    if-eqz v10, :cond_19

    iget-wide v5, v0, LKr;->a:J

    goto :goto_e

    :cond_19
    iget-wide v5, v0, LKr;->c:J

    :goto_e
    if-eqz v10, :cond_1a

    iget-wide v12, v0, LKr;->b:J

    :goto_f
    move-wide/from16 v17, v12

    goto :goto_10

    :cond_1a
    iget-wide v12, v0, LKr;->d:J

    goto :goto_f

    :goto_10
    const v12, -0xe4123e0

    invoke-virtual {v14, v12}, LfC;->Y(I)V

    invoke-virtual {v14, v3}, LfC;->p(Z)V

    int-to-float v12, v3

    sget-object v13, Li3;->D:Li3;

    invoke-static {v2, v3, v13}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v13

    new-instance v16, LOr;

    const/16 v21, 0x0

    move-object/from16 v19, v7

    move-object/from16 v20, v8

    invoke-direct/range {v16 .. v21}, LOr;-><init>(JLjava/lang/Object;LGe0;I)V

    move-object/from16 v3, v16

    move-wide/from16 v7, v17

    const v0, 0x3902db2e

    invoke-static {v0, v3, v14}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/4 v3, 0x0

    int-to-float v3, v3

    move-object/from16 p8, v0

    sget-object v0, LG32;->a:LYC;

    invoke-virtual {v14, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v1, v16

    check-cast v1, LGV;

    iget v1, v1, LGV;->a:F

    add-float/2addr v1, v3

    sget-object v3, LIE;->a:LYC;

    new-instance v2, Lzz;

    invoke-direct {v2, v7, v8}, Lzz;-><init>(J)V

    invoke-virtual {v3, v2}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v2

    new-instance v3, LGV;

    invoke-direct {v3, v1}, LGV;-><init>(F)V

    invoke-virtual {v0, v3}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v0

    filled-new-array {v2, v0}, [Lfv1;

    move-result-object v0

    new-instance v3, LE32;

    move v8, v1

    move-wide v6, v5

    move-object v5, v4

    move-object v4, v13

    move-object/from16 v13, p8

    invoke-direct/range {v3 .. v13}, LE32;-><init>(Lh11;LAS1;JFLs31;ZLte0;FLwB;)V

    const v1, 0x4c46b75c    # 5.2092272E7f

    invoke-static {v1, v3, v14}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v1

    const/16 v2, 0x38

    invoke-static {v0, v1, v14, v2}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_11
    invoke-virtual {v14}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_1b

    new-instance v0, LPr;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p9

    move-object v6, v15

    invoke-direct/range {v0 .. v9}, LPr;-><init>(Lte0;Lh11;ZLAS1;LKr;LpY0;Lrk1;LHe0;I)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1b
    return-void
.end method

.method public static final b(Lte0;LCT;LwB;LXB;II)V
    .locals 20

    move-object/from16 v3, p2

    move/from16 v4, p4

    move-object/from16 v8, p3

    check-cast v8, LfC;

    const v0, 0x3145f7ad

    invoke-virtual {v8, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v4, 0x6

    move-object/from16 v11, p0

    if-nez v0, :cond_1

    invoke-virtual {v8, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v4

    goto :goto_1

    :cond_1
    move v0, v4

    :goto_1
    and-int/lit8 v2, p5, 0x2

    const/16 v12, 0x20

    if-eqz v2, :cond_3

    or-int/lit8 v0, v0, 0x30

    :cond_2
    move-object/from16 v5, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v5, v4, 0x30

    if-nez v5, :cond_2

    move-object/from16 v5, p1

    invoke-virtual {v8, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    move v6, v12

    goto :goto_2

    :cond_4
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v0, v6

    :goto_3
    and-int/lit16 v6, v4, 0x180

    if-nez v6, :cond_6

    invoke-virtual {v8, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    const/16 v6, 0x100

    goto :goto_4

    :cond_5
    const/16 v6, 0x80

    :goto_4
    or-int/2addr v0, v6

    :cond_6
    and-int/lit16 v6, v0, 0x93

    const/16 v7, 0x92

    const/4 v13, 0x1

    const/4 v14, 0x0

    if-eq v6, v7, :cond_7

    move v6, v13

    goto :goto_5

    :cond_7
    move v6, v14

    :goto_5
    and-int/lit8 v7, v0, 0x1

    invoke-virtual {v8, v7, v6}, LfC;->O(IZ)Z

    move-result v6

    if-eqz v6, :cond_12

    if-eqz v2, :cond_8

    new-instance v2, LCT;

    const/4 v5, 0x7

    invoke-direct {v2, v5}, LCT;-><init>(I)V

    move-object v11, v2

    goto :goto_6

    :cond_8
    move-object v11, v5

    :goto_6
    sget-object v2, LP8;->f:LD02;

    invoke-virtual {v8, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    sget-object v5, LTC;->h:LD02;

    invoke-virtual {v8, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    move-object v15, v5

    check-cast v15, LcR;

    sget-object v5, LTC;->n:LD02;

    invoke-virtual {v8, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v16, v5

    check-cast v16, LbJ0;

    invoke-static {v8}, Lrh0;->L(LXB;)LdC;

    move-result-object v5

    invoke-static {v3, v8}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v6

    new-array v7, v14, [Ljava/lang/Object;

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    sget-object v10, LWB;->a:LZ81;

    if-ne v9, v10, :cond_9

    sget-object v9, LQ4;->p:LQ4;

    invoke-virtual {v8, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v9, Lte0;

    invoke-static {v7, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v17, v6

    sget-object v6, Lsh0;->a:LPH1;

    move-object/from16 v18, v5

    move-object v5, v7

    move-object v7, v9

    const/16 v9, 0xd80

    move-object/from16 v19, v10

    const/4 v10, 0x0

    move-object/from16 v1, v17

    move/from16 v17, v0

    move-object v0, v1

    move-object/from16 v1, v18

    move-object/from16 v3, v19

    invoke-static/range {v5 .. v10}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/UUID;

    invoke-virtual {v8, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v8, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_b

    if-ne v7, v3, :cond_a

    goto :goto_7

    :cond_a
    move v5, v12

    move v2, v13

    move v6, v14

    move-object/from16 v13, v16

    goto :goto_8

    :cond_b
    :goto_7
    new-instance v9, LET;

    move-object/from16 v10, p0

    move v6, v14

    move-object v14, v15

    move-object v15, v5

    move v5, v12

    move-object v12, v2

    move v2, v13

    move-object/from16 v13, v16

    invoke-direct/range {v9 .. v15}, LET;-><init>(Lte0;LCT;Landroid/view/View;LbJ0;LcR;Ljava/util/UUID;)V

    new-instance v7, Lg9;

    const/4 v10, 0x0

    invoke-direct {v7, v0, v10}, Lg9;-><init>(LV31;I)V

    new-instance v0, LwB;

    const v10, 0x14ae31cc

    invoke-direct {v0, v7, v2, v10}, LwB;-><init>(Ljava/lang/Object;ZI)V

    iget-object v7, v9, LET;->g:LyT;

    invoke-virtual {v7, v1}, Lo0;->setParentCompositionContext(LFC;)V

    iget-object v1, v7, LyT;->b:LOl1;

    invoke-virtual {v1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    iput-boolean v2, v7, LyT;->f:Z

    invoke-virtual {v7}, Lo0;->createComposition()V

    invoke-virtual {v8, v9}, LfC;->j0(Ljava/lang/Object;)V

    move-object v7, v9

    :goto_8
    move-object v10, v7

    check-cast v10, LET;

    invoke-virtual {v8, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_c

    if-ne v1, v3, :cond_d

    :cond_c
    new-instance v1, Le9;

    const/4 v0, 0x0

    invoke-direct {v1, v10, v0}, Le9;-><init>(LET;I)V

    invoke-virtual {v8, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_d
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {v10, v1, v8}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-virtual {v8, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    and-int/lit8 v1, v17, 0xe

    const/4 v7, 0x4

    if-ne v1, v7, :cond_e

    move v1, v2

    goto :goto_9

    :cond_e
    move v1, v6

    :goto_9
    or-int/2addr v0, v1

    and-int/lit8 v1, v17, 0x70

    if-ne v1, v5, :cond_f

    goto :goto_a

    :cond_f
    move v2, v6

    :goto_a
    or-int/2addr v0, v2

    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    invoke-virtual {v8, v1}, LfC;->d(I)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_10

    if-ne v1, v3, :cond_11

    :cond_10
    new-instance v9, LS3;

    const/4 v14, 0x1

    move-object v12, v11

    move-object/from16 v11, p0

    invoke-direct/range {v9 .. v14}, LS3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object v11, v12

    invoke-virtual {v8, v9}, LfC;->j0(Ljava/lang/Object;)V

    move-object v1, v9

    :cond_11
    check-cast v1, Lte0;

    invoke-static {v1, v8}, LGz0;->p(Lte0;LXB;)V

    move-object v2, v11

    goto :goto_b

    :cond_12
    invoke-virtual {v8}, LfC;->R()V

    move-object v2, v5

    :goto_b
    invoke-virtual {v8}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_13

    new-instance v0, Lf9;

    const/4 v6, 0x0

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move/from16 v5, p5

    invoke-direct/range {v0 .. v6}, Lf9;-><init>(LGe0;Ljava/lang/Object;LGe0;III)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_13
    return-void
.end method

.method public static final c(IILcr;)LpT1;
    .locals 1

    if-ltz p0, :cond_4

    if-ltz p1, :cond_3

    if-gtz p0, :cond_1

    if-gtz p1, :cond_1

    sget-object v0, Lcr;->a:Lcr;

    if-ne p2, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    add-int/2addr p1, p0

    if-gez p1, :cond_2

    const p1, 0x7fffffff

    :cond_2
    new-instance v0, LpT1;

    invoke-direct {v0, p0, p1, p2}, LpT1;-><init>(IILcr;)V

    return-object v0

    :cond_3
    const-string p0, "extraBufferCapacity cannot be negative, but was "

    invoke-static {p1, p0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    const-string p1, "replay cannot be negative, but was "

    invoke-static {p0, p1}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static synthetic d(IILcr;I)LpT1;
    .locals 2

    and-int/lit8 v0, p3, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p0, v1

    :cond_0
    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_1

    move p1, v1

    :cond_1
    and-int/lit8 p3, p3, 0x4

    if-eqz p3, :cond_2

    sget-object p2, Lcr;->a:Lcr;

    :cond_2
    invoke-static {p0, p1, p2}, LU51;->c(IILcr;)LpT1;

    move-result-object p0

    return-object p0
.end method

.method public static final e(FFFFJ)LMJ1;
    .locals 17

    const/16 v0, 0x20

    shr-long v1, p4, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    const-wide v2, 0xffffffffL

    and-long v4, p4, v2

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v5, v1

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v7, v1

    shl-long v0, v5, v0

    and-long/2addr v2, v7

    or-long v9, v0, v2

    new-instance v4, LMJ1;

    move-wide v11, v9

    move-wide v13, v9

    move-wide v15, v9

    move/from16 v5, p0

    move/from16 v6, p1

    move/from16 v7, p2

    move/from16 v8, p3

    invoke-direct/range {v4 .. v16}, LMJ1;-><init>(FFFFJJJJ)V

    return-object v4
.end method

.method public static final f(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;LXB;II)V
    .locals 20

    move/from16 v8, p8

    move/from16 v9, p9

    move-object/from16 v0, p7

    check-cast v0, LfC;

    const v1, -0x7d8d8bca

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v8, 0x6

    move-object/from16 v10, p0

    if-nez v1, :cond_1

    invoke-virtual {v0, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v8

    goto :goto_1

    :cond_1
    move v1, v8

    :goto_1
    and-int/lit8 v2, v9, 0x2

    if-eqz v2, :cond_3

    or-int/lit8 v1, v1, 0x30

    :cond_2
    move-object/from16 v3, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v3, v8, 0x30

    if-nez v3, :cond_2

    move-object/from16 v3, p1

    invoke-virtual {v0, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x20

    goto :goto_2

    :cond_4
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v1, v4

    :goto_3
    or-int/lit16 v1, v1, 0x180

    and-int/lit16 v4, v8, 0xc00

    if-nez v4, :cond_7

    and-int/lit8 v4, v9, 0x8

    if-nez v4, :cond_5

    move-object/from16 v4, p3

    invoke-virtual {v0, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v5, 0x800

    goto :goto_4

    :cond_5
    move-object/from16 v4, p3

    :cond_6
    const/16 v5, 0x400

    :goto_4
    or-int/2addr v1, v5

    goto :goto_5

    :cond_7
    move-object/from16 v4, p3

    :goto_5
    and-int/lit16 v5, v8, 0x6000

    if-nez v5, :cond_a

    and-int/lit8 v5, v9, 0x10

    if-nez v5, :cond_8

    move-object/from16 v5, p4

    invoke-virtual {v0, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_9

    const/16 v6, 0x4000

    goto :goto_6

    :cond_8
    move-object/from16 v5, p4

    :cond_9
    const/16 v6, 0x2000

    :goto_6
    or-int/2addr v1, v6

    goto :goto_7

    :cond_a
    move-object/from16 v5, p4

    :goto_7
    and-int/lit8 v6, v9, 0x20

    const/4 v7, 0x0

    const/high16 v11, 0x30000

    if-eqz v6, :cond_b

    or-int/2addr v1, v11

    goto :goto_9

    :cond_b
    and-int v6, v8, v11

    if-nez v6, :cond_d

    invoke-virtual {v0, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_c

    const/high16 v6, 0x20000

    goto :goto_8

    :cond_c
    const/high16 v6, 0x10000

    :goto_8
    or-int/2addr v1, v6

    :cond_d
    :goto_9
    and-int/lit8 v6, v9, 0x40

    const/high16 v11, 0x180000

    if-eqz v6, :cond_e

    or-int/2addr v1, v11

    goto :goto_b

    :cond_e
    and-int v6, v8, v11

    if-nez v6, :cond_10

    invoke-virtual {v0, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_f

    const/high16 v6, 0x100000

    goto :goto_a

    :cond_f
    const/high16 v6, 0x80000

    :goto_a
    or-int/2addr v1, v6

    :cond_10
    :goto_b
    and-int/lit16 v6, v9, 0x80

    const/high16 v7, 0xc00000

    if-eqz v6, :cond_12

    or-int/2addr v1, v7

    :cond_11
    move-object/from16 v7, p5

    goto :goto_d

    :cond_12
    and-int/2addr v7, v8

    if-nez v7, :cond_11

    move-object/from16 v7, p5

    invoke-virtual {v0, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_13

    const/high16 v11, 0x800000

    goto :goto_c

    :cond_13
    const/high16 v11, 0x400000

    :goto_c
    or-int/2addr v1, v11

    :goto_d
    const/high16 v11, 0x6000000

    or-int/2addr v1, v11

    const/high16 v11, 0x30000000

    and-int/2addr v11, v8

    if-nez v11, :cond_15

    move-object/from16 v11, p6

    invoke-virtual {v0, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_14

    const/high16 v12, 0x20000000

    goto :goto_e

    :cond_14
    const/high16 v12, 0x10000000

    :goto_e
    or-int/2addr v1, v12

    goto :goto_f

    :cond_15
    move-object/from16 v11, p6

    :goto_f
    const v12, 0x12492493

    and-int/2addr v12, v1

    const v13, 0x12492492

    if-ne v12, v13, :cond_17

    invoke-virtual {v0}, LfC;->A()Z

    move-result v12

    if-nez v12, :cond_16

    goto :goto_10

    :cond_16
    invoke-virtual {v0}, LfC;->R()V

    move-object/from16 v18, v0

    move-object v2, v3

    move-object v6, v7

    move/from16 v3, p2

    goto/16 :goto_16

    :cond_17
    :goto_10
    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v12, v8, 0x1

    const v13, -0xe001

    if-eqz v12, :cond_1b

    invoke-virtual {v0}, LfC;->y()Z

    move-result v12

    if-eqz v12, :cond_18

    goto :goto_11

    :cond_18
    invoke-virtual {v0}, LfC;->R()V

    and-int/lit8 v2, v9, 0x8

    if-eqz v2, :cond_19

    and-int/lit16 v1, v1, -0x1c01

    :cond_19
    and-int/lit8 v2, v9, 0x10

    if-eqz v2, :cond_1a

    and-int/2addr v1, v13

    :cond_1a
    move/from16 v12, p2

    move-object v13, v4

    move-object v14, v5

    move-object/from16 v16, v7

    goto :goto_15

    :cond_1b
    :goto_11
    if-eqz v2, :cond_1c

    sget-object v2, Le11;->a:Le11;

    goto :goto_12

    :cond_1c
    move-object v2, v3

    :goto_12
    and-int/lit8 v3, v9, 0x8

    if-eqz v3, :cond_1d

    sget-object v3, LLr;->a:Ltk1;

    const/4 v3, 0x5

    invoke-static {v0, v3}, LgT1;->a(LXB;I)LAS1;

    move-result-object v3

    and-int/lit16 v1, v1, -0x1c01

    goto :goto_13

    :cond_1d
    move-object v3, v4

    :goto_13
    and-int/lit8 v4, v9, 0x10

    if-eqz v4, :cond_1e

    sget-object v4, LLr;->a:Ltk1;

    sget-object v4, LMz;->a:LD02;

    invoke-virtual {v0, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LKz;

    invoke-static {v4}, LLr;->a(LKz;)LKr;

    move-result-object v4

    and-int/2addr v1, v13

    goto :goto_14

    :cond_1e
    move-object v4, v5

    :goto_14
    if-eqz v6, :cond_1f

    sget-object v5, LLr;->a:Ltk1;

    move-object v7, v5

    :cond_1f
    const/4 v5, 0x1

    move-object v13, v3

    move-object v14, v4

    move v12, v5

    move-object/from16 v16, v7

    move-object v3, v2

    :goto_15
    invoke-virtual {v0}, LfC;->q()V

    const v2, 0x7ffffffe

    and-int v19, v1, v2

    const/4 v15, 0x0

    move-object/from16 v18, v0

    move-object/from16 v17, v11

    move-object v11, v3

    invoke-static/range {v10 .. v19}, LU51;->a(Lte0;Lh11;ZLAS1;LKr;LpY0;Lrk1;LHe0;LXB;I)V

    move-object v2, v11

    move v3, v12

    move-object v4, v13

    move-object v5, v14

    move-object/from16 v6, v16

    :goto_16
    invoke-virtual/range {v18 .. v18}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_20

    new-instance v0, LQr;

    move-object/from16 v1, p0

    move-object/from16 v7, p6

    invoke-direct/range {v0 .. v9}, LQr;-><init>(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;II)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_20
    return-void
.end method

.method public static final g(Lh11;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 8

    check-cast p2, LfC;

    const v0, 0x4100086b

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    const/4 v3, 0x1

    if-eq v1, v2, :cond_4

    move v1, v3

    goto :goto_3

    :cond_4
    const/4 v1, 0x0

    :goto_3
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p2, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LWB;->a:LZ81;

    if-ne v1, v2, :cond_5

    sget-object v1, Li9;->b:Li9;

    invoke-virtual {p2, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v1, LnX0;

    shr-int/lit8 v2, v0, 0x3

    and-int/lit8 v2, v2, 0xe

    or-int/lit16 v2, v2, 0x180

    shl-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v0, v2

    iget-wide v4, p2, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {p2}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p2, p0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->b:LQC;

    shl-int/lit8 v0, v0, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v0, v0, 0x6

    invoke-virtual {p2}, LfC;->c0()V

    iget-boolean v7, p2, LfC;->S:Z

    if-eqz v7, :cond_6

    invoke-virtual {p2, v6}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_6
    invoke-virtual {p2}, LfC;->m0()V

    :goto_4
    sget-object v6, LTB;->f:LAb;

    invoke-static {p2, v1, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->e:LAb;

    invoke-static {p2, v4, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, LTB;->g:LAb;

    invoke-static {p2, v1, v2}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->h:Li3;

    invoke-static {p2, v1}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v1, LTB;->d:LAb;

    invoke-static {p2, v5, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v0, v0, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, p2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    goto :goto_5

    :cond_7
    invoke-virtual {p2}, LfC;->R()V

    :goto_5
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_8

    new-instance v0, Lj9;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p3, v1}, Lj9;-><init>(Lh11;Lkotlin/jvm/functions/Function2;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method

.method public static final h(Lln0;Lfn0;Lkn0;)LLR0;
    .locals 3

    sget-object v0, LBS0;->a:LBS0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "platformProvider"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fileStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LnS0;

    new-instance v1, LbS0;

    invoke-direct {v1, p0}, LbS0;-><init>(Lln0;)V

    new-instance v2, LZR0;

    invoke-direct {v2, p0}, LZR0;-><init>(Lln0;)V

    invoke-direct {v0, p1, v1, v2}, LnS0;-><init>(Lfn0;LbS0;LZR0;)V

    const-string p0, "logger"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p0, LLR0;

    invoke-direct {p0, v0, p2}, LLR0;-><init>(Lin0;Lkn0;)V

    return-object p0
.end method

.method public static final i(Ldo1;ILMd2;Le92;ZI)LiE1;
    .locals 1

    if-eqz p3, :cond_0

    iget-object p2, p2, LMd2;->b:Lvd1;

    invoke-interface {p2, p1}, Lvd1;->N(I)I

    move-result p1

    invoke-virtual {p3, p1}, Le92;->c(I)LiE1;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, LiE1;->e:LiE1;

    :goto_0
    iget p2, p1, LiE1;->a:F

    sget p3, LH72;->a:F

    invoke-interface {p0, p3}, LcR;->G(F)I

    move-result p0

    if-eqz p4, :cond_1

    int-to-float p3, p5

    sub-float/2addr p3, p2

    int-to-float v0, p0

    sub-float/2addr p3, v0

    goto :goto_1

    :cond_1
    move p3, p2

    :goto_1
    if-eqz p4, :cond_2

    int-to-float p0, p5

    sub-float/2addr p0, p2

    goto :goto_2

    :cond_2
    int-to-float p0, p0

    add-float/2addr p0, p2

    :goto_2
    iget p2, p1, LiE1;->b:F

    iget p1, p1, LiE1;->d:F

    new-instance p4, LiE1;

    invoke-direct {p4, p3, p2, p0, p1}, LiE1;-><init>(FFFF)V

    return-object p4
.end method

.method public static final j([Ljava/lang/Object;JLjava/lang/Object;)V
    .locals 0

    long-to-int p1, p1

    array-length p2, p0

    add-int/lit8 p2, p2, -0x1

    and-int/2addr p1, p2

    aput-object p3, p0, p1

    return-void
.end method

.method public static final k(Lgi;I)V
    .locals 1

    new-array v0, p1, [I

    iput-object v0, p0, Lgi;->a:[I

    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lgi;->b:[Ljava/lang/Object;

    return-void
.end method

.method public static final l(Lud;Ljava/lang/String;)V
    .locals 5

    new-instance v0, Ltd;

    new-instance v1, Lq12;

    invoke-direct {v1, p1}, Lq12;-><init>(Ljava/lang/String;)V

    iget-object p1, p0, Lud;->a:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x4

    invoke-direct {v0, v1, v2, v3, v4}, Ltd;-><init>(Lsd;III)V

    iget-object v1, p0, Lud;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, p0, Lud;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    const-string v0, " "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lud;->b()V

    return-void
.end method

.method public static final m(Lql;LNp1;Lkm;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p2, Lsc0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lsc0;

    iget v1, v0, Lsc0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lsc0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lsc0;

    invoke-direct {v0, p2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p2, v0, Lsc0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lsc0;->i:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, Lsc0;->g:LNp1;

    iget-object p1, v0, Lsc0;->f:Lql;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v7, p1

    move-object p1, p0

    move-object p0, v7

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p0

    check-cast p2, LX32;

    iget-object p2, p2, LX32;->f:LZ32;

    iget-object p2, p2, LZ32;->f:LLp1;

    iget-object p2, p2, LLp1;->a:Ljava/lang/Object;

    move-object v2, p2

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    move v5, v3

    :goto_1
    if-ge v5, v2, :cond_6

    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUp1;

    iget-boolean v6, v6, LUp1;->d:Z

    if-eqz v6, :cond_5

    :goto_2
    iput-object p0, v0, Lsc0;->f:Lql;

    iput-object p1, v0, Lsc0;->g:LNp1;

    iput v4, v0, Lsc0;->i:I

    check-cast p0, LX32;

    invoke-virtual {p0, p1, v0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_3
    check-cast p2, LLp1;

    iget-object p2, p2, LLp1;->a:Ljava/lang/Object;

    move-object v2, p2

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    move v5, v3

    :goto_4
    if-ge v5, v2, :cond_6

    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUp1;

    iget-boolean v6, v6, LUp1;->d:Z

    if-eqz v6, :cond_4

    goto :goto_2

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_5
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_6
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final n(LYp1;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;
    .locals 3

    invoke-interface {p2}, LyF;->getContext()LHG;

    move-result-object v0

    new-instance v1, Ltc0;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, Ltc0;-><init>(LHG;Lkotlin/jvm/functions/Function2;LyF;)V

    check-cast p0, LZ32;

    invoke-virtual {p0, v1, p2}, LZ32;->r0(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static o(JLIJ0;)J
    .locals 4

    sget-object v0, LIJ0;->a:LIJ0;

    if-ne p2, v0, :cond_0

    invoke-static {p0, p1}, LqE;->j(J)I

    move-result v1

    goto :goto_0

    :cond_0
    invoke-static {p0, p1}, LqE;->i(J)I

    move-result v1

    :goto_0
    if-ne p2, v0, :cond_1

    invoke-static {p0, p1}, LqE;->h(J)I

    move-result v2

    goto :goto_1

    :cond_1
    invoke-static {p0, p1}, LqE;->g(J)I

    move-result v2

    :goto_1
    if-ne p2, v0, :cond_2

    invoke-static {p0, p1}, LqE;->i(J)I

    move-result v3

    goto :goto_2

    :cond_2
    invoke-static {p0, p1}, LqE;->j(J)I

    move-result v3

    :goto_2
    if-ne p2, v0, :cond_3

    invoke-static {p0, p1}, LqE;->g(J)I

    move-result p0

    goto :goto_3

    :cond_3
    invoke-static {p0, p1}, LqE;->h(J)I

    move-result p0

    :goto_3
    invoke-static {v1, v2, v3, p0}, LtE;->a(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static p(IJ)J
    .locals 2

    invoke-static {p1, p2}, LqE;->h(J)I

    move-result v0

    and-int/lit8 p0, p0, 0x4

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    invoke-static {p1, p2}, LqE;->i(J)I

    move-result p0

    goto :goto_0

    :cond_0
    move p0, v1

    :goto_0
    invoke-static {p1, p2}, LqE;->g(J)I

    move-result p1

    invoke-static {v1, v0, p0, p1}, LtE;->a(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final q(Lig2;)Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "type: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->r(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "hashCode: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->r(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "javaClass: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->r(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    :goto_0
    if-eqz p0, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "fqName: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, LBR;->c:LBR;

    invoke-virtual {v3, p0}, LBR;->w(LlM;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->r(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->r(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final r(Ljava/lang/StringBuilder;Ljava/lang/String;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0xa

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    return-void
.end method

.method public static final s(LmT1;LHG;ILcr;)Ly90;
    .locals 1

    if-eqz p2, :cond_0

    const/4 v0, -0x3

    if-ne p2, v0, :cond_1

    :cond_0
    sget-object v0, Lcr;->a:Lcr;

    if-ne p3, v0, :cond_1

    return-object p0

    :cond_1
    new-instance v0, LEv;

    invoke-direct {v0, p2, p3, p1, p0}, LDv;-><init>(ILcr;LHG;Ly90;)V

    return-object v0
.end method

.method public static t(Lmt;)Z
    .locals 2

    const-string v0, "callableMemberDescriptor"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LEr;->d:Ljava/util/Set;

    invoke-interface {p0}, LlM;->getName()Lo41;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    sget-object v0, LEr;->c:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {p0}, LIR;->c(LnM;)LRc0;

    move-result-object v1

    invoke-static {v0, v1}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Lkt;->z()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p0}, LhI0;->A(LlM;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-interface {p0}, Lmt;->g()Ljava/util/Collection;

    move-result-object p0

    const-string v0, "getOverriddenDescriptors(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lmt;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LU51;->t(Lmt;)Z

    move-result v0

    if-eqz v0, :cond_4

    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_5
    :goto_1
    const/4 p0, 0x0

    return p0
.end method

.method public static final u(Lgi;Ljava/lang/Object;I)I
    .locals 4

    iget v0, p0, Lgi;->c:I

    if-nez v0, :cond_0

    const/4 p0, -0x1

    return p0

    :cond_0
    :try_start_0
    iget-object v1, p0, Lgi;->a:[I

    invoke-static {v0, p2, v1}, LYI;->c(II[I)I

    move-result v1
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    if-gez v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lgi;->b:[Ljava/lang/Object;

    aget-object v2, v2, v1

    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    :goto_0
    return v1

    :cond_2
    add-int/lit8 v2, v1, 0x1

    :goto_1
    if-ge v2, v0, :cond_4

    iget-object v3, p0, Lgi;->a:[I

    aget v3, v3, v2

    if-ne v3, p2, :cond_4

    iget-object v3, p0, Lgi;->b:[Ljava/lang/Object;

    aget-object v3, v3, v2

    invoke-static {p1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    return v2

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_4
    add-int/lit8 v1, v1, -0x1

    :goto_2
    if-ltz v1, :cond_6

    iget-object v0, p0, Lgi;->a:[I

    aget v0, v0, v1

    if-ne v0, p2, :cond_6

    iget-object v0, p0, Lgi;->b:[Ljava/lang/Object;

    aget-object v0, v0, v1

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    return v1

    :cond_5
    add-int/lit8 v1, v1, -0x1

    goto :goto_2

    :cond_6
    not-int p0, v2

    return p0

    :catch_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p0
.end method

.method public static final v(LMJ1;)Z
    .locals 6

    iget-wide v0, p0, LMJ1;->e:J

    const/16 v2, 0x20

    ushr-long v2, v0, v2

    const-wide v4, 0xffffffffL

    and-long/2addr v4, v0

    cmp-long v2, v2, v4

    if-nez v2, :cond_0

    iget-wide v2, p0, LMJ1;->f:J

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    iget-wide v2, p0, LMJ1;->g:J

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    iget-wide v2, p0, LMJ1;->h:J

    cmp-long p0, v0, v2

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static w(Landroid/content/Context;)V
    .locals 3

    :try_start_0
    sget-object v0, Lcom/facebook/react/soloader/OpenSourceMergedSoMapping;->a:Lcom/facebook/react/soloader/OpenSourceMergedSoMapping;

    sget-boolean v1, Lcom/facebook/soloader/SoLoader;->a:Z

    const-class v1, Lcom/facebook/soloader/SoLoader;

    monitor-enter v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    sput-object v0, Lcom/facebook/soloader/SoLoader;->o:Lcom/facebook/react/soloader/OpenSourceMergedSoMapping;

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v0, 0x0

    :try_start_2
    invoke-static {p0, v0}, Lcom/facebook/soloader/SoLoader;->init(Landroid/content/Context;I)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    sget-object p0, LhP;->a:LtG1;

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    const/16 v0, 0x17

    const/4 v1, 0x1

    if-eqz p0, :cond_2

    if-eq p0, v1, :cond_1

    const/4 v2, 0x2

    if-ne p0, v2, :cond_0

    new-instance p0, LMA1;

    invoke-direct {p0, v0}, LY51;-><init>(I)V

    sget-object v0, LZI;->f:LIA1;

    check-cast v0, LJA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;->override(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    new-instance p0, LKA1;

    invoke-direct {p0, v0}, LY51;-><init>(I)V

    sget-object v0, LZI;->f:LIA1;

    check-cast v0, LJA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;->override(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    new-instance p0, LLA1;

    invoke-direct {p0, v0}, LY51;-><init>(I)V

    sget-object v0, LZI;->f:LIA1;

    check-cast v0, LJA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;->override(Ljava/lang/Object;)V

    :goto_0
    sput-boolean v1, LhP;->b:Z

    invoke-static {}, LHP;->I()V

    invoke-static {}, Lcom/facebook/react/views/view/WindowUtilKt;->setEdgeToEdgeFeatureFlagOn()V

    return-void

    :catchall_0
    move-exception p0

    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    move-exception p0

    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static final x(Llk2;Z)Llk2;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1}, LTA1;->n(Llk2;Z)LzQ;

    move-result-object p1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    invoke-static {p0}, LU51;->y(Llk2;)LKU1;

    move-result-object p1

    if-eqz p1, :cond_1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Llk2;->w0(Z)Llk2;

    move-result-object p0

    return-object p0
.end method

.method public static final y(Llk2;)LKU1;
    .locals 7

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    instance-of v0, p0, LHy0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p0, LHy0;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-nez p0, :cond_1

    goto :goto_4

    :cond_1
    iget-object v0, p0, LHy0;->b:Ljava/util/LinkedHashSet;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v3, 0x0

    move v4, v3

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LtI0;

    invoke-static {v5}, LUg2;->e(LtI0;)Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-virtual {v5}, LtI0;->v0()Llk2;

    move-result-object v4

    invoke-static {v4, v3}, LU51;->x(Llk2;Z)Llk2;

    move-result-object v5

    const/4 v4, 0x1

    :cond_2
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    if-nez v4, :cond_4

    move-object v2, v1

    goto :goto_3

    :cond_4
    iget-object p0, p0, LHy0;->a:LtI0;

    if-eqz p0, :cond_5

    invoke-static {p0}, LUg2;->e(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p0}, LtI0;->v0()Llk2;

    move-result-object p0

    invoke-static {p0, v3}, LU51;->x(Llk2;Z)Llk2;

    move-result-object p0

    goto :goto_2

    :cond_5
    move-object p0, v1

    :cond_6
    :goto_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0, v2}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    new-instance v2, LHy0;

    invoke-direct {v2, v0}, LHy0;-><init>(Ljava/util/AbstractCollection;)V

    iput-object p0, v2, LHy0;->a:LtI0;

    :goto_3
    if-nez v2, :cond_7

    :goto_4
    return-object v1

    :cond_7
    invoke-virtual {v2}, LHy0;->f()LKU1;

    move-result-object p0

    return-object p0
.end method

.method public static final z(Lh11;Ls71;Lv71;)Lh11;
    .locals 1

    new-instance v0, Lw71;

    invoke-direct {v0, p1, p2}, Lw71;-><init>(Ls71;Lv71;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method
