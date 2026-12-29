.class public final Lcom/ironsource/F1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/z7;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/F1$e;
    }
.end annotation


# static fields
.field private static final k:Lcom/ironsource/F1$e;

.field public static final l:J = -0x1L
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final m:J = 0x36ee80L
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final n:J = 0x36ee80L
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final o:Ljava/lang/String; = "self"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final p:Ljava/lang/String; = "unknown"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final a:Lcom/ironsource/P7;

.field private final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private final c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private final d:Lcom/ironsource/H1;

.field private final e:Lcom/ironsource/N1;

.field private final f:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final g:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final h:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final i:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private final j:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/F1$e;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/F1$e;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/F1;->k:Lcom/ironsource/F1$e;

    return-void
.end method

.method public constructor <init>()V
    .locals 12

    const/16 v10, 0x1ff

    const/4 v11, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v11}, Lcom/ironsource/F1;-><init>(Lcom/ironsource/P7;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/ironsource/H1;Lcom/ironsource/N1;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/P7;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/ironsource/H1;Lcom/ironsource/N1;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/P7;",
            "Lkotlin/jvm/functions/Function1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/ironsource/H1;",
            "Lcom/ironsource/N1;",
            "Lte0;",
            "Lte0;",
            "Lte0;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "epService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reportAnr"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reportScan"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "exitInfoSource"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "watermarkStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentTimeMillis"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isExitInfoSupported"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "processIdentity"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "runInBackground"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/ironsource/F1;->a:Lcom/ironsource/P7;

    .line 4
    iput-object p2, p0, Lcom/ironsource/F1;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iput-object p3, p0, Lcom/ironsource/F1;->c:Lkotlin/jvm/functions/Function1;

    .line 6
    iput-object p4, p0, Lcom/ironsource/F1;->d:Lcom/ironsource/H1;

    .line 7
    iput-object p5, p0, Lcom/ironsource/F1;->e:Lcom/ironsource/N1;

    .line 8
    iput-object p6, p0, Lcom/ironsource/F1;->f:Lte0;

    .line 9
    iput-object p7, p0, Lcom/ironsource/F1;->g:Lte0;

    .line 10
    iput-object p8, p0, Lcom/ironsource/F1;->h:Lte0;

    .line 11
    iput-object p9, p0, Lcom/ironsource/F1;->i:Lkotlin/jvm/functions/Function1;

    .line 12
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/ironsource/F1;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/P7;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/ironsource/H1;Lcom/ironsource/N1;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 2

    and-int/lit8 p11, p10, 0x1

    if-eqz p11, :cond_0

    .line 13
    sget-object p1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {p1}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object p1

    invoke-interface {p1}, Lcom/ironsource/Y7;->h()Lcom/ironsource/P7;

    move-result-object p1

    :cond_0
    and-int/lit8 p11, p10, 0x2

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p11, :cond_1

    .line 14
    new-instance p2, Lcom/ironsource/F1$a;

    new-instance p11, Lcom/ironsource/G1;

    invoke-direct {p11, v0, v1, v0}, Lcom/ironsource/G1;-><init>(Lcom/ironsource/O1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p2, p11}, Lcom/ironsource/F1$a;-><init>(Ljava/lang/Object;)V

    :cond_1
    and-int/lit8 p11, p10, 0x4

    if-eqz p11, :cond_2

    .line 15
    new-instance p3, Lcom/ironsource/F1$b;

    new-instance p11, Lcom/ironsource/G1;

    invoke-direct {p11, v0, v1, v0}, Lcom/ironsource/G1;-><init>(Lcom/ironsource/O1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p3, p11}, Lcom/ironsource/F1$b;-><init>(Ljava/lang/Object;)V

    :cond_2
    and-int/lit8 p11, p10, 0x8

    if-eqz p11, :cond_3

    .line 16
    sget-object p4, Lcom/ironsource/Ld;->a:Lcom/ironsource/Ld;

    :cond_3
    and-int/lit8 p11, p10, 0x10

    if-eqz p11, :cond_4

    .line 17
    sget-object p5, Lcom/ironsource/If;->a:Lcom/ironsource/If;

    :cond_4
    and-int/lit8 p11, p10, 0x20

    if-eqz p11, :cond_5

    .line 18
    sget-object p6, Lcom/ironsource/F1$c;->a:Lcom/ironsource/F1$c;

    :cond_5
    and-int/lit8 p11, p10, 0x40

    if-eqz p11, :cond_6

    .line 19
    new-instance p7, Ly2;

    const/16 p11, 0x1a

    invoke-direct {p7, p11}, Ly2;-><init>(I)V

    :cond_6
    and-int/lit16 p11, p10, 0x80

    if-eqz p11, :cond_7

    .line 20
    new-instance p8, Lcom/ironsource/F1$d;

    sget-object p11, Lcom/ironsource/Md;->a:Lcom/ironsource/Md;

    invoke-direct {p8, p11}, Lcom/ironsource/F1$d;-><init>(Ljava/lang/Object;)V

    :cond_7
    and-int/lit16 p10, p10, 0x100

    if-eqz p10, :cond_8

    .line 21
    new-instance p9, LEb;

    const/16 p10, 0x18

    invoke-direct {p9, p10}, LEb;-><init>(I)V

    :cond_8
    move-object p10, p8

    move-object p11, p9

    move-object p8, p6

    move-object p9, p7

    move-object p6, p4

    move-object p7, p5

    move-object p4, p2

    move-object p5, p3

    move-object p2, p0

    move-object p3, p1

    .line 22
    invoke-direct/range {p2 .. p11}, Lcom/ironsource/F1;-><init>(Lcom/ironsource/P7;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/ironsource/H1;Lcom/ironsource/N1;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private static final a(Ljava/lang/Runnable;)LTi2;
    .locals 7

    const-string v0, "it"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v1, Lcom/ironsource/environment/thread/IronSourceThreadManager;->INSTANCE:Lcom/ironsource/environment/thread/IronSourceThreadManager;

    const/4 v5, 0x2

    const/4 v6, 0x0

    const-wide/16 v3, 0x0

    move-object v2, p0

    invoke-static/range {v1 .. v6}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->postMediationBackgroundTask$default(Lcom/ironsource/environment/thread/IronSourceThreadManager;Ljava/lang/Runnable;JILjava/lang/Object;)V

    .line 3
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private final a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 53
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    const-string p1, "unknown"

    return-object p1

    .line 54
    :cond_0
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    .line 55
    const-string p1, "self"

    return-object p1

    :cond_1
    const/16 p2, 0x3a

    .line 56
    invoke-static {p1, p2}, Lx12;->z0(Ljava/lang/CharSequence;C)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 57
    invoke-static {p2, p1, p1}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_2
    return-object p1
.end method

.method private static final a(Lcom/ironsource/F1;Lcom/ironsource/J1;)V
    .locals 0

    .line 4
    invoke-virtual {p1}, Lcom/ironsource/J1;->c()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ironsource/F1;->a(Ljava/lang/String;)V

    return-void
.end method

.method private static final a()Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method private final a(Lcom/ironsource/I1;JJ)Z
    .locals 2

    .line 52
    invoke-virtual {p1}, Lcom/ironsource/I1;->m()J

    move-result-wide v0

    sub-long/2addr p2, v0

    cmp-long p1, p2, p4

    if-lez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public static synthetic b(Ljava/lang/Runnable;)LTi2;
    .locals 0

    invoke-static {p0}, Lcom/ironsource/F1;->a(Ljava/lang/Runnable;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c()Z
    .locals 1

    invoke-static {}, Lcom/ironsource/F1;->a()Z

    move-result v0

    return v0
.end method

.method public static synthetic d(Lcom/ironsource/F1;Lcom/ironsource/J1;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/F1;->a(Lcom/ironsource/F1;Lcom/ironsource/J1;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 34

    move-object/from16 v0, p0

    move-object/from16 v6, p1

    const-string v1, "ownProcessName"

    invoke-static {v6, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v1, v0, Lcom/ironsource/F1;->f:Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    .line 6
    iget-object v1, v0, Lcom/ironsource/F1;->e:Lcom/ironsource/N1;

    invoke-interface {v1}, Lcom/ironsource/N1;->a()J

    move-result-wide v4

    const-wide/16 v7, -0x1

    cmp-long v1, v4, v7

    if-nez v1, :cond_0

    .line 7
    iget-object v1, v0, Lcom/ironsource/F1;->e:Lcom/ironsource/N1;

    invoke-interface {v1, v2, v3}, Lcom/ironsource/N1;->a(J)V

    .line 8
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v2, "anr reporter: watermark initialised, skipping backfill"

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_0
    const-wide/32 v7, 0x36ee80

    add-long v9, v2, v7

    cmp-long v1, v4, v9

    if-lez v1, :cond_1

    .line 9
    iget-object v1, v0, Lcom/ironsource/F1;->e:Lcom/ironsource/N1;

    invoke-interface {v1, v2, v3}, Lcom/ironsource/N1;->a(J)V

    .line 10
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v6, "anr reporter: watermark "

    const-string v7, " ahead of "

    .line 11
    invoke-static {v4, v5, v6, v7}, LMm1;->v(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 12
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, ", reset"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    .line 13
    :cond_1
    iget-object v1, v0, Lcom/ironsource/F1;->d:Lcom/ironsource/H1;

    invoke-interface {v1}, Lcom/ironsource/H1;->a()Ljava/util/List;

    move-result-object v1

    .line 14
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_2

    goto/16 :goto_3

    .line 15
    :cond_2
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, Lcom/ironsource/I1;

    .line 17
    invoke-virtual {v11}, Lcom/ironsource/I1;->m()J

    move-result-wide v11

    cmp-long v11, v11, v4

    if-lez v11, :cond_3

    .line 18
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 19
    :cond_4
    new-instance v1, Lcom/ironsource/F1$f;

    invoke-direct {v1}, Lcom/ironsource/F1$f;-><init>()V

    invoke-static {v1, v9}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    .line 20
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_5

    goto/16 :goto_3

    .line 21
    :cond_5
    iget-object v4, v0, Lcom/ironsource/F1;->e:Lcom/ironsource/N1;

    invoke-static {v1}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ironsource/I1;

    invoke-virtual {v5}, Lcom/ironsource/I1;->m()J

    move-result-wide v9

    invoke-interface {v4, v9, v10}, Lcom/ironsource/N1;->a(J)V

    .line 22
    iget-object v4, v0, Lcom/ironsource/F1;->a:Lcom/ironsource/P7;

    invoke-interface {v4}, Lcom/ironsource/F5;->q()I

    move-result v9

    .line 23
    iget-object v4, v0, Lcom/ironsource/F1;->a:Lcom/ironsource/P7;

    invoke-interface {v4}, Lcom/ironsource/F5;->g()I

    move-result v4

    int-to-long v4, v4

    mul-long/2addr v4, v7

    .line 24
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    const/4 v1, 0x0

    move v8, v1

    move v11, v8

    move v12, v11

    move v13, v12

    move v14, v13

    move v15, v14

    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ironsource/I1;

    .line 25
    invoke-direct/range {v0 .. v5}, Lcom/ironsource/F1;->a(Lcom/ironsource/I1;JJ)Z

    move-result v10

    if-eqz v10, :cond_7

    .line 26
    invoke-virtual {v1}, Lcom/ironsource/I1;->n()Z

    move-result v1

    if-eqz v1, :cond_6

    add-int/lit8 v11, v11, 0x1

    add-int/lit8 v14, v14, 0x1

    goto :goto_1

    :cond_6
    add-int/lit8 v15, v15, 0x1

    goto :goto_1

    .line 27
    :cond_7
    invoke-virtual {v1}, Lcom/ironsource/I1;->k()Lte0;

    move-result-object v10

    invoke-interface {v10}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, [Ljava/lang/StackTraceElement;

    .line 28
    invoke-virtual {v1}, Lcom/ironsource/I1;->n()Z

    move-result v16

    if-nez v16, :cond_8

    move-object/from16 v16, v1

    array-length v1, v10

    if-nez v1, :cond_9

    goto :goto_1

    :cond_8
    move-object/from16 v16, v1

    :cond_9
    add-int/lit8 v11, v11, 0x1

    .line 29
    array-length v1, v10

    if-nez v1, :cond_a

    add-int/lit8 v12, v12, 0x1

    goto :goto_1

    .line 30
    :cond_a
    sget-object v1, Lcom/ironsource/Le;->a:Lcom/ironsource/Le;

    move-wide/from16 v32, v2

    invoke-virtual {v1, v10}, Lcom/ironsource/Le;->b([Ljava/lang/StackTraceElement;)I

    move-result v2

    const/4 v3, -0x1

    if-ne v2, v3, :cond_c

    add-int/lit8 v13, v13, 0x1

    :cond_b
    :goto_2
    move-wide/from16 v2, v32

    goto :goto_1

    :cond_c
    if-ge v8, v9, :cond_b

    add-int/lit8 v31, v8, 0x1

    .line 31
    iget-object v3, v0, Lcom/ironsource/F1;->b:Lkotlin/jvm/functions/Function1;

    .line 32
    new-instance v17, Lcom/ironsource/K1;

    .line 33
    invoke-virtual {v1, v10, v2}, Lcom/ironsource/Le;->a([Ljava/lang/StackTraceElement;I)Ljava/lang/String;

    move-result-object v18

    .line 34
    invoke-virtual {v1, v10}, Lcom/ironsource/Le;->a([Ljava/lang/StackTraceElement;)Ljava/lang/String;

    move-result-object v19

    .line 35
    array-length v8, v10

    .line 36
    aget-object v10, v10, v2

    invoke-virtual {v1, v10}, Lcom/ironsource/Le;->a(Ljava/lang/StackTraceElement;)Ljava/lang/String;

    move-result-object v22

    .line 37
    invoke-virtual/range {v16 .. v16}, Lcom/ironsource/I1;->i()I

    move-result v23

    .line 38
    invoke-virtual/range {v16 .. v16}, Lcom/ironsource/I1;->m()J

    move-result-wide v24

    .line 39
    invoke-virtual/range {v16 .. v16}, Lcom/ironsource/I1;->m()J

    move-result-wide v20

    sub-long v26, v32, v20

    .line 40
    invoke-virtual/range {v16 .. v16}, Lcom/ironsource/I1;->h()Ljava/lang/String;

    move-result-object v28

    .line 41
    invoke-virtual/range {v16 .. v16}, Lcom/ironsource/I1;->l()I

    move-result v29

    .line 42
    invoke-virtual/range {v16 .. v16}, Lcom/ironsource/I1;->j()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v6}, Lcom/ironsource/F1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v30

    move/from16 v21, v2

    move/from16 v20, v8

    .line 43
    invoke-direct/range {v17 .. v31}, Lcom/ironsource/K1;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;IJJLjava/lang/String;ILjava/lang/String;I)V

    move-object/from16 v1, v17

    .line 44
    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move/from16 v8, v31

    goto :goto_2

    :cond_d
    if-nez v11, :cond_e

    :goto_3
    return-void

    .line 45
    :cond_e
    iget-object v1, v0, Lcom/ironsource/F1;->c:Lkotlin/jvm/functions/Function1;

    .line 46
    new-instance v10, Lcom/ironsource/L1;

    move/from16 v16, v8

    invoke-direct/range {v10 .. v16}, Lcom/ironsource/L1;-><init>(IIIIII)V

    .line 47
    invoke-interface {v1, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public start()V
    .locals 4

    iget-object v0, p0, Lcom/ironsource/F1;->a:Lcom/ironsource/P7;

    invoke-interface {v0}, Lcom/ironsource/F5;->N()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/ironsource/F1;->g:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/ironsource/F1;->h:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/J1;

    invoke-virtual {v0}, Lcom/ironsource/J1;->d()Z

    move-result v1

    if-nez v1, :cond_2

    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0}, Lcom/ironsource/J1;->c()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "anr reporter: skipping process "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object v1, p0, Lcom/ironsource/F1;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    if-nez v1, :cond_3

    :goto_0
    return-void

    :cond_3
    iget-object v1, p0, Lcom/ironsource/F1;->i:Lkotlin/jvm/functions/Function1;

    new-instance v2, LYN;

    const/4 v3, 0x6

    invoke-direct {v2, v3, p0, v0}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
