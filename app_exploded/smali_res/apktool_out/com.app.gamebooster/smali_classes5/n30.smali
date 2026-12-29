.class public abstract Ln30;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LxO0;

.field public static final b:LxO0;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    sget-object v0, LRq;->Companion:LPq;

    sget-wide v1, Li30;->j:J

    new-instance v3, Lzz;

    invoke-direct {v3, v1, v2}, Lzz;-><init>(J)V

    sget-wide v4, Li30;->k:J

    new-instance v6, Lzz;

    invoke-direct {v6, v4, v5}, Lzz;-><init>(J)V

    filled-new-array {v3, v6}, [Lzz;

    move-result-object v3

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v0, v3}, LPq;->d(LPq;Ljava/util/List;)LxO0;

    new-instance v3, Lzz;

    invoke-direct {v3, v1, v2}, Lzz;-><init>(J)V

    new-instance v1, Lzz;

    invoke-direct {v1, v4, v5}, Lzz;-><init>(J)V

    filled-new-array {v3, v1}, [Lzz;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    const/16 v3, 0xe

    invoke-static {v0, v1, v2, v3}, LPq;->a(LPq;Ljava/util/List;FI)LxO0;

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    sget-wide v4, Li30;->l:J

    new-instance v6, Lzz;

    invoke-direct {v6, v4, v5}, Lzz;-><init>(J)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v1, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    sget-wide v6, Li30;->m:J

    new-instance v8, Lzz;

    invoke-direct {v8, v6, v7}, Lzz;-><init>(J)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v5, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v4, v6}, [Lkotlin/Pair;

    move-result-object v4

    const/high16 v6, 0x42f60000    # 123.0f

    invoke-static {v4, v6}, Ln30;->a([Lkotlin/Pair;F)LxO0;

    const v4, 0x3eac0831    # 0.336f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    sget-wide v6, Li30;->n:J

    new-instance v8, Lzz;

    invoke-direct {v8, v6, v7}, Lzz;-><init>(J)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v4, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-wide v7, Li30;->o:J

    new-instance v4, Lzz;

    invoke-direct {v4, v7, v8}, Lzz;-><init>(J)V

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v6, v7}, [Lkotlin/Pair;

    move-result-object v4

    const/high16 v6, 0x41b00000    # 22.0f

    invoke-static {v4, v6}, Ln30;->a([Lkotlin/Pair;F)LxO0;

    sget-wide v6, Li30;->p:J

    new-instance v4, Lzz;

    invoke-direct {v4, v6, v7}, Lzz;-><init>(J)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-wide v7, Li30;->q:J

    new-instance v4, Lzz;

    invoke-direct {v4, v7, v8}, Lzz;-><init>(J)V

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v6, v7}, [Lkotlin/Pair;

    move-result-object v4

    const/high16 v6, 0x42800000    # 64.0f

    invoke-static {v4, v6}, Ln30;->a([Lkotlin/Pair;F)LxO0;

    sget-wide v6, Li30;->r:J

    new-instance v4, Lzz;

    invoke-direct {v4, v6, v7}, Lzz;-><init>(J)V

    sget-wide v6, Li30;->s:J

    new-instance v8, Lzz;

    invoke-direct {v8, v6, v7}, Lzz;-><init>(J)V

    filled-new-array {v4, v8}, [Lzz;

    move-result-object v4

    invoke-static {v4}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-static {v0, v4, v2, v3}, LPq;->a(LPq;Ljava/util/List;FI)LxO0;

    sget-wide v3, Li30;->t:J

    new-instance v0, Lzz;

    invoke-direct {v0, v3, v4}, Lzz;-><init>(J)V

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-wide v6, Li30;->u:J

    new-instance v0, Lzz;

    invoke-direct {v0, v6, v7}, Lzz;-><init>(J)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v4}, [Lkotlin/Pair;

    move-result-object v0

    const/high16 v3, 0x42340000    # 45.0f

    invoke-static {v0, v3}, Ln30;->a([Lkotlin/Pair;F)LxO0;

    sget-wide v3, Li30;->v:J

    new-instance v0, Lzz;

    invoke-direct {v0, v3, v4}, Lzz;-><init>(J)V

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-wide v6, Li30;->w:J

    new-instance v0, Lzz;

    invoke-direct {v0, v6, v7}, Lzz;-><init>(J)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v4}, [Lkotlin/Pair;

    move-result-object v0

    const/high16 v3, 0x42700000    # 60.0f

    invoke-static {v0, v3}, Ln30;->a([Lkotlin/Pair;F)LxO0;

    sget-wide v3, Li30;->x:J

    new-instance v0, Lzz;

    invoke-direct {v0, v3, v4}, Lzz;-><init>(J)V

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-wide v6, Li30;->y:J

    new-instance v0, Lzz;

    invoke-direct {v0, v6, v7}, Lzz;-><init>(J)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v4}, [Lkotlin/Pair;

    move-result-object v0

    const/high16 v3, 0x42f20000    # 121.0f

    invoke-static {v0, v3}, Ln30;->a([Lkotlin/Pair;F)LxO0;

    sget-wide v3, Lzz;->c:J

    const v0, 0x3dcccccd    # 0.1f

    invoke-static {v0, v3, v4}, Lzz;->b(FJ)J

    move-result-wide v6

    new-instance v8, Lzz;

    invoke-direct {v8, v6, v7}, Lzz;-><init>(J)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v1, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const v7, 0x3d4ccccd    # 0.05f

    invoke-static {v7, v3, v4}, Lzz;->b(FJ)J

    move-result-wide v7

    new-instance v9, Lzz;

    invoke-direct {v9, v7, v8}, Lzz;-><init>(J)V

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v5, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v6, v7}, [Lkotlin/Pair;

    move-result-object v6

    const/high16 v7, 0x42440000    # 49.0f

    invoke-static {v6, v7}, Ln30;->a([Lkotlin/Pair;F)LxO0;

    move-result-object v6

    sput-object v6, Ln30;->a:LxO0;

    invoke-static {v2, v3, v4}, Lzz;->b(FJ)J

    move-result-wide v6

    new-instance v8, Lzz;

    invoke-direct {v8, v6, v7}, Lzz;-><init>(J)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v1, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/high16 v1, 0x3f000000    # 0.5f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v0, v3, v4}, Lzz;->b(FJ)J

    move-result-wide v7

    new-instance v0, Lzz;

    invoke-direct {v0, v7, v8}, Lzz;-><init>(J)V

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v2, v3, v4}, Lzz;->b(FJ)J

    move-result-wide v0

    new-instance v3, Lzz;

    invoke-direct {v3, v0, v1}, Lzz;-><init>(J)V

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v6, v7, v0}, [Lkotlin/Pair;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lkotlin/Pair;

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v3, v1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v5, v1

    const/16 v1, 0x20

    shl-long/2addr v3, v1

    const-wide v7, 0xffffffffL

    and-long/2addr v5, v7

    or-long/2addr v3, v5

    const/high16 v5, 0x7f800000    # Float.POSITIVE_INFINITY

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v5, v5

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v9, v2

    shl-long v1, v5, v1

    and-long v5, v9, v7

    or-long/2addr v1, v5

    invoke-static {v0, v3, v4, v1, v2}, LPq;->b([Lkotlin/Pair;JJ)LxO0;

    move-result-object v0

    sput-object v0, Ln30;->b:LxO0;

    return-void
.end method

.method public static a([Lkotlin/Pair;F)LxO0;
    .locals 12

    const v0, 0x40490fdb    # (float)Math.PI

    mul-float/2addr p1, v0

    const/high16 v0, 0x43340000    # 180.0f

    div-float/2addr p1, v0

    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide v2

    double-to-float p1, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    move-result-wide v0

    double-to-float v0, v0

    sget-object v1, LRq;->Companion:LPq;

    array-length v2, p0

    invoke-static {p0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Lkotlin/Pair;

    const/high16 v2, 0x3f000000    # 0.5f

    mul-float/2addr p1, v2

    sub-float v3, v2, p1

    mul-float/2addr v0, v2

    sub-float v4, v2, v0

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v5, v3

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v3, v3

    const/16 v7, 0x20

    shl-long/2addr v5, v7

    const-wide v8, 0xffffffffL

    and-long/2addr v3, v8

    or-long/2addr v3, v5

    add-float/2addr p1, v2

    add-float/2addr v0, v2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v5, p1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v10, p1

    shl-long/2addr v5, v7

    and-long v7, v10, v8

    or-long/2addr v5, v7

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0, v3, v4, v5, v6}, LPq;->b([Lkotlin/Pair;JJ)LxO0;

    move-result-object p0

    return-object p0
.end method
