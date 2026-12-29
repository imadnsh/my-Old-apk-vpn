.class public final enum LZv2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LZv2;

.field public static final enum b:LZv2;

.field public static final enum c:LZv2;

.field public static final synthetic d:[LZv2;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LZv2;

    const-string v1, "INHERIT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LZv2;->a:LZv2;

    new-instance v1, LZv2;

    const-string v2, "LTR"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LZv2;->b:LZv2;

    new-instance v2, LZv2;

    const-string v3, "RTL"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LZv2;->c:LZv2;

    filled-new-array {v0, v1, v2}, [LZv2;

    move-result-object v0

    sput-object v0, LZv2;->d:[LZv2;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LZv2;
    .locals 1

    const-class v0, LZv2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LZv2;

    return-object p0
.end method

.method public static values()[LZv2;
    .locals 1

    sget-object v0, LZv2;->d:[LZv2;

    invoke-virtual {v0}, [LZv2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LZv2;

    return-object v0
.end method
