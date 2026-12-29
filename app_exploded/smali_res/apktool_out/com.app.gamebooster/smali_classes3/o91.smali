.class public final enum Lo91;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lo91;

.field public static final enum b:Lo91;

.field public static final synthetic c:[Lo91;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lo91;

    const-string v1, "Min"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lo91;->a:Lo91;

    new-instance v1, Lo91;

    const-string v2, "Max"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lo91;->b:Lo91;

    filled-new-array {v0, v1}, [Lo91;

    move-result-object v0

    sput-object v0, Lo91;->c:[Lo91;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lo91;
    .locals 1

    const-class v0, Lo91;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lo91;

    return-object p0
.end method

.method public static values()[Lo91;
    .locals 1

    sget-object v0, Lo91;->c:[Lo91;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lo91;

    return-object v0
.end method
