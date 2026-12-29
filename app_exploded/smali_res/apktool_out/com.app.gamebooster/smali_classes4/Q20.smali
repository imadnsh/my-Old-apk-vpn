.class public final enum LQ20;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LQ20;

.field public static final enum b:LQ20;

.field public static final enum c:LQ20;

.field public static final synthetic d:[LQ20;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LQ20;

    const-string v1, "NOT_RUN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQ20;->a:LQ20;

    new-instance v1, LQ20;

    const-string v2, "CANCELLED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LQ20;->b:LQ20;

    new-instance v2, LQ20;

    const-string v3, "STARTED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LQ20;->c:LQ20;

    filled-new-array {v0, v1, v2}, [LQ20;

    move-result-object v0

    sput-object v0, LQ20;->d:[LQ20;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LQ20;
    .locals 1

    const-class v0, LQ20;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LQ20;

    return-object p0
.end method

.method public static values()[LQ20;
    .locals 1

    sget-object v0, LQ20;->d:[LQ20;

    invoke-virtual {v0}, [LQ20;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LQ20;

    return-object v0
.end method
