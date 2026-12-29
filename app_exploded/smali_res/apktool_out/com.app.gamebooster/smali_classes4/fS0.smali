.class public final enum LfS0;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LfS0$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LfS0;

.field public static final Companion:LfS0$a;

.field public static final enum DEBUG:LfS0;

.field public static final enum ERROR:LfS0;

.field public static final enum FATAL:LfS0;

.field public static final enum INFO:LfS0;

.field public static final enum NONE:LfS0;

.field public static final enum VERBOSE:LfS0;

.field public static final enum WARN:LfS0;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LfS0;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LfS0;-><init>(Ljava/lang/String;I)V

    sput-object v0, LfS0;->NONE:LfS0;

    new-instance v1, LfS0;

    const-string v2, "FATAL"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LfS0;-><init>(Ljava/lang/String;I)V

    sput-object v1, LfS0;->FATAL:LfS0;

    new-instance v2, LfS0;

    const-string v3, "ERROR"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LfS0;-><init>(Ljava/lang/String;I)V

    sput-object v2, LfS0;->ERROR:LfS0;

    new-instance v3, LfS0;

    const-string v4, "WARN"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, LfS0;-><init>(Ljava/lang/String;I)V

    sput-object v3, LfS0;->WARN:LfS0;

    new-instance v4, LfS0;

    const-string v5, "INFO"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, LfS0;-><init>(Ljava/lang/String;I)V

    sput-object v4, LfS0;->INFO:LfS0;

    new-instance v5, LfS0;

    const-string v6, "DEBUG"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, LfS0;-><init>(Ljava/lang/String;I)V

    sput-object v5, LfS0;->DEBUG:LfS0;

    new-instance v6, LfS0;

    const-string v7, "VERBOSE"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, LfS0;-><init>(Ljava/lang/String;I)V

    sput-object v6, LfS0;->VERBOSE:LfS0;

    filled-new-array/range {v0 .. v6}, [LfS0;

    move-result-object v0

    sput-object v0, LfS0;->$VALUES:[LfS0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LfS0;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, LfS0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LfS0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LfS0;->Companion:LfS0$a;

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

.method public static valueOf(Ljava/lang/String;)LfS0;
    .locals 1

    const-class v0, LfS0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LfS0;

    return-object p0
.end method

.method public static values()[LfS0;
    .locals 1

    sget-object v0, LfS0;->$VALUES:[LfS0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LfS0;

    return-object v0
.end method
