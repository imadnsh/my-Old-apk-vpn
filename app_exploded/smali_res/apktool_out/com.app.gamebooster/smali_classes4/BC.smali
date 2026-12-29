.class public final synthetic LBC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lfn2;


# direct methods
.method public synthetic constructor <init>(LCC;Lfn2;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    iput p1, p0, LBC;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LBC;->b:Lfn2;

    return-void
.end method

.method public synthetic constructor <init>(LCC;Lfn2;Landroidx/media3/common/VideoSize;)V
    .locals 0

    .line 2
    const/4 p1, 0x0

    iput p1, p0, LBC;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LBC;->b:Lfn2;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LBC;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LBC;->b:Lfn2;

    invoke-interface {v0}, Lfn2;->b()V

    return-void

    :pswitch_0
    iget-object v0, p0, LBC;->b:Lfn2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
