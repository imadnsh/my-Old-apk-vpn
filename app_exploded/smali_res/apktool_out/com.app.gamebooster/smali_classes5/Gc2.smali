.class public final enum LGc2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final b:Lwg1;

.field public static final enum c:LGc2;

.field public static final enum d:LGc2;

.field public static final enum e:LGc2;

.field public static final enum f:LGc2;

.field public static final synthetic g:[LGc2;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LGc2;

    const/4 v1, 0x0

    const-string v2, "topTouchStart"

    const-string v3, "START"

    invoke-direct {v0, v3, v1, v2}, LGc2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LGc2;->c:LGc2;

    new-instance v1, LGc2;

    const/4 v2, 0x1

    const-string v3, "topTouchEnd"

    const-string v4, "END"

    invoke-direct {v1, v4, v2, v3}, LGc2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LGc2;->d:LGc2;

    new-instance v2, LGc2;

    const/4 v3, 0x2

    const-string v4, "topTouchMove"

    const-string v5, "MOVE"

    invoke-direct {v2, v5, v3, v4}, LGc2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LGc2;->e:LGc2;

    new-instance v3, LGc2;

    const/4 v4, 0x3

    const-string v5, "topTouchCancel"

    const-string v6, "CANCEL"

    invoke-direct {v3, v6, v4, v5}, LGc2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LGc2;->f:LGc2;

    filled-new-array {v0, v1, v2, v3}, [LGc2;

    move-result-object v0

    sput-object v0, LGc2;->g:[LGc2;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, Lwg1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LGc2;->b:Lwg1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LGc2;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LGc2;
    .locals 1

    const-class v0, LGc2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LGc2;

    return-object p0
.end method

.method public static values()[LGc2;
    .locals 1

    sget-object v0, LGc2;->g:[LGc2;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LGc2;

    return-object v0
.end method
