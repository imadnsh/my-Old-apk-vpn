.class public final LA02;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ANDROID_FIELD_NUMBER:I = 0x13

.field public static final APP_DEBUGGABLE_FIELD_NUMBER:I = 0x3

.field public static final BUNDLE_ID_FIELD_NUMBER:I = 0x1

.field public static final BUNDLE_VERSION_FIELD_NUMBER:I = 0x2

.field public static final CPU_COUNT_FIELD_NUMBER:I = 0x11

.field public static final CPU_MODEL_FIELD_NUMBER:I = 0x10

.field private static final DEFAULT_INSTANCE:LA02;

.field public static final DEVICE_MAKE_FIELD_NUMBER:I = 0x6

.field public static final DEVICE_MODEL_FIELD_NUMBER:I = 0x7

.field public static final GPU_MODEL_FIELD_NUMBER:I = 0x12

.field public static final IOS_FIELD_NUMBER:I = 0x14

.field public static final KEYBOARD_LANGUAGES_FIELD_NUMBER:I = 0x16

.field public static final MADE_WITH_UNITY_FIELD_NUMBER:I = 0x15

.field public static final OS_VERSION_FIELD_NUMBER:I = 0x5

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final ROOTED_FIELD_NUMBER:I = 0x4

.field public static final SCREEN_DENSITY_FIELD_NUMBER:I = 0x9

.field public static final SCREEN_HEIGHT_FIELD_NUMBER:I = 0xb

.field public static final SCREEN_SIZE_FIELD_NUMBER:I = 0xc

.field public static final SCREEN_WIDTH_FIELD_NUMBER:I = 0xa

.field public static final STORES_FIELD_NUMBER:I = 0xd

.field public static final TOTAL_DISK_SPACE_BYTES_FIELD_NUMBER:I = 0x17

.field public static final TOTAL_DISK_SPACE_FIELD_NUMBER:I = 0xe

.field public static final TOTAL_RAM_MEMORY_FIELD_NUMBER:I = 0xf

.field public static final WEBVIEW_UA_FIELD_NUMBER:I = 0x8

.field public static final WEB_FIELD_NUMBER:I = 0x18


# instance fields
.field private appDebuggable_:Z

.field private bitField0_:I

.field private bundleId_:Ljava/lang/String;

.field private bundleVersion_:Ljava/lang/String;

.field private cpuCount_:J

.field private cpuModel_:Ljava/lang/String;

.field private deviceMake_:Ljava/lang/String;

.field private deviceModel_:Ljava/lang/String;

.field private gpuModel_:Ljava/lang/String;

.field private keyboardLanguages_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private madeWithUnity_:Z

.field private osVersion_:Ljava/lang/String;

.field private platformSpecificCase_:I

.field private platformSpecific_:Ljava/lang/Object;

.field private rooted_:Z

.field private screenDensity_:I

.field private screenHeight_:I

.field private screenSize_:I

.field private screenWidth_:I

.field private stores_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private totalDiskSpaceBytes_:J

.field private totalDiskSpace_:J

.field private totalRamMemory_:J

.field private webviewUa_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LA02;

    invoke-direct {v0}, LA02;-><init>()V

    sput-object v0, LA02;->DEFAULT_INSTANCE:LA02;

    const-class v1, LA02;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LA02;->platformSpecificCase_:I

    const-string v0, ""

    iput-object v0, p0, LA02;->bundleId_:Ljava/lang/String;

    iput-object v0, p0, LA02;->bundleVersion_:Ljava/lang/String;

    iput-object v0, p0, LA02;->osVersion_:Ljava/lang/String;

    iput-object v0, p0, LA02;->deviceMake_:Ljava/lang/String;

    iput-object v0, p0, LA02;->deviceModel_:Ljava/lang/String;

    iput-object v0, p0, LA02;->webviewUa_:Ljava/lang/String;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v1

    iput-object v1, p0, LA02;->stores_:Lky0;

    iput-object v0, p0, LA02;->cpuModel_:Ljava/lang/String;

    iput-object v0, p0, LA02;->gpuModel_:Ljava/lang/String;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, LA02;->keyboardLanguages_:Lky0;

    return-void
.end method

.method public static A(LA02;Lw02;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LA02;->platformSpecific_:Ljava/lang/Object;

    const/16 p1, 0x13

    iput p1, p0, LA02;->platformSpecificCase_:I

    return-void
.end method

.method public static D()Lx02;
    .locals 1

    sget-object v0, LA02;->DEFAULT_INSTANCE:LA02;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lx02;

    return-object v0
.end method

.method public static e(LA02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LA02;->bitField0_:I

    iput-object p1, p0, LA02;->bundleId_:Ljava/lang/String;

    return-void
.end method

.method public static f(LA02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, LA02;->bitField0_:I

    iput-object p1, p0, LA02;->bundleVersion_:Ljava/lang/String;

    return-void
.end method

.method public static g(LA02;Z)V
    .locals 1

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LA02;->bitField0_:I

    iput-boolean p1, p0, LA02;->appDebuggable_:Z

    return-void
.end method

.method public static h(LA02;Z)V
    .locals 1

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, LA02;->bitField0_:I

    iput-boolean p1, p0, LA02;->rooted_:Z

    return-void
.end method

.method public static i(LA02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, LA02;->bitField0_:I

    iput-object p1, p0, LA02;->osVersion_:Ljava/lang/String;

    return-void
.end method

.method public static j(LA02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, LA02;->bitField0_:I

    iput-object p1, p0, LA02;->deviceMake_:Ljava/lang/String;

    return-void
.end method

.method public static k(LA02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, LA02;->bitField0_:I

    iput-object p1, p0, LA02;->deviceModel_:Ljava/lang/String;

    return-void
.end method

.method public static l(LA02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, LA02;->bitField0_:I

    iput-object p1, p0, LA02;->webviewUa_:Ljava/lang/String;

    return-void
.end method

.method public static m(LA02;I)V
    .locals 1

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, LA02;->bitField0_:I

    iput p1, p0, LA02;->screenDensity_:I

    return-void
.end method

.method public static n(LA02;I)V
    .locals 1

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, LA02;->bitField0_:I

    iput p1, p0, LA02;->screenWidth_:I

    return-void
.end method

.method public static o(LA02;I)V
    .locals 1

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, LA02;->bitField0_:I

    iput p1, p0, LA02;->screenHeight_:I

    return-void
.end method

.method public static p(LA02;I)V
    .locals 1

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, LA02;->bitField0_:I

    iput p1, p0, LA02;->screenSize_:I

    return-void
.end method

.method public static q(LA02;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, LA02;->stores_:Lky0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lky0;)Lky0;

    move-result-object v0

    iput-object v0, p0, LA02;->stores_:Lky0;

    :cond_0
    iget-object p0, p0, LA02;->stores_:Lky0;

    invoke-static {p1, p0}, LE1;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static r(LA02;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, LA02;->stores_:Lky0;

    return-void
.end method

.method public static s(LA02;J)V
    .locals 1

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit16 v0, v0, 0x1000

    iput v0, p0, LA02;->bitField0_:I

    iput-wide p1, p0, LA02;->totalDiskSpace_:J

    return-void
.end method

.method public static t(LA02;J)V
    .locals 1

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit16 v0, v0, 0x2000

    iput v0, p0, LA02;->bitField0_:I

    iput-wide p1, p0, LA02;->totalRamMemory_:J

    return-void
.end method

.method public static u(LA02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LA02;->bitField0_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, LA02;->bitField0_:I

    iput-object p1, p0, LA02;->cpuModel_:Ljava/lang/String;

    return-void
.end method

.method public static v(LA02;J)V
    .locals 2

    iget v0, p0, LA02;->bitField0_:I

    const v1, 0x8000

    or-int/2addr v0, v1

    iput v0, p0, LA02;->bitField0_:I

    iput-wide p1, p0, LA02;->cpuCount_:J

    return-void
.end method

.method public static w(LA02;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LA02;->bitField0_:I

    const/high16 v1, 0x10000

    or-int/2addr v0, v1

    iput v0, p0, LA02;->bitField0_:I

    iput-object p1, p0, LA02;->gpuModel_:Ljava/lang/String;

    return-void
.end method

.method public static x(LA02;Z)V
    .locals 2

    iget v0, p0, LA02;->bitField0_:I

    const/high16 v1, 0x20000

    or-int/2addr v0, v1

    iput v0, p0, LA02;->bitField0_:I

    iput-boolean p1, p0, LA02;->madeWithUnity_:Z

    return-void
.end method

.method public static y(LA02;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, LA02;->keyboardLanguages_:Lky0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lky0;)Lky0;

    move-result-object v0

    iput-object v0, p0, LA02;->keyboardLanguages_:Lky0;

    :cond_0
    iget-object p0, p0, LA02;->keyboardLanguages_:Lky0;

    invoke-static {p1, p0}, LE1;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static z(LA02;J)V
    .locals 2

    iget v0, p0, LA02;->bitField0_:I

    const/high16 v1, 0x40000

    or-int/2addr v0, v1

    iput v0, p0, LA02;->bitField0_:I

    iput-wide p1, p0, LA02;->totalDiskSpaceBytes_:J

    return-void
.end method


# virtual methods
.method public final B()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LA02;->keyboardLanguages_:Lky0;

    return-object v0
.end method

.method public final C()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LA02;->stores_:Lky0;

    return-object v0
.end method

.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, LA02;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, LA02;

    monitor-enter v1

    :try_start_0
    sget-object v0, LA02;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LA02;->PARSER:LWl1;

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
    sget-object v0, LA02;->DEFAULT_INSTANCE:LA02;

    return-object v0

    :pswitch_2
    new-instance v0, Lx02;

    sget-object v1, LA02;->DEFAULT_INSTANCE:LA02;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, LA02;

    invoke-direct {v0}, LA02;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "platformSpecific_"

    const-string v3, "platformSpecificCase_"

    const-string v4, "bitField0_"

    const-string v5, "bundleId_"

    const-string v6, "bundleVersion_"

    const-string v7, "appDebuggable_"

    const-string v8, "rooted_"

    const-string v9, "osVersion_"

    const-string v10, "deviceMake_"

    const-string v11, "deviceModel_"

    const-string v12, "webviewUa_"

    const-string v13, "screenDensity_"

    const-string v14, "screenWidth_"

    const-string v15, "screenHeight_"

    const-string v16, "screenSize_"

    const-string v17, "stores_"

    const-string v18, "totalDiskSpace_"

    const-string v19, "totalRamMemory_"

    const-string v20, "cpuModel_"

    const-string v21, "cpuCount_"

    const-string v22, "gpuModel_"

    const-class v23, Lw02;

    const-class v24, Ly02;

    const-string v25, "madeWithUnity_"

    const-string v26, "keyboardLanguages_"

    const-string v27, "totalDiskSpaceBytes_"

    const-class v28, Lz02;

    filled-new-array/range {v2 .. v28}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0018\u0001\u0001\u0001\u0018\u0018\u0000\u0002\u0000\u0001\u1208\u0000\u0002\u1208\u0001\u0003\u1007\u0002\u0004\u1007\u0003\u0005\u1208\u0004\u0006\u1208\u0005\u0007\u1208\u0006\u0008\u1208\u0007\t\u100b\u0008\n\u100b\t\u000b\u100b\n\u000c\u100b\u000b\r\u021a\u000e\u1002\u000c\u000f\u1002\r\u0010\u1208\u000e\u0011\u1002\u000f\u0012\u1208\u0010\u0013<\u0000\u0014<\u0000\u0015\u1007\u0011\u0016\u021a\u0017\u1002\u0012\u0018<\u0000"

    sget-object v2, LA02;->DEFAULT_INSTANCE:LA02;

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
