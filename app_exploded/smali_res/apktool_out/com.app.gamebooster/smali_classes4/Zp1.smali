.class public final enum LZp1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LZp1;

.field public static final enum b:LZp1;

.field public static final enum c:LZp1;

.field public static final synthetic d:[LZp1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LZp1;

    const-string v1, "Unknown"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LZp1;->a:LZp1;

    new-instance v1, LZp1;

    const-string v2, "Dispatching"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LZp1;->b:LZp1;

    new-instance v2, LZp1;

    const-string v3, "NotDispatching"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LZp1;->c:LZp1;

    filled-new-array {v0, v1, v2}, [LZp1;

    move-result-object v0

    sput-object v0, LZp1;->d:[LZp1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LZp1;
    .locals 1

    const-class v0, LZp1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LZp1;

    return-object p0
.end method

.method public static values()[LZp1;
    .locals 1

    sget-object v0, LZp1;->d:[LZp1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LZp1;

    return-object v0
.end method
