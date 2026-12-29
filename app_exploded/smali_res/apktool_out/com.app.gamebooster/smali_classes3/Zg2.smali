.class public final enum LZg2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final synthetic b:[LZg2;

.field public static final synthetic c:Lv10;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    new-instance v0, LZg2;

    const-string v1, "Int8Array"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v1, LZg2;

    const-string v2, "Int16Array"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v2, LZg2;

    const-string v3, "Int32Array"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v3, LZg2;

    const-string v4, "Uint8Array"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v4, LZg2;

    const-string v5, "Uint8ClampedArray"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v5, LZg2;

    const-string v6, "Uint16Array"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v6, LZg2;

    const-string v7, "Uint32Array"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v7, LZg2;

    const-string v8, "Float32Array"

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v8, LZg2;

    const-string v9, "Float64Array"

    const/16 v10, 0x8

    invoke-direct {v8, v9, v10}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v9, LZg2;

    const-string v10, "BigInt64Array"

    const/16 v11, 0x9

    invoke-direct {v9, v10, v11}, LZg2;-><init>(Ljava/lang/String;I)V

    new-instance v10, LZg2;

    const-string v11, "BigUint64Array"

    const/16 v12, 0xa

    invoke-direct {v10, v11, v12}, LZg2;-><init>(Ljava/lang/String;I)V

    filled-new-array/range {v0 .. v10}, [LZg2;

    move-result-object v0

    sput-object v0, LZg2;->b:[LZg2;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, LZg2;->c:Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 2

    sget v0, Lpe0;->g:I

    add-int/lit8 v1, v0, 0x1

    sput v1, Lpe0;->g:I

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput v0, p0, LZg2;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LZg2;
    .locals 1

    const-class v0, LZg2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LZg2;

    return-object p0
.end method

.method public static values()[LZg2;
    .locals 1

    sget-object v0, LZg2;->b:[LZg2;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LZg2;

    return-object v0
.end method
