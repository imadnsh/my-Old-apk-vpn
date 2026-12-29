.class public final LHj0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_FORMAT_FIELD_NUMBER:I = 0xf

.field public static final BANNER_SIZE_FIELD_NUMBER:I = 0x16

.field public static final CAMPAIGN_STATE_FIELD_NUMBER:I = 0xa

.field public static final CLIENT_INFO_FIELD_NUMBER:I = 0x4

.field public static final DATA_LIBRARY_COMMON_ATTRIBUTES_FIELD_NUMBER:I = 0x19

.field private static final DEFAULT_INSTANCE:LHj0;

.field public static final DYNAMIC_DEVICE_INFO_FIELD_NUMBER:I = 0x8

.field public static final EXTERNAL_USER_IDENTIFIER_FIELD_NUMBER:I = 0x18

.field public static final EXTRAS_FIELD_NUMBER:I = 0x13

.field public static final INITIALIZATION_DATA_FIELD_NUMBER:I = 0xe

.field public static final LIMITED_SESSION_TOKEN_FIELD_NUMBER:I = 0xd

.field public static final MEDIATION_AD_UNIT_ID_FIELD_NUMBER:I = 0x17

.field public static final MEDIATION_INFO_FIELD_NUMBER:I = 0x14

.field public static final OFFERWALL_ENABLED_FIELD_NUMBER:I = 0x12

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PII_FIELD_NUMBER:I = 0x9

.field public static final PLACEMENT_ID_FIELD_NUMBER:I = 0x15

.field public static final SCAR_SIGNALS_COLLECTED_FIELD_NUMBER:I = 0xc

.field public static final SESSION_COUNTERS_FIELD_NUMBER:I = 0x6

.field public static final SESSION_TOKEN_FIELD_NUMBER:I = 0x3

.field public static final STATIC_DEVICE_INFO_FIELD_NUMBER:I = 0x7

.field public static final TCF_FIELD_NUMBER:I = 0xb

.field public static final TEST_DATA_FIELD_NUMBER:I = 0x10

.field public static final TIMESTAMPS_FIELD_NUMBER:I = 0x5

.field public static final TOKEN_COUNTERS_FIELD_NUMBER:I = 0x11

.field public static final TOKEN_ID_FIELD_NUMBER:I = 0x1

.field public static final TOKEN_NUMBER_FIELD_NUMBER:I = 0x2

.field public static final WASM_DATA_FIELD_NUMBER:I = 0x1a


# instance fields
.field private adFormat_:I

.field private bannerSize_:Lr5;

.field private bitField0_:I

.field private campaignState_:Lbu;

.field private clientInfo_:LTx;

.field private dataLibraryCommonAttributes_:Lus;

.field private dynamicDeviceInfo_:LBY;

.field private externalUserIdentifier_:Ljava/lang/String;

.field private extras_:LQV0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQV0;"
        }
    .end annotation
.end field

.field private initializationData_:LSv0;

.field private limitedSessionToken_:Lhj2;

.field private mediationAdUnitId_:Ljava/lang/String;

.field private mediationInfo_:LMY0;

.field private offerwallEnabled_:Z

.field private pii_:LPn1;

.field private placementId_:Ljava/lang/String;

.field private scarSignalsCollected_:Z

.field private sessionCounters_:LkR1;

.field private sessionToken_:Lus;

.field private staticDeviceInfo_:LA02;

.field private tcf_:Lus;

.field private testData_:LF62;

.field private timestamps_:LUb2;

.field private tokenCounters_:LJj0;

.field private tokenId_:Lus;

.field private tokenNumber_:I

.field private wasmData_:Lus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LHj0;

    invoke-direct {v0}, LHj0;-><init>()V

    sput-object v0, LHj0;->DEFAULT_INSTANCE:LHj0;

    const-class v1, LHj0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, LQV0;->b:LQV0;

    iput-object v0, p0, LHj0;->extras_:LQV0;

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, LHj0;->tokenId_:Lus;

    iput-object v0, p0, LHj0;->sessionToken_:Lus;

    iput-object v0, p0, LHj0;->tcf_:Lus;

    const-string v1, ""

    iput-object v1, p0, LHj0;->placementId_:Ljava/lang/String;

    iput-object v1, p0, LHj0;->mediationAdUnitId_:Ljava/lang/String;

    iput-object v1, p0, LHj0;->externalUserIdentifier_:Ljava/lang/String;

    iput-object v0, p0, LHj0;->dataLibraryCommonAttributes_:Lus;

    iput-object v0, p0, LHj0;->wasmData_:Lus;

    return-void
.end method

.method public static A(LHj0;Lrs;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LHj0;->bitField0_:I

    const/high16 v1, 0x80000

    or-int/2addr v0, v1

    iput v0, p0, LHj0;->bitField0_:I

    iput-object p1, p0, LHj0;->dataLibraryCommonAttributes_:Lus;

    return-void
.end method

.method public static B(LHj0;Lrs;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LHj0;->bitField0_:I

    const/high16 v1, 0x100000

    or-int/2addr v0, v1

    iput v0, p0, LHj0;->bitField0_:I

    iput-object p1, p0, LHj0;->wasmData_:Lus;

    return-void
.end method

.method public static C(LHj0;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->tokenId_:Lus;

    return-void
.end method

.method public static G()LFj0;
    .locals 1

    sget-object v0, LHj0;->DEFAULT_INSTANCE:LHj0;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LFj0;

    return-object v0
.end method

.method public static e(LHj0;I)V
    .locals 0

    iput p1, p0, LHj0;->tokenNumber_:I

    return-void
.end method

.method public static f(LHj0;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->sessionToken_:Lus;

    return-void
.end method

.method public static g(LHj0;LTx;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->clientInfo_:LTx;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static h(LHj0;LUb2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->timestamps_:LUb2;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static i(LHj0;LkR1;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->sessionCounters_:LkR1;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static j(LHj0;LA02;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->staticDeviceInfo_:LA02;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static k(LHj0;LBY;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->dynamicDeviceInfo_:LBY;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit8 p1, p1, 0x10

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static l(LHj0;LPn1;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->pii_:LPn1;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit8 p1, p1, 0x20

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static m(LHj0;Lbu;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->campaignState_:Lbu;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static n(LHj0;Lrs;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LHj0;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, LHj0;->bitField0_:I

    iput-object p1, p0, LHj0;->tcf_:Lus;

    return-void
.end method

.method public static o(LHj0;Lhj2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->limitedSessionToken_:Lhj2;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static p(LHj0;LSv0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->initializationData_:LSv0;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit16 p1, p1, 0x400

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static q(LHj0;Le5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Le5;->getNumber()I

    move-result p1

    iput p1, p0, LHj0;->adFormat_:I

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit16 p1, p1, 0x800

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static r(LHj0;LF62;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->testData_:LF62;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit16 p1, p1, 0x1000

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static s(LHj0;LJj0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->tokenCounters_:LJj0;

    iget p1, p0, LHj0;->bitField0_:I

    or-int/lit16 p1, p1, 0x2000

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static t(LHj0;Z)V
    .locals 1

    iget v0, p0, LHj0;->bitField0_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, LHj0;->bitField0_:I

    iput-boolean p1, p0, LHj0;->offerwallEnabled_:Z

    return-void
.end method

.method public static u(LHj0;)LQV0;
    .locals 2

    iget-object v0, p0, LHj0;->extras_:LQV0;

    iget-boolean v1, v0, LQV0;->a:Z

    if-nez v1, :cond_0

    invoke-virtual {v0}, LQV0;->c()LQV0;

    move-result-object v0

    iput-object v0, p0, LHj0;->extras_:LQV0;

    :cond_0
    iget-object p0, p0, LHj0;->extras_:LQV0;

    return-object p0
.end method

.method public static v(LHj0;LMY0;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->mediationInfo_:LMY0;

    iget p1, p0, LHj0;->bitField0_:I

    const v0, 0x8000

    or-int/2addr p1, v0

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static w(LHj0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->placementId_:Ljava/lang/String;

    return-void
.end method

.method public static x(LHj0;Lr5;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LHj0;->bannerSize_:Lr5;

    iget p1, p0, LHj0;->bitField0_:I

    const/high16 v0, 0x10000

    or-int/2addr p1, v0

    iput p1, p0, LHj0;->bitField0_:I

    return-void
.end method

.method public static y(LHj0;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LHj0;->bitField0_:I

    const/high16 v1, 0x20000

    or-int/2addr v0, v1

    iput v0, p0, LHj0;->bitField0_:I

    iput-object p1, p0, LHj0;->mediationAdUnitId_:Ljava/lang/String;

    return-void
.end method

.method public static z(LHj0;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LHj0;->bitField0_:I

    const/high16 v1, 0x40000

    or-int/2addr v0, v1

    iput v0, p0, LHj0;->bitField0_:I

    iput-object p1, p0, LHj0;->externalUserIdentifier_:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final D()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LHj0;->extras_:LQV0;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final E()Z
    .locals 1

    iget v0, p0, LHj0;->bitField0_:I

    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final F()Z
    .locals 1

    iget v0, p0, LHj0;->bitField0_:I

    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, LHj0;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, LHj0;

    monitor-enter v1

    :try_start_0
    sget-object v0, LHj0;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LHj0;->PARSER:LWl1;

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
    sget-object v0, LHj0;->DEFAULT_INSTANCE:LHj0;

    return-object v0

    :pswitch_2
    new-instance v0, LFj0;

    sget-object v1, LHj0;->DEFAULT_INSTANCE:LHj0;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, LHj0;

    invoke-direct {v0}, LHj0;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "tokenId_"

    const-string v4, "tokenNumber_"

    const-string v5, "sessionToken_"

    const-string v6, "clientInfo_"

    const-string v7, "timestamps_"

    const-string v8, "sessionCounters_"

    const-string v9, "staticDeviceInfo_"

    const-string v10, "dynamicDeviceInfo_"

    const-string v11, "pii_"

    const-string v12, "campaignState_"

    const-string v13, "tcf_"

    const-string v14, "scarSignalsCollected_"

    const-string v15, "limitedSessionToken_"

    const-string v16, "initializationData_"

    const-string v17, "adFormat_"

    const-string v18, "testData_"

    const-string v19, "tokenCounters_"

    const-string v20, "offerwallEnabled_"

    const-string v21, "extras_"

    sget-object v22, LGj0;->a:LKV0;

    const-string v23, "mediationInfo_"

    const-string v24, "placementId_"

    const-string v25, "bannerSize_"

    const-string v26, "mediationAdUnitId_"

    const-string v27, "externalUserIdentifier_"

    const-string v28, "dataLibraryCommonAttributes_"

    const-string v29, "wasmData_"

    filled-new-array/range {v2 .. v29}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u001a\u0000\u0001\u0001\u001a\u001a\u0001\u0000\u0000\u0001\n\u0002\u0004\u0003\n\u0004\u1009\u0000\u0005\u1009\u0001\u0006\u1009\u0002\u0007\u1009\u0003\u0008\u1009\u0004\t\u1009\u0005\n\u1009\u0006\u000b\u100a\u0007\u000c\u1007\u0008\r\u1009\t\u000e\u1009\n\u000f\u100c\u000b\u0010\u1009\u000c\u0011\u1009\r\u0012\u1007\u000e\u00132\u0014\u1009\u000f\u0015\u0208\u0016\u1009\u0010\u0017\u1208\u0011\u0018\u1208\u0012\u0019\u100a\u0013\u001a\u100a\u0014"

    sget-object v2, LHj0;->DEFAULT_INSTANCE:LHj0;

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
