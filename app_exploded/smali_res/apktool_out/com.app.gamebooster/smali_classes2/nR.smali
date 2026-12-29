.class public final enum LnR;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LnR;

.field public static final enum b:LnR;

.field public static final enum c:LnR;

.field public static final synthetic d:[LnR;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LnR;

    const-string v1, "WARNING"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LnR;->a:LnR;

    new-instance v1, LnR;

    const-string v2, "ERROR"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LnR;->b:LnR;

    new-instance v2, LnR;

    const-string v3, "HIDDEN"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LnR;->c:LnR;

    filled-new-array {v0, v1, v2}, [LnR;

    move-result-object v0

    sput-object v0, LnR;->d:[LnR;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LnR;
    .locals 1

    const-class v0, LnR;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LnR;

    return-object p0
.end method

.method public static values()[LnR;
    .locals 1

    sget-object v0, LnR;->d:[LnR;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LnR;

    return-object v0
.end method
