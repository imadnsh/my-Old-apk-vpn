.class public final enum LO70;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LO70;

.field public static final c:Ljava/util/HashMap;

.field public static final synthetic d:[LO70;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, LO70;

    const-string v1, "over"

    const-string v2, "OVER"

    const/4 v6, 0x0

    invoke-direct {v0, v2, v6, v1}, LO70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v1, LO70;

    const/4 v2, 0x1

    const-string v3, "in"

    const-string v4, "IN"

    invoke-direct {v1, v4, v2, v3}, LO70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v2, LO70;

    const/4 v3, 0x2

    const-string v4, "out"

    const-string v5, "OUT"

    invoke-direct {v2, v5, v3, v4}, LO70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v3, LO70;

    const/4 v4, 0x3

    const-string v5, "atop"

    const-string v7, "ATOP"

    invoke-direct {v3, v7, v4, v5}, LO70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v4, LO70;

    const/4 v5, 0x4

    const-string v7, "xor"

    const-string v8, "XOR"

    invoke-direct {v4, v8, v5, v7}, LO70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v5, LO70;

    const/4 v7, 0x5

    const-string v8, "arithmetic"

    const-string v9, "ARITHMETIC"

    invoke-direct {v5, v9, v7, v8}, LO70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, LO70;->b:LO70;

    filled-new-array/range {v0 .. v5}, [LO70;

    move-result-object v0

    sput-object v0, LO70;->d:[LO70;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LO70;->c:Ljava/util/HashMap;

    invoke-static {}, LO70;->values()[LO70;

    move-result-object v0

    array-length v1, v0

    :goto_0
    if-ge v6, v1, :cond_0

    aget-object v2, v0, v6

    sget-object v3, LO70;->c:Ljava/util/HashMap;

    iget-object v4, v2, LO70;->a:Ljava/lang/String;

    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LO70;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LO70;
    .locals 1

    const-class v0, LO70;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LO70;

    return-object p0
.end method

.method public static values()[LO70;
    .locals 1

    sget-object v0, LO70;->d:[LO70;

    invoke-virtual {v0}, [LO70;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LO70;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LO70;->a:Ljava/lang/String;

    return-object v0
.end method
