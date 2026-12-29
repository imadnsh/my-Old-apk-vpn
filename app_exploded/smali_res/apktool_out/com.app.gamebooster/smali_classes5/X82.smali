.class public final LX82;
.super Lym;
.source "SourceFile"


# instance fields
.field public final D:Ljava/lang/StringBuilder;

.field public final E:Ljava/lang/StringBuilder;

.field public final F:Ljava/lang/StringBuilder;

.field public final G:Ljava/lang/StringBuilder;

.field public final H:Landroid/graphics/RectF;

.field public final I:Landroid/graphics/Matrix;

.field public final J:LCI0;

.field public final K:LCI0;

.field public final L:Ljava/util/HashMap;

.field public final M:LST0;

.field public final N:Ljava/util/ArrayList;

.field public final O:Ljava/util/ArrayList;

.field public final P:LEz;

.field public final Q:LIU0;

.field public final R:LuU0;

.field public final S:I

.field public final T:LEz;

.field public U:Lxl2;

.field public final V:LEz;

.field public W:Lxl2;

.field public final X:Ls90;

.field public Y:Lxl2;

.field public final Z:Ls90;

.field public a0:Lxl2;

.field public final b0:LEz;

.field public c0:Lxl2;

.field public d0:Lxl2;

.field public final e0:LEz;

.field public final f0:LEz;

.field public final g0:LEz;


# direct methods
.method public constructor <init>(LIU0;LKI0;)V
    .locals 4

    invoke-direct {p0, p1, p2}, Lym;-><init>(LIU0;LKI0;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, LX82;->D:Ljava/lang/StringBuilder;

    new-instance v0, Ljava/lang/StringBuilder;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, LX82;->E:Ljava/lang/StringBuilder;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, LX82;->F:Ljava/lang/StringBuilder;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, LX82;->G:Ljava/lang/StringBuilder;

    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, LX82;->H:Landroid/graphics/RectF;

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, LX82;->I:Landroid/graphics/Matrix;

    new-instance v0, LCI0;

    const/4 v2, 0x1

    const/4 v3, 0x1

    invoke-direct {v0, v3, v2}, LCI0;-><init>(II)V

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iput-object v0, p0, LX82;->J:LCI0;

    new-instance v0, LCI0;

    const/4 v2, 0x2

    invoke-direct {v0, v3, v2}, LCI0;-><init>(II)V

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iput-object v0, p0, LX82;->K:LCI0;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LX82;->L:Ljava/util/HashMap;

    new-instance v0, LST0;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, LST0;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LX82;->M:LST0;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LX82;->N:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LX82;->O:Ljava/util/ArrayList;

    iput v1, p0, LX82;->S:I

    iput-object p1, p0, LX82;->Q:LIU0;

    iget-object p1, p2, LKI0;->b:LuU0;

    iput-object p1, p0, LX82;->R:LuU0;

    iget-object p1, p2, LKI0;->q:LNb;

    new-instance v0, LEz;

    iget-object p1, p1, LA;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    invoke-direct {v0, p1, v1}, LEz;-><init>(Ljava/util/List;I)V

    iput-object v0, p0, LX82;->P:LEz;

    invoke-virtual {v0, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p0, v0}, Lym;->f(Lxm;)V

    iget-object p1, p2, LKI0;->r:LbA2;

    if-eqz p1, :cond_0

    iget-object p2, p1, LbA2;->a:Ljava/lang/Object;

    check-cast p2, LsN;

    if-eqz p2, :cond_0

    iget-object p2, p2, LsN;->b:Ljava/lang/Object;

    check-cast p2, LNb;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, LNb;->l0()Lxm;

    move-result-object p2

    move-object v0, p2

    check-cast v0, LEz;

    iput-object v0, p0, LX82;->T:LEz;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p0, p2}, Lym;->f(Lxm;)V

    :cond_0
    if-eqz p1, :cond_1

    iget-object p2, p1, LbA2;->a:Ljava/lang/Object;

    check-cast p2, LsN;

    if-eqz p2, :cond_1

    iget-object p2, p2, LsN;->c:Ljava/lang/Object;

    check-cast p2, LNb;

    if-eqz p2, :cond_1

    invoke-virtual {p2}, LNb;->l0()Lxm;

    move-result-object p2

    move-object v0, p2

    check-cast v0, LEz;

    iput-object v0, p0, LX82;->V:LEz;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p0, p2}, Lym;->f(Lxm;)V

    :cond_1
    if-eqz p1, :cond_2

    iget-object p2, p1, LbA2;->a:Ljava/lang/Object;

    check-cast p2, LsN;

    if-eqz p2, :cond_2

    iget-object p2, p2, LsN;->d:Ljava/lang/Object;

    check-cast p2, LOb;

    if-eqz p2, :cond_2

    invoke-virtual {p2}, LOb;->F0()Ls90;

    move-result-object p2

    iput-object p2, p0, LX82;->X:Ls90;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p0, p2}, Lym;->f(Lxm;)V

    :cond_2
    if-eqz p1, :cond_3

    iget-object p2, p1, LbA2;->a:Ljava/lang/Object;

    check-cast p2, LsN;

    if-eqz p2, :cond_3

    iget-object p2, p2, LsN;->e:Ljava/lang/Object;

    check-cast p2, LOb;

    if-eqz p2, :cond_3

    invoke-virtual {p2}, LOb;->F0()Ls90;

    move-result-object p2

    iput-object p2, p0, LX82;->Z:Ls90;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p0, p2}, Lym;->f(Lxm;)V

    :cond_3
    if-eqz p1, :cond_4

    iget-object p2, p1, LbA2;->a:Ljava/lang/Object;

    check-cast p2, LsN;

    if-eqz p2, :cond_4

    iget-object p2, p2, LsN;->f:Ljava/lang/Object;

    check-cast p2, LNb;

    if-eqz p2, :cond_4

    invoke-virtual {p2}, LNb;->l0()Lxm;

    move-result-object p2

    move-object v0, p2

    check-cast v0, LEz;

    iput-object v0, p0, LX82;->b0:LEz;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p0, p2}, Lym;->f(Lxm;)V

    :cond_4
    if-eqz p1, :cond_5

    iget-object p2, p1, LbA2;->b:Ljava/lang/Object;

    check-cast p2, Laa;

    if-eqz p2, :cond_5

    iget-object p2, p2, Laa;->b:Ljava/lang/Object;

    check-cast p2, LNb;

    if-eqz p2, :cond_5

    invoke-virtual {p2}, LNb;->l0()Lxm;

    move-result-object p2

    move-object v0, p2

    check-cast v0, LEz;

    iput-object v0, p0, LX82;->e0:LEz;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p0, p2}, Lym;->f(Lxm;)V

    :cond_5
    if-eqz p1, :cond_6

    iget-object p2, p1, LbA2;->b:Ljava/lang/Object;

    check-cast p2, Laa;

    if-eqz p2, :cond_6

    iget-object p2, p2, Laa;->c:Ljava/lang/Object;

    check-cast p2, LNb;

    if-eqz p2, :cond_6

    invoke-virtual {p2}, LNb;->l0()Lxm;

    move-result-object p2

    move-object v0, p2

    check-cast v0, LEz;

    iput-object v0, p0, LX82;->f0:LEz;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p0, p2}, Lym;->f(Lxm;)V

    :cond_6
    if-eqz p1, :cond_7

    iget-object p2, p1, LbA2;->b:Ljava/lang/Object;

    check-cast p2, Laa;

    if-eqz p2, :cond_7

    iget-object p2, p2, Laa;->d:Ljava/lang/Object;

    check-cast p2, LNb;

    if-eqz p2, :cond_7

    invoke-virtual {p2}, LNb;->l0()Lxm;

    move-result-object p2

    move-object v0, p2

    check-cast v0, LEz;

    iput-object v0, p0, LX82;->g0:LEz;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p0, p2}, Lym;->f(Lxm;)V

    :cond_7
    if-eqz p1, :cond_8

    iget-object p1, p1, LbA2;->b:Ljava/lang/Object;

    check-cast p1, Laa;

    if-eqz p1, :cond_8

    iget p1, p1, Laa;->a:I

    iput p1, p0, LX82;->S:I

    :cond_8
    return-void
.end method

.method public static u(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V
    .locals 8

    invoke-virtual {p1}, Landroid/graphics/Paint;->getColor()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Paint;->getStyle()Landroid/graphics/Paint$Style;

    move-result-object v0

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    if-ne v0, v1, :cond_1

    invoke-virtual {p1}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-nez v0, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x0

    move-object v2, p0

    move-object v7, p1

    move-object v1, p2

    invoke-virtual/range {v1 .. v7}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V

    return-void
.end method

.method public static v(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V
    .locals 2

    invoke-virtual {p1}, Landroid/graphics/Paint;->getColor()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Paint;->getStyle()Landroid/graphics/Paint$Style;

    move-result-object v0

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    if-ne v0, v1, :cond_1

    invoke-virtual {p1}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-nez v0, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-virtual {p2, p0, p1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method


# virtual methods
.method public final e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1

    invoke-super {p0, p1, p2, p3}, Lym;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    iget-object p2, p0, LX82;->R:LuU0;

    iget-object p3, p2, LuU0;->k:Landroid/graphics/Rect;

    invoke-virtual {p3}, Landroid/graphics/Rect;->width()I

    move-result p3

    int-to-float p3, p3

    iget-object p2, p2, LuU0;->k:Landroid/graphics/Rect;

    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    move-result p2

    int-to-float p2, p2

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p3, p2}, Landroid/graphics/RectF;->set(FFFF)V

    return-void
.end method

.method public final g(LHw0;Ljava/lang/Object;)V
    .locals 3

    invoke-super {p0, p1, p2}, Lym;->g(LHw0;Ljava/lang/Object;)V

    sget-object v0, LNU0;->a:Landroid/graphics/PointF;

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x0

    if-ne p2, v0, :cond_1

    iget-object p2, p0, LX82;->U:Lxl2;

    if-eqz p2, :cond_0

    invoke-virtual {p0, p2}, Lym;->o(Lxm;)V

    :cond_0
    new-instance p2, Lxl2;

    invoke-direct {p2, p1, v1}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, LX82;->U:Lxl2;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    iget-object p1, p0, LX82;->U:Lxl2;

    invoke-virtual {p0, p1}, Lym;->f(Lxm;)V

    return-void

    :cond_1
    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    if-ne p2, v0, :cond_3

    iget-object p2, p0, LX82;->W:Lxl2;

    if-eqz p2, :cond_2

    invoke-virtual {p0, p2}, Lym;->o(Lxm;)V

    :cond_2
    new-instance p2, Lxl2;

    invoke-direct {p2, p1, v1}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, LX82;->W:Lxl2;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    iget-object p1, p0, LX82;->W:Lxl2;

    invoke-virtual {p0, p1}, Lym;->f(Lxm;)V

    return-void

    :cond_3
    sget-object v0, LNU0;->q:Ljava/lang/Float;

    if-ne p2, v0, :cond_5

    iget-object p2, p0, LX82;->Y:Lxl2;

    if-eqz p2, :cond_4

    invoke-virtual {p0, p2}, Lym;->o(Lxm;)V

    :cond_4
    new-instance p2, Lxl2;

    invoke-direct {p2, p1, v1}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, LX82;->Y:Lxl2;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    iget-object p1, p0, LX82;->Y:Lxl2;

    invoke-virtual {p0, p1}, Lym;->f(Lxm;)V

    return-void

    :cond_5
    sget-object v0, LNU0;->r:Ljava/lang/Float;

    if-ne p2, v0, :cond_7

    iget-object p2, p0, LX82;->a0:Lxl2;

    if-eqz p2, :cond_6

    invoke-virtual {p0, p2}, Lym;->o(Lxm;)V

    :cond_6
    new-instance p2, Lxl2;

    invoke-direct {p2, p1, v1}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, LX82;->a0:Lxl2;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    iget-object p1, p0, LX82;->a0:Lxl2;

    invoke-virtual {p0, p1}, Lym;->f(Lxm;)V

    return-void

    :cond_7
    sget-object v0, LNU0;->D:Ljava/lang/Float;

    if-ne p2, v0, :cond_9

    iget-object p2, p0, LX82;->c0:Lxl2;

    if-eqz p2, :cond_8

    invoke-virtual {p0, p2}, Lym;->o(Lxm;)V

    :cond_8
    new-instance p2, Lxl2;

    invoke-direct {p2, p1, v1}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, LX82;->c0:Lxl2;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    iget-object p1, p0, LX82;->c0:Lxl2;

    invoke-virtual {p0, p1}, Lym;->f(Lxm;)V

    return-void

    :cond_9
    sget-object v0, LNU0;->K:Landroid/graphics/Typeface;

    if-ne p2, v0, :cond_b

    iget-object p2, p0, LX82;->d0:Lxl2;

    if-eqz p2, :cond_a

    invoke-virtual {p0, p2}, Lym;->o(Lxm;)V

    :cond_a
    new-instance p2, Lxl2;

    invoke-direct {p2, p1, v1}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, LX82;->d0:Lxl2;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    iget-object p1, p0, LX82;->d0:Lxl2;

    invoke-virtual {p0, p1}, Lym;->f(Lxm;)V

    return-void

    :cond_b
    sget-object v0, LNU0;->M:Ljava/lang/String;

    if-ne p2, v0, :cond_c

    iget-object p2, p0, LX82;->P:LEz;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LKU0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LnV;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, LS82;

    invoke-direct {v2, v0, p1, v1}, LS82;-><init>(LKU0;LHw0;LnV;)V

    invoke-virtual {p2, v2}, Lxm;->j(LHw0;)V

    :cond_c
    return-void
.end method

.method public final k(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V
    .locals 30

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move/from16 v8, p3

    iget-object v1, v0, LX82;->P:LEz;

    invoke-virtual {v1}, Lxm;->e()Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LnV;

    iget-object v10, v0, LX82;->R:LuU0;

    iget-object v1, v10, LuU0;->f:Ljava/util/HashMap;

    iget-object v2, v9, LnV;->b:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, LBb0;

    if-nez v3, :cond_0

    return-void

    :cond_0
    iget-object v1, v3, LBb0;->b:Ljava/lang/String;

    iget-object v11, v3, LBb0;->c:Ljava/lang/String;

    iget-object v12, v3, LBb0;->a:Ljava/lang/String;

    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    invoke-virtual/range {p1 .. p2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    const/4 v13, 0x0

    invoke-virtual {v0, v9, v8, v13}, LX82;->t(LnV;II)V

    iget-object v14, v0, LX82;->Q:LIU0;

    iget-object v2, v14, LIU0;->j:Ljava/util/Map;

    const-string v4, "\n"

    const-string v5, "\u0003"

    const-string v6, "\r"

    const-string v15, "\r\n"

    move/from16 p4, v13

    iget-object v13, v0, LX82;->Z:Ls90;

    const/high16 v16, 0x41200000    # 10.0f

    const/16 v17, 0x3

    const/high16 v18, 0x42c80000    # 100.0f

    move-object/from16 v19, v13

    iget-object v13, v0, LX82;->J:LCI0;

    move-object/from16 v20, v13

    iget-object v13, v0, LX82;->K:LCI0;

    move-object/from16 v21, v2

    const/16 v23, 0x1

    move-object/from16 v24, v13

    const/4 v13, 0x0

    if-nez v21, :cond_f

    const/16 v21, 0x2

    iget-object v2, v14, LIU0;->m:Lx72;

    if-nez v2, :cond_e

    iget-object v2, v14, LIU0;->a:LuU0;

    iget-object v2, v2, LuU0;->h:LWX1;

    iget v2, v2, LWX1;->c:I

    if-lez v2, :cond_e

    iget-object v1, v0, LX82;->c0:Lxl2;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    goto :goto_0

    :cond_1
    iget v1, v9, LnV;->c:F

    :goto_0
    div-float v1, v1, v18

    sget-object v2, Ljl2;->e:Lib;

    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [F

    aput v13, v2, p4

    aput v13, v2, v23

    sget v18, Ljl2;->f:F

    aput v18, v2, v21

    aput v18, v2, v17

    move-object/from16 v13, p2

    invoke-virtual {v13, v2}, Landroid/graphics/Matrix;->mapPoints([F)V

    aget v13, v2, v21

    aget v18, v2, p4

    sub-float v13, v13, v18

    aget v17, v2, v17

    aget v2, v2, v23

    sub-float v2, v17, v2

    move-object/from16 v25, v14

    float-to-double v13, v13

    move/from16 v18, v1

    float-to-double v1, v2

    invoke-static {v13, v14, v1, v2}, Ljava/lang/Math;->hypot(DD)D

    iget-object v1, v9, LnV;->a:Ljava/lang/String;

    invoke-virtual {v1, v15, v6}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v5, v6}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v4, v6}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v13

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v14

    iget v1, v9, LnV;->e:I

    int-to-float v1, v1

    div-float v1, v1, v16

    iget-object v2, v0, LX82;->a0:Lxl2;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    :goto_1
    add-float/2addr v1, v2

    :cond_2
    move v5, v1

    goto :goto_2

    :cond_3
    if-eqz v19, :cond_2

    invoke-virtual/range {v19 .. v19}, Lxm;->e()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_1

    :goto_2
    move/from16 v15, p4

    const/16 v22, -0x1

    :goto_3
    if-ge v15, v14, :cond_d

    invoke-interface {v13, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, v9, LnV;->m:Landroid/graphics/PointF;

    if-nez v2, :cond_4

    const/4 v2, 0x0

    goto :goto_4

    :cond_4
    iget v2, v2, Landroid/graphics/PointF;->x:F

    :goto_4
    const/4 v6, 0x1

    move/from16 v4, v18

    invoke-virtual/range {v0 .. v6}, LX82;->z(Ljava/lang/String;FLBb0;FFZ)Ljava/util/List;

    move-result-object v1

    move/from16 v2, p4

    :goto_5
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v6

    if-ge v2, v6, :cond_c

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LW82;

    move-object/from16 p2, v1

    add-int/lit8 v1, v22, 0x1

    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    move/from16 v16, v2

    iget v2, v6, LW82;->b:F

    invoke-virtual {v0, v7, v9, v1, v2}, LX82;->y(Landroid/graphics/Canvas;LnV;IF)Z

    move-result v2

    if-eqz v2, :cond_b

    iget-object v2, v6, LW82;->a:Ljava/lang/String;

    move/from16 v6, p4

    move/from16 v17, v1

    :goto_6
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v1

    if-ge v6, v1, :cond_a

    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    move-result v1

    invoke-static {v1, v12, v11}, LDb0;->a(CLjava/lang/String;Ljava/lang/String;)I

    move-result v1

    move-object/from16 v18, v2

    iget-object v2, v10, LuU0;->h:LWX1;

    invoke-virtual {v2, v1}, LWX1;->c(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDb0;

    if-nez v1, :cond_5

    move/from16 v19, v5

    move/from16 v21, v6

    move-object/from16 v23, v13

    move/from16 v26, v14

    move-object/from16 v13, v20

    move-object/from16 v2, v24

    move-object/from16 v14, v25

    goto/16 :goto_b

    :cond_5
    invoke-virtual {v0, v9, v8, v6}, LX82;->t(LnV;II)V

    iget-object v2, v0, LX82;->L:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_6

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    move/from16 v19, v5

    move/from16 v21, v6

    move-object/from16 v23, v13

    move/from16 v26, v14

    move-object/from16 v14, v25

    goto :goto_8

    :cond_6
    move/from16 v19, v5

    iget-object v5, v1, LDb0;->a:Ljava/util/ArrayList;

    move/from16 v21, v6

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    move-object/from16 v23, v13

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13, v6}, Ljava/util/ArrayList;-><init>(I)V

    move/from16 v26, v14

    move/from16 v14, p4

    :goto_7
    if-ge v14, v6, :cond_7

    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v22

    move-object/from16 v27, v5

    move-object/from16 v5, v22

    check-cast v5, LMS1;

    move/from16 v22, v6

    new-instance v6, LME;

    move/from16 v28, v14

    move-object/from16 v14, v25

    invoke-direct {v6, v14, v0, v5, v10}, LME;-><init>(LIU0;Lym;LMS1;LuU0;)V

    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v28, 0x1

    move/from16 v6, v22

    move v14, v5

    move-object/from16 v5, v27

    goto :goto_7

    :cond_7
    move-object/from16 v14, v25

    invoke-virtual {v2, v1, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v2, v13

    :goto_8
    move/from16 v5, p4

    :goto_9
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    if-ge v5, v6, :cond_9

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LME;

    invoke-virtual {v6}, LME;->d()Landroid/graphics/Path;

    move-result-object v6

    iget-object v13, v0, LX82;->H:Landroid/graphics/RectF;

    move-object/from16 v22, v2

    move/from16 v2, p4

    invoke-virtual {v6, v13, v2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    iget-object v2, v0, LX82;->I:Landroid/graphics/Matrix;

    invoke-virtual {v2}, Landroid/graphics/Matrix;->reset()V

    iget v13, v9, LnV;->g:F

    neg-float v13, v13

    invoke-static {}, Ljl2;->c()F

    move-result v25

    mul-float v13, v13, v25

    move/from16 v25, v5

    const/4 v5, 0x0

    invoke-virtual {v2, v5, v13}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    invoke-virtual {v2, v4, v4}, Landroid/graphics/Matrix;->preScale(FF)Z

    invoke-virtual {v6, v2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    iget-boolean v2, v9, LnV;->k:Z

    if-eqz v2, :cond_8

    move-object/from16 v13, v20

    invoke-static {v6, v13, v7}, LX82;->v(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    move-object/from16 v2, v24

    invoke-static {v6, v2, v7}, LX82;->v(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    goto :goto_a

    :cond_8
    move-object/from16 v13, v20

    move-object/from16 v2, v24

    invoke-static {v6, v2, v7}, LX82;->v(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    invoke-static {v6, v13, v7}, LX82;->v(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    :goto_a
    add-int/lit8 v5, v25, 0x1

    move-object/from16 v24, v2

    move-object/from16 v20, v13

    move-object/from16 v2, v22

    const/16 p4, 0x0

    goto :goto_9

    :cond_9
    move-object/from16 v13, v20

    move-object/from16 v2, v24

    iget-wide v5, v1, LDb0;->c:D

    double-to-float v1, v5

    mul-float/2addr v1, v4

    invoke-static {}, Ljl2;->c()F

    move-result v5

    mul-float/2addr v5, v1

    add-float v5, v5, v19

    const/4 v1, 0x0

    invoke-virtual {v7, v5, v1}, Landroid/graphics/Canvas;->translate(FF)V

    :goto_b
    add-int/lit8 v6, v21, 0x1

    move-object/from16 v24, v2

    move-object/from16 v20, v13

    move-object/from16 v25, v14

    move-object/from16 v2, v18

    move/from16 v5, v19

    move-object/from16 v13, v23

    move/from16 v14, v26

    const/16 p4, 0x0

    goto/16 :goto_6

    :cond_a
    :goto_c
    move/from16 v19, v5

    move-object/from16 v23, v13

    move/from16 v26, v14

    move-object/from16 v13, v20

    move-object/from16 v2, v24

    move-object/from16 v14, v25

    goto :goto_d

    :cond_b
    move/from16 v17, v1

    goto :goto_c

    :goto_d
    invoke-virtual {v7}, Landroid/graphics/Canvas;->restore()V

    add-int/lit8 v1, v16, 0x1

    move-object/from16 v24, v2

    move-object/from16 v20, v13

    move-object/from16 v25, v14

    move/from16 v22, v17

    move/from16 v5, v19

    move-object/from16 v13, v23

    move/from16 v14, v26

    const/16 p4, 0x0

    move v2, v1

    move-object/from16 v1, p2

    goto/16 :goto_5

    :cond_c
    move/from16 v19, v5

    move-object/from16 v23, v13

    move/from16 v26, v14

    move-object/from16 v13, v20

    move-object/from16 v2, v24

    move-object/from16 v14, v25

    add-int/lit8 v15, v15, 0x1

    move/from16 v18, v4

    move-object/from16 v13, v23

    move/from16 v14, v26

    const/16 p4, 0x0

    goto/16 :goto_3

    :cond_d
    move-object v15, v7

    goto/16 :goto_2c

    :cond_e
    move-object/from16 v13, v20

    move-object/from16 v2, v24

    goto :goto_e

    :cond_f
    move-object/from16 v13, v20

    move-object/from16 v2, v24

    const/16 v21, 0x2

    :goto_e
    iget-object v10, v0, LX82;->d0:Lxl2;

    if-eqz v10, :cond_10

    invoke-virtual {v10}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/graphics/Typeface;

    if-eqz v10, :cond_10

    move-object/from16 v28, v2

    move-object/from16 v20, v4

    move-object/from16 v25, v5

    move-object/from16 v24, v6

    move-object/from16 v29, v13

    move-object/from16 v26, v15

    const/4 v13, -0x1

    goto/16 :goto_18

    :cond_10
    iget-object v10, v14, LIU0;->j:Ljava/util/Map;

    if-eqz v10, :cond_13

    invoke-interface {v10, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_11

    invoke-interface {v10, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Typeface;

    :goto_f
    move-object v10, v1

    move-object/from16 v28, v2

    move-object/from16 v20, v4

    move-object/from16 v25, v5

    move-object/from16 v24, v6

    move-object/from16 v29, v13

    move-object/from16 v26, v15

    const/4 v13, -0x1

    goto/16 :goto_17

    :cond_11
    invoke-interface {v10, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_12

    invoke-interface {v10, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Typeface;

    goto :goto_f

    :cond_12
    const-string v8, "-"

    invoke-static {v12, v8, v11}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v10, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_13

    invoke-interface {v10, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Typeface;

    goto :goto_f

    :cond_13
    invoke-virtual {v14}, LIU0;->i()LXx2;

    move-result-object v8

    if-eqz v8, :cond_24

    iget-object v10, v8, LXx2;->a:Ljava/lang/Object;

    check-cast v10, LHw0;

    iput-object v12, v10, LHw0;->b:Ljava/lang/Object;

    iput-object v11, v10, LHw0;->c:Ljava/lang/Object;

    iget-object v7, v8, LXx2;->b:Ljava/lang/Object;

    check-cast v7, Ljava/util/HashMap;

    invoke-virtual {v7, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Landroid/graphics/Typeface;

    if-eqz v20, :cond_14

    move-object/from16 v28, v2

    move-object/from16 v25, v5

    move-object/from16 v24, v6

    move-object/from16 v29, v13

    move-object/from16 v26, v15

    move-object/from16 v10, v20

    const/4 v13, -0x1

    move-object/from16 v20, v4

    goto/16 :goto_17

    :cond_14
    move-object/from16 v20, v4

    iget-object v4, v8, LXx2;->c:Ljava/lang/Object;

    check-cast v4, Ljava/util/HashMap;

    invoke-virtual {v4, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Landroid/graphics/Typeface;

    move-object/from16 v25, v5

    const-string v5, "Bold"

    if-eqz v24, :cond_15

    move-object/from16 v28, v2

    move-object/from16 v29, v13

    move-object/from16 v26, v15

    move-object/from16 v0, v24

    const/4 v13, -0x1

    move-object/from16 v24, v6

    goto/16 :goto_14

    :cond_15
    move-object/from16 v24, v6

    iget-object v6, v8, LXx2;->e:Ljava/lang/Object;

    check-cast v6, LCb0;

    if-eqz v6, :cond_1d

    check-cast v6, LsU0;

    move-object/from16 v26, v15

    const-string v15, "fontFamily"

    invoke-static {v12, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "fontStyle"

    invoke-static {v11, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "fontName"

    invoke-static {v1, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    move-result v15

    sparse-switch v15, :sswitch_data_0

    goto :goto_10

    :sswitch_0
    const-string v15, "Light"

    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_16

    goto :goto_10

    :cond_16
    const/16 v15, 0xc8

    goto :goto_11

    :sswitch_1
    const-string v15, "Black"

    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_17

    goto :goto_10

    :cond_17
    const/16 v15, 0x384

    goto :goto_11

    :sswitch_2
    const-string v15, "Thin"

    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_1a

    const/16 v15, 0x64

    goto :goto_11

    :sswitch_3
    invoke-virtual {v11, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_18

    goto :goto_10

    :cond_18
    const/16 v15, 0x2bc

    goto :goto_11

    :sswitch_4
    const-string v15, "Regular"

    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_19

    goto :goto_10

    :sswitch_5
    const-string v15, "Normal"

    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_19

    goto :goto_10

    :cond_19
    const/16 v15, 0x190

    goto :goto_11

    :sswitch_6
    const-string v15, "Medium"

    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_1b

    :cond_1a
    :goto_10
    const/4 v15, -0x1

    goto :goto_11

    :cond_1b
    const/16 v15, 0x1f4

    :goto_11
    sget-object v27, LxZ1;->d:LxZ1;

    move-object/from16 v28, v2

    if-nez v27, :cond_1c

    new-instance v2, LxZ1;

    move-object/from16 v29, v13

    sget-object v13, Lxz1;->e:Lxz1;

    const/16 v0, 0x19

    invoke-direct {v2, v13, v0}, LxZ1;-><init>(Ljava/lang/Object;I)V

    sput-object v2, LxZ1;->d:LxZ1;

    goto :goto_12

    :cond_1c
    move-object/from16 v29, v13

    move-object/from16 v2, v27

    :goto_12
    iget-object v0, v6, LsU0;->a:LlU0;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    const-string v6, "getAssets(...)"

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, LxZ1;->b:Ljava/lang/Object;

    check-cast v2, Lxz1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v6, Lwz1;

    const/4 v13, -0x1

    invoke-direct {v6, v13, v15}, Lwz1;-><init>(II)V

    invoke-virtual {v2, v1, v6, v0}, Lxz1;->a(Ljava/lang/String;Lwz1;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    move-result-object v0

    goto :goto_13

    :cond_1d
    move-object/from16 v28, v2

    move-object/from16 v29, v13

    move-object/from16 v26, v15

    const/4 v13, -0x1

    const/4 v0, 0x0

    :goto_13
    iget-object v1, v3, LBb0;->d:Landroid/graphics/Typeface;

    if-eqz v1, :cond_1e

    move-object v0, v1

    goto :goto_14

    :cond_1e
    if-nez v0, :cond_1f

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "fonts/"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v8, LXx2;->f:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v8, LXx2;->d:Ljava/lang/Object;

    check-cast v1, Landroid/content/res/AssetManager;

    invoke-static {v1, v0}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    move-result-object v0

    :cond_1f
    invoke-virtual {v4, v12, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_14
    const-string v1, "Italic"

    invoke-virtual {v11, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    invoke-virtual {v11, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v1, :cond_20

    if-eqz v2, :cond_20

    move/from16 v1, v17

    goto :goto_15

    :cond_20
    if-eqz v1, :cond_21

    move/from16 v1, v21

    goto :goto_15

    :cond_21
    if-eqz v2, :cond_22

    move/from16 v1, v23

    goto :goto_15

    :cond_22
    const/4 v1, 0x0

    :goto_15
    invoke-virtual {v0}, Landroid/graphics/Typeface;->getStyle()I

    move-result v2

    if-ne v2, v1, :cond_23

    goto :goto_16

    :cond_23
    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object v0

    :goto_16
    invoke-virtual {v7, v10, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v10, v0

    goto :goto_17

    :cond_24
    move-object/from16 v28, v2

    move-object/from16 v20, v4

    move-object/from16 v25, v5

    move-object/from16 v24, v6

    move-object/from16 v29, v13

    move-object/from16 v26, v15

    const/4 v13, -0x1

    const/4 v10, 0x0

    :goto_17
    if-eqz v10, :cond_25

    goto :goto_18

    :cond_25
    iget-object v10, v3, LBb0;->d:Landroid/graphics/Typeface;

    :goto_18
    if-nez v10, :cond_26

    move-object/from16 v0, p0

    :goto_19
    move-object/from16 v15, p1

    goto/16 :goto_2c

    :cond_26
    iget-object v0, v9, LnV;->a:Ljava/lang/String;

    iget-object v1, v14, LIU0;->m:Lx72;

    move-object/from16 v2, p0

    if-eqz v1, :cond_28

    iget-object v4, v2, Lym;->p:LKI0;

    iget-object v4, v4, LKI0;->c:Ljava/lang/String;

    iget-object v4, v1, Lx72;->a:Ljava/util/HashMap;

    iget-boolean v1, v1, Lx72;->c:Z

    if-eqz v1, :cond_27

    invoke-virtual {v4, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_27

    invoke-virtual {v4, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_1a

    :cond_27
    if-eqz v1, :cond_28

    invoke-virtual {v4, v0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_28
    :goto_1a
    move-object/from16 v7, v29

    invoke-virtual {v7, v10}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget-object v1, v2, LX82;->c0:Lxl2;

    if-eqz v1, :cond_29

    invoke-virtual {v1}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    goto :goto_1b

    :cond_29
    iget v1, v9, LnV;->c:F

    :goto_1b
    invoke-static {}, Ljl2;->c()F

    move-result v4

    mul-float/2addr v4, v1

    invoke-virtual {v7, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual {v7}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v4

    move-object/from16 v5, v28

    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    invoke-virtual {v7}, Landroid/graphics/Paint;->getTextSize()F

    move-result v4

    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    iget v4, v9, LnV;->e:I

    int-to-float v4, v4

    div-float v4, v4, v16

    iget-object v6, v2, LX82;->a0:Lxl2;

    if-eqz v6, :cond_2a

    invoke-virtual {v6}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Float;

    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    move-result v6

    :goto_1c
    add-float/2addr v4, v6

    goto :goto_1d

    :cond_2a
    if-eqz v19, :cond_2b

    invoke-virtual/range {v19 .. v19}, Lxm;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Float;

    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    move-result v6

    goto :goto_1c

    :cond_2b
    :goto_1d
    invoke-static {}, Ljl2;->c()F

    move-result v6

    mul-float/2addr v6, v4

    mul-float/2addr v6, v1

    div-float v6, v6, v18

    move-object/from16 v1, v24

    move-object/from16 v4, v26

    invoke-virtual {v0, v4, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, v25

    invoke-virtual {v0, v4, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, v20

    invoke-virtual {v0, v4, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v10

    const/4 v11, 0x0

    const/4 v12, 0x0

    :goto_1e
    if-ge v12, v10, :cond_39

    invoke-interface {v8, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    iget-object v0, v9, LnV;->m:Landroid/graphics/PointF;

    if-nez v0, :cond_2c

    const/4 v0, 0x0

    goto :goto_1f

    :cond_2c
    iget v0, v0, Landroid/graphics/PointF;->x:F

    :goto_1f
    const/4 v4, 0x0

    move-object/from16 v28, v5

    move v5, v6

    const/4 v6, 0x0

    move-object v14, v2

    move v2, v0

    move-object v0, v14

    move/from16 v15, v21

    move-object/from16 v14, v28

    invoke-virtual/range {v0 .. v6}, LX82;->z(Ljava/lang/String;FLBb0;FFZ)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    :goto_20
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    if-ge v2, v4, :cond_38

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW82;

    add-int/lit8 v13, v13, 0x1

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget-object v6, v4, LW82;->a:Ljava/lang/String;

    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v6

    move-object/from16 v15, p1

    invoke-virtual {v0, v15, v9, v13, v6}, LX82;->y(Landroid/graphics/Canvas;LnV;IF)Z

    move-result v6

    if-eqz v6, :cond_37

    iget-object v6, v4, LW82;->a:Ljava/lang/String;

    move-object/from16 p2, v1

    invoke-virtual {v6}, Ljava/lang/String;->toCharArray()[C

    move-result-object v1

    move/from16 v16, v2

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v2

    move-object/from16 v17, v3

    const/4 v3, 0x0

    invoke-static {v1, v3, v2}, Ljava/text/Bidi;->requiresBidi([CII)Z

    move-result v1

    if-eqz v1, :cond_31

    new-instance v1, Ljava/text/Bidi;

    const/4 v2, -0x2

    invoke-direct {v1, v6, v2}, Ljava/text/Bidi;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v1}, Ljava/text/Bidi;->getRunCount()I

    move-result v2

    new-array v3, v2, [B

    move/from16 v18, v5

    new-array v5, v2, [Ljava/lang/Integer;

    move-object/from16 v19, v8

    const/4 v8, 0x0

    :goto_21
    if-ge v8, v2, :cond_2d

    move/from16 v20, v10

    invoke-virtual {v1, v8}, Ljava/text/Bidi;->getRunLevel(I)I

    move-result v10

    int-to-byte v10, v10

    aput-byte v10, v3, v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    aput-object v10, v5, v8

    add-int/lit8 v8, v8, 0x1

    move/from16 v10, v20

    goto :goto_21

    :cond_2d
    move/from16 v20, v10

    const/4 v8, 0x0

    invoke-static {v3, v8, v5, v8, v2}, Ljava/text/Bidi;->reorderVisually([BI[Ljava/lang/Object;II)V

    iget-object v3, v0, LX82;->F:Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->setLength(I)V

    const/4 v8, 0x0

    :goto_22
    if-ge v8, v2, :cond_30

    aget-object v10, v5, v8

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    move/from16 v22, v2

    invoke-virtual {v1, v10}, Ljava/text/Bidi;->getRunStart(I)I

    move-result v2

    move-object/from16 v24, v5

    invoke-virtual {v1, v10}, Ljava/text/Bidi;->getRunLimit(I)I

    move-result v5

    invoke-virtual {v1, v10}, Ljava/text/Bidi;->getRunLevel(I)I

    move-result v10

    invoke-virtual {v6, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    and-int/lit8 v5, v10, 0x1

    if-nez v5, :cond_2e

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v25, v1

    goto :goto_24

    :cond_2e
    iget-object v5, v0, LX82;->G:Ljava/lang/StringBuilder;

    const/4 v10, 0x0

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->setLength(I)V

    move-object/from16 v25, v1

    :goto_23
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v1

    if-ge v10, v1, :cond_2f

    invoke-virtual {v0, v10, v2}, LX82;->s(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v26, v2

    const/4 v2, 0x0

    invoke-virtual {v5, v2, v1}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    add-int/2addr v10, v1

    move-object/from16 v2, v26

    goto :goto_23

    :cond_2f
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    :goto_24
    add-int/lit8 v8, v8, 0x1

    move/from16 v2, v22

    move-object/from16 v5, v24

    move-object/from16 v1, v25

    goto :goto_22

    :cond_30
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    goto :goto_25

    :cond_31
    move/from16 v18, v5

    move-object/from16 v19, v8

    move/from16 v20, v10

    :goto_25
    iget-object v1, v0, LX82;->N:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    const/4 v2, 0x0

    :goto_26
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v2, v3, :cond_32

    invoke-virtual {v0, v2, v6}, LX82;->s(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    add-int/2addr v2, v3

    goto :goto_26

    :cond_32
    const/4 v2, 0x0

    :goto_27
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v2, v3, :cond_36

    iget-object v3, v0, LX82;->E:Ljava/lang/StringBuilder;

    const/4 v8, 0x0

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->setLength(I)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v5, v2, 0x1

    :goto_28
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-ge v5, v6, :cond_34

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    const/4 v8, 0x0

    :goto_29
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v10

    if-ge v8, v10, :cond_34

    invoke-virtual {v6, v8}, Ljava/lang/String;->codePointAt(I)I

    move-result v10

    invoke-static {v10}, Ljava/lang/Character;->getDirectionality(I)B

    move-result v10

    move-object/from16 v22, v1

    const/4 v1, 0x2

    if-ne v10, v1, :cond_33

    const/4 v10, 0x0

    invoke-virtual {v3, v10, v6}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v5, v5, 0x1

    move-object/from16 v1, v22

    goto :goto_28

    :cond_33
    const/4 v10, 0x0

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v1, v22

    goto :goto_29

    :cond_34
    move-object/from16 v22, v1

    const/4 v1, 0x2

    const/4 v10, 0x0

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    add-int/2addr v2, v11

    move/from16 v8, p3

    invoke-virtual {v0, v9, v8, v2}, LX82;->t(LnV;II)V

    iget-boolean v2, v9, LnV;->k:Z

    if-eqz v2, :cond_35

    invoke-static {v3, v7, v15}, LX82;->u(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    invoke-static {v3, v14, v15}, LX82;->u(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    goto :goto_2a

    :cond_35
    invoke-static {v3, v14, v15}, LX82;->u(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    invoke-static {v3, v7, v15}, LX82;->u(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    :goto_2a
    invoke-virtual {v7, v3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v2

    add-float v2, v2, v18

    const/4 v3, 0x0

    invoke-virtual {v15, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    move v2, v5

    move-object/from16 v1, v22

    goto :goto_27

    :cond_36
    move/from16 v8, p3

    const/4 v1, 0x2

    const/4 v3, 0x0

    const/4 v10, 0x0

    goto :goto_2b

    :cond_37
    move-object/from16 p2, v1

    move/from16 v16, v2

    move-object/from16 v17, v3

    move/from16 v18, v5

    move-object/from16 v19, v8

    move/from16 v20, v10

    const/4 v1, 0x2

    const/4 v3, 0x0

    const/4 v10, 0x0

    move/from16 v8, p3

    :goto_2b
    iget-object v2, v4, LW82;->a:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    add-int/2addr v11, v2

    invoke-virtual {v15}, Landroid/graphics/Canvas;->restore()V

    add-int/lit8 v2, v16, 0x1

    move v15, v1

    move-object/from16 v3, v17

    move/from16 v5, v18

    move-object/from16 v8, v19

    move/from16 v10, v20

    move-object/from16 v1, p2

    goto/16 :goto_20

    :cond_38
    move-object/from16 v17, v3

    move/from16 v18, v5

    move-object/from16 v19, v8

    move/from16 v20, v10

    move v1, v15

    const/4 v3, 0x0

    const/4 v10, 0x0

    move-object/from16 v15, p1

    move/from16 v8, p3

    add-int/lit8 v12, v12, 0x1

    move-object v2, v0

    move/from16 v21, v1

    move-object v5, v14

    move-object/from16 v3, v17

    move/from16 v6, v18

    move-object/from16 v8, v19

    move/from16 v10, v20

    goto/16 :goto_1e

    :cond_39
    move-object v0, v2

    goto/16 :goto_19

    :goto_2c
    invoke-virtual {v15}, Landroid/graphics/Canvas;->restore()V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x76dc846b -> :sswitch_6
        -0x749456f9 -> :sswitch_5
        -0x5c054884 -> :sswitch_4
        0x1faea5 -> :sswitch_3
        0x27c2b9 -> :sswitch_2
        0x3d49fdf -> :sswitch_1
        0x46044f6 -> :sswitch_0
    .end sparse-switch
.end method

.method public final s(ILjava/lang/String;)Ljava/lang/String;
    .locals 6

    invoke-virtual {p2, p1}, Ljava/lang/String;->codePointAt(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->charCount(I)I

    move-result v1

    add-int/2addr v1, p1

    :goto_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_1

    invoke-virtual {p2, v1}, Ljava/lang/String;->codePointAt(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    move-result v3

    const/16 v4, 0x10

    if-eq v3, v4, :cond_0

    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    move-result v3

    const/16 v4, 0x1b

    if-eq v3, v4, :cond_0

    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    move-result v3

    const/4 v4, 0x6

    if-eq v3, v4, :cond_0

    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    move-result v3

    const/16 v4, 0x1c

    if-eq v3, v4, :cond_0

    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    move-result v3

    const/16 v4, 0x8

    if-eq v3, v4, :cond_0

    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    move-result v3

    const/16 v4, 0x13

    if-ne v3, v4, :cond_1

    :cond_0
    invoke-static {v2}, Ljava/lang/Character;->charCount(I)I

    move-result v3

    add-int/2addr v1, v3

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v2

    goto :goto_0

    :cond_1
    int-to-long v2, v0

    iget-object v0, p0, LX82;->M:LST0;

    invoke-virtual {v0, v2, v3}, LST0;->c(J)I

    move-result v4

    if-ltz v4, :cond_2

    invoke-virtual {v0, v2, v3}, LST0;->b(J)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1

    :cond_2
    const/4 v4, 0x0

    iget-object v5, p0, LX82;->D:Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    :goto_1
    if-ge p1, v1, :cond_3

    invoke-virtual {p2, p1}, Ljava/lang/String;->codePointAt(I)I

    move-result v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    invoke-static {v4}, Ljava/lang/Character;->charCount(I)I

    move-result v4

    add-int/2addr p1, v4

    goto :goto_1

    :cond_3
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v2, v3, p1}, LST0;->e(JLjava/lang/Object;)V

    return-object p1
.end method

.method public final t(LnV;II)V
    .locals 6

    iget-object v0, p0, LX82;->U:Lxl2;

    iget-object v1, p0, LX82;->J:LCI0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, LX82;->T:LEz;

    if-eqz v0, :cond_1

    invoke-virtual {p0, p3}, LX82;->x(I)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Lxm;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    goto :goto_0

    :cond_1
    iget v0, p1, LnV;->h:I

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    :goto_0
    iget-object v0, p0, LX82;->W:Lxl2;

    iget-object v2, p0, LX82;->K:LCI0;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LX82;->V:LEz;

    if-eqz v0, :cond_3

    invoke-virtual {p0, p3}, LX82;->x(I)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v0}, Lxm;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    goto :goto_1

    :cond_3
    iget v0, p1, LnV;->i:I

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    :goto_1
    iget-object v0, p0, Lym;->w:LFd2;

    iget-object v0, v0, LFd2;->p:Lxm;

    const/16 v3, 0x64

    if-nez v0, :cond_4

    move v0, v3

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, Lxm;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    :goto_2
    iget-object v4, p0, LX82;->b0:LEz;

    if-eqz v4, :cond_5

    invoke-virtual {p0, p3}, LX82;->x(I)Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-virtual {v4}, Lxm;->e()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :cond_5
    int-to-float v0, v0

    const/high16 v4, 0x437f0000    # 255.0f

    mul-float/2addr v0, v4

    const/high16 v5, 0x42c80000    # 100.0f

    div-float/2addr v0, v5

    int-to-float v3, v3

    div-float/2addr v3, v5

    mul-float/2addr v3, v0

    int-to-float p2, p2

    mul-float/2addr v3, p2

    div-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result p2

    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setAlpha(I)V

    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setAlpha(I)V

    iget-object p2, p0, LX82;->Y:Lxl2;

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Lxl2;->e()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    return-void

    :cond_6
    iget-object p2, p0, LX82;->X:Ls90;

    if-eqz p2, :cond_7

    invoke-virtual {p0, p3}, LX82;->x(I)Z

    move-result p3

    if-eqz p3, :cond_7

    invoke-virtual {p2}, Lxm;->e()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    return-void

    :cond_7
    iget p1, p1, LnV;->j:F

    invoke-static {}, Ljl2;->c()F

    move-result p2

    mul-float/2addr p2, p1

    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    return-void
.end method

.method public final w(I)LW82;
    .locals 4

    iget-object v0, p0, LX82;->O:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    :goto_0
    if-ge v1, p1, :cond_0

    new-instance v2, LW82;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const-string v3, ""

    iput-object v3, v2, LW82;->a:Ljava/lang/String;

    const/4 v3, 0x0

    iput v3, v2, LW82;->b:F

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    add-int/lit8 p1, p1, -0x1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LW82;

    return-object p1
.end method

.method public final x(I)Z
    .locals 5

    iget-object v0, p0, LX82;->P:LEz;

    invoke-virtual {v0}, Lxm;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LnV;

    iget-object v0, v0, LnV;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    iget-object v1, p0, LX82;->e0:LEz;

    if-eqz v1, :cond_3

    iget-object v2, p0, LX82;->f0:LEz;

    if-eqz v2, :cond_3

    invoke-virtual {v1}, Lxm;->e()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v2}, Lxm;->e()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-virtual {v1}, Lxm;->e()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v2}, Lxm;->e()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    iget-object v2, p0, LX82;->g0:LEz;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lxm;->e()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    add-int/2addr v3, v2

    add-int/2addr v1, v2

    :cond_0
    iget v2, p0, LX82;->S:I

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    if-lt p1, v3, :cond_2

    if-ge p1, v1, :cond_2

    goto :goto_0

    :cond_1
    int-to-float p1, p1

    int-to-float v0, v0

    div-float/2addr p1, v0

    const/high16 v0, 0x42c80000    # 100.0f

    mul-float/2addr p1, v0

    int-to-float v0, v3

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_2

    int-to-float v0, v1

    cmpg-float p1, p1, v0

    if-gez p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    return p1

    :cond_3
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final y(Landroid/graphics/Canvas;LnV;IF)Z
    .locals 6

    iget-object v0, p2, LnV;->l:Landroid/graphics/PointF;

    iget-object v1, p2, LnV;->m:Landroid/graphics/PointF;

    invoke-static {}, Ljl2;->c()F

    move-result v2

    const/4 v3, 0x0

    if-nez v0, :cond_0

    move v4, v3

    goto :goto_0

    :cond_0
    iget v4, p2, LnV;->f:F

    mul-float/2addr v4, v2

    iget v5, v0, Landroid/graphics/PointF;->y:F

    add-float/2addr v4, v5

    :goto_0
    int-to-float p3, p3

    iget v5, p2, LnV;->f:F

    mul-float/2addr p3, v5

    mul-float/2addr p3, v2

    add-float/2addr p3, v4

    iget-object v2, p0, LX82;->Q:LIU0;

    iget-boolean v2, v2, LIU0;->w:Z

    if-eqz v2, :cond_1

    if-eqz v1, :cond_1

    if-eqz v0, :cond_1

    iget v2, v0, Landroid/graphics/PointF;->y:F

    iget v4, v1, Landroid/graphics/PointF;->y:F

    add-float/2addr v2, v4

    iget v4, p2, LnV;->c:F

    add-float/2addr v2, v4

    cmpl-float v2, p3, v2

    if-ltz v2, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    if-nez v0, :cond_2

    move v0, v3

    goto :goto_1

    :cond_2
    iget v0, v0, Landroid/graphics/PointF;->x:F

    :goto_1
    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    iget v3, v1, Landroid/graphics/PointF;->x:F

    :goto_2
    iget p2, p2, LnV;->d:I

    invoke-static {p2}, LLz;->A(I)I

    move-result p2

    const/4 v1, 0x1

    if-eqz p2, :cond_6

    if-eq p2, v1, :cond_5

    const/4 v2, 0x2

    if-eq p2, v2, :cond_4

    return v1

    :cond_4
    const/high16 p2, 0x40000000    # 2.0f

    div-float/2addr v3, p2

    add-float/2addr v3, v0

    div-float/2addr p4, p2

    sub-float/2addr v3, p4

    invoke-virtual {p1, v3, p3}, Landroid/graphics/Canvas;->translate(FF)V

    return v1

    :cond_5
    add-float/2addr v0, v3

    sub-float/2addr v0, p4

    invoke-virtual {p1, v0, p3}, Landroid/graphics/Canvas;->translate(FF)V

    return v1

    :cond_6
    invoke-virtual {p1, v0, p3}, Landroid/graphics/Canvas;->translate(FF)V

    return v1
.end method

.method public final z(Ljava/lang/String;FLBb0;FFZ)Ljava/util/List;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p3

    const/4 v3, 0x0

    const/4 v4, 0x0

    move v5, v3

    move v7, v5

    move v8, v7

    move v9, v8

    move v11, v9

    move v6, v4

    move v10, v6

    move v12, v10

    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v13

    if-ge v5, v13, :cond_7

    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-eqz p6, :cond_1

    iget-object v14, v2, LBb0;->a:Ljava/lang/String;

    iget-object v15, v2, LBb0;->c:Ljava/lang/String;

    invoke-static {v13, v14, v15}, LDb0;->a(CLjava/lang/String;Ljava/lang/String;)I

    move-result v14

    iget-object v15, v0, LX82;->R:LuU0;

    iget-object v15, v15, LuU0;->h:LWX1;

    invoke-virtual {v15, v14}, LWX1;->c(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LDb0;

    if-nez v14, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-wide v14, v14, LDb0;->c:D

    double-to-float v14, v14

    mul-float v14, v14, p4

    invoke-static {}, Ljl2;->c()F

    move-result v15

    mul-float/2addr v15, v14

    add-float v15, v15, p5

    goto :goto_1

    :cond_1
    add-int/lit8 v14, v5, 0x1

    invoke-virtual {v1, v5, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v14

    iget-object v15, v0, LX82;->J:LCI0;

    invoke-virtual {v15, v14}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v14

    add-float v15, v14, p5

    :goto_1
    const/16 v14, 0x20

    if-ne v13, v14, :cond_2

    const/4 v9, 0x1

    move v12, v15

    goto :goto_2

    :cond_2
    if-eqz v9, :cond_3

    move v9, v3

    move v11, v5

    move v10, v15

    goto :goto_2

    :cond_3
    add-float/2addr v10, v15

    :goto_2
    add-float/2addr v6, v15

    cmpl-float v16, p2, v4

    if-lez v16, :cond_6

    cmpl-float v16, v6, p2

    if-ltz v16, :cond_6

    if-ne v13, v14, :cond_4

    goto :goto_3

    :cond_4
    add-int/lit8 v7, v7, 0x1

    invoke-virtual {v0, v7}, LX82;->w(I)LW82;

    move-result-object v13

    if-ne v11, v8, :cond_5

    invoke-virtual {v1, v8, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v11

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    sub-int/2addr v11, v8

    int-to-float v8, v11

    mul-float/2addr v8, v12

    sub-float/2addr v6, v15

    sub-float/2addr v6, v8

    iput-object v10, v13, LW82;->a:Ljava/lang/String;

    iput v6, v13, LW82;->b:F

    move v8, v5

    move v11, v8

    move v6, v15

    move v10, v6

    goto :goto_3

    :cond_5
    add-int/lit8 v14, v11, -0x1

    invoke-virtual {v1, v8, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v15

    sub-int/2addr v8, v15

    int-to-float v8, v8

    mul-float/2addr v8, v12

    sub-float/2addr v6, v10

    sub-float/2addr v6, v8

    sub-float/2addr v6, v12

    iput-object v14, v13, LW82;->a:Ljava/lang/String;

    iput v6, v13, LW82;->b:F

    move v6, v10

    move v8, v11

    :cond_6
    :goto_3
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_0

    :cond_7
    cmpl-float v2, v6, v4

    if-lez v2, :cond_8

    add-int/lit8 v7, v7, 0x1

    invoke-virtual {v0, v7}, LX82;->w(I)LW82;

    move-result-object v2

    invoke-virtual {v1, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v2, LW82;->a:Ljava/lang/String;

    iput v6, v2, LW82;->b:F

    :cond_8
    iget-object v1, v0, LX82;->O:Ljava/util/ArrayList;

    invoke-virtual {v1, v3, v7}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object v1

    return-object v1
.end method
