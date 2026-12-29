.class public final enum Lt81$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt81;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lt81$a;

.field public static final enum CONFLICT:Lt81$a;

.field public static final enum INVALID:Lt81$a;

.field public static final enum MISSING:Lt81$a;

.field public static final enum RETRYABLE:Lt81$a;

.field public static final enum UNAUTHORIZED:Lt81$a;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lt81$a;

    const-string v1, "INVALID"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lt81$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lt81$a;->INVALID:Lt81$a;

    new-instance v1, Lt81$a;

    const-string v2, "RETRYABLE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Lt81$a;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lt81$a;->RETRYABLE:Lt81$a;

    new-instance v2, Lt81$a;

    const-string v3, "UNAUTHORIZED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Lt81$a;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lt81$a;->UNAUTHORIZED:Lt81$a;

    new-instance v3, Lt81$a;

    const-string v4, "MISSING"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Lt81$a;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lt81$a;->MISSING:Lt81$a;

    new-instance v4, Lt81$a;

    const-string v5, "CONFLICT"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Lt81$a;-><init>(Ljava/lang/String;I)V

    sput-object v4, Lt81$a;->CONFLICT:Lt81$a;

    filled-new-array {v0, v1, v2, v3, v4}, [Lt81$a;

    move-result-object v0

    sput-object v0, Lt81$a;->$VALUES:[Lt81$a;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lt81$a;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method public static valueOf(Ljava/lang/String;)Lt81$a;
    .locals 1

    const-class v0, Lt81$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lt81$a;

    return-object p0
.end method

.method public static values()[Lt81$a;
    .locals 1

    sget-object v0, Lt81$a;->$VALUES:[Lt81$a;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lt81$a;

    return-object v0
.end method
