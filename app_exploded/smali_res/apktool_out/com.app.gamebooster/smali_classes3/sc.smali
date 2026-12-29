.class public final Lsc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUs;


# static fields
.field public static final f:LE80;


# instance fields
.field public a:Z

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LE80;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lsc;->f:LE80;

    return-void
.end method

.method public constructor <init>(Lo50;Landroidx/media3/common/Format;Landroidx/media3/common/util/TimestampAdjuster;LRP;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lsc;->b:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Lsc;->c:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, Lsc;->d:Ljava/lang/Object;

    .line 5
    iput-object p4, p0, Lsc;->e:Ljava/lang/Object;

    .line 6
    iput-boolean p5, p0, Lsc;->a:Z

    return-void
.end method

.method public constructor <init>(ZLte0;)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lsc;->a:Z

    iput-object p2, p0, Lsc;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 8
    invoke-static {p1}, Lrh0;->a(F)LMb;

    move-result-object p1

    iput-object p1, p0, Lsc;->c:Ljava/lang/Object;

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lsc;->d:Ljava/lang/Object;

    return-void
.end method

.method public static c(LSs;I)I
    .locals 4

    iget v0, p0, LSs;->a:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LSs;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    const/4 v0, 0x2

    if-ge p1, v0, :cond_0

    iget-object p0, p0, LSs;->e:LEN;

    invoke-static {p0}, LXE;->a(LXE;)J

    move-result-wide p0

    mul-int/lit8 v1, v1, 0x1f

    const/16 v0, 0x20

    ushr-long v2, p0, v0

    xor-long/2addr p0, v2

    long-to-int p0, p0

    add-int/2addr v1, p0

    return v1

    :cond_0
    mul-int/lit8 v1, v1, 0x1f

    iget-object p0, p0, LSs;->e:LEN;

    invoke-virtual {p0}, LEN;->hashCode()I

    move-result p0

    add-int/2addr p0, v1

    return p0
.end method

.method public static e(ILjava/io/DataInputStream;)LSs;
    .locals 4

    invoke-virtual {p1}, Ljava/io/DataInputStream;->readInt()I

    move-result v0

    invoke-virtual {p1}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    if-ge p0, v2, :cond_0

    invoke-virtual {p1}, Ljava/io/DataInputStream;->readLong()J

    move-result-wide p0

    new-instance v2, LbA2;

    const/16 v3, 0x9

    invoke-direct {v2, v3}, LbA2;-><init>(I)V

    const-string v3, "exo_len"

    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    invoke-virtual {v2, p0, v3}, LbA2;->E(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p0, LEN;->c:LEN;

    invoke-virtual {p0, v2}, LEN;->b(LbA2;)LEN;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-static {p1}, LXx2;->o(Ljava/io/DataInputStream;)LEN;

    move-result-object p0

    :goto_0
    new-instance p1, LSs;

    invoke-direct {p1, v0, v1, p0}, LSs;-><init>(ILjava/lang/String;LEN;)V

    return-object p1
.end method


# virtual methods
.method public A(LSs;Z)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lsc;->a:Z

    return-void
.end method

.method public K(Ljava/util/HashMap;Landroid/util/SparseArray;)V
    .locals 11

    iget-boolean v0, p0, Lsc;->a:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v0, p0, Lsc;->b:Ljava/lang/Object;

    check-cast v0, Ljavax/crypto/Cipher;

    iget-object v2, p0, Lsc;->d:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/util/AtomicFile;

    invoke-virtual {v2}, Landroidx/media3/common/util/AtomicFile;->exists()Z

    move-result v3

    if-nez v3, :cond_0

    return-void

    :cond_0
    const/4 v3, 0x0

    :try_start_0
    new-instance v4, Ljava/io/BufferedInputStream;

    invoke-virtual {v2}, Landroidx/media3/common/util/AtomicFile;->openRead()Ljava/io/InputStream;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    new-instance v5, Ljava/io/DataInputStream;

    invoke-direct {v5, v4}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {v5}, Ljava/io/DataInputStream;->readInt()I

    move-result v3

    if-ltz v3, :cond_2

    const/4 v6, 0x2

    if-le v3, v6, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v5}, Ljava/io/DataInputStream;->readInt()I

    move-result v7
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    and-int/2addr v7, v1

    if-eqz v7, :cond_4

    if-nez v0, :cond_3

    :cond_2
    :goto_0
    invoke-static {v5}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    goto/16 :goto_7

    :cond_3
    const/16 v7, 0x10

    :try_start_2
    new-array v7, v7, [B

    invoke-virtual {v5, v7}, Ljava/io/DataInputStream;->readFully([B)V

    new-instance v8, Ljavax/crypto/spec/IvParameterSpec;

    invoke-direct {v8, v7}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v7, p0, Lsc;->c:Ljava/lang/Object;

    check-cast v7, Ljavax/crypto/spec/SecretKeySpec;

    invoke-static {v7}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/security/Key;

    invoke-virtual {v0, v6, v7, v8}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
    :try_end_3
    .catch Ljava/security/InvalidKeyException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/security/InvalidAlgorithmParameterException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    new-instance v6, Ljava/io/DataInputStream;

    new-instance v7, Ljavax/crypto/CipherInputStream;

    invoke-direct {v7, v4, v0}, Ljavax/crypto/CipherInputStream;-><init>(Ljava/io/InputStream;Ljavax/crypto/Cipher;)V

    invoke-direct {v6, v7}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    move-object v5, v6

    goto :goto_2

    :catchall_0
    move-exception p1

    move-object v3, v5

    goto :goto_5

    :catch_0
    move-object v3, v5

    goto :goto_6

    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    :goto_1
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :cond_4
    :goto_2
    invoke-virtual {v5}, Ljava/io/DataInputStream;->readInt()I

    move-result v0

    const/4 v4, 0x0

    move v6, v4

    move v7, v6

    :goto_3
    if-ge v6, v0, :cond_5

    invoke-static {v3, v5}, Lsc;->e(ILjava/io/DataInputStream;)LSs;

    move-result-object v8

    iget-object v9, v8, LSs;->b:Ljava/lang/String;

    invoke-virtual {p1, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget v10, v8, LSs;->a:I

    invoke-virtual {p2, v10, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    invoke-static {v8, v3}, Lsc;->c(LSs;I)I

    move-result v8

    add-int/2addr v7, v8

    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :cond_5
    invoke-virtual {v5}, Ljava/io/DataInputStream;->readInt()I

    move-result v0

    invoke-virtual {v5}, Ljava/io/InputStream;->read()I

    move-result v3
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    const/4 v6, -0x1

    if-ne v3, v6, :cond_6

    goto :goto_4

    :cond_6
    move v1, v4

    :goto_4
    if-ne v0, v7, :cond_2

    if-nez v1, :cond_7

    goto :goto_0

    :cond_7
    invoke-static {v5}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    return-void

    :catchall_1
    move-exception p1

    :goto_5
    if-eqz v3, :cond_8

    invoke-static {v3}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    :cond_8
    throw p1

    :catch_3
    :goto_6
    if-eqz v3, :cond_9

    invoke-static {v3}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    :cond_9
    :goto_7
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    invoke-virtual {p2}, Landroid/util/SparseArray;->clear()V

    invoke-virtual {v2}, Landroidx/media3/common/util/AtomicFile;->delete()V

    return-void
.end method

.method public a(LwJ0;FJ)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    iget-object v0, v2, LwJ0;->a:Lvu;

    iget-object v3, v1, Lsc;->c:Ljava/lang/Object;

    check-cast v3, LMb;

    invoke-virtual {v3}, LMb;->d()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const/4 v4, 0x0

    cmpl-float v4, v3, v4

    if-lez v4, :cond_1

    move-wide/from16 v4, p3

    invoke-static {v3, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v3

    iget-boolean v5, v1, Lsc;->a:Z

    if-eqz v5, :cond_0

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, LoV1;->d(J)F

    move-result v10

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, LoV1;->b(J)F

    move-result v11

    iget-object v13, v0, Lvu;->b:LHS;

    invoke-virtual {v13}, LHS;->G()J

    move-result-wide v14

    invoke-virtual {v13}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->n()V

    :try_start_0
    iget-object v0, v13, LHS;->a:Ljava/lang/Object;

    check-cast v0, LQ71;

    iget-object v0, v0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LHS;

    invoke-virtual {v0}, LHS;->B()Ltu;

    move-result-object v7

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x1

    invoke-interface/range {v7 .. v12}, Ltu;->e(FFFFI)V

    const/4 v8, 0x0

    const/16 v9, 0x7c

    const-wide/16 v6, 0x0

    move/from16 v5, p2

    invoke-static/range {v2 .. v9}, LIW;->g(LIW;JFJII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v13}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->h()V

    invoke-virtual {v13, v14, v15}, LHS;->V(J)V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v13}, LHS;->B()Ltu;

    move-result-object v2

    invoke-interface {v2}, Ltu;->h()V

    invoke-virtual {v13, v14, v15}, LHS;->V(J)V

    throw v0

    :cond_0
    const/4 v8, 0x0

    const/16 v9, 0x7c

    const-wide/16 v6, 0x0

    move-object/from16 v2, p1

    move/from16 v5, p2

    invoke-static/range {v2 .. v9}, LIW;->g(LIW;JFJII)V

    :cond_1
    return-void
.end method

.method public b(LRx0;LSG;)V
    .locals 7

    iget-object v0, p0, Lsc;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    instance-of v1, p1, Lil0;

    if-eqz v1, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    instance-of v1, p1, Ljl0;

    if-eqz v1, :cond_1

    check-cast p1, Ljl0;

    iget-object p1, p1, Ljl0;->a:Lil0;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    instance-of v1, p1, LMa0;

    if-eqz v1, :cond_2

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    instance-of v1, p1, LNa0;

    if-eqz v1, :cond_3

    check-cast p1, LNa0;

    iget-object p1, p1, LNa0;->a:LMa0;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    instance-of v1, p1, LpW;

    if-eqz v1, :cond_4

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    instance-of v1, p1, LqW;

    if-eqz v1, :cond_5

    check-cast p1, LqW;

    iget-object p1, p1, LqW;->a:LpW;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    instance-of v1, p1, LoW;

    if-eqz v1, :cond_10

    check-cast p1, LoW;

    iget-object p1, p1, LoW;->a:LpW;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :goto_0
    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRx0;

    iget-object v0, p0, Lsc;->e:Ljava/lang/Object;

    check-cast v0, LRx0;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    const/4 v0, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-eqz p1, :cond_c

    iget-object v3, p0, Lsc;->b:Ljava/lang/Object;

    check-cast v3, Lte0;

    invoke-interface {v3}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LcJ1;

    instance-of v4, p1, Lil0;

    if-eqz v4, :cond_6

    iget v3, v3, LcJ1;->c:F

    goto :goto_1

    :cond_6
    instance-of v5, p1, LMa0;

    if-eqz v5, :cond_7

    iget v3, v3, LcJ1;->b:F

    goto :goto_1

    :cond_7
    instance-of v5, p1, LpW;

    if-eqz v5, :cond_8

    iget v3, v3, LcJ1;->a:F

    goto :goto_1

    :cond_8
    const/4 v3, 0x0

    :goto_1
    sget-object v5, LkJ1;->a:Llf2;

    if-eqz v4, :cond_9

    goto :goto_2

    :cond_9
    instance-of v4, p1, LMa0;

    const/16 v6, 0x2d

    if-eqz v4, :cond_a

    new-instance v5, Llf2;

    sget-object v4, LPY;->b:LHT;

    invoke-direct {v5, v6, v4, v1}, Llf2;-><init>(ILNY;I)V

    goto :goto_2

    :cond_a
    instance-of v4, p1, LpW;

    if-eqz v4, :cond_b

    new-instance v5, Llf2;

    sget-object v4, LPY;->b:LHT;

    invoke-direct {v5, v6, v4, v1}, Llf2;-><init>(ILNY;I)V

    :cond_b
    :goto_2
    new-instance v1, Li02;

    invoke-direct {v1, p0, v3, v5, v2}, Li02;-><init>(Lsc;FLid;LyF;)V

    invoke-static {p2, v2, v2, v1, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    goto :goto_4

    :cond_c
    iget-object v3, p0, Lsc;->e:Ljava/lang/Object;

    check-cast v3, LRx0;

    sget-object v4, LkJ1;->a:Llf2;

    instance-of v5, v3, Lil0;

    if-eqz v5, :cond_d

    goto :goto_3

    :cond_d
    instance-of v5, v3, LMa0;

    if-eqz v5, :cond_e

    goto :goto_3

    :cond_e
    instance-of v3, v3, LpW;

    if-eqz v3, :cond_f

    new-instance v4, Llf2;

    const/16 v3, 0x96

    sget-object v5, LPY;->b:LHT;

    invoke-direct {v4, v3, v5, v1}, Llf2;-><init>(ILNY;I)V

    :cond_f
    :goto_3
    new-instance v1, Lj02;

    invoke-direct {v1, p0, v4, v2}, Lj02;-><init>(Lsc;Lid;LyF;)V

    invoke-static {p2, v2, v2, v1, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :goto_4
    iput-object p1, p0, Lsc;->e:Ljava/lang/Object;

    :cond_10
    return-void
.end method

.method public d(LHw0;Landroidx/compose/ui/platform/AndroidComposeView;Z)I
    .locals 18

    move-object/from16 v1, p0

    iget-object v0, v1, Lsc;->c:Ljava/lang/Object;

    check-cast v0, Lhk0;

    iget-object v2, v1, Lsc;->e:Ljava/lang/Object;

    check-cast v2, Lkk0;

    iget-boolean v3, v1, Lsc;->a:Z

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    return v4

    :cond_0
    const/4 v3, 0x1

    :try_start_0
    iput-boolean v3, v1, Lsc;->a:Z

    iget-object v5, v1, Lsc;->d:Ljava/lang/Object;

    check-cast v5, Lsr2;

    move-object/from16 v6, p1

    move-object/from16 v7, p2

    invoke-virtual {v5, v6, v7}, Lsr2;->T(LHw0;Landroidx/compose/ui/platform/AndroidComposeView;)LiV1;

    move-result-object v5

    iget-object v6, v5, LiV1;->c:Ljava/lang/Object;

    check-cast v6, LST0;

    invoke-virtual {v6}, LST0;->g()I

    move-result v7

    move v8, v4

    :goto_0
    if-ge v8, v7, :cond_3

    invoke-virtual {v6, v8}, LST0;->h(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LUp1;

    iget-boolean v10, v9, LUp1;->d:Z

    if-nez v10, :cond_2

    iget-boolean v9, v9, LUp1;->h:Z

    if-eqz v9, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :cond_2
    :goto_1
    move v7, v4

    goto :goto_2

    :cond_3
    move v7, v3

    :goto_2
    invoke-virtual {v6}, LST0;->g()I

    move-result v8

    move v9, v4

    :goto_3
    if-ge v9, v8, :cond_6

    invoke-virtual {v6, v9}, LST0;->h(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LUp1;

    if-nez v7, :cond_4

    invoke-static {v10}, LpY0;->g(LUp1;)Z

    move-result v11

    if-eqz v11, :cond_5

    :cond_4
    iget-object v11, v1, Lsc;->b:Ljava/lang/Object;

    move-object v12, v11

    check-cast v12, Landroidx/compose/ui/node/LayoutNode;

    iget-wide v13, v10, LUp1;->c:J

    iget-object v11, v1, Lsc;->e:Ljava/lang/Object;

    move-object v15, v11

    check-cast v15, Lkk0;

    iget v11, v10, LUp1;->i:I

    const/16 v17, 0x1

    move/from16 v16, v11

    invoke-virtual/range {v12 .. v17}, Landroidx/compose/ui/node/LayoutNode;->C(JLkk0;IZ)V

    iget-object v11, v2, Lkk0;->a:LE31;

    invoke-virtual {v11}, LE31;->h()Z

    move-result v11

    if-nez v11, :cond_5

    iget-wide v11, v10, LUp1;->a:J

    invoke-static {v10}, LpY0;->g(LUp1;)Z

    move-result v10

    invoke-virtual {v0, v11, v12, v2, v10}, Lhk0;->a(JLjava/util/List;Z)V

    invoke-virtual {v2}, Lkk0;->clear()V

    :cond_5
    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_6
    move/from16 v2, p3

    invoke-virtual {v0, v5, v2}, Lhk0;->b(LiV1;Z)Z

    move-result v0

    iget-boolean v2, v5, LiV1;->b:Z

    if-eqz v2, :cond_8

    :cond_7
    move v2, v4

    goto :goto_5

    :cond_8
    invoke-virtual {v6}, LST0;->g()I

    move-result v2

    move v5, v4

    :goto_4
    if-ge v5, v2, :cond_7

    invoke-virtual {v6, v5}, LST0;->h(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LUp1;

    invoke-static {v7, v3}, LpY0;->B(LUp1;Z)J

    move-result-wide v8

    const-wide/16 v10, 0x0

    invoke-static {v8, v9, v10, v11}, Lsd1;->b(JJ)Z

    move-result v8

    if-nez v8, :cond_9

    invoke-virtual {v7}, LUp1;->b()Z

    move-result v7

    if-eqz v7, :cond_9

    move v2, v3

    goto :goto_5

    :cond_9
    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :goto_5
    invoke-virtual {v6}, LST0;->g()I

    move-result v5

    move v7, v4

    :goto_6
    if-ge v7, v5, :cond_b

    invoke-virtual {v6, v7}, LST0;->h(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LUp1;

    invoke-virtual {v8}, LUp1;->b()Z

    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v8, :cond_a

    move v5, v3

    goto :goto_7

    :cond_a
    add-int/lit8 v7, v7, 0x1

    goto :goto_6

    :cond_b
    move v5, v4

    :goto_7
    shl-int/2addr v2, v3

    or-int/2addr v0, v2

    shl-int/lit8 v2, v5, 0x2

    or-int/2addr v0, v2

    iput-boolean v4, v1, Lsc;->a:Z

    return v0

    :goto_8
    iput-boolean v4, v1, Lsc;->a:Z

    throw v0
.end method

.method public delete()V
    .locals 1

    iget-object v0, p0, Lsc;->d:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/AtomicFile;

    invoke-virtual {v0}, Landroidx/media3/common/util/AtomicFile;->delete()V

    return-void
.end method

.method public f(ILandroid/graphics/Bitmap;)Z
    .locals 4

    :try_start_0
    iget-object v0, p0, Lsc;->d:Ljava/lang/Object;

    check-cast v0, Lne0;

    invoke-virtual {v0, p1, p2}, Lne0;->r(ILandroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x1

    return p1

    :catch_0
    move-exception p2

    sget-object v0, Lv50;->a:LW81;

    const/4 v1, 0x6

    invoke-virtual {v0, v1}, LW81;->m(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const-class v0, Lsc;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Rendering of frame unsuccessful. Frame number: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, v1, p1, p2}, LW81;->o(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public g(LSs;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lsc;->a:Z

    return-void
.end method

.method public h()Z
    .locals 1

    iget-object v0, p0, Lsc;->d:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/AtomicFile;

    invoke-virtual {v0}, Landroidx/media3/common/util/AtomicFile;->exists()Z

    move-result v0

    return v0
.end method

.method public k(Ljava/util/HashMap;)V
    .locals 1

    iget-boolean v0, p0, Lsc;->a:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Lsc;->y(Ljava/util/HashMap;)V

    return-void
.end method

.method public n(J)V
    .locals 0

    return-void
.end method

.method public y(Ljava/util/HashMap;)V
    .locals 8

    iget-object v0, p0, Lsc;->d:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/AtomicFile;

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/common/util/AtomicFile;->startWrite()Ljava/io/OutputStream;

    move-result-object v2

    iget-object v3, p0, Lsc;->e:Ljava/lang/Object;

    check-cast v3, LAI1;

    if-nez v3, :cond_0

    new-instance v3, LAI1;

    invoke-direct {v3, v2}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    iput-object v3, p0, Lsc;->e:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    invoke-virtual {v3, v2}, LAI1;->c(Ljava/io/OutputStream;)V

    :goto_0
    iget-object v2, p0, Lsc;->e:Ljava/lang/Object;

    check-cast v2, LAI1;

    new-instance v3, Ljava/io/DataOutputStream;

    invoke-direct {v3, v2}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x2

    :try_start_1
    invoke-virtual {v3, v2}, Ljava/io/DataOutputStream;->writeInt(I)V

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Ljava/io/DataOutputStream;->writeInt(I)V

    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    move-result v5

    invoke-virtual {v3, v5}, Ljava/io/DataOutputStream;->writeInt(I)V

    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move v5, v4

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LSs;

    iget v7, v6, LSs;->a:I

    invoke-virtual {v3, v7}, Ljava/io/DataOutputStream;->writeInt(I)V

    iget-object v7, v6, LSs;->b:Ljava/lang/String;

    invoke-virtual {v3, v7}, Ljava/io/DataOutputStream;->writeUTF(Ljava/lang/String;)V

    iget-object v7, v6, LSs;->e:LEN;

    invoke-static {v7, v3}, LXx2;->r(LEN;Ljava/io/DataOutputStream;)V

    invoke-static {v6, v2}, Lsc;->c(LSs;I)I

    move-result v6

    add-int/2addr v5, v6

    goto :goto_1

    :catchall_1
    move-exception p1

    move-object v1, v3

    goto :goto_2

    :cond_1
    invoke-virtual {v3, v5}, Ljava/io/DataOutputStream;->writeInt(I)V

    invoke-virtual {v0, v3}, Landroidx/media3/common/util/AtomicFile;->endWrite(Ljava/io/OutputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-static {v1}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    iput-boolean v4, p0, Lsc;->a:Z

    return-void

    :goto_2
    invoke-static {v1}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    throw p1
.end method
