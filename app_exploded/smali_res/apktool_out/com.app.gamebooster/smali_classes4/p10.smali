.class public abstract Lp10;
.super LG;
.source "SourceFile"


# direct methods
.method public constructor <init>(LuJ1;I)V
    .locals 0

    packed-switch p2, :pswitch_data_0

    invoke-direct {p0, p1}, LG;-><init>(LuJ1;)V

    return-void

    :pswitch_0
    const-string p2, "database"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, LG;-><init>(LuJ1;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public abstract p(LA32;Ljava/lang/Object;)V
.end method

.method public q(Ljava/lang/Object;)V
    .locals 1

    invoke-virtual {p0}, LG;->a()LA32;

    move-result-object v0

    :try_start_0
    invoke-virtual {p0, v0, p1}, Lp10;->p(LA32;Ljava/lang/Object;)V

    invoke-interface {v0}, LA32;->F()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v0}, LG;->l(LA32;)V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {p0, v0}, LG;->l(LA32;)V

    throw p1
.end method

.method public s([Ljava/lang/Object;)V
    .locals 4

    invoke-virtual {p0}, LG;->a()LA32;

    move-result-object v0

    :try_start_0
    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, p1, v2

    invoke-virtual {p0, v0, v3}, Lp10;->p(LA32;Ljava/lang/Object;)V

    invoke-interface {v0}, LA32;->F()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-virtual {p0, v0}, LG;->l(LA32;)V

    return-void

    :goto_1
    invoke-virtual {p0, v0}, LG;->l(LA32;)V

    throw p1
.end method
