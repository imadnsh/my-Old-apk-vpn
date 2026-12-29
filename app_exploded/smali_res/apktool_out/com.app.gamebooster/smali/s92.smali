.class public final enum Ls92;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Ls92;

.field public static final enum c:Ls92;

.field public static final enum d:Ls92;

.field public static final enum e:Ls92;

.field public static final enum f:Ls92;

.field public static final enum g:Ls92;

.field public static final enum h:Ls92;

.field public static final enum i:Ls92;

.field public static final enum j:Ls92;

.field public static final enum k:Ls92;

.field public static final enum l:Ls92;

.field public static final m:Ljava/util/HashMap;

.field public static final synthetic n:[Ls92;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Ls92;

    const-string v1, "normal"

    const-string v2, "Normal"

    const/4 v13, 0x0

    invoke-direct {v0, v2, v13, v1}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Ls92;->b:Ls92;

    new-instance v1, Ls92;

    const/4 v2, 0x1

    const-string v3, "bold"

    const-string v4, "Bold"

    invoke-direct {v1, v4, v2, v3}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Ls92;->c:Ls92;

    new-instance v2, Ls92;

    const/4 v3, 0x2

    const-string v4, "100"

    const-string v5, "w100"

    invoke-direct {v2, v5, v3, v4}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, Ls92;->d:Ls92;

    new-instance v3, Ls92;

    const/4 v4, 0x3

    const-string v5, "200"

    const-string v6, "w200"

    invoke-direct {v3, v6, v4, v5}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, Ls92;->e:Ls92;

    new-instance v4, Ls92;

    const/4 v5, 0x4

    const-string v6, "300"

    const-string v7, "w300"

    invoke-direct {v4, v7, v5, v6}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v4, Ls92;->f:Ls92;

    new-instance v5, Ls92;

    const/4 v6, 0x5

    const-string v7, "400"

    const-string v8, "w400"

    invoke-direct {v5, v8, v6, v7}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v6, Ls92;

    const/4 v7, 0x6

    const-string v8, "500"

    const-string v9, "w500"

    invoke-direct {v6, v9, v7, v8}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v6, Ls92;->g:Ls92;

    new-instance v7, Ls92;

    const/4 v8, 0x7

    const-string v9, "600"

    const-string v10, "w600"

    invoke-direct {v7, v10, v8, v9}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v7, Ls92;->h:Ls92;

    new-instance v8, Ls92;

    const/16 v9, 0x8

    const-string v10, "700"

    const-string v11, "w700"

    invoke-direct {v8, v11, v9, v10}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v9, Ls92;

    const/16 v10, 0x9

    const-string v11, "800"

    const-string v12, "w800"

    invoke-direct {v9, v12, v10, v11}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v9, Ls92;->i:Ls92;

    new-instance v10, Ls92;

    const/16 v11, 0xa

    const-string v12, "900"

    const-string v14, "w900"

    invoke-direct {v10, v14, v11, v12}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v10, Ls92;->j:Ls92;

    new-instance v11, Ls92;

    const/16 v12, 0xb

    const-string v14, "bolder"

    const-string v15, "Bolder"

    invoke-direct {v11, v15, v12, v14}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v11, Ls92;->k:Ls92;

    new-instance v12, Ls92;

    const/16 v14, 0xc

    const-string v15, "lighter"

    const-string v13, "Lighter"

    invoke-direct {v12, v13, v14, v15}, Ls92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v12, Ls92;->l:Ls92;

    filled-new-array/range {v0 .. v12}, [Ls92;

    move-result-object v0

    sput-object v0, Ls92;->n:[Ls92;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Ls92;->m:Ljava/util/HashMap;

    invoke-static {}, Ls92;->values()[Ls92;

    move-result-object v0

    array-length v1, v0

    const/4 v13, 0x0

    :goto_0
    if-ge v13, v1, :cond_0

    aget-object v2, v0, v13

    sget-object v3, Ls92;->m:Ljava/util/HashMap;

    iget-object v4, v2, Ls92;->a:Ljava/lang/String;

    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v13, v13, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Ls92;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ls92;
    .locals 1

    const-class v0, Ls92;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ls92;

    return-object p0
.end method

.method public static values()[Ls92;
    .locals 1

    sget-object v0, Ls92;->n:[Ls92;

    invoke-virtual {v0}, [Ls92;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ls92;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Ls92;->a:Ljava/lang/String;

    return-object v0
.end method
