.class public final LDa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LvG1;
.implements LgJ1;
.implements LIu0;


# instance fields
.field public final a:Z

.field public final b:Lsc;

.field public final c:Z

.field public final d:F

.field public final e:LV31;

.field public final f:LV31;

.field public final g:Landroid/view/ViewGroup;

.field public h:LfJ1;

.field public final i:LOl1;

.field public final j:LOl1;

.field public k:J

.field public l:I

.field public final m:LV7;


# direct methods
.method public constructor <init>(ZFLV31;LV31;Landroid/view/ViewGroup;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LDa;->a:Z

    new-instance v0, Lsc;

    new-instance v1, Lab;

    const/16 v2, 0xd

    invoke-direct {v1, p4, v2}, Lab;-><init>(LV31;I)V

    invoke-direct {v0, p1, v1}, Lsc;-><init>(ZLte0;)V

    iput-object v0, p0, LDa;->b:Lsc;

    iput-boolean p1, p0, LDa;->c:Z

    iput p2, p0, LDa;->d:F

    iput-object p3, p0, LDa;->e:LV31;

    iput-object p4, p0, LDa;->f:LV31;

    iput-object p5, p0, LDa;->g:Landroid/view/ViewGroup;

    const/4 p1, 0x0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LDa;->i:LOl1;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LDa;->j:LOl1;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, LDa;->k:J

    const/4 p1, -0x1

    iput p1, p0, LDa;->l:I

    new-instance p1, LV7;

    const/16 p2, 0xe

    invoke-direct {p1, p0, p2}, LV7;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LDa;->m:LV7;

    return-void
.end method


# virtual methods
.method public final W()V
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, LDa;->i:LOl1;

    invoke-virtual {v1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final a(LwJ0;)V
    .locals 10

    iget-object v0, p1, LwJ0;->a:Lvu;

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v1

    iput-wide v1, p0, LDa;->k:J

    iget v1, p0, LDa;->d:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-boolean v2, p0, LDa;->c:Z

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v3

    invoke-static {p1, v2, v3, v4}, LdJ1;->a(LcR;ZJ)F

    move-result v2

    invoke-static {v2}, Lfk0;->l0(F)I

    move-result v2

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1}, LcR;->G(F)I

    move-result v2

    :goto_0
    iput v2, p0, LDa;->l:I

    iget-object v2, p0, LDa;->e:LV31;

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lzz;

    iget-wide v8, v2, Lzz;->a:J

    iget-object v2, p0, LDa;->f:LV31;

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LcJ1;

    iget v4, v2, LcJ1;->d:F

    invoke-virtual {p1}, LwJ0;->a()V

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-boolean v1, p0, LDa;->a:Z

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v2

    invoke-static {p1, v1, v2, v3}, LdJ1;->a(LcR;ZJ)F

    move-result v1

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v1}, LwJ0;->f0(F)F

    move-result v1

    :goto_1
    iget-object v2, p0, LDa;->b:Lsc;

    invoke-virtual {v2, p1, v1, v8, v9}, Lsc;->a(LwJ0;FJ)V

    iget-object p1, v0, Lvu;->b:LHS;

    invoke-virtual {p1}, LHS;->B()Ltu;

    move-result-object p1

    iget-object v1, p0, LDa;->j:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    iget-object v1, p0, LDa;->i:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, LiJ1;

    if-eqz v3, :cond_2

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v6

    iget v5, p0, LDa;->l:I

    invoke-virtual/range {v3 .. v9}, LiJ1;->e(FIJJ)V

    invoke-static {p1}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object p1

    invoke-virtual {v3, p1}, LiJ1;->draw(Landroid/graphics/Canvas;)V

    :cond_2
    return-void
.end method

.method public final b()V
    .locals 0

    return-void
.end method

.method public final d()V
    .locals 5

    iget-object v0, p0, LDa;->h:LfJ1;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LDa;->W()V

    iget-object v1, v0, LfJ1;->d:LhJ1;

    iget-object v2, v1, LhJ1;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiJ1;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LiJ1;->c()V

    iget-object v3, v1, LhJ1;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-virtual {v3, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LiJ1;

    if-eqz v4, :cond_0

    iget-object v1, v1, LhJ1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-interface {v1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LgJ1;

    :cond_0
    invoke-interface {v3, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LfJ1;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public final f()V
    .locals 5

    iget-object v0, p0, LDa;->h:LfJ1;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LDa;->W()V

    iget-object v1, v0, LfJ1;->d:LhJ1;

    iget-object v2, v1, LhJ1;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiJ1;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LiJ1;->c()V

    iget-object v3, v1, LhJ1;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-virtual {v3, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LiJ1;

    if-eqz v4, :cond_0

    iget-object v1, v1, LhJ1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-interface {v1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LgJ1;

    :cond_0
    invoke-interface {v3, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LfJ1;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method
