.class public final enum LW60;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LW60;

.field public static final enum c:LW60;

.field public static final enum d:LW60;

.field public static final synthetic e:[LW60;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LW60;

    const/4 v1, 0x0

    const-string v2, ".json"

    const-string v3, "JSON"

    invoke-direct {v0, v3, v1, v2}, LW60;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LW60;->b:LW60;

    new-instance v1, LW60;

    const/4 v2, 0x1

    const-string v3, ".zip"

    const-string v4, "ZIP"

    invoke-direct {v1, v4, v2, v3}, LW60;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LW60;->c:LW60;

    new-instance v2, LW60;

    const/4 v3, 0x2

    const-string v4, ".gz"

    const-string v5, "GZIP"

    invoke-direct {v2, v5, v3, v4}, LW60;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LW60;->d:LW60;

    filled-new-array {v0, v1, v2}, [LW60;

    move-result-object v0

    sput-object v0, LW60;->e:[LW60;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LW60;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LW60;
    .locals 1

    const-class v0, LW60;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LW60;

    return-object p0
.end method

.method public static values()[LW60;
    .locals 1

    sget-object v0, LW60;->e:[LW60;

    invoke-virtual {v0}, [LW60;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LW60;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LW60;->a:Ljava/lang/String;

    return-object v0
.end method
