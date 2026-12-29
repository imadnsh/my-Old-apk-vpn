.class public final LxY;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ACCESSIBILITY_DISPLAY_DALTONIZER_FIELD_NUMBER:I = 0x16

.field public static final ADB_ENABLED_FIELD_NUMBER:I = 0x5

.field public static final AIRPLANE_MODE_FIELD_NUMBER:I = 0xb

.field public static final ANIMATOR_SCALE_FIELD_NUMBER:I = 0x15

.field public static final CHARGING_TYPE_FIELD_NUMBER:I = 0xf

.field private static final DEFAULT_INSTANCE:LxY;

.field public static final DEVICE_ELAPSED_REALTIME_FIELD_NUMBER:I = 0xa

.field public static final DEVICE_UP_TIME_FIELD_NUMBER:I = 0x9

.field public static final DISPLAY_INVERSION_ENABLED_FIELD_NUMBER:I = 0x17

.field public static final FONT_SCALE_FIELD_NUMBER:I = 0x14

.field public static final FREE_DISK_SPACE_INTERNAL_FIELD_NUMBER:I = 0x10

.field public static final JVM_FREE_MEMORY_FIELD_NUMBER:I = 0x12

.field public static final JVM_TOTAL_MEMORY_FIELD_NUMBER:I = 0x13

.field public static final MAX_VOLUME_FIELD_NUMBER:I = 0x8

.field public static final NETWORK_CAPABILITY_TRANSPORTS_FIELD_NUMBER:I = 0xe

.field public static final NETWORK_CONNECTED_FIELD_NUMBER:I = 0x1

.field public static final NETWORK_METERED_FIELD_NUMBER:I = 0x3

.field public static final NETWORK_TYPE_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SCREEN_BRIGHTNESS_FIELD_NUMBER:I = 0x11

.field public static final SD_CARD_PRESENT_FIELD_NUMBER:I = 0xd

.field public static final STAY_ON_WHILE_PLUGGED_IN_FIELD_NUMBER:I = 0xc

.field public static final TELEPHONY_MANAGER_NETWORK_TYPE_FIELD_NUMBER:I = 0x4

.field public static final USB_CONNECTED_FIELD_NUMBER:I = 0x6

.field public static final VOLUME_FIELD_NUMBER:I = 0x7


# instance fields
.field private accessibilityDisplayDaltonizer_:I

.field private adbEnabled_:Z

.field private airplaneMode_:Z

.field private animatorScale_:F

.field private bitField0_:I

.field private chargingType_:I

.field private deviceElapsedRealtime_:J

.field private deviceUpTime_:J

.field private displayInversionEnabled_:Z

.field private fontScale_:F

.field private freeDiskSpaceInternal_:J

.field private jvmFreeMemory_:J

.field private jvmTotalMemory_:J

.field private maxVolume_:D

.field private networkCapabilityTransports_:LM71;

.field private networkConnected_:Z

.field private networkMetered_:Z

.field private networkType_:I

.field private screenBrightness_:D

.field private sdCardPresent_:Z

.field private stayOnWhilePluggedIn_:Z

.field private telephonyManagerNetworkType_:I

.field private usbConnected_:Z

.field private volume_:D


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LxY;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, LxY;->DEFAULT_INSTANCE:LxY;

    const-class v1, LxY;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static A(LxY;Z)V
    .locals 2

    iget v0, p0, LxY;->bitField0_:I

    const/high16 v1, 0x400000

    or-int/2addr v0, v1

    iput v0, p0, LxY;->bitField0_:I

    iput-boolean p1, p0, LxY;->displayInversionEnabled_:Z

    return-void
.end method

.method public static B()LwY;
    .locals 1

    sget-object v0, LxY;->DEFAULT_INSTANCE:LxY;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LwY;

    return-object v0
.end method

.method public static e(LxY;Z)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LxY;->bitField0_:I

    iput-boolean p1, p0, LxY;->networkConnected_:Z

    return-void
.end method

.method public static f(LxY;I)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, LxY;->bitField0_:I

    iput p1, p0, LxY;->networkType_:I

    return-void
.end method

.method public static g(LxY;Z)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LxY;->bitField0_:I

    iput-boolean p1, p0, LxY;->networkMetered_:Z

    return-void
.end method

.method public static h(LxY;I)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, LxY;->bitField0_:I

    iput p1, p0, LxY;->telephonyManagerNetworkType_:I

    return-void
.end method

.method public static i(LxY;Z)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, LxY;->bitField0_:I

    iput-boolean p1, p0, LxY;->adbEnabled_:Z

    return-void
.end method

.method public static j(LxY;Z)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, LxY;->bitField0_:I

    iput-boolean p1, p0, LxY;->usbConnected_:Z

    return-void
.end method

.method public static k(LxY;D)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, LxY;->bitField0_:I

    iput-wide p1, p0, LxY;->volume_:D

    return-void
.end method

.method public static l(LxY;D)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, LxY;->bitField0_:I

    iput-wide p1, p0, LxY;->maxVolume_:D

    return-void
.end method

.method public static m(LxY;J)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, LxY;->bitField0_:I

    iput-wide p1, p0, LxY;->deviceUpTime_:J

    return-void
.end method

.method public static n(LxY;J)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, LxY;->bitField0_:I

    iput-wide p1, p0, LxY;->deviceElapsedRealtime_:J

    return-void
.end method

.method public static o(LxY;Z)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, LxY;->bitField0_:I

    iput-boolean p1, p0, LxY;->airplaneMode_:Z

    return-void
.end method

.method public static p(LxY;Z)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, LxY;->bitField0_:I

    iput-boolean p1, p0, LxY;->stayOnWhilePluggedIn_:Z

    return-void
.end method

.method public static q(LxY;Z)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit16 v0, v0, 0x1000

    iput v0, p0, LxY;->bitField0_:I

    iput-boolean p1, p0, LxY;->sdCardPresent_:Z

    return-void
.end method

.method public static r(LxY;LM71;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LxY;->networkCapabilityTransports_:LM71;

    iget p1, p0, LxY;->bitField0_:I

    or-int/lit16 p1, p1, 0x2000

    iput p1, p0, LxY;->bitField0_:I

    return-void
.end method

.method public static s(LxY;I)V
    .locals 1

    iget v0, p0, LxY;->bitField0_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, LxY;->bitField0_:I

    iput p1, p0, LxY;->chargingType_:I

    return-void
.end method

.method public static t(LxY;J)V
    .locals 2

    iget v0, p0, LxY;->bitField0_:I

    const v1, 0x8000

    or-int/2addr v0, v1

    iput v0, p0, LxY;->bitField0_:I

    iput-wide p1, p0, LxY;->freeDiskSpaceInternal_:J

    return-void
.end method

.method public static u(LxY;D)V
    .locals 2

    iget v0, p0, LxY;->bitField0_:I

    const/high16 v1, 0x10000

    or-int/2addr v0, v1

    iput v0, p0, LxY;->bitField0_:I

    iput-wide p1, p0, LxY;->screenBrightness_:D

    return-void
.end method

.method public static v(LxY;J)V
    .locals 2

    iget v0, p0, LxY;->bitField0_:I

    const/high16 v1, 0x20000

    or-int/2addr v0, v1

    iput v0, p0, LxY;->bitField0_:I

    iput-wide p1, p0, LxY;->jvmFreeMemory_:J

    return-void
.end method

.method public static w(LxY;J)V
    .locals 2

    iget v0, p0, LxY;->bitField0_:I

    const/high16 v1, 0x40000

    or-int/2addr v0, v1

    iput v0, p0, LxY;->bitField0_:I

    iput-wide p1, p0, LxY;->jvmTotalMemory_:J

    return-void
.end method

.method public static x(LxY;F)V
    .locals 2

    iget v0, p0, LxY;->bitField0_:I

    const/high16 v1, 0x80000

    or-int/2addr v0, v1

    iput v0, p0, LxY;->bitField0_:I

    iput p1, p0, LxY;->fontScale_:F

    return-void
.end method

.method public static y(LxY;F)V
    .locals 2

    iget v0, p0, LxY;->bitField0_:I

    const/high16 v1, 0x100000

    or-int/2addr v0, v1

    iput v0, p0, LxY;->bitField0_:I

    iput p1, p0, LxY;->animatorScale_:F

    return-void
.end method

.method public static z(LxY;I)V
    .locals 2

    iget v0, p0, LxY;->bitField0_:I

    const/high16 v1, 0x200000

    or-int/2addr v0, v1

    iput v0, p0, LxY;->bitField0_:I

    iput p1, p0, LxY;->accessibilityDisplayDaltonizer_:I

    return-void
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, LxY;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, LxY;

    monitor-enter v1

    :try_start_0
    sget-object v0, LxY;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LxY;->PARSER:LWl1;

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
    sget-object v0, LxY;->DEFAULT_INSTANCE:LxY;

    return-object v0

    :pswitch_2
    new-instance v0, LwY;

    sget-object v1, LxY;->DEFAULT_INSTANCE:LxY;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, LxY;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "networkConnected_"

    const-string v4, "networkType_"

    const-string v5, "networkMetered_"

    const-string v6, "telephonyManagerNetworkType_"

    const-string v7, "adbEnabled_"

    const-string v8, "usbConnected_"

    const-string v9, "volume_"

    const-string v10, "maxVolume_"

    const-string v11, "deviceUpTime_"

    const-string v12, "deviceElapsedRealtime_"

    const-string v13, "airplaneMode_"

    const-string v14, "stayOnWhilePluggedIn_"

    const-string v15, "sdCardPresent_"

    const-string v16, "networkCapabilityTransports_"

    const-string v17, "chargingType_"

    const-string v18, "freeDiskSpaceInternal_"

    const-string v19, "screenBrightness_"

    const-string v20, "jvmFreeMemory_"

    const-string v21, "jvmTotalMemory_"

    const-string v22, "fontScale_"

    const-string v23, "animatorScale_"

    const-string v24, "accessibilityDisplayDaltonizer_"

    const-string v25, "displayInversionEnabled_"

    filled-new-array/range {v2 .. v25}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0000\u0000\u0001\u1007\u0000\u0002\u1004\u0001\u0003\u1007\u0002\u0004\u1004\u0003\u0005\u1007\u0004\u0006\u1007\u0005\u0007\u1000\u0006\u0008\u1000\u0007\t\u1002\u0008\n\u1002\t\u000b\u1007\n\u000c\u1007\u000b\r\u1007\u000c\u000e\u1009\r\u000f\u1004\u000e\u0010\u1002\u000f\u0011\u1000\u0010\u0012\u1002\u0011\u0013\u1002\u0012\u0014\u1001\u0013\u0015\u1001\u0014\u0016\u1004\u0015\u0017\u1007\u0016"

    sget-object v2, LxY;->DEFAULT_INSTANCE:LxY;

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
