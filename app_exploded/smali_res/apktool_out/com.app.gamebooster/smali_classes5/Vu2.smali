.class public final enum LVu2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LVu2;

.field public static final enum b:LVu2;

.field public static final enum c:LVu2;

.field public static final enum d:LVu2;

.field public static final enum e:LVu2;

.field public static final enum f:LVu2;

.field public static final synthetic g:[LVu2;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, LVu2;

    const-string v1, "ENQUEUED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LVu2;->a:LVu2;

    new-instance v1, LVu2;

    const-string v2, "RUNNING"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LVu2;->b:LVu2;

    new-instance v2, LVu2;

    const-string v3, "SUCCEEDED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LVu2;->c:LVu2;

    new-instance v3, LVu2;

    const-string v4, "FAILED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LVu2;->d:LVu2;

    new-instance v4, LVu2;

    const-string v5, "BLOCKED"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LVu2;->e:LVu2;

    new-instance v5, LVu2;

    const-string v6, "CANCELLED"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LVu2;->f:LVu2;

    filled-new-array/range {v0 .. v5}, [LVu2;

    move-result-object v0

    sput-object v0, LVu2;->g:[LVu2;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LVu2;
    .locals 1

    const-class v0, LVu2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LVu2;

    return-object p0
.end method

.method public static values()[LVu2;
    .locals 1

    sget-object v0, LVu2;->g:[LVu2;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LVu2;

    return-object v0
.end method


# virtual methods
.method public final a()Z
    .locals 1

    sget-object v0, LVu2;->c:LVu2;

    if-eq p0, v0, :cond_1

    sget-object v0, LVu2;->d:LVu2;

    if-eq p0, v0, :cond_1

    sget-object v0, LVu2;->f:LVu2;

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method
