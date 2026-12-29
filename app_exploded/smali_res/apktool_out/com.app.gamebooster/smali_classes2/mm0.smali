.class public final enum Lmm0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lmm0;

.field public static final enum MISSING:Lmm0;

.field public static final enum OK:Lmm0;

.field public static final enum OUTDATED:Lmm0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lmm0;

    const-string v1, "MISSING"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lmm0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lmm0;->MISSING:Lmm0;

    new-instance v1, Lmm0;

    const-string v2, "OUTDATED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Lmm0;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lmm0;->OUTDATED:Lmm0;

    new-instance v2, Lmm0;

    const-string v3, "OK"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Lmm0;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lmm0;->OK:Lmm0;

    filled-new-array {v0, v1, v2}, [Lmm0;

    move-result-object v0

    sput-object v0, Lmm0;->$VALUES:[Lmm0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lmm0;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)Lmm0;
    .locals 1

    const-class v0, Lmm0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lmm0;

    return-object p0
.end method

.method public static values()[Lmm0;
    .locals 1

    sget-object v0, Lmm0;->$VALUES:[Lmm0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lmm0;

    return-object v0
.end method
