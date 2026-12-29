.class public final synthetic LUM;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LN7;IJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUM;->c:Ljava/lang/Object;

    iput p2, p0, LUM;->b:I

    iput-wide p3, p0, LUM;->a:J

    return-void
.end method

.method public synthetic constructor <init>(La32;JI)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUM;->c:Ljava/lang/Object;

    iput-wide p2, p0, LUM;->a:J

    iput p4, p0, LUM;->b:I

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 17

    move-object/from16 v0, p0

    iget-object v1, v0, LUM;->c:Ljava/lang/Object;

    check-cast v1, La32;

    move-object/from16 v2, p1

    check-cast v2, LUH;

    iget-object v3, v1, La32;->h:Landroidx/media3/common/Format;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v2, LUH;->a:Lns0;

    iget-wide v4, v2, LUH;->c:J

    invoke-static {v3, v4, v5}, LZ81;->v(Lns0;J)[B

    move-result-object v3

    iget-object v4, v1, La32;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v4, v3}, Landroidx/media3/common/util/ParsableByteArray;->reset([B)V

    iget-object v5, v1, La32;->a:LYc2;

    array-length v6, v3

    const/4 v7, 0x0

    invoke-interface {v5, v4, v6, v7}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget-wide v4, v2, LUH;->b:J

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v4, v8

    iget-wide v8, v0, LUM;->a:J

    const-wide v10, 0x7fffffffffffffffL

    if-nez v2, :cond_1

    iget-object v2, v1, La32;->h:Landroidx/media3/common/Format;

    iget-wide v4, v2, Landroidx/media3/common/Format;->subsampleOffsetUs:J

    cmp-long v2, v4, v10

    if-nez v2, :cond_0

    const/4 v7, 0x1

    :cond_0
    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    :goto_0
    move-wide v11, v8

    goto :goto_1

    :cond_1
    iget-object v2, v1, La32;->h:Landroidx/media3/common/Format;

    iget-wide v6, v2, Landroidx/media3/common/Format;->subsampleOffsetUs:J

    cmp-long v2, v6, v10

    if-nez v2, :cond_2

    add-long/2addr v8, v4

    goto :goto_0

    :cond_2
    add-long v8, v4, v6

    goto :goto_0

    :goto_1
    iget-object v10, v1, La32;->a:LYc2;

    array-length v14, v3

    const/4 v15, 0x0

    const/16 v16, 0x0

    iget v13, v0, LUM;->b:I

    invoke-interface/range {v10 .. v16}, LYc2;->a(JIIILXc2;)V

    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 10

    iget-object v0, p0, LUM;->c:Ljava/lang/Object;

    check-cast v0, LN7;

    check-cast p1, LO7;

    check-cast p1, LkY0;

    iget-object v1, p1, LkY0;->g:Ljava/util/HashMap;

    iget-object v2, p1, LkY0;->h:Ljava/util/HashMap;

    iget-object v3, v0, LN7;->d:LrY0;

    if-eqz v3, :cond_2

    iget-object p1, p1, LkY0;->b:LsP;

    iget-object v0, v0, LN7;->b:Landroidx/media3/common/Timeline;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LrY0;

    invoke-virtual {p1, v0, v3}, LsP;->c(Landroidx/media3/common/Timeline;LrY0;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    const-wide/16 v4, 0x0

    if-nez v0, :cond_0

    move-wide v6, v4

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    :goto_0
    iget-wide v8, p0, LUM;->a:J

    add-long/2addr v6, v8

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    :goto_1
    iget v0, p0, LUM;->b:I

    int-to-long v2, v0

    add-long/2addr v4, v2

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-void
.end method
