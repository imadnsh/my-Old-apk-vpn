.class public abstract LLD1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lu80;

.field public static final b:Lu80;

.field public static final c:Lu80;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-wide v0, Li30;->g:J

    new-instance v2, Lu80;

    invoke-direct {v2, v0, v1}, Lu80;-><init>(J)V

    sput-object v2, LLD1;->a:Lu80;

    sget-wide v0, Li30;->e:J

    new-instance v2, Lu80;

    invoke-direct {v2, v0, v1}, Lu80;-><init>(J)V

    sput-object v2, LLD1;->b:Lu80;

    sget-wide v0, Li30;->d:J

    new-instance v2, Lu80;

    invoke-direct {v2, v0, v1}, Lu80;-><init>(J)V

    sput-object v2, LLD1;->c:Lu80;

    return-void
.end method

.method public static final a(FLjava/lang/String;LXB;I)V
    .locals 6

    move-object v3, p2

    check-cast v3, LfC;

    const p2, 0x4bfea1bf    # 3.3375102E7f

    invoke-virtual {v3, p2}, LfC;->a0(I)LfC;

    invoke-virtual {v3, p0}, LfC;->c(F)Z

    move-result p2

    const/4 v0, 0x2

    if-eqz p2, :cond_0

    const/4 p2, 0x4

    goto :goto_0

    :cond_0
    move p2, v0

    :goto_0
    or-int/2addr p2, p3

    invoke-virtual {v3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr p2, v1

    and-int/lit8 v1, p2, 0x13

    const/16 v2, 0x12

    const/4 v4, 0x1

    if-eq v1, v2, :cond_2

    move v1, v4

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    and-int/2addr p2, v4

    invoke-virtual {v3, p2, v1}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-static {p0}, LsC2;->U(F)Lfh0;

    move-result-object p2

    new-instance v1, LCa;

    const v2, 0x7f080292

    invoke-direct {v1, v2}, LCa;-><init>(I)V

    invoke-static {p2, v1}, LH02;->h(Lfh0;LCa;)Lfh0;

    move-result-object p2

    int-to-float v0, v0

    div-float v0, p0, v0

    invoke-static {p2, v0}, Lbv2;->p(Lfh0;F)Lfh0;

    move-result-object p2

    const-string v0, "app://route/Games?filter=A_Z"

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, LLs2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LLs2;->b(Ljava/lang/String;)LKZ1;

    move-result-object v0

    invoke-static {p2, v0}, LLV1;->m(Lfh0;LKZ1;)Lfh0;

    move-result-object v0

    sget-object v2, Lbv2;->a:LwB;

    const/16 v4, 0x180

    const/4 v5, 0x0

    sget-object v1, Lo7;->f:Lo7;

    invoke-static/range {v0 .. v5}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_3

    :cond_3
    invoke-virtual {v3}, LfC;->R()V

    :goto_3
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_4

    new-instance v0, LGD1;

    invoke-direct {v0, p0, p1, p3}, LGD1;-><init>(FLjava/lang/String;I)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_4
    return-void
.end method

.method public static final b(LNs2;FLandroid/graphics/Bitmap;Ljava/lang/String;LXB;I)V
    .locals 10

    move-object v3, p4

    check-cast v3, LfC;

    const p4, 0x3afd41df    # 0.0019321999f

    invoke-virtual {v3, p4}, LfC;->a0(I)LfC;

    invoke-virtual {v3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p4

    const/4 v0, 0x2

    if-eqz p4, :cond_0

    const/4 p4, 0x4

    goto :goto_0

    :cond_0
    move p4, v0

    :goto_0
    or-int/2addr p4, p5

    invoke-virtual {v3, p1}, LfC;->c(F)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr p4, v1

    invoke-virtual {v3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x100

    goto :goto_2

    :cond_2
    const/16 v1, 0x80

    :goto_2
    or-int/2addr p4, v1

    invoke-virtual {v3, p3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x800

    goto :goto_3

    :cond_3
    const/16 v1, 0x400

    :goto_3
    or-int/2addr p4, v1

    and-int/lit16 v1, p4, 0x493

    const/16 v2, 0x492

    const/4 v4, 0x1

    if-eq v1, v2, :cond_4

    move v1, v4

    goto :goto_4

    :cond_4
    const/4 v1, 0x0

    :goto_4
    and-int/2addr p4, v4

    invoke-virtual {v3, p4, v1}, LfC;->O(IZ)Z

    move-result p4

    if-eqz p4, :cond_5

    int-to-float v6, v0

    const p4, 0x3d4ccccd    # 0.05f

    mul-float/2addr p4, p1

    const/4 v0, 0x5

    int-to-float v0, v0

    invoke-static {p4, v6, v0}, Lfk0;->q(FFF)F

    move-result p4

    add-float/2addr p4, v6

    mul-float/2addr p4, v6

    sub-float v7, p1, p4

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object p4

    new-instance v0, LCa;

    const v1, 0x7f080299

    invoke-direct {v0, v1}, LCa;-><init>(I)V

    invoke-static {p4, v0}, LH02;->h(Lfh0;LCa;)Lfh0;

    move-result-object p4

    iget-object v0, p0, LNs2;->a:Ljava/lang/String;

    const-string v1, "app://game?packageName="

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, p3, v1}, LLs2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LLs2;->b(Ljava/lang/String;)LKZ1;

    move-result-object v0

    invoke-static {p4, v0}, LLV1;->m(Lfh0;LKZ1;)Lfh0;

    move-result-object v0

    new-instance v4, LHD1;

    move-object v9, p0

    move v5, p1

    move-object v8, p2

    invoke-direct/range {v4 .. v9}, LHD1;-><init>(FFFLandroid/graphics/Bitmap;LNs2;)V

    move p2, v5

    move-object p1, v9

    const p0, -0x7dd4f243

    invoke-static {p0, v4, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v4, 0x180

    const/4 v5, 0x0

    sget-object v1, Lo7;->f:Lo7;

    invoke-static/range {v0 .. v5}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_5

    :cond_5
    move-object v8, p2

    move p2, p1

    move-object p1, p0

    invoke-virtual {v3}, LfC;->R()V

    :goto_5
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance p0, LFD1;

    move-object p4, p3

    move-object p3, v8

    invoke-direct/range {p0 .. p5}, LFD1;-><init>(LNs2;FLandroid/graphics/Bitmap;Ljava/lang/String;I)V

    iput-object p0, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final c(LlK1;Ljava/lang/String;LwB;LXB;I)V
    .locals 7

    move-object v4, p3

    check-cast v4, LfC;

    const p3, -0x3ad5c957

    invoke-virtual {v4, p3}, LfC;->a0(I)LfC;

    and-int/lit8 p3, p4, 0x6

    if-nez p3, :cond_1

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    const/4 p3, 0x4

    goto :goto_0

    :cond_0
    const/4 p3, 0x2

    :goto_0
    or-int/2addr p3, p4

    goto :goto_1

    :cond_1
    move p3, p4

    :goto_1
    and-int/lit8 v0, p4, 0x30

    if-nez v0, :cond_3

    invoke-virtual {v4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v0, 0x20

    goto :goto_2

    :cond_2
    const/16 v0, 0x10

    :goto_2
    or-int/2addr p3, v0

    :cond_3
    and-int/lit16 v0, p4, 0x180

    if-nez v0, :cond_5

    invoke-virtual {v4, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/16 v0, 0x100

    goto :goto_3

    :cond_4
    const/16 v0, 0x80

    :goto_3
    or-int/2addr p3, v0

    :cond_5
    and-int/lit16 v0, p3, 0x93

    const/16 v1, 0x92

    const/4 v2, 0x1

    if-eq v0, v1, :cond_6

    move v0, v2

    goto :goto_4

    :cond_6
    const/4 v0, 0x0

    :goto_4
    and-int/2addr p3, v2

    invoke-virtual {v4, p3, v0}, LfC;->O(IZ)Z

    move-result p3

    if-eqz p3, :cond_7

    invoke-virtual {p0}, LlK1;->a()Lfh0;

    move-result-object v0

    new-instance p3, LqF;

    const/4 v1, 0x5

    invoke-direct {p3, v1, p2, p1}, LqF;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const v1, -0x72db97e1

    invoke-static {v1, p3, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0xc00

    const/4 v6, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static/range {v0 .. v6}, LLV1;->c(Lfh0;IILwB;LXB;II)V

    goto :goto_5

    :cond_7
    invoke-virtual {v4}, LfC;->R()V

    :goto_5
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_8

    new-instance v0, LKa;

    const/16 v5, 0x9

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LKa;-><init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method

.method public static final d(LJs2;Ljava/util/Map;ZLjava/lang/String;LXB;I)V
    .locals 7

    move-object v4, p4

    check-cast v4, LfC;

    const p4, -0xb83b7f6

    invoke-virtual {v4, p4}, LfC;->a0(I)LfC;

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_0

    const/4 p4, 0x4

    goto :goto_0

    :cond_0
    const/4 p4, 0x2

    :goto_0
    or-int/2addr p4, p5

    invoke-virtual {v4, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, 0x20

    goto :goto_1

    :cond_1
    const/16 v0, 0x10

    :goto_1
    or-int/2addr p4, v0

    and-int/lit16 v0, p4, 0x493

    const/16 v1, 0x492

    const/4 v6, 0x0

    if-eq v0, v1, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    move v0, v6

    :goto_2
    and-int/lit8 v1, p4, 0x1

    invoke-virtual {v4, v1, v0}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_9

    new-instance v2, LAh0;

    if-eqz p0, :cond_3

    iget-object v0, p0, LJs2;->i:Ljava/util/Map;

    if-nez v0, :cond_4

    :cond_3
    sget-object v0, Lt00;->a:Lt00;

    :cond_4
    invoke-direct {v2, v0}, LAh0;-><init>(Ljava/util/Map;)V

    if-eqz p0, :cond_5

    iget-boolean v0, p0, LJs2;->a:Z

    if-nez v0, :cond_5

    const p4, -0x397576f5

    invoke-virtual {v4, p4}, LfC;->Y(I)V

    invoke-static {v2, v4, v6}, LHs2;->a(LAh0;LXB;I)V

    invoke-virtual {v4, v6}, LfC;->p(Z)V

    move-object v1, p1

    move-object v3, p3

    goto :goto_4

    :cond_5
    if-eqz p0, :cond_6

    iget-object v0, p0, LJs2;->c:Ljava/util/List;

    iget-boolean v1, p0, LJs2;->b:Z

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_7

    :cond_6
    move-object v1, p1

    move-object v3, p3

    goto :goto_3

    :cond_7
    if-eqz p2, :cond_8

    const v1, -0x397563b6

    invoke-virtual {v4, v1}, LfC;->Y(I)V

    and-int/lit16 v5, p4, 0x1c70

    move-object v1, p1

    move-object v3, p3

    invoke-static/range {v0 .. v5}, LLD1;->f(Ljava/util/List;Ljava/util/Map;LAh0;Ljava/lang/String;LXB;I)V

    invoke-virtual {v4, v6}, LfC;->p(Z)V

    goto :goto_4

    :cond_8
    move-object v1, p1

    move-object v3, p3

    const p1, -0x39755997

    invoke-virtual {v4, p1}, LfC;->Y(I)V

    and-int/lit16 v5, p4, 0x1c70

    invoke-static/range {v0 .. v5}, LLD1;->g(Ljava/util/List;Ljava/util/Map;LAh0;Ljava/lang/String;LXB;I)V

    invoke-virtual {v4, v6}, LfC;->p(Z)V

    goto :goto_4

    :goto_3
    const p1, -0x3975697c

    invoke-virtual {v4, p1}, LfC;->Y(I)V

    invoke-static {v2, v4, v6}, LLD1;->e(LAh0;LXB;I)V

    invoke-virtual {v4, v6}, LfC;->p(Z)V

    goto :goto_4

    :cond_9
    move-object v1, p1

    move-object v3, p3

    invoke-virtual {v4}, LfC;->R()V

    :goto_4
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_a

    move-object p1, p0

    new-instance p0, LID1;

    move p3, p2

    move-object p2, v1

    move-object p4, v3

    invoke-direct/range {p0 .. p5}, LID1;-><init>(LJs2;Ljava/util/Map;ZLjava/lang/String;I)V

    iput-object p0, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public static final e(LAh0;LXB;I)V
    .locals 7

    move-object v4, p1

    check-cast v4, LfC;

    const p1, -0x108b84ea

    invoke-virtual {v4, p1}, LfC;->a0(I)LfC;

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    or-int/2addr p1, p2

    and-int/lit8 v1, p1, 0x3

    const/4 v2, 0x1

    if-eq v1, v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    and-int/2addr p1, v2

    invoke-virtual {v4, p1, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_2

    sget-object p1, Ldh0;->a:Ldh0;

    invoke-static {p1}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object p1

    const/16 v0, 0x10

    int-to-float v0, v0

    invoke-static {p1, v0}, Lqh2;->g0(Lfh0;F)Lfh0;

    move-result-object v0

    new-instance p1, LkJ;

    const/4 v1, 0x1

    invoke-direct {p1, p0, v1}, LkJ;-><init>(LAh0;I)V

    const v1, -0x4046de20

    invoke-static {v1, p1, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0xc00

    const/4 v6, 0x0

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-static/range {v0 .. v6}, LLV1;->c(Lfh0;IILwB;LXB;II)V

    goto :goto_2

    :cond_2
    invoke-virtual {v4}, LfC;->R()V

    :goto_2
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_3

    new-instance v0, LqJ;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p2, v1}, LqJ;-><init>(LAh0;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_3
    return-void
.end method

.method public static final f(Ljava/util/List;Ljava/util/Map;LAh0;Ljava/lang/String;LXB;I)V
    .locals 13

    move-object/from16 v4, p4

    check-cast v4, LfC;

    const v0, 0x3c975325

    invoke-virtual {v4, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x4

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int v0, p5, v0

    invoke-virtual {v4, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    const/16 v5, 0x10

    if-eqz v3, :cond_1

    const/16 v3, 0x20

    goto :goto_1

    :cond_1
    move v3, v5

    :goto_1
    or-int/2addr v0, v3

    invoke-virtual {v4, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x100

    goto :goto_2

    :cond_2
    const/16 v3, 0x80

    :goto_2
    or-int/2addr v0, v3

    and-int/lit16 v3, v0, 0x493

    const/16 v6, 0x492

    const/4 v8, 0x1

    if-eq v3, v6, :cond_3

    move v3, v8

    goto :goto_3

    :cond_3
    const/4 v3, 0x0

    :goto_3
    and-int/2addr v0, v8

    invoke-virtual {v4, v0, v3}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, LRC;->a:LD02;

    invoke-virtual {v4, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJV;

    iget-wide v8, v0, LJV;->a:J

    invoke-static {v8, v9}, LJV;->b(J)F

    move-result v0

    int-to-float v3, v5

    int-to-float v1, v1

    mul-float/2addr v1, v3

    sub-float/2addr v0, v1

    int-to-float v1, v2

    div-float/2addr v0, v1

    const/16 v1, 0x2c

    int-to-float v1, v1

    const/16 v2, 0x56

    int-to-float v2, v2

    invoke-static {v0, v1, v2}, Lfk0;->q(FFF)F

    move-result v0

    const v2, 0x3f5c28f6    # 0.86f

    mul-float/2addr v0, v2

    const/16 v2, 0x42

    int-to-float v2, v2

    invoke-static {v0, v1, v2}, Lfk0;->q(FFF)F

    move-result v9

    move-object v0, p0

    check-cast v0, Ljava/lang/Iterable;

    const/4 v1, 0x3

    invoke-static {v0, v1}, Ltz;->p1(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v8

    sget-object v0, Ldh0;->a:Ldh0;

    invoke-static {v0}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object v0

    new-instance v1, Lpk1;

    invoke-static {v3}, Lqh2;->r0(F)Llk1;

    move-result-object v2

    invoke-static {v3}, Lqh2;->r0(F)Llk1;

    move-result-object v5

    invoke-static {v3}, Lqh2;->r0(F)Llk1;

    move-result-object v6

    invoke-static {v3}, Lqh2;->r0(F)Llk1;

    move-result-object v3

    invoke-direct {v1, v2, v5, v6, v3}, Lpk1;-><init>(Llk1;Llk1;Llk1;Llk1;)V

    invoke-interface {v0, v1}, Lfh0;->b(Lfh0;)Lfh0;

    move-result-object v0

    new-instance v6, LJD1;

    const/4 v12, 0x1

    move-object v10, p1

    move-object v7, p2

    move-object/from16 v11, p3

    invoke-direct/range {v6 .. v12}, LJD1;-><init>(LAh0;Ljava/util/List;FLjava/util/Map;Ljava/lang/String;I)V

    const v1, 0x308fd99b

    invoke-static {v1, v6, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0xc00

    const/4 v6, 0x6

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static/range {v0 .. v6}, LLV1;->c(Lfh0;IILwB;LXB;II)V

    goto :goto_4

    :cond_4
    invoke-virtual {v4}, LfC;->R()V

    :goto_4
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v6, LKD1;

    const/4 v12, 0x1

    move-object v7, p0

    move-object v8, p1

    move-object v9, p2

    move-object/from16 v10, p3

    move/from16 v11, p5

    invoke-direct/range {v6 .. v12}, LKD1;-><init>(Ljava/util/List;Ljava/util/Map;LAh0;Ljava/lang/String;II)V

    iput-object v6, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method

.method public static final g(Ljava/util/List;Ljava/util/Map;LAh0;Ljava/lang/String;LXB;I)V
    .locals 12

    move-object/from16 v4, p4

    check-cast v4, LfC;

    const v0, -0x746c840f

    invoke-virtual {v4, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int v0, p5, v0

    invoke-virtual {v4, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/16 v2, 0x20

    goto :goto_1

    :cond_1
    const/16 v2, 0x10

    :goto_1
    or-int/2addr v0, v2

    invoke-virtual {v4, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x100

    goto :goto_2

    :cond_2
    const/16 v2, 0x80

    :goto_2
    or-int/2addr v0, v2

    and-int/lit16 v2, v0, 0x493

    const/16 v3, 0x492

    const/4 v5, 0x1

    if-eq v2, v3, :cond_3

    move v2, v5

    goto :goto_3

    :cond_3
    const/4 v2, 0x0

    :goto_3
    and-int/2addr v0, v5

    invoke-virtual {v4, v0, v2}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, LRC;->a:LD02;

    invoke-virtual {v4, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJV;

    iget-wide v2, v0, LJV;->a:J

    invoke-static {v2, v3}, LJV;->b(J)F

    move-result v0

    const/16 v2, 0x12

    int-to-float v2, v2

    const/16 v3, 0xa

    int-to-float v3, v3

    int-to-float v5, v1

    mul-float v7, v2, v5

    sub-float/2addr v0, v7

    sub-float/2addr v0, v3

    div-float/2addr v0, v5

    const/16 v3, 0x2c

    int-to-float v3, v3

    const/16 v5, 0x3a

    int-to-float v5, v5

    invoke-static {v0, v3, v5}, Lfk0;->q(FFF)F

    move-result v8

    move-object v0, p0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, v1}, Ltz;->p1(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v7

    sget-object v0, Ldh0;->a:Ldh0;

    invoke-static {v0}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object v0

    invoke-static {v0, v2}, Lqh2;->g0(Lfh0;F)Lfh0;

    move-result-object v0

    new-instance v5, LJD1;

    const/4 v11, 0x0

    move-object v9, p1

    move-object v6, p2

    move-object v10, p3

    invoke-direct/range {v5 .. v11}, LJD1;-><init>(LAh0;Ljava/util/List;FLjava/util/Map;Ljava/lang/String;I)V

    const v1, 0x1fd54ebb

    invoke-static {v1, v5, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0xc00

    const/4 v6, 0x6

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static/range {v0 .. v6}, LLV1;->c(Lfh0;IILwB;LXB;II)V

    goto :goto_4

    :cond_4
    invoke-virtual {v4}, LfC;->R()V

    :goto_4
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v5, LKD1;

    const/4 v11, 0x0

    move-object v6, p0

    move-object v7, p1

    move-object v8, p2

    move-object v9, p3

    move/from16 v10, p5

    invoke-direct/range {v5 .. v11}, LKD1;-><init>(Ljava/util/List;Ljava/util/Map;LAh0;Ljava/lang/String;II)V

    iput-object v5, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method

.method public static final h(Landroid/content/Context;LJs2;)Ljava/util/Map;
    .locals 5

    if-eqz p1, :cond_4

    iget-object p1, p1, LJs2;->c:Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    const/16 v0, 0xa

    invoke-static {p1, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, LgW0;->e0(I)I

    move-result v0

    const/16 v1, 0x10

    if-ge v0, v1, :cond_0

    move v0, v1

    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LNs2;

    iget-object v0, v0, LNs2;->a:Ljava/lang/String;

    const-string v2, "ctx"

    invoke-static {p0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, v0}, LSs2;->b(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_1

    goto :goto_3

    :cond_1
    :try_start_0
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v2

    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    :goto_1
    instance-of v3, v2, LiI1;

    if-eqz v3, :cond_2

    goto :goto_2

    :cond_2
    move-object v4, v2

    :goto_2
    check-cast v4, Landroid/graphics/Bitmap;

    :goto_3
    invoke-interface {v1, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    return-object v1

    :cond_4
    sget-object p0, Lt00;->a:Lt00;

    return-object p0
.end method

.method public static final i()Lfh0;
    .locals 3

    sget-object v0, Ldh0;->a:Ldh0;

    invoke-static {v0}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object v0

    new-instance v1, LCa;

    const v2, 0x7f080294

    invoke-direct {v1, v2}, LCa;-><init>(I)V

    invoke-static {v0, v1}, LH02;->h(Lfh0;LCa;)Lfh0;

    move-result-object v0

    const/16 v1, 0x16

    int-to-float v1, v1

    invoke-static {v0, v1}, Lbv2;->p(Lfh0;F)Lfh0;

    move-result-object v0

    return-object v0
.end method
