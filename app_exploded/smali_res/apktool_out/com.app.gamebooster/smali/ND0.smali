.class public final enum LND0;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LND0$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LND0;

.field public static final Companion:LND0$a;

.field public static final enum NOT_REQUIRED:LND0;

.field public static final enum REQUIRED:LND0;

.field public static final enum UNKNOWN:LND0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LND0;

    const-string v1, "UNKNOWN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LND0;-><init>(Ljava/lang/String;I)V

    sput-object v0, LND0;->UNKNOWN:LND0;

    new-instance v1, LND0;

    const-string v2, "NOT_REQUIRED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LND0;-><init>(Ljava/lang/String;I)V

    sput-object v1, LND0;->NOT_REQUIRED:LND0;

    new-instance v2, LND0;

    const-string v3, "REQUIRED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LND0;-><init>(Ljava/lang/String;I)V

    sput-object v2, LND0;->REQUIRED:LND0;

    filled-new-array {v0, v1, v2}, [LND0;

    move-result-object v0

    sput-object v0, LND0;->$VALUES:[LND0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LND0;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, LND0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LND0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LND0;->Companion:LND0$a;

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

.method public static valueOf(Ljava/lang/String;)LND0;
    .locals 1

    const-class v0, LND0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LND0;

    return-object p0
.end method

.method public static values()[LND0;
    .locals 1

    sget-object v0, LND0;->$VALUES:[LND0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LND0;

    return-object v0
.end method
