.class public final enum LY50;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LY50;

.field public static final enum APP_STARTUP:LY50;

.field public static final enum IMMEDIATE:LY50;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LY50;

    const-string v1, "IMMEDIATE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LY50;-><init>(Ljava/lang/String;I)V

    sput-object v0, LY50;->IMMEDIATE:LY50;

    new-instance v1, LY50;

    const-string v2, "APP_STARTUP"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LY50;-><init>(Ljava/lang/String;I)V

    sput-object v1, LY50;->APP_STARTUP:LY50;

    filled-new-array {v0, v1}, [LY50;

    move-result-object v0

    sput-object v0, LY50;->$VALUES:[LY50;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LY50;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)LY50;
    .locals 1

    const-class v0, LY50;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LY50;

    return-object p0
.end method

.method public static values()[LY50;
    .locals 1

    sget-object v0, LY50;->$VALUES:[LY50;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LY50;

    return-object v0
.end method
