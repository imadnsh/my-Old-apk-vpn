.class public final synthetic LZ30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll32;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lfd2;


# direct methods
.method public synthetic constructor <init>(Lfd2;I)V
    .locals 0

    iput p2, p0, LZ30;->a:I

    iput-object p1, p0, LZ30;->b:Lfd2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LZ30;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ30;->b:Lfd2;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->m(Lfd2;)Lfd2;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LZ30;->b:Lfd2;

    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->s(Lfd2;)Lfd2;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
