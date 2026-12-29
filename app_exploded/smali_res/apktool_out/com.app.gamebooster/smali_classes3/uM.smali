.class public final enum LuM;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LuM;

.field public static final enum b:LuM;

.field public static final c:LuM;

.field public static final synthetic d:[LuM;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LuM;

    const-string v1, "PREFER_ARGB_8888"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LuM;->a:LuM;

    new-instance v1, LuM;

    const-string v2, "PREFER_RGB_565"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LuM;->b:LuM;

    filled-new-array {v0, v1}, [LuM;

    move-result-object v1

    sput-object v1, LuM;->d:[LuM;

    sput-object v0, LuM;->c:LuM;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LuM;
    .locals 1

    const-class v0, LuM;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LuM;

    return-object p0
.end method

.method public static values()[LuM;
    .locals 1

    sget-object v0, LuM;->d:[LuM;

    invoke-virtual {v0}, [LuM;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LuM;

    return-object v0
.end method
