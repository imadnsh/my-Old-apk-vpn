.class public final enum LTO1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LTO1;

.field public static final enum b:LTO1;

.field public static final enum c:LTO1;

.field public static final synthetic d:[LTO1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LTO1;

    const-string v1, "ANY"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LTO1;->a:LTO1;

    new-instance v1, LTO1;

    const-string v2, "SECURE_SOFTWARE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LTO1;->b:LTO1;

    new-instance v2, LTO1;

    const-string v3, "SECURE_HARDWARE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LTO1;->c:LTO1;

    filled-new-array {v0, v1, v2}, [LTO1;

    move-result-object v0

    sput-object v0, LTO1;->d:[LTO1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LTO1;
    .locals 1

    const-class v0, LTO1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LTO1;

    return-object p0
.end method

.method public static values()[LTO1;
    .locals 1

    sget-object v0, LTO1;->d:[LTO1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LTO1;

    return-object v0
.end method


# virtual methods
.method public final a(LTO1;)Z
    .locals 1

    const-string v0, "threshold"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p1

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
