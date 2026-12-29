.class public final enum LNi;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LNi;

.field public static final enum b:LNi;

.field public static final synthetic c:[LNi;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LNi;

    const-string v1, "AUTOMATIC"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LNi;->a:LNi;

    new-instance v1, LNi;

    const-string v2, "ENABLED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LNi;->b:LNi;

    new-instance v2, LNi;

    const-string v3, "DISABLED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    filled-new-array {v0, v1, v2}, [LNi;

    move-result-object v0

    sput-object v0, LNi;->c:[LNi;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LNi;
    .locals 1

    const-class v0, LNi;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LNi;

    return-object p0
.end method

.method public static values()[LNi;
    .locals 1

    sget-object v0, LNi;->c:[LNi;

    invoke-virtual {v0}, [LNi;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LNi;

    return-object v0
.end method
