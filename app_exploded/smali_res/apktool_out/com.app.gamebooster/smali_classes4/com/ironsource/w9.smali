.class public final Lcom/ironsource/w9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/E4;

.field private final b:Lcom/ironsource/fc$a;

.field private c:Ljava/lang/Long;

.field private d:Ljava/lang/Long;

.field private e:Lcom/ironsource/fc;

.field private f:Lcom/ironsource/v9;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    .line 1
    invoke-direct {p0, v0, v0, v1, v0}, Lcom/ironsource/w9;-><init>(Lcom/ironsource/E4;Lcom/ironsource/fc$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/E4;Lcom/ironsource/fc$a;)V
    .locals 1

    const-string v0, "currentTimeProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "memoryInfoProvider"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/ironsource/w9;->a:Lcom/ironsource/E4;

    .line 4
    iput-object p2, p0, Lcom/ironsource/w9;->b:Lcom/ironsource/fc$a;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/E4;Lcom/ironsource/fc$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 5
    new-instance p1, Lcom/ironsource/E4$a;

    invoke-direct {p1}, Lcom/ironsource/E4$a;-><init>()V

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    .line 6
    new-instance p2, Lcom/ironsource/fc$a$a;

    invoke-direct {p2}, Lcom/ironsource/fc$a$a;-><init>()V

    .line 7
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/ironsource/w9;-><init>(Lcom/ironsource/E4;Lcom/ironsource/fc$a;)V

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/v9;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/w9;->f:Lcom/ironsource/v9;

    return-object v0
.end method

.method public final a(Ljava/lang/String;)V
    .locals 2

    const-string v0, "serverResponse"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    int-to-long v0, p1

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/w9;->c:Ljava/lang/Long;

    .line 3
    iget-object p1, p0, Lcom/ironsource/w9;->b:Lcom/ironsource/fc$a;

    invoke-interface {p1}, Lcom/ironsource/fc$a;->get()Lcom/ironsource/fc;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/w9;->e:Lcom/ironsource/fc;

    .line 4
    iget-object p1, p0, Lcom/ironsource/w9;->a:Lcom/ironsource/E4;

    invoke-interface {p1}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/w9;->d:Ljava/lang/Long;

    return-void
.end method

.method public final b()Lcom/ironsource/v9;
    .locals 19

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/ironsource/w9;->d:Ljava/lang/Long;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    iget-object v1, v0, Lcom/ironsource/w9;->c:Ljava/lang/Long;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    iget-object v1, v0, Lcom/ironsource/w9;->e:Lcom/ironsource/fc;

    if-nez v1, :cond_0

    return-object v2

    :cond_0
    iget-object v2, v0, Lcom/ironsource/w9;->a:Lcom/ironsource/E4;

    invoke-interface {v2}, Lcom/ironsource/E4;->a()J

    move-result-wide v7

    iget-object v2, v0, Lcom/ironsource/w9;->b:Lcom/ironsource/fc$a;

    invoke-interface {v2}, Lcom/ironsource/fc$a;->get()Lcom/ironsource/fc;

    move-result-object v2

    sub-long v10, v7, v3

    invoke-virtual {v2}, Lcom/ironsource/fc;->d()I

    move-result v3

    invoke-virtual {v1}, Lcom/ironsource/fc;->d()I

    move-result v4

    sub-int/2addr v3, v4

    int-to-long v3, v3

    const-wide/16 v7, 0x0

    invoke-static {v7, v8, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v13

    invoke-virtual {v2}, Lcom/ironsource/fc;->e()I

    move-result v3

    invoke-virtual {v1}, Lcom/ironsource/fc;->e()I

    move-result v4

    sub-int/2addr v3, v4

    int-to-long v3, v3

    invoke-static {v7, v8, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v15

    invoke-virtual {v2}, Lcom/ironsource/fc;->f()I

    move-result v2

    invoke-virtual {v1}, Lcom/ironsource/fc;->f()I

    move-result v1

    sub-int/2addr v2, v1

    int-to-long v1, v2

    invoke-static {v7, v8, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v17

    const/16 v1, 0x400

    int-to-long v1, v1

    div-long/2addr v5, v1

    new-instance v9, Lcom/ironsource/v9;

    new-instance v12, Lcom/ironsource/v9$a;

    invoke-direct/range {v12 .. v18}, Lcom/ironsource/v9$a;-><init>(JJJ)V

    move-wide v13, v5

    invoke-direct/range {v9 .. v14}, Lcom/ironsource/v9;-><init>(JLcom/ironsource/v9$a;J)V

    iput-object v9, v0, Lcom/ironsource/w9;->f:Lcom/ironsource/v9;

    return-object v9

    :cond_1
    return-object v2
.end method
