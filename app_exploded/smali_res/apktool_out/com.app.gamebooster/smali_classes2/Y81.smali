.class public LY81;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LlZ0;
.implements Lcom/google/firebase/encoders/config/Configurator;
.implements LNl2;
.implements LdJ;
.implements LbX1;
.implements LVp;
.implements LGG;
.implements Ls71;
.implements LXy;
.implements LPc1;
.implements LFk0;
.implements Lt40;
.implements LG50;


# static fields
.field public static b:LY81;

.field public static final c:LY81;

.field public static final d:LY81;

.field public static final e:LY81;

.field public static final f:LY81;

.field public static final g:LY81;

.field public static final h:LY81;

.field public static final i:LY81;

.field public static final j:LY81;

.field public static final k:LY81;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LY81;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LY81;->c:LY81;

    new-instance v0, LY81;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LY81;->d:LY81;

    new-instance v0, LY81;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LY81;->e:LY81;

    new-instance v0, LY81;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LY81;->f:LY81;

    new-instance v0, LY81;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LY81;->g:LY81;

    new-instance v0, LY81;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LY81;->h:LY81;

    new-instance v0, LY81;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LY81;->i:LY81;

    new-instance v0, LY81;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LY81;->j:LY81;

    new-instance v0, LY81;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LY81;->k:LY81;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/16 v0, 0xd

    iput v0, p0, LY81;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/LinkedHashSet;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, Ljava/util/LinkedHashSet;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LY81;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final f(LIr0;)I
    .locals 1

    iget-object p0, p0, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const-string v0, "substring(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p0

    return p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static p(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LX81;->f:LX81;

    and-int/lit8 p0, p0, 0x4

    if-eqz p0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    const/4 p0, 0x1

    :goto_0
    if-eqz p1, :cond_14

    instance-of v1, p1, LTi2;

    if-eqz v1, :cond_1

    goto/16 :goto_1

    :cond_1
    instance-of v1, p1, Landroid/os/Bundle;

    if-eqz v1, :cond_2

    check-cast p1, Landroid/os/Bundle;

    invoke-static {p1, v0}, LYI;->W(Landroid/os/Bundle;LX81;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p0

    return-object p0

    :cond_2
    instance-of v1, p1, [Ljava/lang/Object;

    if-eqz v1, :cond_3

    check-cast p1, [Ljava/lang/Object;

    invoke-static {p1, v0}, LYI;->T([Ljava/lang/Object;LX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    return-object p0

    :cond_3
    instance-of v1, p1, [I

    if-nez v1, :cond_13

    instance-of v1, p1, [F

    if-nez v1, :cond_13

    instance-of v1, p1, [D

    if-nez v1, :cond_13

    instance-of v1, p1, [Z

    if-nez v1, :cond_13

    instance-of v1, p1, [J

    if-eqz v1, :cond_4

    return-object p1

    :cond_4
    instance-of v1, p1, [B

    if-eqz v1, :cond_5

    sget-object p0, Lexpo/modules/kotlin/types/folly/FollyDynamicExtensionConverter;->a:Lzb0;

    invoke-virtual {p0, p1}, Lzb0;->put(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_5
    instance-of v1, p1, Ljava/util/Map;

    if-eqz v1, :cond_7

    if-eqz p0, :cond_6

    check-cast p1, Ljava/util/Map;

    invoke-static {p1}, LYI;->a0(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p0

    return-object p0

    :cond_6
    check-cast p1, Ljava/util/Map;

    invoke-static {p1, v0}, LYI;->X(Ljava/util/Map;LX81;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p0

    return-object p0

    :cond_7
    instance-of v1, p1, Ljava/lang/Enum;

    if-eqz v1, :cond_8

    check-cast p1, Ljava/lang/Enum;

    invoke-static {p1}, LYI;->Y(Ljava/lang/Enum;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_8
    instance-of v1, p1, LXD1;

    if-eqz v1, :cond_9

    check-cast p1, LXD1;

    invoke-static {p1, v0}, LYI;->V(LXD1;LX81;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p0

    return-object p0

    :cond_9
    instance-of v1, p1, Ljava/net/URI;

    const-string v2, "toString(...)"

    if-eqz v1, :cond_a

    check-cast p1, Ljava/net/URI;

    invoke-virtual {p1}, Ljava/net/URI;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_a
    instance-of v1, p1, Ljava/net/URL;

    if-eqz v1, :cond_b

    check-cast p1, Ljava/net/URL;

    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_b
    instance-of v1, p1, Landroid/net/Uri;

    if-eqz v1, :cond_c

    check-cast p1, Landroid/net/Uri;

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_c
    instance-of v1, p1, Ljava/io/File;

    if-eqz v1, :cond_d

    check-cast p1, Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    const-string p1, "getAbsolutePath(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_d
    instance-of v1, p1, Lkotlin/Pair;

    if-eqz v1, :cond_e

    check-cast p1, Lkotlin/Pair;

    invoke-static {p1, v0}, LYI;->P(Lkotlin/Pair;LX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    return-object p0

    :cond_e
    instance-of v1, p1, Ljava/lang/Long;

    if-eqz v1, :cond_f

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide p0

    long-to-double p0, p0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    return-object p0

    :cond_f
    instance-of v1, p1, LZX;

    if-eqz v1, :cond_10

    check-cast p1, LZX;

    iget-wide p0, p1, LZX;->a:J

    sget-object v0, LdY;->e:LdY;

    invoke-static {p0, p1, v0}, LZX;->j(JLdY;)D

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    return-object p0

    :cond_10
    instance-of v1, p1, Loy1;

    if-eqz v1, :cond_11

    check-cast p1, Loy1;

    invoke-interface {p1}, Loy1;->b()Lexpo/modules/kotlin/jni/JavaScriptTypedArray;

    move-result-object p0

    return-object p0

    :cond_11
    instance-of v1, p1, Ljava/util/Collection;

    if-eqz v1, :cond_13

    if-eqz p0, :cond_12

    check-cast p1, Ljava/util/Collection;

    invoke-static {p1}, LYI;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p0

    return-object p0

    :cond_12
    check-cast p1, Ljava/util/Collection;

    invoke-static {p1, v0}, LYI;->O(Ljava/util/Collection;LX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    return-object p0

    :cond_13
    return-object p1

    :cond_14
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static declared-synchronized r()LY81;
    .locals 3

    const-class v0, LY81;

    monitor-enter v0

    :try_start_0
    sget-object v1, LY81;->b:LY81;

    if-nez v1, :cond_0

    new-instance v1, LY81;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LY81;-><init>(I)V

    sput-object v1, LY81;->b:LY81;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    sget-object v1, LY81;->b:LY81;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public static s(Ljava/lang/Object;LX81;)Ljava/lang/Object;
    .locals 4

    if-eqz p0, :cond_16

    instance-of v0, p0, LTi2;

    if-eqz v0, :cond_0

    goto/16 :goto_1

    :cond_0
    instance-of v0, p0, Landroid/os/Bundle;

    if-eqz v0, :cond_1

    check-cast p0, Landroid/os/Bundle;

    invoke-static {p0, p1}, LYI;->W(Landroid/os/Bundle;LX81;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p0

    return-object p0

    :cond_1
    instance-of v0, p0, [Ljava/lang/Object;

    if-eqz v0, :cond_2

    check-cast p0, [Ljava/lang/Object;

    invoke-static {p0, p1}, LYI;->T([Ljava/lang/Object;LX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    return-object p0

    :cond_2
    instance-of v0, p0, [I

    if-eqz v0, :cond_3

    check-cast p0, [I

    invoke-static {p0, p1}, LYI;->S([ILX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    return-object p0

    :cond_3
    instance-of v0, p0, [J

    if-eqz v0, :cond_5

    check-cast p0, [J

    invoke-virtual {p1}, LX81;->d()Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    array-length v0, p0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_4

    aget-wide v2, p0, v1

    invoke-interface {p1, v2, v3}, Lcom/facebook/react/bridge/WritableArray;->pushLong(J)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    return-object p1

    :cond_5
    instance-of v0, p0, [F

    if-eqz v0, :cond_6

    check-cast p0, [F

    invoke-static {p0, p1}, LYI;->R([FLX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    return-object p0

    :cond_6
    instance-of v0, p0, [D

    if-eqz v0, :cond_7

    check-cast p0, [D

    invoke-static {p0, p1}, LYI;->Q([DLX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    return-object p0

    :cond_7
    instance-of v0, p0, [Z

    if-eqz v0, :cond_8

    check-cast p0, [Z

    invoke-static {p0, p1}, LYI;->U([ZLX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    return-object p0

    :cond_8
    instance-of v0, p0, [B

    if-eqz v0, :cond_9

    sget-object p1, Lexpo/modules/kotlin/types/folly/FollyDynamicExtensionConverter;->a:Lzb0;

    invoke-virtual {p1, p0}, Lzb0;->put(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_9
    instance-of v0, p0, Ljava/util/Map;

    if-eqz v0, :cond_a

    check-cast p0, Ljava/util/Map;

    invoke-static {p0, p1}, LYI;->X(Ljava/util/Map;LX81;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p0

    return-object p0

    :cond_a
    instance-of v0, p0, Ljava/lang/Enum;

    if-eqz v0, :cond_b

    check-cast p0, Ljava/lang/Enum;

    invoke-static {p0}, LYI;->Y(Ljava/lang/Enum;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_b
    instance-of v0, p0, LXD1;

    if-eqz v0, :cond_c

    check-cast p0, LXD1;

    invoke-static {p0, p1}, LYI;->V(LXD1;LX81;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p0

    return-object p0

    :cond_c
    instance-of v0, p0, Ljava/net/URI;

    const-string v1, "toString(...)"

    if-eqz v0, :cond_d

    check-cast p0, Ljava/net/URI;

    invoke-virtual {p0}, Ljava/net/URI;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_d
    instance-of v0, p0, Ljava/net/URL;

    if-eqz v0, :cond_e

    check-cast p0, Ljava/net/URL;

    invoke-virtual {p0}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_e
    instance-of v0, p0, Landroid/net/Uri;

    if-eqz v0, :cond_f

    check-cast p0, Landroid/net/Uri;

    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_f
    instance-of v0, p0, Ljava/io/File;

    if-eqz v0, :cond_10

    check-cast p0, Ljava/io/File;

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    const-string p1, "getAbsolutePath(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_10
    instance-of v0, p0, Lkotlin/Pair;

    if-eqz v0, :cond_11

    check-cast p0, Lkotlin/Pair;

    invoke-static {p0, p1}, LYI;->P(Lkotlin/Pair;LX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    return-object p0

    :cond_11
    instance-of v0, p0, Ljava/lang/Long;

    if-eqz v0, :cond_12

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    move-result-wide p0

    long-to-double p0, p0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    return-object p0

    :cond_12
    instance-of v0, p0, LZX;

    if-eqz v0, :cond_13

    check-cast p0, LZX;

    iget-wide p0, p0, LZX;->a:J

    sget-object v0, LdY;->e:LdY;

    invoke-static {p0, p1, v0}, LZX;->j(JLdY;)D

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    return-object p0

    :cond_13
    instance-of v0, p0, Loy1;

    if-eqz v0, :cond_14

    check-cast p0, Loy1;

    invoke-interface {p0}, Loy1;->b()Lexpo/modules/kotlin/jni/JavaScriptTypedArray;

    move-result-object p0

    return-object p0

    :cond_14
    instance-of v0, p0, Ljava/util/Collection;

    if-eqz v0, :cond_15

    check-cast p0, Ljava/util/Collection;

    invoke-static {p0, p1}, LYI;->O(Ljava/util/Collection;LX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p0

    :cond_15
    return-object p0

    :cond_16
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static t(Lkt;)LIX1;
    .locals 3

    :goto_0
    instance-of v0, p0, Lmt;

    if-eqz v0, :cond_2

    move-object v0, p0

    check-cast v0, Lmt;

    invoke-interface {v0}, Lmt;->b()I

    move-result v1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {v0}, Lmt;->g()Ljava/util/Collection;

    move-result-object p0

    const-string v0, "getOverriddenDescriptors(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    invoke-static {p0}, Ltz;->k1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lmt;

    if-eqz p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0

    :cond_2
    :goto_1
    invoke-interface {p0}, LnM;->getSource()LIX1;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public a(LCk0;Lyk0;)LZl1;
    .locals 1

    new-instance v0, LEk0;

    invoke-direct {v0, p1, p2}, LEk0;-><init>(LCk0;Lyk0;)V

    return-object v0
.end method

.method public b(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public c(Landroid/graphics/drawable/Drawable;LXB;I)V
    .locals 5

    check-cast p2, LfC;

    const v0, 0xf5caf94

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p3

    and-int/lit8 v2, v0, 0x3

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v2, v1, :cond_1

    move v1, v4

    goto :goto_1

    :cond_1
    move v1, v3

    :goto_1
    and-int/2addr v0, v4

    invoke-virtual {p2, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, Le11;->a:Le11;

    sget v1, LpF;->j:F

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v0

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_2

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_3

    :cond_2
    new-instance v2, LiX1;

    const/4 v1, 0x3

    invoke-direct {v2, p1, v1}, LiX1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v2}, Luh0;->r(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    invoke-static {v0, p2, v3}, Lbq;->a(Lh11;LXB;I)V

    goto :goto_2

    :cond_4
    invoke-virtual {p2}, LfC;->R()V

    :goto_2
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_5

    new-instance v0, Lhq;

    const/16 v1, 0xf

    invoke-direct {v0, p0, p1, p3, v1}, Lhq;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method

.method public configure(Lcom/google/firebase/encoders/config/EncoderConfig;)V
    .locals 2

    const-class v0, LTu1;

    sget-object v1, LAk;->a:LAk;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v0, LWx;

    sget-object v1, Lwk;->a:Lwk;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v0, LGb2;

    sget-object v1, LCk;->a:LCk;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v0, LlS0;

    sget-object v1, Lzk;->a:Lzk;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v0, LWR0;

    sget-object v1, Lyk;->a:Lyk;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v0, LEh0;

    sget-object v1, Lxk;->a:Lxk;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v0, LW02;

    sget-object v1, LBk;->a:LBk;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    return-void
.end method

.method public d(LBT1;Ljava/lang/Throwable;)V
    .locals 1

    invoke-virtual {p1}, LBT1;->a()Ljava/lang/Object;

    move-result-object p2

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    if-nez p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    :goto_0
    filled-new-array {v0, p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    const-class p2, LAN;

    const-string v0, "Finalized without closing: %x %x (type = %s)"

    invoke-static {p2, v0, p1}, Lv50;->q(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public e(Landroid/graphics/drawable/Icon;LXB;I)V
    .locals 4

    check-cast p2, LfC;

    const v0, 0x7e274b59

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    const/4 v3, 0x1

    if-eq v1, v2, :cond_1

    move v1, v3

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    and-int/2addr v0, v3

    invoke-virtual {p2, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, LP8;->b:LD02;

    invoke-virtual {p2, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p2, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_2

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_3

    :cond_2
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Icon;->loadDrawable(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {p2, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v2, Landroid/graphics/drawable/Drawable;

    if-nez v2, :cond_4

    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_6

    new-instance v0, Lk72;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p3, v1}, Lk72;-><init>(LY81;Landroid/graphics/drawable/Icon;II)V

    :goto_2
    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_4
    const/16 v0, 0x30

    invoke-virtual {p0, v2, p2, v0}, LY81;->c(Landroid/graphics/drawable/Drawable;LXB;I)V

    goto :goto_3

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    :goto_3
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_6

    new-instance v0, Lk72;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p3, v1}, Lk72;-><init>(LY81;Landroid/graphics/drawable/Icon;II)V

    goto :goto_2

    :cond_6
    return-void
.end method

.method public g(LlM;LlM;Z)Z
    .locals 5

    instance-of v0, p1, Ldx;

    if-eqz v0, :cond_0

    instance-of v0, p2, Ldx;

    if-eqz v0, :cond_0

    check-cast p1, Ldx;

    check-cast p2, Ldx;

    invoke-interface {p1}, Lzx;->o()Lig2;

    move-result-object p1

    invoke-interface {p2}, Lzx;->o()Lig2;

    move-result-object p2

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    instance-of v0, p1, LEg2;

    if-eqz v0, :cond_1

    instance-of v0, p2, LEg2;

    if-eqz v0, :cond_1

    check-cast p1, LEg2;

    check-cast p2, LEg2;

    sget-object v0, LI;->d:LI;

    invoke-virtual {p0, p1, p2, p3, v0}, LY81;->k(LEg2;LEg2;ZLkotlin/jvm/functions/Function2;)Z

    move-result p1

    return p1

    :cond_1
    instance-of v0, p1, Lkt;

    if-eqz v0, :cond_c

    instance-of v0, p2, Lkt;

    if-eqz v0, :cond_c

    check-cast p1, Lkt;

    check-cast p2, Lkt;

    const-string v0, "a"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "b"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    goto/16 :goto_2

    :cond_2
    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object v0

    invoke-interface {p2}, LlM;->getName()Lo41;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_3

    goto/16 :goto_3

    :cond_3
    instance-of v0, p1, LQY0;

    if-eqz v0, :cond_4

    instance-of v0, p2, LQY0;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, LQY0;

    invoke-interface {v0}, LQY0;->Z()Z

    move-result v0

    move-object v3, p2

    check-cast v3, LQY0;

    invoke-interface {v3}, LQY0;->Z()Z

    move-result v3

    if-eq v0, v3, :cond_4

    goto/16 :goto_3

    :cond_4
    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object v0

    invoke-interface {p2}, LlM;->f()LlM;

    move-result-object v3

    invoke-static {v0, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    if-nez p3, :cond_5

    goto :goto_3

    :cond_5
    invoke-static {p1}, LY81;->t(Lkt;)LIX1;

    move-result-object v0

    invoke-static {p2}, LY81;->t(Lkt;)LIX1;

    move-result-object v3

    invoke-static {v0, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_3

    :cond_6
    invoke-static {p1}, LGR;->n(LlM;)Z

    move-result v0

    if-nez v0, :cond_b

    invoke-static {p2}, LGR;->n(LlM;)Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_3

    :cond_7
    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object v0

    invoke-interface {p2}, LlM;->f()LlM;

    move-result-object v3

    instance-of v4, v0, Lmt;

    if-nez v4, :cond_9

    instance-of v4, v3, Lmt;

    if-eqz v4, :cond_8

    goto :goto_0

    :cond_8
    invoke-virtual {p0, v0, v3, p3}, LY81;->g(LlM;LlM;Z)Z

    move-result v0

    goto :goto_1

    :cond_9
    :goto_0
    move v0, v2

    :goto_1
    if-nez v0, :cond_a

    goto :goto_3

    :cond_a
    new-instance v0, LiV1;

    const/4 v3, 0x3

    invoke-direct {v0, p3, p1, p2, v3}, LiV1;-><init>(ZLjava/lang/Object;Ljava/lang/Object;I)V

    new-instance p3, LAj1;

    invoke-direct {p3, v0}, LAj1;-><init>(LuI0;)V

    const/4 v0, 0x0

    invoke-virtual {p3, p1, p2, v0, v1}, LAj1;->m(Lkt;Lkt;Ldx;Z)Lzj1;

    move-result-object v3

    invoke-virtual {v3}, Lzj1;->b()I

    move-result v3

    if-ne v3, v1, :cond_b

    invoke-virtual {p3, p2, p1, v0, v1}, LAj1;->m(Lkt;Lkt;Ldx;Z)Lzj1;

    move-result-object p1

    invoke-virtual {p1}, Lzj1;->b()I

    move-result p1

    if-ne p1, v1, :cond_b

    :goto_2
    return v1

    :cond_b
    :goto_3
    return v2

    :cond_c
    instance-of p3, p1, LUj1;

    if-eqz p3, :cond_d

    instance-of p3, p2, LUj1;

    if-eqz p3, :cond_d

    check-cast p1, LUj1;

    check-cast p1, LVj1;

    iget-object p1, p1, LVj1;->f:LRc0;

    check-cast p2, LUj1;

    check-cast p2, LVj1;

    iget-object p2, p2, LVj1;->f:LRc0;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_d
    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public h()V
    .locals 0

    return-void
.end method

.method public i(LqC0;F)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LY81;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, LqC0;->g()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    invoke-static {p1, p2}, LGC0;->b(LqC0;F)Landroid/graphics/PointF;

    move-result-object p1

    goto :goto_1

    :cond_0
    const/4 v1, 0x3

    if-ne v0, v1, :cond_1

    invoke-static {p1, p2}, LGC0;->b(LqC0;F)Landroid/graphics/PointF;

    move-result-object p1

    goto :goto_1

    :cond_1
    const/4 v1, 0x7

    if-ne v0, v1, :cond_3

    new-instance v0, Landroid/graphics/PointF;

    invoke-virtual {p1}, LqC0;->nextDouble()D

    move-result-wide v1

    double-to-float v1, v1

    mul-float/2addr v1, p2

    invoke-virtual {p1}, LqC0;->nextDouble()D

    move-result-wide v2

    double-to-float v2, v2

    mul-float/2addr v2, p2

    invoke-direct {v0, v1, v2}, Landroid/graphics/PointF;-><init>(FF)V

    :goto_0
    invoke-virtual {p1}, LqC0;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-virtual {p1}, LqC0;->skipValue()V

    goto :goto_0

    :cond_2
    move-object p1, v0

    :goto_1
    return-object p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-static {v0}, LxM;->y(I)Ljava/lang/String;

    move-result-object p2

    const-string v0, "Cannot convert json to point. Next token is "

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    invoke-static {p1}, LGC0;->d(LqC0;)F

    move-result p1

    mul-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public j(LOw;I)J
    .locals 0

    iget-object p1, p1, LOw;->e:Ljava/lang/Object;

    check-cast p1, Le92;

    invoke-virtual {p1, p2}, Le92;->j(I)J

    move-result-wide p1

    return-wide p1
.end method

.method public k(LEg2;LEg2;ZLkotlin/jvm/functions/Function2;)Z
    .locals 3

    const-string v0, "a"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "b"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object v0

    invoke-interface {p2}, LlM;->f()LlM;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_3

    :cond_1
    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object v0

    invoke-interface {p2}, LlM;->f()LlM;

    move-result-object v1

    instance-of v2, v0, Lmt;

    if-nez v2, :cond_3

    instance-of v2, v1, Lmt;

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p0, v0, v1, p3}, LY81;->g(LlM;LlM;Z)Z

    move-result p3

    goto :goto_1

    :cond_3
    :goto_0
    invoke-interface {p4, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    :goto_1
    if-nez p3, :cond_4

    goto :goto_3

    :cond_4
    invoke-interface {p1}, LEg2;->getIndex()I

    move-result p1

    invoke-interface {p2}, LEg2;->getIndex()I

    move-result p2

    if-ne p1, p2, :cond_5

    :goto_2
    const/4 p1, 0x1

    return p1

    :cond_5
    :goto_3
    const/4 p1, 0x0

    return p1
.end method

.method public l(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public m(F)F
    .locals 0

    const/high16 p1, 0x3f800000    # 1.0f

    return p1
.end method

.method public n()LZl1;
    .locals 3

    new-instance v0, LEk0;

    sget-object v1, LCk0;->n:LCk0;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LEk0;-><init>(LCk0;Lyk0;)V

    return-object v0
.end method

.method public o(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 1

    check-cast p1, Lmt;

    sget-object v0, LTC0;->h:[LqF0;

    invoke-interface {p1}, Lmt;->a()Lmt;

    move-result-object p1

    invoke-interface {p1}, Lmt;->g()Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    return-object p1
.end method

.method public q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LY81;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Long;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    long-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1

    :pswitch_0
    check-cast p1, [Ljava/lang/Object;

    if-eqz p1, :cond_1

    sget-object v0, LX81;->f:LX81;

    invoke-static {p1, v0}, LYI;->T([Ljava/lang/Object;LX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return-object p1

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LY81;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "NeverEqualPolicy"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_0
    .end packed-switch
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    return-object v0
.end method
