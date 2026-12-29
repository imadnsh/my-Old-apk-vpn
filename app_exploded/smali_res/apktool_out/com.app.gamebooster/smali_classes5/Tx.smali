.class public final LTx;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_QUALITY_SDK_VERSION_FIELD_NUMBER:I = 0x10

.field public static final CUSTOM_MEDIATION_NAME_FIELD_NUMBER:I = 0x7

.field private static final DEFAULT_INSTANCE:LTx;

.field public static final GAME_ID_FIELD_NUMBER:I = 0x3

.field public static final IS_FID_AVAILABLE_FIELD_NUMBER:I = 0xe

.field public static final MEDIATION_ADAPTER_VERSION_FIELD_NUMBER:I = 0xf

.field public static final MEDIATION_PROVIDER_FIELD_NUMBER:I = 0x6

.field public static final MEDIATION_VERSION_FIELD_NUMBER:I = 0x8

.field public static final OFFERWALL_VERSION_FIELD_NUMBER:I = 0xd

.field public static final OMID_PARTNER_VERSION_FIELD_NUMBER:I = 0x9

.field public static final OMID_VERSION_FIELD_NUMBER:I = 0xa

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PLATFORM_FIELD_NUMBER:I = 0x5

.field public static final SCAR_VERSION_NAME_FIELD_NUMBER:I = 0xc

.field public static final SDK_DEVELOPMENT_PLATFORM_FIELD_NUMBER:I = 0xb

.field public static final SDK_VERSION_FIELD_NUMBER:I = 0x1

.field public static final SDK_VERSION_NAME_FIELD_NUMBER:I = 0x2

.field public static final TEST_FIELD_NUMBER:I = 0x4


# instance fields
.field private adQualitySdkVersion_:Ljava/lang/String;

.field private bitField0_:I

.field private customMediationName_:Ljava/lang/String;

.field private gameId_:Ljava/lang/String;

.field private isFidAvailable_:Z

.field private mediationAdapterVersion_:Ljava/lang/String;

.field private mediationProvider_:I

.field private mediationVersion_:Ljava/lang/String;

.field private offerwallVersion_:Ljava/lang/String;

.field private omidPartnerVersion_:Ljava/lang/String;

.field private omidVersion_:Ljava/lang/String;

.field private platform_:I

.field private scarVersionName_:Ljava/lang/String;

.field private sdkDevelopmentPlatform_:Ljava/lang/String;

.field private sdkVersionName_:Ljava/lang/String;

.field private sdkVersion_:I

.field private test_:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LTx;

    invoke-direct {v0}, LTx;-><init>()V

    sput-object v0, LTx;->DEFAULT_INSTANCE:LTx;

    const-class v1, LTx;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, LTx;->sdkVersionName_:Ljava/lang/String;

    iput-object v0, p0, LTx;->gameId_:Ljava/lang/String;

    iput-object v0, p0, LTx;->customMediationName_:Ljava/lang/String;

    iput-object v0, p0, LTx;->mediationVersion_:Ljava/lang/String;

    iput-object v0, p0, LTx;->omidPartnerVersion_:Ljava/lang/String;

    iput-object v0, p0, LTx;->omidVersion_:Ljava/lang/String;

    iput-object v0, p0, LTx;->sdkDevelopmentPlatform_:Ljava/lang/String;

    iput-object v0, p0, LTx;->scarVersionName_:Ljava/lang/String;

    iput-object v0, p0, LTx;->offerwallVersion_:Ljava/lang/String;

    iput-object v0, p0, LTx;->mediationAdapterVersion_:Ljava/lang/String;

    iput-object v0, p0, LTx;->adQualitySdkVersion_:Ljava/lang/String;

    return-void
.end method

.method public static e(LTx;)V
    .locals 1

    const v0, 0xa4d8

    iput v0, p0, LTx;->sdkVersion_:I

    return-void
.end method

.method public static f(LTx;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LVx;->b:LVx;

    invoke-virtual {v0}, LVx;->getNumber()I

    move-result v0

    iput v0, p0, LTx;->platform_:I

    return-void
.end method

.method public static g(LTx;LUx;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LUx;->getNumber()I

    move-result p1

    iput p1, p0, LTx;->mediationProvider_:I

    return-void
.end method

.method public static h(LTx;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LTx;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LTx;->bitField0_:I

    iput-object p1, p0, LTx;->customMediationName_:Ljava/lang/String;

    return-void
.end method

.method public static i(LTx;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LTx;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, LTx;->bitField0_:I

    iput-object p1, p0, LTx;->mediationVersion_:Ljava/lang/String;

    return-void
.end method

.method public static j(LTx;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LTx;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LTx;->bitField0_:I

    const-string v0, "1"

    iput-object v0, p0, LTx;->omidPartnerVersion_:Ljava/lang/String;

    return-void
.end method

.method public static k(LTx;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LTx;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, LTx;->bitField0_:I

    iput-object p1, p0, LTx;->omidVersion_:Ljava/lang/String;

    return-void
.end method

.method public static l(LTx;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LTx;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, LTx;->bitField0_:I

    iput-object p1, p0, LTx;->sdkDevelopmentPlatform_:Ljava/lang/String;

    return-void
.end method

.method public static m(LTx;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "4.22.0"

    iput-object v0, p0, LTx;->sdkVersionName_:Ljava/lang/String;

    return-void
.end method

.method public static n(LTx;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LTx;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, LTx;->bitField0_:I

    iput-object p1, p0, LTx;->offerwallVersion_:Ljava/lang/String;

    return-void
.end method

.method public static o(LTx;Z)V
    .locals 1

    iget v0, p0, LTx;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, LTx;->bitField0_:I

    iput-boolean p1, p0, LTx;->isFidAvailable_:Z

    return-void
.end method

.method public static p(LTx;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LTx;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, LTx;->bitField0_:I

    iput-object p1, p0, LTx;->mediationAdapterVersion_:Ljava/lang/String;

    return-void
.end method

.method public static q(LTx;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LTx;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, LTx;->bitField0_:I

    iput-object p1, p0, LTx;->adQualitySdkVersion_:Ljava/lang/String;

    return-void
.end method

.method public static r(LTx;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LTx;->gameId_:Ljava/lang/String;

    return-void
.end method

.method public static s(LTx;Z)V
    .locals 0

    iput-boolean p1, p0, LTx;->test_:Z

    return-void
.end method

.method public static u()LSx;
    .locals 1

    sget-object v0, LTx;->DEFAULT_INSTANCE:LTx;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LSx;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, LTx;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, LTx;

    monitor-enter v1

    :try_start_0
    sget-object v0, LTx;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LTx;->PARSER:LWl1;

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
    sget-object v0, LTx;->DEFAULT_INSTANCE:LTx;

    return-object v0

    :pswitch_2
    new-instance v0, LSx;

    sget-object v1, LTx;->DEFAULT_INSTANCE:LTx;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, LTx;

    invoke-direct {v0}, LTx;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "sdkVersion_"

    const-string v4, "sdkVersionName_"

    const-string v5, "gameId_"

    const-string v6, "test_"

    const-string v7, "platform_"

    const-string v8, "mediationProvider_"

    const-string v9, "customMediationName_"

    const-string v10, "mediationVersion_"

    const-string v11, "omidPartnerVersion_"

    const-string v12, "omidVersion_"

    const-string v13, "sdkDevelopmentPlatform_"

    const-string v14, "scarVersionName_"

    const-string v15, "offerwallVersion_"

    const-string v16, "isFidAvailable_"

    const-string v17, "mediationAdapterVersion_"

    const-string v18, "adQualitySdkVersion_"

    filled-new-array/range {v2 .. v18}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0000\u0000\u0001\u000b\u0002\u0208\u0003\u0208\u0004\u0007\u0005\u000c\u0006\u000c\u0007\u1208\u0000\u0008\u1208\u0001\t\u1208\u0002\n\u1208\u0003\u000b\u1208\u0004\u000c\u1208\u0005\r\u1208\u0006\u000e\u1007\u0007\u000f\u1208\u0008\u0010\u1208\t"

    sget-object v2, LTx;->DEFAULT_INSTANCE:LTx;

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

.method public final t()LUx;
    .locals 1

    iget v0, p0, LTx;->mediationProvider_:I

    invoke-static {v0}, LUx;->a(I)LUx;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, LUx;->g:LUx;

    :cond_0
    return-object v0
.end method
