.class public final Lio/sentry/J0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/J0;->a:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lio/sentry/J0;->a:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public a()Lio/sentry/E0;
    .locals 2

    iget-object v0, p0, Lio/sentry/J0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/E0;

    return-object v0
.end method

.method public b()Z
    .locals 3

    iget-object v0, p0, Lio/sentry/J0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v0

    invoke-virtual {p0}, Lio/sentry/J0;->d()V

    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v1

    instance-of v1, v1, Lio/sentry/H0;

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v1

    check-cast v1, Lio/sentry/H0;

    invoke-virtual {p0}, Lio/sentry/J0;->d()V

    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v2

    check-cast v2, Lio/sentry/G0;

    if-eqz v1, :cond_2

    if-eqz v0, :cond_2

    if-eqz v2, :cond_2

    iget-object v2, v2, Lio/sentry/G0;->a:Ljava/util/HashMap;

    iget-object v1, v1, Lio/sentry/H0;->a:Ljava/lang/String;

    invoke-interface {v0}, Lio/sentry/E0;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v2, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v1

    instance-of v1, v1, Lio/sentry/F0;

    if-eqz v1, :cond_2

    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v1

    check-cast v1, Lio/sentry/F0;

    if-eqz v0, :cond_2

    if-eqz v1, :cond_2

    iget-object v1, v1, Lio/sentry/F0;->a:Ljava/util/ArrayList;

    invoke-interface {v0}, Lio/sentry/E0;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public c(Lio/sentry/D0;)Z
    .locals 2

    invoke-interface {p1}, Lio/sentry/D0;->g()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v0

    if-nez v0, :cond_0

    if-eqz p1, :cond_0

    new-instance v0, Lio/sentry/I0;

    invoke-direct {v0, p1}, Lio/sentry/I0;-><init>(Ljava/lang/Object;)V

    iget-object p1, p0, Lio/sentry/J0;->a:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/H0;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v0

    check-cast v0, Lio/sentry/H0;

    invoke-virtual {p0}, Lio/sentry/J0;->d()V

    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v1

    check-cast v1, Lio/sentry/G0;

    iget-object v1, v1, Lio/sentry/G0;->a:Ljava/util/HashMap;

    iget-object v0, v0, Lio/sentry/H0;->a:Ljava/lang/String;

    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/F0;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lio/sentry/J0;->a()Lio/sentry/E0;

    move-result-object v0

    check-cast v0, Lio/sentry/F0;

    iget-object v0, v0, Lio/sentry/F0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public d()V
    .locals 2

    iget-object v0, p0, Lio/sentry/J0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    return-void
.end method
