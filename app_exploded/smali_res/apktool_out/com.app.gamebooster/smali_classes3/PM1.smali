.class public final enum LPM1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LPM1;

.field public static final enum b:LPM1;

.field public static final enum c:LPM1;

.field public static final enum d:LPM1;

.field public static final synthetic e:[LPM1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LPM1;

    const-string v1, "DID_APPEAR"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LPM1;->a:LPM1;

    new-instance v1, LPM1;

    const-string v2, "WILL_APPEAR"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LPM1;->b:LPM1;

    new-instance v2, LPM1;

    const-string v3, "DID_DISAPPEAR"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LPM1;->c:LPM1;

    new-instance v3, LPM1;

    const-string v4, "WILL_DISAPPEAR"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LPM1;->d:LPM1;

    filled-new-array {v0, v1, v2, v3}, [LPM1;

    move-result-object v0

    sput-object v0, LPM1;->e:[LPM1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LPM1;
    .locals 1

    const-class v0, LPM1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LPM1;

    return-object p0
.end method

.method public static values()[LPM1;
    .locals 1

    sget-object v0, LPM1;->e:[LPM1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LPM1;

    return-object v0
.end method
