.class public final enum LlN0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LlN0;

.field public static final enum b:LlN0;

.field public static final enum c:LlN0;

.field public static final enum d:LlN0;

.field public static final enum e:LlN0;

.field public static final synthetic f:[LlN0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LlN0;

    const-string v1, "DEBUG"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LlN0;->a:LlN0;

    new-instance v1, LlN0;

    const-string v2, "INFO"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LlN0;->b:LlN0;

    new-instance v2, LlN0;

    const-string v3, "WARNING"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LlN0;->c:LlN0;

    new-instance v3, LlN0;

    const-string v4, "ERROR"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LlN0;->d:LlN0;

    new-instance v4, LlN0;

    const-string v5, "NONE"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LlN0;->e:LlN0;

    filled-new-array {v0, v1, v2, v3, v4}, [LlN0;

    move-result-object v0

    sput-object v0, LlN0;->f:[LlN0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LlN0;
    .locals 1

    const-class v0, LlN0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LlN0;

    return-object p0
.end method

.method public static values()[LlN0;
    .locals 1

    sget-object v0, LlN0;->f:[LlN0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LlN0;

    return-object v0
.end method
