.class public final enum LUq0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LUq0;

.field public static final enum b:LUq0;

.field public static final enum c:LUq0;

.field public static final synthetic d:[LUq0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LUq0;

    const-string v1, "HIDDEN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LUq0;->a:LUq0;

    new-instance v1, LUq0;

    const-string v2, "DEFAULT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LUq0;->b:LUq0;

    new-instance v2, LUq0;

    const-string v3, "ACTIVE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LUq0;->c:LUq0;

    filled-new-array {v0, v1, v2}, [LUq0;

    move-result-object v0

    sput-object v0, LUq0;->d:[LUq0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LUq0;
    .locals 1

    const-class v0, LUq0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LUq0;

    return-object p0
.end method

.method public static values()[LUq0;
    .locals 1

    sget-object v0, LUq0;->d:[LUq0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LUq0;

    return-object v0
.end method
