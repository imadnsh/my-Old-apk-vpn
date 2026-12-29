.class public final enum LxR0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LxR0;

.field public static final enum b:LxR0;

.field public static final enum c:LxR0;

.field public static final synthetic d:[LxR0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LxR0;

    const-string v1, "NOT_COMPUTED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LxR0;->a:LxR0;

    new-instance v1, LxR0;

    const-string v2, "COMPUTING"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LxR0;->b:LxR0;

    new-instance v2, LxR0;

    const-string v3, "RECURSION_WAS_DETECTED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LxR0;->c:LxR0;

    filled-new-array {v0, v1, v2}, [LxR0;

    move-result-object v0

    sput-object v0, LxR0;->d:[LxR0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LxR0;
    .locals 1

    const-class v0, LxR0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LxR0;

    return-object p0
.end method

.method public static values()[LxR0;
    .locals 1

    sget-object v0, LxR0;->d:[LxR0;

    invoke-virtual {v0}, [LxR0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LxR0;

    return-object v0
.end method
