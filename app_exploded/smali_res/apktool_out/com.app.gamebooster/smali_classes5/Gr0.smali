.class public final enum LGr0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LGr0;

.field public static final enum b:LGr0;

.field public static final enum c:LGr0;

.field public static final synthetic d:[LGr0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LGr0;

    const-string v1, "SMALL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LGr0;->a:LGr0;

    new-instance v1, LGr0;

    const-string v2, "DEFAULT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LGr0;->b:LGr0;

    new-instance v2, LGr0;

    const-string v3, "DYNAMIC"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LGr0;->c:LGr0;

    filled-new-array {v0, v1, v2}, [LGr0;

    move-result-object v0

    sput-object v0, LGr0;->d:[LGr0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LGr0;
    .locals 1

    const-class v0, LGr0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LGr0;

    return-object p0
.end method

.method public static values()[LGr0;
    .locals 1

    sget-object v0, LGr0;->d:[LGr0;

    invoke-virtual {v0}, [LGr0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LGr0;

    return-object v0
.end method
