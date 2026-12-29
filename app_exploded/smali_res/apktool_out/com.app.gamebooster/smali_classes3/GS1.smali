.class public final LGS1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lnm1;
.implements Lum;
.implements LZF0;


# instance fields
.field public final a:Landroid/graphics/Path;

.field public final b:Ljava/lang/String;

.field public final c:Z

.field public final d:LIU0;

.field public final e:LOS1;

.field public f:Z

.field public final g:LWC;


# direct methods
.method public constructor <init>(LIU0;Lym;LXS1;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, LGS1;->a:Landroid/graphics/Path;

    new-instance v0, LWC;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LWC;-><init>(I)V

    iput-object v0, p0, LGS1;->g:LWC;

    iget-object v0, p3, LXS1;->a:Ljava/lang/String;

    iput-object v0, p0, LGS1;->b:Ljava/lang/String;

    iget-boolean v0, p3, LXS1;->d:Z

    iput-boolean v0, p0, LGS1;->c:Z

    iput-object p1, p0, LGS1;->d:LIU0;

    iget-object p1, p3, LXS1;->c:LNb;

    new-instance p3, LOS1;

    iget-object p1, p1, LA;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    invoke-direct {p3, p1}, LOS1;-><init>(Ljava/util/List;)V

    iput-object p3, p0, LGS1;->e:LOS1;

    invoke-virtual {p2, p3}, Lym;->f(Lxm;)V

    invoke-virtual {p3, p0}, Lxm;->a(Lum;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, LGS1;->f:Z

    iget-object v0, p0, LGS1;->d:LIU0;

    invoke-virtual {v0}, LIU0;->invalidateSelf()V

    return-void
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)V
    .locals 5

    const/4 p2, 0x0

    const/4 v0, 0x0

    :goto_0
    move-object v1, p1

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v0, v2, :cond_3

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEE;

    instance-of v2, v1, LSe2;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, LSe2;

    iget v3, v2, LSe2;->c:I

    const/4 v4, 0x1

    if-ne v3, v4, :cond_0

    iget-object v1, p0, LGS1;->g:LWC;

    iget-object v1, v1, LWC;->a:Ljava/util/ArrayList;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2, p0}, LSe2;->c(Lum;)V

    goto :goto_1

    :cond_0
    instance-of v2, v1, LWJ1;

    if-eqz v2, :cond_2

    if-nez p2, :cond_1

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    :cond_1
    check-cast v1, LWJ1;

    iget-object v2, v1, LWJ1;->b:Lxm;

    invoke-virtual {v2, p0}, Lxm;->a(Lum;)V

    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    iget-object p1, p0, LGS1;->e:LOS1;

    iput-object p2, p1, LOS1;->m:Ljava/util/ArrayList;

    return-void
.end method

.method public final c(LXF0;ILjava/util/ArrayList;LXF0;)V
    .locals 0

    invoke-static {p1, p2, p3, p4, p0}, Lz01;->g(LXF0;ILjava/util/ArrayList;LXF0;LZF0;)V

    return-void
.end method

.method public final d()Landroid/graphics/Path;
    .locals 4

    iget-boolean v0, p0, LGS1;->f:Z

    iget-object v1, p0, LGS1;->e:LOS1;

    iget-object v2, p0, LGS1;->a:Landroid/graphics/Path;

    if-eqz v0, :cond_1

    iget-object v0, v1, Lxm;->e:LHw0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v2

    :cond_1
    :goto_0
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    iget-boolean v0, p0, LGS1;->c:Z

    const/4 v3, 0x1

    if-eqz v0, :cond_2

    iput-boolean v3, p0, LGS1;->f:Z

    return-object v2

    :cond_2
    invoke-virtual {v1}, Lxm;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Path;

    if-nez v0, :cond_3

    return-object v2

    :cond_3
    invoke-virtual {v2, v0}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    sget-object v0, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    invoke-virtual {v2, v0}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    iget-object v0, p0, LGS1;->g:LWC;

    invoke-virtual {v0, v2}, LWC;->a(Landroid/graphics/Path;)V

    iput-boolean v3, p0, LGS1;->f:Z

    return-object v2
.end method

.method public final g(LHw0;Ljava/lang/Object;)V
    .locals 1

    sget-object v0, LNU0;->N:Landroid/graphics/Path;

    if-ne p2, v0, :cond_0

    iget-object p2, p0, LGS1;->e:LOS1;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    :cond_0
    return-void
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LGS1;->b:Ljava/lang/String;

    return-object v0
.end method
