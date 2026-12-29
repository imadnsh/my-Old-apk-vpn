.class public final enum LvD;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LvD;

.field public static final enum b:LvD;

.field public static final enum c:LvD;

.field public static final enum d:LvD;

.field public static final enum e:LvD;

.field public static final synthetic f:[LvD;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LvD;

    const-string v1, "LOST"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvD;->a:LvD;

    new-instance v1, LvD;

    const-string v2, "BAD"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LvD;->b:LvD;

    new-instance v2, LvD;

    const-string v3, "OK"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LvD;->c:LvD;

    new-instance v3, LvD;

    const-string v4, "GOOD"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LvD;->d:LvD;

    new-instance v4, LvD;

    const-string v5, "EXCELLENT"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LvD;->e:LvD;

    filled-new-array {v0, v1, v2, v3, v4}, [LvD;

    move-result-object v0

    sput-object v0, LvD;->f:[LvD;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LvD;
    .locals 1

    const-class v0, LvD;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvD;

    return-object p0
.end method

.method public static values()[LvD;
    .locals 1

    sget-object v0, LvD;->f:[LvD;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LvD;

    return-object v0
.end method
