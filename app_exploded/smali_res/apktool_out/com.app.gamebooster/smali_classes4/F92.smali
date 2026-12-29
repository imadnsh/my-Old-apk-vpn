.class public final LF92;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:LF92;


# instance fields
.field public final a:LPX1;

.field public final b:Lql1;

.field public final c:LVo1;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    new-instance v0, LF92;

    const-wide/16 v10, 0x0

    const v12, 0xffffff

    const-wide/16 v1, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    invoke-direct/range {v0 .. v12}, LF92;-><init>(JJLoc0;LIb0;JIJI)V

    sput-object v0, LF92;->d:LF92;

    return-void
.end method

.method public constructor <init>(JJLoc0;LIb0;JIJI)V
    .locals 25

    move/from16 v0, p12

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 9
    sget-wide v1, Lzz;->g:J

    move-wide v4, v1

    goto :goto_0

    :cond_0
    move-wide/from16 v4, p1

    :goto_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    .line 10
    sget-wide v1, LM92;->c:J

    move-wide v6, v1

    goto :goto_1

    :cond_1
    move-wide/from16 v6, p3

    :goto_1
    and-int/lit8 v1, v0, 0x4

    const/16 v22, 0x0

    if-eqz v1, :cond_2

    move-object/from16 v8, v22

    goto :goto_2

    :cond_2
    move-object/from16 v8, p5

    :goto_2
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_3

    move-object/from16 v11, v22

    goto :goto_3

    :cond_3
    move-object/from16 v11, p6

    :goto_3
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_4

    .line 11
    sget-wide v1, LM92;->c:J

    move-wide v13, v1

    goto :goto_4

    :cond_4
    move-wide/from16 v13, p7

    .line 12
    :goto_4
    sget-wide v18, Lzz;->g:J

    const v1, 0x8000

    and-int/2addr v1, v0

    if-eqz v1, :cond_5

    const/4 v1, 0x0

    goto :goto_5

    :cond_5
    move/from16 v1, p9

    :goto_5
    const/high16 v2, 0x20000

    and-int/2addr v0, v2

    if-eqz v0, :cond_6

    .line 13
    sget-wide v2, LM92;->c:J

    move-wide/from16 v23, v2

    goto :goto_6

    :cond_6
    move-wide/from16 v23, p10

    .line 14
    :goto_6
    new-instance v3, LPX1;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-direct/range {v3 .. v22}, LPX1;-><init>(JJLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;LQo1;)V

    .line 15
    new-instance v0, Lql1;

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 p1, v0

    move/from16 p2, v1

    move/from16 p3, v2

    move-object/from16 p6, v4

    move-object/from16 p8, v5

    move/from16 p9, v6

    move/from16 p10, v7

    move-object/from16 p11, v8

    move-object/from16 p7, v22

    move-wide/from16 p4, v23

    invoke-direct/range {p1 .. p11}, Lql1;-><init>(IIJLF82;LBo1;LrO0;IILn92;)V

    const/4 v1, 0x0

    move-object/from16 v2, p0

    .line 16
    invoke-direct {v2, v3, v0, v1}, LF92;-><init>(LPX1;Lql1;LVo1;)V

    return-void
.end method

.method public constructor <init>(LPX1;Lql1;)V
    .locals 3

    .line 5
    iget-object v0, p1, LPX1;->o:LQo1;

    .line 6
    iget-object v1, p2, Lql1;->e:LBo1;

    if-nez v0, :cond_0

    if-nez v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 7
    :cond_0
    new-instance v2, LVo1;

    invoke-direct {v2, v0, v1}, LVo1;-><init>(LQo1;LBo1;)V

    move-object v0, v2

    .line 8
    :goto_0
    invoke-direct {p0, p1, p2, v0}, LF92;-><init>(LPX1;Lql1;LVo1;)V

    return-void
.end method

.method public constructor <init>(LPX1;Lql1;LVo1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LF92;->a:LPX1;

    .line 3
    iput-object p2, p0, LF92;->b:Lql1;

    .line 4
    iput-object p3, p0, LF92;->c:LVo1;

    return-void
.end method

.method public static a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;
    .locals 29

    move-object/from16 v0, p0

    move/from16 v1, p14

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, LF92;->a:LPX1;

    iget-object v2, v2, LPX1;->a:LD82;

    invoke-interface {v2}, LD82;->b()J

    move-result-wide v2

    goto :goto_0

    :cond_0
    move-wide/from16 v2, p1

    :goto_0
    and-int/lit8 v4, v1, 0x2

    if-eqz v4, :cond_1

    iget-object v4, v0, LF92;->a:LPX1;

    iget-wide v4, v4, LPX1;->b:J

    move-wide v8, v4

    goto :goto_1

    :cond_1
    move-wide/from16 v8, p3

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, LF92;->a:LPX1;

    iget-object v4, v4, LPX1;->c:Loc0;

    move-object v10, v4

    goto :goto_2

    :cond_2
    move-object/from16 v10, p5

    :goto_2
    iget-object v4, v0, LF92;->a:LPX1;

    iget-object v11, v4, LPX1;->d:Lhc0;

    iget-object v12, v4, LPX1;->e:Lic0;

    and-int/lit8 v5, v1, 0x20

    if-eqz v5, :cond_3

    iget-object v5, v4, LPX1;->f:LIb0;

    move-object v13, v5

    goto :goto_3

    :cond_3
    move-object/from16 v13, p6

    :goto_3
    iget-object v14, v4, LPX1;->g:Ljava/lang/String;

    and-int/lit16 v5, v1, 0x80

    if-eqz v5, :cond_4

    iget-wide v5, v4, LPX1;->h:J

    move-wide v15, v5

    goto :goto_4

    :cond_4
    move-wide/from16 v15, p7

    :goto_4
    iget-object v5, v4, LPX1;->i:LUm;

    iget-object v6, v4, LPX1;->j:LE82;

    iget-object v7, v4, LPX1;->k:LJQ0;

    move-object/from16 v17, v5

    move-object/from16 v18, v6

    iget-wide v5, v4, LPX1;->l:J

    move-wide/from16 v20, v5

    iget-object v5, v4, LPX1;->m:Lv72;

    iget-object v6, v4, LPX1;->n:LsS1;

    move-object/from16 v22, v5

    and-int/lit16 v5, v1, 0x4000

    if-eqz v5, :cond_5

    iget-object v5, v4, LPX1;->p:LJW;

    move-object/from16 v25, v5

    goto :goto_5

    :cond_5
    move-object/from16 v25, p9

    :goto_5
    const v5, 0x8000

    and-int/2addr v5, v1

    if-eqz v5, :cond_6

    iget-object v5, v0, LF92;->b:Lql1;

    iget v5, v5, Lql1;->a:I

    goto :goto_6

    :cond_6
    const/4 v5, 0x3

    :goto_6
    iget-object v1, v0, LF92;->b:Lql1;

    move/from16 p1, v5

    iget v5, v1, Lql1;->b:I

    const/high16 v19, 0x20000

    and-int v19, p14, v19

    move/from16 p2, v5

    move-object/from16 v23, v6

    if-eqz v19, :cond_7

    iget-wide v5, v1, Lql1;->c:J

    move-wide/from16 v26, v5

    goto :goto_7

    :cond_7
    move-wide/from16 v26, p10

    :goto_7
    iget-object v5, v1, Lql1;->d:LF82;

    const/high16 v6, 0x80000

    and-int v6, p14, v6

    if-eqz v6, :cond_8

    iget-object v0, v0, LF92;->c:LVo1;

    goto :goto_8

    :cond_8
    move-object/from16 v0, p12

    :goto_8
    const/high16 v6, 0x100000

    and-int v6, p14, v6

    if-eqz v6, :cond_9

    iget-object v6, v1, Lql1;->f:LrO0;

    move-object/from16 v28, v6

    goto :goto_9

    :cond_9
    move-object/from16 v28, p13

    :goto_9
    iget v6, v1, Lql1;->g:I

    move-object/from16 p5, v5

    iget v5, v1, Lql1;->h:I

    iget-object v1, v1, Lql1;->i:Ln92;

    move-object/from16 p10, v1

    new-instance v1, LF92;

    move/from16 v19, v6

    new-instance v6, LPX1;

    move/from16 p9, v5

    iget-object v5, v4, LPX1;->a:LD82;

    move-object/from16 p0, v6

    invoke-interface {v5}, LD82;->b()J

    move-result-wide v5

    invoke-static {v2, v3, v5, v6}, Lzz;->c(JJ)Z

    move-result v5

    if-eqz v5, :cond_a

    iget-object v2, v4, LPX1;->a:LD82;

    goto :goto_a

    :cond_a
    const-wide/16 v4, 0x10

    cmp-long v4, v2, v4

    if-eqz v4, :cond_b

    new-instance v4, LSz;

    invoke-direct {v4, v2, v3}, LSz;-><init>(J)V

    move-object v2, v4

    goto :goto_a

    :cond_b
    sget-object v2, LC82;->a:LC82;

    :goto_a
    const/4 v3, 0x0

    if-eqz v0, :cond_c

    iget-object v4, v0, LVo1;->a:LQo1;

    move-object/from16 v24, v4

    :goto_b
    move-object v6, v7

    move-object v7, v2

    move/from16 v2, v19

    move-object/from16 v19, v6

    move-object/from16 v6, p0

    goto :goto_c

    :cond_c
    move-object/from16 v24, v3

    goto :goto_b

    :goto_c
    invoke-direct/range {v6 .. v25}, LPX1;-><init>(LD82;JLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;LQo1;LJW;)V

    new-instance v4, Lql1;

    if-eqz v0, :cond_d

    iget-object v3, v0, LVo1;->b:LBo1;

    :cond_d
    move/from16 p8, v2

    move-object/from16 p6, v3

    move-object/from16 p0, v4

    move-wide/from16 p3, v26

    move-object/from16 p7, v28

    invoke-direct/range {p0 .. p10}, Lql1;-><init>(IIJLF82;LBo1;LrO0;IILn92;)V

    move-object/from16 v2, p0

    invoke-direct {v1, v6, v2, v0}, LF92;-><init>(LPX1;Lql1;LVo1;)V

    return-object v1
.end method

.method public static e(LF92;JJLIb0;JJLv72;IJLrO0;LVo1;I)LF92;
    .locals 30

    move-object/from16 v0, p0

    move/from16 v1, p16

    and-int/lit8 v2, v1, 0x2

    if-eqz v2, :cond_0

    sget-wide v2, LM92;->c:J

    move-wide v9, v2

    goto :goto_0

    :cond_0
    move-wide/from16 v9, p3

    :goto_0
    and-int/lit8 v2, v1, 0x20

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    move-object v14, v3

    goto :goto_1

    :cond_1
    move-object/from16 v14, p5

    :goto_1
    and-int/lit16 v2, v1, 0x80

    if-eqz v2, :cond_2

    sget-wide v4, LM92;->c:J

    move-wide/from16 v16, v4

    goto :goto_2

    :cond_2
    move-wide/from16 v16, p6

    :goto_2
    and-int/lit16 v2, v1, 0x800

    if-eqz v2, :cond_3

    sget-wide v4, Lzz;->g:J

    move-wide/from16 v21, v4

    goto :goto_3

    :cond_3
    move-wide/from16 v21, p8

    :goto_3
    and-int/lit16 v2, v1, 0x1000

    if-eqz v2, :cond_4

    move-object/from16 v23, v3

    goto :goto_4

    :cond_4
    move-object/from16 v23, p10

    :goto_4
    const v2, 0x8000

    and-int/2addr v2, v1

    if-eqz v2, :cond_5

    const/4 v2, 0x0

    goto :goto_5

    :cond_5
    move/from16 v2, p11

    :goto_5
    const/high16 v4, 0x20000

    and-int/2addr v4, v1

    if-eqz v4, :cond_6

    sget-wide v4, LM92;->c:J

    move-wide/from16 v27, v4

    goto :goto_6

    :cond_6
    move-wide/from16 v27, p12

    :goto_6
    const/high16 v4, 0x80000

    and-int/2addr v4, v1

    if-eqz v4, :cond_7

    move-object/from16 v29, v3

    goto :goto_7

    :cond_7
    move-object/from16 v29, p14

    :goto_7
    const/high16 v4, 0x400000

    and-int/2addr v1, v4

    if-eqz v1, :cond_8

    move-object v1, v3

    goto :goto_8

    :cond_8
    move-object/from16 v1, p15

    :goto_8
    iget-object v4, v0, LF92;->a:LPX1;

    if-eqz v1, :cond_9

    iget-object v5, v1, LVo1;->a:LQo1;

    move-object/from16 v25, v5

    goto :goto_9

    :cond_9
    move-object/from16 v25, v3

    :goto_9
    const/4 v7, 0x0

    const/high16 v8, 0x7fc00000    # Float.NaN

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v24, 0x0

    const/16 v26, 0x0

    move-wide/from16 v5, p1

    invoke-static/range {v4 .. v26}, LQX1;->a(LPX1;JLRq;FJLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;LQo1;LJW;)LPX1;

    move-result-object v4

    iget-object v5, v0, LF92;->b:Lql1;

    if-eqz v1, :cond_a

    iget-object v3, v1, LVo1;->b:LBo1;

    :cond_a
    const/4 v1, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move/from16 p3, v1

    move/from16 p2, v2

    move-object/from16 p7, v3

    move-object/from16 p1, v5

    move-object/from16 p6, v6

    move/from16 p9, v7

    move/from16 p10, v8

    move-object/from16 p11, v9

    move-wide/from16 p4, v27

    move-object/from16 p8, v29

    invoke-static/range {p1 .. p11}, Lrl1;->a(Lql1;IIJLF82;LBo1;LrO0;IILn92;)Lql1;

    move-result-object v1

    iget-object v2, v0, LF92;->a:LPX1;

    if-ne v2, v4, :cond_b

    iget-object v2, v0, LF92;->b:Lql1;

    if-ne v2, v1, :cond_b

    return-object v0

    :cond_b
    new-instance v0, LF92;

    invoke-direct {v0, v4, v1}, LF92;-><init>(LPX1;Lql1;)V

    return-object v0
.end method


# virtual methods
.method public final b()J
    .locals 2

    iget-object v0, p0, LF92;->a:LPX1;

    iget-object v0, v0, LPX1;->a:LD82;

    invoke-interface {v0}, LD82;->b()J

    move-result-wide v0

    return-wide v0
.end method

.method public final c(LF92;)Z
    .locals 2

    if-eq p0, p1, :cond_1

    iget-object v0, p0, LF92;->b:Lql1;

    iget-object v1, p1, LF92;->b:Lql1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LF92;->a:LPX1;

    iget-object p1, p1, LF92;->a:LPX1;

    invoke-virtual {v0, p1}, LPX1;->a(LPX1;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final d(LF92;)LF92;
    .locals 3

    if-eqz p1, :cond_1

    sget-object v0, LF92;->d:LF92;

    invoke-virtual {p1, v0}, LF92;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LF92;

    iget-object v1, p0, LF92;->a:LPX1;

    iget-object v2, p1, LF92;->a:LPX1;

    invoke-virtual {v1, v2}, LPX1;->c(LPX1;)LPX1;

    move-result-object v1

    iget-object v2, p0, LF92;->b:Lql1;

    iget-object p1, p1, LF92;->b:Lql1;

    invoke-virtual {v2, p1}, Lql1;->a(Lql1;)Lql1;

    move-result-object p1

    invoke-direct {v0, v1, p1}, LF92;-><init>(LPX1;Lql1;)V

    return-object v0

    :cond_1
    :goto_0
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LF92;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LF92;

    iget-object v1, p1, LF92;->a:LPX1;

    iget-object v3, p0, LF92;->a:LPX1;

    invoke-static {v3, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LF92;->b:Lql1;

    iget-object v3, p1, LF92;->b:Lql1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, LF92;->c:LVo1;

    iget-object p1, p1, LF92;->c:LVo1;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LF92;->a:LPX1;

    invoke-virtual {v0}, LPX1;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LF92;->b:Lql1;

    invoke-virtual {v1}, Lql1;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, LF92;->c:LVo1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LVo1;->hashCode()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "TextStyle(color="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LF92;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lzz;->i(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", brush="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LF92;->a:LPX1;

    iget-object v2, v1, LPX1;->a:LD82;

    invoke-interface {v2}, LD82;->c()LRq;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", alpha="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->a:LD82;

    invoke-interface {v2}, LD82;->a()F

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, ", fontSize="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v1, LPX1;->b:J

    invoke-static {v2, v3}, LM92;->e(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontWeight="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->c:Loc0;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontStyle="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->d:Lhc0;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontSynthesis="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->e:Lic0;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontFamily="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->f:LIb0;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontFeatureSettings="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->g:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", letterSpacing="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v1, LPX1;->h:J

    invoke-static {v2, v3}, LM92;->e(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", baselineShift="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->i:LUm;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", textGeometricTransform="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->j:LE82;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", localeList="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->k:LJQ0;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", background="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v1, LPX1;->l:J

    const-string v4, ", textDecoration="

    invoke-static {v2, v3, v4, v0}, LGD0;->r(JLjava/lang/String;Ljava/lang/StringBuilder;)V

    iget-object v2, v1, LPX1;->m:Lv72;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", shadow="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LPX1;->n:LsS1;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", drawStyle="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, LPX1;->p:LJW;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", textAlign="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LF92;->b:Lql1;

    iget v2, v1, Lql1;->a:I

    invoke-static {v2}, LJ62;->a(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", textDirection="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v1, Lql1;->b:I

    invoke-static {v2}, Lz72;->a(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", lineHeight="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v1, Lql1;->c:J

    invoke-static {v2, v3}, LM92;->e(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", textIndent="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, Lql1;->d:LF82;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", platformStyle="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, LF92;->c:LVo1;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", lineHeightStyle="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, Lql1;->f:LrO0;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", lineBreak="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v1, Lql1;->g:I

    invoke-static {v2}, LmO0;->a(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", hyphens="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v1, Lql1;->h:I

    invoke-static {v2}, LIl0;->a(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", textMotion="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lql1;->i:Ln92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
