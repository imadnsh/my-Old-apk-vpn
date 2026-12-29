.class public final LkN;
.super Landroid/media/AudioTrack$StreamEventCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:LlN;


# direct methods
.method public constructor <init>(LlN;)V
    .locals 0

    iput-object p1, p0, LkN;->a:LlN;

    invoke-direct {p0}, Landroid/media/AudioTrack$StreamEventCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onDataRequest(Landroid/media/AudioTrack;I)V
    .locals 0

    iget-object p2, p0, LkN;->a:LlN;

    iget-object p2, p2, LlN;->c:LmN;

    iget-object p2, p2, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, LkN;->a:LlN;

    iget-object p1, p1, LlN;->c:LmN;

    iget-object p2, p1, LmN;->s:LK71;

    if-eqz p2, :cond_1

    iget-boolean p1, p1, LmN;->Y:Z

    if-eqz p1, :cond_1

    iget-object p1, p2, LK71;->b:Ljava/lang/Object;

    check-cast p1, LLX0;

    iget-object p1, p1, LUX0;->F:LSG1;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LSG1;->onWakeup()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final onPresentationEnded(Landroid/media/AudioTrack;)V
    .locals 1

    iget-object v0, p0, LkN;->a:LlN;

    iget-object v0, v0, LlN;->c:LmN;

    iget-object v0, v0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, LkN;->a:LlN;

    iget-object p1, p1, LlN;->c:LmN;

    const/4 v0, 0x1

    iput-boolean v0, p1, LmN;->X:Z

    return-void
.end method

.method public final onTearDown(Landroid/media/AudioTrack;)V
    .locals 1

    iget-object v0, p0, LkN;->a:LlN;

    iget-object v0, v0, LlN;->c:LmN;

    iget-object v0, v0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, LkN;->a:LlN;

    iget-object p1, p1, LlN;->c:LmN;

    iget-object v0, p1, LmN;->s:LK71;

    if-eqz v0, :cond_1

    iget-boolean p1, p1, LmN;->Y:Z

    if-eqz p1, :cond_1

    iget-object p1, v0, LK71;->b:Ljava/lang/Object;

    check-cast p1, LLX0;

    iget-object p1, p1, LUX0;->F:LSG1;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LSG1;->onWakeup()V

    :cond_1
    :goto_0
    return-void
.end method
