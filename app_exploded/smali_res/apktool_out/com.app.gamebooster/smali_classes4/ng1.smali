.class public final Lng1;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final CACHED_ASSET_SIZE_BYTES_FIELD_NUMBER:I = 0x6

.field public static final CACHE_HIT_FIELD_NUMBER:I = 0x5

.field public static final CACHING_TIME_MS_FIELD_NUMBER:I = 0x7

.field private static final DEFAULT_INSTANCE:Lng1;

.field public static final ERROR_TOKEN_FIELD_NUMBER:I = 0x3

.field public static final ERROR_TYPE_FIELD_NUMBER:I = 0x1

.field public static final LOAD_TIME_MS_FIELD_NUMBER:I = 0x4

.field public static final MANDATORY_FILES_CACHED_FIELD_NUMBER:I = 0x9

.field public static final MANDATORY_FILES_REQUESTED_FIELD_NUMBER:I = 0x8

.field public static final MESSAGE_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:LWl1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field


# instance fields
.field private bitField0_:I

.field private cacheHit_:Z

.field private cachedAssetSizeBytes_:J

.field private cachingTimeMs_:J

.field private errorToken_:Lus;

.field private errorType_:I

.field private loadTimeMs_:J

.field private mandatoryFilesCached_:I

.field private mandatoryFilesRequested_:I

.field private message_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lng1;

    invoke-direct {v0}, Lng1;-><init>()V

    sput-object v0, Lng1;->DEFAULT_INSTANCE:Lng1;

    const-class v1, Lng1;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lng1;->message_:Ljava/lang/String;

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lng1;->errorToken_:Lus;

    return-void
.end method

.method public static e(Lng1;Z)V
    .locals 1

    iget v0, p0, Lng1;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lng1;->bitField0_:I

    iput-boolean p1, p0, Lng1;->cacheHit_:Z

    return-void
.end method

.method public static f(Lng1;J)V
    .locals 1

    iget v0, p0, Lng1;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lng1;->bitField0_:I

    iput-wide p1, p0, Lng1;->cachedAssetSizeBytes_:J

    return-void
.end method

.method public static g(Lng1;J)V
    .locals 1

    iget v0, p0, Lng1;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lng1;->bitField0_:I

    iput-wide p1, p0, Lng1;->cachingTimeMs_:J

    return-void
.end method

.method public static h(Lng1;I)V
    .locals 1

    iget v0, p0, Lng1;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lng1;->bitField0_:I

    iput p1, p0, Lng1;->mandatoryFilesRequested_:I

    return-void
.end method

.method public static i(Lng1;I)V
    .locals 1

    iget v0, p0, Lng1;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, Lng1;->bitField0_:I

    iput p1, p0, Lng1;->mandatoryFilesCached_:I

    return-void
.end method

.method public static j(Lng1;Log1;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Log1;->getNumber()I

    move-result p1

    iput p1, p0, Lng1;->errorType_:I

    return-void
.end method

.method public static k(Lng1;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lng1;->message_:Ljava/lang/String;

    return-void
.end method

.method public static l(Lng1;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lng1;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lng1;->bitField0_:I

    iput-object p1, p0, Lng1;->errorToken_:Lus;

    return-void
.end method

.method public static m(Lng1;J)V
    .locals 1

    iget v0, p0, Lng1;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lng1;->bitField0_:I

    iput-wide p1, p0, Lng1;->loadTimeMs_:J

    return-void
.end method

.method public static n()Lmg1;
    .locals 1

    sget-object v0, Lng1;->DEFAULT_INSTANCE:Lng1;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lmg1;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lng1;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lng1;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lng1;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lng1;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p2

    return-object p1

    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, Lng1;->DEFAULT_INSTANCE:Lng1;

    return-object p1

    :pswitch_2
    new-instance p1, Lmg1;

    sget-object p2, Lng1;->DEFAULT_INSTANCE:Lng1;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lng1;

    invoke-direct {p1}, Lng1;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "errorType_"

    const-string v2, "message_"

    const-string v3, "errorToken_"

    const-string v4, "loadTimeMs_"

    const-string v5, "cacheHit_"

    const-string v6, "cachedAssetSizeBytes_"

    const-string v7, "cachingTimeMs_"

    const-string v8, "mandatoryFilesRequested_"

    const-string v9, "mandatoryFilesCached_"

    filled-new-array/range {v0 .. v9}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\u000c\u0002\u0208\u0003\u100a\u0000\u0004\u1002\u0001\u0005\u1007\u0002\u0006\u1002\u0003\u0007\u1002\u0004\u0008\u1004\u0005\t\u1004\u0006"

    sget-object p3, Lng1;->DEFAULT_INSTANCE:Lng1;

    invoke-static {p3, p2, p1}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_5
    const/4 p1, 0x0

    return-object p1

    :pswitch_6
    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
