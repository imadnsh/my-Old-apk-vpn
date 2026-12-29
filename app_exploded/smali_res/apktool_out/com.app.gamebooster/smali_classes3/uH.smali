.class public final enum LuH;
.super Ljava/lang/Enum;


# static fields
.field public static final enum b:LuH;

.field public static final enum c:LuH;

.field public static final enum d:LuH;

.field public static final enum e:LuH;

.field public static final enum f:LuH;

.field public static final synthetic g:[LuH;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, LuH;

    const/4 v1, 0x0

    const-string v2, "definedByJavaScript"

    const-string v3, "DEFINED_BY_JAVASCRIPT"

    invoke-direct {v0, v3, v1, v2}, LuH;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LuH;->b:LuH;

    new-instance v1, LuH;

    const/4 v2, 0x1

    const-string v3, "htmlDisplay"

    const-string v4, "HTML_DISPLAY"

    invoke-direct {v1, v4, v2, v3}, LuH;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LuH;->c:LuH;

    new-instance v2, LuH;

    const/4 v3, 0x2

    const-string v4, "nativeDisplay"

    const-string v5, "NATIVE_DISPLAY"

    invoke-direct {v2, v5, v3, v4}, LuH;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LuH;->d:LuH;

    new-instance v3, LuH;

    const/4 v4, 0x3

    const-string v5, "video"

    const-string v6, "VIDEO"

    invoke-direct {v3, v6, v4, v5}, LuH;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LuH;->e:LuH;

    new-instance v4, LuH;

    const/4 v5, 0x4

    const-string v6, "audio"

    const-string v7, "AUDIO"

    invoke-direct {v4, v7, v5, v6}, LuH;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v4, LuH;->f:LuH;

    filled-new-array {v0, v1, v2, v3, v4}, [LuH;

    move-result-object v0

    sput-object v0, LuH;->g:[LuH;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LuH;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LuH;
    .locals 1

    const-class v0, LuH;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LuH;

    return-object p0
.end method

.method public static values()[LuH;
    .locals 1

    sget-object v0, LuH;->g:[LuH;

    invoke-virtual {v0}, [LuH;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LuH;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LuH;->a:Ljava/lang/String;

    return-object v0
.end method
