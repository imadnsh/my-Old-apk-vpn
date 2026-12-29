.class public final enum Lnq;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lnq;

.field public static final enum b:Lnq;

.field public static final enum c:Lnq;

.field public static final enum d:Lnq;

.field public static final synthetic e:[Lnq;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lnq;

    const-string v1, "Init"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lnq;->a:Lnq;

    new-instance v1, Lnq;

    const-string v2, "Creating"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lnq;->b:Lnq;

    new-instance v2, Lnq;

    const-string v3, "Success"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lnq;->c:Lnq;

    new-instance v3, Lnq;

    const-string v4, "Failure"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lnq;->d:Lnq;

    filled-new-array {v0, v1, v2, v3}, [Lnq;

    move-result-object v0

    sput-object v0, Lnq;->e:[Lnq;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnq;
    .locals 1

    const-class v0, Lnq;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lnq;

    return-object p0
.end method

.method public static values()[Lnq;
    .locals 1

    sget-object v0, Lnq;->e:[Lnq;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lnq;

    return-object v0
.end method
