.class public final LXt;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_DATA_REFRESH_DELAY_MS_FIELD_NUMBER:I = 0x4

.field public static final ASSETS_TO_CACHE_FIELD_NUMBER:I = 0x3

.field public static final CAMPAIGN_STATE_DATA_FIELD_NUMBER:I = 0x2

.field public static final CAMPAIGN_STATE_DATA_VERSION_FIELD_NUMBER:I = 0x1

.field private static final DEFAULT_INSTANCE:LXt;

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final TTL_SECONDS_FIELD_NUMBER:I = 0x5


# instance fields
.field private adDataRefreshDelayMs_:I

.field private assetsToCache_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private campaignStateDataVersion_:I

.field private campaignStateData_:Lus;

.field private ttlSeconds_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LXt;

    invoke-direct {v0}, LXt;-><init>()V

    sput-object v0, LXt;->DEFAULT_INSTANCE:LXt;

    const-class v1, LXt;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, LXt;->campaignStateData_:Lus;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, LXt;->assetsToCache_:Lky0;

    return-void
.end method

.method public static j()LXt;
    .locals 1

    sget-object v0, LXt;->DEFAULT_INSTANCE:LXt;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LXt;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LXt;

    monitor-enter p2

    :try_start_0
    sget-object p1, LXt;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LXt;->PARSER:LWl1;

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
    sget-object p1, LXt;->DEFAULT_INSTANCE:LXt;

    return-object p1

    :pswitch_2
    new-instance p1, Lb5;

    sget-object p2, LXt;->DEFAULT_INSTANCE:LXt;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LXt;

    invoke-direct {p1}, LXt;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "campaignStateDataVersion_"

    const-string v1, "campaignStateData_"

    const-string v2, "assetsToCache_"

    const-class v3, LWt;

    const-string v4, "adDataRefreshDelayMs_"

    const-string v5, "ttlSeconds_"

    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u0004\u0002\n\u0003\u001b\u0004\u0004\u0005\u0004"

    sget-object p3, LXt;->DEFAULT_INSTANCE:LXt;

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

.method public final e()I
    .locals 1

    iget v0, p0, LXt;->adDataRefreshDelayMs_:I

    return v0
.end method

.method public final f()I
    .locals 1

    iget-object v0, p0, LXt;->assetsToCache_:Lky0;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public final g()Lky0;
    .locals 1

    iget-object v0, p0, LXt;->assetsToCache_:Lky0;

    return-object v0
.end method

.method public final h()Lus;
    .locals 1

    iget-object v0, p0, LXt;->campaignStateData_:Lus;

    return-object v0
.end method

.method public final i()I
    .locals 1

    iget v0, p0, LXt;->campaignStateDataVersion_:I

    return v0
.end method

.method public final k()I
    .locals 1

    iget v0, p0, LXt;->ttlSeconds_:I

    return v0
.end method
