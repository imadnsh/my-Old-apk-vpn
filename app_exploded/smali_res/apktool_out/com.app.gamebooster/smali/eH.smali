.class public final enum LeH;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final synthetic a:[LeH;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LeH;

    const-string v1, "PROC_STAT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v1, LeH;

    const-string v2, "FREQUENCY"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v2, LeH;

    const-string v3, "DIRECT"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    filled-new-array {v0, v1, v2}, [LeH;

    move-result-object v0

    sput-object v0, LeH;->a:[LeH;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LeH;
    .locals 1

    const-class v0, LeH;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LeH;

    return-object p0
.end method

.method public static values()[LeH;
    .locals 1

    sget-object v0, LeH;->a:[LeH;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LeH;

    return-object v0
.end method
