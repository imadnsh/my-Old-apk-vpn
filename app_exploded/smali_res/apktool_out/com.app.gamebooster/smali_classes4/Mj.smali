.class public final LMj;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/media/AudioManager;

.field public final b:LKj;

.field public c:LLj;

.field public d:Landroidx/media3/common/AudioAttributes;

.field public e:I

.field public f:I

.field public g:F

.field public h:Landroid/media/AudioFocusRequest;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;LLj;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, LMj;->g:F

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "audio"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    iput-object p1, p0, LMj;->a:Landroid/media/AudioManager;

    iput-object p3, p0, LMj;->c:LLj;

    new-instance p1, LKj;

    invoke-direct {p1, p0, p2}, LKj;-><init>(LMj;Landroid/os/Handler;)V

    iput-object p1, p0, LMj;->b:LKj;

    const/4 p1, 0x0

    iput p1, p0, LMj;->e:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget v0, p0, LMj;->e:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x1a

    iget-object v2, p0, LMj;->a:Landroid/media/AudioManager;

    if-lt v0, v1, :cond_1

    iget-object v0, p0, LMj;->h:Landroid/media/AudioFocusRequest;

    if-eqz v0, :cond_2

    invoke-virtual {v2, v0}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I

    return-void

    :cond_1
    iget-object v0, p0, LMj;->b:LKj;

    invoke-virtual {v2, v0}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    :cond_2
    :goto_0
    return-void
.end method

.method public final b(Landroidx/media3/common/AudioAttributes;)V
    .locals 6

    iget-object v0, p0, LMj;->d:Landroidx/media3/common/AudioAttributes;

    invoke-static {v0, p1}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    iput-object p1, p0, LMj;->d:Landroidx/media3/common/AudioAttributes;

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-nez p1, :cond_0

    :goto_0
    :pswitch_0
    move v3, v0

    goto :goto_2

    :cond_0
    iget v2, p1, Landroidx/media3/common/AudioAttributes;->usage:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const-string v5, "AudioFocusManager"

    packed-switch v2, :pswitch_data_0

    :pswitch_1
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unidentified audio usage: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p1, p1, Landroidx/media3/common/AudioAttributes;->usage:I

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v5, p1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :pswitch_2
    const/4 v3, 0x4

    goto :goto_2

    :pswitch_3
    iget p1, p1, Landroidx/media3/common/AudioAttributes;->contentType:I

    if-ne p1, v1, :cond_1

    :pswitch_4
    move v3, v4

    goto :goto_2

    :goto_1
    :pswitch_5
    move v3, v1

    goto :goto_2

    :pswitch_6
    const-string p1, "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default."

    invoke-static {v5, p1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    :goto_2
    :pswitch_7
    iput v3, p0, LMj;->f:I

    if-eq v3, v1, :cond_2

    if-nez v3, :cond_3

    :cond_2
    move v0, v1

    :cond_3
    const-string p1, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME."

    invoke-static {v0, p1}, Landroidx/media3/common/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    :cond_4
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_4
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_3
        :pswitch_7
        :pswitch_7
        :pswitch_5
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method public final c(I)V
    .locals 1

    iget v0, p0, LMj;->e:I

    if-ne v0, p1, :cond_0

    goto :goto_1

    :cond_0
    iput p1, p0, LMj;->e:I

    const/4 v0, 0x4

    if-ne p1, v0, :cond_1

    const p1, 0x3e4ccccd    # 0.2f

    goto :goto_0

    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    :goto_0
    iget v0, p0, LMj;->g:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    iput p1, p0, LMj;->g:F

    iget-object v0, p0, LMj;->c:LLj;

    if-eqz v0, :cond_3

    invoke-interface {v0, p1}, LLj;->setVolumeMultiplier(F)V

    :cond_3
    :goto_1
    return-void
.end method

.method public final d(IZ)I
    .locals 7

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p1, v1, :cond_9

    iget p1, p0, LMj;->f:I

    if-ne p1, v1, :cond_9

    const/4 p1, -0x1

    if-eqz p2, :cond_6

    iget p2, p0, LMj;->e:I

    const/4 v2, 0x2

    if-ne p2, v2, :cond_0

    goto/16 :goto_3

    :cond_0
    sget p2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v3, 0x1a

    iget-object v4, p0, LMj;->a:Landroid/media/AudioManager;

    iget-object v5, p0, LMj;->b:LKj;

    if-lt p2, v3, :cond_4

    iget-object p2, p0, LMj;->h:Landroid/media/AudioFocusRequest;

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    if-nez p2, :cond_2

    new-instance p2, Landroid/media/AudioFocusRequest$Builder;

    iget v3, p0, LMj;->f:I

    invoke-direct {p2, v3}, Landroid/media/AudioFocusRequest$Builder;-><init>(I)V

    goto :goto_0

    :cond_2
    new-instance p2, Landroid/media/AudioFocusRequest$Builder;

    iget-object v3, p0, LMj;->h:Landroid/media/AudioFocusRequest;

    invoke-direct {p2, v3}, Landroid/media/AudioFocusRequest$Builder;-><init>(Landroid/media/AudioFocusRequest;)V

    :goto_0
    iget-object v3, p0, LMj;->d:Landroidx/media3/common/AudioAttributes;

    if-eqz v3, :cond_3

    iget v6, v3, Landroidx/media3/common/AudioAttributes;->contentType:I

    if-ne v6, v1, :cond_3

    move v0, v1

    :cond_3
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/common/AudioAttributes;

    invoke-virtual {v3}, Landroidx/media3/common/AudioAttributes;->getAudioAttributesV21()Landroidx/media3/common/AudioAttributes$AudioAttributesV21;

    move-result-object v3

    iget-object v3, v3, Landroidx/media3/common/AudioAttributes$AudioAttributesV21;->audioAttributes:Landroid/media/AudioAttributes;

    invoke-virtual {p2, v3}, Landroid/media/AudioFocusRequest$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    move-result-object p2

    invoke-virtual {p2, v0}, Landroid/media/AudioFocusRequest$Builder;->setWillPauseWhenDucked(Z)Landroid/media/AudioFocusRequest$Builder;

    move-result-object p2

    invoke-virtual {p2, v5}, Landroid/media/AudioFocusRequest$Builder;->setOnAudioFocusChangeListener(Landroid/media/AudioManager$OnAudioFocusChangeListener;)Landroid/media/AudioFocusRequest$Builder;

    move-result-object p2

    invoke-virtual {p2}, Landroid/media/AudioFocusRequest$Builder;->build()Landroid/media/AudioFocusRequest;

    move-result-object p2

    iput-object p2, p0, LMj;->h:Landroid/media/AudioFocusRequest;

    :goto_1
    iget-object p2, p0, LMj;->h:Landroid/media/AudioFocusRequest;

    invoke-virtual {v4, p2}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioFocusRequest;)I

    move-result p2

    goto :goto_2

    :cond_4
    iget-object p2, p0, LMj;->d:Landroidx/media3/common/AudioAttributes;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/media3/common/AudioAttributes;

    iget p2, p2, Landroidx/media3/common/AudioAttributes;->usage:I

    invoke-static {p2}, Landroidx/media3/common/util/Util;->getStreamTypeForAudioUsage(I)I

    move-result p2

    iget v0, p0, LMj;->f:I

    invoke-virtual {v4, v5, p2, v0}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I

    move-result p2

    :goto_2
    if-ne p2, v1, :cond_5

    invoke-virtual {p0, v2}, LMj;->c(I)V

    return v1

    :cond_5
    invoke-virtual {p0, v1}, LMj;->c(I)V

    return p1

    :cond_6
    iget p2, p0, LMj;->e:I

    if-eq p2, v1, :cond_8

    const/4 p1, 0x3

    if-eq p2, p1, :cond_7

    :goto_3
    return v1

    :cond_7
    return v0

    :cond_8
    return p1

    :cond_9
    invoke-virtual {p0}, LMj;->a()V

    invoke-virtual {p0, v0}, LMj;->c(I)V

    return v1
.end method
