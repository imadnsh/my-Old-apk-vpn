.class public final Lio/sentry/Y2;
.super Lio/sentry/z2;
.source "SourceFile"


# static fields
.field public static final w:Ljava/util/List;


# instance fields
.field public volatile e:Z

.field public f:Ljava/lang/Double;

.field public g:Ljava/lang/Double;

.field public final h:Lio/sentry/X2;

.field public final i:I

.field public final j:J

.field public final k:J

.field public final l:J

.field public final m:Z

.field public n:Lio/sentry/protocol/u;

.field public o:Z

.field public p:Lio/sentry/N1;

.field public q:Z

.field public r:Ljava/util/List;

.field public s:Ljava/util/List;

.field public t:Z

.field public u:Ljava/util/List;

.field public v:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "Content-Length"

    const-string v1, "Accept"

    const-string v2, "Content-Type"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lio/sentry/Y2;->w:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(ZLio/sentry/protocol/u;)V
    .locals 4

    invoke-direct {p0}, Lio/sentry/z2;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/sentry/Y2;->e:Z

    sget-object v1, Lio/sentry/X2;->MEDIUM:Lio/sentry/X2;

    iput-object v1, p0, Lio/sentry/Y2;->h:Lio/sentry/X2;

    const/4 v1, 0x1

    iput v1, p0, Lio/sentry/Y2;->i:I

    const-wide/16 v2, 0x7530

    iput-wide v2, p0, Lio/sentry/Y2;->j:J

    const-wide/16 v2, 0x1388

    iput-wide v2, p0, Lio/sentry/Y2;->k:J

    const-wide/32 v2, 0x36ee80

    iput-wide v2, p0, Lio/sentry/Y2;->l:J

    iput-boolean v1, p0, Lio/sentry/Y2;->m:Z

    iput-boolean v0, p0, Lio/sentry/Y2;->o:Z

    sget-object v2, Lio/sentry/N1;->PIXEL_COPY:Lio/sentry/N1;

    iput-object v2, p0, Lio/sentry/Y2;->p:Lio/sentry/N1;

    iput-boolean v0, p0, Lio/sentry/Y2;->q:Z

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lio/sentry/Y2;->r:Ljava/util/List;

    iput-object v0, p0, Lio/sentry/Y2;->s:Ljava/util/List;

    iput-boolean v1, p0, Lio/sentry/Y2;->t:Z

    sget-object v0, Lio/sentry/Y2;->w:Ljava/util/List;

    iput-object v0, p0, Lio/sentry/Y2;->u:Ljava/util/List;

    iput-object v0, p0, Lio/sentry/Y2;->v:Ljava/util/List;

    if-nez p1, :cond_0

    iget-object p1, p0, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v0, "android.widget.TextView"

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v0, "android.widget.ImageView"

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v0, "android.webkit.WebView"

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v0, "android.widget.VideoView"

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v0, "androidx.camera.view.PreviewView"

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v0, "androidx.media3.ui.PlayerView"

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v0, "com.google.android.exoplayer2.ui.PlayerView"

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v0, "com.google.android.exoplayer2.ui.StyledPlayerView"

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    iput-object p2, p0, Lio/sentry/Y2;->n:Lio/sentry/protocol/u;

    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Lio/sentry/Y2;->d()V

    const-string p1, "com.horcrux.svg.SvgView"

    invoke-super {p0, p1}, Lio/sentry/z2;->a(Ljava/lang/String;)V

    return-void
.end method

.method public final b(Z)V
    .locals 0

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lio/sentry/Y2;->d()V

    :cond_0
    invoke-super {p0, p1}, Lio/sentry/z2;->b(Z)V

    return-void
.end method

.method public final c(Z)V
    .locals 0

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lio/sentry/Y2;->d()V

    :cond_0
    invoke-super {p0, p1}, Lio/sentry/z2;->c(Z)V

    return-void
.end method

.method public final d()V
    .locals 1

    iget-boolean v0, p0, Lio/sentry/Y2;->e:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lio/sentry/Y2;->e:Z

    const-string v0, "ReplayCustomMasking"

    invoke-static {v0}, Lio/sentry/util/b;->a(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final e()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lio/sentry/Y2;->r:Ljava/util/List;

    return-object v0
.end method

.method public final f()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lio/sentry/Y2;->s:Ljava/util/List;

    return-object v0
.end method

.method public final g()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lio/sentry/Y2;->u:Ljava/util/List;

    return-object v0
.end method

.method public final h()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lio/sentry/Y2;->v:Ljava/util/List;

    return-object v0
.end method

.method public final i()Ljava/lang/Double;
    .locals 1

    iget-object v0, p0, Lio/sentry/Y2;->g:Ljava/lang/Double;

    return-object v0
.end method

.method public final j()Ljava/lang/Double;
    .locals 1

    iget-object v0, p0, Lio/sentry/Y2;->f:Ljava/lang/Double;

    return-object v0
.end method

.method public final k()Z
    .locals 1

    iget-boolean v0, p0, Lio/sentry/Y2;->q:Z

    return v0
.end method

.method public final l()Z
    .locals 1

    iget-boolean v0, p0, Lio/sentry/Y2;->t:Z

    return v0
.end method

.method public final m(Z)V
    .locals 0

    iput-boolean p1, p0, Lio/sentry/Y2;->q:Z

    return-void
.end method

.method public final n(Z)V
    .locals 0

    iput-boolean p1, p0, Lio/sentry/Y2;->o:Z

    return-void
.end method

.method public final o(Z)V
    .locals 0

    iput-boolean p1, p0, Lio/sentry/Y2;->t:Z

    return-void
.end method

.method public final p(Ljava/lang/Double;)V
    .locals 3

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lio/sentry/util/b;->o(Ljava/lang/Double;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    iput-object p1, p0, Lio/sentry/Y2;->g:Ljava/lang/Double;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "The value "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not valid. Use null to disable or values >= 0.0 and <= 1.0."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final q(Ljava/lang/Double;)V
    .locals 3

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lio/sentry/util/b;->o(Ljava/lang/Double;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    iput-object p1, p0, Lio/sentry/Y2;->f:Ljava/lang/Double;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "The value "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not valid. Use null to disable or values >= 0.0 and <= 1.0."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
