.class public final LUB0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAQ1;


# instance fields
.field public final a:Lv42;


# direct methods
.method public constructor <init>(Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LUB0;->a:Lv42;

    return-void
.end method


# virtual methods
.method public final a()LAQ1;
    .locals 1

    iget-object v0, p0, LUB0;->a:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAQ1;

    return-object v0
.end method

.method public final b()LQF0;
    .locals 1

    invoke-virtual {p0}, LUB0;->a()LAQ1;

    move-result-object v0

    invoke-interface {v0}, LAQ1;->b()LQF0;

    move-result-object v0

    return-object v0
.end method

.method public final c()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final d(Ljava/lang/String;)I
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LUB0;->a()LAQ1;

    move-result-object v0

    invoke-interface {v0, p1}, LAQ1;->d(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public final e()I
    .locals 1

    invoke-virtual {p0}, LUB0;->a()LAQ1;

    move-result-object v0

    invoke-interface {v0}, LAQ1;->e()I

    move-result v0

    return v0
.end method

.method public final f(I)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LUB0;->a()LAQ1;

    move-result-object v0

    invoke-interface {v0, p1}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final g(I)Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, LUB0;->a()LAQ1;

    move-result-object v0

    invoke-interface {v0, p1}, LAQ1;->g(I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final h(I)LAQ1;
    .locals 1

    invoke-virtual {p0}, LUB0;->a()LAQ1;

    move-result-object v0

    invoke-interface {v0, p1}, LAQ1;->h(I)LAQ1;

    move-result-object p1

    return-object p1
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LUB0;->a()LAQ1;

    move-result-object v0

    invoke-interface {v0}, LAQ1;->i()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final isInline()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final j(I)Z
    .locals 1

    invoke-virtual {p0}, LUB0;->a()LAQ1;

    move-result-object v0

    invoke-interface {v0, p1}, LAQ1;->j(I)Z

    move-result p1

    return p1
.end method
