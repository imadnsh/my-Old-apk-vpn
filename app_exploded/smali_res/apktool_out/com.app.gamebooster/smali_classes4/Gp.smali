.class public final enum LGp;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final a:LW81;

.field public static final enum b:LGp;

.field public static final enum c:LGp;

.field public static final enum d:LGp;

.field public static final synthetic e:[LGp;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LGp;

    const-string v1, "SOLID"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LGp;->b:LGp;

    new-instance v1, LGp;

    const-string v2, "DASHED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LGp;->c:LGp;

    new-instance v2, LGp;

    const-string v3, "DOTTED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LGp;->d:LGp;

    filled-new-array {v0, v1, v2}, [LGp;

    move-result-object v0

    sput-object v0, LGp;->e:[LGp;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, LW81;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LGp;->a:LW81;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LGp;
    .locals 1

    const-class v0, LGp;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LGp;

    return-object p0
.end method

.method public static values()[LGp;
    .locals 1

    sget-object v0, LGp;->e:[LGp;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LGp;

    return-object v0
.end method
