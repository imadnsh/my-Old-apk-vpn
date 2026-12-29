.class public final LN10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lzt1;


# instance fields
.field public final synthetic a:LBt1;


# direct methods
.method public constructor <init>()V
    .locals 14

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LX10;->a:LX10;

    sget-object v1, LX10;->c:LF10;

    sget-object v2, LN01;->d:LN01;

    sget-object v3, LKR;->e:LJR;

    sget-object v0, LG10;->a:[LG10;

    const-string v0, "<Error property>"

    invoke-static {v0}, Lo41;->g(Ljava/lang/String;)Lo41;

    move-result-object v5

    const/4 v6, 0x1

    sget-object v7, LIX1;->j9:Ltd1;

    const/4 v4, 0x1

    invoke-static/range {v1 .. v7}, LBt1;->I0(LlM;LN01;LJR;ZLo41;ILIX1;)LBt1;

    move-result-object v8

    sget-object v9, LX10;->e:LT10;

    const/4 v11, 0x0

    const/4 v12, 0x0

    sget-object v10, Ls00;->a:Ls00;

    move-object v13, v10

    invoke-virtual/range {v8 .. v13}, LBt1;->O0(LtI0;Ljava/util/List;LhK0;LhK0;Ljava/util/List;)V

    iput-object v8, p0, LN10;->a:LBt1;

    return-void
.end method


# virtual methods
.method public final C(Ldx;LN01;LJR;)Lmt;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0, p1, p2, p3}, LBt1;->H0(LlM;LN01;LJR;)LBt1;

    move-result-object p1

    return-object p1
.end method

.method public final E()LhK0;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-object v0, v0, LBt1;->u:LhK0;

    return-object v0
.end method

.method public final H()Z
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-boolean v0, v0, LBt1;->g:Z

    return v0
.end method

.method public final I()LhK0;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-object v0, v0, LBt1;->v:LhK0;

    return-object v0
.end method

.method public final J()Ly60;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-object v0, v0, LBt1;->A:Ly60;

    return-object v0
.end method

.method public final P()Z
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final X()Z
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final Z()Z
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-boolean v0, v0, LBt1;->q:Z

    return v0
.end method

.method public final bridge synthetic a()Lkt;
    .locals 1

    .line 2
    invoke-virtual {p0}, LN10;->a()Lzt1;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic a()LlM;
    .locals 1

    .line 4
    invoke-virtual {p0}, LN10;->a()Lzt1;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic a()Lmt;
    .locals 1

    .line 3
    invoke-virtual {p0}, LN10;->a()Lzt1;

    move-result-object v0

    return-object v0
.end method

.method public final a()Lzt1;
    .locals 2

    .line 1
    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->a()Lzt1;

    move-result-object v0

    const-string v1, "getOriginal(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final b()I
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->b()I

    move-result v0

    const-string v1, "getKind(...)"

    invoke-static {v0, v1}, LxM;->w(ILjava/lang/String;)V

    return v0
.end method

.method public final b0()LKD;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->b0()LKD;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic c(LQg2;)LnM;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LN10;->c(LQg2;)Lzt1;

    move-result-object p1

    return-object p1
.end method

.method public final c(LQg2;)Lzt1;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0, p1}, LBt1;->c(LQg2;)Lzt1;

    move-result-object p1

    return-object p1
.end method

.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p1, v0, p2}, LpM;->J(LBt1;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final e0()Ly60;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-object v0, v0, LBt1;->z:Ly60;

    return-object v0
.end method

.method public final f()LlM;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LoM;->f()LlM;

    move-result-object v0

    const-string v1, "getContainingDeclaration(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final f0()Ljava/util/List;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->f0()Ljava/util/List;

    move-result-object v0

    const-string v1, "getContextReceiverParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final g()Ljava/util/Collection;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->g()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "getOverriddenDescriptors(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final g0()Z
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-boolean v0, v0, LBt1;->o:Z

    return v0
.end method

.method public final getAnnotations()LUd;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LA;->getAnnotations()LUd;

    move-result-object v0

    const-string v1, "<get-annotations>(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getGetter()LCt1;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-object v0, v0, LBt1;->x:LCt1;

    return-object v0
.end method

.method public final getName()Lo41;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v0

    const-string v1, "getName(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getReturnType()LtI0;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->getReturnType()LtI0;

    move-result-object v0

    return-object v0
.end method

.method public final getSetter()LIt1;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-object v0, v0, LBt1;->y:LIt1;

    return-object v0
.end method

.method public final getSource()LIX1;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LoM;->getSource()LIX1;

    move-result-object v0

    const-string v1, "getSource(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getType()LtI0;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LQl2;->getType()LtI0;

    move-result-object v0

    const-string v1, "getType(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getTypeParameters()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->getTypeParameters()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final getVisibility()LJR;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->getVisibility()LJR;

    move-result-object v0

    const-string v1, "getVisibility(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final isConst()Z
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->isConst()Z

    move-result v0

    return v0
.end method

.method public final isExternal()Z
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->isExternal()Z

    move-result v0

    return v0
.end method

.method public final j0(Ljava/util/Collection;)V
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iput-object p1, v0, LBt1;->l:Ljava/util/Collection;

    return-void
.end method

.method public final k()LN01;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->k()LN01;

    move-result-object v0

    const-string v1, "getModality(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final m()Ljava/util/ArrayList;
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LBt1;->m()Ljava/util/ArrayList;

    move-result-object v0

    return-object v0
.end method

.method public final n(LaS;)Ljava/lang/Object;
    .locals 0

    iget-object p1, p0, LN10;->a:LBt1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    return-object p1
.end method

.method public final t()Z
    .locals 1

    iget-object v0, p0, LN10;->a:LBt1;

    iget-boolean v0, v0, LBt1;->s:Z

    return v0
.end method

.method public final z()Ljava/util/List;
    .locals 2

    iget-object v0, p0, LN10;->a:LBt1;

    invoke-virtual {v0}, LQl2;->z()Ljava/util/List;

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const-string v1, "getValueParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
