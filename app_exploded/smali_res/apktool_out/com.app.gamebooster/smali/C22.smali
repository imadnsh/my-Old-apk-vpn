.class public final enum LC22;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC22$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LC22;

.field public static final enum ANDROID_PUSH:LC22;

.field public static final enum CHROME_EXTENSION:LC22;

.field public static final enum CHROME_PUSH:LC22;

.field public static final Companion:LC22$a;

.field public static final enum EMAIL:LC22;

.field public static final enum FIREFOX_PUSH:LC22;

.field public static final enum FIREOS_PUSH:LC22;

.field public static final enum HUAWEI_PUSH:LC22;

.field public static final enum IOS_PUSH:LC22;

.field public static final enum MACOS_PUSH:LC22;

.field public static final enum SAFARI_PUSH:LC22;

.field public static final enum SAFARI_PUSH_LEGACY:LC22;

.field public static final enum SMS:LC22;

.field public static final enum WINDOWS_PUSH:LC22;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v0, LC22;

    const/4 v1, 0x0

    const-string v2, "iOSPush"

    const-string v3, "IOS_PUSH"

    invoke-direct {v0, v3, v1, v2}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LC22;->IOS_PUSH:LC22;

    new-instance v1, LC22;

    const/4 v2, 0x1

    const-string v3, "AndroidPush"

    const-string v4, "ANDROID_PUSH"

    invoke-direct {v1, v4, v2, v3}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LC22;->ANDROID_PUSH:LC22;

    new-instance v2, LC22;

    const/4 v3, 0x2

    const-string v4, "FireOSPush"

    const-string v5, "FIREOS_PUSH"

    invoke-direct {v2, v5, v3, v4}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LC22;->FIREOS_PUSH:LC22;

    new-instance v3, LC22;

    const/4 v4, 0x3

    const-string v5, "ChromeExtensionPush"

    const-string v6, "CHROME_EXTENSION"

    invoke-direct {v3, v6, v4, v5}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LC22;->CHROME_EXTENSION:LC22;

    new-instance v4, LC22;

    const/4 v5, 0x4

    const-string v6, "ChromePush"

    const-string v7, "CHROME_PUSH"

    invoke-direct {v4, v7, v5, v6}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v4, LC22;->CHROME_PUSH:LC22;

    new-instance v5, LC22;

    const/4 v6, 0x5

    const-string v7, "WindowsPush"

    const-string v8, "WINDOWS_PUSH"

    invoke-direct {v5, v8, v6, v7}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, LC22;->WINDOWS_PUSH:LC22;

    new-instance v6, LC22;

    const/4 v7, 0x6

    const-string v8, "SafariPush"

    const-string v9, "SAFARI_PUSH"

    invoke-direct {v6, v9, v7, v8}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v6, LC22;->SAFARI_PUSH:LC22;

    new-instance v7, LC22;

    const/4 v8, 0x7

    const-string v9, "SafariLegacyPush"

    const-string v10, "SAFARI_PUSH_LEGACY"

    invoke-direct {v7, v10, v8, v9}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v7, LC22;->SAFARI_PUSH_LEGACY:LC22;

    new-instance v8, LC22;

    const/16 v9, 0x8

    const-string v10, "FirefoxPush"

    const-string v11, "FIREFOX_PUSH"

    invoke-direct {v8, v11, v9, v10}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v8, LC22;->FIREFOX_PUSH:LC22;

    new-instance v9, LC22;

    const/16 v10, 0x9

    const-string v11, "macOSPush"

    const-string v12, "MACOS_PUSH"

    invoke-direct {v9, v12, v10, v11}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v9, LC22;->MACOS_PUSH:LC22;

    new-instance v10, LC22;

    const/16 v11, 0xa

    const-string v12, "Email"

    const-string v13, "EMAIL"

    invoke-direct {v10, v13, v11, v12}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v10, LC22;->EMAIL:LC22;

    new-instance v11, LC22;

    const/16 v12, 0xb

    const-string v13, "HuaweiPush"

    const-string v14, "HUAWEI_PUSH"

    invoke-direct {v11, v14, v12, v13}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v11, LC22;->HUAWEI_PUSH:LC22;

    new-instance v12, LC22;

    const-string v13, "SMS"

    const/16 v14, 0xc

    invoke-direct {v12, v13, v14, v13}, LC22;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v12, LC22;->SMS:LC22;

    filled-new-array/range {v0 .. v12}, [LC22;

    move-result-object v0

    sput-object v0, LC22;->$VALUES:[LC22;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LC22;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, LC22$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LC22$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LC22;->Companion:LC22$a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LC22;->value:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LC22;
    .locals 1

    const-class v0, LC22;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LC22;

    return-object p0
.end method

.method public static values()[LC22;
    .locals 1

    sget-object v0, LC22;->$VALUES:[LC22;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LC22;

    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LC22;->value:Ljava/lang/String;

    return-object v0
.end method
