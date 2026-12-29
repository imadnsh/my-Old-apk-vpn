.class public final enum LTG;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LTG;

.field public static final enum b:LTG;

.field public static final enum c:LTG;

.field public static final synthetic d:[LTG;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LTG;

    const-string v1, "COROUTINE_SUSPENDED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LTG;->a:LTG;

    new-instance v1, LTG;

    const-string v2, "UNDECIDED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LTG;->b:LTG;

    new-instance v2, LTG;

    const-string v3, "RESUMED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LTG;->c:LTG;

    filled-new-array {v0, v1, v2}, [LTG;

    move-result-object v0

    sput-object v0, LTG;->d:[LTG;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LTG;
    .locals 1

    const-class v0, LTG;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LTG;

    return-object p0
.end method

.method public static values()[LTG;
    .locals 1

    sget-object v0, LTG;->d:[LTG;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LTG;

    return-object v0
.end method
