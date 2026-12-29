.class public LjG0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/k0;


# instance fields
.field public a:Z

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LfG;

    const/16 v1, 0xb

    invoke-direct {v0, p0, v1}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, LjG0;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/app/gamebooster/MainActivity;)V
    .locals 0

    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LjG0;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 7

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lio/sentry/Z1;

    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object v0, p0, LjG0;->d:Ljava/lang/Object;

    .line 7
    iput-object p1, p0, LjG0;->b:Ljava/lang/Object;

    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, LjG0;->a:Z

    .line 9
    invoke-virtual {p1}, Lio/sentry/U2;->getTransportFactory()Lio/sentry/t0;

    move-result-object v0

    .line 10
    instance-of v1, v0, Lio/sentry/m1;

    if-eqz v1, :cond_0

    .line 11
    new-instance v0, Lio/sentry/S0;

    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    invoke-virtual {p1, v0}, Lio/sentry/U2;->setTransportFactory(Lio/sentry/t0;)V

    .line 14
    :cond_0
    invoke-virtual {p1}, Lio/sentry/U2;->retrieveParsedDsn()Lio/sentry/C;

    move-result-object v1

    .line 15
    invoke-virtual {p1}, Lio/sentry/U2;->getSentryClientName()Ljava/lang/String;

    move-result-object v2

    .line 16
    iget-object v3, v1, Lio/sentry/C;->c:Ljava/net/URI;

    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Ljava/net/URI;->getPath()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "/envelope/"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/net/URI;->resolve(Ljava/lang/String;)Ljava/net/URI;

    move-result-object v3

    invoke-virtual {v3}, Ljava/net/URI;->toString()Ljava/lang/String;

    move-result-object v3

    .line 18
    iget-object v4, v1, Lio/sentry/C;->b:Ljava/lang/String;

    .line 19
    iget-object v1, v1, Lio/sentry/C;->a:Ljava/lang/String;

    .line 20
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Sentry sentry_version=7,sentry_client="

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ",sentry_key="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v1, :cond_1

    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_1

    const-string v4, ",sentry_secret="

    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_1
    const-string v1, ""

    :goto_0
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 22
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 23
    const-string v5, "User-Agent"

    invoke-virtual {v4, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    const-string v2, "X-Sentry-Auth"

    invoke-virtual {v4, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    new-instance v1, Lio/sentry/internal/debugmeta/c;

    invoke-direct {v1, v4, v3}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 26
    invoke-interface {v0, p1, v1}, Lio/sentry/t0;->l(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/internal/debugmeta/c;)Lio/sentry/transport/g;

    move-result-object v0

    iput-object v0, p0, LjG0;->c:Ljava/lang/Object;

    .line 27
    invoke-virtual {p1}, Lio/sentry/U2;->getLogs()Lio/sentry/M2;

    move-result-object v0

    .line 28
    iget-boolean v0, v0, Lio/sentry/M2;->a:Z

    if-eqz v0, :cond_2

    .line 29
    invoke-virtual {p1}, Lio/sentry/U2;->getLogs()Lio/sentry/M2;

    move-result-object v0

    .line 30
    iget-object v0, v0, Lio/sentry/M2;->b:Lio/sentry/logger/c;

    .line 31
    invoke-interface {v0, p1, p0}, Lio/sentry/logger/c;->c(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)Lio/sentry/logger/b;

    move-result-object v0

    iput-object v0, p0, LjG0;->e:Ljava/lang/Object;

    goto :goto_1

    .line 32
    :cond_2
    sget-object v0, Lio/sentry/logger/e;->b:Lio/sentry/logger/e;

    iput-object v0, p0, LjG0;->e:Ljava/lang/Object;

    .line 33
    :goto_1
    invoke-virtual {p1}, Lio/sentry/U2;->getMetrics()Lio/sentry/N2;

    move-result-object v0

    .line 34
    iget-boolean v0, v0, Lio/sentry/N2;->a:Z

    if-eqz v0, :cond_3

    .line 35
    invoke-virtual {p1}, Lio/sentry/U2;->getMetrics()Lio/sentry/N2;

    move-result-object v0

    .line 36
    iget-object v0, v0, Lio/sentry/N2;->b:Lio/sentry/metrics/b;

    .line 37
    invoke-interface {v0, p1, p0}, Lio/sentry/metrics/b;->c(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)Lio/sentry/metrics/a;

    move-result-object p1

    iput-object p1, p0, LjG0;->f:Ljava/lang/Object;

    return-void

    .line 38
    :cond_3
    sget-object p1, Lio/sentry/metrics/c;->a:Lio/sentry/metrics/c;

    iput-object p1, p0, LjG0;->f:Ljava/lang/Object;

    return-void
.end method

.method public static s(Lio/sentry/L;)Ljava/util/ArrayList;
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Lio/sentry/L;->b:Ljava/util/ArrayList;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v1, p0, Lio/sentry/L;->d:Lio/sentry/a;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    iget-object v1, p0, Lio/sentry/L;->e:Lio/sentry/a;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-object v1, p0, Lio/sentry/L;->f:Lio/sentry/a;

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    iget-object p0, p0, Lio/sentry/L;->g:Lio/sentry/a;

    if-eqz p0, :cond_3

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    return-object v0
.end method


# virtual methods
.method public A(Lio/sentry/protocol/F;Lio/sentry/L;Ljava/util/List;)Lio/sentry/protocol/F;
    .locals 8

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/F;

    iget-object v2, p1, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    :try_start_0
    invoke-interface {v1, p1, p2}, Lio/sentry/F;->h(Lio/sentry/protocol/F;Lio/sentry/L;)Lio/sentry/protocol/F;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v3

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    const-string v7, "An exception occurred while processing transaction by processor: %s"

    invoke-interface {v4, v5, v3, v7, v6}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_1
    if-nez p1, :cond_1

    const/4 v3, 0x0

    goto :goto_2

    :cond_1
    iget-object v3, p1, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    :goto_2
    if-nez p1, :cond_2

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v3, "Transaction was dropped by a processor: %s"

    invoke-interface {p2, p3, v3, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p2

    sget-object p3, Lio/sentry/clientreport/d;->EVENT_PROCESSOR:Lio/sentry/clientreport/d;

    sget-object v1, Lio/sentry/p;->Transaction:Lio/sentry/p;

    invoke-interface {p2, p3, v1}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p2

    sget-object v0, Lio/sentry/p;->Span:Lio/sentry/p;

    add-int/lit8 v2, v2, 0x1

    int-to-long v1, v2

    invoke-interface {p2, p3, v0, v1, v2}, Lio/sentry/clientreport/f;->g(Lio/sentry/clientreport/d;Lio/sentry/p;J)V

    goto :goto_3

    :cond_2
    if-ge v3, v2, :cond_0

    sub-int/2addr v2, v3

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v5, v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v5, "%d spans were dropped by a processor: %s"

    invoke-interface {v3, v4, v5, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v1

    sget-object v3, Lio/sentry/clientreport/d;->EVENT_PROCESSOR:Lio/sentry/clientreport/d;

    sget-object v4, Lio/sentry/p;->Span:Lio/sentry/p;

    int-to-long v5, v2

    invoke-interface {v1, v3, v4, v5, v6}, Lio/sentry/clientreport/f;->g(Lio/sentry/clientreport/d;Lio/sentry/p;J)V

    goto/16 :goto_0

    :cond_3
    :goto_3
    return-object p1
.end method

.method public B()V
    .locals 3

    const/4 v0, 0x0

    iput-object v0, p0, LjG0;->b:Ljava/lang/Object;

    iput-object v0, p0, LjG0;->c:Ljava/lang/Object;

    const/4 v1, 0x0

    iput-boolean v1, p0, LjG0;->a:Z

    iget-object v2, p0, LjG0;->f:Ljava/lang/Object;

    check-cast v2, LJY1;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LJY1;->b()V

    :cond_0
    iput-object v0, p0, LjG0;->f:Ljava/lang/Object;

    iput-object v0, p0, LjG0;->d:Ljava/lang/Object;

    sput-boolean v1, LGa2;->k:Z

    return-void
.end method

.method public C(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 3

    iget-object v0, p0, LjG0;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/transport/g;

    iget-object v1, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {}, Lio/sentry/util/n;->b()Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1

    :cond_0
    invoke-virtual {v1}, Lio/sentry/U2;->getBeforeEnvelopeCallback()Lio/sentry/G2;

    invoke-static {}, Lio/sentry/r2;->d()Lio/sentry/r2;

    move-result-object v2

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    invoke-virtual {v2, v1}, Lio/sentry/r2;->c(Lio/sentry/ILogger;)Z

    if-nez p2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, Lio/sentry/L;

    invoke-direct {p2}, Lio/sentry/L;-><init>()V

    invoke-interface {v0, p1, p2}, Lio/sentry/transport/g;->Y(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)V

    goto :goto_0

    :cond_1
    invoke-interface {v0, p1, p2}, Lio/sentry/transport/g;->Y(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)V

    :goto_0
    iget-object p1, p1, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast p1, Lio/sentry/d2;

    iget-object p1, p1, Lio/sentry/d2;->a:Lio/sentry/protocol/w;

    if-eqz p1, :cond_2

    return-object p1

    :cond_2
    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public D(LqU1;)V
    .locals 7

    iput-object p1, p0, LjG0;->f:Ljava/lang/Object;

    new-instance p1, LQU1;

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/MainActivity;

    invoke-direct {p1, v0}, LQU1;-><init>(Lcom/app/gamebooster/MainActivity;)V

    iget-object v1, p0, LjG0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    iget-object v2, p0, LjG0;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    iget-object v3, p1, LQU1;->a:Ljava/lang/Object;

    check-cast v3, LhJ1;

    invoke-virtual {v3}, LhJ1;->i()Landroid/view/ViewGroup;

    move-result-object v3

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/view/View;->setBackgroundResource(I)V

    goto :goto_0

    :cond_0
    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/view/View;->setBackgroundColor(I)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :goto_0
    iget-object v0, p0, LjG0;->e:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_4

    const v1, 0x7f0a02f6

    invoke-virtual {v3, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    iget-boolean v2, p0, LjG0;->a:Z

    const v4, 0x3f2aaaab

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const v5, 0x7f0801ae

    invoke-static {v5, v2}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f070452

    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v5

    mul-float/2addr v5, v4

    if-eqz v2, :cond_3

    new-instance v4, LjW0;

    invoke-direct {v4, v2, v5}, LjW0;-><init>(Landroid/graphics/drawable/Drawable;F)V

    invoke-virtual {v1, v4}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v5, 0x7f070451

    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    mul-float v5, v2, v4

    :cond_3
    :goto_1
    new-instance v2, LjW0;

    invoke-direct {v2, v0, v5}, LjW0;-><init>(Landroid/graphics/drawable/Drawable;F)V

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_4
    new-instance v0, LkY1;

    invoke-direct {v0, p0, p1}, LkY1;-><init>(LjG0;LQU1;)V

    invoke-virtual {v3, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    return-void
.end method

.method public E(Landroid/content/res/Resources$Theme;Landroid/util/TypedValue;)V
    .locals 2

    const v0, 0x7f040471

    const/4 v1, 0x1

    invoke-virtual {p1, v0, p2, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result p1

    if-eqz p1, :cond_0

    iget p1, p2, Landroid/util/TypedValue;->resourceId:I

    if-eqz p1, :cond_0

    iget-object p2, p0, LjG0;->b:Ljava/lang/Object;

    check-cast p2, Lcom/app/gamebooster/MainActivity;

    invoke-virtual {p2, p1}, Landroidx/appcompat/app/AppCompatActivity;->setTheme(I)V

    :cond_0
    return-void
.end method

.method public F(Lio/sentry/Y1;Lio/sentry/L;)Z
    .locals 2

    invoke-static {p2}, Lio/sentry/util/b;->v(Lio/sentry/L;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    iget-object p2, p0, LjG0;->b:Ljava/lang/Object;

    check-cast p2, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object p1, p1, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v1, "Event was cached so not applying scope: %s"

    invoke-interface {p2, v0, v1, p1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1
.end method

.method public G(Landroid/view/View;LqG0;)V
    .locals 4

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lxt2;

    if-nez v0, :cond_5

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const/16 v3, 0x8

    iget-object v0, v0, LQt2;->a:LMt2;

    invoke-virtual {v0, v3}, LMt2;->q(I)Z

    move-result v0

    if-ne v0, v2, :cond_0

    move v1, v2

    :cond_0
    iput-boolean v1, p0, LjG0;->a:Z

    new-instance v0, Landroid/os/CancellationSignal;

    invoke-direct {v0}, Landroid/os/CancellationSignal;-><init>()V

    iput-object v0, p0, LjG0;->c:Ljava/lang/Object;

    iput-object p2, p0, LjG0;->d:Ljava/lang/Object;

    sput-boolean v2, LGa2;->k:Z

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1e

    if-lt p2, v0, :cond_1

    invoke-static {p1}, Lun2;->c(Landroid/view/View;)LWt2;

    move-result-object p1

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    :goto_0
    instance-of v0, p2, Landroid/content/ContextWrapper;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    instance-of v0, p2, Landroid/app/Activity;

    if-eqz v0, :cond_3

    check-cast p2, Landroid/app/Activity;

    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p2

    if-eqz p2, :cond_2

    new-instance v0, LWt2;

    invoke-direct {v0, p2, p1}, LWt2;-><init>(Landroid/view/Window;Landroid/view/View;)V

    move-object p1, v0

    goto :goto_1

    :cond_2
    move-object p1, v1

    goto :goto_1

    :cond_3
    check-cast p2, Landroid/content/ContextWrapper;

    invoke-virtual {p2}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p2

    goto :goto_0

    :goto_1
    if-eqz p1, :cond_4

    sget-object p2, LkG0;->a:Landroid/view/animation/LinearInterpolator;

    iget-object v0, p0, LjG0;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/CancellationSignal;

    iget-object v1, p0, LjG0;->e:Ljava/lang/Object;

    check-cast v1, Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LiG0;

    iget-object p1, p1, LWt2;->a:LVt2;

    invoke-virtual {p1, p2, v0, v1}, LVt2;->c(Landroid/view/animation/LinearInterpolator;Landroid/os/CancellationSignal;LiG0;)V

    :cond_4
    return-void

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Animation in progress. Can not start a new request to controlWindowInsetsAnimation()"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public a(J)V
    .locals 1

    iget-object v0, p0, LjG0;->e:Ljava/lang/Object;

    check-cast v0, Lio/sentry/logger/b;

    invoke-interface {v0, p1, p2}, Lio/sentry/logger/b;->a(J)V

    iget-object v0, p0, LjG0;->f:Ljava/lang/Object;

    check-cast v0, Lio/sentry/metrics/a;

    invoke-interface {v0, p1, p2}, Lio/sentry/metrics/a;->a(J)V

    iget-object v0, p0, LjG0;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/transport/g;

    invoke-interface {v0, p1, p2}, Lio/sentry/transport/g;->a(J)V

    return-void
.end method

.method public b(Z)V
    .locals 7

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Object;

    const-string v5, "Closing SentryClient."

    invoke-interface {v1, v2, v5, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    if-eqz p1, :cond_0

    const-wide/16 v1, 0x0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-virtual {v0}, Lio/sentry/U2;->getShutdownTimeoutMillis()J

    move-result-wide v1

    :goto_0
    invoke-virtual {p0, v1, v2}, LjG0;->a(J)V

    iget-object v1, p0, LjG0;->e:Ljava/lang/Object;

    check-cast v1, Lio/sentry/logger/b;

    invoke-interface {v1, p1}, Lio/sentry/logger/b;->b(Z)V

    iget-object v1, p0, LjG0;->f:Ljava/lang/Object;

    check-cast v1, Lio/sentry/metrics/a;

    invoke-interface {v1, p1}, Lio/sentry/metrics/a;->b(Z)V

    iget-object v1, p0, LjG0;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/transport/g;

    invoke-interface {v1, p1}, Lio/sentry/transport/g;->b(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Failed to close the connection to the Sentry Server."

    invoke-interface {v1, v2, v4, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    invoke-virtual {v0}, Lio/sentry/U2;->getEventProcessors()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/F;

    instance-of v2, v1, Ljava/io/Closeable;

    if-eqz v2, :cond_1

    :try_start_1
    move-object v2, v1

    check-cast v2, Ljava/io/Closeable;

    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception v2

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v5, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v6, "Failed to close the event processor {}."

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v4, v5, v6, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    iput-boolean v3, p0, LjG0;->a:Z

    return-void
.end method

.method public c(Lio/sentry/W2;Lio/sentry/f0;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 9

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {}, Lio/sentry/util/n;->b()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1

    :cond_0
    invoke-virtual {p0, p1, p3}, LjG0;->F(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v1

    if-eqz v1, :cond_9

    iget-object v1, p1, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    iget-object v2, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    if-nez v1, :cond_1

    invoke-interface {p2}, Lio/sentry/f0;->a()Lio/sentry/protocol/r;

    move-result-object v1

    iput-object v1, p1, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    :cond_1
    iget-object v1, p1, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    if-nez v1, :cond_2

    invoke-interface {p2}, Lio/sentry/f0;->C()Lio/sentry/protocol/I;

    move-result-object v1

    iput-object v1, p1, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    :cond_2
    iget-object v1, p1, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    if-nez v1, :cond_3

    invoke-interface {p2}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {p1, v1}, Lio/sentry/Y1;->c(Ljava/util/Map;)V

    goto :goto_1

    :cond_3
    invoke-interface {p2}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    iget-object v4, p1, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    iget-object v4, p1, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_5
    :goto_1
    new-instance v1, Lio/sentry/protocol/e;

    invoke-interface {p2}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object v3

    invoke-direct {v1, v3}, Lio/sentry/protocol/e;-><init>(Lio/sentry/protocol/e;)V

    iget-object v1, v1, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v4}, Lio/sentry/protocol/e;->b(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3, v4}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_2

    :cond_7
    invoke-interface {p2}, Lio/sentry/f0;->c()Lio/sentry/p0;

    move-result-object v1

    invoke-virtual {v2}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v3

    if-nez v3, :cond_9

    if-nez v1, :cond_8

    invoke-interface {p2}, Lio/sentry/f0;->L()LyQ;

    move-result-object v1

    invoke-static {v1}, Lio/sentry/p3;->b(LyQ;)Lio/sentry/p3;

    move-result-object v1

    invoke-virtual {v2, v1}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    goto :goto_3

    :cond_8
    invoke-interface {v1}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v1

    invoke-virtual {v2, v1}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    :cond_9
    :goto_3
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object v3, p1, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "Capturing session replay: %s"

    invoke-interface {v1, v2, v4, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iget-object v2, p1, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    if-eqz v2, :cond_a

    move-object v1, v2

    :cond_a
    invoke-virtual {v0}, Lio/sentry/U2;->getEventProcessors()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/F;

    :try_start_0
    invoke-interface {v3, p1, p3}, Lio/sentry/F;->c(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/W2;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v4

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    sget-object v6, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    const-string v8, "An exception occurred while processing replay event by processor: %s"

    invoke-interface {v5, v6, v4, v8, v7}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_4
    if-nez p1, :cond_b

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v5, "Replay event was dropped by a processor: %s"

    invoke-interface {v2, v4, v5, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v2

    sget-object v3, Lio/sentry/clientreport/d;->EVENT_PROCESSOR:Lio/sentry/clientreport/d;

    sget-object v4, Lio/sentry/p;->Replay:Lio/sentry/p;

    invoke-interface {v2, v3, v4}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    :cond_c
    if-eqz p1, :cond_d

    invoke-virtual {v0}, Lio/sentry/U2;->getBeforeSendReplay()Lio/sentry/I2;

    :cond_d
    if-nez p1, :cond_e

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1

    :cond_e
    const/4 v2, 0x0

    :try_start_1
    invoke-virtual {p0, p2, p3, p1, v2}, LjG0;->u(Lio/sentry/f0;Lio/sentry/L;Lio/sentry/Y1;Ljava/lang/String;)Lio/sentry/n3;

    move-result-object p2

    const-class v2, Lio/sentry/hints/b;

    const-string v3, "sentry:typeCheckHint"

    invoke-virtual {p3, v3}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, p3, Lio/sentry/L;->h:Lio/sentry/C1;

    invoke-virtual {p0, p1, v3, p2, v2}, LjG0;->r(Lio/sentry/W2;Lio/sentry/C1;Lio/sentry/n3;Z)Lio/sentry/internal/debugmeta/c;

    move-result-object p1

    invoke-virtual {p3}, Lio/sentry/L;->a()V

    iget-object p2, p0, LjG0;->c:Ljava/lang/Object;

    check-cast p2, Lio/sentry/transport/g;

    invoke-interface {p2, p1, p3}, Lio/sentry/transport/g;->Y(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_5

    :catch_0
    move-exception p1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v0, "Capturing event %s failed."

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p2, p3, p1, v0, v1}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    :goto_5
    return-object v1
.end method

.method public d()Z
    .locals 1

    iget-object v0, p0, LjG0;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/transport/g;

    invoke-interface {v0}, Lio/sentry/transport/g;->d()Z

    move-result v0

    return v0
.end method

.method public e(Lio/sentry/v2;Lio/sentry/f0;)V
    .locals 2

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {}, Lio/sentry/util/n;->b()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p2}, Lio/sentry/f0;->W()Ljava/util/List;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, LjG0;->z(Lio/sentry/v2;Ljava/util/List;)Lio/sentry/v2;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lio/sentry/U2;->getEventProcessors()Ljava/util/List;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, LjG0;->z(Lio/sentry/v2;Ljava/util/List;)Lio/sentry/v2;

    move-result-object p1

    if-nez p1, :cond_2

    :goto_0
    return-void

    :cond_2
    invoke-virtual {v0}, Lio/sentry/U2;->getLogs()Lio/sentry/M2;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p0, LjG0;->e:Ljava/lang/Object;

    check-cast p2, Lio/sentry/logger/b;

    invoke-interface {p2, p1}, Lio/sentry/logger/b;->d(Lio/sentry/v2;)V

    return-void
.end method

.method public f()Lio/sentry/transport/p;
    .locals 1

    iget-object v0, p0, LjG0;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/transport/g;

    invoke-interface {v0}, Lio/sentry/transport/g;->f()Lio/sentry/transport/p;

    move-result-object v0

    return-object v0
.end method

.method public g(Lio/sentry/protocol/F;Lio/sentry/n3;Lio/sentry/f0;Lio/sentry/L;Lio/sentry/x1;)Lio/sentry/protocol/w;
    .locals 10

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {}, Lio/sentry/util/n;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1

    :cond_0
    if-nez p4, :cond_1

    new-instance p4, Lio/sentry/L;

    invoke-direct {p4}, Lio/sentry/L;-><init>()V

    :cond_1
    invoke-virtual {p0, p1, p4}, LjG0;->F(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p3}, Lio/sentry/f0;->Q()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v2, p4, Lio/sentry/L;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_2
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object v3, p1, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "Capturing transaction: %s"

    invoke-interface {v0, v2, v4, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getIgnoredTransactions()Ljava/util/List;

    move-result-object v0

    iget-object v2, p1, Lio/sentry/protocol/F;->p:Ljava/lang/String;

    const/4 v3, 0x0

    if-nez v2, :cond_3

    goto/16 :goto_2

    :cond_3
    if-eqz v0, :cond_9

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_2

    :cond_4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/J;

    iget-object v5, v5, Lio/sentry/J;->a:Ljava/lang/String;

    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_5

    goto :goto_1

    :cond_6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :catchall_0
    :cond_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/J;

    :try_start_0
    iget-object v4, v4, Lio/sentry/J;->b:Ljava/util/regex/Pattern;

    if-nez v4, :cond_8

    move v4, v3

    goto :goto_0

    :cond_8
    invoke-virtual {v4, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    if-eqz v4, :cond_7

    :goto_1
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object p4, p1, Lio/sentry/protocol/F;->p:Ljava/lang/String;

    filled-new-array {p4}, [Ljava/lang/Object;

    move-result-object p4

    const-string p5, "Transaction was dropped as transaction name %s is ignored"

    invoke-interface {p2, p3, p5, p4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p2

    sget-object p3, Lio/sentry/clientreport/d;->EVENT_PROCESSOR:Lio/sentry/clientreport/d;

    sget-object p4, Lio/sentry/p;->Transaction:Lio/sentry/p;

    invoke-interface {p2, p3, p4}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p2

    sget-object p4, Lio/sentry/p;->Span:Lio/sentry/p;

    iget-object p1, p1, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    int-to-long v0, p1

    invoke-interface {p2, p3, p4, v0, v1}, Lio/sentry/clientreport/f;->g(Lio/sentry/clientreport/d;Lio/sentry/p;J)V

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1

    :cond_9
    :goto_2
    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iget-object v2, p1, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    if-eqz v2, :cond_a

    goto :goto_3

    :cond_a
    move-object v2, v0

    :goto_3
    invoke-virtual {p0, p1, p4}, LjG0;->F(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v4

    if-eqz v4, :cond_b

    const-string v4, "sentry:typeCheckHint"

    invoke-virtual {p4, v4}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    const-class v5, Lio/sentry/hints/d;

    invoke-virtual {v5, v4}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {p0, p1, p3, v4}, LjG0;->n(Lio/sentry/Y1;Lio/sentry/f0;Z)V

    invoke-interface {p3}, Lio/sentry/f0;->W()Ljava/util/List;

    move-result-object p3

    invoke-virtual {p0, p1, p4, p3}, LjG0;->A(Lio/sentry/protocol/F;Lio/sentry/L;Ljava/util/List;)Lio/sentry/protocol/F;

    move-result-object p1

    if-nez p1, :cond_b

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p3

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "Transaction was dropped by applyScope"

    new-array v6, v3, [Ljava/lang/Object;

    invoke-interface {p3, v4, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_b
    if-eqz p1, :cond_c

    invoke-virtual {v1}, Lio/sentry/U2;->getEventProcessors()Ljava/util/List;

    move-result-object p3

    invoke-virtual {p0, p1, p4, p3}, LjG0;->A(Lio/sentry/protocol/F;Lio/sentry/L;Ljava/util/List;)Lio/sentry/protocol/F;

    move-result-object p1

    :cond_c
    move-object v5, p1

    if-nez v5, :cond_d

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p3, "Transaction was dropped by Event processors."

    new-array p4, v3, [Ljava/lang/Object;

    invoke-interface {p1, p2, p3, p4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v0

    :cond_d
    iget-object p1, v5, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p3

    invoke-virtual {v1}, Lio/sentry/U2;->getBeforeSendTransaction()Lio/sentry/J2;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-ge p1, p3, :cond_e

    sub-int/2addr p3, p1

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "%d spans were dropped by beforeSendTransaction."

    invoke-interface {p1, v0, v4, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p1

    sget-object v0, Lio/sentry/clientreport/d;->BEFORE_SEND:Lio/sentry/clientreport/d;

    sget-object v3, Lio/sentry/p;->Span:Lio/sentry/p;

    int-to-long v6, p3

    invoke-interface {p1, v0, v3, v6, v7}, Lio/sentry/clientreport/f;->g(Lio/sentry/clientreport/d;Lio/sentry/p;J)V

    :cond_e
    :try_start_1
    invoke-static {p4}, LjG0;->s(Lio/sentry/L;)Ljava/util/ArrayList;

    move-result-object p1

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_7
    .catch Lio/sentry/exception/SentryEnvelopeException; {:try_start_1 .. :try_end_1} :catch_6

    :goto_4
    :try_start_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Lio/sentry/exception/SentryEnvelopeException; {:try_start_2 .. :try_end_2} :catch_4

    if-eqz p3, :cond_f

    :try_start_3
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lio/sentry/a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Lio/sentry/exception/SentryEnvelopeException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_4

    :catch_0
    move-exception v0

    goto :goto_7

    :goto_5
    move-object v4, p0

    goto :goto_9

    :catch_1
    move-exception v0

    goto :goto_7

    :cond_f
    const/4 v7, 0x0

    move-object v4, p0

    move-object v8, p2

    move-object v9, p5

    :try_start_4
    invoke-virtual/range {v4 .. v9}, LjG0;->o(Lio/sentry/Y1;Ljava/util/ArrayList;Lio/sentry/f3;Lio/sentry/n3;Lio/sentry/x1;)Lio/sentry/internal/debugmeta/c;

    move-result-object p1

    invoke-virtual {p4}, Lio/sentry/L;->a()V

    if-eqz p1, :cond_10

    invoke-virtual {p0, p1, p4}, LjG0;->C(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object v2
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Lio/sentry/exception/SentryEnvelopeException; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_a

    :catch_2
    move-exception v0

    :goto_6
    move-object p1, v0

    goto :goto_9

    :catch_3
    move-exception v0

    goto :goto_6

    :catch_4
    move-exception v0

    :goto_7
    move-object p1, v0

    goto :goto_5

    :catch_5
    move-exception v0

    goto :goto_7

    :catch_6
    move-exception v0

    :goto_8
    move-object v4, p0

    goto :goto_6

    :catch_7
    move-exception v0

    goto :goto_8

    :goto_9
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p4, "Capturing transaction %s failed."

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object p5

    invoke-interface {p2, p3, p1, p4, p5}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    :cond_10
    :goto_a
    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v2, p1}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_12

    iget-object p1, v5, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {p1}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object p1

    if-eqz p1, :cond_11

    invoke-virtual {v1}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object p2

    iget-object p1, p1, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-interface {p2, p1}, Lio/sentry/A1;->D(Lio/sentry/protocol/w;)V

    :cond_11
    iget-object p1, v5, Lio/sentry/protocol/F;->p:Ljava/lang/String;

    if-eqz p1, :cond_12

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_12

    invoke-virtual {v1}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object p2

    invoke-interface {p2, p1}, Lio/sentry/A1;->H(Ljava/lang/String;)V

    :cond_12
    return-object v2
.end method

.method public h(Lio/sentry/f3;Lio/sentry/L;)V
    .locals 4

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    const-string v1, "Session is required."

    invoke-static {p1, v1}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p1, Lio/sentry/f3;->m:Ljava/lang/String;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-virtual {v0}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v1

    invoke-virtual {v0}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v2

    const-string v3, "Serializer is required."

    invoke-static {v1, v3}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lio/sentry/internal/debugmeta/c;

    invoke-static {v1, p1}, Lio/sentry/i2;->e(Lio/sentry/n0;Lio/sentry/f3;)Lio/sentry/i2;

    move-result-object p1

    const/4 v1, 0x0

    invoke-direct {v3, v1, v2, p1}, Lio/sentry/internal/debugmeta/c;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/u;Lio/sentry/i2;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {p0, v3, p2}, LjG0;->i(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v1, "Failed to capture session."

    invoke-interface {p2, v0, v1, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_1
    :goto_0
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "Sessions can\'t be captured without setting a release."

    invoke-interface {p1, p2, v1, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public i(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 2

    :try_start_0
    invoke-virtual {p2}, Lio/sentry/L;->a()V

    invoke-virtual {p0, p1, p2}, LjG0;->C(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    iget-object p2, p0, LjG0;->b:Ljava/lang/Object;

    check-cast p2, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v1, "Failed to capture envelope."

    invoke-interface {p2, v0, v1, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public isEnabled()Z
    .locals 1

    iget-boolean v0, p0, LjG0;->a:Z

    return v0
.end method

.method public j(Lio/sentry/protocol/k;Lio/sentry/L;Lio/sentry/f0;)Lio/sentry/protocol/w;
    .locals 11

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {}, Lio/sentry/util/n;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1

    :cond_0
    new-instance v0, Lio/sentry/k2;

    invoke-direct {v0}, Lio/sentry/k2;-><init>()V

    const-string v2, "feedback"

    iget-object v3, v0, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {v3, p1, v2}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iget-object v2, p1, Lio/sentry/protocol/k;->f:Ljava/lang/String;

    if-nez v2, :cond_1

    invoke-interface {p3}, Lio/sentry/f0;->getScreen()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p1, Lio/sentry/protocol/k;->f:Ljava/lang/String;

    :cond_1
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object v5, v0, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const-string v6, "Capturing feedback: %s"

    invoke-interface {v2, v4, v6, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0, v0, p2}, LjG0;->F(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v2

    const/4 v4, 0x0

    if-eqz v2, :cond_a

    iget-object v2, v0, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    if-nez v2, :cond_2

    invoke-interface {p3}, Lio/sentry/f0;->C()Lio/sentry/protocol/I;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    :cond_2
    iget-object v2, v0, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    if-nez v2, :cond_3

    invoke-interface {p3}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v0, v2}, Lio/sentry/Y1;->c(Ljava/util/Map;)V

    goto :goto_1

    :cond_3
    invoke-interface {p3}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    iget-object v6, v0, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    iget-object v6, v0, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-interface {v6, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_5
    :goto_1
    new-instance v2, Lio/sentry/protocol/e;

    invoke-interface {p3}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object v5

    invoke-direct {v2, v5}, Lio/sentry/protocol/e;-><init>(Lio/sentry/protocol/e;)V

    iget-object v2, v2, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_6
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v3, v6}, Lio/sentry/protocol/e;->b(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_6

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v3, v5, v6}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_2

    :cond_7
    invoke-interface {p3}, Lio/sentry/f0;->c()Lio/sentry/p0;

    move-result-object v2

    invoke-virtual {v3}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v5

    if-nez v5, :cond_9

    if-nez v2, :cond_8

    invoke-interface {p3}, Lio/sentry/f0;->L()LyQ;

    move-result-object v2

    invoke-static {v2}, Lio/sentry/p3;->b(LyQ;)Lio/sentry/p3;

    move-result-object v2

    invoke-virtual {v3, v2}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    goto :goto_3

    :cond_8
    invoke-interface {v2}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v2

    invoke-virtual {v3, v2}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    :cond_9
    :goto_3
    invoke-interface {p3}, Lio/sentry/f0;->W()Ljava/util/List;

    move-result-object v2

    invoke-virtual {p0, v0, p2, v2}, LjG0;->y(Lio/sentry/k2;Lio/sentry/L;Ljava/util/List;)Lio/sentry/k2;

    move-result-object v0

    if-nez v0, :cond_a

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p3, "Feedback was dropped by applyScope"

    new-array v0, v4, [Ljava/lang/Object;

    invoke-interface {p1, p2, p3, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1

    :cond_a
    invoke-virtual {v1}, Lio/sentry/U2;->getEventProcessors()Ljava/util/List;

    move-result-object v2

    invoke-virtual {p0, v0, p2, v2}, LjG0;->y(Lio/sentry/k2;Lio/sentry/L;Ljava/util/List;)Lio/sentry/k2;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-virtual {v1}, Lio/sentry/U2;->getBeforeSendFeedback()Lio/sentry/H2;

    move-result-object v2

    if-eqz v2, :cond_c

    :try_start_0
    invoke-static {}, Lio/sentry/util/n;->a()Lio/sentry/util/m;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    check-cast v2, Lcl2;

    invoke-virtual {v2, v0, p2}, Lcl2;->b(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v3, :cond_c

    :try_start_2
    invoke-virtual {v3}, Lio/sentry/util/m;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    goto :goto_5

    :catchall_1
    move-exception v0

    move-object v2, v0

    if-eqz v3, :cond_b

    :try_start_3
    invoke-virtual {v3}, Lio/sentry/util/m;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v0

    :try_start_4
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_b
    :goto_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_5
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "The BeforeSendFeedback callback threw an exception."

    invoke-interface {v2, v3, v5, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :cond_c
    :goto_6
    if-nez v0, :cond_d

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "Event was dropped by beforeSend"

    new-array v4, v4, [Ljava/lang/Object;

    invoke-interface {v2, v3, v5, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v2

    sget-object v3, Lio/sentry/clientreport/d;->BEFORE_SEND:Lio/sentry/clientreport/d;

    sget-object v4, Lio/sentry/p;->Feedback:Lio/sentry/p;

    invoke-interface {v2, v3, v4}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    :cond_d
    move-object v6, v0

    if-nez v6, :cond_e

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1

    :cond_e
    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iget-object v2, v6, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    if-eqz v2, :cond_f

    goto :goto_7

    :cond_f
    move-object v2, v0

    :goto_7
    iget-object v3, p1, Lio/sentry/protocol/k;->e:Lio/sentry/protocol/w;

    if-nez v3, :cond_11

    invoke-interface {p3}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object v3

    invoke-virtual {v1}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object v4

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v4, v5}, Lio/sentry/A1;->C(Ljava/lang/Boolean;)Lio/sentry/protocol/w;

    move-result-object v4

    invoke-virtual {v4, v0}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10

    move-object v3, v4

    :cond_10
    invoke-virtual {v3, v0}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    iput-object v3, p1, Lio/sentry/protocol/k;->e:Lio/sentry/protocol/w;

    :cond_11
    :try_start_5
    iget-object p1, v6, Lio/sentry/k2;->v:Ljava/lang/String;

    invoke-virtual {p0, p3, p2, v6, p1}, LjG0;->u(Lio/sentry/f0;Lio/sentry/L;Lio/sentry/Y1;Ljava/lang/String;)Lio/sentry/n3;

    move-result-object v9

    invoke-static {p2}, LjG0;->s(Lio/sentry/L;)Ljava/util/ArrayList;

    move-result-object v7
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Lio/sentry/exception/SentryEnvelopeException; {:try_start_5 .. :try_end_5} :catch_2

    const/4 v8, 0x0

    const/4 v10, 0x0

    move-object v5, p0

    :try_start_6
    invoke-virtual/range {v5 .. v10}, LjG0;->o(Lio/sentry/Y1;Ljava/util/ArrayList;Lio/sentry/f3;Lio/sentry/n3;Lio/sentry/x1;)Lio/sentry/internal/debugmeta/c;

    move-result-object p1

    invoke-virtual {p2}, Lio/sentry/L;->a()V

    if-eqz p1, :cond_12

    invoke-virtual {p0, p1, p2}, LjG0;->C(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object v2
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Lio/sentry/exception/SentryEnvelopeException; {:try_start_6 .. :try_end_6} :catch_0

    goto :goto_b

    :catch_0
    move-exception v0

    :goto_8
    move-object p1, v0

    goto :goto_a

    :catch_1
    move-exception v0

    goto :goto_8

    :catch_2
    move-exception v0

    :goto_9
    move-object v5, p0

    goto :goto_8

    :catch_3
    move-exception v0

    goto :goto_9

    :goto_a
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v0, "Capturing feedback %s failed."

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p2, p3, p1, v0, v1}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    :cond_12
    :goto_b
    return-object v2
.end method

.method public k(Lio/sentry/u1;)Lio/sentry/protocol/w;
    .locals 6

    const-string v0, "profileChunk is required."

    invoke-static {p1, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object v3, p1, Lio/sentry/u1;->c:Lio/sentry/protocol/w;

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "Capturing profile chunk: %s"

    invoke-interface {v1, v2, v4, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v1, p1, Lio/sentry/u1;->c:Lio/sentry/protocol/w;

    iget-object v2, p1, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    invoke-static {v2, v0}, Lio/sentry/protocol/f;->a(Lio/sentry/protocol/f;Lio/sentry/U2;)Lio/sentry/protocol/f;

    move-result-object v2

    if-eqz v2, :cond_0

    iput-object v2, p1, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    :cond_0
    :try_start_0
    const-string v2, "application/x-perfetto-trace"

    iget-object v3, p1, Lio/sentry/u1;->k:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v2

    invoke-static {p1, v2}, Lio/sentry/i2;->c(Lio/sentry/u1;Lio/sentry/n0;)Lio/sentry/i2;

    move-result-object p1

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v2

    invoke-virtual {v0}, Lio/sentry/U2;->getProfilerConverter()Lio/sentry/e0;

    move-result-object v3

    invoke-static {p1, v2, v3}, Lio/sentry/i2;->d(Lio/sentry/u1;Lio/sentry/n0;Lio/sentry/e0;)Lio/sentry/i2;

    move-result-object p1

    :goto_0
    new-instance v2, Lio/sentry/internal/debugmeta/c;

    new-instance v3, Lio/sentry/d2;

    invoke-virtual {v0}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v4

    const/4 v5, 0x0

    invoke-direct {v3, v1, v4, v5}, Lio/sentry/d2;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/u;Lio/sentry/n3;)V

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-direct {v2, v3, p1}, Lio/sentry/internal/debugmeta/c;-><init>(Lio/sentry/d2;Ljava/util/List;)V

    invoke-virtual {p0, v2, v5}, LjG0;->C(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lio/sentry/exception/SentryEnvelopeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :goto_1
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Capturing profile chunk %s failed."

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v2, p1, v3, v1}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public l(Lio/sentry/k2;Lio/sentry/f0;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v7, p2

    iget-object v2, v1, LjG0;->b:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {}, Lio/sentry/util/n;->b()Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object v0

    :cond_0
    if-nez p3, :cond_1

    new-instance v2, Lio/sentry/L;

    invoke-direct {v2}, Lio/sentry/L;-><init>()V

    move-object v9, v2

    goto :goto_0

    :cond_1
    move-object/from16 v9, p3

    :goto_0
    invoke-virtual {v1, v0, v9}, LjG0;->F(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v2

    const-class v3, Lio/sentry/hints/d;

    const-string v10, "sentry:typeCheckHint"

    if-eqz v2, :cond_2

    invoke-virtual {v9, v10}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    if-eqz v7, :cond_2

    invoke-interface {v7}, Lio/sentry/f0;->Q()Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_2

    iget-object v4, v9, Lio/sentry/L;->b:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_2
    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object v5, v0, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const-string v6, "Capturing event: %s"

    invoke-interface {v2, v4, v6, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Lio/sentry/Y1;->a()Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-virtual {v8}, Lio/sentry/U2;->getIgnoredExceptionsForType()Ljava/util/Set;

    move-result-object v5

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "Event was dropped as the exception %s is ignored"

    invoke-interface {v0, v4, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v8}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v0

    sget-object v2, Lio/sentry/clientreport/d;->EVENT_PROCESSOR:Lio/sentry/clientreport/d;

    sget-object v3, Lio/sentry/p;->Error:Lio/sentry/p;

    invoke-interface {v0, v2, v3}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object v0

    :cond_3
    invoke-virtual {v8}, Lio/sentry/U2;->getIgnoredErrors()Ljava/util/List;

    move-result-object v2

    const/4 v11, 0x0

    if-eqz v2, :cond_d

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_4

    goto/16 :goto_3

    :cond_4
    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    iget-object v5, v0, Lio/sentry/k2;->q:Lio/sentry/protocol/p;

    if-eqz v5, :cond_6

    iget-object v6, v5, Lio/sentry/protocol/p;->b:Ljava/lang/String;

    if-eqz v6, :cond_5

    invoke-virtual {v4, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_5
    iget-object v5, v5, Lio/sentry/protocol/p;->a:Ljava/lang/String;

    if-eqz v5, :cond_6

    invoke-virtual {v4, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_6
    invoke-virtual {v0}, Lio/sentry/Y1;->a()Ljava/lang/Throwable;

    move-result-object v5

    if-eqz v5, :cond_7

    invoke-virtual {v5}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_7
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_8
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/J;

    iget-object v6, v6, Lio/sentry/J;->a:Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    goto :goto_2

    :cond_9
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/J;

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_b
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_a

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    iget-object v13, v5, Lio/sentry/J;->b:Ljava/util/regex/Pattern;

    if-nez v13, :cond_c

    move v12, v11

    goto :goto_1

    :cond_c
    invoke-virtual {v13, v12}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v12

    invoke-virtual {v12}, Ljava/util/regex/Matcher;->matches()Z

    move-result v12

    :goto_1
    if-eqz v12, :cond_b

    :goto_2
    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object v0, v0, Lio/sentry/k2;->q:Lio/sentry/protocol/p;

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v4, "Event was dropped as it matched a string/pattern in ignoredErrors"

    invoke-interface {v2, v3, v4, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v8}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v0

    sget-object v2, Lio/sentry/clientreport/d;->EVENT_PROCESSOR:Lio/sentry/clientreport/d;

    sget-object v3, Lio/sentry/p;->Error:Lio/sentry/p;

    invoke-interface {v0, v2, v3}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object v0

    :cond_d
    :goto_3
    invoke-virtual {v1, v0, v9}, LjG0;->F(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v2

    const/4 v12, 0x0

    if-eqz v2, :cond_16

    if-eqz v7, :cond_15

    invoke-virtual {v9, v10}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1, v0, v7, v2}, LjG0;->n(Lio/sentry/Y1;Lio/sentry/f0;Z)V

    iget-object v2, v0, Lio/sentry/k2;->v:Ljava/lang/String;

    iget-object v4, v0, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    if-nez v2, :cond_e

    invoke-interface {v7}, Lio/sentry/f0;->D()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/k2;->v:Ljava/lang/String;

    :cond_e
    iget-object v2, v0, Lio/sentry/k2;->w:Ljava/util/List;

    if-nez v2, :cond_10

    invoke-interface {v7}, Lio/sentry/f0;->B()Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_f

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_4

    :cond_f
    move-object v5, v12

    :goto_4
    iput-object v5, v0, Lio/sentry/k2;->w:Ljava/util/List;

    :cond_10
    invoke-interface {v7}, Lio/sentry/f0;->J()Lio/sentry/t2;

    move-result-object v2

    if-eqz v2, :cond_11

    invoke-interface {v7}, Lio/sentry/f0;->J()Lio/sentry/t2;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/k2;->u:Lio/sentry/t2;

    :cond_11
    invoke-interface {v7}, Lio/sentry/f0;->c()Lio/sentry/p0;

    move-result-object v2

    invoke-virtual {v4}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v5

    if-nez v5, :cond_13

    if-nez v2, :cond_12

    invoke-interface {v7}, Lio/sentry/f0;->L()LyQ;

    move-result-object v2

    invoke-static {v2}, Lio/sentry/p3;->b(LyQ;)Lio/sentry/p3;

    move-result-object v2

    invoke-virtual {v4, v2}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    goto :goto_5

    :cond_12
    invoke-interface {v2}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v2

    invoke-virtual {v4, v2}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    :cond_13
    :goto_5
    invoke-virtual {v4}, Lio/sentry/protocol/e;->g()Lio/sentry/protocol/j;

    move-result-object v2

    if-nez v2, :cond_14

    invoke-interface {v7}, Lio/sentry/f0;->getFeatureFlags()Lio/sentry/protocol/j;

    move-result-object v2

    if-eqz v2, :cond_14

    invoke-virtual {v4, v2}, Lio/sentry/protocol/e;->r(Lio/sentry/protocol/j;)V

    :cond_14
    invoke-interface {v7}, Lio/sentry/f0;->W()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v1, v0, v9, v2}, LjG0;->x(Lio/sentry/k2;Lio/sentry/L;Ljava/util/List;)Lio/sentry/k2;

    move-result-object v0

    :cond_15
    if-nez v0, :cond_16

    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Event was dropped by applyScope"

    new-array v4, v11, [Ljava/lang/Object;

    invoke-interface {v0, v2, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object v0

    :cond_16
    invoke-virtual {v8}, Lio/sentry/U2;->getEventProcessors()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v1, v0, v9, v2}, LjG0;->x(Lio/sentry/k2;Lio/sentry/L;Ljava/util/List;)Lio/sentry/k2;

    move-result-object v0

    if-eqz v0, :cond_19

    invoke-virtual {v8}, Lio/sentry/U2;->getBeforeSend()Lio/sentry/H2;

    move-result-object v2

    if-eqz v2, :cond_18

    :try_start_0
    invoke-static {}, Lio/sentry/util/n;->a()Lio/sentry/util/m;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    check-cast v2, Lcl2;

    invoke-virtual {v2, v0, v9}, Lcl2;->b(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v4, :cond_18

    :try_start_2
    invoke-virtual {v4}, Lio/sentry/util/m;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_8

    :catchall_0
    move-exception v0

    goto :goto_7

    :catchall_1
    move-exception v0

    move-object v2, v0

    if-eqz v4, :cond_17

    :try_start_3
    invoke-virtual {v4}, Lio/sentry/util/m;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_6

    :catchall_2
    move-exception v0

    :try_start_4
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_17
    :goto_6
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_7
    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "The BeforeSend callback threw an exception. It will be added as breadcrumb and continue."

    invoke-interface {v2, v4, v5, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object v0, v12

    :cond_18
    :goto_8
    if-nez v0, :cond_19

    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "Event was dropped by beforeSend"

    new-array v6, v11, [Ljava/lang/Object;

    invoke-interface {v2, v4, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v8}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v2

    sget-object v4, Lio/sentry/clientreport/d;->BEFORE_SEND:Lio/sentry/clientreport/d;

    sget-object v5, Lio/sentry/p;->Error:Lio/sentry/p;

    invoke-interface {v2, v4, v5}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    :cond_19
    move-object v2, v0

    if-eqz v2, :cond_1e

    :try_start_5
    invoke-virtual {v8}, Lio/sentry/U2;->isEnableEventSizeLimiting()Z

    move-result v0

    if-nez v0, :cond_1a

    goto :goto_9

    :cond_1a
    invoke-static {v2, v8}, Lio/sentry/util/b;->n(Lio/sentry/k2;Lio/sentry/android/core/SentryAndroidOptions;)Z

    move-result v0

    if-eqz v0, :cond_1b

    goto :goto_9

    :cond_1b
    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v5, "Event %s exceeds %d bytes limit. Reducing size by dropping fields."

    iget-object v6, v2, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    const-wide/32 v13, 0x100000

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v13

    filled-new-array {v6, v13}, [Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v0, v4, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v8}, Lio/sentry/U2;->getOnOversizedEvent()Lio/sentry/P2;

    iget-object v0, v2, Lio/sentry/Y1;->m:Ljava/util/List;

    if-eqz v0, :cond_1c

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1c

    iput-object v12, v2, Lio/sentry/Y1;->m:Ljava/util/List;

    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "Removed breadcrumbs to reduce size of event %s"

    iget-object v6, v2, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v0, v4, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1c
    invoke-static {v2, v8}, Lio/sentry/util/b;->n(Lio/sentry/k2;Lio/sentry/android/core/SentryAndroidOptions;)Z

    move-result v0

    if-eqz v0, :cond_1d

    goto :goto_9

    :cond_1d
    invoke-static {v2, v8}, Lio/sentry/util/b;->x(Lio/sentry/k2;Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-static {v2, v8}, Lio/sentry/util/b;->n(Lio/sentry/k2;Lio/sentry/android/core/SentryAndroidOptions;)Z

    move-result v0

    if-nez v0, :cond_1e

    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Event %s still exceeds size limit after reducing all fields. Event may be rejected by server."

    iget-object v6, v2, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v0, v4, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_9

    :catchall_3
    move-exception v0

    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v6, "An error occurred while limiting event size. Event will be sent as-is."

    invoke-interface {v4, v5, v6, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1e
    :goto_9
    if-nez v2, :cond_1f

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object v0

    :cond_1f
    if-eqz v7, :cond_20

    new-instance v0, Lio/sentry/B0;

    const/4 v4, 0x3

    invoke-direct {v0, v4}, Lio/sentry/B0;-><init>(I)V

    invoke-interface {v7, v0}, Lio/sentry/f0;->v(Lio/sentry/E1;)Lio/sentry/f3;

    move-result-object v0

    goto :goto_a

    :cond_20
    move-object v0, v12

    :goto_a
    const/4 v4, 0x1

    if-eqz v0, :cond_23

    iget-object v5, v0, Lio/sentry/f3;->g:Lio/sentry/e3;

    sget-object v6, Lio/sentry/e3;->Ok:Lio/sentry/e3;

    if-eq v5, v6, :cond_21

    move v5, v4

    goto :goto_b

    :cond_21
    move v5, v11

    :goto_b
    if-nez v5, :cond_22

    goto :goto_d

    :cond_22
    :goto_c
    move-object v5, v12

    goto :goto_e

    :cond_23
    :goto_d
    invoke-static {v9}, Lio/sentry/util/b;->v(Lio/sentry/L;)Z

    move-result v5

    if-eqz v5, :cond_22

    if-eqz v7, :cond_24

    new-instance v5, LX5;

    const/16 v6, 0x14

    invoke-direct {v5, v1, v2, v9, v6}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v7, v5}, Lio/sentry/f0;->v(Lio/sentry/E1;)Lio/sentry/f3;

    move-result-object v5

    goto :goto_e

    :cond_24
    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    sget-object v6, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v13, "Scope is null on client.captureEvent"

    new-array v14, v11, [Ljava/lang/Object;

    invoke-interface {v5, v6, v13, v14}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_c

    :goto_e
    invoke-virtual {v8}, Lio/sentry/U2;->getSampleRate()Ljava/lang/Double;

    move-result-object v6

    if-nez v6, :cond_25

    move-object v6, v12

    goto :goto_f

    :cond_25
    invoke-static {}, Lio/sentry/util/o;->a()Lio/sentry/util/l;

    move-result-object v6

    :goto_f
    invoke-virtual {v8}, Lio/sentry/U2;->getSampleRate()Ljava/lang/Double;

    move-result-object v13

    if-eqz v13, :cond_27

    if-eqz v6, :cond_27

    invoke-virtual {v8}, Lio/sentry/U2;->getSampleRate()Ljava/lang/Double;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v13

    invoke-virtual {v6}, Lio/sentry/util/l;->c()D

    move-result-wide v15

    cmpg-double v6, v13, v15

    if-ltz v6, :cond_26

    goto :goto_10

    :cond_26
    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    sget-object v13, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object v2, v2, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v14, "Event %s was dropped due to sampling decision."

    invoke-interface {v6, v13, v14, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v8}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v2

    sget-object v6, Lio/sentry/clientreport/d;->SAMPLE_RATE:Lio/sentry/clientreport/d;

    sget-object v13, Lio/sentry/p;->Error:Lio/sentry/p;

    invoke-interface {v2, v6, v13}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    move-object v2, v12

    :cond_27
    :goto_10
    if-nez v5, :cond_29

    :cond_28
    move v0, v11

    goto :goto_12

    :cond_29
    if-nez v0, :cond_2a

    :goto_11
    move v0, v4

    goto :goto_12

    :cond_2a
    iget-object v6, v5, Lio/sentry/f3;->g:Lio/sentry/e3;

    sget-object v13, Lio/sentry/e3;->Crashed:Lio/sentry/e3;

    if-ne v6, v13, :cond_2b

    iget-object v6, v0, Lio/sentry/f3;->g:Lio/sentry/e3;

    if-eq v6, v13, :cond_2b

    goto :goto_11

    :cond_2b
    iget-object v6, v5, Lio/sentry/f3;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v6

    if-lez v6, :cond_28

    iget-object v0, v0, Lio/sentry/f3;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-gtz v0, :cond_28

    goto :goto_11

    :goto_12
    if-nez v2, :cond_2c

    if-nez v0, :cond_2c

    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Not sending session update for dropped event as it did not cause the session health to change."

    new-array v4, v11, [Ljava/lang/Object;

    invoke-interface {v0, v2, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object v0

    :cond_2c
    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    if-eqz v2, :cond_2d

    iget-object v6, v2, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    if-eqz v6, :cond_2d

    move-object v13, v6

    goto :goto_13

    :cond_2d
    move-object v13, v0

    :goto_13
    const-class v6, Lio/sentry/hints/b;

    invoke-virtual {v9, v10}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v14

    invoke-virtual {v6, v14}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v9, v10}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v14

    invoke-virtual {v3, v14}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2e

    const-class v3, Lio/sentry/android/core/a0;

    invoke-virtual {v9, v10}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v14

    invoke-virtual {v3, v14}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2e

    move v3, v4

    goto :goto_14

    :cond_2e
    move v3, v11

    :goto_14
    if-eqz v2, :cond_34

    if-nez v6, :cond_34

    if-nez v3, :cond_34

    invoke-virtual {v2}, Lio/sentry/k2;->g()Z

    move-result v3

    if-nez v3, :cond_30

    invoke-virtual {v2}, Lio/sentry/k2;->f()Lio/sentry/protocol/v;

    move-result-object v3

    if-eqz v3, :cond_2f

    move v3, v4

    goto :goto_15

    :cond_2f
    move v3, v11

    :goto_15
    if-eqz v3, :cond_34

    :cond_30
    invoke-virtual {v8}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v7, :cond_31

    invoke-interface {v7}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object v3

    goto :goto_16

    :cond_31
    move-object v3, v0

    :goto_16
    invoke-virtual {v8}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object v6

    invoke-virtual {v2}, Lio/sentry/k2;->f()Lio/sentry/protocol/v;

    move-result-object v14

    if-eqz v14, :cond_32

    goto :goto_17

    :cond_32
    move v4, v11

    :goto_17
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-interface {v6, v4}, Lio/sentry/A1;->C(Ljava/lang/Boolean;)Lio/sentry/protocol/w;

    move-result-object v4

    invoke-virtual {v4, v0}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_33

    move-object v3, v4

    :cond_33
    if-eqz v7, :cond_34

    invoke-virtual {v3, v0}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_34

    invoke-interface {v7}, Lio/sentry/f0;->l()Lio/sentry/r0;

    move-result-object v4

    if-eqz v4, :cond_34

    invoke-interface {v4}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v4

    iget-object v4, v4, Lio/sentry/h3;->m:Lio/sentry/c;

    if-eqz v4, :cond_34

    invoke-virtual {v0, v3}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_34

    iget-object v0, v4, Lio/sentry/c;->a:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v4, "sentry-replay_id"

    invoke-virtual {v3}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v4, v3}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_34
    if-eqz v2, :cond_35

    :try_start_6
    iget-object v0, v2, Lio/sentry/k2;->v:Ljava/lang/String;

    goto :goto_18

    :cond_35
    move-object v0, v12

    :goto_18
    invoke-virtual {v1, v7, v9, v2, v0}, LjG0;->u(Lio/sentry/f0;Lio/sentry/L;Lio/sentry/Y1;Ljava/lang/String;)Lio/sentry/n3;

    move-result-object v0

    if-eqz v2, :cond_36

    invoke-static {v9}, LjG0;->s(Lio/sentry/L;)Ljava/util/ArrayList;

    move-result-object v3

    goto :goto_19

    :catch_0
    move-exception v0

    goto :goto_1a

    :catch_1
    move-exception v0

    goto :goto_1a

    :cond_36
    move-object v3, v12

    :goto_19
    const/4 v6, 0x0

    move-object v4, v5

    move-object v5, v0

    invoke-virtual/range {v1 .. v6}, LjG0;->o(Lio/sentry/Y1;Ljava/util/ArrayList;Lio/sentry/f3;Lio/sentry/n3;Lio/sentry/x1;)Lio/sentry/internal/debugmeta/c;

    move-result-object v0

    invoke-virtual {v9}, Lio/sentry/L;->a()V

    if-eqz v0, :cond_37

    invoke-virtual {v1, v0, v9}, LjG0;->C(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object v13
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Lio/sentry/exception/SentryEnvelopeException; {:try_start_6 .. :try_end_6} :catch_0

    goto :goto_1b

    :goto_1a
    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Capturing event %s failed."

    filled-new-array {v13}, [Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v2, v3, v0, v4, v5}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "sentry:captureFailed"

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v9, v2, v0}, Lio/sentry/L;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v13, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    :cond_37
    :goto_1b
    if-eqz v7, :cond_39

    invoke-interface {v7}, Lio/sentry/f0;->l()Lio/sentry/r0;

    move-result-object v0

    if-eqz v0, :cond_39

    const-class v2, Lio/sentry/hints/l;

    invoke-virtual {v9, v10}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_39

    invoke-virtual {v9, v10}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Lio/sentry/hints/c;

    if-eqz v3, :cond_38

    check-cast v2, Lio/sentry/hints/c;

    invoke-interface {v0}, Lio/sentry/r0;->getEventId()Lio/sentry/protocol/w;

    move-result-object v3

    invoke-virtual {v2, v3}, Lio/sentry/hints/c;->g(Lio/sentry/protocol/w;)V

    sget-object v2, Lio/sentry/l3;->ABORTED:Lio/sentry/l3;

    invoke-interface {v0, v2, v11, v9}, Lio/sentry/r0;->d(Lio/sentry/l3;ZLio/sentry/L;)V

    goto :goto_1c

    :cond_38
    sget-object v2, Lio/sentry/l3;->ABORTED:Lio/sentry/l3;

    invoke-interface {v0, v2, v11, v12}, Lio/sentry/r0;->d(Lio/sentry/l3;ZLio/sentry/L;)V

    :cond_39
    :goto_1c
    return-object v13
.end method

.method public m(ZLjava/lang/Float;)V
    .locals 5

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lxt2;

    if-eqz v0, :cond_5

    iget-object v1, v0, Lxt2;->a:LQ22;

    new-instance v2, Lk0;

    const/16 v3, 0x14

    invoke-direct {v2, p0, v3}, Lk0;-><init>(Ljava/lang/Object;I)V

    new-instance v3, LfG;

    const/16 v4, 0xa

    invoke-direct {v3, v0, v4}, LfG;-><init>(Ljava/lang/Object;I)V

    if-eqz p1, :cond_0

    iget-object p1, v1, LQ22;->a:Ljava/lang/Object;

    check-cast p1, Landroid/view/WindowInsetsAnimationController;

    invoke-static {p1}, LwX1;->g(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object p1

    iget p1, p1, LSw0;->d:I

    :goto_0
    int-to-float p1, p1

    goto :goto_1

    :cond_0
    iget-object p1, v1, LQ22;->a:Ljava/lang/Object;

    check-cast p1, Landroid/view/WindowInsetsAnimationController;

    invoke-static {p1}, Lwt2;->e(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object p1

    iget p1, p1, LSw0;->d:I

    goto :goto_0

    :goto_1
    new-instance v0, LqY;

    invoke-direct {v0, v3, v2}, LqY;-><init>(LfG;Lk0;)V

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance p1, LJY1;

    invoke-direct {p1, v0}, LJY1;-><init>(LHh;)V

    goto :goto_2

    :cond_1
    new-instance v1, LJY1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LJY1;-><init>(LHh;I)V

    const/4 v0, 0x0

    iput-object v0, v1, LJY1;->m:LKY1;

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    iput v0, v1, LJY1;->n:F

    iput-boolean v2, v1, LJY1;->o:Z

    new-instance v0, LKY1;

    invoke-direct {v0, p1}, LKY1;-><init>(F)V

    iput-object v0, v1, LJY1;->m:LKY1;

    move-object p1, v1

    :goto_2
    iget-object v0, p1, LJY1;->m:LKY1;

    if-nez v0, :cond_2

    new-instance v0, LKY1;

    invoke-direct {v0}, LKY1;-><init>()V

    iput-object v0, p1, LJY1;->m:LKY1;

    :cond_2
    iget-object v0, p1, LJY1;->m:LKY1;

    const-string v1, "spring"

    invoke-static {v0, v1}, Lbz0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, LKY1;->a(F)V

    const v1, 0x44bb8000    # 1500.0f

    invoke-virtual {v0, v1}, LKY1;->b(F)V

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    iput p2, p1, LJY1;->a:F

    :cond_3
    new-instance p2, LhG0;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, LhG0;-><init>(Ljava/lang/Object;I)V

    iget-object v0, p1, LJY1;->k:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    invoke-virtual {p1}, LJY1;->g()V

    iput-object p1, p0, LjG0;->f:Ljava/lang/Object;

    return-void

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Controller should not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public n(Lio/sentry/Y1;Lio/sentry/f0;Z)V
    .locals 4

    if-eqz p2, :cond_d

    iget-object v0, p1, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    if-nez v0, :cond_0

    invoke-interface {p2}, Lio/sentry/f0;->a()Lio/sentry/protocol/r;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    :cond_0
    iget-object v0, p1, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    if-nez v0, :cond_1

    invoke-interface {p2}, Lio/sentry/f0;->C()Lio/sentry/protocol/I;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    :cond_1
    iget-object v0, p1, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    if-nez v0, :cond_2

    invoke-interface {p2}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/sentry/Y1;->c(Ljava/util/Map;)V

    goto :goto_1

    :cond_2
    invoke-interface {p2}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    iget-object v2, p1, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    iget-object v2, p1, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_4
    :goto_1
    iget-object v0, p1, Lio/sentry/Y1;->m:Ljava/util/List;

    if-eqz v0, :cond_6

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_2

    :cond_5
    if-nez p3, :cond_7

    invoke-interface {p2}, Lio/sentry/f0;->t()Ljava/util/Queue;

    move-result-object p3

    iget-object v0, p1, Lio/sentry/Y1;->m:Ljava/util/List;

    if-eqz v0, :cond_7

    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_7

    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object p3, p0, LjG0;->d:Ljava/lang/Object;

    check-cast p3, Lio/sentry/Z1;

    invoke-static {v0, p3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    goto :goto_3

    :cond_6
    :goto_2
    if-nez p3, :cond_7

    new-instance p3, Ljava/util/ArrayList;

    invoke-interface {p2}, Lio/sentry/f0;->t()Ljava/util/Queue;

    move-result-object v0

    invoke-direct {p3, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p1, Lio/sentry/Y1;->m:Ljava/util/List;

    :cond_7
    :goto_3
    iget-object p3, p1, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    if-nez p3, :cond_9

    invoke-interface {p2}, Lio/sentry/f0;->getExtras()Ljava/util/Map;

    move-result-object p3

    if-eqz p3, :cond_8

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, p3}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    goto :goto_4

    :cond_8
    const/4 v0, 0x0

    :goto_4
    iput-object v0, p1, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    goto :goto_6

    :cond_9
    invoke-interface {p2}, Lio/sentry/f0;->getExtras()Ljava/util/Map;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_a
    :goto_5
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    iget-object v1, p1, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    iget-object v1, p1, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_b
    :goto_6
    iget-object p1, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    new-instance p3, Lio/sentry/protocol/e;

    invoke-interface {p2}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object p2

    invoke-direct {p3, p2}, Lio/sentry/protocol/e;-><init>(Lio/sentry/protocol/e;)V

    iget-object p2, p3, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p2}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_c
    :goto_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_d

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/util/Map$Entry;

    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/sentry/protocol/e;->b(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p3, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_7

    :cond_d
    return-void
.end method

.method public o(Lio/sentry/Y1;Ljava/util/ArrayList;Lio/sentry/f3;Lio/sentry/n3;Lio/sentry/x1;)Lio/sentry/internal/debugmeta/c;
    .locals 20

    move-object/from16 v0, p1

    move-object/from16 v1, p3

    move-object/from16 v2, p0

    move-object/from16 v7, p5

    iget-object v3, v2, LjG0;->b:Ljava/lang/Object;

    move-object v9, v3

    check-cast v9, Lio/sentry/android/core/SentryAndroidOptions;

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    const/4 v11, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v9}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v3

    sget-object v4, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    const-string v4, "ISerializer is required."

    invoke-static {v3, v4}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lio/sentry/internal/debugmeta/c;

    new-instance v5, Ld9;

    const/16 v6, 0x10

    invoke-direct {v5, v6, v3, v0}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v4, v5}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v12, Lio/sentry/j2;

    invoke-static {v0}, Lio/sentry/s2;->resolve(Ljava/lang/Object;)Lio/sentry/s2;

    move-result-object v13

    new-instance v14, Lio/sentry/e2;

    const/16 v3, 0x9

    invoke-direct {v14, v4, v3}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-string v15, "application/json"

    invoke-direct/range {v12 .. v17}, Lio/sentry/j2;-><init>(Lio/sentry/s2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, Lio/sentry/i2;

    new-instance v5, Lio/sentry/e2;

    const/16 v6, 0xa

    invoke-direct {v5, v4, v6}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {v3, v12, v5}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v0, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    goto :goto_0

    :cond_0
    move-object v0, v11

    :goto_0
    if-eqz v1, :cond_1

    invoke-virtual {v9}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v3

    invoke-static {v3, v1}, Lio/sentry/i2;->e(Lio/sentry/n0;Lio/sentry/f3;)Lio/sentry/i2;

    move-result-object v1

    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    if-eqz v7, :cond_2

    invoke-virtual {v9}, Lio/sentry/U2;->getMaxTraceFileSize()J

    move-result-wide v5

    invoke-virtual {v9}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v8

    sget-object v1, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    iget-object v4, v7, Lio/sentry/x1;->a:Ljava/io/File;

    new-instance v1, Lio/sentry/internal/debugmeta/c;

    new-instance v3, Lio/sentry/f2;

    invoke-direct/range {v3 .. v8}, Lio/sentry/f2;-><init>(Ljava/io/File;JLio/sentry/x1;Lio/sentry/n0;)V

    invoke-direct {v1, v3}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v12, Lio/sentry/j2;

    sget-object v13, Lio/sentry/s2;->Profile:Lio/sentry/s2;

    new-instance v14, Lio/sentry/e2;

    const/4 v3, 0x7

    invoke-direct {v14, v1, v3}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v16

    const/16 v17, 0x0

    const-string v15, "application-json"

    invoke-direct/range {v12 .. v17}, Lio/sentry/j2;-><init>(Lio/sentry/s2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, Lio/sentry/i2;

    new-instance v4, Lio/sentry/e2;

    const/16 v5, 0x8

    invoke-direct {v4, v1, v5}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {v3, v12, v4}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-nez v0, :cond_2

    new-instance v0, Lio/sentry/protocol/w;

    iget-object v1, v7, Lio/sentry/x1;->w:Ljava/lang/String;

    invoke-direct {v0, v1}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    :cond_2
    if-eqz p2, :cond_3

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v13, v3

    check-cast v13, Lio/sentry/a;

    invoke-virtual {v9}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v16

    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v17

    invoke-virtual {v9}, Lio/sentry/U2;->getMaxAttachmentSize()J

    move-result-wide v14

    sget-object v3, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    new-instance v3, Lio/sentry/internal/debugmeta/c;

    new-instance v12, Lio/sentry/f2;

    invoke-direct/range {v12 .. v17}, Lio/sentry/f2;-><init>(Lio/sentry/a;JLio/sentry/n0;Lio/sentry/ILogger;)V

    invoke-direct {v3, v12}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v14, Lio/sentry/j2;

    sget-object v15, Lio/sentry/s2;->Attachment:Lio/sentry/s2;

    new-instance v4, Lio/sentry/e2;

    const/4 v5, 0x4

    invoke-direct {v4, v3, v5}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    iget-object v5, v13, Lio/sentry/a;->e:Ljava/lang/String;

    iget-object v6, v13, Lio/sentry/a;->d:Ljava/lang/String;

    iget-object v7, v13, Lio/sentry/a;->f:Ljava/lang/String;

    move-object/from16 v16, v4

    move-object/from16 v17, v5

    move-object/from16 v18, v6

    move-object/from16 v19, v7

    invoke-direct/range {v14 .. v19}, Lio/sentry/j2;-><init>(Lio/sentry/s2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v4, Lio/sentry/i2;

    new-instance v5, Lio/sentry/e2;

    const/4 v6, 0x5

    invoke-direct {v5, v3, v6}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {v4, v14, v5}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    new-instance v1, Lio/sentry/d2;

    invoke-virtual {v9}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v3

    move-object/from16 v4, p4

    invoke-direct {v1, v0, v3, v4}, Lio/sentry/d2;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/u;Lio/sentry/n3;)V

    new-instance v0, Lio/sentry/internal/debugmeta/c;

    invoke-direct {v0, v1, v10}, Lio/sentry/internal/debugmeta/c;-><init>(Lio/sentry/d2;Ljava/util/List;)V

    return-object v0

    :cond_4
    return-object v11
.end method

.method public p(Lio/sentry/w2;)Lio/sentry/internal/debugmeta/c;
    .locals 14

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v1}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v2

    sget-object v3, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    const-string v3, "ISerializer is required."

    invoke-static {v2, v3}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lio/sentry/internal/debugmeta/c;

    new-instance v4, Ld9;

    const/16 v5, 0xf

    invoke-direct {v4, v5, v2, p1}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v3, v4}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v6, Lio/sentry/j2;

    sget-object v7, Lio/sentry/s2;->Log:Lio/sentry/s2;

    new-instance v8, Lio/sentry/e2;

    const/4 v2, 0x2

    invoke-direct {v8, v3, v2}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    iget-object p1, p1, Lio/sentry/w2;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const-string v9, "application/vnd.sentry.items.log+json"

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v6 .. v13}, Lio/sentry/j2;-><init>(Lio/sentry/s2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    new-instance p1, Lio/sentry/i2;

    new-instance v2, Lio/sentry/e2;

    const/4 v4, 0x3

    invoke-direct {v2, v3, v4}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {p1, v6, v2}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, Lio/sentry/d2;

    const/4 v2, 0x0

    invoke-virtual {v1}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v1

    invoke-direct {p1, v2, v1, v2}, Lio/sentry/d2;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/u;Lio/sentry/n3;)V

    new-instance v1, Lio/sentry/internal/debugmeta/c;

    invoke-direct {v1, p1, v0}, Lio/sentry/internal/debugmeta/c;-><init>(Lio/sentry/d2;Ljava/util/List;)V

    return-object v1
.end method

.method public q(Lio/sentry/B2;)Lio/sentry/internal/debugmeta/c;
    .locals 14

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v1}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v2

    sget-object v3, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    const-string v3, "ISerializer is required."

    invoke-static {v2, v3}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lio/sentry/internal/debugmeta/c;

    new-instance v4, Ld9;

    const/16 v5, 0x12

    invoke-direct {v4, v5, v2, p1}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v3, v4}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v6, Lio/sentry/j2;

    sget-object v7, Lio/sentry/s2;->TraceMetric:Lio/sentry/s2;

    new-instance v8, Lio/sentry/e2;

    const/16 v2, 0x10

    invoke-direct {v8, v3, v2}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    iget-object p1, p1, Lio/sentry/B2;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const-string v9, "application/vnd.sentry.items.trace-metric+json"

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v6 .. v13}, Lio/sentry/j2;-><init>(Lio/sentry/s2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    new-instance p1, Lio/sentry/i2;

    new-instance v2, Lio/sentry/e2;

    const/16 v4, 0x11

    invoke-direct {v2, v3, v4}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {p1, v6, v2}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, Lio/sentry/d2;

    const/4 v2, 0x0

    invoke-virtual {v1}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v1

    invoke-direct {p1, v2, v1, v2}, Lio/sentry/d2;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/u;Lio/sentry/n3;)V

    new-instance v1, Lio/sentry/internal/debugmeta/c;

    invoke-direct {v1, p1, v0}, Lio/sentry/internal/debugmeta/c;-><init>(Lio/sentry/d2;Ljava/util/List;)V

    return-object v1
.end method

.method public r(Lio/sentry/W2;Lio/sentry/C1;Lio/sentry/n3;Z)Lio/sentry/internal/debugmeta/c;
    .locals 17

    move-object/from16 v2, p1

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v8, p0

    iget-object v0, v8, LjG0;->b:Ljava/lang/Object;

    move-object v9, v0

    check-cast v9, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v9}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v1

    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    sget-object v0, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    iget-object v4, v2, Lio/sentry/W2;->p:Ljava/io/File;

    new-instance v10, Lio/sentry/internal/debugmeta/c;

    new-instance v0, Lio/sentry/g2;

    move-object/from16 v3, p2

    move/from16 v6, p4

    invoke-direct/range {v0 .. v6}, Lio/sentry/g2;-><init>(Lio/sentry/n0;Lio/sentry/W2;Lio/sentry/C1;Ljava/io/File;Lio/sentry/ILogger;Z)V

    invoke-direct {v10, v0}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/util/concurrent/Callable;)V

    new-instance v11, Lio/sentry/j2;

    sget-object v12, Lio/sentry/s2;->ReplayVideo:Lio/sentry/s2;

    new-instance v13, Lio/sentry/e2;

    const/16 v0, 0xd

    invoke-direct {v13, v10, v0}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v11 .. v16}, Lio/sentry/j2;-><init>(Lio/sentry/s2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Lio/sentry/i2;

    new-instance v1, Lio/sentry/e2;

    const/16 v3, 0xf

    invoke-direct {v1, v10, v3}, Lio/sentry/e2;-><init>(Lio/sentry/internal/debugmeta/c;I)V

    invoke-direct {v0, v11, v1}, Lio/sentry/i2;-><init>(Lio/sentry/j2;Ljava/util/concurrent/Callable;)V

    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v2, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    new-instance v1, Lio/sentry/d2;

    invoke-virtual {v9}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v2

    iget-object v2, v2, Lio/sentry/Y2;->n:Lio/sentry/protocol/u;

    move-object/from16 v3, p3

    invoke-direct {v1, v0, v2, v3}, Lio/sentry/d2;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/u;Lio/sentry/n3;)V

    new-instance v0, Lio/sentry/internal/debugmeta/c;

    invoke-direct {v0, v1, v7}, Lio/sentry/internal/debugmeta/c;-><init>(Lio/sentry/d2;Ljava/util/List;)V

    return-object v0
.end method

.method public t()I
    .locals 2

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lxt2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lxt2;->b()LSw0;

    move-result-object v0

    iget v0, v0, LSw0;->d:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Current WindowInsetsAnimationController is null.This should only be called if isAnimationInProgress() returns true"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public u(Lio/sentry/f0;Lio/sentry/L;Lio/sentry/Y1;Ljava/lang/String;)Lio/sentry/n3;
    .locals 4

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    const-string v1, "sentry:typeCheckHint"

    invoke-virtual {p2, v1}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    const-class v1, Lio/sentry/hints/b;

    invoke-virtual {v1, p2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p2

    const/4 v1, 0x0

    if-eqz p2, :cond_4

    if-eqz p3, :cond_6

    new-instance p1, Lio/sentry/c;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    invoke-direct {p1, p2}, Lio/sentry/c;-><init>(Lio/sentry/ILogger;)V

    iget-object p2, p3, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {p2}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object v2, v2, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-virtual {v2}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    const-string v3, "sentry-trace_id"

    invoke-virtual {p1, v3, v2}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lio/sentry/U2;->retrieveParsedDsn()Lio/sentry/C;

    move-result-object v2

    iget-object v2, v2, Lio/sentry/C;->b:Ljava/lang/String;

    const-string v3, "sentry-public_key"

    invoke-virtual {p1, v3, v2}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, p3, Lio/sentry/Y1;->f:Ljava/lang/String;

    const-string v3, "sentry-release"

    invoke-virtual {p1, v3, v2}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p3, p3, Lio/sentry/Y1;->g:Ljava/lang/String;

    const-string v2, "sentry-environment"

    invoke-virtual {p1, v2, p3}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getEffectiveOrgId()Ljava/lang/String;

    move-result-object p3

    const-string v0, "sentry-org_id"

    invoke-virtual {p1, v0, p3}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    const-string p3, "sentry-transaction"

    invoke-virtual {p1, p3, p4}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean p3, p1, Lio/sentry/c;->f:Z

    if-eqz p3, :cond_1

    iput-object v1, p1, Lio/sentry/c;->c:Ljava/lang/Double;

    :cond_1
    const-string p3, "sentry-sampled"

    invoke-virtual {p1, p3, v1}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean p3, p1, Lio/sentry/c;->f:Z

    if-eqz p3, :cond_2

    iput-object v1, p1, Lio/sentry/c;->d:Ljava/lang/Double;

    :cond_2
    const-string p3, "replay_id"

    invoke-virtual {p2, p3}, Lio/sentry/protocol/e;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    if-eqz p4, :cond_3

    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v1}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p4

    const-string v0, "sentry-replay_id"

    invoke-virtual {p1, v0, p4}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Lio/sentry/protocol/e;->n(Ljava/lang/String;)Ljava/lang/Object;

    :cond_3
    const/4 p2, 0x0

    iput-boolean p2, p1, Lio/sentry/c;->f:Z

    invoke-virtual {p1}, Lio/sentry/c;->f()Lio/sentry/n3;

    move-result-object p1

    return-object p1

    :cond_4
    if-eqz p1, :cond_6

    invoke-interface {p1}, Lio/sentry/f0;->l()Lio/sentry/r0;

    move-result-object p2

    if-eqz p2, :cond_5

    invoke-interface {p2}, Lio/sentry/p0;->j()Lio/sentry/n3;

    move-result-object p1

    return-object p1

    :cond_5
    new-instance p2, Lio/sentry/android/core/g;

    const/16 p3, 0xa

    invoke-direct {p2, p3, p1, v0}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p1, p2}, Lio/sentry/f0;->T(Lio/sentry/D1;)LyQ;

    move-result-object p1

    iget-object p1, p1, LyQ;->f:Ljava/lang/Object;

    check-cast p1, Lio/sentry/c;

    invoke-virtual {p1}, Lio/sentry/c;->f()Lio/sentry/n3;

    move-result-object p1

    return-object p1

    :cond_6
    return-object v1
.end method

.method public v(I)I
    .locals 6

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lxt2;

    if-eqz v0, :cond_2

    iget-object v1, v0, Lxt2;->a:LQ22;

    iget-object v2, v1, LQ22;->a:Ljava/lang/Object;

    check-cast v2, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v2}, Lwt2;->e(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    move-result-object v2

    invoke-static {v2}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v2

    iget v2, v2, LSw0;->d:I

    iget-object v3, v1, LQ22;->a:Ljava/lang/Object;

    check-cast v3, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v3}, LwX1;->g(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    move-result-object v3

    invoke-static {v3}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v3

    iget v3, v3, LSw0;->d:I

    iget-boolean v4, p0, LjG0;->a:Z

    if-eqz v4, :cond_0

    move v5, v3

    goto :goto_0

    :cond_0
    move v5, v2

    :goto_0
    if-eqz v4, :cond_1

    move v4, v2

    goto :goto_1

    :cond_1
    move v4, v3

    :goto_1
    invoke-static {p1, v2, v3}, Lfk0;->r(III)I

    move-result p1

    invoke-virtual {v0}, Lxt2;->b()LSw0;

    move-result-object v0

    iget v0, v0, LSw0;->d:I

    sub-int/2addr v0, p1

    const/4 v2, 0x0

    invoke-static {v2, v2, v2, p1}, LSw0;->c(IIII)LSw0;

    move-result-object v2

    sub-int/2addr p1, v5

    int-to-float p1, p1

    sub-int/2addr v4, v5

    int-to-float v3, v4

    div-float/2addr p1, v3

    iget-object v1, v1, LQ22;->a:Ljava/lang/Object;

    check-cast v1, Landroid/view/WindowInsetsAnimationController;

    invoke-virtual {v2}, LSw0;->e()Landroid/graphics/Insets;

    move-result-object v2

    invoke-static {v1, v2, p1}, LwX1;->r(Landroid/view/WindowInsetsAnimationController;Landroid/graphics/Insets;F)V

    return v0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Current WindowInsetsAnimationController is null.This should only be called if isAnimationInProgress() returns true"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public w()V
    .locals 5

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    iget-object v1, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v1, Lcom/app/gamebooster/MainActivity;

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v2

    const v3, 0x7f040663

    const/4 v4, 0x1

    invoke-virtual {v2, v3, v0, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v3

    if-eqz v3, :cond_0

    iget v3, v0, Landroid/util/TypedValue;->resourceId:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, p0, LjG0;->c:Ljava/lang/Object;

    iget v3, v0, Landroid/util/TypedValue;->data:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, p0, LjG0;->d:Ljava/lang/Object;

    :cond_0
    const v3, 0x7f040661

    invoke-virtual {v2, v3, v0, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v3

    if-eqz v3, :cond_1

    iget v3, v0, Landroid/util/TypedValue;->resourceId:I

    invoke-static {v3, v1}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, p0, LjG0;->e:Ljava/lang/Object;

    :cond_1
    const v1, 0x7f040514

    invoke-virtual {v2, v1, v0, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v1

    if-eqz v1, :cond_3

    iget v1, v0, Landroid/util/TypedValue;->resourceId:I

    const v3, 0x7f070452

    if-ne v1, v3, :cond_2

    goto :goto_0

    :cond_2
    const/4 v4, 0x0

    :goto_0
    iput-boolean v4, p0, LjG0;->a:Z

    :cond_3
    invoke-virtual {p0, v2, v0}, LjG0;->E(Landroid/content/res/Resources$Theme;Landroid/util/TypedValue;)V

    return-void
.end method

.method public x(Lio/sentry/k2;Lio/sentry/L;Ljava/util/List;)Lio/sentry/k2;
    .locals 7

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/F;

    :try_start_0
    instance-of v2, v1, Lio/sentry/android/core/L;

    const-class v3, Lio/sentry/hints/b;

    const-string v4, "sentry:typeCheckHint"

    invoke-virtual {p2, v4}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    if-eqz v2, :cond_1

    move-object v2, v1

    check-cast v2, Lio/sentry/android/core/L;

    invoke-virtual {v2, p1, p2}, Lio/sentry/android/core/L;->g(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;

    goto :goto_0

    :cond_1
    if-nez v3, :cond_2

    if-nez v2, :cond_2

    invoke-interface {v1, p1, p2}, Lio/sentry/F;->g(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const-string v6, "An exception occurred while processing event by processor: %s"

    invoke-interface {v3, v4, v2, v6, v5}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_2
    :goto_0
    if-nez p1, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "Event was dropped by a processor: %s"

    invoke-interface {p2, p3, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p2

    sget-object p3, Lio/sentry/clientreport/d;->EVENT_PROCESSOR:Lio/sentry/clientreport/d;

    sget-object v0, Lio/sentry/p;->Error:Lio/sentry/p;

    invoke-interface {p2, p3, v0}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    :cond_3
    return-object p1
.end method

.method public y(Lio/sentry/k2;Lio/sentry/L;Ljava/util/List;)Lio/sentry/k2;
    .locals 7

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/F;

    :try_start_0
    invoke-interface {v1, p1, p2}, Lio/sentry/F;->g(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const-string v6, "An exception occurred while processing feedback event by processor: %s"

    invoke-interface {v3, v4, v2, v6, v5}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    if-nez p1, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "Feedback event was dropped by a processor: %s"

    invoke-interface {p2, p3, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p2

    sget-object p3, Lio/sentry/clientreport/d;->EVENT_PROCESSOR:Lio/sentry/clientreport/d;

    sget-object v0, Lio/sentry/p;->Feedback:Lio/sentry/p;

    invoke-interface {p2, p3, v0}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    :cond_1
    return-object p1
.end method

.method public z(Lio/sentry/v2;Ljava/util/List;)Lio/sentry/v2;
    .locals 7

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/F;

    :try_start_0
    invoke-interface {v1, p1}, Lio/sentry/F;->e(Lio/sentry/v2;)Lio/sentry/v2;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v2

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const-string v6, "An exception occurred while processing log event by processor: %s"

    invoke-interface {v3, v4, v2, v6, v5}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    move-object v2, p1

    :goto_1
    if-nez v2, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v4, "Log event was dropped by a processor: %s"

    invoke-interface {p2, v3, v4, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p2

    sget-object v1, Lio/sentry/clientreport/d;->EVENT_PROCESSOR:Lio/sentry/clientreport/d;

    sget-object v3, Lio/sentry/p;->LogItem:Lio/sentry/p;

    invoke-interface {p2, v1, v3}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object p2

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    invoke-static {p2, v3, p1}, Lio/sentry/util/d;->b(Lio/sentry/n0;Lio/sentry/ILogger;Lio/sentry/M0;)J

    move-result-wide p1

    invoke-virtual {v0}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v0

    sget-object v3, Lio/sentry/p;->LogByte:Lio/sentry/p;

    invoke-interface {v0, v1, v3, p1, p2}, Lio/sentry/clientreport/f;->g(Lio/sentry/clientreport/d;Lio/sentry/p;J)V

    move-object p1, v2

    goto :goto_2

    :cond_0
    move-object p1, v2

    goto :goto_0

    :cond_1
    :goto_2
    return-object p1
.end method
