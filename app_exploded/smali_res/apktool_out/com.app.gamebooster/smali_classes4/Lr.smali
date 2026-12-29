.class public abstract LLr;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ltk1;

.field public static final b:F

.field public static final c:F

.field public static final d:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/16 v0, 0x18

    int-to-float v0, v0

    const/16 v1, 0x8

    int-to-float v1, v1

    new-instance v2, Ltk1;

    invoke-direct {v2, v0, v1, v0, v1}, Ltk1;-><init>(FFFF)V

    const/16 v2, 0x10

    int-to-float v2, v2

    invoke-static {v2, v1, v0, v1}, LH02;->c(FFFF)Ltk1;

    const/16 v0, 0xc

    int-to-float v0, v0

    new-instance v3, Ltk1;

    invoke-direct {v3, v0, v1, v0, v1}, Ltk1;-><init>(FFFF)V

    sput-object v3, LLr;->a:Ltk1;

    invoke-static {v0, v1, v2, v1}, LH02;->c(FFFF)Ltk1;

    const/16 v0, 0x3a

    int-to-float v0, v0

    sput v0, LLr;->b:F

    const/16 v0, 0x28

    int-to-float v0, v0

    sput v0, LLr;->c:F

    sget v0, LJ70;->a:I

    sput v1, LLr;->d:F

    return-void
.end method

.method public static a(LKz;)LKr;
    .locals 10

    iget-object v0, p0, LKz;->K:LKr;

    if-nez v0, :cond_0

    new-instance v1, LKr;

    sget-wide v2, Lzz;->f:J

    const/16 v0, 0x1a

    invoke-static {p0, v0}, LMz;->b(LKz;I)J

    move-result-wide v4

    const/16 v0, 0x12

    invoke-static {p0, v0}, LMz;->b(LKz;I)J

    move-result-wide v6

    const v0, 0x3ec28f5c    # 0.38f

    invoke-static {v0, v6, v7}, Lzz;->b(FJ)J

    move-result-wide v8

    move-wide v6, v2

    invoke-direct/range {v1 .. v9}, LKr;-><init>(JJJJ)V

    iput-object v1, p0, LKz;->K:LKr;

    return-object v1

    :cond_0
    return-object v0
.end method

.method public static b(JJLXB;I)LKr;
    .locals 16

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    sget-wide v0, Lzz;->g:J

    goto :goto_0

    :cond_0
    move-wide/from16 v0, p0

    :goto_0
    sget-wide v2, Lzz;->g:J

    sget-object v4, LMz;->a:LD02;

    move-object/from16 v5, p4

    check-cast v5, LfC;

    invoke-virtual {v5, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LKz;

    invoke-static {v4}, LLr;->a(LKz;)LKr;

    move-result-object v4

    const-wide/16 v5, 0x10

    cmp-long v7, v0, v5

    if-eqz v7, :cond_1

    :goto_1
    move-wide v8, v0

    goto :goto_2

    :cond_1
    iget-wide v0, v4, LKr;->a:J

    goto :goto_1

    :goto_2
    cmp-long v0, p2, v5

    if-eqz v0, :cond_2

    move-wide/from16 v10, p2

    goto :goto_3

    :cond_2
    iget-wide v0, v4, LKr;->b:J

    move-wide v10, v0

    :goto_3
    cmp-long v0, v2, v5

    if-eqz v0, :cond_3

    move-wide v12, v2

    goto :goto_4

    :cond_3
    iget-wide v0, v4, LKr;->c:J

    move-wide v12, v0

    :goto_4
    cmp-long v0, v2, v5

    if-eqz v0, :cond_4

    :goto_5
    move-wide v14, v2

    goto :goto_6

    :cond_4
    iget-wide v2, v4, LKr;->d:J

    goto :goto_5

    :goto_6
    new-instance v7, LKr;

    invoke-direct/range {v7 .. v15}, LKr;-><init>(JJJJ)V

    return-object v7
.end method
