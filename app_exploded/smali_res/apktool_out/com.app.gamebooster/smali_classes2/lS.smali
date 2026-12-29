.class public final LlS;
.super LoM;
.source "SourceFile"

# interfaces
.implements LcS;
.implements Lag2;


# instance fields
.field public final f:LV02;

.field public final g:LJR;

.field public h:Ljava/util/List;

.field public final i:Lj2;

.field public final j:LEu1;

.field public final k:Lq41;

.field public final l:LQU1;

.field public final m:LBm2;

.field public final n:LZR;

.field public o:LKU1;

.field public p:LKU1;

.field public q:Ljava/util/List;

.field public r:LKU1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-string v1, "getConstructors()Ljava/util/Collection;"

    const/4 v2, 0x0

    const-class v3, LlS;

    const-string v4, "constructors"

    invoke-direct {v0, v3, v4, v1, v2}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    return-void
.end method

.method public constructor <init>(LV02;LlM;LUd;Lo41;LJR;LEu1;Lq41;LQU1;LBm2;LZR;)V
    .locals 1

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containingDeclaration"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "visibility"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "proto"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "versionRequirementTable"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containingDeclaration"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "visibilityImpl"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LIX1;->j9:Ltd1;

    invoke-direct {p0, p2, p3, p4, v0}, LoM;-><init>(LlM;LUd;Lo41;LIX1;)V

    iput-object p1, p0, LlS;->f:LV02;

    iput-object p5, p0, LlS;->g:LJR;

    new-instance p2, Li2;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, Li2;-><init>(Ljava/lang/Object;I)V

    check-cast p1, LyR0;

    invoke-virtual {p1, p2}, LyR0;->a(Lte0;)LvR0;

    new-instance p1, Lj2;

    invoke-direct {p1, p0}, Lj2;-><init>(LlS;)V

    iput-object p1, p0, LlS;->i:Lj2;

    iput-object p6, p0, LlS;->j:LEu1;

    iput-object p7, p0, LlS;->k:Lq41;

    iput-object p8, p0, LlS;->l:LQU1;

    iput-object p9, p0, LlS;->m:LBm2;

    iput-object p10, p0, LlS;->n:LZR;

    return-void
.end method


# virtual methods
.method public final A()Lq41;
    .locals 1

    iget-object v0, p0, LlS;->k:Lq41;

    return-object v0
.end method

.method public final B()LZR;
    .locals 1

    iget-object v0, p0, LlS;->n:LZR;

    return-object v0
.end method

.method public final G0()LnM;
    .locals 0

    return-object p0
.end method

.method public final H0()Ldx;
    .locals 2

    invoke-virtual {p0}, LlS;->I0()LKU1;

    move-result-object v0

    invoke-static {v0}, Lpe0;->C(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LlS;->I0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v1, v0, Ldx;

    if-eqz v1, :cond_1

    check-cast v0, Ldx;

    return-object v0

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final I0()LKU1;
    .locals 1

    iget-object v0, p0, LlS;->p:LKU1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "expandedType"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final J0()LKU1;
    .locals 1

    iget-object v0, p0, LlS;->o:LKU1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "underlyingType"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final K0(Ljava/util/List;LKU1;LKU1;)V
    .locals 6

    const-string v0, "underlyingType"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "expandedType"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LlS;->h:Ljava/util/List;

    iput-object p2, p0, LlS;->o:LKU1;

    iput-object p3, p0, LlS;->p:LKU1;

    invoke-static {p0}, LGa2;->r(LAx;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LlS;->q:Ljava/util/List;

    invoke-virtual {p0}, LlS;->H0()Ldx;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ldx;->O()LaZ0;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    :goto_0
    move-object v4, p1

    goto :goto_2

    :cond_1
    :goto_1
    sget-object p1, LZY0;->b:LZY0;

    goto :goto_0

    :goto_2
    new-instance v5, LOF1;

    const/16 p1, 0x18

    invoke-direct {v5, p0, p1}, LOF1;-><init>(Ljava/lang/Object;I)V

    sget-object p1, LUg2;->a:LT10;

    invoke-static {p0}, LX10;->f(LlM;)Z

    move-result p1

    if-eqz p1, :cond_2

    sget-object p1, LW10;->k:LW10;

    invoke-virtual {p0}, LlS;->toString()Ljava/lang/String;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    goto :goto_3

    :cond_2
    invoke-virtual {p0}, LlS;->o()Lig2;

    move-result-object v1

    if-eqz v1, :cond_3

    move-object p1, v1

    check-cast p1, Lj2;

    invoke-virtual {p1}, Lj2;->getParameters()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, LUg2;->d(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    sget-object p1, Ldg2;->b:LhJ1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Ldg2;->c:Ldg2;

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Lje0;->S(Ldg2;Lig2;Ljava/util/List;ZLaZ0;Lkotlin/jvm/functions/Function1;)LKU1;

    move-result-object p1

    :goto_3
    iput-object p1, p0, LlS;->r:LKU1;

    return-void

    :cond_3
    const/16 p1, 0xc

    invoke-static {p1}, LUg2;->a(I)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final P()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final W()LD1;
    .locals 1

    iget-object v0, p0, LlS;->j:LEu1;

    return-object v0
.end method

.method public final Z()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final a()LlM;
    .locals 0

    .line 2
    return-object p0
.end method

.method public final a()Lzx;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final c(LQg2;)LnM;
    .locals 12

    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LQg2;->a:LOg2;

    invoke-virtual {v0}, LOg2;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    new-instance v1, LlS;

    invoke-virtual {p0}, LoM;->f()LlM;

    move-result-object v3

    const-string v0, "getContainingDeclaration(...)"

    invoke-static {v3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LA;->getAnnotations()LUd;

    move-result-object v4

    const-string v0, "<get-annotations>(...)"

    invoke-static {v4, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object v5

    const-string v0, "getName(...)"

    invoke-static {v5, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v10, p0, LlS;->m:LBm2;

    iget-object v11, p0, LlS;->n:LZR;

    iget-object v2, p0, LlS;->f:LV02;

    iget-object v6, p0, LlS;->g:LJR;

    iget-object v7, p0, LlS;->j:LEu1;

    iget-object v8, p0, LlS;->k:Lq41;

    iget-object v9, p0, LlS;->l:LQU1;

    invoke-direct/range {v1 .. v11}, LlS;-><init>(LV02;LlM;LUd;Lo41;LJR;LEu1;Lq41;LQU1;LBm2;LZR;)V

    invoke-virtual {p0}, LlS;->i()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0}, LlS;->J0()LKU1;

    move-result-object v2

    sget-object v3, LRl2;->c:LRl2;

    invoke-virtual {p1, v2, v3}, LQg2;->g(LtI0;LRl2;)LtI0;

    move-result-object v2

    invoke-static {v2}, Lqh2;->k(LtI0;)LKU1;

    move-result-object v2

    invoke-virtual {p0}, LlS;->I0()LKU1;

    move-result-object v4

    invoke-virtual {p1, v4, v3}, LQg2;->g(LtI0;LRl2;)LtI0;

    move-result-object p1

    invoke-static {p1}, Lqh2;->k(LtI0;)LKU1;

    move-result-object p1

    invoke-virtual {v1, v0, v2, p1}, LlS;->K0(Ljava/util/List;LKU1;LKU1;)V

    return-object v1
.end method

.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p1, p0, p2}, LpM;->l(LlS;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getVisibility()LJR;
    .locals 1

    iget-object v0, p0, LlS;->g:LJR;

    return-object v0
.end method

.method public final h()LKU1;
    .locals 1

    iget-object v0, p0, LlS;->r:LKU1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "defaultTypeImpl"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final i()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LlS;->h:Ljava/util/List;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "declaredTypeParametersImpl"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final isExternal()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final o()Lig2;
    .locals 1

    iget-object v0, p0, LlS;->i:Lj2;

    return-object v0
.end method

.method public final r()Z
    .locals 3

    invoke-virtual {p0}, LlS;->J0()LKU1;

    move-result-object v0

    new-instance v1, LH;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, LH;-><init>(Ljava/lang/Object;I)V

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LUg2;->c(LtI0;Lkotlin/jvm/functions/Function1;LyW1;)Z

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "typealias "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LmM;->getName()Lo41;

    move-result-object v1

    invoke-virtual {v1}, Lo41;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final w()LQU1;
    .locals 1

    iget-object v0, p0, LlS;->l:LQU1;

    return-object v0
.end method
