.class public final enum LLe2$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLe2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLe2$a$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LLe2$a;

.field public static final enum CUSTOM:LLe2$a;

.field public static final Companion:LLe2$a$a;

.field public static final enum SESSION_TIME:LLe2$a;

.field public static final enum TIME_SINCE_LAST_IN_APP:LLe2$a;

.field public static final enum UNKNOWN:LLe2$a;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LLe2$a;

    const/4 v1, 0x0

    const-string v2, "min_time_since"

    const-string v3, "TIME_SINCE_LAST_IN_APP"

    invoke-direct {v0, v3, v1, v2}, LLe2$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LLe2$a;->TIME_SINCE_LAST_IN_APP:LLe2$a;

    new-instance v1, LLe2$a;

    const/4 v2, 0x1

    const-string v3, "session_time"

    const-string v4, "SESSION_TIME"

    invoke-direct {v1, v4, v2, v3}, LLe2$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LLe2$a;->SESSION_TIME:LLe2$a;

    new-instance v2, LLe2$a;

    const/4 v3, 0x2

    const-string v4, "custom"

    const-string v5, "CUSTOM"

    invoke-direct {v2, v5, v3, v4}, LLe2$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LLe2$a;->CUSTOM:LLe2$a;

    new-instance v3, LLe2$a;

    const/4 v4, 0x3

    const-string v5, "unknown"

    const-string v6, "UNKNOWN"

    invoke-direct {v3, v6, v4, v5}, LLe2$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LLe2$a;->UNKNOWN:LLe2$a;

    filled-new-array {v0, v1, v2, v3}, [LLe2$a;

    move-result-object v0

    sput-object v0, LLe2$a;->$VALUES:[LLe2$a;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LLe2$a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, LLe2$a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LLe2$a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LLe2$a;->Companion:LLe2$a$a;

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

    iput-object p3, p0, LLe2$a;->value:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic a(LLe2$a;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, LLe2$a;->value:Ljava/lang/String;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LLe2$a;
    .locals 1

    const-class v0, LLe2$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LLe2$a;

    return-object p0
.end method

.method public static values()[LLe2$a;
    .locals 1

    sget-object v0, LLe2$a;->$VALUES:[LLe2$a;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LLe2$a;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LLe2$a;->value:Ljava/lang/String;

    return-object v0
.end method
