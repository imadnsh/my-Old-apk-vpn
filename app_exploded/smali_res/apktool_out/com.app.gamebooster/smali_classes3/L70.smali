.class public final enum LL70;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final b:Ljava/util/HashMap;

.field public static final synthetic c:[LL70;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, LL70;

    const-string v1, "unknown"

    const-string v2, "UNKNOWN"

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3, v1}, LL70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v1, LL70;

    const/4 v2, 0x1

    const-string v4, "duplicate"

    const-string v5, "DUPLICATE"

    invoke-direct {v1, v5, v2, v4}, LL70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v2, LL70;

    const/4 v4, 0x2

    const-string v5, "wrap"

    const-string v6, "WRAP"

    invoke-direct {v2, v6, v4, v5}, LL70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v4, LL70;

    const/4 v5, 0x3

    const-string v6, "none"

    const-string v7, "NONE"

    invoke-direct {v4, v7, v5, v6}, LL70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    filled-new-array {v0, v1, v2, v4}, [LL70;

    move-result-object v0

    sput-object v0, LL70;->c:[LL70;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LL70;->b:Ljava/util/HashMap;

    invoke-static {}, LL70;->values()[LL70;

    move-result-object v0

    array-length v1, v0

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v2, v0, v3

    sget-object v4, LL70;->b:Ljava/util/HashMap;

    iget-object v5, v2, LL70;->a:Ljava/lang/String;

    invoke-virtual {v4, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LL70;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LL70;
    .locals 1

    const-class v0, LL70;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LL70;

    return-object p0
.end method

.method public static values()[LL70;
    .locals 1

    sget-object v0, LL70;->c:[LL70;

    invoke-virtual {v0}, [LL70;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LL70;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LL70;->a:Ljava/lang/String;

    return-object v0
.end method
