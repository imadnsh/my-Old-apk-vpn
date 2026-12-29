.class public final enum LGE;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LGE;

.field public static final enum b:LGE;

.field public static final synthetic c:[LGE;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LGE;

    const-string v1, "VIEW_APPEAR"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LGE;->a:LGE;

    new-instance v1, LGE;

    const-string v2, "VIEW_DISAPPEAR"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LGE;->b:LGE;

    filled-new-array {v0, v1}, [LGE;

    move-result-object v0

    sput-object v0, LGE;->c:[LGE;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LGE;
    .locals 1

    const-class v0, LGE;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LGE;

    return-object p0
.end method

.method public static values()[LGE;
    .locals 1

    sget-object v0, LGE;->c:[LGE;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LGE;

    return-object v0
.end method
