.class public final LFu0;
.super LOg2;
.source "SourceFile"


# instance fields
.field public final b:[LEg2;

.field public final c:[LIg2;

.field public final d:Z


# direct methods
.method public constructor <init>([LEg2;[LIg2;Z)V
    .locals 1

    const-string v0, "parameters"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFu0;->b:[LEg2;

    iput-object p2, p0, LFu0;->c:[LIg2;

    iput-boolean p3, p0, LFu0;->d:Z

    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    iget-boolean v0, p0, LFu0;->d:Z

    return v0
.end method

.method public final d(LtI0;)LIg2;
    .locals 4

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object p1

    invoke-interface {p1}, Lig2;->c()Lzx;

    move-result-object p1

    instance-of v0, p1, LEg2;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, LEg2;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {p1}, LEg2;->getIndex()I

    move-result v0

    iget-object v2, p0, LFu0;->b:[LEg2;

    array-length v3, v2

    if-ge v0, v3, :cond_2

    aget-object v2, v2, v0

    invoke-interface {v2}, Lzx;->o()Lig2;

    move-result-object v2

    invoke-interface {p1}, Lzx;->o()Lig2;

    move-result-object p1

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LFu0;->c:[LIg2;

    aget-object p1, p1, v0

    return-object p1

    :cond_2
    :goto_1
    return-object v1
.end method

.method public final e()Z
    .locals 1

    iget-object v0, p0, LFu0;->c:[LIg2;

    array-length v0, v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
