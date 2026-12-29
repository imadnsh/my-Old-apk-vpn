.class public final LzY;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final CURRENT_RADIO_ACCESS_TECHNOLOGY_FIELD_NUMBER:I = 0x1

.field public static final CURRENT_UI_THEME_FIELD_NUMBER:I = 0x5

.field private static final DEFAULT_INSTANCE:LzY;

.field public static final DEVICE_NAME_FIELD_NUMBER:I = 0x6

.field public static final DEVICE_UP_TIME_WITHOUT_SLEEP_FIELD_NUMBER:I = 0xa

.field public static final DEVICE_UP_TIME_WITH_SLEEP_FIELD_NUMBER:I = 0x9

.field public static final GRAYSCALE_ENABLED_FIELD_NUMBER:I = 0xd

.field public static final INVERT_COLORS_ENABLED_FIELD_NUMBER:I = 0xe

.field public static final LOCALE_LIST_FIELD_NUMBER:I = 0x4

.field public static final NETWORK_REACHABILITY_FLAGS_FIELD_NUMBER:I = 0x2

.field public static final NW_PATH_INTERFACES_FIELD_NUMBER:I = 0x3

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PREFERRED_CONTENT_SIZE_CATEGORY_FIELD_NUMBER:I = 0xf

.field public static final REDUCE_MOTION_ENABLED_FIELD_NUMBER:I = 0xc

.field public static final SCREEN_BRIGHTNESS_FIELD_NUMBER:I = 0xb

.field public static final TRACKING_AUTH_STATUS_FIELD_NUMBER:I = 0x8

.field public static final VOLUME_FIELD_NUMBER:I = 0x7


# instance fields
.field private bitField0_:I

.field private currentRadioAccessTechnology_:Ljava/lang/String;

.field private currentUiTheme_:I

.field private deviceName_:Ljava/lang/String;

.field private deviceUpTimeWithSleep_:J

.field private deviceUpTimeWithoutSleep_:J

.field private grayscaleEnabled_:Z

.field private invertColorsEnabled_:Z

.field private localeList_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private networkReachabilityFlags_:I

.field private nwPathInterfaces_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private preferredContentSizeCategory_:Ljava/lang/String;

.field private reduceMotionEnabled_:Z

.field private screenBrightness_:D

.field private trackingAuthStatus_:I

.field private volume_:D


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LzY;

    invoke-direct {v0}, LzY;-><init>()V

    sput-object v0, LzY;->DEFAULT_INSTANCE:LzY;

    const-class v1, LzY;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, LzY;->currentRadioAccessTechnology_:Ljava/lang/String;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v1

    iput-object v1, p0, LzY;->nwPathInterfaces_:Lky0;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v1

    iput-object v1, p0, LzY;->localeList_:Lky0;

    iput-object v0, p0, LzY;->deviceName_:Ljava/lang/String;

    iput-object v0, p0, LzY;->preferredContentSizeCategory_:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, LzY;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, LzY;

    monitor-enter v1

    :try_start_0
    sget-object v0, LzY;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LzY;->PARSER:LWl1;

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
    sget-object v0, LzY;->DEFAULT_INSTANCE:LzY;

    return-object v0

    :pswitch_2
    new-instance v0, Lb5;

    sget-object v1, LzY;->DEFAULT_INSTANCE:LzY;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, LzY;

    invoke-direct {v0}, LzY;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "currentRadioAccessTechnology_"

    const-string v4, "networkReachabilityFlags_"

    const-string v5, "nwPathInterfaces_"

    const-string v6, "localeList_"

    const-string v7, "currentUiTheme_"

    const-string v8, "deviceName_"

    const-string v9, "volume_"

    const-string v10, "trackingAuthStatus_"

    const-string v11, "deviceUpTimeWithSleep_"

    const-string v12, "deviceUpTimeWithoutSleep_"

    const-string v13, "screenBrightness_"

    const-string v14, "reduceMotionEnabled_"

    const-string v15, "grayscaleEnabled_"

    const-string v16, "invertColorsEnabled_"

    const-string v17, "preferredContentSizeCategory_"

    filled-new-array/range {v2 .. v17}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0002\u0000\u0001\u1208\u0000\u0002\u100b\u0001\u0003\u021a\u0004\u021a\u0005\u1004\u0002\u0006\u1208\u0003\u0007\u1000\u0004\u0008\u1004\u0005\t\u1002\u0006\n\u1002\u0007\u000b\u1000\u0008\u000c\u1007\t\r\u1007\n\u000e\u1007\u000b\u000f\u1208\u000c"

    sget-object v2, LzY;->DEFAULT_INSTANCE:LzY;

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
