.class public final enum LYx1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final b:Lwg1;

.field public static final enum c:LYx1;

.field public static final enum d:LYx1;

.field public static final enum e:LYx1;

.field public static final enum f:LYx1;

.field public static final synthetic g:[LYx1;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LYx1;

    const/4 v1, 0x0

    const-string v2, "closest-side"

    const-string v3, "CLOSEST_SIDE"

    invoke-direct {v0, v3, v1, v2}, LYx1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LYx1;->c:LYx1;

    new-instance v1, LYx1;

    const/4 v2, 0x1

    const-string v3, "farthest-side"

    const-string v4, "FARTHEST_SIDE"

    invoke-direct {v1, v4, v2, v3}, LYx1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LYx1;->d:LYx1;

    new-instance v2, LYx1;

    const/4 v3, 0x2

    const-string v4, "closest-corner"

    const-string v5, "CLOSEST_CORNER"

    invoke-direct {v2, v5, v3, v4}, LYx1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LYx1;->e:LYx1;

    new-instance v3, LYx1;

    const/4 v4, 0x3

    const-string v5, "farthest-corner"

    const-string v6, "FARTHEST_CORNER"

    invoke-direct {v3, v6, v4, v5}, LYx1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LYx1;->f:LYx1;

    filled-new-array {v0, v1, v2, v3}, [LYx1;

    move-result-object v0

    sput-object v0, LYx1;->g:[LYx1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, Lwg1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LYx1;->b:Lwg1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LYx1;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LYx1;
    .locals 1

    const-class v0, LYx1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LYx1;

    return-object p0
.end method

.method public static values()[LYx1;
    .locals 1

    sget-object v0, LYx1;->g:[LYx1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LYx1;

    return-object v0
.end method
