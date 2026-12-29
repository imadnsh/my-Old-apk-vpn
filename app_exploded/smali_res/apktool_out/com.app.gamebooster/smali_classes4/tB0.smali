.class public abstract LtB0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:LsB0;


# instance fields
.field public final a:LEB0;

.field public final b:Lyj1;

.field public final c:LxZ1;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, LsB0;

    new-instance v1, LEB0;

    const/4 v9, 0x1

    sget-object v10, Ljx;->b:Ljx;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    const-string v7, "    "

    const-string v8, "type"

    invoke-direct/range {v1 .. v10}, LEB0;-><init>(ZZZZZLjava/lang/String;Ljava/lang/String;ZLjx;)V

    sget-object v2, LpY0;->d:Lyj1;

    invoke-direct {v0, v1, v2}, LtB0;-><init>(LEB0;Lyj1;)V

    sput-object v0, LtB0;->d:LsB0;

    return-void
.end method

.method public constructor <init>(LEB0;Lyj1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LtB0;->a:LEB0;

    iput-object p2, p0, LtB0;->b:Lyj1;

    new-instance p1, LxZ1;

    const/16 p2, 0xe

    invoke-direct {p1, p2}, LxZ1;-><init>(I)V

    iput-object p1, p0, LtB0;->c:LxZ1;

    return-void
.end method


# virtual methods
.method public final a(LyF0;LOB0;)Ljava/lang/Object;
    .locals 3

    const-string v0, "deserializer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p2, LfC0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v0, LvC0;

    check-cast p2, LfC0;

    const/16 v2, 0xc

    invoke-direct {v0, p0, p2, v1, v2}, LvC0;-><init>(LtB0;LfC0;Ljava/lang/String;I)V

    goto :goto_1

    :cond_0
    instance-of v0, p2, LyB0;

    if-eqz v0, :cond_1

    new-instance v0, LwC0;

    check-cast p2, LyB0;

    invoke-direct {v0, p0, p2}, LwC0;-><init>(LtB0;LyB0;)V

    goto :goto_1

    :cond_1
    instance-of v0, p2, LYB0;

    if-nez v0, :cond_3

    sget-object v0, LbC0;->INSTANCE:LbC0;

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    :goto_0
    new-instance v0, LmC0;

    check-cast p2, LkC0;

    invoke-direct {v0, p0, p2, v1}, LmC0;-><init>(LtB0;LOB0;Ljava/lang/String;)V

    :goto_1
    invoke-virtual {v0, p1}, Ld1;->t(LyF0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final b(LyF0;Ljava/lang/String;)Ljava/lang/Object;
    .locals 3

    const-string v0, "string"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lr12;

    invoke-direct {v0, p2}, Lr12;-><init>(Ljava/lang/String;)V

    new-instance p2, Lj12;

    sget-object v1, LQv2;->c:LQv2;

    invoke-interface {p1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v2

    invoke-direct {p2, p0, v1, v0, v2}, Lj12;-><init>(LtB0;LQv2;Lc1;LAQ1;)V

    invoke-virtual {p2, p1}, Lj12;->t(LyF0;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0}, Lc1;->o()V

    return-object p1
.end method

.method public final c(LyF0;Ljava/lang/Object;)Ljava/lang/String;
    .locals 4

    const-string v0, "array"

    const-string v1, "serializer"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ldm;

    const/4 v2, 0x6

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Ldm;-><init>(IZ)V

    sget-object v2, LUv;->c:LUv;

    const/16 v3, 0x80

    invoke-virtual {v2, v3}, LXr;->b(I)[C

    move-result-object v3

    iput-object v3, v1, Ldm;->c:Ljava/lang/Object;

    :try_start_0
    invoke-static {p0, v1, p1, p2}, LY51;->u(LtB0;Ldm;LyF0;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ldm;->toString()Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p2, v1, Ldm;->c:Ljava/lang/Object;

    check-cast p2, [C

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, p2}, LXr;->a([C)V

    return-object p1

    :catchall_0
    move-exception p1

    sget-object p2, LUv;->c:LUv;

    iget-object v1, v1, Ldm;->c:Ljava/lang/Object;

    check-cast v1, [C

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v1}, LXr;->a([C)V

    throw p1
.end method
