.class public final Ldt1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LqY0;


# instance fields
.field public final a:LMJ;

.field public final b:LWX0;

.field public c:LwX;

.field public final d:LXO;

.field public final e:I


# direct methods
.method public constructor <init>(LMJ;LjO;)V
    .locals 2

    new-instance v0, LWX0;

    const/4 v1, 0x7

    invoke-direct {v0, p2, v1}, LWX0;-><init>(Ljava/lang/Object;I)V

    new-instance p2, LbO;

    invoke-direct {p2}, LbO;-><init>()V

    new-instance v1, LXO;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldt1;->a:LMJ;

    iput-object v0, p0, Ldt1;->b:LWX0;

    iput-object p2, p0, Ldt1;->c:LwX;

    iput-object v1, p0, Ldt1;->d:LXO;

    const/high16 p1, 0x100000

    iput p1, p0, Ldt1;->e:I

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/MediaItem;)LtY0;
    .locals 8

    iget-object v0, p1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Let1;

    iget-object v0, p0, Ldt1;->c:LwX;

    check-cast v0, LbO;

    invoke-virtual {v0, p1}, LbO;->b(Landroidx/media3/common/MediaItem;)LvX;

    move-result-object v5

    iget-object v6, p0, Ldt1;->d:LXO;

    iget v7, p0, Ldt1;->e:I

    iget-object v3, p0, Ldt1;->a:LMJ;

    iget-object v4, p0, Ldt1;->b:LWX0;

    move-object v2, p1

    invoke-direct/range {v1 .. v7}, Let1;-><init>(Landroidx/media3/common/MediaItem;LMJ;LWX0;LvX;LXO;I)V

    return-object v1
.end method

.method public final b(LwX;)LqY0;
    .locals 1

    const-string v0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."

    invoke-static {p1, v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LwX;

    iput-object p1, p0, Ldt1;->c:LwX;

    return-object p0
.end method
