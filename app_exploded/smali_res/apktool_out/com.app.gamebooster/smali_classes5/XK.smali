.class public final LXK;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LXK;

.field public static final b:LBx0;

.field public static final c:F

.field public static final d:LUK;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LXK;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LXK;->a:LXK;

    new-instance v0, LBx0;

    const/16 v1, 0x834

    const/4 v2, 0x1

    const/16 v3, 0x76c

    invoke-direct {v0, v3, v1, v2}, Lzx0;-><init>(III)V

    sput-object v0, LXK;->b:LBx0;

    sget v0, LqZ;->a:F

    sput v0, LXK;->c:F

    new-instance v0, LUK;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LXK;->d:LUK;

    return-void
.end method

.method public static c(LXB;)LTK;
    .locals 143

    sget-object v0, LMz;->a:LD02;

    move-object/from16 v1, p0

    check-cast v1, LfC;

    invoke-virtual {v1, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKz;

    iget-object v2, v0, LKz;->L:LTK;

    const v3, -0x26f6618d

    invoke-virtual {v1, v3}, LfC;->Y(I)V

    if-nez v2, :cond_1

    sget v2, LOL;->a:F

    const/16 v2, 0x26

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v5

    sget v2, LOL;->s:I

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v7

    sget v2, LOL;->q:I

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v9

    sget v2, LOL;->x:I

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v11

    sget v2, LOL;->w:I

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v13

    iget-wide v3, v0, LKz;->s:J

    sget v2, LOL;->D:I

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v17

    move-wide v15, v3

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v2

    const v4, 0x3ec28f5c    # 0.38f

    invoke-static {v4, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v19

    sget v2, LOL;->o:I

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v21

    sget v3, LOL;->B:I

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v23

    move-wide/from16 v25, v5

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v5

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v5

    sget v3, LOL;->A:I

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v27

    move-wide/from16 v29, v5

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v5

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v5

    sget v3, LOL;->p:I

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v31

    move-wide/from16 v33, v5

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v5

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v5

    sget v3, LOL;->m:I

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v35

    move-wide/from16 v37, v5

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v5

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v5

    sget v3, LOL;->l:I

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v39

    move-wide/from16 v41, v5

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v5

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v5

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v43

    sget v2, LOL;->n:I

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v45

    sget v2, LOL;->v:I

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v49

    sget v2, LOL;->u:I

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v47

    sget v2, LcV;->a:F

    const/16 v2, 0x19

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v51

    sget-object v2, LBh1;->a:LBh1;

    iget-object v2, v0, LKz;->P:LF72;

    const v3, 0x5bd0a3e6

    invoke-virtual {v1, v3}, LfC;->Y(I)V

    if-nez v2, :cond_0

    new-instance v53, LF72;

    const/16 v2, 0x12

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v54

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v56

    move-wide/from16 v139, v5

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v5

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v58

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v60

    sget-wide v62, Lzz;->f:J

    const/16 v3, 0x1a

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v70

    const/4 v5, 0x2

    invoke-static {v0, v5}, LMz;->b(LKz;I)J

    move-result-wide v72

    sget-object v6, LA92;->a:LYC;

    invoke-virtual {v1, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v74, v6

    check-cast v74, Lz92;

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v75

    const/16 v6, 0x18

    invoke-static {v0, v6}, LMz;->b(LKz;I)J

    move-result-wide v77

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v3

    const v6, 0x3df5c28f    # 0.12f

    invoke-static {v6, v3, v4}, Lzz;->b(FJ)J

    move-result-wide v79

    invoke-static {v0, v5}, LMz;->b(LKz;I)J

    move-result-wide v81

    const/16 v3, 0x13

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v83

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v85

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v5

    const v4, 0x3ec28f5c    # 0.38f

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v87

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v89

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v91

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v93

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v5

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v95

    const/4 v5, 0x2

    invoke-static {v0, v5}, LMz;->b(LKz;I)J

    move-result-wide v97

    const/16 v6, 0x1a

    invoke-static {v0, v6}, LMz;->b(LKz;I)J

    move-result-wide v99

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v101

    move-wide/from16 v141, v7

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v6

    invoke-static {v4, v6, v7}, Lzz;->b(FJ)J

    move-result-wide v103

    invoke-static {v0, v5}, LMz;->b(LKz;I)J

    move-result-wide v105

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v107

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v109

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v6

    invoke-static {v4, v6, v7}, Lzz;->b(FJ)J

    move-result-wide v111

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v113

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v115

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v117

    invoke-static {v0, v2}, LMz;->b(LKz;I)J

    move-result-wide v6

    invoke-static {v4, v6, v7}, Lzz;->b(FJ)J

    move-result-wide v119

    invoke-static {v0, v5}, LMz;->b(LKz;I)J

    move-result-wide v121

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v123

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v125

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v5

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v127

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v129

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v131

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v133

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v5

    invoke-static {v4, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v135

    invoke-static {v0, v3}, LMz;->b(LKz;I)J

    move-result-wide v137

    move-wide/from16 v64, v62

    move-wide/from16 v66, v62

    move-wide/from16 v68, v62

    invoke-direct/range {v53 .. v138}, LF72;-><init>(JJJJJJJJJJLz92;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)V

    move-object/from16 v2, v53

    iput-object v2, v0, LKz;->P:LF72;

    :goto_0
    const/4 v3, 0x0

    goto :goto_1

    :cond_0
    move-wide/from16 v139, v5

    move-wide/from16 v141, v7

    move-object/from16 v53, v2

    goto :goto_0

    :goto_1
    invoke-virtual {v1, v3}, LfC;->p(Z)V

    new-instance v4, LTK;

    move-wide/from16 v5, v25

    move-wide/from16 v25, v29

    move-wide/from16 v29, v33

    move-wide/from16 v33, v37

    move-wide/from16 v37, v41

    move-wide/from16 v41, v139

    move-wide/from16 v7, v141

    invoke-direct/range {v4 .. v53}, LTK;-><init>(JJJJJJJJJJJJJJJJJJJJJJJJLF72;)V

    iput-object v4, v0, LKz;->L:LTK;

    move-object v2, v4

    goto :goto_2

    :cond_1
    const/4 v3, 0x0

    :goto_2
    invoke-virtual {v1, v3}, LfC;->p(Z)V

    return-object v2
.end method


# virtual methods
.method public final a(Ljava/lang/Long;ILbL;Lh11;LXB;I)V
    .locals 27

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v0, p5

    check-cast v0, LfC;

    const v1, 0x59937465

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    invoke-virtual {v0, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int v1, p6, v1

    invoke-virtual {v0, v3}, LfC;->d(I)Z

    move-result v5

    if-eqz v5, :cond_1

    const/16 v5, 0x20

    goto :goto_1

    :cond_1
    const/16 v5, 0x10

    :goto_1
    or-int/2addr v1, v5

    invoke-virtual {v0, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v1, v5

    and-int/lit16 v1, v1, 0x493

    const/16 v5, 0x492

    if-ne v1, v5, :cond_4

    invoke-virtual {v0}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v0}, LfC;->R()V

    move-object/from16 v1, p4

    move-object/from16 v23, v0

    goto/16 :goto_7

    :cond_4
    :goto_3
    invoke-static {v0}, Lbv2;->t(LXB;)Ljava/util/Locale;

    move-result-object v1

    const/4 v5, 0x0

    invoke-virtual {v4, v2, v1, v5}, LbL;->a(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x1

    invoke-virtual {v4, v2, v1, v7}, LbL;->a(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object v1

    const v8, 0x4479d549

    invoke-virtual {v0, v8}, LfC;->Y(I)V

    const-string v8, ""

    if-nez v1, :cond_7

    if-nez v3, :cond_5

    const v1, 0x4479f3c0

    invoke-virtual {v0, v1}, LfC;->Y(I)V

    const v1, 0x7f130160

    invoke-static {v0, v1}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    goto :goto_4

    :cond_5
    if-ne v3, v7, :cond_6

    const v1, 0x4479ff5b    # 999.9899f

    invoke-virtual {v0, v1}, LfC;->Y(I)V

    const v1, 0x7f13015b

    invoke-static {v0, v1}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    goto :goto_4

    :cond_6
    const v1, 0x4ac70951    # 6522024.5f

    invoke-virtual {v0, v1}, LfC;->Y(I)V

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    move-object v1, v8

    :cond_7
    :goto_4
    invoke-virtual {v0, v5}, LfC;->p(Z)V

    const v9, 0x447a1131    # 1000.2686f

    invoke-virtual {v0, v9}, LfC;->Y(I)V

    if-nez v6, :cond_a

    if-nez v3, :cond_8

    const v6, 0x447a1c52    # 1000.4425f

    invoke-virtual {v0, v6}, LfC;->Y(I)V

    const v6, 0x7f13015d

    invoke-static {v0, v6}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    goto :goto_5

    :cond_8
    if-ne v3, v7, :cond_9

    const v6, 0x447a2631    # 1000.59674f

    invoke-virtual {v0, v6}, LfC;->Y(I)V

    const v6, 0x7f130155

    invoke-static {v0, v6}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    goto :goto_5

    :cond_9
    const v6, 0x4acb97b1    # 6671320.5f

    invoke-virtual {v0, v6}, LfC;->Y(I)V

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    move-object v6, v8

    :cond_a
    :goto_5
    invoke-virtual {v0, v5}, LfC;->p(Z)V

    if-nez v3, :cond_b

    const v8, 0x447a3e3d    # 1000.9725f

    invoke-virtual {v0, v8}, LfC;->Y(I)V

    const v8, 0x7f13015e

    invoke-static {v0, v8}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    goto :goto_6

    :cond_b
    if-ne v3, v7, :cond_c

    const v8, 0x447a48fc

    invoke-virtual {v0, v8}, LfC;->Y(I)V

    const v8, 0x7f130156

    invoke-static {v0, v8}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    goto :goto_6

    :cond_c
    const v9, 0x4acfe811    # 6812680.5f

    invoke-virtual {v0, v9}, LfC;->Y(I)V

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    :goto_6
    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    invoke-static {v8, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_d

    sget-object v7, LWB;->a:LZ81;

    if-ne v8, v7, :cond_e

    :cond_d
    new-instance v8, La7;

    const/4 v7, 0x1

    invoke-direct {v8, v1, v7}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_e
    check-cast v8, Lkotlin/jvm/functions/Function1;

    move-object/from16 v1, p4

    invoke-static {v1, v5, v8}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v5

    const/16 v25, 0xc00

    const v26, 0x1dffc

    const-wide/16 v7, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x1

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, v6

    move-object v6, v5

    move-object/from16 v5, v23

    move-object/from16 v23, v0

    invoke-static/range {v5 .. v26}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    :goto_7
    invoke-virtual/range {v23 .. v23}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_f

    new-instance v0, Lc7;

    move/from16 v6, p6

    move-object v5, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v6}, Lc7;-><init>(LXK;Ljava/lang/Long;ILbL;Lh11;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_f
    return-void
.end method

.method public final b(Lh11;LXB;II)V
    .locals 24

    move/from16 v0, p3

    move-object/from16 v2, p2

    check-cast v2, LfC;

    const v3, 0x1383ef3b

    invoke-virtual {v2, v3}, LfC;->a0(I)LfC;

    invoke-virtual {v2, v0}, LfC;->d(I)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int v3, p4, v3

    and-int/lit8 v3, v3, 0x13

    const/16 v4, 0x12

    if-ne v3, v4, :cond_2

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, LfC;->R()V

    goto/16 :goto_2

    :cond_2
    :goto_1
    const/4 v3, 0x0

    if-nez v0, :cond_3

    const v4, 0x1839c4ec

    invoke-virtual {v2, v4}, LfC;->Y(I)V

    const v4, 0x7f130169

    invoke-static {v2, v4}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v4

    const/16 v22, 0x0

    const v23, 0x1fffc

    move-object/from16 v20, v2

    move-object v2, v4

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x30

    move v1, v3

    move-object/from16 v3, p1

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v2, v20

    invoke-virtual {v2, v1}, LfC;->p(Z)V

    goto :goto_2

    :cond_3
    move v1, v3

    const/4 v3, 0x1

    if-ne v0, v3, :cond_4

    const v3, 0x1839d4cb

    invoke-virtual {v2, v3}, LfC;->Y(I)V

    const v3, 0x7f13015c

    invoke-static {v2, v3}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v3

    const/16 v22, 0x0

    const v23, 0x1fffc

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x30

    move-object/from16 v20, v2

    move-object v2, v3

    move-object/from16 v3, p1

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v2, v20

    invoke-virtual {v2, v1}, LfC;->p(Z)V

    goto :goto_2

    :cond_4
    const v3, -0x10fdf75d

    invoke-virtual {v2, v3}, LfC;->Y(I)V

    invoke-virtual {v2, v1}, LfC;->p(Z)V

    :goto_2
    invoke-virtual {v2}, LfC;->r()LND1;

    move-result-object v1

    if-eqz v1, :cond_5

    new-instance v2, LVK;

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move/from16 v5, p4

    invoke-direct {v2, v3, v0, v4, v5}, LVK;-><init>(LXK;ILh11;I)V

    iput-object v2, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_5
    move-object/from16 v3, p0

    return-void
.end method
