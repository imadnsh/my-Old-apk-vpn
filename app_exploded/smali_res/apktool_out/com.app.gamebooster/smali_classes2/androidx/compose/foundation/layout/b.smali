.class public abstract Landroidx/compose/foundation/layout/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroidx/compose/foundation/layout/FillElement;

.field public static final b:Landroidx/compose/foundation/layout/FillElement;

.field public static final c:Landroidx/compose/foundation/layout/FillElement;

.field public static final d:Landroidx/compose/foundation/layout/d;

.field public static final e:Landroidx/compose/foundation/layout/d;

.field public static final f:Landroidx/compose/foundation/layout/d;

.field public static final g:Landroidx/compose/foundation/layout/d;

.field public static final h:Landroidx/compose/foundation/layout/d;

.field public static final i:Landroidx/compose/foundation/layout/d;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    new-instance v0, Landroidx/compose/foundation/layout/FillElement;

    sget-object v2, LbU;->b:LbU;

    const-string v1, "fillMaxWidth"

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v2, v3, v1}, Landroidx/compose/foundation/layout/FillElement;-><init>(LbU;FLjava/lang/String;)V

    sput-object v0, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/FillElement;

    new-instance v0, Landroidx/compose/foundation/layout/FillElement;

    sget-object v7, LbU;->a:LbU;

    const-string v1, "fillMaxHeight"

    invoke-direct {v0, v7, v3, v1}, Landroidx/compose/foundation/layout/FillElement;-><init>(LbU;FLjava/lang/String;)V

    sput-object v0, Landroidx/compose/foundation/layout/b;->b:Landroidx/compose/foundation/layout/FillElement;

    new-instance v0, Landroidx/compose/foundation/layout/FillElement;

    sget-object v10, LbU;->c:LbU;

    const-string v1, "fillMaxSize"

    invoke-direct {v0, v10, v3, v1}, Landroidx/compose/foundation/layout/FillElement;-><init>(LbU;FLjava/lang/String;)V

    sput-object v0, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    sget-object v5, LyV0;->o:LBn;

    new-instance v1, Landroidx/compose/foundation/layout/d;

    new-instance v4, Lca;

    const/16 v0, 0x15

    invoke-direct {v4, v5, v0}, Lca;-><init>(Ljava/lang/Object;I)V

    const-string v6, "wrapContentWidth"

    const/4 v3, 0x0

    invoke-direct/range {v1 .. v6}, Landroidx/compose/foundation/layout/d;-><init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v1, Landroidx/compose/foundation/layout/b;->d:Landroidx/compose/foundation/layout/d;

    sget-object v5, LyV0;->n:LBn;

    new-instance v1, Landroidx/compose/foundation/layout/d;

    new-instance v4, Lca;

    invoke-direct {v4, v5, v0}, Lca;-><init>(Ljava/lang/Object;I)V

    const-string v6, "wrapContentWidth"

    invoke-direct/range {v1 .. v6}, Landroidx/compose/foundation/layout/d;-><init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v1, Landroidx/compose/foundation/layout/b;->e:Landroidx/compose/foundation/layout/d;

    sget-object v8, LyV0;->l:LCn;

    new-instance v4, Landroidx/compose/foundation/layout/d;

    move-object v5, v7

    new-instance v7, Lca;

    const/16 v0, 0x16

    invoke-direct {v7, v8, v0}, Lca;-><init>(Ljava/lang/Object;I)V

    const-string v9, "wrapContentHeight"

    move v6, v3

    invoke-direct/range {v4 .. v9}, Landroidx/compose/foundation/layout/d;-><init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v4, Landroidx/compose/foundation/layout/b;->f:Landroidx/compose/foundation/layout/d;

    sget-object v8, LyV0;->k:LCn;

    new-instance v4, Landroidx/compose/foundation/layout/d;

    new-instance v7, Lca;

    invoke-direct {v7, v8, v0}, Lca;-><init>(Ljava/lang/Object;I)V

    const-string v9, "wrapContentHeight"

    invoke-direct/range {v4 .. v9}, Landroidx/compose/foundation/layout/d;-><init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v4, Landroidx/compose/foundation/layout/b;->g:Landroidx/compose/foundation/layout/d;

    sget-object v12, LyV0;->f:LDn;

    new-instance v8, Landroidx/compose/foundation/layout/d;

    new-instance v11, Lca;

    const/16 v0, 0x17

    invoke-direct {v11, v12, v0}, Lca;-><init>(Ljava/lang/Object;I)V

    const-string v13, "wrapContentSize"

    move-object v9, v10

    const/4 v10, 0x0

    invoke-direct/range {v8 .. v13}, Landroidx/compose/foundation/layout/d;-><init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v8, Landroidx/compose/foundation/layout/b;->h:Landroidx/compose/foundation/layout/d;

    sget-object v12, LyV0;->b:LDn;

    new-instance v8, Landroidx/compose/foundation/layout/d;

    new-instance v11, Lca;

    invoke-direct {v11, v12, v0}, Lca;-><init>(Ljava/lang/Object;I)V

    const-string v13, "wrapContentSize"

    invoke-direct/range {v8 .. v13}, Landroidx/compose/foundation/layout/d;-><init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v8, Landroidx/compose/foundation/layout/b;->i:Landroidx/compose/foundation/layout/d;

    return-void
.end method

.method public static final a(Lh11;FF)Lh11;
    .locals 1

    new-instance v0, Landroidx/compose/foundation/layout/c;

    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/layout/c;-><init>(FF)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(FFI)Lh11;
    .locals 2

    and-int/lit8 v0, p2, 0x1

    const/high16 v1, 0x7fc00000    # Float.NaN

    if-eqz v0, :cond_0

    move p0, v1

    :cond_0
    and-int/lit8 p2, p2, 0x2

    if-eqz p2, :cond_1

    move p1, v1

    :cond_1
    sget-object p2, Le11;->a:Le11;

    invoke-static {p2, p0, p1}, Landroidx/compose/foundation/layout/b;->a(Lh11;FF)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final c(Lh11;F)Lh11;
    .locals 3

    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v0, p1, v0

    if-nez v0, :cond_0

    sget-object p1, Landroidx/compose/foundation/layout/b;->b:Landroidx/compose/foundation/layout/FillElement;

    goto :goto_0

    :cond_0
    new-instance v0, Landroidx/compose/foundation/layout/FillElement;

    sget-object v1, LbU;->a:LbU;

    const-string v2, "fillMaxHeight"

    invoke-direct {v0, v1, p1, v2}, Landroidx/compose/foundation/layout/FillElement;-><init>(LbU;FLjava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final d(Lh11;F)Lh11;
    .locals 3

    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v0, p1, v0

    if-nez v0, :cond_0

    sget-object p1, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/FillElement;

    goto :goto_0

    :cond_0
    new-instance v0, Landroidx/compose/foundation/layout/FillElement;

    sget-object v1, LbU;->b:LbU;

    const-string v2, "fillMaxWidth"

    invoke-direct {v0, v1, p1, v2}, Landroidx/compose/foundation/layout/FillElement;-><init>(LbU;FLjava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final e(Lh11;F)Lh11;
    .locals 7

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x1

    const/4 v6, 0x5

    const/4 v1, 0x0

    const/4 v3, 0x0

    move v4, p1

    move v2, p1

    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZI)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final f(Lh11;FF)Lh11;
    .locals 7

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x1

    const/4 v6, 0x5

    const/4 v1, 0x0

    const/4 v3, 0x0

    move v2, p1

    move v4, p2

    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZI)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic g(Lh11;FFI)Lh11;
    .locals 2

    and-int/lit8 v0, p3, 0x1

    const/high16 v1, 0x7fc00000    # Float.NaN

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move p2, v1

    :cond_1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/b;->f(Lh11;FF)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final h(Lh11;F)Lh11;
    .locals 7

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x0

    const/4 v6, 0x5

    const/4 v1, 0x0

    const/4 v3, 0x0

    move v4, p1

    move v2, p1

    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZI)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final i(Lh11;FF)Lh11;
    .locals 6

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x0

    move v3, p1

    move v4, p2

    move v1, p1

    move v2, p2

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZ)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static j(Lh11;FFFFI)Lh11;
    .locals 8

    and-int/lit8 v0, p5, 0x2

    const/high16 v1, 0x7fc00000    # Float.NaN

    if-eqz v0, :cond_0

    move v4, v1

    goto :goto_0

    :cond_0
    move v4, p2

    :goto_0
    and-int/lit8 p2, p5, 0x4

    if-eqz p2, :cond_1

    move v5, v1

    goto :goto_1

    :cond_1
    move v5, p3

    :goto_1
    and-int/lit8 p2, p5, 0x8

    if-eqz p2, :cond_2

    move v6, v1

    goto :goto_2

    :cond_2
    move v6, p4

    :goto_2
    new-instance v2, Landroidx/compose/foundation/layout/a;

    const/4 v7, 0x0

    move v3, p1

    invoke-direct/range {v2 .. v7}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZ)V

    invoke-interface {p0, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final k(F)Lh11;
    .locals 7

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x0

    const/16 v6, 0xa

    const/4 v2, 0x0

    const/4 v4, 0x0

    move v3, p0

    move v1, p0

    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZI)V

    return-object v0
.end method

.method public static final l(Lh11;F)Lh11;
    .locals 6

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x1

    move v2, p1

    move v3, p1

    move v4, p1

    move v1, p1

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZ)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final m(Lh11;FF)Lh11;
    .locals 6

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x1

    move v3, p1

    move v4, p2

    move v1, p1

    move v2, p2

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZ)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final n(Lh11;FFFF)Lh11;
    .locals 6

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x1

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZ)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic o(Lh11;FI)Lh11;
    .locals 2

    sget v0, Ld7;->b:F

    and-int/lit8 p2, p2, 0x4

    const/high16 v1, 0x7fc00000    # Float.NaN

    if-eqz p2, :cond_0

    move v0, v1

    :cond_0
    invoke-static {p0, p1, v1, v0, v1}, Landroidx/compose/foundation/layout/b;->n(Lh11;FFFF)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final p(Lh11;F)Lh11;
    .locals 7

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x1

    const/16 v6, 0xa

    const/4 v2, 0x0

    const/4 v4, 0x0

    move v3, p1

    move v1, p1

    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZI)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final q(Lh11;FF)Lh11;
    .locals 7

    new-instance v0, Landroidx/compose/foundation/layout/a;

    const/4 v5, 0x1

    const/16 v6, 0xa

    const/4 v2, 0x0

    const/4 v4, 0x0

    move v1, p1

    move v3, p2

    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZI)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final r(Lh11;Ln7;Z)Lh11;
    .locals 6

    sget-object v0, LyV0;->l:LCn;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    if-nez p2, :cond_0

    sget-object p1, Landroidx/compose/foundation/layout/b;->f:Landroidx/compose/foundation/layout/d;

    goto :goto_0

    :cond_0
    sget-object v0, LyV0;->k:LCn;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    if-nez p2, :cond_1

    sget-object p1, Landroidx/compose/foundation/layout/b;->g:Landroidx/compose/foundation/layout/d;

    goto :goto_0

    :cond_1
    new-instance v0, Landroidx/compose/foundation/layout/d;

    sget-object v1, LbU;->a:LbU;

    new-instance v3, Lca;

    const/16 v2, 0x16

    invoke-direct {v3, p1, v2}, Lca;-><init>(Ljava/lang/Object;I)V

    const-string v5, "wrapContentHeight"

    move-object v4, p1

    move v2, p2

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/d;-><init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic s(Lh11;)Lh11;
    .locals 2

    sget-object v0, LyV0;->l:LCn;

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/layout/b;->r(Lh11;Ln7;Z)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static t(Lh11;I)Lh11;
    .locals 6

    sget-object v4, LyV0;->f:LDn;

    invoke-virtual {v4, v4}, LDn;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Landroidx/compose/foundation/layout/b;->h:Landroidx/compose/foundation/layout/d;

    goto :goto_0

    :cond_0
    sget-object p1, LyV0;->b:LDn;

    invoke-virtual {v4, p1}, LDn;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Landroidx/compose/foundation/layout/b;->i:Landroidx/compose/foundation/layout/d;

    goto :goto_0

    :cond_1
    new-instance v0, Landroidx/compose/foundation/layout/d;

    sget-object v1, LbU;->c:LbU;

    new-instance v3, Lca;

    const/16 p1, 0x17

    invoke-direct {v3, v4, p1}, Lca;-><init>(Ljava/lang/Object;I)V

    const-string v5, "wrapContentSize"

    const/4 v2, 0x0

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/d;-><init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final u(Lh11;Ll7;Z)Lh11;
    .locals 6

    sget-object v0, LyV0;->o:LBn;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    if-nez p2, :cond_0

    sget-object p1, Landroidx/compose/foundation/layout/b;->d:Landroidx/compose/foundation/layout/d;

    goto :goto_0

    :cond_0
    sget-object v0, LyV0;->n:LBn;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    if-nez p2, :cond_1

    sget-object p1, Landroidx/compose/foundation/layout/b;->e:Landroidx/compose/foundation/layout/d;

    goto :goto_0

    :cond_1
    new-instance v0, Landroidx/compose/foundation/layout/d;

    sget-object v1, LbU;->b:LbU;

    new-instance v3, Lca;

    const/16 v2, 0x15

    invoke-direct {v3, p1, v2}, Lca;-><init>(Ljava/lang/Object;I)V

    const-string v5, "wrapContentWidth"

    move-object v4, p1

    move v2, p2

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/d;-><init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method
