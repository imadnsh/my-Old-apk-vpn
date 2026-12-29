.class public final Lw02;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ANDROID_FINGERPRINT_FIELD_NUMBER:I = 0x3

.field public static final API_LEVEL_FIELD_NUMBER:I = 0x1

.field public static final APK_DEVELOPER_SIGNING_CERTIFICATE_HASH_FIELD_NUMBER:I = 0x5

.field public static final APP_INSTALLER_FIELD_NUMBER:I = 0x4

.field public static final BUILD_BOARD_FIELD_NUMBER:I = 0x6

.field public static final BUILD_BOOTLOADER_FIELD_NUMBER:I = 0xd

.field public static final BUILD_BRAND_FIELD_NUMBER:I = 0x7

.field public static final BUILD_DEVICE_FIELD_NUMBER:I = 0x8

.field public static final BUILD_DISPLAY_FIELD_NUMBER:I = 0x9

.field public static final BUILD_FINGERPRINT_FIELD_NUMBER:I = 0xa

.field public static final BUILD_HARDWARE_FIELD_NUMBER:I = 0xb

.field public static final BUILD_HOST_FIELD_NUMBER:I = 0xc

.field public static final BUILD_ID_FIELD_NUMBER:I = 0xf

.field public static final BUILD_PRODUCT_FIELD_NUMBER:I = 0xe

.field private static final DEFAULT_INSTANCE:Lw02;

.field public static final DISPLAY_SCREEN_DENSITY_FIELD_NUMBER:I = 0x14

.field public static final EXTENSION_VERSION_FIELD_NUMBER:I = 0x10

.field public static final JVM_MAX_MEMORY_FIELD_NUMBER:I = 0x15

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PHONE_TYPE_FIELD_NUMBER:I = 0x11

.field public static final SIM_OPERATOR_FIELD_NUMBER:I = 0x12

.field public static final TOTAL_DISK_SPACE_INTERNAL_FIELD_NUMBER:I = 0x13

.field public static final VERSION_CODE_FIELD_NUMBER:I = 0x2


# instance fields
.field private androidFingerprint_:Ljava/lang/String;

.field private apiLevel_:I

.field private apkDeveloperSigningCertificateHash_:Ljava/lang/String;

.field private appInstaller_:Ljava/lang/String;

.field private bitField0_:I

.field private buildBoard_:Ljava/lang/String;

.field private buildBootloader_:Ljava/lang/String;

.field private buildBrand_:Ljava/lang/String;

.field private buildDevice_:Ljava/lang/String;

.field private buildDisplay_:Ljava/lang/String;

.field private buildFingerprint_:Ljava/lang/String;

.field private buildHardware_:Ljava/lang/String;

.field private buildHost_:Ljava/lang/String;

.field private buildId_:Ljava/lang/String;

.field private buildProduct_:Ljava/lang/String;

.field private displayScreenDensity_:I

.field private extensionVersion_:I

.field private jvmMaxMemory_:J

.field private phoneType_:I

.field private simOperator_:Ljava/lang/String;

.field private totalDiskSpaceInternal_:J

.field private versionCode_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lw02;

    invoke-direct {v0}, Lw02;-><init>()V

    sput-object v0, Lw02;->DEFAULT_INSTANCE:Lw02;

    const-class v1, Lw02;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lw02;->androidFingerprint_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->appInstaller_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->apkDeveloperSigningCertificateHash_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildBoard_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildBrand_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildDevice_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildDisplay_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildFingerprint_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildHardware_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildHost_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildBootloader_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildProduct_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->buildId_:Ljava/lang/String;

    iput-object v0, p0, Lw02;->simOperator_:Ljava/lang/String;

    return-void
.end method

.method public static e(Lw02;I)V
    .locals 1

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lw02;->bitField0_:I

    iput p1, p0, Lw02;->apiLevel_:I

    return-void
.end method

.method public static f(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->apkDeveloperSigningCertificateHash_:Ljava/lang/String;

    return-void
.end method

.method public static g(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildBoard_:Ljava/lang/String;

    return-void
.end method

.method public static h(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildBrand_:Ljava/lang/String;

    return-void
.end method

.method public static i(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildDevice_:Ljava/lang/String;

    return-void
.end method

.method public static j(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildDisplay_:Ljava/lang/String;

    return-void
.end method

.method public static k(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildFingerprint_:Ljava/lang/String;

    return-void
.end method

.method public static l(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildHardware_:Ljava/lang/String;

    return-void
.end method

.method public static m(Lw02;I)V
    .locals 1

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lw02;->bitField0_:I

    iput p1, p0, Lw02;->versionCode_:I

    return-void
.end method

.method public static n(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildHost_:Ljava/lang/String;

    return-void
.end method

.method public static o(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit16 v0, v0, 0x1000

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildBootloader_:Ljava/lang/String;

    return-void
.end method

.method public static p(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit16 v0, v0, 0x2000

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildProduct_:Ljava/lang/String;

    return-void
.end method

.method public static q(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->buildId_:Ljava/lang/String;

    return-void
.end method

.method public static r(Lw02;I)V
    .locals 2

    iget v0, p0, Lw02;->bitField0_:I

    const v1, 0x8000

    or-int/2addr v0, v1

    iput v0, p0, Lw02;->bitField0_:I

    iput p1, p0, Lw02;->extensionVersion_:I

    return-void
.end method

.method public static s(Lw02;I)V
    .locals 2

    iget v0, p0, Lw02;->bitField0_:I

    const/high16 v1, 0x10000

    or-int/2addr v0, v1

    iput v0, p0, Lw02;->bitField0_:I

    iput p1, p0, Lw02;->phoneType_:I

    return-void
.end method

.method public static t(Lw02;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    const/high16 v1, 0x20000

    or-int/2addr v0, v1

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->simOperator_:Ljava/lang/String;

    return-void
.end method

.method public static u(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->androidFingerprint_:Ljava/lang/String;

    return-void
.end method

.method public static v(Lw02;J)V
    .locals 2

    iget v0, p0, Lw02;->bitField0_:I

    const/high16 v1, 0x40000

    or-int/2addr v0, v1

    iput v0, p0, Lw02;->bitField0_:I

    iput-wide p1, p0, Lw02;->totalDiskSpaceInternal_:J

    return-void
.end method

.method public static w(Lw02;I)V
    .locals 2

    iget v0, p0, Lw02;->bitField0_:I

    const/high16 v1, 0x80000

    or-int/2addr v0, v1

    iput v0, p0, Lw02;->bitField0_:I

    iput p1, p0, Lw02;->displayScreenDensity_:I

    return-void
.end method

.method public static x(Lw02;J)V
    .locals 2

    iget v0, p0, Lw02;->bitField0_:I

    const/high16 v1, 0x100000

    or-int/2addr v0, v1

    iput v0, p0, Lw02;->bitField0_:I

    iput-wide p1, p0, Lw02;->jvmMaxMemory_:J

    return-void
.end method

.method public static y(Lw02;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw02;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lw02;->bitField0_:I

    iput-object p1, p0, Lw02;->appInstaller_:Ljava/lang/String;

    return-void
.end method

.method public static z()Lv02;
    .locals 1

    sget-object v0, Lw02;->DEFAULT_INSTANCE:Lw02;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lv02;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, Lw02;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, Lw02;

    monitor-enter v1

    :try_start_0
    sget-object v0, Lw02;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lw02;->PARSER:LWl1;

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
    sget-object v0, Lw02;->DEFAULT_INSTANCE:Lw02;

    return-object v0

    :pswitch_2
    new-instance v0, Lv02;

    sget-object v1, Lw02;->DEFAULT_INSTANCE:Lw02;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, Lw02;

    invoke-direct {v0}, Lw02;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "apiLevel_"

    const-string v4, "versionCode_"

    const-string v5, "androidFingerprint_"

    const-string v6, "appInstaller_"

    const-string v7, "apkDeveloperSigningCertificateHash_"

    const-string v8, "buildBoard_"

    const-string v9, "buildBrand_"

    const-string v10, "buildDevice_"

    const-string v11, "buildDisplay_"

    const-string v12, "buildFingerprint_"

    const-string v13, "buildHardware_"

    const-string v14, "buildHost_"

    const-string v15, "buildBootloader_"

    const-string v16, "buildProduct_"

    const-string v17, "buildId_"

    const-string v18, "extensionVersion_"

    const-string v19, "phoneType_"

    const-string v20, "simOperator_"

    const-string v21, "totalDiskSpaceInternal_"

    const-string v22, "displayScreenDensity_"

    const-string v23, "jvmMaxMemory_"

    filled-new-array/range {v2 .. v23}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001\u100b\u0000\u0002\u100b\u0001\u0003\u1208\u0002\u0004\u1208\u0003\u0005\u1208\u0004\u0006\u1208\u0005\u0007\u1208\u0006\u0008\u1208\u0007\t\u1208\u0008\n\u1208\t\u000b\u1208\n\u000c\u1208\u000b\r\u1208\u000c\u000e\u1208\r\u000f\u1208\u000e\u0010\u100b\u000f\u0011\u1004\u0010\u0012\u1208\u0011\u0013\u1002\u0012\u0014\u100b\u0013\u0015\u1002\u0014"

    sget-object v2, Lw02;->DEFAULT_INSTANCE:Lw02;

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
