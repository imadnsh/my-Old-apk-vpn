.class public final LRE0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LTE0;

.field public final c:LSE0;


# direct methods
.method public constructor <init>(LSE0;LTE0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRE0;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRE0;->c:LSE0;

    iput-object p2, p0, LRE0;->b:LTE0;

    return-void
.end method

.method public constructor <init>(LTE0;LSE0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRE0;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRE0;->b:LTE0;

    iput-object p2, p0, LRE0;->c:LSE0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LRE0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LRE0;->c:LSE0;

    iget-object v0, v0, LSE0;->d:LHF1;

    sget-object v1, LSE0;->g:[LqF0;

    const/4 v2, 0x1

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LaZ0;

    sget-object v1, LpE0;->a:LpE0;

    iget-object v2, p0, LRE0;->b:LTE0;

    invoke-virtual {v2, v0, v1}, LrE0;->r(LaZ0;LpE0;)Ljava/util/Collection;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LRE0;->c:LSE0;

    iget-object v0, v0, LSE0;->c:LHF1;

    sget-object v1, LSE0;->g:[LqF0;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEF1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, LEF1;->b:LjI0;

    iget-object v2, v0, LjI0;->f:Ljava/lang/String;

    iget-object v0, v0, LjI0;->a:LiI0;

    sget-object v3, LiI0;->i:LiI0;

    if-ne v0, v3, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_1

    iget-object v0, p0, LRE0;->b:LTE0;

    iget-object v0, v0, LTE0;->b:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    const/16 v1, 0x2f

    const/16 v3, 0x2e

    invoke-static {v2, v1, v3}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    :cond_1
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
