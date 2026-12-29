.class public final enum LoR;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LoR;

.field public static final synthetic b:[LoR;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LoR;

    const-string v1, "WARNING"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v1, LoR;

    const-string v2, "ERROR"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LoR;->a:LoR;

    new-instance v2, LoR;

    const-string v3, "HIDDEN"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    filled-new-array {v0, v1, v2}, [LoR;

    move-result-object v0

    sput-object v0, LoR;->b:[LoR;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LoR;
    .locals 1

    const-class v0, LoR;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LoR;

    return-object p0
.end method

.method public static values()[LoR;
    .locals 1

    sget-object v0, LoR;->b:[LoR;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LoR;

    return-object v0
.end method
