.class public final Lcom/ironsource/y4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/J7;


# instance fields
.field private final a:Lcom/ironsource/v4;

.field private final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private final c:Lcom/ironsource/O7;

.field private final d:Lcom/ironsource/E4;

.field private final e:Ljava/lang/String;

.field private f:Lcom/ironsource/P8;

.field private g:J

.field private final h:Lcom/ironsource/yd;

.field private i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/ironsource/v4;Lkotlin/jvm/functions/Function1;Lcom/ironsource/O7;Lcom/ironsource/E4;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/v4;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/ironsource/O7;",
            "Lcom/ironsource/E4;",
            ")V"
        }
    .end annotation

    const-string v0, "config"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onFinish"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "downloadManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentTimeProvider"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/y4;->a:Lcom/ironsource/v4;

    iput-object p2, p0, Lcom/ironsource/y4;->b:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/ironsource/y4;->c:Lcom/ironsource/O7;

    iput-object p4, p0, Lcom/ironsource/y4;->d:Lcom/ironsource/E4;

    const-string/jumbo p2, "y4"

    iput-object p2, p0, Lcom/ironsource/y4;->e:Ljava/lang/String;

    new-instance p2, Lcom/ironsource/P8;

    invoke-virtual {p1}, Lcom/ironsource/v4;->d()Ljava/lang/String;

    move-result-object p3

    const-string v0, "mobileController_0.html"

    invoke-direct {p2, p3, v0}, Lcom/ironsource/P8;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iput-object p2, p0, Lcom/ironsource/y4;->f:Lcom/ironsource/P8;

    invoke-interface {p4}, Lcom/ironsource/E4;->a()J

    move-result-wide p2

    iput-wide p2, p0, Lcom/ironsource/y4;->g:J

    new-instance p2, Lcom/ironsource/yd;

    invoke-virtual {p1}, Lcom/ironsource/v4;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/ironsource/yd;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/ironsource/y4;->h:Lcom/ironsource/yd;

    const-string p1, ""

    iput-object p1, p0, Lcom/ironsource/y4;->i:Ljava/lang/String;

    return-void
.end method

.method private final a(Ljava/lang/String;)Lcom/ironsource/x4;
    .locals 4

    .line 6
    iget-object v0, p0, Lcom/ironsource/y4;->a:Lcom/ironsource/v4;

    invoke-virtual {v0}, Lcom/ironsource/v4;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "/mobileController_"

    const-string v2, ".html"

    .line 7
    invoke-static {v0, v1, p1, v2}, Lt92;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 8
    new-instance v1, Lcom/ironsource/x4;

    .line 9
    new-instance v2, Lcom/ironsource/Qg;

    iget-object v3, p0, Lcom/ironsource/y4;->h:Lcom/ironsource/yd;

    invoke-direct {v2, v3, p1}, Lcom/ironsource/Qg;-><init>(Lcom/ironsource/yd;Ljava/lang/String;)V

    .line 10
    iget-object p1, p0, Lcom/ironsource/y4;->c:Lcom/ironsource/O7;

    .line 11
    new-instance v3, Lcom/ironsource/y4$a;

    invoke-direct {v3, p0}, Lcom/ironsource/y4$a;-><init>(Ljava/lang/Object;)V

    .line 12
    invoke-direct {v1, v2, v0, p1, v3}, Lcom/ironsource/x4;-><init>(Lcom/ironsource/n6;Ljava/lang/String;Lcom/ironsource/O7;Lkotlin/jvm/functions/Function1;)V

    return-object v1
.end method

.method public static final synthetic a(Lcom/ironsource/y4;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ironsource/y4;->a(Ljava/lang/Object;)V

    return-void
.end method

.method private final a(Ljava/lang/Object;)V
    .locals 3

    .line 20
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    .line 21
    :cond_0
    check-cast p1, Lorg/json/JSONObject;

    if-eqz p1, :cond_3

    .line 22
    const-string v0, "htmlBuildNumber"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    .line 23
    :cond_1
    const-string v1, "abTestMap"

    invoke-static {v1, p1}, Lcom/ironsource/sdk/utils/SDKUtils;->updateControllerConfig(Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 24
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "getString(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/y4;->i:Ljava/lang/String;

    .line 25
    invoke-direct {p0, p1}, Lcom/ironsource/y4;->a(Ljava/lang/String;)Lcom/ironsource/x4;

    move-result-object p1

    .line 26
    invoke-interface {p1}, Lcom/ironsource/v5;->j()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 27
    invoke-virtual {p1}, Lcom/ironsource/x4;->k()Lcom/ironsource/P8;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/y4;->f:Lcom/ironsource/P8;

    .line 28
    iget-object v0, p0, Lcom/ironsource/y4;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 29
    :cond_2
    invoke-interface {p1}, Lcom/ironsource/v5;->m()V

    return-void

    .line 30
    :cond_3
    :goto_0
    const-string p1, "0"

    invoke-direct {p0, p1}, Lcom/ironsource/y4;->a(Ljava/lang/String;)Lcom/ironsource/x4;

    move-result-object p1

    invoke-interface {p1}, Lcom/ironsource/v5;->m()V

    return-void
.end method

.method public static final synthetic b(Lcom/ironsource/y4;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ironsource/y4;->b(Ljava/lang/Object;)V

    return-void
.end method

.method private final b(Ljava/lang/Object;)V
    .locals 7

    .line 16
    instance-of v0, p1, LiI1;

    const/4 v1, 0x0

    if-nez v0, :cond_3

    if-eqz v0, :cond_0

    move-object v2, v1

    goto :goto_0

    :cond_0
    move-object v2, p1

    .line 17
    :goto_0
    check-cast v2, Lcom/ironsource/P8;

    if-eqz v2, :cond_1

    .line 18
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    goto :goto_1

    :cond_1
    move-object v3, v1

    :goto_1
    iget-object v4, p0, Lcom/ironsource/y4;->f:Lcom/ironsource/P8;

    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    .line 19
    :try_start_0
    iget-object v3, p0, Lcom/ironsource/y4;->f:Lcom/ironsource/P8;

    invoke-static {v3}, Lcom/ironsource/sdk/utils/IronSourceStorageUtils;->deleteFile(Lcom/ironsource/P8;)Z

    .line 20
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, p0, Lcom/ironsource/y4;->f:Lcom/ironsource/P8;

    invoke-static {v2, v3}, LF70;->t0(Lcom/ironsource/P8;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v3

    .line 21
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v4

    invoke-virtual {v4, v3}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 22
    iget-object v4, p0, Lcom/ironsource/y4;->e:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Unable to copy downloaded mobileController.html to cache folder: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 23
    invoke-static {v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    :goto_2
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v2, p0, Lcom/ironsource/y4;->f:Lcom/ironsource/P8;

    .line 25
    :cond_2
    new-instance v2, Lcom/ironsource/w4$b;

    .line 26
    iget-object v3, p0, Lcom/ironsource/y4;->a:Lcom/ironsource/v4;

    invoke-virtual {v3}, Lcom/ironsource/v4;->b()Z

    move-result v3

    iget-wide v4, p0, Lcom/ironsource/y4;->g:J

    iget-object v6, p0, Lcom/ironsource/y4;->d:Lcom/ironsource/E4;

    .line 27
    invoke-direct {v2, v3, v4, v5, v6}, Lcom/ironsource/w4$b;-><init>(ZJLcom/ironsource/E4;)V

    .line 28
    invoke-virtual {v2}, Lcom/ironsource/w4$b;->a()V

    goto :goto_3

    .line 29
    :cond_3
    new-instance v2, Lcom/ironsource/w4$a;

    iget-object v3, p0, Lcom/ironsource/y4;->a:Lcom/ironsource/v4;

    invoke-virtual {v3}, Lcom/ironsource/v4;->b()Z

    move-result v3

    invoke-direct {v2, v3}, Lcom/ironsource/w4$a;-><init>(Z)V

    invoke-virtual {v2}, Lcom/ironsource/w4$a;->a()V

    .line 30
    :goto_3
    iget-object v2, p0, Lcom/ironsource/y4;->b:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_4

    move-object p1, v1

    :cond_4
    invoke-interface {v2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/E4;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/y4;->d:Lcom/ironsource/E4;

    return-object v0
.end method

.method public a(Lcom/ironsource/P8;)Z
    .locals 2

    const-string v0, "file"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "getName(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mobileController(_\\d+)?\\.html"

    .line 4
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v1, "compile(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    move-result p1

    return p1
.end method

.method public b()V
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/ironsource/y4;->d:Lcom/ironsource/E4;

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/ironsource/y4;->g:J

    .line 3
    new-instance v0, Lcom/ironsource/c;

    .line 4
    new-instance v1, Lcom/ironsource/d;

    iget-object v2, p0, Lcom/ironsource/y4;->h:Lcom/ironsource/yd;

    invoke-direct {v1, v2}, Lcom/ironsource/d;-><init>(Lcom/ironsource/yd;)V

    .line 5
    iget-object v2, p0, Lcom/ironsource/y4;->a:Lcom/ironsource/v4;

    invoke-virtual {v2}, Lcom/ironsource/v4;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "/temp"

    .line 6
    invoke-static {v2, v3}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 7
    iget-object v3, p0, Lcom/ironsource/y4;->c:Lcom/ironsource/O7;

    .line 8
    new-instance v4, Lcom/ironsource/y4$b;

    invoke-direct {v4, p0}, Lcom/ironsource/y4$b;-><init>(Ljava/lang/Object;)V

    .line 9
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ironsource/c;-><init>(Lcom/ironsource/n6;Ljava/lang/String;Lcom/ironsource/O7;Lkotlin/jvm/functions/Function1;)V

    .line 10
    invoke-interface {v0}, Lcom/ironsource/v5;->m()V

    return-void
.end method

.method public c()Lcom/ironsource/P8;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/y4;->f:Lcom/ironsource/P8;

    return-object v0
.end method

.method public final d()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/y4;->b:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method
