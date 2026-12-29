.class public final LNg1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LNg1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LNg1;

    invoke-direct {v0}, LNg1;-><init>()V

    sput-object v0, LNg1;->a:LNg1;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Ljava/util/Map;Ljava/util/List;)[B
    .locals 18

    move-object/from16 v0, p0

    const-string v1, "resourceAttributes"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "records"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LWu1;

    invoke-direct {v1}, LWu1;-><init>()V

    sget-object v3, LNg1;->a:LNg1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LGV0;

    invoke-direct {v4}, LGV0;-><init>()V

    invoke-virtual {v4, v0}, LGV0;->putAll(Ljava/util/Map;)V

    const-string v0, "service.name"

    const-string v5, "OneSignalDeviceSDK"

    invoke-virtual {v4, v0, v5}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v4}, LGV0;->b()LGV0;

    move-result-object v0

    new-instance v4, LWu1;

    invoke-direct {v4}, LWu1;-><init>()V

    invoke-virtual {v0}, LGV0;->entrySet()Ljava/util/Set;

    move-result-object v0

    new-instance v5, LMg1;

    invoke-direct {v5}, LMg1;-><init>()V

    invoke-static {v5, v0}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v5, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    new-instance v9, LWu1;

    invoke-direct {v9}, LWu1;-><init>()V

    invoke-virtual {v9, v7, v8}, LWu1;->e(ILjava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v8, LWu1;

    invoke-direct {v8}, LWu1;-><init>()V

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_0

    invoke-virtual {v8, v7, v5}, LWu1;->e(ILjava/lang/String;)V

    :cond_0
    invoke-virtual {v8}, LWu1;->b()[B

    move-result-object v5

    invoke-virtual {v9, v6, v5}, LWu1;->d(I[B)V

    invoke-virtual {v9}, LWu1;->b()[B

    move-result-object v5

    invoke-virtual {v4, v7, v5}, LWu1;->d(I[B)V

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, LWu1;->b()[B

    move-result-object v0

    invoke-virtual {v1, v7, v0}, LWu1;->d(I[B)V

    new-instance v0, LWu1;

    invoke-direct {v0}, LWu1;-><init>()V

    new-instance v4, LWu1;

    invoke-direct {v4}, LWu1;-><init>()V

    const-string v5, "loggerBuilder"

    invoke-virtual {v4, v7, v5}, LWu1;->e(ILjava/lang/String;)V

    invoke-virtual {v4}, LWu1;->b()[B

    move-result-object v4

    invoke-virtual {v0, v7, v4}, LWu1;->d(I[B)V

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD00;

    new-instance v5, LWu1;

    invoke-direct {v5}, LWu1;-><init>()V

    iget-wide v8, v4, LD00;->d:J

    invoke-virtual {v5, v7, v8, v9}, LWu1;->c(IJ)V

    iget-object v8, v4, LD00;->a:LkS0;

    invoke-virtual {v8}, LkS0;->a()I

    move-result v9

    int-to-long v9, v9

    const/16 v11, 0x10

    int-to-long v11, v11

    invoke-virtual {v5, v11, v12}, LWu1;->f(J)V

    invoke-virtual {v5, v9, v10}, LWu1;->f(J)V

    const/4 v9, 0x3

    invoke-virtual {v8}, LkS0;->b()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v9, v8}, LWu1;->e(ILjava/lang/String;)V

    iget-object v8, v4, LD00;->b:Ljava/lang/String;

    new-instance v9, LWu1;

    invoke-direct {v9}, LWu1;-><init>()V

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_2

    invoke-virtual {v9, v7, v8}, LWu1;->e(ILjava/lang/String;)V

    :cond_2
    invoke-virtual {v9}, LWu1;->b()[B

    move-result-object v8

    const/4 v9, 0x5

    invoke-virtual {v5, v9, v8}, LWu1;->d(I[B)V

    iget-object v8, v4, LD00;->e:Ljava/util/Map;

    invoke-interface {v8}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v8

    check-cast v8, Ljava/lang/Iterable;

    new-instance v9, LLg1;

    invoke-direct {v9}, LLg1;-><init>()V

    invoke-static {v9, v8}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    const/4 v10, 0x0

    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    const/4 v14, 0x6

    const/16 v15, 0x80

    if-eqz v13, :cond_4

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/Map$Entry;

    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v9, v16

    check-cast v9, Ljava/lang/String;

    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Boolean;

    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    if-ge v10, v15, :cond_4

    new-instance v15, LWu1;

    invoke-direct {v15}, LWu1;-><init>()V

    invoke-virtual {v15, v7, v9}, LWu1;->e(ILjava/lang/String;)V

    new-instance v9, LWu1;

    invoke-direct {v9}, LWu1;-><init>()V

    if-eqz v13, :cond_3

    const-wide/16 v16, 0x1

    :goto_3
    move-object/from16 p1, v8

    move-wide/from16 v7, v16

    goto :goto_4

    :cond_3
    const-wide/16 v16, 0x0

    goto :goto_3

    :goto_4
    invoke-virtual {v9, v11, v12}, LWu1;->f(J)V

    invoke-virtual {v9, v7, v8}, LWu1;->f(J)V

    invoke-virtual {v9}, LWu1;->b()[B

    move-result-object v7

    invoke-virtual {v15, v6, v7}, LWu1;->d(I[B)V

    invoke-virtual {v15}, LWu1;->b()[B

    move-result-object v7

    invoke-virtual {v5, v14, v7}, LWu1;->d(I[B)V

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v8, p1

    const/4 v7, 0x1

    goto :goto_2

    :cond_4
    iget-object v7, v4, LD00;->c:Ljava/util/Map;

    invoke-interface {v7}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v7

    check-cast v7, Ljava/lang/Iterable;

    new-instance v8, LMg1;

    invoke-direct {v8}, LMg1;-><init>()V

    invoke-static {v8, v7}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map$Entry;

    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    if-ge v10, v15, :cond_7

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v11

    const/16 v12, 0x7d00

    if-le v11, v12, :cond_5

    const/4 v11, 0x0

    invoke-virtual {v8, v11, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    const-string v12, "substring(...)"

    invoke-static {v8, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_6

    :cond_5
    const/4 v11, 0x0

    :goto_6
    new-instance v12, LWu1;

    invoke-direct {v12}, LWu1;-><init>()V

    const/4 v13, 0x1

    invoke-virtual {v12, v13, v9}, LWu1;->e(ILjava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v9, LWu1;

    invoke-direct {v9}, LWu1;-><init>()V

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v16

    if-lez v16, :cond_6

    invoke-virtual {v9, v13, v8}, LWu1;->e(ILjava/lang/String;)V

    :cond_6
    invoke-virtual {v9}, LWu1;->b()[B

    move-result-object v8

    invoke-virtual {v12, v6, v8}, LWu1;->d(I[B)V

    invoke-virtual {v12}, LWu1;->b()[B

    move-result-object v8

    invoke-virtual {v5, v14, v8}, LWu1;->d(I[B)V

    add-int/lit8 v10, v10, 0x1

    goto :goto_5

    :cond_7
    const/16 v7, 0xb

    iget-wide v8, v4, LD00;->d:J

    invoke-virtual {v5, v7, v8, v9}, LWu1;->c(IJ)V

    invoke-virtual {v5}, LWu1;->b()[B

    move-result-object v4

    invoke-virtual {v0, v6, v4}, LWu1;->d(I[B)V

    const/4 v7, 0x1

    goto/16 :goto_1

    :cond_8
    invoke-virtual {v0}, LWu1;->b()[B

    move-result-object v0

    invoke-virtual {v1, v6, v0}, LWu1;->d(I[B)V

    invoke-virtual {v1}, LWu1;->b()[B

    move-result-object v0

    new-instance v1, LWu1;

    invoke-direct {v1}, LWu1;-><init>()V

    const/4 v13, 0x1

    invoke-virtual {v1, v13, v0}, LWu1;->d(I[B)V

    invoke-virtual {v1}, LWu1;->b()[B

    move-result-object v0

    return-object v0
.end method
