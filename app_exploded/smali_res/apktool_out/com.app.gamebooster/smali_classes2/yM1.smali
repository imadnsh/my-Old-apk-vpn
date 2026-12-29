.class public final enum LyM1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LyM1;

.field public static final enum b:LyM1;

.field public static final enum c:LyM1;

.field public static final synthetic d:[LyM1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LyM1;

    const-string v1, "INACTIVE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LyM1;->a:LyM1;

    new-instance v1, LyM1;

    const-string v2, "TRANSITIONING_OR_BELOW_TOP"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LyM1;->b:LyM1;

    new-instance v2, LyM1;

    const-string v3, "ON_TOP"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LyM1;->c:LyM1;

    filled-new-array {v0, v1, v2}, [LyM1;

    move-result-object v0

    sput-object v0, LyM1;->d:[LyM1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LyM1;
    .locals 1

    const-class v0, LyM1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LyM1;

    return-object p0
.end method

.method public static values()[LyM1;
    .locals 1

    sget-object v0, LyM1;->d:[LyM1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LyM1;

    return-object v0
.end method
