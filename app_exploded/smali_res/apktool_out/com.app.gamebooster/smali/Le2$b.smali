.class public final enum LLe2$b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLe2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLe2$b$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[LLe2$b;

.field public static final enum CONTAINS:LLe2$b;

.field public static final Companion:LLe2$b$a;

.field public static final enum EQUAL_TO:LLe2$b;

.field public static final enum EXISTS:LLe2$b;

.field public static final enum GREATER_THAN:LLe2$b;

.field public static final enum GREATER_THAN_OR_EQUAL_TO:LLe2$b;

.field public static final enum LESS_THAN:LLe2$b;

.field public static final enum LESS_THAN_OR_EQUAL_TO:LLe2$b;

.field public static final enum NOT_EQUAL_TO:LLe2$b;

.field public static final enum NOT_EXISTS:LLe2$b;


# instance fields
.field private final text:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    new-instance v0, LLe2$b;

    const/4 v1, 0x0

    const-string v2, "greater"

    const-string v3, "GREATER_THAN"

    invoke-direct {v0, v3, v1, v2}, LLe2$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LLe2$b;->GREATER_THAN:LLe2$b;

    new-instance v1, LLe2$b;

    const/4 v2, 0x1

    const-string v3, "less"

    const-string v4, "LESS_THAN"

    invoke-direct {v1, v4, v2, v3}, LLe2$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LLe2$b;->LESS_THAN:LLe2$b;

    new-instance v2, LLe2$b;

    const/4 v3, 0x2

    const-string v4, "equal"

    const-string v5, "EQUAL_TO"

    invoke-direct {v2, v5, v3, v4}, LLe2$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LLe2$b;->EQUAL_TO:LLe2$b;

    new-instance v3, LLe2$b;

    const/4 v4, 0x3

    const-string v5, "not_equal"

    const-string v6, "NOT_EQUAL_TO"

    invoke-direct {v3, v6, v4, v5}, LLe2$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LLe2$b;->NOT_EQUAL_TO:LLe2$b;

    new-instance v4, LLe2$b;

    const/4 v5, 0x4

    const-string v6, "less_or_equal"

    const-string v7, "LESS_THAN_OR_EQUAL_TO"

    invoke-direct {v4, v7, v5, v6}, LLe2$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v4, LLe2$b;->LESS_THAN_OR_EQUAL_TO:LLe2$b;

    new-instance v5, LLe2$b;

    const/4 v6, 0x5

    const-string v7, "greater_or_equal"

    const-string v8, "GREATER_THAN_OR_EQUAL_TO"

    invoke-direct {v5, v8, v6, v7}, LLe2$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, LLe2$b;->GREATER_THAN_OR_EQUAL_TO:LLe2$b;

    new-instance v6, LLe2$b;

    const/4 v7, 0x6

    const-string v8, "exists"

    const-string v9, "EXISTS"

    invoke-direct {v6, v9, v7, v8}, LLe2$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v6, LLe2$b;->EXISTS:LLe2$b;

    new-instance v7, LLe2$b;

    const/4 v8, 0x7

    const-string v9, "not_exists"

    const-string v10, "NOT_EXISTS"

    invoke-direct {v7, v10, v8, v9}, LLe2$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v7, LLe2$b;->NOT_EXISTS:LLe2$b;

    new-instance v8, LLe2$b;

    const/16 v9, 0x8

    const-string v10, "in"

    const-string v11, "CONTAINS"

    invoke-direct {v8, v11, v9, v10}, LLe2$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v8, LLe2$b;->CONTAINS:LLe2$b;

    filled-new-array/range {v0 .. v8}, [LLe2$b;

    move-result-object v0

    sput-object v0, LLe2$b;->$VALUES:[LLe2$b;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LLe2$b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    new-instance v0, LLe2$b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LLe2$b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LLe2$b;->Companion:LLe2$b$a;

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

    iput-object p3, p0, LLe2$b;->text:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic a(LLe2$b;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, LLe2$b;->text:Ljava/lang/String;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LLe2$b;
    .locals 1

    const-class v0, LLe2$b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LLe2$b;

    return-object p0
.end method

.method public static values()[LLe2$b;
    .locals 1

    sget-object v0, LLe2$b;->$VALUES:[LLe2$b;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LLe2$b;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LLe2$b;->text:Ljava/lang/String;

    return-object v0
.end method
