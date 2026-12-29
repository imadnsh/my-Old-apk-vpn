.class public final enum LFN0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LFN0;

.field public static final enum b:LFN0;

.field public static final enum c:LFN0;

.field public static final enum d:LFN0;

.field public static final enum e:LFN0;

.field public static final synthetic f:[LFN0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LFN0;

    const-string v1, "DESTROYED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LFN0;->a:LFN0;

    new-instance v1, LFN0;

    const-string v2, "INITIALIZED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LFN0;->b:LFN0;

    new-instance v2, LFN0;

    const-string v3, "CREATED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LFN0;->c:LFN0;

    new-instance v3, LFN0;

    const-string v4, "STARTED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LFN0;->d:LFN0;

    new-instance v4, LFN0;

    const-string v5, "RESUMED"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LFN0;->e:LFN0;

    filled-new-array {v0, v1, v2, v3, v4}, [LFN0;

    move-result-object v0

    sput-object v0, LFN0;->f:[LFN0;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LFN0;
    .locals 1

    const-class v0, LFN0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LFN0;

    return-object p0
.end method

.method public static values()[LFN0;
    .locals 1

    sget-object v0, LFN0;->f:[LFN0;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LFN0;

    return-object v0
.end method


# virtual methods
.method public final a(LFN0;)Z
    .locals 0

    invoke-virtual {p0, p1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p1

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
