.class public final enum LjI;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LjI;

.field public static final enum b:LjI;

.field public static final enum c:LjI;

.field public static final synthetic d:[LjI;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LjI;

    const-string v1, "None"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LjI;->a:LjI;

    new-instance v1, LjI;

    const-string v2, "Cancelled"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LjI;->b:LjI;

    new-instance v2, LjI;

    const-string v3, "Redirected"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LjI;->c:LjI;

    new-instance v3, LjI;

    const-string v4, "RedirectCancelled"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    filled-new-array {v0, v1, v2, v3}, [LjI;

    move-result-object v0

    sput-object v0, LjI;->d:[LjI;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LjI;
    .locals 1

    const-class v0, LjI;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LjI;

    return-object p0
.end method

.method public static values()[LjI;
    .locals 1

    sget-object v0, LjI;->d:[LjI;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LjI;

    return-object v0
.end method
