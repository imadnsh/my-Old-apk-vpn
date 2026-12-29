.class public final enum LJi0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LJi0;

.field public static final enum ALTER:LJi0;

.field public static final enum CREATE:LJi0;

.field public static final enum NONE:LJi0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LJi0;

    const-string v1, "CREATE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LJi0;-><init>(Ljava/lang/String;I)V

    sput-object v0, LJi0;->CREATE:LJi0;

    new-instance v1, LJi0;

    const-string v2, "ALTER"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LJi0;-><init>(Ljava/lang/String;I)V

    sput-object v1, LJi0;->ALTER:LJi0;

    new-instance v2, LJi0;

    const-string v3, "NONE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LJi0;-><init>(Ljava/lang/String;I)V

    sput-object v2, LJi0;->NONE:LJi0;

    filled-new-array {v0, v1, v2}, [LJi0;

    move-result-object v0

    sput-object v0, LJi0;->$VALUES:[LJi0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LJi0;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)LJi0;
    .locals 1

    const-class v0, LJi0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LJi0;

    return-object p0
.end method

.method public static values()[LJi0;
    .locals 1

    sget-object v0, LJi0;->$VALUES:[LJi0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LJi0;

    return-object v0
.end method
