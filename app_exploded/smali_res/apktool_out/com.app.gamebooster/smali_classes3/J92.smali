.class public final enum LJ92;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final a:Lf91;

.field public static final enum b:LJ92;

.field public static final enum c:LJ92;

.field public static final enum d:LJ92;

.field public static final enum e:LJ92;

.field public static final enum f:LJ92;

.field public static final synthetic g:[LJ92;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LJ92;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LJ92;->b:LJ92;

    new-instance v1, LJ92;

    const-string v2, "UPPERCASE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LJ92;->c:LJ92;

    new-instance v2, LJ92;

    const-string v3, "LOWERCASE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LJ92;->d:LJ92;

    new-instance v3, LJ92;

    const-string v4, "CAPITALIZE"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LJ92;->e:LJ92;

    new-instance v4, LJ92;

    const-string v5, "UNSET"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LJ92;->f:LJ92;

    filled-new-array {v0, v1, v2, v3, v4}, [LJ92;

    move-result-object v0

    sput-object v0, LJ92;->g:[LJ92;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, Lf91;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LJ92;->a:Lf91;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LJ92;
    .locals 1

    const-class v0, LJ92;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LJ92;

    return-object p0
.end method

.method public static values()[LJ92;
    .locals 1

    sget-object v0, LJ92;->g:[LJ92;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LJ92;

    return-object v0
.end method
