.class public final enum LUh1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final a:LTh1;

.field public static final enum b:LUh1;

.field public static final enum c:LUh1;

.field public static final enum d:LUh1;

.field public static final synthetic e:[LUh1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LUh1;

    const-string v1, "VISIBLE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LUh1;->b:LUh1;

    new-instance v1, LUh1;

    const-string v2, "HIDDEN"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LUh1;->c:LUh1;

    new-instance v2, LUh1;

    const-string v3, "SCROLL"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LUh1;->d:LUh1;

    filled-new-array {v0, v1, v2}, [LUh1;

    move-result-object v0

    sput-object v0, LUh1;->e:[LUh1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, LTh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LUh1;->a:LTh1;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LUh1;
    .locals 1

    const-class v0, LUh1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LUh1;

    return-object p0
.end method

.method public static values()[LUh1;
    .locals 1

    sget-object v0, LUh1;->e:[LUh1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LUh1;

    return-object v0
.end method
