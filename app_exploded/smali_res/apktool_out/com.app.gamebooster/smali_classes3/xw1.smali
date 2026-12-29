.class public final enum Lxw1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lxw1;

.field public static final enum b:Lxw1;

.field public static final synthetic c:[Lxw1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lxw1;

    const-string v1, "DEFAULT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v1, Lxw1;

    const-string v2, "IMAGE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lxw1;->a:Lxw1;

    new-instance v2, Lxw1;

    const-string v3, "VIDEO"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lxw1;->b:Lxw1;

    filled-new-array {v0, v1, v2}, [Lxw1;

    move-result-object v0

    sput-object v0, Lxw1;->c:[Lxw1;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lxw1;
    .locals 1

    const-class v0, Lxw1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lxw1;

    return-object p0
.end method

.method public static values()[Lxw1;
    .locals 1

    sget-object v0, Lxw1;->c:[Lxw1;

    invoke-virtual {v0}, [Lxw1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lxw1;

    return-object v0
.end method
