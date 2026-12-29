.class public final enum Lpv0;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lpv0$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lpv0;

.field public static final Companion:Lpv0$a;

.field public static final enum DIRECT:Lpv0;

.field public static final enum DISABLED:Lpv0;

.field public static final enum INDIRECT:Lpv0;

.field public static final enum UNATTRIBUTED:Lpv0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lpv0;

    const-string v1, "DIRECT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lpv0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lpv0;->DIRECT:Lpv0;

    new-instance v1, Lpv0;

    const-string v2, "INDIRECT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Lpv0;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lpv0;->INDIRECT:Lpv0;

    new-instance v2, Lpv0;

    const-string v3, "UNATTRIBUTED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Lpv0;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lpv0;->UNATTRIBUTED:Lpv0;

    new-instance v3, Lpv0;

    const-string v4, "DISABLED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Lpv0;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lpv0;->DISABLED:Lpv0;

    filled-new-array {v0, v1, v2, v3}, [Lpv0;

    move-result-object v0

    sput-object v0, Lpv0;->$VALUES:[Lpv0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lpv0;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, Lpv0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lpv0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lpv0;->Companion:Lpv0$a;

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

.method public static valueOf(Ljava/lang/String;)Lpv0;
    .locals 1

    const-class v0, Lpv0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lpv0;

    return-object p0
.end method

.method public static values()[Lpv0;
    .locals 1

    sget-object v0, Lpv0;->$VALUES:[Lpv0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lpv0;

    return-object v0
.end method
