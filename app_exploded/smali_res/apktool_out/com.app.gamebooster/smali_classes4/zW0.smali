.class public final enum LzW0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LzW0;

.field public static final enum b:LzW0;

.field public static final enum c:LzW0;

.field public static final enum d:LzW0;

.field public static final synthetic e:[LzW0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LzW0;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LzW0;->a:LzW0;

    new-instance v1, LzW0;

    const-string v2, "START"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LzW0;->b:LzW0;

    new-instance v2, LzW0;

    const-string v3, "END"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LzW0;->c:LzW0;

    new-instance v3, LzW0;

    const-string v4, "BOTH"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LzW0;->d:LzW0;

    filled-new-array {v0, v1, v2, v3}, [LzW0;

    move-result-object v0

    sput-object v0, LzW0;->e:[LzW0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LzW0;
    .locals 1

    const-class v0, LzW0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LzW0;

    return-object p0
.end method

.method public static values()[LzW0;
    .locals 1

    sget-object v0, LzW0;->e:[LzW0;

    invoke-virtual {v0}, [LzW0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LzW0;

    return-object v0
.end method
