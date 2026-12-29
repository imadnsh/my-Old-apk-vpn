.class public final LX10;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LX10;

.field public static final b:LJ10;

.field public static final c:LF10;

.field public static final d:LT10;

.field public static final e:LT10;

.field public static final f:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LX10;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LX10;->a:LX10;

    sget-object v0, LJ10;->a:LJ10;

    sput-object v0, LX10;->b:LJ10;

    new-instance v0, LF10;

    sget-object v1, LG10;->a:[LG10;

    const-string v1, "unknown class"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    const-string v2, "<Error class: %s>"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lo41;->g(Ljava/lang/String;)Lo41;

    move-result-object v1

    invoke-direct {v0, v1}, LF10;-><init>(Lo41;)V

    sput-object v0, LX10;->c:LF10;

    sget-object v0, LW10;->h:LW10;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/String;

    invoke-static {v0, v2}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v0

    sput-object v0, LX10;->d:LT10;

    sget-object v0, LW10;->u:LW10;

    new-array v1, v1, [Ljava/lang/String;

    invoke-static {v0, v1}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v0

    sput-object v0, LX10;->e:LT10;

    new-instance v0, LN10;

    invoke-direct {v0}, LN10;-><init>()V

    invoke-static {v0}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, LX10;->f:Ljava/util/Set;

    return-void
.end method

.method public static final varargs a(LR10;Z[Ljava/lang/String;)LQ10;
    .locals 2

    const-string v0, "formatParams"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    new-instance p1, Lta2;

    array-length v1, p2

    invoke-static {p2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    invoke-direct {p1, p0, p2}, LQ10;-><init>(LR10;[Ljava/lang/String;)V

    return-object p1

    :cond_0
    new-instance p1, LQ10;

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    invoke-direct {p1, p0, p2}, LQ10;-><init>(LR10;[Ljava/lang/String;)V

    return-object p1
.end method

.method public static final varargs b(LR10;[Ljava/lang/String;)LQ10;
    .locals 1

    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    const/4 v0, 0x0

    invoke-static {p0, v0, p1}, LX10;->a(LR10;Z[Ljava/lang/String;)LQ10;

    move-result-object p0

    return-object p0
.end method

.method public static final varargs c(LW10;[Ljava/lang/String;)LT10;
    .locals 2

    const-string v0, "kind"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    const-string v0, "formatParams"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    invoke-static {p0, v0}, LX10;->d(LW10;[Ljava/lang/String;)LV10;

    move-result-object v0

    array-length v1, p1

    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    sget-object v1, Ls00;->a:Ls00;

    invoke-static {p0, v1, v0, p1}, LX10;->e(LW10;Ljava/util/List;Lig2;[Ljava/lang/String;)LT10;

    move-result-object p0

    return-object p0
.end method

.method public static varargs d(LW10;[Ljava/lang/String;)LV10;
    .locals 2

    const-string v0, "kind"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "formatParams"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LV10;

    array-length v1, p1

    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    invoke-direct {v0, p0, p1}, LV10;-><init>(LW10;[Ljava/lang/String;)V

    return-object v0
.end method

.method public static varargs e(LW10;Ljava/util/List;Lig2;[Ljava/lang/String;)LT10;
    .locals 8

    const-string v0, "kind"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "formatParams"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LT10;

    sget-object v0, LR10;->e:LR10;

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, LX10;->b(LR10;[Ljava/lang/String;)LQ10;

    move-result-object v3

    array-length v0, p3

    invoke-static {p3, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p3

    move-object v7, p3

    check-cast v7, [Ljava/lang/String;

    const/4 v6, 0x0

    move-object v4, p0

    move-object v5, p1

    move-object v2, p2

    invoke-direct/range {v1 .. v7}, LT10;-><init>(Lig2;LQ10;LW10;Ljava/util/List;Z[Ljava/lang/String;)V

    return-object v1
.end method

.method public static final f(LlM;)Z
    .locals 1

    if-eqz p0, :cond_1

    instance-of v0, p0, LF10;

    if-nez v0, :cond_0

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v0

    instance-of v0, v0, LF10;

    if-nez v0, :cond_0

    sget-object v0, LX10;->b:LJ10;

    if-ne p0, v0, :cond_1

    :cond_0
    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method
