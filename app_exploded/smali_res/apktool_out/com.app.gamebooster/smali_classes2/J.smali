.class public final enum LJ;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LJ;

.field public static final enum b:LJ;

.field public static final enum c:LJ;

.field public static final synthetic d:[LJ;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LJ;

    const-string v1, "PROPERTY"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LJ;->a:LJ;

    new-instance v1, LJ;

    const-string v2, "BACKING_FIELD"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LJ;->b:LJ;

    new-instance v2, LJ;

    const-string v3, "DELEGATE_FIELD"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LJ;->c:LJ;

    filled-new-array {v0, v1, v2}, [LJ;

    move-result-object v0

    sput-object v0, LJ;->d:[LJ;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LJ;
    .locals 1

    const-class v0, LJ;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LJ;

    return-object p0
.end method

.method public static values()[LJ;
    .locals 1

    sget-object v0, LJ;->d:[LJ;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LJ;

    return-object v0
.end method
