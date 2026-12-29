.class public final LI02;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOJ;


# instance fields
.field public final a:LOJ;

.field public b:J

.field public c:Landroid/net/Uri;


# direct methods
.method public constructor <init>(LOJ;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOJ;

    iput-object p1, p0, LI02;->a:LOJ;

    sget-object p1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    iput-object p1, p0, LI02;->c:Landroid/net/Uri;

    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final addTransferListener(Lud2;)V
    .locals 1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LI02;->a:LOJ;

    invoke-interface {v0, p1}, LOJ;->addTransferListener(Lud2;)V

    return-void
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, LI02;->a:LOJ;

    invoke-interface {v0}, LOJ;->close()V

    return-void
.end method

.method public final getResponseHeaders()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LI02;->a:LOJ;

    invoke-interface {v0}, LOJ;->getResponseHeaders()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, LI02;->a:LOJ;

    invoke-interface {v0}, LOJ;->getUri()Landroid/net/Uri;

    move-result-object v0

    return-object v0
.end method

.method public final open(LSJ;)J
    .locals 3

    iget-object v0, p1, LSJ;->a:Landroid/net/Uri;

    iput-object v0, p0, LI02;->c:Landroid/net/Uri;

    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    iget-object v0, p0, LI02;->a:LOJ;

    invoke-interface {v0, p1}, LOJ;->open(LSJ;)J

    move-result-wide v1

    invoke-interface {v0}, LOJ;->getUri()Landroid/net/Uri;

    move-result-object p1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/net/Uri;

    iput-object p1, p0, LI02;->c:Landroid/net/Uri;

    invoke-interface {v0}, LOJ;->getResponseHeaders()Ljava/util/Map;

    return-wide v1
.end method

.method public final read([BII)I
    .locals 2

    iget-object v0, p0, LI02;->a:LOJ;

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result p1

    const/4 p2, -0x1

    if-eq p1, p2, :cond_0

    iget-wide p2, p0, LI02;->b:J

    int-to-long v0, p1

    add-long/2addr p2, v0

    iput-wide p2, p0, LI02;->b:J

    :cond_0
    return p1
.end method
