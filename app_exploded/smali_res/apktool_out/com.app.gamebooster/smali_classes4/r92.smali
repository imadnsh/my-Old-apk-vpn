.class public final enum Lr92;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lr92;

.field public static final c:Ljava/util/HashMap;

.field public static final synthetic d:[Lr92;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    new-instance v1, Lr92;

    const-string v0, "baseline"

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2, v0}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lr92;->b:Lr92;

    move v0, v2

    new-instance v2, Lr92;

    const/4 v3, 0x1

    const-string v4, "text-bottom"

    const-string v5, "textBottom"

    invoke-direct {v2, v5, v3, v4}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v3, Lr92;

    const-string v4, "alphabetic"

    const/4 v5, 0x2

    invoke-direct {v3, v4, v5, v4}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v4, Lr92;

    const-string v5, "ideographic"

    const/4 v6, 0x3

    invoke-direct {v4, v5, v6, v5}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v5, Lr92;

    const-string v6, "middle"

    const/4 v7, 0x4

    invoke-direct {v5, v6, v7, v6}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v6, Lr92;

    const-string v7, "central"

    const/4 v8, 0x5

    invoke-direct {v6, v7, v8, v7}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v7, Lr92;

    const-string v8, "mathematical"

    const/4 v9, 0x6

    invoke-direct {v7, v8, v9, v8}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v8, Lr92;

    const/4 v9, 0x7

    const-string v10, "text-top"

    const-string v11, "textTop"

    invoke-direct {v8, v11, v9, v10}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v9, Lr92;

    const-string v10, "bottom"

    const/16 v11, 0x8

    invoke-direct {v9, v10, v11, v10}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v10, Lr92;

    const-string v11, "center"

    const/16 v12, 0x9

    invoke-direct {v10, v11, v12, v11}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v11, Lr92;

    const-string v12, "top"

    const/16 v13, 0xa

    invoke-direct {v11, v12, v13, v12}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v12, Lr92;

    const/16 v13, 0xb

    const-string v14, "text-before-edge"

    const-string v15, "textBeforeEdge"

    invoke-direct {v12, v15, v13, v14}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v13, Lr92;

    const/16 v14, 0xc

    const-string v15, "text-after-edge"

    const-string v0, "textAfterEdge"

    invoke-direct {v13, v0, v14, v15}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v14, Lr92;

    const/16 v0, 0xd

    const-string v15, "before-edge"

    move-object/from16 v17, v1

    const-string v1, "beforeEdge"

    invoke-direct {v14, v1, v0, v15}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v15, Lr92;

    const/16 v0, 0xe

    const-string v1, "after-edge"

    move-object/from16 v18, v2

    const-string v2, "afterEdge"

    invoke-direct {v15, v2, v0, v1}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v0, Lr92;

    const-string v1, "hanging"

    const/16 v2, 0xf

    invoke-direct {v0, v1, v2, v1}, Lr92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    move-object/from16 v16, v0

    move-object/from16 v1, v17

    move-object/from16 v2, v18

    const/4 v0, 0x0

    filled-new-array/range {v1 .. v16}, [Lr92;

    move-result-object v1

    sput-object v1, Lr92;->d:[Lr92;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    sput-object v1, Lr92;->c:Ljava/util/HashMap;

    invoke-static {}, Lr92;->values()[Lr92;

    move-result-object v1

    array-length v2, v1

    :goto_0
    if-ge v0, v2, :cond_0

    aget-object v3, v1, v0

    sget-object v4, Lr92;->c:Ljava/util/HashMap;

    iget-object v5, v3, Lr92;->a:Ljava/lang/String;

    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lr92;->a:Ljava/lang/String;

    return-void
.end method

.method public static a(Ljava/lang/String;)Lr92;
    .locals 2

    sget-object v0, Lr92;->c:Ljava/util/HashMap;

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lr92;

    return-object p0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unknown String Value: "

    invoke-static {v1, p0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Lr92;
    .locals 1

    const-class v0, Lr92;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lr92;

    return-object p0
.end method

.method public static values()[Lr92;
    .locals 1

    sget-object v0, Lr92;->d:[Lr92;

    invoke-virtual {v0}, [Lr92;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lr92;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lr92;->a:Ljava/lang/String;

    return-object v0
.end method
