.class public final enum Llm0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Llm0;

.field public static final enum Android:Llm0;

.field public static final enum Fire:Llm0;

.field public static final enum Huawei:Llm0;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Llm0;

    const-string v1, "Fire"

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-direct {v0, v1, v2, v3}, Llm0;-><init>(Ljava/lang/String;II)V

    sput-object v0, Llm0;->Fire:Llm0;

    new-instance v1, Llm0;

    const-string v2, "Android"

    const/4 v4, 0x1

    invoke-direct {v1, v2, v4, v4}, Llm0;-><init>(Ljava/lang/String;II)V

    sput-object v1, Llm0;->Android:Llm0;

    new-instance v2, Llm0;

    const-string v4, "Huawei"

    const/16 v5, 0xd

    invoke-direct {v2, v4, v3, v5}, Llm0;-><init>(Ljava/lang/String;II)V

    sput-object v2, Llm0;->Huawei:Llm0;

    filled-new-array {v0, v1, v2}, [Llm0;

    move-result-object v0

    sput-object v0, Llm0;->$VALUES:[Llm0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Llm0;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Llm0;->value:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Llm0;
    .locals 1

    const-class v0, Llm0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llm0;

    return-object p0
.end method

.method public static values()[Llm0;
    .locals 1

    sget-object v0, Llm0;->$VALUES:[Llm0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llm0;

    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget v0, p0, Llm0;->value:I

    return v0
.end method
