.class public final enum LSm1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LSm1;

.field public static final enum b:LSm1;

.field public static final enum c:LSm1;

.field public static final enum d:LSm1;

.field public static final enum e:LSm1;

.field public static final enum f:LSm1;

.field public static final enum g:LSm1;

.field public static final synthetic h:[LSm1;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LSm1;

    const-string v1, "Invalid"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LSm1;->a:LSm1;

    new-instance v1, LSm1;

    const-string v2, "Cancelled"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LSm1;->b:LSm1;

    new-instance v2, LSm1;

    const-string v3, "InitialPending"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LSm1;->c:LSm1;

    new-instance v3, LSm1;

    const-string v4, "RecomposePending"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LSm1;->d:LSm1;

    new-instance v4, LSm1;

    const-string v5, "Recomposing"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LSm1;->e:LSm1;

    new-instance v5, LSm1;

    const-string v6, "ApplyPending"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LSm1;->f:LSm1;

    new-instance v6, LSm1;

    const-string v7, "Applied"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, LSm1;->g:LSm1;

    filled-new-array/range {v0 .. v6}, [LSm1;

    move-result-object v0

    sput-object v0, LSm1;->h:[LSm1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LSm1;
    .locals 1

    const-class v0, LSm1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LSm1;

    return-object p0
.end method

.method public static values()[LSm1;
    .locals 1

    sget-object v0, LSm1;->h:[LSm1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LSm1;

    return-object v0
.end method
