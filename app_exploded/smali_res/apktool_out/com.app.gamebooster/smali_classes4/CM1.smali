.class public final enum LCM1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LCM1;

.field public static final enum b:LCM1;

.field public static final enum c:LCM1;

.field public static final enum d:LCM1;

.field public static final synthetic e:[LCM1;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LCM1;

    const-string v1, "ORIENTATION"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LCM1;->a:LCM1;

    new-instance v1, LCM1;

    const-string v2, "STYLE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LCM1;->b:LCM1;

    new-instance v2, LCM1;

    const-string v3, "HIDDEN"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LCM1;->c:LCM1;

    new-instance v3, LCM1;

    const-string v4, "ANIMATED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v4, LCM1;

    const-string v5, "NAVIGATION_BAR_HIDDEN"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LCM1;->d:LCM1;

    filled-new-array {v0, v1, v2, v3, v4}, [LCM1;

    move-result-object v0

    sput-object v0, LCM1;->e:[LCM1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LCM1;
    .locals 1

    const-class v0, LCM1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LCM1;

    return-object p0
.end method

.method public static values()[LCM1;
    .locals 1

    sget-object v0, LCM1;->e:[LCM1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LCM1;

    return-object v0
.end method
