.class public final enum LZ50;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LZ50;

.field public static final enum SDK_CUSTOM_LOGGING:LZ50;

.field public static final enum SDK_DEVICE_GESTURE_DISABLED:LZ50;

.field public static final enum SDK_EVENT_DEVICE_GESTURE:LZ50;

.field public static final enum SDK_IDENTITY_VERIFICATION:LZ50;


# instance fields
.field private final activationMode:LY50;

.field private final key:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, LZ50;

    sget-object v1, LY50;->IMMEDIATE:LY50;

    const-string v2, "SDK_IDENTITY_VERIFICATION"

    const/4 v3, 0x0

    const-string v4, "sdk_identity_verification"

    invoke-direct {v0, v2, v3, v4, v1}, LZ50;-><init>(Ljava/lang/String;ILjava/lang/String;LY50;)V

    sput-object v0, LZ50;->SDK_IDENTITY_VERIFICATION:LZ50;

    new-instance v2, LZ50;

    const-string v3, "sdk_custom_logging"

    sget-object v4, LY50;->APP_STARTUP:LY50;

    const-string v5, "SDK_CUSTOM_LOGGING"

    const/4 v6, 0x1

    invoke-direct {v2, v5, v6, v3, v4}, LZ50;-><init>(Ljava/lang/String;ILjava/lang/String;LY50;)V

    sput-object v2, LZ50;->SDK_CUSTOM_LOGGING:LZ50;

    new-instance v3, LZ50;

    const/4 v4, 0x2

    const-string v5, "sdk_event_device_gesture"

    const-string v6, "SDK_EVENT_DEVICE_GESTURE"

    invoke-direct {v3, v6, v4, v5, v1}, LZ50;-><init>(Ljava/lang/String;ILjava/lang/String;LY50;)V

    sput-object v3, LZ50;->SDK_EVENT_DEVICE_GESTURE:LZ50;

    new-instance v4, LZ50;

    const/4 v5, 0x3

    const-string v6, "sdk_device_gesture_disabled"

    const-string v7, "SDK_DEVICE_GESTURE_DISABLED"

    invoke-direct {v4, v7, v5, v6, v1}, LZ50;-><init>(Ljava/lang/String;ILjava/lang/String;LY50;)V

    sput-object v4, LZ50;->SDK_DEVICE_GESTURE_DISABLED:LZ50;

    filled-new-array {v0, v2, v3, v4}, [LZ50;

    move-result-object v0

    sput-object v0, LZ50;->$VALUES:[LZ50;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LZ50;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;LY50;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LY50;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LZ50;->key:Ljava/lang/String;

    iput-object p4, p0, LZ50;->activationMode:LY50;

    return-void
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1

    sget-object v0, LZ50;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LZ50;
    .locals 1

    const-class v0, LZ50;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LZ50;

    return-object p0
.end method

.method public static values()[LZ50;
    .locals 1

    sget-object v0, LZ50;->$VALUES:[LZ50;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LZ50;

    return-object v0
.end method


# virtual methods
.method public final a()LY50;
    .locals 1

    iget-object v0, p0, LZ50;->activationMode:LY50;

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LZ50;->key:Ljava/lang/String;

    return-object v0
.end method

.method public final d(Ljava/util/Set;)Z
    .locals 1

    iget-object v0, p0, LZ50;->key:Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method
