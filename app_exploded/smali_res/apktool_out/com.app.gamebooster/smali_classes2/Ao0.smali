.class public final enum LAo0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LAo0;

.field public static final enum b:LAo0;

.field public static final enum c:LAo0;

.field public static final enum d:LAo0;

.field public static final synthetic e:[LAo0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LAo0;

    const-string v1, "DECIMAL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LAo0;->a:LAo0;

    new-instance v1, LAo0;

    const-string v2, "PERCENT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LAo0;->b:LAo0;

    new-instance v2, LAo0;

    const-string v3, "CURRENCY"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LAo0;->c:LAo0;

    new-instance v3, LAo0;

    const-string v4, "UNIT"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LAo0;->d:LAo0;

    filled-new-array {v0, v1, v2, v3}, [LAo0;

    move-result-object v0

    sput-object v0, LAo0;->e:[LAo0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LAo0;
    .locals 1

    const-class v0, LAo0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LAo0;

    return-object p0
.end method

.method public static values()[LAo0;
    .locals 1

    sget-object v0, LAo0;->e:[LAo0;

    invoke-virtual {v0}, [LAo0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LAo0;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    const-string v0, "unit"

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_1
    const-string v0, "currency"

    return-object v0

    :cond_2
    const-string v0, "percent"

    return-object v0

    :cond_3
    const-string v0, "decimal"

    return-object v0
.end method
