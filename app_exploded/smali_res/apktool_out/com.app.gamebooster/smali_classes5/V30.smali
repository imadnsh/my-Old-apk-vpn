.class public final synthetic LV30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll32;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;I)V
    .locals 0

    iput p2, p0, LV30;->a:I

    iput-object p1, p0, LV30;->b:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LV30;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV30;->b:Landroid/content/Context;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->k(Landroid/content/Context;)LWG1;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV30;->b:Landroid/content/Context;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->l(Landroid/content/Context;)LUl;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LV30;->b:Landroid/content/Context;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->u(Landroid/content/Context;)Lfd2;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LV30;->b:Landroid/content/Context;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->d(Landroid/content/Context;)LqY0;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v0, p0, LV30;->b:Landroid/content/Context;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->e(Landroid/content/Context;)LqY0;

    move-result-object v0

    return-object v0

    :pswitch_4
    iget-object v0, p0, LV30;->b:Landroid/content/Context;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->b(Landroid/content/Context;)LWG1;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
