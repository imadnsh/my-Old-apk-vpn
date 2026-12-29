.class public final enum Lyh1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final a:Lxh1;

.field public static final enum b:Lyh1;

.field public static final enum c:Lyh1;

.field public static final enum d:Lyh1;

.field public static final synthetic e:[Lyh1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lyh1;

    const-string v1, "SOLID"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lyh1;->b:Lyh1;

    new-instance v1, Lyh1;

    const-string v2, "DASHED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lyh1;->c:Lyh1;

    new-instance v2, Lyh1;

    const-string v3, "DOTTED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lyh1;->d:Lyh1;

    filled-new-array {v0, v1, v2}, [Lyh1;

    move-result-object v0

    sput-object v0, Lyh1;->e:[Lyh1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, Lxh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lyh1;->a:Lxh1;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lyh1;
    .locals 1

    const-class v0, Lyh1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lyh1;

    return-object p0
.end method

.method public static values()[Lyh1;
    .locals 1

    sget-object v0, Lyh1;->e:[Lyh1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lyh1;

    return-object v0
.end method
