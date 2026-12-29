.class public final LYu0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LnW;

.field public b:LTu0;

.field public c:LWu0;

.field public d:LVu0;

.field public e:LUu0;

.field public f:Laz0;

.field public g:LCY1;

.field public h:J

.field public i:Lrw;

.field public final j:LZu0;

.field public final k:LZu0;

.field public l:J


# direct methods
.method public constructor <init>(LnW;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYu0;->a:LnW;

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, LYu0;->h:J

    new-instance p1, LZu0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p1, LZu0;->b:Ljava/util/ArrayList;

    iput-object p1, p0, LYu0;->j:LZu0;

    new-instance p1, LZu0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p1, LZu0;->b:Ljava/util/ArrayList;

    iput-object p1, p0, LYu0;->k:LZu0;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LYu0;->l:J

    return-void
.end method

.method public static c(LYu0;LRu0;JJI)V
    .locals 4

    and-int/lit8 p6, p6, 0x4

    if-eqz p6, :cond_0

    const-wide/16 p4, 0x0

    :cond_0
    iget-object p6, p0, LYu0;->a:LnW;

    iget-object v0, p0, LYu0;->d:LVu0;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    new-instance v0, LVu0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x0

    iput-object v2, v0, LVu0;->k:LRu0;

    const-wide v2, 0x7fffffffffffffffL

    iput-wide v2, v0, LVu0;->l:J

    iput-boolean v1, v0, LVu0;->m:Z

    iput-object v0, p0, LYu0;->d:LVu0;

    :cond_1
    iput-object p1, v0, LVu0;->k:LRu0;

    iput-wide p2, v0, LVu0;->l:J

    iget-object p1, p0, LYu0;->i:Lrw;

    if-nez p1, :cond_2

    new-instance p1, Lrw;

    iget-object p2, p6, LnW;->c:LFg1;

    invoke-direct {p1, p2}, Lrw;-><init>(LFg1;)V

    iput-object p1, p0, LYu0;->i:Lrw;

    goto :goto_0

    :cond_2
    iget-object p2, p6, LnW;->c:LFg1;

    iput-object p2, p1, Lrw;->c:Ljava/lang/Object;

    iput-wide p4, p1, Lrw;->b:J

    :goto_0
    iput-boolean v1, v0, LVu0;->m:Z

    iput-object v0, p0, LYu0;->f:Laz0;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LYu0;->b:LTu0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    new-instance v0, LTu0;

    sget-object v2, LSu0;->c:LSu0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v2, v0, LTu0;->k:LSu0;

    iput-boolean v1, v0, LTu0;->l:Z

    iput-object v0, p0, LYu0;->b:LTu0;

    :cond_0
    sget-object v2, LSu0;->c:LSu0;

    iput-object v2, v0, LTu0;->k:LSu0;

    iput-boolean v1, v0, LTu0;->l:Z

    iput-object v0, p0, LYu0;->f:Laz0;

    return-void
.end method

.method public final b(LRu0;JLrw;)V
    .locals 3

    iget-object v0, p0, LYu0;->e:LUu0;

    if-nez v0, :cond_0

    new-instance v0, LUu0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-object v1, v0, LUu0;->k:LRu0;

    const-wide v1, 0x7fffffffffffffffL

    iput-wide v1, v0, LUu0;->l:J

    iput-object v0, p0, LYu0;->e:LUu0;

    :cond_0
    iput-object p1, v0, LUu0;->k:LRu0;

    iput-wide p2, v0, LUu0;->l:J

    const-wide/16 p1, 0x0

    iput-wide p1, p4, Lrw;->b:J

    iput-object v0, p0, LYu0;->f:Laz0;

    return-void
.end method

.method public final d()LCY1;
    .locals 2

    iget-object v0, p0, LYu0;->g:LCY1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Velocity Tracker not initialized."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final e(LRu0;LQu0;J)V
    .locals 16

    move-object/from16 v0, p0

    move-wide/from16 v1, p3

    iget-object v3, v0, LYu0;->a:LnW;

    invoke-static {v3}, LIK1;->r0(LJQ;)Lk91;

    move-result-object v4

    const-wide/16 v5, 0x0

    invoke-virtual {v4, v5, v6}, Lk91;->O(J)J

    move-result-wide v4

    iget-wide v6, v0, LYu0;->h:J

    const-wide v8, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static {v6, v7, v8, v9}, Lsd1;->b(JJ)Z

    move-result v6

    if-nez v6, :cond_0

    iget-wide v6, v0, LYu0;->h:J

    invoke-static {v4, v5, v6, v7}, Lsd1;->b(JJ)Z

    move-result v6

    if-nez v6, :cond_0

    iget-wide v6, v0, LYu0;->h:J

    invoke-static {v4, v5, v6, v7}, Lsd1;->f(JJ)J

    move-result-wide v6

    iget-wide v8, v0, LYu0;->l:J

    invoke-static {v8, v9, v6, v7}, Lsd1;->g(JJ)J

    move-result-wide v6

    iput-wide v6, v0, LYu0;->l:J

    :cond_0
    iput-wide v4, v0, LYu0;->h:J

    iget-object v4, v3, LnW;->c:LFg1;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v5, LvW;->a:LuW;

    sget-object v5, LFg1;->a:LFg1;

    const/16 v6, 0x20

    const-wide v7, 0xffffffffL

    if-ne v4, v5, :cond_1

    and-long v4, v1, v7

    :goto_0
    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    goto :goto_1

    :cond_1
    shr-long v4, v1, v6

    goto :goto_0

    :goto_1
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    const/high16 v5, 0x40000000    # 2.0f

    cmpl-float v4, v4, v5

    if-lez v4, :cond_6

    invoke-virtual {v0}, LYu0;->d()LCY1;

    move-result-object v9

    iget-object v11, v3, LnW;->c:LFg1;

    iget-object v13, v0, LYu0;->j:LZu0;

    iget-wide v14, v0, LYu0;->l:J

    move-object/from16 v10, p1

    move-object/from16 v12, p2

    invoke-static/range {v9 .. v15}, Lbz0;->e(LCY1;LRu0;LFg1;LQu0;LZu0;J)V

    new-instance v4, LVV;

    iget-object v5, v0, LYu0;->k:LZu0;

    iget-object v9, v5, LZu0;->b:Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v11, 0x3

    if-ne v10, v11, :cond_2

    iget v10, v5, LZu0;->a:I

    add-int/lit8 v12, v10, 0x1

    iput v12, v5, LZu0;->a:I

    new-instance v12, Lsd1;

    invoke-direct {v12, v1, v2}, Lsd1;-><init>(J)V

    invoke-virtual {v9, v10, v12}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_2
    new-instance v10, Lsd1;

    invoke-direct {v10, v1, v2}, Lsd1;-><init>(J)V

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_2
    iget v1, v5, LZu0;->a:I

    const/4 v2, 0x0

    if-ne v1, v11, :cond_3

    iput v2, v5, LZu0;->a:I

    :cond_3
    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v9}, Ljava/util/Collection;->size()I

    move-result v5

    move v10, v2

    :goto_3
    if-ge v10, v5, :cond_4

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lsd1;

    iget-wide v11, v11, Lsd1;->a:J

    shr-long/2addr v11, v6

    long-to-int v11, v11

    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v11

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    :cond_4
    invoke-static {v1}, Ltz;->K0(Ljava/util/ArrayList;)D

    move-result-wide v10

    double-to-float v1, v10

    new-instance v5, Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v10

    invoke-direct {v5, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v9}, Ljava/util/Collection;->size()I

    move-result v10

    :goto_4
    if-ge v2, v10, :cond_5

    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lsd1;

    iget-wide v11, v11, Lsd1;->a:J

    and-long/2addr v11, v7

    long-to-int v11, v11

    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v11

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_5
    invoke-static {v5}, Ltz;->K0(Ljava/util/ArrayList;)D

    move-result-wide v9

    double-to-float v2, v9

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v9, v1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    shl-long v5, v9, v6

    and-long/2addr v1, v7

    or-long/2addr v1, v5

    const/4 v5, 0x1

    invoke-direct {v4, v1, v2, v5}, LVV;-><init>(JZ)V

    invoke-virtual {v3, v4}, LnW;->C0(LYV;)V

    :cond_6
    return-void
.end method

.method public final f(LRu0;LRu0;LQu0;J)V
    .locals 10

    iget-object v0, p0, LYu0;->g:LCY1;

    if-nez v0, :cond_0

    new-instance v0, LCY1;

    invoke-direct {v0}, LCY1;-><init>()V

    iput-object v0, p0, LYu0;->g:LCY1;

    :cond_0
    const-wide/16 v0, 0x0

    iput-wide v0, p0, LYu0;->l:J

    invoke-virtual {p0}, LYu0;->d()LCY1;

    move-result-object v2

    iget-object v9, p0, LYu0;->a:LnW;

    iget-object v4, v9, LnW;->c:LFg1;

    iget-object v6, p0, LYu0;->j:LZu0;

    iget-wide v7, p0, LYu0;->l:J

    move-object v3, p1

    move-object v5, p3

    invoke-static/range {v2 .. v8}, Lbz0;->e(LCY1;LRu0;LFg1;LQu0;LZu0;J)V

    iget-object p1, v9, LnW;->c:LFg1;

    invoke-static {p2, p1, v5}, Lbz0;->R(LRu0;LFg1;LQu0;)J

    move-result-wide p1

    invoke-static {p1, p2, p4, p5}, Lsd1;->f(JJ)J

    move-result-wide p1

    iget-object p3, v9, LnW;->d:Lkotlin/jvm/functions/Function1;

    new-instance p4, Ldq1;

    const/4 p5, 0x1

    invoke-direct {p4, p5}, Ldq1;-><init>(I)V

    invoke-interface {p3, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-static {v9}, LIK1;->r0(LJQ;)Lk91;

    move-result-object p3

    invoke-virtual {p3, v0, v1}, Lk91;->O(J)J

    move-result-wide p3

    iput-wide p3, p0, LYu0;->h:J

    new-instance p3, LWV;

    invoke-direct {p3, p1, p2}, LWV;-><init>(J)V

    invoke-virtual {v9, p3}, LnW;->C0(LYV;)V

    :cond_1
    const/4 p1, 0x0

    iget-object p2, p0, LYu0;->k:LZu0;

    iput p1, p2, LZu0;->a:I

    iget-object p1, p2, LZu0;->b:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    return-void
.end method
