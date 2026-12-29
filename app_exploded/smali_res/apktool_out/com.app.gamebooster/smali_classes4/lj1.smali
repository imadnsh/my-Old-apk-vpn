.class public final Llj1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Llj1;

.field public static final b:Ljava/util/concurrent/atomic/AtomicLong;

.field public static final c:Lg02;

.field public static final d:LuD1;

.field public static final e:Ljava/util/LinkedHashMap;

.field public static f:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Llj1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Llj1;->a:Llj1;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    sput-object v0, Llj1;->b:Ljava/util/concurrent/atomic/AtomicLong;

    sget-object v0, Ls00;->a:Ls00;

    invoke-static {v0}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v0

    sput-object v0, Llj1;->c:Lg02;

    new-instance v1, LuD1;

    invoke-direct {v1, v0}, LuD1;-><init>(Lg02;)V

    sput-object v1, Llj1;->d:LuD1;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, Llj1;->e:Ljava/util/LinkedHashMap;

    return-void
.end method

.method public static a(JJ)V
    .locals 15

    sget-object v0, Llj1;->c:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkj1;

    iget-wide v4, v3, Lkj1;->a:J

    iget-object v14, v3, Lkj1;->f:Lmj1;

    cmp-long v4, v4, p0

    if-nez v4, :cond_0

    sget-object v4, Lmj1;->b:Lmj1;

    if-ne v14, v4, :cond_0

    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v13

    iget-wide v7, v3, Lkj1;->a:J

    iget v9, v3, Lkj1;->b:I

    iget-object v10, v3, Lkj1;->c:Ljava/lang/String;

    iget-wide v11, v3, Lkj1;->d:J

    new-instance v6, Lkj1;

    invoke-direct/range {v6 .. v14}, Lkj1;-><init>(JILjava/lang/String;JLjava/lang/Long;Lmj1;)V

    move-object v3, v6

    :cond_0
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method public static b(Lkj1;)V
    .locals 3

    sget-object v0, Llj1;->c:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-static {v1}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2, p0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result p0

    const/16 v2, 0x64

    if-le p0, v2, :cond_0

    invoke-static {v1}, LUv2;->H(Ljava/util/List;)I

    move-result p0

    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p0, 0x0

    invoke-virtual {v0, p0, v1}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method
