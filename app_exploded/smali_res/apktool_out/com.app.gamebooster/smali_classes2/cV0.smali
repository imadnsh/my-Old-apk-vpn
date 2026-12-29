.class public final enum LcV0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LcV0;

.field public static final enum b:LcV0;

.field public static final enum c:LcV0;

.field public static final enum d:LcV0;

.field public static final enum e:LcV0;

.field public static final synthetic f:[LcV0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LcV0;

    const-string v1, "LevelDebug"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LcV0;->a:LcV0;

    new-instance v1, LcV0;

    const-string v2, "LevelInfo"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LcV0;->b:LcV0;

    new-instance v2, LcV0;

    const-string v3, "LevelWarning"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LcV0;->c:LcV0;

    new-instance v3, LcV0;

    const-string v4, "LevelError"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LcV0;->d:LcV0;

    new-instance v4, LcV0;

    const-string v5, "LevelNone"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LcV0;->e:LcV0;

    filled-new-array {v0, v1, v2, v3, v4}, [LcV0;

    move-result-object v0

    sput-object v0, LcV0;->f:[LcV0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LcV0;
    .locals 1

    const-class v0, LcV0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LcV0;

    return-object p0
.end method

.method public static values()[LcV0;
    .locals 1

    sget-object v0, LcV0;->f:[LcV0;

    invoke-virtual {v0}, [LcV0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LcV0;

    return-object v0
.end method
