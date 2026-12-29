.class public final Lqy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lry;


# direct methods
.method public synthetic constructor <init>(Lry;I)V
    .locals 0

    iput p2, p0, Lqy;->a:I

    iput-object p1, p0, Lqy;->b:Lry;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lqy;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lqy;->b:Lry;

    iget-object v0, v0, Lry;->d:Lly;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lly;->d:Landroid/content/ClipboardManager;

    if-eqz v1, :cond_0

    iget-object v0, v0, Lly;->c:Lky;

    invoke-virtual {v1, v0}, Landroid/content/ClipboardManager;->removePrimaryClipChangedListener(Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;)V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_1
    const-string v0, "clipboardEventEmitter"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :pswitch_0
    new-instance v0, Lly;

    iget-object v1, p0, Lqy;->b:Lry;

    invoke-direct {v0, v1}, Lly;-><init>(Lry;)V

    iput-object v0, v1, Lry;->d:Lly;

    sget-object v1, LTi2;->a:LTi2;

    iget-object v2, v0, Lly;->d:Landroid/content/ClipboardManager;

    if-eqz v2, :cond_2

    iget-object v0, v0, Lly;->c:Lky;

    invoke-virtual {v2, v0}, Landroid/content/ClipboardManager;->addPrimaryClipChangedListener(Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;)V

    move-object v0, v1

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_3

    sget-object v0, Lsy;->a:Ljava/lang/String;

    const-string v2, "\'CLIPBOARD_SERVICE\' unavailable. Events won\'t be received"

    invoke-static {v0, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    return-object v1

    :pswitch_1
    iget-object v0, p0, Lqy;->b:Lry;

    iget-object v0, v0, Lry;->d:Lly;

    if-eqz v0, :cond_4

    const/4 v1, 0x1

    iput-boolean v1, v0, Lly;->a:Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_4
    const-string v0, "clipboardEventEmitter"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :pswitch_2
    iget-object v0, p0, Lqy;->b:Lry;

    iget-object v0, v0, Lry;->d:Lly;

    if-eqz v0, :cond_5

    const/4 v1, 0x0

    iput-boolean v1, v0, Lly;->a:Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_5
    const-string v0, "clipboardEventEmitter"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
