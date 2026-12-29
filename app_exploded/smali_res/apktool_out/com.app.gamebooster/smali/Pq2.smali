.class public final enum LPq2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LPq2;

.field public static final enum c:LPq2;

.field public static final enum d:LPq2;

.field public static final enum e:LPq2;

.field public static final enum f:LPq2;

.field public static final enum g:LPq2;

.field public static final synthetic h:[LPq2;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LPq2;

    const/4 v1, 0x0

    const-string v2, "started"

    const-string v3, "STARTED"

    invoke-direct {v0, v3, v1, v2}, LPq2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LPq2;->b:LPq2;

    new-instance v1, LPq2;

    const/4 v2, 0x1

    const-string v3, "cancelled"

    const-string v4, "CANCELLED"

    invoke-direct {v1, v4, v2, v3}, LPq2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LPq2;->c:LPq2;

    new-instance v2, LPq2;

    const/4 v3, 0x2

    const-string v4, "disconnected"

    const-string v5, "DISCONNECTED"

    invoke-direct {v2, v5, v3, v4}, LPq2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LPq2;->d:LPq2;

    new-instance v3, LPq2;

    const/4 v4, 0x3

    const-string v5, "connected"

    const-string v6, "CONNECTED"

    invoke-direct {v3, v6, v4, v5}, LPq2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LPq2;->e:LPq2;

    new-instance v4, LPq2;

    const/4 v5, 0x4

    const-string v6, "connecting"

    const-string v7, "CONNECTING"

    invoke-direct {v4, v7, v5, v6}, LPq2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v4, LPq2;->f:LPq2;

    new-instance v5, LPq2;

    const/4 v6, 0x5

    const-string v7, "disconnecting"

    const-string v8, "DISCONNECTING"

    invoke-direct {v5, v8, v6, v7}, LPq2;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, LPq2;->g:LPq2;

    filled-new-array/range {v0 .. v5}, [LPq2;

    move-result-object v0

    sput-object v0, LPq2;->h:[LPq2;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LPq2;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LPq2;
    .locals 1

    const-class v0, LPq2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LPq2;

    return-object p0
.end method

.method public static values()[LPq2;
    .locals 1

    sget-object v0, LPq2;->h:[LPq2;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LPq2;

    return-object v0
.end method
