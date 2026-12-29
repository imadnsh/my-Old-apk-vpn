.class public final Lc5;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_DATA_FIELD_NUMBER:I = 0x1

.field public static final AD_DATA_REFRESH_TOKEN_FIELD_NUMBER:I = 0x4

.field public static final AD_DATA_VERSION_FIELD_NUMBER:I = 0x2

.field public static final CAMPAIGN_METADATA_FIELD_NUMBER:I = 0x6

.field private static final DEFAULT_INSTANCE:Lc5;

.field public static final ERROR_FIELD_NUMBER:I = 0x5

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final TRACKING_TOKEN_FIELD_NUMBER:I = 0x3


# instance fields
.field private adDataRefreshToken_:Lus;

.field private adDataVersion_:I

.field private adData_:Lus;

.field private bitField0_:I

.field private campaignMetadata_:LXt;

.field private error_:LL10;

.field private trackingToken_:Lus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc5;

    invoke-direct {v0}, Lc5;-><init>()V

    sput-object v0, Lc5;->DEFAULT_INSTANCE:Lc5;

    const-class v1, Lc5;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lc5;->adData_:Lus;

    iput-object v0, p0, Lc5;->trackingToken_:Lus;

    iput-object v0, p0, Lc5;->adDataRefreshToken_:Lus;

    return-void
.end method

.method public static h()Lc5;
    .locals 1

    sget-object v0, Lc5;->DEFAULT_INSTANCE:Lc5;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lc5;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lc5;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lc5;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lc5;->PARSER:LWl1;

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
    sget-object p1, Lc5;->DEFAULT_INSTANCE:Lc5;

    return-object p1

    :pswitch_2
    new-instance p1, Lb5;

    sget-object p2, Lc5;->DEFAULT_INSTANCE:Lc5;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lc5;

    invoke-direct {p1}, Lc5;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "adData_"

    const-string v2, "adDataVersion_"

    const-string v3, "trackingToken_"

    const-string v4, "adDataRefreshToken_"

    const-string v5, "error_"

    const-string v6, "campaignMetadata_"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\n\u0002\u0004\u0003\n\u0004\n\u0005\u1009\u0000\u0006\u1009\u0001"

    sget-object p3, Lc5;->DEFAULT_INSTANCE:Lc5;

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

.method public final e()Lus;
    .locals 1

    iget-object v0, p0, Lc5;->adData_:Lus;

    return-object v0
.end method

.method public final f()Lus;
    .locals 1

    iget-object v0, p0, Lc5;->adDataRefreshToken_:Lus;

    return-object v0
.end method

.method public final g()LXt;
    .locals 1

    iget-object v0, p0, Lc5;->campaignMetadata_:LXt;

    if-nez v0, :cond_0

    invoke-static {}, LXt;->j()LXt;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final i()LL10;
    .locals 1

    iget-object v0, p0, Lc5;->error_:LL10;

    if-nez v0, :cond_0

    invoke-static {}, LL10;->f()LL10;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final j()Lus;
    .locals 1

    iget-object v0, p0, Lc5;->trackingToken_:Lus;

    return-object v0
.end method

.method public final k()Z
    .locals 1

    iget v0, p0, Lc5;->bitField0_:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final l()Z
    .locals 2

    iget v0, p0, Lc5;->bitField0_:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
