.class public final enum LQG;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LQG;

.field public static final enum b:LQG;

.field public static final enum c:LQG;

.field public static final enum d:LQG;

.field public static final enum e:LQG;

.field public static final synthetic f:[LQG;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LQG;

    const-string v1, "CPU_ACQUIRED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQG;->a:LQG;

    new-instance v1, LQG;

    const-string v2, "BLOCKING"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LQG;->b:LQG;

    new-instance v2, LQG;

    const-string v3, "PARKING"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LQG;->c:LQG;

    new-instance v3, LQG;

    const-string v4, "DORMANT"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LQG;->d:LQG;

    new-instance v4, LQG;

    const-string v5, "TERMINATED"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LQG;->e:LQG;

    filled-new-array {v0, v1, v2, v3, v4}, [LQG;

    move-result-object v0

    sput-object v0, LQG;->f:[LQG;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LQG;
    .locals 1

    const-class v0, LQG;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LQG;

    return-object p0
.end method

.method public static values()[LQG;
    .locals 1

    sget-object v0, LQG;->f:[LQG;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LQG;

    return-object v0
.end method
