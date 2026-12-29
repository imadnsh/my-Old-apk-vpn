.class public final enum LFM1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LFM1;

.field public static final enum b:LFM1;

.field public static final enum c:LFM1;

.field public static final synthetic d:[LFM1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFM1;

    const-string v1, "INITIALIZED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LFM1;->a:LFM1;

    new-instance v1, LFM1;

    const-string v2, "START_DISPATCHED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LFM1;->b:LFM1;

    new-instance v2, LFM1;

    const-string v3, "END_DISPATCHED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LFM1;->c:LFM1;

    filled-new-array {v0, v1, v2}, [LFM1;

    move-result-object v0

    sput-object v0, LFM1;->d:[LFM1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LFM1;
    .locals 1

    const-class v0, LFM1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LFM1;

    return-object p0
.end method

.method public static values()[LFM1;
    .locals 1

    sget-object v0, LFM1;->d:[LFM1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LFM1;

    return-object v0
.end method
