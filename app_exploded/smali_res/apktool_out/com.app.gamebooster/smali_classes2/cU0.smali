.class public final enum LcU0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LcU0;

.field public static final enum b:LcU0;

.field public static final enum c:LcU0;

.field public static final synthetic d:[LcU0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LcU0;

    const-string v1, "IsPlacedInLookahead"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LcU0;->a:LcU0;

    new-instance v1, LcU0;

    const-string v2, "IsPlacedInApproach"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LcU0;->b:LcU0;

    new-instance v2, LcU0;

    const-string v3, "IsNotPlaced"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LcU0;->c:LcU0;

    filled-new-array {v0, v1, v2}, [LcU0;

    move-result-object v0

    sput-object v0, LcU0;->d:[LcU0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LcU0;
    .locals 1

    const-class v0, LcU0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LcU0;

    return-object p0
.end method

.method public static values()[LcU0;
    .locals 1

    sget-object v0, LcU0;->d:[LcU0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LcU0;

    return-object v0
.end method
