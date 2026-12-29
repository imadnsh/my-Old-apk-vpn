.class public final enum LiH1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LiH1;

.field public static final enum c:LiH1;

.field public static final enum d:LiH1;

.field public static final synthetic e:[LiH1;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LiH1;

    const/4 v1, 0x0

    const-string v2, "ignore"

    const-string v3, "IGNORE"

    invoke-direct {v0, v3, v1, v2}, LiH1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LiH1;->b:LiH1;

    new-instance v1, LiH1;

    const/4 v2, 0x1

    const-string v3, "warn"

    const-string v4, "WARN"

    invoke-direct {v1, v4, v2, v3}, LiH1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LiH1;->c:LiH1;

    new-instance v2, LiH1;

    const/4 v3, 0x2

    const-string v4, "strict"

    const-string v5, "STRICT"

    invoke-direct {v2, v5, v3, v4}, LiH1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LiH1;->d:LiH1;

    filled-new-array {v0, v1, v2}, [LiH1;

    move-result-object v0

    sput-object v0, LiH1;->e:[LiH1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LiH1;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LiH1;
    .locals 1

    const-class v0, LiH1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LiH1;

    return-object p0
.end method

.method public static values()[LiH1;
    .locals 1

    sget-object v0, LiH1;->e:[LiH1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LiH1;

    return-object v0
.end method
