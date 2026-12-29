.class public final enum Lq81;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lq81;

.field public static final enum b:Lq81;

.field public static final enum c:Lq81;

.field public static final enum d:Lq81;

.field public static final enum e:Lq81;

.field public static final synthetic f:[Lq81;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lq81;

    const-string v1, "LOST"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lq81;->a:Lq81;

    new-instance v1, Lq81;

    const-string v2, "DISTANT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lq81;->b:Lq81;

    new-instance v2, Lq81;

    const-string v3, "FAR"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lq81;->c:Lq81;

    new-instance v3, Lq81;

    const-string v4, "GOOD"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lq81;->d:Lq81;

    new-instance v4, Lq81;

    const-string v5, "EXCELLENT"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, Lq81;->e:Lq81;

    filled-new-array {v0, v1, v2, v3, v4}, [Lq81;

    move-result-object v0

    sput-object v0, Lq81;->f:[Lq81;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lq81;
    .locals 1

    const-class v0, Lq81;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lq81;

    return-object p0
.end method

.method public static values()[Lq81;
    .locals 1

    sget-object v0, Lq81;->f:[Lq81;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lq81;

    return-object v0
.end method
