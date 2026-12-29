.class public final LBY;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ACCELEROMETER_SAMPLES_FIELD_NUMBER:I = 0x16

.field public static final ANDROID_FIELD_NUMBER:I = 0xc

.field public static final APP_ACTIVE_FIELD_NUMBER:I = 0x11

.field public static final BATTERY_LEVEL_FIELD_NUMBER:I = 0xe

.field public static final BATTERY_STATUS_FIELD_NUMBER:I = 0xf

.field public static final CONNECTION_TYPE_FIELD_NUMBER:I = 0x10

.field private static final DEFAULT_INSTANCE:LBY;

.field public static final FREE_DISK_SPACE_FIELD_NUMBER:I = 0x5

.field public static final FREE_RAM_MEMORY_FIELD_NUMBER:I = 0x6

.field public static final IOS_FIELD_NUMBER:I = 0xd

.field public static final LANGUAGE_FIELD_NUMBER:I = 0x1

.field public static final LIMITED_OPEN_AD_TRACKING_FIELD_NUMBER:I = 0xb

.field public static final LIMITED_TRACKING_FIELD_NUMBER:I = 0xa

.field public static final LOW_POWER_MODE_FIELD_NUMBER:I = 0x12

.field public static final NETWORK_OPERATOR_FIELD_NUMBER:I = 0x2

.field public static final NETWORK_OPERATOR_NAME_FIELD_NUMBER:I = 0x3

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SCREEN_HEIGHT_FIELD_NUMBER:I = 0x15

.field public static final SCREEN_WIDTH_FIELD_NUMBER:I = 0x14

.field public static final TIME_ZONE_FIELD_NUMBER:I = 0x8

.field public static final TIME_ZONE_OFFSET_FIELD_NUMBER:I = 0x9

.field public static final USER_ID_FIELD_NUMBER:I = 0x13

.field public static final WEB_FIELD_NUMBER:I = 0x17

.field public static final WIRED_HEADSET_FIELD_NUMBER:I = 0x7


# instance fields
.field private accelerometerSamples_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private appActive_:Z

.field private batteryLevel_:D

.field private batteryStatus_:I

.field private bitField0_:I

.field private connectionType_:I

.field private freeDiskSpace_:J

.field private freeRamMemory_:J

.field private language_:Ljava/lang/String;

.field private limitedOpenAdTracking_:Z

.field private limitedTracking_:Z

.field private lowPowerMode_:Z

.field private networkOperatorName_:Ljava/lang/String;

.field private networkOperator_:Ljava/lang/String;

.field private platformSpecificCase_:I

.field private platformSpecific_:Ljava/lang/Object;

.field private screenHeight_:I

.field private screenWidth_:I

.field private timeZoneOffset_:J

.field private timeZone_:Ljava/lang/String;

.field private userId_:Ljava/lang/String;

.field private wiredHeadset_:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LBY;

    invoke-direct {v0}, LBY;-><init>()V

    sput-object v0, LBY;->DEFAULT_INSTANCE:LBY;

    const-class v1, LBY;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LBY;->platformSpecificCase_:I

    const-string v0, ""

    iput-object v0, p0, LBY;->language_:Ljava/lang/String;

    iput-object v0, p0, LBY;->networkOperator_:Ljava/lang/String;

    iput-object v0, p0, LBY;->networkOperatorName_:Ljava/lang/String;

    iput-object v0, p0, LBY;->timeZone_:Ljava/lang/String;

    iput-object v0, p0, LBY;->userId_:Ljava/lang/String;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, LBY;->accelerometerSamples_:Lky0;

    return-void
.end method

.method public static e(LBY;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LBY;->bitField0_:I

    iput-object p1, p0, LBY;->language_:Ljava/lang/String;

    return-void
.end method

.method public static f(LBY;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, LBY;->bitField0_:I

    iput-object p1, p0, LBY;->networkOperator_:Ljava/lang/String;

    return-void
.end method

.method public static g(LBY;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LBY;->bitField0_:I

    iput-object p1, p0, LBY;->networkOperatorName_:Ljava/lang/String;

    return-void
.end method

.method public static h(LBY;J)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, LBY;->bitField0_:I

    iput-wide p1, p0, LBY;->freeDiskSpace_:J

    return-void
.end method

.method public static i(LBY;J)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, LBY;->bitField0_:I

    iput-wide p1, p0, LBY;->freeRamMemory_:J

    return-void
.end method

.method public static j(LBY;Z)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, LBY;->bitField0_:I

    iput-boolean p1, p0, LBY;->wiredHeadset_:Z

    return-void
.end method

.method public static k(LBY;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, LBY;->bitField0_:I

    iput-object p1, p0, LBY;->timeZone_:Ljava/lang/String;

    return-void
.end method

.method public static l(LBY;J)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, LBY;->bitField0_:I

    iput-wide p1, p0, LBY;->timeZoneOffset_:J

    return-void
.end method

.method public static m(LBY;Z)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, LBY;->bitField0_:I

    iput-boolean p1, p0, LBY;->limitedTracking_:Z

    return-void
.end method

.method public static n(LBY;Z)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, LBY;->bitField0_:I

    iput-boolean p1, p0, LBY;->limitedOpenAdTracking_:Z

    return-void
.end method

.method public static o(LBY;D)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, LBY;->bitField0_:I

    iput-wide p1, p0, LBY;->batteryLevel_:D

    return-void
.end method

.method public static p(LBY;I)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, LBY;->bitField0_:I

    iput p1, p0, LBY;->batteryStatus_:I

    return-void
.end method

.method public static q(LBY;LvY;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LvY;->getNumber()I

    move-result p1

    iput p1, p0, LBY;->connectionType_:I

    iget p1, p0, LBY;->bitField0_:I

    or-int/lit16 p1, p1, 0x1000

    iput p1, p0, LBY;->bitField0_:I

    return-void
.end method

.method public static r(LBY;Z)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit16 v0, v0, 0x2000

    iput v0, p0, LBY;->bitField0_:I

    iput-boolean p1, p0, LBY;->appActive_:Z

    return-void
.end method

.method public static s(LBY;Z)V
    .locals 1

    iget v0, p0, LBY;->bitField0_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, LBY;->bitField0_:I

    iput-boolean p1, p0, LBY;->lowPowerMode_:Z

    return-void
.end method

.method public static t(LBY;I)V
    .locals 2

    iget v0, p0, LBY;->bitField0_:I

    const/high16 v1, 0x10000

    or-int/2addr v0, v1

    iput v0, p0, LBY;->bitField0_:I

    iput p1, p0, LBY;->screenWidth_:I

    return-void
.end method

.method public static u(LBY;I)V
    .locals 2

    iget v0, p0, LBY;->bitField0_:I

    const/high16 v1, 0x20000

    or-int/2addr v0, v1

    iput v0, p0, LBY;->bitField0_:I

    iput p1, p0, LBY;->screenHeight_:I

    return-void
.end method

.method public static v(LBY;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, LBY;->accelerometerSamples_:Lky0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lky0;)Lky0;

    move-result-object v0

    iput-object v0, p0, LBY;->accelerometerSamples_:Lky0;

    :cond_0
    iget-object p0, p0, LBY;->accelerometerSamples_:Lky0;

    invoke-static {p1, p0}, LE1;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static w(LBY;LxY;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LBY;->platformSpecific_:Ljava/lang/Object;

    const/16 p1, 0xc

    iput p1, p0, LBY;->platformSpecificCase_:I

    return-void
.end method

.method public static y()LyY;
    .locals 1

    sget-object v0, LBY;->DEFAULT_INSTANCE:LBY;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LyY;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, LBY;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, LBY;

    monitor-enter v1

    :try_start_0
    sget-object v0, LBY;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LBY;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    return-object v0

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    return-object v0

    :pswitch_1
    sget-object v0, LBY;->DEFAULT_INSTANCE:LBY;

    return-object v0

    :pswitch_2
    new-instance v0, LyY;

    sget-object v1, LBY;->DEFAULT_INSTANCE:LBY;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, LBY;

    invoke-direct {v0}, LBY;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "platformSpecific_"

    const-string v3, "platformSpecificCase_"

    const-string v4, "bitField0_"

    const-string v5, "language_"

    const-string v6, "networkOperator_"

    const-string v7, "networkOperatorName_"

    const-string v8, "freeDiskSpace_"

    const-string v9, "freeRamMemory_"

    const-string v10, "wiredHeadset_"

    const-string v11, "timeZone_"

    const-string v12, "timeZoneOffset_"

    const-string v13, "limitedTracking_"

    const-string v14, "limitedOpenAdTracking_"

    const-class v15, LxY;

    const-class v16, LzY;

    const-string v17, "batteryLevel_"

    const-string v18, "batteryStatus_"

    const-string v19, "connectionType_"

    const-string v20, "appActive_"

    const-string v21, "lowPowerMode_"

    const-string v22, "userId_"

    const-string v23, "screenWidth_"

    const-string v24, "screenHeight_"

    const-string v25, "accelerometerSamples_"

    const-class v26, LuY;

    const-class v27, LAY;

    filled-new-array/range {v2 .. v27}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0016\u0001\u0001\u0001\u0017\u0016\u0000\u0001\u0000\u0001\u1208\u0000\u0002\u1208\u0001\u0003\u1208\u0002\u0005\u1002\u0003\u0006\u1002\u0004\u0007\u1007\u0005\u0008\u1208\u0006\t\u1002\u0007\n\u1007\u0008\u000b\u1007\t\u000c<\u0000\r<\u0000\u000e\u1000\n\u000f\u1004\u000b\u0010\u100c\u000c\u0011\u1007\r\u0012\u1007\u000e\u0013\u1208\u000f\u0014\u100b\u0010\u0015\u100b\u0011\u0016\u001b\u0017<\u0000"

    sget-object v2, LBY;->DEFAULT_INSTANCE:LBY;

    invoke-static {v2, v1, v0}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_5
    const/4 v0, 0x0

    return-object v0

    :pswitch_6
    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0

    nop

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

.method public final x()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LBY;->accelerometerSamples_:Lky0;

    return-object v0
.end method
