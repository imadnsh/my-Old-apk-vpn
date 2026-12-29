.class public final enum LVo;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LVo;

.field public static final enum BACKGROUND_WARNING:LVo;

.field public static final enum FOREGROUND_ANR:LVo;

.field public static final enum FROZEN_PROCESS:LVo;

.field public static final enum RESPONSIVE:LVo;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LVo;

    const-string v1, "RESPONSIVE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LVo;-><init>(Ljava/lang/String;I)V

    sput-object v0, LVo;->RESPONSIVE:LVo;

    new-instance v1, LVo;

    const-string v2, "FROZEN_PROCESS"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LVo;-><init>(Ljava/lang/String;I)V

    sput-object v1, LVo;->FROZEN_PROCESS:LVo;

    new-instance v2, LVo;

    const-string v3, "FOREGROUND_ANR"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LVo;-><init>(Ljava/lang/String;I)V

    sput-object v2, LVo;->FOREGROUND_ANR:LVo;

    new-instance v3, LVo;

    const-string v4, "BACKGROUND_WARNING"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, LVo;-><init>(Ljava/lang/String;I)V

    sput-object v3, LVo;->BACKGROUND_WARNING:LVo;

    filled-new-array {v0, v1, v2, v3}, [LVo;

    move-result-object v0

    sput-object v0, LVo;->$VALUES:[LVo;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LVo;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)LVo;
    .locals 1

    const-class v0, LVo;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LVo;

    return-object p0
.end method

.method public static values()[LVo;
    .locals 1

    sget-object v0, LVo;->$VALUES:[LVo;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LVo;

    return-object v0
.end method
