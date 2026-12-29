.class public final enum LAV0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LAV0;

.field public static final enum b:LAV0;

.field public static final enum c:LAV0;

.field public static final enum d:LAV0;

.field public static final enum e:LAV0;

.field public static final enum f:LAV0;

.field public static final synthetic g:[LAV0;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, LAV0;

    const-string v1, "BOOL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LAV0;->a:LAV0;

    new-instance v1, LAV0;

    const-string v2, "INT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LAV0;->b:LAV0;

    new-instance v2, LAV0;

    const-string v3, "DOUBLE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LAV0;->c:LAV0;

    new-instance v3, LAV0;

    const-string v4, "STRING"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LAV0;->d:LAV0;

    new-instance v4, LAV0;

    const-string v5, "MAP"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LAV0;->e:LAV0;

    new-instance v5, LAV0;

    const-string v6, "LONG"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LAV0;->f:LAV0;

    filled-new-array/range {v0 .. v5}, [LAV0;

    move-result-object v0

    sput-object v0, LAV0;->g:[LAV0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LAV0;
    .locals 1

    const-class v0, LAV0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LAV0;

    return-object p0
.end method

.method public static values()[LAV0;
    .locals 1

    sget-object v0, LAV0;->g:[LAV0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LAV0;

    return-object v0
.end method
