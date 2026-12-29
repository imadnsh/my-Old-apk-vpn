.class public final enum Lxv0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lxv0;

.field public static final enum b:Lxv0;

.field public static final enum c:Lxv0;

.field public static final synthetic d:[Lxv0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lxv0;

    const-string v1, "IGNORE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lxv0;->a:Lxv0;

    new-instance v1, Lxv0;

    const-string v2, "COMPLETE_CANCELLED_BEFORE_ENTERING"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lxv0;->b:Lxv0;

    new-instance v2, Lxv0;

    const-string v3, "ENTER_NATIVE_LOAD"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lxv0;->c:Lxv0;

    filled-new-array {v0, v1, v2}, [Lxv0;

    move-result-object v0

    sput-object v0, Lxv0;->d:[Lxv0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lxv0;
    .locals 1

    const-class v0, Lxv0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lxv0;

    return-object p0
.end method

.method public static values()[Lxv0;
    .locals 1

    sget-object v0, Lxv0;->d:[Lxv0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lxv0;

    return-object v0
.end method
