.class public final LRV1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, LcW1;->e:F

    invoke-static {}, Lka;->a()Lia;

    return-void
.end method

.method public static a(LXB;)LPV1;
    .locals 1

    sget-object v0, LMz;->a:LD02;

    check-cast p0, LfC;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LKz;

    invoke-static {p0}, LRV1;->b(LKz;)LPV1;

    move-result-object p0

    return-object p0
.end method

.method public static b(LKz;)LPV1;
    .locals 28

    move-object/from16 v0, p0

    iget-object v1, v0, LKz;->N:LPV1;

    if-nez v1, :cond_0

    new-instance v2, LPV1;

    sget v1, LcW1;->a:F

    const/16 v1, 0x1a

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v3

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v5

    const/16 v7, 0x20

    invoke-static {v0, v7}, LMz;->b(LKz;I)J

    move-result-wide v8

    invoke-static {v0, v7}, LMz;->b(LKz;I)J

    move-result-wide v10

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v12

    const/16 v1, 0x12

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v14

    const v7, 0x3ec28f5c    # 0.38f

    invoke-static {v7, v14, v15}, Lzz;->b(FJ)J

    move-result-wide v14

    move-wide/from16 v16, v8

    iget-wide v7, v0, LKz;->p:J

    invoke-static {v14, v15, v7, v8}, LyB2;->m(JJ)J

    move-result-wide v7

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v14

    const v9, 0x3ec28f5c    # 0.38f

    invoke-static {v9, v14, v15}, Lzz;->b(FJ)J

    move-result-wide v14

    move-wide/from16 v18, v10

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v9

    const v11, 0x3df5c28f    # 0.12f

    invoke-static {v11, v9, v10}, Lzz;->b(FJ)J

    move-result-wide v9

    move-object/from16 v21, v2

    move-wide/from16 v22, v3

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v2

    invoke-static {v11, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v2

    move-wide/from16 v24, v2

    invoke-static {v0, v1}, LMz;->b(LKz;I)J

    move-result-wide v1

    const v11, 0x3ec28f5c    # 0.38f

    invoke-static {v11, v1, v2}, Lzz;->b(FJ)J

    move-result-wide v1

    move-wide v11, v12

    move-wide/from16 v3, v22

    move-wide/from16 v26, v1

    move-object/from16 v2, v21

    move-wide/from16 v21, v26

    move-wide/from16 v26, v14

    move-wide v13, v7

    move-wide/from16 v7, v16

    move-wide/from16 v15, v26

    move-wide/from16 v26, v18

    move-wide/from16 v17, v9

    move-wide/from16 v9, v26

    move-wide/from16 v19, v24

    invoke-direct/range {v2 .. v22}, LPV1;-><init>(JJJJJJJJJJ)V

    iput-object v2, v0, LKz;->N:LPV1;

    return-object v2

    :cond_0
    return-object v1
.end method
