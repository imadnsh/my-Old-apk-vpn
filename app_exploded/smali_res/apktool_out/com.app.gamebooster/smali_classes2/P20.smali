.class public final enum LP20;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LP20;

.field public static final enum FAIL_CONFLICT:LP20;

.field public static final enum FAIL_NORETRY:LP20;

.field public static final enum FAIL_PAUSE_OPREPO:LP20;

.field public static final enum FAIL_RETRY:LP20;

.field public static final enum FAIL_UNAUTHORIZED:LP20;

.field public static final enum SUCCESS:LP20;

.field public static final enum SUCCESS_STARTING_ONLY:LP20;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LP20;

    const-string v1, "SUCCESS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LP20;-><init>(Ljava/lang/String;I)V

    sput-object v0, LP20;->SUCCESS:LP20;

    new-instance v1, LP20;

    const-string v2, "SUCCESS_STARTING_ONLY"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LP20;-><init>(Ljava/lang/String;I)V

    sput-object v1, LP20;->SUCCESS_STARTING_ONLY:LP20;

    new-instance v2, LP20;

    const-string v3, "FAIL_RETRY"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LP20;-><init>(Ljava/lang/String;I)V

    sput-object v2, LP20;->FAIL_RETRY:LP20;

    new-instance v3, LP20;

    const-string v4, "FAIL_NORETRY"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, LP20;-><init>(Ljava/lang/String;I)V

    sput-object v3, LP20;->FAIL_NORETRY:LP20;

    new-instance v4, LP20;

    const-string v5, "FAIL_UNAUTHORIZED"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, LP20;-><init>(Ljava/lang/String;I)V

    sput-object v4, LP20;->FAIL_UNAUTHORIZED:LP20;

    new-instance v5, LP20;

    const-string v6, "FAIL_CONFLICT"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, LP20;-><init>(Ljava/lang/String;I)V

    sput-object v5, LP20;->FAIL_CONFLICT:LP20;

    new-instance v6, LP20;

    const-string v7, "FAIL_PAUSE_OPREPO"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, LP20;-><init>(Ljava/lang/String;I)V

    sput-object v6, LP20;->FAIL_PAUSE_OPREPO:LP20;

    filled-new-array/range {v0 .. v6}, [LP20;

    move-result-object v0

    sput-object v0, LP20;->$VALUES:[LP20;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LP20;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)LP20;
    .locals 1

    const-class v0, LP20;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LP20;

    return-object p0
.end method

.method public static values()[LP20;
    .locals 1

    sget-object v0, LP20;->$VALUES:[LP20;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LP20;

    return-object v0
.end method
