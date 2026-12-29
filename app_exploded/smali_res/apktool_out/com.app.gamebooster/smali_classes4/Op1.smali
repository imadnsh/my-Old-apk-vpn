.class public final enum LOp1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final a:Lxh1;

.field public static final enum b:LOp1;

.field public static final enum c:LOp1;

.field public static final enum d:LOp1;

.field public static final enum e:LOp1;

.field public static final synthetic f:[LOp1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LOp1;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LOp1;->b:LOp1;

    new-instance v1, LOp1;

    const-string v2, "BOX_NONE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LOp1;->c:LOp1;

    new-instance v2, LOp1;

    const-string v3, "BOX_ONLY"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LOp1;->d:LOp1;

    new-instance v3, LOp1;

    const-string v4, "AUTO"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LOp1;->e:LOp1;

    filled-new-array {v0, v1, v2, v3}, [LOp1;

    move-result-object v0

    sput-object v0, LOp1;->f:[LOp1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, Lxh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LOp1;->a:Lxh1;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LOp1;
    .locals 1

    const-class v0, LOp1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LOp1;

    return-object p0
.end method

.method public static values()[LOp1;
    .locals 1

    sget-object v0, LOp1;->f:[LOp1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LOp1;

    return-object v0
.end method
