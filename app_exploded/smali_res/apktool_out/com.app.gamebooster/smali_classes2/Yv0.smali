.class public final LYv0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ANALYTICS_USER_ID_FIELD_NUMBER:I = 0x8

.field public static final AUID_FIELD_NUMBER:I = 0x7

.field public static final AUID_STRING_FIELD_NUMBER:I = 0xb

.field public static final CACHE_FIELD_NUMBER:I = 0x5

.field public static final CLIENT_INFO_FIELD_NUMBER:I = 0x1

.field private static final DEFAULT_INSTANCE:LYv0;

.field public static final DEVICE_INFO_FIELD_NUMBER:I = 0x9

.field public static final EXTERNAL_USER_IDENTIFIER_FIELD_NUMBER:I = 0xf

.field public static final EXTRAS_FIELD_NUMBER:I = 0x10

.field public static final GOOGLE_APP_ID_FIELD_NUMBER:I = 0x13

.field public static final IDFI_FIELD_NUMBER:I = 0x3

.field public static final INSTALL_REFERRER_FIELD_NUMBER:I = 0x12

.field public static final INSTALL_SOURCE_FIELD_NUMBER:I = 0x15

.field public static final IS_FIRST_INIT_FIELD_NUMBER:I = 0xa

.field public static final LEGACY_FLOW_USER_CONSENT_FIELD_NUMBER:I = 0x6

.field public static final MODULE_INIT_PARAMS_FIELD_NUMBER:I = 0x14

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PRIVACY_FIELD_NUMBER:I = 0x2

.field public static final QUICK_CAPABILITIES_FIELD_NUMBER:I = 0x16

.field public static final SESSION_ID_FIELD_NUMBER:I = 0x4

.field public static final TCF_FIELD_NUMBER:I = 0x17

.field public static final UADS_INIT_BLOB_FIELD_NUMBER:I = 0xc

.field public static final UNITY_BUILD_GUID_FIELD_NUMBER:I = 0x11

.field public static final UNITY_INSTALLATION_ID_FIELD_NUMBER:I = 0xd

.field public static final UNITY_MEGA_SESSION_ID_FIELD_NUMBER:I = 0xe


# instance fields
.field private analyticsUserId_:Ljava/lang/String;

.field private auidString_:Ljava/lang/String;

.field private auid_:Lus;

.field private bitField0_:I

.field private cache_:Lus;

.field private clientInfo_:LTx;

.field private deviceInfo_:LVv0;

.field private externalUserIdentifier_:Ljava/lang/String;

.field private extras_:LQV0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQV0;"
        }
    .end annotation
.end field

.field private googleAppId_:Ljava/lang/String;

.field private idfi_:Ljava/lang/String;

.field private installReferrer_:Law0;

.field private installSource_:Ljava/lang/String;

.field private isFirstInit_:Z

.field private legacyFlowUserConsent_:Ljava/lang/String;

.field private moduleInitParams_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private privacy_:Lus;

.field private quickCapabilities_:Lgw0;

.field private sessionId_:Lus;

.field private tcf_:Lus;

.field private uadsInitBlob_:Lus;

.field private unityBuildGuid_:Ljava/lang/String;

.field private unityInstallationId_:Lus;

.field private unityMegaSessionId_:Lus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LYv0;

    invoke-direct {v0}, LYv0;-><init>()V

    sput-object v0, LYv0;->DEFAULT_INSTANCE:LYv0;

    const-class v1, LYv0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, LQV0;->b:LQV0;

    iput-object v0, p0, LYv0;->extras_:LQV0;

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, LYv0;->privacy_:Lus;

    const-string v1, ""

    iput-object v1, p0, LYv0;->idfi_:Ljava/lang/String;

    iput-object v0, p0, LYv0;->sessionId_:Lus;

    iput-object v0, p0, LYv0;->cache_:Lus;

    iput-object v1, p0, LYv0;->legacyFlowUserConsent_:Ljava/lang/String;

    iput-object v0, p0, LYv0;->auid_:Lus;

    iput-object v1, p0, LYv0;->analyticsUserId_:Ljava/lang/String;

    iput-object v1, p0, LYv0;->auidString_:Ljava/lang/String;

    iput-object v0, p0, LYv0;->uadsInitBlob_:Lus;

    iput-object v0, p0, LYv0;->unityInstallationId_:Lus;

    iput-object v0, p0, LYv0;->unityMegaSessionId_:Lus;

    iput-object v1, p0, LYv0;->externalUserIdentifier_:Ljava/lang/String;

    iput-object v1, p0, LYv0;->unityBuildGuid_:Ljava/lang/String;

    iput-object v1, p0, LYv0;->googleAppId_:Ljava/lang/String;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v2

    iput-object v2, p0, LYv0;->moduleInitParams_:Lky0;

    iput-object v1, p0, LYv0;->installSource_:Ljava/lang/String;

    iput-object v0, p0, LYv0;->tcf_:Lus;

    return-void
.end method

.method public static A(LYv0;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->uadsInitBlob_:Lus;

    return-void
.end method

.method public static B(LYv0;Lrs;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->unityInstallationId_:Lus;

    return-void
.end method

.method public static C(LYv0;Lrs;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->unityMegaSessionId_:Lus;

    return-void
.end method

.method public static D(LYv0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->externalUserIdentifier_:Ljava/lang/String;

    return-void
.end method

.method public static E(LYv0;)V
    .locals 1

    iget v0, p0, LYv0;->bitField0_:I

    and-int/lit16 v0, v0, -0x801

    iput v0, p0, LYv0;->bitField0_:I

    sget-object v0, LYv0;->DEFAULT_INSTANCE:LYv0;

    iget-object v0, v0, LYv0;->externalUserIdentifier_:Ljava/lang/String;

    iput-object v0, p0, LYv0;->externalUserIdentifier_:Ljava/lang/String;

    return-void
.end method

.method public static F(LYv0;)LQV0;
    .locals 2

    iget-object v0, p0, LYv0;->extras_:LQV0;

    iget-boolean v1, v0, LQV0;->a:Z

    if-nez v1, :cond_0

    invoke-virtual {v0}, LQV0;->c()LQV0;

    move-result-object v0

    iput-object v0, p0, LYv0;->extras_:LQV0;

    :cond_0
    iget-object p0, p0, LYv0;->extras_:LQV0;

    return-object p0
.end method

.method public static G(LYv0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit16 v0, v0, 0x1000

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->unityBuildGuid_:Ljava/lang/String;

    return-void
.end method

.method public static N()LWv0;
    .locals 1

    sget-object v0, LYv0;->DEFAULT_INSTANCE:LYv0;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LWv0;

    return-object v0
.end method

.method public static e(LYv0;Law0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LYv0;->installReferrer_:Law0;

    iget p1, p0, LYv0;->bitField0_:I

    or-int/lit16 p1, p1, 0x2000

    iput p1, p0, LYv0;->bitField0_:I

    return-void
.end method

.method public static f(LYv0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->googleAppId_:Ljava/lang/String;

    return-void
.end method

.method public static g(LYv0;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, LYv0;->moduleInitParams_:Lky0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lky0;)Lky0;

    move-result-object v0

    iput-object v0, p0, LYv0;->moduleInitParams_:Lky0;

    :cond_0
    iget-object p0, p0, LYv0;->moduleInitParams_:Lky0;

    invoke-static {p1, p0}, LE1;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static h(LYv0;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    const v1, 0x8000

    or-int/2addr v0, v1

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->installSource_:Ljava/lang/String;

    return-void
.end method

.method public static i(LYv0;Lgw0;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LYv0;->quickCapabilities_:Lgw0;

    iget p1, p0, LYv0;->bitField0_:I

    const/high16 v0, 0x10000

    or-int/2addr p1, v0

    iput p1, p0, LYv0;->bitField0_:I

    return-void
.end method

.method public static j(LYv0;Lrs;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    const/high16 v1, 0x20000

    or-int/2addr v0, v1

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->tcf_:Lus;

    return-void
.end method

.method public static k(LYv0;)V
    .locals 2

    iget v0, p0, LYv0;->bitField0_:I

    const v1, -0x20001

    and-int/2addr v0, v1

    iput v0, p0, LYv0;->bitField0_:I

    sget-object v0, LYv0;->DEFAULT_INSTANCE:LYv0;

    iget-object v0, v0, LYv0;->tcf_:Lus;

    iput-object v0, p0, LYv0;->tcf_:Lus;

    return-void
.end method

.method public static l(LYv0;LTx;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LYv0;->clientInfo_:LTx;

    iget p1, p0, LYv0;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, LYv0;->bitField0_:I

    return-void
.end method

.method public static m(LYv0;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->privacy_:Lus;

    return-void
.end method

.method public static n(LYv0;)V
    .locals 1

    iget v0, p0, LYv0;->bitField0_:I

    and-int/lit8 v0, v0, -0x3

    iput v0, p0, LYv0;->bitField0_:I

    sget-object v0, LYv0;->DEFAULT_INSTANCE:LYv0;

    iget-object v0, v0, LYv0;->privacy_:Lus;

    iput-object v0, p0, LYv0;->privacy_:Lus;

    return-void
.end method

.method public static o(LYv0;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LYv0;->idfi_:Ljava/lang/String;

    return-void
.end method

.method public static p(LYv0;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LYv0;->sessionId_:Lus;

    return-void
.end method

.method public static q(LYv0;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->cache_:Lus;

    return-void
.end method

.method public static r(LYv0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->legacyFlowUserConsent_:Ljava/lang/String;

    return-void
.end method

.method public static s(LYv0;)V
    .locals 1

    iget v0, p0, LYv0;->bitField0_:I

    and-int/lit8 v0, v0, -0x9

    iput v0, p0, LYv0;->bitField0_:I

    sget-object v0, LYv0;->DEFAULT_INSTANCE:LYv0;

    iget-object v0, v0, LYv0;->legacyFlowUserConsent_:Ljava/lang/String;

    iput-object v0, p0, LYv0;->legacyFlowUserConsent_:Ljava/lang/String;

    return-void
.end method

.method public static t(LYv0;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->auid_:Lus;

    return-void
.end method

.method public static u(LYv0;)V
    .locals 1

    iget v0, p0, LYv0;->bitField0_:I

    and-int/lit8 v0, v0, -0x11

    iput v0, p0, LYv0;->bitField0_:I

    sget-object v0, LYv0;->DEFAULT_INSTANCE:LYv0;

    iget-object v0, v0, LYv0;->auid_:Lus;

    iput-object v0, p0, LYv0;->auid_:Lus;

    return-void
.end method

.method public static v(LYv0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->analyticsUserId_:Ljava/lang/String;

    return-void
.end method

.method public static w(LYv0;LVv0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LYv0;->deviceInfo_:LVv0;

    iget p1, p0, LYv0;->bitField0_:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, LYv0;->bitField0_:I

    return-void
.end method

.method public static x(LYv0;Z)V
    .locals 0

    iput-boolean p1, p0, LYv0;->isFirstInit_:Z

    return-void
.end method

.method public static y(LYv0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LYv0;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, LYv0;->bitField0_:I

    iput-object p1, p0, LYv0;->auidString_:Ljava/lang/String;

    return-void
.end method

.method public static z(LYv0;)V
    .locals 1

    iget v0, p0, LYv0;->bitField0_:I

    and-int/lit16 v0, v0, -0x81

    iput v0, p0, LYv0;->bitField0_:I

    sget-object v0, LYv0;->DEFAULT_INSTANCE:LYv0;

    iget-object v0, v0, LYv0;->auidString_:Ljava/lang/String;

    iput-object v0, p0, LYv0;->auidString_:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final H()LVv0;
    .locals 1

    iget-object v0, p0, LYv0;->deviceInfo_:LVv0;

    if-nez v0, :cond_0

    invoke-static {}, LVv0;->t()LVv0;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final I()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LYv0;->extras_:LQV0;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final J()Z
    .locals 1

    iget-boolean v0, p0, LYv0;->isFirstInit_:Z

    return v0
.end method

.method public final K()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LYv0;->moduleInitParams_:Lky0;

    return-object v0
.end method

.method public final L()Lus;
    .locals 1

    iget-object v0, p0, LYv0;->uadsInitBlob_:Lus;

    return-object v0
.end method

.method public final M()Z
    .locals 1

    iget v0, p0, LYv0;->bitField0_:I

    and-int/lit16 v0, v0, 0x100

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, LYv0;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, LYv0;

    monitor-enter v1

    :try_start_0
    sget-object v0, LYv0;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LYv0;->PARSER:LWl1;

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
    sget-object v0, LYv0;->DEFAULT_INSTANCE:LYv0;

    return-object v0

    :pswitch_2
    new-instance v0, LWv0;

    sget-object v1, LYv0;->DEFAULT_INSTANCE:LYv0;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, LYv0;

    invoke-direct {v0}, LYv0;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "clientInfo_"

    const-string v4, "privacy_"

    const-string v5, "idfi_"

    const-string v6, "sessionId_"

    const-string v7, "cache_"

    const-string v8, "legacyFlowUserConsent_"

    const-string v9, "auid_"

    const-string v10, "analyticsUserId_"

    const-string v11, "deviceInfo_"

    const-string v12, "isFirstInit_"

    const-string v13, "auidString_"

    const-string v14, "uadsInitBlob_"

    const-string v15, "unityInstallationId_"

    const-string v16, "unityMegaSessionId_"

    const-string v17, "externalUserIdentifier_"

    const-string v18, "extras_"

    sget-object v19, LXv0;->a:LKV0;

    const-string v20, "unityBuildGuid_"

    const-string v21, "installReferrer_"

    const-string v22, "googleAppId_"

    const-string v23, "moduleInitParams_"

    const-class v24, Ly11;

    const-string v25, "installSource_"

    const-string v26, "quickCapabilities_"

    const-string v27, "tcf_"

    filled-new-array/range {v2 .. v27}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0017\u0000\u0001\u0001\u0017\u0017\u0001\u0001\u0000\u0001\u1009\u0000\u0002\u100a\u0001\u0003\u0208\u0004\n\u0005\u100a\u0002\u0006\u1208\u0003\u0007\u100a\u0004\u0008\u1208\u0005\t\u1009\u0006\n\u0007\u000b\u1208\u0007\u000c\u100a\u0008\r\u100a\t\u000e\u100a\n\u000f\u1208\u000b\u00102\u0011\u1208\u000c\u0012\u1009\r\u0013\u1208\u000e\u0014\u001b\u0015\u1208\u000f\u0016\u1009\u0010\u0017\u100a\u0011"

    sget-object v2, LYv0;->DEFAULT_INSTANCE:LYv0;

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
