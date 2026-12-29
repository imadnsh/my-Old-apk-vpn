.class public final enum LAy0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LAy0;

.field public static final enum b:LAy0;

.field public static final enum c:LAy0;

.field public static final synthetic d:[LAy0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LAy0;

    const-string v1, "Number"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LAy0;->a:LAy0;

    new-instance v1, LAy0;

    const-string v2, "Color"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LAy0;->b:LAy0;

    new-instance v2, LAy0;

    const-string v3, "String"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LAy0;->c:LAy0;

    filled-new-array {v0, v1, v2}, [LAy0;

    move-result-object v0

    sput-object v0, LAy0;->d:[LAy0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LAy0;
    .locals 1

    const-class v0, LAy0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LAy0;

    return-object p0
.end method

.method public static values()[LAy0;
    .locals 1

    sget-object v0, LAy0;->d:[LAy0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LAy0;

    return-object v0
.end method
