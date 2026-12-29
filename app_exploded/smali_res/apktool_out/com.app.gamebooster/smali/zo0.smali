.class public final enum Lzo0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lzo0;

.field public static final synthetic b:[Lzo0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lzo0;

    const-string v1, "AUTO"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lzo0;->a:Lzo0;

    new-instance v1, Lzo0;

    const-string v2, "ALWAYS"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v2, Lzo0;

    const-string v3, "NEVER"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v3, Lzo0;

    const-string v4, "EXCEPTZERO"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    filled-new-array {v0, v1, v2, v3}, [Lzo0;

    move-result-object v0

    sput-object v0, Lzo0;->b:[Lzo0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lzo0;
    .locals 1

    const-class v0, Lzo0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lzo0;

    return-object p0
.end method

.method public static values()[Lzo0;
    .locals 1

    sget-object v0, Lzo0;->b:[Lzo0;

    invoke-virtual {v0}, [Lzo0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lzo0;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    const-string v0, "exceptZero"

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_1
    const-string v0, "never"

    return-object v0

    :cond_2
    const-string v0, "always"

    return-object v0

    :cond_3
    const-string v0, "auto"

    return-object v0
.end method
