.class public final enum Lbw2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lbw2;

.field public static final enum b:Lbw2;

.field public static final enum c:Lbw2;

.field public static final synthetic d:[Lbw2;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lbw2;

    const-string v1, "UNDEFINED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lbw2;->a:Lbw2;

    new-instance v1, Lbw2;

    const-string v2, "EXACTLY"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lbw2;->b:Lbw2;

    new-instance v2, Lbw2;

    const-string v3, "AT_MOST"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lbw2;->c:Lbw2;

    filled-new-array {v0, v1, v2}, [Lbw2;

    move-result-object v0

    sput-object v0, Lbw2;->d:[Lbw2;

    return-void
.end method

.method public static a(I)Lbw2;
    .locals 2

    if-eqz p0, :cond_2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x2

    if-ne p0, v0, :cond_0

    sget-object p0, Lbw2;->c:Lbw2;

    return-object p0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unknown enum value: "

    invoke-static {p0, v1}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    sget-object p0, Lbw2;->b:Lbw2;

    return-object p0

    :cond_2
    sget-object p0, Lbw2;->a:Lbw2;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lbw2;
    .locals 1

    const-class v0, Lbw2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lbw2;

    return-object p0
.end method

.method public static values()[Lbw2;
    .locals 1

    sget-object v0, Lbw2;->d:[Lbw2;

    invoke-virtual {v0}, [Lbw2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lbw2;

    return-object v0
.end method
