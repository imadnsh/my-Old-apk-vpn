.class public final synthetic LT30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll32;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LWP0;


# direct methods
.method public synthetic constructor <init>(LWP0;I)V
    .locals 0

    iput p2, p0, LT30;->a:I

    iput-object p1, p0, LT30;->b:LWP0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LT30;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LT30;->b:LWP0;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->v(LWP0;)LWP0;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LT30;->b:LWP0;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->g(LWP0;)LWP0;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
