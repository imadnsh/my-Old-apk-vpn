.class public final LFG1;
.super LQ01;
.source "SourceFile"


# direct methods
.method public constructor <init>(LQ01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "parentModel"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentProperty"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, LQ01;-><init>(LQ01;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final getLogLevel()LfS0;
    .locals 7

    const-string v0, "logLevel"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    instance-of v2, v0, LfS0;

    if-eqz v2, :cond_1

    move-object v1, v0

    check-cast v1, Ljava/lang/Enum;

    goto :goto_1

    :cond_1
    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_3

    invoke-static {}, LfS0;->values()[LfS0;

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_4

    aget-object v5, v2, v4

    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    move-object v1, v5

    goto :goto_1

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    move-object v1, v0

    check-cast v1, LfS0;

    :cond_4
    :goto_1
    check-cast v1, LfS0;

    return-object v1
.end method

.method public final isEnabled()Z
    .locals 2

    const-string v0, "isEnabled"

    sget-object v1, LFG1$a;->i:LFG1$a;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method
