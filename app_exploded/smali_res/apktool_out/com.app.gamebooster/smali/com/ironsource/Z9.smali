.class public Lcom/ironsource/Z9;
.super Lcom/ironsource/B3;
.source "SourceFile"


# static fields
.field private static R:Lcom/ironsource/Z9;


# instance fields
.field private P:Ljava/lang/String;

.field private final Q:Lcom/ironsource/c9;


# direct methods
.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/ironsource/B3;-><init>()V

    invoke-static {}, Lcom/ironsource/dc;->o0()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->s()Lcom/ironsource/c9;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/Z9;->Q:Lcom/ironsource/c9;

    const-string v0, "ironbeast"

    iput-object v0, p0, Lcom/ironsource/B3;->H:Ljava/lang/String;

    const/4 v0, 0x2

    iput v0, p0, Lcom/ironsource/B3;->G:I

    const-string v0, "IS"

    iput-object v0, p0, Lcom/ironsource/B3;->I:Ljava/lang/String;

    const-string v0, ""

    iput-object v0, p0, Lcom/ironsource/Z9;->P:Ljava/lang/String;

    return-void
.end method

.method public static declared-synchronized i()Lcom/ironsource/Z9;
    .locals 2

    const-class v0, Lcom/ironsource/Z9;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/ironsource/Z9;->R:Lcom/ironsource/Z9;

    if-nez v1, :cond_0

    new-instance v1, Lcom/ironsource/Z9;

    invoke-direct {v1}, Lcom/ironsource/Z9;-><init>()V

    sput-object v1, Lcom/ironsource/Z9;->R:Lcom/ironsource/Z9;

    invoke-virtual {v1}, Lcom/ironsource/B3;->e()V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    sget-object v1, Lcom/ironsource/Z9;->R:Lcom/ironsource/Z9;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method


# virtual methods
.method public c(Lcom/ironsource/N5;)I
    .locals 1

    invoke-virtual {p1}, Lcom/ironsource/N5;->c()I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ironsource/B3;->f(I)I

    move-result p1

    sget-object v0, Lcom/ironsource/B3$e;->f:Lcom/ironsource/B3$e;

    invoke-virtual {v0}, Lcom/ironsource/B3$e;->b()I

    move-result v0

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lcom/ironsource/Z9;->Q:Lcom/ironsource/c9;

    sget-object v0, Lcom/ironsource/mediationsdk/IronSource$a;->d:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-interface {p1, v0}, Lcom/ironsource/c9;->a(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result p1

    return p1

    :cond_0
    sget-object v0, Lcom/ironsource/B3$e;->e:Lcom/ironsource/B3$e;

    invoke-virtual {v0}, Lcom/ironsource/B3$e;->b()I

    move-result v0

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Lcom/ironsource/Z9;->Q:Lcom/ironsource/c9;

    sget-object v0, Lcom/ironsource/mediationsdk/IronSource$a;->e:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-interface {p1, v0}, Lcom/ironsource/c9;->a(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result p1

    return p1

    :cond_1
    iget-object p1, p0, Lcom/ironsource/Z9;->Q:Lcom/ironsource/c9;

    sget-object v0, Lcom/ironsource/mediationsdk/IronSource$a;->c:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-interface {p1, v0}, Lcom/ironsource/c9;->a(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result p1

    return p1
.end method

.method public d()V
    .locals 2

    .line 14
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->g1:Lcom/ironsource/O5;

    .line 15
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 16
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->h1:Lcom/ironsource/O5;

    .line 17
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 18
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->i1:Lcom/ironsource/O5;

    .line 19
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 20
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->j1:Lcom/ironsource/O5;

    .line 21
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 22
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->B1:Lcom/ironsource/O5;

    .line 23
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 24
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->K1:Lcom/ironsource/O5;

    .line 25
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 26
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->I1:Lcom/ironsource/O5;

    .line 27
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 28
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->J1:Lcom/ironsource/O5;

    .line 29
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 30
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->f2:Lcom/ironsource/O5;

    .line 31
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 32
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->A2:Lcom/ironsource/O5;

    .line 33
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 34
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->m2:Lcom/ironsource/O5;

    .line 35
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 36
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->J2:Lcom/ironsource/O5;

    .line 37
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 38
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->F2:Lcom/ironsource/O5;

    .line 39
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 40
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->g2:Lcom/ironsource/O5;

    .line 41
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 42
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->n2:Lcom/ironsource/O5;

    .line 43
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 44
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->h2:Lcom/ironsource/O5;

    .line 45
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 46
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->L2:Lcom/ironsource/O5;

    .line 47
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 48
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->o2:Lcom/ironsource/O5;

    .line 49
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 50
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->M2:Lcom/ironsource/O5;

    .line 51
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 52
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->i2:Lcom/ironsource/O5;

    .line 53
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 54
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->p2:Lcom/ironsource/O5;

    .line 55
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 56
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->k2:Lcom/ironsource/O5;

    .line 57
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 58
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->g3:Lcom/ironsource/O5;

    .line 59
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 60
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->s3:Lcom/ironsource/O5;

    .line 61
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 62
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->h3:Lcom/ironsource/O5;

    .line 63
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 64
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->i3:Lcom/ironsource/O5;

    .line 65
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 66
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->v3:Lcom/ironsource/O5;

    .line 67
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    .line 68
    iget-object v0, p0, Lcom/ironsource/B3;->J:Ljava/util/Set;

    sget-object v1, Lcom/ironsource/O5;->l3:Lcom/ironsource/O5;

    .line 69
    invoke-static {v1, v0}, LLz;->v(Lcom/ironsource/O5;Ljava/util/Set;)V

    return-void
.end method

.method public d(Lcom/ironsource/N5;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/ironsource/N5;->c()I

    move-result p1

    .line 2
    sget-object v0, Lcom/ironsource/O5;->j1:Lcom/ironsource/O5;

    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->k1:Lcom/ironsource/O5;

    .line 3
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->E1:Lcom/ironsource/O5;

    .line 4
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->M1:Lcom/ironsource/O5;

    .line 5
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->L1:Lcom/ironsource/O5;

    .line 6
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->k2:Lcom/ironsource/O5;

    .line 7
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->X2:Lcom/ironsource/O5;

    .line 8
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->W2:Lcom/ironsource/O5;

    .line 9
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->i3:Lcom/ironsource/O5;

    .line 10
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->l3:Lcom/ironsource/O5;

    .line 11
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->B3:Lcom/ironsource/O5;

    .line 12
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    sget-object v0, Lcom/ironsource/O5;->A3:Lcom/ironsource/O5;

    .line 13
    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public e(I)Ljava/lang/String;
    .locals 0

    iget-object p1, p0, Lcom/ironsource/Z9;->P:Ljava/lang/String;

    return-object p1
.end method

.method public f(Lcom/ironsource/N5;)V
    .locals 1

    invoke-virtual {p1}, Lcom/ironsource/N5;->b()Lorg/json/JSONObject;

    move-result-object p1

    const-string v0, "placement"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/Z9;->P:Ljava/lang/String;

    return-void
.end method

.method public j(Lcom/ironsource/N5;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method
