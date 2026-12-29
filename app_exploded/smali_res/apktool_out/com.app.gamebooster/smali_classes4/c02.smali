.class public final enum Lc02;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lc02;

.field public static final enum b:Lc02;

.field public static final enum c:Lc02;

.field public static final synthetic d:[Lc02;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lc02;

    const-string v1, "BEGINNING"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lc02;->a:Lc02;

    new-instance v1, Lc02;

    const-string v2, "MIDDLE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lc02;->b:Lc02;

    new-instance v2, Lc02;

    const-string v3, "AFTER_DOT"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lc02;->c:Lc02;

    filled-new-array {v0, v1, v2}, [Lc02;

    move-result-object v0

    sput-object v0, Lc02;->d:[Lc02;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lc02;
    .locals 1

    const-class v0, Lc02;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lc02;

    return-object p0
.end method

.method public static values()[Lc02;
    .locals 1

    sget-object v0, Lc02;->d:[Lc02;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc02;

    return-object v0
.end method
