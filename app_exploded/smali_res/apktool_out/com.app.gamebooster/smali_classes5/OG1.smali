.class public final enum LOG1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LOG1;

.field public static final enum b:LOG1;

.field public static final enum c:LOG1;

.field public static final synthetic d:[LOG1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LOG1;

    const-string v1, "AUTOMATIC"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LOG1;->a:LOG1;

    new-instance v1, LOG1;

    const-string v2, "HARDWARE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LOG1;->b:LOG1;

    new-instance v2, LOG1;

    const-string v3, "SOFTWARE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LOG1;->c:LOG1;

    filled-new-array {v0, v1, v2}, [LOG1;

    move-result-object v0

    sput-object v0, LOG1;->d:[LOG1;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LOG1;
    .locals 1

    const-class v0, LOG1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LOG1;

    return-object p0
.end method

.method public static values()[LOG1;
    .locals 1

    sget-object v0, LOG1;->d:[LOG1;

    invoke-virtual {v0}, [LOG1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LOG1;

    return-object v0
.end method
