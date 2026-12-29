.class public final Lpv2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final x:Ljava/lang/String;

.field public static final y:LqP1;


# instance fields
.field public final a:Ljava/lang/String;

.field public b:LVu2;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public e:LsJ;

.field public final f:LsJ;

.field public g:J

.field public h:J

.field public i:J

.field public j:LpE;

.field public final k:I

.field public l:I

.field public m:J

.field public n:J

.field public final o:J

.field public final p:J

.field public q:Z

.field public final r:I

.field public final s:I

.field public final t:I

.field public final u:J

.field public final v:I

.field public final w:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "WorkSpec"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "tagWithPrefix(\"WorkSpec\")"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, Lpv2;->x:Ljava/lang/String;

    new-instance v0, LqP1;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, Lpv2;->y:LqP1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIIJII)V
    .locals 4

    move-object/from16 v0, p13

    move/from16 v1, p15

    move/from16 v2, p25

    const-string v3, "id"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "state"

    invoke-static {p2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "workerClassName"

    invoke-static {p3, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "inputMergerClassName"

    invoke-static {p4, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "input"

    invoke-static {p5, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "output"

    invoke-static {p6, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "constraints"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "backoffPolicy"

    invoke-static {v1, v3}, LxM;->r(ILjava/lang/String;)V

    const-string v3, "outOfQuotaPolicy"

    invoke-static {v2, v3}, LxM;->r(ILjava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lpv2;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lpv2;->b:LVu2;

    .line 4
    iput-object p3, p0, Lpv2;->c:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lpv2;->d:Ljava/lang/String;

    .line 6
    iput-object p5, p0, Lpv2;->e:LsJ;

    .line 7
    iput-object p6, p0, Lpv2;->f:LsJ;

    .line 8
    iput-wide p7, p0, Lpv2;->g:J

    .line 9
    iput-wide p9, p0, Lpv2;->h:J

    move-wide p1, p11

    .line 10
    iput-wide p1, p0, Lpv2;->i:J

    .line 11
    iput-object v0, p0, Lpv2;->j:LpE;

    move/from16 p1, p14

    .line 12
    iput p1, p0, Lpv2;->k:I

    .line 13
    iput v1, p0, Lpv2;->l:I

    move-wide/from16 p1, p16

    .line 14
    iput-wide p1, p0, Lpv2;->m:J

    move-wide/from16 p1, p18

    .line 15
    iput-wide p1, p0, Lpv2;->n:J

    move-wide/from16 p1, p20

    .line 16
    iput-wide p1, p0, Lpv2;->o:J

    move-wide/from16 p1, p22

    .line 17
    iput-wide p1, p0, Lpv2;->p:J

    move/from16 p1, p24

    .line 18
    iput-boolean p1, p0, Lpv2;->q:Z

    .line 19
    iput v2, p0, Lpv2;->r:I

    move/from16 p1, p26

    .line 20
    iput p1, p0, Lpv2;->s:I

    move/from16 p1, p27

    .line 21
    iput p1, p0, Lpv2;->t:I

    move-wide/from16 p1, p28

    .line 22
    iput-wide p1, p0, Lpv2;->u:J

    move/from16 p1, p30

    .line 23
    iput p1, p0, Lpv2;->v:I

    move/from16 p1, p31

    .line 24
    iput p1, p0, Lpv2;->w:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIJIII)V
    .locals 34

    move/from16 v0, p31

    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_0

    .line 25
    sget-object v1, LVu2;->a:LVu2;

    move-object v4, v1

    goto :goto_0

    :cond_0
    move-object/from16 v4, p2

    :goto_0
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_1

    .line 26
    const-class v1, Landroidx/work/OverwritingInputMerger;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    move-object v6, v1

    goto :goto_1

    :cond_1
    move-object/from16 v6, p4

    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 27
    const-string v2, "EMPTY"

    if-eqz v1, :cond_2

    .line 28
    sget-object v1, LsJ;->c:LsJ;

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v7, v1

    goto :goto_2

    :cond_2
    move-object/from16 v7, p5

    :goto_2
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_3

    .line 29
    sget-object v1, LsJ;->c:LsJ;

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v8, v1

    goto :goto_3

    :cond_3
    move-object/from16 v8, p6

    :goto_3
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_4

    const-wide/16 v9, 0x0

    goto :goto_4

    :cond_4
    move-wide/from16 v9, p7

    :goto_4
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_5

    const-wide/16 v11, 0x0

    goto :goto_5

    :cond_5
    move-wide/from16 v11, p9

    :goto_5
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_6

    const-wide/16 v13, 0x0

    goto :goto_6

    :cond_6
    move-wide/from16 v13, p11

    :goto_6
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_7

    .line 30
    sget-object v1, LpE;->i:LpE;

    move-object v15, v1

    goto :goto_7

    :cond_7
    move-object/from16 v15, p13

    :goto_7
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_8

    const/16 v16, 0x0

    goto :goto_8

    :cond_8
    move/from16 v16, p14

    :goto_8
    and-int/lit16 v1, v0, 0x800

    const/16 v17, 0x1

    if-eqz v1, :cond_9

    move/from16 v1, v17

    goto :goto_9

    :cond_9
    move/from16 v1, p15

    :goto_9
    and-int/lit16 v2, v0, 0x1000

    if-eqz v2, :cond_a

    const-wide/16 v2, 0x7530

    move-wide/from16 v18, v2

    goto :goto_a

    :cond_a
    move-wide/from16 v18, p16

    :goto_a
    and-int/lit16 v2, v0, 0x2000

    const-wide/16 v20, -0x1

    if-eqz v2, :cond_b

    move-wide/from16 v2, v20

    goto :goto_b

    :cond_b
    move-wide/from16 v2, p18

    :goto_b
    and-int/lit16 v5, v0, 0x4000

    if-eqz v5, :cond_c

    const-wide/16 v22, 0x0

    goto :goto_c

    :cond_c
    move-wide/from16 v22, p20

    :goto_c
    const v5, 0x8000

    and-int/2addr v5, v0

    if-eqz v5, :cond_d

    move-wide/from16 v24, v20

    goto :goto_d

    :cond_d
    move-wide/from16 v24, p22

    :goto_d
    const/high16 v5, 0x10000

    and-int/2addr v5, v0

    if-eqz v5, :cond_e

    const/16 v26, 0x0

    goto :goto_e

    :cond_e
    move/from16 v26, p24

    :goto_e
    const/high16 v5, 0x20000

    and-int/2addr v5, v0

    if-eqz v5, :cond_f

    move/from16 v27, v17

    goto :goto_f

    :cond_f
    move/from16 v27, p25

    :goto_f
    const/high16 v5, 0x40000

    and-int/2addr v5, v0

    if-eqz v5, :cond_10

    const/16 v28, 0x0

    goto :goto_10

    :cond_10
    move/from16 v28, p26

    :goto_10
    const/high16 v5, 0x100000

    and-int/2addr v5, v0

    if-eqz v5, :cond_11

    const-wide v20, 0x7fffffffffffffffL

    move-wide/from16 v30, v20

    goto :goto_11

    :cond_11
    move-wide/from16 v30, p27

    :goto_11
    const/high16 v5, 0x200000

    and-int/2addr v5, v0

    if-eqz v5, :cond_12

    const/16 v32, 0x0

    goto :goto_12

    :cond_12
    move/from16 v32, p29

    :goto_12
    const/high16 v5, 0x400000

    and-int/2addr v0, v5

    if-eqz v0, :cond_13

    const/16 v0, -0x100

    move/from16 v33, v0

    goto :goto_13

    :cond_13
    move/from16 v33, p30

    :goto_13
    const/16 v29, 0x0

    move-object/from16 v5, p3

    move/from16 v17, v1

    move-wide/from16 v20, v2

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    .line 31
    invoke-direct/range {v2 .. v33}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIIJII)V

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 19

    move-object/from16 v0, p0

    iget-object v1, v0, Lpv2;->b:LVu2;

    sget-object v2, LVu2;->a:LVu2;

    if-ne v1, v2, :cond_0

    iget v1, v0, Lpv2;->k:I

    if-lez v1, :cond_0

    const/4 v1, 0x1

    :goto_0
    move v2, v1

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    goto :goto_0

    :goto_1
    iget v4, v0, Lpv2;->l:I

    iget-wide v5, v0, Lpv2;->m:J

    iget-wide v7, v0, Lpv2;->n:J

    invoke-virtual {v0}, Lpv2;->c()Z

    move-result v10

    iget-wide v11, v0, Lpv2;->g:J

    iget-wide v13, v0, Lpv2;->i:J

    move v3, v2

    iget-wide v1, v0, Lpv2;->h:J

    move-wide v15, v1

    iget-wide v1, v0, Lpv2;->u:J

    move-wide/from16 v17, v1

    move v2, v3

    iget v3, v0, Lpv2;->k:I

    iget v9, v0, Lpv2;->s:I

    invoke-static/range {v2 .. v18}, Lmv2;->a(ZIIJJIZJJJJ)J

    move-result-wide v1

    return-wide v1
.end method

.method public final b()Z
    .locals 2

    sget-object v0, LpE;->i:LpE;

    iget-object v1, p0, Lpv2;->j:LpE;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final c()Z
    .locals 4

    iget-wide v0, p0, Lpv2;->h:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    if-ne p0, p1, :cond_0

    goto/16 :goto_1

    :cond_0
    instance-of v0, p1, Lpv2;

    if-nez v0, :cond_1

    goto/16 :goto_0

    :cond_1
    check-cast p1, Lpv2;

    iget-object v0, p0, Lpv2;->a:Ljava/lang/String;

    iget-object v1, p1, Lpv2;->a:Ljava/lang/String;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_0

    :cond_2
    iget-object v0, p0, Lpv2;->b:LVu2;

    iget-object v1, p1, Lpv2;->b:LVu2;

    if-eq v0, v1, :cond_3

    goto/16 :goto_0

    :cond_3
    iget-object v0, p0, Lpv2;->c:Ljava/lang/String;

    iget-object v1, p1, Lpv2;->c:Ljava/lang/String;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto/16 :goto_0

    :cond_4
    iget-object v0, p0, Lpv2;->d:Ljava/lang/String;

    iget-object v1, p1, Lpv2;->d:Ljava/lang/String;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto/16 :goto_0

    :cond_5
    iget-object v0, p0, Lpv2;->e:LsJ;

    iget-object v1, p1, Lpv2;->e:LsJ;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto/16 :goto_0

    :cond_6
    iget-object v0, p0, Lpv2;->f:LsJ;

    iget-object v1, p1, Lpv2;->f:LsJ;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto/16 :goto_0

    :cond_7
    iget-wide v0, p0, Lpv2;->g:J

    iget-wide v2, p1, Lpv2;->g:J

    cmp-long v0, v0, v2

    if-eqz v0, :cond_8

    goto/16 :goto_0

    :cond_8
    iget-wide v0, p0, Lpv2;->h:J

    iget-wide v2, p1, Lpv2;->h:J

    cmp-long v0, v0, v2

    if-eqz v0, :cond_9

    goto/16 :goto_0

    :cond_9
    iget-wide v0, p0, Lpv2;->i:J

    iget-wide v2, p1, Lpv2;->i:J

    cmp-long v0, v0, v2

    if-eqz v0, :cond_a

    goto/16 :goto_0

    :cond_a
    iget-object v0, p0, Lpv2;->j:LpE;

    iget-object v1, p1, Lpv2;->j:LpE;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    goto/16 :goto_0

    :cond_b
    iget v0, p0, Lpv2;->k:I

    iget v1, p1, Lpv2;->k:I

    if-eq v0, v1, :cond_c

    goto/16 :goto_0

    :cond_c
    iget v0, p0, Lpv2;->l:I

    iget v1, p1, Lpv2;->l:I

    if-eq v0, v1, :cond_d

    goto :goto_0

    :cond_d
    iget-wide v0, p0, Lpv2;->m:J

    iget-wide v2, p1, Lpv2;->m:J

    cmp-long v0, v0, v2

    if-eqz v0, :cond_e

    goto :goto_0

    :cond_e
    iget-wide v0, p0, Lpv2;->n:J

    iget-wide v2, p1, Lpv2;->n:J

    cmp-long v0, v0, v2

    if-eqz v0, :cond_f

    goto :goto_0

    :cond_f
    iget-wide v0, p0, Lpv2;->o:J

    iget-wide v2, p1, Lpv2;->o:J

    cmp-long v0, v0, v2

    if-eqz v0, :cond_10

    goto :goto_0

    :cond_10
    iget-wide v0, p0, Lpv2;->p:J

    iget-wide v2, p1, Lpv2;->p:J

    cmp-long v0, v0, v2

    if-eqz v0, :cond_11

    goto :goto_0

    :cond_11
    iget-boolean v0, p0, Lpv2;->q:Z

    iget-boolean v1, p1, Lpv2;->q:Z

    if-eq v0, v1, :cond_12

    goto :goto_0

    :cond_12
    iget v0, p0, Lpv2;->r:I

    iget v1, p1, Lpv2;->r:I

    if-eq v0, v1, :cond_13

    goto :goto_0

    :cond_13
    iget v0, p0, Lpv2;->s:I

    iget v1, p1, Lpv2;->s:I

    if-eq v0, v1, :cond_14

    goto :goto_0

    :cond_14
    iget v0, p0, Lpv2;->t:I

    iget v1, p1, Lpv2;->t:I

    if-eq v0, v1, :cond_15

    goto :goto_0

    :cond_15
    iget-wide v0, p0, Lpv2;->u:J

    iget-wide v2, p1, Lpv2;->u:J

    cmp-long v0, v0, v2

    if-eqz v0, :cond_16

    goto :goto_0

    :cond_16
    iget v0, p0, Lpv2;->v:I

    iget v1, p1, Lpv2;->v:I

    if-eq v0, v1, :cond_17

    goto :goto_0

    :cond_17
    iget v0, p0, Lpv2;->w:I

    iget p1, p1, Lpv2;->w:I

    if-eq v0, p1, :cond_18

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_18
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 5

    iget-object v0, p0, Lpv2;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lpv2;->b:LVu2;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lpv2;->c:Ljava/lang/String;

    invoke-static {v2, v1, v0}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lpv2;->d:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lpv2;->e:LsJ;

    invoke-virtual {v2}, LsJ;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lpv2;->f:LsJ;

    invoke-virtual {v0}, LsJ;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-wide v2, p0, Lpv2;->g:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-wide v2, p0, Lpv2;->h:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-wide v2, p0, Lpv2;->i:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-object v2, p0, Lpv2;->j:LpE;

    invoke-virtual {v2}, LpE;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget v0, p0, Lpv2;->k:I

    invoke-static {v0, v2, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Lpv2;->l:I

    invoke-static {v2}, LLz;->A(I)I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-wide v3, p0, Lpv2;->m:J

    invoke-static {v2, v1, v3, v4}, LMm1;->f(IIJ)I

    move-result v0

    iget-wide v2, p0, Lpv2;->n:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-wide v2, p0, Lpv2;->o:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-wide v2, p0, Lpv2;->p:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-boolean v2, p0, Lpv2;->q:Z

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    :cond_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v2, p0, Lpv2;->r:I

    invoke-static {v2}, LLz;->A(I)I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget v0, p0, Lpv2;->s:I

    invoke-static {v0, v2, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Lpv2;->t:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-wide v2, p0, Lpv2;->u:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget v2, p0, Lpv2;->v:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v1, p0, Lpv2;->w:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "{WorkSpec: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lpv2;->a:Ljava/lang/String;

    const/16 v2, 0x7d

    invoke-static {v0, v1, v2}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
