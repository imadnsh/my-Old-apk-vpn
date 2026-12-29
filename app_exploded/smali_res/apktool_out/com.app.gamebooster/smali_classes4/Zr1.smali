.class public final enum LZr1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final a:Lyj1;

.field public static final enum b:LZr1;

.field public static final enum c:LZr1;

.field public static final enum d:LZr1;

.field public static final synthetic e:[LZr1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LZr1;

    const-string v1, "LOW"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LZr1;->b:LZr1;

    new-instance v1, LZr1;

    const-string v2, "MEDIUM"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LZr1;->c:LZr1;

    new-instance v2, LZr1;

    const-string v3, "HIGH"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LZr1;->d:LZr1;

    filled-new-array {v0, v1, v2}, [LZr1;

    move-result-object v0

    sput-object v0, LZr1;->e:[LZr1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, Lyj1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lyj1;-><init>(I)V

    sput-object v0, LZr1;->a:Lyj1;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LZr1;
    .locals 1

    const-class v0, LZr1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LZr1;

    return-object p0
.end method

.method public static values()[LZr1;
    .locals 1

    sget-object v0, LZr1;->e:[LZr1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LZr1;

    return-object v0
.end method
