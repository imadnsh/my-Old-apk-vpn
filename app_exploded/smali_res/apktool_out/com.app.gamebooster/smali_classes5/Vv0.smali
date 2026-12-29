.class public final LVv0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final BATTERY_LEVEL_FIELD_NUMBER:I = 0xb

.field public static final BATTERY_STATUS_FIELD_NUMBER:I = 0xc

.field public static final BUNDLE_ID_FIELD_NUMBER:I = 0x1

.field public static final BUNDLE_VERSION_FIELD_NUMBER:I = 0x12

.field public static final CONNECTION_TYPE_FIELD_NUMBER:I = 0x10

.field public static final CURRENT_UI_THEME_FIELD_NUMBER:I = 0x9

.field private static final DEFAULT_INSTANCE:LVv0;

.field public static final DEVICE_MAKE_FIELD_NUMBER:I = 0x2

.field public static final DEVICE_MODEL_FIELD_NUMBER:I = 0x3

.field public static final GRID_TOKEN_FIELD_NUMBER:I = 0x11

.field public static final HASHED_DEVICE_NAME_FIELD_NUMBER:I = 0x8

.field public static final LANGUAGE_FIELD_NUMBER:I = 0xe

.field public static final LOCAL_LIST_FIELD_NUMBER:I = 0xf

.field public static final NETWORK_OPERATOR_FIELD_NUMBER:I = 0xa

.field public static final OS_VERSION_FIELD_NUMBER:I = 0x4

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SYSTEM_BOOT_TIME_FIELD_NUMBER:I = 0xd

.field public static final TOTAL_DISK_SPACE_FIELD_NUMBER:I = 0x6

.field public static final TOTAL_RAM_MEMORY_FIELD_NUMBER:I = 0x7

.field public static final TRACKING_AUTH_STATUS_FIELD_NUMBER:I = 0x5


# instance fields
.field private batteryLevel_:D

.field private batteryStatus_:I

.field private bitField0_:I

.field private bundleId_:Ljava/lang/String;

.field private bundleVersion_:Ljava/lang/String;

.field private connectionType_:Ljava/lang/String;

.field private currentUiTheme_:J

.field private deviceMake_:Ljava/lang/String;

.field private deviceModel_:Ljava/lang/String;

.field private gridToken_:J

.field private hashedDeviceName_:Ljava/lang/String;

.field private language_:Ljava/lang/String;

.field private localList_:Ljava/lang/String;

.field private networkOperator_:Ljava/lang/String;

.field private osVersion_:Ljava/lang/String;

.field private systemBootTime_:J

.field private totalDiskSpace_:J

.field private totalRamMemory_:J

.field private trackingAuthStatus_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LVv0;

    invoke-direct {v0}, LVv0;-><init>()V

    sput-object v0, LVv0;->DEFAULT_INSTANCE:LVv0;

    const-class v1, LVv0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, LVv0;->bundleId_:Ljava/lang/String;

    iput-object v0, p0, LVv0;->deviceMake_:Ljava/lang/String;

    iput-object v0, p0, LVv0;->deviceModel_:Ljava/lang/String;

    iput-object v0, p0, LVv0;->osVersion_:Ljava/lang/String;

    iput-object v0, p0, LVv0;->hashedDeviceName_:Ljava/lang/String;

    iput-object v0, p0, LVv0;->networkOperator_:Ljava/lang/String;

    iput-object v0, p0, LVv0;->language_:Ljava/lang/String;

    iput-object v0, p0, LVv0;->localList_:Ljava/lang/String;

    iput-object v0, p0, LVv0;->connectionType_:Ljava/lang/String;

    iput-object v0, p0, LVv0;->bundleVersion_:Ljava/lang/String;

    return-void
.end method

.method public static e(LVv0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LVv0;->bundleId_:Ljava/lang/String;

    return-void
.end method

.method public static f(LVv0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LVv0;->osVersion_:Ljava/lang/String;

    return-void
.end method

.method public static g(LVv0;J)V
    .locals 0

    iput-wide p1, p0, LVv0;->totalDiskSpace_:J

    return-void
.end method

.method public static h(LVv0;J)V
    .locals 0

    iput-wide p1, p0, LVv0;->totalRamMemory_:J

    return-void
.end method

.method public static i(LVv0;J)V
    .locals 0

    iput-wide p1, p0, LVv0;->currentUiTheme_:J

    return-void
.end method

.method public static j(LVv0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LVv0;->networkOperator_:Ljava/lang/String;

    return-void
.end method

.method public static k(LVv0;D)V
    .locals 0

    iput-wide p1, p0, LVv0;->batteryLevel_:D

    return-void
.end method

.method public static l(LVv0;I)V
    .locals 0

    iput p1, p0, LVv0;->batteryStatus_:I

    return-void
.end method

.method public static m(LVv0;J)V
    .locals 0

    iput-wide p1, p0, LVv0;->systemBootTime_:J

    return-void
.end method

.method public static n(LVv0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LVv0;->language_:Ljava/lang/String;

    return-void
.end method

.method public static o(LVv0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LVv0;->localList_:Ljava/lang/String;

    return-void
.end method

.method public static p(LVv0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LVv0;->connectionType_:Ljava/lang/String;

    return-void
.end method

.method public static q(LVv0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LVv0;->deviceMake_:Ljava/lang/String;

    return-void
.end method

.method public static r(LVv0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LVv0;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LVv0;->bitField0_:I

    iput-object p1, p0, LVv0;->bundleVersion_:Ljava/lang/String;

    return-void
.end method

.method public static s(LVv0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LVv0;->deviceModel_:Ljava/lang/String;

    return-void
.end method

.method public static t()LVv0;
    .locals 1

    sget-object v0, LVv0;->DEFAULT_INSTANCE:LVv0;

    return-object v0
.end method

.method public static u()LUv0;
    .locals 1

    sget-object v0, LVv0;->DEFAULT_INSTANCE:LVv0;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LUv0;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, LVv0;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, LVv0;

    monitor-enter v1

    :try_start_0
    sget-object v0, LVv0;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LVv0;->PARSER:LWl1;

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
    sget-object v0, LVv0;->DEFAULT_INSTANCE:LVv0;

    return-object v0

    :pswitch_2
    new-instance v0, LUv0;

    sget-object v1, LVv0;->DEFAULT_INSTANCE:LVv0;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, LVv0;

    invoke-direct {v0}, LVv0;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "bundleId_"

    const-string v4, "deviceMake_"

    const-string v5, "deviceModel_"

    const-string v6, "osVersion_"

    const-string v7, "trackingAuthStatus_"

    const-string v8, "totalDiskSpace_"

    const-string v9, "totalRamMemory_"

    const-string v10, "hashedDeviceName_"

    const-string v11, "currentUiTheme_"

    const-string v12, "networkOperator_"

    const-string v13, "batteryLevel_"

    const-string v14, "batteryStatus_"

    const-string v15, "systemBootTime_"

    const-string v16, "language_"

    const-string v17, "localList_"

    const-string v18, "connectionType_"

    const-string v19, "gridToken_"

    const-string v20, "bundleVersion_"

    filled-new-array/range {v2 .. v20}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0000\u0000\u0001\u0208\u0002\u0208\u0003\u0208\u0004\u0208\u0005\u1004\u0000\u0006\u0002\u0007\u0002\u0008\u0208\t\u0002\n\u0208\u000b\u0000\u000c\u0004\r\u0002\u000e\u0208\u000f\u0208\u0010\u0208\u0011\u1003\u0001\u0012\u1208\u0002"

    sget-object v2, LVv0;->DEFAULT_INSTANCE:LVv0;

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
