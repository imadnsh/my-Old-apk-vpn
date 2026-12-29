.class public final enum LbH0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LbH0;

.field public static final enum b:LbH0;

.field public static final synthetic c:[LbH0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LbH0;

    const-string v1, "Singleton"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LbH0;->a:LbH0;

    new-instance v1, LbH0;

    const-string v2, "Factory"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LbH0;->b:LbH0;

    new-instance v2, LbH0;

    const-string v3, "Scoped"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    filled-new-array {v0, v1, v2}, [LbH0;

    move-result-object v0

    sput-object v0, LbH0;->c:[LbH0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LbH0;
    .locals 1

    const-class v0, LbH0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LbH0;

    return-object p0
.end method

.method public static values()[LbH0;
    .locals 1

    sget-object v0, LbH0;->c:[LbH0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LbH0;

    return-object v0
.end method
