.class public Lqy2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:LMx2;
    .annotation runtime LJQ1;
        value = "probe_info"
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "server_hostname"
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "resolved_ip"
    .end annotation
.end field

.field private d:J
    .annotation runtime LJQ1;
        value = "started"
    .end annotation
.end field

.field private e:J
    .annotation runtime LJQ1;
        value = "completed"
    .end annotation
.end field

.field private f:LJw2;
    .annotation runtime LJQ1;
        value = "configuration"
    .end annotation
.end field

.field private g:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "messages"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private h:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "pings"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private i:Lox2;
    .annotation runtime LJQ1;
        value = "errors"
    .end annotation
.end field

.field private j:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "user_city"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lqy2;->g:Ljava/util/List;

    iput-object v0, p0, Lqy2;->h:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lqy2;->g:Ljava/util/List;

    return-object v0
.end method

.method public final b(J)V
    .locals 0

    iput-wide p1, p0, Lqy2;->d:J

    return-void
.end method

.method public final c(LJw2;)V
    .locals 0

    iput-object p1, p0, Lqy2;->f:LJw2;

    return-void
.end method

.method public final d(Lox2;)V
    .locals 0

    iput-object p1, p0, Lqy2;->i:Lox2;

    return-void
.end method

.method public final e(LMx2;)V
    .locals 0

    iput-object p1, p0, Lqy2;->a:LMx2;

    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lqy2;->b:Ljava/lang/String;

    return-void
.end method

.method public final g(Ljava/util/ArrayList;)V
    .locals 0

    iput-object p1, p0, Lqy2;->g:Ljava/util/List;

    return-void
.end method

.method public final h()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lqy2;->h:Ljava/util/List;

    return-object v0
.end method

.method public final i(J)V
    .locals 0

    iput-wide p1, p0, Lqy2;->e:J

    return-void
.end method

.method public final j(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lqy2;->c:Ljava/lang/String;

    return-void
.end method

.method public final k(Ljava/util/ArrayList;)V
    .locals 0

    iput-object p1, p0, Lqy2;->h:Ljava/util/List;

    return-void
.end method

.method public final l(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lqy2;->j:Ljava/lang/String;

    return-void
.end method
