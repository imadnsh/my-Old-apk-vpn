.class public final enum LvN1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final a:Lwg1;

.field public static final enum b:LvN1;

.field public static final enum c:LvN1;

.field public static final enum d:LvN1;

.field public static final enum e:LvN1;

.field public static final enum f:LvN1;

.field public static final synthetic g:[LvN1;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LvN1;

    const-string v1, "BEGIN_DRAG"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvN1;->b:LvN1;

    new-instance v1, LvN1;

    const-string v2, "END_DRAG"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LvN1;->c:LvN1;

    new-instance v2, LvN1;

    const-string v3, "SCROLL"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LvN1;->d:LvN1;

    new-instance v3, LvN1;

    const-string v4, "MOMENTUM_BEGIN"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LvN1;->e:LvN1;

    new-instance v4, LvN1;

    const-string v5, "MOMENTUM_END"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LvN1;->f:LvN1;

    filled-new-array {v0, v1, v2, v3, v4}, [LvN1;

    move-result-object v0

    sput-object v0, LvN1;->g:[LvN1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, Lwg1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LvN1;->a:Lwg1;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LvN1;
    .locals 1

    const-class v0, LvN1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvN1;

    return-object p0
.end method

.method public static values()[LvN1;
    .locals 1

    sget-object v0, LvN1;->g:[LvN1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LvN1;

    return-object v0
.end method
