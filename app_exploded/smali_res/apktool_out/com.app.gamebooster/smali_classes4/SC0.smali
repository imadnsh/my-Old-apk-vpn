.class public final enum LSC0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LSC0;

.field public static final enum b:LSC0;

.field public static final enum c:LSC0;

.field public static final enum d:LSC0;

.field public static final enum e:LSC0;

.field public static final synthetic f:[LSC0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LSC0;

    const-string v1, "HIDDEN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LSC0;->a:LSC0;

    new-instance v1, LSC0;

    const-string v2, "VISIBLE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LSC0;->b:LSC0;

    new-instance v2, LSC0;

    const-string v3, "DEPRECATED_LIST_METHODS"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LSC0;->c:LSC0;

    new-instance v3, LSC0;

    const-string v4, "NOT_CONSIDERED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LSC0;->d:LSC0;

    new-instance v4, LSC0;

    const-string v5, "DROP"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LSC0;->e:LSC0;

    filled-new-array {v0, v1, v2, v3, v4}, [LSC0;

    move-result-object v0

    sput-object v0, LSC0;->f:[LSC0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LSC0;
    .locals 1

    const-class v0, LSC0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LSC0;

    return-object p0
.end method

.method public static values()[LSC0;
    .locals 1

    sget-object v0, LSC0;->f:[LSC0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LSC0;

    return-object v0
.end method
