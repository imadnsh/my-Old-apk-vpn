.class public final LmM0;
.super LA;
.source "SourceFile"


# instance fields
.field public final c:LkM0;

.field public final d:LHL0;

.field public final e:J

.field public final synthetic f:Z

.field public final synthetic g:LHL0;

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:Ll7;

.field public final synthetic k:Ln7;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:J

.field public final synthetic o:LxM0;


# direct methods
.method public constructor <init>(JZLkM0;LHL0;IILl7;Ln7;IIJLxM0;)V
    .locals 0

    iput-boolean p3, p0, LmM0;->f:Z

    iput-object p5, p0, LmM0;->g:LHL0;

    iput p6, p0, LmM0;->h:I

    iput p7, p0, LmM0;->i:I

    iput-object p8, p0, LmM0;->j:Ll7;

    iput-object p9, p0, LmM0;->k:Ln7;

    iput p10, p0, LmM0;->l:I

    iput p11, p0, LmM0;->m:I

    iput-wide p12, p0, LmM0;->n:J

    iput-object p14, p0, LmM0;->o:LxM0;

    const/4 p6, 0x7

    invoke-direct {p0, p6}, LA;-><init>(I)V

    iput-object p4, p0, LmM0;->c:LkM0;

    iput-object p5, p0, LmM0;->d:LHL0;

    const p4, 0x7fffffff

    if-eqz p3, :cond_0

    invoke-static {p1, p2}, LqE;->h(J)I

    move-result p5

    goto :goto_0

    :cond_0
    move p5, p4

    :goto_0
    if-nez p3, :cond_1

    invoke-static {p1, p2}, LqE;->g(J)I

    move-result p4

    :cond_1
    const/4 p1, 0x5

    invoke-static {p5, p4, p1}, LtE;->b(III)J

    move-result-wide p1

    iput-wide p1, p0, LmM0;->e:J

    return-void
.end method


# virtual methods
.method public final F0(IJ)LpM0;
    .locals 18

    move-object/from16 v0, p0

    move/from16 v2, p1

    iget-object v1, v0, LmM0;->c:LkM0;

    invoke-virtual {v1, v2}, LkM0;->e(I)Ljava/lang/Object;

    move-result-object v13

    iget-object v1, v1, LkM0;->b:LjM0;

    invoke-virtual {v1, v2}, LFB1;->e0(I)Ljava/lang/Object;

    move-result-object v14

    iget-object v1, v0, LmM0;->d:LHL0;

    move-wide/from16 v3, p2

    invoke-virtual {v0, v1, v2, v3, v4}, LA;->C0(LHL0;IJ)Ljava/util/List;

    move-result-object v1

    iget v5, v0, LmM0;->h:I

    add-int/lit8 v5, v5, -0x1

    if-ne v2, v5, :cond_0

    const/4 v5, 0x0

    :goto_0
    move-object v3, v1

    move v10, v5

    goto :goto_1

    :cond_0
    iget v5, v0, LmM0;->i:I

    goto :goto_0

    :goto_1
    new-instance v1, LpM0;

    iget-object v4, v0, LmM0;->g:LHL0;

    iget-object v4, v4, LHL0;->b:LZ12;

    invoke-interface {v4}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v7

    iget-object v4, v0, LmM0;->o:LxM0;

    iget-object v15, v4, LxM0;->n:LBL0;

    iget-boolean v4, v0, LmM0;->f:Z

    iget-object v5, v0, LmM0;->j:Ll7;

    iget-object v6, v0, LmM0;->k:Ln7;

    iget v8, v0, LmM0;->l:I

    iget v9, v0, LmM0;->m:I

    iget-wide v11, v0, LmM0;->n:J

    move-wide/from16 v16, p2

    invoke-direct/range {v1 .. v17}, LpM0;-><init>(ILjava/util/List;ZLl7;Ln7;LbJ0;IIIJLjava/lang/Object;Ljava/lang/Object;LBL0;J)V

    return-object v1
.end method
