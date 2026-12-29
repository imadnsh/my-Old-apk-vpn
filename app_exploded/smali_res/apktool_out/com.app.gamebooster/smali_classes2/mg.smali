.class public final enum Lmg;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lmg;

.field public static final enum APP_CLOSE:Lmg;

.field public static final enum APP_OPEN:Lmg;

.field public static final enum NOTIFICATION_CLICK:Lmg;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lmg;

    const-string v1, "NOTIFICATION_CLICK"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lmg;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lmg;->NOTIFICATION_CLICK:Lmg;

    new-instance v1, Lmg;

    const-string v2, "APP_OPEN"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Lmg;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lmg;->APP_OPEN:Lmg;

    new-instance v2, Lmg;

    const-string v3, "APP_CLOSE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Lmg;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lmg;->APP_CLOSE:Lmg;

    filled-new-array {v0, v1, v2}, [Lmg;

    move-result-object v0

    sput-object v0, Lmg;->$VALUES:[Lmg;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lmg;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lmg;
    .locals 1

    const-class v0, Lmg;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lmg;

    return-object p0
.end method

.method public static values()[Lmg;
    .locals 1

    sget-object v0, Lmg;->$VALUES:[Lmg;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lmg;

    return-object v0
.end method
