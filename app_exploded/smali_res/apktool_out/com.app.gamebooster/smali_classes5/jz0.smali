.class public final enum Ljz0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Ljz0;

.field public static final enum b:Ljz0;

.field public static final enum c:Ljz0;

.field public static final enum d:Ljz0;

.field public static final synthetic e:[Ljz0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Ljz0;

    const-string v1, "LookaheadMeasurement"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ljz0;->a:Ljz0;

    new-instance v1, Ljz0;

    const-string v2, "LookaheadPlacement"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Ljz0;->b:Ljz0;

    new-instance v2, Ljz0;

    const-string v3, "Measurement"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Ljz0;->c:Ljz0;

    new-instance v3, Ljz0;

    const-string v4, "Placement"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, Ljz0;->d:Ljz0;

    filled-new-array {v0, v1, v2, v3}, [Ljz0;

    move-result-object v0

    sput-object v0, Ljz0;->e:[Ljz0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ljz0;
    .locals 1

    const-class v0, Ljz0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ljz0;

    return-object p0
.end method

.method public static values()[Ljz0;
    .locals 1

    sget-object v0, Ljz0;->e:[Ljz0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljz0;

    return-object v0
.end method
