.class public final Lg51;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ACCELEROMETER_COLLECTION_FIELD_NUMBER:I = 0x17

.field public static final ADDITIONAL_STORE_PACKAGES_FIELD_NUMBER:I = 0xa

.field public static final AD_OPERATIONS_FIELD_NUMBER:I = 0x6

.field public static final AD_POLICY_FIELD_NUMBER:I = 0x3

.field public static final CACHED_ASSETS_CONFIGURATION_FIELD_NUMBER:I = 0xb

.field public static final CACHED_WEBVIEW_FILES_CONFIGURATION_FIELD_NUMBER:I = 0xd

.field public static final DATA_LIBRARY_WASM_MODULE_FIELD_NUMBER:I = 0x19

.field public static final DEBUG_SETTINGS_FIELD_NUMBER:I = 0x10

.field private static final DEFAULT_INSTANCE:Lg51;

.field public static final DEFAULT_SHOW_COMPLETION_STATE_FIELD_NUMBER:I = 0xe

.field public static final DIAGNOSTIC_EVENTS_FIELD_NUMBER:I = 0x1

.field public static final DOWNLOAD_POLICY_FIELD_NUMBER:I = 0xf

.field public static final ENABLE_IAP_EVENT_FIELD_NUMBER:I = 0x8

.field public static final ENABLE_OM_FIELD_NUMBER:I = 0x9

.field public static final FEATURE_FLAGS_FIELD_NUMBER:I = 0x7

.field public static final INIT_POLICY_FIELD_NUMBER:I = 0x2

.field public static final LEVEL_PLAY_APP_KEY_FIELD_NUMBER:I = 0x16

.field public static final MAX_EXTRAS_SIZE_KB_FIELD_NUMBER:I = 0x11

.field public static final MAX_RECEIPT_SIZE_MB_FIELD_NUMBER:I = 0x12

.field public static final MAX_WEBVIEW_RESPONSE_SIZE_MB_FIELD_NUMBER:I = 0x1b

.field public static final MEDIATION_OVERRIDES_FIELD_NUMBER:I = 0x1a

.field public static final MONITORING_IDS_FIELD_NUMBER:I = 0x15

.field public static final OBSERVABLE_ANDROID_ACTIVITIES_FIELD_NUMBER:I = 0xc

.field public static final OBSERVABLE_VIEW_CONTROLLERS_FIELD_NUMBER:I = 0x14

.field public static final OPERATIVE_EVENT_POLICY_FIELD_NUMBER:I = 0x4

.field public static final OPTIMISTIC_INIT_DELAY_MS_FIELD_NUMBER:I = 0x18

.field public static final OTHER_POLICY_FIELD_NUMBER:I = 0x5

.field public static final OVERWRITE_INTENT_FLAG_ACTIVITY_FIELD_NUMBER:I = 0x13

.field private static volatile PARSER:LWl1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field


# instance fields
.field private accelerometerCollection_:LU41;

.field private adOperations_:LW41;

.field private adPolicy_:Lk51;

.field private additionalStorePackages_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private bitField0_:I

.field private cachedAssetsConfiguration_:LY41;

.field private cachedWebviewFilesConfiguration_:LY41;

.field private dataLibraryWasmModule_:Lus;

.field private debugSettings_:LZ41;

.field private defaultShowCompletionState_:I

.field private diagnosticEvents_:Lb51;

.field private downloadPolicy_:Lk51;

.field private enableIapEvent_:Z

.field private enableOm_:Z

.field private featureFlags_:Ld51;

.field private initPolicy_:Lk51;

.field private levelPlayAppKey_:Ljava/lang/String;

.field private maxExtrasSizeKb_:I

.field private maxReceiptSizeMb_:I

.field private maxWebviewResponseSizeMb_:I

.field private mediationOverrides_:Le51;

.field private monitoringIdsMemoizedSerializedSize:I

.field private monitoringIds_:Lfy0;

.field private observableAndroidActivities_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private observableViewControllers_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private operativeEventPolicy_:Lk51;

.field private optimisticInitDelayMs_:I

.field private otherPolicy_:Lk51;

.field private overwriteIntentFlagActivity_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lg51;

    invoke-direct {v0}, Lg51;-><init>()V

    sput-object v0, Lg51;->DEFAULT_INSTANCE:Lg51;

    const-class v1, Lg51;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lg51;->monitoringIdsMemoizedSerializedSize:I

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, Lg51;->additionalStorePackages_:Lky0;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, Lg51;->observableAndroidActivities_:Lky0;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, Lg51;->observableViewControllers_:Lky0;

    invoke-static {}, Lcom/google/protobuf/e;->emptyIntList()Lfy0;

    move-result-object v0

    iput-object v0, p0, Lg51;->monitoringIds_:Lfy0;

    const-string v0, ""

    iput-object v0, p0, Lg51;->levelPlayAppKey_:Ljava/lang/String;

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lg51;->dataLibraryWasmModule_:Lus;

    return-void
.end method

.method public static N()Lf51;
    .locals 1

    sget-object v0, Lg51;->DEFAULT_INSTANCE:Lg51;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lf51;

    return-object v0
.end method

.method public static O(Lus;)Lg51;
    .locals 1

    sget-object v0, Lg51;->DEFAULT_INSTANCE:Lg51;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Lus;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lg51;

    return-object p0
.end method

.method public static e(Lg51;Lk51;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lg51;->adPolicy_:Lk51;

    iget p1, p0, Lg51;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lg51;->bitField0_:I

    return-void
.end method

.method public static f(Lg51;Lk51;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lg51;->operativeEventPolicy_:Lk51;

    iget p1, p0, Lg51;->bitField0_:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, Lg51;->bitField0_:I

    return-void
.end method

.method public static g(Lg51;Lk51;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lg51;->otherPolicy_:Lk51;

    iget p1, p0, Lg51;->bitField0_:I

    or-int/lit8 p1, p1, 0x10

    iput p1, p0, Lg51;->bitField0_:I

    return-void
.end method

.method public static h(Lg51;LW41;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lg51;->adOperations_:LW41;

    iget p1, p0, Lg51;->bitField0_:I

    or-int/lit8 p1, p1, 0x20

    iput p1, p0, Lg51;->bitField0_:I

    return-void
.end method

.method public static i(Lg51;Ld51;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lg51;->featureFlags_:Ld51;

    iget p1, p0, Lg51;->bitField0_:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, Lg51;->bitField0_:I

    return-void
.end method

.method public static j(Lg51;I)V
    .locals 0

    iput p1, p0, Lg51;->maxExtrasSizeKb_:I

    return-void
.end method

.method public static k(Lg51;Lb51;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lg51;->diagnosticEvents_:Lb51;

    iget p1, p0, Lg51;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lg51;->bitField0_:I

    return-void
.end method

.method public static l(Lg51;Lk51;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lg51;->initPolicy_:Lk51;

    iget p1, p0, Lg51;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lg51;->bitField0_:I

    return-void
.end method

.method public static u()Lg51;
    .locals 1

    sget-object v0, Lg51;->DEFAULT_INSTANCE:Lg51;

    return-object v0
.end method


# virtual methods
.method public final A()Lk51;
    .locals 1

    iget-object v0, p0, Lg51;->initPolicy_:Lk51;

    if-nez v0, :cond_0

    invoke-static {}, Lk51;->g()Lk51;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final B()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lg51;->levelPlayAppKey_:Ljava/lang/String;

    return-object v0
.end method

.method public final C()I
    .locals 1

    iget v0, p0, Lg51;->maxExtrasSizeKb_:I

    return v0
.end method

.method public final D()Le51;
    .locals 1

    iget-object v0, p0, Lg51;->mediationOverrides_:Le51;

    if-nez v0, :cond_0

    invoke-static {}, Le51;->f()Le51;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final E()Lky0;
    .locals 1

    iget-object v0, p0, Lg51;->observableAndroidActivities_:Lky0;

    return-object v0
.end method

.method public final F()Lk51;
    .locals 1

    iget-object v0, p0, Lg51;->operativeEventPolicy_:Lk51;

    if-nez v0, :cond_0

    invoke-static {}, Lk51;->g()Lk51;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final G()I
    .locals 1

    iget v0, p0, Lg51;->optimisticInitDelayMs_:I

    return v0
.end method

.method public final H()Lk51;
    .locals 1

    iget-object v0, p0, Lg51;->otherPolicy_:Lk51;

    if-nez v0, :cond_0

    invoke-static {}, Lk51;->g()Lk51;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final I()I
    .locals 1

    iget v0, p0, Lg51;->overwriteIntentFlagActivity_:I

    return v0
.end method

.method public final J()Z
    .locals 1

    iget v0, p0, Lg51;->bitField0_:I

    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final K()Z
    .locals 1

    iget v0, p0, Lg51;->bitField0_:I

    and-int/lit16 v0, v0, 0x100

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final L()Z
    .locals 1

    iget v0, p0, Lg51;->bitField0_:I

    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final M()Z
    .locals 1

    iget v0, p0, Lg51;->bitField0_:I

    and-int/lit16 v0, v0, 0x800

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
    sget-object v0, Lg51;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, Lg51;

    monitor-enter v1

    :try_start_0
    sget-object v0, Lg51;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lg51;->PARSER:LWl1;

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
    sget-object v0, Lg51;->DEFAULT_INSTANCE:Lg51;

    return-object v0

    :pswitch_2
    new-instance v0, Lf51;

    sget-object v1, Lg51;->DEFAULT_INSTANCE:Lg51;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, Lg51;

    invoke-direct {v0}, Lg51;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "diagnosticEvents_"

    const-string v4, "initPolicy_"

    const-string v5, "adPolicy_"

    const-string v6, "operativeEventPolicy_"

    const-string v7, "otherPolicy_"

    const-string v8, "adOperations_"

    const-string v9, "featureFlags_"

    const-string v10, "enableIapEvent_"

    const-string v11, "enableOm_"

    const-string v12, "additionalStorePackages_"

    const-string v13, "cachedAssetsConfiguration_"

    const-string v14, "observableAndroidActivities_"

    const-string v15, "cachedWebviewFilesConfiguration_"

    const-string v16, "defaultShowCompletionState_"

    const-string v17, "downloadPolicy_"

    const-string v18, "debugSettings_"

    const-string v19, "maxExtrasSizeKb_"

    const-string v20, "maxReceiptSizeMb_"

    const-string v21, "overwriteIntentFlagActivity_"

    const-string v22, "observableViewControllers_"

    const-string v23, "monitoringIds_"

    const-string v24, "levelPlayAppKey_"

    const-string v25, "accelerometerCollection_"

    const-string v26, "optimisticInitDelayMs_"

    const-string v27, "dataLibraryWasmModule_"

    const-string v28, "mediationOverrides_"

    const-string v29, "maxWebviewResponseSizeMb_"

    filled-new-array/range {v2 .. v29}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u001b\u0000\u0001\u0001\u001b\u001b\u0000\u0004\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u1009\u0002\u0004\u1009\u0003\u0005\u1009\u0004\u0006\u1009\u0005\u0007\u1009\u0006\u0008\u0007\t\u0007\n\u021a\u000b\u1009\u0007\u000c\u001c\r\u1009\u0008\u000e\u000c\u000f\u1009\t\u0010\u1009\n\u0011\u0004\u0012\u0004\u0013\u0004\u0014\u001c\u0015\'\u0016\u1208\u000b\u0017\u1009\u000c\u0018\u1004\r\u0019\u100a\u000e\u001a\u1009\u000f\u001b\u1004\u0010"

    sget-object v2, Lg51;->DEFAULT_INSTANCE:Lg51;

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

.method public final m()LU41;
    .locals 1

    iget-object v0, p0, Lg51;->accelerometerCollection_:LU41;

    if-nez v0, :cond_0

    invoke-static {}, LU41;->e()LU41;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final n()LW41;
    .locals 1

    iget-object v0, p0, Lg51;->adOperations_:LW41;

    if-nez v0, :cond_0

    invoke-static {}, LW41;->h()LW41;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final o()Lk51;
    .locals 1

    iget-object v0, p0, Lg51;->adPolicy_:Lk51;

    if-nez v0, :cond_0

    invoke-static {}, Lk51;->g()Lk51;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final p()Lky0;
    .locals 1

    iget-object v0, p0, Lg51;->additionalStorePackages_:Lky0;

    return-object v0
.end method

.method public final q()LY41;
    .locals 1

    iget-object v0, p0, Lg51;->cachedAssetsConfiguration_:LY41;

    if-nez v0, :cond_0

    invoke-static {}, LY41;->e()LY41;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final r()LY41;
    .locals 1

    iget-object v0, p0, Lg51;->cachedWebviewFilesConfiguration_:LY41;

    if-nez v0, :cond_0

    invoke-static {}, LY41;->e()LY41;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final s()Lus;
    .locals 1

    iget-object v0, p0, Lg51;->dataLibraryWasmModule_:Lus;

    return-object v0
.end method

.method public final t()LZ41;
    .locals 1

    iget-object v0, p0, Lg51;->debugSettings_:LZ41;

    if-nez v0, :cond_0

    invoke-static {}, LZ41;->f()LZ41;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final v()Lp51;
    .locals 2

    iget v0, p0, Lg51;->defaultShowCompletionState_:I

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    sget-object v0, Lp51;->d:Lp51;

    goto :goto_0

    :cond_1
    sget-object v0, Lp51;->c:Lp51;

    goto :goto_0

    :cond_2
    sget-object v0, Lp51;->b:Lp51;

    :goto_0
    if-nez v0, :cond_3

    sget-object v0, Lp51;->e:Lp51;

    :cond_3
    return-object v0
.end method

.method public final w()Lb51;
    .locals 1

    iget-object v0, p0, Lg51;->diagnosticEvents_:Lb51;

    if-nez v0, :cond_0

    invoke-static {}, Lb51;->k()Lb51;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final x()Z
    .locals 1

    iget-boolean v0, p0, Lg51;->enableIapEvent_:Z

    return v0
.end method

.method public final y()Z
    .locals 1

    iget-boolean v0, p0, Lg51;->enableOm_:Z

    return v0
.end method

.method public final z()Ld51;
    .locals 1

    iget-object v0, p0, Lg51;->featureFlags_:Ld51;

    if-nez v0, :cond_0

    invoke-static {}, Ld51;->j()Ld51;

    move-result-object v0

    :cond_0
    return-object v0
.end method
