.class public final enum Lmx;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lmx;

.field public static final enum b:Lmx;

.field public static final enum c:Lmx;

.field public static final enum d:Lmx;

.field public static final enum e:Lmx;

.field public static final enum f:Lmx;

.field public static final synthetic g:[Lmx;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lmx;

    const-string v1, "CLASS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lmx;->a:Lmx;

    new-instance v1, Lmx;

    const-string v2, "INTERFACE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lmx;->b:Lmx;

    new-instance v2, Lmx;

    const-string v3, "ENUM_CLASS"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lmx;->c:Lmx;

    new-instance v3, Lmx;

    const-string v4, "ENUM_ENTRY"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lmx;->d:Lmx;

    new-instance v4, Lmx;

    const-string v5, "ANNOTATION_CLASS"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, Lmx;->e:Lmx;

    new-instance v5, Lmx;

    const-string v6, "OBJECT"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lmx;->f:Lmx;

    filled-new-array/range {v0 .. v5}, [Lmx;

    move-result-object v0

    sput-object v0, Lmx;->g:[Lmx;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lmx;
    .locals 1

    const-class v0, Lmx;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lmx;

    return-object p0
.end method

.method public static values()[Lmx;
    .locals 1

    sget-object v0, Lmx;->g:[Lmx;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lmx;

    return-object v0
.end method


# virtual methods
.method public final a()Z
    .locals 1

    sget-object v0, Lmx;->f:Lmx;

    if-eq p0, v0, :cond_1

    sget-object v0, Lmx;->d:Lmx;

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
