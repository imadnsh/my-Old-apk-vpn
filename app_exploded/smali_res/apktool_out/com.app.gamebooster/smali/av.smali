.class public final Lav;
.super LKM;
.source "SourceFile"

# interfaces
.implements LO22;


# instance fields
.field public e:LO22;

.field public f:J

.field public final synthetic g:I

.field public h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lav;->g:I

    invoke-direct {p0}, LWi;-><init>()V

    return-void
.end method

.method public constructor <init>(LQQ;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lav;->g:I

    .line 2
    invoke-direct {p0}, LWi;-><init>()V

    .line 3
    iput-object p1, p0, Lav;->h:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(J)I
    .locals 3

    iget-object v0, p0, Lav;->e:LO22;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LO22;

    iget-wide v1, p0, Lav;->f:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2}, LO22;->a(J)I

    move-result p1

    return p1
.end method

.method public final b(J)Ljava/util/List;
    .locals 3

    iget-object v0, p0, Lav;->e:LO22;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LO22;

    iget-wide v1, p0, Lav;->f:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2}, LO22;->b(J)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final c(I)J
    .locals 4

    iget-object v0, p0, Lav;->e:LO22;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LO22;

    invoke-interface {v0, p1}, LO22;->c(I)J

    move-result-wide v0

    iget-wide v2, p0, Lav;->f:J

    add-long/2addr v0, v2

    return-wide v0
.end method

.method public final d()I
    .locals 1

    iget-object v0, p0, Lav;->e:LO22;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LO22;

    invoke-interface {v0}, LO22;->d()I

    move-result v0

    return v0
.end method

.method public final t()V
    .locals 1

    invoke-super {p0}, LKM;->t()V

    const/4 v0, 0x0

    iput-object v0, p0, Lav;->e:LO22;

    return-void
.end method

.method public final u()V
    .locals 1

    iget v0, p0, Lav;->g:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lav;->h:Ljava/lang/Object;

    check-cast v0, LQQ;

    invoke-virtual {v0, p0}, LyU1;->m(LKM;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lav;->h:Ljava/lang/Object;

    check-cast v0, Lm;

    iget-object v0, v0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Lbv;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Lav;->t()V

    iget-object v0, v0, Lbv;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v0, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
