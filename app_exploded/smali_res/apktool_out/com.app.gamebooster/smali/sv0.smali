.class public final enum Lsv0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lsv0;

.field public static final enum FAILED:Lsv0;

.field public static final enum IN_PROGRESS:Lsv0;

.field public static final enum NOT_STARTED:Lsv0;

.field public static final enum SUCCESS:Lsv0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lsv0;

    const-string v1, "NOT_STARTED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lsv0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lsv0;->NOT_STARTED:Lsv0;

    new-instance v1, Lsv0;

    const-string v2, "IN_PROGRESS"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Lsv0;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lsv0;->IN_PROGRESS:Lsv0;

    new-instance v2, Lsv0;

    const-string v3, "SUCCESS"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Lsv0;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lsv0;->SUCCESS:Lsv0;

    new-instance v3, Lsv0;

    const-string v4, "FAILED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Lsv0;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lsv0;->FAILED:Lsv0;

    filled-new-array {v0, v1, v2, v3}, [Lsv0;

    move-result-object v0

    sput-object v0, Lsv0;->$VALUES:[Lsv0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lsv0;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)Lsv0;
    .locals 1

    const-class v0, Lsv0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lsv0;

    return-object p0
.end method

.method public static values()[Lsv0;
    .locals 1

    sget-object v0, Lsv0;->$VALUES:[Lsv0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lsv0;

    return-object v0
.end method
