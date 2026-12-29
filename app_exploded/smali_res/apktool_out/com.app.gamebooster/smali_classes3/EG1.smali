.class public final enum LEG1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LEG1;

.field public static final enum EMPTY_BODY:LEG1;

.field public static final enum INVALID_APP_ID:LEG1;

.field public static final enum INVALID_JSON:LEG1;

.field public static final enum INVALID_SDK_VERSION:LEG1;

.field public static final enum NON_SUCCESS_HTTP:LEG1;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LEG1;

    const-string v1, "INVALID_APP_ID"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LEG1;-><init>(Ljava/lang/String;I)V

    sput-object v0, LEG1;->INVALID_APP_ID:LEG1;

    new-instance v1, LEG1;

    const-string v2, "INVALID_SDK_VERSION"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LEG1;-><init>(Ljava/lang/String;I)V

    sput-object v1, LEG1;->INVALID_SDK_VERSION:LEG1;

    new-instance v2, LEG1;

    const-string v3, "NON_SUCCESS_HTTP"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LEG1;-><init>(Ljava/lang/String;I)V

    sput-object v2, LEG1;->NON_SUCCESS_HTTP:LEG1;

    new-instance v3, LEG1;

    const-string v4, "EMPTY_BODY"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, LEG1;-><init>(Ljava/lang/String;I)V

    sput-object v3, LEG1;->EMPTY_BODY:LEG1;

    new-instance v4, LEG1;

    const-string v5, "INVALID_JSON"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, LEG1;-><init>(Ljava/lang/String;I)V

    sput-object v4, LEG1;->INVALID_JSON:LEG1;

    filled-new-array {v0, v1, v2, v3, v4}, [LEG1;

    move-result-object v0

    sput-object v0, LEG1;->$VALUES:[LEG1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LEG1;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)LEG1;
    .locals 1

    const-class v0, LEG1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LEG1;

    return-object p0
.end method

.method public static values()[LEG1;
    .locals 1

    sget-object v0, LEG1;->$VALUES:[LEG1;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LEG1;

    return-object v0
.end method
