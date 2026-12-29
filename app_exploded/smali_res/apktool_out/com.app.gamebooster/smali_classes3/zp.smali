.class public final synthetic Lzp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LRq;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:LF12;


# direct methods
.method public synthetic constructor <init>(ZLRq;JFFJJLF12;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lzp;->a:Z

    iput-object p2, p0, Lzp;->b:LRq;

    iput-wide p3, p0, Lzp;->c:J

    iput p5, p0, Lzp;->d:F

    iput p6, p0, Lzp;->e:F

    iput-wide p7, p0, Lzp;->f:J

    iput-wide p9, p0, Lzp;->g:J

    iput-object p11, p0, Lzp;->h:LF12;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    check-cast v0, LKE;

    move-object v2, v0

    check-cast v2, LwJ0;

    invoke-virtual {v2}, LwJ0;->a()V

    iget-object v0, v2, LwJ0;->a:Lvu;

    iget-boolean v3, v1, Lzp;->a:Z

    move v4, v3

    iget-object v3, v1, Lzp;->b:LRq;

    iget-wide v8, v1, Lzp;->c:J

    if-eqz v4, :cond_0

    const/4 v10, 0x0

    const/16 v11, 0xf6

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v11}, LIW;->B(LwJ0;LRq;JJJLJW;I)V

    goto/16 :goto_1

    :cond_0
    const/16 v4, 0x20

    shr-long v5, v8, v4

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    iget v6, v1, Lzp;->d:F

    cmpg-float v5, v5, v6

    if-gez v5, :cond_1

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v5

    shr-long v4, v5, v4

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    iget v11, v1, Lzp;->e:F

    sub-float v13, v4, v11

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v4

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    sub-float v14, v4, v11

    iget-object v4, v0, Lvu;->b:LHS;

    invoke-virtual {v4}, LHS;->G()J

    move-result-wide v5

    invoke-virtual {v4}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->n()V

    :try_start_0
    iget-object v0, v4, LHS;->a:Ljava/lang/Object;

    check-cast v0, LQ71;

    iget-object v0, v0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LHS;

    invoke-virtual {v0}, LHS;->B()Ltu;

    move-result-object v10

    const/4 v15, 0x0

    move v12, v11

    invoke-interface/range {v10 .. v15}, Ltu;->e(FFFFI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v10, 0x0

    const/16 v11, 0xf6

    move-wide v12, v5

    move-object v6, v4

    const-wide/16 v4, 0x0

    move-object v14, v6

    const-wide/16 v6, 0x0

    :try_start_1
    invoke-static/range {v2 .. v11}, LIW;->B(LwJ0;LRq;JJJLJW;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v14}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->h()V

    invoke-virtual {v14, v12, v13}, LHS;->V(J)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :catchall_1
    move-exception v0

    move-object v14, v4

    move-wide v12, v5

    :goto_0
    invoke-virtual {v14}, LHS;->B()Ltu;

    move-result-object v2

    invoke-interface {v2}, Ltu;->h()V

    invoke-virtual {v14, v12, v13}, LHS;->V(J)V

    throw v0

    :cond_1
    invoke-static {v6, v8, v9}, LZI;->Q(FJ)J

    move-result-wide v8

    const/16 v11, 0xd0

    iget-wide v4, v1, Lzp;->f:J

    iget-wide v6, v1, Lzp;->g:J

    iget-object v10, v1, Lzp;->h:LF12;

    invoke-static/range {v2 .. v11}, LIW;->B(LwJ0;LRq;JJJLJW;I)V

    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
