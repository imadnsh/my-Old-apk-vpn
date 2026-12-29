.class public final La5;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_DATA_REFRESH_TOKEN_FIELD_NUMBER:I = 0x6

.field public static final CAMPAIGN_STATE_FIELD_NUMBER:I = 0x4

.field private static final DEFAULT_INSTANCE:La5;

.field public static final DYNAMIC_DEVICE_INFO_FIELD_NUMBER:I = 0x3

.field public static final IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER:I = 0x5

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SESSION_COUNTERS_FIELD_NUMBER:I = 0x1

.field public static final STATIC_DEVICE_INFO_FIELD_NUMBER:I = 0x2


# instance fields
.field private adDataRefreshToken_:Lus;

.field private bitField0_:I

.field private campaignState_:Lbu;

.field private dynamicDeviceInfo_:LBY;

.field private impressionOpportunityId_:Lus;

.field private sessionCounters_:LkR1;

.field private staticDeviceInfo_:LA02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, La5;

    invoke-direct {v0}, La5;-><init>()V

    sput-object v0, La5;->DEFAULT_INSTANCE:La5;

    const-class v1, La5;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, La5;->impressionOpportunityId_:Lus;

    iput-object v0, p0, La5;->adDataRefreshToken_:Lus;

    return-void
.end method

.method public static e(La5;LkR1;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, La5;->sessionCounters_:LkR1;

    iget p1, p0, La5;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, La5;->bitField0_:I

    return-void
.end method

.method public static f(La5;Lbu;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, La5;->campaignState_:Lbu;

    iget p1, p0, La5;->bitField0_:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, La5;->bitField0_:I

    return-void
.end method

.method public static g(La5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, La5;->impressionOpportunityId_:Lus;

    return-void
.end method

.method public static h(La5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, La5;->adDataRefreshToken_:Lus;

    return-void
.end method

.method public static i(La5;LA02;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, La5;->staticDeviceInfo_:LA02;

    iget p1, p0, La5;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, La5;->bitField0_:I

    return-void
.end method

.method public static j(La5;LBY;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, La5;->dynamicDeviceInfo_:LBY;

    iget p1, p0, La5;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, La5;->bitField0_:I

    return-void
.end method

.method public static k()LZ4;
    .locals 1

    sget-object v0, La5;->DEFAULT_INSTANCE:La5;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LZ4;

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
    sget-object p1, La5;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, La5;

    monitor-enter p2

    :try_start_0
    sget-object p1, La5;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, La5;->PARSER:LWl1;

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
    sget-object p1, La5;->DEFAULT_INSTANCE:La5;

    return-object p1

    :pswitch_2
    new-instance p1, LZ4;

    sget-object p2, La5;->DEFAULT_INSTANCE:La5;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, La5;

    invoke-direct {p1}, La5;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "sessionCounters_"

    const-string v2, "staticDeviceInfo_"

    const-string v3, "dynamicDeviceInfo_"

    const-string v4, "campaignState_"

    const-string v5, "impressionOpportunityId_"

    const-string v6, "adDataRefreshToken_"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u1009\u0002\u0004\u1009\u0003\u0005\n\u0006\n"

    sget-object p3, La5;->DEFAULT_INSTANCE:La5;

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
