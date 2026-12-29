.class public final enum LG5;
.super Ljava/lang/Enum;


# static fields
.field public static final enum b:LG5;

.field public static final enum c:LG5;

.field public static final synthetic d:[LG5;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LG5;

    const/4 v1, 0x0

    const-string v2, "html"

    const-string v3, "HTML"

    invoke-direct {v0, v3, v1, v2}, LG5;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LG5;->b:LG5;

    new-instance v1, LG5;

    const/4 v2, 0x1

    const-string v3, "native"

    const-string v4, "NATIVE"

    invoke-direct {v1, v4, v2, v3}, LG5;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v2, LG5;

    const/4 v3, 0x2

    const-string v4, "javascript"

    const-string v5, "JAVASCRIPT"

    invoke-direct {v2, v5, v3, v4}, LG5;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LG5;->c:LG5;

    filled-new-array {v0, v1, v2}, [LG5;

    move-result-object v0

    sput-object v0, LG5;->d:[LG5;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LG5;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LG5;
    .locals 1

    const-class v0, LG5;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LG5;

    return-object p0
.end method

.method public static values()[LG5;
    .locals 1

    sget-object v0, LG5;->d:[LG5;

    invoke-virtual {v0}, [LG5;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LG5;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LG5;->a:Ljava/lang/String;

    return-object v0
.end method
