.class public final Lo5;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_FORMAT_FIELD_NUMBER:I = 0xd

.field public static final AD_REQUEST_TYPE_FIELD_NUMBER:I = 0xb

.field public static final BANNER_SIZE_FIELD_NUMBER:I = 0xc

.field public static final CAMPAIGN_STATE_FIELD_NUMBER:I = 0x4

.field private static final DEFAULT_INSTANCE:Lo5;

.field public static final DYNAMIC_DEVICE_INFO_FIELD_NUMBER:I = 0x3

.field public static final EXTERNAL_USER_IDENTIFIER_FIELD_NUMBER:I = 0x11

.field public static final EXTRAS_FIELD_NUMBER:I = 0xf

.field public static final IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER:I = 0x5

.field public static final MEDIATION_AD_UNIT_ID_FIELD_NUMBER:I = 0xe

.field public static final MEDIATION_INFO_FIELD_NUMBER:I = 0x10

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PLACEMENT_ID_FIELD_NUMBER:I = 0x6

.field public static final REQUEST_IMPRESSION_CONFIGURATION_FIELD_NUMBER:I = 0x7

.field public static final SCAR_SIGNAL_FIELD_NUMBER:I = 0x8

.field public static final SESSION_COUNTERS_FIELD_NUMBER:I = 0x1

.field public static final STATIC_DEVICE_INFO_FIELD_NUMBER:I = 0x2

.field public static final TCF_FIELD_NUMBER:I = 0xa

.field public static final WEBVIEW_VERSION_FIELD_NUMBER:I = 0x9


# instance fields
.field private adFormat_:I

.field private adRequestType_:I

.field private bannerSize_:Lr5;

.field private bitField0_:I

.field private campaignState_:Lbu;

.field private dynamicDeviceInfo_:LBY;

.field private externalUserIdentifier_:Ljava/lang/String;

.field private extras_:LQV0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQV0;"
        }
    .end annotation
.end field

.field private impressionOpportunityId_:Lus;

.field private mediationAdUnitId_:Ljava/lang/String;

.field private mediationInfo_:LMY0;

.field private placementId_:Ljava/lang/String;

.field private requestImpressionConfiguration_:Z

.field private scarSignal_:Lus;

.field private sessionCounters_:LkR1;

.field private staticDeviceInfo_:LA02;

.field private tcf_:Lus;

.field private webviewVersion_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lo5;

    invoke-direct {v0}, Lo5;-><init>()V

    sput-object v0, Lo5;->DEFAULT_INSTANCE:Lo5;

    const-class v1, Lo5;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, LQV0;->b:LQV0;

    iput-object v0, p0, Lo5;->extras_:LQV0;

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lo5;->impressionOpportunityId_:Lus;

    const-string v1, ""

    iput-object v1, p0, Lo5;->placementId_:Ljava/lang/String;

    iput-object v0, p0, Lo5;->scarSignal_:Lus;

    iput-object v0, p0, Lo5;->tcf_:Lus;

    iput-object v1, p0, Lo5;->mediationAdUnitId_:Ljava/lang/String;

    iput-object v1, p0, Lo5;->externalUserIdentifier_:Ljava/lang/String;

    return-void
.end method

.method public static e(Lo5;LA02;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lo5;->staticDeviceInfo_:LA02;

    iget p1, p0, Lo5;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lo5;->bitField0_:I

    return-void
.end method

.method public static f(Lo5;LBY;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lo5;->dynamicDeviceInfo_:LBY;

    iget p1, p0, Lo5;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lo5;->bitField0_:I

    return-void
.end method

.method public static g(Lo5;Lbu;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lo5;->campaignState_:Lbu;

    iget p1, p0, Lo5;->bitField0_:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, Lo5;->bitField0_:I

    return-void
.end method

.method public static h(Lo5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lo5;->impressionOpportunityId_:Lus;

    return-void
.end method

.method public static i(Lo5;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lo5;->placementId_:Ljava/lang/String;

    return-void
.end method

.method public static j(Lo5;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lo5;->requestImpressionConfiguration_:Z

    return-void
.end method

.method public static k(Lo5;I)V
    .locals 1

    iget v0, p0, Lo5;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lo5;->bitField0_:I

    iput p1, p0, Lo5;->webviewVersion_:I

    return-void
.end method

.method public static l(Lo5;Lrs;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lo5;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lo5;->bitField0_:I

    iput-object p1, p0, Lo5;->tcf_:Lus;

    return-void
.end method

.method public static m(Lo5;Lp5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lp5;->getNumber()I

    move-result p1

    iput p1, p0, Lo5;->adRequestType_:I

    iget p1, p0, Lo5;->bitField0_:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, Lo5;->bitField0_:I

    return-void
.end method

.method public static n(Lo5;Lr5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lo5;->bannerSize_:Lr5;

    iget p1, p0, Lo5;->bitField0_:I

    or-int/lit16 p1, p1, 0x80

    iput p1, p0, Lo5;->bitField0_:I

    return-void
.end method

.method public static o(Lo5;Le5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Le5;->getNumber()I

    move-result p1

    iput p1, p0, Lo5;->adFormat_:I

    iget p1, p0, Lo5;->bitField0_:I

    or-int/lit16 p1, p1, 0x100

    iput p1, p0, Lo5;->bitField0_:I

    return-void
.end method

.method public static p(Lo5;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lo5;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, Lo5;->bitField0_:I

    iput-object p1, p0, Lo5;->mediationAdUnitId_:Ljava/lang/String;

    return-void
.end method

.method public static q(Lo5;)LQV0;
    .locals 2

    iget-object v0, p0, Lo5;->extras_:LQV0;

    iget-boolean v1, v0, LQV0;->a:Z

    if-nez v1, :cond_0

    invoke-virtual {v0}, LQV0;->c()LQV0;

    move-result-object v0

    iput-object v0, p0, Lo5;->extras_:LQV0;

    :cond_0
    iget-object p0, p0, Lo5;->extras_:LQV0;

    return-object p0
.end method

.method public static r(Lo5;LMY0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lo5;->mediationInfo_:LMY0;

    iget p1, p0, Lo5;->bitField0_:I

    or-int/lit16 p1, p1, 0x400

    iput p1, p0, Lo5;->bitField0_:I

    return-void
.end method

.method public static s(Lo5;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lo5;->bitField0_:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, Lo5;->bitField0_:I

    iput-object p1, p0, Lo5;->externalUserIdentifier_:Ljava/lang/String;

    return-void
.end method

.method public static t(Lo5;LkR1;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lo5;->sessionCounters_:LkR1;

    iget p1, p0, Lo5;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lo5;->bitField0_:I

    return-void
.end method

.method public static w()Lm5;
    .locals 1

    sget-object v0, Lo5;->DEFAULT_INSTANCE:Lo5;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lm5;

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
    sget-object v0, Lo5;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, Lo5;

    monitor-enter v1

    :try_start_0
    sget-object v0, Lo5;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lo5;->PARSER:LWl1;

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
    sget-object v0, Lo5;->DEFAULT_INSTANCE:Lo5;

    return-object v0

    :pswitch_2
    new-instance v0, Lm5;

    sget-object v1, Lo5;->DEFAULT_INSTANCE:Lo5;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, Lo5;

    invoke-direct {v0}, Lo5;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "sessionCounters_"

    const-string v4, "staticDeviceInfo_"

    const-string v5, "dynamicDeviceInfo_"

    const-string v6, "campaignState_"

    const-string v7, "impressionOpportunityId_"

    const-string v8, "placementId_"

    const-string v9, "requestImpressionConfiguration_"

    const-string v10, "scarSignal_"

    const-string v11, "webviewVersion_"

    const-string v12, "tcf_"

    const-string v13, "adRequestType_"

    const-string v14, "bannerSize_"

    const-string v15, "adFormat_"

    const-string v16, "mediationAdUnitId_"

    const-string v17, "extras_"

    sget-object v18, Ln5;->a:LKV0;

    const-string v19, "mediationInfo_"

    const-string v20, "externalUserIdentifier_"

    filled-new-array/range {v2 .. v20}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0011\u0000\u0001\u0001\u0011\u0011\u0001\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u1009\u0002\u0004\u1009\u0003\u0005\n\u0006\u0208\u0007\u0007\u0008\n\t\u1004\u0004\n\u100a\u0005\u000b\u100c\u0006\u000c\u1009\u0007\r\u100c\u0008\u000e\u1208\t\u000f2\u0010\u1009\n\u0011\u1208\u000b"

    sget-object v2, Lo5;->DEFAULT_INSTANCE:Lo5;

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

.method public final u()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lo5;->extras_:LQV0;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final v()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lo5;->mediationAdUnitId_:Ljava/lang/String;

    return-object v0
.end method
