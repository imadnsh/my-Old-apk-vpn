.class public final LTi0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final k:Lzc0;

.field public static final l:Lz60;

.field public static final m:Lbc2;

.field public static final n:Lcc2;


# instance fields
.field public final a:Ljava/lang/ThreadLocal;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;

.field public final c:LiV1;

.field public final d:LwB0;

.field public final e:Ljava/util/List;

.field public final f:Z

.field public final g:Lzc0;

.field public final h:Ljava/util/List;

.field public final i:Ljava/util/List;

.field public final j:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lzc0;->d:Lzc0;

    sput-object v0, LTi0;->k:Lzc0;

    sget-object v0, LG60;->a:Lz60;

    sput-object v0, LTi0;->l:Lz60;

    sget-object v0, Lfc2;->a:Lbc2;

    sput-object v0, LTi0;->m:Lbc2;

    sget-object v0, Lfc2;->b:Lcc2;

    sput-object v0, LTi0;->n:Lcc2;

    return-void
.end method

.method public constructor <init>()V
    .locals 14

    .line 1
    sget-object v1, LM20;->c:LM20;

    .line 2
    sget-object v3, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 3
    sget-object v8, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 4
    sget-object v11, LTi0;->m:Lbc2;

    sget-object v12, LTi0;->n:Lcc2;

    .line 5
    sget-object v2, LTi0;->l:Lz60;

    const/4 v4, 0x1

    sget-object v5, LTi0;->k:Lzc0;

    const/4 v6, 0x1

    const/4 v7, 0x1

    move-object v9, v8

    move-object v10, v8

    move-object v13, v8

    move-object v0, p0

    invoke-direct/range {v0 .. v13}, LTi0;-><init>(LM20;LH60;Ljava/util/Map;ZLzc0;ZILjava/util/List;Ljava/util/List;Ljava/util/List;Lfc2;Lfc2;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(LM20;LH60;Ljava/util/Map;ZLzc0;ZILjava/util/List;Ljava/util/List;Ljava/util/List;Lfc2;Lfc2;Ljava/util/List;)V
    .locals 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, LTi0;->a:Ljava/lang/ThreadLocal;

    .line 8
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, LTi0;->b:Ljava/util/concurrent/ConcurrentHashMap;

    move-object v0, p3

    move-object p3, p2

    .line 9
    new-instance p2, LiV1;

    invoke-direct {p2, v0, p6, p13}, LiV1;-><init>(Ljava/util/Map;ZLjava/util/List;)V

    iput-object p2, p0, LTi0;->c:LiV1;

    .line 10
    iput-boolean p4, p0, LTi0;->f:Z

    .line 11
    iput-object p5, p0, LTi0;->g:Lzc0;

    .line 12
    iput-object p8, p0, LTi0;->h:Ljava/util/List;

    .line 13
    iput-object p9, p0, LTi0;->i:Ljava/util/List;

    .line 14
    iput-object p13, p0, LTi0;->j:Ljava/util/List;

    .line 15
    new-instance p8, Ljava/util/ArrayList;

    invoke-direct {p8}, Ljava/util/ArrayList;-><init>()V

    .line 16
    sget-object p4, LXf2;->A:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    sget-object p4, Lfc2;->a:Lbc2;

    if-ne p11, p4, :cond_0

    .line 18
    sget-object p4, LYc1;->c:LDc1;

    goto :goto_0

    .line 19
    :cond_0
    new-instance p4, LDc1;

    const/4 p5, 0x1

    invoke-direct {p4, p11, p5}, LDc1;-><init>(Ljava/lang/Object;I)V

    .line 20
    :goto_0
    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    invoke-virtual {p8, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    invoke-virtual {p8, p10}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 23
    sget-object p4, LXf2;->p:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    sget-object p4, LXf2;->g:LOf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    sget-object p4, LXf2;->d:LOf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    sget-object p4, LXf2;->e:LOf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    sget-object p4, LXf2;->f:LOf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 p4, 0x1

    if-ne p7, p4, :cond_1

    .line 28
    sget-object p4, LXf2;->k:Lsf2;

    goto :goto_1

    .line 29
    :cond_1
    new-instance p4, LQi0;

    invoke-direct {p4}, LQi0;-><init>()V

    .line 30
    :goto_1
    new-instance p5, LOf2;

    sget-object p6, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    const-class p7, Ljava/lang/Long;

    invoke-direct {p5, p6, p7, p4}, LOf2;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lpf2;)V

    .line 31
    invoke-virtual {p8, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    new-instance p5, LPi0;

    const/4 p6, 0x0

    .line 33
    invoke-direct {p5, p6}, LPi0;-><init>(I)V

    .line 34
    new-instance p6, LOf2;

    sget-object p7, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    const-class p9, Ljava/lang/Double;

    invoke-direct {p6, p7, p9, p5}, LOf2;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lpf2;)V

    .line 35
    invoke-virtual {p8, p6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    new-instance p5, LPi0;

    const/4 p6, 0x1

    .line 37
    invoke-direct {p5, p6}, LPi0;-><init>(I)V

    .line 38
    new-instance p6, LOf2;

    sget-object p7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const-class p9, Ljava/lang/Float;

    invoke-direct {p6, p7, p9, p5}, LOf2;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lpf2;)V

    .line 39
    invoke-virtual {p8, p6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    sget-object p5, Lfc2;->b:Lcc2;

    if-ne p12, p5, :cond_2

    .line 41
    sget-object p5, LRi0;->c:LDc1;

    goto :goto_2

    .line 42
    :cond_2
    new-instance p5, LRi0;

    const/4 p6, 0x3

    invoke-direct {p5, p12, p6}, LRi0;-><init>(Ljava/lang/Object;I)V

    .line 43
    new-instance p6, LDc1;

    const/4 p7, 0x0

    invoke-direct {p6, p5, p7}, LDc1;-><init>(Ljava/lang/Object;I)V

    move-object p5, p6

    .line 44
    :goto_2
    invoke-virtual {p8, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    sget-object p5, LXf2;->h:LNf2;

    invoke-virtual {p8, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    sget-object p5, LXf2;->i:LNf2;

    invoke-virtual {p8, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    new-instance p5, LRi0;

    const/4 p6, 0x0

    invoke-direct {p5, p4, p6}, LRi0;-><init>(Ljava/lang/Object;I)V

    .line 48
    invoke-virtual {p5}, Lpf2;->nullSafe()Lpf2;

    move-result-object p5

    .line 49
    new-instance p6, LNf2;

    const/4 p7, 0x0

    const-class p9, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {p6, p9, p5, p7}, LNf2;-><init>(Ljava/lang/Object;Lpf2;I)V

    .line 50
    invoke-virtual {p8, p6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    new-instance p5, LRi0;

    const/4 p6, 0x1

    invoke-direct {p5, p4, p6}, LRi0;-><init>(Ljava/lang/Object;I)V

    .line 52
    invoke-virtual {p5}, Lpf2;->nullSafe()Lpf2;

    move-result-object p4

    .line 53
    new-instance p5, LNf2;

    const/4 p6, 0x0

    const-class p7, Ljava/util/concurrent/atomic/AtomicLongArray;

    invoke-direct {p5, p7, p4, p6}, LNf2;-><init>(Ljava/lang/Object;Lpf2;I)V

    .line 54
    invoke-virtual {p8, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    sget-object p4, LXf2;->j:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    sget-object p4, LXf2;->l:LOf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    sget-object p4, LXf2;->q:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    sget-object p4, LXf2;->r:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    sget-object p4, LXf2;->m:Lxf2;

    .line 60
    new-instance p5, LNf2;

    const-class p7, Ljava/math/BigDecimal;

    invoke-direct {p5, p7, p4, p6}, LNf2;-><init>(Ljava/lang/Object;Lpf2;I)V

    .line 61
    invoke-virtual {p8, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    sget-object p4, LXf2;->n:Lyf2;

    .line 63
    new-instance p5, LNf2;

    const-class p7, Ljava/math/BigInteger;

    invoke-direct {p5, p7, p4, p6}, LNf2;-><init>(Ljava/lang/Object;Lpf2;I)V

    .line 64
    invoke-virtual {p8, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    sget-object p4, LXf2;->o:Lzf2;

    .line 66
    new-instance p5, LNf2;

    const-class p7, LgK0;

    invoke-direct {p5, p7, p4, p6}, LNf2;-><init>(Ljava/lang/Object;Lpf2;I)V

    .line 67
    invoke-virtual {p8, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    sget-object p4, LXf2;->s:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    sget-object p4, LXf2;->t:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    sget-object p4, LXf2;->v:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    sget-object p4, LXf2;->w:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    sget-object p4, LXf2;->y:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    sget-object p4, LXf2;->u:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    sget-object p4, LXf2;->b:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    sget-object p4, LKN;->c:LHN;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    sget-object p4, LXf2;->x:LDc1;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    sget-boolean p4, LSY1;->a:Z

    if-eqz p4, :cond_3

    .line 78
    sget-object p4, LSY1;->e:LOY1$a;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    sget-object p4, LSY1;->d:LNY1$a;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    sget-object p4, LSY1;->f:LPY1;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    :cond_3
    sget-object p4, Lii;->c:Lhi;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    sget-object p4, LXf2;->a:LNf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    new-instance p4, Lsz;

    const/4 p5, 0x0

    invoke-direct {p4, p2, p5}, Lsz;-><init>(LiV1;I)V

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    new-instance p4, Lsz;

    const/4 p5, 0x1

    invoke-direct {p4, p2, p5}, Lsz;-><init>(LiV1;I)V

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    new-instance p5, LwB0;

    invoke-direct {p5, p2}, LwB0;-><init>(LiV1;)V

    iput-object p5, p0, LTi0;->d:LwB0;

    .line 86
    invoke-virtual {p8, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    sget-object p4, LXf2;->B:LLf2;

    invoke-virtual {p8, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object p4, p1

    .line 88
    new-instance p1, LWF1;

    move-object p6, p13

    invoke-direct/range {p1 .. p6}, LWF1;-><init>(LiV1;LH60;LM20;LwB0;Ljava/util/List;)V

    invoke-virtual {p8, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    invoke-static {p8}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LTi0;->e:Ljava/util/List;

    return-void
.end method

.method public static a(D)V
    .locals 2

    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, p1}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0, p1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p0, " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method."

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final b(LpC0;LRg2;)Ljava/lang/Object;
    .locals 4

    const-string v0, "AssertionError (GSON 2.11.0): "

    invoke-virtual {p1}, LpC0;->getStrictness()Lp12;

    move-result-object v1

    invoke-virtual {p1}, LpC0;->getStrictness()Lp12;

    move-result-object v2

    sget-object v3, Lp12;->b:Lp12;

    if-ne v2, v3, :cond_0

    sget-object v2, Lp12;->a:Lp12;

    invoke-virtual {p1, v2}, LpC0;->setStrictness(Lp12;)V

    :cond_0
    :try_start_0
    invoke-virtual {p1}, LpC0;->peek()LtC0;
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/AssertionError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    :try_start_1
    invoke-virtual {p0, p2}, LTi0;->f(LRg2;)Lpf2;

    move-result-object p2

    invoke-virtual {p2, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/AssertionError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {p1, v1}, LpC0;->setStrictness(Lp12;)V

    return-object p2

    :catchall_0
    move-exception p2

    goto :goto_4

    :catch_0
    move-exception p2

    goto :goto_0

    :catch_1
    move-exception p2

    goto :goto_1

    :catch_2
    move-exception p2

    goto :goto_2

    :catch_3
    move-exception p2

    goto :goto_3

    :goto_0
    :try_start_2
    new-instance v2, Ljava/lang/AssertionError;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    :goto_1
    new-instance v0, Lcom/google/gson/JsonSyntaxException;

    invoke-direct {v0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :goto_2
    new-instance v0, Lcom/google/gson/JsonSyntaxException;

    invoke-direct {v0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catch_4
    move-exception p2

    const/4 v2, 0x1

    :goto_3
    if-eqz v2, :cond_1

    invoke-virtual {p1, v1}, LpC0;->setStrictness(Lp12;)V

    const/4 p1, 0x0

    return-object p1

    :cond_1
    :try_start_3
    new-instance v0, Lcom/google/gson/JsonSyntaxException;

    invoke-direct {v0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_4
    invoke-virtual {p1, v1}, LpC0;->setStrictness(Lp12;)V

    throw p2
.end method

.method public final c(Ljava/io/Reader;LRg2;)Ljava/lang/Object;
    .locals 1

    new-instance v0, LpC0;

    invoke-direct {v0, p1}, LpC0;-><init>(Ljava/io/Reader;)V

    sget-object p1, Lp12;->b:Lp12;

    invoke-virtual {v0, p1}, LpC0;->setStrictness(Lp12;)V

    invoke-virtual {p0, v0, p2}, LTi0;->b(LpC0;LRg2;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_1

    :try_start_0
    invoke-virtual {v0}, LpC0;->peek()LtC0;

    move-result-object p2

    sget-object v0, LtC0;->j:LtC0;

    if-ne p2, v0, :cond_0

    goto :goto_2

    :cond_0
    new-instance p1, Lcom/google/gson/JsonSyntaxException;

    const-string p2, "JSON document was not fully consumed."

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Lcom/google/gson/stream/MalformedJsonException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_1

    :goto_0
    new-instance p2, Lcom/google/gson/JsonIOException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :goto_1
    new-instance p2, Lcom/google/gson/JsonSyntaxException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_1
    :goto_2
    return-object p1
.end method

.method public final d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 2

    invoke-static {p2}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/io/StringReader;

    invoke-direct {v1, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1, v0}, LTi0;->c(Ljava/io/Reader;LRg2;)Ljava/lang/Object;

    move-result-object p1

    :goto_0
    invoke-static {p2}, LyB2;->d0(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    .locals 1

    invoke-static {p2}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object p2

    new-instance v0, Ljava/io/StringReader;

    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0, p2}, LTi0;->c(Ljava/io/Reader;LRg2;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f(LRg2;)Lpf2;
    .locals 8

    const-string v0, "type must not be null"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iget-object v0, p0, LTi0;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lpf2;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    iget-object v1, p0, LTi0;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    if-nez v2, :cond_1

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    const/4 v3, 0x1

    goto :goto_0

    :cond_1
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lpf2;

    if-eqz v3, :cond_2

    return-object v3

    :cond_2
    const/4 v3, 0x0

    :goto_0
    :try_start_0
    new-instance v4, LSi0;

    invoke-direct {v4}, LSi0;-><init>()V

    invoke-interface {v2, p1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, p0, LTi0;->e:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v6, 0x0

    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lqf2;

    invoke-interface {v6, p0, p1}, Lqf2;->create(LTi0;LRg2;)Lpf2;

    move-result-object v6

    if-eqz v6, :cond_3

    iget-object v5, v4, LSi0;->a:Lpf2;

    if-nez v5, :cond_4

    iput-object v6, v4, LSi0;->a:Lpf2;

    invoke-interface {v2, p1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    const-string v0, "Delegate is already set"

    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_5
    :goto_1
    if-eqz v3, :cond_6

    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->remove()V

    :cond_6
    if-eqz v6, :cond_8

    if-eqz v3, :cond_7

    invoke-virtual {v0, v2}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    :cond_7
    return-object v6

    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "GSON (2.11.0) cannot handle "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_2
    if-eqz v3, :cond_9

    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->remove()V

    :cond_9
    throw p1
.end method

.method public final g(Ljava/lang/Class;)Lpf2;
    .locals 0

    invoke-static {p1}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object p1

    invoke-virtual {p0, p1}, LTi0;->f(LRg2;)Lpf2;

    move-result-object p1

    return-object p1
.end method

.method public final h(Lqf2;LRg2;)Lpf2;
    .locals 5

    const-string v0, "skipPast must not be null"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const-string v0, "type must not be null"

    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iget-object v0, p0, LTi0;->d:LwB0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, LwB0;->b:Ljava/util/concurrent/ConcurrentHashMap;

    sget-object v2, LwB0;->c:LvB0;

    if-ne p1, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lqf2;

    if-eqz v3, :cond_1

    if-ne v3, p1, :cond_5

    goto :goto_0

    :cond_1
    const-class v3, LuB0;

    invoke-virtual {v2, v3}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v3

    check-cast v3, LuB0;

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-interface {v3}, LuB0;->value()Ljava/lang/Class;

    move-result-object v3

    const-class v4, Lqf2;

    invoke-virtual {v4, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_1

    :cond_3
    iget-object v4, v0, LwB0;->a:LiV1;

    invoke-static {v3}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v3

    invoke-virtual {v4, v3}, LiV1;->h(LRg2;)LPc1;

    move-result-object v3

    invoke-interface {v3}, LPc1;->w()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lqf2;

    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lqf2;

    if-eqz v1, :cond_4

    move-object v3, v1

    :cond_4
    if-ne v3, p1, :cond_5

    :goto_0
    move-object p1, v0

    :cond_5
    :goto_1
    iget-object v0, p0, LTi0;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :cond_6
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lqf2;

    if-nez v1, :cond_7

    if-ne v2, p1, :cond_6

    const/4 v1, 0x1

    goto :goto_2

    :cond_7
    invoke-interface {v2, p0, p2}, Lqf2;->create(LTi0;LRg2;)Lpf2;

    move-result-object v2

    if-eqz v2, :cond_6

    return-object v2

    :cond_8
    if-nez v1, :cond_9

    invoke-virtual {p0, p2}, LTi0;->f(LRg2;)Lpf2;

    move-result-object p1

    return-object p1

    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "GSON cannot serialize or deserialize "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final i(Ljava/io/Writer;)LHC0;
    .locals 1

    new-instance v0, LHC0;

    invoke-direct {v0, p1}, LHC0;-><init>(Ljava/io/Writer;)V

    iget-object p1, p0, LTi0;->g:Lzc0;

    invoke-virtual {v0, p1}, LHC0;->A(Lzc0;)V

    iget-boolean p1, p0, LTi0;->f:Z

    iput-boolean p1, v0, LHC0;->i:Z

    sget-object p1, Lp12;->b:Lp12;

    invoke-virtual {v0, p1}, LHC0;->C(Lp12;)V

    const/4 p1, 0x0

    iput-boolean p1, v0, LHC0;->k:Z

    return-object v0
.end method

.method public final j(Ljava/lang/Object;)Ljava/lang/String;
    .locals 3

    if-nez p1, :cond_0

    new-instance p1, Ljava/io/StringWriter;

    invoke-direct {p1}, Ljava/io/StringWriter;-><init>()V

    :try_start_0
    invoke-virtual {p0, p1}, LTi0;->i(Ljava/io/Writer;)LHC0;

    move-result-object v0

    invoke-virtual {p0, v0}, LTi0;->k(LHC0;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {p1}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/gson/JsonIOException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    new-instance v1, Ljava/io/StringWriter;

    invoke-direct {v1}, Ljava/io/StringWriter;-><init>()V

    :try_start_1
    invoke-virtual {p0, v1}, LTi0;->i(Ljava/io/Writer;)LHC0;

    move-result-object v2

    invoke-virtual {p0, p1, v0, v2}, LTi0;->l(Ljava/lang/Object;Ljava/lang/reflect/Type;LHC0;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    invoke-virtual {v1}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :catch_1
    move-exception p1

    new-instance v0, Lcom/google/gson/JsonIOException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final k(LHC0;)V
    .locals 7

    sget-object v0, LcC0;->a:LcC0;

    const-string v1, "AssertionError (GSON 2.11.0): "

    iget-object v2, p1, LHC0;->h:Lp12;

    iget-boolean v3, p1, LHC0;->i:Z

    iget-boolean v4, p1, LHC0;->k:Z

    iget-boolean v5, p0, LTi0;->f:Z

    iput-boolean v5, p1, LHC0;->i:Z

    const/4 v5, 0x0

    iput-boolean v5, p1, LHC0;->k:Z

    sget-object v5, Lp12;->b:Lp12;

    if-ne v2, v5, :cond_0

    sget-object v5, Lp12;->a:Lp12;

    iput-object v5, p1, LHC0;->h:Lp12;

    :cond_0
    :try_start_0
    sget-object v5, LXf2;->z:LKf2;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v0}, LKf2;->b(LHC0;LPB0;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/AssertionError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p1, v2}, LHC0;->C(Lp12;)V

    iput-boolean v3, p1, LHC0;->i:Z

    iput-boolean v4, p1, LHC0;->k:Z

    return-void

    :catch_0
    move-exception v0

    :try_start_1
    new-instance v5, Ljava/lang/AssertionError;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v5, v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v5

    :catchall_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    new-instance v1, Lcom/google/gson/JsonIOException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    invoke-virtual {p1, v2}, LHC0;->C(Lp12;)V

    iput-boolean v3, p1, LHC0;->i:Z

    iput-boolean v4, p1, LHC0;->k:Z

    throw v0
.end method

.method public final l(Ljava/lang/Object;Ljava/lang/reflect/Type;LHC0;)V
    .locals 5

    const-string v0, "AssertionError (GSON 2.11.0): "

    invoke-static {p2}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object p2

    invoke-virtual {p0, p2}, LTi0;->f(LRg2;)Lpf2;

    move-result-object p2

    iget-object v1, p3, LHC0;->h:Lp12;

    sget-object v2, Lp12;->b:Lp12;

    if-ne v1, v2, :cond_0

    sget-object v2, Lp12;->a:Lp12;

    iput-object v2, p3, LHC0;->h:Lp12;

    :cond_0
    iget-boolean v2, p3, LHC0;->i:Z

    iget-boolean v3, p3, LHC0;->k:Z

    iget-boolean v4, p0, LTi0;->f:Z

    iput-boolean v4, p3, LHC0;->i:Z

    const/4 v4, 0x0

    iput-boolean v4, p3, LHC0;->k:Z

    :try_start_0
    invoke-virtual {p2, p3, p1}, Lpf2;->write(LHC0;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/AssertionError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p3, v1}, LHC0;->C(Lp12;)V

    iput-boolean v2, p3, LHC0;->i:Z

    iput-boolean v3, p3, LHC0;->k:Z

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    new-instance p2, Ljava/lang/AssertionError;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :catch_1
    move-exception p1

    new-instance p2, Lcom/google/gson/JsonIOException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    invoke-virtual {p3, v1}, LHC0;->C(Lp12;)V

    iput-boolean v2, p3, LHC0;->i:Z

    iput-boolean v3, p3, LHC0;->k:Z

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "{serializeNulls:false,factories:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LTi0;->e:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ",instanceCreators:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LTi0;->c:LiV1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
