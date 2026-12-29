.class public final enum LL22;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LL22;

.field public static final enum EMAIL:LL22;

.field public static final enum PUSH:LL22;

.field public static final enum SMS:LL22;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LL22;

    const-string v1, "EMAIL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LL22;-><init>(Ljava/lang/String;I)V

    sput-object v0, LL22;->EMAIL:LL22;

    new-instance v1, LL22;

    const-string v2, "SMS"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LL22;-><init>(Ljava/lang/String;I)V

    sput-object v1, LL22;->SMS:LL22;

    new-instance v2, LL22;

    const-string v3, "PUSH"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LL22;-><init>(Ljava/lang/String;I)V

    sput-object v2, LL22;->PUSH:LL22;

    filled-new-array {v0, v1, v2}, [LL22;

    move-result-object v0

    sput-object v0, LL22;->$VALUES:[LL22;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LL22;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)LL22;
    .locals 1

    const-class v0, LL22;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LL22;

    return-object p0
.end method

.method public static values()[LL22;
    .locals 1

    sget-object v0, LL22;->$VALUES:[LL22;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LL22;

    return-object v0
.end method
