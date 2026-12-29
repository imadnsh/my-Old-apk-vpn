.class public final LgU;
.super LOg2;
.source "SourceFile"


# instance fields
.field public final b:LOg2;

.field public final c:LOg2;


# direct methods
.method public constructor <init>(LOg2;LOg2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LgU;->b:LOg2;

    iput-object p2, p0, LgU;->c:LOg2;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, LgU;->b:LOg2;

    invoke-virtual {v0}, LOg2;->a()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LgU;->c:LOg2;

    invoke-virtual {v0}, LOg2;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final b()Z
    .locals 1

    iget-object v0, p0, LgU;->b:LOg2;

    invoke-virtual {v0}, LOg2;->b()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LgU;->c:LOg2;

    invoke-virtual {v0}, LOg2;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final c(LUd;)LUd;
    .locals 1

    const-string v0, "annotations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LgU;->b:LOg2;

    invoke-virtual {v0, p1}, LOg2;->c(LUd;)LUd;

    move-result-object p1

    iget-object v0, p0, LgU;->c:LOg2;

    invoke-virtual {v0, p1}, LOg2;->c(LUd;)LUd;

    move-result-object p1

    return-object p1
.end method

.method public final d(LtI0;)LIg2;
    .locals 1

    iget-object v0, p0, LgU;->b:LOg2;

    invoke-virtual {v0, p1}, LOg2;->d(LtI0;)LIg2;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, LgU;->c:LOg2;

    invoke-virtual {v0, p1}, LOg2;->d(LtI0;)LIg2;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public final f(LtI0;LRl2;)LtI0;
    .locals 1

    const-string v0, "topLevelType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "position"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LgU;->b:LOg2;

    invoke-virtual {v0, p1, p2}, LOg2;->f(LtI0;LRl2;)LtI0;

    move-result-object p1

    iget-object v0, p0, LgU;->c:LOg2;

    invoke-virtual {v0, p1, p2}, LOg2;->f(LtI0;LRl2;)LtI0;

    move-result-object p1

    return-object p1
.end method
