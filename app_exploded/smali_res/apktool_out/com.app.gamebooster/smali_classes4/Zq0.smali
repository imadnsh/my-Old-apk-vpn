.class public final enum LZq0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LZq0;

.field public static final enum b:LZq0;

.field public static final enum c:LZq0;

.field public static final enum d:LZq0;

.field public static final synthetic e:[LZq0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LZq0;

    const-string v1, "DEFAULT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LZq0;->a:LZq0;

    new-instance v1, LZq0;

    const-string v2, "RELOAD"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LZq0;->b:LZq0;

    new-instance v2, LZq0;

    const-string v3, "FORCE_CACHE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LZq0;->c:LZq0;

    new-instance v3, LZq0;

    const-string v4, "ONLY_IF_CACHED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LZq0;->d:LZq0;

    filled-new-array {v0, v1, v2, v3}, [LZq0;

    move-result-object v0

    sput-object v0, LZq0;->e:[LZq0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LZq0;
    .locals 1

    const-class v0, LZq0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LZq0;

    return-object p0
.end method

.method public static values()[LZq0;
    .locals 1

    sget-object v0, LZq0;->e:[LZq0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LZq0;

    return-object v0
.end method
