.class public final enum Lgo0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lgo0;

.field public static final enum b:Lgo0;

.field public static final enum c:Lgo0;

.field public static final enum d:Lgo0;

.field public static final enum e:Lgo0;

.field public static final synthetic f:[Lgo0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lgo0;

    const-string v1, "BASE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lgo0;->a:Lgo0;

    new-instance v1, Lgo0;

    const-string v2, "ACCENT"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lgo0;->b:Lgo0;

    new-instance v2, Lgo0;

    const-string v3, "CASE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, Lgo0;->c:Lgo0;

    new-instance v3, Lgo0;

    const-string v4, "VARIANT"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lgo0;->d:Lgo0;

    new-instance v4, Lgo0;

    const-string v5, "LOCALE"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, Lgo0;->e:Lgo0;

    filled-new-array {v0, v1, v2, v3, v4}, [Lgo0;

    move-result-object v0

    sput-object v0, Lgo0;->f:[Lgo0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lgo0;
    .locals 1

    const-class v0, Lgo0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lgo0;

    return-object p0
.end method

.method public static values()[Lgo0;
    .locals 1

    sget-object v0, Lgo0;->f:[Lgo0;

    invoke-virtual {v0}, [Lgo0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lgo0;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_4

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    const-string v0, ""

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_1
    const-string v0, "variant"

    return-object v0

    :cond_2
    const-string v0, "case"

    return-object v0

    :cond_3
    const-string v0, "accent"

    return-object v0

    :cond_4
    const-string v0, "base"

    return-object v0
.end method
