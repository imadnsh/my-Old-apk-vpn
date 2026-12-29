.class public final enum LtG1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LtG1;

.field public static final synthetic b:[LtG1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LtG1;

    const-string v1, "EXPERIMENTAL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v1, LtG1;

    const-string v2, "CANARY"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v2, LtG1;

    const-string v3, "STABLE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LtG1;->a:LtG1;

    filled-new-array {v0, v1, v2}, [LtG1;

    move-result-object v0

    sput-object v0, LtG1;->b:[LtG1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LtG1;
    .locals 1

    const-class v0, LtG1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LtG1;

    return-object p0
.end method

.method public static values()[LtG1;
    .locals 1

    sget-object v0, LtG1;->b:[LtG1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LtG1;

    return-object v0
.end method
